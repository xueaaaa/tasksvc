package com.xueaaaa.tasksvc.ui.components

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.xueaaaa.tasksvc.R
import com.xueaaaa.tasksvc.domain.model.weight.Weight

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun WeightDropdownSelector(
    value: Weight,
    expanded: Boolean,
    onExpandedChange: (Boolean) -> Unit,
    onDismissRequest: () -> Unit,
    onWeightChange: (Weight) -> Unit,
    modifier: Modifier = Modifier
) {
    ExposedDropdownMenuBox(
        expanded = expanded,
        onExpandedChange = onExpandedChange
    ) {
        TextField(
            value = when (value) {
                Weight.LOW -> stringResource(R.string.low)
                Weight.MEDIUM -> stringResource(R.string.medium)
                Weight.HIGH -> stringResource(R.string.high)
                Weight.CRITICAL -> stringResource(R.string.critical)
            },
            onValueChange = {},
            label = { Text(text = stringResource(R.string.subject_weight)) },
            trailingIcon = {
                ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded)
            },
            readOnly = true,
            singleLine = true,
            modifier = modifier.menuAnchor()
        )

        ExposedDropdownMenu(
            expanded = expanded,
            onDismissRequest = onDismissRequest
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
                        onWeightChange(it)
                        onDismissRequest()
                    }
                )
            }
        }
    }
}