package com.example.myapplication

import android.content.Context
import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.myapplication.databinding.ActivityMainBinding
import com.example.myapplication.ui.login.LoginActivity

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Comprobar login antes de inflar la vista
        checkLoginStatus()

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
    }

    private fun checkLoginStatus() {
        val sharedPref = getSharedPreferences("MyAppPrefs", Context.MODE_PRIVATE)
        val isLoggedIn = sharedPref.getBoolean("login", false) // false por defecto

        if (!isLoggedIn) {
            // Usuario no logueado → enviar a LoginActivity
            val intent = Intent(this, LoginActivity::class.java)
            startActivity(intent)
            finish() // Cierra MainActivity para que no vuelva atrás
        }
    }
}




//package com.example.myapplication
//
//import android.os.Bundle
//import androidx.appcompat.app.AppCompatActivity
//import com.example.myapplication.databinding.ActivityMainBinding
//import android.content.Intent
//
//class MainActivity : AppCompatActivity() {
//
//    private lateinit var binding: ActivityMainBinding
//
//    override fun onCreate(savedInstanceState: Bundle?) {
//        super.onCreate(savedInstanceState)
//
//        binding = ActivityMainBinding.inflate(layoutInflater)
//        setContentView(binding.root)
//
//        setSupportActionBar(binding.toolbar)
//
//        // Botón Cuenta de Cobro
//        binding.btnCuentaCobro.setOnClickListener {
//            startActivity(Intent(this, CuentaCobroActivity::class.java))
//        }
//
//        // Botón Cartas
//        binding.btnCartas.setOnClickListener {
//            startActivity(Intent(this, LetterActivity::class.java))
//        }
//
//        // Botón Explorar (WebView)
//        binding.btnExplorar.setOnClickListener {
//            startActivity(Intent(this, WebViewActivity::class.java))
//        }
//    }
//}
