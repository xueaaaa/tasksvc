package com.xueaaaa.tasksvc.domain.model.ui

data class UiException(
    val messageId: Int
) : Throwable(message = messageId.toString())
