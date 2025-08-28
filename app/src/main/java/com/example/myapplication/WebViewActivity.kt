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
import android.webkit.WebResourceError
import android.webkit.WebResourceRequest

class WebViewActivity : AppCompatActivity() {

    private lateinit var binding: ActivityWebViewBinding

    @RequiresPermission(Manifest.permission.ACCESS_NETWORK_STATE)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityWebViewBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Configurar el toolbar
        setSupportActionBar(binding.toolbar)

        val webView = binding.myWebView
        webView.settings.javaScriptEnabled = true
        webView.settings.domStorageEnabled = true
        webView.settings.cacheMode = android.webkit.WebSettings.LOAD_NO_CACHE
        webView.clearCache(true)

        // Configurar WebViewClient con manejo de errores
        webView.webViewClient = object : WebViewClient() {

            // Error general (ej. no hay conexión)
            override fun onReceivedError(
                view: WebView,
                request: WebResourceRequest,
                error: WebResourceError
            ) {
                super.onReceivedError(view, request, error)
                showErrorMessage("No se pudo cargar la página. Verifica tu conexión a Internet.")
            }

            // Error HTTP (ej. 404, 500)
            override fun onReceivedHttpError(
                view: WebView,
                request: WebResourceRequest,
                errorResponse: android.webkit.WebResourceResponse
            ) {
                super.onReceivedHttpError(view, request, errorResponse)
                showErrorMessage("Error del servidor: ${errorResponse.statusCode}")
            }
        }
        
        webView.settings.loadWithOverviewMode = true
        webView.settings.useWideViewPort = true
        webView.settings.builtInZoomControls = false
        webView.settings.displayZoomControls = false
        webView.settings.allowFileAccess = true
        webView.settings.allowContentAccess = true
        webView.settings.mediaPlaybackRequiresUserGesture = false


        // Intentar cargar la página
        //webView.loadUrl("https://www.google.com")

        webView.loadUrl("https://axap.org")
    }

    private fun showErrorMessage(message: String) {
        // Mostrar un Toast
        Toast.makeText(this, message, Toast.LENGTH_LONG).show()

        // Mostrar un mensaje dentro del WebView
        val errorHtml = """
            <html>
                <body style="text-align:center; padding-top: 50%;">
                    <h2 style="color:red;">Página no disponible</h2>
                    <p>$message</p>
                </body>
            </html>
        """
        binding.myWebView.loadData(errorHtml, "text/html", "utf-8")
    }

//    override fun onBackPressed() {
//        if (binding.myWebView.canGoBack()) {
//            binding.myWebView.goBack()
//        } else {
//            super.onBackPressed()
//        }
//    }
}




//class WebViewActivity : AppCompatActivity() {
//
//    private lateinit var binding: ActivityWebViewBinding
//
//    @RequiresPermission(Manifest.permission.ACCESS_NETWORK_STATE)
//    override fun onCreate(savedInstanceState: Bundle?) {
//        super.onCreate(savedInstanceState)
//
//        binding = ActivityWebViewBinding.inflate(layoutInflater)
//        setContentView(binding.root)
//
//        // Configurar el toolbar
//        setSupportActionBar(binding.toolbar)
//
//        // Verificar conexión antes de cargar
//
//            binding.myWebView.webViewClient = WebViewClient()
//            binding.myWebView.settings.javaScriptEnabled = true
//            binding.myWebView.loadUrl("https://www.axap.org")
//            binding.myWebView.settings.cacheMode = android.webkit.WebSettings.LOAD_NO_CACHE
//            binding.myWebView.clearCache(true)
//
//
//
//
//    }
//
//}



// 🔹 Función para comprobar conexión
//    @RequiresPermission(Manifest.permission.ACCESS_NETWORK_STATE)
//    private fun isNetworkAvailable(): Boolean {
//        val connectivityManager = getSystemService(CONNECTIVITY_SERVICE) as ConnectivityManager
//        val network = connectivityManager.activeNetwork ?: return false
//        val activeNetwork = connectivityManager.getNetworkCapabilities(network) ?: return false
//        return activeNetwork.hasTransport(NetworkCapabilities.TRANSPORT_WIFI) ||
//                activeNetwork.hasTransport(NetworkCapabilities.TRANSPORT_CELLULAR) ||
//                activeNetwork.hasTransport(NetworkCapabilities.TRANSPORT_ETHERNET)
//    }


//    override fun onBackPressed() {
//        if (binding.myWebView.canGoBack()) {
//            binding.myWebView.goBack()
//        } else {
//            super.onBackPressed()
//        }
//    }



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