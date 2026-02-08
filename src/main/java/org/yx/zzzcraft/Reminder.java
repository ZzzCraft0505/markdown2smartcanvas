package org.yx.zzzcraft;

/**
 * 任务提醒
 */
public class Reminder {
    private String creatorId;
    private long dueTime;
    private boolean reminderEnabled;
    private boolean timeEnabled;
    private long reminderTime;

    // Getters
    public String getCreatorId() { return creatorId; }
    public long getDueTime() { return dueTime; }
    public boolean isReminderEnabled() { return reminderEnabled; }
    public boolean isTimeEnabled() { return timeEnabled; }
    public long getReminderTime() { return reminderTime; }
}
