package com.skillclubacademy.navigation

import androidx.compose.animation.AnimatedContentTransitionScope
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.skillclubacademy.data.repository.BranchRepository
import com.skillclubacademy.data.repository.CourseRepository
import com.skillclubacademy.ui.gallery.GalleryFullscreenScreen
import com.skillclubacademy.ui.main.MainScaffold
import com.skillclubacademy.ui.splash.SplashScreen
import com.skillclubacademy.ui.webview.WebViewScreen

@Composable
fun SkillClubNavGraph(
    navController: NavHostController,
    courseRepository: CourseRepository,
    branchRepository: BranchRepository
) {
    NavHost(
        navController = navController,
        startDestination = Routes.SPLASH
    ) {
        composable(Routes.SPLASH) {
            SplashScreen(
                onNavigateToMain = {
                    navController.navigate(Routes.MAIN) {
                        popUpTo(Routes.SPLASH) { inclusive = true }
                    }
                }
            )
        }

        composable(Routes.MAIN) {
            MainScaffold(
                onNavigateToWebView = { url, title ->
                    navController.navigate(Routes.webView(url, title))
                },
                onNavigateToCourseDetail = { courseId ->
                    navController.navigate(Routes.courseDetail(courseId))
                },
                onNavigateToBranchDetail = { branchId ->
                    navController.navigate(Routes.branchDetail(branchId))
                },
                onNavigateToGalleryFullscreen = { imageUrl ->
                    navController.navigate(Routes.galleryFullscreen(imageUrl))
                }
            )
        }

        composable(
            route = Routes.WEBVIEW,
            arguments = listOf(
                navArgument("url") { type = NavType.StringType },
                navArgument("title") { type = NavType.StringType }
            ),
            enterTransition = {
                slideIntoContainer(
                    towards = AnimatedContentTransitionScope.SlideDirection.Left,
                    animationSpec = tween(300)
                ) + fadeIn(tween(300))
            },
            exitTransition = {
                slideOutOfContainer(
                    towards = AnimatedContentTransitionScope.SlideDirection.Left,
                    animationSpec = tween(300)
                ) + fadeOut(tween(300))
            },
            popEnterTransition = {
                slideIntoContainer(
                    towards = AnimatedContentTransitionScope.SlideDirection.Right,
                    animationSpec = tween(300)
                ) + fadeIn(tween(300))
            },
            popExitTransition = {
                slideOutOfContainer(
                    towards = AnimatedContentTransitionScope.SlideDirection.Right,
                    animationSpec = tween(300)
                ) + fadeOut(tween(300))
            }
        ) { backStackEntry ->
            val encodedUrl = backStackEntry.arguments?.getString("url").orEmpty()
            val encodedTitle = backStackEntry.arguments?.getString("title").orEmpty()
            WebViewScreen(
                encodedUrl = encodedUrl,
                encodedTitle = encodedTitle,
                onBack = { navController.popBackStack() }
            )
        }

        composable(
            route = Routes.COURSE_DETAIL,
            arguments = listOf(navArgument("courseId") { type = NavType.IntType }),
            enterTransition = {
                slideIntoContainer(
                    towards = AnimatedContentTransitionScope.SlideDirection.Up,
                    animationSpec = tween(350)
                ) + fadeIn(tween(350))
            },
            popExitTransition = {
                slideOutOfContainer(
                    towards = AnimatedContentTransitionScope.SlideDirection.Down,
                    animationSpec = tween(350)
                ) + fadeOut(tween(350))
            }
        ) { backStackEntry ->
            val courseId = backStackEntry.arguments?.getInt("courseId") ?: return@composable
            val course = courseRepository.getCourseById(courseId) ?: return@composable
            WebViewScreen(
                encodedUrl = course.detailUrl,
                encodedTitle = course.title,
                onBack = { navController.popBackStack() }
            )
        }

        composable(
            route = Routes.BRANCH_DETAIL,
            arguments = listOf(navArgument("branchId") { type = NavType.IntType }),
            enterTransition = {
                slideIntoContainer(
                    towards = AnimatedContentTransitionScope.SlideDirection.Up,
                    animationSpec = tween(350)
                ) + fadeIn(tween(350))
            },
            popExitTransition = {
                slideOutOfContainer(
                    towards = AnimatedContentTransitionScope.SlideDirection.Down,
                    animationSpec = tween(350)
                ) + fadeOut(tween(350))
            }
        ) { backStackEntry ->
            val branchId = backStackEntry.arguments?.getInt("branchId") ?: return@composable
            val branch = branchRepository.getBranchById(branchId) ?: return@composable
            WebViewScreen(
                encodedUrl = branch.detailUrl,
                encodedTitle = branch.name,
                onBack = { navController.popBackStack() }
            )
        }

        composable(
            route = Routes.GALLERY_FULLSCREEN,
            arguments = listOf(navArgument("imageUrl") { type = NavType.StringType }),
            enterTransition = { fadeIn(tween(250)) },
            exitTransition = { fadeOut(tween(250)) },
            popEnterTransition = { fadeIn(tween(250)) },
            popExitTransition = { fadeOut(tween(250)) }
        ) { backStackEntry ->
            val encodedUrl = backStackEntry.arguments?.getString("imageUrl").orEmpty()
            GalleryFullscreenScreen(
                encodedImageUrl = encodedUrl,
                onClose = { navController.popBackStack() }
            )
        }
    }
}
