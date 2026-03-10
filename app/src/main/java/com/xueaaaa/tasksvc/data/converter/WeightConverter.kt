package com.xueaaaa.tasksvc.data.converter

import androidx.room.ProvidedTypeConverter
import androidx.room.TypeConverter
import com.xueaaaa.tasksvc.domain.model.weight.Weight

@ProvidedTypeConverter
class WeightConverter {
    @TypeConverter
    fun fromWeight(weight: Weight) : String {
        return weight.name
    }

    @TypeConverter
    fun toWeight(name: String) : Weight {
        return Weight.valueOf(name)
    }
}