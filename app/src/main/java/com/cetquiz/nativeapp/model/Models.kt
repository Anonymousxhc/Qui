package com.cetquiz.nativeapp.model

data class Question(val stem: String, val options: List<String>)

data class QuizTest(
    val id: String,
    val series: String,
    val title: String,
    val n: Int,
    val time: String?,
    val positive: Double,
    val negative: Double,
    val questions: List<Question>,
    val answers: List<String>
)
