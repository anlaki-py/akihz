@file:OptIn(ExperimentalMaterial3ExpressiveApi::class)

package akihz.anlaki.dev.presentation.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.FilledTonalIconButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.LargeFlexibleTopAppBar
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.unit.dp
import akihz.anlaki.dev.presentation.theme.AkihzColors
import me.rerere.hugeicons.HugeIcons
import me.rerere.hugeicons.stroke.ArrowLeft01

/**
 * Filled tonal back button shared by top app bars across the app.
 *
 * @param onClick navigates back to the previous page
 * @param contentDescription accessibility label for the button
 * @param modifier layout modifier supplied by the caller
 */
@Composable
fun TopBarBackButton(
    onClick: () -> Unit,
    contentDescription: String? = "Back",
    modifier: Modifier = Modifier
) {
    FilledTonalIconButton(
        onClick = onClick,
        modifier = modifier.padding(start = 4.dp),
        shapes = IconButtonDefaults.shapes(),
        colors = IconButtonDefaults.filledTonalIconButtonColors(
            containerColor = AkihzColors.listItemColors.containerColor
        )
    ) {
        Icon(
            imageVector = HugeIcons.ArrowLeft01,
            contentDescription = contentDescription
        )
    }
}

/**
 * Scaffold with a collapsing expressive top app bar and scrollable content.
 *
 * @param label screen title shown in the top app bar
 * @param modifier layout modifier supplied by the parent
 * @param navigationContentDescription accessibility label for the back button
 * @param onNavigationClick invoked when the back button is selected; omit to hide the button
 * @param content preference groups to display
 */
@Composable
fun PreferenceLayout(
    label: String,
    modifier: Modifier = Modifier,
    navigationContentDescription: String? = null,
    onNavigationClick: (() -> Unit)? = null,
    content: @Composable ColumnScope.() -> Unit
) {
    val scrollBehavior = TopAppBarDefaults.exitUntilCollapsedScrollBehavior()

    Scaffold(
        modifier = modifier.nestedScroll(scrollBehavior.nestedScrollConnection),
        containerColor = AkihzColors.pageContainer,
        contentWindowInsets = WindowInsets(0),
        topBar = {
            LargeFlexibleTopAppBar(
                title = { Text(label) },
                navigationIcon = {
                    if (onNavigationClick != null) {
                        TopBarBackButton(
                            onClick = onNavigationClick,
                            contentDescription = navigationContentDescription ?: "Back"
                        )
                    }
                },
                scrollBehavior = scrollBehavior,
                colors = AkihzColors.topBarColors
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(horizontal = 16.dp)
                .clip(PageContentShape)
                .verticalScroll(rememberScrollState())
        ) {
            content()
            // Keep the final row reachable while content still scrolls behind the floating toolbar.
            Spacer(modifier = Modifier.height(150.dp))
        }
    }
}
