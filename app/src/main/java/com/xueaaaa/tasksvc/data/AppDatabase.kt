package com.xueaaaa.tasksvc.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import androidx.sqlite.db.SupportSQLiteDatabase
import com.xueaaaa.tasksvc.data.converter.LocalDateTimeConverter
import com.xueaaaa.tasksvc.data.converter.StringListConverter
import com.xueaaaa.tasksvc.data.converter.WeightConverter
import com.xueaaaa.tasksvc.data.dao.subject.SubjectDao
import com.xueaaaa.tasksvc.data.dao.subtask.SubtaskDao
import com.xueaaaa.tasksvc.data.dao.task.TaskDao
import com.xueaaaa.tasksvc.data.entity.subject.SubjectEntity
import com.xueaaaa.tasksvc.data.entity.subtask.SubtaskEntity
import com.xueaaaa.tasksvc.data.entity.task.TaskEntity

@Database(
    entities = [
        SubjectEntity::class,
        SubtaskEntity::class,
        TaskEntity::class
               ],
    version = 5,
    exportSchema = false
)
@TypeConverters(
    StringListConverter::class,
    LocalDateTimeConverter::class,
    WeightConverter::class
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun subjectDao(): SubjectDao
    abstract fun subtaskDao(): SubtaskDao
    abstract fun taskDao(): TaskDao

    companion object {
        @Volatile
        private var DB_INSTANCE: AppDatabase? = null

        fun createDatabase(context: Context,
                           name: String,
                           stringListConverter: StringListConverter,
                           localDateTimeConverter: LocalDateTimeConverter,
                           weightConverter: WeightConverter) : AppDatabase {
            return DB_INSTANCE ?: synchronized(this) {
                Room.databaseBuilder(
                    context = context,
                    klass = AppDatabase::class.java,
                    name = name
                )
                    .fallbackToDestructiveMigration(dropAllTables = true) // DEV ONLY
                    .addTypeConverter(stringListConverter)
                    .addTypeConverter(localDateTimeConverter)
                    .addTypeConverter(weightConverter)
                    .addCallback(object : RoomDatabase.Callback() {
                        override fun onOpen(db: SupportSQLiteDatabase) {
                            super.onOpen(db)
                            db.execSQL("PRAGMA foreign_keys = ON")
                        }
                    })
                    .build().also { DB_INSTANCE = it }
            }
        }
    }
}