package com.maxrave.simpmusic.ui.screen.player.content

import androidx.compose.animation.Crossfade
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.lerp
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import coil3.compose.LocalPlatformContext
import coil3.request.CachePolicy
import coil3.request.ImageRequest
import coil3.request.crossfade
import com.kyant.backdrop.highlight.Highlight
import com.maxrave.common.Config.MAIN_PLAYER
import com.maxrave.domain.manager.DataStoreManager
import com.maxrave.domain.mediaservice.handler.RepeatState
import com.maxrave.simpmusic.expect.ui.MediaPlayerViewWithSubtitle
import com.maxrave.simpmusic.expect.ui.PlatformBackdrop
import com.maxrave.simpmusic.expect.ui.layerBackdrop
import com.maxrave.simpmusic.expect.ui.rememberBackdrop
import com.maxrave.simpmusic.expect.ui.toImageBitmap
import com.maxrave.simpmusic.extension.LeftToRight
import com.maxrave.simpmusic.ui.component.AnimatedLyricsGradientBackground
import com.maxrave.simpmusic.ui.component.LiquidGlassIconButton
import com.maxrave.simpmusic.ui.component.artworkFrame
import com.maxrave.simpmusic.ui.component.liquidGlass
import com.maxrave.simpmusic.ui.component.rememberHolderPainter
import com.maxrave.simpmusic.ui.icon.Bedtime
import com.maxrave.simpmusic.ui.icon.Forward5
import com.maxrave.simpmusic.ui.icon.Fullscreen
import com.maxrave.simpmusic.ui.icon.KeyboardArrowDown
import com.maxrave.simpmusic.ui.icon.MoreVert
import com.maxrave.simpmusic.ui.icon.Replay5
import com.maxrave.simpmusic.ui.icon.SimpIcons
import com.maxrave.simpmusic.ui.icon.Subtitles
import com.maxrave.simpmusic.ui.icon.SubtitlesOff
import com.maxrave.simpmusic.ui.screen.player.content.applemusic.AppleMusicActionRow
import com.maxrave.simpmusic.ui.screen.player.content.applemusic.AppleMusicLyricStrip
import com.maxrave.simpmusic.ui.screen.player.content.applemusic.AppleMusicPlaybackControls
import com.maxrave.simpmusic.ui.screen.player.content.applemusic.AppleMusicView
import com.maxrave.simpmusic.ui.screen.player.content.applemusic.AudioOutputSheetHost
import com.maxrave.simpmusic.ui.screen.player.content.applemusic.LocalAppleMusicGlassBackdrop
import com.maxrave.simpmusic.ui.screen.player.content.applemusic.rememberAppleMusicTypography
import com.maxrave.simpmusic.ui.theme.LocalLiquidGlassEnabled
import com.maxrave.simpmusic.ui.theme.seed
import com.maxrave.simpmusic.ui.theme.typo
import com.maxrave.simpmusic.viewModel.UIEvent
import kotlinx.coroutines.delay

/**
 * Now Playing on a window wider than it is tall — a phone turned on its side. Every style's own page
 * is a column built for a tall screen: hung from the bottom, it ran the controls over the artwork and
 * squeezed the last of them off the edge. This page lays the two side by side instead, out of the
 * pieces the styles already share with the fullscreen lyrics page's landscape layout: the artwork
 * pager on the left, the current style's track row, playback controls and an action row on the right.
 *
 * Only the full-window sheet uses it. The tablet and Desktop side panel is narrow whatever the
 * window's shape, so it keeps the style's own layout ([NowPlayingContentState.isSidePanel]).
 *
 * The way out and the menus float over the page as liquid glass, the way the detail screens' pinned
 * buttons do. Their backdrop is the page and the artwork, recorded by a box they are never inside.
 */
@OptIn(ExperimentalFoundationApi::class)
@Composable
internal fun NowPlayingContentLandscape(
    state: NowPlayingContentState,
    actions: NowPlayingContentActions,
    nowPlayingStyle: String,
) {
    val appleStyle = nowPlayingStyle.isAppleMusicNowPlayingStyle()
    val glassStyle = nowPlayingStyle == DataStoreManager.NOW_PLAYING_STYLE_APPLE_MUSIC_GLASS

    // No scroll and no collapsed toolbar here, as in the Apple Music style: park the shared flag so a
    // turn from a scrolled portrait page cannot leave it stuck on.
    LaunchedEffect(Unit) {
        actions.onToolbarVisibilityChange(false)
    }

    // The same seed rule the Apple Music page applies: the shell's colour starts on black and only
    // turns into the palette colour once the palette resolves.
    val paletteColor = state.startColor.value
    val seedColor = if (paletteColor == Color.Black) seed else paletteColor

    // What every glass surface on this page refracts: the background and the artwork. The surfaces
    // are all drawn outside the box that records it — nesting one inside its own source is the
    // render-feedback loop that crashes the RuntimeShader.
    val pageBackdrop = rememberBackdrop(Color.Black)
    var showOutputSheet by rememberSaveable { mutableStateOf(false) }

    // Picking the Liquid Glass variant of Apple Music is itself the request for glass, whatever the
    // global switch says — the same rule its portrait page follows.
    CompositionLocalProvider(LocalLiquidGlassEnabled provides (glassStyle || LocalLiquidGlassEnabled.current)) {
        Box(modifier = Modifier.fillMaxSize().background(Color.Black)) {
            Box(modifier = Modifier.matchParentSize().layerBackdrop(pageBackdrop)) {
                if (appleStyle) {
                    AppleMusicArtworkBackdrop(state = state, actions = actions, seedColor = seedColor)
                } else {
                    AnimatedLyricsGradientBackground(color = paletteColor)
                }
                LandscapeColumns(
                    artwork = { LandscapeArtworkPager(state = state, actions = actions) },
                    controls = {},
                )
            }
            // The same two columns again, laid over the first: what sits on the page without being
            // part of what the glass refracts. Both passes measure identically, so the chevron lands
            // exactly on the artwork's corner.
            LandscapeColumns(
                artwork = {
                    LiquidGlassIconButton(
                        backdrop = pageBackdrop,
                        imageVector = SimpIcons.KeyboardArrowDown,
                        shape = CircleShape,
                        // A 48dp circle catches only a short arc of the default directional rim and
                        // reads as rimless; 1dp is the step the detail screens' back buttons use.
                        highlight = Highlight(width = 1.dp),
                        modifier =
                            Modifier
                                .align(Alignment.TopStart)
                                .padding(CHROME_INSET)
                                .size(CHROME_SIZE),
                        onClick = { actions.onDismiss() },
                    )
                },
                controls = {
                    LandscapeControls(
                        state = state,
                        actions = actions,
                        nowPlayingStyle = nowPlayingStyle,
                        glassBackdrop = if (glassStyle) pageBackdrop else null,
                        seedColor = seedColor,
                        onOpenOutput = { showOutputSheet = true },
                        // The strip the glass pill floats over stays clear, so the pill never sits on
                        // the title row.
                        modifier = Modifier.padding(top = CHROME_INSET + CHROME_SIZE + CHROME_GAP),
                    )
                    Row(
                        modifier =
                            Modifier
                                .align(Alignment.TopEnd)
                                // 20dp: the gutter every style row keeps, so the pill's end lines up
                                // with the end of the rows below it.
                                .padding(top = CHROME_INSET, end = 20.dp)
                                .height(CHROME_SIZE)
                                .liquidGlass(pageBackdrop, RoundedCornerShape(CHROME_SIZE / 2)),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        IconButton(onClick = { actions.onShowNightMode() }) {
                            Icon(imageVector = SimpIcons.Bedtime, contentDescription = null, tint = Color.White)
                        }
                        // The Apple styles' title row carries its own ⋯ (AppleMusicHeaderActions), so a
                        // second one here would open the same sheet from two buttons a row apart.
                        if (!appleStyle) {
                            IconButton(onClick = { actions.onShowMoreSheet() }) {
                                Icon(imageVector = SimpIcons.MoreVert, contentDescription = null, tint = Color.White)
                            }
                        }
                    }
                },
            )
        }
    }

    if (showOutputSheet) {
        AudioOutputSheetHost(
            castState = state.castState,
            onDismiss = { showOutputSheet = false },
        )
    }
}

/**
 * The page's two columns: a square artwork slot on the left, as large as the height allows, and the
 * controls on the right. Inside the safe drawing area, so nothing lands under a camera cutout, the
 * status bar or the navigation bar, while the background behind still runs edge to edge.
 */
@Composable
private fun LandscapeColumns(
    artwork: @Composable BoxScope.() -> Unit,
    controls: @Composable BoxScope.() -> Unit,
) {
    Row(
        modifier =
            Modifier
                .fillMaxSize()
                .windowInsetsPadding(WindowInsets.safeDrawing)
                .padding(horizontal = PAGE_HORIZONTAL_PADDING, vertical = PAGE_VERTICAL_PADDING),
        horizontalArrangement = Arrangement.spacedBy(COLUMN_GAP),
    ) {
        BoxWithConstraints(
            modifier =
                Modifier
                    .weight(ARTWORK_COLUMN_WEIGHT)
                    .fillMaxHeight(),
            contentAlignment = Alignment.Center,
        ) {
            val side = minOf(maxWidth, maxHeight)
            Box(modifier = Modifier.size(side), content = artwork)
        }
        Box(
            modifier =
                Modifier
                    .weight(1f - ARTWORK_COLUMN_WEIGHT)
                    .fillMaxHeight(),
            content = controls,
        )
    }
}

/**
 * The square artwork, swiped between queue tracks on the shell's own pager state, so a swipe here
 * seeks exactly as it does on the portrait page.
 */
@OptIn(ExperimentalFoundationApi::class)
@Composable
private fun LandscapeArtworkPager(
    state: NowPlayingContentState,
    actions: NowPlayingContentActions,
) {
    val isRepeatOne = state.controllerState.repeatState is RepeatState.One
    // Queue order runs left to right in every language, as the portrait pagers do.
    LeftToRight {
        HorizontalPager(
            state = state.artworkPagerState,
            modifier = Modifier.fillMaxSize(),
            pageSpacing = COLUMN_GAP,
            beyondViewportPageCount = 1,
            userScrollEnabled = !isRepeatOne && state.artworkQueue.isNotEmpty(),
            key = { idx ->
                val vid = state.artworkQueue.getOrNull(idx)?.videoId.orEmpty()
                "landscapeArtwork_${vid}_$idx"
            },
        ) { page ->
            LandscapeArtworkPage(state = state, actions = actions, page = page)
        }
    }
}

/**
 * One page. The current one loads the track's cover and feeds it to the palette, which every colour
 * on the page comes from; it stays composed, invisible, while a video plays over it so the palette
 * keeps following the track. Its neighbours show their own static thumbnail.
 */
@Composable
private fun LandscapeArtworkPage(
    state: NowPlayingContentState,
    actions: NowPlayingContentActions,
    page: Int,
) {
    val isCurrentPage = page == state.currentOrderIndex
    val showsVideo = isCurrentPage && state.screenData.isVideo && state.shouldShowVideo
    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        if (isCurrentPage) {
            var artworkUrl by remember(state.screenData.thumbnailURL) { mutableStateOf(state.screenData.thumbnailURL) }
            AsyncImage(
                model =
                    ImageRequest
                        .Builder(LocalPlatformContext.current)
                        .data(artworkUrl)
                        .diskCachePolicy(CachePolicy.ENABLED)
                        .diskCacheKey(artworkUrl + "BIGGER")
                        .crossfade(550)
                        .build(),
                contentDescription = null,
                onSuccess = { actions.onArtworkBitmap(it.result.image.toImageBitmap()) },
                // maxresdefault is missing for plenty of videos; hqdefault exists for every one.
                onError = {
                    val fallback = artworkUrl?.replace("maxresdefault", "hqdefault")
                    if (fallback != null && fallback != artworkUrl) artworkUrl = fallback
                },
                contentScale = ContentScale.Crop,
                placeholder = rememberHolderPainter(),
                error = rememberHolderPainter(),
                modifier =
                    Modifier
                        .fillMaxSize()
                        .alpha(if (showsVideo) 0f else 1f)
                        .artworkFrame(ARTWORK_SHAPE),
            )
            if (showsVideo) {
                LandscapeVideoFrame(state = state, actions = actions)
            }
        } else {
            val pageTrack = state.artworkQueue.getOrNull(page)
            val staticThumb = pageTrack?.thumbnails?.maxByOrNull { it.width * it.height }?.url
            AsyncImage(
                model =
                    ImageRequest
                        .Builder(LocalPlatformContext.current)
                        .data(staticThumb)
                        .diskCachePolicy(CachePolicy.ENABLED)
                        .diskCacheKey(staticThumb)
                        .crossfade(300)
                        .build(),
                contentDescription = pageTrack?.title,
                contentScale = ContentScale.Crop,
                placeholder = rememberHolderPainter(),
                error = rememberHolderPainter(),
                modifier = Modifier.fillMaxSize().artworkFrame(ARTWORK_SHAPE),
            )
        }
    }
}

/**
 * The video in the artwork's slot, in a frame of the video's own shape fitted into the square, with
 * the over-video controls every portrait style carries: a tap shows fullscreen, ±5s and the subtitle
 * switch, and they hide again after three seconds.
 */
@Composable
private fun LandscapeVideoFrame(
    state: NowPlayingContentState,
    actions: NowPlayingContentActions,
) {
    var showOverlay by rememberSaveable { mutableStateOf(false) }
    var showSubtitle by rememberSaveable { mutableStateOf(true) }
    LaunchedEffect(showOverlay) {
        if (showOverlay) {
            delay(VIDEO_OVERLAY_HIDE_MS)
            showOverlay = false
        }
    }
    BoxWithConstraints(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        val ratio = state.videoAspectRatio
        val fitsWidth = ratio >= maxWidth / maxHeight
        val frameWidth = if (fitsWidth) maxWidth else maxHeight * ratio
        val frameHeight = if (fitsWidth) maxWidth / ratio else maxHeight
        Box(
            modifier =
                Modifier
                    .size(width = frameWidth, height = frameHeight)
                    .clip(ARTWORK_SHAPE)
                    .background(Color.Black)
                    .clickable(
                        indication = null,
                        interactionSource = remember { MutableInteractionSource() },
                    ) { showOverlay = !showOverlay },
        ) {
            MediaPlayerViewWithSubtitle(
                playerName = MAIN_PLAYER,
                // fillMaxWidth, never fillMaxSize: a free height lets the surface keep its own aspect
                // ratio instead of being stretched.
                modifier = Modifier.fillMaxWidth().align(Alignment.Center),
                shouldShowSubtitle = showSubtitle,
                shouldPip = false,
                shouldScaleDownSubtitle = true,
                timelineState = state.timelineState,
                lyricsData = state.screenData.lyricsData?.lyrics,
                translatedLyricsData = state.screenData.lyricsData?.translatedLyrics?.first,
                isInPipMode = state.isInPipMode,
                mainTextStyle = typo().bodyLarge,
                translatedTextStyle = typo().bodyMedium,
            )
            // Drawn after the video so its buttons are the topmost target, not the frame's tap.
            Crossfade(targetState = showOverlay, label = "landscapeVideoOverlay") { shown ->
                if (shown) {
                    Box(
                        modifier =
                            Modifier
                                .fillMaxSize()
                                .background(Color.Black.copy(alpha = 0.28f)),
                    ) {
                        IconButton(
                            onClick = { actions.onEnterFullscreenVideo() },
                            modifier = Modifier.align(Alignment.TopEnd),
                        ) {
                            Icon(imageVector = SimpIcons.Fullscreen, contentDescription = null, tint = Color.White)
                        }
                        LeftToRight {
                            Row(
                                modifier = Modifier.align(Alignment.Center).fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceEvenly,
                            ) {
                                IconButton(
                                    onClick = { actions.onUIEvent(UIEvent.Backward) },
                                    modifier = Modifier.size(48.dp).clip(CircleShape),
                                ) {
                                    Icon(
                                        imageVector = SimpIcons.Replay5,
                                        contentDescription = null,
                                        tint = Color.White,
                                        modifier = Modifier.size(36.dp).alpha(0.8f),
                                    )
                                }
                                IconButton(
                                    onClick = { actions.onUIEvent(UIEvent.Forward) },
                                    modifier = Modifier.size(48.dp).clip(CircleShape),
                                ) {
                                    Icon(
                                        imageVector = SimpIcons.Forward5,
                                        contentDescription = null,
                                        tint = Color.White,
                                        modifier = Modifier.size(36.dp).alpha(0.8f),
                                    )
                                }
                            }
                        }
                        if (state.screenData.lyricsData != null) {
                            IconButton(
                                onClick = { showSubtitle = !showSubtitle },
                                modifier = Modifier.align(Alignment.BottomEnd),
                            ) {
                                Icon(
                                    imageVector = if (showSubtitle) SimpIcons.SubtitlesOff else SimpIcons.Subtitles,
                                    contentDescription = null,
                                    tint = Color.White,
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

/**
 * The right-hand column: the current style's own track row and playback controls — shuffle and
 * repeat included, since the rows that carry them on the portrait page are left out — the Apple Music
 * lyric strip for both Apple styles, and one action row for all of them. Centred in the height it has,
 * and scrollable for a window too short to hold it, so no control is ever squeezed.
 */
@Composable
private fun LandscapeControls(
    state: NowPlayingContentState,
    actions: NowPlayingContentActions,
    nowPlayingStyle: String,
    glassBackdrop: PlatformBackdrop?,
    seedColor: Color,
    onOpenOutput: () -> Unit,
    modifier: Modifier = Modifier,
) {
    BoxWithConstraints(modifier = modifier.fillMaxSize()) {
        Column(
            modifier =
                Modifier
                    .fillMaxWidth()
                    .verticalScroll(rememberScrollState())
                    .heightIn(min = maxHeight),
            verticalArrangement = Arrangement.Center,
        ) {
            when {
                nowPlayingStyle.isAppleMusicNowPlayingStyle() -> {
                    val typography = rememberAppleMusicTypography()
                    // Non-null only for the Liquid Glass variant: its controls then draw as glass over
                    // the page, which this column is a sibling of.
                    CompositionLocalProvider(LocalAppleMusicGlassBackdrop provides glassBackdrop) {
                        AppleMusicMainTitleRow(state = state, actions = actions, typography = typography)
                        Spacer(modifier = Modifier.height(10.dp))
                        // Tapping the line opens the lyrics; this page has no Lyrics tab to open.
                        AppleMusicLyricStrip(
                            state = state,
                            typography = typography,
                            onClick = { actions.onShowFullscreenLyrics() },
                        )
                        // The gutter the controls leave to their Column, as on the portrait page.
                        Column(modifier = Modifier.padding(horizontal = 20.dp).padding(top = 4.dp)) {
                            AppleMusicPlaybackControls(
                                state = state,
                                actions = actions,
                                typography = typography,
                                showShuffleAndRepeat = true,
                            )
                        }
                        Spacer(modifier = Modifier.height(10.dp))
                        LandscapeActionRow(state = state, actions = actions, seedColor = seedColor, onOpenOutput = onOpenOutput)
                    }
                }

                nowPlayingStyle == DataStoreManager.NOW_PLAYING_STYLE_M3_EXPRESSIVE ->
                    NowPlayingExpressiveTheme(state = state) {
                        Column {
                            ExpressiveTrackInfoRow(
                                state = state,
                                actions = actions,
                                showCanvasThumbnail = false,
                            )
                            ExpressivePlaybackControls(
                                state = state,
                                actions = actions,
                                showShuffleAndRepeat = true,
                            )
                            Spacer(modifier = Modifier.height(12.dp))
                            LandscapeActionRow(state = state, actions = actions, seedColor = seedColor, onOpenOutput = onOpenOutput)
                        }
                    }

                else -> {
                    NowPlayingTrackInfoRow(
                        state = state,
                        actions = actions,
                        showCanvasThumbnail = false,
                    )
                    // Classic's transport carries shuffle and repeat already.
                    SpotifyPlaybackControls(state = state, actions = actions)
                    Spacer(modifier = Modifier.height(12.dp))
                    LandscapeActionRow(state = state, actions = actions, seedColor = seedColor, onOpenOutput = onOpenOutput)
                }
            }
        }
    }
}

/**
 * Lyrics · [Output | Listen Together | Comments] · Queue — the Apple Music style's row, for every
 * style here, since each style's own row is built for the portrait page. There are no tabs on this
 * page, so Lyrics opens the fullscreen lyrics and Queue the queue sheet. Lyrics turns into Add lyrics
 * for a song every provider came back empty for, as it does on the Apple Music page.
 */
@Composable
private fun LandscapeActionRow(
    state: NowPlayingContentState,
    actions: NowPlayingContentActions,
    seedColor: Color,
    onOpenOutput: () -> Unit,
) {
    val activeColor = remember(seedColor) { lerp(seedColor, Color.White, 0.75f) }
    val activeContentColor = remember(seedColor) { lerp(seedColor, Color.Black, 0.6f) }
    AppleMusicActionRow(
        viewState = AppleMusicView.MAIN,
        onSelectView = { view ->
            when (view) {
                AppleMusicView.LYRICS -> actions.onShowFullscreenLyrics()
                AppleMusicView.QUEUE -> actions.onShowQueue()
                AppleMusicView.MAIN -> Unit
            }
        },
        lyricsAvailable = state.screenData.lyricsData != null,
        activeColor = activeColor,
        activeContentColor = activeContentColor,
        onOpenOutput = onOpenOutput,
        onOpenListenTogether = actions.onOpenListenTogether,
        onOpenComments = actions.onShowComments,
        modifier = Modifier.padding(horizontal = 20.dp),
        onAddLyrics = actions.onAddLyrics.takeIf { state.screenData.lyricsNotFound && state.screenData.lyricsData == null },
    )
}

// The page's margins inside the safe drawing area, and the gap between its two columns.
private val PAGE_HORIZONTAL_PADDING = 24.dp
private val PAGE_VERTICAL_PADDING = 12.dp
private val COLUMN_GAP = 32.dp

// Share of the width the artwork column takes; the square inside it is capped by the height first
// on any phone on its side.
private const val ARTWORK_COLUMN_WEIGHT = 0.45f

// The floating glass controls: their size, their inset from the artwork's corner and the column's
// top, and the room left between the pill and the first row below it.
private val CHROME_SIZE = 48.dp
private val CHROME_INSET = 10.dp
private val CHROME_GAP = 8.dp

private val ARTWORK_SHAPE = RoundedCornerShape(12.dp)

// How long the over-video controls stay up after a tap, as on the portrait pages.
private const val VIDEO_OVERLAY_HIDE_MS = 3000L
