package com.cetquiz.nativeapp.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.cetquiz.nativeapp.model.QuizTest
import com.kyant.backdrop.Backdrop

@Composable
fun QuizScreen(
    backdrop: Backdrop,
    test: QuizTest,
    mode: String,
    idx: Int,
    answers: Map<Int, String>,
    onChoose: (Int, String) -> Unit,
    onNav: (Int) -> Unit,
    onSubmit: () -> Unit,
    onHome: () -> Unit,
    onMode: (String) -> Unit
) {
    val c = QuizTheme.colors
    val q = test.questions[idx]
    val chosen = answers[idx]
    val correct = test.answers.getOrNull(idx) ?: "E"

    Column(Modifier.fillMaxSize().padding(horizontal = 16.dp)) {
        Text(
            test.title,
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Bold,
            color = c.onBackground,
            modifier = Modifier.padding(top = 16.dp)
        )
        Text(
            "${test.series} • ${test.n} प्रश्न • +${test.positive} / -${test.negative}",
            style = MaterialTheme.typography.bodySmall,
            color = c.muted
        )

        Row(Modifier.fillMaxWidth().padding(vertical = 8.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            ModeChip("learn", "① तुरंत उत्तर", mode, onMode)
            ModeChip("exam", "② बाद में परिणाम", mode, onMode)
        }

        Text("प्रश्न ${idx + 1} / ${test.n}", fontWeight = FontWeight.Bold, color = c.primary)

        GlassCard(backdrop = backdrop, modifier = Modifier.fillMaxWidth()) {
            Text(q.stem, color = c.onBackground, style = MaterialTheme.typography.bodyLarge)
        }

        Column(Modifier.fillMaxWidth().padding(top = 8.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
            q.options.take(5).forEachIndexed { i, opt ->
                val label = "ABCDE"[i].toString()
                var tint: Color? = null
                if (mode == "learn" && chosen != null) {
                    if (label == correct) tint = c.correct.copy(0.30f)
                    else if (label == chosen) tint = c.wrong.copy(0.30f)
                } else if (chosen == label) {
                    tint = c.primary.copy(0.20f)
                }
                GlassCard(
                    backdrop = backdrop,
                    shape = RoundedCornerShape(14.dp),
                    surfaceColor = tint,
                    onClick = if (mode == "learn" && chosen != null) null else ({ onChoose(idx, label) })
                ) {
                    Row(verticalAlignment = Alignment.Top) {
                        Text("$label)  ", fontWeight = FontWeight.Bold, color = c.primary)
                        Text(opt, color = c.onBackground, style = MaterialTheme.typography.bodyMedium)
                    }
                }
            }
        }

        if (mode == "learn" && chosen != null) {
            val ok = chosen == correct
            Text(
                if (ok) "✓ सही!" else "✗ ग़लत — सही उत्तर $correct है",
                color = if (ok) c.correct else c.wrong,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(top = 8.dp)
            )
        }

        Text("प्रश्न पैलेट", style = MaterialTheme.typography.bodySmall, color = c.muted, modifier = Modifier.padding(top = 10.dp))
        LazyVerticalGrid(
            columns = GridCells.Adaptive(40.dp),
            modifier = Modifier.height(150.dp).fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(5.dp),
            horizontalArrangement = Arrangement.spacedBy(5.dp)
        ) {
            items(test.n) { i ->
                val sel = answers[i]
                val bg = when {
                    i == idx -> c.primary
                    mode == "learn" && sel != null -> if (sel == test.answers[i]) c.correct else c.wrong
                    sel != null -> c.primary.copy(0.55f)
                    else -> c.surfaceContainer
                }
                Button(
                    onClick = { onNav(i) },
                    modifier = Modifier.height(34.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = bg),
                    contentPadding = androidx.compose.foundation.layout.PaddingValues(0.dp)
                ) { Text("${i + 1}", style = MaterialTheme.typography.bodySmall) }
            }
        }

        Row(Modifier.fillMaxWidth().padding(vertical = 8.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            OutlinedButton(onClick = { onNav(idx - 1) }, enabled = idx > 0) { Text("← पिछला") }
            Button(onClick = {
                if (idx < test.n - 1) onNav(idx + 1) else onSubmit()
            }) {
                Text(if (idx < test.n - 1) "अगला →" else "परिणाम देखें ✓")
            }
            OutlinedButton(onClick = onHome) { Text("होम") }
        }
    }
}

@Composable
private fun ModeChip(value: String, label: String, current: String, onMode: (String) -> Unit) {
    val c = QuizTheme.colors
    val on = current == value
    Button(
        onClick = { onMode(value) },
        modifier = Modifier.height(36.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = if (on) c.primary else c.surfaceContainer.copy(0.7f),
            contentColor = if (on) Color.White else c.onBackground
        ),
        contentPadding = androidx.compose.foundation.layout.PaddingValues(10.dp)
    ) { Text(label, style = MaterialTheme.typography.bodySmall) }
}
