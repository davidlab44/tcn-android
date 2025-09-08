package com.example.myapplication

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "cuenta_cobro")
data class User(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val userName: String = "Lyian"
)

