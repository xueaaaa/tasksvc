package com.xueaaaa.tasksvc.ui.screens.subjects

import androidx.compose.runtime.collectAsState
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.xueaaaa.tasksvc.domain.model.subject.Subject
import com.xueaaaa.tasksvc.domain.model.ui.UiState
import com.xueaaaa.tasksvc.domain.model.weight.Weight
import com.xueaaaa.tasksvc.domain.usecase.subject.AddSubjectUseCase
import com.xueaaaa.tasksvc.domain.usecase.subject.GetSubjectsUseCase
import com.xueaaaa.tasksvc.domain.usecase.subject.RemoveSubjectUseCase
import com.xueaaaa.tasksvc.domain.usecase.subject.SearchSubjectsUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SubjectsViewModel @Inject constructor(
    private val getSubjectsUseCase: GetSubjectsUseCase,
    private val removeSubjectUseCase: RemoveSubjectUseCase,
    private val searchSubjectsUseCase: SearchSubjectsUseCase
) : ViewModel() {
    private val _uiState = MutableStateFlow(SubjectsUiState())
    val uiState = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            getSubjectsUseCase.invoke().collect { new ->
                _uiState.update {
                    it.copy(subjects = new)
                }
            }
        }
    }

    fun onNameInputChange(input: String) {
        _uiState.update {
            it.copy(
                searchInput = input
            )
        }
    }

    fun search() {
        viewModelScope.launch {
            searchSubjectsUseCase.invoke(uiState.value.searchInput).collect { searched ->
                _uiState.update {
                    it.copy(
                        subjects = searched
                    )
                }
            }
        }
    }

    fun remove(subject: Subject) {
        viewModelScope.launch {
            removeSubjectUseCase.remove(subject)
        }
    }
}

data class SubjectsUiState(
    val searchInput: String = "",
    val subjects: List<Subject> = emptyList()
)