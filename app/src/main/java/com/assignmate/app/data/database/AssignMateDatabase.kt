package com.assignmate.app.data.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.assignmate.app.data.dao.AssignmentDao
import com.assignmate.app.data.dao.CourseDao
import com.assignmate.app.data.entity.AssignmentEntity
import com.assignmate.app.data.entity.CourseEntity

@Database(entities = [CourseEntity::class, AssignmentEntity::class], version = 1, exportSchema = false)
abstract class AssignMateDatabase : RoomDatabase() {
    abstract fun courseDao(): CourseDao
    abstract fun assignmentDao(): AssignmentDao

    companion object {
        @Volatile private var INSTANCE: AssignMateDatabase? = null
        fun getDatabase(context: Context): AssignMateDatabase = INSTANCE ?: synchronized(this) {
            Room.databaseBuilder(context.applicationContext, AssignMateDatabase::class.java, "assignmate_database")
                .fallbackToDestructiveMigration().build().also { INSTANCE = it }
        }
    }
}
