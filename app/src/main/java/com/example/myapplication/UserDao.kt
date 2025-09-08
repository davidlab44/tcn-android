package com.example.myapplication
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query



@Dao
interface UserDao {
    @Query("SELECT * FROM cuenta_cobro")
    suspend fun getAll(): List<User>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(user: User): Long   // DEVUELVE Long correctamente
}



//@Dao
//interface UserDao {
//
//    @Insert
//    suspend fun insert(user: User)
//
//    @Query("SELECT * FROM user")
//    suspend fun getAll(): List<User>
//}

