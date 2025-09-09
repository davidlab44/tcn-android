package com.example.myapplication

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.myapplication.databinding.ActivityCuentaCobroBinding
import com.google.android.material.floatingactionbutton.FloatingActionButton
import kotlinx.coroutines.launch

class CuentaCobroActivity : AppCompatActivity() {

    private lateinit var binding: ActivityCuentaCobroBinding
    private var db: AppDatabase? = null
    private var userDao: UserDao? = null
    private lateinit var helper: CuentaCobroActivityHelper
    private var lastRecordId: Long = 0L

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityCuentaCobroBinding.inflate(layoutInflater)
        setContentView(binding.root)
        setSupportActionBar(binding.toolbar)

        db = AppDatabase.getDatabase(this)
        userDao = db?.userDao()
        helper = CuentaCobroActivityHelper(this, binding, userDao)

        // 🔹 Cargar último registro y mostrar ID
        lifecycleScope.launch {
            val lastUser = userDao?.getAll()?.lastOrNull()
            binding.etPrueba.setText(lastUser?.userName ?: "")
            binding.etCedula.setText(lastUser?.cedula ?: "")
            binding.etCompanyName.setText(lastUser?.companyName ?: "")
            binding.etCompanyNit.setText(lastUser?.companyNit ?: "")
            binding.etConcepto.setText(lastUser?.concepto ?: "")
            binding.etValor.setText(lastUser?.valor ?: "")
            binding.etMedioDePago.setText(lastUser?.medioDePago ?: "")
            lastRecordId = lastUser?.id?.toLong() ?: 0L
            binding.tvConsecutivo.text = "Consecutivo: $lastRecordId"
        }

        // 🔹 Listeners de FAB
        binding.fabPdf.setOnClickListener {
            val name = binding.etPrueba.text.toString()
            val cedula = binding.etCedula.text.toString()
            val company = binding.etCompanyName.text.toString()
            val companyNit = binding.etCompanyNit.text.toString()
            val concepto = binding.etConcepto.text.toString()
            val valor = binding.etValor.text.toString()
            val medioDePago = binding.etMedioDePago.text.toString()
            lifecycleScope.launch {
                lastRecordId = helper.saveToDatabase(name, cedula,company,companyNit,concepto,valor,medioDePago)
                helper.generateAndHandlePdf(name, cedula,company,companyNit,concepto,valor,medioDePago, lastRecordId, CuentaCobroActivityHelper.PdfAction.OPEN)
            }
        }

        binding.fabShare.setOnClickListener {
            val name = binding.etPrueba.text.toString()
            val cedula = binding.etCedula.text.toString()
            val company = binding.etCompanyName.text.toString()
            val companyNit = binding.etCompanyNit.text.toString()
            val concepto = binding.etConcepto.text.toString()
            val valor = binding.etValor.text.toString()
            val medioDePago = binding.etMedioDePago.text.toString()
            lifecycleScope.launch {
                lastRecordId = helper.saveToDatabase(name, cedula,company,companyNit,concepto,valor,medioDePago)
                helper.generateAndHandlePdf(name, cedula,company,companyNit,concepto,valor,medioDePago,lastRecordId, CuentaCobroActivityHelper.PdfAction.SHARE)
            }
        }
    }
}




//package com.example.myapplication
//
//import android.content.Intent
//import android.graphics.Canvas
//import android.graphics.Paint
//import android.graphics.pdf.PdfDocument
//import android.net.Uri
//import android.os.Bundle
//import android.os.Environment
//import android.util.Log
//import android.widget.Toast
//import androidx.appcompat.app.AppCompatActivity
//import androidx.lifecycle.lifecycleScope
//import androidx.core.content.FileProvider
//import com.example.myapplication.databinding.ActivityCuentaCobroBinding
//import com.google.android.material.floatingactionbutton.FloatingActionButton
//import kotlinx.coroutines.launch
//import java.io.File
//import java.io.FileOutputStream
//import java.io.IOException
//
//class CuentaCobroActivity : AppCompatActivity() {
//
//    private lateinit var binding: ActivityCuentaCobroBinding
//    private var db: AppDatabase? = null
//    private var userDao: UserDao? = null
//    private var currentUserName: String = "Lyian"
//    private var currentCompanyName: String = "Walltech"
//    private var lastRecordId: Long = 0L
//
//    override fun onCreate(savedInstanceState: Bundle?) {
//        super.onCreate(savedInstanceState)
//        binding = ActivityCuentaCobroBinding.inflate(layoutInflater)
//        setContentView(binding.root)
//        setSupportActionBar(binding.toolbar)
//
//        db = AppDatabase.getDatabase(this)
//        userDao = db?.userDao()
//
//        // 🔹 Cargar último registro y mostrar ID en tvConsecutivo
//        lifecycleScope.launch {
//            val lista = userDao?.getAll() ?: emptyList()
//            val ultimoUsuario = lista.lastOrNull()
//            currentUserName = ultimoUsuario?.userName ?: "Lyian"
//            binding.etPrueba.setText(currentUserName)
//            currentCompanyName = ultimoUsuario?.companyName ?: "Walltech"
//            binding.etPrueba.setText(currentCompanyName)
//            lastRecordId = ultimoUsuario?.id?.toLong() ?: 0L
//            binding.tvConsecutivo.text = "Consecutivo: $lastRecordId"
//        }
//
//        // 🔹 Generar PDF
//        findViewById<FloatingActionButton>(R.id.fabPdf).setOnClickListener {
//            val textFromEditText = binding.etPrueba.text.toString()
//            val textFromEditTextCompanyName = binding.etCompanyName.text.toString()
//            lifecycleScope.launch {
//                val id = saveToDatabase(textFromEditText,textFromEditTextCompanyName)
//                lastRecordId = id
//                val file = generatePdfFile(textFromEditText, textFromEditTextCompanyName, lastRecordId)
//                file?.let { openPdf(it) }
//            }
//        }
//
//        // 🔹 Compartir PDF
//        findViewById<FloatingActionButton>(R.id.fabShare).setOnClickListener {
//            val textFromEditText = binding.etPrueba.text.toString()
//            val textFromEditTextCompanyName = binding.etCompanyName.text.toString()
//            lifecycleScope.launch {
//                val id = saveToDatabase(textFromEditText,textFromEditTextCompanyName)
//                lastRecordId = id
//                val file = generatePdfFile(textFromEditText,textFromEditTextCompanyName, lastRecordId)
//                file?.let { sharePdf(it) }
//            }
//        }
//    }
//
//    // 🔹 Guardar nuevo registro en DB y actualizar el TextView de consecutivo
//    private suspend fun saveToDatabase(userName: String,companyName:String): Long {
//        val dao = userDao ?: return 0L // si userDao es null, retorna 0
//        return try {
//            val id: Long = dao.insert(User(userName = userName,companyName=companyName)) // 🔹 ya devuelve Long
//            runOnUiThread {
//                binding.tvConsecutivo.text = "Consecutivo: $id"
//            }
//            Log.d("CuentaCobroActivity", "Registro insertado con ID: $id")
//            id
//        } catch (e: Exception) {
//            Log.e("CuentaCobroActivity", "Error al insertar en DB", e)
//            0L
//        }
//    }
//
//    // 🔹 Generar archivo PDF con el consecutivo incluido
//    private fun generatePdfFile(userName: String, companyName:String, recordId: Long): File? {
//        val loremText = "$userName is simply dummy text of the printing and typesetting industry. " +
//                "Lorem Ipsum has been the industry's standard dummy text ever since the 1500s. \n \n  " +
//                "$companyName" +
//                "Debe A $userName la sume de \n \n " +
//                "1.000.000  de pesos por concepto de \n \n " +
//                "servicios generales \n \n "
//
//        val pdfDocument = PdfDocument()
//        val pageInfo = PdfDocument.PageInfo.Builder(595, 842, 1).create()
//        val page = pdfDocument.startPage(pageInfo)
//        val canvas: Canvas = page.canvas
//        val paint = Paint()
//
//        // Título
//        paint.textSize = 24f
//        canvas.drawText("Cuenta de Cobro", 40f, 50f, paint)
//
//        // Consecutivo / ID
//        paint.textSize = 18f
//        canvas.drawText("Consecutivo: $recordId", 450f, 50f, paint)
//
//        // Texto principal
//        paint.textSize = 16f
//        val lines = loremText.chunked(50)
//        var yPos = 100f
//        for (line in lines) {
//            canvas.drawText(line, 40f, yPos, paint)
//            yPos += 25f
//        }
//
//        pdfDocument.finishPage(page)
//
//        return try {
//            val fileName = "cuenta_cobro_${System.currentTimeMillis()}.pdf"
//            val file = File(getExternalFilesDir(Environment.DIRECTORY_DOCUMENTS), fileName)
//            pdfDocument.writeTo(FileOutputStream(file))
//            pdfDocument.close()
//            file
//        } catch (e: IOException) {
//            Log.e("CuentaCobroActivity", "Error al generar PDF", e)
//            Toast.makeText(this, "Error al generar PDF", Toast.LENGTH_SHORT).show()
//            null
//        }
//    }
//
//    // 🔹 Abrir PDF
//    private fun openPdf(file: File) {
//        val uri: Uri = FileProvider.getUriForFile(this, "${packageName}.fileprovider", file)
//        val intent = Intent(Intent.ACTION_VIEW).apply {
//            setDataAndType(uri, "application/pdf")
//            flags = Intent.FLAG_GRANT_READ_URI_PERMISSION
//        }
//        startActivity(intent)
//    }
//
//    // 🔹 Compartir PDF
//    private fun sharePdf(file: File) {
//        val uri: Uri = FileProvider.getUriForFile(this, "${packageName}.fileprovider", file)
//        val shareIntent = Intent(Intent.ACTION_SEND).apply {
//            type = "application/pdf"
//            putExtra(Intent.EXTRA_STREAM, uri)
//            addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
//        }
//        startActivity(Intent.createChooser(shareIntent, "Compartir PDF usando"))
//    }
//}




//package com.example.myapplication
//
//import android.content.Intent
//import android.graphics.Canvas
//import android.graphics.Paint
//import android.graphics.pdf.PdfDocument
//import android.net.Uri
//import android.os.Bundle
//import android.os.Environment
//import android.util.Log
//import android.widget.Toast
//import androidx.appcompat.app.AppCompatActivity
//import androidx.lifecycle.lifecycleScope
//import androidx.core.content.FileProvider
//import com.example.myapplication.databinding.ActivityCuentaCobroBinding
//import com.google.android.material.floatingactionbutton.FloatingActionButton
//import kotlinx.coroutines.launch
//import java.io.File
//import java.io.FileOutputStream
//import java.io.IOException
//
//class CuentaCobroActivity : AppCompatActivity() {
//
//    private lateinit var binding: ActivityCuentaCobroBinding
//    private var db: AppDatabase? = null
//    private var userDao: UserDao? = null
//    private var currentUserName: String = "Lyian"
//    private var lastRecordId: Long = 0L
//
//    override fun onCreate(savedInstanceState: Bundle?) {
//        super.onCreate(savedInstanceState)
//        binding = ActivityCuentaCobroBinding.inflate(layoutInflater)
//        setContentView(binding.root)
//        setSupportActionBar(binding.toolbar)
//
//        db = AppDatabase.getDatabase(this)
//        userDao = db?.userDao()
//
//        // 🔹 Cargar último registro y mostrar ID en tvConsecutivo
//        lifecycleScope.launch {
//            val lista = userDao?.getAll() ?: emptyList()
//            val ultimoUsuario = lista.lastOrNull()
//            currentUserName = ultimoUsuario?.userName ?: "Lyian"
//            binding.etPrueba.setText(currentUserName)
//            lastRecordId = ultimoUsuario?.id?.toLong() ?: 0L
//            binding.tvConsecutivo.text = "Consecutivo: $lastRecordId"
//        }
//
//        // 🔹 Generar PDF
//        findViewById<FloatingActionButton>(R.id.fabPdf).setOnClickListener {
//            val textFromEditText = binding.etPrueba.text.toString()
//            lifecycleScope.launch {
//                val id = saveToDatabase(textFromEditText)
//                lastRecordId = id
//                val file = generatePdfFile(textFromEditText, lastRecordId)
//                file?.let { openPdf(it) }
//            }
//        }
//
//        // 🔹 Compartir PDF
//        findViewById<FloatingActionButton>(R.id.fabShare).setOnClickListener {
//            val textFromEditText = binding.etPrueba.text.toString()
//            lifecycleScope.launch {
//                val id = saveToDatabase(textFromEditText)
//                lastRecordId = id
//                val file = generatePdfFile(textFromEditText, lastRecordId)
//                file?.let { sharePdf(it) }
//            }
//        }
//    }
//
//
//
//    // 🔹 Generar archivo PDF con el consecutivo incluido
//    private fun generatePdfFile(userName: String, recordId: Long): File? {
//        val loremText = "$userName is simply dummy text of the printing and typesetting industry. " +
//                "Lorem Ipsum has been the industry's standard dummy text ever since the 1500s."
//
//        val pdfDocument = PdfDocument()
//        val pageInfo = PdfDocument.PageInfo.Builder(595, 842, 1).create()
//        val page = pdfDocument.startPage(pageInfo)
//        val canvas: Canvas = page.canvas
//        val paint = Paint()
//
//        // Título
//        paint.textSize = 24f
//        canvas.drawText("Cuenta de Cobro", 40f, 50f, paint)
//
//        // Consecutivo / ID
//        paint.textSize = 18f
//        canvas.drawText("Consecutivo: $recordId", 450f, 50f, paint)
//
//        // Texto principal
//        paint.textSize = 16f
//        val lines = loremText.chunked(50)
//        var yPos = 100f
//        for (line in lines) {
//            canvas.drawText(line, 40f, yPos, paint)
//            yPos += 25f
//        }
//
//        pdfDocument.finishPage(page)
//
//        return try {
//            val fileName = "cuenta_cobro_${System.currentTimeMillis()}.pdf"
//            val file = File(getExternalFilesDir(Environment.DIRECTORY_DOCUMENTS), fileName)
//            pdfDocument.writeTo(FileOutputStream(file))
//            pdfDocument.close()
//            file
//        } catch (e: IOException) {
//            Log.e("CuentaCobroActivity", "Error al generar PDF", e)
//            Toast.makeText(this, "Error al generar PDF", Toast.LENGTH_SHORT).show()
//            null
//        }
//    }
//
//    // 🔹 Abrir PDF
//    private fun openPdf(file: File) {
//        val uri: Uri = FileProvider.getUriForFile(this, "${packageName}.fileprovider", file)
//        val intent = Intent(Intent.ACTION_VIEW).apply {
//            setDataAndType(uri, "application/pdf")
//            flags = Intent.FLAG_GRANT_READ_URI_PERMISSION
//        }
//        startActivity(intent)
//    }
//
//    // 🔹 Compartir PDF
//    private fun sharePdf(file: File) {
//        val uri: Uri = FileProvider.getUriForFile(this, "${packageName}.fileprovider", file)
//        val shareIntent = Intent(Intent.ACTION_SEND).apply {
//            type = "application/pdf"
//            putExtra(Intent.EXTRA_STREAM, uri)
//            addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
//        }
//        startActivity(Intent.createChooser(shareIntent, "Compartir PDF usando"))
//    }
//}
//






//package com.example.myapplication
//
//import android.content.Intent
//import android.graphics.Canvas
//import android.graphics.Paint
//import android.graphics.pdf.PdfDocument
//import android.net.Uri
//import android.os.Bundle
//import android.os.Environment
//import android.util.Log
//import android.widget.Toast
//import androidx.appcompat.app.AppCompatActivity
//import androidx.lifecycle.lifecycleScope
//import androidx.core.content.FileProvider
//import com.example.myapplication.databinding.ActivityCuentaCobroBinding
//import com.google.android.material.floatingactionbutton.FloatingActionButton
//import kotlinx.coroutines.launch
//import java.io.File
//import java.io.FileOutputStream
//import java.io.IOException
//
//class CuentaCobroActivity : AppCompatActivity() {
//
//    private lateinit var binding: ActivityCuentaCobroBinding
//    private var db: AppDatabase? = null
//    private var userDao: UserDao? = null
//    private var currentUserName: String = "Lyian"
//
//    override fun onCreate(savedInstanceState: Bundle?) {
//        super.onCreate(savedInstanceState)
//        binding = ActivityCuentaCobroBinding.inflate(layoutInflater)
//        setContentView(binding.root)
//        setSupportActionBar(binding.toolbar)
//
//        db = AppDatabase.getDatabase(this)
//        userDao = db?.userDao()
//
//        // 🔹 Cargar último registro
//        lifecycleScope.launch {
//            val lista = userDao?.getAll() ?: emptyList()
//            val ultimoUsuario = lista.lastOrNull()
//            currentUserName = ultimoUsuario?.userName ?: "Lyian"
//            binding.etPrueba.setText(currentUserName)
//        }
//
//        // 🔹 Generar PDF
//        findViewById<FloatingActionButton>(R.id.fabPdf).setOnClickListener {
//            val textFromEditText = binding.etPrueba.text.toString()
//
//            lifecycleScope.launch {
//                saveToDatabase(textFromEditText) // 🔹 Guardar en DB antes de generar PDF
//                val file = generatePdfFile(textFromEditText)
//                file?.let { openPdf(it) }
//            }
//        }
//
//        // 🔹 Compartir PDF
//        findViewById<FloatingActionButton>(R.id.fabShare).setOnClickListener {
//            val textFromEditText = binding.etPrueba.text.toString()
//
//            lifecycleScope.launch {
//                saveToDatabase(textFromEditText) // 🔹 Guardar en DB antes de compartir
//                val file = generatePdfFile(textFromEditText)
//                file?.let { sharePdf(it) }
//            }
//        }
//    }
//
//    // 🔹 Guardar nuevo registro en DB
//    private suspend fun saveToDatabase(userName: String) {
//        try {
//            userDao?.insert(User(userName = userName))
//            Log.d("CuentaCobroActivity", "Registro insertado: $userName")
//        } catch (e: Exception) {
//            Log.e("CuentaCobroActivity", "Error al insertar en DB", e)
//        }
//    }
//
//    // 🔹 Generar archivo PDF
//    private fun generatePdfFile(userName: String): File? {
//        val loremText = "$userName is simply dummy text of the printing and typesetting industry. " +
//                "Lorem Ipsum has been the industry's standard dummy text ever since the 1500s."
//
//        val pdfDocument = PdfDocument()
//        val pageInfo = PdfDocument.PageInfo.Builder(595, 842, 1).create()
//        val page = pdfDocument.startPage(pageInfo)
//        val canvas: Canvas = page.canvas
//        val paint = Paint()
//
//        paint.textSize = 24f
//        canvas.drawText("Cuenta de Cobro", 40f, 50f, paint)
//
//        paint.textSize = 16f
//        val lines = loremText.chunked(50)
//        var yPos = 100f
//        for (line in lines) {
//            canvas.drawText(line, 40f, yPos, paint)
//            yPos += 25f
//        }
//
//        pdfDocument.finishPage(page)
//
//        return try {
//            val fileName = "cuenta_cobro_${System.currentTimeMillis()}.pdf"
//            val file = File(getExternalFilesDir(Environment.DIRECTORY_DOCUMENTS), fileName)
//            pdfDocument.writeTo(FileOutputStream(file))
//            pdfDocument.close()
//            file
//        } catch (e: IOException) {
//            Log.e("CuentaCobroActivity", "Error al generar PDF", e)
//            Toast.makeText(this, "Error al generar PDF", Toast.LENGTH_SHORT).show()
//            null
//        }
//    }
//
//    // 🔹 Abrir PDF
//    private fun openPdf(file: File) {
//        val uri: Uri = FileProvider.getUriForFile(this, "${packageName}.fileprovider", file)
//        val intent = Intent(Intent.ACTION_VIEW).apply {
//            setDataAndType(uri, "application/pdf")
//            flags = Intent.FLAG_GRANT_READ_URI_PERMISSION
//        }
//        startActivity(intent)
//    }
//
//    // 🔹 Compartir PDF
//    private fun sharePdf(file: File) {
//        val uri: Uri = FileProvider.getUriForFile(this, "${packageName}.fileprovider", file)
//        val shareIntent = Intent(Intent.ACTION_SEND).apply {
//            type = "application/pdf"
//            putExtra(Intent.EXTRA_STREAM, uri)
//            addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
//        }
//        startActivity(Intent.createChooser(shareIntent, "Compartir PDF usando"))
//    }
//}





//package com.example.myapplication
//
//import androidx.lifecycle.lifecycleScope
//import com.example.myapplication.AppDatabase
//import com.example.myapplication.UserDao
//import kotlinx.coroutines.launch
//import com.example.myapplication.R
//import android.content.Intent
//import android.graphics.Canvas
//import android.graphics.Paint
//import android.graphics.pdf.PdfDocument
//import android.net.Uri
//import android.os.Bundle
//import android.os.Environment
//import android.util.Log
//import android.widget.Toast
//import androidx.appcompat.app.AppCompatActivity
//import androidx.lifecycle.lifecycleScope
//import com.example.myapplication.databinding.ActivityCuentaCobroBinding
//import com.google.android.material.floatingactionbutton.FloatingActionButton
//import androidx.core.content.FileProvider
//import kotlinx.coroutines.launch
//import java.io.File
//import java.io.FileOutputStream
//import java.io.IOException
//
//class CuentaCobroActivity : AppCompatActivity() {
//
//    private lateinit var binding: ActivityCuentaCobroBinding
//    private var db: AppDatabase? = null
//    private var userDao: UserDao? = null
//    private var currentUserName: String = "Lyian"
//
//    override fun onCreate(savedInstanceState: Bundle?) {
//        super.onCreate(savedInstanceState)
//        binding = ActivityCuentaCobroBinding.inflate(layoutInflater)
//        setContentView(binding.root)
//        setSupportActionBar(binding.toolbar)
//
//        // 🔹 Configuración DB
//        db = AppDatabase.getDatabase(this)
//        userDao = db?.userDao()
//
//        // 🔹 Cargar último usuario
//        lifecycleScope.launch {
//            val lista = userDao?.getAll() ?: emptyList()
//            val ultimoUsuario = lista.lastOrNull()
//            currentUserName = ultimoUsuario?.userName ?: "Lyian"
//            binding.etPrueba.setText(currentUserName)
//        }
//
//        // 🔹 Botón Abrir PDF
//        findViewById<FloatingActionButton>(R.id.fabPdf).setOnClickListener {
//            val file = generatePdfFile(currentUserName)
//            file?.let { openPdf(it) }
//        }
//
//        // 🔹 Botón Compartir PDF
//        findViewById<FloatingActionButton>(R.id.fabShare).setOnClickListener {
//            val file = generatePdfFile(currentUserName)
//            file?.let { sharePdf(it) }
//        }
//    }
//
//    // 🔹 Generar archivo PDF
//    private fun generatePdfFile(userName: String): File? {
//        val loremText = "$userName is simply dummy text of the printing and typesetting industry. " +
//                "Lorem Ipsum has been the industry's standard dummy text ever since the 1500s."
//
//        val pdfDocument = PdfDocument()
//        val pageInfo = PdfDocument.PageInfo.Builder(595, 842, 1).create()
//        val page = pdfDocument.startPage(pageInfo)
//        val canvas: Canvas = page.canvas
//        val paint = Paint()
//
//        paint.textSize = 24f
//        canvas.drawText("Cuenta de Cobro", 40f, 50f, paint)
//
//        paint.textSize = 16f
//        val lines = loremText.chunked(50)
//        var yPos = 100f
//        for (line in lines) {
//            canvas.drawText(line, 40f, yPos, paint)
//            yPos += 25f
//        }
//
//        pdfDocument.finishPage(page)
//
//        return try {
//            val fileName = "cuenta_cobro_${System.currentTimeMillis()}.pdf"
//            val file = File(getExternalFilesDir(Environment.DIRECTORY_DOCUMENTS), fileName)
//            pdfDocument.writeTo(FileOutputStream(file))
//            pdfDocument.close()
//            file
//        } catch (e: IOException) {
//            Log.e("CuentaCobroActivity", "Error al generar PDF", e)
//            Toast.makeText(this, "Error al generar PDF", Toast.LENGTH_SHORT).show()
//            null
//        }
//    }
//
//    // 🔹 Abrir PDF
//    private fun openPdf(file: File) {
//        val uri: Uri = FileProvider.getUriForFile(this, "${packageName}.fileprovider", file)
//        val intent = Intent(Intent.ACTION_VIEW).apply {
//            setDataAndType(uri, "application/pdf")
//            flags = Intent.FLAG_GRANT_READ_URI_PERMISSION
//        }
//        startActivity(intent)
//    }
//
//    // 🔹 Compartir PDF
//    private fun sharePdf(file: File) {
//        val uri: Uri = FileProvider.getUriForFile(this, "${packageName}.fileprovider", file)
//        val shareIntent = Intent(Intent.ACTION_SEND).apply {
//            type = "application/pdf"
//            putExtra(Intent.EXTRA_STREAM, uri)
//            addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
//        }
//        startActivity(Intent.createChooser(shareIntent, "Compartir PDF usando"))
//    }
//}





//package com.example.myapplication
//import android.content.Intent
//import android.graphics.Canvas
//import android.graphics.Paint
//import android.graphics.pdf.PdfDocument
//import android.net.Uri
//import android.os.Bundle
//import android.os.Environment
//import android.util.Log
//import android.widget.Toast
//import androidx.appcompat.app.AppCompatActivity
//import androidx.core.content.FileProvider
//import androidx.lifecycle.lifecycleScope
//import com.example.myapplication.AppDatabase
//import com.example.myapplication.UserDao
//import com.example.myapplication.databinding.ActivityCuentaCobroBinding
//import com.google.android.material.floatingactionbutton.FloatingActionButton
//import kotlinx.coroutines.launch
//import java.io.File
//import java.io.FileOutputStream
//import java.io.IOException
//import com.example.myapplication.R
//
////class CuentaCobroActivity : AppCompatActivity() {
//class CuentaCobroActivity : AppCompatActivity() {
//    private var db: AppDatabase? = null
//    private var userDao: UserDao? = null
//    private lateinit var binding: ActivityCuentaCobroBinding
//    private var currentUserName: String = "Lyian"
//
//    override fun onCreate(savedInstanceState: Bundle?) {
//        super.onCreate(savedInstanceState)
//        binding = ActivityCuentaCobroBinding.inflate(layoutInflater)
//        setContentView(binding.root)
//        setSupportActionBar(binding.toolbar)
//
//        // Inicializar DB
//        db = AppDatabase.getDatabase(this)
//        userDao = db?.userDao()
//        // 🔹 Cargar nombre de la DB
//        lifecycleScope.launch {
//            val lista = userDao?.getAll() ?: emptyList()
//            val ultimoUsuario = lista.lastOrNull()
//            currentUserName = ultimoUsuario?.userName ?: "Lyian"
//            binding.etPrueba.setText(currentUserName)
//        }
//        // 🔹 Botón Generar PDF
//        val fabPdf = findViewById<FloatingActionButton>(R.id.fabPdf)
//        fabPdf.setOnClickListener {
//            generatePdf(currentUserName)
//        }
//
//        // 🔹 Botón Logout
//        binding.fabLogout.setOnClickListener { finish() }
//    }
//
//    private fun generatePdf(userName: String) {
//        val loremText = "$userName is simply dummy text of the printing and typesetting industry. " +
//                "Lorem Ipsum has been the industry's standard dummy text ever since the 1500s."
//
//        val pdfDocument = PdfDocument()
//        val pageInfo = PdfDocument.PageInfo.Builder(595, 842, 1).create() // A4
//        val page = pdfDocument.startPage(pageInfo)
//        val canvas: Canvas = page.canvas
//        val paint = Paint()
//
//        paint.textSize = 24f
//        canvas.drawText("Cuenta de Cobro", 40f, 50f, paint)
//
//        // 🔹 Texto
//        paint.textSize = 16f
//        val lines = loremText.chunked(50)
//        var yPos = 100f
//        for (line in lines) {
//            canvas.drawText(line, 40f, yPos, paint)
//            yPos += 25f
//        }
//
//        pdfDocument.finishPage(page)
//
//        try {
//            val fileName = "cuenta_cobro_${System.currentTimeMillis()}.pdf"
//            val file = File(getExternalFilesDir(Environment.DIRECTORY_DOCUMENTS), fileName)
//            pdfDocument.writeTo(FileOutputStream(file))
//            pdfDocument.close()
//
//            Toast.makeText(this, "PDF generado: ${file.name}", Toast.LENGTH_LONG).show()
//
//            // 🔹 Preparar para compartir
//            val uri: Uri = FileProvider.getUriForFile(
//                this,
//                "${packageName}.fileprovider",
//                file
//            )
//
//            val shareIntent = Intent(Intent.ACTION_SEND).apply {
//                type = "application/pdf"
//                putExtra(Intent.EXTRA_STREAM, uri)
//                addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
//            }
//
//            startActivity(Intent.createChooser(shareIntent, "Compartir PDF usando"))
//
//        } catch (e: IOException) {
//            Log.e("CuentaCobroActivity", "Error al generar PDF", e)
//            Toast.makeText(this, "Error al generar PDF", Toast.LENGTH_SHORT).show()
//        }
//    }
//





//    private fun generatePdf(userName: String) {
//        val loremText = "$userName is simply dummy text of the printing and typesetting industry. " +
//                "Lorem Ipsum has been the industry's standard dummy text ever since the 1500s."
//
//        val pdfDocument = PdfDocument()
//        val pageInfo = PdfDocument.PageInfo.Builder(595, 842, 1).create() // A4
//        val page = pdfDocument.startPage(pageInfo)
//        val canvas: Canvas = page.canvas
//        val paint = Paint()
//
//        // 🔹 Título
//        paint.textSize = 24f
//        canvas.drawText("Cuenta de Cobro", 40f, 50f, paint)
//
//        // 🔹 Texto
//        paint.textSize = 16f
//        val lines = loremText.chunked(50) // Divide en líneas cada 50 caracteres
//        var yPos = 100f
//        for (line in lines) {
//            canvas.drawText(line, 40f, yPos, paint)
//            yPos += 25f
//        }
//
//        pdfDocument.finishPage(page)
//
//        try {
//            val fileName = "cuenta_cobro_${System.currentTimeMillis()}.pdf"
//            val file = File(getExternalFilesDir(Environment.DIRECTORY_DOCUMENTS), fileName)
//            pdfDocument.writeTo(FileOutputStream(file))
//            pdfDocument.close()
//
//            Toast.makeText(this, "PDF generado: ${file.name}", Toast.LENGTH_LONG).show()
//
//            // 🔹 Abrir PDF
//            val uri: Uri = FileProvider.getUriForFile(
//                this,
//                "${packageName}.fileprovider",
//                file
//            )
//            val intent = Intent(Intent.ACTION_VIEW).apply {
//                setDataAndType(uri, "application/pdf")
//                flags = Intent.FLAG_GRANT_READ_URI_PERMISSION
//            }
//            startActivity(intent)
//
//        } catch (e: IOException) {
//            Log.e("CuentaCobroActivity", "Error al generar PDF", e)
//            Toast.makeText(this, "Error al generar PDF", Toast.LENGTH_SHORT).show()
//        }
//    }
//}





//package com.example.myapplication
//import android.os.Bundle
//import android.util.Log
//import android.widget.Toast
//import androidx.appcompat.app.AppCompatActivity
//import androidx.lifecycle.lifecycleScope
//import com.example.myapplication.databinding.ActivityCuentaCobroBinding
//import com.google.android.material.floatingactionbutton.FloatingActionButton
//import com.google.android.material.snackbar.Snackbar
//import kotlinx.coroutines.launch
//import android.text.Editable
//import android.text.TextWatcher
//import kotlinx.coroutines.launch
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
//        // 🔹 Cargar último registro al abrir
//        lifecycleScope.launch {
//            try {
//                val lista = userDao?.getAll() ?: emptyList()
//                val ultimoUsuario = lista.lastOrNull() // Tomar el último
//                val textoInicial = ultimoUsuario?.userName ?: "Lyian"
//                binding.etPrueba.setText(textoInicial)
//                Log.d("CuentaCobroActivity", "Texto cargado: $textoInicial")
//            } catch (e: Exception) {
//                Log.e("CuentaCobroActivity", "Error al cargar datos", e)
//            }
//        }
//
//        // 🔹 Guardar automáticamente al cambiar texto
//        binding.etPrueba.addTextChangedListener(object : TextWatcher {
//            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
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


