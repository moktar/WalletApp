package com.moktar.walletapp.core.navigation

sealed class Routes(val route: String) {

    data object Home : Routes("home")

    data object Merchant : Routes("merchant")

    data object Scan : Routes("scan")

    data object History : Routes("history")

    data object Profile : Routes("profile")
}
