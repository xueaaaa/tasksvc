package com.xueaaaa.tasksvc.domain.usecase.subject

import com.xueaaaa.tasksvc.R
import com.xueaaaa.tasksvc.domain.model.subject.Subject
import com.xueaaaa.tasksvc.domain.model.ui.UiException
import com.xueaaaa.tasksvc.domain.model.weight.Weight
import com.xueaaaa.tasksvc.domain.repository.subject.SubjectRepository
import javax.inject.Inject

class AddSubjectUseCase @Inject constructor(
    private val repo: SubjectRepository
) {
    suspend fun invoke(name: String, weight: Weight, teachers: List<String>) : Result<Long> {
        if (name.isEmpty()) return Result.failure(UiException(messageId = R.string.subject_name_empty_field_error))

        val entity = Subject(
            name = name,
            weight = weight,
            teachers = teachers
        )
        val id = repo.insert(entity)

        return if (id > 0) Result.success(id)
        else Result.failure(UiException(messageId = R.string.insertion_error))
    }
}