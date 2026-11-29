package com.cetquiz.nativeapp.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.cetquiz.nativeapp.model.QuizTest
import com.kyant.backdrop.Backdrop

@Composable
fun ResultScreen(
    backdrop: Backdrop,
    test: QuizTest,
    answers: Map<Int, String>,
    elapsed: String,
    onRetry: () -> Unit,
    onHome: () -> Unit
) {
    val c = QuizTheme.colors
    var correct = 0
    var wrong = 0
    var skipped = 0
    for (i in 0 until test.n) {
        val a = answers[i]
        if (a == null || a == "E") skipped++
        else if (a == test.answers.getOrNull(i)) correct++
        else wrong++
    }
    val marks = correct * test.positive - wrong * test.negative

    Column(Modifier.fillMaxSize().padding(horizontal = 16.dp)) {
        GlassCard(backdrop = backdrop, modifier = Modifier.fillMaxWidth()) {
            Text("परिणाम — ${test.title}", fontWeight = FontWeight.Bold, color = c.onBackground)
            Text("सही $correct • ग़लत $wrong • छोड़े $skipped • समय $elapsed", color = c.muted, style = MaterialTheme.typography.bodySmall)
            Text(
                "${fmtNum(marks)} अंक",
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold,
                color = c.primary,
                modifier = Modifier.padding(top = 6.dp)
            )
            Text(
                "अंक = सही × ${test.positive} − ग़लत × ${test.negative}",
                style = MaterialTheme.typography.bodySmall,
                color = c.muted
            )
            Row(Modifier.fillMaxWidth().padding(top = 10.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Button(onClick = onRetry) { Text("पुनः शुरू") }
                OutlinedButton(onClick = onHome) { Text("होम") }
            }
        }

        LazyColumn(
            modifier = Modifier.fillMaxSize().padding(top = 10.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            itemsIndexed(test.questions.take(test.n)) { i, q ->
                val chosen = answers[i]
                val ans = test.answers.getOrNull(i) ?: "E"
                GlassCard(backdrop = backdrop, modifier = Modifier.fillMaxWidth()) {
                    Text("${i + 1}. ${q.stem}", color = c.onBackground, style = MaterialTheme.typography.bodyMedium)
                    q.options.take(5).forEachIndexed { j, opt ->
                        val label = "ABCDE"[j].toString()
                        val color = when (label) {
                            ans -> c.correct
                            chosen -> c.wrong
                            else -> c.muted
                        }
                        Text(
                            "$label) $opt",
                            color = color,
                            style = MaterialTheme.typography.bodySmall,
                            modifier = Modifier.padding(start = 8.dp)
                        )
                    }
                    Text(
                        "आपका: ${chosen ?: "—"} • सही: $ans",
                        style = MaterialTheme.typography.bodySmall,
                        color = c.muted
                    )
                }
            }
        }
    }
}

private fun fmtNum(v: Double): String = if (v == v.toLong().toDouble()) v.toLong().toString() else String.format("%.2f", v)
