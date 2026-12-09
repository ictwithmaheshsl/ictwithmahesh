package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.data.AppThemeMode
import com.example.data.UserPreferencesRepository
import com.example.ui.IctAppViewModel
import com.example.ui.IctWithMaheshApp
import com.example.ui.theme.IctWithMaheshTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val preferencesRepository = UserPreferencesRepository(applicationContext)

        setContent {
            val viewModel: IctAppViewModel = viewModel(
                factory = IctAppViewModel.Factory(preferencesRepository),
            )
            val uiState by viewModel.uiState.collectAsStateWithLifecycle()

            val darkTheme = when (uiState.preferences.themeMode) {
                AppThemeMode.SYSTEM -> isSystemInDarkTheme()
                AppThemeMode.LIGHT -> false
                AppThemeMode.DARK -> true
            }

            IctWithMaheshTheme(darkTheme = darkTheme) {
                IctWithMaheshApp(
                    uiState = uiState,
                    viewModel = viewModel,
                )
            }
        }
    }
}
