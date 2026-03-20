package com.example.teekids.ui.screens.results

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.teekids.ui.theme.*

fun getBadge(percentage: Int): Pair<String, String> = when {
    percentage >= 90 -> "🥇" to "Gold Scholar"
    percentage >= 70 -> "🥈" to "Silver Scholar"
    percentage >= 50 -> "🥉" to "Bronze Scholar"
    else -> "📚" to "Keep Practicing"
}

@Composable
fun ResultsScreen(
    subjectName: String,
    topicName: String,
    score: Int,
    total: Int,
    grade: Int,
    name: String,
    onHome: () -> Unit,
    onRetry: () -> Unit
) {
    val percentage = if (total > 0) (score * 100) / total else 0
    val correct = score / 10
    val totalQuestions = total / 10
    val headerColor = if (grade == 2) Teal500 else Blue500
    val (badgeEmoji, badgeTitle) = getBadge(percentage)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(modifier = Modifier.height(24.dp))

        // Badge circle
        Box(
            modifier = Modifier
                .size(90.dp)
                .background(Amber100, CircleShape),
            contentAlignment = Alignment.Center
        ) {
            Text(badgeEmoji, fontSize = 44.sp)
        }

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "Quiz complete!",
            fontSize = 22.sp,
            fontWeight = FontWeight.Medium,
            color = Color(0xFF1A1A1A)
        )
        Text(
            text = "$subjectName · $topicName",
            fontSize = 13.sp,
            color = Color(0xFF888888),
            modifier = Modifier.padding(top = 4.dp)
        )

        Spacer(modifier = Modifier.height(28.dp))

        // Stats row
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            StatCard(
                value = "$correct/$totalQuestions",
                label = "Score",
                bgColor = Teal100,
                textColor = Teal800,
                modifier = Modifier.weight(1f)
            )
            StatCard(
                value = "$percentage%",
                label = "Accuracy",
                bgColor = Blue100,
                textColor = Blue800,
                modifier = Modifier.weight(1f)
            )
            StatCard(
                value = "+$score",
                label = "Points",
                bgColor = Amber100,
                textColor = Amber800,
                modifier = Modifier.weight(1f)
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Badge earned
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(14.dp))
                .background(Purple100)
                .padding(14.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text(badgeEmoji, fontSize = 24.sp)
            Column {
                Text(
                    text = badgeTitle,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Medium,
                    color = Purple800
                )
                Text(
                    text = "Badge earned!",
                    fontSize = 12.sp,
                    color = Color(0xFF534AB7)
                )
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        // Encouragement message
        Text(
            text = when {
                percentage >= 90 -> "Outstanding, $name! You're a star! 🌟"
                percentage >= 70 -> "Great job, $name! Keep it up!"
                percentage >= 50 -> "Good effort, $name! Practice makes perfect!"
                else -> "Don't give up, $name! Try again!"
            },
            fontSize = 14.sp,
            color = Color(0xFF555555),
            textAlign = TextAlign.Center,
            modifier = Modifier.padding(horizontal = 8.dp)
        )

        Spacer(modifier = Modifier.weight(1f))

        // Buttons
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(14.dp))
                .background(headerColor)
                .clickable { onHome() }
                .padding(16.dp),
            contentAlignment = Alignment.Center
        ) {
            Text("Back to subjects", color = Color.White, fontWeight = FontWeight.Medium, fontSize = 16.sp)
        }

        Spacer(modifier = Modifier.height(10.dp))

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(14.dp))
                .background(if (grade == 2) Teal100 else Blue100)
                .clickable { onRetry() }
                .padding(16.dp),
            contentAlignment = Alignment.Center
        ) {
            Text(
                "Try again",
                color = if (grade == 2) Teal800 else Blue800,
                fontWeight = FontWeight.Medium,
                fontSize = 16.sp
            )
        }
    }
}

@Composable
fun StatCard(
    value: String,
    label: String,
    bgColor: Color,
    textColor: Color,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .clip(RoundedCornerShape(12.dp))
            .background(bgColor)
            .padding(10.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(value, fontSize = 18.sp, fontWeight = FontWeight.Medium, color = textColor)
        Text(label, fontSize = 10.sp, color = textColor.copy(alpha = 0.7f))
    }
}