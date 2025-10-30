package com.sucy.pwd4postest285.roomcitizen


import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase


@Database(entities = [Citizen::class], version = 1, exportSchema = true)
abstract class AppDatabase : RoomDatabase() {
    abstract fun citizenDao(): CitizenDao


    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null


        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "citizen_db"
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }
}