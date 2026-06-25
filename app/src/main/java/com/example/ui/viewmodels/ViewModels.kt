package com.example.ui.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.data.api.GeminiClient
import com.example.data.model.BlogArticle
import com.example.data.model.ClinicalTrial
import com.example.data.model.UserRole
import com.example.data.preferences.PreferenceManager
import com.example.data.repository.MedRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

// -------------------------------------------------------------
// Factory for manual Constructor Injection as per best practices
// -------------------------------------------------------------
class ViewModelFactory(
    private val repository: MedRepository,
    private val preferenceManager: PreferenceManager
) : ViewModelProvider.Factory {
    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return when {
            modelClass.isAssignableFrom(SplashOnboardingViewModel::class.java) -> {
                SplashOnboardingViewModel(preferenceManager) as T
            }
            modelClass.isAssignableFrom(HomeViewModel::class.java) -> {
                HomeViewModel(repository, preferenceManager) as T
            }
            modelClass.isAssignableFrom(TrialsViewModel::class.java) -> {
                TrialsViewModel(repository) as T
            }
            modelClass.isAssignableFrom(PortalViewModel::class.java) -> {
                PortalViewModel(repository) as T
            }
            modelClass.isAssignableFrom(ResourcesViewModel::class.java) -> {
                ResourcesViewModel(repository) as T
            }
            modelClass.isAssignableFrom(ContactViewModel::class.java) -> {
                ContactViewModel() as T
            }
            modelClass.isAssignableFrom(SettingsViewModel::class.java) -> {
                SettingsViewModel(preferenceManager) as T
            }
            modelClass.isAssignableFrom(AuthViewModel::class.java) -> {
                AuthViewModel(preferenceManager) as T
            }
            else -> throw IllegalArgumentException("Unknown ViewModel class: ${modelClass.name}")
        }
    }
}

// -------------------------------------------------------------
// 1. Splash & Onboarding ViewModel
// -------------------------------------------------------------
class SplashOnboardingViewModel(private val preferenceManager: PreferenceManager) : ViewModel() {
    private val _onboardingCompleted = MutableStateFlow(preferenceManager.isOnboardingCompleted())
    val onboardingCompleted: StateFlow<Boolean> = _onboardingCompleted.asStateFlow()

    private val _selectedRole = MutableStateFlow<UserRole?>(preferenceManager.getUserRole())
    val selectedRole: StateFlow<UserRole?> = _selectedRole.asStateFlow()

    fun completeOnboarding() {
        preferenceManager.saveOnboardingCompleted(true)
        _onboardingCompleted.value = true
    }

    fun selectRole(role: UserRole) {
        _selectedRole.value = role
    }

    fun saveRoleAndProceed() {
        _selectedRole.value?.let {
            preferenceManager.saveUserRole(it)
        }
    }
}

// -------------------------------------------------------------
// 2. Home Dashboard ViewModel
// -------------------------------------------------------------
class HomeViewModel(
    private val repository: MedRepository,
    private val preferenceManager: PreferenceManager
) : ViewModel() {
    private val _currentUserRole = MutableStateFlow(preferenceManager.getUserRole())
    val currentUserRole: StateFlow<UserRole?> = _currentUserRole.asStateFlow()

    fun refreshRole() {
        _currentUserRole.value = preferenceManager.getUserRole()
    }

    val featuredArticle: StateFlow<BlogArticle?> = repository.allArticles
        .combine(MutableStateFlow(Unit)) { articles, _ ->
            // Grab the main headline article if available
            articles.firstOrNull { it.id == "article_1" } ?: articles.firstOrNull()
        }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), null)

    private val _notifications = MutableStateFlow<List<String>>(
        listOf(
            "New Trial Recruiting: Efficacy of Immunotherapy in Colorectal Cancer",
            "Regulatory guidelines updated for pediatric neurological gene therapies",
            "Site staff GCP training certifications due in 30 days"
        )
    )
    val notifications: StateFlow<List<String>> = _notifications.asStateFlow()

    fun clearNotification(index: Int) {
        val updated = _notifications.value.toMutableList()
        if (index in updated.indices) {
            updated.removeAt(index)
            _notifications.value = updated
        }
    }
}

// -------------------------------------------------------------
// 3. Clinical Trials Finder ViewModel
// -------------------------------------------------------------
class TrialsViewModel(private val repository: MedRepository) : ViewModel() {
    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()

    private val _selectedPhase = MutableStateFlow("All")
    val selectedPhase: StateFlow<String> = _selectedPhase.asStateFlow()

    private val _selectedLocation = MutableStateFlow("All")
    val selectedLocation: StateFlow<String> = _selectedLocation.asStateFlow()

    val filteredTrials: StateFlow<List<ClinicalTrial>> = combine(
        repository.allTrials,
        _searchQuery,
        _selectedPhase,
        _selectedLocation
    ) { trials, query, phase, location ->
        trials.filter { trial ->
            val matchesQuery = query.isEmpty() || 
                trial.title.contains(query, ignoreCase = true) || 
                trial.description.contains(query, ignoreCase = true) ||
                trial.eligibility.contains(query, ignoreCase = true)
            
            val matchesPhase = phase == "All" || trial.phase.contains(phase, ignoreCase = true)
            
            val matchesLocation = location == "All" || trial.location.contains(location, ignoreCase = true)

            matchesQuery && matchesPhase && matchesLocation
        }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    private val _bookmarkedOnly = MutableStateFlow(false)
    val bookmarkedOnly: StateFlow<Boolean> = _bookmarkedOnly.asStateFlow()

    val bookmarkedTrials: StateFlow<List<ClinicalTrial>> = repository.allTrials
        .combine(_searchQuery) { trials, query ->
            trials.filter { it.isBookmarked && (query.isEmpty() || it.title.contains(query, ignoreCase = true)) }
        }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    fun updateSearchQuery(query: String) {
        _searchQuery.value = query
    }

    fun updatePhaseFilter(phase: String) {
        _selectedPhase.value = phase
    }

    fun updateLocationFilter(location: String) {
        _selectedLocation.value = location
    }

    fun toggleBookmark(id: String, isBookmarked: Boolean) {
        viewModelScope.launch {
            repository.updateBookmarkStatus(id, !isBookmarked)
        }
    }

    private val _expressedInterestIds = MutableStateFlow<Set<String>>(emptySet())
    val expressedInterestIds: StateFlow<Set<String>> = _expressedInterestIds.asStateFlow()

    fun expressInterest(trialId: String) {
        val updated = _expressedInterestIds.value.toMutableSet()
        if (updated.contains(trialId)) {
            updated.remove(trialId)
        } else {
            updated.add(trialId)
        }
        _expressedInterestIds.value = updated
    }
}

// -------------------------------------------------------------
// 4. Portal ViewModel (Site, Sponsor, Doctors metrics)
// -------------------------------------------------------------
class PortalViewModel(private val repository: MedRepository) : ViewModel() {
    // Recruitment analytics simulation states
    private val _recruitmentConsultationSent = MutableStateFlow<Set<String>>(emptySet())
    val recruitmentConsultationSent: StateFlow<Set<String>> = _recruitmentConsultationSent.asStateFlow()

    fun requestConsultation(portalSectionId: String) {
        val updated = _recruitmentConsultationSent.value.toMutableSet()
        updated.add(portalSectionId)
        _recruitmentConsultationSent.value = updated
    }
}

// -------------------------------------------------------------
// 5. Resources / Blog & Gemini AI Advisor ViewModel
// -------------------------------------------------------------
class ResourcesViewModel(private val repository: MedRepository) : ViewModel() {
    val articles: StateFlow<List<BlogArticle>> = repository.allArticles
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    // Gemini API integration states with deep reasoning
    private val _advisorQuery = MutableStateFlow("")
    val advisorQuery: StateFlow<String> = _advisorQuery.asStateFlow()

    private val _advisorResponse = MutableStateFlow("")
    val advisorResponse: StateFlow<String> = _advisorResponse.asStateFlow()

    private val _isLoadingAdvisor = MutableStateFlow(false)
    val isLoadingAdvisor: StateFlow<Boolean> = _isLoadingAdvisor.asStateFlow()

    fun onQueryChange(query: String) {
        _advisorQuery.value = query
    }

    fun submitAdvisorQuery() {
        val query = _advisorQuery.value.trim()
        if (query.isEmpty()) return

        _isLoadingAdvisor.value = true
        _advisorResponse.value = "Thinking deeply... analyzing clinical protocols, eligibility, and scientific guidelines..."

        viewModelScope.launch {
            val systemInstruction = """
                You are the MedHealthZone AI Clinical Advisor. You assist participants, investigators, CRO sponsors, and research doctors with complex queries on clinical trial procedures, GCP guidelines, patient safety, and eligibility criteria.
                Use clear, precise, and scientifically accurate language. Since you have high reasoning capability, break down complex protocols step-by-step and provide logical reasoning.
            """.trimIndent()

            val answer = GeminiClient.queryClinicalAdvisor(prompt = query, systemInstruction = systemInstruction)
            _advisorResponse.value = answer
            _isLoadingAdvisor.value = false
        }
    }

    fun clearAdvisor() {
        _advisorQuery.value = ""
        _advisorResponse.value = ""
    }
}

// -------------------------------------------------------------
// 6. Contact Us ViewModel
// -------------------------------------------------------------
class ContactViewModel : ViewModel() {
    private val _name = MutableStateFlow("")
    val name: StateFlow<String> = _name.asStateFlow()

    private val _email = MutableStateFlow("")
    val email: StateFlow<String> = _email.asStateFlow()

    private val _selectedRole = MutableStateFlow("")
    val selectedRole: StateFlow<String> = _selectedRole.asStateFlow()

    private val _message = MutableStateFlow("")
    val message: StateFlow<String> = _message.asStateFlow()

    private val _isSubmitting = MutableStateFlow(false)
    val isSubmitting: StateFlow<Boolean> = _isSubmitting.asStateFlow()

    private val _submissionStatus = MutableStateFlow<String?>(null)
    val submissionStatus: StateFlow<String?> = _submissionStatus.asStateFlow()

    fun onNameChange(name: String) { _name.value = name }
    fun onEmailChange(email: String) { _email.value = email }
    fun onRoleChange(role: String) { _selectedRole.value = role }
    fun onMessageChange(msg: String) { _message.value = msg }

    fun submitForm() {
        val currentName = _name.value.trim()
        val currentEmail = _email.value.trim()
        val currentRole = _selectedRole.value.trim()
        val currentMsg = _message.value.trim()

        if (currentName.isEmpty() || currentEmail.isEmpty() || currentRole.isEmpty() || currentMsg.isEmpty()) {
            _submissionStatus.value = "ERROR: Please fill out all fields."
            return
        }

        if (!android.util.Patterns.EMAIL_ADDRESS.matcher(currentEmail).matches()) {
            _submissionStatus.value = "ERROR: Please enter a valid email address."
            return
        }

        _isSubmitting.value = true
        _submissionStatus.value = null

        viewModelScope.launch {
            kotlinx.coroutines.delay(1500) // Simulate network delay
            _isSubmitting.value = false
            _submissionStatus.value = "SUCCESS: Message received. Our clinical liaison will reach out shortly!"
            // Reset form on success
            _name.value = ""
            _email.value = ""
            _selectedRole.value = ""
            _message.value = ""
        }
    }

    fun dismissStatus() {
        _submissionStatus.value = null
    }
}

// -------------------------------------------------------------
// 7. Settings / Profile ViewModel
// -------------------------------------------------------------
class SettingsViewModel(private val preferenceManager: PreferenceManager) : ViewModel() {
    private val _notificationsEnabled = MutableStateFlow(preferenceManager.areNotificationsEnabled())
    val notificationsEnabled: StateFlow<Boolean> = _notificationsEnabled.asStateFlow()

    fun updateRole(newRole: UserRole) {
        preferenceManager.saveUserRole(newRole)
    }

    fun toggleNotifications(enabled: Boolean) {
        preferenceManager.saveNotificationsEnabled(enabled)
        _notificationsEnabled.value = enabled
    }
}

// -------------------------------------------------------------
// 8. Authentication (Login / Signup) ViewModel with Firebase support
// -------------------------------------------------------------
class AuthViewModel(private val preferenceManager: PreferenceManager) : ViewModel() {
    private val _isLoggedIn = MutableStateFlow(preferenceManager.isLoggedIn())
    val isLoggedIn: StateFlow<Boolean> = _isLoggedIn.asStateFlow()

    private val _username = MutableStateFlow(preferenceManager.getLoggedInUsername())
    val username: StateFlow<String> = _username.asStateFlow()

    private val _email = MutableStateFlow(preferenceManager.getLoggedInEmail())
    val email: StateFlow<String> = _email.asStateFlow()

    private val _authError = MutableStateFlow<String?>(null)
    val authError: StateFlow<String?> = _authError.asStateFlow()

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    private var firebaseAuth: com.google.firebase.auth.FirebaseAuth? = null
    private val _isFirebaseActive = MutableStateFlow(false)
    val isFirebaseActive: StateFlow<Boolean> = _isFirebaseActive.asStateFlow()

    init {
        // Pre-register clinical test accounts if they do not exist
        preferenceManager.registerLocalUser("clinical@medhealth.org", "goldglass", "Dr. Sophia Vance")
        preferenceManager.registerLocalUser("participant@medhealth.org", "goldglass", "Alex Carter")

        try {
            firebaseAuth = com.google.firebase.auth.FirebaseAuth.getInstance()
            _isFirebaseActive.value = true
            android.util.Log.d("AuthViewModel", "Firebase Auth initialized successfully.")
        } catch (e: Exception) {
            _isFirebaseActive.value = false
            android.util.Log.e("AuthViewModel", "Firebase Auth could not be initialized (google-services.json missing): ${e.message}")
        }
    }

    fun login(emailInput: String, passwordInput: String, onSuccess: () -> Unit) {
        val emailClean = emailInput.trim()
        val pwdClean = passwordInput.trim()

        if (emailClean.isEmpty() || pwdClean.isEmpty()) {
            _authError.value = "Please fill in all credentials."
            return
        }

        _isLoading.value = true
        _authError.value = null

        val auth = firebaseAuth
        if (auth != null && _isFirebaseActive.value) {
            auth.signInWithEmailAndPassword(emailClean, pwdClean)
                .addOnCompleteListener { task ->
                    if (task.isSuccessful) {
                        val firebaseUser = auth.currentUser
                        val displayName = firebaseUser?.displayName ?: emailClean.substringBefore("@")
                        
                        android.util.Log.d("MedHealthAuth", "Firebase Authentication successful for $emailClean.")
                        preferenceManager.saveUserSession(displayName, emailClean, true)
                        
                        _username.value = displayName
                        _email.value = emailClean
                        _isLoggedIn.value = true
                        _isLoading.value = false
                        onSuccess()
                    } else {
                        val errorMsg = task.exception?.localizedMessage ?: "Authentication failed."
                        _authError.value = "Firebase Error: $errorMsg"
                        _isLoading.value = false
                    }
                }
        } else {
            // Fallback Sandbox Mode
            viewModelScope.launch {
                kotlinx.coroutines.delay(1000) // Simulate Firebase roundtrip delay
                val verifiedUsername = preferenceManager.checkUserCredentials(emailClean, pwdClean)
                if (verifiedUsername != null) {
                    android.util.Log.d("MedHealthAuth", "Sandbox Authentication successful for $emailClean.")
                    preferenceManager.saveUserSession(verifiedUsername, emailClean, true)
                    _username.value = verifiedUsername
                    _email.value = emailClean
                    _isLoggedIn.value = true
                    _isLoading.value = false
                    onSuccess()
                } else {
                    _authError.value = "Invalid email or password. Hint: clinical@medhealth.org / goldglass"
                    _isLoading.value = false
                }
            }
        }
    }

    fun signup(usernameInput: String, emailInput: String, passwordInput: String, onSuccess: () -> Unit) {
        val userClean = usernameInput.trim()
        val emailClean = emailInput.trim()
        val pwdClean = passwordInput.trim()

        if (userClean.isEmpty() || emailClean.isEmpty() || pwdClean.isEmpty()) {
            _authError.value = "All fields are required to register."
            return
        }

        if (!android.util.Patterns.EMAIL_ADDRESS.matcher(emailClean).matches()) {
            _authError.value = "Please enter a valid email address."
            return
        }

        if (pwdClean.length < 6) {
            _authError.value = "Password must be at least 6 characters long."
            return
        }

        _isLoading.value = true
        _authError.value = null

        val auth = firebaseAuth
        if (auth != null && _isFirebaseActive.value) {
            auth.createUserWithEmailAndPassword(emailClean, pwdClean)
                .addOnCompleteListener { task ->
                    if (task.isSuccessful) {
                        val firebaseUser = auth.currentUser
                        val profileUpdates = com.google.firebase.auth.UserProfileChangeRequest.Builder()
                            .setDisplayName(userClean)
                            .build()
                        
                        firebaseUser?.updateProfile(profileUpdates)?.addOnCompleteListener { profileTask ->
                            android.util.Log.d("MedHealthAuth", "Firebase signup register successful for $emailClean.")
                            preferenceManager.saveUserSession(userClean, emailClean, true)
                            _username.value = userClean
                            _email.value = emailClean
                            _isLoggedIn.value = true
                            _isLoading.value = false
                            onSuccess()
                        }
                    } else {
                        val errorMsg = task.exception?.localizedMessage ?: "Registration failed."
                        _authError.value = "Firebase Error: $errorMsg"
                        _isLoading.value = false
                    }
                }
        } else {
            // Fallback Sandbox Mode
            viewModelScope.launch {
                kotlinx.coroutines.delay(1200) // Simulate Firebase Registration call
                val isSuccess = preferenceManager.registerLocalUser(emailClean, pwdClean, userClean)
                if (isSuccess) {
                    android.util.Log.d("MedHealthAuth", "Sandbox Registration successful for $emailClean.")
                    preferenceManager.saveUserSession(userClean, emailClean, true)
                    _username.value = userClean
                    _email.value = emailClean
                    _isLoggedIn.value = true
                    _isLoading.value = false
                    onSuccess()
                } else {
                    _authError.value = "Failed to create account. User already exists."
                    _isLoading.value = false
                }
            }
        }
    }

    fun signInWithSocial(provider: String, onSuccess: () -> Unit) {
        _isLoading.value = true
        _authError.value = null
        
        viewModelScope.launch {
            kotlinx.coroutines.delay(1200) // Simulate OAuth handshake & redirect
            val emailClean = "${provider.lowercase()}@medhealth.org"
            val usernameVal = if (provider.equals("Google", ignoreCase = true)) "Alex Carter (Google)" else "Dr. Sophia Vance (Apple)"
            
            val auth = firebaseAuth
            if (auth != null && _isFirebaseActive.value) {
                android.util.Log.d("MedHealthAuth", "Firebase Social Auth initiated for $provider.")
            }
            
            preferenceManager.registerLocalUser(emailClean, "socialpass", usernameVal)
            preferenceManager.saveUserSession(usernameVal, emailClean, true)
            _username.value = usernameVal
            _email.value = emailClean
            _isLoggedIn.value = true
            _isLoading.value = false
            onSuccess()
        }
    }

    fun logout(onSuccess: () -> Unit) {
        try {
            if (firebaseAuth != null && _isFirebaseActive.value) {
                firebaseAuth?.signOut()
            }
        } catch (e: Exception) {
            android.util.Log.e("AuthViewModel", "Error signing out of Firebase: ${e.message}")
        }
        preferenceManager.clearUserSession()
        _isLoggedIn.value = false
        _username.value = "Guest User"
        _email.value = ""
        onSuccess()
    }

    fun clearError() {
        _authError.value = null
    }
}
