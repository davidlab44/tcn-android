package com.example.myapplication.ui.login

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.viewModels
import androidx.lifecycle.Observer
import com.example.myapplication.R
import androidx.lifecycle.lifecycleScope
import com.example.myapplication.MainActivity
import kotlinx.coroutines.launch
import com.example.myapplication.data.LoginRepository
import kotlinx.coroutines.runBlocking
import kotlinx.coroutines.withContext
import kotlinx.coroutines.*

class LoginActivity : ComponentActivity() {

    private val loginViewModel: LoginViewModel by viewModels {
        LoginViewModelFactory()
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        val loading = findViewById<View>(R.id.loading)
        val loginButton = findViewById<View>(R.id.login)
        loginButton.isEnabled = true // 🔹 Activado siempre

        loginButton.setOnClickListener {
            loading.visibility = View.VISIBLE
            runBlocking {
                val result = withContext(Dispatchers.IO) {
                    LoginRepository().login("tcn-1@gmail.com", "password")
                }
                println(result)
            }

            loginViewModel.login(
                "tcn-1@gmail.com",
                "password"
            )
        }

        loginViewModel.loginResult.observe(this, Observer {
            val loginResult = it ?: return@Observer
            loading.visibility = View.GONE

            loginResult.error?.let {
                Toast.makeText(this, getString(it), Toast.LENGTH_SHORT).show()
            }

            loginResult.success?.let { user ->
                val email = "tcn-1@gmail.com"
                val password = "password"

                Toast.makeText(
                    this,
                    "Bienvenido ${user.displayName} (ID ${user.userId})",
                    Toast.LENGTH_LONG
                ).show()

                // 🔹 Guardar en SharedPreferences
                val sharedPref = getSharedPreferences("MyAppPrefs", Context.MODE_PRIVATE)
                with(sharedPref.edit()) {
                    putInt("i", user.userId)       // UID
                    putString("n", email)          // Username
                    putString("p", password)       // Password
                    apply()
                }

                // 🔹 Redirigir a MainActivity
                val intent = Intent(this, MainActivity::class.java)
                startActivity(intent)
                finish()
            }
        })
    }
}



//
//class LoginActivity : ComponentActivity() {
//
//    private val loginViewModel: LoginViewModel by viewModels {
//        LoginViewModelFactory()
//    }
//
//    override fun onCreate(savedInstanceState: Bundle?) {
//        super.onCreate(savedInstanceState)
//        setContentView(R.layout.activity_login)
//
//        val loading = findViewById<View>(R.id.loading)
//        val loginButton = findViewById<View>(R.id.login)
//        loginButton.isEnabled = true // 🔹 Activado siempre
//
//        loginButton.setOnClickListener {
//            loading.visibility = View.VISIBLE
//            runBlocking {
//                val result = withContext(Dispatchers.IO) {
//                    LoginRepository().login("tcn-1@gmail.com", "password")
//                }
//                println(result)
//            }
//
//            loginViewModel.login(
//                "tcn-1@gmail.com",
//                "password"
//            )
//        }
//
//        loginViewModel.loginResult.observe(this, Observer {
//            val loginResult = it ?: return@Observer
//            loading.visibility = View.GONE
//
//            loginResult.error?.let {
//                Toast.makeText(this, getString(it), Toast.LENGTH_SHORT).show()
//            }
//
//            loginResult.success?.let { user ->
//
//                Toast.makeText(this, "Bienvenido ${user.displayName} (ID ${user.userId})", Toast.LENGTH_LONG).show()
//
//                // Aquí guardas en SharedPreferences
//            }
//        })
//    }
//}
