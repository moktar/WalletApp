package com.moktar.walletapp.feature.history

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.moktar.walletapp.data.repository.WalletRepository
import com.moktar.walletapp.feature.history.model.TransactionUiModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.util.Locale
import javax.inject.Inject

@HiltViewModel
class HistoryViewModel @Inject constructor(
    private val repository: WalletRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(HistoryUiState())

    val uiState = _uiState.asStateFlow()

    init {
        loadData()
    }

    fun onSearchQueryChange(query: String) {
        _uiState.update { it.copy(searchQuery = query) }
    }

    private fun loadData() {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true) }

            val transactions = repository.getTransactions().map { transaction ->
                TransactionUiModel(
                    id = transaction.id,
                    counterpartyName = transaction.counterpartyName,
                    type = transaction.type,
                    date = transaction.date,
                    amount = formatAmount(transaction.amount, transaction.isIncome),
                    isIncome = transaction.isIncome,
                    status = transaction.status,
                    iconRes = transaction.icon
                )
            }

            _uiState.update {
                it.copy(
                    isLoading = false,
                    transactions = transactions
                )
            }
        }
    }

    private fun formatAmount(amount: Double, isIncome: Boolean): String {
        val prefix = if (isIncome) "+" else "-"
        val formatted = formatWithDotSeparator(amount)
        return "$prefix৳$formatted"
    }

    private fun formatWithDotSeparator(amount: Double): String {
        val raw = String.format(Locale.US, "%.0f", amount)
        return if (raw.length > 3) {
            raw.dropLast(3) + "." + raw.takeLast(3)
        } else {
            raw
        }
    }
}
