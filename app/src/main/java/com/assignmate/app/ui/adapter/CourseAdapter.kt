package com.assignmate.app.ui.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.assignmate.app.data.entity.CourseEntity
import com.assignmate.app.databinding.ItemCourseBinding

class CourseAdapter(private val onClick: (CourseEntity) -> Unit) : ListAdapter<CourseEntity, CourseAdapter.VH>(DiffCallback) {
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        val b = ItemCourseBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return VH(b)
    }
    override fun onBindViewHolder(h: VH, p: Int) = h.bind(getItem(p))
    inner class VH(private val b: ItemCourseBinding) : RecyclerView.ViewHolder(b.root) {
        fun bind(c: CourseEntity) {
            b.tvCourseName.text = c.name
            b.tvInstructor.text = c.instructor
            b.root.setOnClickListener { onClick(c) }
        }
    }
    object DiffCallback : DiffUtil.ItemCallback<CourseEntity>() {
        override fun areItemsTheSame(o: CourseEntity, n: CourseEntity) = o.courseId == n.courseId
        override fun areContentsTheSame(o: CourseEntity, n: CourseEntity) = o == n
    }
}
