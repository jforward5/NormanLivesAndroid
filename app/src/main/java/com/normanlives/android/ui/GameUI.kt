package com.normanlives.android.ui

import androidx.compose.runtime.*
import androidx.compose.material3.*
import androidx.compose.foundation.layout.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.graphics.Color as ComposeColor
import com.normanlives.android.core.GameState

@Composable
fun GameHUD() {
    val hp by GameState.currentHP.collectAsState()
    val maxHp by GameState.maxHP.collectAsState()
    val shield by GameState.shieldHP.collectAsState()
    val maxShield by GameState.shieldMaxHP.collectAsState()
    val level by GameState.level.collectAsState()
    val coins by GameState.coins.collectAsState()

    Box(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Column(modifier = Modifier.align(androidx.compose.ui.Alignment.TopStart)) {
            // HP Bar
            Text("HP: $hp / $maxHp", color = ComposeColor.White)
            LinearProgressIndicator(
                progress = hp.toFloat() / maxHp.toFloat(),
                color = ComposeColor.Red,
                modifier = Modifier.width(200.dp)
            )
            
            Spacer(modifier = Modifier.height(8.dp))
            
            // Shield Bar
            Text("Shield: $shield / $maxShield", color = ComposeColor.White)
            LinearProgressIndicator(
                progress = shield.toFloat() / maxShield.toFloat(),
                color = ComposeColor.Cyan,
                modifier = Modifier.width(200.dp)
            )
        }
        
        Row(modifier = Modifier.align(androidx.compose.ui.Alignment.TopEnd)) {
            Text("Level: $level", color = ComposeColor.White)
            Spacer(modifier = Modifier.width(16.dp))
            Text("Coins: $coins", color = ComposeColor.Yellow)
        }
    }
}

@Composable
fun MainMenu() {
    var startClicked by remember { mutableStateOf(false) }
    
    Box(modifier = Modifier.fillMaxSize(), contentAlignment = androidx.compose.ui.Alignment.Center) {
        Column(horizontalAlignment = androidx.compose.ui.Alignment.CenterHorizontally) {
            Text("NORMAN LIVES", style = MaterialTheme.typography.headlineLarge)
            Button(onClick = { startClicked = true }) {
                Text("Start Game")
            }
        }
    }
}
