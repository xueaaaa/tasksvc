package com.xueaaaa.tasksvc.domain.usecase.subject

import com.xueaaaa.tasksvc.domain.model.subject.Subject
import com.xueaaaa.tasksvc.domain.repository.subject.SubjectRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class SearchSubjectsUseCase @Inject constructor(
    private val repo: SubjectRepository
) {
    fun invoke(namePart: String) : Flow<List<Subject>> {
        return repo.getByNamePart(namePart)
    }
}