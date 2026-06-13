package com.moktar.walletapp.feature.home

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.calculateEndPadding
import androidx.compose.foundation.layout.calculateStartPadding
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.moktar.walletapp.R
import com.moktar.walletapp.core.navigation.Routes
import com.moktar.walletapp.core.ui.components.BalanceCard
import com.moktar.walletapp.core.ui.components.MerchantCard
import com.moktar.walletapp.core.ui.components.PromotionCard
import com.moktar.walletapp.core.ui.components.QuickActionItem
import com.moktar.walletapp.core.ui.components.WalletBottomBar
import com.moktar.walletapp.core.ui.components.WalletTopBar
import com.moktar.walletapp.core.ui.theme.Background
import com.moktar.walletapp.core.ui.theme.HeaderRed
import com.moktar.walletapp.core.ui.theme.TextPrimary
import com.moktar.walletapp.core.ui.theme.TextSecondary
import com.moktar.walletapp.core.ui.theme.WalletAppTheme
import com.moktar.walletapp.feature.home.model.HomeDashboardUiModel
import com.moktar.walletapp.feature.home.model.MerchantUiModel
import com.moktar.walletapp.feature.home.model.PromotionUiModel
import com.moktar.walletapp.feature.home.model.QuickActionUiModel

@Composable
fun HomeRoute(
    viewModel: HomeViewModel,
    onRouteSelected: (Routes) -> Unit = {}
) {
    val uiState by viewModel.uiState.collectAsState()

    HomeScreen(
        uiState = uiState,
        onRouteSelected = onRouteSelected
    )
}

@Composable
fun HomeScreen(
    uiState: HomeUiState,
    modifier: Modifier = Modifier,
    onRouteSelected: (Routes) -> Unit = {}
) {
    Scaffold(
        modifier = modifier.fillMaxSize(),
        containerColor = Background,
        bottomBar = {
            WalletBottomBar(
                selectedRoute = Routes.Home.route,
                onItemSelected = onRouteSelected
            )
        }
    ) { innerPadding ->
        if (uiState.isLoading && uiState.dashboard == HomeDashboardUiModel.Empty) {
            LoadingContent(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
            )
        } else {
            HomeContent(
                dashboard = uiState.dashboard,
                contentPadding = innerPadding
            )
        }
    }
}

@Composable
private fun HomeContent(
    dashboard: HomeDashboardUiModel,
    contentPadding: PaddingValues,
    modifier: Modifier = Modifier
) {
    val layoutDirection = LocalLayoutDirection.current
    val horizontalPadding = 20.dp

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(Background)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(HeaderRed)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .statusBarsPadding()
                    .padding(
                        start = horizontalPadding,
                        top = 18.dp,
                        end = horizontalPadding,
                        bottom = 64.dp
                    )
            ) {
                WalletTopBar(userName = dashboard.userName)
            }

            BalanceCard(
                balance = dashboard.balance,
                rewardCoins = dashboard.rewardCoins,
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .padding(horizontal = horizontalPadding)
                    .offset(y = 56.dp)
            )
        }

        Spacer(modifier = Modifier.height(56.dp))

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(
                start = horizontalPadding + contentPadding.calculateStartPadding(layoutDirection),
                end = horizontalPadding + contentPadding.calculateEndPadding(layoutDirection),
                bottom = 16.dp + contentPadding.calculateBottomPadding()
            ),
            verticalArrangement = Arrangement.spacedBy(24.dp)
        ) {
            item {
                QuickActionSection(actions = dashboard.quickActions)
            }

            item {
                PromotionSection(promotions = dashboard.promotions)
            }

            item {
                MerchantSection(merchants = dashboard.merchants)
            }
        }
    }
}

@Composable
private fun QuickActionSection(
    actions: List<QuickActionUiModel>,
    modifier: Modifier = Modifier
) {
    val rows = actions.chunked(4)

    Column(modifier = modifier.fillMaxWidth()) {
        rows.forEachIndexed { index, rowActions ->
            if (index > 0) {
                Spacer(modifier = Modifier.height(16.dp))
            }
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                rowActions.forEach { action ->
                    QuickActionItem(
                        title = action.title,
                        iconRes = action.iconRes
                    )
                }
                repeat(4 - rowActions.size) {
                    Spacer(modifier = Modifier.weight(1f))
                }
            }
        }
    }
}

@Composable
private fun PromotionSection(
    promotions: List<PromotionUiModel>,
    modifier: Modifier = Modifier
) {
    SectionHeader(title = "Today's Promotions", action = "view all")
    Spacer(modifier = Modifier.height(12.dp))
    LazyRow(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        contentPadding = PaddingValues(end = 4.dp)
    ) {
        items(
            items = promotions,
            key = { it.id }
        ) { promotion ->
            PromotionCard(
                title = promotion.title,
                subtitle = promotion.subtitle,
                badge = promotion.badge
            )
        }
    }
}

@Composable
private fun MerchantSection(
    merchants: List<MerchantUiModel>,
    modifier: Modifier = Modifier
) {
    SectionHeader(title = "Nearby Merchant", action = "view all")
    Spacer(modifier = Modifier.height(12.dp))
    LazyRow(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        contentPadding = PaddingValues(end = 4.dp)
    ) {
        items(
            items = merchants,
            key = { it.id }
        ) { merchant ->
            MerchantCard(
                name = merchant.name,
                category = merchant.category,
                distance = merchant.distance,
                rating = merchant.rating,
                logoRes = merchant.logoRes
            )
        }
    }
}

@Composable
private fun SectionHeader(
    title: String,
    action: String,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = title,
            modifier = Modifier.weight(1f),
            color = TextPrimary,
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold
        )
        Text(
            text = action,
            color = TextSecondary,
            style = MaterialTheme.typography.labelSmall
        )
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
private fun HomeScreenPreview() {
    WalletAppTheme {
        HomeScreen(
            uiState = HomeUiState(
                isLoading = false,
                dashboard = previewDashboard
            )
        )
    }
}

private val previewDashboard = HomeDashboardUiModel(
    userName = "ARIEF WAHDAN",
    userPhone = "+8801712345678",
    balance = "৳385.00",
    rewardCoins = "Coin Reward 5.400",
    quickActions = listOf(
        QuickActionUiModel("electricity", "Electricity", R.drawable.ic_electricity),
        QuickActionUiModel("water_bill", "Water Bill", R.drawable.ic_water_bill),
        QuickActionUiModel("phone_credit", "Phone Credit", R.drawable.ic_phone_credit),
        QuickActionUiModel("internet", "Internet", R.drawable.ic_internet),
        QuickActionUiModel("e_money", "E-Money", R.drawable.ic_e_money),
        QuickActionUiModel("g_voucher", "G-Voucher", R.drawable.ic_g_voucher),
        QuickActionUiModel("netflix", "Netflix", R.drawable.ic_netflix),
        QuickActionUiModel("more", "More", R.drawable.ic_more)
    ),
    promotions = listOf(
        PromotionUiModel(
            id = "big-sale",
            title = "BIG SALE",
            subtitle = "Limited Time Offer",
            badge = "UP TO 45% OFF",
            iconRes = R.drawable.ic_food
        )
    ),
    merchants = listOf(
        MerchantUiModel(
            id = "kfc",
            name = "KFC",
            category = "Fast Food",
            distance = "1.2 km",
            rating = "4.8",
            logoRes = R.drawable.ic_kfc
        ),
        MerchantUiModel(
            id = "burger-king",
            name = "Burger King",
            category = "Fast Food",
            distance = "0.9 km",
            rating = "4.6",
            logoRes = R.drawable.ic_burger_king
        ),
        MerchantUiModel(
            id = "pizza-hut",
            name = "Pizza Hut",
            category = "Fast Food",
            distance = "1.5 km",
            rating = "4.7",
            logoRes = R.drawable.ic_pizza_hut
        )
    )
)
