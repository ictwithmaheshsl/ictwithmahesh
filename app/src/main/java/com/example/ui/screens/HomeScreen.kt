package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.PlayCircle
import androidx.compose.material.icons.rounded.Quiz
import androidx.compose.material.icons.rounded.School
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.Translate
import androidx.compose.material.icons.rounded.WorkspacePremium
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.IctCurriculumCatalog
import com.example.model.CurriculumSection
import com.example.model.IctResource
import com.example.ui.IctAppUiState
import com.example.ui.components.ResourceCard
import com.example.ui.components.SectionHeader
import com.example.ui.components.StudyProgressCard
import com.example.ui.components.openExternalUrl
import com.example.ui.components.resourceIcon
import com.example.ui.theme.AccentCertGold
import com.example.ui.theme.AccentGrade10
import com.example.ui.theme.AccentGrade12
import com.example.ui.theme.AccentYouTube
import com.example.ui.theme.CertOverlayEnd
import com.example.ui.theme.CertOverlayMid
import com.example.ui.theme.CertOverlayStart
import com.example.ui.theme.HeroOverlayEnd
import com.example.ui.theme.HeroOverlayMid
import com.example.ui.theme.HeroOverlayStart
import com.example.ui.theme.PureWhite
import com.example.ui.theme.SoftWhite

@Composable
fun HomeScreen(
    uiState: IctAppUiState,
    onSearchQueryChange: (String) -> Unit,
    onGradeClick: (CurriculumSection) -> Unit,
    onOpenResource: (IctResource) -> Unit,
    onToggleBookmark: (String) -> Unit,
    onToggleCompleted: (String) -> Unit,
    onOpenExamsTab: () -> Unit,
    onToggleLanguage: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val context = LocalContext.current
    val isSi = uiState.isSinhalaPrimary

    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 14.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        // 1. Visual Hero Banner
        item(key = "hero_banner") {
            HeroBannerCard(
                isSinhalaPrimary = isSi,
                onToggleLanguage = onToggleLanguage,
            )
        }

        // 2. Instant Search Input
        item(key = "search_bar") {
            OutlinedTextField(
                value = uiState.searchQuery,
                onValueChange = onSearchQueryChange,
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("home_search_input"),
                placeholder = {
                    Text(
                        text = if (isSi) {
                            "පාඩම් සොයන්න (SQL, Python, OSI, MCQ, 10...)"
                        } else {
                            "Search lessons (SQL, Python, OSI, MCQ, Grade 10...)"
                        },
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                    )
                },
                leadingIcon = {
                    Icon(
                        imageVector = Icons.Rounded.Search,
                        contentDescription = stringResource(R.string.cd_search),
                        tint = MaterialTheme.colorScheme.primary,
                    )
                },
                trailingIcon = {
                    if (uiState.searchQuery.isNotEmpty()) {
                        IconButton(
                            onClick = { onSearchQueryChange("") },
                            modifier = Modifier.testTag("clear_search_btn"),
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Close,
                                contentDescription = stringResource(R.string.cd_clear_search),
                            )
                        }
                    }
                },
                singleLine = true,
                shape = MaterialTheme.shapes.large,
                colors = OutlinedTextFieldDefaults.colors(
                    focusedContainerColor = MaterialTheme.colorScheme.surface,
                    unfocusedContainerColor = MaterialTheme.colorScheme.surface,
                    focusedBorderColor = MaterialTheme.colorScheme.primary,
                    unfocusedBorderColor = MaterialTheme.colorScheme.outlineVariant,
                ),
            )
        }

        // 3. Search Results Mode OR Curated Home Feed
        if (uiState.searchQuery.isNotBlank()) {
            val results = uiState.searchResults
            item(key = "search_header") {
                SectionHeader(
                    title = if (isSi) {
                        "සෙවුම් ප්‍රතිඵල (${results.size})"
                    } else {
                        "Search Results (${results.size})"
                    },
                )
            }
            if (results.isEmpty()) {
                item(key = "search_empty") {
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = MaterialTheme.shapes.medium,
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(24.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Search,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier.size(36.dp),
                            )
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(
                                text = if (isSi) "ගැලපෙන පාඩමක් හමු නොවීය" else "No matching lessons found",
                                style = MaterialTheme.typography.titleMedium,
                            )
                            Text(
                                text = if (isSi) {
                                    "වෙනත් වචනයකින් (උදා: Python, SQL, OSI, MCQ) උත්සාහ කරන්න."
                                } else {
                                    "Try another keyword like Python, SQL, OSI, Excel, or MCQ."
                                },
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                            )
                        }
                    }
                }
            } else {
                items(results, key = { it.id }) { item ->
                    ResourceCard(
                        resource = item,
                        isSinhalaPrimary = isSi,
                        isBookmarked = item.id in uiState.preferences.bookmarkedIds,
                        isCompleted = item.id in uiState.preferences.completedIds,
                        onClick = { onOpenResource(item) },
                        onToggleBookmark = { onToggleBookmark(item.id) },
                        onToggleCompleted = { onToggleCompleted(item.id) },
                    )
                }
            }
        } else {
            // Study Progress Card
            item(key = "progress_card") {
                StudyProgressCard(
                    completedCount = uiState.completedCount,
                    totalCount = uiState.trackableTotalCount,
                    isSinhalaPrimary = isSi,
                )
            }

            // Continue Learning / Recently Visited Rail
            item(key = "recent_section") {
                AnimatedVisibility(visible = uiState.recentResources.isNotEmpty()) {
                    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        SectionHeader(
                            title = if (isSi) "මෑතකදී නැරඹූ පාඩම්" else "Continue Learning",
                        )
                        LazyRow(
                            horizontalArrangement = Arrangement.spacedBy(12.dp),
                        ) {
                            items(uiState.recentResources, key = { "recent_${it.id}" }) { res ->
                                RecentCompactCard(
                                    resource = res,
                                    isSinhalaPrimary = isSi,
                                    onClick = { onOpenResource(res) },
                                )
                            }
                        }
                    }
                }
            }

            // Grades 10-13 Matrix
            item(key = "grades_header") {
                SectionHeader(
                    title = if (isSi) "ශ්‍රේණිය තෝරන්න (10–13)" else "Browse by Grade (10–13)",
                    actionLabel = if (isSi) "සියල්ල" else "All",
                    onActionClick = { onGradeClick(CurriculumSection.GRADE_10) },
                )
            }

            item(key = "grades_grid") {
                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                    ) {
                        GradeTileCard(
                            section = CurriculumSection.GRADE_10,
                            topicsPreview = "Short Notes • DB • Excel • Game • MCQ",
                            count = IctCurriculumCatalog.countForSection(CurriculumSection.GRADE_10),
                            isSinhalaPrimary = isSi,
                            onClick = { onGradeClick(CurriculumSection.GRADE_10) },
                            modifier = Modifier.weight(1f),
                        )
                        GradeTileCard(
                            section = CurriculumSection.GRADE_11,
                            topicsPreview = if (isSi) "O/L 11 ශ්‍රේණිය කෙටි සටහන්" else "O/L Grade 11 Short Notes",
                            count = IctCurriculumCatalog.countForSection(CurriculumSection.GRADE_11),
                            isSinhalaPrimary = isSi,
                            onClick = { onGradeClick(CurriculumSection.GRADE_11) },
                            modifier = Modifier.weight(1f),
                        )
                    }
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                    ) {
                        GradeTileCard(
                            section = CurriculumSection.GRADE_12,
                            topicsPreview = "Part 1 & 2 • OSI • IP • Encryption • DFD",
                            count = IctCurriculumCatalog.countForSection(CurriculumSection.GRADE_12),
                            isSinhalaPrimary = isSi,
                            onClick = { onGradeClick(CurriculumSection.GRADE_12) },
                            modifier = Modifier.weight(1f),
                        )
                        GradeTileCard(
                            section = CurriculumSection.GRADE_13,
                            topicsPreview = "SQL • HTML/CSS • Python • PHP • ER • AI • IoT",
                            count = IctCurriculumCatalog.countForSection(CurriculumSection.GRADE_13),
                            isSinhalaPrimary = isSi,
                            onClick = { onGradeClick(CurriculumSection.GRADE_13) },
                            modifier = Modifier.weight(1f),
                        )
                    }
                }
            }

            // O/L & A/L MCQ Quick Practice
            item(key = "mcq_header") {
                SectionHeader(
                    title = if (isSi) "බහුවරණ ප්‍රශ්න පුහුණුව (MCQ)" else "MCQ Practice Banks",
                    actionLabel = if (isSi) "විභාග" else "Exams",
                    onActionClick = onOpenExamsTab,
                )
            }

            item(key = "mcq_row") {
                val olMcq = IctCurriculumCatalog.findById("mcq_ol")!!
                val alMcq = IctCurriculumCatalog.findById("mcq_al")!!
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                ) {
                    McqQuickCard(
                        title = if (isSi) "O/L MCQ (2026)" else "O/L MCQ Practice",
                        subtitle = if (isSi) "සාමාන්‍ය පෙළ ප්‍රශ්න" else "2026.html • O/L",
                        accent = AccentGrade10,
                        testTagName = "quick_ol_mcq_card",
                        onClick = { onOpenResource(olMcq) },
                        modifier = Modifier.weight(1f),
                    )
                    McqQuickCard(
                        title = if (isSi) "A/L MCQ බැංකුව" else "A/L MCQ Bank",
                        subtitle = if (isSi) "උසස් පෙළ ප්‍රශ්න" else "mcq.html • A/L",
                        accent = AccentGrade12,
                        testTagName = "quick_al_mcq_card",
                        onClick = { onOpenResource(alMcq) },
                        modifier = Modifier.weight(1f),
                    )
                }
            }

            // Python Certificate Featured Banner
            item(key = "python_cert_banner") {
                PythonCertificatePromoCard(
                    isSinhalaPrimary = isSi,
                    onClick = { onOpenResource(IctCurriculumCatalog.pythonCertificateResource) },
                )
            }

            // YouTube Video Channel Card
            item(key = "youtube_home_card") {
                YouTubeQuickBanner(
                    isSinhalaPrimary = isSi,
                    onOpenYouTubeApp = { openExternalUrl(context, IctCurriculumCatalog.YOUTUBE_URL) },
                    onOpenInApp = { onOpenResource(IctCurriculumCatalog.youtubeChannelResource) },
                )
            }
        }
    }
}

@Composable
private fun HeroBannerCard(
    isSinhalaPrimary: Boolean,
    onToggleLanguage: () -> Unit,
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(206.dp)
            .clip(MaterialTheme.shapes.extraLarge),
    ) {
        Image(
            painter = painterResource(id = R.drawable.img_hero_ict_1796567998358),
            contentDescription = stringResource(R.string.cd_hero_banner),
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize(),
        )
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.horizontalGradient(
                        colors = listOf(HeroOverlayStart, HeroOverlayMid, HeroOverlayEnd),
                    ),
                ),
        )
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(18.dp),
            verticalArrangement = Arrangement.SpaceBetween,
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Surface(
                    color = PureWhite.copy(alpha = 0.16f),
                    shape = RoundedCornerShape(999.dp),
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(5.dp),
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.School,
                            contentDescription = null,
                            tint = PureWhite,
                            modifier = Modifier.size(14.dp),
                        )
                        Text(
                            text = "ictwithmahesh.online",
                            style = MaterialTheme.typography.labelMedium,
                            color = PureWhite,
                        )
                    }
                }

                Surface(
                    modifier = Modifier
                        .testTag("language_toggle_chip")
                        .clip(RoundedCornerShape(999.dp))
                        .clickable(onClick = onToggleLanguage)
                        .minimumInteractiveComponentSize(),
                    color = PureWhite.copy(alpha = 0.2f),
                    shape = RoundedCornerShape(999.dp),
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 7.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(5.dp),
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Translate,
                            contentDescription = stringResource(R.string.cd_language_toggle),
                            tint = PureWhite,
                            modifier = Modifier.size(15.dp),
                        )
                        Text(
                            text = if (isSinhalaPrimary) "සිං/EN" else "EN",
                            style = MaterialTheme.typography.labelMedium,
                            color = PureWhite,
                        )
                    }
                }
            }

            Column {
                Text(
                    text = "ICT With Mahesh",
                    style = MaterialTheme.typography.displaySmall,
                    color = PureWhite,
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = if (isSinhalaPrimary) {
                        stringResource(R.string.app_tagline_si)
                    } else {
                        stringResource(R.string.app_tagline_en)
                    },
                    style = MaterialTheme.typography.bodyMedium,
                    color = SoftWhite,
                )
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = if (isSinhalaPrimary) {
                        "මහේෂ් කොඩිතුවක්කු • Grades 10–13 • MCQ • Python Cert"
                    } else {
                        "Mahesh Kodituwakku • Grades 10–13 • MCQ • Python Cert"
                    },
                    style = MaterialTheme.typography.labelSmall,
                    color = SoftWhite.copy(alpha = 0.85f),
                )
            }
        }
    }
}

@Composable
private fun GradeTileCard(
    section: CurriculumSection,
    topicsPreview: String,
    count: Int,
    isSinhalaPrimary: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val accent = section.accentColor
    Card(
        modifier = modifier
            .testTag("grade_tile_${section.name.lowercase()}")
            .clip(MaterialTheme.shapes.large)
            .clickable(onClick = onClick),
        shape = MaterialTheme.shapes.large,
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, accent.copy(alpha = 0.3f)),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    Brush.verticalGradient(
                        colors = listOf(accent.copy(alpha = 0.11f), Color.Transparent),
                    ),
                )
                .padding(14.dp),
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Surface(
                    color = accent,
                    shape = RoundedCornerShape(8.dp),
                ) {
                    Text(
                        text = section.shortBadge,
                        style = MaterialTheme.typography.labelSmall,
                        color = PureWhite,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp),
                    )
                }
                Text(
                    text = if (isSinhalaPrimary) "$count පාඩම්" else "$count items",
                    style = MaterialTheme.typography.labelMedium,
                    color = accent,
                    fontWeight = FontWeight.Bold,
                )
            }

            Spacer(modifier = Modifier.height(10.dp))

            Text(
                text = if (isSinhalaPrimary) section.titleSi else section.titleEn,
                style = MaterialTheme.typography.titleLarge,
                color = MaterialTheme.colorScheme.onSurface,
            )
            if (isSinhalaPrimary) {
                Text(
                    text = section.titleEn,
                    style = MaterialTheme.typography.labelMedium,
                    color = accent,
                )
            }
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = topicsPreview,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis,
            )
        }
    }
}

@Composable
private fun RecentCompactCard(
    resource: IctResource,
    isSinhalaPrimary: Boolean,
    onClick: () -> Unit,
) {
    val accent = resource.section.accentColor
    Card(
        modifier = Modifier
            .width(196.dp)
            .clip(MaterialTheme.shapes.medium)
            .clickable(onClick = onClick),
        shape = MaterialTheme.shapes.medium,
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
    ) {
        Column(modifier = Modifier.padding(12.dp)) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                Box(
                    modifier = Modifier
                        .size(34.dp)
                        .clip(RoundedCornerShape(10.dp))
                        .background(accent.copy(alpha = 0.14f)),
                    contentAlignment = Alignment.Center,
                ) {
                    Icon(
                        imageVector = resourceIcon(resource),
                        contentDescription = null,
                        tint = accent,
                        modifier = Modifier.size(18.dp),
                    )
                }
                Text(
                    text = resource.section.shortBadge,
                    style = MaterialTheme.typography.labelSmall,
                    color = accent,
                )
            }
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = if (isSinhalaPrimary) resource.titleSi else resource.titleEn,
                style = MaterialTheme.typography.titleSmall,
                color = MaterialTheme.colorScheme.onSurface,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis,
            )
            Spacer(modifier = Modifier.height(2.dp))
            Text(
                text = resource.pageSlug,
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
        }
    }
}

@Composable
private fun McqQuickCard(
    title: String,
    subtitle: String,
    accent: Color,
    testTagName: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Card(
        modifier = modifier
            .testTag(testTagName)
            .clip(MaterialTheme.shapes.medium)
            .clickable(onClick = onClick),
        shape = MaterialTheme.shapes.medium,
        colors = CardDefaults.cardColors(containerColor = accent.copy(alpha = 0.12f)),
        border = BorderStroke(1.dp, accent.copy(alpha = 0.35f)),
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(accent),
                contentAlignment = Alignment.Center,
            ) {
                Icon(
                    imageVector = Icons.Rounded.Quiz,
                    contentDescription = null,
                    tint = PureWhite,
                    modifier = Modifier.size(22.dp),
                )
            }
            Spacer(modifier = Modifier.width(10.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleSmall,
                    color = MaterialTheme.colorScheme.onSurface,
                    fontWeight = FontWeight.Bold,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
                Text(
                    text = subtitle,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
            }
        }
    }
}

@Composable
fun PythonCertificatePromoCard(
    isSinhalaPrimary: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(166.dp)
            .testTag("python_certificate_card")
            .clip(MaterialTheme.shapes.extraLarge)
            .clickable(onClick = onClick),
    ) {
        Image(
            painter = painterResource(id = R.drawable.img_cert_python_1796567998683),
            contentDescription = stringResource(R.string.cd_cert_banner),
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize(),
        )
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.horizontalGradient(
                        colors = listOf(CertOverlayStart, CertOverlayMid, CertOverlayEnd),
                    ),
                ),
        )
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(18.dp),
            verticalArrangement = Arrangement.SpaceBetween,
        ) {
            Surface(
                color = AccentCertGold,
                shape = RoundedCornerShape(999.dp),
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(4.dp),
                ) {
                    Icon(
                        imageVector = Icons.Rounded.WorkspacePremium,
                        contentDescription = null,
                        tint = Color.Black,
                        modifier = Modifier.size(14.dp),
                    )
                    Text(
                        text = "ONLINE CERTIFICATE",
                        style = MaterialTheme.typography.labelSmall,
                        color = Color.Black,
                        fontWeight = FontWeight.Bold,
                    )
                }
            }

            Column {
                Text(
                    text = if (isSinhalaPrimary) "Python සහතිකපත් විභාගය" else "Python Certificate Exam",
                    style = MaterialTheme.typography.headlineSmall,
                    color = PureWhite,
                )
                Spacer(modifier = Modifier.height(3.dp))
                Text(
                    text = if (isSinhalaPrimary) {
                        "ictwithmahesh.online/test හරහා විභාගයට මුහුණ දෙන්න"
                    } else {
                        "Earn your Python certificate via ictwithmahesh.online/test"
                    },
                    style = MaterialTheme.typography.bodySmall,
                    color = SoftWhite,
                )
            }
        }
    }
}

@Composable
private fun YouTubeQuickBanner(
    isSinhalaPrimary: Boolean,
    onOpenYouTubeApp: () -> Unit,
    onOpenInApp: () -> Unit,
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .testTag("youtube_quick_card")
            .clip(MaterialTheme.shapes.large)
            .clickable(onClick = onOpenYouTubeApp),
        shape = MaterialTheme.shapes.large,
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, AccentYouTube.copy(alpha = 0.35f)),
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Box(
                modifier = Modifier
                    .size(50.dp)
                    .clip(RoundedCornerShape(14.dp))
                    .background(AccentYouTube.copy(alpha = 0.14f)),
                contentAlignment = Alignment.Center,
            ) {
                Icon(
                    imageVector = Icons.Rounded.PlayCircle,
                    contentDescription = null,
                    tint = AccentYouTube,
                    modifier = Modifier.size(30.dp),
                )
            }
            Spacer(modifier = Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = if (isSinhalaPrimary) "YouTube වීඩියෝ පාඩම්" else "YouTube Video Lessons",
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSurface,
                )
                Text(
                    text = "@MaheshKodituwakku",
                    style = MaterialTheme.typography.labelMedium,
                    color = AccentYouTube,
                )
                Text(
                    text = if (isSinhalaPrimary) {
                        "වීඩියෝ පාඩම් සහ පසුගිය ප්‍රශ්න පත්‍ර සාකච්ඡා නරඹන්න"
                    } else {
                        "Watch full ICT tutorials & past paper discussions"
                    },
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
            IconButton(
                onClick = onOpenInApp,
                modifier = Modifier.testTag("youtube_in_app_icon_btn"),
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                    contentDescription = stringResource(R.string.cd_open_browser),
                    tint = AccentYouTube,
                )
            }
        }
    }
}
