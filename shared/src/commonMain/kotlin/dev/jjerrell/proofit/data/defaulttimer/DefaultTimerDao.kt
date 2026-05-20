package dev.jjerrell.proofit.data.defaulttimer

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface DefaultTimerDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(timer: DefaultTimer)

    @Update
    suspend fun update(timer: DefaultTimer)

    @Delete
    suspend fun delete(timer: DefaultTimer)

    @Query("SELECT * FROM default_timers ORDER BY id ASC")
    fun getAll(): Flow<List<DefaultTimer>>
}
