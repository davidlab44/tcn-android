package com.example.myapplication.data


import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.RequestBody.Companion.toRequestBody
import com.squareup.moshi.Moshi
import com.squareup.moshi.kotlin.reflect.KotlinJsonAdapterFactory
import com.example.myapplication.data.model.*
import com.example.myapplication.data.model.LoggedInUser
import java.io.IOException

class LoginDataSource {

    private val client = OkHttpClient()
    private val moshi = Moshi.Builder().add(KotlinJsonAdapterFactory()).build()
    private val requestAdapter = moshi.adapter(JsonRpcRequest::class.java)
    private val responseAdapter = moshi.adapter(JsonRpcResponse::class.java)

    private val serverUrl = "https://bk-test.axap.org/jsonrpc" // <--- Ajusta aquí

    fun login(username: String, password: String): Result<LoggedInUser> {
        return try {
            val payload = JsonRpcRequest(
                params = JsonRpcParams(
                    args = listOf("ads", username, password, emptyMap<String, Any>())
                )
            )

            val json = requestAdapter.toJson(payload)
            val body = json.toRequestBody("application/json".toMediaType())

            val request = Request.Builder()
                .url(serverUrl)
                .post(body)
                .build()

            client.newCall(request).execute().use { response ->
                if (!response.isSuccessful) throw IOException("HTTP ${response.code}")

                val responseBody = response.body?.string() ?: throw IOException("Empty body")
                val jsonResponse = responseAdapter.fromJson(responseBody)

                val userId = jsonResponse?.result as? Int
                    ?: throw IOException("Invalid login")

                val loggedInUser = LoggedInUser(userId)
                Result.Success(loggedInUser)
            }
        } catch (e: Exception) {
            Result.Error(IOException("Error logging in", e))
        }
    }

    fun logout() {
        // Implementar si hay logout remoto
    }
}
