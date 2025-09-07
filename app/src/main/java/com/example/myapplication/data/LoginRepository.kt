package com.example.myapplication.data

import com.example.myapplication.data.model.LoggedInUser
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import org.json.JSONObject
import java.io.BufferedReader
import java.io.InputStreamReader
import java.io.OutputStreamWriter
import java.io.PrintWriter
import java.io.StringWriter
import java.net.HttpURLConnection
import java.net.URL

/**
 * Clase encargada de autenticar al usuario mediante JSON-RPC
 */



//
//import kotlinx.coroutines.Dispatchers
//import kotlinx.coroutines.withContext
//import org.json.JSONObject
//import java.io.BufferedReader
//import java.io.InputStreamReader
//import java.io.OutputStreamWriter
//import java.io.PrintWriter
//import java.io.StringWriter
//import java.net.HttpURLConnection
//import java.net.URL

class LoginRepository {

    suspend fun login(username: String, password: String): Result<LoggedInUser> {
        return withContext(Dispatchers.IO) { // 👈 Mueve toda la red a hilo IO
            try {
                // 🔹 URL fija
                val apiUrl = "https://bk-test.axap.org/jsonrpc"

                // 🔹 JSON HARDCODEADO
                val jsonBody = """
                    {
                        "jsonrpc": "2.0",
                        "method": "call",
                        "params": {
                            "service": "common",
                            "method": "authenticate",
                            "args": [
                                "ads",
                                "tcn-1@gmail.com",
                                "password",
                                {}
                            ]
                        },
                        "id": 2
                    }
                """.trimIndent()

                // 🔹 Conexión HTTP
                val url = URL(apiUrl)
                val conn = (url.openConnection() as HttpURLConnection).apply {
                    requestMethod = "POST"
                    setRequestProperty("Content-Type", "application/json")
                    doOutput = true
                    connectTimeout = 10000
                    readTimeout = 10000
                }

                // 🔹 Enviar JSON
                OutputStreamWriter(conn.outputStream).use {
                    it.write(jsonBody)
                    it.flush()
                }

                // 🔹 Leer respuesta
                val response = BufferedReader(InputStreamReader(conn.inputStream)).use { it.readText() }

                // 🔹 Parsear respuesta
                val jsonObject = JSONObject(response)
                val result = jsonObject.opt("result")

                if (result != null && result != JSONObject.NULL) {
                    val userId = result.toString().toInt()
                    Result.Success(LoggedInUser(userId))
                } else {
                    Result.Error(Exception("Autenticación fallida"))
                }
            } catch (e: Exception) {
                // 🔹 Construir stack trace detallado
                val sw = StringWriter()
                e.printStackTrace(PrintWriter(sw))
                val stackTraceString = sw.toString()

                val errorMsg = """
                    🔴 ERROR EN LOGIN 🔴
                    • Tipo de excepción: ${e::class.java.name}
                    • Mensaje: ${e.message}
                    • Causa: ${e.cause}
                    • StackTrace:
                    $stackTraceString
                """.trimIndent()

                println(errorMsg) // Log en consola

                Result.Error(Exception(errorMsg, e))
            }
        }
    }
}




//class LoginRepository {
//
//    suspend fun login(username: String, password: String): Result<LoggedInUser> {
//        return try {
//            // 🔹 URL fija
//            val apiUrl = "https://bk-test.axap.org/jsonrpc"
//
//            // 🔹 JSON HARDCODEADO
//            val jsonBody = """
//                {
//                    "jsonrpc": "2.0",
//                    "method": "call",
//                    "params": {
//                        "service": "common",
//                        "method": "authenticate",
//                        "args": [
//                            "ads",
//                            "tcn-1@gmail.com",
//                            "password",
//                            {}
//                        ]
//                    },
//                    "id": 2
//                }
//            """.trimIndent()
//
//            // 🔹 Conexión HTTP
//            val url = URL(apiUrl)
//            val conn = (url.openConnection() as HttpURLConnection).apply {
//                requestMethod = "POST"
//                setRequestProperty("Content-Type", "application/json")
//                doOutput = true
//                connectTimeout = 10000
//                readTimeout = 10000
//            }
//
//            // 🔹 Enviar JSON
//            OutputStreamWriter(conn.outputStream).use {
//                it.write(jsonBody)
//                it.flush()
//            }
//
//            // 🔹 Leer respuesta
//            val response = BufferedReader(InputStreamReader(conn.inputStream)).use { it.readText() }
//
//            // 🔹 Parsear respuesta
//            val jsonObject = JSONObject(response)
//            val result = jsonObject.opt("result")
//
//            if (result != null && result != JSONObject.NULL) {
//                val userId = result.toString().toInt()
//                Result.Success(LoggedInUser(userId))
//            } else {
//                Result.Error(Exception("Autenticación fallida"))
//            }
//        } catch (e: Exception) {
//            Result.Error(e)
//
//            // 🔹 Construir stack trace detallado
//            val sw = StringWriter()
//            e.printStackTrace(PrintWriter(sw))
//            val stackTraceString = sw.toString()
//
//            val errorMsg = """
//                🔴 ERROR EN LOGIN 🔴
//                • Tipo de excepción: ${e::class.java.name}
//                • Mensaje: ${e.message}
//                • Causa: ${e.cause}
//                • StackTrace:
//                $stackTraceString
//            """.trimIndent()
//
//            println(errorMsg) // Log en consola
//
//            Result.Error(Exception(errorMsg, e))
//        }
//        }



//    suspend fun login(username: String, password: String): Result<LoggedInUser> {
//        return withContext(Dispatchers.IO) {
//            try {
//                // 🔹 Hardcode credenciales de prueba
//                val hardcodedUser = 35
//                val hardcodedPass = "password"
//                val database = "ads"
//
//                val jsonBody = """
//                    {
//                        "jsonrpc": "2.0",
//                        "id": 2,
//                        "method": "call",
//                        "params": {
//                            "db": "$database",
//                            "username": "$hardcodedUser",
//                            "password": "$hardcodedPass"
//                        }
//                    }
//                """.trimIndent()
//
//                val url = URL("https://bk-test.axap.org/jsonrpc") // Cambia esta URL
//                val conn = url.openConnection() as HttpURLConnection
//                conn.requestMethod = "POST"
//                conn.setRequestProperty("Content-Type", "application/json")
//                conn.doOutput = true
//                conn.outputStream.use { it.write(jsonBody.toByteArray()) }
//
//                val response = conn.inputStream.bufferedReader().readText()
//
//                // 🔹 Parsear JSON {"jsonrpc":"2.0","id":2,"result":35}
//                val jsonObject = JSONObject(response)
//                val userId = jsonObject.getInt("result")
//
//                Result.Success(LoggedInUser(userId))
//            } catch (e: Exception) {
//                Result.Error(e)
//            }
//        }
//    }
//}




//package com.example.myapplication.data
//
//import com.example.myapplication.data.model.LoggedInUser
//import kotlinx.coroutines.Dispatchers
//import kotlinx.coroutines.withContext
//import org.json.JSONObject
//import java.net.HttpURLConnection
//import java.net.URL
//
///**
// * Clase encargada de autenticar al usuario mediante JSON-RPC
// */
//class LoginRepository {
//
//    suspend fun login(username: String, password: String): Result<LoggedInUser> {
//        return withContext(Dispatchers.IO) {
//            try {
//                // 🔹 Hardcode credenciales de prueba
//                val hardcodedUser = "tcn-1@gmail.com"
//                val hardcodedPass = "password"
//
//                val jsonBody = """
//                    {
//                        "jsonrpc": "2.0",
//                        "id": 2,
//                        "method": "call",
//                        "params": {
//                            "username": "$hardcodedUser",
//                            "password": "$hardcodedPass"
//                        }
//                    }
//                """.trimIndent()
//
//                val url = URL("http://tu-servidor.com/jsonrpc") // Cambia a tu endpoint real
//                val conn = url.openConnection() as HttpURLConnection
//                conn.requestMethod = "POST"
//                conn.setRequestProperty("Content-Type", "application/json")
//                conn.doOutput = true
//                conn.outputStream.use { it.write(jsonBody.toByteArray()) }
//
//                val response = conn.inputStream.bufferedReader().readText()
//
//                // 🔹 Parsear JSON {"jsonrpc":"2.0","id":2,"result":35}
//                val jsonObject = JSONObject(response)
//                val userId = jsonObject.getInt("result")
//
//                Result.Success(LoggedInUser(userId))
//            } catch (e: Exception) {
//                Result.Error(e)
//            }
//        }
//    }
//}



//package com.example.myapplication.data
//
//import com.example.myapplication.data.model.LoggedInUser
//import kotlinx.coroutines.Dispatchers
//import kotlinx.coroutines.withContext
//import org.json.JSONObject
//import java.net.HttpURLConnection
//import java.net.URL
//
///**
// * Clase encargada de hacer la petición de login y devolver el resultado.
// */
//class LoginRepository {
//
//    suspend fun login(username: String, password: String): Result<LoggedInUser> {
//        return withContext(Dispatchers.IO) {
//            try {
//                // Hardcode para pruebas
//                val jsonBody = """
//                    {
//                        "jsonrpc": "2.0",
//                        "id": 2,
//                        "method": "call",
//                        "params": {
//                            "username": "$username",
//                            "password": "$password"
//                        }
//                    }
//                """.trimIndent()
//
//                val url = URL("http://tu-servidor.com/jsonrpc") // cambia esta URL
//                val conn = url.openConnection() as HttpURLConnection
//                conn.requestMethod = "POST"
//                conn.setRequestProperty("Content-Type", "application/json")
//                conn.doOutput = true
//                conn.outputStream.use { it.write(jsonBody.toByteArray()) }
//
//                val response = conn.inputStream.bufferedReader().readText()
//
//                // 🔹 Simulación: respuesta siempre {"jsonrpc":"2.0","id":2,"result":35}
//                val jsonObject = JSONObject(response)
//                val userId = jsonObject.getInt("result")
//
//                Result.Success(LoggedInUser(userId))
//            } catch (e: Exception) {
//                Result.Error(e)
//            }
//        }
//    }
//}
//



//
//package com.example.myapplication.data
//
//import com.example.myapplication.data.model.LoggedInUser
//
///**
// * Class that requests authentication and user information from the remote data source and
// * maintains an in-memory cache of login status and user credentials information.
// */
//
//class LoginRepository(val dataSource: LoginDataSource) {
//
//    // in-memory cache of the loggedInUser object
//    var user: LoggedInUser? = null
//        private set
//
//    val isLoggedIn: Boolean
//        get() = user != null
//
//    init {
//        // If user credentials will be cached in local storage, it is recommended it be encrypted
//        // @see https://developer.android.com/training/articles/keystore
//        user = null
//    }
//
//    fun logout() {
//        user = null
//        dataSource.logout()
//    }
//
//    fun login(username: String, password: String): Result<LoggedInUser> {
//        // handle login
//        val result = dataSource.login(username, password)
//
//        if (result is Result.Success) {
//            setLoggedInUser(result.data)
//        }
//
//        return result
//    }
//
//    private fun setLoggedInUser(loggedInUser: LoggedInUser) {
//        this.user = loggedInUser
//        // If user credentials will be cached in local storage, it is recommended it be encrypted
//        // @see https://developer.android.com/training/articles/keystore
//    }
//}