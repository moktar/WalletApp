package com.moktar.walletapp.data.model

data class Transaction(
    val id: String,
    val counterpartyName: String,
    val type: String,
    val date: String,
    val amount: Double,
    val isIncome: Boolean,
    val status: String,
    val icon: Int
)
