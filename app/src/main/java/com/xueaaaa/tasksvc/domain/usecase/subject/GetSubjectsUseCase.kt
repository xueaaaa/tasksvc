package com.xueaaaa.tasksvc.domain.usecase.subject

import com.xueaaaa.tasksvc.domain.model.subject.Subject
import com.xueaaaa.tasksvc.domain.repository.subject.SubjectRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetSubjectsUseCase @Inject constructor(
    private val repo: SubjectRepository
) {
    suspend fun invoke() : Flow<List<Subject>> {
        return repo.getAll()
    }
}