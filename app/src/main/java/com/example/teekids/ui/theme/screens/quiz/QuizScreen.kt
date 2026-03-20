package com.example.teekids.ui.screens.quiz

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.teekids.ui.theme.*

data class Question(
    val text: String,
    val options: List<String>,
    val correctIndex: Int
)

fun getQuestions(subjectName: String, topicTitle: String): List<Question> = when (subjectName) {
    "Maths" -> listOf(
        Question("What is 7 + 5?", listOf("10", "12", "14", "11"), 1),
        Question("What is 15 - 8?", listOf("6", "8", "7", "9"), 2),
        Question("What is 3 × 4?", listOf("10", "14", "12", "8"), 2),
        Question("What is 20 ÷ 4?", listOf("4", "6", "5", "8"), 2),
        Question("What is 9 + 13?", listOf("21", "22", "23", "20"), 1)
    )
    "English" -> listOf(
        Question("Which word is a noun?", listOf("Run", "Happy", "Book", "Quickly"), 2),
        Question("What is the plural of 'child'?", listOf("Childs", "Childes", "Children", "Childrens"), 2),
        Question("Which sentence is correct?", listOf("She go to school", "She goes to school", "She going to school", "She gone to school"), 1),
        Question("What does 'enormous' mean?", listOf("Tiny", "Very large", "Colorful", "Quiet"), 1),
        Question("Which is a verb?", listOf("Beautiful", "Slowly", "Jump", "Table"), 2)
    )
    "Science" -> listOf(
        Question("What do plants need to make food?", listOf("Moonlight", "Sunlight", "Darkness", "Wind"), 1),
        Question("What state of matter is ice?", listOf("Gas", "Liquid", "Solid", "Plasma"), 2),
        Question("Which organ pumps blood?", listOf("Lungs", "Brain", "Heart", "Liver"), 2),
        Question("What gas do plants absorb?", listOf("Oxygen", "Nitrogen", "Carbon dioxide", "Hydrogen"), 2),
        Question("How many legs does an insect have?", listOf("4", "8", "6", "10"), 2)
    )
    "Kiswahili" -> listOf(
        Question("'Habari' inamaanisha nini?", listOf("Kwaheri", "News/How are you", "Asante", "Tafadhali"), 1),
        Question("Nambari 5 kwa Kiswahili ni?", listOf("Nne", "Sita", "Tano", "Tatu"), 2),
        Question("'Mto' inamaanisha nini?", listOf("Mountain", "River", "Lake", "Sea"), 1),
        Question("Jinsi ya kusema 'Thank you' kwa Kiswahili?", listOf("Karibu", "Pole", "Asante", "Samahani"), 2),
        Question("'Nyumba' inamaanisha nini?", listOf("School", "Market", "House", "Hospital"), 2)
    )
    else -> listOf(
        Question("What is the capital of Kenya?", listOf("Mombasa", "Kisumu", "Nairobi", "Nakuru"), 2),
        Question("How many counties are in Kenya?", listOf("42", "47", "45", "50"), 1),
        Question("Which is the largest lake in Kenya?", listOf("Lake Baringo", "Lake Naivasha", "Lake Victoria", "Lake Turkana"), 2),
        Question("What is Kenya's currency?", listOf("Dollar", "Shilling", "Pound", "Euro"), 1),
        Question("When did Kenya gain independence?", listOf("1960", "1964", "1963", "1965"), 2)
    )
}

@Composable
fun QuizScreen(
    subjectName: String,
    topic: String,
    grade: Int,
    name: String,
    onBack: () -> Unit,
    onFinished: (score: Int, total: Int) -> Unit,
    viewModel: QuizViewModel = hiltViewModel()
) {
    val questions = remember { getQuestions(subjectName, topic) }
    var currentIndex by remember { mutableStateOf(0) }
    var selectedOption by remember { mutableStateOf<Int?>(null) }
    var answered by remember { mutableStateOf(false) }
    var score by remember { mutableStateOf(0) }

    val headerColor = if (grade == 2) Teal500 else Blue500
    val question = questions[currentIndex]
    val progress = (currentIndex + 1).toFloat() / questions.size.toFloat()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
            .padding(16.dp)
    ) {
        // Top bar
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
            modifier = Modifier.fillMaxWidth()
        ) {
            Icon(
                imageVector = Icons.Default.ArrowBack,
                contentDescription = "Back",
                tint = Color(0xFF888888),
                modifier = Modifier.size(24.dp).clickable { onBack() }
            )
            Text(
                text = "$subjectName · Q ${currentIndex + 1}/${questions.size}",
                fontSize = 13.sp,
                color = Color(0xFF888888)
            )
            Box(
                modifier = Modifier
                    .clip(RoundedCornerShape(20.dp))
                    .background(if (grade == 2) Teal100 else Blue100)
                    .padding(horizontal = 10.dp, vertical = 4.dp)
            ) {
                Text(
                    text = "⭐ $score pts",
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Medium,
                    color = if (grade == 2) Teal800 else Blue800
                )
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        // Progress bar
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(6.dp)
                .clip(RoundedCornerShape(6.dp))
                .background(Color(0xFFF0F0F0))
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth(progress)
                    .height(6.dp)
                    .clip(RoundedCornerShape(6.dp))
                    .background(headerColor)
            )
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Question
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(16.dp))
                .background(if (grade == 2) Teal100 else Blue100)
                .padding(20.dp),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = question.text,
                fontSize = 16.sp,
                fontWeight = FontWeight.Medium,
                color = if (grade == 2) Teal800 else Blue800,
                textAlign = TextAlign.Center
            )
        }

        Spacer(modifier = Modifier.height(20.dp))

        // Options
        question.options.forEachIndexed { index, option ->
            val isSelected = selectedOption == index
            val isCorrect = index == question.correctIndex
            val borderColor = when {
                !answered -> if (isSelected) headerColor else Color(0xFFDDDDDD)
                isCorrect -> Color(0xFF00B86B)
                isSelected -> Color(0xFFE24B4A)
                else -> Color(0xFFDDDDDD)
            }
            val bgColor = when {
                !answered -> if (isSelected) (if (grade == 2) Teal100 else Blue100) else Color.White
                isCorrect -> Color(0xFFE6FAF0)
                isSelected -> Color(0xFFFCEBEB)
                else -> Color.White
            }

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 5.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(bgColor)
                    .border(
                        width = if (isSelected || (answered && isCorrect)) 2.dp else 0.5.dp,
                        color = borderColor,
                        shape = RoundedCornerShape(12.dp)
                    )
                    .clickable(enabled = !answered) {
                        selectedOption = index
                        answered = true
                        if (index == question.correctIndex) score += 10
                    }
                    .padding(14.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = option,
                    fontSize = 14.sp,
                    color = when {
                        !answered -> Color(0xFF1A1A1A)
                        isCorrect -> Color(0xFF0F6E56)
                        isSelected -> Color(0xFFA32D2D)
                        else -> Color(0xFF888888)
                    }
                )
            }
        }

        Spacer(modifier = Modifier.weight(1f))

        // Next button
        if (answered) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(14.dp))
                    .background(headerColor)
                    .clickable {
                        if (currentIndex < questions.size - 1) {
                            currentIndex++
                            selectedOption = null
                            answered = false
                        } else {
                            viewModel.saveResult(name, grade, subjectName, topic, score, questions.size * 10)
                            onFinished(score, questions.size * 10)
                        }
                    }
                    .padding(16.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = if (currentIndex < questions.size - 1) "Next question" else "See results",
                    color = Color.White,
                    fontWeight = FontWeight.Medium,
                    fontSize = 16.sp
                )
            }
        }
    }
}