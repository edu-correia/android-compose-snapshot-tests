package com.educorreia.composesnapshottests.dashboard

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.material3.HorizontalDivider
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.educorreia.composesnapshottests.dashboard.composables.AssetRow
import com.educorreia.composesnapshottests.dashboard.composables.BalanceCard
import com.educorreia.composesnapshottests.dashboard.composables.DashboardTopBar
import com.educorreia.composesnapshottests.data.CryptoAsset
import com.educorreia.composesnapshottests.data.sampleAssets
import com.educorreia.composesnapshottests.ui.theme.ComposeSnapshotTestsTheme

@Composable
fun CryptoDashboardScreen(
    assets: List<CryptoAsset> = sampleAssets
) {
    Scaffold(
        containerColor = MaterialTheme.colorScheme.background
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues),
            contentPadding = PaddingValues(bottom = 24.dp)
        ) {
            item {
                DashboardTopBar(userName = "John")
                Spacer(modifier = Modifier.height(16.dp))
            }

            item {
                BalanceCard(totalBalance = 45598.50)
                Spacer(modifier = Modifier.height(32.dp))
            }

            item {
                Text(
                    text = "Your Assets",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
                )
            }

            items(assets) { asset ->
                AssetRow(asset = asset)
                HorizontalDivider(
                    modifier = Modifier.padding(horizontal = 16.dp),
                    thickness = DividerDefaults.Thickness,
                    color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f)
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun CryptoDashboardScreenPreview() {
    ComposeSnapshotTestsTheme {
        CryptoDashboardScreen()
    }
}