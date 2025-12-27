package id.antasari.p5datasave_230104040055

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import id.antasari.p5datasave_230104040055.data.files.FilesRepository
import id.antasari.p5datasave_230104040055.data.prefs.PreferencesRepository
import id.antasari.p5datasave_230104040055.navigation.NavGraph
import id.antasari.p5datasave_230104040055.navigation.bottomNavItems
import id.antasari.p5datasave_230104040055.navigation.navigateSingleTopTo
import id.antasari.p5datasave_230104040055.ui.theme.KevaTheme

class MainActivity : ComponentActivity() {
    private lateinit var prefsRepository: PreferencesRepository
    private lateinit var filesRepository: FilesRepository
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        
        prefsRepository = PreferencesRepository(this)
        filesRepository = FilesRepository(this)
        
        setContent {
            var darkMode by remember { mutableStateOf(prefsRepository.loadDarkMode()) }
            
            KevaTheme(darkTheme = darkMode) {
                MainScreen(
                    prefsRepository = prefsRepository,
                    filesRepository = filesRepository,
                    darkMode = darkMode,
                    onDarkModeChange = { isDark ->
                        darkMode = isDark
                        prefsRepository.saveDarkMode(isDark)
                    }
                )
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainScreen(
    prefsRepository: PreferencesRepository,
    filesRepository: FilesRepository,
    darkMode: Boolean,
    onDarkModeChange: (Boolean) -> Unit
) {
    val navController = rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route
    
    Scaffold(
        modifier = Modifier.fillMaxSize(),
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "Keva",
                        fontWeight = FontWeight.Bold
                    )
                },
                actions = {
                    IconButton(onClick = { onDarkModeChange(!darkMode) }) {
                        Icon(
                            imageVector = Icons.Default.Settings,
                            contentDescription = "Toggle Dark Mode"
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    titleContentColor = MaterialTheme.colorScheme.onPrimary,
                    actionIconContentColor = MaterialTheme.colorScheme.onPrimary
                )
            )
        },
        bottomBar = {
            NavigationBar {
                bottomNavItems.forEach { item ->
                    NavigationBarItem(
                        icon = {
                            Icon(
                                imageVector = item.icon,
                                contentDescription = item.label
                            )
                        },
                        label = { Text(item.label) },
                        selected = currentRoute == item.route,
                        onClick = {
                            navController.navigateSingleTopTo(item.route)
                        }
                    )
                }
            }
        }
    ) { innerPadding ->
        NavGraph(
            navController = navController,
            prefsRepository = prefsRepository,
            filesRepository = filesRepository,
            darkMode = darkMode,
            onDarkModeChange = onDarkModeChange,
            modifier = Modifier.padding(innerPadding)
        )
    }
}