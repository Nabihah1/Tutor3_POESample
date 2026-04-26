package Data.database

import androidx.room.Database
import Data.Dao.ExpenseDao
import Data.Dao.MonthlyDao
import Data.Dao.UserDao
import android.content.Context
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.tutor3_poesample.data.Expense
import com.example.tutor3_poesample.data.MonthlyGoal
import com.example.tutor3_poesample.data.User

@Database(
    entities = [User::class, Expense::class, MonthlyGoal::class],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {


    abstract fun userDao(): UserDao
    abstract fun expenseDao(): ExpenseDao
    abstract fun monthlyGoalDao(): MonthlyDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "tracker_datase"
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }

}
