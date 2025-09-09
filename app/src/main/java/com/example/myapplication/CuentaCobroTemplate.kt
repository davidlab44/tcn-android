package com.example.myapplication

import android.graphics.*

object CuentaCobroTemplate {

    /**
     * Dibuja un PDF tipo factura profesional.
     * @param canvas Canvas donde se dibuja
     * @param userName Nombre del cliente
     * @param companyName Nombre de la empresa
     * @param recordId Consecutivo
     */
    fun drawPdfContent(canvas: Canvas, userName: String, cedula:String,companyName: String,companyNit: String,concepto: String,valor:String, medioDePago:String, recordId: Long) {

        // 📌 Márgenes y posición inicial
        val marginLeft = 40f
        val marginRight = 555f
        var yPos = 50f

        // 🎨 Fondo de encabezado
        val headerBg = Paint().apply { color = Color.parseColor("#E0E0E0") }
        canvas.drawRect(marginLeft, yPos - 20f, marginRight, yPos + 50f, headerBg)

        // 🎨 Título de la factura
        val titlePaint = Paint().apply {
            color = Color.BLACK
            textSize = 24f
            typeface = Typeface.create(Typeface.DEFAULT, Typeface.BOLD)
        }
        canvas.drawText("CUENTA DE COBRO", marginLeft + 10f, yPos + 20f, titlePaint)

        // 🎨 Línea separadora
        val linePaint = Paint().apply {
            color = Color.GRAY
            strokeWidth = 1f
        }
        canvas.drawLine(marginLeft, yPos + 40f, marginRight, yPos + 40f, linePaint)



        // 📌 Subtítulos (empresa y cliente) – versión corregida
        yPos += 70f
        val subtitlePaint = Paint().apply {
            color = Color.BLACK
            textSize = 16f
            typeface = Typeface.create(Typeface.DEFAULT, Typeface.NORMAL)
        }

// Empresa
        canvas.drawText(companyName.uppercase(), marginLeft, yPos, subtitlePaint)
        yPos += 20f
        canvas.drawText("Identificada con Nit/Ced: $companyNit", marginLeft, yPos, subtitlePaint)
        yPos += 30f

// Cliente
        canvas.drawText("Debe a:", marginLeft, yPos, subtitlePaint)
        yPos += 20f
        canvas.drawText(userName, marginLeft, yPos, subtitlePaint)
        yPos += 20f
        canvas.drawText("Identificado con C.C.: $cedula", marginLeft, yPos, subtitlePaint)
        yPos += 30f

// Concepto y pago
        canvas.drawText("La suma de: $valor", marginLeft, yPos, subtitlePaint)
        yPos += 20f
        canvas.drawText("Por concepto de: $concepto", marginLeft, yPos, subtitlePaint)
        yPos += 20f
        canvas.drawText("Medio de pago: $medioDePago", marginLeft, yPos, subtitlePaint)
        yPos += 30f
        yPos += 70f
        val tablePaint = Paint().apply {
            color = Color.LTGRAY
            style = Paint.Style.FILL
        }
        canvas.drawRect(marginLeft, yPos, marginRight, yPos + 25f, tablePaint)

        val tableTextPaint = Paint().apply {
            color = Color.BLACK
            textSize = 14f
            typeface = Typeface.create(Typeface.DEFAULT, Typeface.BOLD)
        }
        canvas.drawText("Concepto", marginLeft + 10f, yPos + 18f, tableTextPaint)
        canvas.drawText("Cantidad", marginRight - 150f, yPos + 18f, tableTextPaint)
        canvas.drawText("Valor", marginRight - 70f, yPos + 18f, tableTextPaint)

        // 📌 Fila de contenido
        yPos += 25f
        val rowPaint = Paint().apply {
            color = Color.WHITE
            style = Paint.Style.FILL
        }
        canvas.drawRect(marginLeft, yPos, marginRight, yPos + 25f, rowPaint)

        val rowTextPaint = Paint().apply {
            color = Color.BLACK
            textSize = 14f
        }
        canvas.drawText(concepto, marginLeft + 10f, yPos + 18f, rowTextPaint)
        canvas.drawText("1", marginRight - 150f, yPos + 18f, rowTextPaint)
        canvas.drawText(valor, marginRight - 70f, yPos + 18f, rowTextPaint)

        // 📌 Línea separadora antes de total
        yPos += 35f
        canvas.drawLine(marginLeft, yPos, marginRight, yPos, linePaint)

        // 📌 Total
        val totalPaint = Paint().apply {
            color = Color.BLACK
            textSize = 16f
            typeface = Typeface.create(Typeface.DEFAULT, Typeface.BOLD)
        }
        canvas.drawText("TOTAL: $valor", marginRight - 200f, yPos + 25f, totalPaint)

        // 📌 Mensaje final
        yPos += 60f
        val contentPaint = Paint().apply {
            color = Color.BLACK
            textSize = 14f
        }
        val contentText = "Gracias por su preferencia.\n"
        contentText.split("\n").forEach { line ->
            canvas.drawText(line, marginLeft, yPos, contentPaint)
            yPos += 20f
        }
    }
}
