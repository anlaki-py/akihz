package akihz.anlaki.dev.presentation

import android.Manifest
import android.app.Application
import android.app.DownloadManager
import android.content.ComponentName
import android.content.pm.ActivityInfo
import androidx.activity.ComponentActivity
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.hasText
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import akihz.anlaki.dev.data.AppUpdateDownloader
import akihz.anlaki.dev.data.DownloadStatus
import akihz.anlaki.dev.data.PreferencesHelper
import akihz.anlaki.dev.data.UpdateDownloadStore
import akihz.anlaki.dev.domain.update.AppUpdate
import akihz.anlaki.dev.presentation.components.PreferenceGroup
import akihz.anlaki.dev.presentation.theme.AnlakiTheme
import io.mockk.coEvery
import io.mockk.mockkConstructor
import io.mockk.unmockkConstructor
import org.junit.Assert.assertEquals
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.RuntimeEnvironment
import org.robolectric.Shadows.shadowOf
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [35], application = Application::class)
class AppUpdateSectionTest {
    @get:Rule
    val compose = createAndroidComposeRule<ComponentActivity>()

    @Test
    fun installerCanReceiveTheResultFromAndroidSettings() {
        val app = RuntimeEnvironment.getApplication()
        val activity = app.packageManager.getActivityInfo(ComponentName(app, UpdateInstallActivity::class.java), 0)

        assertEquals(0, activity.flags and ActivityInfo.FLAG_NO_HISTORY)
    }

    @Test
    fun verifiedDownloadCanBeInstalledFromSettingsWithNotificationsDenied() {
        val app = RuntimeEnvironment.getApplication()
        shadowOf(app).denyPermissions(Manifest.permission.POST_NOTIFICATIONS)
        PreferencesHelper.init(app)
        val update = AppUpdate("1.2.3", 123L, "update.apk", "https://example.com/update.apk", "a".repeat(64))
        val downloadId = 42L
        val store = UpdateDownloadStore(app)
        store.save(downloadId, update)
        mockkConstructor(AppUpdateDownloader::class)
        try {
            coEvery { anyConstructed<AppUpdateDownloader>().status(downloadId) } returns
                DownloadStatus(DownloadManager.STATUS_SUCCESSFUL, 100L, 100L, 0)
            coEvery { anyConstructed<AppUpdateDownloader>().verify(downloadId, update.sha256) } returns true

            compose.setContent {
                AnlakiTheme(dynamicColor = false) {
                    PreferenceGroup(heading = "Updates") {
                        AppUpdateSection(currentVersionCode = 122L)
                    }
                }
            }
            compose.waitUntil(5_000) {
                compose.onAllNodes(hasText("Install update")).fetchSemanticsNodes().size == 1
            }
            compose.onNodeWithText("Install update").assertIsDisplayed().performClick()

            assertEquals(
                ComponentName(app, UpdateInstallActivity::class.java),
                shadowOf(compose.activity).nextStartedActivity?.component
            )
        } finally {
            unmockkConstructor(AppUpdateDownloader::class)
            store.clear()
        }
    }
}
