package com.focusflow.app.di

import android.content.Context
import androidx.room.Room
import com.focusflow.app.data.local.database.FocusFlowDatabase
import com.focusflow.app.data.local.database.SessionDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideDatabase(
        @ApplicationContext context: Context
    ): FocusFlowDatabase {
        return Room.databaseBuilder(
            context,
            FocusFlowDatabase::class.java,
            "focusflow_db"
        ).build()
    }

    @Provides
    fun provideSessionDao(database: FocusFlowDatabase): SessionDao {
        return database.sessionDao()
    }
}
