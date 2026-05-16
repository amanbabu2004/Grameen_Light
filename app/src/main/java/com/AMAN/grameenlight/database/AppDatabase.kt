package com.AMAN.grameenlight.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.AMAN.grameenlight.model.Complaint
import com.AMAN.grameenlight.model.Pole

@Database(entities = [Pole::class, Complaint::class], version = 1, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {

    abstract fun poleDao(): PoleDao
    abstract fun complaintDao(): ComplaintDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "grameen_light_db"
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }
}