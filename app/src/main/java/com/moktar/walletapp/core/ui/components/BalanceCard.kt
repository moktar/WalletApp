package com.moktar.walletapp.core.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.moktar.walletapp.R
import com.moktar.walletapp.core.ui.theme.BorderLight
import com.moktar.walletapp.core.ui.theme.TextPrimary
import com.moktar.walletapp.core.ui.theme.TextSecondary
import com.moktar.walletapp.core.ui.theme.White
import androidx.compose.ui.tooling.preview.Preview
import com.moktar.walletapp.core.ui.theme.WalletAppTheme

@Composable
fun BalanceCard(
    balance: String,
    rewardCoins: String,
    modifier: Modifier = Modifier,
    onTopUpClick: () -> Unit = {},
    onSendClick: () -> Unit = {}
) {
    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        color = White,
        shadowElevation = 6.dp
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 20.dp, vertical = 18.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "Balance",
                    color = TextSecondary,
                    style = MaterialTheme.typography.bodySmall
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = balance,
                    color = TextPrimary,
                    style = MaterialTheme.typography.headlineMedium,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = rewardCoins,
                    color = TextSecondary,
                    style = MaterialTheme.typography.labelSmall
                )
            }

            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                BalanceActionButton(
                    label = "Top Up",
                    iconRes = R.drawable.ic_top_up,
                    onClick = onTopUpClick
                )
                BalanceActionButton(
                    label = "Send",
                    iconRes = R.drawable.ic_send,
                    onClick = onSendClick
                )
            }
        }
    }
}

@Composable
private fun BalanceActionButton(
    label: String,
    iconRes: Int,
    onClick: () -> Unit
) {
    Surface(
        onClick = onClick,
        shape = RoundedCornerShape(8.dp),
        color = White,
        border = BorderStroke(1.dp, BorderLight)
    ) {
        Column(
            modifier = Modifier
                .width(64.dp)
                .padding(vertical = 10.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Icon(
                painter = painterResource(id = iconRes),
                contentDescription = label,
                tint = TextSecondary,
                modifier = Modifier.size(22.dp)
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = label,
                color = TextSecondary,
                style = MaterialTheme.typography.labelSmall
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun BalanceCardPreview() {
    WalletAppTheme {
        BalanceCard(
            balance = "$385.00",
            rewardCoins = "5,400 Coins",
            modifier = Modifier.padding(16.dp)
        )
    }
}
