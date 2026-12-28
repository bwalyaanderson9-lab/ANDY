package com.andy.goals
import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.*
import android.os.Build
import androidx.core.app.NotificationCompat

class ReminderReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent?) {
        val manager = context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            manager.createNotificationChannel(NotificationChannel("andy", "ANDY Reminder", NotificationManager.IMPORTANCE_HIGH))
        }
        val notif = NotificationCompat.Builder(context, "andy")
            .setSmallIcon(android.R.drawable.ic_dialog_info)
            .setContentTitle("ANDY - 06:00 Goal Checklist")
            .setContentText("Good morning Andy! Check your 2027 goals today.")
            .setPriority(NotificationCompat.PRIORITY_HIGH).build()
        manager.notify(1, notif)
    }
}
