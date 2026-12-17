package com.assignmate.app.data.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "courses")
data class CourseEntity(
    @PrimaryKey(autoGenerate = true) val courseId: Long = 0,
    @ColumnInfo(name = "name") val name: String,
    @ColumnInfo(name = "instructor") val instructor: String = "",
    @ColumnInfo(name = "color") val color: String = "#FF3B30"
)
