package com.educorreia.composesnapshottests

import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.android.tools.screenshot.PreviewTest
import com.educorreia.composesnapshottests.dashboard.CryptoDashboardScreen
import com.educorreia.composesnapshottests.ui.theme.ComposeSnapshotTestsTheme

@PreviewTest
@Preview(showBackground = true)
@Composable
fun CryptoDashboardScreenSnapshotTest() {
    ComposeSnapshotTestsTheme() {
        CryptoDashboardScreen()
    }
}