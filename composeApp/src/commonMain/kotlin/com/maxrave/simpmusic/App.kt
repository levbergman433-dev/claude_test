package com.maxrave.simpmusic

import com.maxrave.simpmusic.ui.navigation.destination.home.SettingsDestination
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.WindowInsetsSides
import androidx.compose.foundation.layout.displayCutout
import androidx.compose.foundation.layout.only
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.runtime.mutableIntStateOf
import com.maxrave.simpmusic.ui.component.BottomNavScreen
import com.maxrave.simpmusic.ui.component.LiquidGlassNavigationRail
import com.maxrave.simpmusic.ui.component.LiquidGlassNavigationRailFootprint
import androidx.compose.ui.graphics.Color
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.distinctUntilChanged
import com.maxrave.simpmusic.ui.component.LocalPlaybackActive
import com.maxrave.simpmusic.ui.component.LocalCoveredByNowPlaying
import kotlinx.coroutines.withContext
import kotlinx.coroutines.Dispatchers
import com.maxrave.simpmusic.ui.theme.PageImage
import com.maxrave.simpmusic.expect.ui.decodeImageBitmap
import com.maxrave.data.io.readLocalImageBytes
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.runtime.produceState
import com.maxrave.simpmusic.ui.component.TOP_BAR_DEFAULT
import com.maxrave.simpmusic.ui.component.LocalTopBarStyle
import com.maxrave.simpmusic.ui.navigation.destination.home.ListenTogetherDestination
import com.maxrave.simpmusic.ui.screen.home.INVITE_ROOM_PARAM
import com.maxrave.simpmusic.ui.component.GlassMenuHost
import com.maxrave.simpmusic.ui.component.GlassMenuOverlay
import com.maxrave.simpmusic.ui.component.glassMenuHostSource
import com.maxrave.simpmusic.ui.component.LocalGlassMenuHost
import com.maxrave.simpmusic.ui.theme.MENU_STYLE_FROSTED
import androidx.compose.runtime.CompositionLocalProvider
import com.maxrave.simpmusic.ui.theme.ColorFill
import com.maxrave.simpmusic.ui.theme.LocalPageBrush
import com.maxrave.simpmusic.ui.theme.PersonalizationKeys
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.expandHorizontally
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkHorizontally
import androidx.compose.animation.slideInHorizontally
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Checkbox
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.adaptive.currentWindowAdaptiveInfo
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.luminance
import androidx.compose.ui.input.pointer.PointerEventPass
import androidx.compose.ui.input.pointer.PointerEventType
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.layout
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.TextLinkStyles
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.DialogProperties
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavDestination.Companion.hasRoute
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.window.core.layout.WindowSizeClass.Companion.HEIGHT_DP_MEDIUM_LOWER_BOUND
import androidx.window.core.layout.WindowSizeClass.Companion.WIDTH_DP_MEDIUM_LOWER_BOUND
import com.maxrave.common.LibraryChipType
import com.maxrave.domain.data.player.GenericMediaItem
import com.maxrave.domain.manager.DataStoreManager
import com.maxrave.domain.manager.DataStoreManager.Values.TRUE
import com.maxrave.logger.Logger
import com.maxrave.simpmusic.expect.Orientation
import com.maxrave.simpmusic.expect.currentOrientation
import com.maxrave.simpmusic.expect.openUrl
import com.maxrave.simpmusic.expect.ui.rememberBackdrop
import com.maxrave.simpmusic.extension.copy
import com.maxrave.simpmusic.ui.component.AppBottomNavigationBar
import com.maxrave.simpmusic.ui.component.AppNavigationRail
import com.maxrave.simpmusic.ui.component.DesktopSidebar
import com.maxrave.simpmusic.ui.component.LiquidGlassAppBottomNavigationBar
import com.maxrave.simpmusic.ui.component.LocalAppDialogOpen
import com.maxrave.simpmusic.ui.component.LocalNowPlayingOpen
import com.maxrave.simpmusic.ui.component.LocalUserStarted
import com.maxrave.simpmusic.ui.icon.ArrowForwardIos
import com.maxrave.simpmusic.ui.icon.SimpIcons
import com.maxrave.simpmusic.ui.navigation.destination.home.AnalyticsDestination
import com.maxrave.simpmusic.ui.navigation.destination.home.HomeDestination
import com.maxrave.simpmusic.ui.navigation.destination.home.NotificationDestination
import com.maxrave.simpmusic.ui.navigation.destination.home.WrappedDestination
import com.maxrave.simpmusic.ui.navigation.destination.library.LibraryDestination
import com.maxrave.simpmusic.ui.navigation.destination.library.LibraryDynamicPlaylistDestination
import com.maxrave.simpmusic.ui.navigation.destination.library.MixForYouDestination
import com.maxrave.simpmusic.ui.navigation.destination.list.AlbumDestination
import com.maxrave.simpmusic.ui.navigation.destination.list.ArtistDestination
import com.maxrave.simpmusic.ui.navigation.destination.list.PlaylistDestination
import com.maxrave.simpmusic.ui.navigation.destination.login.DiscordLoginDestination
import com.maxrave.simpmusic.ui.navigation.destination.login.LastfmLoginDestination
import com.maxrave.simpmusic.ui.navigation.destination.login.LoginDestination
import com.maxrave.simpmusic.ui.navigation.destination.login.SpotifyLoginDestination
import com.maxrave.simpmusic.ui.navigation.destination.player.FullscreenDestination
import com.maxrave.simpmusic.ui.navigation.destination.search.SearchDestination
import com.maxrave.simpmusic.ui.navigation.graph.AppNavigationGraph
import com.maxrave.simpmusic.ui.screen.MiniPlayer
import com.maxrave.simpmusic.ui.screen.other.UnofficialBuildScreen
import com.maxrave.simpmusic.ui.screen.player.NowPlayingScreen
import com.maxrave.simpmusic.ui.screen.player.NowPlayingScreenContent
import com.maxrave.simpmusic.ui.theme.AppTheme
import com.maxrave.simpmusic.ui.theme.ForceDarkContent
import com.maxrave.simpmusic.ui.theme.desktopPanelDark
import com.maxrave.simpmusic.ui.theme.desktopWindowDark
import com.maxrave.simpmusic.ui.theme.desktopWindowLight
import com.maxrave.simpmusic.ui.theme.fontFamily
import com.maxrave.simpmusic.ui.theme.parseThemeColorHex
import com.maxrave.simpmusic.ui.theme.typo
import com.maxrave.simpmusic.utils.VersionManager
import com.maxrave.simpmusic.utils.isAppLinkAvailable
import com.maxrave.simpmusic.utils.libraryTabOf
import com.maxrave.simpmusic.viewModel.SharedViewModel
import com.mikepenz.markdown.m3.Markdown
import com.mikepenz.markdown.m3.markdownTypography
import dev.chrisbanes.haze.hazeSource
import dev.chrisbanes.haze.rememberHazeState
import kotlin.math.roundToInt
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import kotlinx.datetime.LocalDateTime
import kotlinx.datetime.TimeZone
import kotlinx.datetime.format
import kotlinx.datetime.format.MonthNames
import kotlinx.datetime.format.char
import kotlinx.datetime.toLocalDateTime
import org.jetbrains.compose.resources.getString
import org.jetbrains.compose.resources.stringResource
import org.koin.compose.koinInject
import simpmusic.composeapp.generated.resources.Res
import simpmusic.composeapp.generated.resources.cancel
import simpmusic.composeapp.generated.resources.do_not_show_again
import simpmusic.composeapp.generated.resources.download
import simpmusic.composeapp.generated.resources.good_night
import simpmusic.composeapp.generated.resources.notification
import simpmusic.composeapp.generated.resources.settings
import simpmusic.composeapp.generated.resources.sleep_timer_off
import simpmusic.composeapp.generated.resources.this_app_needs_to_access_your_notification
import simpmusic.composeapp.generated.resources.this_link_is_not_supported
import simpmusic.composeapp.generated.resources.unknown
import simpmusic.composeapp.generated.resources.update_available
import simpmusic.composeapp.generated.resources.update_message
import simpmusic.composeapp.generated.resources.yes
import kotlin.time.ExperimentalTime

@OptIn(ExperimentalMaterial3Api::class, ExperimentalTime::class, ExperimentalFoundationApi::class)
@Composable
fun App(
    viewModel: SharedViewModel = koinInject(),
    showDesktopNotificationPermissionDialog: Boolean = false,
    onDismissDesktopNotificationPermissionDialog: (doNotShowAgain: Boolean) -> Unit = {},
    onOpenDesktopNotificationSettings: (doNotShowAgain: Boolean) -> Unit = {},
) {
    val windowSize = currentWindowAdaptiveInfo().windowSizeClass
    val navController = rememberNavController()
    val isDesktopShell = getPlatform() == Platform.Desktop

    val sleepTimerState by viewModel.sleepTimerState.collectAsStateWithLifecycle()
    val nowPlayingData by viewModel.nowPlayingState.collectAsStateWithLifecycle()
    val updateData by viewModel.updateResponse.collectAsStateWithLifecycle()
    val intent by viewModel.intent.collectAsStateWithLifecycle()
    val showNotificationPermissionDialog by viewModel.showNotificationPermissionDialog.collectAsStateWithLifecycle()

    val isLiquidGlassEnabled by viewModel.getEnableLiquidGlass().collectAsStateWithLifecycle(DataStoreManager.FALSE)
    val menuStyle by remember { viewModel.stringPref(PersonalizationKeys.MENU_STYLE) }.collectAsStateWithLifecycle(null)
    val topBarStyle by remember { viewModel.stringPref(PersonalizationKeys.TOP_BAR_STYLE) }.collectAsStateWithLifecycle(null)
    val glassStyle by viewModel.getGlassStyle().collectAsStateWithLifecycle(DataStoreManager.GLASS_STYLE_APPLE)
    val isBatterySaver by viewModel.getBatterySaver().collectAsStateWithLifecycle(DataStoreManager.FALSE)
    val isLargeTitles by viewModel.getLargeTitles().collectAsStateWithLifecycle(DataStoreManager.TRUE)
    val isAppleLayout by viewModel.getAppleLayout().collectAsStateWithLifecycle(DataStoreManager.TRUE)
    // Analytics only makes sense with local tracking on, so its tab follows that setting.
    val isLocalTrackingEnabled by viewModel.getLocalTrackingEnabled().collectAsStateWithLifecycle(DataStoreManager.FALSE)
    val showAnalyticsTab = isLocalTrackingEnabled == TRUE
    // Mix for you comes from the signed-in YouTube account, so its tab follows the session — the
    // same condition that used to hide the chip inside Library.
    val isYouTubeLoggedIn by viewModel.getYouTubeLoggedIn().collectAsStateWithLifecycle(DataStoreManager.FALSE)
    val showMixTabSetting by viewModel.getShowMixTab().collectAsStateWithLifecycle(TRUE)
    val appFont by viewModel.getAppFont().collectAsStateWithLifecycle(DataStoreManager.FONT_INTER)
    val showMixForYouTab = isYouTubeLoggedIn == TRUE && showMixTabSetting == TRUE

    val themeMode by viewModel.getThemeMode().collectAsStateWithLifecycle(DataStoreManager.THEME_MODE_DARK)
    val themeColorSource by viewModel.getThemeColorSource().collectAsStateWithLifecycle(DataStoreManager.THEME_COLOR_DEFAULT)
    val customThemeColorHex by viewModel.getCustomThemeColor().collectAsStateWithLifecycle(DataStoreManager.DEFAULT_THEME_COLOR_HEX)
    val pageFillRaw by remember { viewModel.stringPref(PersonalizationKeys.PAGE_FILL) }.collectAsStateWithLifecycle(null)
    val accentFillRaw by remember { viewModel.stringPref(PersonalizationKeys.ACCENT_FILL) }.collectAsStateWithLifecycle(null)
    val pageFill =
        remember(themeMode, pageFillRaw) {
            if (themeMode == DataStoreManager.THEME_MODE_CUSTOM) ColorFill.decode(pageFillRaw) else null
        }
    // A picture as the page background. Decoded and shrunk off the main thread; null while loading
    // or when none is set, so the page simply shows the colour theme until it is ready.
    val pageImageUri by remember { viewModel.stringPref(PersonalizationKeys.PAGE_IMAGE) }.collectAsStateWithLifecycle(null)
    val pageImageDimRaw by remember { viewModel.stringPref(PersonalizationKeys.PAGE_IMAGE_DIM) }.collectAsStateWithLifecycle(null)
    val pageImageTextRaw by remember { viewModel.stringPref(PersonalizationKeys.PAGE_IMAGE_TEXT) }.collectAsStateWithLifecycle(null)
    val pageImageBitmap by produceState<ImageBitmap?>(null, pageImageUri, themeMode) {
        // Only decoded while the Picture theme is chosen, so the bitmap is not held otherwise.
        val uri = pageImageUri?.takeIf { themeMode == DataStoreManager.THEME_MODE_IMAGE }
        value =
            if (uri.isNullOrBlank()) {
                null
            } else {
                withContext(Dispatchers.Default) {
                    readLocalImageBytes(uri)?.let { decodeImageBitmap(it) }?.let { PageImage.downscale(it) }
                }
            }
    }
    val pageImage =
        remember(pageImageBitmap, pageImageDimRaw, pageImageTextRaw) {
            val lightText =
                when (pageImageTextRaw) {
                    "LIGHT" -> true
                    "DARK" -> false
                    else -> null
                }
            pageImageBitmap?.let { PageImage.from(it, (pageImageDimRaw?.toIntOrNull() ?: 35) / 100f, lightText) }
        }
    val accentFill =
        remember(themeColorSource, accentFillRaw) {
            if (themeColorSource == DataStoreManager.THEME_COLOR_GRADIENT) ColorFill.decode(accentFillRaw) else null
        }
    val isOfficialBuild by viewModel.isOfficialBuild.collectAsStateWithLifecycle()
    // MiniPlayer visibility: derived, never stored.
    //
    // This used to be a rememberSaveable Boolean written by a LaunchedEffect. Two things went
    // wrong with that. The effect only runs AFTER the first composition, so the first frame drew
    // whatever the initial value said — and rememberSaveable RESTORES a previously saved value,
    // so flipping that initial value from true to false changed nothing on a process that had
    // already saved true. The bar therefore showed, hid, and showed again on every start.
    //
    // Reading it straight from nowPlayingData removes both failure modes: there is no first-frame
    // guess to be wrong, and no saved copy to disagree with the source.
    val isShowMiniPlayer by remember {
        derivedStateOf {
            val item = nowPlayingData?.mediaItem
            item != null && item != GenericMediaItem.EMPTY
        }
    }

    // Now playing screen
    var isShowNowPlaylistScreen by rememberSaveable {
        mutableStateOf(false)
    }

    // Fullscreen
    var isInFullscreen by rememberSaveable {
        mutableStateOf(false)
    }

    var isNavBarVisible by rememberSaveable {
        mutableStateOf(true)
    }

    // The one selected tab of the bottom bar, the glass bar and both rails. Each used to keep its
    // own, starting at Home, so turning the screen (which swaps the bar for the rail on a tablet)
    // lit Home over whatever page was showing.
    var selectedTab by rememberSaveable {
        mutableIntStateOf(BottomNavScreen.Home.ordinal)
    }

    var shouldShowUpdateDialog by rememberSaveable {
        mutableStateOf(false)
    }

    // Every dialog this file raises on its own. Home's launch banner waits until none is up; see
    // LocalAppDialogOpen. (The banner waits for a running update check by itself.)
    val appDialogOpen =
        shouldShowUpdateDialog || showNotificationPermissionDialog ||
            showDesktopNotificationPermissionDialog || sleepTimerState.isDone

    // Set by the first press or wheel scroll anywhere in the app this launch, or by opening Now
    // Playing. A launch banner that has not had its turn yet then waits for a later launch.
    var userStarted by remember {
        mutableStateOf(false)
    }
    LaunchedEffect(isShowNowPlaylistScreen) {
        if (isShowNowPlaylistScreen) userStarted = true
    }

    val hazeState =
        rememberHazeState()

    LaunchedEffect(intent) {
        val intent = intent ?: return@LaunchedEffect
        val data = intent.data
        Logger.d("MainActivity", "onCreate: $data")
        if (data != null) {
            // A link opened while the app is already running: the player may be expanded over
            // everything, and a page the link navigates to would open behind it — which looks
            // exactly like the link doing nothing. Close it first; a song link re-opens playback.
            isShowNowPlaylistScreen = false
            // A Listen Together invite rides on a YouTube Music link (see inviteMessage): join the
            // room rather than playing the song — the room decides what plays.
            val inviteCode =
                // runCatching: an opaque link such as vnd.youtube:ID has no query and throws here.
                runCatching { data.getQueryParameter(INVITE_ROOM_PARAM) }
                    .getOrNull()
                    ?.uppercase()
                    ?.filter { it.isLetterOrDigit() }
                    ?.takeIf { it.isNotBlank() }
            if (inviteCode != null) {
                viewModel.setIntent(null)
                navController.navigate(ListenTogetherDestination(code = inviteCode))
            } else if (data.scheme == "simpmusic" && data.host == "notification") {
                viewModel.setIntent(null)
                navController.navigate(
                    NotificationDestination,
                )
            } else if (data.scheme == "wordbyword" && data.host == "lastfm-auth") {
                // Last.fm sends the user back here after they approve access, carrying the request
                // token: wordbyword://lastfm-auth?token=xxx. The callback is fixed on the API
                // account, which is why the scheme is not "simpmusic".
                val token = data.getQueryParameter("token")
                Logger.d("MainActivity", "Last.fm callback, token present: ${!token.isNullOrEmpty()}")
                viewModel.setIntent(null)
                // Deliberately no navigation: the login screen is almost certainly already open —
                // the browser was opened from it — and navigating would stack a second copy on top
                // of it. The token is handed straight to the shared view model, and the screen
                // closes itself when it sees a session key appear.
                token?.let { viewModel.completeLastfmLogin(it) }
            } else if (data.scheme == "simpmusic" && data.host == "discord-auth") {
                // Discord sends the user back here after they approve SimpMusic (Full builds):
                // simpmusic://discord-auth?code=…&state=…. No navigation, as with Last.fm: the login
                // screen is already open and closes itself once the login is stored.
                Logger.d("MainActivity", "Discord callback, code present: ${!data.getQueryParameter("code").isNullOrEmpty()}")
                viewModel.setIntent(null)
                viewModel.completeDiscordLogin(data.toString())
            } else if (data.host == "simpmusic.org" || data.scheme == "simpmusic") {
                // https://simpmusic.org/app/watch?v=VIDEO_ID
                // https://simpmusic.org/app/playlist?list=PLAYLIST_ID
                // https://simpmusic.org/app/channel/CHANNEL_ID
                // simpmusic://watch?v=VIDEO_ID  (host="watch", no path)
                // simpmusic://playlist?list=PLAYLIST_ID
                // simpmusic://channel/CHANNEL_ID
                val segments = data.pathSegments
                // For simpmusic.org: segments = ["app", "watch"] → appPath = segments[1]
                // For simpmusic://: host IS the appPath (e.g. host="watch"), segments = []
                val appPath =
                    if (data.scheme == "simpmusic") {
                        data.host
                    } else {
                        segments.getOrNull(1)
                    }
                Logger.d("MainActivity", "simpmusic.org deep link, appPath: $appPath")
                // A path added to the when below must also go into APP_LINK_PATHS in AppLinks.kt.
                // Some screens exist only with local tracking on or while signed in to YouTube; see
                // isAppLinkAvailable. Read before setIntent(null): clearing the intent changes this
                // effect's key, and the next frame cancels the effect wherever it is suspended, which
                // would lose a navigation waiting on these reads.
                val localTrackingOn = viewModel.getLocalTrackingEnabled().first() == TRUE
                val youTubeLoggedIn = viewModel.getYouTubeLoggedIn().first() == TRUE
                viewModel.setIntent(null)
                when (appPath) {
                    "watch" -> {
                        data.getQueryParameter("v")?.let { videoId ->
                            viewModel.loadSharedMediaItem(videoId)
                        }
                    }

                    "playlist" -> {
                        data.getQueryParameter("list")?.let { playlistId ->
                            if (playlistId.startsWith("OLAK5uy_")) {
                                navController.navigate(AlbumDestination(browseId = playlistId))
                            } else if (playlistId.startsWith("VL")) {
                                navController.navigate(PlaylistDestination(playlistId = playlistId))
                            } else {
                                navController.navigate(PlaylistDestination(playlistId = "VL$playlistId"))
                            }
                        }
                    }

                    "channel", "c" -> {
                        // simpmusic://channel/UCxxx → segments = ["UCxxx"]
                        // simpmusic.org/app/channel/UCxxx → segments = ["app", "channel", "UCxxx"]
                        val artistId =
                            if (data.scheme == "simpmusic") {
                                segments.firstOrNull()
                            } else {
                                segments.getOrNull(2)
                            }
                        artistId?.let {
                            if (it.startsWith("UC")) {
                                navController.navigate(ArtistDestination(channelId = it))
                            } else {
                                viewModel.makeToast(getString(Res.string.this_link_is_not_supported))
                            }
                        }
                    }

                    "album" -> {
                        data.getQueryParameter("id")?.let { albumId ->
                            navController.navigate(AlbumDestination(browseId = albumId))
                        }
                    }

                    // simpmusic://listen?code=ABCD1234  → Listen Together, joining that room
                    // (the invite link the room screen shares)
                    "listen" -> {
                        val code = data.getQueryParameter("code")?.uppercase()?.filter { it.isLetterOrDigit() }
                        navController.navigate(ListenTogetherDestination(code = code?.takeIf { it.isNotBlank() }))
                    }

                    // simpmusic://library                     → the Library tab
                    // simpmusic://library?type=favorite       → one of its collections
                    // Added for the Playlists widget, whose shortcuts have to reach these
                    // screens from the home screen without the app already running.
                    "library" -> {
                        val type = data.getQueryParameter("type")
                        if (type.isNullOrBlank()) {
                            // simpmusic://library?tab=wrapped → the Library tab on one of its chips,
                            // named as LibraryChipType stores them (a launch banner points at Wrapped).
                            val tab = libraryTabOf(data)
                            if (!isAppLinkAvailable(appPath, tab, localTrackingOn, youTubeLoggedIn)) {
                                viewModel.makeToast(getString(Res.string.this_link_is_not_supported))
                            } else {
                                viewModel.requestLibraryTab(tab)
                                navController.navigate(LibraryDestination)
                            }
                        } else {
                            navController.navigate(LibraryDynamicPlaylistDestination(type = type))
                        }
                    }

                    // simpmusic://analytics — added for the launch banners.
                    "analytics" -> {
                        if (isAppLinkAvailable(appPath, null, localTrackingOn, youTubeLoggedIn)) {
                            navController.navigate(AnalyticsDestination)
                        } else {
                            viewModel.makeToast(getString(Res.string.this_link_is_not_supported))
                        }
                    }

                    // simpmusic://settings — Settings, on its landing page with the Looks.
                    "settings" -> {
                        navController.navigate(SettingsDestination) { launchSingleTop = true }
                    }

                    // simpmusic://player — opens the player over whatever is on screen, for a shortcut
                    // or a widget to land on it. Nothing loaded means nothing to show, so it is ignored.
                    "player" -> {
                        if (viewModel.nowPlayingState.value != null) isShowNowPlaylistScreen = true
                    }

                    // simpmusic://taste — the AI taste card, which sits on Your library. A link of its
                    // own rather than library?tab=your_library, so it can say that the card exists only
                    // while local tracking is on.
                    "taste" -> {
                        if (isAppLinkAvailable(appPath, null, localTrackingOn, youTubeLoggedIn)) {
                            viewModel.requestLibraryTab(LibraryChipType.YOUR_LIBRARY)
                            navController.navigate(LibraryDestination)
                        } else {
                            viewModel.makeToast(getString(Res.string.this_link_is_not_supported))
                        }
                    }

                    // simpmusic://recognize — the Quick Settings tile (Android only): Search with the
                    // song recognition sheet open.
                    "recognize" -> {
                        if (isAppLinkAvailable(appPath, null, localTrackingOn, youTubeLoggedIn)) {
                            viewModel.requestSongRecognition(true)
                            // Single top: already on Search, that screen opens the sheet. A second
                            // copy would race the one leaving for the request.
                            navController.navigate(SearchDestination) { launchSingleTop = true }
                        } else {
                            viewModel.makeToast(getString(Res.string.this_link_is_not_supported))
                        }
                    }

                    else -> {
                        viewModel.makeToast(getString(Res.string.this_link_is_not_supported))
                    }
                }
            } else {
                Logger.d("MainActivity", "onCreate: $data")
                when (val path = data.pathSegments.firstOrNull()) {
                    "playlist" -> {
                        data
                            .getQueryParameter("list")
                            ?.let { playlistId ->
                                viewModel.setIntent(null)
                                if (playlistId.startsWith("OLAK5uy_")) {
                                    navController.navigate(
                                        AlbumDestination(
                                            browseId = playlistId,
                                        ),
                                    )
                                } else if (playlistId.startsWith("VL")) {
                                    navController.navigate(
                                        PlaylistDestination(
                                            playlistId = playlistId,
                                        ),
                                    )
                                } else {
                                    navController.navigate(
                                        PlaylistDestination(
                                            playlistId = "VL$playlistId",
                                        ),
                                    )
                                }
                            }
                    }

                    "channel", "c" -> {
                        data.lastPathSegment?.let { artistId ->
                            if (artistId.startsWith("UC")) {
                                viewModel.setIntent(null)
                                navController.navigate(
                                    ArtistDestination(
                                        channelId = artistId,
                                    ),
                                )
                            } else {
                                viewModel.makeToast(
                                    getString(
                                        Res.string.this_link_is_not_supported,
                                    ),
                                )
                            }
                        }
                    }

                    // music.youtube.com/browse/<id>: albums (MPREb_…), artists (UC…), playlists (VL…)
                    "browse" -> {
                        val browseId = data.pathSegments.getOrNull(1)
                        viewModel.setIntent(null)
                        when {
                            browseId == null -> Unit
                            browseId.startsWith("MPRE") -> navController.navigate(AlbumDestination(browseId = browseId))
                            browseId.startsWith("UC") -> navController.navigate(ArtistDestination(channelId = browseId))
                            browseId.startsWith("VL") -> navController.navigate(PlaylistDestination(playlistId = browseId))
                            else -> viewModel.makeToast(getString(Res.string.this_link_is_not_supported))
                        }
                    }

                    else -> {
                        when {
                            path == "watch" -> data.getQueryParameter("v")
                            data.host == "youtu.be" -> path
                            else -> null
                        }?.let { videoId ->
                            viewModel.setIntent(null)
                            viewModel.loadSharedMediaItem(videoId)
                        }
                    }
                }
            }
        }
    }

    LaunchedEffect(updateData) {
        val response = updateData ?: return@LaunchedEffect
        // Only a NEWER release is offered. This used to compare the tags for inequality, which told a
        // build ahead of the latest release (dev, beta) to "update" back down to it, and told every
        // F-Droid-channel user to update on each launch: that channel's tag carries no leading "v".
        if (viewModel.showedUpdateDialog && VersionManager.isBehind(response.tagName)) {
            shouldShowUpdateDialog = true
        }
    }

    val navBackStackEntry by navController.currentBackStackEntryAsState()
    LaunchedEffect(navBackStackEntry) {
        Logger.d("MainActivity", "Current destination: ${navBackStackEntry?.destination?.route}")
        if (navBackStackEntry?.destination?.route?.contains("FullscreenDestination") == true) {
            isShowNowPlaylistScreen = false
        }
        // Wrapped counts as fullscreen for the same reason the video player does: it is a
        // full-bleed reel, and the rail and the mini player would sit on top of the card the user
        // is meant to be reading — and on top of every card captured as a share image.
        isInFullscreen = navBackStackEntry?.destination?.hierarchy?.any {
            it.hasRoute(FullscreenDestination::class) || it.hasRoute(WrappedDestination::class)
        } == true
    }
    // Login pages are WebViews. A WebView must not be recorded into the offscreen layers the
    // glass (layerBackdrop) and blur (hazeSource) effects draw from: on Vulkan HWUI (Samsung and
    // other recent phones) drawing a WebView into an offscreen layer with a render effect aborts
    // the process, which Android reports as "WebView caused <app> to crash".
    val isWebViewScreen =
        navBackStackEntry?.destination?.hierarchy?.any {
            it.hasRoute(LoginDestination::class) ||
                it.hasRoute(SpotifyLoginDestination::class) ||
                it.hasRoute(DiscordLoginDestination::class) ||
                it.hasRoute(LastfmLoginDestination::class)
        } == true
    LaunchedEffect(showAnalyticsTab) {
        // Turning tracking off removes the Analytics tab, so leaving the user standing on it would
        // strand them on a screen no tab points at anymore.
        if (!showAnalyticsTab &&
            navBackStackEntry?.destination?.hierarchy?.any {
                it.hasRoute(AnalyticsDestination::class)
            } == true
        ) {
            selectedTab = BottomNavScreen.Home.ordinal
            navController.navigate(HomeDestination) {
                popUpTo(navController.graph.startDestinationId) {
                    saveState = true
                }
                launchSingleTop = true
                restoreState = true
            }
        }
    }
    LaunchedEffect(showMixForYouTab) {
        // Same for signing out of YouTube: the Mix for you tab goes away, so nobody may be left
        // standing on a screen that has no mixes to show and no tab pointing at it.
        if (!showMixForYouTab &&
            navBackStackEntry?.destination?.hierarchy?.any {
                it.hasRoute(MixForYouDestination::class)
            } == true
        ) {
            selectedTab = BottomNavScreen.Home.ordinal
            navController.navigate(HomeDestination) {
                popUpTo(navController.graph.startDestinationId) {
                    saveState = true
                }
                launchSingleTop = true
                restoreState = true
            }
        }
    }
    var isScrolledToTop by rememberSaveable {
        mutableStateOf(false)
    }
    val isTablet = windowSize.isWidthAtLeastBreakpoint(WIDTH_DP_MEDIUM_LOWER_BOUND)
    // A phone turned sideways is as wide as a small tablet (about 914 x 411dp), so on width alone it
    // took the tablet shell: a flat rail, a floating mini player and a 35% Now Playing panel, which
    // left the page a sliver and dropped every bit of glass the phone shell draws. Height is what
    // tells the two apart. Desktop keeps deciding on width alone.
    val isCompactHeight = !windowSize.isHeightAtLeastBreakpoint(HEIGHT_DP_MEDIUM_LOWER_BOUND)
    // The rail, the floating mini player and (in landscape) the Now Playing side panel; otherwise
    // the phone shell: the bottom bar and the Now Playing sheet.
    val useRailShell = isTablet && (isDesktopShell || !isCompactHeight)
    // The phone shell in a wide, short window, where the bar carries the mini player on its own row.
    val isPhoneLandscape = !isDesktopShell && isTablet && isCompactHeight
    val isTabletLandscape = useRailShell && currentOrientation() == Orientation.LANDSCAPE
    // Real tablets with liquid glass on get the glass rail, floating over the page. Login pages are
    // WebViews and are never recorded as a backdrop (see isWebViewScreen), so the glass would have
    // nothing to refract there: they keep the flat rail.
    val useGlassRail =
        useRailShell && !isDesktopShell && isLiquidGlassEnabled == TRUE && !isWebViewScreen
    // Fullscreen (video, Wrapped) shows no rail at all, glass or flat.
    val showGlassRail = useGlassRail && !isInFullscreen
    // Shown, never written back: right after a rotation the settings behind the Analytics and Mix
    // tabs read as off until DataStore answers, and storing Home then would lose the tab in use.
    val highlightedTab =
        when {
            selectedTab == BottomNavScreen.Analytics.ordinal && !showAnalyticsTab -> BottomNavScreen.Home.ordinal
            selectedTab == BottomNavScreen.MixForYou.ordinal && !showMixForYouTab -> BottomNavScreen.Home.ordinal
            else -> selectedTab
        }
    val onSelectTab: (Int) -> Unit = { selectedTab = it }

    AppTheme(
        themeMode = themeMode,
        themeColorSource = themeColorSource,
        customThemeColor = parseThemeColorHex(customThemeColorHex),
        // The setting governs Desktop too, the same as Android: off, every glass surface draws flat.
        liquidGlassEnabled = isLiquidGlassEnabled == TRUE,
        glassStyle = glassStyle,
        batterySaver = isBatterySaver == TRUE,
        largeTitles = isLargeTitles == TRUE,
        appleLayout = isAppleLayout == TRUE,
        useInter = appFont != DataStoreManager.FONT_POPPINS,
        pageFill = pageFill,
        accentFill = accentFill,
        pageImage = pageImage,
    ) {
        if (!isOfficialBuild) {
            UnofficialBuildScreen()
            return@AppTheme
        }
        // Read inside AppTheme so MaterialTheme reflects the resolved scheme.
        val isLightScheme = MaterialTheme.colorScheme.background.luminance() > 0.5f

        // The desktop shell is a window colour with panels floating on it. The two schemes mirror
        // each other: the window takes the extreme (pure black / pure white) and the panel steps
        // one shade back towards the middle, so the panels read as raised either way.
        val desktopWindow = if (isLightScheme) desktopWindowLight else desktopWindowDark
        val desktopPanel =
            if (isLightScheme) MaterialTheme.colorScheme.surfaceContainer else desktopPanelDark

        // Backdrop base must match the page, so glass over an empty area reads as the page itself.
        // On Desktop the page is the panel: its colour is painted outside the recorded layer, and
        // colorScheme.background carries the seed's hue, which the glass's saturation boost brings out.
        // A gradient page (phones only) is recorded as the brush it is painted with.
        val backdrop =
            rememberBackdrop(
                if (isDesktopShell) desktopPanel else MaterialTheme.colorScheme.background,
                LocalPageBrush.current?.takeIf { !isDesktopShell },
            )
        // A custom gradient page is painted once, behind the whole scaffold, which is then clear.
        val pageBrush = LocalPageBrush.current?.takeIf { !isDesktopShell }
        // Liquid-glass menus: while the page is recorded as a backdrop, a menu can be drawn in this
        // window as the same glass as the nav bar instead of in a pop-up window. The overlay sits
        // AFTER the scaffold, a sibling of the backdrop source — never inside it.
        val pageIsBackdropSource =
            !isWebViewScreen &&
                isLiquidGlassEnabled == TRUE &&
                (!useRailShell || !isInFullscreen)
        val glassMenuHost = remember(backdrop) { GlassMenuHost(backdrop) }
        // Never read here: only the playing indicators read it, so a pause redraws those alone.
        val playbackActive =
            remember(viewModel) { viewModel.controllerState.map { it.isPlaying }.distinctUntilChanged() }
                .collectAsStateWithLifecycle(false)
        CompositionLocalProvider(
            LocalPlaybackActive provides playbackActive,
            // Phones: the sheet covers the whole window. A tablet or Desktop panel sits beside it.
            LocalCoveredByNowPlaying provides (isShowNowPlaylistScreen && !isTabletLandscape),
            LocalGlassMenuHost provides glassMenuHost.takeIf { pageIsBackdropSource && menuStyle != MENU_STYLE_FROSTED },
            LocalTopBarStyle provides (topBarStyle ?: TOP_BAR_DEFAULT),
        ) {
        Box(Modifier.fillMaxSize()) {
        Scaffold(
            // Watches for userStarted without consuming anything. Dialogs and sheets are windows or
            // layers of their own, so a press inside one (closing the update dialog, say) does not count.
            modifier =
                (if (pageBrush != null) Modifier.background(pageBrush) else Modifier)
                    .then(
                        // Edge to edge, a phone's camera cutout sits over the page once the screen is
                        // turned. The page keeps clear of it, and the strip beside it is painted the
                        // page's own colour (the brush above already covers it) instead of showing
                        // the window behind. Fullscreen video still runs under it, as players do.
                        if (isDesktopShell || isInFullscreen) {
                            Modifier
                        } else {
                            (if (pageBrush == null) Modifier.background(MaterialTheme.colorScheme.background) else Modifier)
                                .windowInsetsPadding(WindowInsets.displayCutout.only(WindowInsetsSides.Horizontal))
                        },
                    ).pointerInput(Unit) {
                    awaitPointerEventScope {
                        while (!userStarted) {
                            val type = awaitPointerEvent(PointerEventPass.Initial).type
                            if (type == PointerEventType.Press || type == PointerEventType.Scroll) {
                                userStarted = true
                            }
                        }
                    }
                },
            containerColor =
                when {
                    isDesktopShell -> desktopWindow
                    pageBrush != null -> Color.Transparent
                    else -> MaterialTheme.colorScheme.background
                },
            bottomBar = {
                if (!useRailShell) {
                    AnimatedVisibility(
                        isNavBarVisible,
                        enter = fadeIn() + slideInHorizontally(),
                        exit = fadeOut(),
                    ) {
                        // On Android both materials go through the folding bar, which draws the mini
                        // player itself. Desktop keeps the always-open flat bar under its own one.
                        val useFoldingBar = getPlatform() == Platform.Android || isLiquidGlassEnabled == TRUE
                        Column {
                            AnimatedVisibility(
                                isShowMiniPlayer && !useFoldingBar && isLiquidGlassEnabled == DataStoreManager.FALSE,
                                enter = fadeIn() + slideInHorizontally(),
                                exit = fadeOut(),
                            ) {
                                MiniPlayer(
                                    Modifier
                                        // 56dp card + the 4dp gap below.
                                        .height(60.dp)
                                        .fillMaxWidth()
                                        .padding(
                                            // The bottom bar's own 16dp, so both edges line up.
                                            horizontal = 16.dp,
                                        ).padding(
                                            bottom = 4.dp,
                                        ),
                                    backdrop = backdrop,
                                    navController = navController,
                                    onClick = {
                                        isShowNowPlaylistScreen = true
                                    },
                                    onClose = {
                                        viewModel.stopPlayer()
                                        viewModel.isServiceRunning = false
                                    },
                                )
                            }
                            if (useFoldingBar) {
                                LiquidGlassAppBottomNavigationBar(
                                    navController = navController,
                                    backdrop = backdrop,
                                    viewModel = viewModel,
                                    selectedIndex = highlightedTab,
                                    onSelectedIndexChange = onSelectTab,
                                    onOpenNowPlaying = { isShowNowPlaylistScreen = true },
                                    isScrolledToTop = isScrolledToTop,
                                    showAnalyticsTab = showAnalyticsTab,
                                    showMixForYouTab = showMixForYouTab,
                                    liquidGlass = isLiquidGlassEnabled == TRUE,
                                    inlineMiniPlayer = isPhoneLandscape,
                                ) { klass ->
                                    viewModel.reloadDestination(klass)
                                }
                            } else {
                                AppBottomNavigationBar(
                                    navController = navController,
                                    selectedIndex = highlightedTab,
                                    onSelectedIndexChange = onSelectTab,
                                    showAnalyticsTab = showAnalyticsTab,
                                    showMixForYouTab = showMixForYouTab,
                                ) { klass ->
                                    viewModel.reloadDestination(klass)
                                }
                            }
                        }
                    }
                }
            },
            content = { innerPadding ->
                Box(
                    Modifier
                        .fillMaxSize()
                        .then(
                            if (isLiquidGlassEnabled == TRUE && !useRailShell && !isWebViewScreen) {
                                Modifier.glassMenuHostSource(glassMenuHost)
                            } else {
                                Modifier
                            },
                        ),
                ) {
                    val tabletMiniPlayer: @Composable (Modifier) -> Unit = { modifier ->
                        androidx.compose.animation.AnimatedVisibility(
                            // Not while the Now Playing panel is open beside the page on an Android
                            // tablet: the panel is the player. Desktop keeps its capsule, which carries
                            // the volume and the queue.
                            visible =
                                isShowMiniPlayer && useRailShell && !isInFullscreen &&
                                    !(isTabletLandscape && isShowNowPlaylistScreen && !isDesktopShell),
                            modifier = modifier,
                            enter = fadeIn() + slideInHorizontally(),
                            exit = fadeOut(),
                        ) {
                            MiniPlayer(
                                if (getPlatform() == Platform.Android) {
                                    Modifier
                                        // Glass keeps its 52dp card; the flat one is 56dp.
                                        .height(if (isLiquidGlassEnabled == TRUE) 56.dp else 60.dp)
                                        .fillMaxWidth(0.8f)
                                        .padding(
                                            horizontal = 12.dp,
                                        ).padding(
                                            bottom = 4.dp,
                                        )
                                } else {
                                    // Floating capsule, Apple Music style: a fixed size so it never
                                    // stretches to the window width, and no haze at all — the capsule
                                    // paints its own liquid glass. Layering haze underneath blurs the
                                    // same pixels twice and reads as a dark smear, not glass.
                                    // padding BEFORE height: the other way round the bottom margin
                                    // eats into the 72dp and the capsule ends up 52dp tall.
                                    // 60dp is the floor for this layout: the content row is centred
                                    // on the capsule's axis and the 16dp progress box hangs off the
                                    // bottom, so the height has to cover the taller of the artwork
                                    // (32dp) and the two text lines (~33dp), plus that 16dp, plus a
                                    // gap. Going lower means shrinking the artwork again.
                                    Modifier
                                        .wrapContentWidth()
                                        .padding(bottom = 20.dp)
                                        .height(60.dp)
                                },
                                backdrop = backdrop,
                                navController = navController,
                                onClick = {
                                    isShowNowPlaylistScreen = true
                                },
                                onClose = {
                                    viewModel.stopPlayer()
                                    viewModel.isServiceRunning = false
                                },
                                // The page lives in the Now Playing panel, so the panel opens with it.
                                onOpenFullscreenLyrics = {
                                    viewModel.requestFullscreenLyrics()
                                    isShowNowPlaylistScreen = true
                                },
                            )
                        }
                    }
                    Row(
                        Modifier.fillMaxSize(),
                    ) {
                        // Everything left of Now Playing. On Desktop the capsule player sits on the centre of
                        // this whole area, sidebar included, so it lives here rather than in the content panel,
                        // which is both narrower than the capsule and clipped; and the area is what its glass
                        // records, so the part over the sidebar refracts the sidebar instead of nothing.
                        Box(
                            Modifier
                                .weight(1f)
                                .fillMaxHeight(),
                        ) {
                            Row(
                                Modifier
                                    .fillMaxSize()
                                    .then(
                                        // Desktop only: its capsule player and glass menus refract this whole
                                        // area, sidebar included. Android tablets record the content panel below
                                        // instead (phones, upright or sideways, record the box further up).
                                        // Never both: the panel sits INSIDE this Row, so recording the same layer
                                        // here as well began a second recording of it while this one was still
                                        // open, and Android threw "Recording currently in progress" from the
                                        // draw pass — the crash on turning the screen with liquid glass on.
                                        if (isLiquidGlassEnabled == TRUE &&
                                            isDesktopShell &&
                                            useRailShell &&
                                            !isInFullscreen &&
                                            !isWebViewScreen
                                        ) {
                                            Modifier.glassMenuHostSource(glassMenuHost)
                                        } else {
                                            Modifier
                                        },
                                    ),
                            ) {
                                if (useRailShell && !isInFullscreen) {
                                    if (isDesktopShell) {
                                        DesktopSidebar(
                                            navController = navController,
                                            containerColor = desktopPanel,
                                            showAnalyticsTab = showAnalyticsTab,
                                            showMixForYouTab = showMixForYouTab,
                                            // No end padding: the content panel's own 8dp is the gap between the two.
                                            modifier = Modifier.padding(start = 8.dp, top = 8.dp, bottom = 8.dp),
                                        ) { klass ->
                                            viewModel.reloadDestination(klass)
                                        }
                                    } else if (!useGlassRail) {
                                        AppNavigationRail(
                                            navController = navController,
                                            selectedIndex = highlightedTab,
                                            onSelectedIndexChange = onSelectTab,
                                            showAnalyticsTab = showAnalyticsTab,
                                            showMixForYouTab = showMixForYouTab,
                                        ) { klass ->
                                            viewModel.reloadDestination(klass)
                                        }
                                    }
                                }
                                // Desktop only: the content sits in its own rounded panel floating on a
                                // pure black window, Spotify style, while the rail stays flat black
                                // outside it. Phones keep one continuous surface — the inset only reads
                                // as deliberate when there is a window frame around it.
                                Box(
                                    Modifier
                                        .fillMaxSize()
                                        .weight(1f)
                                        .then(
                                            if (isDesktopShell) {
                                                Modifier
                                                    .padding(8.dp)
                                                    .clip(RoundedCornerShape(12.dp))
                                                    .background(desktopPanel)
                                            } else {
                                                Modifier
                                            },
                                        ),
                                ) {
                                    Box(
                                        Modifier
                                            .fillMaxSize()
                                            .then(
                                                // Tablets record the page here (and track it for the glass menus);
                                                // Desktop records it on the Row above, which takes in the sidebar as
                                                // well. The mini player and the glass rail are siblings below, never
                                                // inside the source they refract.
                                                if (isLiquidGlassEnabled == TRUE &&
                                                    !isDesktopShell &&
                                                    useRailShell &&
                                                    !isInFullscreen &&
                                                    !isWebViewScreen
                                                ) {
                                                    Modifier.glassMenuHostSource(glassMenuHost)
                                                } else {
                                                    Modifier
                                                },
                                            ).hazeSource(hazeState),
                                    ) {
                                        CompositionLocalProvider(
                                            LocalAppDialogOpen provides appDialogOpen,
                                            LocalNowPlayingOpen provides isShowNowPlaylistScreen,
                                            LocalUserStarted provides userStarted,
                                        ) {
                                            // Always this wrapper, only its padding changes: wrapping the
                                            // graph conditionally would rebuild the NavHost, and every page
                                            // in it, whenever the glass rail comes or goes.
                                            Box(
                                                Modifier
                                                    .fillMaxSize()
                                                    .then(
                                                        // Clear of the glass rail floating over this panel.
                                                        if (showGlassRail) {
                                                            Modifier
                                                                .windowInsetsPadding(WindowInsets.safeDrawing.only(WindowInsetsSides.Start))
                                                                .padding(start = LiquidGlassNavigationRailFootprint)
                                                        } else {
                                                            Modifier
                                                        },
                                                    ),
                                            ) {
                                                AppNavigationGraph(
                                                    innerPadding = innerPadding,
                                                    navController = navController,
                                                    hideNavBar = {
                                                        isNavBarVisible = false
                                                    },
                                                    showNavBar = {
                                                        isNavBarVisible = true
                                                    },
                                                    showNowPlayingSheet = {
                                                        isShowNowPlaylistScreen = true
                                                    },
                                                    onScrolling = {
                                                        isScrolledToTop = it
                                                    },
                                                )
                                            }
                                        }
                                    }
                                    if (showGlassRail) {
                                        // A sibling of the box above, which records the page it refracts;
                                        // inside that box the glass would draw into its own source.
                                        LiquidGlassNavigationRail(
                                            navController = navController,
                                            backdrop = backdrop,
                                            selectedIndex = highlightedTab,
                                            onSelectedIndexChange = onSelectTab,
                                            showAnalyticsTab = showAnalyticsTab,
                                            showMixForYouTab = showMixForYouTab,
                                            modifier = Modifier.align(Alignment.CenterStart),
                                        ) { klass ->
                                            viewModel.reloadDestination(klass)
                                        }
                                    }
                                    if (!isDesktopShell) {
                                        tabletMiniPlayer(
                                            Modifier
                                                .padding(innerPadding)
                                                // Centred on the page, not under the glass rail.
                                                .padding(start = if (showGlassRail) LiquidGlassNavigationRailFootprint else 0.dp)
                                                .align(Alignment.BottomCenter),
                                        )
                                    }
                                }
                            }
                            if (isDesktopShell) {
                                tabletMiniPlayer(Modifier.padding(innerPadding).align(Alignment.BottomCenter))
                            }
                        }
                        if (useRailShell && isTabletLandscape && !isInFullscreen) {
                            AnimatedVisibility(
                                isShowNowPlaylistScreen,
                                enter = expandHorizontally() + fadeIn(),
                                exit = fadeOut() + shrinkHorizontally(),
                            ) {
                                Row(
                                    Modifier
                                        .fillMaxHeight()
                                        // The width Now Playing has always had: `fillMaxWidth(0.35f)` of what the
                                        // 80dp NavigationRail left in this Row. The rail and the sidebar now sit
                                        // inside the weighted Box, so that share is taken by hand from the Row's
                                        // own width; otherwise it would follow the sidebar. On Desktop it is 8dp
                                        // less, the spacer it no longer has, so the card keeps its exact size.
                                        .layout { measurable, constraints ->
                                            val width =
                                                (
                                                    ((constraints.maxWidth - 80.dp.roundToPx()) * 0.35f).roundToInt() -
                                                        if (isDesktopShell) 8.dp.roundToPx() else 0
                                                ).coerceIn(0, constraints.maxWidth)
                                            val placeable = measurable.measure(constraints.copy(minWidth = width, maxWidth = width))
                                            layout(placeable.width, placeable.height) { placeable.placeRelative(0, 0) }
                                        },
                                ) {
                                    // On Desktop the content panel's own 8dp end padding is already the gap,
                                    // the same 8dp it keeps from the sidebar; a spacer here doubled it.
                                    if (!isDesktopShell) Spacer(Modifier.width(8.dp))
                                    Box(
                                        Modifier
                                            .padding(
                                                innerPadding.copy(
                                                    start = 0.dp,
                                                    top = 0.dp,
                                                    bottom = 0.dp,
                                                ),
                                            ).then(
                                                // Matches the inset of the content panel so the two
                                                // read as a pair of floating cards, not one panel
                                                // with a seam down the middle.
                                                if (isDesktopShell) {
                                                    Modifier.padding(top = 8.dp, end = 8.dp, bottom = 8.dp)
                                                } else {
                                                    Modifier
                                                },
                                            ).clip(
                                                RoundedCornerShape(12.dp),
                                            ).then(
                                                if (isDesktopShell) {
                                                    Modifier.background(desktopPanel)
                                                } else {
                                                    Modifier
                                                },
                                            ),
                                    ) {
                                        ForceDarkContent {
                                            NowPlayingScreenContent(
                                                navController = navController,
                                                sharedViewModel = viewModel,
                                                isExpanded = true,
                                                dismissIcon = SimpIcons.ArrowForwardIos,
                                                isSidePanel = true,
                                            ) {
                                                isShowNowPlaylistScreen = false
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }

                if (isShowNowPlaylistScreen && !isTabletLandscape) {
                    // The sheet inherits this tree's locals; it is what covers, not what is covered.
                    CompositionLocalProvider(LocalCoveredByNowPlaying provides false) {
                        ForceDarkContent {
                            NowPlayingScreen(
                                navController = navController,
                            ) {
                                isShowNowPlaylistScreen = false
                            }
                        }
                    }
                }

                if (sleepTimerState.isDone) {
                    Logger.w("MainActivity", "Sleep Timer Done: $sleepTimerState")
                    AlertDialog(
                        properties =
                            DialogProperties(
                                dismissOnBackPress = false,
                                dismissOnClickOutside = false,
                            ),
                        onDismissRequest = {
                            viewModel.stopSleepTimer()
                        },
                        confirmButton = {
                            TextButton(onClick = {
                                viewModel.stopSleepTimer()
                            }) {
                                Text(
                                    stringResource(Res.string.yes),
                                    style = typo().bodySmall,
                                )
                            }
                        },
                        text = {
                            Text(
                                stringResource(Res.string.sleep_timer_off),
                                style = typo().labelSmall,
                            )
                        },
                        title = {
                            Text(
                                stringResource(Res.string.good_night),
                                style = typo().bodySmall,
                            )
                        },
                    )
                }

                if (shouldShowUpdateDialog) {
                    val response = updateData ?: return@Scaffold
                    AlertDialog(
                        properties =
                            DialogProperties(
                                dismissOnBackPress = false,
                                dismissOnClickOutside = false,
                            ),
                        onDismissRequest = {
                            shouldShowUpdateDialog = false
                            viewModel.showedUpdateDialog = false
                        },
                        confirmButton = {
                            TextButton(
                                onClick = {
                                    shouldShowUpdateDialog = false
                                    viewModel.showedUpdateDialog = false
                                    openUrl("https://simpmusic.org/download")
                                },
                            ) {
                                Text(
                                    stringResource(Res.string.download),
                                    style = typo().bodySmall,
                                )
                            }
                        },
                        dismissButton = {
                            TextButton(
                                onClick = {
                                    shouldShowUpdateDialog = false
                                    viewModel.showedUpdateDialog = false
                                },
                            ) {
                                Text(
                                    stringResource(Res.string.cancel),
                                    style = typo().bodySmall,
                                )
                            }
                        },
                        title = {
                            Text(
                                stringResource(Res.string.update_available),
                                style = typo().labelSmall,
                            )
                        },
                        text = {
                            val formatted =
                                response.releaseTime?.let { input ->
                                    try {
                                        val instant = kotlin.time.Instant.parse(input)
                                        val dateTime = instant.toLocalDateTime(TimeZone.currentSystemDefault())
                                        dateTime.format(
                                            LocalDateTime.Format {
                                                day()
                                                char(' ')
                                                monthName(MonthNames.ENGLISH_ABBREVIATED)
                                                char(' ')
                                                year()
                                                char(' ')
                                                hour()
                                                char(':')
                                                minute()
                                                char(':')
                                                second()
                                            },
                                        )
                                    } catch (e: Exception) {
                                        stringResource(Res.string.unknown)
                                    }
                                } ?: stringResource(Res.string.unknown)

                            val updateMessage =
                                runBlocking {
                                    getString(
                                        Res.string.update_message,
                                        response.tagName,
                                        formatted,
                                        // values-iw/values-in still carry an old %3$s; Compose Resources indexes
                                        // args without a bounds check, so omitting it crashes the dialog
                                        "",
                                    )
                                }
                            Column(
                                Modifier
                                    .heightIn(
                                        max = 400.dp,
                                    ).verticalScroll(
                                        rememberScrollState(),
                                    ),
                            ) {
                                Text(
                                    text = updateMessage,
                                    style = typo().labelMedium,
                                    modifier =
                                        Modifier.padding(
                                            vertical = 8.dp,
                                        ),
                                )
                                Markdown(
                                    response.body,
                                    typography =
                                        markdownTypography(
                                            h1 = typo().labelLarge,
                                            h2 = typo().labelMedium,
                                            h3 = typo().labelSmall,
                                            text = typo().bodySmall,
                                            bullet = typo().bodySmall,
                                            paragraph = typo().bodySmall,
                                            textLink =
                                                TextLinkStyles(
                                                    SpanStyle(
                                                        fontSize = 11.sp,
                                                        fontWeight = FontWeight.Normal,
                                                        fontFamily = fontFamily(),
                                                        textDecoration = TextDecoration.Underline,
                                                    ),
                                                ),
                                        ),
                                )
                            }
                        },
                    )
                }

                if (showNotificationPermissionDialog || showDesktopNotificationPermissionDialog) {
                    var doNotShowAgain by remember { mutableStateOf(false) }
                    val dismissPermissionDialog = {
                        if (showDesktopNotificationPermissionDialog) {
                            onDismissDesktopNotificationPermissionDialog(doNotShowAgain)
                        } else {
                            viewModel.dismissNotificationPermissionDialog(doNotShowAgain)
                        }
                    }
                    AlertDialog(
                        onDismissRequest = {
                            dismissPermissionDialog()
                        },
                        confirmButton = {
                            TextButton(
                                onClick = {
                                    if (showDesktopNotificationPermissionDialog) {
                                        onOpenDesktopNotificationSettings(doNotShowAgain)
                                    } else {
                                        viewModel.dismissNotificationPermissionDialog(doNotShowAgain)
                                    }
                                },
                            ) {
                                Text(
                                    stringResource(
                                        if (showDesktopNotificationPermissionDialog) {
                                            Res.string.settings
                                        } else {
                                            Res.string.yes
                                        },
                                    ),
                                    style = typo().bodySmall,
                                )
                            }
                        },
                        dismissButton =
                            if (showDesktopNotificationPermissionDialog) {
                                {
                                    TextButton(onClick = dismissPermissionDialog) {
                                        Text(
                                            stringResource(Res.string.cancel),
                                            style = typo().bodySmall,
                                        )
                                    }
                                }
                            } else {
                                null
                            },
                        title = {
                            Text(
                                stringResource(Res.string.notification),
                                style = typo().labelSmall,
                            )
                        },
                        text = {
                            Column {
                                Text(
                                    stringResource(Res.string.this_app_needs_to_access_your_notification),
                                    style = typo().bodySmall,
                                )
                                Spacer(modifier = Modifier.height(8.dp))
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    modifier =
                                        Modifier
                                            .clickable { doNotShowAgain = !doNotShowAgain }
                                            .fillMaxWidth(),
                                ) {
                                    Checkbox(
                                        checked = doNotShowAgain,
                                        onCheckedChange = { doNotShowAgain = it },
                                    )
                                    Spacer(modifier = Modifier.width(5.dp))
                                    Text(
                                        stringResource(Res.string.do_not_show_again),
                                        style = typo().bodySmall,
                                    )
                                }
                            }
                        },
                    )
                }
            },
        )
        GlassMenuOverlay(host = glassMenuHost)
        }
        }
    }
}
