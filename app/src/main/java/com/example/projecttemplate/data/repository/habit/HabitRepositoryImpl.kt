package com.example.projecttemplate.data.repository.habit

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
        localDataSource.clear()
        try {
            val remoteHabits = remoteDataSource.fetchHabits()
            val habitEntities = remoteHabits.map { it.toEntity() }
            localDataSource.saveHabits(habitEntities)
        } catch (e: Exception) {
            emit(Resource.Error(e.message.orEmpty()))
        } finally {
            emit(Resource.Loader(false))
        }

        emitAll(
            localDataSource.observeHabits()
                .map { entities -> Resource.Success(entities.map { it.toDomain() }) }
        )
    }

    override suspend fun addHabit(habit: AddHabit) {
//        localDataSource.saveHabits(listOf(habit.toEntity()))
        remoteDataSource.addHabits(habit.toData())
    }
}