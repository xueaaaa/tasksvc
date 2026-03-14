package com.xueaaaa.tasksvc.domain.repository.subtask

import com.xueaaaa.tasksvc.domain.model.subtask.Subtask
import kotlinx.coroutines.flow.Flow

interface SubtaskRepository {
    suspend fun insert(subtask: Subtask): Long
    suspend fun update(subtask: Subtask)
    suspend fun delete(subtask: Subtask)
    fun getById(id: Int) : Flow<Subtask>
}