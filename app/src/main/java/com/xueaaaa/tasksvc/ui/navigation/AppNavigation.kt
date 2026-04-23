package com.xueaaaa.tasksvc.ui.navigation

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Book
import androidx.compose.material.icons.filled.CalendarToday
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.outlined.Book
import androidx.compose.material.icons.outlined.CalendarToday
import androidx.compose.material.icons.outlined.Settings
import androidx.compose.material.icons.outlined.Visibility
import androidx.compose.material.icons.rounded.AddCircleOutline
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExtendedFloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.xueaaaa.tasksvc.R
import com.xueaaaa.tasksvc.ui.components.BottomNavBar
import com.xueaaaa.tasksvc.ui.components.subjects.AddSubjectSheet
import com.xueaaaa.tasksvc.ui.components.tasks.AddTaskSheet
import com.xueaaaa.tasksvc.ui.screens.calendar.CalendarScreen
import com.xueaaaa.tasksvc.ui.screens.overview.OverviewScreen
import com.xueaaaa.tasksvc.ui.screens.settings.SettingsScreen
import com.xueaaaa.tasksvc.ui.screens.subjects.SubjectsScreen

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppNavigation(
    modifier: Modifier = Modifier
) {
    val navController = rememberNavController()
    val snackbarHostState by remember { mutableStateOf(SnackbarHostState()) }
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    val screens = listOf(
        BottomNavItem(
            titleId = R.string.overview,
            unselectedIcon = Icons.Outlined.Visibility,
            selectedIcon = Icons.Filled.Visibility,
            screen = Screens.OVERVIEW
        ),
        BottomNavItem(
            titleId = R.string.calendar,
            unselectedIcon = Icons.Outlined.CalendarToday,
            selectedIcon = Icons.Filled.CalendarToday,
            screen = Screens.CALENDAR
        ),
        BottomNavItem(
            titleId = R.string.subjects,
            unselectedIcon = Icons.Outlined.Book,
            selectedIcon = Icons.Filled.Book,
            screen = Screens.SUBJECTS
        ),
        BottomNavItem(
            titleId = R.string.settings,
            unselectedIcon = Icons.Outlined.Settings,
            selectedIcon = Icons.Filled.Settings,
            screen = Screens.SETTINGS
        )
    )

    var addSubjectSheetOpened by remember { mutableStateOf(false) }
    var addTaskSheetOpened by remember { mutableStateOf(false) }

    Box(modifier = Modifier.fillMaxSize()) {
        Scaffold(
            snackbarHost = {
                SnackbarHost(hostState = snackbarHostState)
            },
            bottomBar = {
                BottomNavBar(
                    screens = screens,
                    navController = navController
                )
            },
            floatingActionButton = {
                when (currentRoute) {
                    Screens.OVERVIEW.name -> {
                        ExtendedFloatingActionButton(
                            onClick = { addTaskSheetOpened = true },
                            icon = {
                                Icon(
                                    imageVector = Icons.Rounded.AddCircleOutline,
                                    contentDescription = stringResource(R.string.add_task)
                                )
                            },
                            text = { Text(text = stringResource(R.string.add_task)) }
                        )
                    }

                    Screens.SUBJECTS.name -> {
                        ExtendedFloatingActionButton(
                            onClick = { addSubjectSheetOpened = true },
                            icon = {
                                Icon(
                                    imageVector = Icons.Rounded.AddCircleOutline,
                                    contentDescription = stringResource(R.string.add_subject)
                                )
                            },
                            text = { Text(text = stringResource(R.string.add_subject)) }
                        )
                    }
                }
            }
        ) {
            if (addSubjectSheetOpened)
                ModalBottomSheet(
                    onDismissRequest = { addSubjectSheetOpened = false },
                    sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true),
                    modifier = Modifier.padding(top = it.calculateTopPadding())
                ) {
                    AddSubjectSheet(
                        onClose = { addSubjectSheetOpened = false },
                        snackbarHostState = snackbarHostState
                    )
                }

            if (addTaskSheetOpened)
                ModalBottomSheet(
                    onDismissRequest = { addTaskSheetOpened = false },
                    sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true),
                    modifier = Modifier.padding(top = it.calculateTopPadding())
                ) {
                    AddTaskSheet(
                        onClose = { addTaskSheetOpened = false }
                    )
                }

            NavHost(
                navController = navController,
                startDestination = Screens.OVERVIEW.name,
                modifier = Modifier.padding(it)
            ) {
                composable(Screens.OVERVIEW.name) {
                    OverviewScreen()
                }

                composable(Screens.CALENDAR.name) {
                    CalendarScreen()
                }

                composable(Screens.SUBJECTS.name) {
                    SubjectsScreen()
                }

                composable(Screens.SETTINGS.name) {
                    SettingsScreen()
                }
            }
        }
    }
}