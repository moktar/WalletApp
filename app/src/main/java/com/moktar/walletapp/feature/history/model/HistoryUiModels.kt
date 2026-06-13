package com.moktar.walletapp.feature.history.model

data class TransactionUiModel(
    val id: String,
    val counterpartyName: String,
    val type: String,
    val date: String,
    val amount: String,
    val isIncome: Boolean,
    val status: String,
    val iconRes: Int
)
