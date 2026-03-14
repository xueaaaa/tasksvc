package com.xueaaaa.tasksvc.data.repository.subtask

import com.xueaaaa.tasksvc.data.dao.subtask.SubtaskDao
import com.xueaaaa.tasksvc.data.mapper.toSubtask
import com.xueaaaa.tasksvc.data.mapper.toSubtaskEntity
import com.xueaaaa.tasksvc.domain.model.subtask.Subtask
import com.xueaaaa.tasksvc.domain.repository.subtask.SubtaskRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class SubtaskRepositoryImpl @Inject constructor(
    private val subtaskDao: SubtaskDao
) : SubtaskRepository {
    override suspend fun insert(subtask: Subtask): Long {
        return subtaskDao.insert(subtask.toSubtaskEntity())
    }

    override suspend fun update(subtask: Subtask) {
       subtaskDao.update(subtask.toSubtaskEntity())
    }

    override suspend fun delete(subtask: Subtask) {
        subtaskDao.delete(subtask.toSubtaskEntity())
    }

    override fun getById(id: Int) : Flow<Subtask> {
        return subtaskDao.getById(id).map { it.toSubtask() }
    }
}