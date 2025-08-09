package com.throughbit.demo.repositoryImpl

import com.throughbit.demo.domain.entity.repository.GeminiRepository
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.RequestBody.Companion.toRequestBody
import org.json.JSONObject
import java.io.IOException
import javax.inject.Inject

class GeminiRepositoryImpl @Inject constructor(
    private val client: OkHttpClient
) : GeminiRepository {

    private val apiKey = "AIzaSyAT83MaPFlsf3rmdLuLZkVmzlCejsEX7ic" // ✅ You should load this securely in prod

    override suspend fun getGeminiReply(prompt: String): String {
        val requestBody = """
            {
              "contents": [
                {
                  "parts": [
                    { "text": "$prompt" }
                  ]
                }
              ]
            }
        """.trimIndent()

        val request = Request.Builder()
            .url("https://generativelanguage.googleapis.com/v1beta/models/gemini-2.0-flash:generateContent") // ✅ CORRECTED URL
            .addHeader("Content-Type", "application/json")
            .addHeader("X-goog-api-key", apiKey)
            .post(requestBody.toRequestBody("application/json".toMediaType()))
            .build()

        val response = client.newCall(request).execute()
        if (!response.isSuccessful) {
            throw IOException("Gemini failed: HTTP ${response.code} - ${response.message}")
        }

        val body = response.body?.string() ?: return "No response"

        // ✅ Parse actual reply from JSON
        return try {
            val json = JSONObject(body)
            val candidates = json.getJSONArray("candidates")
            val first = candidates.getJSONObject(0)
            val content = first.getJSONObject("content")
            val parts = content.getJSONArray("parts")
            parts.getJSONObject(0).getString("text")
        } catch (e: Exception) {
            "Failed to parse response: $body"
        }
    }
}
