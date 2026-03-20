package com.example.teekids.di

import android.content.Context
import androidx.room.Room
import com.example.teekids.data.dao.QuizResultDao
import com.example.teekids.data.db.TeeKidsDatabase
import com.example.teekids.data.repository.QuizRepository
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
    fun provideDatabase(@ApplicationContext context: Context): TeeKidsDatabase =
        Room.databaseBuilder(context, TeeKidsDatabase::class.java, "teekids_db").build()

    @Provides
    @Singleton
    fun provideQuizResultDao(db: TeeKidsDatabase): QuizResultDao = db.quizResultDao()

    @Provides
    @Singleton
    fun provideQuizRepository(dao: QuizResultDao): QuizRepository = QuizRepository(dao)
}