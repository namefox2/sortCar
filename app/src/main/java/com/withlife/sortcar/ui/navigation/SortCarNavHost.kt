package com.withlife.sortcar.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.withlife.sortcar.ui.screen.QuoteInputScreen
import com.withlife.sortcar.ui.screen.QuoteResultScreen

object Routes {
    const val QUOTE_INPUT = "quote_input"
    const val QUOTE_RESULT = "quote_result"
}

@Composable
fun SortCarNavHost() {
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = Routes.QUOTE_INPUT) {
        composable(Routes.QUOTE_INPUT) {
            QuoteInputScreen(
                onRequestQuote = { navController.navigate(Routes.QUOTE_RESULT) },
            )
        }
        composable(Routes.QUOTE_RESULT) {
            QuoteResultScreen(
                onBack = { navController.popBackStack() },
            )
        }
    }
}
