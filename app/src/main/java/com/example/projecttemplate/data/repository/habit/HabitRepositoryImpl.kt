package com.example.projecttemplate.data.repository.habit

import android.util.Log
import com.example.projecttemplate.data.local.room.HabitLocalDataSource
import com.example.projecttemplate.data.mapper.habit.toData
import com.example.projecttemplate.data.mapper.habit.toDomain
import com.example.projecttemplate.data.mapper.habit.toEntity
import com.example.projecttemplate.data.remote.source.HabitRemoteDataSource
import com.example.projecttemplate.domain.Resource
import com.example.projecttemplate.domain.model.habit.AddHabit
import com.example.projecttemplate.domain.model.habit.GetHabit
import com.example.projecttemplate.domain.repository.habit.HabitRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.emitAll
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class HabitRepositoryImpl @Inject constructor(
    private val localDataSource: HabitLocalDataSource,
    private val remoteDataSource: HabitRemoteDataSource
) : HabitRepository{
    override fun getHabits(): Flow<Resource<List<GetHabit>>> = flow {

        emit(Resource.Loader(true))
        syncUnsyncedHabits()
//        localDataSource.clear()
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
        trySyncHabit(habit)
    }

    override suspend fun syncUnsyncedHabits() {
        val unsyncedHabits = localDataSource.getUnsyncedHabits()

        unsyncedHabits.forEach { localHabit ->
            try {
                remoteDataSource.addHabits(
                    localHabit.toData()
                )

                localDataSource.updateHabit(
                    localHabit.copy(isSynced = true)
                )

            } catch (e: Exception) {
                Log.d("SYNC", "Failed to sync ${localHabit.id}: ${e.message}")
            }
        }
    }

    override suspend fun updateHabit(habit: GetHabit) {
        TODO("Not yet implemented")
    }

    private suspend fun trySyncHabit(habit: AddHabit) = with(habit.toData()){
        try {
            remoteDataSource.addHabits(habit.toData())
            localDataSource.updateHabit(habit.toEntity().copy(isSynced = true))
        }catch (e: Exception){
            Log.d("EXCEPTION", "${e.message}")
        }
    }

}