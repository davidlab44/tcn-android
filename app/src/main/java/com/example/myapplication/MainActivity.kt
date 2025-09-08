package com.example.myapplication

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.myapplication.databinding.ActivityMainBinding
import com.example.myapplication.ui.login.LoginActivity




class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        if (!checkLoginStatus()) {
            redirectToLogin()
            return
        }

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setSupportActionBar(binding.toolbar)

        // Botón Cuenta de Cobro
        binding.btnCuentaCobro.setOnClickListener {
            startActivity(Intent(this, CuentaCobroActivity::class.java))
        }

        // Botón Cartas
        binding.btnCartas.setOnClickListener {
            startActivity(Intent(this, LetterActivity::class.java))
        }

        // Botón Explorar (WebView)
        binding.btnExplorar.setOnClickListener {
            startActivity(Intent(this, WebViewActivity::class.java))
        }

        binding.fabLogout.setOnClickListener {
            logout()
        }



    }

    private fun checkLoginStatus(): Boolean {
        val sharedPref = getSharedPreferences("MyAppPrefs", Context.MODE_PRIVATE)
        val userId = sharedPref.getInt("i", -1)
        val username = sharedPref.getString("n", null)
        val password = sharedPref.getString("p", null)
        return userId != -1 && !username.isNullOrEmpty() && !password.isNullOrEmpty()
    }

    private fun logout() {
        val sharedPref = getSharedPreferences("MyAppPrefs", Context.MODE_PRIVATE)
        with(sharedPref.edit()) {
            clear() // 🔹 Borra todas las prefs
            apply()
        }

        Toast.makeText(this, "Sesión cerrada", Toast.LENGTH_SHORT).show()
        redirectToLogin()
    }

    private fun redirectToLogin() {
        val intent = Intent(this, LoginActivity::class.java)
        startActivity(intent)
        finish()
    }
}

