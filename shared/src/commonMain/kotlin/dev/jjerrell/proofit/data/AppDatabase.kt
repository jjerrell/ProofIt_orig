package dev.jjerrell.proofit.data

import androidx.room.ConstructedBy
import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.RoomDatabaseConstructor
import dev.jjerrell.proofit.data.defaulttimer.DefaultTimer
import dev.jjerrell.proofit.data.defaulttimer.DefaultTimerDao

@Database(entities = [DefaultTimer::class], version = 1)
@ConstructedBy(AppDatabaseConstructor::class)
abstract class AppDatabase : RoomDatabase() {
  abstract fun getDefaultTimerDao(): DefaultTimerDao
}

// The Room compiler generates the `actual` implementations.
@Suppress("KotlinNoActualForExpect")
expect object AppDatabaseConstructor : RoomDatabaseConstructor<AppDatabase> {
    override fun initialize(): AppDatabase
}
