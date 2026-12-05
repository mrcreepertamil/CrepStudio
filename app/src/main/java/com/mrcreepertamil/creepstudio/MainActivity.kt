package com.mrcreepertamil.creepstudio

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val AppBackground = Color(0xFF101116)
private val Panel = Color(0xFF1B1D26)
private val Muted = Color(0xFF9295A5)
private val Accent = Color(0xFFB46CFF)
private val ActiveStep = Color(0xFF8D4DCE)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme(colorScheme = darkColorScheme(
                background = AppBackground,
                surface = Panel,
                primary = Accent,
                onBackground = Color.White,
                onSurface = Color.White
            )) {
                CreepStudioApp()
            }
        }
    }
}

@Composable
private fun CreepStudioApp() {
    val context = LocalContext.current
    val preferences = remember {
        context.getSharedPreferences("crepstudio_project", android.content.Context.MODE_PRIVATE)
    }
    val steps = remember {
        mutableStateListOf<Boolean>().apply {
            val saved = preferences.getString("kick_steps", null)
            if (saved != null && saved.length == 16) {
                saved.forEach { add(it == '1') }
            } else {
                addAll(List(16) { it in listOf(0, 4, 8, 12) })
            }
        }
    }

    Surface(modifier = Modifier.fillMaxSize(), color = AppBackground) {
        Column(
            modifier = Modifier.fillMaxSize().padding(horizontal = 18.dp, vertical = 18.dp),
            verticalArrangement = Arrangement.spacedBy(20.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text("CREEPSTUDIO", fontSize = 20.sp, fontWeight = FontWeight.Black, color = Color.White)
                    Text("MOBILE MUSIC WORKSTATION", fontSize = 9.sp, letterSpacing = 2.sp, color = Muted)
                }
                Box(
                    modifier = Modifier
                        .background(Accent.copy(alpha = 0.18f), RoundedCornerShape(10.dp))
                        .clickable {
                            preferences.edit()
                                .putString("kick_steps", steps.joinToString("") { if (it) "1" else "0" })
                                .apply()
                            Toast.makeText(context, "Project saved on this device", Toast.LENGTH_SHORT).show()
                        }
                        .padding(horizontal = 12.dp, vertical = 8.dp)
                ) {
                    Text("SAVE", color = Accent, fontSize = 10.sp, fontWeight = FontWeight.Bold)
                }
            }

            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                ModeChip("PATTERN", selected = true)
                ModeChip("PIANO ROLL")
                ModeChip("MIXER")
            }

            Column(
                modifier = Modifier.fillMaxWidth().background(Panel, RoundedCornerShape(16.dp)).padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth()) {
                    Column {
                        Text("STEP SEQUENCER", fontWeight = FontWeight.Bold, fontSize = 13.sp)
                        Text("PATTERN 01  •  4 BARS", color = Muted, fontSize = 10.sp)
                    }
                    Text("120 BPM", color = Accent, fontWeight = FontWeight.Bold, fontSize = 13.sp)
                }

                Text("KICK", color = Muted, fontSize = 10.sp, fontWeight = FontWeight.Bold)
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(5.dp)) {
                    steps.forEachIndexed { index, enabled ->
                        Box(
                            modifier = Modifier
                                .weight(1f)
                                .height(42.dp)
                                .background(if (enabled) ActiveStep else Color(0xFF30323D), RoundedCornerShape(5.dp))
                                .clickable { steps[index] = !enabled },
                            contentAlignment = Alignment.Center
                        ) {
                            Text("${index + 1}", color = if (enabled) Color.White else Muted, fontSize = 9.sp)
                        }
                    }
                }
                Text("Tap a step to toggle it. More instruments coming soon.", color = Muted, fontSize = 10.sp)
            }

            Column(
                modifier = Modifier.fillMaxWidth().background(Panel, RoundedCornerShape(16.dp)).padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Text("PROJECT", fontSize = 12.sp, fontWeight = FontWeight.Bold)
                ProjectInfo("Tempo", "120 BPM")
                ProjectInfo("Time signature", "4 / 4")
                ProjectInfo("Active pattern", "Pattern 01")
            }

            Spacer(modifier = Modifier.weight(1f))
            Text("CreepStudio  •  Early preview 0.1.0", color = Muted, fontSize = 10.sp, modifier = Modifier.align(Alignment.CenterHorizontally))
        }
    }
}

@Composable
private fun ModeChip(label: String, selected: Boolean = false) {
    Box(
        modifier = Modifier
            .background(if (selected) Accent.copy(alpha = 0.2f) else Panel, RoundedCornerShape(9.dp))
            .padding(horizontal = 12.dp, vertical = 10.dp)
    ) {
        Text(label, color = if (selected) Accent else Muted, fontSize = 9.sp, fontWeight = FontWeight.Bold)
    }
}

@Composable
private fun ProjectInfo(label: String, value: String) {
    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
        Text(label, color = Muted, fontSize = 12.sp)
        Text(value, color = Color.White, fontSize = 12.sp, fontWeight = FontWeight.SemiBold)
    }
}
