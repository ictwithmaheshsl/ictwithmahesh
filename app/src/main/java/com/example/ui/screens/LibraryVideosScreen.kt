package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.OpenInNew
import androidx.compose.material.icons.outlined.BookmarkBorder
import androidx.compose.material.icons.rounded.DarkMode
import androidx.compose.material.icons.rounded.Language
import androidx.compose.material.icons.rounded.LightMode
import androidx.compose.material.icons.rounded.PlayCircle
import androidx.compose.material.icons.rounded.Public
import androidx.compose.material.icons.rounded.SettingsBrightness
import androidx.compose.material.icons.rounded.Translate
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.AppThemeMode
import com.example.data.IctCurriculumCatalog
import com.example.model.IctResource
import com.example.ui.IctAppUiState
import com.example.ui.components.ResourceCard
import com.example.ui.components.SectionHeader
import com.example.ui.components.openExternalUrl
import com.example.ui.theme.AccentYouTube
import com.example.ui.theme.PureWhite

@Composable
fun LibraryVideosScreen(
    uiState: IctAppUiState,
    onOpenResource: (IctResource) -> Unit,
    onToggleBookmark: (String) -> Unit,
    onToggleCompleted: (String) -> Unit,
    onSelectThemeMode: (AppThemeMode) -> Unit,
    onToggleLanguage: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val context = LocalContext.current
    val isSi = uiState.isSinhalaPrimary
    val bookmarks = uiState.bookmarkedResources

    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 14.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        item(key = "library_title") {
            Column {
                Text(
                    text = if (isSi) "වීඩියෝ පාඩම් සහ සුරැකි පිටු" else "Videos, Saved & Settings",
                    style = MaterialTheme.typography.headlineMedium,
                    color = MaterialTheme.colorScheme.onBackground,
                )
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = if (isSi) {
                        "YouTube පාඩම් මාලාව, සුරැකි පාඩම් සහ ඇප් සැකසුම්"
                    } else {
                        "YouTube video lessons, bookmarked pages & app preferences"
                    },
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
        }

        // Featured YouTube Channel Card
        item(key = "youtube_channel_card") {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = MaterialTheme.shapes.extraLarge,
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                border = BorderStroke(1.dp, AccentYouTube.copy(alpha = 0.35f)),
            ) {
                Column(modifier = Modifier.padding(18.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Box(
                            modifier = Modifier
                                .size(54.dp)
                                .clip(RoundedCornerShape(16.dp))
                                .background(AccentYouTube.copy(alpha = 0.14f)),
                            contentAlignment = Alignment.Center,
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.PlayCircle,
                                contentDescription = null,
                                tint = AccentYouTube,
                                modifier = Modifier.size(34.dp),
                            )
                        }
                        Spacer(modifier = Modifier.width(12.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Surface(
                                color = AccentYouTube.copy(alpha = 0.14f),
                                shape = RoundedCornerShape(6.dp),
                            ) {
                                Text(
                                    text = "YOUTUBE CHANNEL",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = AccentYouTube,
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp),
                                )
                            }
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = "ICT With Mahesh",
                                style = MaterialTheme.typography.titleLarge,
                                color = MaterialTheme.colorScheme.onSurface,
                            )
                            Text(
                                text = "@MaheshKodituwakku",
                                style = MaterialTheme.typography.labelMedium,
                                color = AccentYouTube,
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(10.dp))

                    Text(
                        text = if (isSi) {
                            "O/L සහ A/L ICT පාඩම්, SQL, Python, PHP, HTML/CSS ප්‍රායෝගික අභ්‍යාස සහ ආදර්ශ ප්‍රශ්න පත්‍ර සාකච්ඡා නොමිලේ නරඹන්න."
                        } else {
                            "Watch free O/L & A/L ICT lessons, Python/SQL/PHP coding walkthroughs, and model paper discussions by Mahesh Kodituwakku."
                        },
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )

                    Spacer(modifier = Modifier.height(14.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                    ) {
                        Button(
                            onClick = { openExternalUrl(context, IctCurriculumCatalog.YOUTUBE_URL) },
                            colors = ButtonDefaults.buttonColors(
                                containerColor = AccentYouTube,
                                contentColor = PureWhite,
                            ),
                            modifier = Modifier
                                .weight(1f)
                                .testTag("open_youtube_external_btn"),
                        ) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Rounded.OpenInNew,
                                contentDescription = null,
                                modifier = Modifier.size(18.dp),
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(text = if (isSi) "YouTube විවෘත කරන්න" else "Open YouTube")
                        }

                        OutlinedButton(
                            onClick = { onOpenResource(IctCurriculumCatalog.youtubeChannelResource) },
                            modifier = Modifier
                                .weight(1f)
                                .testTag("open_youtube_inapp_btn"),
                        ) {
                            Text(text = if (isSi) "ඇප් එක තුළ" else "Watch In-App")
                        }
                    }
                }
            }
        }

        // Bookmarked Lessons Section
        item(key = "bookmarks_header") {
            SectionHeader(
                title = if (isSi) {
                    "සුරැකි පාඩම් (${bookmarks.size})"
                } else {
                    "Bookmarked Resources (${bookmarks.size})"
                },
            )
        }

        if (bookmarks.isEmpty()) {
            item(key = "bookmarks_empty") {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = MaterialTheme.shapes.large,
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(22.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.BookmarkBorder,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(38.dp),
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = if (isSi) "තවමත් සුරැකි පාඩම් නොමැත" else "No bookmarked lessons yet",
                            style = MaterialTheme.typography.titleMedium,
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = if (isSi) {
                                "ඉක්මනින් ප්‍රවේශ වීමට ඕනෑම පාඩමක ඇති Bookmark අයිකනය ඔබන්න."
                            } else {
                                "Tap the bookmark icon on any lesson or MCQ paper to save it here."
                            },
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                    }
                }
            }
        } else {
            items(bookmarks, key = { "saved_${it.id}" }) { resource ->
                ResourceCard(
                    resource = resource,
                    isSinhalaPrimary = isSi,
                    isBookmarked = true,
                    isCompleted = resource.id in uiState.preferences.completedIds,
                    onClick = { onOpenResource(resource) },
                    onToggleBookmark = { onToggleBookmark(resource.id) },
                    onToggleCompleted = { onToggleCompleted(resource.id) },
                )
            }
        }

        // App Preferences Card
        item(key = "preferences_card") {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = MaterialTheme.shapes.large,
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                ) {
                    Text(
                        text = if (isSi) "ඇප් සැකසුම්" else "App Preferences",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                    )

                    // Language Toggle
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Translate,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.primary,
                            )
                            Text(
                                text = if (isSi) "භාෂාව (Language)" else "Display Language",
                                style = MaterialTheme.typography.bodyMedium,
                            )
                        }
                        OutlinedButton(
                            onClick = onToggleLanguage,
                            modifier = Modifier.testTag("settings_language_btn"),
                        ) {
                            Text(text = if (isSi) "සිංහල + English" else "English Only")
                        }
                    }

                    // Theme Mode Selector
                    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        Text(
                            text = if (isSi) "තේමාව (Theme)" else "Appearance",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            ThemeModeChip(
                                selected = uiState.preferences.themeMode == AppThemeMode.SYSTEM,
                                label = if (isSi) "පද්ධතිය" else "System",
                                icon = Icons.Rounded.SettingsBrightness,
                                onClick = { onSelectThemeMode(AppThemeMode.SYSTEM) },
                                tag = "theme_system_chip",
                            )
                            ThemeModeChip(
                                selected = uiState.preferences.themeMode == AppThemeMode.LIGHT,
                                label = if (isSi) "ආලෝක" else "Light",
                                icon = Icons.Rounded.LightMode,
                                onClick = { onSelectThemeMode(AppThemeMode.LIGHT) },
                                tag = "theme_light_chip",
                            )
                            ThemeModeChip(
                                selected = uiState.preferences.themeMode == AppThemeMode.DARK,
                                label = if (isSi) "අඳුරු" else "Dark",
                                icon = Icons.Rounded.DarkMode,
                                onClick = { onSelectThemeMode(AppThemeMode.DARK) },
                                tag = "theme_dark_chip",
                            )
                        }
                    }
                }
            }
        }

        // About ICT With Mahesh Card
        item(key = "about_card") {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = MaterialTheme.shapes.large,
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Public,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary,
                        )
                        Text(
                            text = if (isSi) "ICT With Mahesh පිළිබඳව" else "About ICT With Mahesh",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                        )
                    }
                    Text(
                        text = if (isSi) {
                            "වසර 28කට වැඩි ඉගැන්වීම් පළපුරුද්දක් ඇති මහේෂ් කොඩිතුවක්කු (B.Tech UNIVOTEC) මහතා විසින් ශ්‍රී ලංකාවේ O/L සහ A/L ICT සිසුන් සඳහා නොමිලේ සකස් කරන ලද ictwithmahesh.online අධ්‍යාපනික වේදිකාව."
                        } else {
                            "Free educational ICT resource platform (ictwithmahesh.online) built by Mahesh Kodituwakku (B.Tech UNIVOTEC, 28+ years teaching experience) for Sri Lankan G.C.E. O/L & A/L students."
                        },
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                    OutlinedButton(
                        onClick = { openExternalUrl(context, IctCurriculumCatalog.BASE_URL) },
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("open_website_home_btn"),
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Language,
                            contentDescription = null,
                            modifier = Modifier.size(18.dp),
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(text = "https://ictwithmahesh.online")
                    }
                }
            }
        }
    }
}

@Composable
private fun ThemeModeChip(
    selected: Boolean,
    label: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    onClick: () -> Unit,
    tag: String,
) {
    FilterChip(
        selected = selected,
        onClick = onClick,
        label = { Text(label) },
        leadingIcon = {
            Icon(
                imageVector = icon,
                contentDescription = null,
                modifier = Modifier.size(16.dp),
            )
        },
        modifier = Modifier.testTag(tag),
    )
}
