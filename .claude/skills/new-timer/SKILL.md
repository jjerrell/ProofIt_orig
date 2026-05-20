---
name: new-timer
description: Scaffold MVI Intent/State/Reducer boilerplate for a new timer type in shared/commonMain, plus a Room entity and DAO stub. Usage: /new-timer <TimerName> (e.g. /new-timer Autolyse)
disable-model-invocation: true
---

Create a new timer type named `$ARGUMENTS` in the shared module. Follow the project's MVI pattern and Room KMP persistence conventions.

All files go under `shared/src/commonMain/kotlin/dev/jjerrell/proofit/`. Derive all identifiers from `$ARGUMENTS` (PascalCase for types, camelCase for properties, snake_case for Room table names).

## Files to create

**`timer/<name>/intent/<Name>Intent.kt`**
Sealed class of user actions. Include at minimum: `Start`, `Pause`, `Reset`, `Delete`, and `Tick(elapsedMillis: Long)`.

**`timer/<name>/state/<Name>State.kt`**
Immutable data class for UI state. Include at minimum:
- `remainingMillis: Long`
- `isRunning: Boolean`
- `isPaused: Boolean`
- `label: String`

**`timer/<name>/reducer/<Name>Reducer.kt`**
Pure function `(state: <Name>State, intent: <Name>Intent) → <Name>State`. No side effects, no coroutines, no I/O.

**`data/<name>/<Name>Timer.kt`**
Room `@Entity` data class. Use `tableName = "<name>_timers"`. Include `@PrimaryKey(autoGenerate = true) val id: Long = 0` and columns matching the state shape needed for persistence.

**`data/<name>/<Name>TimerDao.kt`**
Room `@Dao` interface with `@Insert(onConflict = OnConflictStrategy.REPLACE)`, `@Update`, `@Delete`, and `@Query("SELECT * FROM <name>_timers ORDER BY id ASC") fun getAll(): Flow<List<<Name>Timer>>`.

## Constraints

- No ViewModel or Composable UI — those are added separately.
- After creating the files, add one sentence noting any non-obvious decision (e.g., why a field was typed a specific way).
