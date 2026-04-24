package com.mentorconnect

import android.app.Application
import android.app.NotificationChannel
import android.app.NotificationManager
import android.os.Build
import dagger.hilt.android.HiltAndroidApp

@HiltAndroidApp
class MentorConnectApp : Application() {

    override fun onCreate() {
        super.onCreate()
        createNotificationChannels()
    }

    private fun createNotificationChannels() {
        val bookingChannel = NotificationChannel(
            BOOKING_CHANNEL_ID,
            "Booking Notifications",
            NotificationManager.IMPORTANCE_HIGH
        ).apply {
            description = "Notifications for booking confirmations and updates"
            enableVibration(true)
        }

        val reminderChannel = NotificationChannel(
            REMINDER_CHANNEL_ID,
            "Session Reminders",
            NotificationManager.IMPORTANCE_HIGH
        ).apply {
            description = "Reminders for upcoming mentoring sessions"
            enableVibration(true)
        }

        val manager = getSystemService(NotificationManager::class.java)
        manager.createNotificationChannel(bookingChannel)
        manager.createNotificationChannel(reminderChannel)
    }

    companion object {
        const val BOOKING_CHANNEL_ID = "mentor_connect_channel"
        const val REMINDER_CHANNEL_ID = "mentor_connect_reminders"
    }
}
