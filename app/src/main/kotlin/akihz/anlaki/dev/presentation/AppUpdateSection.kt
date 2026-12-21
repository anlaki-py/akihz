package akihz.anlaki.dev.presentation

import timber.log.Timber

import android.app.DownloadManager
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.NewReleases
import androidx.compose.material.icons.filled.SystemUpdate
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.platform.LocalContext
import akihz.anlaki.dev.data.AppUpdateDownloader
import akihz.anlaki.dev.data.GitHubUpdateRepository
import akihz.anlaki.dev.data.PendingUpdateDownload
import akihz.anlaki.dev.data.PreferencesHelper
import akihz.anlaki.dev.data.UpdateDownloadStore
import akihz.anlaki.dev.domain.update.AppUpdate
import akihz.anlaki.dev.domain.update.UpdateAvailability
import akihz.anlaki.dev.domain.update.resolveUpdateAvailability
import akihz.anlaki.dev.presentation.components.PreferenceGroupScope
import akihz.anlaki.dev.presentation.components.PreferenceTemplate
import akihz.anlaki.dev.presentation.notifications.UpdateAvailableNotification
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlin.math.roundToInt

/**
 * Adds automatic checks, channel selection, and the in-app update action.
 *
 * @param currentVersionCode installed application version code
 * @param autoCheckRequest changes when an update notification requests a fresh check
 */
@Composable
fun PreferenceGroupScope.AppUpdateSection(currentVersionCode: Long, autoCheckRequest: Int = 0) {
    val context = LocalContext.current
    val repository = remember { GitHubUpdateRepository() }
    val downloader = remember { AppUpdateDownloader(context) }
    val downloadStore = remember { UpdateDownloadStore(context) }
    val scope = rememberCoroutineScope()
    var channel by remember { mutableStateOf(PreferencesHelper.updateChannel) }
    var showChannels by remember { mutableStateOf(false) }
    var availableUpdate by remember { mutableStateOf<AppUpdate?>(null) }
    var pendingDownload by remember { mutableStateOf(downloadStore.load()) }
    var readyDownloadId by remember { mutableLongStateOf(-1L) }
    var message by remember { mutableStateOf<String?>(null) }
    var statusText by remember {
        mutableStateOf(
            pendingDownload?.let { "Restoring update download…" }
                ?: PreferencesHelper.latestAvailableVersionName
                    .takeIf { PreferencesHelper.latestAvailableVersionCode > currentVersionCode }
                    ?.let { "Version $it is available" }
        )
    }
    val downloadInProgress = pendingDownload?.let { it.downloadId != readyDownloadId } == true

    /**
     * Starts a system download for the given update.
     * @param update release to download
     */
    fun enqueueUpdate(update: AppUpdate) {
        if (downloadInProgress) return
        runCatching { downloader.enqueue(update) }
            .onSuccess {
                pendingDownload = PendingUpdateDownload(it, update)
                availableUpdate = null
                statusText = "Starting download…"
                UpdateAvailableNotification.cancel(context)
            }
            .onFailure {
                Timber.e(it, "Could not start update download")
                statusText = "Download failed"
                message = it.message ?: "Unable to start the download"
            }
    }

    /** Checks the repo for the latest release on the current channel. */
    fun checkForUpdate() {
        statusText = "Checking for updates…"
        scope.launch {
            runCatching { repository.findLatest(channel) }
                .onSuccess { update ->
                    when (
                        resolveUpdateAvailability(
                            currentVersionCode = currentVersionCode,
                            latestVersionCode = update.versionCode,
                            channel = channel
                        )
                    ) {
                        UpdateAvailability.Available -> {
                            availableUpdate = update
                            statusText = "Version ${update.versionName} is available"
                            PreferencesHelper.latestAvailableVersionCode = update.versionCode
                            PreferencesHelper.latestAvailableVersionName = update.versionName
                            PreferencesHelper.lastUpdateCheckAt = System.currentTimeMillis()
                        }
                        UpdateAvailability.AheadOfStable -> {
                            statusText = "You're ahead of stable; the next stable will install normally"
                            PreferencesHelper.clearAvailableUpdate()
                            PreferencesHelper.lastUpdateCheckAt = System.currentTimeMillis()
                            UpdateAvailableNotification.cancel(context)
                        }
                        UpdateAvailability.UpToDate -> {
                            statusText = "You're up to date"
                            PreferencesHelper.clearAvailableUpdate()
                            PreferencesHelper.lastUpdateCheckAt = System.currentTimeMillis()
                            UpdateAvailableNotification.cancel(context)
                        }
                    }
                }
                .onFailure {
                    if (it is CancellationException) throw it
                    Timber.e(it, "Update check failed")
                    statusText = "Update check failed"
                    message = it.message ?: "Unable to check for updates"
                }
        }
    }

    LaunchedEffect(autoCheckRequest) {
        if (autoCheckRequest > 0 && !downloadInProgress) checkForUpdate()
    }

    AutomaticUpdateCheckPreference()
    PreferenceTemplate(
        title = "Update channel",
        description = channel.label,
        icon = Icons.Default.NewReleases,
        onClick = { showChannels = true }
    )
    PreferenceTemplate(
        title = "Check for updates",
        description = statusText,
        icon = Icons.Default.SystemUpdate,
        onClick = if (downloadInProgress) null else ::checkForUpdate
    )

    pendingDownload?.takeIf { it.downloadId == readyDownloadId }?.let { ready ->
        PreferenceTemplate(
            title = "Install update",
            description = "akiHz ${ready.update.versionName}",
            icon = Icons.Default.SystemUpdate,
            onClick = { context.startActivity(UpdateInstallActivity.createIntent(context, ready.downloadId)) }
        )
    }

    UpdateDownloadMonitor(
        pendingDownload = pendingDownload,
        downloader = downloader,
        onProgress = { statusText = "Downloading… $it%" },
        onReady = { downloadId ->
            readyDownloadId = downloadId
            statusText = null
        },
        onError = {
            downloadStore.clear()
            statusText = "Download failed"
            message = it
            pendingDownload = null
        }
    )

    if (showChannels) {
        UpdateChannelDialog(
            selected = channel,
            onSelect = {
                channel = it
                PreferencesHelper.updateChannel = it
                statusText = null
                showChannels = false
            },
            onDismiss = { showChannels = false }
        )
    }
    availableUpdate?.let { update ->
        AlertDialog(
            onDismissRequest = { availableUpdate = null },
            title = { Text("Update available") },
            text = { Text("Download and install akiHz ${update.versionName}?") },
            confirmButton = {
                TextButton(onClick = { enqueueUpdate(update) }) { Text("Download") }
            },
            dismissButton = {
                TextButton(onClick = { availableUpdate = null }) { Text("Not now") }
            }
        )
    }
    message?.let { text ->
        AlertDialog(
            onDismissRequest = { message = null },
            title = { Text("App update") },
            text = { Text(text) },
            confirmButton = {
                TextButton(onClick = { message = null }) { Text("OK") }
            }
        )
    }
}

@Composable
private fun UpdateDownloadMonitor(
    pendingDownload: PendingUpdateDownload?,
    downloader: AppUpdateDownloader,
    onProgress: (Int) -> Unit,
    onReady: (Long) -> Unit,
    onError: (String) -> Unit
) {
    LaunchedEffect(pendingDownload) {
        val (downloadId, update) = pendingDownload ?: return@LaunchedEffect
        while (true) {
            val status = downloader.status(downloadId)
                ?: return@LaunchedEffect onError("The system download was removed")
            when (status.state) {
                DownloadManager.STATUS_SUCCESSFUL -> {
                    if (downloader.verify(downloadId, update.sha256)) onReady(downloadId)
                    else onError("The downloaded APK failed its security check")
                    return@LaunchedEffect
                }
                DownloadManager.STATUS_FAILED -> {
                    onError("Android Download Manager failed (${status.reason})")
                    return@LaunchedEffect
                }
                else -> if (status.totalBytes > 0) {
                    onProgress(
                        (status.downloadedBytes * 100.0 / status.totalBytes).roundToInt()
                    )
                }
            }
            delay(500)
        }
    }
}
