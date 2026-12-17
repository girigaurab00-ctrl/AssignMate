package com.assignmate.app.data.repository

import com.assignmate.app.data.dao.CourseDao
import com.assignmate.app.data.entity.CourseEntity
import kotlinx.coroutines.flow.Flow

class CourseRepository(private val courseDao: CourseDao) {
    val allCourses: Flow<List<CourseEntity>> = courseDao.getAllCourses()
    suspend fun insert(course: CourseEntity): Long = courseDao.insert(course)
    suspend fun update(course: CourseEntity) = courseDao.update(course)
    suspend fun delete(course: CourseEntity) = courseDao.delete(course)
    suspend fun getById(id: Long): CourseEntity? = courseDao.getById(id)
}
