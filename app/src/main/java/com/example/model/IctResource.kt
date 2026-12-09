package com.example.model

import androidx.compose.ui.graphics.Color
import com.example.ui.theme.AccentCertGold
import com.example.ui.theme.AccentGrade10
import com.example.ui.theme.AccentGrade11
import com.example.ui.theme.AccentGrade12
import com.example.ui.theme.AccentGrade13
import com.example.ui.theme.AccentMcq
import com.example.ui.theme.AccentYouTube

enum class CurriculumSection(
    val titleEn: String,
    val titleSi: String,
    val shortBadge: String,
    val accentColor: Color,
    val isGradeSection: Boolean,
) {
    GRADE_10(
        titleEn = "Grade 10",
        titleSi = "10 ශ්‍රේණිය",
        shortBadge = "G10 • O/L",
        accentColor = AccentGrade10,
        isGradeSection = true,
    ),
    GRADE_11(
        titleEn = "Grade 11",
        titleSi = "11 ශ්‍රේණිය",
        shortBadge = "G11 • O/L",
        accentColor = AccentGrade11,
        isGradeSection = true,
    ),
    GRADE_12(
        titleEn = "Grade 12",
        titleSi = "12 ශ්‍රේණිය",
        shortBadge = "G12 • A/L",
        accentColor = AccentGrade12,
        isGradeSection = true,
    ),
    GRADE_13(
        titleEn = "Grade 13",
        titleSi = "13 ශ්‍රේණිය",
        shortBadge = "G13 • A/L",
        accentColor = AccentGrade13,
        isGradeSection = true,
    ),
    MCQ(
        titleEn = "MCQ Bank",
        titleSi = "බහුවරණ ප්‍රශ්න",
        shortBadge = "MCQ",
        accentColor = AccentMcq,
        isGradeSection = false,
    ),
    CERTIFICATE(
        titleEn = "Python Certificate",
        titleSi = "Python සහතිකපත",
        shortBadge = "CERT",
        accentColor = AccentCertGold,
        isGradeSection = false,
    ),
    VIDEOS(
        titleEn = "Video Lessons",
        titleSi = "වීඩියෝ පාඩම්",
        shortBadge = "VIDEO",
        accentColor = AccentYouTube,
        isGradeSection = false,
    ),
}

enum class ResourceKind(
    val labelEn: String,
    val labelSi: String,
) {
    NOTES("Short Notes", "කෙටි සටහන්"),
    QUIZ("Online Quiz", "මාර්ගගත ප්‍රශ්න"),
    PRACTICAL("Practical", "ප්‍රායෝගික"),
    CODING("Programming", "ක්‍රමලේඛනය"),
    NETWORK("Networking", "ජාලකරණය"),
    GAME("ICT Game", "ICT ක්‍රීඩා"),
    CERTIFICATE("Certificate", "සහතිකපත"),
    VIDEO("YouTube", "වීඩියෝ"),
}

data class IctResource(
    val id: String,
    val titleEn: String,
    val titleSi: String,
    val subtitleEn: String,
    val subtitleSi: String,
    val url: String,
    val pageSlug: String,
    val section: CurriculumSection,
    val kind: ResourceKind,
    val examLevel: String,
    val searchKeywords: List<String> = emptyList(),
)
