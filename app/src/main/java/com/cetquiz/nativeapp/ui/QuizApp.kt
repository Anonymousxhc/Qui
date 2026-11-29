package com.cetquiz.nativeapp.ui

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.cetquiz.nativeapp.model.QuizTest
import com.cetquiz.nativeapp.ui.component.FloatingBottomBar
import com.cetquiz.nativeapp.ui.component.FloatingBottomBarItem

@Composable
fun QuizApp(tests: List<QuizTest>) {
    var tab by remember { mutableIntStateOf(0) }
    var selected by remember { mutableStateOf<QuizTest?>(null) }
    var mode by remember { mutableStateOf("learn") }
    var idx by remember { mutableIntStateOf(0) }
    var answers by remember { mutableStateOf(emptyMap<Int, String>()) }
    var submitted by remember { mutableStateOf(false) }
    var search by remember { mutableStateOf("") }
    var startedAt by remember { mutableLongStateOf(0L) }

    LiquidBackground { backdrop ->
        Box(Modifier.fillMaxSize()) {
            when (tab) {
                0 -> TestListScreen(
                    backdrop = backdrop,
                    tests = tests,
                    search = search,
                    onSearch = { search = it },
                    onOpen = { t ->
                        selected = t
                        idx = 0
                        answers = emptyMap()
                        submitted = false
                        startedAt = System.currentTimeMillis()
                        tab = 1
                    }
                )

                1 -> {
                    val t = selected
                    if (t != null) {
                        QuizScreen(
                            backdrop = backdrop,
                            test = t,
                            mode = mode,
                            idx = idx,
                            answers = answers,
                            onChoose = { i, label -> answers = answers + (i to label) },
                            onNav = { i -> if (i in 0 until t.n) idx = i },
                            onSubmit = {
                                submitted = true
                                tab = 2
                            },
                            onHome = { tab = 0 },
                            onMode = { mode = it }
                        )
                    } else {
                        GlassCard(backdrop = backdrop, modifier = Modifier.fillMaxWidth().padding(16.dp)) {
                        Text("पहले 'टेस्ट' टैब से कोई पेपर चुनें।", fontWeight = FontWeight.SemiBold, color = QuizTheme.colors.onBackground)
                        }
                    }
                }

                2 -> {
                    val t = selected
                    if (t != null && submitted) {
                        ResultScreen(
                            backdrop = backdrop,
                            test = t,
                            answers = answers,
                            elapsed = elapsed(startedAt),
                            onRetry = {
                                answers = emptyMap()
                                idx = 0
                                submitted = false
                                startedAt = System.currentTimeMillis()
                                tab = 1
                            },
                            onHome = { tab = 0 }
                        )
                    } else {
                        GlassCard(backdrop = backdrop, modifier = Modifier.fillMaxWidth().padding(16.dp)) {
                        Text("अभी कोई परिणाम नहीं है — पहले कोई टेस्ट पूरा करें।", color = QuizTheme.colors.onBackground)
                        }
                    }
                }

                3 -> InfoScreen(backdrop, tests.size, tests.sumOf { it.n })
            }

            // Liquid-glass floating tab bar, with the draggable selector pill from
            // the reference implementation.
            Box(
                Modifier
                    .fillMaxWidth()
                    .align(Alignment.BottomCenter)
                    .navigationBarsPadding()
                    .padding(bottom = 16.dp),
                contentAlignment = Alignment.BottomCenter
            ) {
                FloatingBottomBar(
                    selectedIndex = { tab },
                    onSelected = { tab = it },
                    backdrop = backdrop,
                    tabsCount = 4
                ) {
                    FloatingBottomBarItem(onClick = { tab = 0 }) {
                        Text("≡", fontSize = 18.sp, color = QuizTheme.colors.onBackground)
                        Text("टेस्ट", fontSize = 12.sp, color = QuizTheme.colors.onBackground)
                    }
                    FloatingBottomBarItem(onClick = { tab = 1 }) {
                        Text("✎", fontSize = 18.sp, color = QuizTheme.colors.onBackground)
                        Text("क्विज़", fontSize = 12.sp, color = QuizTheme.colors.onBackground)
                    }
                    FloatingBottomBarItem(onClick = { tab = 2 }) {
                        Text("✓", fontSize = 18.sp, color = QuizTheme.colors.onBackground)
                        Text("रिज़ल्ट", fontSize = 12.sp, color = QuizTheme.colors.onBackground)
                    }
                    FloatingBottomBarItem(onClick = { tab = 3 }) {
                        Text("ⓘ", fontSize = 18.sp, color = QuizTheme.colors.onBackground)
                        Text("जानकारी", fontSize = 12.sp, color = QuizTheme.colors.onBackground)
                    }
                }
            }
        }
    }
}

private fun elapsed(start: Long): String {
    if (start == 0L) return "00:00"
    val s = (System.currentTimeMillis() - start) / 1000
    return "${(s / 60).toString().padStart(2, '0')}:${(s % 60).toString().padStart(2, '0')}"
}
