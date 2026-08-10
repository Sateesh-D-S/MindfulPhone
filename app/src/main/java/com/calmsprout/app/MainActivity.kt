package com.calmsprout.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.navigation.compose.rememberNavController
import com.calmsprout.app.navigation.CalmSproutNavGraph
import com.calmsprout.app.ui.theme.CalmSproutTheme
import dagger.hilt.android.AndroidEntryPoint

/**
 * Main Activity of CalmSprout.
 * Serves as the entry point of the app and sets up the root Jetpack Compose view tree.
 */
@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            CalmSproutTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    val navController = rememberNavController()
                    CalmSproutNavGraph(navController = navController)
                }
            }
        }
    }
}
