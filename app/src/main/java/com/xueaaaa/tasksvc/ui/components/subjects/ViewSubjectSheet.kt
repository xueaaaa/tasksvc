package com.xueaaaa.tasksvc.ui.components.subjects

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.xueaaaa.tasksvc.R
import com.xueaaaa.tasksvc.domain.model.subject.Subject
import com.xueaaaa.tasksvc.domain.model.weight.Weight

@Composable
fun ViewSubjectSheet(subject: Subject,
                     onClose: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp, 8.dp, 16.dp, 0.dp),
        verticalArrangement = Arrangement.SpaceBetween,
    ) {
        Column(modifier = Modifier.fillMaxWidth()) {
            Text(
                text = subject.name,
                style = MaterialTheme.typography.displaySmall,
                modifier = Modifier.align(Alignment.CenterHorizontally)
            )

            Spacer(modifier = Modifier.height(24.dp))

            Text(
                text = stringResource(R.string.subject_weight) + ": " +
                        when (subject.weight) {
                            Weight.LOW -> stringResource(R.string.low).replaceFirstChar({ it.lowercase() })
                            Weight.MEDIUM -> stringResource(R.string.medium).replaceFirstChar({ it.lowercase() })
                            Weight.HIGH -> stringResource(R.string.high).replaceFirstChar({ it.lowercase() })
                            Weight.CRITICAL -> stringResource(R.string.critical).replaceFirstChar({ it.lowercase() })
                        }
            )

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = stringResource(R.string.teachers) + ": ",
                style = MaterialTheme.typography.displaySmall
            )

            Spacer(modifier = Modifier.height(8.dp))

            subject.teachers.forEach {
                Text(
                    text = it
                )
            }
        }

        Button(
            onClick = onClose,
            modifier = Modifier.align(Alignment.CenterHorizontally)
        ) {
            Text(text = stringResource(R.string.close))
        }
    }
}