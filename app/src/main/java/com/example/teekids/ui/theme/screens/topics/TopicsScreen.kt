package com.example.teekids.ui.screens.topics

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.teekids.ui.theme.*

data class Topic(
    val id: Int,
    val title: String,
    val lessonCount: Int,
    val status: TopicStatus
)

enum class TopicStatus { DONE, ACTIVE, LOCKED }

fun getTopics(subjectName: String): List<Topic> = when (subjectName) {
    "Maths" -> listOf(
        Topic(1, "Counting numbers", 4, TopicStatus.DONE),
        Topic(2, "Addition", 5, TopicStatus.ACTIVE),
        Topic(3, "Subtraction", 5, TopicStatus.LOCKED),
        Topic(4, "Multiplication", 6, TopicStatus.LOCKED),
        Topic(5, "Division", 6, TopicStatus.LOCKED),
        Topic(6, "Fractions", 4, TopicStatus.LOCKED)
    )
    "English" -> listOf(
        Topic(1, "Alphabet & phonics", 4, TopicStatus.DONE),
        Topic(2, "Reading & comprehension", 5, TopicStatus.ACTIVE),
        Topic(3, "Vocabulary", 4, TopicStatus.LOCKED),
        Topic(4, "Grammar", 5, TopicStatus.LOCKED),
        Topic(5, "Writing sentences", 4, TopicStatus.LOCKED)
    )
    "Science" -> listOf(
        Topic(1, "Living things", 5, TopicStatus.DONE),
        Topic(2, "Matter & materials", 4, TopicStatus.ACTIVE),
        Topic(3, "Energy & forces", 6, TopicStatus.LOCKED),
        Topic(4, "The environment", 5, TopicStatus.LOCKED),
        Topic(5, "Human body", 4, TopicStatus.LOCKED)
    )
    "Kiswahili" -> listOf(
        Topic(1, "Herufi za Kiswahili", 4, TopicStatus.DONE),
        Topic(2, "Maneno ya kila siku", 5, TopicStatus.ACTIVE),
        Topic(3, "Sentensi rahisi", 4, TopicStatus.LOCKED),
        Topic(4, "Mashairi", 3, TopicStatus.LOCKED)
    )
    "Social St." -> listOf(
        Topic(1, "Our community", 4, TopicStatus.DONE),
        Topic(2, "Kenya's geography", 5, TopicStatus.ACTIVE),
        Topic(3, "Our government", 4, TopicStatus.LOCKED),
        Topic(4, "African history", 5, TopicStatus.LOCKED)
    )
    "Environ." -> listOf(
        Topic(1, "Plants around us", 4, TopicStatus.DONE),
        Topic(2, "Animals around us", 4, TopicStatus.ACTIVE),
        Topic(3, "Weather & seasons", 3, TopicStatus.LOCKED),
        Topic(4, "Taking care of nature", 4, TopicStatus.LOCKED)
    )
    else -> listOf(
        Topic(1, "Introduction", 3, TopicStatus.ACTIVE),
        Topic(2, "Basic concepts", 4, TopicStatus.LOCKED),
        Topic(3, "Practice", 3, TopicStatus.LOCKED)
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TopicsScreen(
    subjectName: String,
    grade: Int,
    onBack: () -> Unit,
    onTopicClick: (Topic) -> Unit
) {
    val topics = getTopics(subjectName)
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
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    imageVector = Icons.Default.ArrowBack,
                    contentDescription = "Back",
                    tint = Color.White,
                    modifier = Modifier
                        .size(24.dp)
                        .clickable { onBack() }
                )
                Spacer(modifier = Modifier.width(12.dp))
                Column {
                    Text(subjectName, fontSize = 18.sp, fontWeight = FontWeight.Medium, color = Color.White)
                    Text("Choose a topic", fontSize = 12.sp, color = Color.White.copy(alpha = 0.8f))
                }
            }
        }

        // Topics list
        LazyColumn(
            contentPadding = PaddingValues(12.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            items(topics) { topic ->
                TopicCard(topic = topic, grade = grade, onClick = {
                    if (topic.status != TopicStatus.LOCKED) onTopicClick(topic)
                })
            }
        }
    }
}

@Composable
fun TopicCard(topic: Topic, grade: Int, onClick: () -> Unit) {
    val headerColor = if (grade == 2) Teal500 else Blue500
    val isActive = topic.status == TopicStatus.ACTIVE
    val isDone = topic.status == TopicStatus.DONE
    val isLocked = topic.status == TopicStatus.LOCKED

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp))
            .background(if (isActive) (if (grade == 2) Teal100 else Blue100) else Color.White)
            .then(
                if (isActive) Modifier
                else Modifier
            )
            .clickable(enabled = !isLocked) { onClick() }
            .padding(14.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = topic.title,
                fontSize = 14.sp,
                fontWeight = FontWeight.Medium,
                color = when {
                    isActive -> if (grade == 2) Teal800 else Blue800
                    isLocked -> Color(0xFFAAAAAA)
                    else -> Color(0xFF1A1A1A)
                }
            )
            Text(
                text = "${topic.lessonCount} lessons · Quiz",
                fontSize = 11.sp,
                color = when {
                    isActive -> if (grade == 2) Teal500 else Blue500
                    isLocked -> Color(0xFFCCCCCC)
                    else -> Color(0xFF888888)
                }
            )
        }

        // Status badge
        Box(
            modifier = Modifier
                .clip(RoundedCornerShape(20.dp))
                .background(
                    when {
                        isDone -> Teal100
                        isActive -> headerColor
                        else -> Color(0xFFF0F0F0)
                    }
                )
                .padding(horizontal = 10.dp, vertical = 4.dp)
        ) {
            Text(
                text = when {
                    isDone -> "Done"
                    isActive -> "Active"
                    else -> "Locked"
                },
                fontSize = 11.sp,
                color = when {
                    isDone -> Teal800
                    isActive -> Color.White
                    else -> Color(0xFFAAAAAA)
                }
            )
        }
    }
}