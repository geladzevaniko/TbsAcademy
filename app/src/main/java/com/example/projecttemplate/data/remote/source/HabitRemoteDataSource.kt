package com.example.projecttemplate.data.remote.source

import com.example.projecttemplate.data.common.ProjectKeys.HABITS
import com.example.projecttemplate.data.remote.model.habit.AddHabitDto
import com.example.projecttemplate.data.remote.model.habit.HabitDto
import com.example.projecttemplate.domain.model.habit.GetHabit
import io.github.jan.supabase.SupabaseClient
import io.github.jan.supabase.postgrest.postgrest

import javax.inject.Inject

class HabitRemoteDataSource @Inject constructor(
    private val supabase: SupabaseClient
) {
    suspend fun fetchHabits(): List<HabitDto> =
        supabase.postgrest[HABITS]
            .select()
            .decodeList<HabitDto>()

    suspend fun addHabits(habit: AddHabitDto) {
        supabase.postgrest[HABITS]
            .insert(habit)
    }

//    suspend fun updateHabit(habit: GetHabit) {
//        supabase.postgrest[HABITS]
//            .update(
//                values = mapOf<String, Any>(
//                    "is_active" to habit.isActive
//                ),
//                filters = mapOf<String, String>(
//                    "id" to "eq.${habit.id}"
//                )
//            )
//    }



}
