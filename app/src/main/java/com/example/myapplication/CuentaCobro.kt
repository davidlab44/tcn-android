package com.example.myapplication

import androidx.room.Entity
import androidx.room.PrimaryKey

//@Entity(tableName = "cuenta_cobro")
//data class CuentaCobro(
//    @PrimaryKey val id: Int = 1, // Siempre 1 registro
//    val nombre: String,
//    val cedula: String,
//    val empresa: String,
//    val nit: String,
//    val valor: String,
//    val concepto: String
//)

@Entity(tableName = "cuenta_cobro")
data class CuentaCobro(
    //@PrimaryKey val id: Int = 1,
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val nombre: String = "ewewewe",
    val cedula: String = "wawawawaw",
    val empresa: String = "wawawaw",
    val nit: String = "awawaw",
    val valor: String = "awawaw",
    val concepto: String = "awawawawa"
)



//import androidx.room.Entity
//import androidx.room.PrimaryKey

//@Entity(tableName = "cuenta_cobro")
//data class CuentaCobro(
//    @PrimaryKey val id: Int = 1, // un solo registro
//    val nombre: String,
//    val cedula: String,
//    val empresa: String,
//    val nit: String,
//    val valor: String,
//    val concepto: String
//)




//import androidx.room.Entity
//import androidx.room.PrimaryKey
//
//@Entity(tableName = "cuenta_cobro")
//data class CuentaCobro(
//    @PrimaryKey(autoGenerate = true) val id: Int = 0, // 🔹 autoGenerate
//    val nombre: String,
//    val cedula: String,
//    val empresa: String,
//    val nit: String,
//    val valor: String,
//    val concepto: String
//)




//import androidx.room.Entity
//import androidx.room.PrimaryKey
//
//@Entity(tableName = "cuenta_cobro")
//data class CuentaCobro(
//    @PrimaryKey val id: Int = 1, // Siempre 1 registro
//    val nombre: String,
//    val cedula: String,
//    val empresa: String,
//    val nit: String,
//    val valor: String,
//    val concepto: String
//)