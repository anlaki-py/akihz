package akihz.anlaki.dev.data

import android.app.Application
import akihz.anlaki.dev.domain.update.UpdateChannel
import kotlinx.coroutines.runBlocking
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertThrows
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [33], application = Application::class)
class GitHubUpdateRepositoryTest {
    @Test
    fun stableCheckFindsTheStableReleaseEvenWhenBetasFillTheReleaseList() = runTest {
        val betaPage = List(20) { """{"draft":false,"prerelease":true}""" }
            .joinToString(prefix = "[", postfix = "]")
        val repository = repository(releaseList = betaPage)

        val update = repository.findLatest(UpdateChannel.Stable)

        assertEquals("1.2.3", update.versionName)
        assertEquals(APK_NAME, update.apkName)
        assertEquals(123L, update.versionCode)
    }

    @Test
    fun prereleaseCheckAcceptsStableWhenItHeadsTheReleaseList() = runTest {
        val repository = repository(releaseList = "[$STABLE_RELEASE]", latestStable = null)

        assertEquals("1.2.3", repository.findLatest(UpdateChannel.Prerelease).versionName)
    }

    @Test
    fun missingStableReleaseHasAnActionableError() {
        val repository = repository(releaseList = "[]", latestStable = null)

        val error = assertThrows(IllegalStateException::class.java) {
            runBlocking { repository.findLatest(UpdateChannel.Stable) }
        }

        assertEquals("No stable release is available", error.message)
    }

    private fun repository(
        releaseList: String,
        latestStable: String? = STABLE_RELEASE
    ) = GitHubUpdateRepository(
        request = { url ->
            when (url.substringAfterLast('/')) {
                "latest" -> latestStable ?: throw UpdateHttpException(404)
                "releases?per_page=20" -> releaseList
                "release-metadata.json" -> """
                    {
                      "packageName":"akihz.anlaki.dev",
                      "versionName":"1.2.3",
                      "versionCode":123,
                      "assets":[{"file":"$APK_NAME","sha256":"${"a".repeat(64)}"}]
                    }
                """.trimIndent()
                else -> error("Unexpected request for $url")
            }
        },
        supportedAbis = listOf("arm64-v8a")
    )

    private companion object {
        const val APK_NAME = "akihz-v1.2.3-arm64-v8a.apk"
        const val STABLE_RELEASE = """
            {
              "draft":false,
              "prerelease":false,
              "tag_name":"v1.2.3",
              "assets":[
                {"name":"release-metadata.json","browser_download_url":"https://example.com/release-metadata.json"},
                {"name":"$APK_NAME","browser_download_url":"https://example.com/$APK_NAME"}
              ]
            }
        """
    }
}
