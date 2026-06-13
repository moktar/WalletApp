package com.moktar.walletapp.data.model

data class User(
    val name: String,
    val email: String,
    val phone: String,
    val balance: Double,
    val rewardCoin: Int
)