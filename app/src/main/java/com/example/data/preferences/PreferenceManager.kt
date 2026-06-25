package com.example.data.preferences

import android.content.Context
import com.example.data.model.UserRole

class PreferenceManager(context: Context) {
    private val sharedPreferences = context.getSharedPreferences("med_health_zone_prefs", Context.MODE_PRIVATE)

    companion object {
        private const val KEY_USER_ROLE = "user_role"
        private const val KEY_NOTIFICATIONS_ENABLED = "notifications_enabled"
        private const val KEY_ONBOARDING_COMPLETED = "onboarding_completed"
        
        private const val KEY_IS_LOGGED_IN = "is_logged_in"
        private const val KEY_LOGGED_IN_USERNAME = "logged_in_username"
        private const val KEY_LOGGED_IN_EMAIL = "logged_in_email"
        private const val PREFIX_USER_PASSWORD = "pwd_"
        private const val PREFIX_USER_USERNAME = "uname_"
    }

    fun saveUserRole(role: UserRole?) {
        sharedPreferences.edit().putString(KEY_USER_ROLE, role?.name).apply()
    }

    fun getUserRole(): UserRole? {
        val roleName = sharedPreferences.getString(KEY_USER_ROLE, null)
        return roleName?.let {
            try {
                UserRole.valueOf(it)
            } catch (e: IllegalArgumentException) {
                null
            }
        }
    }

    fun saveNotificationsEnabled(enabled: Boolean) {
        sharedPreferences.edit().putBoolean(KEY_NOTIFICATIONS_ENABLED, enabled).apply()
    }

    fun areNotificationsEnabled(): Boolean {
        return sharedPreferences.getBoolean(KEY_NOTIFICATIONS_ENABLED, true)
    }

    fun saveOnboardingCompleted(completed: Boolean) {
        sharedPreferences.edit().putBoolean(KEY_ONBOARDING_COMPLETED, completed).apply()
    }

    fun isOnboardingCompleted(): Boolean {
        return sharedPreferences.getBoolean(KEY_ONBOARDING_COMPLETED, false)
    }

    // --- Local Authentication Session Management ---

    fun saveUserSession(username: String, email: String, isLoggedIn: Boolean) {
        sharedPreferences.edit()
            .putBoolean(KEY_IS_LOGGED_IN, isLoggedIn)
            .putString(KEY_LOGGED_IN_USERNAME, username)
            .putString(KEY_LOGGED_IN_EMAIL, email)
            .apply()
    }

    fun isLoggedIn(): Boolean {
        return sharedPreferences.getBoolean(KEY_IS_LOGGED_IN, false)
    }

    fun getLoggedInUsername(): String {
        return sharedPreferences.getString(KEY_LOGGED_IN_USERNAME, "Guest User") ?: "Guest User"
    }

    fun getLoggedInEmail(): String {
        return sharedPreferences.getString(KEY_LOGGED_IN_EMAIL, "") ?: ""
    }

    fun registerLocalUser(email: String, password: String, username: String): Boolean {
        val cleanEmail = email.trim().lowercase()
        if (cleanEmail.isEmpty() || password.isEmpty() || username.trim().isEmpty()) return false
        
        sharedPreferences.edit()
            .putString("$PREFIX_USER_PASSWORD$cleanEmail", password)
            .putString("$PREFIX_USER_USERNAME$cleanEmail", username.trim())
            .apply()
        return true
    }

    fun checkUserCredentials(email: String, password: String): String? {
        val cleanEmail = email.trim().lowercase()
        val storedPassword = sharedPreferences.getString("$PREFIX_USER_PASSWORD$cleanEmail", null)
        return if (storedPassword != null && storedPassword == password) {
            sharedPreferences.getString("$PREFIX_USER_USERNAME$cleanEmail", "Clinical Participant")
        } else {
            null
        }
    }

    fun clearUserSession() {
        sharedPreferences.edit()
            .putBoolean(KEY_IS_LOGGED_IN, false)
            .putString(KEY_LOGGED_IN_USERNAME, "")
            .putString(KEY_LOGGED_IN_EMAIL, "")
            .apply()
    }

    fun clearAll() {
        sharedPreferences.edit().clear().apply()
    }
}
