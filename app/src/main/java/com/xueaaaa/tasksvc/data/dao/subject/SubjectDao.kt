package com.xueaaaa.tasksvc.data.dao.subject

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy.Companion.IGNORE
import androidx.room.Query
import androidx.room.Update
import com.xueaaaa.tasksvc.data.entity.subject.SubjectEntity
import kotlinx.coroutines.flow.Flow
import java.util.UUID

@Dao
interface SubjectDao {
    @Insert(onConflict = IGNORE)
    suspend fun insert(subject: SubjectEntity): Long
    @Update
    suspend fun update(subject: SubjectEntity)
    @Delete
    suspend fun delete(subject: SubjectEntity)
    @Query("SELECT * FROM subjects ORDER BY name")
    fun getAll(): Flow<List<SubjectEntity>>
    @Query("SELECT * FROM subjects WHERE id = :id")
    fun getById(id: Int): Flow<SubjectEntity>
    @Query ("SELECT * FROM subjects WHERE name = :name")
    fun getByName(name: String): Flow<SubjectEntity>
    @Query("SELECT * FROM subjects WHERE name LIKE '%' || :namePart || '%'")
    fun getByNamePart(namePart: String): Flow<List<SubjectEntity>>
}