package com.xueaaaa.tasksvc.ui.components

import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.xueaaaa.tasksvc.R
import com.xueaaaa.tasksvc.domain.model.weight.Weight

@Composable
fun WeightChip(
    weight: Weight,
    modifier: Modifier = Modifier
) {
    Card(
        colors = CardDefaults.cardColors(
            containerColor = when (weight) {
                Weight.LOW -> MaterialTheme.colorScheme.tertiary
                Weight.MEDIUM -> MaterialTheme.colorScheme.secondary
                Weight.HIGH -> MaterialTheme.colorScheme.primary
                Weight.CRITICAL -> MaterialTheme.colorScheme.error
            },
            contentColor = when (weight) {
                Weight.LOW -> MaterialTheme.colorScheme.onTertiary
                Weight.MEDIUM -> MaterialTheme.colorScheme.onSecondary
                Weight.HIGH -> MaterialTheme.colorScheme.onPrimary
                Weight.CRITICAL -> MaterialTheme.colorScheme.onError
            }
        ),
        shape = RoundedCornerShape(100.dp),
        modifier = modifier
    ) {
        Text(
            text = when (weight) {
                Weight.LOW -> stringResource(R.string.low)
                Weight.MEDIUM -> stringResource(R.string.medium)
                Weight.HIGH -> stringResource(R.string.high)
                Weight.CRITICAL -> stringResource(R.string.critical)
            },
            modifier = Modifier.padding(8.dp)
        )
    }
}

@Composable
@Preview
fun WeightChipPreview() {
    WeightChip(Weight.CRITICAL)
}
