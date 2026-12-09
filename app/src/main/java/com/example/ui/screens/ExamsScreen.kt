package com.example.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.data.IctCurriculumCatalog
import com.example.model.CurriculumSection
import com.example.model.IctResource
import com.example.ui.IctAppUiState
import com.example.ui.components.ResourceCard
import com.example.ui.components.SectionHeader
import com.example.ui.components.StudyProgressCard

@Composable
fun ExamsScreen(
    uiState: IctAppUiState,
    onOpenResource: (IctResource) -> Unit,
    onToggleBookmark: (String) -> Unit,
    onToggleCompleted: (String) -> Unit,
    modifier: Modifier = Modifier,
) {
    val isSi = uiState.isSinhalaPrimary
    val nationalMcqs = IctCurriculumCatalog.allResources.filter { it.section == CurriculumSection.MCQ }
    val unitQuizzesAndGame = IctCurriculumCatalog.examAndPracticeResources.filter {
        it.section != CurriculumSection.MCQ
    }

    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 14.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp),
    ) {
        item(key = "exams_header") {
            Column {
                Text(
                    text = if (isSi) "විභාග, MCQ සහ සහතිකපත්" else "Exams, MCQ & Certificates",
                    style = MaterialTheme.typography.headlineMedium,
                    color = MaterialTheme.colorScheme.onBackground,
                )
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = if (isSi) {
                        "O/L සහ A/L මාර්ගගත ප්‍රශ්න පත්‍ර, ICT ක්‍රීඩා සහ Python සහතිකපත"
                    } else {
                        "Interactive O/L & A/L MCQ banks, ICT games, and Python Certificate"
                    },
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
        }

        // Featured Python Certificate Exam
        item(key = "cert_featured") {
            PythonCertificatePromoCard(
                isSinhalaPrimary = isSi,
                onClick = { onOpenResource(IctCurriculumCatalog.pythonCertificateResource) },
            )
        }

        // National Exam MCQ Banks
        item(key = "national_mcq_title") {
            SectionHeader(
                title = if (isSi) "ජාතික විභාග MCQ ප්‍රශ්න බැංකු" else "National Exam MCQ Banks",
            )
        }

        items(nationalMcqs, key = { it.id }) { mcq ->
            ResourceCard(
                resource = mcq,
                isSinhalaPrimary = isSi,
                isBookmarked = mcq.id in uiState.preferences.bookmarkedIds,
                isCompleted = mcq.id in uiState.preferences.completedIds,
                onClick = { onOpenResource(mcq) },
                onToggleBookmark = { onToggleBookmark(mcq.id) },
                onToggleCompleted = { onToggleCompleted(mcq.id) },
            )
        }

        // Unit Quizzes & Game
        item(key = "unit_quizzes_title") {
            SectionHeader(
                title = if (isSi) "ඒකක ප්‍රශ්නාවලි සහ ICT ක්‍රීඩා" else "Unit Quizzes & Interactive Game",
            )
        }

        items(unitQuizzesAndGame, key = { it.id }) { quiz ->
            ResourceCard(
                resource = quiz,
                isSinhalaPrimary = isSi,
                isBookmarked = quiz.id in uiState.preferences.bookmarkedIds,
                isCompleted = quiz.id in uiState.preferences.completedIds,
                onClick = { onOpenResource(quiz) },
                onToggleBookmark = { onToggleBookmark(quiz.id) },
                onToggleCompleted = { onToggleCompleted(quiz.id) },
            )
        }

        // Progress Overview
        item(key = "exams_progress") {
            StudyProgressCard(
                completedCount = uiState.completedCount,
                totalCount = uiState.trackableTotalCount,
                isSinhalaPrimary = isSi,
            )
        }
    }
}
