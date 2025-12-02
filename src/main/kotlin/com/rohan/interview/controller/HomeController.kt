package com.rohan.interview.controller

import com.rohan.interview.model.Question
import com.rohan.interview.service.QuestionService
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*


@RestController
@RequestMapping("/public")
class HomeController {

    @Autowired
    private lateinit var questionService: QuestionService

    @GetMapping("/getAllQuestionsWithAnswers")
    fun getAllQuestionWithAnswers(): ResponseEntity<*> {
        val all: MutableList<Question?>? = questionService.findAll()
        if (all != null && !all.isEmpty()) {
            return ResponseEntity<MutableList<Question?>?>(all, HttpStatus.OK)
        }
        return ResponseEntity<Any?>(HttpStatus.NOT_FOUND)
    }

    @GetMapping("/questions/{id}")
    fun getQuestion(@PathVariable id: String): ResponseEntity<out Any?> {
        val optional = questionService.findById(id)
        if (optional.isPresent) {
            return ResponseEntity<Question?>(optional.get(), HttpStatus.OK)
        }
        return ResponseEntity<Any?>(HttpStatus.NOT_FOUND)
    }

    @PostMapping("/submitQuestion")
    fun submitForm(@RequestBody question: Question): ResponseEntity<Unit?> {
        return try {
            val savedQuestion = questionService.saveEntry(question)
            // HTTP 201 Created is the standard response for successful POST requests
            ResponseEntity.status(HttpStatus.CREATED).body(savedQuestion)
        } catch (e: Exception) {
            // HTTP 500 Internal Server Error for unhandled exceptions during the save operation
            ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build()
        }
    }

    @PutMapping("/questions/edit/{id}")
    fun updateQuestion(@PathVariable id: String,@RequestBody entry: Question): ResponseEntity<Question?> {
        return try {
            val old = questionService.findById(id)
            return if (old.isPresent) {
                old.get().question = (if (!entry.question.isEmpty()) entry.question else old.get().question)
                old.get().answer=
                    (if (!entry.answer.isEmpty()) entry.answer else old.get().answer)
                old.get().technology=
                    (if (!entry.technology.isEmpty()) entry.technology else old.get().technology)
                questionService.updateById(id, entry)
                ResponseEntity<Question?>(old.get(), HttpStatus.OK)
            }else{
                ResponseEntity<Question?>(HttpStatus.NOT_FOUND)
            }
        } catch (_: Exception) {
            // HTTP 500 Internal Server Error for unhandled exceptions during the save operation
            ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build()
        }
    }


    // Handle delete request
    @DeleteMapping("/questions/delete/{id}")
    fun deleteQuestion(@PathVariable id: String): ResponseEntity<Any?> {
        return if (questionService.deleteById(id)) {
            ResponseEntity<Any?>(HttpStatus.OK)
        } else {
            ResponseEntity<Any?>(HttpStatus.NOT_FOUND)
        }
    }
}
