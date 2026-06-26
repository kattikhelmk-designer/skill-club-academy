package com.skillclubacademy

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.navigation.compose.rememberNavController
import com.google.accompanist.systemuicontroller.rememberSystemUiController
import com.skillclubacademy.data.repository.BranchRepository
import com.skillclubacademy.data.repository.CourseRepository
import com.skillclubacademy.navigation.SkillClubNavGraph
import com.skillclubacademy.ui.theme.SkillClubAcademyTheme
import dagger.hilt.android.AndroidEntryPoint
import javax.inject.Inject

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    @Inject lateinit var courseRepository: CourseRepository
    @Inject lateinit var branchRepository: BranchRepository

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            SkillClubAcademyTheme {
                val systemUiController = rememberSystemUiController()
                systemUiController.setStatusBarColor(
                    color = androidx.compose.ui.graphics.Color.Transparent,
                    darkIcons = false
                )

                Surface(modifier = Modifier.fillMaxSize()) {
                    val navController = rememberNavController()
                    SkillClubNavGraph(
                        navController = navController,
                        courseRepository = courseRepository,
                        branchRepository = branchRepository
                    )
                }
            }
        }
    }
}
