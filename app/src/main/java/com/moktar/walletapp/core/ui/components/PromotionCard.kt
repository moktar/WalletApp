package com.moktar.walletapp.core.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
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
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.moktar.walletapp.core.ui.theme.PrimaryRed
import com.moktar.walletapp.core.ui.theme.PrimaryRedDark
import com.moktar.walletapp.core.ui.theme.WarningOrange
import com.moktar.walletapp.core.ui.theme.WalletAppTheme
import com.moktar.walletapp.core.ui.theme.White

@Composable
fun PromotionCard(
    title: String,
    subtitle: String,
    badge: String,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier
            .width(300.dp)
            .height(140.dp),
        shape = RoundedCornerShape(12.dp),
        color = PrimaryRed
    ) {
        Box(modifier = Modifier.fillMaxSize()) {
            Box(
                modifier = Modifier
                    .size(120.dp)
                    .offset(x = (-20).dp, y = 20.dp)
                    .rotate(-18f)
                    .background(WarningOrange)
            )
            Box(
                modifier = Modifier
                    .size(80.dp)
                    .align(Alignment.TopEnd)
                    .offset(x = 10.dp, y = (-10).dp)
                    .rotate(25f)
                    .background(Color(0xFF1A1A1A))
            )
            Box(
                modifier = Modifier
                    .size(60.dp)
                    .align(Alignment.BottomStart)
                    .offset(x = 180.dp, y = (-10).dp)
                    .rotate(12f)
                    .background(PrimaryRedDark)
            )

            Column(
                modifier = Modifier
                    .align(Alignment.CenterStart)
                    .padding(start = 20.dp)
            ) {
                Text(
                    text = title.uppercase(),
                    color = White,
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Black,
                    letterSpacing = 1.sp
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = subtitle.uppercase(),
                    color = White.copy(alpha = 0.9f),
                    style = MaterialTheme.typography.labelMedium,
                    fontWeight = FontWeight.SemiBold
                )
                Spacer(modifier = Modifier.height(10.dp))
                Surface(
                    shape = RoundedCornerShape(4.dp),
                    color = White
                ) {
                    Text(
                        text = badge,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                        color = PrimaryRed,
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PromotionCardPreview() {
    WalletAppTheme {
        Box(modifier = Modifier.padding(16.dp)) {
            PromotionCard(
                title = "Up to 50% Off",
                subtitle = "On your first bill payment",
                badge = "LIMITED TIME"
            )
        }
    }
}
