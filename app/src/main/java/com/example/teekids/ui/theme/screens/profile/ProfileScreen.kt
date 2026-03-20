package com.example.teekids.ui.screens.profile

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.teekids.ui.theme.*

data class Profile(val name: String, val grade: Int, val emoji: String)

val profiles = listOf(
    Profile("Miriam", 2, "👧"),
    Profile("Stephen", 5, "👦")
)

@Composable
fun ProfileScreen(onProfileSelected: (Profile) -> Unit) {
    var selected by remember { mutableStateOf<Profile?>(null) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Who's learning today?",
            fontSize = 22.sp,
            fontWeight = FontWeight.Medium,
            color = Color(0xFF1A1A1A)
        )
        Spacer(modifier = Modifier.height(32.dp))
        profiles.forEach { profile ->
            val isSelected = selected == profile
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 6.dp)
                    .clip(RoundedCornerShape(16.dp))
                    .border(
                        width = if (isSelected) 2.dp else 0.5.dp,
                        color = if (isSelected) Teal500 else Color(0xFFDDDDDD),
                        shape = RoundedCornerShape(16.dp)
                    )
                    .clickable { selected = profile }
                    .padding(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .size(52.dp)
                        .background(
                            if (profile.grade == 2) Teal100 else Blue100,
                            CircleShape
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Text(profile.emoji, fontSize = 26.sp)
                }
                Spacer(modifier = Modifier.width(16.dp))
                Column {
                    Text(
                        text = profile.name,
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Medium,
                        color = if (isSelected) Teal800 else Color(0xFF1A1A1A)
                    )
                    Text(
                        text = "Grade ${profile.grade}",
                        fontSize = 13.sp,
                        color = if (isSelected) Teal500 else Color(0xFF888888)
                    )
                }
            }
        }
        Spacer(modifier = Modifier.height(24.dp))
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(14.dp))
                .background(if (selected != null) Teal500 else Color(0xFFCCCCCC))
                .clickable(enabled = selected != null) { selected?.let { onProfileSelected(it) } }
                .padding(16.dp),
            contentAlignment = Alignment.Center
        ) {
            Text("Start Learning", color = Color.White, fontWeight = FontWeight.Medium, fontSize = 16.sp)
        }
    }
}