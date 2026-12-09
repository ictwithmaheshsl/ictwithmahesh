package com.example.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.data.AppThemeMode
import com.example.data.IctCurriculumCatalog
import com.example.data.LanguageMode
import com.example.data.UserPreferencesRepository
import com.example.data.UserStudyPreferences
import com.example.model.CurriculumSection
import com.example.model.IctResource
import com.example.model.ResourceKind
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

enum class MainTab {
    HOME,
    LESSONS,
    EXAMS,
    LIBRARY,
}

data class IctAppUiState(
    val selectedTab: MainTab = MainTab.HOME,
    val selectedGrade: CurriculumSection? = null,
    val selectedKind: ResourceKind? = null,
    val searchQuery: String = "",
    val activeResource: IctResource? = null,
    val preferences: UserStudyPreferences = UserStudyPreferences(),
) {
    val isSinhalaPrimary: Boolean
        get() = preferences.languageMode == LanguageMode.BILINGUAL_SI

    val recentResources: List<IctResource>
        get() = preferences.recentIds.mapNotNull { IctCurriculumCatalog.findById(it) }

    val bookmarkedResources: List<IctResource>
        get() = IctCurriculumCatalog.allResources.filter { it.id in preferences.bookmarkedIds }

    val searchResults: List<IctResource>
        get() {
            val q = searchQuery.trim().lowercase()
            if (q.isEmpty()) return emptyList()
            return IctCurriculumCatalog.allResources.filter { item ->
                item.titleEn.lowercase().contains(q) ||
                    item.titleSi.lowercase().contains(q) ||
                    item.subtitleEn.lowercase().contains(q) ||
                    item.subtitleSi.lowercase().contains(q) ||
                    item.pageSlug.lowercase().contains(q) ||
                    item.section.titleEn.lowercase().contains(q) ||
                    item.section.titleSi.lowercase().contains(q) ||
                    item.searchKeywords.any { it.lowercase().contains(q) }
            }
        }

    val filteredGradeLessons: List<IctResource>
        get() = IctCurriculumCatalog.gradeLessonResources.filter { item ->
            val matchesGrade = selectedGrade == null || item.section == selectedGrade
            val matchesKind = selectedKind == null || item.kind == selectedKind
            matchesGrade && matchesKind
        }

    val completedCount: Int
        get() = preferences.completedIds.count { id ->
            IctCurriculumCatalog.gradeLessonResources.any { it.id == id } ||
                id == "mcq_ol" || id == "mcq_al" || id == "portal_python_cert"
        }

    val trackableTotalCount: Int
        get() = IctCurriculumCatalog.gradeLessonResources.size + 3
}

class IctAppViewModel(
    private val preferencesRepository: UserPreferencesRepository,
) : ViewModel() {

    private val selectedTabFlow = MutableStateFlow(MainTab.HOME)
    private val selectedGradeFlow = MutableStateFlow<CurriculumSection?>(null)
    private val selectedKindFlow = MutableStateFlow<ResourceKind?>(null)
    private val searchQueryFlow = MutableStateFlow("")
    private val activeResourceFlow = MutableStateFlow<IctResource?>(null)

    private val navigationStateFlow = combine(
        selectedTabFlow,
        selectedGradeFlow,
        selectedKindFlow,
        searchQueryFlow,
        activeResourceFlow,
    ) { tab, grade, kind, query, active ->
        NavSnapshot(tab, grade, kind, query, active)
    }

    val uiState: StateFlow<IctAppUiState> = combine(
        navigationStateFlow,
        preferencesRepository.preferencesFlow,
    ) { nav, prefs ->
        IctAppUiState(
            selectedTab = nav.tab,
            selectedGrade = nav.grade,
            selectedKind = nav.kind,
            searchQuery = nav.query,
            activeResource = nav.active,
            preferences = prefs,
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = IctAppUiState(),
    )

    fun selectTab(tab: MainTab) {
        selectedTabFlow.value = tab
    }

    fun openGradeLessons(grade: CurriculumSection?) {
        selectedGradeFlow.value = grade
        selectedKindFlow.value = null
        selectedTabFlow.value = MainTab.LESSONS
    }

    fun selectGradeFilter(grade: CurriculumSection?) {
        selectedGradeFlow.value = grade
    }

    fun selectKindFilter(kind: ResourceKind?) {
        selectedKindFlow.value = if (selectedKindFlow.value == kind) null else kind
    }

    fun updateSearchQuery(query: String) {
        searchQueryFlow.value = query
    }

    fun openResource(resource: IctResource) {
        activeResourceFlow.value = resource
        viewModelScope.launch {
            preferencesRepository.recordRecentVisit(resource.id)
        }
    }

    fun closeResource() {
        activeResourceFlow.value = null
    }

    fun toggleBookmark(resourceId: String) {
        viewModelScope.launch {
            preferencesRepository.toggleBookmark(resourceId)
        }
    }

    fun toggleCompleted(resourceId: String) {
        viewModelScope.launch {
            preferencesRepository.toggleCompleted(resourceId)
        }
    }

    fun setThemeMode(mode: AppThemeMode) {
        viewModelScope.launch {
            preferencesRepository.setThemeMode(mode)
        }
    }

    fun toggleLanguageMode() {
        val current = uiState.value.preferences.languageMode
        val next = if (current == LanguageMode.BILINGUAL_SI) {
            LanguageMode.ENGLISH
        } else {
            LanguageMode.BILINGUAL_SI
        }
        viewModelScope.launch {
            preferencesRepository.setLanguageMode(next)
        }
    }

    private data class NavSnapshot(
        val tab: MainTab,
        val grade: CurriculumSection?,
        val kind: ResourceKind?,
        val query: String,
        val active: IctResource?,
    )

    class Factory(
        private val preferencesRepository: UserPreferencesRepository,
    ) : ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            return IctAppViewModel(preferencesRepository) as T
        }
    }
}
