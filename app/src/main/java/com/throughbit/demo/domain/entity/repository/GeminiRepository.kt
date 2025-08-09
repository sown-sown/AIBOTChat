package com.throughbit.demo.domain.entity.repository

interface GeminiRepository {
    suspend fun getGeminiReply(prompt: String): String
}