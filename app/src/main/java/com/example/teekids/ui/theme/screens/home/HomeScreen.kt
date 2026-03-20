package com.example.teekids.ui.screens.home

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.teekids.ui.theme.*

data class Subject(
    val name: String,
    val emoji: String,
    val topicCount: Int,
    val bgColor: Color,
    val textColor: Color,
    val subTextColor: Color
)

fun getSubjects(grade: Int): List<Subject> = if (grade == 2) listOf(
    Subject("Maths", "🔢", 12, Teal100, Teal800, Color(0xFF0F6E56)),
    Subject("English", "📖", 10, Blue100, Blue800, Color(0xFF185FA5)),
    Subject("Environ.", "🌿", 8, Amber100, Amber800, Color(0xFF854F0B)),
    Subject("Kiswahili", "🗣️", 9, Pink100, Pink800, Color(0xFF993556)),
    Subject("Creative Arts", "🎨", 6, Coral100, Coral800, Color(0xFF712B13)),
    Subject("Religion", "✝️", 5, Purple100, Purple800, Color(0xFF534AB7))
) else listOf(
    Subject("Maths", "🔢", 18, Teal100, Teal800, Color(0xFF0F6E56)),
    Subject("English", "📖", 15, Blue100, Blue800, Color(0xFF185FA5)),
    Subject("Science", "🔬", 14, Amber100, Amber800, Color(0xFF854F0B)),
    Subject("Kiswahili", "🗣️", 12, Pink100, Pink800, Color(0xFF993556)),
    Subject("Social St.", "🌍", 11, Purple100, Purple800, Color(0xFF534AB7)),
    Subject("Creative Arts", "🎨", 8, Coral100, Coral800, Color(0xFF712B13))
)

@Composable
fun HomeScreen(grade: Int, name: String, onSubjectClick: (Subject) -> Unit) {
    val subjects = getSubjects(grade)
    val headerColor = if (grade == 2) Teal500 else Blue500

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
    ) {
        // Header
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(headerColor)
                .padding(16.dp)
        ) {
            Column {
                Text("Hello, $name!", fontSize = 13.sp, color = Color.White.copy(alpha = 0.8f))
                Text("Grade $grade subjects", fontSize = 18.sp, fontWeight = FontWeight.Medium, color = Color.White)
            }
        }

        // Subject grid
        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            contentPadding = PaddingValues(12.dp),
            horizontalArrangement = Arrangement.spacedBy(10.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp),
            modifier = Modifier.weight(1f)
        ) {
            items(subjects) { subject ->
                SubjectCard(subject = subject, onClick = { onSubjectClick(subject) })
            }
        }

        // Streak bar
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp)
                .clip(RoundedCornerShape(12.dp))
                .background(Color(0xFFF5F5F5))
                .padding(12.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("Today's streak", fontSize = 12.sp, color = Color(0xFF888888))
            Text("🔥 3 days", fontSize = 13.sp, fontWeight = FontWeight.Medium, color = headerColor)
        }
    }
}

@Composable
fun SubjectCard(subject: Subject, onClick: () -> Unit) {
    Column(
        modifier = Modifier
            .clip(RoundedCornerShape(14.dp))
            .background(subject.bgColor)
            .clickable { onClick() }
            .padding(14.dp),
        verticalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        Text(subject.emoji, fontSize = 22.sp)
        Text(subject.name, fontSize = 13.sp, fontWeight = FontWeight.Medium, color = subject.textColor)
        Text("${subject.topicCount} topics", fontSize = 11.sp, color = subject.subTextColor)
    }
}