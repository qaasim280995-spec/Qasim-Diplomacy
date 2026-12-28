package com.qasim.diplomacy

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                GameScreen()
            }
        }
    }
}

@Composable
fun GameScreen() {
    var turn by remember { mutableStateOf(1) }
    var gold by remember { mutableStateOf(100) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF1B2A4A))
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "QASIM DIPLOMACY",
            color = Color(0xFFFFD700),
            fontSize = 32.sp,
            fontWeight = FontWeight.Bold
        )
        Spacer(modifier = Modifier.height(16.dp))
        Text(
            text = "Turn: $turn",
            color = Color.White,
            fontSize = 20.sp
        )
        Text(
            text = "Gold: $gold",
            color = Color.White,
            fontSize = 20.sp
        )
        Spacer(modifier = Modifier.height(32.dp))
        Button(onClick = {
            turn++
            gold += 50
        }) {
            Text(text = "Next Turn")
        }
    }
}
