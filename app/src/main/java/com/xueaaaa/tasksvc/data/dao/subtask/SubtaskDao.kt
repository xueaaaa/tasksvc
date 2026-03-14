package com.xueaaaa.tasksvc.data.dao.subtask

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy.Companion.IGNORE
import androidx.room.Query
import androidx.room.Update
import com.xueaaaa.tasksvc.data.entity.subtask.SubtaskEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface SubtaskDao {
    @Insert(onConflict = IGNORE)
    fun insert(subtask: SubtaskEntity) : Long
    @Update
    fun update(subtask: SubtaskEntity)
    @Delete
    fun delete(subtask: SubtaskEntity)
    @Query("SELECT * FROM subtasks WHERE id = :id")
    fun getById(id: Int) : Flow<SubtaskEntity>
}