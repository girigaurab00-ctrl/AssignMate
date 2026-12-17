package com.assignmate.app.data.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "assignments",
    foreignKeys = [ForeignKey(entity = CourseEntity::class, parentColumns = ["courseId"], childColumns = ["courseId"], onDelete = ForeignKey.CASCADE)],
    indices = [Index("courseId")]
)
data class AssignmentEntity(
    @PrimaryKey(autoGenerate = true) val assignmentId: Long = 0,
    @ColumnInfo(name = "courseId") val courseId: Long,
    @ColumnInfo(name = "title") val title: String,
    @ColumnInfo(name = "dueDate") val dueDate: String,
    @ColumnInfo(name = "priority") val priority: String = "MEDIUM",
    @ColumnInfo(name = "status") val status: String = "PENDING",
    @ColumnInfo(name = "notes") val notes: String = "",
    @ColumnInfo(name = "completedDate") val completedDate: String = ""
)
