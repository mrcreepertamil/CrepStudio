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
import androidx.compose.foundation.layout.weight
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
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
private val PianoRows = listOf("C5", "B4", "A4", "G4", "F4", "E4", "D4", "C4")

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
    val pianoNotes = remember {
        mutableStateListOf<Boolean>().apply {
            val saved = preferences.getString("piano_notes", null)
            if (saved != null && saved.length == 128) {
                saved.forEach { add(it == '1') }
            } else {
                addAll(List(128) { false })
            }
        }
    }
    var selectedMode by remember { mutableStateOf("PATTERN") }

    Surface(modifier = Modifier.fillMaxSize(), color = AppBackground) {
        Column(
            modifier = Modifier.fillMaxSize().verticalScroll(rememberScrollState())
                .padding(horizontal = 18.dp, vertical = 18.dp),
            verticalArrangement = Arrangement.spacedBy(20.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text("CREPSTUDIO", fontSize = 20.sp, fontWeight = FontWeight.Black, color = Color.White)
                    Text("MOBILE MUSIC WORKSTATION", fontSize = 9.sp, letterSpacing = 2.sp, color = Muted)
                }
                Box(
                    modifier = Modifier
                        .background(Accent.copy(alpha = 0.18f), RoundedCornerShape(10.dp))
                        .clickable {
                            preferences.edit()
                                .putString("kick_steps", steps.joinToString("") { if (it) "1" else "0" })
                                .putString("piano_notes", pianoNotes.joinToString("") { if (it) "1" else "0" })
                                .apply()
                            Toast.makeText(context, "Project saved on this device", Toast.LENGTH_SHORT).show()
                        }
                        .padding(horizontal = 12.dp, vertical = 8.dp)
                ) {
                    Text("SAVE", color = Accent, fontSize = 10.sp, fontWeight = FontWeight.Bold)
                }
            }

            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                ModeChip("PATTERN", selectedMode == "PATTERN") { selectedMode = "PATTERN" }
                ModeChip("PIANO ROLL", selectedMode == "PIANO ROLL") { selectedMode = "PIANO ROLL" }
                ModeChip("MIXER", selectedMode == "MIXER") { selectedMode = "MIXER" }
            }

            if (selectedMode == "PIANO ROLL") {
                PianoRoll(pianoNotes)
            } else if (selectedMode == "PATTERN") {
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
                                modifier = Modifier.weight(1f).height(42.dp)
                                    .background(if (enabled) ActiveStep else Color(0xFF30323D), RoundedCornerShape(5.dp))
                                    .clickable { steps[index] = !enabled },
                                contentAlignment = Alignment.Center
                            ) {
                                Text("${index + 1}", color = if (enabled) Color.White else Muted, fontSize = 9.sp)
                            }
                        }
                    }
                    Text("Tap a step to toggle it.", color = Muted, fontSize = 10.sp)
                }
            } else {
                Column(
                    modifier = Modifier.fillMaxWidth().background(Panel, RoundedCornerShape(16.dp)).padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text("MIXER", fontSize = 13.sp, fontWeight = FontWeight.Bold)
                    Text("Mixer controls are coming soon.", color = Muted, fontSize = 11.sp)
                }
            }

            Column(
                modifier = Modifier.fillMaxWidth().background(Panel, RoundedCornerShape(16.dp)).padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Text("PROJECT", fontSize = 12.sp, fontWeight = FontWeight.Bold)
                ProjectInfo("Tempo", "120 BPM")
                ProjectInfo("Time signature", "4 / 4")
                ProjectInfo("Active view", selectedMode)
            }

            Spacer(modifier = Modifier.height(4.dp))
            Text("CrepStudio  •  Early preview 0.2.0", color = Muted, fontSize = 10.sp, modifier = Modifier.align(Alignment.CenterHorizontally))
        }
    }
}

@Composable
private fun PianoRoll(notes: MutableList<Boolean>) {
    Column(
        modifier = Modifier.fillMaxWidth().background(Panel, RoundedCornerShape(16.dp)).padding(12.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Column {
            Text("PIANO ROLL", fontWeight = FontWeight.Bold, fontSize = 13.sp)
            Text("8 notes • 16 steps • Tap cells to add or remove notes", color = Muted, fontSize = 10.sp)
        }
        PianoRows.forEachIndexed { rowIndex, note ->
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(4.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(note, color = Color.White, fontSize = 9.sp, fontWeight = FontWeight.Bold, modifier = Modifier.weight(1.15f))
                repeat(16) { step ->
                    val noteIndex = rowIndex * 16 + step
                    Box(
                        modifier = Modifier.weight(1f).height(30.dp)
                            .background(
                                if (notes[noteIndex]) ActiveStep else if (step % 4 == 0) Color(0xFF3A3C49) else Color(0xFF292B35),
                                RoundedCornerShape(3.dp)
                            )
                            .clickable { notes[noteIndex] = !notes[noteIndex] }
                    )
                }
            }
        }
        Text("Notes are saved with the SAVE button. Audio playback is not implemented yet.", color = Muted, fontSize = 10.sp)
    }
}

@Composable
private fun ModeChip(label: String, selected: Boolean, onClick: () -> Unit) {
    Box(
        modifier = Modifier
            .background(if (selected) Accent.copy(alpha = 0.2f) else Panel, RoundedCornerShape(9.dp))
            .clickable(onClick = onClick)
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
