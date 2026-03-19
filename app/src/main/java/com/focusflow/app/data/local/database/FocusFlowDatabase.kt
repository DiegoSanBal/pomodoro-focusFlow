package com.focusflow.app.data.local.database

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(
    entities = [SessionEntity::class],
    version = 1,
    exportSchema = true
)
abstract class FocusFlowDatabase : RoomDatabase() {
    abstract fun sessionDao(): SessionDao
}
