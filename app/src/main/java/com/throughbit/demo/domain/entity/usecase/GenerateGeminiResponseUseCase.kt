package com.throughbit.demo.usecase

import com.throughbit.demo.domain.entity.repository.GeminiRepository
import javax.inject.Inject


class GenerateGeminiResponseUseCase @Inject constructor(private val repository: GeminiRepository) {
    suspend operator fun invoke(userPrompt: String): String {
        return repository.getGeminiReply(userPrompt)
    }
}