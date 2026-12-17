package com.assignmate.app.ui.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.assignmate.app.data.entity.AssignmentEntity
import com.assignmate.app.databinding.ItemCompletedBinding

class CompletedAdapter : ListAdapter<AssignmentEntity, CompletedAdapter.VH>(DiffCallback) {
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        val b = ItemCompletedBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return VH(b)
    }
    override fun onBindViewHolder(h: VH, p: Int) = h.bind(getItem(p))
    inner class VH(private val b: ItemCompletedBinding) : RecyclerView.ViewHolder(b.root) {
        fun bind(a: AssignmentEntity) {
            b.tvTitle.text = "✅ ${a.title}"
            b.tvDue.text = "Due: ${a.dueDate}  |  Done: ${a.completedDate}"
        }
    }
    object DiffCallback : DiffUtil.ItemCallback<AssignmentEntity>() {
        override fun areItemsTheSame(o: AssignmentEntity, n: AssignmentEntity) = o.assignmentId == n.assignmentId
        override fun areContentsTheSame(o: AssignmentEntity, n: AssignmentEntity) = o == n
    }
}
