package com.cetquiz.nativeapp.data

import android.content.Context
import com.cetquiz.nativeapp.model.Question
import com.cetquiz.nativeapp.model.QuizTest
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import org.json.JSONArray

object QuizRepository {
    suspend fun load(context: Context): List<QuizTest> = withContext(Dispatchers.IO) {
        val json = context.assets.open("quiz_data.json").bufferedReader().use { it.readText() }
        val root = JSONArray(json)
        val result = ArrayList<QuizTest>(root.length())
        for (i in 0 until root.length()) {
            val o = root.getJSONObject(i)
            val qa = o.getJSONArray("q")
            val questions = ArrayList<Question>(qa.length())
            for (j in 0 until qa.length()) {
                val pair = qa.getJSONArray(j)
                val opts = pair.getJSONArray(1)
                questions += Question(
                    stem = pair.getString(0),
                    options = List(opts.length()) { k -> opts.getString(k) }
                )
            }
            val aa = o.getJSONArray("a")
            val answers = List(aa.length()) { k -> aa.getString(k) }
            result += QuizTest(
                id = o.getString("id"),
                series = o.getString("series"),
                title = o.getString("title"),
                n = o.optInt("n", questions.size),
                time = o.optString("time", "").ifEmpty { null },
                positive = o.optDouble("positive", 1.0),
                negative = o.optDouble("negative", 0.0),
                questions = questions,
                answers = answers
            )
        }
        result
    }
}
