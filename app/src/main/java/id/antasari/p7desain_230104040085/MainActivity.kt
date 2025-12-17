package id.antasari.p7desain_230104040085

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.runtime.*
import id.antasari.p7desain_230104040085.ui.theme.P7desain_230104040085Theme

// ✔ IMPORT SCREEN YANG BENAR
import id.antasari.p7desain_230104040085.ui.screens.HomeScreen
import id.antasari.p7desain_230104040085.ui.screens.LoginScreen
import id.antasari.p7desain_230104040085.ui.screens.ProfileScreen
import id.antasari.p7desain_230104040085.ui.screens.SettingsScreen

@OptIn(ExperimentalMaterial3Api::class)
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            var isDark by remember { mutableStateOf(false) }
            var currentScreen by remember { mutableStateOf(Screen.Login) }

            P7desain_230104040085Theme(darkTheme = isDark) {

                when (currentScreen) {

                    Screen.Login -> LoginScreen(
                        onLogin = { currentScreen = Screen.Home }
                    )

                    Screen.Home -> HomeScreen(
                        onGoProfile = { currentScreen = Screen.Profile },
                        onGoSettings = { currentScreen = Screen.Settings },
                        onLogout = { currentScreen = Screen.Login }
                    )

                    Screen.Profile -> ProfileScreen(
                        onBack = { currentScreen = Screen.Home }
                    )

                    Screen.Settings -> SettingsScreen(
                        isDark = isDark,
                        onDarkModeToggle = { newValue -> isDark = newValue },
                        onBack = { currentScreen = Screen.Home }
                    )
                }
            }
        }
    }
}

enum class Screen {
    Login, Home, Profile, Settings
}
