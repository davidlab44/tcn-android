package com.example.myapplication

import android.content.Intent
import android.os.Environment
import android.widget.Toast
import androidx.core.content.FileProvider
import com.example.myapplication.databinding.ActivityCuentaCobroBinding
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.io.File
import java.io.FileOutputStream
import java.io.IOException
import android.graphics.pdf.PdfDocument

class CuentaCobroActivityHelper(
    private val activity: CuentaCobroActivity,
    private val binding: ActivityCuentaCobroBinding,
    private val userDao: UserDao?
) {

    /**
     * Guarda un registro en la base de datos y actualiza el TextView de consecutivo
     */
    suspend fun saveToDatabase(userName: String, cedula:String,companyName:String,companyNit:String,concepto:String,valor:String,medioDePago:String): Long {
        val dao = userDao ?: return 0L
        return try {
            val id: Long = dao.insert(User(userName = userName,cedula=cedula, companyName=companyName, companyNit = companyNit, concepto = concepto, valor = valor, medioDePago = medioDePago))
            withContext(Dispatchers.Main) {
                binding.tvConsecutivo.text = "Consecutivo: $id"
            }
            id
        } catch (e: Exception) {
            e.printStackTrace()
            0L
        }
    }

    /**
     * Genera un archivo PDF usando el template profesional
     */
    fun generatePdfFile(userName: String,cedula: String, companyName: String,companyNit: String,concepto: String,valor: String,medioDePago: String, recordId: Long): File? {
        val pdfDocument = PdfDocument()
        val pageInfo = PdfDocument.PageInfo.Builder(595, 842, 1).create()
        val page = pdfDocument.startPage(pageInfo)

        // ✅ Dibujar el PDF usando el template profesional
        CuentaCobroTemplate.drawPdfContent(page.canvas, userName, cedula,companyName,companyNit,concepto,valor,medioDePago, recordId)

        pdfDocument.finishPage(page)

        return try {
            val fileName = "cuenta_cobro_${System.currentTimeMillis()}.pdf"
            val file = File(activity.getExternalFilesDir(Environment.DIRECTORY_DOCUMENTS), fileName)
            pdfDocument.writeTo(FileOutputStream(file))
            pdfDocument.close()
            file
        } catch (e: IOException) {
            e.printStackTrace()
            Toast.makeText(activity, "Error al generar PDF", Toast.LENGTH_SHORT).show()
            null
        }
    }

    /**
     * Abre un PDF con un visor de archivos
     */
    fun openPdf(file: File) {
        val uri = FileProvider.getUriForFile(activity, "${activity.packageName}.fileprovider", file)
        val intent = Intent(Intent.ACTION_VIEW).apply {
            setDataAndType(uri, "application/pdf")
            flags = Intent.FLAG_GRANT_READ_URI_PERMISSION
        }
        activity.startActivity(intent)
    }

    /**
     * Comparte un PDF usando Intent
     */
    fun sharePdf(file: File) {
        val uri = FileProvider.getUriForFile(activity, "${activity.packageName}.fileprovider", file)
        val shareIntent = Intent(Intent.ACTION_SEND).apply {
            type = "application/pdf"
            putExtra(Intent.EXTRA_STREAM, uri)
            addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
        }
        activity.startActivity(Intent.createChooser(shareIntent, "Compartir PDF usando"))
    }

    /**
     * Genera el PDF y ejecuta la acción deseada: abrir o compartir
     */
    suspend fun generateAndHandlePdf(
        userName: String,
        cedula:String,
        companyName: String,
        companyNit: String,
        concepto: String,
        valor: String,
        medioDePago: String,
        recordId: Long,
        action: PdfAction
    ) {
        val file = generatePdfFile(userName,cedula, companyName,companyNit,concepto,valor,medioDePago, recordId)
        file?.let {
            when (action) {
                PdfAction.OPEN -> openPdf(it)
                PdfAction.SHARE -> sharePdf(it)
            }
        }
    }

    /**
     * Tipo de acción para el PDF
     */
    enum class PdfAction { OPEN, SHARE }
}





//package com.example.myapplication
//
//import android.content.Intent
//import android.graphics.Canvas
//import android.graphics.Paint
//import android.graphics.pdf.PdfDocument
//import android.net.Uri
//import android.os.Environment
//import android.util.Log
//import android.widget.Toast
//import androidx.core.content.FileProvider
//import com.example.myapplication.databinding.ActivityCuentaCobroBinding
//import kotlinx.coroutines.Dispatchers
//import kotlinx.coroutines.withContext
//import java.io.File
//import java.io.FileOutputStream
//import java.io.IOException
//
//class CuentaCobroActivityHelper(
//    private val activity: CuentaCobroActivity,
//    private val binding: ActivityCuentaCobroBinding,
//    private val userDao: UserDao?
//) {
//
//    // 🔹 Guardar nuevo registro en DB y actualizar TextView
//    suspend fun saveToDatabase(userName: String, companyName: String): Long {
//        val dao = userDao ?: return 0L
//        return try {
//            val id: Long = dao.insert(User(userName = userName, companyName = companyName))
//            withContext(Dispatchers.Main) {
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
//    // 🔹 Generar PDF
//    fun generatePdfFile(userName: String, companyName: String, recordId: Long): File? {
//        val text = "$userName is simply dummy text of the printing and typesetting industry.\n\n" +
//                "$companyName debe a $userName la suma de\n\n" +
//                "1.000.000 de pesos por concepto de\n\n" +
//                "servicios generales\n\n"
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
//        paint.textSize = 18f
//        canvas.drawText("Consecutivo: $recordId", 450f, 50f, paint)
//
//        paint.textSize = 16f
//        var yPos = 100f
//        text.chunked(50).forEach { line ->
//            canvas.drawText(line, 40f, yPos, paint)
//            yPos += 25f
//        }
//
//        pdfDocument.finishPage(page)
//
//        return try {
//            val fileName = "cuenta_cobro_${System.currentTimeMillis()}.pdf"
//            val file = File(activity.getExternalFilesDir(Environment.DIRECTORY_DOCUMENTS), fileName)
//            pdfDocument.writeTo(FileOutputStream(file))
//            pdfDocument.close()
//            file
//        } catch (e: IOException) {
//            Log.e("CuentaCobroActivity", "Error al generar PDF", e)
//            Toast.makeText(activity, "Error al generar PDF", Toast.LENGTH_SHORT).show()
//            null
//        }
//    }
//
//    // 🔹 Abrir PDF
//    fun openPdf(file: File) {
//        val uri: Uri = FileProvider.getUriForFile(activity, "${activity.packageName}.fileprovider", file)
//        val intent = Intent(Intent.ACTION_VIEW).apply {
//            setDataAndType(uri, "application/pdf")
//            flags = Intent.FLAG_GRANT_READ_URI_PERMISSION
//        }
//        activity.startActivity(intent)
//    }
//
//    // 🔹 Compartir PDF
//    fun sharePdf(file: File) {
//        val uri: Uri = FileProvider.getUriForFile(activity, "${activity.packageName}.fileprovider", file)
//        val shareIntent = Intent(Intent.ACTION_SEND).apply {
//            type = "application/pdf"
//            putExtra(Intent.EXTRA_STREAM, uri)
//            addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
//        }
//        activity.startActivity(Intent.createChooser(shareIntent, "Compartir PDF usando"))
//    }
//
//    // 🔹 Generar PDF y ejecutar acción (abrir o compartir)
//    suspend fun generateAndHandlePdf(
//        userName: String,
//        companyName: String,
//        recordId: Long,
//        action: PdfAction
//    ) {
//        val file = generatePdfFile(userName, companyName, recordId)
//        file?.let {
//            when (action) {
//                PdfAction.OPEN -> openPdf(it)
//                PdfAction.SHARE -> sharePdf(it)
//            }
//        }
//    }
//
//    enum class PdfAction { OPEN, SHARE }
//}
