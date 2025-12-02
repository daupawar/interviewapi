package com.rohan.interview.config

import org.springframework.context.annotation.Configuration
import org.springframework.web.servlet.config.annotation.CorsRegistry
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer


@Configuration
class CorsConfig : WebMvcConfigurer {
    override fun addCorsMappings(registry: CorsRegistry) {
        registry.addMapping("/**") // ⬅️ Apply to all endpoints
            .allowedOrigins("http://localhost:4200") // ⬅️ The origin of your frontend
            .allowedMethods("GET", "POST", "PUT", "DELETE") // ⬅️ Allow specific methods
            .allowedHeaders("*") // ⬅️ Allow all headers
    }
}