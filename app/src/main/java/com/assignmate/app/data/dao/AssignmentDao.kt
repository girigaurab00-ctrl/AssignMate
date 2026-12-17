package com.assignmate.app.data.dao

import androidx.room.*
import com.assignmate.app.data.entity.AssignmentEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface AssignmentDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(assignment: AssignmentEntity): Long
    @Update
    suspend fun update(assignment: AssignmentEntity)
    @Delete
    suspend fun delete(assignment: AssignmentEntity)

    @Query("SELECT * FROM assignments WHERE status = 'PENDING' ORDER BY dueDate ASC")
    fun getPending(): Flow<List<AssignmentEntity>>

    @Query("SELECT * FROM assignments WHERE status = 'COMPLETED' ORDER BY completedDate DESC")
    fun getCompleted(): Flow<List<AssignmentEntity>>

    @Query("SELECT * FROM assignments WHERE courseId = :courseId AND status = 'PENDING' ORDER BY dueDate ASC")
    fun getPendingByCourse(courseId: Long): Flow<List<AssignmentEntity>>

    @Query("SELECT * FROM assignments WHERE assignmentId = :id")
    suspend fun getById(id: Long): AssignmentEntity?

    @Query("UPDATE assignments SET status = 'COMPLETED', completedDate = :date WHERE assignmentId = :id")
    suspend fun markComplete(id: Long, date: String)

    @Query("SELECT COUNT(*) FROM assignments WHERE courseId = :courseId AND status = 'PENDING'")
    fun getPendingCount(courseId: Long): Flow<Int>
}
