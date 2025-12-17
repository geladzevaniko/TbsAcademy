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

//    suspend fun addHabits(habit: AddHabitDto) {
//        supabase.postgrest[HABITS]
//            .insert(habit)
//    }
//
//    suspend fun updateHabit(habit: HabitDto) {
//        supabase.from(HABITS).update(
//            {
//                set("is_active", habit.isActive)
//            }
//        ) {
//            filter {
//                eq("id", habit.id)
//            }
//        }
//    }

    suspend fun upsertHabits(habits: List<HabitDto>) {
        supabase.from(HABITS).upsert(habits)
    }

}
