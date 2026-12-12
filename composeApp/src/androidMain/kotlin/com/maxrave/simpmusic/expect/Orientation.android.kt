package com.maxrave.simpmusic.expect

import android.content.res.Configuration
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalConfiguration

/**
 * Taken from the size of the window the app is drawn in, through the activity's configuration. It
 * used to read the configuration of Koin's application context, which describes the process rather
 * than this window: in split screen or a freeform window the two disagree, and the shell has to
 * follow the window. The configured size is the window's own and does not shrink when the keyboard
 * opens, so typing on an upright tablet cannot turn it "landscape".
 */
@Composable
actual fun currentOrientation(): Orientation {
    val configuration = LocalConfiguration.current
    val width = configuration.screenWidthDp
    val height = configuration.screenHeightDp
    if (width != Configuration.SCREEN_WIDTH_DP_UNDEFINED && height != Configuration.SCREEN_HEIGHT_DP_UNDEFINED) {
        return if (width > height) Orientation.LANDSCAPE else Orientation.PORTRAIT
    }
    return when (configuration.orientation) {
        Configuration.ORIENTATION_PORTRAIT -> Orientation.PORTRAIT
        Configuration.ORIENTATION_LANDSCAPE -> Orientation.LANDSCAPE
        else -> Orientation.UNSPECIFIED
    }
}
