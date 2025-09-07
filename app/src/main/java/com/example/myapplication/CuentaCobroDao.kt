import androidx.room.*

@Dao
interface CuentaCobroDao {
    @Query("SELECT * FROM cuenta_cobro WHERE id = 1 LIMIT 1")
    suspend fun getCuentaCobro(): CuentaCobro?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertCuentaCobro(cuentaCobro: CuentaCobro)
}
