package com.example.teekids.ui.navigation

import androidx.compose.runtime.*
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.teekids.ui.screens.home.HomeScreen
import com.example.teekids.ui.screens.profile.Profile
import com.example.teekids.ui.screens.profile.ProfileScreen
import com.example.teekids.ui.screens.quiz.QuizScreen
import com.example.teekids.ui.screens.results.ResultsScreen
import com.example.teekids.ui.screens.splash.SplashScreen
import com.example.teekids.ui.screens.topics.TopicsScreen

sealed class Screen(val route: String) {
    object Splash : Screen("splash")
    object Profile : Screen("profile")
    object Home : Screen("home/{grade}/{name}") {
        fun createRoute(grade: Int, name: String) = "home/$grade/$name"
    }
    object Quiz : Screen("quiz/{grade}/{name}/{subject}/{topic}") {
        fun createRoute(grade: Int, name: String, subject: String, topic: String) =
            "quiz/$grade/$name/$subject/$topic"
    }
    object Results : Screen("results/{grade}/{name}/{subject}/{topic}/{score}/{total}") {
        fun createRoute(grade: Int, name: String, subject: String, topic: String, score: Int, total: Int) =
            "results/$grade/$name/$subject/$topic/$score/$total"
    }
    object Topics : Screen("topics/{grade}/{name}/{subject}") {
        fun createRoute(grade: Int, name: String, subject: String) = "topics/$grade/$name/$subject"
    }
}

@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = Screen.Splash.route) {
        composable(Screen.Splash.route) {
            SplashScreen(onFinished = {
                navController.navigate(Screen.Profile.route) {
                    popUpTo(Screen.Splash.route) { inclusive = true }
                }
            })
        }
        composable(Screen.Profile.route) {
            ProfileScreen(onProfileSelected = { profile ->
                navController.navigate(Screen.Home.createRoute(profile.grade, profile.name))
            })
        }
        composable(Screen.Home.route) { backStackEntry ->
            val grade = backStackEntry.arguments?.getString("grade")?.toIntOrNull() ?: 2
            val name = backStackEntry.arguments?.getString("name") ?: ""
            HomeScreen(grade = grade, name = name, onSubjectClick = { })
        }

        composable(Screen.Home.route) { backStackEntry ->
            val grade = backStackEntry.arguments?.getString("grade")?.toIntOrNull() ?: 2
            val name = backStackEntry.arguments?.getString("name") ?: ""
            HomeScreen(grade = grade, name = name, onSubjectClick = { subject ->
                navController.navigate(Screen.Topics.createRoute(grade, name, subject.name))
            })
        }

        composable(Screen.Topics.route) { backStackEntry ->
            val grade = backStackEntry.arguments?.getString("grade")?.toIntOrNull() ?: 2
            val name = backStackEntry.arguments?.getString("name") ?: ""
            val subject = backStackEntry.arguments?.getString("subject") ?: ""
            TopicsScreen(
                subjectName = subject,
                grade = grade,
                onBack = { navController.popBackStack() },
                onTopicClick = { topic ->
                    navController.navigate(Screen.Quiz.createRoute(grade, name, subject, topic.title))
                }
            )
        }

        composable(Screen.Quiz.route) { backStackEntry ->
            val grade = backStackEntry.arguments?.getString("grade")?.toIntOrNull() ?: 2
            val name = backStackEntry.arguments?.getString("name") ?: ""
            val subject = backStackEntry.arguments?.getString("subject") ?: ""
            val topic = backStackEntry.arguments?.getString("topic") ?: ""
            QuizScreen(
                subjectName = subject,
                topic = topic,
                grade = grade,
                name = name,
                onBack = { navController.popBackStack() },
                onFinished = { score, total ->
                    navController.navigate(
                        Screen.Results.createRoute(grade, name, subject, topic, score, total)
                    )
                }
            )
        }
        composable(Screen.Results.route) { backStackEntry ->
            val grade = backStackEntry.arguments?.getString("grade")?.toIntOrNull() ?: 2
            val name = backStackEntry.arguments?.getString("name") ?: ""
            val subject = backStackEntry.arguments?.getString("subject") ?: ""
            val topic = backStackEntry.arguments?.getString("topic") ?: ""
            val score = backStackEntry.arguments?.getString("score")?.toIntOrNull() ?: 0
            val total = backStackEntry.arguments?.getString("total")?.toIntOrNull() ?: 0
            ResultsScreen(
                subjectName = subject,
                topicName = topic,
                score = score,
                total = total,
                grade = grade,
                name = name,
                onHome = {
                    navController.navigate(Screen.Home.createRoute(grade, name)) {
                        popUpTo(Screen.Home.route) { inclusive = true }
                    }
                },
                onRetry = { navController.popBackStack() }
            )
        }
        composable(Screen.Quiz.route) { backStackEntry ->
            val grade = backStackEntry.arguments?.getString("grade")?.toIntOrNull() ?: 2
            val name = backStackEntry.arguments?.getString("name") ?: ""
            val subject = backStackEntry.arguments?.getString("subject") ?: ""
            val topic = backStackEntry.arguments?.getString("topic") ?: ""
            QuizScreen(
                subjectName = subject,
                topic = topic,
                grade = grade,
                name = name,
                onBack = { navController.popBackStack() },
                onFinished = { score, total ->
                    navController.navigate(
                        Screen.Results.createRoute(grade, name, subject, topic, score, total)
                    )
                }
            )
        }
    }
}