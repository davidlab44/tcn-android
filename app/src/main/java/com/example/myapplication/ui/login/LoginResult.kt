package com.example.myapplication.ui.login

/**
 * Authentication result : success (user details) or error message.
 */
//data class LoginResult(
//    val success: LoggedInUserView? = null,
//    val error: Int? = null
//)

//data class LoginResult(
//    val success: Int? = null,
//    val error: Int? = null
//)



/**
 * Resultado del login: éxito (con datos de usuario) o error (id de string).
 */
data class LoginResult(
    val success: LoggedInUserView? = null,
    val error: Int? = null
)
