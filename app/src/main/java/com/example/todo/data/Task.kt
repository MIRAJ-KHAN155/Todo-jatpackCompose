package com.example.todo.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity (tableName = "todo_table")
data class Task(
    @PrimaryKey(autoGenerate = true)
    val id: Int,
    val title: String,
    val isCompleted: Boolean = false
)
