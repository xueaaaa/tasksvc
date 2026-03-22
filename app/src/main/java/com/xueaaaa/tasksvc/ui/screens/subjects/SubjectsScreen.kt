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
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.xueaaaa.tasksvc.R
import com.xueaaaa.tasksvc.domain.model.subject.Subject
import com.xueaaaa.tasksvc.ui.components.DropdownButton
import com.xueaaaa.tasksvc.ui.components.subjects.EditSubjectSheet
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
            sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
        ) {
            ViewSubjectSheet(
                subject = selectedSubject!!,
                onClose = { viewSubjectSheetOpened = false }
            )
        }
    }

    Box(modifier = Modifier.fillMaxSize()) {
        Column(modifier = Modifier.fillMaxSize()) {
            LazyColumn(
                modifier = Modifier.fillMaxSize()
            ) {
                items(uiState.value.subjects) {
                    var actionsExpanded by remember { mutableStateOf(false) }
                    var editSubjectSheetOpened by remember { mutableStateOf(false) }
                    var deleteSubjectAlertOpened by remember { mutableStateOf(false) }

                    if (editSubjectSheetOpened) {
                        ModalBottomSheet(
                            onDismissRequest = { editSubjectSheetOpened = false },
                            sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
                        ) {
                            EditSubjectSheet(
                                subject = it,
                                onClose = { editSubjectSheetOpened = false }
                            )
                        }
                    }

                    if (deleteSubjectAlertOpened) {
                        AlertDialog(
                            containerColor = MaterialTheme.colorScheme.errorContainer,
                            iconContentColor = MaterialTheme.colorScheme.onErrorContainer,
                            textContentColor = MaterialTheme.colorScheme.onErrorContainer,
                            icon = {
                                Icon(
                                    imageVector = Icons.Outlined.Warning,
                                    contentDescription = null
                                )
                            },
                            title = {
                                Text(text = stringResource(R.string.confirm_action))
                            },
                            text = {
                                Text(text = stringResource(R.string.subject_delete_confirm))
                            },
                            onDismissRequest = { deleteSubjectAlertOpened = false },
                            confirmButton = {
                                TextButton(
                                    onClick = {
                                        viewModel.remove(it)
                                        deleteSubjectAlertOpened = false
                                    }
                                ) {
                                    Text(
                                        text = stringResource(R.string.remove),
                                        color = MaterialTheme.colorScheme.error
                                    )
                                }
                            },
                            dismissButton = {
                                TextButton(
                                    onClick = { deleteSubjectAlertOpened = false }
                                ) {
                                    Text(
                                        text = stringResource(R.string.dismiss),
                                        color = MaterialTheme.colorScheme.onErrorContainer
                                    )
                                }
                            }
                        )
                    }

                    Card(
                        modifier = Modifier
                            .padding(16.dp)
                            .fillMaxWidth()
                            .clickable(
                                onClick = {
                                    viewSubjectSheetOpened = true
                                    selectedSubject = it
                                }
                            )
                    ) {
                        Row(
                            horizontalArrangement = Arrangement.SpaceBetween,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(
                                text = it.name,
                                style = MaterialTheme.typography.headlineMedium,
                                color = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.padding(8.dp)
                            )

                            DropdownButton(
                                expanded = actionsExpanded,
                                onExpand = { actionsExpanded = true },
                                onDismissRequest = { actionsExpanded = false }
                            ) {
                                DropdownMenuItem(
                                    text = { Text(text = stringResource(R.string.edit)) },
                                    leadingIcon = {
                                        Icon(
                                            imageVector = Icons.Filled.Edit,
                                            contentDescription = null
                                        )
                                    },
                                    onClick = {
                                        editSubjectSheetOpened = true
                                        actionsExpanded = false
                                    }
                                )

                                HorizontalDivider(
                                    modifier = Modifier.padding(4.dp)
                                )

                                DropdownMenuItem(
                                    text = {
                                        Text(
                                            text = stringResource(R.string.remove),
                                            color = MaterialTheme.colorScheme.error
                                        )
                                    },
                                    leadingIcon = {
                                        Icon(
                                            imageVector = Icons.Filled.Remove,
                                            tint = MaterialTheme.colorScheme.error,
                                            contentDescription = null
                                        )
                                    },
                                    onClick = {
                                        deleteSubjectAlertOpened = true
                                        actionsExpanded = false
                                    }
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}