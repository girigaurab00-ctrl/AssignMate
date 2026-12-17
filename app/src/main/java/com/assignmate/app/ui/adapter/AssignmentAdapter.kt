package com.assignmate.app.ui.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.assignmate.app.data.entity.AssignmentEntity
import com.assignmate.app.databinding.ItemAssignmentBinding

class AssignmentAdapter(private val onClick: (AssignmentEntity) -> Unit) : ListAdapter<AssignmentEntity, AssignmentAdapter.VH>(DiffCallback) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        val b = ItemAssignmentBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return VH(b)
    }

    override fun onBindViewHolder(holder: VH, position: Int) = holder.bind(getItem(position))

    inner class VH(private val b: ItemAssignmentBinding) : RecyclerView.ViewHolder(b.root) {
        fun bind(a: AssignmentEntity) {
            b.tvTitle.text = a.title
            b.tvDueDate.text = "Due: ${a.dueDate}"
            b.tvPriority.text = a.priority
            b.root.setOnClickListener { onClick(a) }
        }
    }

    object DiffCallback : DiffUtil.ItemCallback<AssignmentEntity>() {
        override fun areItemsTheSame(old: AssignmentEntity, new: AssignmentEntity) = old.assignmentId == new.assignmentId
        override fun areContentsTheSame(old: AssignmentEntity, new: AssignmentEntity) = old == new
    }
}
