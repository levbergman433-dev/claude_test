package com.maxrave.simpmusic.ui.screen.home

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.maxrave.domain.manager.DataStoreManager
import com.maxrave.simpmusic.ui.component.appleSecondaryTextColor
import com.maxrave.simpmusic.ui.component.appleSeparatorColor
import com.maxrave.simpmusic.ui.component.settingGroupColor
import com.maxrave.simpmusic.ui.icon.ArrowForwardIos
import com.maxrave.simpmusic.ui.icon.SimpIcons
import com.maxrave.simpmusic.ui.theme.typo
import org.jetbrains.compose.resources.StringResource
import org.jetbrains.compose.resources.stringResource
import simpmusic.composeapp.generated.resources.Res
import simpmusic.composeapp.generated.resources.better_lyrics
import simpmusic.composeapp.generated.resources.lrclib
import simpmusic.composeapp.generated.resources.simpmusic_lyrics
import simpmusic.composeapp.generated.resources.theme_color_custom
import simpmusic.composeapp.generated.resources.theme_mode_black
import simpmusic.composeapp.generated.resources.theme_mode_dark
import simpmusic.composeapp.generated.resources.theme_mode_forest
import simpmusic.composeapp.generated.resources.theme_mode_graphite
import simpmusic.composeapp.generated.resources.theme_mode_image
import simpmusic.composeapp.generated.resources.theme_mode_light
import simpmusic.composeapp.generated.resources.theme_mode_midnight
import simpmusic.composeapp.generated.resources.theme_mode_mocha
import simpmusic.composeapp.generated.resources.theme_mode_plum
import simpmusic.composeapp.generated.resources.theme_mode_sepia
import simpmusic.composeapp.generated.resources.theme_mode_system
import simpmusic.composeapp.generated.resources.unknown
import simpmusic.composeapp.generated.resources.youtube_transcript

private val LandingCardShape = RoundedCornerShape(20.dp)

/**
 * The landing page's categories in three cards, the way iOS Settings separates them: everyday
 * preferences first, then the accounts and services the app talks to, then housekeeping. A category
 * added later and not placed here lands in the last card rather than going missing.
 */
private val LandingGroups: List<List<SettingsCategory>> =
    listOf(
        listOf(SettingsCategory.APPEARANCE, SettingsCategory.PLAYBACK, SettingsCategory.LYRICS),
        listOf(SettingsCategory.ACCOUNT, SettingsCategory.SERVICES),
        listOf(SettingsCategory.STORAGE, SettingsCategory.ABOUT),
    )

/**
 * The colour of a category's icon tile. Each page gets its own hue, as in iOS Settings, so a page
 * is found by colour before its name is read; fixed colours, because the tile is a label rather than
 * part of the theme.
 */
internal fun SettingsCategory.tileColor(): Color =
    when (this) {
        SettingsCategory.APPEARANCE -> Color(0xFF0A84FF)
        SettingsCategory.ACCOUNT -> Color(0xFFFF453A)
        SettingsCategory.PLAYBACK -> Color(0xFFFF375F)
        SettingsCategory.LYRICS -> Color(0xFFBF5AF2)
        SettingsCategory.SERVICES -> Color(0xFF30D158)
        SettingsCategory.STORAGE -> Color(0xFFFF9F0A)
        SettingsCategory.ABOUT -> Color(0xFF8E8E93)
    }

/** The name the Theme row gives a stored theme mode, for the Appearance summary. */
internal fun themeModeTitle(mode: String): StringResource =
    when (mode) {
        DataStoreManager.THEME_MODE_SYSTEM -> Res.string.theme_mode_system
        DataStoreManager.THEME_MODE_BLACK -> Res.string.theme_mode_black
        DataStoreManager.THEME_MODE_LIGHT -> Res.string.theme_mode_light
        DataStoreManager.THEME_MODE_GRAPHITE -> Res.string.theme_mode_graphite
        DataStoreManager.THEME_MODE_MIDNIGHT -> Res.string.theme_mode_midnight
        DataStoreManager.THEME_MODE_FOREST -> Res.string.theme_mode_forest
        DataStoreManager.THEME_MODE_PLUM -> Res.string.theme_mode_plum
        DataStoreManager.THEME_MODE_MOCHA -> Res.string.theme_mode_mocha
        DataStoreManager.THEME_MODE_SEPIA -> Res.string.theme_mode_sepia
        // The Theme row's own label for this one ends in "…" (it opens an editor), too long here.
        DataStoreManager.THEME_MODE_CUSTOM -> Res.string.theme_color_custom
        DataStoreManager.THEME_MODE_IMAGE -> Res.string.theme_mode_image
        else -> Res.string.theme_mode_dark
    }

/** The name the lyrics page gives a stored main lyrics provider. */
internal fun lyricsProviderTitle(provider: String?): StringResource =
    when (provider) {
        DataStoreManager.SIMPMUSIC -> Res.string.simpmusic_lyrics
        DataStoreManager.YOUTUBE -> Res.string.youtube_transcript
        DataStoreManager.LRCLIB -> Res.string.lrclib
        DataStoreManager.BETTER_LYRICS -> Res.string.better_lyrics
        else -> Res.string.unknown
    }

/**
 * Every Settings page as a row on one of three rounded cards: a coloured icon tile, the page's
 * name, one line saying what it is set to now ([summaries]), and a chevron.
 */
@Composable
internal fun SettingsLandingGroups(
    summaries: Map<SettingsCategory, String>,
    onOpen: (SettingsCategory) -> Unit,
) {
    val placed = LandingGroups.flatten()
    val unplaced = SettingsCategory.entries.filter { it !in placed }
    val groups = LandingGroups.dropLast(1) + listOf(LandingGroups.last() + unplaced)
    val cardColor = settingGroupColor().copy(alpha = 0.5f)
    Column(Modifier.fillMaxWidth()) {
        groups.forEach { group ->
            Column(
                modifier =
                    Modifier
                        .fillMaxWidth()
                        .padding(top = 20.dp)
                        .clip(LandingCardShape)
                        .background(cardColor),
            ) {
                group.forEachIndexed { index, category ->
                    SettingsLandingRow(
                        category = category,
                        summary = summaries[category].orEmpty(),
                        showDivider = index != group.lastIndex,
                        onClick = { onOpen(category) },
                    )
                }
            }
        }
    }
}

@Composable
private fun SettingsLandingRow(
    category: SettingsCategory,
    summary: String,
    showDivider: Boolean,
    onClick: () -> Unit,
) {
    Column(Modifier.fillMaxWidth()) {
        Row(
            modifier =
                Modifier
                    .fillMaxWidth()
                    .clickable(onClick = onClick)
                    .padding(horizontal = 14.dp, vertical = 11.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Box(
                modifier =
                    Modifier
                        .size(30.dp)
                        .clip(RoundedCornerShape(8.dp))
                        .background(category.tileColor()),
                contentAlignment = Alignment.Center,
            ) {
                Icon(
                    imageVector = category.icon,
                    contentDescription = null,
                    tint = Color.White,
                    modifier = Modifier.size(18.dp),
                )
            }
            Spacer(Modifier.width(14.dp))
            Column(Modifier.weight(1f)) {
                Text(
                    text = stringResource(category.title),
                    style = typo().bodyLarge.copy(fontSize = 16.sp, color = MaterialTheme.colorScheme.onBackground),
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
                if (summary.isNotBlank()) {
                    Text(
                        text = summary,
                        style = typo().bodyMedium.copy(color = appleSecondaryTextColor()),
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                    )
                }
            }
            Spacer(Modifier.width(8.dp))
            Icon(
                imageVector = SimpIcons.ArrowForwardIos,
                contentDescription = null,
                tint = appleSecondaryTextColor(),
                modifier = Modifier.size(14.dp),
            )
        }
        if (showDivider) {
            // Inset to where the text starts, past the tile, as iOS draws it.
            HorizontalDivider(
                modifier = Modifier.padding(start = 58.dp),
                thickness = 0.5.dp,
                color = appleSeparatorColor(),
            )
        }
    }
}

/** Megabytes as the Storage summary shows them: whole MB, or GB to one decimal from 1024 MB up. */
internal fun formatStorageSize(megabytes: Long): String {
    if (megabytes < 1024) return "$megabytes MB"
    val tenths = (megabytes * 10 + 512) / 1024
    return "${tenths / 10}.${tenths % 10} GB"
}
