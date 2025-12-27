package id.antasari.p5datasave_230104040055.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Create
import androidx.compose.ui.graphics.vector.ImageVector

sealed class Dest(val route: String) {
    object Home : Dest("home")
    object SharedPrefs : Dest("sharedprefs")
    object Files : Dest("files")
    object About : Dest("about")
}

data class ItemBottomBar(
    val route: String,
    val icon: ImageVector,
    val label: String
)

val bottomNavItems = listOf(
    ItemBottomBar(Dest.Home.route, Icons.Default.Home, "Home"),
    ItemBottomBar(Dest.SharedPrefs.route, Icons.Default.Settings, "SharedPrefs"),
    ItemBottomBar(Dest.Files.route, Icons.Default.Create, "Files"),
    ItemBottomBar(Dest.About.route, Icons.Default.Info, "About")
)
