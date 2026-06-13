package com.moktar.walletapp.feature.home

import com.moktar.walletapp.feature.home.model.HomeDashboardUiModel

data class HomeUiState(
    val isLoading: Boolean = true,
    val dashboard: HomeDashboardUiModel = HomeDashboardUiModel.Empty
)
