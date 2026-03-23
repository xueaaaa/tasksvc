package com.xueaaaa.tasksvc.ui.components.subjects

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.xueaaaa.tasksvc.domain.model.subject.Subject
import com.xueaaaa.tasksvc.domain.model.weight.Weight
import com.xueaaaa.tasksvc.domain.usecase.subject.EditSubjectUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class EditSubjectViewModel @Inject constructor(
    private val editSubjectUseCase: EditSubjectUseCase,
) : ViewModel() {
    private val _uiState = MutableStateFlow(EditSubjectUiState())
    val uiState = _uiState.asStateFlow()

    fun onNameChange(value: String) {
        _uiState.update {
            it.copy(name = value)
        }
    }

    fun onWeightChange(weight: Weight) {
        _uiState.update {
            it.copy(weight = weight)
        }
    }

    fun onTeacherInputChange(value: String) {
        _uiState.update {
            it.copy(teacherInput = value)
        }
    }

    fun addTeacher() {
        val state = _uiState.value
        val teacher = state.teacherInput.trim()

        if (teacher.isNotBlank() && teacher !in state.teachers) {
            _uiState.update {
                state.copy(
                    teachers = state.teachers + teacher,
                    teacherInput = ""
                )
            }
        }
    }

    fun removeTeacher(teacher: String) {
        _uiState.update {
            it.copy(
                teachers = _uiState.value.teachers - teacher
            )
        }
    }

    fun loadSubject(subject: Subject) {
        if (_uiState.value.id != 0) return

        _uiState.update {
            it.copy(
                id = subject.id,
                name = subject.name,
                weight = subject.weight,
                teachers = subject.teachers
            )
        }
    }

    fun editSubject() {
        val state = _uiState.value

        viewModelScope.launch {
             editSubjectUseCase.invoke(
                Subject(
                    id = state.id,
                    name = state.name,
                    weight = state.weight,
                    teachers = state.teachers
                )
            )
        }
    }
}
data class EditSubjectUiState(
    val id: Int = 0,
    val name: String = "",
    val weight: Weight = Weight.LOW,
    val teachers: List<String> = listOf(),
    val teacherInput: String = ""
)