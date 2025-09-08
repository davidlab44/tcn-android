package com.example.myapplication
import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.myapplication.databinding.ActivityCuentaCobroBinding
import com.google.android.material.floatingactionbutton.FloatingActionButton
import com.google.android.material.snackbar.Snackbar
import kotlinx.coroutines.launch
import android.text.Editable
import android.text.TextWatcher
import kotlinx.coroutines.launch

class CuentaCobroActivity : AppCompatActivity() {
    private var db: AppDatabase? = null
    private var userDao: UserDao? = null
    private lateinit var binding: ActivityCuentaCobroBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityCuentaCobroBinding.inflate(layoutInflater)
        setContentView(binding.root)
        setSupportActionBar(binding.toolbar)

        // Inicializar DB y DAO
        db = AppDatabase.getDatabase(this)
        userDao = db?.userDao()

        if (db != null) {
            Log.d("CuentaCobroActivity", "Base de datos inicializada")
        } else {
            Toast.makeText(this, "Error al crear la base de datos", Toast.LENGTH_LONG).show()
        }

        // 🔹 Cargar último registro al abrir
        lifecycleScope.launch {
            try {
                val lista = userDao?.getAll() ?: emptyList()
                val ultimoUsuario = lista.lastOrNull() // Tomar el último
                val textoInicial = ultimoUsuario?.userName ?: "Lyian"
                binding.etPrueba.setText(textoInicial)
                Log.d("CuentaCobroActivity", "Texto cargado: $textoInicial")
            } catch (e: Exception) {
                Log.e("CuentaCobroActivity", "Error al cargar datos", e)
            }
        }

        // 🔹 Guardar automáticamente al cambiar texto
        binding.etPrueba.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}

            override fun afterTextChanged(editable: Editable?) {
                val texto = editable.toString()
                lifecycleScope.launch {
                    try {
                        val user = User(userName = texto)
                        userDao?.insert(user)
                        Log.d("CuentaCobroActivity", "Guardado automáticamente: $texto")
                    } catch (e: Exception) {
                        Log.e("CuentaCobroActivity", "Error al guardar", e)
                    }
                }
            }
        })

        // 🔹 Botón Logout
        binding.fabLogout.setOnClickListener {
            finish()
        }

        // 🔹 Botón Generar PDF
        val fabPdf = findViewById<FloatingActionButton>(R.id.fabPdf)
        fabPdf.setOnClickListener {
            Toast.makeText(this, "Generando documento", Toast.LENGTH_SHORT).show()
        }
    }
}





//
//class CuentaCobroActivity : AppCompatActivity() {
//    private var db: AppDatabase? = null
//    private var userDao: UserDao? = null
//    private lateinit var binding: ActivityCuentaCobroBinding
//
//    override fun onCreate(savedInstanceState: Bundle?) {
//        super.onCreate(savedInstanceState)
//        binding = ActivityCuentaCobroBinding.inflate(layoutInflater)
//        setContentView(binding.root)
//        setSupportActionBar(binding.toolbar)
//
//        // Inicializar DB y DAO
//        db = AppDatabase.getDatabase(this)
//        userDao = db?.userDao()
//
//        if (db != null) {
//            Log.d("CuentaCobroActivity", "Base de datos inicializada")
//        } else {
//            Toast.makeText(this, "Error al crear la base de datos", Toast.LENGTH_LONG).show()
//        }
//
//
//        binding.etPrueba.addTextChangedListener(object : TextWatcher {
//            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
//
//            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
//
//            override fun afterTextChanged(editable: Editable?) {
//                val texto = editable.toString()
//                lifecycleScope.launch {
//                    try {
//                        val user = User(userName = texto)
//                        userDao?.insert(user)
//                        Log.d("CuentaCobroActivity", "Guardado automáticamente: $texto")
//                    } catch (e: Exception) {
//                        Log.e("CuentaCobroActivity", "Error al guardar", e)
//                    }
//                }
//            }
//        })
//
//        // 🔹 Botón Logout
//        binding.fabLogout.setOnClickListener {
//            finish()
//        }
//
//        // 🔹 Botón Generar PDF
//        val fabPdf = findViewById<FloatingActionButton>(R.id.fabPdf)
//        fabPdf.setOnClickListener {
//            Toast.makeText(this, "Generando documento", Toast.LENGTH_SHORT).show()
//        }
//    }
//}



//
//
//class CuentaCobroActivity : AppCompatActivity() {
//    private var db: AppDatabase? = null
//    private var userDao: UserDao? = null
//    private lateinit var binding: ActivityCuentaCobroBinding
//
//    override fun onCreate(savedInstanceState: Bundle?) {
//        super.onCreate(savedInstanceState)
//        binding = ActivityCuentaCobroBinding.inflate(layoutInflater)
//        setContentView(binding.root)
//        setSupportActionBar(binding.toolbar)
//        binding.fabSave.setOnClickListener {
//
//                db = AppDatabase.getDatabase(this)
//
//                if (db != null) {
//                    userDao = db!!.userDao()
//                    Log.d("MainActivity", "Base de datos creada correctamente")
//                } else {
//                    Toast.makeText(this, "Error al crear la base de datos", Toast.LENGTH_LONG).show()
//                }
//                lifecycleScope.launch {
//                    try {
//                        userDao?.insert(User()) // userName = "Lyian"
//                        val lista = userDao?.getAll() ?: emptyList()
//                        Log.d("MainActivity", "Usuarios en DB: ${lista.size} -> ${lista.map { it.userName }}")
//                    } catch (e: Exception) {
//                        Log.e("MainActivity", "Error al usar la DB", e)
//                    }
//                }
//        }
//
//        // 🔹 Botón Logout cierra la Activity
//        binding.fabLogout.setOnClickListener {
//            finish()
//        }
//
//        val fabPdf = findViewById<FloatingActionButton>(R.id.fabPdf)
//
//        fabPdf.setOnClickListener {
//            Toast.makeText(this, "Generando documento", Toast.LENGTH_SHORT).show()
//        }
//    }
//}



//
//class CuentaCobroActivity : AppCompatActivity() {
//
//    private lateinit var binding: ActivityCuentaCobroBinding
//    private lateinit var db: AppDatabase
//
//    override fun onCreate(savedInstanceState: Bundle?) {
//        super.onCreate(savedInstanceState)
//        binding = ActivityCuentaCobroBinding.inflate(layoutInflater)
//        setContentView(binding.root)
//
//        setSupportActionBar(binding.toolbar)
//
//        db = AppDatabase.getDatabase(this)
//
//        binding.fabSave.setOnClickListener { view ->
//            val texto = binding.etPrueba.text.toString()
//
//            // 🔹 Guardar en Room
//            val cuentaCobro = CuentaCobro(
//                id = 1,              // siempre un solo registro
//                nombre = texto,       // el texto ingresado
//                cedula = "",
//                empresa = "",
//                nit = "",
//                valor = "",
//                concepto = ""
//            )
//
//            // Guardar en la DB en background
//            lifecycleScope.launch {
//                db.cuentaCobroDao().insertCuentaCobro(cuentaCobro)
//            }
//
//            Snackbar.make(binding.root, "Texto guardado: $texto", Snackbar.LENGTH_SHORT).show()
//        }
//
//        // 🔹 Botón Logout cierra la Activity
//        binding.fabLogout.setOnClickListener {
//            finish()
//        }
//    }
//}


//
//
//class CuentaCobroActivity : AppCompatActivity() {
//
//    private lateinit var binding: ActivityCuentaCobroBinding
//
//    override fun onCreate(savedInstanceState: Bundle?) {
//        super.onCreate(savedInstanceState)
//        // Inflamos el layout de prueba sin EditText
//        binding = ActivityCuentaCobroBinding.inflate(layoutInflater)
//        setContentView(binding.root)
//
//        setSupportActionBar(binding.toolbar)
//
//        binding.fabSave.setOnClickListener {
//            val texto = binding.etPrueba.text.toString()
//            Snackbar.make(binding.root, "Texto ingresado: $texto", Snackbar.LENGTH_SHORT).show()
//        }
//
//        // 🔹 Botón Logout cierra la Activity
//        binding.fabLogout.setOnClickListener {
//            finish()
//        }
//    }
//}


