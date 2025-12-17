package com.example.projecttemplate.data.remote.source

import com.example.projecttemplate.data.common.ProjectKeys.HABITS
import com.example.projecttemplate.data.remote.model.habit.HabitDto
import io.github.jan.supabase.SupabaseClient
import io.github.jan.supabase.postgrest.from
import io.github.jan.supabase.postgrest.postgrest

import javax.inject.Inject

class HabitRemoteDataSource @Inject constructor(
    private val supabase: SupabaseClient
) {
    suspend fun fetchHabits(): List<HabitDto> =
        supabase.postgrest[HABITS]
            .select()
            .decodeList<HabitDto>()


    suspend fun upsertHabits(habits: List<HabitDto>) {
        supabase.from(HABITS).upsert(habits)
    }

    suspend fun deleteHabit(habitId: String) {
        supabase.from(HABITS).delete {
            filter {
                eq("id", habitId)
            }
        }
    }

}
