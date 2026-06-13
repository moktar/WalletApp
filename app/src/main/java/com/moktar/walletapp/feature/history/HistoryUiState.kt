package com.moktar.walletapp.feature.history

import com.moktar.walletapp.feature.history.model.TransactionUiModel

data class HistoryUiState(
    val isLoading: Boolean = false,
    val searchQuery: String = "",
    val transactions: List<TransactionUiModel> = emptyList()
) {
    val filteredTransactions: List<TransactionUiModel>
        get() = if (searchQuery.isBlank()) {
            transactions
        } else {
            val query = searchQuery.trim().lowercase()
            transactions.filter { transaction ->
                transaction.counterpartyName.lowercase().contains(query) ||
                    transaction.type.lowercase().contains(query)
            }
        }
}
