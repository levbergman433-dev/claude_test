package com.maxrave.simpmusic.expect

import androidx.compose.runtime.Composable

enum class Orientation {
    PORTRAIT, LANDSCAPE, UNSPECIFIED
}

/** The orientation of the window the app draws in, read during composition so a change recomposes. */
@Composable
expect fun currentOrientation(): Orientation
