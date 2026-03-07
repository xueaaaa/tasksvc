package com.xueaaaa.tasksvc.di

import android.content.Context
import com.google.gson.Gson
import com.xueaaaa.tasksvc.data.AppDatabase
import com.xueaaaa.tasksvc.data.converter.StringListConverter
import com.xueaaaa.tasksvc.data.dao.subject.SubjectDao
import com.xueaaaa.tasksvc.data.repository.subject.SubjectRepositoryImpl
import com.xueaaaa.tasksvc.domain.repository.subject.SubjectRepository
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
        stringListConverter: StringListConverter) : AppDatabase =
        AppDatabase.createDatabase(
            context = context,
            name = "tasksvc.db",
            stringListConverter = stringListConverter
        )

    @Provides
    @Singleton
    fun provideSubjectDao(db: AppDatabase) : SubjectDao =
        db.subjectDao()

    @Provides
    @Singleton
    fun provideSubjectRepository(subjectDao: SubjectDao) : SubjectRepository =
        SubjectRepositoryImpl(subjectDao = subjectDao)

    @Provides
    @Singleton
    fun provideGson() : Gson = Gson()

    @Provides
    @Singleton
    fun provideStringListConverter(gson: Gson) : StringListConverter =
        StringListConverter(gson)
}