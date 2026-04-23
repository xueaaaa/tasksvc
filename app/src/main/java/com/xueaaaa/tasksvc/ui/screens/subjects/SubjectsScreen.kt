package com.xueaaaa.tasksvc.ui.screens.subjects

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.outlined.Warning
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.Card
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.SearchBar
import androidx.compose.material3.SearchBarDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.xueaaaa.tasksvc.R
import com.xueaaaa.tasksvc.domain.model.subject.Subject
import com.xueaaaa.tasksvc.ui.components.DropdownButton
import com.xueaaaa.tasksvc.ui.components.subjects.EditSubjectSheet
import com.xueaaaa.tasksvc.ui.components.subjects.SubjectCard
import com.xueaaaa.tasksvc.ui.components.subjects.ViewSubjectSheet

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SubjectsScreen(
    viewModel: SubjectsViewModel = hiltViewModel()
) {
    val uiState = viewModel.uiState.collectAsStateWithLifecycle()
    var viewSubjectSheetOpened by remember { mutableStateOf(false) }
    var selectedSubject by remember { mutableStateOf<Subject?>(null) }

    if (viewSubjectSheetOpened && selectedSubject != null) {
        ModalBottomSheet(
            onDismissRequest = { viewSubjectSheetOpened = false },
            sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = false)
        ) {
            ViewSubjectSheet(
                subject = selectedSubject!!,
                onClose = { viewSubjectSheetOpened = false }
            )
        }
    }

    Box(modifier = Modifier.fillMaxSize()) {
        Column(modifier = Modifier.fillMaxSize()) {
            SearchBar(
                inputField = @Composable {
                    SearchBarDefaults.InputField(
                        leadingIcon = {
                            Icon(
                                imageVector = Icons.Filled.Search,
                                contentDescription = null
                            )
                        },
                        placeholder = { Text(text = stringResource(R.string.write_subject_name)) },
                        query = uiState.value.searchInput,
                        onQueryChange = { viewModel.onNameInputChange(it) },
                        onSearch = { viewModel.search() },
                        expanded = false,
                        onExpandedChange = { }
                    )
                },
                expanded = false,
                onExpandedChange = {  },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(8.dp, 0.dp, 8.dp, 12.dp)
            ) { }

            LazyColumn(
                modifier = Modifier.fillMaxSize()
            ) {
                if (uiState.value.subjects.count() > 0) {
                    items(uiState.value.subjects) {
                        SubjectCard(
                            subject = it,
                            onRemoveButtonClick = { viewModel.remove(it) },
                            onViewSubject = {
                                viewSubjectSheetOpened = true
                                selectedSubject = it
                            }
                        )
                    }
                }
                else {
                    item {
                        Text(
                            text = stringResource(R.string.no_subjects_placeholder),
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            textAlign = TextAlign.Center,
                            modifier = Modifier.fillMaxWidth()
                        )
                    }
                }
            }
        }
    }
}