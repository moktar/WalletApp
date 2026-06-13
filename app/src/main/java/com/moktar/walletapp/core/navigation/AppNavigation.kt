package com.moktar.walletapp.core.navigation

import androidx.compose.runtime.Composable
import com.moktar.walletapp.feature.home.HomeRoute
import com.moktar.walletapp.feature.home.HomeViewModel

@Composable
fun WalletAppRoot(
    homeViewModel: HomeViewModel,
    onRouteSelected: (Routes) -> Unit = {}
) {
    HomeRoute(
        viewModel = homeViewModel,
        onRouteSelected = onRouteSelected
    )
}
