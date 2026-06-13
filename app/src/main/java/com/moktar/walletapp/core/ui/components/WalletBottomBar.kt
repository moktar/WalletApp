package com.moktar.walletapp.core.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.moktar.walletapp.R
import com.moktar.walletapp.core.navigation.BottomNavItem
import com.moktar.walletapp.core.navigation.Routes
import com.moktar.walletapp.core.navigation.walletBottomNavItems
import com.moktar.walletapp.core.ui.theme.BorderLight
import com.moktar.walletapp.core.ui.theme.PrimaryRed
import com.moktar.walletapp.core.ui.theme.TextMuted
import com.moktar.walletapp.core.ui.theme.TextSecondary
import com.moktar.walletapp.core.ui.theme.WalletAppTheme
import com.moktar.walletapp.core.ui.theme.White

@Composable
fun WalletBottomBar(
    selectedRoute: String,
    items: List<BottomNavItem> = walletBottomNavItems,
    onItemSelected: (Routes) -> Unit = {}
) {
    val regularItems = items.filter { it.route != Routes.Scan }
    val scanItem = items.first { it.route == Routes.Scan }

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .navigationBarsPadding()
    ) {
        Surface(
            modifier = Modifier.fillMaxWidth(),
            color = White,
            shadowElevation = 8.dp
        ) {
            Column {
                HorizontalDivider(color = BorderLight, thickness = 1.dp)
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(64.dp)
                        .padding(horizontal = 4.dp),
                    horizontalArrangement = Arrangement.SpaceAround,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    regularItems.take(2).forEach { item ->
                        BottomNavEntry(
                            item = item,
                            selected = selectedRoute == item.route.route,
                            onClick = { onItemSelected(item.route) }
                        )
                    }

                    Spacer(modifier = Modifier.width(72.dp))

                    regularItems.drop(2).forEach { item ->
                        BottomNavEntry(
                            item = item,
                            selected = selectedRoute == item.route.route,
                            onClick = { onItemSelected(item.route) }
                        )
                    }
                }
            }
        }

        ScanFab(
            modifier = Modifier
                .align(Alignment.TopCenter)
                .offset(y = (-22).dp),
            selected = selectedRoute == scanItem.route.route,
            onClick = { onItemSelected(scanItem.route) }
        )
    }
}

@Composable
private fun BottomNavEntry(
    item: BottomNavItem,
    selected: Boolean,
    onClick: () -> Unit
) {
    Column(
        modifier = Modifier
            .width(64.dp)
            .clickable(onClick = onClick)
            .padding(vertical = 6.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        if (selected) {
            Box(
                modifier = Modifier
                    .width(24.dp)
                    .height(3.dp)
                    .background(PrimaryRed)
            )
        } else {
            Spacer(modifier = Modifier.height(3.dp))
        }
        Spacer(modifier = Modifier.height(4.dp))
        Icon(
            painter = painterResource(id = item.iconRes),
            contentDescription = item.label,
            tint = if (selected) PrimaryRed else TextMuted,
            modifier = Modifier.size(22.dp)
        )
        Spacer(modifier = Modifier.height(2.dp))
        Text(
            text = item.label,
            color = if (selected) PrimaryRed else TextSecondary,
            style = MaterialTheme.typography.labelSmall,
            fontWeight = if (selected) FontWeight.SemiBold else FontWeight.Normal
        )
    }
}

@Composable
private fun ScanFab(
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .size(72.dp)
            .clip(CircleShape)
            .background(PrimaryRed)
            .clickable(onClick = onClick),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Icon(
            painter = painterResource(id = R.drawable.ic_scan),
            contentDescription = "Scan",
            tint = White,
            modifier = Modifier.size(24.dp)
        )
        Text(
            text = "SCAN",
            color = White,
            style = MaterialTheme.typography.labelSmall,
            fontWeight = FontWeight.Bold
        )
    }
}

@Preview(showBackground = true)
@Composable
fun WalletBottomBarPreview() {
    WalletAppTheme {
        WalletBottomBar(selectedRoute = Routes.Home.route)
    }
}
