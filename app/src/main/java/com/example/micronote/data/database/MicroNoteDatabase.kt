package com.example.micronote.data.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.micronote.data.dao.MicroNoteDao
import com.example.micronote.data.entity.MicroNote

@Database(
    entities = [MicroNote::class],
    version = 1,
    exportSchema = false
)
abstract class MicroNoteDatabase : RoomDatabase() {

    abstract fun microNoteDao(): MicroNoteDao

    companion object {
        @Volatile
        private var INSTANCE: MicroNoteDatabase? = null

        fun getDatabase(context: Context): MicroNoteDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    MicroNoteDatabase::class.java,
                    "micro_note_db"
                )
                .fallbackToDestructiveMigration()
                .build()
                INSTANCE = instance
                instance
            }
        }
    }
}
