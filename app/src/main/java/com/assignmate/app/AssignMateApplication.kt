package com.assignmate.app

import android.app.Application
import com.assignmate.app.data.database.AssignMateDatabase
import com.assignmate.app.data.repository.AssignmentRepository
import com.assignmate.app.data.repository.CourseRepository

class AssignMateApplication : Application() {
    val database by lazy { AssignMateDatabase.getDatabase(this) }
    val courseRepository by lazy { CourseRepository(database.courseDao()) }
    val assignmentRepository by lazy { AssignmentRepository(database.assignmentDao()) }
}
