package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Assignment
import androidx.compose.material.icons.filled.BusinessCenter
import androidx.compose.material.icons.filled.ContactSupport
import androidx.compose.material.icons.filled.ExitToApp
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.LocalHospital
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.Science
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.NavigationDrawerItem
import androidx.compose.material3.NavigationDrawerItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.data.model.UserRole
import com.example.ui.screens.ContactScreen
import com.example.ui.screens.DoctorsPortalScreen
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.LoginScreen
import com.example.ui.screens.SignupScreen
import com.example.ui.screens.RoleSelectionScreen
import com.example.ui.screens.ResourcesScreen
import com.example.ui.screens.SitePortalScreen
import com.example.ui.screens.SponsorPortalScreen
import com.example.ui.screens.SplashScreen
import com.example.ui.screens.SettingsScreen
import com.example.ui.screens.TrialsFinderScreen
import com.example.ui.theme.MyApplicationTheme
import com.example.ui.viewmodels.AuthViewModel
import com.example.ui.viewmodels.ContactViewModel
import com.example.ui.viewmodels.HomeViewModel
import com.example.ui.viewmodels.PortalViewModel
import com.example.ui.viewmodels.ResourcesViewModel
import com.example.ui.viewmodels.SettingsViewModel
import com.example.ui.viewmodels.SplashOnboardingViewModel
import com.example.ui.viewmodels.TrialsViewModel
import com.example.ui.viewmodels.ViewModelFactory
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            MyApplicationTheme {
                // Initialize ViewModels with custom manual constructor injection factory
                val app = application as MedApplication
                val factory = ViewModelFactory(app.repository, app.preferenceManager)

                val splashViewModel: SplashOnboardingViewModel by viewModels { factory }
                val homeViewModel: HomeViewModel by viewModels { factory }
                val trialsViewModel: TrialsViewModel by viewModels { factory }
                val portalViewModel: PortalViewModel by viewModels { factory }
                val resourcesViewModel: ResourcesViewModel by viewModels { factory }
                val contactViewModel: ContactViewModel by viewModels { factory }
                val settingsViewModel: SettingsViewModel by viewModels { factory }
                val authViewModel: AuthViewModel by viewModels { factory }

                MedAppNavigationHost(
                    splashViewModel = splashViewModel,
                    homeViewModel = homeViewModel,
                    trialsViewModel = trialsViewModel,
                    portalViewModel = portalViewModel,
                    resourcesViewModel = resourcesViewModel,
                    contactViewModel = contactViewModel,
                    settingsViewModel = settingsViewModel,
                    authViewModel = authViewModel
                )
            }
        }
    }
}

@Composable
fun MedAppNavigationHost(
    splashViewModel: SplashOnboardingViewModel,
    homeViewModel: HomeViewModel,
    trialsViewModel: TrialsViewModel,
    portalViewModel: PortalViewModel,
    resourcesViewModel: ResourcesViewModel,
    contactViewModel: ContactViewModel,
    settingsViewModel: SettingsViewModel,
    authViewModel: AuthViewModel
) {
    val navController = rememberNavController()
    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val scope = rememberCoroutineScope()

    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    // Dynamic state trackers for active selected role
    val userRole by homeViewModel.currentUserRole.collectAsState()
    val isLoggedIn by authViewModel.isLoggedIn.collectAsState()
    val onboardingCompleted by splashViewModel.onboardingCompleted.collectAsState()
    val selectedRole by splashViewModel.selectedRole.collectAsState()

    // Enforce authentication state redirects
    LaunchedEffect(isLoggedIn, currentRoute) {
        if (currentRoute == "splash") return@LaunchedEffect
        if (!isLoggedIn && currentRoute != "login" && currentRoute != "signup") {
            navController.navigate("login") {
                popUpTo(0) { inclusive = true }
            }
        }
    }

    // Control visibility of Bottom Navigation Bar & Drawer Gestures
    val hideBarsRoutes = listOf("splash", "role_selection", "login", "signup")
    val shouldShowBars = currentRoute != null && !hideBarsRoutes.contains(currentRoute)

    // Determine the specialized portal route based on current active role
    val portalRoute = when (userRole) {
        UserRole.RESEARCH_SITE -> "site_portal"
        UserRole.SPONSOR_CRO -> "sponsor_portal"
        UserRole.RESEARCH_DOCTOR -> "doctors_portal"
        else -> "trials" // Participants default to Trials Finder
    }

    ModalNavigationDrawer(
        drawerState = drawerState,
        gesturesEnabled = shouldShowBars,
        drawerContent = {
            if (shouldShowBars) {
                ModalDrawerSheet(
                    drawerContainerColor = MaterialTheme.colorScheme.surface,
                    modifier = Modifier.width(300.dp)
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxHeight()
                            .padding(horizontal = 16.dp, vertical = 24.dp),
                        verticalArrangement = Arrangement.SpaceBetween
                    ) {
                        // Header info
                        Column {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(10.dp),
                                modifier = Modifier.padding(12.dp)
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(40.dp)
                                        .clip(CircleShape)
                                        .background(MaterialTheme.colorScheme.primary.copy(alpha = 0.15f)),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.Science,
                                        contentDescription = null,
                                        tint = MaterialTheme.colorScheme.primary,
                                        modifier = Modifier.size(20.dp)
                                    )
                                }
                                Column {
                                    Text(
                                        text = "MedHealthZone",
                                        style = MaterialTheme.typography.titleMedium,
                                        fontWeight = FontWeight.Bold,
                                        color = MaterialTheme.colorScheme.onSurface
                                    )
                                    Text(
                                        text = userRole?.displayName ?: "Guest Portal",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.primary
                                    )
                                }
                            }

                            Spacer(modifier = Modifier.height(24.dp))

                            // Main navigation items
                            NavigationDrawerItem(
                                icon = { Icon(Icons.Default.Home, contentDescription = null) },
                                label = { Text("Home Dashboard") },
                                selected = currentRoute == "home",
                                onClick = {
                                    scope.launch { drawerState.close() }
                                    navController.navigate("home") {
                                        popUpTo(navController.graph.findStartDestination().id) { saveState = true }
                                        launchSingleTop = true
                                        restoreState = true
                                    }
                                },
                                colors = NavigationDrawerItemDefaults.colors(
                                    selectedContainerColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.15f),
                                    selectedIconColor = MaterialTheme.colorScheme.primary,
                                    selectedTextColor = MaterialTheme.colorScheme.primary
                                ),
                                modifier = Modifier.testTag("drawer_home")
                            )

                            Spacer(modifier = Modifier.height(8.dp))

                            // Dynamic Portal Link
                            NavigationDrawerItem(
                                icon = {
                                    Icon(
                                        imageVector = when (userRole) {
                                            UserRole.RESEARCH_SITE -> Icons.Default.LocalHospital
                                            UserRole.SPONSOR_CRO -> Icons.Default.BusinessCenter
                                            UserRole.RESEARCH_DOCTOR -> Icons.Default.Assignment
                                            else -> Icons.Default.Science
                                        },
                                        contentDescription = null
                                    )
                                },
                                label = {
                                    Text(
                                        text = when (userRole) {
                                            UserRole.RESEARCH_SITE -> "Research Site Portal"
                                            UserRole.SPONSOR_CRO -> "Sponsor & CRO Portal"
                                            UserRole.RESEARCH_DOCTOR -> "Doctors Portal"
                                            else -> "Clinical Trials Finder"
                                        }
                                    )
                                },
                                selected = currentRoute == portalRoute,
                                onClick = {
                                    scope.launch { drawerState.close() }
                                    navController.navigate(portalRoute) {
                                        popUpTo(navController.graph.findStartDestination().id) { saveState = true }
                                        launchSingleTop = true
                                        restoreState = true
                                    }
                                },
                                colors = NavigationDrawerItemDefaults.colors(
                                    selectedContainerColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.15f),
                                    selectedIconColor = MaterialTheme.colorScheme.primary,
                                    selectedTextColor = MaterialTheme.colorScheme.primary
                                ),
                                modifier = Modifier.testTag("drawer_portal")
                            )

                            Spacer(modifier = Modifier.height(8.dp))

                            NavigationDrawerItem(
                                icon = { Icon(Icons.Default.MenuBook, contentDescription = null) },
                                label = { Text("Articles & Clinical AI") },
                                selected = currentRoute == "resources",
                                onClick = {
                                    scope.launch { drawerState.close() }
                                    navController.navigate("resources") {
                                        popUpTo(navController.graph.findStartDestination().id) { saveState = true }
                                        launchSingleTop = true
                                        restoreState = true
                                    }
                                },
                                colors = NavigationDrawerItemDefaults.colors(
                                    selectedContainerColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.15f),
                                    selectedIconColor = MaterialTheme.colorScheme.primary,
                                    selectedTextColor = MaterialTheme.colorScheme.primary
                                ),
                                modifier = Modifier.testTag("drawer_resources")
                            )

                            Spacer(modifier = Modifier.height(8.dp))

                            NavigationDrawerItem(
                                icon = { Icon(Icons.Default.ContactSupport, contentDescription = null) },
                                label = { Text("Contact Us") },
                                selected = currentRoute == "contact",
                                onClick = {
                                    scope.launch { drawerState.close() }
                                    navController.navigate("contact") {
                                        popUpTo(navController.graph.findStartDestination().id) { saveState = true }
                                        launchSingleTop = true
                                        restoreState = true
                                    }
                                },
                                colors = NavigationDrawerItemDefaults.colors(
                                    selectedContainerColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.15f),
                                    selectedIconColor = MaterialTheme.colorScheme.primary,
                                    selectedTextColor = MaterialTheme.colorScheme.primary
                                ),
                                modifier = Modifier.testTag("drawer_contact")
                            )
                        }

                        // Bottom settings & sign out links
                        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            NavigationDrawerItem(
                                icon = { Icon(Icons.Default.Settings, contentDescription = null) },
                                label = { Text("Settings & Profile") },
                                selected = currentRoute == "settings",
                                onClick = {
                                    scope.launch { drawerState.close() }
                                    navController.navigate("settings") {
                                        popUpTo(navController.graph.findStartDestination().id) { saveState = true }
                                        launchSingleTop = true
                                        restoreState = true
                                    }
                                },
                                colors = NavigationDrawerItemDefaults.colors(
                                    selectedContainerColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.15f),
                                    selectedIconColor = MaterialTheme.colorScheme.primary,
                                    selectedTextColor = MaterialTheme.colorScheme.primary
                                ),
                                modifier = Modifier.testTag("drawer_settings")
                            )

                            NavigationDrawerItem(
                                icon = { Icon(Icons.Default.ExitToApp, contentDescription = null, tint = Color(0xFFEF4444)) },
                                label = { Text("Sign Out", color = Color(0xFFEF4444), fontWeight = FontWeight.Bold) },
                                selected = false,
                                onClick = {
                                    scope.launch { drawerState.close() }
                                    authViewModel.logout {
                                        navController.navigate("login") {
                                            popUpTo(0) { inclusive = true }
                                        }
                                    }
                                },
                                colors = NavigationDrawerItemDefaults.colors(
                                    unselectedContainerColor = Color(0xFFFEF2F2)
                                ),
                                modifier = Modifier.testTag("drawer_logout")
                            )
                        }
                    }
                }
            }
        }
    ) {
        Scaffold(
            bottomBar = {
                if (shouldShowBars) {
                    NavigationBar(
                        containerColor = MaterialTheme.colorScheme.surface,
                        contentColor = MaterialTheme.colorScheme.onSurface,
                        tonalElevation = 8.dp
                    ) {
                        // Tab 1: Home
                        NavigationBarItem(
                            icon = { Icon(Icons.Default.Home, contentDescription = "Home") },
                            label = { Text("Home", fontSize = 11.sp, fontWeight = FontWeight.Bold) },
                            selected = currentRoute == "home",
                            onClick = {
                                navController.navigate("home") {
                                    popUpTo(navController.graph.findStartDestination().id) { saveState = true }
                                    launchSingleTop = true
                                    restoreState = true
                                }
                            },
                            colors = navigationBarItemColors(),
                            modifier = Modifier.testTag("nav_tab_home")
                        )

                        // Tab 2: Dynamic Portal Route
                        NavigationBarItem(
                            icon = {
                                Icon(
                                    imageVector = when (userRole) {
                                        UserRole.RESEARCH_SITE -> Icons.Default.LocalHospital
                                        UserRole.SPONSOR_CRO -> Icons.Default.BusinessCenter
                                        UserRole.RESEARCH_DOCTOR -> Icons.Default.Assignment
                                        else -> Icons.Default.Science
                                    },
                                    contentDescription = "Portal"
                                )
                            },
                            label = {
                                Text(
                                    text = when (userRole) {
                                        UserRole.RESEARCH_SITE -> "Site Portal"
                                        UserRole.SPONSOR_CRO -> "CRO Portal"
                                        UserRole.RESEARCH_DOCTOR -> "Doctors"
                                        else -> "Trials"
                                    },
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.Bold
                                )
                            },
                            selected = currentRoute == portalRoute,
                            onClick = {
                                navController.navigate(portalRoute) {
                                    popUpTo(navController.graph.findStartDestination().id) { saveState = true }
                                    launchSingleTop = true
                                    restoreState = true
                                }
                            },
                            colors = navigationBarItemColors(),
                            modifier = Modifier.testTag("nav_tab_portal")
                        )

                        // Tab 3: Resources
                        NavigationBarItem(
                            icon = { Icon(Icons.Default.MenuBook, contentDescription = "Resources") },
                            label = { Text("Resources", fontSize = 11.sp, fontWeight = FontWeight.Bold) },
                            selected = currentRoute == "resources",
                            onClick = {
                                navController.navigate("resources") {
                                    popUpTo(navController.graph.findStartDestination().id) { saveState = true }
                                    launchSingleTop = true
                                    restoreState = true
                                }
                            },
                            colors = navigationBarItemColors(),
                            modifier = Modifier.testTag("nav_tab_resources")
                        )

                        // Tab 4: Contact
                        NavigationBarItem(
                            icon = { Icon(Icons.Default.ContactSupport, contentDescription = "Contact") },
                            label = { Text("Contact", fontSize = 11.sp, fontWeight = FontWeight.Bold) },
                            selected = currentRoute == "contact",
                            onClick = {
                                navController.navigate("contact") {
                                    popUpTo(navController.graph.findStartDestination().id) { saveState = true }
                                    launchSingleTop = true
                                    restoreState = true
                                }
                            },
                            colors = navigationBarItemColors(),
                            modifier = Modifier.testTag("nav_tab_contact")
                        )

                        // Tab 5: Settings
                        NavigationBarItem(
                            icon = { Icon(Icons.Default.Settings, contentDescription = "Settings") },
                            label = { Text("Settings", fontSize = 11.sp, fontWeight = FontWeight.Bold) },
                            selected = currentRoute == "settings",
                            onClick = {
                                navController.navigate("settings") {
                                    popUpTo(navController.graph.findStartDestination().id) { saveState = true }
                                    launchSingleTop = true
                                    restoreState = true
                                }
                            },
                            colors = navigationBarItemColors(),
                            modifier = Modifier.testTag("nav_tab_settings")
                        )
                    }
                }
            }
        ) { scaffoldPadding ->
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(MaterialTheme.colorScheme.background)
                    .padding(scaffoldPadding)
            ) {
                // Navigation Drawer Menu Trigger (floating hamburger button)
                if (shouldShowBars) {
                    IconButton(
                        onClick = { scope.launch { drawerState.open() } },
                        modifier = Modifier
                            .statusBarsPadding()
                            .padding(start = 12.dp, top = 12.dp)
                            .size(44.dp)
                            .clip(CircleShape)
                            .background(MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.85f))
                            .border(1.dp, MaterialTheme.colorScheme.outlineVariant, CircleShape)
                            .testTag("hamburger_drawer_trigger")
                    ) {
                        Icon(
                            imageVector = Icons.Default.Menu,
                            contentDescription = "Open Drawer Menu",
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(20.dp)
                        )
                    }
                }

                NavHost(
                    navController = navController,
                    startDestination = "splash",
                    modifier = Modifier.fillMaxSize()
                ) {
                    // 1. Splash Screen
                    composable("splash") {
                        SplashScreen(
                            viewModel = splashViewModel,
                            onNavigateToRoleSelection = {
                                if (isLoggedIn) {
                                    navController.navigate("role_selection") {
                                        popUpTo("splash") { inclusive = true }
                                    }
                                } else {
                                    navController.navigate("login") {
                                        popUpTo("splash") { inclusive = true }
                                    }
                                }
                            },
                            onNavigateToHome = {
                                if (isLoggedIn) {
                                    navController.navigate("home") {
                                        popUpTo("splash") { inclusive = true }
                                    }
                                } else {
                                    navController.navigate("login") {
                                        popUpTo("splash") { inclusive = true }
                                    }
                                }
                            }
                        )
                    }

                    // 1.1 Secure Login Screen
                    composable("login") {
                        LoginScreen(
                            viewModel = authViewModel,
                            onNavigateToSignup = {
                                navController.navigate("signup")
                            },
                            onLoginSuccess = {
                                homeViewModel.refreshRole()
                                val selectedRoleVal = splashViewModel.selectedRole.value
                                if (selectedRoleVal == null) {
                                    navController.navigate("role_selection") {
                                        popUpTo("login") { inclusive = true }
                                    }
                                } else {
                                    navController.navigate("home") {
                                        popUpTo("login") { inclusive = true }
                                    }
                                }
                            }
                        )
                    }

                    // 1.2 Secure Sign up / Registration Screen
                    composable("signup") {
                        SignupScreen(
                            viewModel = authViewModel,
                            onNavigateBack = {
                                navController.popBackStack()
                            },
                            onSignupSuccess = {
                                homeViewModel.refreshRole()
                                navController.navigate("role_selection") {
                                    popUpTo("signup") { inclusive = true }
                                }
                            }
                        )
                    }

                    // 2. Role Selection Screen
                    composable("role_selection") {
                        RoleSelectionScreen(
                            viewModel = splashViewModel,
                            onNavigateToHome = {
                                navController.navigate("home") {
                                    popUpTo("role_selection") { inclusive = true }
                                }
                            }
                        )
                    }

                    // 3. Home Screen
                    composable("home") {
                        HomeScreen(
                            viewModel = homeViewModel,
                            onQuickActionClick = { target ->
                                navController.navigate(target) {
                                    popUpTo(navController.graph.findStartDestination().id) { saveState = true }
                                    launchSingleTop = true
                                    restoreState = true
                                }
                            },
                            onReadArticleClick = {
                                navController.navigate("resources") {
                                    popUpTo(navController.graph.findStartDestination().id) { saveState = true }
                                    launchSingleTop = true
                                    restoreState = true
                                }
                            }
                        )
                    }

                    // 4. Clinical Trials Finder Screen
                    composable("trials") {
                        TrialsFinderScreen(
                            viewModel = trialsViewModel
                        )
                    }

                    // 5. Research Site Portal Screen
                    composable("site_portal") {
                        SitePortalScreen(
                            viewModel = portalViewModel
                        )
                    }

                    // 6. Sponsor / CRO Portal Screen
                    composable("sponsor_portal") {
                        SponsorPortalScreen(
                            viewModel = portalViewModel
                        )
                    }

                    // 7. Research Doctors Portal Screen
                    composable("doctors_portal") {
                        DoctorsPortalScreen(
                            viewModel = portalViewModel
                        )
                    }

                    // 8. Resources and Clinical AI Screen
                    composable("resources") {
                        ResourcesScreen(
                            viewModel = resourcesViewModel
                        )
                    }

                    // 9. Contact Us Screen
                    composable("contact") {
                        ContactScreen(
                            viewModel = contactViewModel
                        )
                    }

                    // 10. Settings & Profile Screen
                    composable("settings") {
                        userRole?.let { role ->
                            SettingsScreen(
                                viewModel = settingsViewModel,
                                currentRole = role,
                                onRoleChanged = { newRole ->
                                    // Update the HomeViewModel state immediately so that the navigation tabs recalculate
                                    homeViewModel.refreshRole()
                                    // Refresh backstack to Home on role change
                                    navController.navigate("home") {
                                        popUpTo(navController.graph.findStartDestination().id) { inclusive = true }
                                    }
                                },
                                onLogout = {
                                    authViewModel.logout {
                                        navController.navigate("login") {
                                            popUpTo(0) { inclusive = true }
                                        }
                                    }
                                }
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun navigationBarItemColors() = NavigationBarItemDefaults.colors(
    selectedIconColor = MaterialTheme.colorScheme.primary,
    selectedTextColor = MaterialTheme.colorScheme.primary,
    indicatorColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.15f),
    unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
    unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant
)
