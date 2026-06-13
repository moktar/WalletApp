package com.moktar.walletapp.core.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.moktar.walletapp.core.ui.theme.ExpenseRed
import com.moktar.walletapp.core.ui.theme.IncomeBlue
import com.moktar.walletapp.core.ui.theme.SuccessGreen
import com.moktar.walletapp.core.ui.theme.TextPrimary
import com.moktar.walletapp.core.ui.theme.TextSecondary
import com.moktar.walletapp.core.ui.theme.WalletAppTheme
import com.moktar.walletapp.core.ui.theme.White
import com.moktar.walletapp.data.datasource.MockData

@Composable
fun TransactionCard(
    counterpartyName: String,
    type: String,
    date: String,
    amount: String,
    isIncome: Boolean,
    status: String,
    iconRes: Int,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        color = White,
        shadowElevation = 2.dp
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Image(
                painter = painterResource(id = iconRes),
                contentDescription = type,
                modifier = Modifier.size(36.dp)
            )

            Spacer(modifier = Modifier.width(14.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = counterpartyName,
                    color = TextPrimary,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = type,
                    color = TextSecondary,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    style = MaterialTheme.typography.bodySmall
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = date,
                    color = TextSecondary.copy(alpha = 0.7f),
                    style = MaterialTheme.typography.labelSmall
                )
            }

            Column(horizontalAlignment = Alignment.End) {
                Text(
                    text = amount,
                    color = if (isIncome) IncomeBlue else ExpenseRed,
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = status,
                    color = SuccessGreen,
                    style = MaterialTheme.typography.labelSmall,
                    fontWeight = FontWeight.SemiBold
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun TransactionCardPreview() {
    val transaction = MockData.transactions[0]
    WalletAppTheme {
        TransactionCard(
            counterpartyName = transaction.counterpartyName,
            type = transaction.type,
            date = transaction.date,
            amount = if (transaction.isIncome) "+ Rp ${transaction.amount}" else "- Rp ${transaction.amount}",
            isIncome = transaction.isIncome,
            status = transaction.status,
            iconRes = transaction.icon,
            modifier = Modifier.padding(16.dp)
        )
    }
}
