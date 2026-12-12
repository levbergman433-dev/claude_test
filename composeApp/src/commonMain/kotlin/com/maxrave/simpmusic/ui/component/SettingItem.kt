package com.maxrave.simpmusic.ui.component

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.LocalMinimumInteractiveComponentSize
import androidx.compose.material3.SwitchDefaults
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import com.maxrave.simpmusic.ui.theme.LocalAccentBrush
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.drawscope.clipRect
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.intl.Locale
import androidx.compose.ui.text.toUpperCase
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.maxrave.simpmusic.Platform
import com.maxrave.simpmusic.extension.greyScale
import com.maxrave.simpmusic.getPlatform
import com.maxrave.simpmusic.ui.theme.LocalIsDarkTheme
import com.maxrave.simpmusic.ui.theme.typo

/**
 * One row of a Settings card: a title, a line saying what it is set to or what it does, and an
 * optional switch.
 *
 * [smallSubtitle] is accepted and ignored. A quarter of the rows asked for 11sp descriptions and the
 * rest got 13sp, with no rule behind which was which, so every subtitle is now the same size; the
 * parameter stays so the call sites do not all have to change at once.
 */
@Composable
fun SettingItem(
    title: String = "Title",
    subtitle: String = "Subtitle",
    @Suppress("UNUSED_PARAMETER") smallSubtitle: Boolean = false,
    isEnable: Boolean = true,
    onClick: (() -> Unit)? = null,
    switch: Pair<Boolean, ((Boolean) -> Unit)>? = null,
    otherView: @Composable (() -> Unit)? = null,
) {
    // isEnable only greys the row out; it deliberately writes nothing.
    //
    // There used to be an onDisable callback fired from a LaunchedEffect(isEnable) here, to clear a
    // login-gated child flag when its gate went false (#2157, #2064). It was wrong twice over. The
    // gate is a StateFlow filled asynchronously from DataStore, so the FIRST composition always sees
    // its "not loaded yet" value and read it as "signed out" — sync_follow_to_youtube was erased on
    // every visit to Settings. And it only ever ran if the user opened Settings and scrolled to the
    // row at all, so it could not do the job it existed for. Clearing a child flag now belongs to the
    // logout that invalidates it (SettingsViewModel: setSpotifyLogIn, logOutDiscord, logOutLastfm,
    // setUsedAccount, logOutAllYouTube, setAIApiKey), which is a real event and cannot misfire.
    val dividerColor = MaterialTheme.colorScheme.outlineVariant
    // The disabled colour the sheets use (SurfaceDarkColors.disabled). TextStyle.greyScale() alone
    // left a disabled title as bright as an enabled one, because the title passes its own colour,
    // and an enabled subtitle is already grey.
    val disabledContentColor = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.38f)
    Box(
        Modifier
            // Rows separate themselves: a hairline along the top, from where the text starts to the
            // card's far edge (mirrored right-to-left). SettingGroup leaves the first row's undrawn,
            // so a row hidden by a condition never leaves a stray line at the top of the card.
            .drawBehind {
                val y = SettingDividerThickness.toPx() / 2
                val inset = SettingRowPaddingHorizontal.toPx()
                val rtl = layoutDirection == LayoutDirection.Rtl
                drawLine(
                    color = dividerColor,
                    start = Offset(if (rtl) 0f else inset, y),
                    end = Offset(if (rtl) size.width - inset else size.width, y),
                    strokeWidth = SettingDividerThickness.toPx(),
                )
            }.then(
                if (onClick != null && isEnable) {
                    Modifier.clickable { onClick.invoke() }
                } else {
                    Modifier
                },
            ).then(
                if (!isEnable) {
                    Modifier.greyScale()
                } else {
                    Modifier
                },
            ),
    ) {
        Row(
            modifier =
                Modifier
                    .fillMaxWidth()
                    .padding(
                        vertical = 12.dp,
                        horizontal = SettingRowPaddingHorizontal,
                    ),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Column(
                modifier = Modifier.weight(1f),
                horizontalAlignment = Alignment.Start,
            ) {
                Text(
                    text = title,
                    // Medium, not the type scale's bold: bold titles on every row made the list read
                    // as a column of headings, and the group headers above them as just more rows.
                    style = typo().labelMedium.copy(fontWeight = FontWeight.Medium),
                    color = if (isEnable) MaterialTheme.colorScheme.onSurface else disabledContentColor,
                )
                // Some rows have no value to show yet (an empty proxy password, say); a blank line
                // under the title would only make that row taller than its neighbours.
                if (subtitle.isNotEmpty()) {
                    Spacer(Modifier.height(2.dp))
                    Text(
                        text = subtitle,
                        style = typo().bodyMedium,
                        color = if (isEnable) MaterialTheme.colorScheme.onSurfaceVariant else disabledContentColor,
                        // No maxLines: with a cap and no overflow set, Compose defaults to Clip and
                        // cut the second line through the middle of the glyphs, with no ellipsis to
                        // show anything was missing. A settings list scrolls vertically anyway, and
                        // these descriptions are translated — German and Vietnamese run longer than
                        // the English they were sized against, so any fixed cap just moves the
                        // problem to another language.
                    )
                }

                otherView?.let {
                    Spacer(Modifier.height(16.dp))
                    it.invoke()
                }
            }
            if (switch != null) {
                Spacer(Modifier.width(10.dp))
                val accentBrush = LocalAccentBrush.current
                if (accentBrush != null && switch.first && isEnable) {
                    // Gradient accent: the "on" track is painted with the gradient. The switch is
                    // drawn at its bare 52x32 size so the painted pill matches the track exactly.
                    CompositionLocalProvider(LocalMinimumInteractiveComponentSize provides 0.dp) {
                        Switch(
                            modifier =
                                Modifier
                                    .clip(CircleShape)
                                    .background(accentBrush),
                            checked = true,
                            onCheckedChange = {
                                switch.second.invoke(it)
                            },
                            colors =
                                SwitchDefaults.colors(
                                    checkedTrackColor = Color.Transparent,
                                    checkedBorderColor = Color.Transparent,
                                    checkedThumbColor = Color.White,
                                    checkedIconColor = Color.Black,
                                ),
                        )
                    }
                } else {
                    Switch(
                        modifier = Modifier.wrapContentWidth(),
                        checked = switch.first,
                        onCheckedChange = {
                            switch.second.invoke(it)
                        },
                        enabled = isEnable,
                    )
                }
            }
        }
    }
}

/**
 * One group of the Settings screen, laid out the way Apple Music groups its settings: a small
 * header above ([title], left out when null), the rows on one rounded card, and an optional note
 * under the card ([footer]).
 */
@Composable
fun SettingGroup(
    title: String?,
    modifier: Modifier = Modifier,
    footer: (@Composable () -> Unit)? = null,
    content: @Composable ColumnScope.() -> Unit,
) {
    val cardColor = settingGroupColor()
    Column(modifier.fillMaxWidth().padding(top = 24.dp)) {
        if (title != null) {
            Text(
                text = title.toUpperCase(Locale.current),
                style = settingGroupHeaderStyle(),
                modifier = Modifier.padding(start = SettingRowPaddingHorizontal, end = SettingRowPaddingHorizontal, bottom = 6.dp),
            )
        }
        Column(
            modifier =
                Modifier
                    .fillMaxWidth()
                    .clip(SettingGroupShape)
                    .background(cardColor.copy(alpha = 0.5f))
                    .drawWithContent {
                        // The first row's hairline would sit on the card's own edge, so that strip is
                        // left undrawn. Clipped rather than painted over: the card is translucent.
                        clipRect(top = SettingDividerThickness.toPx()) { this@drawWithContent.drawContent() }
                    },
            content = content,
        )
        if (footer != null) {
            Box(Modifier.padding(start = SettingRowPaddingHorizontal, end = SettingRowPaddingHorizontal, top = 8.dp)) {
                footer()
            }
        }
    }
}

/**
 * The small uppercase label over a Settings group. Quieter than a row on purpose: it used to be the
 * rows' own 16sp, so a header read as one more row and the page as one long list.
 */
@Composable
internal fun settingGroupHeaderStyle(): TextStyle =
    typo().bodyMedium.copy(
        letterSpacing = 0.4.sp,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
    )

// One step off the page the card sits on. Android's page is the theme background (black, or
// #FAFAFA); Desktop's is a panel, and its light panel is already surfaceContainer — the card's
// own colour — so there the card lifts to white instead. Internal so the Settings landing cards and
// the Looks cards sit on exactly the same surface as the groups.
@Composable
internal fun settingGroupColor(): Color =
    if (getPlatform() == Platform.Desktop && !LocalIsDarkTheme.current) {
        MaterialTheme.colorScheme.surfaceContainerLowest
    } else {
        MaterialTheme.colorScheme.surfaceContainer
    }

private val SettingGroupShape = RoundedCornerShape(20.dp)
private val SettingRowPaddingHorizontal = 16.dp
private val SettingDividerThickness = 0.5.dp
