package com.xueaaaa.tasksvc.ui.components

import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import androidx.navigation.NavController
import com.xueaaaa.tasksvc.ui.navigation.BottomNavItem

@Composable
fun BottomNavBar(
    screens: List<BottomNavItem>,
    selectedScreenIndex: Int,
    navController: NavController
) {
    NavigationBar() {
        screens.forEachIndexed { index, item ->
            NavigationBarItem(
                selected = selectedScreenIndex == index,
                onClick = { navController.navigate(item.screen.name) },
                icon = {
                    Icon(
                        imageVector = if (selectedScreenIndex == index) item.selectedIcon else item.unselectedIcon,
                        contentDescription = stringResource(item.titleId)
                    )
                },
                label = { Text(text = stringResource(item.titleId)) }
            )
        }
    }
}