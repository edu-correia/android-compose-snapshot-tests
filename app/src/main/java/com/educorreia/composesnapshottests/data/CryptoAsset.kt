package com.educorreia.composesnapshottests.data

import androidx.compose.ui.graphics.Color

data class CryptoAsset(
    val id: String,
    val name: String,
    val symbol: String,
    val price: Double,
    val changePercent: Double,
    val iconColor: Color
)

val sampleAssets = listOf(
    CryptoAsset("1", "Bitcoin", "BTC", 43250.00, 2.5, Color(0xFFF7931A)),
    CryptoAsset("2", "Ethereum", "ETH", 2250.00, -1.2, Color(0xFF627EEA)),
    CryptoAsset("3", "Solana", "SOL", 98.50, 5.7, Color(0xFF14F195)),
    CryptoAsset("4", "Cardano", "ADA", 0.55, 0.8, Color(0xFF0033AD)),
)