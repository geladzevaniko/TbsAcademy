package com.example.projecttemplate.data.repository.habit

import android.util.Log
import com.example.projecttemplate.data.local.room.HabitLocalDataSource
import com.example.projecttemplate.data.mapper.habit.toDomain
import com.example.projecttemplate.data.mapper.habit.toDto
import com.example.projecttemplate.data.mapper.habit.toEntity
import com.example.projecttemplate.data.remote.source.HabitRemoteDataSource
import com.example.projecttemplate.domain.Resource
import com.example.projecttemplate.domain.model.habit.AddHabit
import com.example.projecttemplate.domain.model.habit.GetHabit
import com.example.projecttemplate.domain.repository.habit.HabitRepository
import com.example.projecttemplate.presentation.sync.HabitSyncScheduler
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.emitAll
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class HabitRepositoryImpl @Inject constructor(
    private val localDataSource: HabitLocalDataSource,
    private val remoteDataSource: HabitRemoteDataSource,
    private val syncScheduler: HabitSyncScheduler
) : HabitRepository{
    override fun getHabits(): Flow<Resource<List<GetHabit>>> = flow {

        emit(Resource.Loader(true))
        try {
            val remoteHabits = remoteDataSource.fetchHabits()

            val syncedEntities = remoteHabits.map {
                it.toEntity().copy(isSynced = true)
            }

            localDataSource.insertOrUpdateSynced(syncedEntities)

        } catch (e: Exception) {
            Log.d("REMOTE", e.message.orEmpty())
        } finally {
            emit(Resource.Loader(false))
        }

        emitAll(
            localDataSource.observeHabits()
                .map { Resource.Success(it.map { h -> h.toDomain() }) }
        )
    }

    override suspend fun addHabit(habit: AddHabit) {
        localDataSource.saveHabits(habit.toEntity().copy(isSynced = false))
        syncScheduler.schedule()
    }

    override suspend fun syncUnsyncedHabits() {
        val unsyncedHabits = localDataSource.getUnsyncedHabits()
        if (unsyncedHabits.isEmpty()) return

        remoteDataSource.upsertHabits(unsyncedHabits.map { it.toDto() })

        val syncedEntities = unsyncedHabits.map { it.copy(isSynced = true) }
        localDataSource.insertOrUpdateSynced(syncedEntities)
    }

    override suspend fun updateHabit(habit: GetHabit) {
        localDataSource.updateHabit(habit.toEntity().copy(isSynced = false))
        syncScheduler.schedule()
    }

    override suspend fun deleteHabit(habit: String) {
        try {
            remoteDataSource.deleteHabit(habit)
            localDataSource.deleteHabit(habit)
        } catch (e: Exception) {
            Log.d("DELETE", e.message.orEmpty())
        }
    }

    override suspend fun clearHabit() {
        localDataSource.clear()
    }
}