package akihz.anlaki.dev.presentation

import android.content.Context
import android.content.pm.PackageManager
import android.graphics.drawable.AdaptiveIconDrawable
import android.os.Build
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.FilledTonalIconButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.MaterialShapes
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.toPath
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Matrix
import androidx.compose.ui.graphics.Outline
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.drawscope.drawIntoCanvas
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.nativeCanvas
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import androidx.graphics.shapes.Morph
import akihz.anlaki.dev.BuildConfig
import akihz.anlaki.dev.R
import akihz.anlaki.dev.presentation.changelog.ChangelogDialog
import akihz.anlaki.dev.presentation.components.PreferenceGroup
import akihz.anlaki.dev.presentation.components.PreferenceTemplate
import akihz.anlaki.dev.presentation.theme.AkihzColors
import akihz.anlaki.dev.presentation.theme.AppThemeMode
import akihz.anlaki.dev.presentation.theme.LauncherIcon
import me.rerere.hugeicons.HugeIcons
import me.rerere.hugeicons.stroke.ArrowLeft01
import me.rerere.hugeicons.stroke.Code
import me.rerere.hugeicons.stroke.Earth
import me.rerere.hugeicons.stroke.File02
import me.rerere.hugeicons.stroke.Github
import me.rerere.hugeicons.stroke.InLove
import me.rerere.hugeicons.stroke.SmartPhone01
import kotlin.math.roundToInt

private const val WEBSITE_URL = "https://akihz.anlaki.dev"
private const val GITHUB_URL = "https://github.com/anlaki-py/akihz"
private const val DONATE_URL = "https://ko-fi.com/unluky"
private const val LICENSE_URL = "https://github.com/anlaki-py/akihz/blob/main/LICENSE"

private val BadgePolygons = listOf(
    MaterialShapes.Cookie12Sided,
    MaterialShapes.Clover4Leaf,
    MaterialShapes.Cookie9Sided,
    MaterialShapes.Sunny,
    MaterialShapes.Cookie6Sided,
    MaterialShapes.Flower
)

/**
 * Full-page About screen showing the app badge, build and device info, and project links.
 *
 * Tapping Version opens the bundled changelog. Holding Version unlocks Debug options.
 *
 * @param onBack returns to Settings
 * @param themedAppIcon whether the Material themed app icon is active
 * @param themeMode active color mode used to pick the matching themed launcher icon
 * @param onVersionLongClick invoked when the Version row is held
 * @param modifier layout modifier supplied by the navigation host
 */
@Composable
fun AboutScreen(
    onBack: () -> Unit,
    themedAppIcon: Boolean = true,
    themeMode: AppThemeMode = AppThemeMode.System,
    onVersionLongClick: () -> Unit = {},
    modifier: Modifier = Modifier
) {
    val scrollBehavior = TopAppBarDefaults.pinnedScrollBehavior()
    val context = LocalContext.current
    val uriHandler = LocalUriHandler.current
    val buildMetadata = remember(context) { readBuildMetadata(context) }
    var showChangelog by rememberSaveable { mutableStateOf(false) }

    Scaffold(
        modifier = modifier.nestedScroll(scrollBehavior.nestedScrollConnection),
        containerColor = AkihzColors.pageContainer,
        contentWindowInsets = WindowInsets(0),
        topBar = {
            TopAppBar(
                title = { Text("About") },
                navigationIcon = {
                    FilledTonalIconButton(
                        onClick = onBack,
                        modifier = Modifier.padding(start = 4.dp),
                        shapes = IconButtonDefaults.shapes(),
                        colors = IconButtonDefaults.filledTonalIconButtonColors(
                            containerColor = AkihzColors.listItemColors.containerColor
                        )
                    ) {
                        Icon(
                            imageVector = HugeIcons.ArrowLeft01,
                            contentDescription = "Back"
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
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp, vertical = 8.dp)
                .navigationBarsPadding(),
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            AppIdentityHeader(
                themedAppIcon = themedAppIcon,
                themeMode = themeMode
            )

            PreferenceGroup {
                PreferenceTemplate(
                    title = "Version",
                    description = "${buildMetadata.versionName} / ${buildMetadata.versionCode}",
                    icon = HugeIcons.Code,
                    showTrailingChevron = false,
                    onClick = { showChangelog = true },
                    onLongClick = onVersionLongClick,
                    onLongClickLabel = "Unlock debug options"
                )
                PreferenceTemplate(
                    title = "System",
                    description = buildMetadata.systemSummary,
                    icon = HugeIcons.SmartPhone01
                )
            }

            val linkBadgeContainer = MaterialTheme.colorScheme.tertiaryContainer
            val linkBadgeContent = MaterialTheme.colorScheme.onTertiaryContainer
            PreferenceGroup {
                PreferenceTemplate(
                    title = "Website",
                    description = WEBSITE_URL,
                    icon = HugeIcons.Earth,
                    iconContainerColor = linkBadgeContainer,
                    iconContentColor = linkBadgeContent,
                    showTrailingChevron = false,
                    onClick = { uriHandler.openUri(WEBSITE_URL) }
                )
                PreferenceTemplate(
                    title = "GitHub",
                    description = GITHUB_URL,
                    icon = HugeIcons.Github,
                    iconContainerColor = linkBadgeContainer,
                    iconContentColor = linkBadgeContent,
                    showTrailingChevron = false,
                    onClick = { uriHandler.openUri(GITHUB_URL) }
                )
                PreferenceTemplate(
                    title = "Donate",
                    description = DONATE_URL,
                    icon = HugeIcons.InLove,
                    iconContainerColor = linkBadgeContainer,
                    iconContentColor = linkBadgeContent,
                    showTrailingChevron = false,
                    onClick = { uriHandler.openUri(DONATE_URL) }
                )
                PreferenceTemplate(
                    title = "License",
                    description = LICENSE_URL,
                    icon = HugeIcons.File02,
                    iconContainerColor = linkBadgeContainer,
                    iconContentColor = linkBadgeContent,
                    showTrailingChevron = false,
                    onClick = { uriHandler.openUri(LICENSE_URL) }
                )
            }

            Spacer(modifier = Modifier.height(16.dp))
        }
    }

    if (showChangelog) {
        ChangelogDialog(
            versionName = buildMetadata.versionName,
            onDismiss = { showChangelog = false }
        )
    }
}

private data class BuildMetadata(
    val versionName: String,
    val versionCode: Long,
    val systemSummary: String
)

private fun readBuildMetadata(context: Context): BuildMetadata {
    val pkg = try {
        context.packageManager.getPackageInfo(context.packageName, 0)
    } catch (_: PackageManager.NameNotFoundException) {
        null
    }
    return BuildMetadata(
        versionName = pkg?.versionName ?: BuildConfig.VERSION_NAME,
        versionCode = pkg?.longVersionCode ?: BuildConfig.VERSION_CODE.toLong(),
        systemSummary = "${Build.MANUFACTURER} ${Build.MODEL} / Android ${Build.VERSION.RELEASE} / SDK ${Build.VERSION.SDK_INT}"
    )
}

@Composable
private fun AppIdentityHeader(
    themedAppIcon: Boolean,
    themeMode: AppThemeMode
) {
    val context = LocalContext.current
    val appName = stringResource(R.string.app_name)
    val iconRes = when (LauncherIcon.selected(themedAppIcon, themeMode)) {
        LauncherIcon.System -> R.mipmap.ic_launcher_themed_system
        LauncherIcon.Light -> R.mipmap.ic_launcher_themed_light
        LauncherIcon.Dark -> R.mipmap.ic_launcher_themed_dark
        LauncherIcon.Normal -> R.mipmap.ic_launcher
    }
    val iconDrawable = remember(context, iconRes) { ContextCompat.getDrawable(context, iconRes) }

    var currentIndex by remember { mutableIntStateOf(0) }
    var targetIndex by remember { mutableIntStateOf(0) }
    val morphProgress = remember { Animatable(0f) }
    val spinDegrees = remember { Animatable(0f) }
    val morphSpec = MaterialTheme.motionScheme.slowSpatialSpec<Float>()

    LaunchedEffect(targetIndex) {
        if (targetIndex == currentIndex) return@LaunchedEffect
        morphProgress.snapTo(0f)
        morphProgress.animateTo(1f, animationSpec = morphSpec)
        currentIndex = targetIndex
        morphProgress.snapTo(0f)
    }
    LaunchedEffect(targetIndex) {
        spinDegrees.animateTo(targetIndex * 60f, animationSpec = morphSpec)
    }

    val interaction = remember { MutableInteractionSource() }
    val isPressed by interaction.collectIsPressedAsState()
    val pressScale by animateFloatAsState(
        targetValue = if (isPressed) 0.9f else 1f,
        animationSpec = MaterialTheme.motionScheme.fastSpatialSpec(),
        label = "about badge scale"
    )

    val activeMorph = remember(currentIndex, targetIndex) {
        val from = BadgePolygons[currentIndex % BadgePolygons.size]
        val to = BadgePolygons[targetIndex % BadgePolygons.size]
        Morph(from, to)
    }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 8.dp, bottom = 20.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        Box(
            modifier = Modifier
                .size(136.dp)
                .semantics { contentDescription = appName }
                .graphicsLayer {
                    scaleX = pressScale
                    scaleY = pressScale
                    // Allocate per frame inside graphicsLayer so Compose detects shape changes
                    // without recomposing the composable tree.
                    shape = RotatedMorphShape(
                        morph = activeMorph,
                        progress = morphProgress.value.coerceIn(0f, 1f),
                        degrees = spinDegrees.value
                    )
                    clip = true
                }
                .clickable(
                    interactionSource = interaction,
                    indication = null,
                    role = Role.Button,
                    onClick = {
                        currentIndex = targetIndex
                        targetIndex += 1
                    }
                )
        ) {
            Canvas(modifier = Modifier.fillMaxSize()) {
                val drawable = iconDrawable ?: return@Canvas
                drawIntoCanvas { canvas ->
                    if (drawable is AdaptiveIconDrawable) {
                        // Adaptive icon layers span 108dp around a 72dp safe zone (1/4 bleed per side).
                        val bleedX = (size.width / 4f).roundToInt()
                        val bleedY = (size.height / 4f).roundToInt()
                        val left = -bleedX
                        val top = -bleedY
                        val right = size.width.roundToInt() + bleedX
                        val bottom = size.height.roundToInt() + bleedY
                        drawable.background?.apply {
                            setBounds(left, top, right, bottom)
                            draw(canvas.nativeCanvas)
                        }
                        drawable.foreground?.apply {
                            setBounds(left, top, right, bottom)
                            draw(canvas.nativeCanvas)
                        }
                    } else {
                        drawable.setBounds(0, 0, size.width.roundToInt(), size.height.roundToInt())
                        drawable.draw(canvas.nativeCanvas)
                    }
                }
            }
        }

        Text(
            text = appName,
            style = MaterialTheme.typography.headlineLargeEmphasized.copy(
                fontWeight = FontWeight.Black
            )
        )
    }
}

private class RotatedMorphShape(
    private val morph: Morph,
    private val progress: Float,
    private val degrees: Float
) : Shape {
    override fun createOutline(size: Size, layoutDirection: LayoutDirection, density: Density): Outline {
        val path = morph.toPath(progress = progress)
        val matrix = Matrix().apply {
            translate(size.width / 2f, size.height / 2f)
            rotateZ(degrees)
            translate(-size.width / 2f, -size.height / 2f)
            scale(size.width, size.height)
        }
        path.transform(matrix)
        return Outline.Generic(path)
    }
}
