package com.rohan.interview.config

import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.data.mongodb.MongoDatabaseFactory
import org.springframework.data.mongodb.MongoTransactionManager
import org.springframework.transaction.PlatformTransactionManager

@Configuration
class TransactionConfig {
    @Bean
    fun getPlatformTransactionManager(factory: MongoDatabaseFactory): PlatformTransactionManager {
        return MongoTransactionManager(factory)
    }
}
