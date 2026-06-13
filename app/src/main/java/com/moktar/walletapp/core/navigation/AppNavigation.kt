package com.moktar.walletapp.core.navigation

import androidx.compose.runtime.Composable
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.moktar.walletapp.feature.history.HistoryRoute
import com.moktar.walletapp.feature.home.HomeRoute
import com.moktar.walletapp.feature.mearchant.MerchantRoute
import com.moktar.walletapp.feature.profile.ProfileRoute
import com.moktar.walletapp.feature.scan.ScanRoute

@Composable
fun WalletAppRoot() {
    val navController = rememberNavController()

    val onRouteSelected: (Routes) -> Unit = { route ->
        navController.navigate(route.route) {
            popUpTo(navController.graph.findStartDestination().id) {
                saveState = true
            }
            launchSingleTop = true
            restoreState = true
        }
    }

    NavHost(
        navController = navController,
        startDestination = Routes.Home.route
    ) {
        composable(Routes.Home.route) {
            HomeRoute(
                viewModel = hiltViewModel(),
                onRouteSelected = onRouteSelected
            )
        }

        composable(Routes.Merchant.route) {
            MerchantRoute(
                onRouteSelected = onRouteSelected
            )
        }

        composable(Routes.Scan.route) {
            ScanRoute(
                onRouteSelected = onRouteSelected
            )
        }

        composable(Routes.History.route) {
            HistoryRoute(
                viewModel = hiltViewModel(),
                onRouteSelected = onRouteSelected
            )
        }

        composable(Routes.Profile.route) {
            ProfileRoute(
                viewModel = hiltViewModel(),
                onRouteSelected = onRouteSelected
            )
        }
    }
}
