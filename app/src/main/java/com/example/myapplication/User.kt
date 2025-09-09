package com.example.myapplication

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "cuenta_cobro")
data class User(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val userName: String = "Lyian",
    val cedula: String = "1234567890",
    val companyName: String = "Walltech",
    val companyNit: String = "987654321",
    val concepto: String = "",
    val valor: String = "",
    val medioDePago: String = "",
)

