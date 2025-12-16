package com.example.projecttemplate.presentation.worker

import android.content.Context
import android.util.Log
import androidx.hilt.work.HiltWorker
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import com.example.projecttemplate.domain.use_case.worker.SyncHabitsUseCase
import dagger.assisted.Assisted
import dagger.assisted.AssistedInject

@HiltWorker
class SyncHabitsWorker @AssistedInject constructor(
    @Assisted context: Context,
    @Assisted workerParams: WorkerParameters,
    private val syncHabitsUseCase: SyncHabitsUseCase
) : CoroutineWorker(context, workerParams) {

    override suspend fun doWork(): Result {
        return try {
            Log.d("WORKER", "Sync worker started")
            println("======Sync worker started")
            syncHabitsUseCase()
            Log.d("WORKER", "Sync worker finished")
            println("=======Sync worker finished")
            Result.success()
        } catch (e: Exception) {
            Log.d("WORKER", "Sync failed: ${e.message}")
            Result.retry()
        }
    }
}
