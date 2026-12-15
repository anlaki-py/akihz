package akihz.anlaki.dev.presentation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Info
import androidx.compose.runtime.Composable
import akihz.anlaki.dev.presentation.components.PreferenceGroup
import akihz.anlaki.dev.presentation.components.PreferenceTemplate

/**
 * Entry in Settings that opens the dedicated About page.
 *
 * @param onOpenAbout opens the About page
 */
@Composable
fun AboutSection(onOpenAbout: () -> Unit) {
    PreferenceGroup(heading = "About") {
        PreferenceTemplate(
            title = "About",
            description = "Version, device info, and links",
            icon = Icons.Default.Info,
            onClick = onOpenAbout
        )
    }
}
