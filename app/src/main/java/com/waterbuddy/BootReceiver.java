package com.waterbuddy;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/**
 * Alarms scheduled with AlarmManager are cleared when the device reboots.
 * This restores the reminder chain on boot, provided reminders are enabled.
 */
public class BootReceiver extends BroadcastReceiver {
    @Override
    public void onReceive(Context context, Intent intent) {
        if (intent == null || intent.getAction() == null) {
            return;
        }
        if (Intent.ACTION_BOOT_COMPLETED.equals(intent.getAction())) {
            if (WaterReminderScheduler.areRemindersEnabled(context)) {
                WaterReminderScheduler.scheduleHourlyReminders(context);
            }
        }
    }
}
