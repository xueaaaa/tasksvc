package com.xueaaaa.tasksvc.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun TwoButtonsPanel(
    onActionButtonClick: () -> Unit,
    actionButtonLabel: String,
    onDismissButtonClick: () -> Unit,
    dismissButtonLabel: String,
    modifier: Modifier = Modifier
) {
    Row(
        horizontalArrangement = Arrangement.Center,
        modifier = modifier
    ) {
        Button(
            onClick = onActionButtonClick,
            modifier = Modifier.padding(0.dp, 0.dp, 12.dp, 0.dp)
        ) {
            Text(text = actionButtonLabel)
        }

        OutlinedButton(onClick = onDismissButtonClick) {
            Text(text = dismissButtonLabel)
        }
    }
}