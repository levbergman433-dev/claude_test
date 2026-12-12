package com.maxrave.simpmusic.ui.theme

import androidx.compose.ui.graphics.Color
import com.maxrave.domain.manager.DataStoreManager
import com.maxrave.simpmusic.ui.component.TOP_BAR_BLUR
import com.maxrave.simpmusic.ui.component.TOP_BAR_DEFAULT
import com.maxrave.simpmusic.ui.component.TOP_BAR_DIM
import org.jetbrains.compose.resources.StringResource
import simpmusic.composeapp.generated.resources.Res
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

/** The page colour Dark resolves to (MaterialKolor's tone 6), for the small previews only. */
private val PreviewDarkPage = Color(0xFF131313)

/** Silver accent of the OLED look: quiet on black, and stored as a custom theme colour. */
private const val OLED_ACCENT_HEX = "FFBDBDBD"

/**
 * Ready-made looks for Settings > Looks. Each one writes a whole set of appearance settings in a
 * single DataStore edit, so the app changes in one step instead of passing through a dozen
 * half-applied states, and every setting it touches stays editable on its own afterwards.
 *
 * A look never writes anything personal: no page fill, page picture or accent gradient, no profile
 * badge, no Mix tab, and none of the night-mode lock-screen or burn-in switches. Those keep whatever
 * the user chose.
 */
enum class UiPreset(
    val title: StringResource,
    val blurb: StringResource,
    /** Page colour of the preview card; null splits the card light/dark, as System does. */
    val previewPage: Color?,
    /** Accent of the preview card; null uses the current primary (wallpaper colours). */
    val previewAccent: Color?,
    /** Whether the preview draws its bar and mini player as glass rather than flat. */
    val previewGlass: Boolean,
) {
    LIQUID_GLASS(Res.string.preset_liquid_glass, Res.string.preset_liquid_glass_desc, PreviewDarkPage, appleMusicRed, true),
    APPLE_MUSIC(Res.string.preset_apple_music, Res.string.preset_apple_music_desc, PreviewDarkPage, appleMusicRed, false),
    CLASSIC(Res.string.preset_classic, Res.string.preset_classic_desc, PreviewDarkPage, seed, false),
    MATERIAL_YOU(Res.string.preset_material_you, Res.string.preset_material_you_desc, null, null, false),
    OLED(Res.string.preset_oled, Res.string.preset_oled_desc, Color.Black, Color(0xFFBDBDBD), false),
    BATTERY_SAVER(Res.string.preset_battery, Res.string.preset_battery_desc, Color.Black, seed, false),
    ;

    /**
     * Exact key to value for every setting this look writes.
     *
     * [blurSupported] is false below Android 12, where the Apple Music player and lyrics draw flat
     * and wrong because their look IS the blur; the looks that use them fall back to Classic there,
     * the same rule that hides the Apple lyrics style from Settings. [wallpaperSupported] is false
     * wherever the system offers no wallpaper colours, and Material You then keeps the default seed.
     */
    fun settings(
        blurSupported: Boolean,
        wallpaperSupported: Boolean,
    ): Map<String, String> {
        val applePlayer = if (blurSupported) DataStoreManager.NOW_PLAYING_STYLE_APPLE_MUSIC else DataStoreManager.NOW_PLAYING_STYLE_SPOTIFY
        val appleLyrics = if (blurSupported) DataStoreManager.LYRICS_STYLE_APPLE_MUSIC else DataStoreManager.LYRICS_STYLE_CLASSIC
        return when (this) {
            LIQUID_GLASS ->
                look(
                    themeMode = DataStoreManager.THEME_MODE_DARK,
                    accent = DataStoreManager.THEME_COLOR_APPLE_MUSIC,
                    font = DataStoreManager.FONT_INTER,
                    player = if (blurSupported) DataStoreManager.NOW_PLAYING_STYLE_APPLE_MUSIC_GLASS else DataStoreManager.NOW_PLAYING_STYLE_SPOTIFY,
                    lyrics = appleLyrics,
                    liquidGlass = true,
                    glassStyle = DataStoreManager.GLASS_STYLE_APPLE,
                    menuStyle = MENU_STYLE_LIQUID,
                    topBar = TOP_BAR_BLUR,
                    appleLayout = true,
                    largeTitles = true,
                    menuButtonSize = MENU_BUTTON_L,
                    batterySaver = false,
                    aodTheme = AOD_THEME_AMBIENT,
                    aodClockStyle = AOD_CLOCK_GLASS,
                )
            APPLE_MUSIC ->
                look(
                    themeMode = DataStoreManager.THEME_MODE_DARK,
                    accent = DataStoreManager.THEME_COLOR_APPLE_MUSIC,
                    font = DataStoreManager.FONT_INTER,
                    player = applePlayer,
                    lyrics = appleLyrics,
                    liquidGlass = false,
                    glassStyle = DataStoreManager.GLASS_STYLE_APPLE,
                    menuStyle = MENU_STYLE_FROSTED,
                    topBar = TOP_BAR_BLUR,
                    appleLayout = true,
                    largeTitles = true,
                    menuButtonSize = MENU_BUTTON_L,
                    batterySaver = false,
                    aodTheme = AOD_THEME_ARTWORK,
                    aodClockStyle = AOD_CLOCK_THIN,
                )
            CLASSIC ->
                look(
                    themeMode = DataStoreManager.THEME_MODE_DARK,
                    accent = DataStoreManager.THEME_COLOR_DEFAULT,
                    font = DataStoreManager.FONT_POPPINS,
                    player = DataStoreManager.NOW_PLAYING_STYLE_SPOTIFY,
                    lyrics = DataStoreManager.LYRICS_STYLE_CLASSIC,
                    liquidGlass = false,
                    glassStyle = DataStoreManager.GLASS_STYLE_CLASSIC,
                    menuStyle = MENU_STYLE_FROSTED,
                    topBar = TOP_BAR_DEFAULT,
                    appleLayout = false,
                    largeTitles = false,
                    menuButtonSize = MENU_BUTTON_M,
                    batterySaver = false,
                    aodTheme = AOD_THEME_CLASSIC,
                    aodClockStyle = AOD_CLOCK_BOLD,
                )
            MATERIAL_YOU ->
                look(
                    themeMode = DataStoreManager.THEME_MODE_SYSTEM,
                    accent = if (wallpaperSupported) DataStoreManager.THEME_COLOR_WALLPAPER else DataStoreManager.THEME_COLOR_DEFAULT,
                    font = DataStoreManager.FONT_INTER,
                    player = DataStoreManager.NOW_PLAYING_STYLE_M3_EXPRESSIVE,
                    lyrics = DataStoreManager.LYRICS_STYLE_CLASSIC,
                    liquidGlass = false,
                    glassStyle = DataStoreManager.GLASS_STYLE_CLASSIC,
                    menuStyle = MENU_STYLE_FROSTED,
                    topBar = TOP_BAR_DIM,
                    appleLayout = false,
                    largeTitles = false,
                    menuButtonSize = MENU_BUTTON_L,
                    batterySaver = false,
                    aodTheme = AOD_THEME_AMBIENT,
                    aodClockStyle = AOD_CLOCK_BOLD,
                )
            OLED ->
                look(
                    themeMode = DataStoreManager.THEME_MODE_BLACK,
                    accent = DataStoreManager.THEME_COLOR_CUSTOM,
                    font = DataStoreManager.FONT_INTER,
                    player = DataStoreManager.NOW_PLAYING_STYLE_SPOTIFY,
                    lyrics = DataStoreManager.LYRICS_STYLE_CLASSIC,
                    liquidGlass = false,
                    glassStyle = DataStoreManager.GLASS_STYLE_CLASSIC,
                    menuStyle = MENU_STYLE_FROSTED,
                    topBar = TOP_BAR_DIM,
                    appleLayout = true,
                    largeTitles = true,
                    menuButtonSize = MENU_BUTTON_L,
                    batterySaver = false,
                    aodTheme = AOD_THEME_MINIMAL,
                    aodClockStyle = AOD_CLOCK_MINIMAL,
                ) + (DataStoreManager.KEY_CUSTOM_THEME_COLOR to OLED_ACCENT_HEX)
            BATTERY_SAVER ->
                look(
                    themeMode = DataStoreManager.THEME_MODE_BLACK,
                    accent = DataStoreManager.THEME_COLOR_DEFAULT,
                    font = DataStoreManager.FONT_INTER,
                    player = DataStoreManager.NOW_PLAYING_STYLE_SPOTIFY,
                    lyrics = DataStoreManager.LYRICS_STYLE_CLASSIC,
                    liquidGlass = false,
                    glassStyle = DataStoreManager.GLASS_STYLE_CLASSIC,
                    menuStyle = MENU_STYLE_FROSTED,
                    topBar = TOP_BAR_DIM,
                    appleLayout = true,
                    largeTitles = true,
                    menuButtonSize = MENU_BUTTON_L,
                    batterySaver = true,
                    aodTheme = AOD_THEME_MINIMAL,
                    aodClockStyle = AOD_CLOCK_MINIMAL,
                ) +
                    mapOf(
                        // The night-mode screen dims itself after 30 s, and nothing plays a video
                        // loop behind the player: both are the screen and decoder kept busy.
                        PersonalizationKeys.AOD_AUTO_DIM to "30",
                        DataStoreManager.KEY_SPOTIFY_CANVAS to DataStoreManager.FALSE,
                        DataStoreManager.KEY_AM_ANIMATED_ARTWORK to DataStoreManager.FALSE,
                    )
        }
    }
}

// Values of the Home ⋮ button size (Appearance > Menu button size); the setting has no constants
// of its own, so these are the literals SettingScreen offers.
private const val MENU_BUTTON_M = "M"
private const val MENU_BUTTON_L = "L"

/** The settings every look writes; the few extras are added per look in [UiPreset.settings]. */
private fun look(
    themeMode: String,
    accent: String,
    font: String,
    player: String,
    lyrics: String,
    liquidGlass: Boolean,
    glassStyle: String,
    menuStyle: String,
    topBar: String,
    appleLayout: Boolean,
    largeTitles: Boolean,
    menuButtonSize: String,
    batterySaver: Boolean,
    aodTheme: String,
    aodClockStyle: String,
): Map<String, String> {
    fun flag(on: Boolean) = if (on) DataStoreManager.TRUE else DataStoreManager.FALSE
    return mapOf(
        DataStoreManager.KEY_THEME_MODE to themeMode,
        DataStoreManager.KEY_THEME_COLOR_SOURCE to accent,
        DataStoreManager.KEY_APP_FONT to font,
        DataStoreManager.KEY_NOW_PLAYING_STYLE to player,
        DataStoreManager.KEY_LYRICS_STYLE to lyrics,
        DataStoreManager.KEY_LIQUID_GLASS to flag(liquidGlass),
        DataStoreManager.KEY_GLASS_STYLE to glassStyle,
        PersonalizationKeys.MENU_STYLE to menuStyle,
        PersonalizationKeys.TOP_BAR_STYLE to topBar,
        DataStoreManager.KEY_APPLE_LAYOUT to flag(appleLayout),
        DataStoreManager.KEY_LARGE_TITLES to flag(largeTitles),
        PersonalizationKeys.MENU_BUTTON_SIZE to menuButtonSize,
        DataStoreManager.KEY_BATTERY_SAVER to flag(batterySaver),
        PersonalizationKeys.AOD_THEME to aodTheme,
        PersonalizationKeys.AOD_CLOCK_STYLE to aodClockStyle,
    )
}

/**
 * What each look setting reads as while it has never been written, matching the fallbacks of the
 * places that read it (DataStoreManagerImpl's flows, SettingScreen, NightModePlayer). Comparing a
 * look against stored values goes through this, so an untouched setting counts as its default.
 */
val UI_LOOK_DEFAULTS: Map<String, String> =
    mapOf(
        DataStoreManager.KEY_THEME_MODE to DataStoreManager.THEME_MODE_DARK,
        DataStoreManager.KEY_THEME_COLOR_SOURCE to DataStoreManager.THEME_COLOR_DEFAULT,
        DataStoreManager.KEY_CUSTOM_THEME_COLOR to DataStoreManager.DEFAULT_THEME_COLOR_HEX,
        DataStoreManager.KEY_APP_FONT to DataStoreManager.FONT_INTER,
        DataStoreManager.KEY_NOW_PLAYING_STYLE to DataStoreManager.NOW_PLAYING_STYLE_SPOTIFY,
        DataStoreManager.KEY_LYRICS_STYLE to DataStoreManager.LYRICS_STYLE_CLASSIC,
        DataStoreManager.KEY_LIQUID_GLASS to DataStoreManager.FALSE,
        DataStoreManager.KEY_GLASS_STYLE to DataStoreManager.GLASS_STYLE_APPLE,
        PersonalizationKeys.MENU_STYLE to MENU_STYLE_LIQUID,
        PersonalizationKeys.TOP_BAR_STYLE to TOP_BAR_DEFAULT,
        DataStoreManager.KEY_APPLE_LAYOUT to DataStoreManager.TRUE,
        DataStoreManager.KEY_LARGE_TITLES to DataStoreManager.TRUE,
        PersonalizationKeys.MENU_BUTTON_SIZE to MENU_BUTTON_L,
        DataStoreManager.KEY_BATTERY_SAVER to DataStoreManager.FALSE,
        PersonalizationKeys.AOD_THEME to AOD_THEME_CLASSIC,
        PersonalizationKeys.AOD_CLOCK_STYLE to AOD_CLOCK_GLASS,
        PersonalizationKeys.AOD_AUTO_DIM to "0",
        DataStoreManager.KEY_SPOTIFY_CANVAS to DataStoreManager.FALSE,
        DataStoreManager.KEY_AM_ANIMATED_ARTWORK to DataStoreManager.FALSE,
    )

/** Every setting any look writes: what Settings reads to tell which look is on, and what Undo restores. */
val UI_LOOK_KEYS: Set<String> = UI_LOOK_DEFAULTS.keys

/**
 * The look whose every setting matches [stored] (an unset key counting as its default), or null
 * when none does: the user has made it their own, which Settings shows as "Custom".
 */
fun activePreset(
    stored: Map<String, String?>,
    blurSupported: Boolean,
    wallpaperSupported: Boolean,
): UiPreset? =
    UiPreset.entries.firstOrNull { preset ->
        preset.settings(blurSupported, wallpaperSupported).all { (key, value) ->
            (stored[key] ?: UI_LOOK_DEFAULTS[key]) == value
        }
    }

/**
 * The look last applied from Settings and every look setting as it was just before, so one tap can
 * put things back. [previous] holds null for a setting that had never been written, which Undo
 * removes again rather than pinning it to today's default.
 */
data class UiPresetUndo(
    val preset: UiPreset,
    val previous: Map<String, String?>,
)
