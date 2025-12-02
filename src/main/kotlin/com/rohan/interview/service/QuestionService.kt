package com.rohan.interview.service

import com.mongodb.client.FindIterable
import com.rohan.interview.model.Question
import com.rohan.interview.repository.QuestionRepository
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.data.domain.Sort
import org.springframework.stereotype.Component
import org.springframework.transaction.annotation.Transactional
import java.util.*


@Component
class QuestionService {
    @Autowired
    private lateinit var questionRepository: QuestionRepository

    @Transactional
    fun saveEntry(entry: Question) {
        try {
            questionRepository.save(entry)
        } catch (e: Exception) {
            throw RuntimeException(e)
        }
    }

    fun findById(id: String): Optional<Question?> {
        return questionRepository.findById(id)
    }

    fun findAll(): MutableList<Question?> {
        return questionRepository.findAll(Sort.by(Sort.Direction.DESC, "createdAt"))
    }

    fun deleteById(id: String): Boolean {
        // 1. Check if the item exists first.
        val exists = questionRepository.existsById(id)

        if (exists) {
            try {
                questionRepository.deleteById(id)
                // 2. Return true if it existed and deletion was attempted.
                return true
            } catch (e: Exception) {
                // 3. Re-throw a meaningful exception (or just the original one).
                // Avoid throwing a generic RuntimeException.
                throw IllegalStateException("Failed to delete question with ID: $id", e)
            }
        }

        // 4. Return false if the item did not exist.
        return false
    }

    fun updateById(id: String, entry: Question) {
        val old: Question? = questionRepository.findById(id).orElse(null)
        if (old != null) {
            old.question = (if (!entry.question.isEmpty()) entry.question else old.question)
            old.answer =
                if (!entry.answer
                        .isEmpty()
                ) entry.answer else old.answer

            questionRepository.save(old)
        }
    }
}