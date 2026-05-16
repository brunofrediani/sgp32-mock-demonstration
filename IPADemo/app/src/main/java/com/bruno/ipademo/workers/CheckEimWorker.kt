package com.bruno.ipademo.workers

import android.content.Context
import androidx.work.CoroutineWorker
import androidx.work.ExistingWorkPolicy
import androidx.work.WorkerParameters
import com.bruno.ipademo.repositories.CheckRepository
import com.bruno.ipademo.scheduler.CheckScheduler
import com.bruno.ipademo.storage.PreferencesManager

class CheckEimWorker(
    context: Context,
    params: WorkerParameters
) : CoroutineWorker(context, params) {

    override suspend fun doWork(): Result {
        val app = applicationContext
        val prefs = PreferencesManager(app)

        CheckRepository.performCheck(app)

        CheckScheduler.scheduleDaily(
            app,
            prefs.getPollingHour(),
            prefs.getPollingMinute(),
            ExistingWorkPolicy.APPEND_OR_REPLACE
        )
        return Result.success()
    }
}
