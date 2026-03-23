package com.xueaaaa.tasksvc.domain.repository.subject

import com.xueaaaa.tasksvc.domain.model.subject.Subject
import kotlinx.coroutines.flow.Flow
import java.util.UUID

interface SubjectRepository {
    suspend fun insert(subject: Subject): Long
    suspend fun update(subject: Subject)
    suspend fun delete(subject: Subject)
    fun getAll(): Flow<List<Subject>>
    fun getById(id: Int): Flow<Subject>
    fun getByName(name: String): Flow<Subject>
    fun getByNamePart(namePart: String): Flow<List<Subject>>
}