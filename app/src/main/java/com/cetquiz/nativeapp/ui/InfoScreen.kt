package com.cetquiz.nativeapp.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.kyant.backdrop.Backdrop

@Composable
fun InfoScreen(backdrop: Backdrop, testCount: Int, questionCount: Int) {
    val c = QuizTheme.colors
    Column(Modifier.fillMaxSize().padding(16.dp)) {
        GlassCard(backdrop = backdrop, modifier = Modifier.fillMaxWidth()) {
            Text("जानकारी", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold, color = c.primary)
            Text(
                "राजस्थान CET ऑफ़लाइन क्विज़ — $testCount टेस्ट, $questionCount प्रश्न। सभी पेपर और हाई-वेटेज नोट्स के टेस्ट इसमें शामिल हैं।",
                style = MaterialTheme.typography.bodyMedium,
                color = c.onBackground,
                modifier = Modifier.padding(top = 6.dp)
            )
            Text(
                "मोड ①: उत्तर चुनते ही सही/ग़लत दिखता है।\nमोड ②: पूरे टेस्ट के बाद परिणाम और अंक। अंक हर पेपर की अपनी (+) और (−) योजना से निकाले जाते हैं।",
                style = MaterialTheme.typography.bodySmall,
                color = c.muted,
                modifier = Modifier.padding(top = 8.dp)
            )
        }
        GlassCard(
            backdrop = backdrop,
            modifier = Modifier.fillMaxWidth().padding(top = 12.dp),
            onClick = { QuizTheme.isLight = !QuizTheme.isLight }
        ) {
            Text(
                "थीम: ${if (QuizTheme.isLight) "लाइट (ग्लास)" else "डार्क (ग्लास)"}",
                fontWeight = FontWeight.SemiBold,
                color = c.onBackground
            )
            Text("बदलने के लिए टैप करें", style = MaterialTheme.typography.bodySmall, color = c.muted)
        }
        GlassCard(
            backdrop = backdrop,
            modifier = Modifier.fillMaxWidth().padding(top = 12.dp),
            onClick = { QuizTheme.refractionEnabled = !QuizTheme.refractionEnabled }
        ) {
            Text(
                "रिफ्रक्शन (प्रयोगात्मक): ${if (QuizTheme.refractionEnabled) "चालू" else "बंद"}",
                fontWeight = FontWeight.SemiBold,
                color = QuizTheme.colors.onBackground
            )
            Text(
                "कुछ फ़ोनों पर यह GPU क्रैश कर सकता है — चालू केवल तभी करें जब ऐप स्थिर चले।",
                style = MaterialTheme.typography.bodySmall,
                color = QuizTheme.colors.muted
            )
        }
        Button(
            onClick = { QuizTheme.isLight = true },
            modifier = Modifier.padding(top = 12.dp)
        ) { Text("लाइट थीम पर रीसेट") }
    }
}
