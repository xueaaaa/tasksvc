package com.xueaaaa.tasksvc.ui.screens.overview

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.rounded.AddCircleOutline
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.SearchBar
import androidx.compose.material3.SearchBarDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.zIndex
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.xueaaaa.tasksvc.R
import com.xueaaaa.tasksvc.domain.model.task.Task
import com.xueaaaa.tasksvc.ui.components.subjects.ViewSubjectSheet
import com.xueaaaa.tasksvc.ui.components.tasks.TaskCard
import com.xueaaaa.tasksvc.ui.components.tasks.ViewTaskSheet

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun OverviewScreen(
    viewModel: OverviewViewModel = hiltViewModel()
) {
    val uiState = viewModel.uiState.collectAsStateWithLifecycle()
    var viewTaskSheet by remember { mutableStateOf(false) }
    var viewSubjectSheet by remember { mutableStateOf(false) }
    var selectedTask by remember { mutableStateOf<Task?>(null) }

    Box(modifier = Modifier.fillMaxSize()) {
        Column(modifier = Modifier.fillMaxSize()) {
            if(viewTaskSheet) {
                ModalBottomSheet(
                    onDismissRequest = { viewTaskSheet = false },
                    sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
                ) {
                    ViewTaskSheet(
                        task = selectedTask!!,
                        onViewSubject = { viewSubjectSheet = true },
                        onClose = { viewTaskSheet = false }
                    )
                }
            }

            if (viewSubjectSheet) {
                ModalBottomSheet(
                    onDismissRequest = { viewSubjectSheet = false },
                    sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
                ) {
                    ViewSubjectSheet(
                        subject = selectedTask!!.subject,
                        onClose = { viewSubjectSheet = false }
                    )
                }
            }

            Text(
                text = stringResource(R.string.tasks),
                style = MaterialTheme.typography.displaySmall,
                color = MaterialTheme.colorScheme.primary,
                modifier = Modifier
                    .align(Alignment.CenterHorizontally)
                    .padding(top = 8.dp)
            )

            Spacer(modifier = Modifier.height(16.dp))

            SearchBar(
                inputField = @Composable {
                    SearchBarDefaults.InputField(
                        leadingIcon = {
                            Icon(
                                imageVector = Icons.Filled.Search,
                                contentDescription = null
                            )
                        },
                        placeholder = { Text(text = stringResource(R.string.write_task_title)) },
                        query = "",
                        onQueryChange = {},
                        onSearch = {},
                        expanded = false,
                        onExpandedChange = {}
                    )
                },
                expanded = false,
                onExpandedChange = {},
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(8.dp, 0.dp, 8.dp, 12.dp)
            ) { }

            LazyColumn(modifier = Modifier.fillMaxSize()) {
                items(uiState.value.tasks) {
                    TaskCard(
                        task = it,
                        onViewTask = {
                            selectedTask = it
                            viewTaskSheet = true
                        },
                        onCheckedChange = { _ -> viewModel.changeCompletedStatus(it) },
                        onRemoveButtonClick = { viewModel.remove(it) }
                    )
                }
            }
        }
    }
}