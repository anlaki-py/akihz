package akihz.anlaki.dev.presentation

import timber.log.Timber

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.result.contract.ActivityResultContracts
import androidx.lifecycle.lifecycleScope
import akihz.anlaki.dev.data.AppUpdateDownloader
import akihz.anlaki.dev.data.UpdateDownloadStore
import akihz.anlaki.dev.presentation.notifications.UpdateNotification
import kotlinx.coroutines.launch

/** Bridges an update notification to Android's permission and package installer screens. */
class UpdateInstallActivity : ComponentActivity() {
    private var downloadId = -1L
    private lateinit var downloader: AppUpdateDownloader
    private var awaitingInstallPermission = false
    private val permissionLauncher = registerForActivityResult(
        ActivityResultContracts.StartActivityForResult()
    ) {
        awaitingInstallPermission = false
        if (downloader.canInstallPackages()) launchInstaller() else finish()
    }

    /** Verifies the download and launches the installer. */
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        downloader = AppUpdateDownloader(this)
        downloadId = intent.getLongExtra(EXTRA_DOWNLOAD_ID, -1L)
        if (downloadId < 0) {
            finish()
            return
        }
        awaitingInstallPermission = savedInstanceState?.getBoolean(AWAITING_INSTALL_PERMISSION) == true
        if (awaitingInstallPermission) return

        lifecycleScope.launch {
            val pending = UpdateDownloadStore(this@UpdateInstallActivity).load()
                ?.takeIf { it.downloadId == downloadId }
            val verified = pending != null &&
                downloader.verify(downloadId, pending.update.sha256)
            if (!verified) {
                UpdateNotification.showFailure(
                    this@UpdateInstallActivity,
                    "APK security verification failed"
                )
                finish()
            } else if (downloader.canInstallPackages()) {
                launchInstaller()
            } else {
                awaitingInstallPermission = true
                permissionLauncher.launch(downloader.installPermissionIntent())
            }
        }
    }

    /**
     * Saves whether Android Settings is already open.
     * @param outState state used if Android recreates this activity
     */
    override fun onSaveInstanceState(outState: Bundle) {
        outState.putBoolean(AWAITING_INSTALL_PERMISSION, awaitingInstallPermission)
        super.onSaveInstanceState(outState)
    }

    private fun launchInstaller() {
        runCatching {
            UpdateNotification.cancelReady(this)
            downloader.install(downloadId)
        }.onFailure {
            Timber.e(it, "Could not open APK installer")
            Toast.makeText(this, "Could not open the APK installer", Toast.LENGTH_LONG).show()
        }
        finish()
    }

    companion object {
        private const val EXTRA_DOWNLOAD_ID = "download_id"
        private const val AWAITING_INSTALL_PERMISSION = "awaiting_install_permission"

        /**
         * Creates an intent to verify and install a completed update.
         * @param context context opening this activity
         * @param downloadId system download identifier
         * @return intent for the internal update installer
         */
        internal fun createIntent(context: Context, downloadId: Long): Intent =
            Intent(context, UpdateInstallActivity::class.java).putExtra(EXTRA_DOWNLOAD_ID, downloadId)
    }
}
