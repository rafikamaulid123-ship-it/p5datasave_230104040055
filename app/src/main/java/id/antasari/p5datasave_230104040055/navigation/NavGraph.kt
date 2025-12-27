package id.antasari.p5datasave_230104040055.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import id.antasari.p5datasave_230104040055.data.files.FilesRepository
import id.antasari.p5datasave_230104040055.data.prefs.PreferencesRepository
import id.antasari.p5datasave_230104040055.ui.screens.AboutScreen
import id.antasari.p5datasave_230104040055.ui.screens.FilesScreen
import id.antasari.p5datasave_230104040055.ui.screens.HomeScreen
import id.antasari.p5datasave_230104040055.ui.screens.SharedPrefsScreen

@Composable
fun NavGraph(
    navController: NavHostController,
    prefsRepository: PreferencesRepository,
    filesRepository: FilesRepository,
    darkMode: Boolean,
    onDarkModeChange: (Boolean) -> Unit,
    modifier: Modifier = Modifier
) {
    NavHost(
        navController = navController,
        startDestination = Dest.Home.route,
        modifier = modifier
    ) {
        composable(Dest.Home.route) {
            HomeScreen(
                onNavigateToSharedPrefs = { navController.navigateSingleTopTo(Dest.SharedPrefs.route) },
                onNavigateToFiles = { navController.navigateSingleTopTo(Dest.Files.route) }
            )
        }
        
        composable(Dest.SharedPrefs.route) {
            SharedPrefsScreen(
                prefsRepository = prefsRepository,
                darkMode = darkMode,
                onDarkModeChange = onDarkModeChange
            )
        }
        
        composable(Dest.Files.route) {
            FilesScreen(
                filesRepository = filesRepository
            )
        }
        
        composable(Dest.About.route) {
            AboutScreen()
        }
    }
}

