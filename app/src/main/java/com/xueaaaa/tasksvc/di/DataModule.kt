package com.xueaaaa.tasksvc.di

import android.content.Context
import com.google.gson.Gson
import com.xueaaaa.tasksvc.data.AppDatabase
import com.xueaaaa.tasksvc.data.converter.LocalDateTimeConverter
import com.xueaaaa.tasksvc.data.converter.StringListConverter
import com.xueaaaa.tasksvc.data.converter.WeightConverter
import com.xueaaaa.tasksvc.data.dao.subject.SubjectDao
import com.xueaaaa.tasksvc.data.dao.subtask.SubtaskDao
import com.xueaaaa.tasksvc.data.dao.task.TaskDao
import com.xueaaaa.tasksvc.data.repository.subject.SubjectRepositoryImpl
import com.xueaaaa.tasksvc.data.repository.subtask.SubtaskRepositoryImpl
import com.xueaaaa.tasksvc.data.repository.task.TaskRepositoryImpl
import com.xueaaaa.tasksvc.domain.repository.subject.SubjectRepository
import com.xueaaaa.tasksvc.domain.repository.subtask.SubtaskRepository
import com.xueaaaa.tasksvc.domain.repository.task.TaskRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
class DataModule {
    @Provides
    @Singleton
    fun provideDatabase(
        @ApplicationContext context: Context,
        stringListConverter: StringListConverter,
        localDateTimeConverter: LocalDateTimeConverter,
        weightConverter: WeightConverter) : AppDatabase =
        AppDatabase.createDatabase(
            context = context,
            name = "tasksvc.db",
            stringListConverter = stringListConverter,
            localDateTimeConverter = localDateTimeConverter,
            weightConverter = weightConverter
        )

    @Provides
    @Singleton
    fun provideSubjectDao(db: AppDatabase) : SubjectDao =
        db.subjectDao()

    @Provides
    @Singleton
    fun provideSubtaskDao(db: AppDatabase) : SubtaskDao =
        db.subtaskDao()

    @Provides
    @Singleton
    fun provideTaskDao(db: AppDatabase) : TaskDao =
        db.taskDao()

    @Provides
    @Singleton
    fun provideSubjectRepository(subjectDao: SubjectDao) : SubjectRepository =
        SubjectRepositoryImpl(subjectDao = subjectDao)

    @Provides
    @Singleton
    fun provideSubtaskRepository(subtaskDao: SubtaskDao) : SubtaskRepository =
        SubtaskRepositoryImpl(subtaskDao = subtaskDao)

    @Provides
    @Singleton
    fun provideTaskRepository(taskDao: TaskDao) : TaskRepository =
        TaskRepositoryImpl(taskDao = taskDao)

    @Provides
    @Singleton
    fun provideGson() : Gson = Gson()

    @Provides
    @Singleton
    fun provideStringListConverter(gson: Gson) : StringListConverter =
        StringListConverter(gson)

    @Provides
    @Singleton
    fun provideLocalDateTimeConverter() : LocalDateTimeConverter =
        LocalDateTimeConverter()

    @Provides
    @Singleton
    fun provideWeightConverter() : WeightConverter =
        WeightConverter()
}