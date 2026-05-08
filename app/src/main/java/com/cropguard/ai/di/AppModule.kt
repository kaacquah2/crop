package com.cropguard.ai.di

import android.content.Context
import androidx.room.Room
import com.cropguard.ai.data.local.AppDatabase
import com.cropguard.ai.data.local.DetectionDao
import com.cropguard.ai.data.repository.DetectionRepositoryImpl
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): AppDatabase =
        Room.databaseBuilder(context, AppDatabase::class.java, "cropguard.db")
            .fallbackToDestructiveMigration()
            .build()

    @Provides
    fun provideDetectionDao(db: AppDatabase): DetectionDao = db.detectionDao()

    @Provides
    @Singleton
    fun provideDetectionRepository(dao: DetectionDao): DetectionRepositoryImpl =
        DetectionRepositoryImpl(dao)
}
