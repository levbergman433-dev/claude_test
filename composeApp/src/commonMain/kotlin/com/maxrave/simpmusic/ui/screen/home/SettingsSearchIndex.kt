package com.maxrave.simpmusic.ui.screen.home

import com.maxrave.simpmusic.Platform
import com.maxrave.simpmusic.expect.supportsLinkHandlingSettings
import com.maxrave.simpmusic.expect.ui.isLyricsBlurSupported
import com.maxrave.simpmusic.getPlatform
import org.jetbrains.compose.resources.StringResource
import org.simpmusic.lastfm.isLastfmAvailable
import simpmusic.composeapp.generated.resources.Res
import simpmusic.composeapp.generated.resources.adaptive_quality_weak_network
import simpmusic.composeapp.generated.resources.adaptive_quality_weak_network_description
import simpmusic.composeapp.generated.resources.ai
import simpmusic.composeapp.generated.resources.ai_api_key
import simpmusic.composeapp.generated.resources.ai_custom_base_url
import simpmusic.composeapp.generated.resources.ai_custom_headers
import simpmusic.composeapp.generated.resources.ai_provider
import simpmusic.composeapp.generated.resources.animated_artwork_info
import simpmusic.composeapp.generated.resources.aod_auto_dim
import simpmusic.composeapp.generated.resources.aod_burn_in
import simpmusic.composeapp.generated.resources.aod_burn_in_description
import simpmusic.composeapp.generated.resources.aod_clock
import simpmusic.composeapp.generated.resources.aod_clock_description
import simpmusic.composeapp.generated.resources.aod_clock_style
import simpmusic.composeapp.generated.resources.aod_lock_screen
import simpmusic.composeapp.generated.resources.aod_lock_screen_description
import simpmusic.composeapp.generated.resources.aod_theme
import simpmusic.composeapp.generated.resources.app_font
import simpmusic.composeapp.generated.resources.app_log
import simpmusic.composeapp.generated.resources.app_log_description
import simpmusic.composeapp.generated.resources.app_name
import simpmusic.composeapp.generated.resources.apple_layout
import simpmusic.composeapp.generated.resources.apple_layout_description
import simpmusic.composeapp.generated.resources.audio_delay
import simpmusic.composeapp.generated.resources.audio_delay_description
import simpmusic.composeapp.generated.resources.audio_reverb
import simpmusic.composeapp.generated.resources.audio_reverb_description
import simpmusic.composeapp.generated.resources.auto_backup
import simpmusic.composeapp.generated.resources.auto_backup_description
import simpmusic.composeapp.generated.resources.auto_download_liked_songs
import simpmusic.composeapp.generated.resources.auto_download_liked_songs_description
import simpmusic.composeapp.generated.resources.backup
import simpmusic.composeapp.generated.resources.backup_downloaded
import simpmusic.composeapp.generated.resources.backup_downloaded_description
import simpmusic.composeapp.generated.resources.backup_frequency
import simpmusic.composeapp.generated.resources.balance_media_loudness
import simpmusic.composeapp.generated.resources.battery_saver
import simpmusic.composeapp.generated.resources.battery_saver_description
import simpmusic.composeapp.generated.resources.canvas_info
import simpmusic.composeapp.generated.resources.categories_sponsor_block
import simpmusic.composeapp.generated.resources.clear_listening_history
import simpmusic.composeapp.generated.resources.clear_listening_history_description
import simpmusic.composeapp.generated.resources.content_country
import simpmusic.composeapp.generated.resources.contributor_email
import simpmusic.composeapp.generated.resources.contributor_name
import simpmusic.composeapp.generated.resources.credits_maiker_subtitle
import simpmusic.composeapp.generated.resources.credits_maiker_title
import simpmusic.composeapp.generated.resources.credits_simpmusic_subtitle
import simpmusic.composeapp.generated.resources.credits_simpmusic_title
import simpmusic.composeapp.generated.resources.crossfade
import simpmusic.composeapp.generated.resources.crossfade_dj_mode
import simpmusic.composeapp.generated.resources.crossfade_duration
import simpmusic.composeapp.generated.resources.crossfade_skip_album
import simpmusic.composeapp.generated.resources.custom_ai_model_id
import simpmusic.composeapp.generated.resources.custom_color
import simpmusic.composeapp.generated.resources.developer_option
import simpmusic.composeapp.generated.resources.discord_integration
import simpmusic.composeapp.generated.resources.download_quality
import simpmusic.composeapp.generated.resources.downloaded_cache
import simpmusic.composeapp.generated.resources.edit_accent_gradient
import simpmusic.composeapp.generated.resources.edit_accent_gradient_description
import simpmusic.composeapp.generated.resources.edit_page_colour
import simpmusic.composeapp.generated.resources.edit_page_colour_description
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
import simpmusic.composeapp.generated.resources.equalizer_type
import simpmusic.composeapp.generated.resources.fast_song_loading
import simpmusic.composeapp.generated.resources.fast_song_loading_description
import simpmusic.composeapp.generated.resources.glass_style
import simpmusic.composeapp.generated.resources.help_build_lyrics_database
import simpmusic.composeapp.generated.resources.help_build_lyrics_database_description
import simpmusic.composeapp.generated.resources.import_data
import simpmusic.composeapp.generated.resources.import_playlists_from_other_apps
import simpmusic.composeapp.generated.resources.keep_backups
import simpmusic.composeapp.generated.resources.keep_your_youtube_playlist_offline
import simpmusic.composeapp.generated.resources.keep_your_youtube_playlist_offline_description
import simpmusic.composeapp.generated.resources.kill_service_on_exit
import simpmusic.composeapp.generated.resources.kill_service_on_exit_description
import simpmusic.composeapp.generated.resources.language
import simpmusic.composeapp.generated.resources.large_titles
import simpmusic.composeapp.generated.resources.large_titles_description_library
import simpmusic.composeapp.generated.resources.last_backup
import simpmusic.composeapp.generated.resources.lastfm_integration
import simpmusic.composeapp.generated.resources.limit_player_cache
import simpmusic.composeapp.generated.resources.listen_together
import simpmusic.composeapp.generated.resources.listening_history
import simpmusic.composeapp.generated.resources.local_tracking_description
import simpmusic.composeapp.generated.resources.local_tracking_title
import simpmusic.composeapp.generated.resources.login_sync_section
import simpmusic.composeapp.generated.resources.lyrics_offset
import simpmusic.composeapp.generated.resources.lyrics_offset_message
import simpmusic.composeapp.generated.resources.lyrics_romanization
import simpmusic.composeapp.generated.resources.lyrics_style
import simpmusic.composeapp.generated.resources.main_lyrics_provider
import simpmusic.composeapp.generated.resources.manage_your_youtube_accounts
import simpmusic.composeapp.generated.resources.menu_button_size
import simpmusic.composeapp.generated.resources.menu_style
import simpmusic.composeapp.generated.resources.normalize_volume
import simpmusic.composeapp.generated.resources.now_playing_style
import simpmusic.composeapp.generated.resources.open_links_header
import simpmusic.composeapp.generated.resources.open_system_equalizer
import simpmusic.composeapp.generated.resources.open_youtube_links
import simpmusic.composeapp.generated.resources.open_youtube_links_description
import simpmusic.composeapp.generated.resources.page_image
import simpmusic.composeapp.generated.resources.page_image_dim
import simpmusic.composeapp.generated.resources.page_image_set
import simpmusic.composeapp.generated.resources.page_image_text
import simpmusic.composeapp.generated.resources.play_explicit_content
import simpmusic.composeapp.generated.resources.play_explicit_content_description
import simpmusic.composeapp.generated.resources.play_video_for_video_track_instead_of_audio_only
import simpmusic.composeapp.generated.resources.player_cache
import simpmusic.composeapp.generated.resources.preferred_audio_language
import simpmusic.composeapp.generated.resources.preset_apple_music
import simpmusic.composeapp.generated.resources.preset_apple_music_desc
import simpmusic.composeapp.generated.resources.preset_battery
import simpmusic.composeapp.generated.resources.preset_battery_desc
import simpmusic.composeapp.generated.resources.preset_classic
import simpmusic.composeapp.generated.resources.preset_classic_desc
import simpmusic.composeapp.generated.resources.preset_liquid_glass
import simpmusic.composeapp.generated.resources.preset_liquid_glass_desc
import simpmusic.composeapp.generated.resources.preset_material_you
import simpmusic.composeapp.generated.resources.preset_material_you_desc
import simpmusic.composeapp.generated.resources.preset_oled
import simpmusic.composeapp.generated.resources.preset_oled_desc
import simpmusic.composeapp.generated.resources.profile_badge
import simpmusic.composeapp.generated.resources.profile_badge_description
import simpmusic.composeapp.generated.resources.profile_badge_font
import simpmusic.composeapp.generated.resources.profile_badge_icon
import simpmusic.composeapp.generated.resources.profile_badge_icon_color
import simpmusic.composeapp.generated.resources.profile_badge_name
import simpmusic.composeapp.generated.resources.profile_badge_name_color
import simpmusic.composeapp.generated.resources.profile_badge_picture
import simpmusic.composeapp.generated.resources.profile_badge_picture_reset
import simpmusic.composeapp.generated.resources.profile_badge_picture_youtube
import simpmusic.composeapp.generated.resources.profile_badge_show
import simpmusic.composeapp.generated.resources.proxy
import simpmusic.composeapp.generated.resources.proxy_description
import simpmusic.composeapp.generated.resources.proxy_host
import simpmusic.composeapp.generated.resources.proxy_password
import simpmusic.composeapp.generated.resources.proxy_port
import simpmusic.composeapp.generated.resources.proxy_type
import simpmusic.composeapp.generated.resources.proxy_username
import simpmusic.composeapp.generated.resources.quality
import simpmusic.composeapp.generated.resources.radio_audio_only
import simpmusic.composeapp.generated.resources.radio_audio_only_description
import simpmusic.composeapp.generated.resources.restore_your_data
import simpmusic.composeapp.generated.resources.restore_your_saved_data
import simpmusic.composeapp.generated.resources.rich_presence_info
import simpmusic.composeapp.generated.resources.rich_presence_priority
import simpmusic.composeapp.generated.resources.rich_presence_priority_info
import simpmusic.composeapp.generated.resources.save_all_your_playlist_data
import simpmusic.composeapp.generated.resources.save_playback_state
import simpmusic.composeapp.generated.resources.save_shuffle_and_repeat_mode
import simpmusic.composeapp.generated.resources.scrobbling_info
import simpmusic.composeapp.generated.resources.send_back_listening_data_to_google
import simpmusic.composeapp.generated.resources.settings_credits_header
import simpmusic.composeapp.generated.resources.settings_listen_together_room
import simpmusic.composeapp.generated.resources.settings_listen_together_room_description
import simpmusic.composeapp.generated.resources.settings_looks_description
import simpmusic.composeapp.generated.resources.settings_looks_header
import simpmusic.composeapp.generated.resources.settings_lyrics_display_header
import simpmusic.composeapp.generated.resources.settings_open_source_licenses
import simpmusic.composeapp.generated.resources.settings_open_source_licenses_description
import simpmusic.composeapp.generated.resources.settings_section_behaviour
import simpmusic.composeapp.generated.resources.settings_section_contribute
import simpmusic.composeapp.generated.resources.settings_section_crossfade
import simpmusic.composeapp.generated.resources.settings_section_downloads
import simpmusic.composeapp.generated.resources.settings_section_glass_bars
import simpmusic.composeapp.generated.resources.settings_section_lyrics_sources
import simpmusic.composeapp.generated.resources.settings_section_motion
import simpmusic.composeapp.generated.resources.settings_section_navigation
import simpmusic.composeapp.generated.resources.settings_section_night_mode
import simpmusic.composeapp.generated.resources.settings_section_player
import simpmusic.composeapp.generated.resources.settings_section_region
import simpmusic.composeapp.generated.resources.settings_section_sound
import simpmusic.composeapp.generated.resources.settings_section_streaming
import simpmusic.composeapp.generated.resources.settings_section_text
import simpmusic.composeapp.generated.resources.settings_section_theme
import simpmusic.composeapp.generated.resources.settings_section_video_radio
import simpmusic.composeapp.generated.resources.settings_section_youtube
import simpmusic.composeapp.generated.resources.show_mix_tab
import simpmusic.composeapp.generated.resources.show_mix_tab_description
import simpmusic.composeapp.generated.resources.skip_no_music_part
import simpmusic.composeapp.generated.resources.skip_silent
import simpmusic.composeapp.generated.resources.skip_sponsor_part_of_video
import simpmusic.composeapp.generated.resources.smart_downloads
import simpmusic.composeapp.generated.resources.smart_downloads_description
import simpmusic.composeapp.generated.resources.sponsorBlock
import simpmusic.composeapp.generated.resources.spotify
import simpmusic.composeapp.generated.resources.spotify_canvas_cache
import simpmusic.composeapp.generated.resources.spotify_lyrícs_info
import simpmusic.composeapp.generated.resources.storage
import simpmusic.composeapp.generated.resources.such_as_music_video_lyrics_video_podcasts_and_more
import simpmusic.composeapp.generated.resources.sync_follow_to_youtube
import simpmusic.composeapp.generated.resources.sync_follow_to_youtube_description
import simpmusic.composeapp.generated.resources.theme
import simpmusic.composeapp.generated.resources.theme_color
import simpmusic.composeapp.generated.resources.thumbnail_cache
import simpmusic.composeapp.generated.resources.top_bar_style
import simpmusic.composeapp.generated.resources.translation_language
import simpmusic.composeapp.generated.resources.use_ai_translation
import simpmusic.composeapp.generated.resources.use_ai_translation_description
import simpmusic.composeapp.generated.resources.use_your_system_equalizer
import simpmusic.composeapp.generated.resources.version
import simpmusic.composeapp.generated.resources.video_download_quality
import simpmusic.composeapp.generated.resources.video_quality
import simpmusic.composeapp.generated.resources.what_segments_will_be_skipped
import simpmusic.composeapp.generated.resources.youtube_account
import simpmusic.composeapp.generated.resources.youtube_subtitle_language

// Generated from the rows in SettingScreen.kt: every titled setting, and the named sections of each
// category. Search reads this instead of the rows themselves, so a new row only shows up in search
// once it is added here too, under the key of the section it is drawn in.

internal class SettingsSearchEntry(
    val title: StringResource,
    val subtitle: StringResource?,
    val category: SettingsCategory,
    /** The key of the section the row sits in, which is what a result scrolls to. */
    val section: String,
    /** False where this device never draws the row, so search does not offer a result that leads nowhere. */
    val available: () -> Boolean = { true },
)

internal class SettingsSectionInfo(
    val category: SettingsCategory,
    val key: String,
    val title: StringResource,
    /** False where this device never draws the section, so it gets no chip and no search results. */
    val available: () -> Boolean = { true },
)

private val onAndroid: () -> Boolean = { getPlatform() == Platform.Android }

private val APPEARANCE = SettingsCategory.APPEARANCE
private val ACCOUNT = SettingsCategory.ACCOUNT
private val PLAYBACK = SettingsCategory.PLAYBACK
private val LYRICS = SettingsCategory.LYRICS
private val SERVICES = SettingsCategory.SERVICES
private val STORAGE = SettingsCategory.STORAGE
private val ABOUT = SettingsCategory.ABOUT

internal val settingsSearchIndex: List<SettingsSearchEntry> =
    listOf(
        // Appearance
        SettingsSearchEntry(Res.string.settings_looks_header, Res.string.settings_looks_description, APPEARANCE, "presets"),
        SettingsSearchEntry(Res.string.preset_liquid_glass, Res.string.preset_liquid_glass_desc, APPEARANCE, "presets"),
        SettingsSearchEntry(Res.string.preset_apple_music, Res.string.preset_apple_music_desc, APPEARANCE, "presets"),
        SettingsSearchEntry(Res.string.preset_classic, Res.string.preset_classic_desc, APPEARANCE, "presets"),
        SettingsSearchEntry(Res.string.preset_material_you, Res.string.preset_material_you_desc, APPEARANCE, "presets"),
        SettingsSearchEntry(Res.string.preset_oled, Res.string.preset_oled_desc, APPEARANCE, "presets"),
        SettingsSearchEntry(Res.string.preset_battery, Res.string.preset_battery_desc, APPEARANCE, "presets"),
        SettingsSearchEntry(Res.string.theme, null, APPEARANCE, "user_interface"),
        SettingsSearchEntry(Res.string.page_image, Res.string.page_image_set, APPEARANCE, "user_interface"),
        SettingsSearchEntry(Res.string.page_image_dim, null, APPEARANCE, "user_interface"),
        SettingsSearchEntry(Res.string.page_image_text, null, APPEARANCE, "user_interface"),
        SettingsSearchEntry(Res.string.edit_page_colour, Res.string.edit_page_colour_description, APPEARANCE, "user_interface"),
        SettingsSearchEntry(Res.string.theme_color, null, APPEARANCE, "user_interface"),
        SettingsSearchEntry(Res.string.custom_color, null, APPEARANCE, "user_interface"),
        SettingsSearchEntry(Res.string.edit_accent_gradient, Res.string.edit_accent_gradient_description, APPEARANCE, "user_interface"),
        SettingsSearchEntry(Res.string.app_font, null, APPEARANCE, "text"),
        SettingsSearchEntry(Res.string.large_titles, Res.string.large_titles_description_library, APPEARANCE, "text"),
        SettingsSearchEntry(Res.string.enable_liquid_glass_effect, Res.string.enable_liquid_glass_effect_description, APPEARANCE, "layout"),
        SettingsSearchEntry(Res.string.glass_style, null, APPEARANCE, "layout"),
        SettingsSearchEntry(Res.string.top_bar_style, null, APPEARANCE, "layout"),
        SettingsSearchEntry(Res.string.menu_style, null, APPEARANCE, "layout"),
        SettingsSearchEntry(Res.string.apple_layout, Res.string.apple_layout_description, APPEARANCE, "navigation"),
        SettingsSearchEntry(Res.string.show_mix_tab, Res.string.show_mix_tab_description, APPEARANCE, "navigation"),
        SettingsSearchEntry(Res.string.menu_button_size, null, APPEARANCE, "navigation"),
        SettingsSearchEntry(Res.string.now_playing_style, null, APPEARANCE, "player_look"),
        SettingsSearchEntry(Res.string.lyrics_style, null, APPEARANCE, "player_look", ::isLyricsBlurSupported),
        SettingsSearchEntry(Res.string.battery_saver, Res.string.battery_saver_description, APPEARANCE, "motion"),
        SettingsSearchEntry(Res.string.aod_theme, null, APPEARANCE, "night_mode"),
        SettingsSearchEntry(Res.string.aod_clock, Res.string.aod_clock_description, APPEARANCE, "night_mode"),
        SettingsSearchEntry(Res.string.aod_clock_style, null, APPEARANCE, "night_mode"),
        SettingsSearchEntry(Res.string.aod_lock_screen, Res.string.aod_lock_screen_description, APPEARANCE, "night_mode", onAndroid),
        SettingsSearchEntry(Res.string.aod_burn_in, Res.string.aod_burn_in_description, APPEARANCE, "night_mode"),
        SettingsSearchEntry(Res.string.aod_auto_dim, null, APPEARANCE, "night_mode"),
        SettingsSearchEntry(Res.string.profile_badge_show, Res.string.profile_badge_description, APPEARANCE, "profile_badge"),
        SettingsSearchEntry(Res.string.profile_badge_name, null, APPEARANCE, "profile_badge"),
        SettingsSearchEntry(Res.string.profile_badge_picture, null, APPEARANCE, "profile_badge"),
        SettingsSearchEntry(Res.string.profile_badge_picture_reset, Res.string.profile_badge_picture_youtube, APPEARANCE, "profile_badge"),
        SettingsSearchEntry(Res.string.profile_badge_font, null, APPEARANCE, "profile_badge"),
        SettingsSearchEntry(Res.string.profile_badge_name_color, null, APPEARANCE, "profile_badge"),
        SettingsSearchEntry(Res.string.profile_badge_icon, null, APPEARANCE, "profile_badge"),
        SettingsSearchEntry(Res.string.profile_badge_icon_color, null, APPEARANCE, "profile_badge"),
        // Accounts & content
        SettingsSearchEntry(Res.string.login_sync_section, null, ACCOUNT, "login_sync"),
        SettingsSearchEntry(Res.string.youtube_account, Res.string.manage_your_youtube_accounts, ACCOUNT, "content"),
        SettingsSearchEntry(Res.string.sync_follow_to_youtube, Res.string.sync_follow_to_youtube_description, ACCOUNT, "content"),
        SettingsSearchEntry(Res.string.send_back_listening_data_to_google, null, ACCOUNT, "content"),
        SettingsSearchEntry(Res.string.keep_your_youtube_playlist_offline, Res.string.keep_your_youtube_playlist_offline_description, ACCOUNT, "content"),
        SettingsSearchEntry(Res.string.play_explicit_content, Res.string.play_explicit_content_description, ACCOUNT, "content"),
        SettingsSearchEntry(Res.string.language, null, ACCOUNT, "region"),
        SettingsSearchEntry(Res.string.content_country, null, ACCOUNT, "region"),
        SettingsSearchEntry(Res.string.proxy, Res.string.proxy_description, ACCOUNT, "proxy"),
        SettingsSearchEntry(Res.string.proxy_type, null, ACCOUNT, "proxy"),
        SettingsSearchEntry(Res.string.proxy_host, null, ACCOUNT, "proxy"),
        SettingsSearchEntry(Res.string.proxy_port, null, ACCOUNT, "proxy"),
        SettingsSearchEntry(Res.string.proxy_username, null, ACCOUNT, "proxy"),
        SettingsSearchEntry(Res.string.proxy_password, null, ACCOUNT, "proxy"),
        // Playback & audio
        SettingsSearchEntry(Res.string.quality, null, PLAYBACK, "quality"),
        SettingsSearchEntry(Res.string.video_quality, null, PLAYBACK, "quality"),
        SettingsSearchEntry(Res.string.preferred_audio_language, null, PLAYBACK, "quality"),
        SettingsSearchEntry(Res.string.fast_song_loading, Res.string.fast_song_loading_description, PLAYBACK, "quality"),
        SettingsSearchEntry(Res.string.adaptive_quality_weak_network, Res.string.adaptive_quality_weak_network_description, PLAYBACK, "quality"),
        SettingsSearchEntry(Res.string.download_quality, null, PLAYBACK, "downloads"),
        SettingsSearchEntry(Res.string.video_download_quality, null, PLAYBACK, "downloads"),
        SettingsSearchEntry(Res.string.auto_download_liked_songs, Res.string.auto_download_liked_songs_description, PLAYBACK, "downloads"),
        SettingsSearchEntry(Res.string.smart_downloads, Res.string.smart_downloads_description, PLAYBACK, "downloads", onAndroid),
        SettingsSearchEntry(Res.string.play_video_for_video_track_instead_of_audio_only, Res.string.such_as_music_video_lyrics_video_podcasts_and_more, PLAYBACK, "video"),
        SettingsSearchEntry(Res.string.radio_audio_only, Res.string.radio_audio_only_description, PLAYBACK, "video"),
        SettingsSearchEntry(Res.string.normalize_volume, Res.string.balance_media_loudness, PLAYBACK, "audio", onAndroid),
        SettingsSearchEntry(Res.string.skip_silent, Res.string.skip_no_music_part, PLAYBACK, "audio", onAndroid),
        SettingsSearchEntry(Res.string.equalizer_type, null, PLAYBACK, "audio", onAndroid),
        SettingsSearchEntry(Res.string.open_system_equalizer, Res.string.use_your_system_equalizer, PLAYBACK, "audio", onAndroid),
        SettingsSearchEntry(Res.string.equalizer, Res.string.equalizer_description, PLAYBACK, "audio"),
        SettingsSearchEntry(Res.string.audio_delay, Res.string.audio_delay_description, PLAYBACK, "audio"),
        SettingsSearchEntry(Res.string.audio_reverb, Res.string.audio_reverb_description, PLAYBACK, "audio"),
        SettingsSearchEntry(Res.string.crossfade, null, PLAYBACK, "crossfade_settings"),
        SettingsSearchEntry(Res.string.crossfade_duration, null, PLAYBACK, "crossfade_settings"),
        SettingsSearchEntry(Res.string.crossfade_dj_mode, null, PLAYBACK, "crossfade_settings"),
        SettingsSearchEntry(Res.string.crossfade_skip_album, null, PLAYBACK, "crossfade_settings"),
        SettingsSearchEntry(Res.string.save_playback_state, Res.string.save_shuffle_and_repeat_mode, PLAYBACK, "playback"),
        SettingsSearchEntry(Res.string.kill_service_on_exit, Res.string.kill_service_on_exit_description, PLAYBACK, "playback", onAndroid),
        // Lyrics & AI
        SettingsSearchEntry(Res.string.lyrics_romanization, null, LYRICS, "lyrics_display"),
        SettingsSearchEntry(Res.string.lyrics_offset, Res.string.lyrics_offset_message, LYRICS, "lyrics_display"),
        SettingsSearchEntry(Res.string.main_lyrics_provider, null, LYRICS, "lyrics"),
        SettingsSearchEntry(Res.string.translation_language, null, LYRICS, "lyrics"),
        SettingsSearchEntry(Res.string.youtube_subtitle_language, null, LYRICS, "lyrics"),
        SettingsSearchEntry(Res.string.help_build_lyrics_database, Res.string.help_build_lyrics_database_description, LYRICS, "contribute"),
        SettingsSearchEntry(Res.string.contributor_name, null, LYRICS, "contribute"),
        SettingsSearchEntry(Res.string.contributor_email, null, LYRICS, "contribute"),
        SettingsSearchEntry(Res.string.ai_provider, null, LYRICS, "AI"),
        SettingsSearchEntry(Res.string.ai_api_key, null, LYRICS, "AI"),
        SettingsSearchEntry(Res.string.custom_ai_model_id, null, LYRICS, "AI"),
        SettingsSearchEntry(Res.string.ai_custom_base_url, null, LYRICS, "AI"),
        SettingsSearchEntry(Res.string.ai_custom_headers, null, LYRICS, "AI"),
        SettingsSearchEntry(Res.string.use_ai_translation, Res.string.use_ai_translation_description, LYRICS, "AI"),
        // Connected services
        SettingsSearchEntry(Res.string.open_youtube_links, Res.string.open_youtube_links_description, SERVICES, "links"),
        SettingsSearchEntry(Res.string.enable_spotify_lyrics, Res.string.spotify_lyrícs_info, SERVICES, "spotify"),
        SettingsSearchEntry(Res.string.enable_canvas, Res.string.canvas_info, SERVICES, "spotify"),
        SettingsSearchEntry(Res.string.enable_animated_artwork, Res.string.animated_artwork_info, SERVICES, "spotify"),
        SettingsSearchEntry(Res.string.enable_rich_presence, Res.string.rich_presence_info, SERVICES, "discord"),
        SettingsSearchEntry(Res.string.rich_presence_priority, Res.string.rich_presence_priority_info, SERVICES, "discord"),
        SettingsSearchEntry(Res.string.enable_scrobbling, Res.string.scrobbling_info, SERVICES, "lastfm"),
        SettingsSearchEntry(Res.string.enable_sponsor_block, Res.string.skip_sponsor_part_of_video, SERVICES, "sponsor_block"),
        SettingsSearchEntry(Res.string.categories_sponsor_block, Res.string.what_segments_will_be_skipped, SERVICES, "sponsor_block"),
        SettingsSearchEntry(Res.string.settings_listen_together_room, Res.string.settings_listen_together_room_description, SERVICES, "listen_together"),
        // Storage & backup
        SettingsSearchEntry(Res.string.local_tracking_title, Res.string.local_tracking_description, STORAGE, "listening_history"),
        SettingsSearchEntry(Res.string.clear_listening_history, Res.string.clear_listening_history_description, STORAGE, "listening_history"),
        SettingsSearchEntry(Res.string.player_cache, null, STORAGE, "storage"),
        SettingsSearchEntry(Res.string.downloaded_cache, null, STORAGE, "storage"),
        SettingsSearchEntry(Res.string.thumbnail_cache, null, STORAGE, "storage"),
        SettingsSearchEntry(Res.string.spotify_canvas_cache, null, STORAGE, "storage"),
        SettingsSearchEntry(Res.string.limit_player_cache, null, STORAGE, "storage"),
        SettingsSearchEntry(Res.string.backup_downloaded, Res.string.backup_downloaded_description, STORAGE, "backup"),
        SettingsSearchEntry(Res.string.auto_backup, Res.string.auto_backup_description, STORAGE, "backup", onAndroid),
        SettingsSearchEntry(Res.string.backup_frequency, null, STORAGE, "backup", onAndroid),
        SettingsSearchEntry(Res.string.keep_backups, null, STORAGE, "backup", onAndroid),
        SettingsSearchEntry(Res.string.last_backup, null, STORAGE, "backup", onAndroid),
        SettingsSearchEntry(Res.string.backup, Res.string.save_all_your_playlist_data, STORAGE, "backup"),
        SettingsSearchEntry(Res.string.restore_your_data, Res.string.restore_your_saved_data, STORAGE, "backup"),
        SettingsSearchEntry(Res.string.import_data, Res.string.import_playlists_from_other_apps, STORAGE, "backup"),
        // About
        SettingsSearchEntry(Res.string.version, null, ABOUT, "about_app"),
        SettingsSearchEntry(Res.string.credits_simpmusic_title, Res.string.credits_simpmusic_subtitle, ABOUT, "about_us"),
        SettingsSearchEntry(Res.string.credits_maiker_title, Res.string.credits_maiker_subtitle, ABOUT, "about_us"),
        SettingsSearchEntry(Res.string.settings_open_source_licenses, Res.string.settings_open_source_licenses_description, ABOUT, "about_us"),
        SettingsSearchEntry(Res.string.app_log, Res.string.app_log_description, ABOUT, "developer_option"),
    )

// In the order each page draws them, which is the order of its chips.
internal val settingsSections: List<SettingsSectionInfo> =
    listOf(
        SettingsSectionInfo(APPEARANCE, "presets", Res.string.settings_looks_header),
        SettingsSectionInfo(APPEARANCE, "user_interface", Res.string.settings_section_theme),
        SettingsSectionInfo(APPEARANCE, "text", Res.string.settings_section_text),
        SettingsSectionInfo(APPEARANCE, "layout", Res.string.settings_section_glass_bars),
        SettingsSectionInfo(APPEARANCE, "navigation", Res.string.settings_section_navigation),
        SettingsSectionInfo(APPEARANCE, "player_look", Res.string.settings_section_player),
        SettingsSectionInfo(APPEARANCE, "motion", Res.string.settings_section_motion),
        SettingsSectionInfo(APPEARANCE, "night_mode", Res.string.settings_section_night_mode),
        SettingsSectionInfo(APPEARANCE, "profile_badge", Res.string.profile_badge),
        SettingsSectionInfo(ACCOUNT, "login_sync", Res.string.login_sync_section),
        SettingsSectionInfo(ACCOUNT, "content", Res.string.settings_section_youtube),
        SettingsSectionInfo(ACCOUNT, "region", Res.string.settings_section_region),
        SettingsSectionInfo(ACCOUNT, "proxy", Res.string.proxy),
        SettingsSectionInfo(PLAYBACK, "quality", Res.string.settings_section_streaming),
        SettingsSectionInfo(PLAYBACK, "downloads", Res.string.settings_section_downloads),
        SettingsSectionInfo(PLAYBACK, "video", Res.string.settings_section_video_radio),
        SettingsSectionInfo(PLAYBACK, "audio", Res.string.settings_section_sound),
        SettingsSectionInfo(PLAYBACK, "crossfade_settings", Res.string.settings_section_crossfade),
        SettingsSectionInfo(PLAYBACK, "playback", Res.string.settings_section_behaviour),
        SettingsSectionInfo(LYRICS, "lyrics_display", Res.string.settings_lyrics_display_header),
        SettingsSectionInfo(LYRICS, "lyrics", Res.string.settings_section_lyrics_sources),
        SettingsSectionInfo(LYRICS, "contribute", Res.string.settings_section_contribute),
        SettingsSectionInfo(LYRICS, "AI", Res.string.ai),
        SettingsSectionInfo(SERVICES, "links", Res.string.open_links_header, ::supportsLinkHandlingSettings),
        SettingsSectionInfo(SERVICES, "spotify", Res.string.spotify),
        SettingsSectionInfo(SERVICES, "discord", Res.string.discord_integration),
        SettingsSectionInfo(SERVICES, "lastfm", Res.string.lastfm_integration, ::isLastfmAvailable),
        SettingsSectionInfo(SERVICES, "sponsor_block", Res.string.sponsorBlock),
        SettingsSectionInfo(SERVICES, "listen_together", Res.string.listen_together),
        SettingsSectionInfo(STORAGE, "listening_history", Res.string.listening_history),
        SettingsSectionInfo(STORAGE, "storage", Res.string.storage, onAndroid),
        SettingsSectionInfo(STORAGE, "backup", Res.string.backup),
        SettingsSectionInfo(ABOUT, "about_app", Res.string.app_name),
        SettingsSectionInfo(ABOUT, "about_us", Res.string.settings_credits_header),
        SettingsSectionInfo(ABOUT, "developer_option", Res.string.developer_option),
    )
