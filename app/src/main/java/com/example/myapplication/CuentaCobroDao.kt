//package com.example.myapplication
//import androidx.room.*
//
//
//
//@Dao
//interface UserDao {
//    @Query("SELECT * FROM cuenta_cobro")
//    suspend fun getAll(): List<User>
//
//    @Insert(onConflict = OnConflictStrategy.REPLACE)
//    suspend fun insert(user: User): Long   // 🔹 DEVUELVE ID
//}
//


//@Dao
//interface CuentaCobroDao {
//
//
//    @Query("SELECT * FROM cuenta_cobro")
//    suspend fun getCuentaCobro(): CuentaCobro?
//
//
//    @Insert(onConflict = OnConflictStrategy.REPLACE)
//    suspend fun insertCuentaCobro(cuentaCobro: CuentaCobro)
//}










//import androidx.room.*
//
//@Dao
//interface CuentaCobroDao {
//    @Query("SELECT * FROM cuenta_cobro WHERE id = 1 LIMIT 1")
//    suspend fun getCuentaCobro(): CuentaCobro?
//
//    @Insert(onConflict = OnConflictStrategy.REPLACE)
//    suspend fun insertCuentaCobro(cuentaCobro: CuentaCobro)
//}
