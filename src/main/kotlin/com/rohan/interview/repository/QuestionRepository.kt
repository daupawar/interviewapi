package com.rohan.interview.repository

import com.rohan.interview.model.Question
import org.springframework.data.mongodb.repository.MongoRepository
import org.springframework.stereotype.Repository

@Repository
interface QuestionRepository : MongoRepository<Question?, String?>