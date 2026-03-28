package com.xueaaaa.tasksvc.ui.components

import androidx.compose.foundation.gestures.awaitEachGesture
import androidx.compose.foundation.gestures.awaitFirstDown
import androidx.compose.foundation.gestures.waitForUpOrCancellation
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Timer
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TextField
import androidx.compose.material3.TimeInput
import androidx.compose.material3.TimePickerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.pointer.PointerEventPass
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.res.stringResource
import com.xueaaaa.tasksvc.R
import java.time.LocalTime
import java.time.format.DateTimeFormatter
import java.time.format.FormatStyle
import java.util.Locale

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TimeSelector(
    value: LocalTime,
    timePickerState: TimePickerState,
    onConfirmButtonClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    var showTimeModal by remember { mutableStateOf(false) }

    TextField(
        value = value.format(
            DateTimeFormatter
                .ofLocalizedTime(FormatStyle.SHORT)
                .withLocale(Locale.getDefault())
        ),
        onValueChange = {},
        label = { Text(text = stringResource(R.string.time)) },
        trailingIcon = {
            Icon(
                imageVector = Icons.Outlined.Timer,
                contentDescription = stringResource(R.string.time)
            )
        },
        singleLine = true,
        readOnly = true,
        modifier = modifier
            .pointerInput(value) {
                awaitEachGesture {
                    awaitFirstDown(pass = PointerEventPass.Initial)
                    val upEvent =
                        waitForUpOrCancellation(pass = PointerEventPass.Initial)
                    if (upEvent != null) showTimeModal = true
                }
            }
    )

    if (showTimeModal) {
        AlertDialog(
            onDismissRequest = { showTimeModal = false },
            confirmButton = {
                TextButton(
                    onClick = {
                        onConfirmButtonClick()
                        showTimeModal = false
                    }
                ) {
                    Text(text = stringResource(R.string.ok))
                }
            },
            dismissButton = {
                TextButton(
                    onClick = { showTimeModal = false }
                ) {
                    Text(text = stringResource(R.string.dismiss))
                }
            },
            text = {
                TimeInput(state = timePickerState)
            }
        )
    }
}