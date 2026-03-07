package com.xueaaaa.tasksvc.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.xueaaaa.tasksvc.data.converter.StringListConverter
import com.xueaaaa.tasksvc.data.dao.subject.SubjectDao
import com.xueaaaa.tasksvc.data.entity.subject.SubjectEntity

@Database(
    entities = [ SubjectEntity::class ],
    version = 1,
    exportSchema = false
)
@TypeConverters(StringListConverter::class)
abstract class AppDatabase : RoomDatabase() {
    abstract fun subjectDao() : SubjectDao

    companion object {
        @Volatile
        private var DB_INSTANCE: AppDatabase? = null

        fun createDatabase(context: Context,
                           name: String,
                           stringListConverter: StringListConverter) : AppDatabase {
            return DB_INSTANCE ?: synchronized(this) {
                Room.databaseBuilder(
                    context = context,
                    klass = AppDatabase::class.java,
                    name = name
                )
                    .addTypeConverter(stringListConverter)
                    .build().also { DB_INSTANCE = it }
            }
        }
    }
}