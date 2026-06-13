package com.moktar.walletapp.feature.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.moktar.walletapp.data.repository.WalletRepository
import com.moktar.walletapp.feature.home.model.HomeDashboardUiModel
import com.moktar.walletapp.feature.home.model.MerchantUiModel
import com.moktar.walletapp.feature.home.model.PromotionUiModel
import com.moktar.walletapp.feature.home.model.QuickActionUiModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.util.Locale
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val repository: WalletRepository
) : ViewModel() {

    private val _uiState =
        MutableStateFlow(HomeUiState())

    val uiState = _uiState.asStateFlow()

    init {
        loadData()
    }

    private fun loadData() {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true) }

            val user = repository.getUser()
            val services = repository.getServices()
            val promotions = repository.getPromotions()
            val merchants = repository.getMerchants()

            _uiState.update {
                it.copy(
                    isLoading = false,
                    dashboard = HomeDashboardUiModel(
                        userName = user.name,
                        userPhone = user.phone,
                        balance = String.format(Locale.US, "৳%.2f", user.balance),
                        rewardCoins = "Coin Reward ${formatRewardCoins(user.rewardCoin)}",
                        quickActions = services.map { service ->
                            QuickActionUiModel(
                                id = service.id,
                                title = service.title,
                                iconRes = service.icon
                            )
                        },
                        promotions = promotions.map { promotion ->
                            PromotionUiModel(
                                id = promotion.id,
                                title = promotion.title,
                                subtitle = promotion.subtitle,
                                badge = promotion.badge,
                                iconRes = promotion.image
                            )
                        },
                        merchants = merchants.map { merchant ->
                            MerchantUiModel(
                                id = merchant.id,
                                name = merchant.name,
                                category = merchant.category,
                                distance = merchant.distance,
                                rating = String.format(Locale.US, "%.1f", merchant.rating),
                                logoRes = merchant.logo
                            )
                        }
                    )
                )
            }
        }
    }

    private fun formatRewardCoins(coins: Int): String {
        val raw = coins.toString()
        return if (raw.length > 3) {
            raw.dropLast(3) + "." + raw.takeLast(3)
        } else {
            raw
        }
    }
}
