package com.xueaaaa.tasksvc.ui.components

import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.res.stringResource
import androidx.navigation.NavController
import androidx.navigation.compose.currentBackStackEntryAsState
import com.xueaaaa.tasksvc.ui.navigation.BottomNavItem

@Composable
fun BottomNavBar(
    screens: List<BottomNavItem>,
    navController: NavController
) {
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    NavigationBar() {
        screens.forEachIndexed { index, item ->
            NavigationBarItem(
                selected = currentRoute == item.screen.name,
                onClick = {
                    navController.navigate(item.screen.name) {
                        popUpTo(navController.graph.startDestinationId)
                        launchSingleTop = true
                    }
                },
                icon = {
                    Icon(
                        imageVector = if (currentRoute == item.screen.name) item.selectedIcon else item.unselectedIcon,
                        contentDescription = stringResource(item.titleId)
                    )
                },
                label = { Text(text = stringResource(item.titleId)) }
            )
        }
    }
}