package com.maxrave.simpmusic.ui.component

import androidx.compose.runtime.CompositionLocalContext
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.currentCompositionLocalContext
import androidx.compose.foundation.layout.displayCutout
import androidx.compose.foundation.layout.only
import androidx.compose.foundation.layout.WindowInsetsSides
import androidx.compose.foundation.layout.widthIn
import androidx.compose.ui.graphics.Shape
import com.maxrave.simpmusic.ui.theme.LocalIsDarkTheme
import com.maxrave.simpmusic.ui.theme.LocalAppleGlass
import com.maxrave.simpmusic.ui.theme.LocalLiquidGlassEnabled
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.animate
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.ui.Alignment
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.nestedscroll.NestedScrollConnection
import androidx.compose.ui.input.nestedscroll.NestedScrollSource
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.layout.onSizeChanged
import androidx.compose.ui.unit.Velocity
import kotlinx.coroutines.launch
import androidx.compose.animation.core.spring
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.Stable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.withFrameNanos
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.graphics.TransformOrigin
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.Layout
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.layout.positionInWindow
import androidx.compose.ui.unit.DpOffset
import androidx.compose.ui.unit.dp
import com.kyant.backdrop.Backdrop
import androidx.compose.ui.graphics.GraphicsLayerScope
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.translate
import androidx.compose.ui.layout.LayoutCoordinates
import androidx.compose.ui.unit.Density
import com.kyant.backdrop.backdrops.LayerBackdrop
import com.maxrave.simpmusic.expect.ui.layerBackdrop
import kotlinx.coroutines.delay
import com.maxrave.simpmusic.expect.ui.PlatformBackHandler
import kotlin.math.roundToInt

/**
 * Lets a [GlassDropdownMenu] open as REAL liquid glass — the same lens, blur and rim as the nav bar
 * and mini player.
 *
 * That glass can only refract the page layer inside the main window, and a normal dropdown opens
 * in a pop-up window of its own where that layer does not exist. So while a host is provided, the
 * menu is not a pop-up: it is drawn by [GlassMenuOverlay], which sits at the root of the app next
 * to the nav bar, a sibling of the page's backdrop source (never inside it, which would feed the
 * glass back into itself).
 *
 * Provided only when the menu style setting is Liquid glass AND the page is actually being
 * recorded as a backdrop (the liquid-glass setting is on); otherwise menus stay pop-ups.
 */
@Stable
class GlassMenuHost(
    val backdrop: LayerBackdrop,
) {
    /** Window position of the backdrop source; set by [glassMenuHostSource]. */
    internal var sourceOrigin = Offset.Zero

    /**
     * What the open menu or sheet actually refracts: ONE snapshot of the page, taken when it opens.
     *
     * Refracting the live page makes the glass re-render — blur, lens and all, over the whole
     * sheet — on every frame anything underneath changes: a canvas video, a scrolling title, the
     * progress bar. Over the player that is every single frame, which is what made the sheet
     * there lag. The page under an open sheet is behind a scrim and cannot be touched, so a still
     * of it looks the same, and the glass now only redraws when the sheet itself moves.
     */
    internal val frozen = FrozenBackdrop()

    /** A menu or sheet is open (or opening). */
    val isOpen: Boolean get() = active != null || activeSheet != null

    /**
     * The snapshot is being taken. Hosts whose source is not always recorded record it only while
     * this is set — a few frames per opening — rather than for as long as the sheet stays open:
     * the glass refracts the snapshot, so recording the live page after that is pure cost, and
     * over the player (a canvas video, the progress bar) it was a second full copy of the screen
     * every frame.
     */
    var capturing by mutableStateOf(false)
        internal set
    internal var active by mutableStateOf<ActiveGlassMenu?>(null)

    internal fun show(menu: ActiveGlassMenu) {
        active = menu
    }

    internal fun hide(token: Any) {
        if (active?.token === token) active = null
    }

    internal var activeSheet by mutableStateOf<ActiveGlassSheet?>(null)

    internal fun showSheet(sheet: ActiveGlassSheet) {
        activeSheet = sheet
    }

    internal fun hideSheet(token: Any) {
        if (activeSheet?.token === token) activeSheet = null
    }
}

/** Draws a still [image] of the backdrop source, placed where the source was in the window. */
@Stable
internal class FrozenBackdrop : Backdrop {
    var image by mutableStateOf<ImageBitmap?>(null)
    var origin = Offset.Zero

    override val isCoordinatesDependent: Boolean = true

    override fun DrawScope.drawBackdrop(
        density: Density,
        coordinates: LayoutCoordinates?,
        layerBlock: (GraphicsLayerScope.() -> Unit)?,
    ) {
        val snapshot = image ?: return
        val position = coordinates?.positionInWindow() ?: return
        translate(origin.x - position.x, origin.y - position.y) {
            drawImage(snapshot)
        }
    }
}

/**
 * The snapshot as seen from [position] in the window: one immutable backdrop per position and per
 * snapshot, built by [rememberPlacedBackdrop].
 *
 * [FrozenBackdrop] (coordinate-dependent) makes the glass re-render — blur and lens over the whole
 * sheet — on every position report, and those arrive on every frame of a slide and on every layout
 * pass nearby even when nothing moved (the player's ticking times). Callers pass the position the
 * glass RESTS at, so the glass is rendered once and moved as a layer; a new instance is swapped in
 * only when that position really changes, in whole pixels. A new instance also picks up a new
 * snapshot for certain: replacing the modifier's backdrop always redraws it.
 */
@Stable
internal class PlacedBackdrop(
    private val image: ImageBitmap,
    private val origin: Offset,
    private val position: Offset,
) : Backdrop {
    override val isCoordinatesDependent: Boolean = false

    override fun DrawScope.drawBackdrop(
        density: Density,
        coordinates: LayoutCoordinates?,
        layerBlock: (GraphicsLayerScope.() -> Unit)?,
    ) {
        translate(origin.x - position.x, origin.y - position.y) {
            drawImage(image)
        }
    }
}

@Composable
private fun rememberPlacedBackdrop(
    frozen: FrozenBackdrop,
    position: Offset?,
): Backdrop {
    val image = frozen.image
    return remember(image, position) {
        if (image != null && position != null) PlacedBackdrop(image, frozen.origin, position) else frozen
    }
}

/** Reports where the glass is, in whole pixels (sub-pixel jitter would re-render it for nothing). */
private fun Modifier.trackGlassPosition(onPosition: (Offset) -> Unit): Modifier =
    onGloballyPositioned {
        val p = it.positionInWindow()
        onPosition(Offset(p.x.roundToInt().toFloat(), p.y.roundToInt().toFloat()))
    }

/** Marks the backdrop source of [host]: records it for the glass and tracks where it sits. */
fun Modifier.glassMenuHostSource(host: GlassMenuHost): Modifier =
    this
        .onGloballyPositioned { host.sourceOrigin = it.positionInWindow() }
        .layerBackdrop(host.backdrop)

internal class ActiveGlassSheet(
    val token: Any,
    val onDismissRequest: () -> Unit,
    val content: @Composable ColumnScope.() -> Unit,
    // The caller's CompositionLocals. The sheet is composed at the overlay, so without them it
    // read the overlay's theme: a sheet opened from a ForceDarkContent page in the light theme
    // came out light, under rows coloured for dark.
    val locals: CompositionLocalContext,
)

internal class ActiveGlassMenu(
    val token: Any,
    val anchor: Rect,
    val offset: DpOffset,
    val modifier: Modifier,
    val onDismissRequest: () -> Unit,
    val content: @Composable ColumnScope.() -> Unit,
    // The caller's CompositionLocals, as for [ActiveGlassSheet].
    val locals: CompositionLocalContext? = null,
)

val LocalGlassMenuHost = staticCompositionLocalOf<GlassMenuHost?> { null }

private val GlassMenuShape = RoundedCornerShape(24.dp)

/**
 * The glass of an open sheet or menu: a THICK material, unlike the thin glass of buttons and bars.
 *
 * Sheets used the shared [liquidGlass] look, built for small controls: about 6dp of blur, a 16%
 * tint and a lens a quarter of the surface deep. Stretched over a whole sheet that let the page
 * through almost untouched — over the player its title row and round buttons read sharp right
 * through the rows of the ⋯ sheet, and over an artwork background the rows were hard to read.
 * Apple's action sheets use a much denser material for exactly this reason. Here: [blurScale] ×
 * the shared blur, a tint of [darkDensity] / [lightDensity] (the same in both glass styles), and a
 * gentle lens.
 *
 * Under the glass sits an opaque floor. The glass refracts a snapshot of the page, and a snapshot
 * cannot record a video: Media3 plays into a SurfaceView, which punches a transparent hole in the
 * window that a graphics layer copies as transparent. Without a floor that hole stayed
 * see-through, so the live video showed sharp through the sheet.
 */
@Composable
private fun Modifier.thickGlass(
    backdrop: Backdrop,
    shape: Shape,
    darkDensity: Float,
    lightDensity: Float,
    blurScale: Float,
): Modifier {
    val isDark = LocalIsDarkTheme.current
    // Measured for white text over the worst case, a white area behind the glass: a dark tint of
    // 0.68 keeps a sheet's rows above 4.5:1, where 0.46 fell to about 3.5:1.
    val density = if (isDark) darkDensity else lightDensity
    val floor = if (isDark) Color(0xFF121212) else Color(0xFFF4F4F4)
    if (!LocalLiquidGlassEnabled.current) {
        return this.clip(shape).background(floor)
    }
    val apple = LocalAppleGlass.current
    // drawInteractiveGlass thins the tint to 60% in the Apple style; undo that so a sheet is equally
    // readable in both styles.
    val scrim = if (apple) density / 0.6f else density
    return this
        .background(floor, shape)
        .drawInteractiveGlass(
            isDark = isDark,
            backdrop = backdrop,
            layer = null,
            luminance = { 0.5f },
            shape = shape,
            interaction = null,
            blurScale = blurScale,
            minScrim = scrim,
            maxScrim = scrim,
            appleStyle = apple,
            refraction = 0.2f,
        )
}

/**
 * Draws the open glass sheet and menu, if any. Place it at the root of the window, after
 * everything else, outside the backdrop source.
 */
@Composable
fun GlassMenuOverlay(host: GlassMenuHost) {
    val open = host.active != null || host.activeSheet != null
    // Set once a snapshot has been attempted for this opening, whether or not it succeeded: a failed
    // snapshot used to keep the overlay away for good, so the sheet was registered but never drawn.
    var snapshotTried by remember { mutableStateOf(false) }
    LaunchedEffect(open) {
        if (open) {
            // Snapshot on open (see [GlassMenuHost.frozen]). Until it lands the layers stay hidden,
            // which is a frame or two.
            // Frames first: a source recorded only while capturing has to draw once before its
            // layer holds anything.
            host.capturing = true
            try {
                repeat(3) { withFrameNanos { } }
                host.frozen.origin = host.sourceOrigin
                host.frozen.image = runCatching { host.backdrop.graphicsLayer.toImageBitmap() }.getOrNull()
            } finally {
                host.capturing = false
                snapshotTried = true
            }
        } else {
            // Kept through the sheet's slide-out, then released: it is a full-screen bitmap.
            delay(600)
            host.frozen.image = null
            snapshotTried = false
        }
    }
    // Without a snapshot the glass refracts nothing: the opaque floor and the tint still make a
    // readable sheet.
    if (host.frozen.image == null && !snapshotTried) return
    GlassSheetLayer(host)
    GlassMenuLayer(host)
}

/**
 * A bottom sheet as liquid glass, for the same reason menus are: a ModalBottomSheet is a window of
 * its own and cannot refract the page. Registers with the nearest [GlassMenuHost]; only call it
 * where [LocalGlassMenuHost] is non-null. [onDismissRequest] should simply stop showing the sheet —
 * the overlay plays the slide-out itself.
 */
@Composable
fun GlassSheet(
    onDismissRequest: () -> Unit,
    content: @Composable ColumnScope.() -> Unit,
) {
    val host = LocalGlassMenuHost.current ?: return
    val latestContent by rememberUpdatedState(content)
    val latestDismiss by rememberUpdatedState(onDismissRequest)
    val token = remember { Any() }
    val locals = currentCompositionLocalContext
    DisposableEffect(host) {
        host.showSheet(
            ActiveGlassSheet(
                token = token,
                onDismissRequest = { latestDismiss() },
                content = { latestContent() },
                locals = locals,
            ),
        )
        onDispose { host.hideSheet(token) }
    }
}

private val GlassSheetShape = RoundedCornerShape(34.dp)

@Composable
private fun GlassSheetLayer(host: GlassMenuHost) {
    val target = host.activeSheet
    // The sheet on screen, which outlives its registration by the length of the slide-out.
    var shown by remember { mutableStateOf<ActiveGlassSheet?>(null) }
    val progress = remember { Animatable(0f) }
    LaunchedEffect(target) {
        if (target != null) {
            shown = target
            progress.animateTo(1f, spring(dampingRatio = 0.86f, stiffness = 420f))
        } else if (shown != null) {
            progress.animateTo(0f, tween(220))
            shown = null
        }
    }
    val sheet = shown ?: return
    val scope = rememberCoroutineScope()
    var dragY by remember(sheet.token) { mutableFloatStateOf(0f) }
    var panelHeight by remember { mutableIntStateOf(0) }
    PlatformBackHandler(enabled = target != null) { sheet.onDismissRequest() }

    // Pull-down-to-close on top of the sheet's own scrolling: once the list is at its top, a
    // further pull moves the whole sheet; releasing far or fast enough closes it.
    val dragToDismiss =
        remember(sheet.token) {
            object : NestedScrollConnection {
                override fun onPreScroll(
                    available: Offset,
                    source: NestedScrollSource,
                ): Offset {
                    if (available.y < 0f && dragY > 0f) {
                        val used = maxOf(available.y, -dragY)
                        dragY += used
                        return Offset(0f, used)
                    }
                    return Offset.Zero
                }

                override fun onPostScroll(
                    consumed: Offset,
                    available: Offset,
                    source: NestedScrollSource,
                ): Offset {
                    if (available.y > 0f && source == NestedScrollSource.UserInput) {
                        dragY += available.y
                        return Offset(0f, available.y)
                    }
                    return Offset.Zero
                }

                override suspend fun onPreFling(available: Velocity): Velocity {
                    if (dragY <= 0f) return Velocity.Zero
                    if (dragY > panelHeight * 0.25f || available.y > 1800f) {
                        sheet.onDismissRequest()
                    } else {
                        scope.launch { animate(dragY, 0f) { value, _ -> dragY = value } }
                    }
                    return available
                }
            }
        }

    // Where the glass sits at rest — taken before the slide/drag translation, so the glass is
    // rendered once and then moved as a layer. Following the translation instead re-rendered the
    // blur and lens over the whole sheet on every frame of the slide, which over the player (a
    // canvas video and its own glass redrawing underneath) was enough to make it lag again. At
    // rest the two positions are the same, so the settled sheet shows exactly what is behind it.
    var glassAt by remember(sheet.token) { mutableStateOf<Offset?>(null) }
    val glassBackdrop = rememberPlacedBackdrop(host.frozen, glassAt)
    BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
        Box(
            modifier =
                Modifier
                    .fillMaxSize()
                    .graphicsLayer { alpha = progress.value }
                    // The same 50% every ModalBottomSheet in the app uses; 35% left a video above the
                    // sheet bright enough to read as part of it.
                    .background(Color.Black.copy(alpha = 0.5f))
                    .pointerInput(sheet.token) { detectTapGestures { sheet.onDismissRequest() } },
        )
        val maxSheetHeight = maxHeight * 0.88f
        CompositionLocalProvider(sheet.locals) {
        Column(
            modifier =
                Modifier
                    .align(Alignment.BottomCenter)
                    .windowInsetsPadding(WindowInsets.navigationBars)
                    // A phone on its side: clear of the camera cutout, and no wider than a sheet
                    // reads well (the same 640dp Material caps a ModalBottomSheet at).
                    .windowInsetsPadding(WindowInsets.displayCutout.only(WindowInsetsSides.Horizontal))
                    .padding(horizontal = 8.dp)
                    .padding(bottom = 8.dp)
                    .widthIn(max = 640.dp)
                    .fillMaxWidth()
                    .heightIn(max = maxSheetHeight)
                    .onSizeChanged { panelHeight = it.height }
                    .trackGlassPosition { if (it != glassAt) glassAt = it }
                    .graphicsLayer {
                        translationY = (1f - progress.value) * (panelHeight + 64.dp.toPx()) + dragY
                    }.nestedScroll(dragToDismiss)
                    .thickGlass(glassBackdrop, GlassSheetShape, darkDensity = 0.68f, lightDensity = 0.72f, blurScale = 4f)
                    .clip(GlassSheetShape)
                    .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally,
            content = sheet.content,
        )
        }
    }
}

@Composable
private fun GlassMenuLayer(host: GlassMenuHost) {
    val menu = host.active ?: return
    var origin by remember { mutableStateOf(Offset.Zero) }
    PlatformBackHandler(enabled = true) { menu.onDismissRequest() }
    Box(
        modifier =
            Modifier
                .fillMaxSize()
                .onGloballyPositioned { origin = it.positionInWindow() },
    ) {
        // Tapping anywhere outside the menu closes it, like the pop-up it replaces. A separate
        // sibling UNDER the menu, so a tap on the menu itself never reaches it.
        Box(
            modifier =
                Modifier
                    .fillMaxSize()
                    .pointerInput(menu) { detectTapGestures { menu.onDismissRequest() } },
        )
        // Where the menu sits once open. Taken before its grow-in scale, which is only 0.9 → 1 over
        // a fraction of a second: re-rendering the glass for each step of it is not worth it.
        var glassAt by remember(menu.token) { mutableStateOf<Offset?>(null) }
        val glassBackdrop = rememberPlacedBackdrop(host.frozen, glassAt)
        val appear = remember(menu.token) { Animatable(0f) }
        LaunchedEffect(menu.token) { appear.animateTo(1f, spring(dampingRatio = 0.8f, stiffness = 700f)) }
        var opensUpward by remember(menu.token) { mutableStateOf(false) }
        var alignedToEnd by remember(menu.token) { mutableStateOf(false) }
        Layout(
            content = {
                CompositionLocalProvider(menu.locals ?: currentCompositionLocalContext) {
                Column(
                    modifier =
                        menu.modifier
                            .trackGlassPosition { if (it != glassAt) glassAt = it }
                            .graphicsLayer {
                                val p = appear.value
                                alpha = p.coerceIn(0f, 1f)
                                scaleX = 0.9f + 0.1f * p
                                scaleY = 0.9f + 0.1f * p
                                // Grows out of the corner nearest the button that opened it.
                                transformOrigin =
                                    TransformOrigin(if (alignedToEnd) 1f else 0f, if (opensUpward) 1f else 0f)
                            }.width(IntrinsicSize.Max)
                            .heightIn(max = 520.dp)
                            .thickGlass(glassBackdrop, GlassMenuShape, darkDensity = 0.62f, lightDensity = 0.68f, blurScale = 3f)
                            .clip(GlassMenuShape)
                            .verticalScroll(rememberScrollState())
                            .padding(vertical = 8.dp),
                    content = menu.content,
                )
                }
            },
        ) { measurables, constraints ->
            val placeable = measurables.first().measure(constraints.copy(minWidth = 0, minHeight = 0))
            val anchorLeft = (menu.anchor.left - origin.x).roundToInt()
            val anchorRight = (menu.anchor.right - origin.x).roundToInt()
            val anchorTop = (menu.anchor.top - origin.y).roundToInt()
            val anchorBottom = (menu.anchor.bottom - origin.y).roundToInt()
            val offX = menu.offset.x.roundToPx()
            val offY = menu.offset.y.roundToPx()
            val gap = 6.dp.roundToPx()
            // Dropdown placement: start-aligned with the anchor when it fits, else end-aligned (the
            // ⋮ at the right edge); below it unless that runs off the bottom.
            val endAligned = anchorLeft + placeable.width > constraints.maxWidth
            val x =
                (if (endAligned) anchorRight - placeable.width - offX else anchorLeft + offX)
                    .coerceIn(0, (constraints.maxWidth - placeable.width).coerceAtLeast(0))
            val below = anchorBottom + offY + gap
            val upward = below + placeable.height > constraints.maxHeight
            val y =
                if (upward) {
                    (anchorTop - placeable.height - offY - gap).coerceAtLeast(0)
                } else {
                    below
                }
            alignedToEnd = endAligned
            opensUpward = upward
            layout(constraints.maxWidth, constraints.maxHeight) {
                placeable.place(x, y)
            }
        }
    }
}
