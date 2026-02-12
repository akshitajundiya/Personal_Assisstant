package com.akshita.personalassistant

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import android.widget.Button
import android.widget.EditText
import android.widget.Toast

class MainActivity : AppCompatActivity() {

    private lateinit var viewModel: TaskViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        viewModel = ViewModelProvider(this)[TaskViewModel::class.java]

        val taskInput = findViewById<EditText>(R.id.taskInput)
        val saveButton = findViewById<Button>(R.id.saveButton)

        saveButton.setOnClickListener {
            val task = taskInput.text.toString()
            if (task.isNotEmpty()) {
                viewModel.addTask(task)
                Toast.makeText(this, "Task Saved", Toast.LENGTH_SHORT).show()
                taskInput.text.clear()
            }
        }
    }
}
