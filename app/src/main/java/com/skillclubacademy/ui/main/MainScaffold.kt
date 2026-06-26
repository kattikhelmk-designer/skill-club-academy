package com.skillclubacademy.ui.main

import androidx.compose.animation.ExperimentalSharedTransitionApi
import androidx.compose.animation.SharedTransitionLayout
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ContactMail
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.PhotoLibrary
import androidx.compose.material.icons.filled.School
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.skillclubacademy.data.Constants
import com.skillclubacademy.navigation.Routes
import com.skillclubacademy.ui.branches.BranchesScreen
import com.skillclubacademy.ui.components.WhatsAppFab
import com.skillclubacademy.ui.contact.ContactScreen
import com.skillclubacademy.ui.courses.CoursesScreen
import com.skillclubacademy.ui.gallery.GalleryScreen
import com.skillclubacademy.ui.home.HomeScreen

data class BottomNavItem(
    val route: String,
    val label: String,
    val icon: ImageVector,
)

private val bottomNavItems = listOf(
    BottomNavItem(Routes.HOME, "Home", Icons.Default.Home),
    BottomNavItem(Routes.COURSES, "Courses", Icons.Default.School),
    BottomNavItem(Routes.BRANCHES, "Branches", Icons.Default.LocationOn),
    BottomNavItem(Routes.GALLERY, "Gallery", Icons.Default.PhotoLibrary),
    BottomNavItem(Routes.CONTACT, "Contact", Icons.Default.ContactMail)
)

@OptIn(ExperimentalSharedTransitionApi::class)
@Composable
fun MainScaffold(
    onNavigateToWebView: (String, String) -> Unit,
    onNavigateToCourseDetail: (Int) -> Unit,
    onNavigateToBranchDetail: (Int) -> Unit,
    onNavigateToGalleryFullscreen: (String) -> Unit
) {
    val navController = rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentDestination = navBackStackEntry?.destination

    Scaffold(
        bottomBar = {
            NavigationBar {
                bottomNavItems.forEach { item ->
                    NavigationBarItem(
                        icon = { Icon(item.icon, contentDescription = item.label) },
                        label = { Text(item.label) },
                        selected = currentDestination?.hierarchy?.any { it.route == item.route } == true,
                        onClick = {
                            navController.navigate(item.route) {
                                popUpTo(navController.graph.findStartDestination().id) {
                                    saveState = true
                                }
                                launchSingleTop = true
                                restoreState = true
                            }
                        }
                    )
                }
            }
        },
        floatingActionButton = {
            WhatsAppFab()
        }
    ) { padding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ) {
            SharedTransitionLayout {
                NavHost(
                    navController = navController,
                    startDestination = Routes.HOME,
                    modifier = Modifier.fillMaxSize()
                ) {
                    composable(Routes.HOME) {
                        HomeScreen(
                            onEnquire = {
                                onNavigateToWebView(Constants.ENQUIRE_URL, "Enquire Now")
                            },
                            onRegister = {
                                onNavigateToWebView(Constants.ENROLL_URL, "Register Now")
                            },
                            onCourseClick = onNavigateToCourseDetail,
                            onBranchClick = onNavigateToBranchDetail
                        )
                    }
                    composable(Routes.COURSES) {
                        CoursesScreen(
                            onCourseClick = onNavigateToCourseDetail,
                            onViewAllPackages = {
                                onNavigateToWebView(Constants.PACKAGES_URL, "All Packages")
                            }
                        )
                    }
                    composable(Routes.BRANCHES) {
                        BranchesScreen(onBranchDetails = onNavigateToBranchDetail)
                    }
                    composable(Routes.GALLERY) {
                        GalleryScreen(onImageClick = onNavigateToGalleryFullscreen)
                    }
                    composable(Routes.CONTACT) {
                        ContactScreen()
                    }
                }
            }
        }
    }
}
