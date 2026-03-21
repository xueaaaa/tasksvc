package com.xueaaaa.tasksvc.ui.components.subjects

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.xueaaaa.tasksvc.domain.model.weight.Weight
import com.xueaaaa.tasksvc.domain.usecase.subject.AddSubjectUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AddSubjectSheetViewModel @Inject constructor(
    private val addSubjectUseCase: AddSubjectUseCase
) : ViewModel() {
    private val _uiState = MutableStateFlow(AddSubjectUiState())
    val uiState = _uiState.asStateFlow()

    fun onNameChange(value: String) {
        _uiState.value = _uiState.value.copy(name = value)
    }

    fun onWeightChange(weight: Weight) {
        _uiState.value = _uiState.value.copy(weight = weight)
    }

    fun onTeacherInputChange(value: String) {
        _uiState.value = _uiState.value.copy(teacherInput = value)
    }

    fun addTeacher() {
        val state = _uiState.value
        val teacher = state.teacherInput.trim()

        if (teacher.isNotBlank() && teacher !in state.teachers) {
            _uiState.value = state.copy(
                teachers = state.teachers + teacher,
                teacherInput = ""
            )
        }
    }

    fun removeTeacher(teacher: String) {
        _uiState.value = _uiState.value.copy(
            teachers = _uiState.value.teachers - teacher
        )
    }

    fun addSubject(): Boolean {
        val state = _uiState.value
        var success = false

        viewModelScope.launch {
            success = addSubjectUseCase.invoke(
                state.name,
                state.weight,
                state.teachers
            ).isSuccess

            if (success) {
                _uiState.value = _uiState.value.copy(
                    name = "",
                    weight = Weight.LOW,
                    teachers = listOf(),
                    teacherInput = ""
                )
            }
        }

        return success
    }
}
data class AddSubjectUiState(
    val name: String = "",
    val weight: Weight = Weight.LOW,
    val teachers: List<String> = listOf(),
    val teacherInput: String = ""
)