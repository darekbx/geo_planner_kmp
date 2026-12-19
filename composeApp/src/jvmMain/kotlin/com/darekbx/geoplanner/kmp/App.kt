package com.darekbx.geoplanner.kmp

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.darekbx.geoplanner.kmp.map.GeoTrackerMapScreen
import com.darekbx.geoplanner.kmp.theme.AppTheme

/**
 * 1. Build RMP: export JAVA_HOME=/var/home/darek/.jdks/jbr-21.0.11 && ./gradlew clean packageRpm
 * 2. Open dir: cd /var/home/darek/development/geo_planner_kmp/composeApp/build/compose/binaries/main/rpm
 * 3. Install: sudo rpm-ostree install --uninstall GeoPlanner ./GeoPlanner-1.0.1-1.x86_64.rpm
 * 4. Reboot
 */
@Composable
@Preview
fun App() {
    AppTheme {
        Column(
            modifier = Modifier
                .background(MaterialTheme.colorScheme.primaryContainer)
                .safeContentPadding()
                .fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            GeoTrackerMapScreen.Content()
        }
    }
}
