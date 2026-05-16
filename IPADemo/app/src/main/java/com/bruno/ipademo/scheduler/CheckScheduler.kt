package com.bruno.ipademo.scheduler

import android.content.Context
import androidx.work.ExistingWorkPolicy
import androidx.work.OneTimeWorkRequestBuilder
import androidx.work.WorkManager
import com.bruno.ipademo.workers.CheckEimWorker
import java.util.Calendar
import java.util.concurrent.TimeUnit

object CheckScheduler {

    private const val UNIQUE_NAME = "daily_polling"

    fun scheduleDaily(
        context: Context,
        hour: Int,
        minute: Int,
        policy: ExistingWorkPolicy = ExistingWorkPolicy.REPLACE
    ){


        val now = Calendar.getInstance()
        val target = Calendar.getInstance()

        target.set(
            Calendar.HOUR_OF_DAY,
            hour
        )
        target.set(
            Calendar.MINUTE,
            minute
        )
        target.set(
            Calendar.SECOND,
            0
        )

        if (target.before(now)){
            target.add(
                Calendar.DAY_OF_YEAR,
                1
            )
        }
        val initialDelay = target.timeInMillis - now.timeInMillis

        val request = OneTimeWorkRequestBuilder<CheckEimWorker>()
            .setInitialDelay(
                initialDelay,
                TimeUnit.MILLISECONDS
            ).build()


        WorkManager
            .getInstance(context)
            .enqueueUniqueWork(
                UNIQUE_NAME,
                policy,
                request
            )
    }

}
