package com.xueaaaa.tasksvc.ui.components.subjects

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material3.Button
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.SnackbarDuration
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.xueaaaa.tasksvc.R
import com.xueaaaa.tasksvc.domain.model.ui.UiState
import com.xueaaaa.tasksvc.domain.model.weight.Weight

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddSubjectSheet(
    onClose: () -> Unit,
    snackbarHostState: SnackbarHostState,
    viewModel: AddSubjectSheetViewModel = hiltViewModel()
) {
    var weightDropdownExpanded by remember { mutableStateOf(false) }
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val errorText =  stringResource((uiState.state as? UiState.Error)?.messageId ?: R.string.unknown_error)

    LaunchedEffect(uiState.state) {
        when (uiState.state) {
            is UiState.Error -> {
                snackbarHostState.showSnackbar(
                    message = errorText,
                    duration = SnackbarDuration.Long
                )
            }

            else -> {}
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp, 8.dp, 16.dp, 0.dp),
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        Column(
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                text = stringResource(R.string.add_subject),
                style = MaterialTheme.typography.displaySmall,
                modifier = Modifier.align(Alignment.CenterHorizontally)
            )

            Spacer(modifier = Modifier.height(48.dp))

            TextField(
                value = uiState.name,
                onValueChange = { viewModel.onNameChange(it) },
                label = { Text(text = stringResource(R.string.subject_name)) },
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(24.dp))

            ExposedDropdownMenuBox(
                expanded = weightDropdownExpanded,
                onExpandedChange = { weightDropdownExpanded = !weightDropdownExpanded }
            ) {
                TextField(
                    value = when (uiState.weight) {
                        Weight.LOW -> stringResource(R.string.low)
                        Weight.MEDIUM -> stringResource(R.string.medium)
                        Weight.HIGH -> stringResource(R.string.high)
                        Weight.CRITICAL -> stringResource(R.string.critical)
                    },
                    onValueChange = {},
                    label = { Text(text = stringResource(R.string.subject_weight)) },
                    trailingIcon = {
                        ExposedDropdownMenuDefaults.TrailingIcon(expanded = weightDropdownExpanded)
                    },
                    readOnly = true,
                    singleLine = true,
                    modifier = Modifier
                        .menuAnchor()
                        .fillMaxWidth()
                )

                ExposedDropdownMenu(
                    expanded = weightDropdownExpanded,
                    onDismissRequest = { weightDropdownExpanded = false }
                ) {
                    Weight.entries.forEach {
                        DropdownMenuItem(
                            text = {
                                Text(
                                    text = when (it) {
                                        Weight.LOW -> stringResource(R.string.low)
                                        Weight.MEDIUM -> stringResource(R.string.medium)
                                        Weight.HIGH -> stringResource(R.string.high)
                                        Weight.CRITICAL -> stringResource(R.string.critical)
                                    }
                                )
                            },
                            onClick = {
                                viewModel.onWeightChange(it)
                                weightDropdownExpanded = false
                            }
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            Text(
                text = stringResource(R.string.teachers),
                style = MaterialTheme.typography.titleMedium
            )

            Spacer(modifier = Modifier.height(12.dp))

            LazyColumn() {
                items(uiState.teachers) {
                    Row(
                        horizontalArrangement = Arrangement.SpaceBetween,
                        modifier = Modifier
                            .padding(0.dp, 4.dp)
                            .fillMaxWidth()
                    ) {
                        Text(
                            text = it,
                            modifier = Modifier.align(Alignment.CenterVertically)
                        )
                        IconButton(
                            onClick = { viewModel.removeTeacher(it) }
                        ) {
                            Icon(
                                imageVector = Icons.Filled.Remove,
                                contentDescription = null
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            Row(
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier.fillMaxWidth()
            ) {
                OutlinedTextField(
                    value = uiState.teacherInput,
                    onValueChange = { viewModel.onTeacherInputChange(it) },
                    label = { Text(text = stringResource(R.string.teacher)) },
                    singleLine = true
                )

                IconButton(
                    onClick = { viewModel.addTeacher() },
                    modifier = Modifier.align(Alignment.CenterVertically)
                ) {
                    Icon(
                        imageVector = Icons.Filled.Add,
                        contentDescription = null
                    )
                }
            }
        }

        Row(
            horizontalArrangement = Arrangement.Center,
            modifier = Modifier.fillMaxWidth()
        ) {
            Button(
                onClick = {
                    val result = viewModel.addSubject()
                    if (result.isSuccess) onClose()
                },
                modifier = Modifier.padding(0.dp, 0.dp, 12.dp, 0.dp)
            ) {
                Text(text = stringResource(R.string.add))
            }

            OutlinedButton(onClick = onClose) {
                Text(text = stringResource(R.string.close))
            }
        }
    }
}