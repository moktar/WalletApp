package com.moktar.walletapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import com.moktar.walletapp.core.navigation.WalletAppRoot
import com.moktar.walletapp.core.ui.theme.WalletAppTheme
import com.moktar.walletapp.feature.home.HomeViewModel
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    private val homeViewModel: HomeViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            WalletAppTheme {
                WalletAppRoot(homeViewModel = homeViewModel)
            }
        }
    }
}
