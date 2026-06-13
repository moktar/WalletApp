package com.moktar.walletapp.feature.profile

import com.moktar.walletapp.data.model.User

data class ProfileUiState(
    val user: User? = null,
    val isLoading: Boolean = false
)
