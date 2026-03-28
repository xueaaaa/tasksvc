package com.xueaaaa.tasksvc.ui.components.subjects

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.xueaaaa.tasksvc.R
import com.xueaaaa.tasksvc.domain.model.ui.UiState
import com.xueaaaa.tasksvc.domain.model.weight.Weight
import com.xueaaaa.tasksvc.domain.usecase.subject.AddSubjectUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AddSubjectSheetViewModel @Inject constructor(
    private val addSubjectUseCase: AddSubjectUseCase
) : ViewModel() {
    private val _uiState = MutableStateFlow(AddSubjectUiState())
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

    fun addSubject(): Result<Long> {
        val state = _uiState.value
        var result = Result.success(0L)

        viewModelScope.launch {
            result = addSubjectUseCase.invoke(
                state.name,
                state.weight,
                state.teachers
            )

            if (result.isSuccess) {
                _uiState.update {
                    it.copy(
                        name = "",
                        weight = Weight.LOW,
                        teachers = listOf(),
                        teacherInput = "",
                    )
                }
                updateUiState(UiState.Success(Unit))
            }
            else updateUiState(UiState.Error(result.exceptionOrNull()!!.message?.toInt()
                ?: R.string.unknown_error))
        }

        return result
    }

    fun updateUiState(state: UiState<Unit>) {
        _uiState.update {
            it.copy(
                state = state
            )
        }
    }
}
data class AddSubjectUiState(
    val name: String = "",
    val weight: Weight = Weight.LOW,
    val teachers: List<String> = listOf(),
    val teacherInput: String = "",
    val state: UiState<Unit> = UiState.Idle
)