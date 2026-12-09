package com.example.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.core.stringSetPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

enum class AppThemeMode {
    SYSTEM,
    LIGHT,
    DARK,
}

enum class LanguageMode {
    BILINGUAL_SI,
    ENGLISH,
}

data class UserStudyPreferences(
    val bookmarkedIds: Set<String> = emptySet(),
    val completedIds: Set<String> = emptySet(),
    val recentIds: List<String> = emptyList(),
    val themeMode: AppThemeMode = AppThemeMode.SYSTEM,
    val languageMode: LanguageMode = LanguageMode.BILINGUAL_SI,
)

private val Context.userStudyDataStore: DataStore<Preferences> by preferencesDataStore(
    name = "ict_with_mahesh_prefs",
)

class UserPreferencesRepository(private val context: Context) {

    private object Keys {
        val BOOKMARKS = stringSetPreferencesKey("bookmarked_resource_ids")
        val COMPLETED = stringSetPreferencesKey("completed_resource_ids")
        val RECENT_CSV = stringPreferencesKey("recent_resource_ids_csv")
        val THEME_MODE = stringPreferencesKey("theme_mode")
        val LANGUAGE_MODE = stringPreferencesKey("language_mode")
    }

    val preferencesFlow: Flow<UserStudyPreferences> = context.userStudyDataStore.data.map { prefs ->
        val recentRaw = prefs[Keys.RECENT_CSV].orEmpty()
        val recentList = if (recentRaw.isBlank()) {
            emptyList()
        } else {
            recentRaw.split(",").filter { it.isNotBlank() }
        }
        val theme = prefs[Keys.THEME_MODE]?.let {
            runCatching { AppThemeMode.valueOf(it) }.getOrDefault(AppThemeMode.SYSTEM)
        } ?: AppThemeMode.SYSTEM
        val lang = prefs[Keys.LANGUAGE_MODE]?.let {
            runCatching { LanguageMode.valueOf(it) }.getOrDefault(LanguageMode.BILINGUAL_SI)
        } ?: LanguageMode.BILINGUAL_SI

        UserStudyPreferences(
            bookmarkedIds = prefs[Keys.BOOKMARKS] ?: emptySet(),
            completedIds = prefs[Keys.COMPLETED] ?: emptySet(),
            recentIds = recentList,
            themeMode = theme,
            languageMode = lang,
        )
    }

    suspend fun toggleBookmark(resourceId: String) {
        context.userStudyDataStore.edit { prefs ->
            val current = prefs[Keys.BOOKMARKS]?.toMutableSet() ?: mutableSetOf()
            if (!current.add(resourceId)) {
                current.remove(resourceId)
            }
            prefs[Keys.BOOKMARKS] = current
        }
    }

    suspend fun toggleCompleted(resourceId: String) {
        context.userStudyDataStore.edit { prefs ->
            val current = prefs[Keys.COMPLETED]?.toMutableSet() ?: mutableSetOf()
            if (!current.add(resourceId)) {
                current.remove(resourceId)
            }
            prefs[Keys.COMPLETED] = current
        }
    }

    suspend fun recordRecentVisit(resourceId: String) {
        context.userStudyDataStore.edit { prefs ->
            val current = prefs[Keys.RECENT_CSV]
                .orEmpty()
                .split(",")
                .filter { it.isNotBlank() && it != resourceId }
            val updated = (listOf(resourceId) + current).take(6)
            prefs[Keys.RECENT_CSV] = updated.joinToString(",")
        }
    }

    suspend fun setThemeMode(mode: AppThemeMode) {
        context.userStudyDataStore.edit { prefs ->
            prefs[Keys.THEME_MODE] = mode.name
        }
    }

    suspend fun setLanguageMode(mode: LanguageMode) {
        context.userStudyDataStore.edit { prefs ->
            prefs[Keys.LANGUAGE_MODE] = mode.name
        }
    }
}
