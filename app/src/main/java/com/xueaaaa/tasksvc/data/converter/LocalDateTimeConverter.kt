package com.xueaaaa.tasksvc.data.converter

import androidx.room.ProvidedTypeConverter
import androidx.room.TypeConverter
import java.time.Instant
import java.time.LocalDateTime
import java.time.ZoneId

@ProvidedTypeConverter
class LocalDateTimeConverter {
    @TypeConverter
    fun fromLocalDateTime(ldt: LocalDateTime) : Long {
        return ldt.atZone(ZoneId.systemDefault()).toEpochSecond()
    }

    @TypeConverter
    fun toLocalDateTime(epoch: Long) : LocalDateTime {
        return Instant.ofEpochSecond(epoch).atZone(ZoneId.systemDefault()).toLocalDateTime()
    }
}