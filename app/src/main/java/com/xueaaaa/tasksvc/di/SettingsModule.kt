package com.xueaaaa.tasksvc.di

import android.content.Context
import com.xueaaaa.tasksvc.data.repository.settings.SettingsRepositoryImpl
import com.xueaaaa.tasksvc.domain.repository.settings.SettingsRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
class SettingsModule {
    @Provides
    fun provideSettingsRepository(@ApplicationContext context: Context) : SettingsRepository =
        SettingsRepositoryImpl(context = context)
}