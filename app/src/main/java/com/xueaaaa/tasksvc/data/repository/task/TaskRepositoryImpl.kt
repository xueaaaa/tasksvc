package com.xueaaaa.tasksvc.data.repository.task

import com.xueaaaa.tasksvc.data.dao.task.TaskDao
import com.xueaaaa.tasksvc.data.mapper.toTask
import com.xueaaaa.tasksvc.data.mapper.toTaskEntity
import com.xueaaaa.tasksvc.domain.model.task.Task
import com.xueaaaa.tasksvc.domain.repository.task.TaskRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import kotlin.collections.map

class TaskRepositoryImpl @Inject constructor(
    private val taskDao: TaskDao
) : TaskRepository {
    override suspend fun insert(task: Task): Long {
        return taskDao.insert(task.toTaskEntity())
    }

    override suspend fun update(task: Task) {
        taskDao.update(task.toTaskEntity())
    }

    override suspend fun delete(task: Task) {
         taskDao.delete(task.toTaskEntity())
    }

    override fun getAll(): Flow<List<Task>> {
        return taskDao.getAll().map { list -> list.map { it.toTask() } }
    }

    override fun getById(id: Int): Flow<Task> {
        return taskDao.getById(id).map { it.toTask() }
    }

    override fun getByTitle(title: String): Flow<Task> {
        return taskDao.getByTitle(title).map { it.toTask() }
    }

    override fun getByTitlePart(titlePart: String): Flow<List<Task>> {
        return taskDao.getByTitlePart(titlePart).map { list -> list.map { it.toTask() } }
    }
}