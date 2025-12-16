package com.example.projecttemplate.domain.use_case.habit

import com.example.projecttemplate.domain.model.habit.AddHabit
import com.example.projecttemplate.domain.repository.habit.HabitRepository
import io.github.jan.supabase.SupabaseClient
import io.github.jan.supabase.gotrue.auth
import java.util.UUID
import javax.inject.Inject

class AddHabitUseCase @Inject constructor(
    private val repository: HabitRepository,
    private val supabase: SupabaseClient
){
    suspend operator fun invoke(habit: AddHabit){
        val currentUserId = supabase.auth.currentUserOrNull()?.id
            ?: throw IllegalStateException("User not authenticated")
        val habitId = UUID.randomUUID().toString()
        println("@@@ $currentUserId  $habitId")

        val habitWithIds = habit.copy(
            id = habitId,
            userId = currentUserId
        )
        repository.addHabit(habitWithIds)
    }
}