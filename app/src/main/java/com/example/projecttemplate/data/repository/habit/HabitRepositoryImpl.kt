package com.example.projecttemplate.data.repository.habit

import com.example.projecttemplate.data.mapper.habit.toDomain
import com.example.projecttemplate.data.remote.model.habit.HabitDto
import com.example.projecttemplate.domain.Resource
import com.example.projecttemplate.domain.model.habit.GetHabit
import com.example.projecttemplate.domain.repository.habit.HabitRepository
import io.github.jan.supabase.SupabaseClient
import io.github.jan.supabase.postgrest.postgrest
import io.github.jan.supabase.postgrest.query.Order
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import javax.inject.Inject

class HabitRepositoryImpl @Inject constructor(
    private val supabase: SupabaseClient
) : HabitRepository{
    override fun getHabits(): Flow<Resource<List<GetHabit>>> = flow{
        emit(Resource.Loader(true))

        try {
            val result = supabase
                .postgrest["habits"]
                .select {
                    filter {
                        eq("is_active", true)
                    }
                    order("created_at", Order.DESCENDING)
                }
                .decodeList<HabitDto>()
                .map { it.toDomain() }
            emit(Resource.Success(result))
        }catch (e: Exception){
            emit(Resource.Error(e.message ?: "Failed to load habits"))
        }finally {
            emit(Resource.Loader(false))
        }
    }
}