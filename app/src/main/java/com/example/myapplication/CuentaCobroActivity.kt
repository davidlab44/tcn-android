package com.example.myapplication
import AppDatabase
import CuentaCobro
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.navigation.findNavController
import androidx.navigation.ui.AppBarConfiguration
import androidx.navigation.ui.navigateUp
import androidx.navigation.ui.setupActionBarWithNavController
import com.example.myapplication.databinding.ActivityCuentaCobroBinding
import com.google.android.material.snackbar.Snackbar
import kotlinx.coroutines.launch

class CuentaCobroActivity : AppCompatActivity() {

    private lateinit var appBarConfiguration: AppBarConfiguration
    private lateinit var binding: ActivityCuentaCobroBinding
    private lateinit var db: AppDatabase

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityCuentaCobroBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setSupportActionBar(binding.toolbar)
        val navController = findNavController(R.id.nav_host_fragment_content_cuenta_cobro)
        appBarConfiguration = AppBarConfiguration(navController.graph)
        setupActionBarWithNavController(navController, appBarConfiguration)

        db = AppDatabase.getDatabase(this)

        // 🔹 Cargar datos guardados
//        lifecycleScope.launch {
//            val datos = db.cuentaCobroDao().getCuentaCobro()
//            datos?.let {
//                binding.contentCuentaCobro.etNombre.setText(it.nombre)
//                binding.contentCuentaCobro.etCedula.setText(it.cedula)
//                binding.contentCuentaCobro.etEmpresa.setText(it.empresa)
//                binding.contentCuentaCobro.etNit.setText(it.nit)
//                binding.contentCuentaCobro.etValor.setText(it.valor)
//                binding.contentCuentaCobro.etConcepto.setText(it.concepto)
//            }
//        }

//        // 🔹 Guardar datos al presionar FAB
//        binding.fab.setOnClickListener { view ->
//            val cuentaCobro = CuentaCobro(
//                nombre = binding.contentCuentaCobro.etNombre.text.toString(),
//                cedula = binding.contentCuentaCobro.etCedula.text.toString(),
//                empresa = binding.contentCuentaCobro.etEmpresa.text.toString(),
//                nit = binding.contentCuentaCobro.etNit.text.toString(),
//                valor = binding.contentCuentaCobro.etValor.text.toString(),
//                concepto = binding.contentCuentaCobro.etConcepto.text.toString()
//            )
//
//            lifecycleScope.launch {
//                db.cuentaCobroDao().insertCuentaCobro(cuentaCobro)
//            }
//
//            Snackbar.make(view, "Datos guardados", Snackbar.LENGTH_LONG).show()
//        }
    }

    override fun onSupportNavigateUp(): Boolean {
        val navController = findNavController(R.id.nav_host_fragment_content_cuenta_cobro)
        return navController.navigateUp(appBarConfiguration) || super.onSupportNavigateUp()
    }
}












//package com.example.myapplication
//
//import android.os.Bundle
//import com.google.android.material.snackbar.Snackbar
//import androidx.appcompat.app.AppCompatActivity
//import androidx.navigation.findNavController
//import androidx.navigation.ui.AppBarConfiguration
//import androidx.navigation.ui.navigateUp
//import androidx.navigation.ui.setupActionBarWithNavController
//import com.example.myapplication.databinding.ActivityCuentaCobroBinding
//
//class CuentaCobroActivity : AppCompatActivity() {
//
//    private lateinit var appBarConfiguration: AppBarConfiguration
//    private lateinit var binding: ActivityCuentaCobroBinding
//
//    override fun onCreate(savedInstanceState: Bundle?) {
//        super.onCreate(savedInstanceState)
//
//        binding = ActivityCuentaCobroBinding.inflate(layoutInflater)
//        setContentView(binding.root)
//
//        setSupportActionBar(binding.toolbar)
//
//        val navController = findNavController(R.id.nav_host_fragment_content_cuenta_cobro)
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
//        val navController = findNavController(R.id.nav_host_fragment_content_cuenta_cobro)
//        return navController.navigateUp(appBarConfiguration)
//                || super.onSupportNavigateUp()
//    }
//}