package dev.jjerrell.proofit.data.defaulttimer

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "default_timers")
data class DefaultTimer(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val label: String,
    val durationMillis: Long,
    val remainingMillis: Long,
)
