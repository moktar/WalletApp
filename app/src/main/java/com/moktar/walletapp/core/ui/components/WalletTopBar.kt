package com.moktar.walletapp.core.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.moktar.walletapp.R
import com.moktar.walletapp.core.ui.theme.PrimaryRed
import com.moktar.walletapp.core.ui.theme.WalletAppTheme
import com.moktar.walletapp.core.ui.theme.White
import com.moktar.walletapp.data.datasource.MockData

@Composable
fun WalletTopBar(
    userName: String,
    modifier: Modifier = Modifier,
    onGetRewardClick: () -> Unit = {},
    onNotificationClick: () -> Unit = {}
) {
    Row(
        modifier = modifier,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = userName.ifBlank { "WALLET USER" }.uppercase(),
            modifier = Modifier.weight(1f),
            color = White,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold
        )

        Surface(
            onClick = onGetRewardClick,
            shape = RoundedCornerShape(20.dp),
            color = White
        ) {
            Text(
                text = "Get Reward",
                modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp),
                color = PrimaryRed,
                style = MaterialTheme.typography.labelMedium,
                fontWeight = FontWeight.SemiBold
            )
        }

        Spacer(modifier = Modifier.width(10.dp))

        IconButton(
            onClick = onNotificationClick,
            modifier = Modifier
                .size(40.dp)
                .clip(CircleShape)
                .background(White)
        ) {
            Icon(
                painter = painterResource(id = R.drawable.ic_bell),
                contentDescription = "Notifications",
                tint = PrimaryRed,
                modifier = Modifier.size(20.dp)
            )
        }
    }
}

@Preview
@Composable
private fun WalletTopBarPreview() {
    WalletAppTheme {
        WalletTopBar(
            userName = MockData.user.name,
            modifier = Modifier
                .fillMaxWidth()
                .background(PrimaryRed)
                .padding(16.dp)
        )
    }
}
