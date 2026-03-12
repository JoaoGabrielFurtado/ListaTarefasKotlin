package com.example.listatarefas

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {

    private lateinit var editTarefaNome: EditText
    private lateinit var editTarefaDesc: EditText
    private lateinit var btnAddTarefa: Button
    private lateinit var recyclerVer: RecyclerView
    private lateinit var taskAdapter: TaskAdapter

    private val tasks = mutableListOf<Tarefa>()
    private var nextId = 1

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        initializeViews()
        setupRecyclerView()
        setupListeners()
    }

    private fun initializeViews() {
        editTarefaNome = findViewById(R.id.editTaskName)
        editTarefaDesc = findViewById(R.id.editTaskDescription)
        btnAddTarefa = findViewById(R.id.btnAddTask)
        recyclerVer = findViewById(R.id.recyclerViewTasks)
    }

    private fun setupRecyclerView() {
        taskAdapter = TaskAdapter(tasks) { completedTask ->
            Toast.makeText(
                this,
                "Tarefa '${completedTask.name}' concluída!",
                Toast.LENGTH_SHORT
            ).show()
        }

        recyclerVer.layoutManager = LinearLayoutManager(this)
        recyclerVer.adapter = taskAdapter
    }

    private fun setupListeners() {
        btnAddTarefa.setOnClickListener {
            addNewTask()
        }
    }

    private fun addNewTask() {
        val taskName = editTarefaNome.text.toString().trim()
        val taskDescription = editTarefaDesc.text.toString().trim()

        when {
            taskName.isEmpty() -> {
                editTarefaNome.error = "Digite o nome da tarefa"
                return
            }
            taskDescription.isEmpty() -> {
                editTarefaDesc.error = "Digite a descrição da tarefa"
                return
            }
        }

        val newTask = Tarefa(
            id = nextId++,
            name = taskName,
            description = taskDescription,
            isCompleted = false
        )

        tasks.add(newTask)
        taskAdapter.updateTasks(tasks)

        editTarefaNome.text.clear()
        editTarefaDesc.text.clear()

        recyclerVer.smoothScrollToPosition(tasks.size - 1)

        Toast.makeText(this, "Tarefa adicionada!", Toast.LENGTH_SHORT).show()
    }
}