package com.rohan.interview.model

import org.springframework.data.annotation.Id
import org.springframework.data.mongodb.core.mapping.Document

@Document(collection = "questions")
data class Question(
    @Id
    var id: String? = null,
    var question: String,
    var answer: String,
    var technology: String
)