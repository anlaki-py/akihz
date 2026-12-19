@file:OptIn(ExperimentalMaterial3ExpressiveApi::class)

package akihz.anlaki.dev.presentation

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.Icon
import androidx.compose.material3.LoadingIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import akihz.anlaki.dev.BuildConfig
import akihz.anlaki.dev.data.HomeDebugSettings
import akihz.anlaki.dev.domain.TileRateSelection
import akihz.anlaki.dev.presentation.components.HomeGroupOuterCornerRadius
import akihz.anlaki.dev.presentation.components.PageContentShape
import akihz.anlaki.dev.presentation.components.RefreshRateButton
import akihz.anlaki.dev.presentation.components.TileInclusionButton
import akihz.anlaki.dev.presentation.theme.LocalCuteDinoEnabled
import kotlin.math.abs

/**
 * Shows detected refresh rates and lets the user select one.
 *
 * @param supportedRates refresh rates supported by the current display
 * @param currentRate currently active refresh rate, highlighted in the list
 * @param excludedTileRates rates excluded from Quick Settings tile cycling
 * @param isLoading whether Shizuku or refresh-rate data is still initializing
 * @param onRateSelected called when the user picks a refresh rate
 * @param onTileRateIncludedChanged called when a rate's tile inclusion changes
 * @param debugSettings adjustable home-screen presentation values
 * @param modifier layout modifier supplied by the parent screen
 */
@Composable
fun RefreshRateScreen(
    supportedRates: List<Float>,
    currentRate: Float?,
    excludedTileRates: Set<Float>,
    isLoading: Boolean,
    accessIssue: AccessIssue? = null,
    onRetryAccess: () -> Unit = {},
    onOpenShizuku: () -> Unit = {},
    onUseRoot: () -> Unit = {},
    onRateSelected: (Float) -> Unit,
    onTileRateIncludedChanged: (Float, Boolean) -> Unit,
    debugSettings: HomeDebugSettings,
    modifier: Modifier = Modifier
) {
    val statusBarHeight = WindowInsets.statusBars.asPaddingValues().calculateTopPadding()
    val displayedRates = if (debugSettings.showFakeRefreshRates) {
        HomeDebugSettings.previewRates(supportedRates)
    } else {
        supportedRates
    }
    if (accessIssue != null && displayedRates.isEmpty()) {
        HomeStateContainer(modifier, statusBarHeight) {
            AccessIssueState(
                issue = accessIssue,
                onRetryAccess = onRetryAccess,
                onOpenShizuku = onOpenShizuku,
                onUseRoot = onUseRoot
            )
        }
    } else if (isLoading && displayedRates.isEmpty()) {
        HomeStateContainer(modifier, statusBarHeight) {
            LoadingState()
        }
    } else if (displayedRates.isEmpty()) {
        HomeStateContainer(modifier, statusBarHeight) {
            EmptyState()
        }
    } else {
        val includedCount = TileRateSelection.includedRates(supportedRates, excludedTileRates).size
        val rateRows = displayedRates.map { hz ->
            val isSupported = supportedRates.any { abs(hz - it) < 0.01f }
            RateRow(
                hz = hz,
                isSupported = isSupported,
                isSelected = isSupported && currentRate?.let { abs(hz - it) < 1f } == true,
                isTileIncluded = TileRateSelection.isIncluded(hz, excludedTileRates)
            )
        }
        val rowSpacing = debugSettings.buttonSpacingDp.dp
        val tileWidth = (debugSettings.buttonHeightDp * 0.5f).coerceIn(56f, 96f).dp
        Column(
            modifier = modifier
                .fillMaxSize()
                .padding(start = 16.dp, top = statusBarHeight + 16.dp, end = 16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            HomeTitle()
            Spacer(modifier = Modifier.height(16.dp))
            Box(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
                    .clip(PageContentShape)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .verticalScroll(rememberScrollState()),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(debugSettings.buttonWidthPercent / 100f),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Column(
                            modifier = Modifier
                                .weight(1f)
                                .clip(RoundedCornerShape(HomeGroupOuterCornerRadius)),
                            verticalArrangement = Arrangement.spacedBy(rowSpacing)
                        ) {
                            rateRows.forEach { row ->
                                RefreshRateButton(
                                    hz = row.hz,
                                    isSelected = row.isSelected,
                                    onClick = { if (row.isSupported) onRateSelected(row.hz) },
                                    fontSizeSp = debugSettings.hzTextSizeSp,
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(debugSettings.buttonHeightDp.dp)
                                )
                            }
                        }
                        Column(
                            modifier = Modifier
                                .width(tileWidth)
                                .clip(RoundedCornerShape(HomeGroupOuterCornerRadius)),
                            verticalArrangement = Arrangement.spacedBy(rowSpacing)
                        ) {
                            rateRows.forEach { row ->
                                TileInclusionButton(
                                    checked = row.isTileIncluded,
                                    enabled = row.isSupported &&
                                        (!row.isTileIncluded || includedCount > 1),
                                    contentDescription =
                                        "Include ${row.hz.toInt()} Hz in Quick Settings tile",
                                    onToggle = {
                                        onTileRateIncludedChanged(row.hz, !row.isTileIncluded)
                                    },
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(debugSettings.buttonHeightDp.dp)
                                )
                            }
                        }
                    }
                    Spacer(modifier = Modifier.height(150.dp))
                }
            }
        }
    }
}

/** One refresh-rate row shared by the rate buttons and the tile toggles. */
private data class RateRow(
    val hz: Float,
    val isSupported: Boolean,
    val isSelected: Boolean,
    val isTileIncluded: Boolean
)

@Composable
private fun HomeStateContainer(
    modifier: Modifier,
    statusBarHeight: androidx.compose.ui.unit.Dp,
    content: @Composable () -> Unit
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp)
            .padding(top = statusBarHeight, bottom = 134.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        HomeTitle()
        Spacer(modifier = Modifier.height(16.dp))
        content()
    }
}

@Composable
private fun HomeTitle() {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.Center,
        verticalAlignment = Alignment.Bottom
    ) {
        Text(
            text = "akiHz",
            style = MaterialTheme.typography.displayMediumEmphasized,
            fontWeight = if (LocalCuteDinoEnabled.current) FontWeight.Normal else null,
            color = MaterialTheme.colorScheme.onBackground,
            modifier = Modifier.alignByBaseline()
        )
        Spacer(modifier = Modifier.width(6.dp))
        Text(
            text = "v${BuildConfig.VERSION_NAME}",
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.alignByBaseline()
        )
    }
}

@Composable
private fun LoadingState() {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        LoadingIndicator()
    }
}

@Composable
private fun AccessIssueState(
    issue: AccessIssue,
    onRetryAccess: () -> Unit,
    onOpenShizuku: () -> Unit,
    onUseRoot: () -> Unit
) {
    val (title, description, primaryLabel, primaryAction) = when (issue) {
        AccessIssue.ShizukuNotInstalled -> Quad(
            "Shizuku is not installed",
            "Install Shizuku to change refresh rates without root, or use root access on a rooted device.",
            "Get Shizuku",
            onOpenShizuku
        )
        AccessIssue.ShizukuNotRunning -> Quad(
            "Shizuku is not running",
            "Open Shizuku and start the service, then return here and tap Check again. You can also use root access.",
            "Open Shizuku",
            onOpenShizuku
        )
        AccessIssue.PermissionDenied -> Quad(
            "Shizuku permission denied",
            "akiHz needs Shizuku permission to change your display refresh rate.",
            "Grant permission",
            onRetryAccess
        )
        is AccessIssue.ServiceError -> Quad(
            "Could not connect to Shizuku",
            issue.message,
            "Try again",
            onRetryAccess
        )
    }

    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Icon(
                imageVector = Icons.Default.Warning,
                contentDescription = null,
                modifier = Modifier.size(48.dp),
                tint = MaterialTheme.colorScheme.error
            )
            Text(
                text = title,
                style = MaterialTheme.typography.titleLarge,
                color = MaterialTheme.colorScheme.onBackground,
                textAlign = TextAlign.Center
            )
            Text(
                text = description,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                textAlign = TextAlign.Center
            )
            Spacer(modifier = Modifier.height(4.dp))
            Button(
                onClick = primaryAction,
                modifier = Modifier.fillMaxWidth(0.75f)
            ) {
                Text(primaryLabel)
            }
            if (issue == AccessIssue.ShizukuNotInstalled || issue == AccessIssue.ShizukuNotRunning) {
                FilledTonalButton(
                    onClick = onRetryAccess,
                    modifier = Modifier.fillMaxWidth(0.75f)
                ) {
                    Text("Check again")
                }
                OutlinedButton(
                    onClick = onUseRoot,
                    modifier = Modifier.fillMaxWidth(0.75f)
                ) {
                    Text("Use root instead")
                }
            }
        }
    }
}

private data class Quad<A, B, C, D>(val first: A, val second: B, val third: C, val fourth: D)

@Composable
private fun EmptyState() {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Icon(
                imageVector = Icons.Default.Warning,
                contentDescription = null,
                modifier = Modifier.size(48.dp),
                tint = MaterialTheme.colorScheme.error
            )
            Text(
                text = "No supported refresh rates detected",
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.error,
                textAlign = TextAlign.Center
            )
            Text(
                text = "Make sure Shizuku is running and granted",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                textAlign = TextAlign.Center
            )
        }
    }
}
