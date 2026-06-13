package com.moktar.walletapp.feature.profile

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.moktar.walletapp.R
import com.moktar.walletapp.core.navigation.Routes
import com.moktar.walletapp.core.ui.components.SettingItem
import com.moktar.walletapp.core.ui.components.WalletBottomBar
import com.moktar.walletapp.core.ui.theme.BorderLight
import com.moktar.walletapp.core.ui.theme.HeaderRed
import com.moktar.walletapp.core.ui.theme.SuccessGreen
import com.moktar.walletapp.core.ui.theme.WalletAppTheme
import com.moktar.walletapp.data.model.User

@Composable
fun ProfileRoute(
    viewModel: ProfileViewModel,
    onRouteSelected: (Routes) -> Unit = {}
) {
    val uiState by viewModel.uiState.collectAsState()

    ProfileScreen(
        uiState = uiState,
        onRouteSelected = onRouteSelected,
        onLogoutClick = { viewModel.logout() }
    )
}

@Composable
fun ProfileScreen(
    uiState: ProfileUiState,
    modifier: Modifier = Modifier,
    onRouteSelected: (Routes) -> Unit = {},
    onLogoutClick: () -> Unit = {}
) {
    Scaffold(
        modifier = modifier.fillMaxSize(),
        bottomBar = {
            WalletBottomBar(
                selectedRoute = Routes.Profile.route,
                onItemSelected = onRouteSelected
            )
        }
    ) { innerPadding ->
        val layoutDirection = LocalLayoutDirection.current
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(
                    start = innerPadding.calculateStartPadding(layoutDirection),
                    end = innerPadding.calculateEndPadding(layoutDirection),
                    bottom = innerPadding.calculateBottomPadding()
                )
                .verticalScroll(rememberScrollState())
                .background(Color.White)
        ) {
            ProfileHeader(user = uiState.user)

            Spacer(modifier = Modifier.height(24.dp))

            ProfileSection(title = "Account & Security") {
                SettingItem(title = "Account Settings")
                HorizontalDivider(modifier = Modifier.padding(horizontal = 20.dp), color = BorderLight)
                SettingItem(title = "Refferal")
                HorizontalDivider(modifier = Modifier.padding(horizontal = 20.dp), color = BorderLight)
                SettingItem(title = "Coin & Reward")
                HorizontalDivider(modifier = Modifier.padding(horizontal = 20.dp), color = BorderLight)
                SettingItem(title = "My Voucher")
            }

            Spacer(modifier = Modifier.height(24.dp))

            ProfileSection(title = "General") {
                SettingItem(title = "Terms & Conditions")
                HorizontalDivider(modifier = Modifier.padding(horizontal = 20.dp), color = BorderLight)
                SettingItem(title = "Privacy Policy")
                HorizontalDivider(modifier = Modifier.padding(horizontal = 20.dp), color = BorderLight)
                SettingItem(title = "Customer Services")
            }

            Spacer(modifier = Modifier.height(32.dp))

            OutlinedButton(
                onClick = onLogoutClick,
                modifier = Modifier
                    .padding(horizontal = 20.dp)
                    .width(150.dp),
                shape = RoundedCornerShape(8.dp),
                colors = ButtonDefaults.outlinedButtonColors(
                    contentColor = Color.Black
                ),
                border = BorderLight.let { androidx.compose.foundation.BorderStroke(1.dp, it) }
            ) {
                // Simplified logout icon as I don't have Icons.Default.PowerSettingsNew
                Text(
                    text = "⏻",
                    style = MaterialTheme.typography.bodyLarge,
                    modifier = Modifier.padding(end = 8.dp)
                )
                Text(
                    text = "Logout",
                    style = MaterialTheme.typography.bodyLarge.copy(
                        fontWeight = FontWeight.Medium
                    )
                )
            }

            Spacer(modifier = Modifier.height(32.dp))
        }
    }
}

@Composable
private fun ProfileHeader(
    user: User?,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .background(HeaderRed)
            .statusBarsPadding()
            .padding(top = 18.dp, bottom = 30.dp, start = 20.dp, end = 20.dp)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {
            Image(
                painter = painterResource(id = R.drawable.ic_profile),
                contentDescription = null,
                modifier = Modifier
                    .size(80.dp)
                    .clip(CircleShape)
                    .border(2.dp, Color.White.copy(alpha = 0.5f), CircleShape)
            )

            Spacer(modifier = Modifier.width(20.dp))

            Column {
                Text(
                    text = user?.name ?: "ARIEF WAHDAN ALFHAT",
                    style = MaterialTheme.typography.titleLarge.copy(
                        fontWeight = FontWeight.Bold,
                        color = Color.White,
                        fontSize = 20.sp
                    )
                )
                Text(
                    text = user?.email ?: "Wahdanalhat@gmail.com",
                    style = MaterialTheme.typography.bodyMedium.copy(
                        color = Color.White.copy(alpha = 0.8f)
                    )
                )
                Text(
                    text = user?.phone ?: "081221447884",
                    style = MaterialTheme.typography.bodyMedium.copy(
                        color = Color.White.copy(alpha = 0.8f)
                    )
                )

                Spacer(modifier = Modifier.height(8.dp))

                Row(
                    modifier = Modifier
                        .clip(RoundedCornerShape(20.dp))
                        .background(Color.White)
                        .padding(horizontal = 12.dp, vertical = 4.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    // Simplified checkmark as I don't have Icons.Default.CheckCircle
                    Text(
                        text = "✓",
                        color = SuccessGreen,
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(end = 4.dp)
                    )
                    Text(
                        text = "Verified account",
                        style = MaterialTheme.typography.labelMedium.copy(
                            color = SuccessGreen,
                            fontWeight = FontWeight.Medium
                        )
                    )
                }
            }
        }
    }
}

@Composable
private fun ProfileSection(
    title: String,
    content: @Composable ColumnScope.() -> Unit
) {
    Column {
        Text(
            text = title,
            style = MaterialTheme.typography.titleMedium.copy(
                fontWeight = FontWeight.Bold
            ),
            modifier = Modifier.padding(horizontal = 20.dp, vertical = 8.dp)
        )
        Column {
            content()
        }
    }
}

private typealias ColumnScope = androidx.compose.foundation.layout.ColumnScope

@Preview(showBackground = true)
@Composable
private fun ProfileScreenPreview() {
    WalletAppTheme {
        ProfileScreen(
            uiState = ProfileUiState(
                user = User(
                    name = "ARIEF WAHDAN ALFHAT",
                    email = "Wahdanalhat@gmail.com",
                    phone = "081221447884",
                    balance = 385.00,
                    rewardCoin = 5400
                )
            )
        )
    }
}
