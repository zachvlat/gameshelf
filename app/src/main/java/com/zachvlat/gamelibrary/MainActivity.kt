package com.zachvlat.gamelibrary

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.zachvlat.gamelibrary.ui.navigation.AppNavigation
import com.zachvlat.gamelibrary.ui.theme.GameLibraryTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val library = (application as GameShelfApp).library
        setContent {
            GameLibraryTheme {
                AppNavigation(library = library)
            }
        }
    }
}
