package com.xueaaaa.tasksvc.data.repository.subject

import com.xueaaaa.tasksvc.data.dao.subject.SubjectDao
import com.xueaaaa.tasksvc.data.mapper.toSubject
import com.xueaaaa.tasksvc.data.mapper.toSubjectEntity
import com.xueaaaa.tasksvc.domain.model.subject.Subject
import com.xueaaaa.tasksvc.domain.repository.subject.SubjectRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class SubjectRepositoryImpl @Inject constructor(
    private val subjectDao: SubjectDao
) : SubjectRepository {
    override suspend fun insert(subject: Subject): Long {
        return subjectDao.insert(subject.toSubjectEntity())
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

    override fun getById(id: Int): Flow<Subject> {
        return subjectDao.getById(id).map { it.toSubject() }
    }

    override fun getByName(name: String): Flow<Subject> {
        return subjectDao.getByName(name).map { it.toSubject() }
    }

    override fun getByNamePart(namePart: String): Flow<List<Subject>> {
        return subjectDao.getByNamePart(namePart).map { list -> list.map { it.toSubject() } }
    }
}