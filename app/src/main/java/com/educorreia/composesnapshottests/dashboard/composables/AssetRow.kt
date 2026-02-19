package com.educorreia.composesnapshottests.dashboard.composables

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.educorreia.composesnapshottests.data.CryptoAsset
import com.educorreia.composesnapshottests.data.sampleAssets
import com.educorreia.composesnapshottests.ui.theme.ComposeSnapshotTestsTheme

@Composable
fun AssetRow(
    asset: CryptoAsset,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(48.dp)
                .clip(CircleShape)
                .background(asset.iconColor.copy(alpha = 0.2f)),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = asset.symbol.first().toString(),
                fontWeight = FontWeight.Bold,
                color = asset.iconColor
            )
        }

        Spacer(modifier = Modifier.width(16.dp))

        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = asset.name,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold
            )
            Text(
                text = asset.symbol,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }

        Column(horizontalAlignment = Alignment.End) {
            Text(
                text = "$${"%,.2f".format(asset.price)}",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )

            val isPositive = asset.changePercent >= 0
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    imageVector = if (isPositive) Icons.Default.KeyboardArrowUp
                                  else Icons.Default.KeyboardArrowDown,
                    contentDescription = null,
                    tint = if (isPositive) Color(0xFF4CAF50) else Color(0xFFE53935),
                    modifier = Modifier.size(14.dp)
                )
                Text(
                    text = "${kotlin.math.abs(asset.changePercent)}%",
                    style = MaterialTheme.typography.labelSmall,
                    color = if (isPositive) Color(0xFF4CAF50) else Color(0xFFE53935)
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun AssetRowPreview() {
    ComposeSnapshotTestsTheme {
        AssetRow(
            asset = sampleAssets[0]
        )
    }
}