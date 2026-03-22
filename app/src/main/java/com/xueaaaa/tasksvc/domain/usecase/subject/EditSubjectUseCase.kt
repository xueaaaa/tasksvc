package com.xueaaaa.tasksvc.domain.usecase.subject

import android.util.Log
import com.xueaaaa.tasksvc.domain.model.subject.Subject
import com.xueaaaa.tasksvc.domain.repository.subject.SubjectRepository
import javax.inject.Inject

class EditSubjectUseCase @Inject constructor(
    private val repo: SubjectRepository
) {
    suspend fun invoke(subject: Subject) {
        Log.d("!!!", "ID = " + subject.id)
        repo.update(subject)
    }
}