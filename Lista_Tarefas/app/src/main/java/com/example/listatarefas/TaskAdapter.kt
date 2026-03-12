package com.example.listatarefas

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class TaskAdapter(
    private var tasks: MutableList<Tarefa>,
    private val onTaskCompleted: (Tarefa) -> Unit
) : RecyclerView.Adapter<TaskAdapter.TaskViewHolder>() {

    class TaskViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val textNome: TextView = itemView.findViewById(R.id.textTaskName)
        val textDescricao: TextView = itemView.findViewById(R.id.textTaskDescription)
        val textStatus: TextView = itemView.findViewById(R.id.textTaskStatus)
        val btnCompleto: Button = itemView.findViewById(R.id.btnComplete)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TaskViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_task, parent, false)
        return TaskViewHolder(view)
    }

    override fun onBindViewHolder(holder: TaskViewHolder, position: Int) {
        val tarefa = tasks[position]

        holder.textNome.text = tarefa.name
        holder.textDescricao.text = tarefa.description
        holder.textStatus.text = if (tarefa.isCompleted) "Status: Concluída" else "Status: Pendente"

        if (tarefa.isCompleted) {
            holder.textNome.setTextColor(android.graphics.Color.parseColor("#388E3C"))
            holder.textStatus.setTextColor(android.graphics.Color.parseColor("#388E3C"))
            holder.btnCompleto.isEnabled = false
            holder.btnCompleto.text = "Concluída"
        } else {
            holder.textNome.setTextColor(android.graphics.Color.BLACK)
            holder.textStatus.setTextColor(android.graphics.Color.parseColor("#D32F2F"))
            holder.btnCompleto.isEnabled = true
            holder.btnCompleto.text = "Concluir"
        }

        holder.btnCompleto.setOnClickListener {
            if (!tarefa.isCompleted) {
                tarefa.isCompleted = true
                onTaskCompleted(tarefa)
                notifyItemChanged(position)
            }
        }
    }

    override fun getItemCount() = tasks.size

    fun updateTasks(newTasks: MutableList<Tarefa>) {
        tasks = newTasks
        notifyDataSetChanged()
    }
}