package com.xueaaaa.tasksvc.data.repository.subject

import com.xueaaaa.tasksvc.data.dao.subject.SubjectDao
import com.xueaaaa.tasksvc.data.entity.subject.toSubject
import com.xueaaaa.tasksvc.data.entity.subject.toSubjectEntity
import com.xueaaaa.tasksvc.domain.model.subject.Subject
import com.xueaaaa.tasksvc.domain.repository.subject.SubjectRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import java.util.UUID
import javax.inject.Inject

class SubjectRepositoryImpl @Inject constructor(
    private val subjectDao: SubjectDao
) : SubjectRepository {
    override suspend fun insert(subject: Subject) {
        subjectDao.insert(subject.toSubjectEntity())
    }

    override suspend fun update(subject: Subject) {
        subjectDao.update(subject.toSubjectEntity())
    }

    override suspend fun delete(subject: Subject) {
        subjectDao.delete(subject.toSubjectEntity())
    }

    override fun getAll(): Flow<List<Subject>> {
        return subjectDao.getAll().map { list -> list.map { it.toSubject() } }
    }

    override fun getById(id: UUID): Flow<Subject> {
        return subjectDao.getById(id).map { it.toSubject() }
    }

    override fun getByName(name: String): Flow<Subject> {
        return subjectDao.getByName(name).map { it.toSubject() }
    }
}