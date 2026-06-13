package com.moktar.walletapp.feature.home.model

data class HomeDashboardUiModel(
    val userName: String,
    val userPhone: String,
    val balance: String,
    val rewardCoins: String,
    val quickActions: List<QuickActionUiModel>,
    val promotions: List<PromotionUiModel>,
    val merchants: List<MerchantUiModel>
) {
    companion object {
        val Empty = HomeDashboardUiModel(
            userName = "",
            userPhone = "",
            balance = "",
            rewardCoins = "",
            quickActions = emptyList(),
            promotions = emptyList(),
            merchants = emptyList()
        )
    }
}

data class QuickActionUiModel(
    val id: String,
    val title: String,
    val iconRes: Int
)

data class PromotionUiModel(
    val id: String,
    val title: String,
    val subtitle: String,
    val badge: String,
    val iconRes: Int
)

data class MerchantUiModel(
    val id: String,
    val name: String,
    val category: String,
    val distance: String,
    val rating: String,
    val logoRes: Int
)
