package com.moktar.walletapp.feature.history

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.calculateEndPadding
import androidx.compose.foundation.layout.calculateStartPadding
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.moktar.walletapp.R
import com.moktar.walletapp.core.navigation.Routes
import com.moktar.walletapp.core.ui.components.TransactionCard
import com.moktar.walletapp.core.ui.components.WalletBottomBar
import com.moktar.walletapp.core.ui.components.WalletListHeader
import com.moktar.walletapp.core.ui.theme.ListBackground
import com.moktar.walletapp.core.ui.theme.WalletAppTheme
import com.moktar.walletapp.feature.history.model.TransactionUiModel

@Composable
fun HistoryRoute(
    viewModel: HistoryViewModel,
    onRouteSelected: (Routes) -> Unit = {}
) {
    val uiState by viewModel.uiState.collectAsState()

    HistoryScreen(
        uiState = uiState,
        onSearchQueryChange = viewModel::onSearchQueryChange,
        onRouteSelected = onRouteSelected
    )
}

@Composable
fun HistoryScreen(
    uiState: HistoryUiState,
    modifier: Modifier = Modifier,
    onSearchQueryChange: (String) -> Unit = {},
    onRouteSelected: (Routes) -> Unit = {}
) {
    Scaffold(
        modifier = modifier.fillMaxSize(),
        containerColor = ListBackground,
        bottomBar = {
            WalletBottomBar(
                selectedRoute = Routes.History.route,
                onItemSelected = onRouteSelected
            )
        }
    ) { innerPadding ->
        if (uiState.isLoading && uiState.transactions.isEmpty()) {
            LoadingContent(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
            )
        } else {
            HistoryContent(
                uiState = uiState,
                onSearchQueryChange = onSearchQueryChange,
                contentPadding = innerPadding
            )
        }
    }
}

@Composable
private fun HistoryContent(
    uiState: HistoryUiState,
    onSearchQueryChange: (String) -> Unit,
    contentPadding: PaddingValues,
    modifier: Modifier = Modifier
) {
    val layoutDirection = LocalLayoutDirection.current

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .background(ListBackground),
        contentPadding = PaddingValues(
            start = contentPadding.calculateStartPadding(layoutDirection),
            end = contentPadding.calculateEndPadding(layoutDirection),
            bottom = 16.dp + contentPadding.calculateBottomPadding()
        ),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        item {
            WalletListHeader(
                title = "Transaction History",
                searchPlaceholder = "Search",
                query = uiState.searchQuery,
                onQueryChange = onSearchQueryChange
            )
        }

        items(
            items = uiState.filteredTransactions,
            key = { it.id }
        ) { transaction ->
            TransactionCard(
                counterpartyName = transaction.counterpartyName,
                type = transaction.type,
                date = transaction.date,
                amount = transaction.amount,
                isIncome = transaction.isIncome,
                status = transaction.status,
                iconRes = transaction.iconRes,
                modifier = Modifier.padding(horizontal = 20.dp)
            )
        }
    }
}

@Composable
private fun LoadingContent(
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier,
        contentAlignment = Alignment.Center
    ) {
        CircularProgressIndicator()
    }
}

@Preview(showBackground = true, widthDp = 360, heightDp = 800)
@Composable
private fun HistoryScreenPreview() {
    WalletAppTheme {
        HistoryScreen(
            uiState = HistoryUiState(
                isLoading = false,
                transactions = previewTransactions
            )
        )
    }
}

private val previewTransactions = listOf(
    TransactionUiModel(
        id = "txn-001",
        counterpartyName = "Junaedi",
        type = "QR Payment",
        date = "5 Jul 2023",
        amount = "-৳75.000",
        isIncome = false,
        status = "Success",
        iconRes = R.drawable.ic_qr_payment
    ),
    TransactionUiModel(
        id = "txn-002",
        counterpartyName = "Junaedi",
        type = "Bank Transfer",
        date = "5 Jul 2023",
        amount = "-৳75.000",
        isIncome = false,
        status = "Success",
        iconRes = R.drawable.ic_bank_transfer
    ),
    TransactionUiModel(
        id = "txn-003",
        counterpartyName = "Junaedi",
        type = "Top Up",
        date = "5 Jul 2023",
        amount = "+৳345.000",
        isIncome = true,
        status = "Success",
        iconRes = R.drawable.ic_top_up
    ),
    TransactionUiModel(
        id = "txn-004",
        counterpartyName = "Junaedi",
        type = "Sent to Friend",
        date = "5 Jul 2023",
        amount = "-৳75.000",
        isIncome = false,
        status = "Success",
        iconRes = R.drawable.ic_sent_friend
    )
)
