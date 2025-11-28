package com.example.todo.repo

import androidx.lifecycle.LiveData
import com.example.todo.TaskDao
import com.example.todo.data.Task
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

class TaskRepo(private val taskDao: TaskDao) {
   val getAllTodo: LiveData<List<Task>> = taskDao.getAllTodo()
    suspend fun addTask(task: Task){
        taskDao.addTodo(task)
    }
    suspend fun removeTask(task: Task) {
        taskDao.deleteTodo(task.id)
    }
    suspend fun toggleTodoCompletion(task: Task){
        taskDao.toggleTodoCompletion(task.id)
    }

}