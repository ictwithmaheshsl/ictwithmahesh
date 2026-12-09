package com.example.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.FilterListOff
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import com.example.data.IctCurriculumCatalog
import com.example.model.CurriculumSection
import com.example.model.IctResource
import com.example.model.ResourceKind
import com.example.ui.IctAppUiState
import com.example.ui.components.ResourceCard

private val lessonKindFilters = listOf(
    ResourceKind.NOTES,
    ResourceKind.CODING,
    ResourceKind.NETWORK,
    ResourceKind.PRACTICAL,
    ResourceKind.QUIZ,
    ResourceKind.GAME,
)

@Composable
fun LessonsScreen(
    uiState: IctAppUiState,
    onSelectGrade: (CurriculumSection?) -> Unit,
    onSelectKind: (ResourceKind?) -> Unit,
    onOpenResource: (IctResource) -> Unit,
    onToggleBookmark: (String) -> Unit,
    onToggleCompleted: (String) -> Unit,
    modifier: Modifier = Modifier,
) {
    val isSi = uiState.isSinhalaPrimary
    val lessons = uiState.filteredGradeLessons

    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 14.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        item(key = "lessons_title") {
            Column {
                Text(
                    text = if (isSi) "ICT විෂය පාඩම් (10–13 ශ්‍රේණි)" else "ICT Curriculum (Grades 10–13)",
                    style = MaterialTheme.typography.headlineMedium,
                    color = MaterialTheme.colorScheme.onBackground,
                )
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = if (isSi) {
                        "කෙටි සටහන්, ක්‍රමලේඛන, ජාලකරණ සහ ප්‍රායෝගික අභ්‍යාස"
                    } else {
                        "Short notes, coding modules, networking, practicals & quizzes"
                    },
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
        }

        // Grade Filter Row
        item(key = "grade_filters") {
            LazyRow(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                item(key = "grade_all") {
                    FilterChip(
                        selected = uiState.selectedGrade == null,
                        onClick = { onSelectGrade(null) },
                        label = {
                            Text(
                                text = if (isSi) {
                                    "සියල්ල (${IctCurriculumCatalog.gradeLessonResources.size})"
                                } else {
                                    "All (${IctCurriculumCatalog.gradeLessonResources.size})"
                                },
                            )
                        },
                        modifier = Modifier.testTag("filter_grade_all"),
                    )
                }
                items(IctCurriculumCatalog.gradeSections, key = { it.name }) { grade ->
                    val count = IctCurriculumCatalog.countForSection(grade)
                    FilterChip(
                        selected = uiState.selectedGrade == grade,
                        onClick = { onSelectGrade(grade) },
                        label = {
                            Text(
                                text = if (isSi) {
                                    "${grade.titleSi} ($count)"
                                } else {
                                    "${grade.titleEn} ($count)"
                                },
                            )
                        },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = grade.accentColor.copy(alpha = 0.2f),
                            selectedLabelColor = grade.accentColor,
                        ),
                        modifier = Modifier.testTag("filter_${grade.name.lowercase()}"),
                    )
                }
            }
        }

        // Kind Filter Row
        item(key = "kind_filters") {
            LazyRow(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                items(lessonKindFilters, key = { it.name }) { kind ->
                    FilterChip(
                        selected = uiState.selectedKind == kind,
                        onClick = { onSelectKind(kind) },
                        label = {
                            Text(text = if (isSi) kind.labelSi else kind.labelEn)
                        },
                        modifier = Modifier.testTag("filter_kind_${kind.name.lowercase()}"),
                    )
                }
            }
        }

        // Lessons List or Empty Filter State
        if (lessons.isEmpty()) {
            item(key = "empty_filter") {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = MaterialTheme.shapes.large,
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(28.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.FilterListOff,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(40.dp),
                        )
                        Spacer(modifier = Modifier.height(10.dp))
                        Text(
                            text = if (isSi) {
                                "මෙම පෙරහනට අදාළ පාඩම් නොමැත"
                            } else {
                                "No lessons match this filter"
                            },
                            style = MaterialTheme.typography.titleMedium,
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        Button(
                            onClick = {
                                onSelectGrade(null)
                                onSelectKind(null)
                            },
                            modifier = Modifier.testTag("reset_lesson_filters_btn"),
                        ) {
                            Text(text = if (isSi) "සියලු පාඩම් පෙන්වන්න" else "Show All Lessons")
                        }
                    }
                }
            }
        } else {
            items(lessons, key = { it.id }) { resource ->
                ResourceCard(
                    resource = resource,
                    isSinhalaPrimary = isSi,
                    isBookmarked = resource.id in uiState.preferences.bookmarkedIds,
                    isCompleted = resource.id in uiState.preferences.completedIds,
                    onClick = { onOpenResource(resource) },
                    onToggleBookmark = { onToggleBookmark(resource.id) },
                    onToggleCompleted = { onToggleCompleted(resource.id) },
                    showGradeBadge = uiState.selectedGrade == null,
                )
            }
        }
    }
}
