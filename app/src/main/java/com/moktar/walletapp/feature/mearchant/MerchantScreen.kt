package com.moktar.walletapp.feature.mearchant

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.moktar.walletapp.core.navigation.Routes
import com.moktar.walletapp.core.ui.components.WalletBottomBar

@Composable
fun MerchantRoute(
    onRouteSelected: (Routes) -> Unit = {}
) {
    MerchantScreen(onRouteSelected = onRouteSelected)
}

@Composable
fun MerchantScreen(
    onRouteSelected: (Routes) -> Unit = {}
) {
    Scaffold(
        bottomBar = {
            WalletBottomBar(
                selectedRoute = Routes.Merchant.route,
                onItemSelected = onRouteSelected
            )
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentAlignment = Alignment.Center
        ) {
            Text(text = "Merchant Screen - Coming Soon")
        }
    }
}
