package com.assignmate.app.data.repository

import com.assignmate.app.data.dao.AssignmentDao
import com.assignmate.app.data.entity.AssignmentEntity
import kotlinx.coroutines.flow.Flow

class AssignmentRepository(private val assignmentDao: AssignmentDao) {
    val pending: Flow<List<AssignmentEntity>> = assignmentDao.getPending()
    val completed: Flow<List<AssignmentEntity>> = assignmentDao.getCompleted()
    fun getPendingByCourse(courseId: Long): Flow<List<AssignmentEntity>> = assignmentDao.getPendingByCourse(courseId)
    fun getPendingCount(courseId: Long): Flow<Int> = assignmentDao.getPendingCount(courseId)
    suspend fun insert(a: AssignmentEntity): Long = assignmentDao.insert(a)
    suspend fun update(a: AssignmentEntity) = assignmentDao.update(a)
    suspend fun getById(id: Long): AssignmentEntity? = assignmentDao.getById(id)
    suspend fun markComplete(id: Long, date: String) = assignmentDao.markComplete(id, date)
}
