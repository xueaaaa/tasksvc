package com.xueaaaa.tasksvc.domain.repository.task

import com.xueaaaa.tasksvc.domain.model.task.Task
import kotlinx.coroutines.flow.Flow

interface TaskRepository {
    suspend fun insert(task: Task): Long
    suspend fun update(task: Task)
    suspend fun delete(task: Task)
    fun getAll() : Flow<List<Task>>
    fun getById(id: Int) : Flow<Task>
    fun getByTitle(title: String): Flow<Task>
    fun getByTitlePart(titlePart: String): Flow<List<Task>>
}