package com.example.myapplication
import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.myapplication.databinding.ActivityCuentaCobroBinding
import com.google.android.material.snackbar.Snackbar
import kotlinx.coroutines.launch




class CuentaCobroActivity : AppCompatActivity() {
    private var db: AppDatabase? = null
    private var userDao: UserDao? = null
    private lateinit var binding: ActivityCuentaCobroBinding
    //private lateinit var db: AppDatabase

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityCuentaCobroBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setSupportActionBar(binding.toolbar)

        // 🔹 Inicializamos Room
        //db = AppDatabase.getDatabase(this)

//        db = AppDatabase.getDatabase(this)!!
//        Log.d("CuentaCobroActivity", "Base de datos room")
//        Log.d("CuentaCobroActivity", "Base de datos room"+db)


        // 🔹 Botón Save: inserta datos hardcodeados
        binding.fabSave.setOnClickListener {

                db = AppDatabase.getDatabase(this)

                if (db != null) {
                    userDao = db!!.userDao()
                    Log.d("MainActivity", "Base de datos creada correctamente")
                } else {
                    Toast.makeText(this, "Error al crear la base de datos", Toast.LENGTH_LONG).show()
                    //return
                }

                // 🔹 Insertar un usuario por defecto
                lifecycleScope.launch {
                    try {
                        userDao?.insert(User()) // userName = "Lyian"
                        val lista = userDao?.getAll() ?: emptyList()
                        Log.d("MainActivity", "Usuarios en DB: ${lista.size} -> ${lista.map { it.userName }}")
                    } catch (e: Exception) {
                        Log.e("MainActivity", "Error al usar la DB", e)
                    }
                }
//            // Datos hardcodeados
//            val cuentaCobro = CuentaCobro(
//                id = 1,
//                nombre = "Juan Pérez",
//                cedula = "123456789",
//                empresa = "Mi Empresa S.A.S.",
//                nit = "900123456-7",
//                valor = "500000",
//                concepto = "Servicio de consultoría"
//            )

//            // Guardar en DB en background
//            lifecycleScope.launch {
//                db.cuentaCobroDao().insertCuentaCobro(cuentaCobro)
//            }

            //Snackbar.make(binding.root, "Datos insertados hardcodeados", Snackbar.LENGTH_SHORT).show()
        }

        // 🔹 Botón Logout cierra la Activity
        binding.fabLogout.setOnClickListener {
            finish()
        }
    }
}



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


