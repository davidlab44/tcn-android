package com.example.myapplication

import android.Manifest
import android.net.ConnectivityManager
import android.net.NetworkCapabilities
import android.os.Bundle
import com.google.android.material.snackbar.Snackbar
import androidx.appcompat.app.AppCompatActivity
import androidx.navigation.findNavController
import androidx.navigation.ui.AppBarConfiguration
import androidx.navigation.ui.navigateUp
import androidx.navigation.ui.setupActionBarWithNavController
import com.example.myapplication.databinding.ActivityWebViewBinding
import android.webkit.WebView
import android.webkit.WebViewClient
import android.widget.Toast
import androidx.annotation.RequiresPermission

class WebViewActivity : AppCompatActivity() {

    private lateinit var binding: ActivityWebViewBinding

    @RequiresPermission(Manifest.permission.ACCESS_NETWORK_STATE)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityWebViewBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Configurar el toolbar
        setSupportActionBar(binding.toolbar)

        // Verificar conexión antes de cargar
        if (isNetworkAvailable()) {
            binding.myWebView.webViewClient = WebViewClient()
            binding.myWebView.settings.javaScriptEnabled = true
            binding.myWebView.loadUrl("https://www.restaurantekazabe.com/")
        } else {
            Toast.makeText(this, "No hay conexión a Internet", Toast.LENGTH_LONG).show()
        }
    }

//    override fun onBackPressed() {
//        if (binding.myWebView.canGoBack()) {
//            binding.myWebView.goBack()
//        } else {
//            super.onBackPressed()
//        }
//    }

    // 🔹 Función para comprobar conexión
    @RequiresPermission(Manifest.permission.ACCESS_NETWORK_STATE)
    private fun isNetworkAvailable(): Boolean {
        val connectivityManager = getSystemService(CONNECTIVITY_SERVICE) as ConnectivityManager
        val network = connectivityManager.activeNetwork ?: return false
        val activeNetwork = connectivityManager.getNetworkCapabilities(network) ?: return false
        return activeNetwork.hasTransport(NetworkCapabilities.TRANSPORT_WIFI) ||
                activeNetwork.hasTransport(NetworkCapabilities.TRANSPORT_CELLULAR) ||
                activeNetwork.hasTransport(NetworkCapabilities.TRANSPORT_ETHERNET)
    }
}

//class WebViewActivity : AppCompatActivity() {
//
//    private lateinit var binding: ActivityWebViewBinding
//
//    override fun onCreate(savedInstanceState: Bundle?) {
//        super.onCreate(savedInstanceState)
//
//        binding = ActivityWebViewBinding.inflate(layoutInflater)
//        setContentView(binding.root)
//
//        // Configurar el toolbar como ActionBar
//        setSupportActionBar(binding.toolbar)
//
//        // Configurar el WebView
//        val webView: WebView = binding.myWebView
//        webView.webViewClient = WebViewClient()  // Para que abra dentro de la app
//        webView.settings.javaScriptEnabled = true // Algunas páginas lo necesitan
//        webView.loadUrl("https://gestiopharma.com")
//    }
//
//    // Manejar el botón "atrás" para volver en la navegación del WebView
//    override fun onBackPressed() {
//        if (binding.myWebView.canGoBack()) {
//            binding.myWebView.goBack()
//        } else {
//            super.onBackPressed()
//        }
//    }
//}






//
//class WebViewActivity : AppCompatActivity() {
//
//    private lateinit var appBarConfiguration: AppBarConfiguration
//    private lateinit var binding: ActivityWebViewBinding
//
//    override fun onCreate(savedInstanceState: Bundle?) {
//        super.onCreate(savedInstanceState)
//
//        binding = ActivityWebViewBinding.inflate(layoutInflater)
//        setContentView(binding.root)
//
//        setSupportActionBar(binding.toolbar)
//
//        val navController = findNavController(R.id.nav_host_fragment_content_web_view)
//        appBarConfiguration = AppBarConfiguration(navController.graph)
//        setupActionBarWithNavController(navController, appBarConfiguration)
//
//        binding.fab.setOnClickListener { view ->
//            Snackbar.make(view, "Replace with your own action", Snackbar.LENGTH_LONG)
//                .setAction("Action", null)
//                .setAnchorView(R.id.fab).show()
//        }
//    }
//
//    override fun onSupportNavigateUp(): Boolean {
//        val navController = findNavController(R.id.nav_host_fragment_content_web_view)
//        return navController.navigateUp(appBarConfiguration)
//                || super.onSupportNavigateUp()
//    }
//}