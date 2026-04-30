package dev.forsythe.aimindspace

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import androidx.navigation.compose.rememberNavController
import dev.forsythe.aimindspace.core.presentation.navigation.AppNavGraph
import dev.forsythe.aimindspace.core.presentation.navigation.AppRoutes
import dev.forsythe.aimindspace.core.presentation.theme.AiMindSpaceTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AiMindSpaceTheme {
                val navController = rememberNavController()
                AppNavGraph(
                        startDestination = AppRoutes.Home,
                        navController = navController
                )
            }
        }
    }
}
