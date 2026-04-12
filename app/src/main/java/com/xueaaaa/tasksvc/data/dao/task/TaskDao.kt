package com.xueaaaa.tasksvc.data.dao.task

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy.Companion.IGNORE
import androidx.room.Query
import androidx.room.Transaction
import androidx.room.Update
import com.xueaaaa.tasksvc.data.entity.subject.SubjectEntity
import com.xueaaaa.tasksvc.data.entity.task.TaskEntity
import com.xueaaaa.tasksvc.data.entity.task.TaskWithDependencies
import kotlinx.coroutines.flow.Flow

@Dao
interface TaskDao {
    @Insert(onConflict = IGNORE)
    suspend fun insert(task: TaskEntity): Long
    @Update
    suspend fun update(task: TaskEntity)
    @Delete
    suspend fun delete(task: TaskEntity)
    @Transaction
    @Query("SELECT * FROM tasks")
    fun getAll(): Flow<List<TaskWithDependencies>>
    @Transaction
    @Query("SELECT * FROM tasks WHERE id = :id")
    fun getById(id: Int): Flow<TaskWithDependencies>
    @Query ("SELECT * FROM tasks WHERE title = :title")
    fun getByTitle(title: String): Flow<TaskWithDependencies>
    @Query("SELECT * FROM tasks WHERE title LIKE '%' || :titlePart || '%'")
    fun getByTitlePart(titlePart: String): Flow<List<TaskWithDependencies>>
}