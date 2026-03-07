package com.xueaaaa.tasksvc.data.converter

import androidx.room.ProvidedTypeConverter
import androidx.room.TypeConverter
import com.google.gson.Gson
import javax.inject.Inject

abstract class ListConverter<T>(
    private val gson: Gson,
    private val clazz: Class<Array<T>>
) {
    @TypeConverter
    fun fromList(value: List<T>): String {
        return gson.toJson(value)
    }

    @TypeConverter
    fun toList(value: String): List<T> {
        return gson.fromJson(value, clazz).toList()
    }
}

@ProvidedTypeConverter
class StringListConverter @Inject constructor(
    private val gson: Gson
) : ListConverter<String>(gson, Array<String>::class.java)