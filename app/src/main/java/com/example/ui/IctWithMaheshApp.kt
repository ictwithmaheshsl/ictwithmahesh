package com.example.ui

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.widthIn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.PlayCircle
import androidx.compose.material.icons.filled.Quiz
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.MenuBook
import androidx.compose.material.icons.outlined.PlayCircle
import androidx.compose.material.icons.outlined.Quiz
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.ui.screens.ExamsScreen
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.LessonsScreen
import com.example.ui.screens.LibraryVideosScreen
import com.example.ui.screens.StudyWebViewScreen

private data class NavDestination(
    val tab: MainTab,
    val labelSiRes: Int,
    val labelEnRes: Int,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector,
    val testTagName: String,
)

private val navDestinations = listOf(
    NavDestination(
        tab = MainTab.HOME,
        labelSiRes = R.string.nav_home_si,
        labelEnRes = R.string.nav_home_en,
        selectedIcon = Icons.Filled.Home,
        unselectedIcon = Icons.Outlined.Home,
        testTagName = "nav_tab_home",
    ),
    NavDestination(
        tab = MainTab.LESSONS,
        labelSiRes = R.string.nav_lessons_si,
        labelEnRes = R.string.nav_lessons_en,
        selectedIcon = Icons.Filled.MenuBook,
        unselectedIcon = Icons.Outlined.MenuBook,
        testTagName = "nav_tab_lessons",
    ),
    NavDestination(
        tab = MainTab.EXAMS,
        labelSiRes = R.string.nav_exams_si,
        labelEnRes = R.string.nav_exams_en,
        selectedIcon = Icons.Filled.Quiz,
        unselectedIcon = Icons.Outlined.Quiz,
        testTagName = "nav_tab_exams",
    ),
    NavDestination(
        tab = MainTab.LIBRARY,
        labelSiRes = R.string.nav_library_si,
        labelEnRes = R.string.nav_library_en,
        selectedIcon = Icons.Filled.PlayCircle,
        unselectedIcon = Icons.Outlined.PlayCircle,
        testTagName = "nav_tab_library",
    ),
)

@Composable
fun IctWithMaheshApp(
    uiState: IctAppUiState,
    viewModel: IctAppViewModel,
    modifier: Modifier = Modifier,
) {
    val activeResource = uiState.activeResource
    if (activeResource != null) {
        StudyWebViewScreen(
            resource = activeResource,
            isSinhalaPrimary = uiState.isSinhalaPrimary,
            isBookmarked = activeResource.id in uiState.preferences.bookmarkedIds,
            isCompleted = activeResource.id in uiState.preferences.completedIds,
            onClose = viewModel::closeResource,
            onToggleBookmark = { viewModel.toggleBookmark(activeResource.id) },
            onToggleCompleted = { viewModel.toggleCompleted(activeResource.id) },
            modifier = modifier,
        )
        return
    }

    // Back press on secondary tabs returns smoothly to Home tab
    BackHandler(enabled = uiState.selectedTab != MainTab.HOME) {
        viewModel.selectTab(MainTab.HOME)
    }

    Surface(
        modifier = modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.background,
    ) {
        BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
            val useNavigationRail = maxWidth >= 600.dp

            if (useNavigationRail) {
                Row(modifier = Modifier.fillMaxSize()) {
                    NavigationRail(
                        modifier = Modifier.fillMaxHeight(),
                        containerColor = MaterialTheme.colorScheme.surface,
                    ) {
                        navDestinations.forEach { dest ->
                            val selected = uiState.selectedTab == dest.tab
                            val label = stringResource(
                                if (uiState.isSinhalaPrimary) dest.labelSiRes else dest.labelEnRes,
                            )
                            NavigationRailItem(
                                selected = selected,
                                onClick = { viewModel.selectTab(dest.tab) },
                                icon = {
                                    Icon(
                                        imageVector = if (selected) dest.selectedIcon else dest.unselectedIcon,
                                        contentDescription = label,
                                    )
                                },
                                label = {
                                    Text(
                                        text = label,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis,
                                    )
                                },
                                modifier = Modifier.testTag(dest.testTagName),
                            )
                        }
                    }

                    Scaffold(
                        modifier = Modifier.weight(1f),
                        containerColor = MaterialTheme.colorScheme.background,
                        contentWindowInsets = WindowInsets.safeDrawing,
                    ) { innerPadding ->
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(innerPadding),
                            contentAlignment = Alignment.TopCenter,
                        ) {
                            TabScreenContent(
                                uiState = uiState,
                                viewModel = viewModel,
                                modifier = Modifier
                                    .fillMaxSize()
                                    .widthIn(max = 840.dp),
                            )
                        }
                    }
                }
            } else {
                Scaffold(
                    modifier = Modifier.fillMaxSize(),
                    containerColor = MaterialTheme.colorScheme.background,
                    contentWindowInsets = WindowInsets.safeDrawing,
                    bottomBar = {
                        NavigationBar(
                            containerColor = MaterialTheme.colorScheme.surface,
                        ) {
                            navDestinations.forEach { dest ->
                                val selected = uiState.selectedTab == dest.tab
                                val label = stringResource(
                                    if (uiState.isSinhalaPrimary) dest.labelSiRes else dest.labelEnRes,
                                )
                                NavigationBarItem(
                                    selected = selected,
                                    onClick = { viewModel.selectTab(dest.tab) },
                                    icon = {
                                        Icon(
                                            imageVector = if (selected) dest.selectedIcon else dest.unselectedIcon,
                                            contentDescription = label,
                                        )
                                    },
                                    label = {
                                        Text(
                                            text = label,
                                            maxLines = 1,
                                            overflow = TextOverflow.Ellipsis,
                                        )
                                    },
                                    modifier = Modifier.testTag(dest.testTagName),
                                )
                            }
                        }
                    },
                ) { innerPadding ->
                    TabScreenContent(
                        uiState = uiState,
                        viewModel = viewModel,
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(innerPadding),
                    )
                }
            }
        }
    }
}

@Composable
private fun TabScreenContent(
    uiState: IctAppUiState,
    viewModel: IctAppViewModel,
    modifier: Modifier = Modifier,
) {
    when (uiState.selectedTab) {
        MainTab.HOME -> HomeScreen(
            uiState = uiState,
            onSearchQueryChange = viewModel::updateSearchQuery,
            onGradeClick = viewModel::openGradeLessons,
            onOpenResource = viewModel::openResource,
            onToggleBookmark = viewModel::toggleBookmark,
            onToggleCompleted = viewModel::toggleCompleted,
            onOpenExamsTab = { viewModel.selectTab(MainTab.EXAMS) },
            onToggleLanguage = viewModel::toggleLanguageMode,
            modifier = modifier,
        )

        MainTab.LESSONS -> LessonsScreen(
            uiState = uiState,
            onSelectGrade = viewModel::selectGradeFilter,
            onSelectKind = viewModel::selectKindFilter,
            onOpenResource = viewModel::openResource,
            onToggleBookmark = viewModel::toggleBookmark,
            onToggleCompleted = viewModel::toggleCompleted,
            modifier = modifier,
        )

        MainTab.EXAMS -> ExamsScreen(
            uiState = uiState,
            onOpenResource = viewModel::openResource,
            onToggleBookmark = viewModel::toggleBookmark,
            onToggleCompleted = viewModel::toggleCompleted,
            modifier = modifier,
        )

        MainTab.LIBRARY -> LibraryVideosScreen(
            uiState = uiState,
            onOpenResource = viewModel::openResource,
            onToggleBookmark = viewModel::toggleBookmark,
            onToggleCompleted = viewModel::toggleCompleted,
            onSelectThemeMode = viewModel::setThemeMode,
            onToggleLanguage = viewModel::toggleLanguageMode,
            modifier = modifier,
        )
    }
}
