package com.normanlives.android

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.*
import com.normanlives.android.ui.GameHUD
import com.normanlives.android.ui.MainMenu

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            var gameState by remember { mutableStateOf("MENU") }
            
            if (gameState == "MENU") {
                MainMenu() // You would need to update MainMenu to handle the state change
            } else {
                GameHUD()
            }
        }
    }
}
