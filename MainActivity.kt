package com.ultron.ai

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Bg = Color(0xFF050B14)
private val Cyan = Color(0xFF21D4FD)
private val Orange = Color(0xFFFF8A35)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { UltronScreen() }
    }
}

@Composable
fun UltronScreen() {
    var prompt by remember { mutableStateOf("") }
    var status by remember { mutableStateOf("MODEL NOT LOADED") }
    var reply by remember { mutableStateOf("Gemma 2B offline runtime ఇంకా జోడించలేదు. ఇది UI starter build.") }

    MaterialTheme(colorScheme = darkColorScheme(
        background = Bg, surface = Color(0xFF0B1725),
        primary = Cyan, secondary = Orange
    )) {
        Column(
            Modifier.fillMaxSize().background(
                Brush.verticalGradient(listOf(Color(0xFF071522), Bg, Color(0xFF090D18)))
            ).padding(18.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Column {
                    Text("ULTRON", color = Cyan, fontSize = 25.sp, fontWeight = FontWeight.Black)
                    Text("OFFLINE AI ASSISTANT", color = Color.LightGray, fontSize = 10.sp)
                }
                Text("● OFFLINE", color = Color(0xFF66F2B3), fontSize = 12.sp)
            }
            Spacer(Modifier.height(26.dp))
            Box(
                Modifier.size(210.dp).border(2.dp, Cyan.copy(alpha = .75f), CircleShape)
                    .padding(12.dp).border(1.dp, Orange.copy(alpha = .8f), CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Box(Modifier.size(142.dp).border(2.dp, Cyan, CircleShape), contentAlignment = Alignment.Center) {
                    Text("AI\nCORE", color = Cyan, fontSize = 24.sp, fontWeight = FontWeight.Bold)
                }
            }
            Spacer(Modifier.height(18.dp))
            Text("NEURAL INTERFACE", color = Cyan, fontSize = 12.sp, fontWeight = FontWeight.Bold)
            Spacer(Modifier.height(18.dp))
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                StatusCard("MODEL", "Gemma 2B", Modifier.weight(1f))
                StatusCard("ENGINE", "Pending", Modifier.weight(1f))
                StatusCard("MODE", "Offline", Modifier.weight(1f))
            }
            Spacer(Modifier.height(18.dp))
            Column(Modifier.fillMaxWidth().weight(1f)
                .background(Color(0xAA0B1725), RoundedCornerShape(16.dp))
                .border(1.dp, Cyan.copy(alpha = .35f), RoundedCornerShape(16.dp))
                .padding(14.dp)) {
                Text("ASSISTANT CONSOLE", color = Orange, fontWeight = FontWeight.Bold, fontSize = 12.sp)
                Spacer(Modifier.height(10.dp))
                Text(reply, color = Color.White, fontSize = 14.sp)
                Spacer(Modifier.weight(1f))
                Text(status, color = Orange, fontSize = 10.sp)
            }
            Spacer(Modifier.height(12.dp))
            OutlinedTextField(
                value = prompt, onValueChange = { prompt = it },
                modifier = Modifier.fillMaxWidth(),
                placeholder = { Text("Type a message…") },
                singleLine = true
            )
            Spacer(Modifier.height(8.dp))
            Button(onClick = {
                reply = if (prompt.isBlank()) "ముందుగా ఒక సందేశం టైప్ చేయండి."
                else "మీ సందేశం: $prompt\n\nGemma runtime కలిపిన తర్వాత ఇక్కడ AI సమాధానం వస్తుంది."
                status = "UI TEST • INFERENCE NOT CONNECTED"
                prompt = ""
            }, modifier = Modifier.fillMaxWidth()) { Text("SEND MESSAGE") }
            Spacer(Modifier.height(8.dp))
            Text("Telugu + English • Local-first design", color = Color.Gray, fontSize = 10.sp)
        }
    }
}

@Composable
private fun StatusCard(title: String, value: String, modifier: Modifier = Modifier) {
    Column(modifier.background(Color(0xFF0B1725), RoundedCornerShape(10.dp))
        .border(1.dp, Cyan.copy(alpha = .25f), RoundedCornerShape(10.dp)).padding(10.dp)) {
        Text(title, color = Color.Gray, fontSize = 9.sp)
        Text(value, color = Cyan, fontSize = 11.sp, fontWeight = FontWeight.Bold)
    }
}
