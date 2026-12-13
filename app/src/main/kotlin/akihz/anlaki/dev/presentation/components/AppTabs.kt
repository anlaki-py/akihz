package akihz.anlaki.dev.presentation.components

import akihz.anlaki.dev.presentation.theme.AkihzColors
import android.os.Build
import akihz.anlaki.dev.data.glass.NavbarGlassSettings
import akihz.anlaki.dev.presentation.glass.rememberGlassBackdrop
import akihz.anlaki.dev.presentation.glass.recordGlassBackdrop
import androidx.activity.compose.PredictiveBackHandler
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.PagerState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Settings
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.setValue
import androidx.compose.runtime.snapshotFlow
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.platform.LocalHapticFeedback
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.CoroutineStart
import kotlinx.coroutines.Job
import kotlinx.coroutines.launch

/** Root tabs that share one navigation entry and keep their selected page during back previews. */
internal enum class AppTab(val label: String, val icon: ImageVector) {
    Home("Home", Icons.Default.Home), Settings("Settings", Icons.Default.Settings)
}

/**
 * Displays the root [pagerState] and floating navigation as one previewable page.
 *
 * When [allowBackToHome] is true and the Settings tab is active, predictive back
 * previews and returns to Home. On the Home tab the handler stays disabled so
 * Android runs its native back-to-home launcher animation.
 *
 * @param pagerState shared Home/Settings pager state
 * @param glassSettings navbar appearance
 * @param allowBackToHome whether root back gestures should return from Settings to Home
 * @param content renders each tab beneath the navigation bar
 */
@Composable
internal fun AppTabs(
    pagerState: PagerState,
    glassSettings: NavbarGlassSettings = NavbarGlassSettings(),
    allowBackToHome: Boolean = true,
    content: @Composable (AppTab) -> Unit
) {
    val backdrop = if (glassSettings.enabled && Build.VERSION.SDK_INT >= 33) rememberGlassBackdrop() else null
    val scope = rememberCoroutineScope()
    val haptics = LocalHapticFeedback.current
    val currentAllowBackToHome by rememberUpdatedState(allowBackToHome)
    var cancelReturnJob by remember { mutableStateOf<Job?>(null) }
    var predictiveBackInProgress by remember { mutableStateOf(false) }
    val canPredictBackToHome = allowBackToHome &&
        (pagerState.currentPage != AppTab.Home.ordinal || predictiveBackInProgress)

    PredictiveBackHandler(enabled = canPredictBackToHome) { backEvents ->
        cancelReturnJob?.let {
            cancelReturnJob = null
            it.cancel()
        }
        predictiveBackInProgress = true
        var gestureCompleted = false
        var handoffToCancelJob = false
        try {
            backEvents.collect { event ->
                val clamped = event.progress.coerceIn(0f, 1f)
                // PagerState requires pageOffsetFraction within -0.5f..0.5f, so cross the
                // midpoint by switching anchor page from Settings to Home.
                if (clamped <= 0.5f) {
                    pagerState.scrollToPage(AppTab.Settings.ordinal, -clamped)
                } else {
                    pagerState.scrollToPage(AppTab.Home.ordinal, 1f - clamped)
                }
            }
            gestureCompleted = true
            pagerState.animateScrollToPage(AppTab.Home.ordinal)
        } catch (error: CancellationException) {
            if (!gestureCompleted && currentAllowBackToHome) {
                handoffToCancelJob = true
                lateinit var job: Job
                job = scope.launch(start = CoroutineStart.LAZY) {
                    try {
                        pagerState.animateScrollToPage(AppTab.Settings.ordinal)
                    } finally {
                        if (cancelReturnJob === job) {
                            cancelReturnJob = null
                            predictiveBackInProgress = false
                        }
                    }
                }
                cancelReturnJob = job
                job.start()
            }
            throw error
        } finally {
            if (!handoffToCancelJob) {
                predictiveBackInProgress = false
            }
        }
    }

    LaunchedEffect(pagerState) {
        var lastPage = pagerState.currentPage
        snapshotFlow { pagerState.currentPage to predictiveBackInProgress }.collect { (page, inBack) ->
            if (!inBack && page != lastPage) {
                lastPage = page
                haptics.performHapticFeedback(HapticFeedbackType.LongPress)
            }
        }
    }
    Box(Modifier.fillMaxSize()) {
        HorizontalPager(state = pagerState, modifier = Modifier.fillMaxSize().then(
            if (backdrop != null) Modifier.recordGlassBackdrop(backdrop, AkihzColors.pageContainer) else Modifier
        )) { index ->
            content(AppTab.entries[index])
        }
        FloatingBottomBar(
            items = AppTab.entries.mapIndexed { index, tab ->
                FloatingNavigationItem(
                    label = tab.label,
                    icon = tab.icon,
                    onClick = {
                        cancelReturnJob?.let {
                            cancelReturnJob = null
                            it.cancel()
                            predictiveBackInProgress = false
                        }
                        scope.launch { pagerState.animateScrollToPage(index) }
                    }
                )
            },
            selectedIndex = pagerState.currentPage,
            glassSettings = glassSettings,
            backdrop = backdrop,
            modifier = Modifier.align(Alignment.BottomCenter)
        )
    }
}
