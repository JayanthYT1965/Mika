package com.wangzan101.mika.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.wangzan101.mika.settings.NoraOwnerProfile

@Composable
fun NoraOnboardingScreen(
    onComplete: (NoraOwnerProfile) -> Unit
) {
    var name by remember { mutableStateOf("") }
    var location by remember { mutableStateOf("") }
    var role by remember { mutableStateOf("") }
    var age by remember { mutableStateOf("") }
    var weight by remember { mutableStateOf("") }
    var height by remember { mutableStateOf("") }
    var tone by remember { mutableStateOf("Warm") }
    var autonomy by remember { mutableStateOf("Ask") }

    val cream = Color(0xFFFFF8F0)
    val espresso = Color(0xFF2D2621)
    val muted = Color(0xFF7A6E65)
    val marigold = Color(0xFFFFB703)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(cream)
            .verticalScroll(rememberScrollState())
            .padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(Modifier.height(16.dp))
        NoraOwlMascot(mood = NoraMascotMood.CELEBRATE, size = 122.dp)
        Text("Welcome to NORA", fontSize = 26.sp, fontWeight = FontWeight.ExtraBold, color = espresso)
        Text(
            "Private, warm, and all yours — saved only on this device.",
            fontSize = 13.sp,
            color = muted
        )
        Spacer(Modifier.height(16.dp))

        Surface(
            shape = RoundedCornerShape(24.dp),
            color = Color.White,
            shadowElevation = 2.dp,
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                OutlinedTextField(value = name, onValueChange = { name = it }, label = { Text("Your name") }, modifier = Modifier.fillMaxWidth(), singleLine = true)
                OutlinedTextField(value = location, onValueChange = { location = it }, label = { Text("City / location") }, modifier = Modifier.fillMaxWidth(), singleLine = true)
                OutlinedTextField(value = role, onValueChange = { role = it }, label = { Text("Role or job") }, modifier = Modifier.fillMaxWidth(), singleLine = true)
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.fillMaxWidth()) {
                    OutlinedTextField(value = age, onValueChange = { age = it }, label = { Text("Age") }, modifier = Modifier.weight(1f), singleLine = true)
                    OutlinedTextField(value = weight, onValueChange = { weight = it }, label = { Text("Weight") }, modifier = Modifier.weight(1f), singleLine = true)
                    OutlinedTextField(value = height, onValueChange = { height = it }, label = { Text("Height") }, modifier = Modifier.weight(1f), singleLine = true)
                }

                Text("Greeting tone", fontWeight = FontWeight.Bold, fontSize = 13.sp, color = muted)
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    listOf("Warm", "Crisp").forEach { option ->
                        FilterChip(selected = tone == option, onClick = { tone = option }, label = { Text(option) })
                    }
                }

                Text("Default autonomy mode", fontWeight = FontWeight.Bold, fontSize = 13.sp, color = muted)
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    FilterChip(selected = autonomy == "Ask", onClick = { autonomy = "Ask" }, label = { Text("Ask first (Safe)") })
                    FilterChip(selected = autonomy == "Autonomous", onClick = { autonomy = "Autonomous" }, label = { Text("Autonomous") })
                }

                Spacer(Modifier.height(4.dp))
                Button(
                    enabled = name.trim().isNotEmpty(),
                    onClick = {
                        onComplete(
                            NoraOwnerProfile(
                                onboarded = true,
                                name = name.trim(),
                                location = location.trim(),
                                role = role.trim(),
                                age = age.trim(),
                                weight = weight.trim(),
                                height = height.trim(),
                                greetingTone = tone,
                                autonomyMode = autonomy
                            )
                        )
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = marigold, contentColor = espresso),
                    shape = RoundedCornerShape(999.dp),
                    modifier = Modifier.fillMaxWidth().height(50.dp)
                ) {
                    Text("Start with NORA", fontWeight = FontWeight.ExtraBold, fontSize = 15.sp)
                }
            }
        }
    }
}
