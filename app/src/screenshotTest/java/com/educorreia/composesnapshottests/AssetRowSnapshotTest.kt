package com.educorreia.composesnapshottests

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import com.android.tools.screenshot.PreviewTest
import com.educorreia.composesnapshottests.dashboard.composables.AssetRow
import com.educorreia.composesnapshottests.data.CryptoAsset
import com.educorreia.composesnapshottests.ui.theme.ComposeSnapshotTestsTheme

@PreviewTest
@Preview(showBackground = true)
@Composable
fun AssetRowPositivePreview() {
    ComposeSnapshotTestsTheme {
        AssetRow(
            asset = CryptoAsset(
                id = "1",
                name = "Bitcoin",
                symbol = "BTC",
                price = 45000.0,
                changePercent = 2.4,
                iconColor = Color.Green
            )
        )
    }
}

@PreviewTest
@Preview(showBackground = true)
@Composable
fun AssetRowNegativePreview() {
    ComposeSnapshotTestsTheme {
        AssetRow(
            asset = CryptoAsset(
                id = "2",
                name = "Ethereum",
                symbol = "ETH",
                price = 2200.0,
                changePercent = -5.1,
                iconColor = Color.Blue
            )
        )
    }
}