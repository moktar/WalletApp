package com.moktar.walletapp.core.navigation

import com.moktar.walletapp.R

data class BottomNavItem(
    val route: Routes,
    val label: String,
    val iconRes: Int
)

val walletBottomNavItems = listOf(
    BottomNavItem(
        route = Routes.Home,
        label = "Home",
        iconRes = R.drawable.ic_home
    ),
    BottomNavItem(
        route = Routes.Merchant,
        label = "Merchant",
        iconRes = R.drawable.ic_store
    ),
    BottomNavItem(
        route = Routes.Scan,
        label = "Scan",
        iconRes = R.drawable.ic_scan
    ),
    BottomNavItem(
        route = Routes.History,
        label = "History",
        iconRes = R.drawable.ic_history
    ),
    BottomNavItem(
        route = Routes.Profile,
        label = "Profile",
        iconRes = R.drawable.ic_profile
    )
)
