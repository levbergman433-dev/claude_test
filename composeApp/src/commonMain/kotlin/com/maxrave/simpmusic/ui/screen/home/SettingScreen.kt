package com.maxrave.simpmusic.ui.screen.home

import com.maxrave.simpmusic.ui.theme.LocalLargeTitles
import com.maxrave.simpmusic.ui.component.largeTitleStyle
import com.maxrave.simpmusic.ui.component.applePageTitleStyle
import com.maxrave.simpmusic.ui.theme.LocalLiquidGlassEnabled
import com.maxrave.simpmusic.ui.component.LiquidGlassIconButton
import com.maxrave.simpmusic.expect.ui.rememberBackdrop
import com.maxrave.simpmusic.expect.ui.layerBackdrop
import com.maxrave.simpmusic.ui.theme.LocalPageBrush
import com.maxrave.simpmusic.ui.theme.activePreset
import androidx.compose.animation.core.animateFloatAsState
import simpmusic.composeapp.generated.resources.settings_look_custom
import simpmusic.composeapp.generated.resources.settings_summary_discord
import simpmusic.composeapp.generated.resources.settings_summary_not_connected
import simpmusic.composeapp.generated.resources.settings_summary_storage_used
import simpmusic.composeapp.generated.resources.settings_summary_storage
import simpmusic.composeapp.generated.resources.settings_summary_version
import simpmusic.composeapp.generated.resources.theme_mode_black
import com.maxrave.simpmusic.expect.ui.LoginSyncDialog
import simpmusic.composeapp.generated.resources.login_sync_section
import simpmusic.composeapp.generated.resources.login_sync_android_title
import simpmusic.composeapp.generated.resources.login_sync_desktop_title
import simpmusic.composeapp.generated.resources.login_sync_android_description
import simpmusic.composeapp.generated.resources.login_sync_desktop_description
import com.maxrave.simpmusic.expect.ui.openEqResult
import simpmusic.composeapp.generated.resources.equalizer_type
import simpmusic.composeapp.generated.resources.equalizer_type_built_in
import simpmusic.composeapp.generated.resources.equalizer_type_system
import simpmusic.composeapp.generated.resources.open_system_equalizer
import simpmusic.composeapp.generated.resources.use_your_system_equalizer
import com.maxrave.simpmusic.expect.ui.filePickerResult
import com.maxrave.simpmusic.ui.navigation.destination.home.AppLogDestination
import simpmusic.composeapp.generated.resources.preferred_audio_language
import simpmusic.composeapp.generated.resources.preferred_audio_language_message
import simpmusic.composeapp.generated.resources.original_audio
import simpmusic.composeapp.generated.resources.lyrics_offset
import simpmusic.composeapp.generated.resources.lyrics_offset_value
import simpmusic.composeapp.generated.resources.lyrics_offset_message
import simpmusic.composeapp.generated.resources.lyrics_offset_invalid
import simpmusic.composeapp.generated.resources.developer_option
import simpmusic.composeapp.generated.resources.app_log
import simpmusic.composeapp.generated.resources.app_log_description
import com.maxrave.simpmusic.ui.component.LIST_MARQUEE_ITERATIONS
import simpmusic.composeapp.generated.resources.fill_gradient
import simpmusic.composeapp.generated.resources.menu_button_size_xl
import simpmusic.composeapp.generated.resources.menu_button_size_large
import simpmusic.composeapp.generated.resources.menu_button_size_default
import simpmusic.composeapp.generated.resources.menu_button_size
import simpmusic.composeapp.generated.resources.profile_badge_name_message
import com.maxrave.simpmusic.ui.component.BadgeFont
import com.maxrave.simpmusic.ui.component.BadgeIcon
import com.maxrave.simpmusic.ui.component.ColorFillDialog
import com.maxrave.simpmusic.ui.theme.ColorFill
import com.maxrave.simpmusic.ui.theme.GradientType
import com.maxrave.simpmusic.ui.theme.PersonalizationKeys
import com.maxrave.simpmusic.ui.theme.hexToColor
import com.maxrave.simpmusic.ui.theme.toHex
import com.maxrave.simpmusic.expect.ui.photoPickerResult
import simpmusic.composeapp.generated.resources.theme_mode_custom
import simpmusic.composeapp.generated.resources.theme_color_gradient
import simpmusic.composeapp.generated.resources.profile_badge
import simpmusic.composeapp.generated.resources.profile_badge_description
import simpmusic.composeapp.generated.resources.profile_badge_name
import simpmusic.composeapp.generated.resources.profile_badge_name_default
import simpmusic.composeapp.generated.resources.profile_badge_picture
import simpmusic.composeapp.generated.resources.profile_badge_picture_youtube
import simpmusic.composeapp.generated.resources.profile_badge_picture_custom
import simpmusic.composeapp.generated.resources.profile_badge_picture_reset
import simpmusic.composeapp.generated.resources.profile_badge_font
import simpmusic.composeapp.generated.resources.profile_badge_font_script
import simpmusic.composeapp.generated.resources.profile_badge_font_app
import simpmusic.composeapp.generated.resources.profile_badge_name_color
import simpmusic.composeapp.generated.resources.profile_badge_icon
import simpmusic.composeapp.generated.resources.profile_badge_icon_color
import simpmusic.composeapp.generated.resources.profile_badge_icon_verified
import simpmusic.composeapp.generated.resources.profile_badge_icon_check
import simpmusic.composeapp.generated.resources.profile_badge_icon_star
import simpmusic.composeapp.generated.resources.profile_badge_icon_heart
import simpmusic.composeapp.generated.resources.profile_badge_icon_crown
import simpmusic.composeapp.generated.resources.profile_badge_icon_diamond
import simpmusic.composeapp.generated.resources.profile_badge_icon_flame
import simpmusic.composeapp.generated.resources.profile_badge_icon_none
import simpmusic.composeapp.generated.resources.app_font
import simpmusic.composeapp.generated.resources.font_inter
import simpmusic.composeapp.generated.resources.font_poppins
import simpmusic.composeapp.generated.resources.theme_mode_graphite
import simpmusic.composeapp.generated.resources.theme_mode_midnight
import simpmusic.composeapp.generated.resources.theme_mode_forest
import simpmusic.composeapp.generated.resources.theme_mode_plum
import simpmusic.composeapp.generated.resources.theme_mode_mocha
import simpmusic.composeapp.generated.resources.theme_mode_sepia
import simpmusic.composeapp.generated.resources.settings_credits_header
import simpmusic.composeapp.generated.resources.credits_simpmusic_title
import simpmusic.composeapp.generated.resources.credits_simpmusic_subtitle
import simpmusic.composeapp.generated.resources.credits_maiker_title
import simpmusic.composeapp.generated.resources.credits_maiker_subtitle
import com.maxrave.simpmusic.expect.ui.PlatformBackHandler
import com.maxrave.simpmusic.ui.icon.Tune
import com.maxrave.simpmusic.ui.icon.GraphicEq
import com.maxrave.simpmusic.ui.icon.Lyrics
import com.maxrave.simpmusic.ui.icon.Sync
import com.maxrave.simpmusic.ui.icon.DownloadForOffline
import com.maxrave.simpmusic.ui.icon.Info
import org.jetbrains.compose.resources.StringResource
import androidx.compose.ui.graphics.vector.ImageVector
import simpmusic.composeapp.generated.resources.settings_category_appearance
import simpmusic.composeapp.generated.resources.settings_category_account
import simpmusic.composeapp.generated.resources.settings_category_playback
import simpmusic.composeapp.generated.resources.settings_category_lyrics
import simpmusic.composeapp.generated.resources.settings_category_services
import simpmusic.composeapp.generated.resources.settings_category_storage
import simpmusic.composeapp.generated.resources.settings_category_about
import simpmusic.composeapp.generated.resources.settings_quality_header
import simpmusic.composeapp.generated.resources.settings_performance_header
import simpmusic.composeapp.generated.resources.settings_lyrics_display_header
import simpmusic.composeapp.generated.resources.show_mix_tab
import simpmusic.composeapp.generated.resources.show_mix_tab_description
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.Crossfade
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.MarqueeAnimationMode
import androidx.compose.foundation.background
import androidx.compose.foundation.basicMarquee
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.focusable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.AlertDialogDefaults
import androidx.compose.material3.BasicAlertDialog
import androidx.compose.material3.Checkbox
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TextField
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.vector.rememberVectorPainter
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.text.LinkAnnotation
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.TextLinkStyles
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.withLink
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.DialogProperties
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import coil3.annotation.ExperimentalCoilApi
import coil3.compose.AsyncImage
import coil3.compose.LocalPlatformContext
import coil3.request.ImageRequest
import coil3.request.crossfade
import com.eygraber.uri.toKmpUri
import com.maxrave.common.LIMIT_CACHE_SIZE
import com.maxrave.simpmusic.ui.theme.AOD_THEME_MINIMAL
import com.maxrave.simpmusic.ui.theme.AOD_THEME_ARTWORK
import com.maxrave.simpmusic.ui.theme.AOD_THEME_AMBIENT
import com.maxrave.simpmusic.ui.theme.AOD_THEME_CLASSIC
import simpmusic.composeapp.generated.resources.aod_theme_minimal
import simpmusic.composeapp.generated.resources.aod_theme_artwork
import simpmusic.composeapp.generated.resources.aod_theme_ambient
import simpmusic.composeapp.generated.resources.aod_theme_classic
import simpmusic.composeapp.generated.resources.aod_theme
import com.maxrave.simpmusic.ui.theme.AOD_CLOCK_MINIMAL
import com.maxrave.simpmusic.ui.theme.AOD_CLOCK_BOLD
import com.maxrave.simpmusic.ui.theme.AOD_CLOCK_THIN
import com.maxrave.simpmusic.ui.theme.AOD_CLOCK_GLASS
import simpmusic.composeapp.generated.resources.aod_auto_dim_minute
import simpmusic.composeapp.generated.resources.aod_auto_dim_seconds
import simpmusic.composeapp.generated.resources.aod_auto_dim_off
import simpmusic.composeapp.generated.resources.aod_auto_dim
import simpmusic.composeapp.generated.resources.aod_burn_in_description
import simpmusic.composeapp.generated.resources.aod_burn_in
import simpmusic.composeapp.generated.resources.aod_lock_screen_description
import simpmusic.composeapp.generated.resources.aod_lock_screen
import simpmusic.composeapp.generated.resources.aod_clock_style_minimal
import simpmusic.composeapp.generated.resources.aod_clock_style_bold
import simpmusic.composeapp.generated.resources.aod_clock_style_thin
import simpmusic.composeapp.generated.resources.aod_clock_style_glass
import simpmusic.composeapp.generated.resources.aod_clock_style
import simpmusic.composeapp.generated.resources.aod_clock_description
import simpmusic.composeapp.generated.resources.aod_clock
import simpmusic.composeapp.generated.resources.settings_section_layout
import simpmusic.composeapp.generated.resources.settings_section_night_mode
import simpmusic.composeapp.generated.resources.settings_section_player
import simpmusic.composeapp.generated.resources.settings_section_theme
import androidx.compose.runtime.withFrameNanos
import simpmusic.composeapp.generated.resources.page_image_text_dark
import simpmusic.composeapp.generated.resources.page_image_text_light
import simpmusic.composeapp.generated.resources.page_image_text_auto
import simpmusic.composeapp.generated.resources.page_image_text
import simpmusic.composeapp.generated.resources.theme_mode_image
import simpmusic.composeapp.generated.resources.page_image_dim_strong
import simpmusic.composeapp.generated.resources.page_image_dim_medium
import simpmusic.composeapp.generated.resources.page_image_dim_light
import simpmusic.composeapp.generated.resources.page_image_dim_none
import simpmusic.composeapp.generated.resources.page_image_dim
import simpmusic.composeapp.generated.resources.page_image_set
import simpmusic.composeapp.generated.resources.page_image
import com.maxrave.simpmusic.expect.ui.persistPickedImage
import com.maxrave.data.io.readLocalImageBytes
import simpmusic.composeapp.generated.resources.top_bar_transparent
import simpmusic.composeapp.generated.resources.top_bar_dim
import simpmusic.composeapp.generated.resources.top_bar_blur
import simpmusic.composeapp.generated.resources.top_bar_default
import simpmusic.composeapp.generated.resources.top_bar_style
import com.maxrave.simpmusic.ui.component.TOP_BAR_TRANSPARENT
import com.maxrave.simpmusic.ui.component.TOP_BAR_DIM
import com.maxrave.simpmusic.ui.component.TOP_BAR_BLUR
import com.maxrave.simpmusic.ui.component.TOP_BAR_DEFAULT
import simpmusic.composeapp.generated.resources.open_youtube_links_description
import simpmusic.composeapp.generated.resources.open_youtube_links
import simpmusic.composeapp.generated.resources.open_links_header
import com.maxrave.simpmusic.expect.supportsLinkHandlingSettings
import com.maxrave.simpmusic.expect.openLinkHandlingSettings
import com.maxrave.simpmusic.ui.theme.MENU_STYLE_FROSTED
import com.maxrave.simpmusic.ui.theme.MENU_STYLE_LIQUID
import com.maxrave.common.NetworkQuality
import com.maxrave.common.QUALITY
import com.maxrave.common.SUPPORTED_LANGUAGE
import com.maxrave.common.SUPPORTED_LOCATION
import com.maxrave.common.SponsorBlockType
import com.maxrave.common.VIDEO_QUALITY
import com.maxrave.domain.extension.now
import com.maxrave.domain.data.model.lyrics.RomanizationDictionaryState
import com.maxrave.domain.data.model.lyrics.RomanizationLanguage
import com.maxrave.domain.manager.DataStoreManager
import com.maxrave.domain.manager.DataStoreManager.Values.TRUE
import com.maxrave.domain.repository.ImportProgress
import com.maxrave.domain.utils.LocalResource
import com.maxrave.logger.Logger
import com.maxrave.simpmusic.Platform
import com.maxrave.simpmusic.expect.ui.fileSaverResult
import com.maxrave.simpmusic.expect.ui.isLyricsBlurSupported
import com.maxrave.simpmusic.expect.ui.isWallpaperDynamicColorSupported
import com.maxrave.simpmusic.extension.bytesToMB
import com.maxrave.simpmusic.extension.displayString
import com.maxrave.simpmusic.extension.isTwoLetterCode
import com.maxrave.simpmusic.extension.isValidProxyHost
import com.maxrave.simpmusic.getPlatform
import com.maxrave.simpmusic.ui.component.ActionButton
import com.maxrave.simpmusic.ui.component.AmbientThemeGlow
import com.maxrave.simpmusic.ui.component.CenterLoadingBox
import com.maxrave.simpmusic.ui.component.EndOfPage
import com.maxrave.simpmusic.ui.component.LoadingDialog
import com.maxrave.simpmusic.ui.component.RippleIconButton
import com.maxrave.simpmusic.ui.component.SettingItem
import com.maxrave.simpmusic.ui.component.rememberNowPlayingGlowTint
import com.maxrave.simpmusic.ui.icon.ArrowBackIosNew
import com.maxrave.simpmusic.ui.icon.Close
import com.maxrave.simpmusic.ui.icon.Error
import com.maxrave.simpmusic.ui.icon.PeopleAlt
import com.maxrave.simpmusic.ui.icon.PlaylistAdd
import com.maxrave.simpmusic.ui.icon.SimpIcons
import com.maxrave.simpmusic.ui.navigation.destination.home.CreditDestination
import com.maxrave.simpmusic.ui.navigation.destination.login.DiscordLoginDestination
import com.maxrave.simpmusic.ui.navigation.destination.login.LastfmLoginDestination
import com.maxrave.simpmusic.ui.navigation.destination.login.LoginDestination
import com.maxrave.simpmusic.ui.navigation.destination.login.SpotifyLoginDestination
import com.maxrave.simpmusic.ui.theme.md_theme_dark_primary
import com.maxrave.simpmusic.ui.theme.parseThemeColorHex
import com.maxrave.simpmusic.ui.theme.typo
import com.maxrave.simpmusic.utils.VersionManager
import com.maxrave.simpmusic.viewModel.ImportViewModel
import com.maxrave.simpmusic.viewModel.SettingAlertState
import com.maxrave.simpmusic.viewModel.SettingBasicAlertState
import com.maxrave.simpmusic.viewModel.SettingsViewModel
import com.maxrave.simpmusic.viewModel.SharedViewModel
import com.mikepenz.aboutlibraries.entity.Library
import com.mikepenz.aboutlibraries.ui.compose.ChipColors
import com.mikepenz.aboutlibraries.ui.compose.LibraryDefaults
import com.mikepenz.aboutlibraries.ui.compose.m3.LibrariesContainer
import com.mikepenz.aboutlibraries.ui.compose.m3.libraryColors
import com.mikepenz.aboutlibraries.ui.compose.produceLibraries
import dev.chrisbanes.haze.HazeInput
import dev.chrisbanes.haze.blur.hazeBlur
import com.maxrave.simpmusic.extension.barBlurStyle
import dev.chrisbanes.haze.hazeSource
import dev.chrisbanes.haze.rememberHazeState
import kotlinx.collections.immutable.toImmutableList
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking
import kotlinx.datetime.LocalDateTime
import kotlinx.datetime.format
import kotlinx.datetime.format.FormatStringsInDatetimeFormats
import kotlinx.datetime.format.byUnicodePattern
import org.jetbrains.compose.resources.getString
import org.jetbrains.compose.resources.stringResource
import org.koin.compose.koinInject
import org.koin.compose.viewmodel.koinViewModel
import simpmusic.composeapp.generated.resources.Res
import simpmusic.composeapp.generated.resources.about_us
import simpmusic.composeapp.generated.resources.add_an_account
import simpmusic.composeapp.generated.resources.ai
import simpmusic.composeapp.generated.resources.ai_api_key
import simpmusic.composeapp.generated.resources.ai_provider
import simpmusic.composeapp.generated.resources.anonymous
import simpmusic.composeapp.generated.resources.app_name
import simpmusic.composeapp.generated.resources.apple_layout
import simpmusic.composeapp.generated.resources.apple_layout_description
import simpmusic.composeapp.generated.resources.audio
import simpmusic.composeapp.generated.resources.audio_delay
import simpmusic.composeapp.generated.resources.audio_delay_description
import simpmusic.composeapp.generated.resources.audio_reverb
import simpmusic.composeapp.generated.resources.audio_reverb_description
import simpmusic.composeapp.generated.resources.author
import simpmusic.composeapp.generated.resources.auto_backup
import simpmusic.composeapp.generated.resources.auto_backup_description
import simpmusic.composeapp.generated.resources.auto_check_for_update
import simpmusic.composeapp.generated.resources.auto_check_for_update_description
import simpmusic.composeapp.generated.resources.auto_download_liked_songs
import simpmusic.composeapp.generated.resources.auto_download_liked_songs_description
import simpmusic.composeapp.generated.resources.backup
import simpmusic.composeapp.generated.resources.backup_downloaded
import simpmusic.composeapp.generated.resources.backup_downloaded_description
import simpmusic.composeapp.generated.resources.backup_frequency
import simpmusic.composeapp.generated.resources.balance_media_loudness
import simpmusic.composeapp.generated.resources.battery_saver
import simpmusic.composeapp.generated.resources.battery_saver_description
import simpmusic.composeapp.generated.resources.better_lyrics
import simpmusic.composeapp.generated.resources.blog_notification_description
import simpmusic.composeapp.generated.resources.blog_notification_title
import simpmusic.composeapp.generated.resources.buy_me_a_coffee
import simpmusic.composeapp.generated.resources.cancel
import simpmusic.composeapp.generated.resources.animated_artwork_info
import simpmusic.composeapp.generated.resources.canvas_info
import simpmusic.composeapp.generated.resources.categories_sponsor_block
import simpmusic.composeapp.generated.resources.change
import simpmusic.composeapp.generated.resources.change_language_warning
import simpmusic.composeapp.generated.resources.check_for_update
import simpmusic.composeapp.generated.resources.checking
import simpmusic.composeapp.generated.resources.clear
import simpmusic.composeapp.generated.resources.clear_canvas_cache
import simpmusic.composeapp.generated.resources.clear_downloaded_cache
import simpmusic.composeapp.generated.resources.clear_listening_history
import simpmusic.composeapp.generated.resources.clear_listening_history_confirm
import simpmusic.composeapp.generated.resources.clear_listening_history_description
import simpmusic.composeapp.generated.resources.clear_player_cache
import simpmusic.composeapp.generated.resources.clear_thumbnail_cache
import simpmusic.composeapp.generated.resources.content
import simpmusic.composeapp.generated.resources.content_country
import simpmusic.composeapp.generated.resources.contributor_email
import simpmusic.composeapp.generated.resources.contributor_name
import simpmusic.composeapp.generated.resources.crossfade
import simpmusic.composeapp.generated.resources.crossfade_auto
import simpmusic.composeapp.generated.resources.crossfade_description
import simpmusic.composeapp.generated.resources.crossfade_dj_mode
import simpmusic.composeapp.generated.resources.crossfade_dj_mode_description
import simpmusic.composeapp.generated.resources.crossfade_duration
import simpmusic.composeapp.generated.resources.crossfade_skip_album
import simpmusic.composeapp.generated.resources.crossfade_skip_album_description
import simpmusic.composeapp.generated.resources.custom_ai_model_id
import simpmusic.composeapp.generated.resources.custom_color
import simpmusic.composeapp.generated.resources.custom_model_id_messages
import simpmusic.composeapp.generated.resources.daily
import simpmusic.composeapp.generated.resources.database
import simpmusic.composeapp.generated.resources.default_models
import simpmusic.composeapp.generated.resources.description_and_licenses
import simpmusic.composeapp.generated.resources.developer_blog
import simpmusic.composeapp.generated.resources.developer_blog_tagline
import simpmusic.composeapp.generated.resources.discord_integration
import simpmusic.composeapp.generated.resources.donation
import simpmusic.composeapp.generated.resources.download_quality
import simpmusic.composeapp.generated.resources.downloaded_cache
import simpmusic.composeapp.generated.resources.enable_animated_artwork
import simpmusic.composeapp.generated.resources.enable_canvas
import simpmusic.composeapp.generated.resources.enable_liquid_glass_effect
import simpmusic.composeapp.generated.resources.enable_liquid_glass_effect_description
import simpmusic.composeapp.generated.resources.enable_rich_presence
import simpmusic.composeapp.generated.resources.enable_scrobbling
import simpmusic.composeapp.generated.resources.enable_sponsor_block
import simpmusic.composeapp.generated.resources.enable_spotify_lyrics
import simpmusic.composeapp.generated.resources.equalizer
import simpmusic.composeapp.generated.resources.equalizer_description
import simpmusic.composeapp.generated.resources.fast_song_loading
import simpmusic.composeapp.generated.resources.fast_song_loading_description
import simpmusic.composeapp.generated.resources.free_space
import simpmusic.composeapp.generated.resources.gemini
import simpmusic.composeapp.generated.resources.glass_style
import simpmusic.composeapp.generated.resources.glass_style_apple
import simpmusic.composeapp.generated.resources.glass_style_classic
import simpmusic.composeapp.generated.resources.guest
import simpmusic.composeapp.generated.resources.help_build_lyrics_database
import simpmusic.composeapp.generated.resources.help_build_lyrics_database_description
import simpmusic.composeapp.generated.resources.http
import simpmusic.composeapp.generated.resources.import_data
import simpmusic.composeapp.generated.resources.import_data_intro
import simpmusic.composeapp.generated.resources.import_failed
import simpmusic.composeapp.generated.resources.import_playlists_from_other_apps
import simpmusic.composeapp.generated.resources.import_progress_songs
import simpmusic.composeapp.generated.resources.import_reading_file
import simpmusic.composeapp.generated.resources.import_result
import simpmusic.composeapp.generated.resources.import_result_skipped
import simpmusic.composeapp.generated.resources.intro_login_to_discord
import simpmusic.composeapp.generated.resources.intro_login_to_lastfm
import simpmusic.composeapp.generated.resources.intro_login_to_spotify
import simpmusic.composeapp.generated.resources.invalid
import simpmusic.composeapp.generated.resources.invalid_api_key
import simpmusic.composeapp.generated.resources.invalid_host
import simpmusic.composeapp.generated.resources.invalid_language_code
import simpmusic.composeapp.generated.resources.invalid_port
import simpmusic.composeapp.generated.resources.keep_backups
import simpmusic.composeapp.generated.resources.keep_backups_format
import simpmusic.composeapp.generated.resources.keep_your_youtube_playlist_offline
import simpmusic.composeapp.generated.resources.keep_your_youtube_playlist_offline_description
import simpmusic.composeapp.generated.resources.kill_service_on_exit
import simpmusic.composeapp.generated.resources.kill_service_on_exit_description
import simpmusic.composeapp.generated.resources.language
import simpmusic.composeapp.generated.resources.large_titles
import simpmusic.composeapp.generated.resources.large_titles_description
import simpmusic.composeapp.generated.resources.last_backup
import simpmusic.composeapp.generated.resources.last_checked_at
import simpmusic.composeapp.generated.resources.lastfm_integration
import simpmusic.composeapp.generated.resources.limit_player_cache
import simpmusic.composeapp.generated.resources.listening_history
import simpmusic.composeapp.generated.resources.local_tracking_description
import simpmusic.composeapp.generated.resources.local_tracking_title
import simpmusic.composeapp.generated.resources.log_in_to_discord
import simpmusic.composeapp.generated.resources.log_in_to_lastfm
import simpmusic.composeapp.generated.resources.log_in_to_spotify
import simpmusic.composeapp.generated.resources.log_out
import simpmusic.composeapp.generated.resources.log_out_from_discord
import simpmusic.composeapp.generated.resources.log_out_from_lastfm
import simpmusic.composeapp.generated.resources.log_out_from_spotify
import simpmusic.composeapp.generated.resources.log_out_warning
import simpmusic.composeapp.generated.resources.logged_in
import simpmusic.composeapp.generated.resources.logged_in_as
import simpmusic.composeapp.generated.resources.lrclib
import simpmusic.composeapp.generated.resources.lyrics
import simpmusic.composeapp.generated.resources.lyrics_style
import simpmusic.composeapp.generated.resources.lyrics_romanization
import simpmusic.composeapp.generated.resources.lyrics_romanization_description
import simpmusic.composeapp.generated.resources.romanization_belarusian
import simpmusic.composeapp.generated.resources.romanization_bulgarian
import simpmusic.composeapp.generated.resources.romanization_chinese
import simpmusic.composeapp.generated.resources.romanization_hindi
import simpmusic.composeapp.generated.resources.romanization_japanese
import simpmusic.composeapp.generated.resources.romanization_japanese_dict_downloading
import simpmusic.composeapp.generated.resources.romanization_japanese_dict_failed
import simpmusic.composeapp.generated.resources.romanization_korean
import simpmusic.composeapp.generated.resources.romanization_kyrgyz
import simpmusic.composeapp.generated.resources.romanization_macedonian
import simpmusic.composeapp.generated.resources.romanization_punjabi
import simpmusic.composeapp.generated.resources.romanization_russian
import simpmusic.composeapp.generated.resources.romanization_serbian
import simpmusic.composeapp.generated.resources.romanization_ukrainian
import simpmusic.composeapp.generated.resources.lyrics_style_apple_music
import simpmusic.composeapp.generated.resources.lyrics_style_classic
import simpmusic.composeapp.generated.resources.main_lyrics_provider
import simpmusic.composeapp.generated.resources.manage_your_youtube_accounts
import simpmusic.composeapp.generated.resources.maxrave_dev
import simpmusic.composeapp.generated.resources.monthly
import simpmusic.composeapp.generated.resources.never
import simpmusic.composeapp.generated.resources.no_account
import simpmusic.composeapp.generated.resources.normalize_volume
import simpmusic.composeapp.generated.resources.not_available_while_casting
import simpmusic.composeapp.generated.resources.now_playing_style
import simpmusic.composeapp.generated.resources.now_playing_style_apple_music
import simpmusic.composeapp.generated.resources.menu_style
import simpmusic.composeapp.generated.resources.menu_style_frosted
import simpmusic.composeapp.generated.resources.menu_style_liquid
import simpmusic.composeapp.generated.resources.adaptive_quality_weak_network
import simpmusic.composeapp.generated.resources.adaptive_quality_weak_network_description
import simpmusic.composeapp.generated.resources.now_playing_style_apple_music_glass
import simpmusic.composeapp.generated.resources.now_playing_style_m3_expressive
import simpmusic.composeapp.generated.resources.now_playing_style_spotify
import simpmusic.composeapp.generated.resources.ok
import simpmusic.composeapp.generated.resources.openai
import simpmusic.composeapp.generated.resources.openai_api_compatible
import simpmusic.composeapp.generated.resources.other_app
import simpmusic.composeapp.generated.resources.play_explicit_content
import simpmusic.composeapp.generated.resources.play_explicit_content_description
import simpmusic.composeapp.generated.resources.play_video_for_video_track_instead_of_audio_only
import simpmusic.composeapp.generated.resources.playback
import simpmusic.composeapp.generated.resources.player_cache
import simpmusic.composeapp.generated.resources.proxy
import simpmusic.composeapp.generated.resources.proxy_description
import simpmusic.composeapp.generated.resources.proxy_host
import simpmusic.composeapp.generated.resources.proxy_host_message
import simpmusic.composeapp.generated.resources.proxy_password
import simpmusic.composeapp.generated.resources.proxy_password_message
import simpmusic.composeapp.generated.resources.proxy_port
import simpmusic.composeapp.generated.resources.proxy_port_message
import simpmusic.composeapp.generated.resources.proxy_type
import simpmusic.composeapp.generated.resources.proxy_username
import simpmusic.composeapp.generated.resources.proxy_username_message
import simpmusic.composeapp.generated.resources.quality
import simpmusic.composeapp.generated.resources.radio_audio_only
import simpmusic.composeapp.generated.resources.radio_audio_only_description
import simpmusic.composeapp.generated.resources.requires_android_12
import simpmusic.composeapp.generated.resources.restore_your_data
import simpmusic.composeapp.generated.resources.restore_your_saved_data
import simpmusic.composeapp.generated.resources.rich_presence_info
import simpmusic.composeapp.generated.resources.rich_presence_priority
import simpmusic.composeapp.generated.resources.rich_presence_priority_info
import simpmusic.composeapp.generated.resources.save
import simpmusic.composeapp.generated.resources.save_all_your_playlist_data
import simpmusic.composeapp.generated.resources.save_playback_state
import simpmusic.composeapp.generated.resources.save_shuffle_and_repeat_mode
import simpmusic.composeapp.generated.resources.scrobbling_info
import simpmusic.composeapp.generated.resources.send_back_listening_data_to_google
import simpmusic.composeapp.generated.resources.set
import simpmusic.composeapp.generated.resources.settings
import simpmusic.composeapp.generated.resources.signed_in
import simpmusic.composeapp.generated.resources.simpmusic_lyrics
import simpmusic.composeapp.generated.resources.skip_no_music_part
import simpmusic.composeapp.generated.resources.skip_silent
import simpmusic.composeapp.generated.resources.skip_sponsor_part_of_video
import simpmusic.composeapp.generated.resources.smart_downloads
import simpmusic.composeapp.generated.resources.smart_downloads_description
import simpmusic.composeapp.generated.resources.smart_downloads_needs_local_tracking
import simpmusic.composeapp.generated.resources.smart_downloads_size
import simpmusic.composeapp.generated.resources.smart_downloads_size_value
import simpmusic.composeapp.generated.resources.socks
import simpmusic.composeapp.generated.resources.sponsorBlock
import simpmusic.composeapp.generated.resources.sponsor_block_intro
import simpmusic.composeapp.generated.resources.spotify
import simpmusic.composeapp.generated.resources.spotify_canvas_cache
import simpmusic.composeapp.generated.resources.spotify_lyrícs_info
import simpmusic.composeapp.generated.resources.storage
import simpmusic.composeapp.generated.resources.such_as_music_video_lyrics_video_podcasts_and_more
import simpmusic.composeapp.generated.resources.sync_follow_to_youtube
import simpmusic.composeapp.generated.resources.sync_follow_to_youtube_description
import simpmusic.composeapp.generated.resources.theme
import simpmusic.composeapp.generated.resources.theme_color
import simpmusic.composeapp.generated.resources.theme_color_apple_music
import simpmusic.composeapp.generated.resources.theme_color_custom
import simpmusic.composeapp.generated.resources.theme_color_default
import simpmusic.composeapp.generated.resources.theme_color_wallpaper
import simpmusic.composeapp.generated.resources.theme_mode_dark
import simpmusic.composeapp.generated.resources.theme_mode_light
import simpmusic.composeapp.generated.resources.theme_mode_system
import simpmusic.composeapp.generated.resources.third_party_libraries
import simpmusic.composeapp.generated.resources.thumbnail_cache
import simpmusic.composeapp.generated.resources.translation_language
import simpmusic.composeapp.generated.resources.translation_language_message
import simpmusic.composeapp.generated.resources.unknown
import simpmusic.composeapp.generated.resources.update_channel
import simpmusic.composeapp.generated.resources.upload_your_listening_history_to_youtube_music_server_it_will_make_yt_music_recommendation_system_better_working_only_if_logged_in
import simpmusic.composeapp.generated.resources.use_ai_translation
import simpmusic.composeapp.generated.resources.use_ai_translation_description
import simpmusic.composeapp.generated.resources.user_interface
import simpmusic.composeapp.generated.resources.version
import simpmusic.composeapp.generated.resources.version_format
import simpmusic.composeapp.generated.resources.video_download_quality
import simpmusic.composeapp.generated.resources.video_quality
import simpmusic.composeapp.generated.resources.warning
import simpmusic.composeapp.generated.resources.weekly
import simpmusic.composeapp.generated.resources.what_segments_will_be_skipped
import simpmusic.composeapp.generated.resources.youtube_account
import simpmusic.composeapp.generated.resources.youtube_subtitle_language
import simpmusic.composeapp.generated.resources.youtube_subtitle_language_message
import simpmusic.composeapp.generated.resources.youtube_transcript
import java.time.Instant
import java.time.ZoneId
import java.time.format.DateTimeFormatter

@OptIn(
    ExperimentalMaterial3Api::class,
    ExperimentalCoilApi::class,
    FormatStringsInDatetimeFormats::class,
)
@Composable
fun SettingScreen(
    innerPadding: PaddingValues,
    navController: NavController,
    viewModel: SettingsViewModel = koinViewModel(),
    sharedViewModel: SharedViewModel = koinInject(),
) {
    val platformContext = LocalPlatformContext.current
    val localDensity = LocalDensity.current
    val uriHandler = LocalUriHandler.current
    val coroutineScope = rememberCoroutineScope()

    var width by rememberSaveable { mutableIntStateOf(0) }

    // Backup and restore
    val formatter =
        LocalDateTime.Format {
            byUnicodePattern("yyyyMMddHHmmss")
        }
    val appName = stringResource(Res.string.app_name)

    val backupLauncher =
        fileSaverResult(
            "${appName}_${
                now().format(
                    formatter,
                )
            }.backup",
            "application/octet-stream",
        ) { uri ->
            uri?.let {
                viewModel.backup(it.toKmpUri())
            }
        }

    val restoreLauncher =
        filePickerResult { uri ->
            uri?.let {
                viewModel.restore(it.toKmpUri())
            }
        }

    // Import playlists converted on the web. filePickerResult offers every file type, because a
    // converted .json arrives with whatever MIME its source assigned it, and an application/json
    // filter would hide it on some hosts.
    val importViewModel: ImportViewModel = koinViewModel()
    val importState by importViewModel.importState.collectAsStateWithLifecycle()
    val importLauncher =
        filePickerResult { uri ->
            uri?.let {
                importViewModel.import(it.toKmpUri())
            }
        }

    val language by viewModel.language.collectAsStateWithLifecycle()
    val location by viewModel.location.collectAsStateWithLifecycle()
    val quality by viewModel.quality.collectAsStateWithLifecycle()
    val downloadQuality by viewModel.downloadQuality.collectAsStateWithLifecycle()
    val autoDownloadLikedSongs by viewModel.autoDownloadLikedSongs.collectAsStateWithLifecycle()
    val smartDownloadsEnabled by viewModel.smartDownloadsEnabled.collectAsStateWithLifecycle()
    val smartDownloadsCount by viewModel.smartDownloadsCount.collectAsStateWithLifecycle()
    val videoDownloadQuality by viewModel.videoDownloadQuality.collectAsStateWithLifecycle()
    val keepYoutubePlaylistOffline by viewModel.keepYouTubePlaylistOffline.collectAsStateWithLifecycle()
    val localTrackingEnabled by viewModel.localTrackingEnabled.collectAsStateWithLifecycle(initialValue = false)
    val blogNotificationEnabled by viewModel.blogNotificationEnabled.collectAsStateWithLifecycle()
    val combineLocalAndYouTubeLiked by viewModel.combineLocalAndYouTubeLiked.collectAsStateWithLifecycle()
    val playVideo by remember { viewModel.playVideoInsteadOfAudio.map { it == TRUE } }.collectAsStateWithLifecycle(initialValue = false)
    val radioAudioOnly by remember { viewModel.radioAudioOnly.map { it == TRUE } }.collectAsStateWithLifecycle(initialValue = false)
    val videoQuality by viewModel.videoQuality.collectAsStateWithLifecycle()
    val sendData by remember { viewModel.sendBackToGoogle.map { it == TRUE } }.collectAsStateWithLifecycle(initialValue = false)
    val normalizeVolume by remember { viewModel.normalizeVolume.map { it == TRUE } }.collectAsStateWithLifecycle(initialValue = false)
    val skipSilent by remember { viewModel.skipSilent.map { it == TRUE } }.collectAsStateWithLifecycle(initialValue = false)
    val savePlaybackState by remember { viewModel.savedPlaybackState.map { it == TRUE } }.collectAsStateWithLifecycle(initialValue = false)
    val killServiceOnExit by remember { viewModel.killServiceOnExit.map { it == TRUE } }.collectAsStateWithLifecycle(initialValue = true)
    val mainLyricsProvider by viewModel.mainLyricsProvider.collectAsStateWithLifecycle()
    val youtubeSubtitleLanguage by viewModel.youtubeSubtitleLanguage.collectAsStateWithLifecycle()
    val spotifyLoggedIn by viewModel.spotifyLogIn.collectAsStateWithLifecycle()
    val spotifyLyrics by viewModel.spotifyLyrics.collectAsStateWithLifecycle()
    val spotifyCanvas by viewModel.spotifyCanvas.collectAsStateWithLifecycle()
    val amAnimatedArtwork by viewModel.amAnimatedArtwork.collectAsStateWithLifecycle()
    val enableSponsorBlock by remember { viewModel.sponsorBlockEnabled.map { it == TRUE } }.collectAsStateWithLifecycle(initialValue = false)
    val skipSegments by viewModel.sponsorBlockCategories.collectAsStateWithLifecycle()
    val playerCache by viewModel.cacheSize.collectAsStateWithLifecycle()
    val downloadedCache by viewModel.downloadedCacheSize.collectAsStateWithLifecycle()
    val thumbnailCache by viewModel.thumbCacheSize.collectAsStateWithLifecycle()
    val canvasCache by viewModel.canvasCacheSize.collectAsStateWithLifecycle()
    val limitPlayerCache by viewModel.playerCacheLimit.collectAsStateWithLifecycle()
    val fraction by viewModel.fraction.collectAsStateWithLifecycle()
    val lastCheckUpdate by viewModel.lastCheckForUpdate.collectAsStateWithLifecycle()
    val explicitContentEnabled by viewModel.explicitContentEnabled.collectAsStateWithLifecycle()
    val usingProxy by viewModel.usingProxy.collectAsStateWithLifecycle()
    val proxyType by viewModel.proxyType.collectAsStateWithLifecycle()
    val proxyHost by viewModel.proxyHost.collectAsStateWithLifecycle()
    val proxyPort by viewModel.proxyPort.collectAsStateWithLifecycle()
    val proxyUsername by viewModel.proxyUsername.collectAsStateWithLifecycle()
    val proxyPassword by viewModel.proxyPassword.collectAsStateWithLifecycle()
    val autoCheckUpdate by viewModel.autoCheckUpdate.collectAsStateWithLifecycle()
    val aiProvider by viewModel.aiProvider.collectAsStateWithLifecycle()
    val isHasApiKey by viewModel.isHasApiKey.collectAsStateWithLifecycle()
    val useAITranslation by viewModel.useAITranslation.collectAsStateWithLifecycle()
    val translationLanguage by viewModel.translationLanguage.collectAsStateWithLifecycle()
    val lyricsOffsetMs by viewModel.lyricsOffsetMs.collectAsStateWithLifecycle()
    val preferredAudioLanguage by viewModel.preferredAudioLanguage.collectAsStateWithLifecycle()
    val customModelId by viewModel.customModelId.collectAsStateWithLifecycle()
    val customOpenAIBaseUrl by viewModel.customOpenAIBaseUrl.collectAsStateWithLifecycle()
    val customOpenAIHeaders by viewModel.customOpenAIHeaders.collectAsStateWithLifecycle()
    val helpBuildLyricsDatabase by viewModel.helpBuildLyricsDatabase.collectAsStateWithLifecycle()
    val contributor by viewModel.contributor.collectAsStateWithLifecycle()
    val backupDownloaded by viewModel.backupDownloaded.collectAsStateWithLifecycle()
    val autoBackupEnabled by viewModel.autoBackupEnabled.collectAsStateWithLifecycle()
    val autoBackupFrequency by viewModel.autoBackupFrequency.collectAsStateWithLifecycle()
    val autoBackupMaxFiles by viewModel.autoBackupMaxFiles.collectAsStateWithLifecycle()
    val autoBackupLastTime by viewModel.autoBackupLastTime.collectAsStateWithLifecycle()
    val updateChannel by viewModel.updateChannel.collectAsStateWithLifecycle()
    val enableLiquidGlass by viewModel.enableLiquidGlass.collectAsStateWithLifecycle()
    val themeMode by sharedViewModel.getThemeMode().collectAsStateWithLifecycle(DataStoreManager.THEME_MODE_DARK)
    val themeColorSource by sharedViewModel.getThemeColorSource().collectAsStateWithLifecycle(DataStoreManager.THEME_COLOR_DEFAULT)
    val glassStyle by sharedViewModel.getGlassStyle().collectAsStateWithLifecycle(DataStoreManager.GLASS_STYLE_APPLE)
    val largeTitles by sharedViewModel.getLargeTitles().collectAsStateWithLifecycle(DataStoreManager.TRUE)
    val appleLayout by sharedViewModel.getAppleLayout().collectAsStateWithLifecycle(DataStoreManager.TRUE)
    val batterySaver by sharedViewModel.getBatterySaver().collectAsStateWithLifecycle(DataStoreManager.FALSE)
    val fastSongLoading by sharedViewModel.getFastStreamLoading().collectAsStateWithLifecycle(DataStoreManager.TRUE)
    val customThemeColorHex by sharedViewModel.getCustomThemeColor().collectAsStateWithLifecycle(DataStoreManager.DEFAULT_THEME_COLOR_HEX)
    val nowPlayingStyle by sharedViewModel.getNowPlayingStyle().collectAsStateWithLifecycle(DataStoreManager.NOW_PLAYING_STYLE_SPOTIFY)
    val lyricsStyle by sharedViewModel.getLyricsStyle().collectAsStateWithLifecycle(DataStoreManager.LYRICS_STYLE_CLASSIC)
    val romanizationStored by sharedViewModel.getRomanizationLanguages().collectAsStateWithLifecycle("")
    val japaneseDictionaryState by viewModel.japaneseDictionaryState.collectAsStateWithLifecycle()
    var showColorPickerDialog by rememberSaveable { mutableStateOf(false) }
    var showPageFillDialog by rememberSaveable { mutableStateOf(false) }
    var showAccentFillDialog by rememberSaveable { mutableStateOf(false) }
    var badgeColorTarget by rememberSaveable { mutableStateOf<String?>(null) }
    val adaptiveQuality by remember { sharedViewModel.stringPref(NetworkQuality.ADAPTIVE_QUALITY_KEY) }.collectAsStateWithLifecycle(null)
    val pageFillRaw by remember { sharedViewModel.stringPref(PersonalizationKeys.PAGE_FILL) }.collectAsStateWithLifecycle(null)
    val accentFillRaw by remember { sharedViewModel.stringPref(PersonalizationKeys.ACCENT_FILL) }.collectAsStateWithLifecycle(null)
    val badgeEnabled by remember { sharedViewModel.stringPref(PersonalizationKeys.BADGE_ENABLED) }.collectAsStateWithLifecycle(null)
    val badgeName by remember { sharedViewModel.stringPref(PersonalizationKeys.BADGE_NAME) }.collectAsStateWithLifecycle(null)
    val badgeNameColor by remember { sharedViewModel.stringPref(PersonalizationKeys.BADGE_NAME_COLOR) }.collectAsStateWithLifecycle(null)
    val badgeFont by remember { sharedViewModel.stringPref(PersonalizationKeys.BADGE_FONT) }.collectAsStateWithLifecycle(null)
    val badgeIcon by remember { sharedViewModel.stringPref(PersonalizationKeys.BADGE_ICON) }.collectAsStateWithLifecycle(null)
    val badgeIconColor by remember { sharedViewModel.stringPref(PersonalizationKeys.BADGE_ICON_COLOR) }.collectAsStateWithLifecycle(null)
    val badgeAvatar by remember { sharedViewModel.stringPref(PersonalizationKeys.BADGE_AVATAR) }.collectAsStateWithLifecycle(null)
    val aodThemePref by remember { sharedViewModel.stringPref(PersonalizationKeys.AOD_THEME) }.collectAsStateWithLifecycle(null)
    val aodClockPref by remember { sharedViewModel.stringPref(PersonalizationKeys.AOD_CLOCK) }.collectAsStateWithLifecycle(null)
    val aodClockStylePref by remember { sharedViewModel.stringPref(PersonalizationKeys.AOD_CLOCK_STYLE) }.collectAsStateWithLifecycle(null)
    val aodLockScreenPref by remember { sharedViewModel.stringPref(PersonalizationKeys.AOD_LOCK_SCREEN) }.collectAsStateWithLifecycle(null)
    val aodBurnInPref by remember { sharedViewModel.stringPref(PersonalizationKeys.AOD_BURN_IN) }.collectAsStateWithLifecycle(null)
    val aodAutoDimPref by remember { sharedViewModel.stringPref(PersonalizationKeys.AOD_AUTO_DIM) }.collectAsStateWithLifecycle(null)
    val topBarStylePref by remember { sharedViewModel.stringPref(PersonalizationKeys.TOP_BAR_STYLE) }.collectAsStateWithLifecycle(null)
    val menuStylePref by remember { sharedViewModel.stringPref(PersonalizationKeys.MENU_STYLE) }.collectAsStateWithLifecycle(null)
    val menuButtonSizePref by remember { sharedViewModel.stringPref(PersonalizationKeys.MENU_BUTTON_SIZE) }.collectAsStateWithLifecycle(null)
    val pageImagePref by remember { sharedViewModel.stringPref(PersonalizationKeys.PAGE_IMAGE) }.collectAsStateWithLifecycle(null)
    val pageImageTextPref by remember { sharedViewModel.stringPref(PersonalizationKeys.PAGE_IMAGE_TEXT) }.collectAsStateWithLifecycle(null)
    val pageImageDimPref by remember { sharedViewModel.stringPref(PersonalizationKeys.PAGE_IMAGE_DIM) }.collectAsStateWithLifecycle(null)
    // The picked file is copied into the app's own storage: the picker's uri loses its read
    // permission on Android once the app restarts, and the background must survive that.
    val pageImagePicker =
        photoPickerResult { uri ->
            if (uri != null) {
                coroutineScope.launch {
                    val bytes = readLocalImageBytes(uri) ?: return@launch
                    val saved = persistPickedImage(bytes, "page_bg_${bytes.contentHashCode().toUInt()}.jpg") ?: return@launch
                    sharedViewModel.setStringPref(PersonalizationKeys.PAGE_IMAGE, saved)
                    sharedViewModel.setThemeMode(DataStoreManager.THEME_MODE_IMAGE)
                }
            }
        }
    val badgePhotoPicker =
        photoPickerResult { uri ->
            uri?.let { sharedViewModel.setStringPref(PersonalizationKeys.BADGE_AVATAR, it) }
        }
    val discordLoggedIn by viewModel.discordLoggedIn.collectAsStateWithLifecycle()
    val loggedIn by viewModel.loggedIn.collectAsStateWithLifecycle()
    val syncFollowToYouTube by viewModel.syncFollowToYouTube.collectAsStateWithLifecycle()
    val equalizerEnabled by viewModel.equalizerEnabled.collectAsStateWithLifecycle()
    val equalizerType by viewModel.equalizerType.collectAsStateWithLifecycle()
    val resultLauncher = openEqResult(viewModel.getAudioSessionId())
    val delayEnabled by viewModel.delayEnabled.collectAsStateWithLifecycle()
    val reverbEnabled by viewModel.reverbEnabled.collectAsStateWithLifecycle()
    val lastfmLoggedIn by viewModel.lastfmLoggedIn.collectAsStateWithLifecycle()
    val lastfmUsername by viewModel.lastfmUsername.collectAsStateWithLifecycle()
    val lastfmScrobbleEnabled by viewModel.lastfmScrobbleEnabled.collectAsStateWithLifecycle()
    val richPresenceEnabled by viewModel.richPresenceEnabled.collectAsStateWithLifecycle()
    val richPresencePriority by viewModel.richPresencePriority.collectAsStateWithLifecycle()

    val crossfadeEnabled by viewModel.crossfadeEnabled.collectAsStateWithLifecycle()
    val crossfadeDuration by viewModel.crossfadeDuration.collectAsStateWithLifecycle()
    val crossfadeDjMode by viewModel.crossfadeDjMode.collectAsStateWithLifecycle()
    val crossfadeSkipAlbum by viewModel.crossfadeSkipAlbum.collectAsStateWithLifecycle()
    val castState by viewModel.castState.collectAsStateWithLifecycle()

    val isCheckingUpdate by sharedViewModel.isCheckingUpdate.collectAsStateWithLifecycle()

    val hazeState = rememberHazeState()

    val checkForUpdateSubtitle by remember {
        derivedStateOf {
            if (isCheckingUpdate) {
                return@derivedStateOf runBlocking { getString(Res.string.checking) }
            } else {
                val lastCheckLong = lastCheckUpdate?.toLong() ?: 0L
                return@derivedStateOf runBlocking {
                    getString(
                        Res.string.last_checked_at,
                        DateTimeFormatter
                            .ofPattern("yyyy-MM-dd HH:mm:ss")
                            .withZone(ZoneId.systemDefault())
                            .format(Instant.ofEpochMilli(lastCheckLong)),
                    )
                }
            }
        }
    }
    var showYouTubeAccountDialog by rememberSaveable {
        mutableStateOf(false)
    }
    var showLoginSyncDialog by rememberSaveable {
        mutableStateOf(false)
    }
    var showThirdPartyLibraries by rememberSaveable {
        mutableStateOf(false)
    }

    LaunchedEffect(true) {
        viewModel.getAllGoogleAccount()
    }

    LaunchedEffect(true) {
        viewModel.getData()
        viewModel.getThumbCacheSize(platformContext)
    }

    // null = the category list; otherwise the name of the open SettingsCategory. Saved so a
    // rotation or process restore reopens the same page.
    var category by rememberSaveable { mutableStateOf<String?>(null) }
    val showMixTab by sharedViewModel.getShowMixTab().collectAsStateWithLifecycle(DataStoreManager.TRUE)
    val appFont by sharedViewModel.getAppFont().collectAsStateWithLifecycle(DataStoreManager.FONT_INTER)
    // Looks: the stored look settings (null until read), the look they match, and the last applied
    // look with what it replaced, for Undo.
    val uiLook by viewModel.uiLook.collectAsStateWithLifecycle()
    val presetUndo by viewModel.presetUndo.collectAsStateWithLifecycle()
    val activeLook =
        remember(uiLook) {
            uiLook?.let { activePreset(it, isLyricsBlurSupported(), isWallpaperDynamicColorSupported()) }
        }
    val accountName by remember { sharedViewModel.stringPref("AccountName") }.collectAsStateWithLifecycle(null)
    PlatformBackHandler(enabled = category != null) { category = null }

    val settingListState = rememberLazyListState()
    // Search across every category. While it holds text the page shows results instead of rows.
    var settingsQuery by rememberSaveable { mutableStateOf("") }
    fun isOpen(entry: SettingsCategory) = category == entry.name && settingsQuery.isBlank()
    // Keys of the list's items in order, rebuilt each time the list's content is; a section's index
    // in the list is its position here. Read by the section chips and by search results.
    val sectionOrder = remember { mutableListOf<String>() }
    // A section to scroll to once the page it belongs to is showing.
    var pendingSection by remember { mutableStateOf<String?>(null) }
    // A new page starts at its top, not at the scroll offset of the previous one — unless a search
    // result or a chip opened it at a particular section.
    LaunchedEffect(category) { if (pendingSection == null) settingListState.scrollToItem(0) }
    LaunchedEffect(pendingSection) {
        val target = pendingSection ?: return@LaunchedEffect
        // The newly opened page's sections are only in the list after its next layout.
        var index = -1
        var frames = 0
        while (index < 0 && frames < 10) {
            withFrameNanos { }
            index = sectionOrder.indexOf(target)
            frames++
        }
        if (index >= 0) settingListState.animateScrollToItem(index)
        pendingSection = null
    }
    // Home's rule: transparent only while pixel-0 is on screen. The frost itself is kept LIGHT
    // (below) so frosting over the glow reads as a veil, not a lid.
    val isAtTop by remember {
        derivedStateOf { settingListState.firstVisibleItemIndex == 0 && settingListState.firstVisibleItemScrollOffset == 0 }
    }
    // Home-family ambient ground, and like Home's it SCROLLS AWAY with the content instead of
    // hanging off the ceiling. Still a sibling (so it sits behind the floating bar), but its draw
    // rides the list: exact tracking while item 0 is on screen, parked off-screen after. Item 0 is
    // taller than the glow, so the glow has fully left before the branch ever switches — no jump.
    // graphicsLayer reads the state in the DRAW phase, so scrolling redraws without recomposing.
    val glowNowPlaying by sharedViewModel.nowPlayingState.collectAsStateWithLifecycle()
    // With liquid glass on, the back button is glass, and glass needs a picture to refract: the page
    // colour (painted by the backdrop itself) with the glow over it, recorded by this box. The button
    // lives in the top bar, a SIBLING of this box, never inside it: glass drawn inside its own source
    // is a render feedback loop that crashes the RuntimeShader. Nothing is recorded with glass off.
    val liquidGlassOn = LocalLiquidGlassEnabled.current
    val pageBackdrop = rememberBackdrop(MaterialTheme.colorScheme.background, LocalPageBrush.current)
    Box(
        Modifier
            .fillMaxSize()
            .then(if (liquidGlassOn) Modifier.layerBackdrop(pageBackdrop) else Modifier),
    ) {
        AmbientThemeGlow(
            tint = rememberNowPlayingGlowTint(glowNowPlaying?.songEntity?.thumbnails),
            modifier =
                Modifier.graphicsLayer {
                    translationY =
                        if (settingListState.firstVisibleItemIndex == 0) {
                            -settingListState.firstVisibleItemScrollOffset.toFloat()
                        } else {
                            -size.height
                        }
                },
        )
    }
    LazyColumn(
        state = settingListState,
        contentPadding = innerPadding,
        modifier =
            Modifier
                .padding(horizontal = 16.dp)
                .hazeSource(hazeState),
    ) {
        sectionOrder.clear()
        // Item 0 is the top gap under the floating bar, plus the category list on the landing
        // page. It stays item 0 on every page so the ambient glow keeps tracking it.
        sectionItem(sectionOrder, "settings_top") {
            Column {
                Spacer(Modifier.height(64.dp))
                if (category == null) {
                    // The landing page's own large title; the bar shows "Settings" only once this
                    // has scrolled away (see barTitleAlpha).
                    Text(
                        text = stringResource(Res.string.settings),
                        style = if (LocalLargeTitles.current) largeTitleStyle() else applePageTitleStyle(),
                        maxLines = 1,
                        modifier = Modifier.padding(bottom = 12.dp),
                    )
                } else {
                    Spacer(Modifier.height(16.dp))
                }
                SettingsSearchField(query = settingsQuery, onQueryChange = { settingsQuery = it })
                Spacer(Modifier.height(12.dp))
                if (settingsQuery.isNotBlank()) {
                    SettingsSearchResults(
                        query = settingsQuery,
                        onOpenCategory = { entry ->
                            settingsQuery = ""
                            category = entry.name
                        },
                        onOpenSetting = { entry ->
                            pendingSection = entry.section
                            settingsQuery = ""
                            category = entry.category.name
                        },
                    )
                } else if (category != null) {
                    SettingsSectionChips(
                        sections = settingsSections.filter { it.category.name == category },
                        onSelect = { pendingSection = it.key },
                    )
                }
                if (category == null && settingsQuery.isBlank()) {
                    Spacer(Modifier.height(12.dp))
                    SettingsLooksCarousel(
                        active = activeLook,
                        loaded = uiLook != null,
                        undo = presetUndo,
                        onApply = { viewModel.applyUiPreset(it) },
                        onUndo = { viewModel.undoUiPreset() },
                        onCustomize = { category = SettingsCategory.APPEARANCE.name },
                    )
                    // One line per page saying what it is set to now, from state this screen
                    // already collects, so the landing page answers "how is this set up?" without
                    // opening anything.
                    val lookLabel =
                        when {
                            uiLook == null -> null
                            activeLook != null -> stringResource(activeLook.title)
                            else -> stringResource(Res.string.settings_look_custom)
                        }
                    val appearanceSummary =
                        listOfNotNull(lookLabel, stringResource(themeModeTitle(themeMode))).distinct().joinToString(" · ")
                    val crossfadeLabel = stringResource(Res.string.crossfade)
                    val playbackSummary =
                        listOfNotNull(quality?.takeIf { it.isNotBlank() }, crossfadeLabel.takeIf { crossfadeEnabled }).joinToString(" · ")
                    val aiLabel = stringResource(Res.string.ai)
                    val lyricsSummary =
                        listOfNotNull(
                            mainLyricsProvider?.let { stringResource(lyricsProviderTitle(it)) },
                            aiLabel.takeIf { useAITranslation },
                        ).joinToString(" · ")
                    val signedInLabel = stringResource(Res.string.logged_in)
                    val guestLabel = stringResource(Res.string.guest)
                    val accountLabel =
                        when (loggedIn) {
                            null -> null
                            DataStoreManager.TRUE -> accountName?.takeIf { it.isNotBlank() } ?: signedInLabel
                            else -> guestLabel
                        }
                    val accountSummary = listOfNotNull(accountLabel, location?.takeIf { it.isNotBlank() }).joinToString(" · ")
                    val spotifyLabel = stringResource(Res.string.spotify)
                    val discordLabel = stringResource(Res.string.settings_summary_discord)
                    val lastfmLabel = stringResource(Res.string.lastfm_integration)
                    val notConnectedLabel = stringResource(Res.string.settings_summary_not_connected)
                    val servicesSummary =
                        listOfNotNull(
                            spotifyLabel.takeIf { spotifyLoggedIn },
                            discordLabel.takeIf { discordLoggedIn },
                            lastfmLabel.takeIf { viewModel.lastfmAvailable && lastfmLoggedIn },
                        ).joinToString(", ").ifEmpty { notConnectedLabel }
                    // Only Android keeps a player cache and downloads on disk; Desktop's page is
                    // backups and history.
                    val storageSummary =
                        if (getPlatform() == Platform.Android) {
                            val megabytes =
                                playerCache.bytesToMB() + downloadedCache.bytesToMB() + thumbnailCache.bytesToMB() + canvasCache.bytesToMB()
                            stringResource(Res.string.settings_summary_storage_used, formatStorageSize(megabytes))
                        } else {
                            stringResource(Res.string.settings_summary_storage)
                        }
                    val versionName = VersionManager.getVersionName()
                    val aboutSummary =
                        if (versionName.isNotBlank()) {
                            stringResource(Res.string.settings_summary_version, versionName)
                        } else {
                            stringResource(Res.string.settings_credits_header)
                        }
                    SettingsLandingGroups(
                        summaries =
                            mapOf(
                                SettingsCategory.APPEARANCE to appearanceSummary,
                                SettingsCategory.PLAYBACK to playbackSummary,
                                SettingsCategory.LYRICS to lyricsSummary,
                                SettingsCategory.ACCOUNT to accountSummary,
                                SettingsCategory.SERVICES to servicesSummary,
                                SettingsCategory.STORAGE to storageSummary,
                                SettingsCategory.ABOUT to aboutSummary,
                            ),
                        onOpen = { category = it.name },
                    )
                    Spacer(Modifier.height(24.dp))
                }
            }
        }
        if (isOpen(SettingsCategory.APPEARANCE)) sectionItem(sectionOrder, "presets") {
            SettingsLooksCarousel(
                active = activeLook,
                loaded = uiLook != null,
                undo = presetUndo,
                onApply = { viewModel.applyUiPreset(it) },
                onUndo = { viewModel.undoUiPreset() },
                modifier = Modifier.padding(top = 8.dp, bottom = 8.dp),
            )
        }
        if (isOpen(SettingsCategory.APPEARANCE)) sectionItem(sectionOrder, "user_interface") {
            Column {
                SettingsSectionHeader(stringResource(Res.string.settings_section_theme))
                val themeModeLabels =
                    listOf(
                        DataStoreManager.THEME_MODE_SYSTEM to stringResource(Res.string.theme_mode_system),
                        DataStoreManager.THEME_MODE_DARK to stringResource(Res.string.theme_mode_dark),
                        DataStoreManager.THEME_MODE_BLACK to stringResource(Res.string.theme_mode_black),
                        DataStoreManager.THEME_MODE_LIGHT to stringResource(Res.string.theme_mode_light),
                        DataStoreManager.THEME_MODE_GRAPHITE to stringResource(Res.string.theme_mode_graphite),
                        DataStoreManager.THEME_MODE_MIDNIGHT to stringResource(Res.string.theme_mode_midnight),
                        DataStoreManager.THEME_MODE_FOREST to stringResource(Res.string.theme_mode_forest),
                        DataStoreManager.THEME_MODE_PLUM to stringResource(Res.string.theme_mode_plum),
                        DataStoreManager.THEME_MODE_MOCHA to stringResource(Res.string.theme_mode_mocha),
                        DataStoreManager.THEME_MODE_SEPIA to stringResource(Res.string.theme_mode_sepia),
                        DataStoreManager.THEME_MODE_CUSTOM to stringResource(Res.string.theme_mode_custom),
                        DataStoreManager.THEME_MODE_IMAGE to stringResource(Res.string.theme_mode_image),
                    )
                SettingItem(
                    title = stringResource(Res.string.theme),
                    subtitle = themeModeLabels.firstOrNull { it.first == themeMode }?.second ?: "",
                    onClick = {
                        viewModel.setAlertData(
                            SettingAlertState(
                                title = runBlocking { getString(Res.string.theme) },
                                selectOne =
                                    SettingAlertState.SelectData(
                                        listSelect = themeModeLabels.map { (it.first == themeMode) to it.second },
                                    ),
                                confirm =
                                    runBlocking { getString(Res.string.change) } to { state ->
                                        val selected = state.selectOne?.getSelected()
                                        themeModeLabels.firstOrNull { it.second == selected }?.first?.let {
                                            // Custom is applied from its editor, once there is a fill to show.
                                            if (it == DataStoreManager.THEME_MODE_CUSTOM) {
                                                showPageFillDialog = true
                                            } else if (it == DataStoreManager.THEME_MODE_IMAGE && pageImagePref.isNullOrBlank()) {
                                                // No picture yet: the theme switches once one is picked.
                                                pageImagePicker.launch()
                                            } else {
                                                sharedViewModel.setThemeMode(it)
                                            }
                                        }
                                    },
                                dismiss = runBlocking { getString(Res.string.cancel) },
                            ),
                        )
                    },
                )
                if (themeMode == DataStoreManager.THEME_MODE_IMAGE) {
                    SettingItem(
                        title = stringResource(Res.string.page_image),
                        subtitle = stringResource(Res.string.page_image_set),
                        onClick = { pageImagePicker.launch() },
                    )
                    val dimLabels =
                        listOf(
                            "0" to stringResource(Res.string.page_image_dim_none),
                            "20" to stringResource(Res.string.page_image_dim_light),
                            "35" to stringResource(Res.string.page_image_dim_medium),
                            "55" to stringResource(Res.string.page_image_dim_strong),
                        )
                    val currentDim = pageImageDimPref ?: "35"
                    SettingItem(
                        title = stringResource(Res.string.page_image_dim),
                        subtitle = dimLabels.firstOrNull { it.first == currentDim }?.second ?: "",
                        onClick = {
                            viewModel.setAlertData(
                                SettingAlertState(
                                    title = runBlocking { getString(Res.string.page_image_dim) },
                                    selectOne =
                                        SettingAlertState.SelectData(
                                            listSelect = dimLabels.map { (it.first == currentDim) to it.second },
                                        ),
                                    confirm =
                                        runBlocking { getString(Res.string.change) } to { state ->
                                            val selected = state.selectOne?.getSelected()
                                            dimLabels.firstOrNull { it.second == selected }?.first?.let {
                                                sharedViewModel.setStringPref(PersonalizationKeys.PAGE_IMAGE_DIM, it)
                                            }
                                        },
                                    dismiss = runBlocking { getString(Res.string.cancel) },
                                ),
                            )
                        },
                    )
                    val textLabels =
                        listOf(
                            "AUTO" to stringResource(Res.string.page_image_text_auto),
                            "LIGHT" to stringResource(Res.string.page_image_text_light),
                            "DARK" to stringResource(Res.string.page_image_text_dark),
                        )
                    val currentText = pageImageTextPref ?: "AUTO"
                    SettingItem(
                        title = stringResource(Res.string.page_image_text),
                        subtitle = textLabels.firstOrNull { it.first == currentText }?.second ?: "",
                        onClick = {
                            viewModel.setAlertData(
                                SettingAlertState(
                                    title = runBlocking { getString(Res.string.page_image_text) },
                                    selectOne =
                                        SettingAlertState.SelectData(
                                            listSelect = textLabels.map { (it.first == currentText) to it.second },
                                        ),
                                    confirm =
                                        runBlocking { getString(Res.string.change) } to { state ->
                                            val selected = state.selectOne?.getSelected()
                                            textLabels.firstOrNull { it.second == selected }?.first?.let {
                                                sharedViewModel.setStringPref(PersonalizationKeys.PAGE_IMAGE_TEXT, it)
                                            }
                                        },
                                    dismiss = runBlocking { getString(Res.string.cancel) },
                                ),
                            )
                        },
                    )
                }
                val fontLabels =
                    listOf(
                        DataStoreManager.FONT_INTER to stringResource(Res.string.font_inter),
                        DataStoreManager.FONT_POPPINS to stringResource(Res.string.font_poppins),
                    )
                SettingItem(
                    title = stringResource(Res.string.app_font),
                    subtitle = fontLabels.firstOrNull { it.first == appFont }?.second ?: "",
                    onClick = {
                        viewModel.setAlertData(
                            SettingAlertState(
                                title = runBlocking { getString(Res.string.app_font) },
                                selectOne =
                                    SettingAlertState.SelectData(
                                        listSelect = fontLabels.map { (it.first == appFont) to it.second },
                                    ),
                                confirm =
                                    runBlocking { getString(Res.string.change) } to { state ->
                                        val selected = state.selectOne?.getSelected()
                                        fontLabels.firstOrNull { it.second == selected }?.first?.let {
                                            sharedViewModel.setAppFont(it)
                                        }
                                    },
                                dismiss = runBlocking { getString(Res.string.cancel) },
                            ),
                        )
                    },
                )
                val colorSourceLabels =
                    buildList {
                        add(DataStoreManager.THEME_COLOR_DEFAULT to stringResource(Res.string.theme_color_default))
                        if (isWallpaperDynamicColorSupported()) {
                            add(DataStoreManager.THEME_COLOR_WALLPAPER to stringResource(Res.string.theme_color_wallpaper))
                        }
                        add(DataStoreManager.THEME_COLOR_CUSTOM to stringResource(Res.string.theme_color_custom))
                        add(DataStoreManager.THEME_COLOR_APPLE_MUSIC to stringResource(Res.string.theme_color_apple_music))
                        add(DataStoreManager.THEME_COLOR_GRADIENT to stringResource(Res.string.theme_color_gradient))
                    }
                SettingItem(
                    title = stringResource(Res.string.theme_color),
                    subtitle = colorSourceLabels.firstOrNull { it.first == themeColorSource }?.second ?: "",
                    onClick = {
                        viewModel.setAlertData(
                            SettingAlertState(
                                title = runBlocking { getString(Res.string.theme_color) },
                                selectOne =
                                    SettingAlertState.SelectData(
                                        listSelect = colorSourceLabels.map { (it.first == themeColorSource) to it.second },
                                    ),
                                confirm =
                                    runBlocking { getString(Res.string.change) } to { state ->
                                        val selected = state.selectOne?.getSelected()
                                        colorSourceLabels.firstOrNull { it.second == selected }?.first?.let {
                                            if (it == DataStoreManager.THEME_COLOR_GRADIENT) {
                                                showAccentFillDialog = true
                                                return@let
                                            }
                                            sharedViewModel.setThemeColorSource(it)
                                            if (it == DataStoreManager.THEME_COLOR_CUSTOM) {
                                                showColorPickerDialog = true
                                            }
                                        }
                                    },
                                dismiss = runBlocking { getString(Res.string.cancel) },
                            ),
                        )
                    },
                )
                if (themeColorSource == DataStoreManager.THEME_COLOR_CUSTOM) {
                    SettingItem(
                        title = stringResource(Res.string.custom_color),
                        subtitle = "#${customThemeColorHex.takeLast(6)}",
                        smallSubtitle = true,
                        onClick = { showColorPickerDialog = true },
                    )
                }
            }
        }
        if (isOpen(SettingsCategory.APPEARANCE)) sectionItem(sectionOrder, "player_look") {
            Column {
                SettingsSectionHeader(stringResource(Res.string.settings_section_player))
                // The Apple Music treatments ARE the blur — the frosted page behind the player, and
                // the depth of field on the lyrics — and Modifier.blur is a documented no-op below
                // Android 12, so on an older device they render as a flat, wrong-looking version of
                // themselves. The requirement is spelled out on the option itself rather than left
                // for the user to discover after switching.
                val requiresAndroid12 = " (" + stringResource(Res.string.requires_android_12) + ")"
                val nowPlayingStyleLabels =
                    listOf(
                        DataStoreManager.NOW_PLAYING_STYLE_SPOTIFY to stringResource(Res.string.now_playing_style_spotify),
                        DataStoreManager.NOW_PLAYING_STYLE_M3_EXPRESSIVE to stringResource(Res.string.now_playing_style_m3_expressive),
                        DataStoreManager.NOW_PLAYING_STYLE_APPLE_MUSIC to
                            stringResource(Res.string.now_playing_style_apple_music) + requiresAndroid12,
                        DataStoreManager.NOW_PLAYING_STYLE_APPLE_MUSIC_GLASS to
                            stringResource(Res.string.now_playing_style_apple_music_glass) + requiresAndroid12,
                    )
                SettingItem(
                    title = stringResource(Res.string.now_playing_style),
                    subtitle = nowPlayingStyleLabels.firstOrNull { it.first == nowPlayingStyle }?.second ?: "",
                    onClick = {
                        viewModel.setAlertData(
                            SettingAlertState(
                                title = runBlocking { getString(Res.string.now_playing_style) },
                                selectOne =
                                    SettingAlertState.SelectData(
                                        listSelect = nowPlayingStyleLabels.map { (it.first == nowPlayingStyle) to it.second },
                                    ),
                                confirm =
                                    runBlocking { getString(Res.string.change) } to { state ->
                                        val selected = state.selectOne?.getSelected()
                                        nowPlayingStyleLabels.firstOrNull { it.second == selected }?.first?.let {
                                            sharedViewModel.setNowPlayingStyle(it)
                                        }
                                    },
                                dismiss = runBlocking { getString(Res.string.cancel) },
                            ),
                        )
                    },
                )
            }
        }
        if (isOpen(SettingsCategory.APPEARANCE)) sectionItem(sectionOrder, "night_mode") {
            Column {
                SettingsSectionHeader(stringResource(Res.string.settings_section_night_mode))
                val aodThemeLabels =
                    listOf(
                        AOD_THEME_CLASSIC to stringResource(Res.string.aod_theme_classic),
                        AOD_THEME_AMBIENT to stringResource(Res.string.aod_theme_ambient),
                        AOD_THEME_ARTWORK to stringResource(Res.string.aod_theme_artwork),
                        AOD_THEME_MINIMAL to stringResource(Res.string.aod_theme_minimal),
                    )
                val currentAodTheme = aodThemePref ?: AOD_THEME_CLASSIC
                SettingItem(
                    title = stringResource(Res.string.aod_theme),
                    subtitle = aodThemeLabels.firstOrNull { it.first == currentAodTheme }?.second ?: "",
                    onClick = {
                        viewModel.setAlertData(
                            SettingAlertState(
                                title = runBlocking { getString(Res.string.aod_theme) },
                                selectOne =
                                    SettingAlertState.SelectData(
                                        listSelect = aodThemeLabels.map { (it.first == currentAodTheme) to it.second },
                                    ),
                                confirm =
                                    runBlocking { getString(Res.string.change) } to { state ->
                                        val selected = state.selectOne?.getSelected()
                                        aodThemeLabels.firstOrNull { it.second == selected }?.first?.let {
                                            sharedViewModel.setStringPref(PersonalizationKeys.AOD_THEME, it)
                                        }
                                    },
                                dismiss = runBlocking { getString(Res.string.cancel) },
                            ),
                        )
                    },
                )
                val aodClockOn = aodClockPref != DataStoreManager.FALSE
                SettingItem(
                    title = stringResource(Res.string.aod_clock),
                    subtitle = stringResource(Res.string.aod_clock_description),
                    smallSubtitle = true,
                    switch = (aodClockOn to { on -> sharedViewModel.setStringPref(PersonalizationKeys.AOD_CLOCK, if (on) DataStoreManager.TRUE else DataStoreManager.FALSE) }),
                )
                if (aodClockOn) {
                    val clockStyleLabels =
                        listOf(
                            AOD_CLOCK_GLASS to stringResource(Res.string.aod_clock_style_glass),
                            AOD_CLOCK_THIN to stringResource(Res.string.aod_clock_style_thin),
                            AOD_CLOCK_BOLD to stringResource(Res.string.aod_clock_style_bold),
                            AOD_CLOCK_MINIMAL to stringResource(Res.string.aod_clock_style_minimal),
                        )
                    val currentClockStyle = aodClockStylePref ?: AOD_CLOCK_GLASS
                    SettingItem(
                        title = stringResource(Res.string.aod_clock_style),
                        subtitle = clockStyleLabels.firstOrNull { it.first == currentClockStyle }?.second ?: "",
                        onClick = {
                            viewModel.setAlertData(
                                SettingAlertState(
                                    title = runBlocking { getString(Res.string.aod_clock_style) },
                                    selectOne =
                                        SettingAlertState.SelectData(
                                            listSelect = clockStyleLabels.map { (it.first == currentClockStyle) to it.second },
                                        ),
                                    confirm =
                                        runBlocking { getString(Res.string.change) } to { state ->
                                            val selected = state.selectOne?.getSelected()
                                            clockStyleLabels.firstOrNull { it.second == selected }?.first?.let {
                                                sharedViewModel.setStringPref(PersonalizationKeys.AOD_CLOCK_STYLE, it)
                                            }
                                        },
                                    dismiss = runBlocking { getString(Res.string.cancel) },
                                ),
                            )
                        },
                    )
                }
                if (getPlatform() == Platform.Android) {
                    SettingItem(
                        title = stringResource(Res.string.aod_lock_screen),
                        subtitle = stringResource(Res.string.aod_lock_screen_description),
                        smallSubtitle = true,
                        switch = (
                            (aodLockScreenPref != DataStoreManager.FALSE) to
                                { on -> sharedViewModel.setStringPref(PersonalizationKeys.AOD_LOCK_SCREEN, if (on) DataStoreManager.TRUE else DataStoreManager.FALSE) }
                        ),
                    )
                }
                SettingItem(
                    title = stringResource(Res.string.aod_burn_in),
                    subtitle = stringResource(Res.string.aod_burn_in_description),
                    smallSubtitle = true,
                    switch = (
                        (aodBurnInPref != DataStoreManager.FALSE) to
                            { on -> sharedViewModel.setStringPref(PersonalizationKeys.AOD_BURN_IN, if (on) DataStoreManager.TRUE else DataStoreManager.FALSE) }
                    ),
                )
                val autoDimLabels =
                    listOf(
                        "0" to stringResource(Res.string.aod_auto_dim_off),
                        "15" to stringResource(Res.string.aod_auto_dim_seconds, 15),
                        "30" to stringResource(Res.string.aod_auto_dim_seconds, 30),
                        "60" to stringResource(Res.string.aod_auto_dim_minute),
                    )
                val currentAutoDim = aodAutoDimPref ?: "0"
                SettingItem(
                    title = stringResource(Res.string.aod_auto_dim),
                    subtitle = autoDimLabels.firstOrNull { it.first == currentAutoDim }?.second ?: "",
                    onClick = {
                        viewModel.setAlertData(
                            SettingAlertState(
                                title = runBlocking { getString(Res.string.aod_auto_dim) },
                                selectOne =
                                    SettingAlertState.SelectData(
                                        listSelect = autoDimLabels.map { (it.first == currentAutoDim) to it.second },
                                    ),
                                confirm =
                                    runBlocking { getString(Res.string.change) } to { state ->
                                        val selected = state.selectOne?.getSelected()
                                        autoDimLabels.firstOrNull { it.second == selected }?.first?.let {
                                            sharedViewModel.setStringPref(PersonalizationKeys.AOD_AUTO_DIM, it)
                                        }
                                    },
                                dismiss = runBlocking { getString(Res.string.cancel) },
                            ),
                        )
                    },
                )
            }
        }
        if (isOpen(SettingsCategory.APPEARANCE)) sectionItem(sectionOrder, "layout") {
            Column {
                SettingsSectionHeader(stringResource(Res.string.settings_section_layout))
                // On every platform since upstream 2.5.0: Desktop glass is off by default too, and
                // follows this switch rather than being always on.
                SettingItem(
                    title = stringResource(Res.string.enable_liquid_glass_effect),
                    subtitle = stringResource(Res.string.enable_liquid_glass_effect_description),
                    smallSubtitle = true,
                    switch = (enableLiquidGlass to { viewModel.setEnableLiquidGlass(it) }),
                )
                if (enableLiquidGlass) {
                    val glassStyleLabels =
                        listOf(
                            DataStoreManager.GLASS_STYLE_APPLE to stringResource(Res.string.glass_style_apple),
                            DataStoreManager.GLASS_STYLE_CLASSIC to stringResource(Res.string.glass_style_classic),
                        )
                    SettingItem(
                        title = stringResource(Res.string.glass_style),
                        subtitle = glassStyleLabels.firstOrNull { it.first == glassStyle }?.second ?: "",
                        smallSubtitle = true,
                        onClick = {
                            viewModel.setAlertData(
                                SettingAlertState(
                                    title = runBlocking { getString(Res.string.glass_style) },
                                    selectOne =
                                        SettingAlertState.SelectData(
                                            listSelect = glassStyleLabels.map { (it.first == glassStyle) to it.second },
                                        ),
                                    confirm =
                                        runBlocking { getString(Res.string.change) } to { state ->
                                            val selected = state.selectOne?.getSelected()
                                            glassStyleLabels.firstOrNull { it.second == selected }?.first?.let {
                                                sharedViewModel.setGlassStyle(it)
                                            }
                                        },
                                    dismiss = runBlocking { getString(Res.string.cancel) },
                                ),
                            )
                        },
                    )
                }
                SettingItem(
                    title = stringResource(Res.string.apple_layout),
                    subtitle = stringResource(Res.string.apple_layout_description),
                    smallSubtitle = true,
                    switch = ((appleLayout == DataStoreManager.TRUE) to { sharedViewModel.setAppleLayout(it) }),
                )
                SettingItem(
                    title = stringResource(Res.string.large_titles),
                    subtitle = stringResource(Res.string.large_titles_description),
                    smallSubtitle = true,
                    switch = ((largeTitles == DataStoreManager.TRUE) to { sharedViewModel.setLargeTitles(it) }),
                )
                val menuSizeLabels =
                    listOf(
                        "M" to stringResource(Res.string.menu_button_size_default),
                        "L" to stringResource(Res.string.menu_button_size_large),
                        "XL" to stringResource(Res.string.menu_button_size_xl),
                    )
                val currentMenuSize = menuButtonSizePref ?: "L"
                SettingItem(
                    title = stringResource(Res.string.menu_button_size),
                    subtitle = menuSizeLabels.firstOrNull { it.first == currentMenuSize }?.second ?: "",
                    onClick = {
                        viewModel.setAlertData(
                            SettingAlertState(
                                title = runBlocking { getString(Res.string.menu_button_size) },
                                selectOne =
                                    SettingAlertState.SelectData(
                                        listSelect = menuSizeLabels.map { (it.first == currentMenuSize) to it.second },
                                    ),
                                confirm =
                                    runBlocking { getString(Res.string.change) } to { state ->
                                        val selected = state.selectOne?.getSelected()
                                        menuSizeLabels.firstOrNull { it.second == selected }?.first?.let {
                                            sharedViewModel.setStringPref(PersonalizationKeys.MENU_BUTTON_SIZE, it)
                                        }
                                    },
                                dismiss = runBlocking { getString(Res.string.cancel) },
                            ),
                        )
                    },
                )
                val topBarLabels =
                    listOf(
                        TOP_BAR_DEFAULT to stringResource(Res.string.top_bar_default),
                        TOP_BAR_BLUR to stringResource(Res.string.top_bar_blur),
                        TOP_BAR_DIM to stringResource(Res.string.top_bar_dim),
                        TOP_BAR_TRANSPARENT to stringResource(Res.string.top_bar_transparent),
                    )
                val currentTopBar = topBarStylePref ?: TOP_BAR_DEFAULT
                SettingItem(
                    title = stringResource(Res.string.top_bar_style),
                    subtitle = topBarLabels.firstOrNull { it.first == currentTopBar }?.second ?: "",
                    onClick = {
                        viewModel.setAlertData(
                            SettingAlertState(
                                title = runBlocking { getString(Res.string.top_bar_style) },
                                selectOne =
                                    SettingAlertState.SelectData(
                                        listSelect = topBarLabels.map { (it.first == currentTopBar) to it.second },
                                    ),
                                confirm =
                                    runBlocking { getString(Res.string.change) } to { state ->
                                        val selected = state.selectOne?.getSelected()
                                        topBarLabels.firstOrNull { it.second == selected }?.first?.let {
                                            sharedViewModel.setStringPref(PersonalizationKeys.TOP_BAR_STYLE, it)
                                        }
                                    },
                                dismiss = runBlocking { getString(Res.string.cancel) },
                            ),
                        )
                    },
                )
                val menuStyleLabels =
                    listOf(
                        MENU_STYLE_LIQUID to stringResource(Res.string.menu_style_liquid),
                        MENU_STYLE_FROSTED to stringResource(Res.string.menu_style_frosted),
                    )
                val currentMenuStyle = menuStylePref ?: MENU_STYLE_LIQUID
                SettingItem(
                    title = stringResource(Res.string.menu_style),
                    subtitle = menuStyleLabels.firstOrNull { it.first == currentMenuStyle }?.second ?: "",
                    onClick = {
                        viewModel.setAlertData(
                            SettingAlertState(
                                title = runBlocking { getString(Res.string.menu_style) },
                                selectOne =
                                    SettingAlertState.SelectData(
                                        listSelect = menuStyleLabels.map { (it.first == currentMenuStyle) to it.second },
                                    ),
                                confirm =
                                    runBlocking { getString(Res.string.change) } to { state ->
                                        val selected = state.selectOne?.getSelected()
                                        menuStyleLabels.firstOrNull { it.second == selected }?.first?.let {
                                            sharedViewModel.setStringPref(PersonalizationKeys.MENU_STYLE, it)
                                        }
                                    },
                                dismiss = runBlocking { getString(Res.string.cancel) },
                            ),
                        )
                    },
                )
                SettingItem(
                    title = stringResource(Res.string.show_mix_tab),
                    subtitle = stringResource(Res.string.show_mix_tab_description),
                    smallSubtitle = true,
                    switch = ((showMixTab == DataStoreManager.TRUE) to { sharedViewModel.setShowMixTab(it) }),
                )
            }
        }
        if (isOpen(SettingsCategory.APPEARANCE)) sectionItem(sectionOrder, "profile_badge") {
            Column {
                Text(
                    text = stringResource(Res.string.profile_badge),
                    style = typo().labelMedium,
                    color = MaterialTheme.colorScheme.onBackground,
                    modifier = Modifier.padding(vertical = 8.dp),
                )
                val enabled = badgeEnabled == DataStoreManager.TRUE
                SettingItem(
                    title = stringResource(Res.string.profile_badge),
                    subtitle = stringResource(Res.string.profile_badge_description),
                    smallSubtitle = true,
                    switch = (enabled to { on -> sharedViewModel.setStringPref(PersonalizationKeys.BADGE_ENABLED, if (on) DataStoreManager.TRUE else DataStoreManager.FALSE) }),
                )
                if (enabled) {
                    SettingItem(
                        title = stringResource(Res.string.profile_badge_name),
                        subtitle = badgeName?.takeIf { it.isNotBlank() } ?: stringResource(Res.string.profile_badge_name_default),
                        onClick = {
                            viewModel.setAlertData(
                                SettingAlertState(
                                    title = runBlocking { getString(Res.string.profile_badge_name) },
                                    message = runBlocking { getString(Res.string.profile_badge_name_message) },
                                    textField =
                                        SettingAlertState.TextFieldData(
                                            label = runBlocking { getString(Res.string.profile_badge_name) },
                                            value = badgeName.orEmpty(),
                                        ),
                                    confirm =
                                        runBlocking { getString(Res.string.change) } to { state ->
                                            sharedViewModel.setStringPref(PersonalizationKeys.BADGE_NAME, state.textField?.value?.take(40) ?: "")
                                        },
                                    dismiss = runBlocking { getString(Res.string.cancel) },
                                ),
                            )
                        },
                    )
                    SettingItem(
                        title = stringResource(Res.string.profile_badge_picture),
                        subtitle =
                            if (badgeAvatar.isNullOrBlank()) {
                                stringResource(Res.string.profile_badge_picture_youtube)
                            } else {
                                stringResource(Res.string.profile_badge_picture_custom)
                            },
                        onClick = { badgePhotoPicker.launch() },
                    )
                    if (!badgeAvatar.isNullOrBlank()) {
                        SettingItem(
                            title = stringResource(Res.string.profile_badge_picture_reset),
                            subtitle = stringResource(Res.string.profile_badge_picture_youtube),
                            onClick = { sharedViewModel.setStringPref(PersonalizationKeys.BADGE_AVATAR, "") },
                        )
                    }
                    val fontLabelsBadge =
                        listOf(
                            BadgeFont.SCRIPT.name to stringResource(Res.string.profile_badge_font_script),
                            BadgeFont.APP.name to stringResource(Res.string.profile_badge_font_app),
                            BadgeFont.POPPINS.name to stringResource(Res.string.font_poppins),
                        )
                    val currentBadgeFont = badgeFont ?: BadgeFont.SCRIPT.name
                    SettingItem(
                        title = stringResource(Res.string.profile_badge_font),
                        subtitle = fontLabelsBadge.firstOrNull { it.first == currentBadgeFont }?.second ?: "",
                        onClick = {
                            viewModel.setAlertData(
                                SettingAlertState(
                                    title = runBlocking { getString(Res.string.profile_badge_font) },
                                    selectOne =
                                        SettingAlertState.SelectData(
                                            listSelect = fontLabelsBadge.map { (it.first == currentBadgeFont) to it.second },
                                        ),
                                    confirm =
                                        runBlocking { getString(Res.string.change) } to { state ->
                                            val selected = state.selectOne?.getSelected()
                                            fontLabelsBadge.firstOrNull { it.second == selected }?.first?.let {
                                                sharedViewModel.setStringPref(PersonalizationKeys.BADGE_FONT, it)
                                            }
                                        },
                                    dismiss = runBlocking { getString(Res.string.cancel) },
                                ),
                            )
                        },
                    )
                    SettingItem(
                        title = stringResource(Res.string.profile_badge_name_color),
                        subtitle =
                            ColorFill.decode(badgeNameColor)?.let { fill ->
                                if (fill.gradient) stringResource(Res.string.fill_gradient) else "#" + fill.first.toHex()
                            } ?: ("#" + (badgeNameColor ?: "FFFFFF")),
                        smallSubtitle = true,
                        onClick = { badgeColorTarget = PersonalizationKeys.BADGE_NAME_COLOR },
                    )
                    val iconLabels =
                        listOf(
                            BadgeIcon.VERIFIED.name to stringResource(Res.string.profile_badge_icon_verified),
                            BadgeIcon.CHECK.name to stringResource(Res.string.profile_badge_icon_check),
                            BadgeIcon.STAR.name to stringResource(Res.string.profile_badge_icon_star),
                            BadgeIcon.HEART.name to stringResource(Res.string.profile_badge_icon_heart),
                            BadgeIcon.CROWN.name to stringResource(Res.string.profile_badge_icon_crown),
                            BadgeIcon.DIAMOND.name to stringResource(Res.string.profile_badge_icon_diamond),
                            BadgeIcon.FLAME.name to stringResource(Res.string.profile_badge_icon_flame),
                            BadgeIcon.NONE.name to stringResource(Res.string.profile_badge_icon_none),
                        )
                    val currentIcon = badgeIcon ?: BadgeIcon.VERIFIED.name
                    SettingItem(
                        title = stringResource(Res.string.profile_badge_icon),
                        subtitle = iconLabels.firstOrNull { it.first == currentIcon }?.second ?: "",
                        onClick = {
                            viewModel.setAlertData(
                                SettingAlertState(
                                    title = runBlocking { getString(Res.string.profile_badge_icon) },
                                    selectOne =
                                        SettingAlertState.SelectData(
                                            listSelect = iconLabels.map { (it.first == currentIcon) to it.second },
                                        ),
                                    confirm =
                                        runBlocking { getString(Res.string.change) } to { state ->
                                            val selected = state.selectOne?.getSelected()
                                            iconLabels.firstOrNull { it.second == selected }?.first?.let {
                                                sharedViewModel.setStringPref(PersonalizationKeys.BADGE_ICON, it)
                                            }
                                        },
                                    dismiss = runBlocking { getString(Res.string.cancel) },
                                ),
                            )
                        },
                    )
                    if (currentIcon != BadgeIcon.NONE.name) {
                        SettingItem(
                            title = stringResource(Res.string.profile_badge_icon_color),
                            subtitle = "#" + (badgeIconColor ?: "1D9BF0"),
                            smallSubtitle = true,
                            onClick = { badgeColorTarget = PersonalizationKeys.BADGE_ICON_COLOR },
                        )
                    }
                }
            }
        }
        // Sign-ins travel between this phone and a desktop by QR code, instead of logging in twice.
        if (isOpen(SettingsCategory.ACCOUNT)) sectionItem(sectionOrder, "login_sync") {
            Column {
                Text(
                    text = stringResource(Res.string.login_sync_section),
                    style = typo().labelMedium,
                    color = MaterialTheme.colorScheme.onBackground,
                    modifier = Modifier.padding(vertical = 8.dp),
                )
                SettingItem(
                    title =
                        stringResource(
                            if (getPlatform() == Platform.Android) Res.string.login_sync_android_title else Res.string.login_sync_desktop_title,
                        ),
                    subtitle =
                        stringResource(
                            if (getPlatform() == Platform.Android) {
                                Res.string.login_sync_android_description
                            } else {
                                Res.string.login_sync_desktop_description
                            },
                        ),
                    onClick = { showLoginSyncDialog = true },
                )
            }
        }
        if (isOpen(SettingsCategory.ACCOUNT)) sectionItem(sectionOrder, "content") {
            Column {
                Text(
                    text = stringResource(Res.string.content),
                    style = typo().labelMedium,
                    color = MaterialTheme.colorScheme.onBackground,
                    modifier = Modifier.padding(vertical = 8.dp),
                )
                SettingItem(
                    title = stringResource(Res.string.youtube_account),
                    subtitle = stringResource(Res.string.manage_your_youtube_accounts),
                    onClick = {
                        viewModel.getAllGoogleAccount()
                        showYouTubeAccountDialog = true
                    },
                )
                SettingItem(
                    title = stringResource(Res.string.language),
                    subtitle = SUPPORTED_LANGUAGE.getLanguageFromCode(language ?: "en-US"),
                    onClick = {
                        viewModel.setAlertData(
                            SettingAlertState(
                                title = runBlocking { getString(Res.string.language) },
                                selectOne =
                                    SettingAlertState.SelectData(
                                        listSelect =
                                            SUPPORTED_LANGUAGE.items.map {
                                                (it.toString() == SUPPORTED_LANGUAGE.getLanguageFromCode(language ?: "en-US")) to it.toString()
                                            },
                                    ),
                                confirm =
                                    runBlocking { getString(Res.string.change) } to { state ->
                                        val code = SUPPORTED_LANGUAGE.getCodeFromLanguage(state.selectOne?.getSelected() ?: "English")
                                        viewModel.setBasicAlertData(
                                            SettingBasicAlertState(
                                                title = runBlocking { getString(Res.string.warning) },
                                                message = runBlocking { getString(Res.string.change_language_warning) },
                                                confirm =
                                                    runBlocking { getString(Res.string.change) } to {
                                                        sharedViewModel.activityRecreate()
                                                        viewModel.setBasicAlertData(null)
                                                        viewModel.changeLanguage(code)
                                                    },
                                                dismiss = runBlocking { getString(Res.string.cancel) },
                                            ),
                                        )
                                    },
                                dismiss = runBlocking { getString(Res.string.cancel) },
                            ),
                        )
                    },
                )
                SettingItem(
                    title = stringResource(Res.string.content_country),
                    subtitle = location ?: "",
                    onClick = {
                        viewModel.setAlertData(
                            SettingAlertState(
                                title = runBlocking { getString(Res.string.content_country) },
                                selectOne =
                                    SettingAlertState.SelectData(
                                        listSelect =
                                            SUPPORTED_LOCATION.items.map { item ->
                                                (item.toString() == location) to item.toString()
                                            },
                                    ),
                                confirm =
                                    runBlocking { getString(Res.string.change) } to { state ->
                                        viewModel.changeLocation(
                                            state.selectOne?.getSelected() ?: "US",
                                        )
                                    },
                                dismiss = runBlocking { getString(Res.string.cancel) },
                            ),
                        )
                    },
                )
            }
        }
        if (isOpen(SettingsCategory.PLAYBACK)) sectionItem(sectionOrder, "quality") {
            Column {
                Text(
                    text = stringResource(Res.string.settings_quality_header),
                    style = typo().labelMedium,
                    color = MaterialTheme.colorScheme.onBackground,
                    modifier = Modifier.padding(vertical = 8.dp),
                )
                SettingItem(
                    title = stringResource(Res.string.preferred_audio_language),
                    subtitle = preferredAudioLanguage.ifEmpty { stringResource(Res.string.original_audio) },
                    onClick = {
                        viewModel.setAlertData(
                            SettingAlertState(
                                title = runBlocking { getString(Res.string.preferred_audio_language) },
                                textField =
                                    SettingAlertState.TextFieldData(
                                        label = runBlocking { getString(Res.string.preferred_audio_language) },
                                        value = preferredAudioLanguage,
                                        // Empty is valid here: it means "original audio".
                                        verifyCodeBlock = {
                                            (it.isEmpty() || it.isTwoLetterCode()) to
                                                runBlocking { getString(Res.string.invalid_language_code) }
                                        },
                                    ),
                                message = runBlocking { getString(Res.string.preferred_audio_language_message) },
                                confirm =
                                    runBlocking { getString(Res.string.change) } to { state ->
                                        viewModel.setPreferredAudioLanguage(state.textField?.value ?: "")
                                    },
                                dismiss = runBlocking { getString(Res.string.cancel) },
                            ),
                        )
                    },
                )
                SettingItem(
                    title = stringResource(Res.string.quality),
                    subtitle = quality ?: "",
                    smallSubtitle = true,
                    onClick = {
                        viewModel.setAlertData(
                            SettingAlertState(
                                title = runBlocking { getString(Res.string.quality) },
                                selectOne =
                                    SettingAlertState.SelectData(
                                        listSelect =
                                            QUALITY.items.map { item ->
                                                (item.toString() == quality) to item.toString()
                                            },
                                    ),
                                confirm =
                                    runBlocking { getString(Res.string.change) } to { state ->
                                        viewModel.changeQuality(state.selectOne?.getSelected())
                                    },
                                dismiss = runBlocking { getString(Res.string.cancel) },
                            ),
                        )
                    },
                )
                SettingItem(
                    title = stringResource(Res.string.download_quality),
                    subtitle = downloadQuality ?: "",
                    smallSubtitle = true,
                    onClick = {
                        viewModel.setAlertData(
                            SettingAlertState(
                                title = runBlocking { getString(Res.string.download_quality) },
                                selectOne =
                                    SettingAlertState.SelectData(
                                        listSelect =
                                            QUALITY.items.map { item ->
                                                (item.toString() == downloadQuality) to item.toString()
                                            },
                                    ),
                                confirm =
                                    runBlocking { getString(Res.string.change) } to { state ->
                                        state.selectOne?.getSelected()?.let { viewModel.setDownloadQuality(it) }
                                    },
                                dismiss = runBlocking { getString(Res.string.cancel) },
                            ),
                        )
                    },
                )
                SettingItem(
                    title = stringResource(Res.string.video_quality),
                    subtitle = videoQuality ?: "",
                    onClick = {
                        viewModel.setAlertData(
                            SettingAlertState(
                                title = runBlocking { getString(Res.string.video_quality) },
                                selectOne =
                                    SettingAlertState.SelectData(
                                        listSelect =
                                            VIDEO_QUALITY.items.map { item ->
                                                (item.toString() == videoQuality) to item.toString()
                                            },
                                    ),
                                confirm =
                                    runBlocking { getString(Res.string.change) } to { state ->
                                        viewModel.changeVideoQuality(state.selectOne?.getSelected() ?: "")
                                    },
                                dismiss = runBlocking { getString(Res.string.cancel) },
                            ),
                        )
                    },
                )
                SettingItem(
                    title = stringResource(Res.string.video_download_quality),
                    subtitle = videoDownloadQuality ?: "",
                    onClick = {
                        viewModel.setAlertData(
                            SettingAlertState(
                                title = runBlocking { getString(Res.string.video_download_quality) },
                                selectOne =
                                    SettingAlertState.SelectData(
                                        listSelect =
                                            VIDEO_QUALITY.items.map { item ->
                                                (item.toString() == videoDownloadQuality) to item.toString()
                                            },
                                    ),
                                confirm =
                                    runBlocking { getString(Res.string.change) } to { state ->
                                        viewModel.setVideoDownloadQuality(state.selectOne?.getSelected() ?: "")
                                    },
                                dismiss = runBlocking { getString(Res.string.cancel) },
                            ),
                        )
                    },
                )
                SettingItem(
                    title = stringResource(Res.string.auto_download_liked_songs),
                    subtitle = stringResource(Res.string.auto_download_liked_songs_description),
                    smallSubtitle = true,
                    switch = (autoDownloadLikedSongs to { viewModel.setAutoDownloadLikedSongs(it) }),
                )
                // Smart downloads are Android only.
                if (getPlatform() == Platform.Android) {
                    SettingItem(
                        title = stringResource(Res.string.smart_downloads),
                        subtitle =
                            stringResource(
                                if (localTrackingEnabled) {
                                    Res.string.smart_downloads_description
                                } else {
                                    Res.string.smart_downloads_needs_local_tracking
                                },
                            ),
                        smallSubtitle = true,
                        switch = (smartDownloadsEnabled to { viewModel.setSmartDownloadsEnabled(it) }),
                        // Songs are picked from local tracking, so it gates switching on. Switching off
                        // stays possible without it, or the downloaded songs could not be cleared.
                        isEnable = localTrackingEnabled || smartDownloadsEnabled,
                    )
                    if (smartDownloadsEnabled) {
                        SettingItem(
                            title = stringResource(Res.string.smart_downloads_size),
                            subtitle = stringResource(Res.string.smart_downloads_size_value, smartDownloadsCount),
                            smallSubtitle = true,
                            onClick = {
                                viewModel.setAlertData(
                                    SettingAlertState(
                                        title = runBlocking { getString(Res.string.smart_downloads_size) },
                                        selectOne =
                                            SettingAlertState.SelectData(
                                                listSelect =
                                                    listOf(25, 50, 100).map { count ->
                                                        (count == smartDownloadsCount) to count.toString()
                                                    },
                                            ),
                                        confirm =
                                            runBlocking { getString(Res.string.change) } to { state ->
                                                state.selectOne?.getSelected()?.toIntOrNull()?.let { viewModel.setSmartDownloadsCount(it) }
                                            },
                                        dismiss = runBlocking { getString(Res.string.cancel) },
                                    ),
                                )
                            },
                        )
                    }
                }
                SettingItem(
                    title = stringResource(Res.string.play_video_for_video_track_instead_of_audio_only),
                    subtitle = stringResource(Res.string.such_as_music_video_lyrics_video_podcasts_and_more),
                    smallSubtitle = true,
                    switch = (playVideo to { viewModel.setPlayVideoInsteadOfAudio(it) }),
                )
                SettingItem(
                    title = stringResource(Res.string.radio_audio_only),
                    subtitle = stringResource(Res.string.radio_audio_only_description),
                    smallSubtitle = true,
                    switch = (radioAudioOnly to { viewModel.setRadioAudioOnly(it) }),
                )
            }
        }
        if (isOpen(SettingsCategory.ACCOUNT)) sectionItem(sectionOrder, "content_more") {
            Column {
                SettingItem(
                    title = stringResource(Res.string.sync_follow_to_youtube),
                    subtitle = stringResource(Res.string.sync_follow_to_youtube_description),
                    smallSubtitle = true,
                    switch = (syncFollowToYouTube to { viewModel.setSyncFollowToYouTube(it) }),
                    // Writing to someone's YouTube account needs a session, so the row is dead
                    // while signed out. Clearing the stored flag is NOT done from here: the reset
                    // belongs to the logout itself (SettingsViewModel.setUsedAccount /
                    // logOutAllYouTube), which runs whether or not Settings is ever opened.
                    isEnable = loggedIn == DataStoreManager.TRUE,
                )
                SettingItem(
                    title = stringResource(Res.string.send_back_listening_data_to_google),
                    subtitle =
                        stringResource(
                            Res.string
                                .upload_your_listening_history_to_youtube_music_server_it_will_make_yt_music_recommendation_system_better_working_only_if_logged_in,
                        ),
                    smallSubtitle = true,
                    switch = (sendData to { viewModel.setSendBackToGoogle(it) }),
                )
                SettingItem(
                    title = stringResource(Res.string.play_explicit_content),
                    subtitle = stringResource(Res.string.play_explicit_content_description),
                    switch = (explicitContentEnabled to { viewModel.setExplicitContentEnabled(it) }),
                )
                SettingItem(
                    title = stringResource(Res.string.keep_your_youtube_playlist_offline),
                    subtitle = stringResource(Res.string.keep_your_youtube_playlist_offline_description),
                    switch = (keepYoutubePlaylistOffline to { viewModel.setKeepYouTubePlaylistOffline(it) }),
                )
                /*
                SettingItem(
                    title = stringResource(Res.string.combine_local_and_youtube_liked_songs),
                    subtitle = stringResource(Res.string.combine_local_and_youtube_liked_songs_description),
                    switch = (combineLocalAndYouTubeLiked to { viewModel.setCombineLocalAndYouTubeLiked(it) })
                )
                 */
                SettingItem(
                    title = stringResource(Res.string.proxy),
                    subtitle = stringResource(Res.string.proxy_description),
                    switch = (usingProxy to { viewModel.setUsingProxy(it) }),
                )
            }
        }
        if (isOpen(SettingsCategory.ACCOUNT)) sectionItem(sectionOrder, "proxy") {
            Crossfade(usingProxy) { it ->
                if (it) {
                    Column {
                        SettingItem(
                            title = stringResource(Res.string.proxy_type),
                            subtitle =
                                when (proxyType) {
                                    DataStoreManager.ProxyType.PROXY_TYPE_HTTP -> stringResource(Res.string.http)
                                    DataStoreManager.ProxyType.PROXY_TYPE_SOCKS -> stringResource(Res.string.socks)
                                },
                            onClick = {
                                viewModel.setAlertData(
                                    SettingAlertState(
                                        title = runBlocking { getString(Res.string.proxy_type) },
                                        selectOne =
                                            SettingAlertState.SelectData(
                                                listSelect =
                                                    listOf(
                                                        (proxyType == DataStoreManager.ProxyType.PROXY_TYPE_HTTP) to
                                                            runBlocking {
                                                                getString(
                                                                    Res.string.http,
                                                                )
                                                            },
                                                        (proxyType == DataStoreManager.ProxyType.PROXY_TYPE_SOCKS) to
                                                            runBlocking { getString(Res.string.socks) },
                                                    ),
                                            ),
                                        confirm =
                                            runBlocking { getString(Res.string.change) } to { state ->
                                                viewModel.setProxy(
                                                    if (state.selectOne?.getSelected() == runBlocking { getString(Res.string.socks) }) {
                                                        DataStoreManager.ProxyType.PROXY_TYPE_SOCKS
                                                    } else {
                                                        DataStoreManager.ProxyType.PROXY_TYPE_HTTP
                                                    },
                                                    proxyHost,
                                                    proxyPort,
                                                )
                                            },
                                        dismiss = runBlocking { getString(Res.string.cancel) },
                                    ),
                                )
                            },
                        )
                        SettingItem(
                            title = stringResource(Res.string.proxy_host),
                            subtitle = proxyHost,
                            onClick = {
                                viewModel.setAlertData(
                                    SettingAlertState(
                                        title = runBlocking { getString(Res.string.proxy_host) },
                                        message = runBlocking { getString(Res.string.proxy_host_message) },
                                        textField =
                                            SettingAlertState.TextFieldData(
                                                label = runBlocking { getString(Res.string.proxy_host) },
                                                value = proxyHost,
                                                verifyCodeBlock = {
                                                    isValidProxyHost(it) to runBlocking { getString(Res.string.invalid_host) }
                                                },
                                            ),
                                        confirm =
                                            runBlocking { getString(Res.string.change) } to { state ->
                                                viewModel.setProxy(
                                                    proxyType,
                                                    state.textField?.value ?: "",
                                                    proxyPort,
                                                )
                                            },
                                        dismiss = runBlocking { getString(Res.string.cancel) },
                                    ),
                                )
                            },
                        )
                        SettingItem(
                            title = stringResource(Res.string.proxy_port),
                            subtitle = proxyPort.toString(),
                            onClick = {
                                viewModel.setAlertData(
                                    SettingAlertState(
                                        title = runBlocking { getString(Res.string.proxy_port) },
                                        message = runBlocking { getString(Res.string.proxy_port_message) },
                                        textField =
                                            SettingAlertState.TextFieldData(
                                                label = runBlocking { getString(Res.string.proxy_port) },
                                                value = proxyPort.toString(),
                                                verifyCodeBlock = {
                                                    (it.toIntOrNull() != null) to runBlocking { getString(Res.string.invalid_port) }
                                                },
                                            ),
                                        confirm =
                                            runBlocking { getString(Res.string.change) } to { state ->
                                                viewModel.setProxy(
                                                    proxyType,
                                                    proxyHost,
                                                    state.textField?.value?.toIntOrNull() ?: 0,
                                                )
                                            },
                                        dismiss = runBlocking { getString(Res.string.cancel) },
                                    ),
                                )
                            },
                        )
                        SettingItem(
                            title = stringResource(Res.string.proxy_username),
                            subtitle = proxyUsername,
                            onClick = {
                                viewModel.setAlertData(
                                    SettingAlertState(
                                        title = runBlocking { getString(Res.string.proxy_username) },
                                        message = runBlocking { getString(Res.string.proxy_username_message) },
                                        textField =
                                            SettingAlertState.TextFieldData(
                                                label = runBlocking { getString(Res.string.proxy_username) },
                                                value = proxyUsername,
                                            ),
                                        confirm =
                                            runBlocking { getString(Res.string.change) } to { state ->
                                                viewModel.setProxyCredentials(
                                                    state.textField?.value ?: "",
                                                    proxyPassword,
                                                )
                                            },
                                        dismiss = runBlocking { getString(Res.string.cancel) },
                                    ),
                                )
                            },
                        )
                        SettingItem(
                            title = stringResource(Res.string.proxy_password),
                            subtitle =
                                if (proxyPassword.isEmpty()) {
                                    ""
                                } else {
                                    "\u2022".repeat(proxyPassword.length)
                                },
                            onClick = {
                                viewModel.setAlertData(
                                    SettingAlertState(
                                        title = runBlocking { getString(Res.string.proxy_password) },
                                        message = runBlocking { getString(Res.string.proxy_password_message) },
                                        textField =
                                            SettingAlertState.TextFieldData(
                                                label = runBlocking { getString(Res.string.proxy_password) },
                                                value = proxyPassword,
                                            ),
                                        confirm =
                                            runBlocking { getString(Res.string.change) } to { state ->
                                                viewModel.setProxyCredentials(
                                                    proxyUsername,
                                                    state.textField?.value ?: "",
                                                )
                                            },
                                        dismiss = runBlocking { getString(Res.string.cancel) },
                                    ),
                                )
                            },
                        )
                    }
                }
            }
        }
        if (getPlatform() == Platform.Android) {
            if (isOpen(SettingsCategory.PLAYBACK)) sectionItem(sectionOrder, "audio") {
                Column {
                    Text(
                        text = stringResource(Res.string.audio),
                        style = typo().labelMedium,
                        color = MaterialTheme.colorScheme.onBackground,
                        modifier = Modifier.padding(vertical = 8.dp),
                    )
                    SettingItem(
                        title = stringResource(Res.string.normalize_volume),
                        subtitle = stringResource(Res.string.balance_media_loudness),
                        switch = (normalizeVolume to { viewModel.setNormalizeVolume(it) }),
                    )
                    SettingItem(
                        title = stringResource(Res.string.skip_silent),
                        subtitle = stringResource(Res.string.skip_no_music_part),
                        switch = (skipSilent to { viewModel.setSkipSilent(it) }),
                    )
                    val equalizerTypeLabels =
                        listOf(
                            DataStoreManager.EQUALIZER_TYPE_BUILT_IN to stringResource(Res.string.equalizer_type_built_in),
                            DataStoreManager.EQUALIZER_TYPE_SYSTEM to stringResource(Res.string.equalizer_type_system),
                        )
                    SettingItem(
                        title = stringResource(Res.string.equalizer_type),
                        subtitle = equalizerTypeLabels.firstOrNull { it.first == equalizerType }?.second ?: "",
                        onClick = {
                            viewModel.setAlertData(
                                SettingAlertState(
                                    title = runBlocking { getString(Res.string.equalizer_type) },
                                    selectOne =
                                        SettingAlertState.SelectData(
                                            listSelect = equalizerTypeLabels.map { (it.first == equalizerType) to it.second },
                                        ),
                                    confirm =
                                        runBlocking { getString(Res.string.change) } to { state ->
                                            val selected = state.selectOne?.getSelected()
                                            equalizerTypeLabels.firstOrNull { it.second == selected }?.first?.let {
                                                viewModel.setEqualizerType(it)
                                            }
                                        },
                                    dismiss = runBlocking { getString(Res.string.cancel) },
                                ),
                            )
                        },
                    )
                    AnimatedVisibility(visible = equalizerType == DataStoreManager.EQUALIZER_TYPE_SYSTEM) {
                        SettingItem(
                            title = stringResource(Res.string.open_system_equalizer),
                            subtitle =
                                if (castState.isRemote) {
                                    stringResource(Res.string.not_available_while_casting)
                                } else {
                                    stringResource(Res.string.use_your_system_equalizer)
                                },
                            isEnable = !castState.isRemote,
                            onClick = {
                                coroutineScope.launch {
                                    resultLauncher.launch()
                                }
                            },
                        )
                    }
                }
            }
        }
        if (isOpen(SettingsCategory.PLAYBACK)) sectionItem(sectionOrder, "playback") {
            Column {
                Text(
                    text = stringResource(Res.string.playback),
                    style = typo().labelMedium,
                    color = MaterialTheme.colorScheme.onBackground,
                    modifier = Modifier.padding(vertical = 8.dp),
                )
                // Under Playback rather than Audio because that whole group sits inside an
                // Android-only branch — "Open system equalizer" is an Android feature — and this
                // one is on both platforms: mpv's `af` chain on Desktop, an AudioProcessor in the
                // Media3 sink on Android, driven from the same stored curve.
                // Hidden while the system equalizer is chosen: the player bypasses the built-in
                // curve then, and two equalizers on one session would multiply.
                AnimatedVisibility(visible = getPlatform() != Platform.Android || equalizerType != DataStoreManager.EQUALIZER_TYPE_SYSTEM) {
                    Column {
                        SettingItem(
                            title = stringResource(Res.string.equalizer),
                            subtitle = stringResource(Res.string.equalizer_description),
                            smallSubtitle = true,
                            switch = (equalizerEnabled to { viewModel.setEqualizerEnabled(it) }),
                        )
                        // Only while on. A curve that visibly does nothing is worse than no curve —
                        // and the stored bands survive the switch, so turning it back on returns to
                        // the shape the user built rather than to flat.
                        AnimatedVisibility(visible = equalizerEnabled) {
                            EqualizerSection()
                        }
                    }
                }
                // Beside the equalizer rather than in its own group: all three are the same kind of
                // thing — one stored setting reshaping the audio on both backends — and a user
                // hunting for "reverb" looks wherever the sound settings are, not under a heading
                // they have to guess.
                SettingItem(
                    title = stringResource(Res.string.audio_delay),
                    subtitle = stringResource(Res.string.audio_delay_description),
                    smallSubtitle = true,
                    switch = (delayEnabled to { viewModel.setDelayEnabled(it) }),
                )
                // Only while on, like the curve — and the three values survive the switch, so
                // turning it back on returns to the echo the user dialled in.
                AnimatedVisibility(visible = delayEnabled) {
                    DelaySection()
                }
                SettingItem(
                    title = stringResource(Res.string.audio_reverb),
                    subtitle = stringResource(Res.string.audio_reverb_description),
                    smallSubtitle = true,
                    switch = (reverbEnabled to { viewModel.setReverbEnabled(it) }),
                )
                // Same again: the room and the wet level outlive the switch.
                AnimatedVisibility(visible = reverbEnabled) {
                    ReverbSection()
                }
                SettingItem(
                    title = stringResource(Res.string.save_playback_state),
                    subtitle = stringResource(Res.string.save_shuffle_and_repeat_mode),
                    switch = (savePlaybackState to { viewModel.setSavedPlaybackState(it) }),
                )
                if (getPlatform() == Platform.Android) {
                    SettingItem(
                        title = stringResource(Res.string.kill_service_on_exit),
                        subtitle = stringResource(Res.string.kill_service_on_exit_description),
                        switch = (killServiceOnExit to { viewModel.setKillServiceOnExit(it) }),
                    )
                }
            }
        }
        // Crossfade Settings (all platforms)
        if (isOpen(SettingsCategory.PLAYBACK)) sectionItem(sectionOrder, "crossfade_settings") {
            Column {
                SettingItem(
                    title = stringResource(Res.string.crossfade),
                    subtitle =
                        if (castState.isRemote) {
                            stringResource(Res.string.not_available_while_casting)
                        } else {
                            stringResource(Res.string.crossfade_description)
                        },
                    smallSubtitle = true,
                    switch = (crossfadeEnabled to { viewModel.setCrossfadeEnabled(it) }),
                    isEnable = !castState.isRemote,
                )
                AnimatedVisibility(visible = crossfadeEnabled) {
                    Column {
                        SettingItem(
                            title = stringResource(Res.string.crossfade_duration),
                            subtitle =
                                if (castState.isRemote) {
                                    stringResource(Res.string.not_available_while_casting)
                                } else if (crossfadeDuration == DataStoreManager.CROSSFADE_DURATION_AUTO) {
                                    stringResource(Res.string.crossfade_auto)
                                } else {
                                    "${crossfadeDuration / 1000}s"
                                },
                            isEnable = !castState.isRemote,
                            onClick = {
                                viewModel.setAlertData(
                                    SettingAlertState(
                                        title = runBlocking { getString(Res.string.crossfade_duration) },
                                        selectOne =
                                            SettingAlertState.SelectData(
                                                listSelect =
                                                    listOf(
                                                        (crossfadeDuration == DataStoreManager.CROSSFADE_DURATION_AUTO) to
                                                            runBlocking { getString(Res.string.crossfade_auto) },
                                                        (crossfadeDuration == 1000) to "1s",
                                                        (crossfadeDuration == 2000) to "2s",
                                                        (crossfadeDuration == 3000) to "3s",
                                                        (crossfadeDuration == 5000) to "5s",
                                                        (crossfadeDuration == 8000) to "8s",
                                                        (crossfadeDuration == 10000) to "10s",
                                                        (crossfadeDuration == 12000) to "12s",
                                                        (crossfadeDuration == 15000) to "15s",
                                                        (crossfadeDuration == 20000) to "20s",
                                                        (crossfadeDuration == 30000) to "30s",
                                                    ),
                                            ),
                                        confirm =
                                            runBlocking { getString(Res.string.change) } to { state ->
                                                val duration =
                                                    when (state.selectOne?.getSelected()) {
                                                        runBlocking {
                                                            getString(
                                                                Res.string.crossfade_auto,
                                                            )
                                                        },
                                                        -> DataStoreManager.CROSSFADE_DURATION_AUTO
                                                        "1s" -> 1000
                                                        "2s" -> 2000
                                                        "3s" -> 3000
                                                        "5s" -> 5000
                                                        "8s" -> 8000
                                                        "10s" -> 10000
                                                        "12s" -> 12000
                                                        "15s" -> 15000
                                                        "20s" -> 20000
                                                        "30s" -> 30000
                                                        else -> 5000
                                                    }
                                                viewModel.setCrossfadeDuration(duration)
                                            },
                                        dismiss = runBlocking { getString(Res.string.cancel) },
                                    ),
                                )
                            },
                        )
//                        if (getPlatform() == Platform.Android) {
                        SettingItem(
                            title = stringResource(Res.string.crossfade_dj_mode),
                            subtitle =
                                if (castState.isRemote) {
                                    stringResource(Res.string.not_available_while_casting)
                                } else {
                                    stringResource(Res.string.crossfade_dj_mode_description)
                                },
                            smallSubtitle = true,
                            switch = ((crossfadeDjMode) to { viewModel.setCrossfadeDjMode(it) }),
                            isEnable = !castState.isRemote,
                        )
                        SettingItem(
                            title = stringResource(Res.string.crossfade_skip_album),
                            subtitle =
                                if (castState.isRemote) {
                                    stringResource(Res.string.not_available_while_casting)
                                } else {
                                    stringResource(Res.string.crossfade_skip_album_description)
                                },
                            smallSubtitle = true,
                            switch = ((crossfadeSkipAlbum) to { viewModel.setCrossfadeSkipAlbum(it) }),
                            isEnable = !castState.isRemote,
                        )
//                        }
                    }
                }
            }
        }
        // Deliberately not part of "storage" further down, which is Android-only: tracking and the
        // rows it leaves behind exist on Desktop just the same. The switch that produces the history
        // and the button that erases it belong together.
        if (isOpen(SettingsCategory.PLAYBACK)) sectionItem(sectionOrder, "performance") {
            Column {
                Text(
                    text = stringResource(Res.string.settings_performance_header),
                    style = typo().labelMedium,
                    color = MaterialTheme.colorScheme.onBackground,
                    modifier = Modifier.padding(vertical = 8.dp),
                )
                SettingItem(
                    title = stringResource(Res.string.fast_song_loading),
                    subtitle = stringResource(Res.string.fast_song_loading_description),
                    smallSubtitle = true,
                    switch = ((fastSongLoading == DataStoreManager.TRUE) to { sharedViewModel.setFastStreamLoading(it) }),
                )
                SettingItem(
                    title = stringResource(Res.string.adaptive_quality_weak_network),
                    subtitle = stringResource(Res.string.adaptive_quality_weak_network_description),
                    smallSubtitle = true,
                    switch = (
                        (adaptiveQuality != DataStoreManager.FALSE) to { enabled: Boolean ->
                            sharedViewModel.setStringPref(
                                NetworkQuality.ADAPTIVE_QUALITY_KEY,
                                if (enabled) DataStoreManager.TRUE else DataStoreManager.FALSE,
                            )
                        }
                    ),
                )
                SettingItem(
                    title = stringResource(Res.string.battery_saver),
                    subtitle = stringResource(Res.string.battery_saver_description),
                    smallSubtitle = true,
                    switch = ((batterySaver == DataStoreManager.TRUE) to { sharedViewModel.setBatterySaver(it) }),
                )
            }
        }
        if (isOpen(SettingsCategory.STORAGE)) sectionItem(sectionOrder, "listening_history") {
            Column {
                Text(
                    text = stringResource(Res.string.listening_history),
                    style = typo().labelMedium,
                    color = MaterialTheme.colorScheme.onBackground,
                    modifier = Modifier.padding(vertical = 8.dp),
                )
                SettingItem(
                    title = stringResource(Res.string.local_tracking_title),
                    subtitle = stringResource(Res.string.local_tracking_description),
                    switch = (localTrackingEnabled to { viewModel.setLocalTrackingEnabled(it) }),
                )
                SettingItem(
                    title = stringResource(Res.string.clear_listening_history),
                    subtitle = stringResource(Res.string.clear_listening_history_description),
                    onClick = {
                        viewModel.setBasicAlertData(
                            SettingBasicAlertState(
                                title = runBlocking { getString(Res.string.clear_listening_history) },
                                message = runBlocking { getString(Res.string.clear_listening_history_confirm) },
                                confirm =
                                    runBlocking { getString(Res.string.clear) } to {
                                        viewModel.clearListeningHistory()
                                    },
                                dismiss = runBlocking { getString(Res.string.cancel) },
                            ),
                        )
                    },
                )
            }
        }
        if (isOpen(SettingsCategory.LYRICS)) sectionItem(sectionOrder, "lyrics_display") {
            Column {
                Text(
                    text = stringResource(Res.string.settings_lyrics_display_header),
                    style = typo().labelMedium,
                    color = MaterialTheme.colorScheme.onBackground,
                    modifier = Modifier.padding(vertical = 8.dp),
                )
                val requiresAndroid12 = " (" + stringResource(Res.string.requires_android_12) + ")"
                // Hidden outright below Android 12 rather than offered with one option: the Apple
                // Music treatment IS the blur, and Modifier.blur is a documented no-op there, so
                // the choice would be between Classic and a broken-looking Classic.
                if (isLyricsBlurSupported()) {
                    val lyricsStyleLabels =
                        listOf(
                            DataStoreManager.LYRICS_STYLE_CLASSIC to stringResource(Res.string.lyrics_style_classic),
                            DataStoreManager.LYRICS_STYLE_APPLE_MUSIC to
                                stringResource(Res.string.lyrics_style_apple_music) + requiresAndroid12,
                        )
                    SettingItem(
                        title = stringResource(Res.string.lyrics_style),
                        subtitle = lyricsStyleLabels.firstOrNull { it.first == lyricsStyle }?.second ?: "",
                        onClick = {
                            viewModel.setAlertData(
                                SettingAlertState(
                                    title = runBlocking { getString(Res.string.lyrics_style) },
                                    selectOne =
                                        SettingAlertState.SelectData(
                                            listSelect = lyricsStyleLabels.map { (it.first == lyricsStyle) to it.second },
                                        ),
                                    confirm =
                                        runBlocking { getString(Res.string.change) } to { state ->
                                            val selected = state.selectOne?.getSelected()
                                            lyricsStyleLabels.firstOrNull { it.second == selected }?.first?.let {
                                                sharedViewModel.setLyricsStyle(it)
                                            }
                                        },
                                    dismiss = runBlocking { getString(Res.string.cancel) },
                                ),
                            )
                        },
                    )
                }

                // Independent of BOTH style settings, and not gated on Android 12: this changes
                // what the words SAY, not how they are drawn, so it applies to every style on
                // every version. Sits next to them because a user looking for "something about
                // lyrics" looks in one place.
                val romanizationLabels =
                    listOf(
                        RomanizationLanguage.JAPANESE to stringResource(Res.string.romanization_japanese),
                        RomanizationLanguage.KOREAN to stringResource(Res.string.romanization_korean),
                        RomanizationLanguage.CHINESE to stringResource(Res.string.romanization_chinese),
                        RomanizationLanguage.HINDI to stringResource(Res.string.romanization_hindi),
                        RomanizationLanguage.PUNJABI to stringResource(Res.string.romanization_punjabi),
                        RomanizationLanguage.RUSSIAN to stringResource(Res.string.romanization_russian),
                        RomanizationLanguage.UKRAINIAN to stringResource(Res.string.romanization_ukrainian),
                        RomanizationLanguage.SERBIAN to stringResource(Res.string.romanization_serbian),
                        RomanizationLanguage.BULGARIAN to stringResource(Res.string.romanization_bulgarian),
                        RomanizationLanguage.BELARUSIAN to stringResource(Res.string.romanization_belarusian),
                        RomanizationLanguage.KYRGYZ to stringResource(Res.string.romanization_kyrgyz),
                        RomanizationLanguage.MACEDONIAN to stringResource(Res.string.romanization_macedonian),
                    )
                val romanizationSelected = RomanizationLanguage.parse(romanizationStored)
                SettingItem(
                    title = stringResource(Res.string.lyrics_romanization),
                    // Two different jobs for one line. Off, the row has to explain what the
                    // feature IS — nobody guesses "romanization" from the title alone. On, the only
                    // question worth answering at a glance is which of the twelve are picked, and
                    // the explanation has served its purpose.
                    subtitle =
                        if (romanizationSelected.isEmpty()) {
                            stringResource(Res.string.lyrics_romanization_description)
                        } else {
                            val selectedNames =
                                romanizationLabels.filter { it.first in romanizationSelected }.joinToString(", ") { it.second }
                            // Japanese is the one language with a dictionary pack to fetch; while
                            // that is in flight — or has failed — the row says so, instead of
                            // listing Japanese as if it were already live.
                            when {
                                RomanizationLanguage.JAPANESE !in romanizationSelected -> selectedNames
                                japaneseDictionaryState == RomanizationDictionaryState.DOWNLOADING ->
                                    "$selectedNames — ${stringResource(Res.string.romanization_japanese_dict_downloading)}"
                                japaneseDictionaryState == RomanizationDictionaryState.FAILED ->
                                    "$selectedNames — ${stringResource(Res.string.romanization_japanese_dict_failed)}"
                                else -> selectedNames
                            }
                        },
                    onClick = {
                        viewModel.setAlertData(
                            SettingAlertState(
                                title = runBlocking { getString(Res.string.lyrics_romanization) },
                                // NO `message` here, deliberately. The dialog picks its body with
                                // an if/else-if chain that tests `message` FIRST, and that branch
                                // renders only the text and an optional textField — a multipleSelect
                                // passed alongside it is never reached, so the dialog came up with
                                // the description and no languages at all.
                                multipleSelect =
                                    SettingAlertState.SelectData(
                                        listSelect =
                                            romanizationLabels.map { (language, label) ->
                                                (language in romanizationSelected) to label
                                            },
                                    ),
                                confirm =
                                    runBlocking { getString(Res.string.save) } to { state ->
                                        val chosen = state.multipleSelect?.getListSelected().orEmpty()
                                        val languages =
                                            romanizationLabels.filter { it.second in chosen }.map { it.first }.toSet()
                                        sharedViewModel.setRomanizationLanguages(languages)
                                        // Japanese needs its dictionary pack on disk. A no-op when
                                        // it is already there (or bundled, as on Desktop) — and the
                                        // retry after a FAILED attempt is simply confirming again.
                                        if (RomanizationLanguage.JAPANESE in languages) {
                                            viewModel.downloadJapaneseDictionaryIfNeeded()
                                        }
                                    },
                                dismiss = runBlocking { getString(Res.string.cancel) },
                            ),
                        )
                    },
                )
            }
        }
        if (isOpen(SettingsCategory.LYRICS)) sectionItem(sectionOrder, "lyrics") {
            Column {
                Text(
                    text = stringResource(Res.string.lyrics),
                    style = typo().labelMedium,
                    color = MaterialTheme.colorScheme.onBackground,
                    modifier = Modifier.padding(vertical = 8.dp),
                )
                SettingItem(
                    title = stringResource(Res.string.main_lyrics_provider),
                    subtitle =
                        when (mainLyricsProvider) {
                            DataStoreManager.SIMPMUSIC -> stringResource(Res.string.simpmusic_lyrics)
                            DataStoreManager.YOUTUBE -> stringResource(Res.string.youtube_transcript)
                            DataStoreManager.LRCLIB -> stringResource(Res.string.lrclib)
                            DataStoreManager.BETTER_LYRICS -> stringResource(Res.string.better_lyrics)
                            else -> stringResource(Res.string.unknown)
                        },
                    onClick = {
                        viewModel.setAlertData(
                            SettingAlertState(
                                title = runBlocking { getString(Res.string.main_lyrics_provider) },
                                selectOne =
                                    SettingAlertState.SelectData(
                                        listSelect =
                                            listOf(
                                                (mainLyricsProvider == DataStoreManager.SIMPMUSIC) to
                                                    runBlocking { getString(Res.string.simpmusic_lyrics) },
                                                (mainLyricsProvider == DataStoreManager.YOUTUBE) to
                                                    runBlocking { getString(Res.string.youtube_transcript) },
                                                (mainLyricsProvider == DataStoreManager.LRCLIB) to runBlocking { getString(Res.string.lrclib) },
                                                (mainLyricsProvider == DataStoreManager.BETTER_LYRICS) to
                                                    runBlocking { getString(Res.string.better_lyrics) },
                                            ),
                                    ),
                                confirm =
                                    runBlocking { getString(Res.string.change) } to { state ->
                                        viewModel.setLyricsProvider(
                                            when (state.selectOne?.getSelected()) {
                                                runBlocking { getString(Res.string.simpmusic_lyrics) } -> DataStoreManager.SIMPMUSIC
                                                runBlocking { getString(Res.string.youtube_transcript) } -> DataStoreManager.YOUTUBE
                                                runBlocking { getString(Res.string.lrclib) } -> DataStoreManager.LRCLIB
                                                runBlocking { getString(Res.string.better_lyrics) } -> DataStoreManager.BETTER_LYRICS
                                                else -> DataStoreManager.SIMPMUSIC
                                            },
                                        )
                                    },
                                dismiss = runBlocking { getString(Res.string.cancel) },
                            ),
                        )
                    },
                )

                SettingItem(
                    title = stringResource(Res.string.lyrics_offset),
                    subtitle =
                        stringResource(
                            Res.string.lyrics_offset_value,
                            if (lyricsOffsetMs > 0) "+$lyricsOffsetMs" else lyricsOffsetMs.toString(),
                        ),
                    onClick = {
                        viewModel.setAlertData(
                            SettingAlertState(
                                title = runBlocking { getString(Res.string.lyrics_offset) },
                                // The dialog renders its text field INSIDE the `message != null`
                                // branch, so a state carrying a textField and no message opens an
                                // empty box with no error anywhere.
                                message = runBlocking { getString(Res.string.lyrics_offset_message) },
                                textField =
                                    SettingAlertState.TextFieldData(
                                        label = runBlocking { getString(Res.string.lyrics_offset) },
                                        value = lyricsOffsetMs.toString(),
                                        // Only that it is a whole number — no range. How far a
                                        // listener's own audio path lags is theirs to say.
                                        verifyCodeBlock = {
                                            (it.trim().toIntOrNull() != null) to
                                                runBlocking { getString(Res.string.lyrics_offset_invalid) }
                                        },
                                    ),
                                confirm =
                                    runBlocking { getString(Res.string.change) } to { state ->
                                        state.textField
                                            ?.value
                                            ?.trim()
                                            ?.toIntOrNull()
                                            ?.let { viewModel.setLyricsOffsetMs(it) }
                                    },
                                dismiss = runBlocking { getString(Res.string.cancel) },
                            ),
                        )
                    },
                )

                SettingItem(
                    title = stringResource(Res.string.translation_language),
                    subtitle = translationLanguage ?: "",
                    onClick = {
                        viewModel.setAlertData(
                            SettingAlertState(
                                title = runBlocking { getString(Res.string.translation_language) },
                                textField =
                                    SettingAlertState.TextFieldData(
                                        label = runBlocking { getString(Res.string.translation_language) },
                                        value = translationLanguage ?: "",
                                        verifyCodeBlock = {
                                            (it.length == 2 && it.isTwoLetterCode()) to
                                                runBlocking { getString(Res.string.invalid_language_code) }
                                        },
                                    ),
                                message = runBlocking { getString(Res.string.translation_language_message) },
                                confirm =
                                    runBlocking { getString(Res.string.change) } to { state ->
                                        viewModel.setTranslationLanguage(state.textField?.value ?: "")
                                    },
                                dismiss = runBlocking { getString(Res.string.cancel) },
                            ),
                        )
                    },
                    isEnable = true,
                )
                SettingItem(
                    title = stringResource(Res.string.youtube_subtitle_language),
                    subtitle = youtubeSubtitleLanguage,
                    onClick = {
                        viewModel.setAlertData(
                            SettingAlertState(
                                title = runBlocking { getString(Res.string.youtube_subtitle_language) },
                                textField =
                                    SettingAlertState.TextFieldData(
                                        label = runBlocking { getString(Res.string.youtube_subtitle_language) },
                                        value = youtubeSubtitleLanguage,
                                        verifyCodeBlock = {
                                            (it.length == 2 && it.isTwoLetterCode()) to
                                                runBlocking { getString(Res.string.invalid_language_code) }
                                        },
                                    ),
                                message = runBlocking { getString(Res.string.youtube_subtitle_language_message) },
                                confirm =
                                    runBlocking { getString(Res.string.change) } to { state ->
                                        viewModel.setYoutubeSubtitleLanguage(state.textField?.value ?: "")
                                    },
                                dismiss = runBlocking { getString(Res.string.cancel) },
                            ),
                        )
                    },
                )
                SettingItem(
                    title = stringResource(Res.string.help_build_lyrics_database),
                    subtitle = stringResource(Res.string.help_build_lyrics_database_description),
                    switch = (helpBuildLyricsDatabase to { viewModel.setHelpBuildLyricsDatabase(it) }),
                )
                SettingItem(
                    title = stringResource(Res.string.contributor_name),
                    subtitle = contributor.first.ifEmpty { stringResource(Res.string.anonymous) },
                    isEnable = helpBuildLyricsDatabase,
                    onClick = {
                        viewModel.setAlertData(
                            SettingAlertState(
                                title = runBlocking { getString(Res.string.contributor_name) },
                                textField =
                                    SettingAlertState.TextFieldData(
                                        label = runBlocking { getString(Res.string.contributor_name) },
                                        value = "",
                                    ),
                                message = "",
                                confirm =
                                    runBlocking { getString(Res.string.set) } to { state ->
                                        viewModel.setContributorName(state.textField?.value ?: "")
                                    },
                                dismiss = runBlocking { getString(Res.string.cancel) },
                            ),
                        )
                    },
                )
                SettingItem(
                    title = stringResource(Res.string.contributor_email),
                    subtitle = contributor.second.ifEmpty { stringResource(Res.string.anonymous) },
                    isEnable = helpBuildLyricsDatabase,
                    onClick = {
                        viewModel.setAlertData(
                            SettingAlertState(
                                title = runBlocking { getString(Res.string.contributor_email) },
                                textField =
                                    SettingAlertState.TextFieldData(
                                        label = runBlocking { getString(Res.string.contributor_email) },
                                        value = "",
                                        verifyCodeBlock = {
                                            if (it.isNotEmpty()) {
                                                (it.contains("@")) to runBlocking { getString(Res.string.invalid) }
                                            } else {
                                                true to ""
                                            }
                                        },
                                    ),
                                message = "",
                                confirm =
                                    runBlocking { getString(Res.string.set) } to { state ->
                                        viewModel.setContributorEmail(state.textField?.value ?: "")
                                    },
                                dismiss = runBlocking { getString(Res.string.cancel) },
                            ),
                        )
                    },
                )
            }
        }
        if (isOpen(SettingsCategory.LYRICS)) sectionItem(sectionOrder, "AI") {
            Column {
                Text(
                    text = stringResource(Res.string.ai),
                    style = typo().labelMedium,
                    color = MaterialTheme.colorScheme.onBackground,
                    modifier = Modifier.padding(vertical = 8.dp),
                )
                SettingItem(
                    title = stringResource(Res.string.ai_provider),
                    subtitle =
                        when (aiProvider) {
                            DataStoreManager.AI_PROVIDER_OPENAI -> stringResource(Res.string.openai)
                            DataStoreManager.AI_PROVIDER_GEMINI -> stringResource(Res.string.gemini)
                            DataStoreManager.AI_PROVIDER_CUSTOM_OPENAI -> stringResource(Res.string.openai_api_compatible)
                            else -> stringResource(Res.string.unknown)
                        },
                    onClick = {
                        viewModel.setAlertData(
                            SettingAlertState(
                                title = runBlocking { getString(Res.string.ai_provider) },
                                selectOne =
                                    SettingAlertState.SelectData(
                                        listSelect =
                                            listOf(
                                                (mainLyricsProvider == DataStoreManager.AI_PROVIDER_OPENAI) to
                                                    runBlocking { getString(Res.string.openai) },
                                                (mainLyricsProvider == DataStoreManager.AI_PROVIDER_GEMINI) to
                                                    runBlocking { getString(Res.string.gemini) },
                                                (mainLyricsProvider == DataStoreManager.AI_PROVIDER_CUSTOM_OPENAI) to
                                                    runBlocking { getString(Res.string.openai_api_compatible) },
                                            ),
                                    ),
                                confirm =
                                    runBlocking { getString(Res.string.change) } to { state ->
                                        viewModel.setAIProvider(
                                            when (state.selectOne?.getSelected()) {
                                                runBlocking { getString(Res.string.openai) } -> DataStoreManager.AI_PROVIDER_OPENAI
                                                runBlocking { getString(Res.string.gemini) } -> DataStoreManager.AI_PROVIDER_GEMINI
                                                runBlocking {
                                                    getString(
                                                        Res.string.openai_api_compatible,
                                                    )
                                                },
                                                -> DataStoreManager.AI_PROVIDER_CUSTOM_OPENAI

                                                else -> DataStoreManager.AI_PROVIDER_OPENAI
                                            },
                                        )
                                    },
                                dismiss = runBlocking { getString(Res.string.cancel) },
                            ),
                        )
                    },
                )
                SettingItem(
                    title = stringResource(Res.string.ai_api_key),
                    subtitle = if (isHasApiKey) "XXXXXXXXXX" else "N/A",
                    onClick = {
                        viewModel.setAlertData(
                            SettingAlertState(
                                title = runBlocking { getString(Res.string.ai_api_key) },
                                textField =
                                    SettingAlertState.TextFieldData(
                                        label = runBlocking { getString(Res.string.ai_api_key) },
                                        value = "",
                                        verifyCodeBlock = {
                                            (it.isNotEmpty()) to runBlocking { getString(Res.string.invalid_api_key) }
                                        },
                                    ),
                                message = "",
                                confirm =
                                    runBlocking { getString(Res.string.set) } to { state ->
                                        viewModel.setAIApiKey(state.textField?.value ?: "")
                                    },
                                dismiss = runBlocking { getString(Res.string.cancel) },
                            ),
                        )
                    },
                )
                SettingItem(
                    title = stringResource(Res.string.custom_ai_model_id),
                    subtitle = customModelId.ifEmpty { stringResource(Res.string.default_models) },
                    onClick = {
                        viewModel.setAlertData(
                            SettingAlertState(
                                title = runBlocking { getString(Res.string.custom_ai_model_id) },
                                textField =
                                    SettingAlertState.TextFieldData(
                                        label = runBlocking { getString(Res.string.custom_ai_model_id) },
                                        value = "",
                                        verifyCodeBlock = {
                                            (it.isNotEmpty() && !it.contains(" ")) to runBlocking { getString(Res.string.invalid) }
                                        },
                                    ),
                                message = runBlocking { getString(Res.string.custom_model_id_messages) },
                                confirm =
                                    runBlocking { getString(Res.string.set) } to { state ->
                                        viewModel.setCustomModelId(state.textField?.value ?: "")
                                    },
                                dismiss = runBlocking { getString(Res.string.cancel) },
                            ),
                        )
                    },
                )
                // Custom OpenAI Base URL - only show when Custom OpenAI is selected
                if (aiProvider == DataStoreManager.AI_PROVIDER_CUSTOM_OPENAI) {
                    SettingItem(
                        title = "Custom Base URL",
                        subtitle = customOpenAIBaseUrl.ifEmpty { "https://api.openai.com/v1/" },
                        onClick = {
                            viewModel.setAlertData(
                                SettingAlertState(
                                    title = "Custom Base URL",
                                    textField =
                                        SettingAlertState.TextFieldData(
                                            label = "Base URL",
                                            value = customOpenAIBaseUrl,
                                            verifyCodeBlock = {
                                                (it.isEmpty() || it.startsWith("http")) to "Invalid URL format"
                                            },
                                        ),
                                    message = "Enter OpenAI-compatible API base URL (e.g., https://api.openai.com/v1/)",
                                    confirm =
                                        runBlocking { getString(Res.string.set) } to { state ->
                                            viewModel.setCustomOpenAIBaseUrl(state.textField?.value ?: "")
                                        },
                                    dismiss = runBlocking { getString(Res.string.cancel) },
                                ),
                            )
                        },
                    )
                    SettingItem(
                        title = "Custom Headers",
                        subtitle = if (customOpenAIHeaders.isNotEmpty()) "Configured" else "Not set",
                        onClick = {
                            viewModel.setAlertData(
                                SettingAlertState(
                                    title = "Custom Headers (JSON)",
                                    textField =
                                        SettingAlertState.TextFieldData(
                                            label = "Headers JSON",
                                            value = customOpenAIHeaders,
                                            verifyCodeBlock = { input ->
                                                if (input.isEmpty()) {
                                                    true to null
                                                } else {
                                                    try {
                                                        // Simple validation: check if it looks like JSON
                                                        val trimmed = input.trim()
                                                        (trimmed.startsWith("{") && trimmed.endsWith("}")) to "Invalid JSON format"
                                                    } catch (e: Exception) {
                                                        false to "Invalid JSON format"
                                                    }
                                                }
                                            },
                                        ),
                                    message = "Enter custom headers in JSON format:\n{\"key1\":\"value1\",\"key2\":\"value2\"}",
                                    confirm =
                                        runBlocking { getString(Res.string.set) } to { state ->
                                            viewModel.setCustomOpenAIHeaders(state.textField?.value ?: "")
                                        },
                                    dismiss = runBlocking { getString(Res.string.cancel) },
                                ),
                            )
                        },
                    )
                }
                SettingItem(
                    title = stringResource(Res.string.use_ai_translation),
                    subtitle = stringResource(Res.string.use_ai_translation_description),
                    switch = (useAITranslation to { viewModel.setAITranslation(it) }),
                    isEnable = isHasApiKey,
                )
            }
        }
        // Android only lets a web link skip the chooser for apps the site owner verified, and only
        // Google can verify youtube.com, so shared YouTube Music links open the browser or YouTube
        // Music. The system does let the user allow them for this app by hand; this goes there.
        if (isOpen(SettingsCategory.SERVICES) && supportsLinkHandlingSettings()) sectionItem(sectionOrder, "links") {
            Column {
                Text(
                    text = stringResource(Res.string.open_links_header),
                    style = typo().labelMedium,
                    color = MaterialTheme.colorScheme.onBackground,
                    modifier = Modifier.padding(vertical = 8.dp),
                )
                SettingItem(
                    title = stringResource(Res.string.open_youtube_links),
                    subtitle = stringResource(Res.string.open_youtube_links_description),
                    smallSubtitle = true,
                    onClick = { openLinkHandlingSettings() },
                )
            }
        }
        if (isOpen(SettingsCategory.SERVICES)) sectionItem(sectionOrder, "spotify") {
            Column {
                Text(
                    text = stringResource(Res.string.spotify),
                    style = typo().labelMedium,
                    color = MaterialTheme.colorScheme.onBackground,
                    modifier = Modifier.padding(vertical = 8.dp),
                )
                SettingItem(
                    // The title follows the state: a row that still reads "Log in" while logged in
                    // gives no clue that tapping it signs you out.
                    title =
                        if (spotifyLoggedIn) {
                            stringResource(Res.string.log_out_from_spotify)
                        } else {
                            stringResource(Res.string.log_in_to_spotify)
                        },
                    subtitle =
                        if (spotifyLoggedIn) {
                            stringResource(Res.string.logged_in)
                        } else {
                            stringResource(Res.string.intro_login_to_spotify)
                        },
                    onClick = {
                        if (spotifyLoggedIn) {
                            viewModel.confirmLogOut(
                                confirmLabel = runBlocking { getString(Res.string.log_out_from_spotify) },
                            ) { viewModel.setSpotifyLogIn(false) }
                        } else {
                            navController.navigate(SpotifyLoginDestination)
                        }
                    },
                )
                SettingItem(
                    title = stringResource(Res.string.enable_spotify_lyrics),
                    subtitle = stringResource(Res.string.spotify_lyrícs_info),
                    switch = (spotifyLyrics to { viewModel.setSpotifyLyrics(it) }),
                    isEnable = spotifyLoggedIn,
                )
                SettingItem(
                    title = stringResource(Res.string.enable_canvas),
                    subtitle = stringResource(Res.string.canvas_info),
                    switch = (spotifyCanvas to { viewModel.setSpotifyCanvas(it) }),
                    isEnable = spotifyLoggedIn,
                )
                // Sits with the canvas because it replaces it, but carries no isEnable: the two
                // rows above need a Spotify session and this one needs no account at all, so
                // gating it on spotifyLoggedIn would lock it away from the users it works for.
                SettingItem(
                    title = stringResource(Res.string.enable_animated_artwork),
                    subtitle = stringResource(Res.string.animated_artwork_info),
                    switch = (amAnimatedArtwork to { viewModel.setAMAnimatedArtwork(it) }),
                )
            }
        }
        if (isOpen(SettingsCategory.SERVICES)) sectionItem(sectionOrder, "discord") {
            Column {
                Text(
                    text = stringResource(Res.string.discord_integration),
                    style = typo().labelMedium,
                    color = MaterialTheme.colorScheme.onBackground,
                    modifier = Modifier.padding(vertical = 8.dp),
                )
                SettingItem(
                    title =
                        if (discordLoggedIn) {
                            stringResource(Res.string.log_out_from_discord)
                        } else {
                            stringResource(Res.string.log_in_to_discord)
                        },
                    subtitle =
                        if (discordLoggedIn) {
                            stringResource(Res.string.logged_in)
                        } else {
                            stringResource(Res.string.intro_login_to_discord)
                        },
                    onClick = {
                        if (discordLoggedIn) {
                            viewModel.confirmLogOut(
                                confirmLabel = runBlocking { getString(Res.string.log_out_from_discord) },
                            ) { viewModel.logOutDiscord() }
                        } else {
                            navController.navigate(DiscordLoginDestination)
                        }
                    },
                )
                SettingItem(
                    title = stringResource(Res.string.enable_rich_presence),
                    subtitle = stringResource(Res.string.rich_presence_info),
                    switch = (richPresenceEnabled to { viewModel.setDiscordRichPresenceEnabled(it) }),
                    isEnable = discordLoggedIn,
                )
                SettingItem(
                    title = stringResource(Res.string.rich_presence_priority),
                    subtitle = stringResource(Res.string.rich_presence_priority_info),
                    switch = (richPresencePriority to { viewModel.setRichPresencePriority(it) }),
                    isEnable = discordLoggedIn && richPresenceEnabled,
                )
            }
        }
        // Hidden entirely when the build carries no Last.fm credentials — a FOSS build, or a full
        // build whose local.properties has no key.
        if (viewModel.lastfmAvailable) {
            if (isOpen(SettingsCategory.SERVICES)) sectionItem(sectionOrder, "lastfm") {
                Column {
                    Text(
                        text = stringResource(Res.string.lastfm_integration),
                        style = typo().labelMedium,
                        color = MaterialTheme.colorScheme.onBackground,
                        modifier = Modifier.padding(vertical = 8.dp),
                    )
                    SettingItem(
                        title =
                            if (lastfmLoggedIn) {
                                stringResource(Res.string.log_out_from_lastfm)
                            } else {
                                stringResource(Res.string.log_in_to_lastfm)
                            },
                        subtitle =
                            if (lastfmLoggedIn) {
                                stringResource(Res.string.logged_in_as, lastfmUsername)
                            } else {
                                stringResource(Res.string.intro_login_to_lastfm)
                            },
                        onClick = {
                            if (lastfmLoggedIn) {
                                viewModel.confirmLogOut(
                                    confirmLabel = runBlocking { getString(Res.string.log_out_from_lastfm) },
                                ) { viewModel.logOutLastfm() }
                            } else {
                                navController.navigate(LastfmLoginDestination)
                            }
                        },
                    )
                    SettingItem(
                        title = stringResource(Res.string.enable_scrobbling),
                        subtitle = stringResource(Res.string.scrobbling_info),
                        switch = (lastfmScrobbleEnabled to { viewModel.setLastfmScrobbleEnabled(it) }),
                        isEnable = lastfmLoggedIn,
                    )
                }
            }
        }
        if (isOpen(SettingsCategory.SERVICES)) sectionItem(sectionOrder, "sponsor_block") {
            Column {
                Text(
                    text = stringResource(Res.string.sponsorBlock),
                    style = typo().labelMedium,
                    color = MaterialTheme.colorScheme.onBackground,
                    modifier = Modifier.padding(vertical = 8.dp),
                )
                SettingItem(
                    title = stringResource(Res.string.enable_sponsor_block),
                    subtitle = stringResource(Res.string.skip_sponsor_part_of_video),
                    switch = (enableSponsorBlock to { viewModel.setSponsorBlockEnabled(it) }),
                )
                val listName =
                    SponsorBlockType.toList().map { it.displayString() }
                SettingItem(
                    title = stringResource(Res.string.categories_sponsor_block),
                    subtitle = stringResource(Res.string.what_segments_will_be_skipped),
                    onClick = {
                        viewModel.setAlertData(
                            SettingAlertState(
                                title = runBlocking { getString(Res.string.categories_sponsor_block) },
                                multipleSelect =
                                    SettingAlertState.SelectData(
                                        listSelect =
                                            listName
                                                .mapIndexed { index, item ->
                                                    (
                                                        skipSegments?.contains(
                                                            SponsorBlockType.toList().getOrNull(index)?.value,
                                                        ) == true
                                                    ) to item
                                                }.also {
                                                    Logger.w("SettingScreen", "SettingAlertState: $skipSegments")
                                                    Logger.w("SettingScreen", "SettingAlertState: $it")
                                                },
                                    ),
                                confirm =
                                    runBlocking { getString(Res.string.save) } to { state ->
                                        viewModel.setSponsorBlockCategories(
                                            state.multipleSelect
                                                ?.getListSelected()
                                                ?.map { selected ->
                                                    listName.indexOf(selected)
                                                }?.mapNotNull { s ->
                                                    SponsorBlockType.toList().getOrNull(s).let {
                                                        it?.value
                                                    }
                                                }?.toCollection(ArrayList()) ?: arrayListOf(),
                                        )
                                    },
                                dismiss = runBlocking { getString(Res.string.cancel) },
                            ),
                        )
                    },
                    isEnable = enableSponsorBlock,
                )
                val beforeUrl = stringResource(Res.string.sponsor_block_intro).substringBefore("https://sponsor.ajay.app/")
                val afterUrl = stringResource(Res.string.sponsor_block_intro).substringAfter("https://sponsor.ajay.app/")
                Text(
                    buildAnnotatedString {
                        append(beforeUrl)
                        withLink(
                            LinkAnnotation.Url(
                                "https://sponsor.ajay.app/",
                                TextLinkStyles(style = SpanStyle(color = MaterialTheme.colorScheme.primary)),
                            ),
                        ) {
                            append("https://sponsor.ajay.app/")
                        }
                        append(afterUrl)
                    },
                    style = typo().bodySmall,
                    modifier = Modifier.padding(horizontal = 24.dp, vertical = 16.dp),
                )
            }
        }
        if (getPlatform() == Platform.Android) {
            if (isOpen(SettingsCategory.STORAGE)) sectionItem(sectionOrder, "storage") {
                Column {
                    Text(
                        text = stringResource(Res.string.storage),
                        style = typo().labelMedium,
                        color = MaterialTheme.colorScheme.onBackground,
                        modifier = Modifier.padding(vertical = 8.dp),
                    )
                    SettingItem(
                        title = stringResource(Res.string.player_cache),
                        subtitle = "${playerCache.bytesToMB()} MB",
                        onClick = {
                            viewModel.setBasicAlertData(
                                SettingBasicAlertState(
                                    title = runBlocking { getString(Res.string.clear_player_cache) },
                                    message = null,
                                    confirm =
                                        runBlocking { getString(Res.string.clear) } to {
                                            viewModel.clearPlayerCache()
                                        },
                                    dismiss = runBlocking { getString(Res.string.cancel) },
                                ),
                            )
                        },
                    )
                    SettingItem(
                        title = stringResource(Res.string.downloaded_cache),
                        subtitle = "${downloadedCache.bytesToMB()} MB",
                        onClick = {
                            viewModel.setBasicAlertData(
                                SettingBasicAlertState(
                                    title = runBlocking { getString(Res.string.clear_downloaded_cache) },
                                    message = null,
                                    confirm =
                                        runBlocking { getString(Res.string.clear) } to {
                                            viewModel.clearDownloadedCache()
                                        },
                                    dismiss = runBlocking { getString(Res.string.cancel) },
                                ),
                            )
                        },
                    )
                    SettingItem(
                        title = stringResource(Res.string.thumbnail_cache),
                        subtitle = "${thumbnailCache.bytesToMB()} MB",
                        onClick = {
                            viewModel.setBasicAlertData(
                                SettingBasicAlertState(
                                    title = runBlocking { getString(Res.string.clear_thumbnail_cache) },
                                    message = null,
                                    confirm =
                                        runBlocking { getString(Res.string.clear) } to {
                                            viewModel.clearThumbnailCache(platformContext)
                                        },
                                    dismiss = runBlocking { getString(Res.string.cancel) },
                                ),
                            )
                        },
                    )
                    SettingItem(
                        title = stringResource(Res.string.spotify_canvas_cache),
                        subtitle = "${canvasCache.bytesToMB()} MB",
                        onClick = {
                            viewModel.setBasicAlertData(
                                SettingBasicAlertState(
                                    title = runBlocking { getString(Res.string.clear_canvas_cache) },
                                    message = null,
                                    confirm =
                                        runBlocking { getString(Res.string.clear) } to {
                                            viewModel.clearCanvasCache()
                                        },
                                    dismiss = runBlocking { getString(Res.string.cancel) },
                                ),
                            )
                        },
                    )
                    SettingItem(
                        title = stringResource(Res.string.limit_player_cache),
                        subtitle = LIMIT_CACHE_SIZE.getItemFromData(limitPlayerCache).toString(),
                        onClick = {
                            viewModel.setAlertData(
                                SettingAlertState(
                                    title = runBlocking { getString(Res.string.limit_player_cache) },
                                    selectOne =
                                        SettingAlertState.SelectData(
                                            listSelect =
                                                LIMIT_CACHE_SIZE.items.map { item ->
                                                    (item == LIMIT_CACHE_SIZE.getItemFromData(limitPlayerCache)) to item.toString()
                                                },
                                        ),
                                    confirm =
                                        runBlocking { getString(Res.string.change) } to { state ->
                                            viewModel.setPlayerCacheLimit(
                                                LIMIT_CACHE_SIZE.getDataFromItem(state.selectOne?.getSelected()),
                                            )
                                        },
                                    dismiss = runBlocking { getString(Res.string.cancel) },
                                ),
                            )
                        },
                    )
                    Box(
                        Modifier.padding(
                            horizontal = 24.dp,
                            vertical = 16.dp,
                        ),
                    ) {
                        LazyRow(
                            horizontalArrangement = Arrangement.spacedBy(0.dp),
                            modifier =
                                Modifier
                                    .fillMaxWidth()
                                    .height(8.dp)
                                    .clip(RoundedCornerShape(8.dp))
                                    .onGloballyPositioned { layoutCoordinates ->
                                        with(localDensity) {
                                            width =
                                                layoutCoordinates.size.width
                                                    .toDp()
                                                    .value
                                                    .toInt()
                                        }
                                    },
                        ) {
                            item {
                                Box(
                                    modifier =
                                        Modifier
                                            .width(
                                                (fraction.otherApp * width).dp,
                                            ).background(
                                                md_theme_dark_primary,
                                            ).fillMaxHeight(),
                                )
                            }
                            item {
                                Box(
                                    modifier =
                                        Modifier
                                            .width(
                                                (fraction.downloadCache * width).dp,
                                            ).background(
                                                Color(0xD540FF17),
                                            ).fillMaxHeight(),
                                )
                            }
                            item {
                                Box(
                                    modifier =
                                        Modifier
                                            .width(
                                                (fraction.playerCache * width).dp,
                                            ).background(
                                                Color(0xD5FFFF00),
                                            ).fillMaxHeight(),
                                )
                            }
                            item {
                                Box(
                                    modifier =
                                        Modifier
                                            .width(
                                                (fraction.canvasCache * width).dp,
                                            ).background(
                                                Color.Cyan,
                                            ).fillMaxHeight(),
                                )
                            }
                            item {
                                Box(
                                    modifier =
                                        Modifier
                                            .width(
                                                (fraction.thumbCache * width).dp,
                                            ).background(
                                                Color.Magenta,
                                            ).fillMaxHeight(),
                                )
                            }
                            item {
                                Box(
                                    modifier =
                                        Modifier
                                            .width(
                                                (fraction.appDatabase * width).dp,
                                            ).background(
                                                Color.White,
                                            ),
                                )
                            }
                            item {
                                Box(
                                    modifier =
                                        Modifier
                                            .width(
                                                (fraction.freeSpace * width).dp,
                                            ).background(
                                                Color.DarkGray,
                                            ).fillMaxHeight(),
                                )
                            }
                        }
                    }
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.padding(horizontal = 24.dp, vertical = 4.dp),
                    ) {
                        Box(
                            Modifier
                                .size(12.dp)
                                .clip(CircleShape)
                                .background(
                                    md_theme_dark_primary,
                                ),
                        )
                        Spacer(Modifier.width(8.dp))
                        Text(text = stringResource(Res.string.other_app), style = typo().bodySmall)
                    }
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.padding(horizontal = 24.dp, vertical = 4.dp),
                    ) {
                        Box(
                            Modifier
                                .size(12.dp)
                                .clip(CircleShape)
                                .background(
                                    Color.Green,
                                ),
                        )
                        Spacer(Modifier.width(8.dp))
                        Text(text = stringResource(Res.string.downloaded_cache), style = typo().bodySmall)
                    }
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.padding(horizontal = 24.dp, vertical = 4.dp),
                    ) {
                        Box(
                            Modifier
                                .size(12.dp)
                                .clip(CircleShape)
                                .background(
                                    Color.Yellow,
                                ),
                        )
                        Spacer(Modifier.width(8.dp))
                        Text(text = stringResource(Res.string.player_cache), style = typo().bodySmall)
                    }
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.padding(horizontal = 24.dp, vertical = 4.dp),
                    ) {
                        Box(
                            Modifier
                                .size(12.dp)
                                .clip(CircleShape)
                                .background(
                                    Color.Cyan,
                                ),
                        )
                        Spacer(Modifier.width(8.dp))
                        Text(text = stringResource(Res.string.spotify_canvas_cache), style = typo().bodySmall)
                    }
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.padding(horizontal = 24.dp, vertical = 4.dp),
                    ) {
                        Box(
                            Modifier
                                .size(12.dp)
                                .clip(CircleShape)
                                .background(
                                    Color.Magenta,
                                ),
                        )
                        Spacer(Modifier.width(8.dp))
                        Text(text = stringResource(Res.string.thumbnail_cache), style = typo().bodySmall)
                    }
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.padding(horizontal = 24.dp, vertical = 4.dp),
                    ) {
                        Box(
                            Modifier
                                .size(12.dp)
                                .clip(CircleShape)
                                .background(
                                    Color.White,
                                ),
                        )
                        Spacer(Modifier.width(8.dp))
                        Text(text = stringResource(Res.string.database), style = typo().bodySmall)
                    }
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.padding(horizontal = 24.dp, vertical = 4.dp),
                    ) {
                        Box(
                            Modifier
                                .size(12.dp)
                                .clip(CircleShape)
                                .background(
                                    Color.LightGray,
                                ),
                        )
                        Spacer(Modifier.width(8.dp))
                        Text(text = stringResource(Res.string.free_space), style = typo().bodySmall)
                    }
                }
            }
        }
        if (isOpen(SettingsCategory.STORAGE)) sectionItem(sectionOrder, "backup") {
            Column {
                Text(
                    text = stringResource(Res.string.backup),
                    style = typo().labelMedium,
                    color = MaterialTheme.colorScheme.onBackground,
                    modifier = Modifier.padding(vertical = 8.dp),
                )
                SettingItem(
                    title = stringResource(Res.string.backup_downloaded),
                    subtitle = stringResource(Res.string.backup_downloaded_description),
                    switch = (backupDownloaded to { viewModel.setBackupDownloaded(it) }),
                )
                // Auto Backup (Android only)
                if (getPlatform() == Platform.Android) {
                    SettingItem(
                        title = stringResource(Res.string.auto_backup),
                        subtitle = stringResource(Res.string.auto_backup_description),
                        switch = (autoBackupEnabled to { viewModel.setAutoBackupEnabled(it) }),
                    )
                    AnimatedVisibility(visible = autoBackupEnabled) {
                        Column {
                            SettingItem(
                                title = stringResource(Res.string.backup_frequency),
                                subtitle =
                                    when (autoBackupFrequency) {
                                        DataStoreManager.AUTO_BACKUP_FREQUENCY_DAILY -> stringResource(Res.string.daily)
                                        DataStoreManager.AUTO_BACKUP_FREQUENCY_WEEKLY -> stringResource(Res.string.weekly)
                                        DataStoreManager.AUTO_BACKUP_FREQUENCY_MONTHLY -> stringResource(Res.string.monthly)
                                        else -> stringResource(Res.string.daily)
                                    },
                                onClick = {
                                    viewModel.setAlertData(
                                        SettingAlertState(
                                            title = runBlocking { getString(Res.string.backup_frequency) },
                                            selectOne =
                                                SettingAlertState.SelectData(
                                                    listSelect =
                                                        listOf(
                                                            (autoBackupFrequency == DataStoreManager.AUTO_BACKUP_FREQUENCY_DAILY) to
                                                                runBlocking { getString(Res.string.daily) },
                                                            (autoBackupFrequency == DataStoreManager.AUTO_BACKUP_FREQUENCY_WEEKLY) to
                                                                runBlocking { getString(Res.string.weekly) },
                                                            (autoBackupFrequency == DataStoreManager.AUTO_BACKUP_FREQUENCY_MONTHLY) to
                                                                runBlocking { getString(Res.string.monthly) },
                                                        ),
                                                ),
                                            confirm =
                                                runBlocking { getString(Res.string.change) } to { state ->
                                                    val frequency =
                                                        when (state.selectOne?.getSelected()) {
                                                            runBlocking {
                                                                getString(
                                                                    Res.string.daily,
                                                                )
                                                            },
                                                            -> DataStoreManager.AUTO_BACKUP_FREQUENCY_DAILY
                                                            runBlocking {
                                                                getString(
                                                                    Res.string.weekly,
                                                                )
                                                            },
                                                            -> DataStoreManager.AUTO_BACKUP_FREQUENCY_WEEKLY
                                                            runBlocking {
                                                                getString(
                                                                    Res.string.monthly,
                                                                )
                                                            },
                                                            -> DataStoreManager.AUTO_BACKUP_FREQUENCY_MONTHLY
                                                            else -> DataStoreManager.AUTO_BACKUP_FREQUENCY_DAILY
                                                        }
                                                    viewModel.setAutoBackupFrequency(frequency)
                                                },
                                            dismiss = runBlocking { getString(Res.string.cancel) },
                                        ),
                                    )
                                },
                            )
                            SettingItem(
                                title = stringResource(Res.string.keep_backups),
                                subtitle = stringResource(Res.string.keep_backups_format, "$autoBackupMaxFiles"),
                                onClick = {
                                    viewModel.setAlertData(
                                        SettingAlertState(
                                            title = runBlocking { getString(Res.string.keep_backups) },
                                            selectOne =
                                                SettingAlertState.SelectData(
                                                    listSelect =
                                                        listOf(
                                                            (autoBackupMaxFiles == 3) to "3",
                                                            (autoBackupMaxFiles == 5) to "5",
                                                            (autoBackupMaxFiles == 10) to "10",
                                                            (autoBackupMaxFiles == 15) to "15",
                                                        ),
                                                ),
                                            confirm =
                                                runBlocking { getString(Res.string.change) } to { state ->
                                                    val maxFiles = state.selectOne?.getSelected()?.toIntOrNull() ?: 5
                                                    viewModel.setAutoBackupMaxFiles(maxFiles)
                                                },
                                            dismiss = runBlocking { getString(Res.string.cancel) },
                                        ),
                                    )
                                },
                            )
                            SettingItem(
                                title = stringResource(Res.string.last_backup),
                                subtitle =
                                    if (autoBackupLastTime == 0L) {
                                        stringResource(Res.string.never)
                                    } else {
                                        DateTimeFormatter
                                            .ofPattern("yyyy-MM-dd HH:mm:ss")
                                            .withZone(ZoneId.systemDefault())
                                            .format(Instant.ofEpochMilli(autoBackupLastTime))
                                    },
                            )
                        }
                    }
                }
                SettingItem(
                    title = stringResource(Res.string.backup),
                    subtitle = stringResource(Res.string.save_all_your_playlist_data),
                    onClick = {
                        coroutineScope.launch {
                            backupLauncher.launch()
                        }
                    },
                )
                SettingItem(
                    title = stringResource(Res.string.restore_your_data),
                    subtitle = stringResource(Res.string.restore_your_saved_data),
                    onClick = {
                        coroutineScope.launch {
                            restoreLauncher.launch()
                        }
                    },
                )
                SettingItem(
                    title = stringResource(Res.string.import_data),
                    subtitle = stringResource(Res.string.import_playlists_from_other_apps),
                    onClick = {
                        coroutineScope.launch {
                            importLauncher.launch()
                        }
                    },
                )
                val beforeUrl = stringResource(Res.string.import_data_intro).substringBefore("https://www.simpmusic.org/tools")
                val afterUrl = stringResource(Res.string.import_data_intro).substringAfter("https://www.simpmusic.org/tools")
                Text(
                    buildAnnotatedString {
                        append(beforeUrl)
                        withLink(
                            LinkAnnotation.Url(
                                "https://www.simpmusic.org/tools",
                                TextLinkStyles(style = SpanStyle(color = MaterialTheme.colorScheme.primary)),
                            ),
                        ) {
                            append("https://www.simpmusic.org/tools")
                        }
                        append(afterUrl)
                    },
                    style = typo().bodySmall,
                    modifier = Modifier.padding(horizontal = 24.dp, vertical = 16.dp),
                )
            }
        }
        if (isOpen(SettingsCategory.ABOUT)) sectionItem(sectionOrder, "developer_option") {
            Column {
                SettingsSectionHeader(stringResource(Res.string.developer_option))
                SettingItem(
                    title = stringResource(Res.string.app_log),
                    subtitle = stringResource(Res.string.app_log_description),
                    onClick = {
                        navController.navigate(AppLogDestination)
                    },
                )
            }
        }
        // Credits only, and nothing here is clickable: this build is not the upstream app, so it
        // must not offer upstream's update checker, links or donations.
        if (isOpen(SettingsCategory.ABOUT)) sectionItem(sectionOrder, "about_us") {
            Column {
                Text(
                    text = stringResource(Res.string.settings_credits_header),
                    style = typo().labelMedium,
                    color = MaterialTheme.colorScheme.onBackground,
                    modifier = Modifier.padding(vertical = 8.dp),
                )
                SettingItem(
                    title = stringResource(Res.string.credits_simpmusic_title),
                    subtitle = stringResource(Res.string.credits_simpmusic_subtitle),
                )
                SettingItem(
                    title = stringResource(Res.string.credits_maiker_title),
                    subtitle = stringResource(Res.string.credits_maiker_subtitle),
                )
            }
        }
        sectionItem(sectionOrder, "end") {
            EndOfPage()
        }
    }
    importState?.let { progress ->
        ImportProgressDialog(
            progress = progress,
            onDismiss = importViewModel::dismiss,
        )
    }
    val showLoadingDialog by viewModel.showLoadingDialog.collectAsStateWithLifecycle()
    if (showLoadingDialog.first) {
        LoadingDialog(
            true,
            showLoadingDialog.second,
        )
    }
    val basisAlertData by viewModel.basicAlertData.collectAsStateWithLifecycle()
    if (basisAlertData != null) {
        val alertBasicState = basisAlertData ?: return
        AlertDialog(
            onDismissRequest = { viewModel.setBasicAlertData(null) },
            title = {
                Text(
                    text = alertBasicState.title,
                    style = typo().titleSmall,
                )
            },
            text = {
                if (alertBasicState.message != null) {
                    Text(text = alertBasicState.message)
                }
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        alertBasicState.confirm.second.invoke()
                        viewModel.setBasicAlertData(null)
                    },
                ) {
                    Text(text = alertBasicState.confirm.first)
                }
            },
            dismissButton = {
                TextButton(
                    onClick = {
                        viewModel.setBasicAlertData(null)
                    },
                ) {
                    Text(text = alertBasicState.dismiss)
                }
            },
        )
    }
    if (showPageFillDialog) {
        ColorFillDialog(
            title = stringResource(Res.string.theme_mode_custom),
            initial = ColorFill.decode(pageFillRaw) ?: ColorFill(true, GradientType.VERTICAL, Color(0xFF2B1B4A), Color(0xFF05040A)),
            allowGradient = true,
            onDismiss = { showPageFillDialog = false },
            onSave = { fill ->
                sharedViewModel.setStringPref(PersonalizationKeys.PAGE_FILL, fill.encode())
                sharedViewModel.setThemeMode(DataStoreManager.THEME_MODE_CUSTOM)
                showPageFillDialog = false
            },
        )
    }
    if (showAccentFillDialog) {
        ColorFillDialog(
            title = stringResource(Res.string.theme_color),
            initial = ColorFill.decode(accentFillRaw) ?: ColorFill(true, GradientType.DIAGONAL, Color(0xFFFA2D48), Color(0xFF9B72CF)),
            allowGradient = true,
            onDismiss = { showAccentFillDialog = false },
            onSave = { fill ->
                if (fill.gradient) {
                    sharedViewModel.setStringPref(PersonalizationKeys.ACCENT_FILL, fill.encode())
                    sharedViewModel.setThemeColorSource(DataStoreManager.THEME_COLOR_GRADIENT)
                } else {
                    // A solid pick is simply the existing custom colour.
                    sharedViewModel.setCustomThemeColor("FF" + fill.first.toHex())
                    sharedViewModel.setThemeColorSource(DataStoreManager.THEME_COLOR_CUSTOM)
                }
                showAccentFillDialog = false
            },
        )
    }
    badgeColorTarget?.let { key ->
        val isName = key == PersonalizationKeys.BADGE_NAME_COLOR
        val stored = if (isName) badgeNameColor ?: "FFFFFF" else badgeIconColor ?: "1D9BF0"
        val start = hexToColor(stored) ?: Color.White
        ColorFillDialog(
            title =
                stringResource(
                    if (isName) Res.string.profile_badge_name_color else Res.string.profile_badge_icon_color,
                ),
            // The name can be a gradient; the badge icon stays one colour.
            initial = (if (isName) ColorFill.decode(stored) else null) ?: ColorFill(false, GradientType.VERTICAL, start, start),
            allowGradient = isName,
            onDismiss = { badgeColorTarget = null },
            onSave = { fill ->
                sharedViewModel.setStringPref(key, if (isName) fill.encode() else fill.first.toHex())
                badgeColorTarget = null
            },
        )
    }
    if (showColorPickerDialog) {
        val presetColors =
            listOf(
                "FF8ECAE6",
                "FF4C82EF",
                "FF9B72CF",
                "FFEF6C9B",
                "FFEF5350",
                "FFF4A340",
                "FFFFCA28",
                "FF66BB6A",
                "FF26A69A",
                "FFBDBDBD",
            )
        var pendingHex by rememberSaveable { mutableStateOf(customThemeColorHex.takeLast(6)) }
        val parsedColor = parseThemeColorHex(pendingHex)
        AlertDialog(
            onDismissRequest = { showColorPickerDialog = false },
            title = { Text(text = stringResource(Res.string.custom_color), style = typo().titleSmall) },
            text = {
                Column {
                    presetColors.chunked(5).forEach { rowColors ->
                        Row(modifier = Modifier.padding(vertical = 4.dp)) {
                            rowColors.forEach { hex ->
                                val color = parseThemeColorHex(hex) ?: Color.Gray
                                val isSelected = pendingHex.equals(hex.takeLast(6), ignoreCase = true)
                                Box(
                                    modifier =
                                        Modifier
                                            .padding(4.dp)
                                            .size(36.dp)
                                            .clip(CircleShape)
                                            .background(color)
                                            .border(
                                                width = if (isSelected) 3.dp else 0.dp,
                                                color = if (isSelected) MaterialTheme.colorScheme.onSurface else Color.Transparent,
                                                shape = CircleShape,
                                            ).clickable { pendingHex = hex.takeLast(6) },
                                )
                            }
                        }
                    }
                    Spacer(Modifier.height(12.dp))
                    TextField(
                        value = pendingHex,
                        onValueChange = { pendingHex = it.removePrefix("#").take(8).uppercase() },
                        label = { Text("HEX") },
                        prefix = { Text("#") },
                        singleLine = true,
                        isError = parsedColor == null,
                        modifier = Modifier.fillMaxWidth(),
                    )
                }
            },
            confirmButton = {
                TextButton(
                    enabled = parsedColor != null,
                    onClick = {
                        parsedColor?.let {
                            val argb = "FF${pendingHex.takeLast(6).uppercase()}"
                            sharedViewModel.setCustomThemeColor(argb)
                            sharedViewModel.setThemeColorSource(DataStoreManager.THEME_COLOR_CUSTOM)
                        }
                        showColorPickerDialog = false
                    },
                ) { Text(text = stringResource(Res.string.change)) }
            },
            dismissButton = {
                TextButton(onClick = { showColorPickerDialog = false }) {
                    Text(text = stringResource(Res.string.cancel))
                }
            },
        )
    }
    if (showLoginSyncDialog) {
        LoginSyncDialog(onDismiss = { showLoginSyncDialog = false })
    }
    if (showYouTubeAccountDialog) {
        BasicAlertDialog(
            onDismissRequest = { },
            modifier = Modifier.wrapContentSize(),
        ) {
            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = MaterialTheme.shapes.large,
                color = MaterialTheme.colorScheme.surfaceContainerHigh,
                tonalElevation = AlertDialogDefaults.TonalElevation,
                shadowElevation = 1.dp,
            ) {
                val googleAccounts by viewModel.googleAccounts.collectAsStateWithLifecycle(
                    minActiveState = Lifecycle.State.RESUMED,
                )
                LaunchedEffect(googleAccounts) {
                    Logger.w(
                        "SettingScreen",
                        "LaunchedEffect: ${
                            googleAccounts.data?.map {
                                it.name to it.isUsed
                            }
                        }",
                    )
                }
                LazyColumn(modifier = Modifier.padding(8.dp)) {
                    item {
                        Box(
                            modifier =
                                Modifier
                                    .fillMaxWidth()
                                    .height(48.dp),
                        ) {
                            IconButton(
                                onClick = { showYouTubeAccountDialog = false },
                                colors =
                                    IconButtonDefaults.iconButtonColors().copy(
                                        contentColor = MaterialTheme.colorScheme.onSurface,
                                    ),
                                modifier =
                                    Modifier
                                        .align(Alignment.CenterStart)
                                        .fillMaxHeight(),
                            ) {
                                Icon(SimpIcons.Close, null, tint = MaterialTheme.colorScheme.onSurface)
                            }
                            Text(
                                stringResource(Res.string.youtube_account),
                                style = typo().titleMedium,
                                modifier =
                                    Modifier
                                        .align(Alignment.Center)
                                        .wrapContentHeight(align = Alignment.CenterVertically)
                                        .wrapContentWidth(),
                            )
                        }
                    }
                    if (googleAccounts is LocalResource.Success) {
                        val data = googleAccounts.data
                        if (data.isNullOrEmpty()) {
                            item {
                                Text(
                                    stringResource(Res.string.no_account),
                                    style = typo().bodyMedium,
                                    textAlign = TextAlign.Center,
                                    modifier =
                                        Modifier
                                            .padding(12.dp)
                                            .fillMaxWidth(),
                                )
                            }
                        } else {
                            items(data) {
                                Row(
                                    modifier =
                                        Modifier
                                            .padding(vertical = 8.dp)
                                            .clickable {
                                                viewModel.setUsedAccount(it)
                                            },
                                    verticalAlignment = Alignment.CenterVertically,
                                ) {
                                    Spacer(Modifier.width(24.dp))
                                    AsyncImage(
                                        model =
                                            ImageRequest
                                                .Builder(LocalPlatformContext.current)
                                                .data(it.thumbnailUrl)
                                                .crossfade(550)
                                                .build(),
                                        placeholder = rememberVectorPainter(SimpIcons.PeopleAlt),
                                        error = rememberVectorPainter(SimpIcons.PeopleAlt),
                                        contentDescription = it.name,
                                        modifier =
                                            Modifier
                                                .size(48.dp)
                                                .clip(CircleShape),
                                    )
                                    Spacer(Modifier.width(12.dp))
                                    Column(Modifier.weight(1f)) {
                                        Text(it.name, style = typo().labelMedium, color = MaterialTheme.colorScheme.onBackground)
                                        Text(it.email, style = typo().bodySmall)
                                    }
                                    Spacer(Modifier.width(12.dp))
                                    AnimatedVisibility(it.isUsed) {
                                        Text(
                                            stringResource(Res.string.signed_in),
                                            style = typo().bodySmall,
                                            maxLines = 2,
                                            textAlign = TextAlign.Center,
                                            modifier = Modifier.widthIn(0.dp, 64.dp),
                                        )
                                    }
                                    Spacer(Modifier.width(24.dp))
                                }
                            }
                        }
                    } else {
                        item {
                            CenterLoadingBox(
                                Modifier
                                    .fillMaxWidth()
                                    .height(80.dp),
                            )
                        }
                    }
                    item {
                        Column {
                            ActionButton(
                                icon = SimpIcons.PeopleAlt,
                                text = Res.string.guest,
                            ) {
                                viewModel.setUsedAccount(null)
                                showYouTubeAccountDialog = false
                            }
                            ActionButton(
                                icon = SimpIcons.Close,
                                text = Res.string.log_out,
                            ) {
                                viewModel.setBasicAlertData(
                                    SettingBasicAlertState(
                                        title = runBlocking { getString(Res.string.warning) },
                                        message = runBlocking { getString(Res.string.log_out_warning) },
                                        confirm =
                                            runBlocking { getString(Res.string.log_out) } to {
                                                viewModel.logOutAllYouTube()
                                                showYouTubeAccountDialog = false
                                            },
                                        dismiss = runBlocking { getString(Res.string.cancel) },
                                    ),
                                )
                            }
                            ActionButton(
                                icon = SimpIcons.PlaylistAdd,
                                text = Res.string.add_an_account,
                            ) {
                                showYouTubeAccountDialog = false
                                navController.navigate(LoginDestination)
                            }
                        }
                    }
                }
            }
        }
    }
    val alertData by viewModel.alertData.collectAsStateWithLifecycle()
    if (alertData != null) {
        val alertState = alertData ?: return
        // AlertDialog
        AlertDialog(
            onDismissRequest = { viewModel.setAlertData(null) },
            title = {
                Text(
                    text = alertState.title,
                    style = typo().titleSmall,
                )
            },
            text = {
                // A text field is shown with or without a message (it used to need one, so a
                // text-only dialog like the badge name opened with nothing to type into).
                if (alertState.message != null || alertState.textField != null) {
                    Column {
                        alertState.message?.let { Text(text = it) }
                        if (alertState.textField != null) {
                            val verify =
                                alertState.textField.verifyCodeBlock?.invoke(
                                    alertState.textField.value,
                                ) ?: (true to null)
                            TextField(
                                value = alertState.textField.value,
                                onValueChange = {
                                    viewModel.setAlertData(
                                        alertState.copy(
                                            textField =
                                                alertState.textField.copy(
                                                    value = it,
                                                ),
                                        ),
                                    )
                                },
                                isError = !verify.first,
                                label = { Text(text = alertState.textField.label) },
                                supportingText = {
                                    if (!verify.first) {
                                        Text(
                                            modifier = Modifier.fillMaxWidth(),
                                            text = verify.second ?: "",
                                            color = MaterialTheme.colorScheme.error,
                                        )
                                    }
                                },
                                trailingIcon = {
                                    if (!verify.first) {
                                        SimpIcons.Error
                                    }
                                },
                                modifier =
                                    Modifier
                                        .fillMaxWidth()
                                        .padding(
                                            vertical = 6.dp,
                                        ),
                            )
                        }
                    }
                } else if (alertState.selectOne != null) {
                    LazyColumn(
                        Modifier
                            .padding(vertical = 6.dp)
                            .heightIn(0.dp, 500.dp),
                    ) {
                        items(alertState.selectOne.listSelect) { item ->
                            val onSelect = {
                                viewModel.setAlertData(
                                    alertState.copy(
                                        selectOne =
                                            alertState.selectOne.copy(
                                                listSelect =
                                                    alertState.selectOne.listSelect.toMutableList().map {
                                                        if (it == item) {
                                                            true to it.second
                                                        } else {
                                                            false to it.second
                                                        }
                                                    },
                                            ),
                                    ),
                                )
                            }
                            Row(
                                Modifier
                                    .padding(vertical = 4.dp)
                                    .clickable {
                                        onSelect.invoke()
                                    }.fillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically,
                            ) {
                                RadioButton(
                                    selected = item.first,
                                    onClick = {
                                        onSelect.invoke()
                                    },
                                )
                                Spacer(Modifier.width(8.dp))
                                Text(
                                    text = item.second,
                                    style = typo().bodyMedium,
                                    maxLines = 1,
                                    modifier =
                                        Modifier
                                            .fillMaxWidth()
                                            .wrapContentHeight(align = Alignment.CenterVertically)
                                            .basicMarquee(
                                                iterations = LIST_MARQUEE_ITERATIONS,
                                                animationMode = MarqueeAnimationMode.Immediately,
                                            ).focusable(),
                                )
                            }
                        }
                    }
                } else if (alertState.multipleSelect != null) {
                    LazyColumn(
                        Modifier.padding(vertical = 6.dp),
                    ) {
                        items(alertState.multipleSelect.listSelect) { item ->
                            val onCheck = {
                                viewModel.setAlertData(
                                    alertState.copy(
                                        multipleSelect =
                                            alertState.multipleSelect.copy(
                                                listSelect =
                                                    alertState.multipleSelect.listSelect.toMutableList().map {
                                                        if (it == item) {
                                                            !it.first to it.second
                                                        } else {
                                                            it
                                                        }
                                                    },
                                            ),
                                    ),
                                )
                            }
                            Row(
                                Modifier
                                    .padding(vertical = 4.dp)
                                    .clickable {
                                        onCheck.invoke()
                                    }.fillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically,
                            ) {
                                Checkbox(
                                    checked = item.first,
                                    onCheckedChange = {
                                        onCheck.invoke()
                                    },
                                )
                                Spacer(Modifier.width(8.dp))
                                Text(text = item.second, style = typo().bodyMedium, maxLines = 1)
                            }
                        }
                    }
                }
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        alertState.confirm.second.invoke(alertState)
                        viewModel.setAlertData(null)
                    },
                    enabled =
                        if (alertState.textField?.verifyCodeBlock != null) {
                            alertState.textField.verifyCodeBlock
                                .invoke(
                                    alertState.textField.value,
                                ).first
                        } else {
                            true
                        },
                ) {
                    Text(text = alertState.confirm.first)
                }
            },
            dismissButton = {
                TextButton(
                    onClick = {
                        viewModel.setAlertData(null)
                    },
                ) {
                    Text(text = alertState.dismiss)
                }
            },
        )
    }

    if (showThirdPartyLibraries) {
        val libraries by produceLibraries {
            Res.readBytes("files/aboutlibraries.json").decodeToString()
        }
        val lazyListState = rememberLazyListState()
        val canScrollBackward by remember {
            derivedStateOf {
                lazyListState.canScrollBackward
            }
        }
        val sheetState =
            rememberModalBottomSheetState(
                skipPartiallyExpanded = true,
                confirmValueChange = {
                    !canScrollBackward
                },
            )
        val coroutineScope = rememberCoroutineScope()
        ModalBottomSheet(
            modifier =
                Modifier
                    .fillMaxHeight(),
            onDismissRequest = {
                showThirdPartyLibraries = false
            },
            containerColor = MaterialTheme.colorScheme.surface,
            dragHandle = {},
            scrimColor = Color.Black.copy(alpha = .5f),
            sheetState = sheetState,
            contentWindowInsets = { WindowInsets(0, 0, 0, 0) },
            shape = RectangleShape,
        ) {
            // Capture theme colors here: the ChipColors getters below run outside composition.
            val surfaceContainerHighestColor = MaterialTheme.colorScheme.surfaceContainerHighest
            val onSurfaceColor = MaterialTheme.colorScheme.onSurface
            LibrariesContainer(
                libraries?.copy(
                    libraries =
                        libraries
                            ?.libraries
                            ?.distinctBy {
                                it.name
                            }?.toImmutableList() ?: emptyList<Library>().toImmutableList(),
                ),
                Modifier.fillMaxSize(),
                lazyListState = lazyListState,
                contentPadding = innerPadding,
                colors =
                    LibraryDefaults.libraryColors(
                        licenseChipColors =
                            object : ChipColors {
                                override val containerColor: Color
                                    get() = surfaceContainerHighestColor
                                override val contentColor: Color
                                    get() = onSurfaceColor
                            },
                    ),
                header = {
                    item {
                        TopAppBar(
                            windowInsets = WindowInsets(0, 0, 0, 0),
                            title = {
                                Text(
                                    text =
                                        stringResource(
                                            Res.string.third_party_libraries,
                                        ),
                                    style = typo().titleMedium,
                                )
                            },
                            navigationIcon = {
                                Box(Modifier.padding(horizontal = 5.dp)) {
                                    RippleIconButton(
                                        SimpIcons.ArrowBackIosNew,
                                        Modifier
                                            .size(32.dp),
                                        true,
                                        tint = MaterialTheme.colorScheme.onSurface,
                                    ) {
                                        coroutineScope.launch {
                                            sheetState.hide()
                                            showThirdPartyLibraries = false
                                        }
                                    }
                                }
                            },
                        )
                    }
                },
            )
        }
    }

    // Transparent while the list sits at the top — an always-on frost dimmed the glow behind the
    // bar into a black band, which is exactly where the glow carries its colour. Same crossfade
    // Home, Search and Mix run on their bars.
    // Captured outside the haze scope — HazeEffectScope is not composable (same move as
    // AlbumScreen's mutedPaletteBg capture).
    val settingBarTint = MaterialTheme.colorScheme.background
    // The landing page's large title stands in for the bar's own until it has scrolled up under the
    // bar (64dp of gap plus the title itself); category pages have no large title, so theirs shows.
    val largeTitleGonePx = with(localDensity) { 100.dp.toPx() }
    val largeTitleGone by remember(largeTitleGonePx) {
        derivedStateOf {
            settingListState.firstVisibleItemIndex > 0 || settingListState.firstVisibleItemScrollOffset > largeTitleGonePx
        }
    }
    val barTitleAlpha by animateFloatAsState(
        targetValue = if (category != null || largeTitleGone) 1f else 0f,
        label = "settingsBarTitleAlpha",
    )
    AnimatedContent(
        targetState = isAtTop,
        transitionSpec = {
            fadeIn(tween(300)).togetherWith(fadeOut(tween(300)))
        },
    ) { atTop ->
        TopAppBar(
            title = {
                Text(
                    text =
                        SettingsCategory.entries.firstOrNull { it.name == category }?.let { stringResource(it.title) }
                            ?: stringResource(Res.string.settings),
                    style = typo().titleMedium,
                    // Read in the draw phase, so the fade does not recompose the bar every frame.
                    modifier = Modifier.graphicsLayer { alpha = barTitleAlpha },
                )
            },
            navigationIcon = {
                // Inside a category the arrow returns to the list, like iOS Settings.
                val onBack: () -> Unit = { if (category != null) category = null else navController.navigateUp() }
                Box(Modifier.padding(horizontal = 5.dp)) {
                    if (liquidGlassOn) {
                        // Refracts the page recorded by the box behind the list (see pageBackdrop);
                        // this button is that box's sibling, never inside it.
                        LiquidGlassIconButton(
                            backdrop = pageBackdrop,
                            imageVector = SimpIcons.ArrowBackIosNew,
                            tint = MaterialTheme.colorScheme.onSurface,
                            modifier = Modifier.size(44.dp),
                            onClick = onBack,
                        )
                    } else {
                        RippleIconButton(
                            SimpIcons.ArrowBackIosNew,
                            Modifier
                                .size(32.dp),
                            true,
                            tint = MaterialTheme.colorScheme.onSurface,
                            onClick = onBack,
                        )
                    }
                }
            },
            modifier =
                Modifier
                    .then(
                        if (atTop) {
                            Modifier
                        } else {
                            // The house recipe from AlbumScreen's bars, thinned: ultraThin's built-in
                            // tint stacked on this page's dark ground read as a solid lid. 0.3 keeps
                            // the blur doing the work and the tint only settling legibility.
                            Modifier.hazeBlur(HazeInput.Sources(hazeState), barBlurStyle(settingBarTint, 0.3f))
                        },
                    ),
            colors =
                TopAppBarDefaults.topAppBarColors(
                    containerColor = Color.Transparent,
                ),
        )
    }
}

/**
 * Progress and outcome of a playlist import.
 *
 * Only dismissible once the import has finished — cancelling mid-write would leave the database
 * half-populated with no way to tell the user which half.
 */
@Composable
private fun ImportProgressDialog(
    progress: ImportProgress,
    onDismiss: () -> Unit,
) {
    val finished = progress is ImportProgress.Success || progress is ImportProgress.Error
    AlertDialog(
        onDismissRequest = { if (finished) onDismiss() },
        properties =
            DialogProperties(
                dismissOnBackPress = finished,
                dismissOnClickOutside = finished,
            ),
        title = {
            Text(
                text =
                    stringResource(
                        if (progress is ImportProgress.Error) Res.string.import_failed else Res.string.import_data,
                    ),
                style = typo().titleSmall,
            )
        },
        text = {
            Column {
                when (progress) {
                    is ImportProgress.Preparing -> {
                        Text(
                            text = stringResource(Res.string.import_reading_file),
                            style = typo().bodyMedium,
                        )
                        Spacer(Modifier.height(12.dp))
                        LinearProgressIndicator(modifier = Modifier.fillMaxWidth())
                    }

                    is ImportProgress.Importing -> {
                        Text(
                            text = stringResource(Res.string.import_progress_songs, progress.processed, progress.total),
                            style = typo().bodyMedium,
                        )
                        Spacer(Modifier.height(12.dp))
                        LinearProgressIndicator(
                            progress = {
                                if (progress.total > 0) progress.processed.toFloat() / progress.total else 0f
                            },
                            modifier = Modifier.fillMaxWidth(),
                        )
                    }

                    is ImportProgress.Success -> {
                        Text(
                            text =
                                stringResource(
                                    Res.string.import_result,
                                    progress.result.playlistsCreated,
                                    progress.result.songsImported,
                                ),
                            style = typo().bodyMedium,
                        )
                        if (progress.result.skippedEntries > 0) {
                            Spacer(Modifier.height(8.dp))
                            Text(
                                text = stringResource(Res.string.import_result_skipped, progress.result.skippedEntries),
                                style = typo().bodySmall,
                            )
                        }
                    }

                    is ImportProgress.Error -> {
                        Text(
                            text = progress.message,
                            style = typo().bodyMedium,
                        )
                    }
                }
            }
        },
        confirmButton = {
            if (finished) {
                TextButton(onClick = onDismiss) {
                    Text(text = stringResource(Res.string.ok))
                }
            }
        },
    )
}

/**
 * The pages Settings is split into. The landing page lists them; each page shows only the sections
 * tagged with it in [SettingScreen]. Order here is the order on the landing page.
 */
internal enum class SettingsCategory(
    val title: StringResource,
    val icon: ImageVector,
) {
    APPEARANCE(Res.string.settings_category_appearance, SimpIcons.Tune),
    ACCOUNT(Res.string.settings_category_account, SimpIcons.PeopleAlt),
    PLAYBACK(Res.string.settings_category_playback, SimpIcons.GraphicEq),
    LYRICS(Res.string.settings_category_lyrics, SimpIcons.Lyrics),
    SERVICES(Res.string.settings_category_services, SimpIcons.Sync),
    STORAGE(Res.string.settings_category_storage, SimpIcons.DownloadForOffline),
    ABOUT(Res.string.settings_category_about, SimpIcons.Info),
}
