package com.assignmate.app.data.dao

import androidx.room.*
import com.assignmate.app.data.entity.CourseEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface CourseDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(course: CourseEntity): Long
    @Update
    suspend fun update(course: CourseEntity)
    @Delete
    suspend fun delete(course: CourseEntity)
    @Query("SELECT * FROM courses ORDER BY name ASC")
    fun getAllCourses(): Flow<List<CourseEntity>>
    @Query("SELECT * FROM courses WHERE courseId = :id")
    suspend fun getById(id: Long): CourseEntity?
}
