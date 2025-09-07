import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(entities = [CuentaCobro::class], version = 1)
abstract class AppDatabase : RoomDatabase() {
    abstract fun cuentaCobroDao(): CuentaCobroDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "cuenta_cobro_db"
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }
}
