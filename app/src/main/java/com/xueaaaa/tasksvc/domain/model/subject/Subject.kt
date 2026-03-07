package com.xueaaaa.tasksvc.domain.model.subject

import com.xueaaaa.tasksvc.domain.model.weight.Weight
import java.util.UUID

data class Subject(
    val id: Int? = null,
    val name: String,
    val weight: Weight,
    val teachers: List<String>
)
