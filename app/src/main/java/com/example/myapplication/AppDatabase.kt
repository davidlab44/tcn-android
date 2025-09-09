package com.example.myapplication

import android.content.Context
import android.util.Log
import android.widget.Toast
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase



@Database(entities = [User::class], version = 4)
abstract class AppDatabase : RoomDatabase() {

    abstract fun userDao(): UserDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase? {
            return INSTANCE ?: synchronized(this) {
                try {
                    val instance = Room.databaseBuilder(
                        context.applicationContext,
                        AppDatabase::class.java,
                        "app_database"
                    )
                        .fallbackToDestructiveMigration()
                        .build()
                    INSTANCE = instance
                    instance
                } catch (e: Exception) {
                    Log.e("AppDatabase", "Error al crear la base de datos", e)
                    null
                }
            }
        }
    }
}




//@Database(entities = [CuentaCobro::class ], version = 9)
//abstract class RecipeDatabase: RoomDatabase() {
//    abstract fun cuentaCobroDao(): CuentaCobroDao
//}



//
//@Database(entities = [CuentaCobro::class], version = 6)
//abstract class AppDatabase : RoomDatabase() {
//    abstract fun cuentaCobroDao(): CuentaCobroDao
//
//    companion object {
//        @Volatile
//        private var INSTANCE: AppDatabase? = null
//
//        fun getDatabase(context: Context): AppDatabase? {
//            return INSTANCE ?: synchronized(this) {
//                try {
//                    val instance = Room.databaseBuilder(
//                        context.applicationContext,
//                        AppDatabase::class.java,
//                        "cuenta_cobro_db"
//                    )
//                        .fallbackToDestructiveMigration()
//                        .build()
//
//                    INSTANCE = instance
//                    instance
//                } catch (e: Exception) {
//                    // Manejo amplio de errores
//                    Log.e("AppDatabase", "Error al crear la base de datos", e)
//
//                    // Mensaje más detallado según el tipo de excepción
//                    when (e) {
//                        is IllegalStateException -> Log.e("AppDatabase", "Posible problema de Room o contexto no válido")
//                        is NullPointerException -> Log.e("AppDatabase", "Null detectado: revisa entidades y DAO")
//                        else -> Log.e("AppDatabase", "Otro tipo de excepción: ${e::class.java.simpleName}")
//                    }
//
//                    // Opción: mostrar un Toast para desarrollo
//                    Toast.makeText(context, "Error al crear la base de datos: ${e.message}", Toast.LENGTH_LONG).show()
//
//                    null // Retorna null si falla
//                }
//            }
//        }
//    }
//}





//@Database(entities = [CuentaCobro::class], version = 6)
//abstract class AppDatabase : RoomDatabase() {
//    abstract fun cuentaCobroDao(): CuentaCobroDao
//
//    companion object {
//        @Volatile
//        private var INSTANCE: AppDatabase? = null
//
//        fun getDatabase(context: Context): AppDatabase {
//            return INSTANCE ?: synchronized(this) {
//                val instance = Room.databaseBuilder(
//                    context.applicationContext,
//                    AppDatabase::class.java,
//                    "cuenta_cobro_db"
//                ).fallbackToDestructiveMigration() // 🔹 Evita errores por versión
//                    .build()
//                INSTANCE = instance
//                instance
//            }
//        }
//    }
//}



//import android.content.Context
//import androidx.room.Database
//import androidx.room.Room
//import androidx.room.RoomDatabase
//
//@Database(entities = [CuentaCobro::class], version = 1)
//abstract class AppDatabase : RoomDatabase() {
//    abstract fun cuentaCobroDao(): CuentaCobroDao
//
//    companion object {
//        @Volatile
//        private var INSTANCE: AppDatabase? = null
//
//        fun getDatabase(context: Context): AppDatabase {
//            return INSTANCE ?: synchronized(this) {
//                val instance = Room.databaseBuilder(
//                    context.applicationContext,
//                    AppDatabase::class.java,
//                    "cuenta_cobro_db"
//                ).build()
//                INSTANCE = instance
//                instance
//            }
//        }
//    }
//}
