package com.cetquiz.nativeapp.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.cetquiz.nativeapp.model.QuizTest
import com.kyant.backdrop.Backdrop

@Composable
fun TestListScreen(
    backdrop: Backdrop,
    tests: List<QuizTest>,
    search: String,
    onSearch: (String) -> Unit,
    onOpen: (QuizTest) -> Unit
) {
    val c = QuizTheme.colors
    val q = search.trim().lowercase()
    val filtered = if (q.isEmpty()) tests else tests.filter {
        it.title.lowercase().contains(q) || it.series.lowercase().contains(q)
    }
    val groups = LinkedHashMap<String, List<QuizTest>>()
    filtered.forEach { groups.getOrPut(it.series) { emptyList() } }
    val grouped = filtered.groupBy { it.series }

    Column(Modifier.fillMaxSize().padding(horizontal = 16.dp)) {
        Text(
            "राजस्थान CET — ऑनलाइन टेस्ट",
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.Bold,
            color = c.primary,
            modifier = Modifier.padding(top = 18.dp, bottom = 4.dp)
        )
        Text(
            "कुल ${tests.size} टेस्ट • ${tests.sumOf { it.n }} प्रश्न",
            style = MaterialTheme.typography.bodySmall,
            color = c.muted
        )
        OutlinedTextField(
            value = search,
            onValueChange = onSearch,
            modifier = Modifier.fillMaxWidth().padding(vertical = 10.dp),
            singleLine = true,
            shape = RoundedCornerShape(16.dp),
            placeholder = { Text("टेस्ट खोजें… (जैसे रीजनिंग, 2101, PYQ)") }
        )
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(bottom = 96.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            grouped.forEach { (series, list) ->
                item(key = "h_$series") {
                    Row(
                        Modifier.fillMaxWidth().padding(top = 8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            series,
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = c.primary
                        )
                        Text("  (${list.size})", color = c.muted, style = MaterialTheme.typography.bodySmall)
                    }
                }
                items(list, key = { "t_${it.id}" }) { test ->
                    GlassCard(backdrop = backdrop, onClick = { onOpen(test) }) {
                        Text(test.title, fontWeight = FontWeight.SemiBold, color = c.onBackground)
                        Text(
                            "${test.n} प्रश्न • ${test.time ?: "—"} मिनट • +${fmt(test.positive)}${if (test.negative > 0) " / -" + fmt(test.negative) else ""}",
                            style = MaterialTheme.typography.bodySmall,
                            color = c.muted
                        )
                    }
                }
            }
        }
    }
}

private fun fmt(v: Double): String = if (v == v.toLong().toDouble()) v.toLong().toString() else v.toString()
