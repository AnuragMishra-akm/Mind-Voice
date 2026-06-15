package com.example.mindvoice.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.example.mindvoice.MindVoiceApp
import com.example.mindvoice.presentation.home.HomeScreen
import com.example.mindvoice.presentation.home.HomeViewModel
import com.example.mindvoice.presentation.home.VoiceToTextParser
import com.example.mindvoice.presentation.history.HistoryScreen
import com.example.mindvoice.presentation.history.HistoryViewModel
import com.example.mindvoice.presentation.detail.DetailScreen
import com.example.mindvoice.presentation.detail.DetailViewModel
import com.example.mindvoice.domain.usecase.*

sealed class Screen(val route: String) {
    object Home : Screen("home")
    object History : Screen("history")
    object Detail : Screen("detail/{entryId}") {
        fun createRoute(entryId: Long) = "detail/$entryId"
    }
}

@Composable
fun NavGraph(
    navController: NavHostController,
    voiceToTextParser: VoiceToTextParser
) {
    val context = LocalContext.current
    val app = context.applicationContext as MindVoiceApp
    val repository = app.repository

    NavHost(
        navController = navController,
        startDestination = Screen.Home.route
    ) {
        composable(Screen.Home.route) {
            val viewModel: HomeViewModel = viewModel(
                factory = HomeViewModel.Factory(
                    AnalyzeJournalUseCase(repository),
                    SaveJournalUseCase(repository)
                )
            )
            HomeScreen(
                viewModel = viewModel,
                voiceToTextParser = voiceToTextParser,
                onNavigateToResult = {
                    val entryId = viewModel.state.value.savedEntryId
                    if (entryId != null) {
                        navController.navigate(Screen.Detail.createRoute(entryId))
                        viewModel.resetAnalysis()
                    }
                },
                onNavigateToHistory = {
                    navController.navigate(Screen.History.route)
                }
            )
        }

        composable(Screen.History.route) {
            val viewModel: HistoryViewModel = viewModel(
                factory = HistoryViewModel.Factory(
                    GetJournalHistoryUseCase(repository)
                )
            )
            HistoryScreen(
                viewModel = viewModel,
                onEntryClick = { entryId ->
                    navController.navigate(Screen.Detail.createRoute(entryId))
                }
            )
        }

        composable(
            route = Screen.Detail.route,
            arguments = listOf(navArgument("entryId") { type = NavType.LongType })
        ) { backStackEntry ->
            val entryId = backStackEntry.arguments?.getLong("entryId") ?: return@composable
            val viewModel: DetailViewModel = viewModel(
                factory = DetailViewModel.Factory(
                    GetJournalByIdUseCase(repository),
                    entryId
                )
            )
            DetailScreen(
                viewModel = viewModel,
                onBack = { navController.popBackStack() }
            )
        }
    }
}