package org.yx.zzzcraft;

import java.util.List;

/**
 * Task元素
 */
public class TaskElement {
    private List<RichText> richTexts;
    private List<Participant> participants;
    private Reminder reminder;

    public TaskElement(List<RichText> richTexts) {
        this.richTexts = richTexts;
    }

    // Getters/Setters
    public List<RichText> getRichTexts() { return richTexts; }
    public List<Participant> getParticipants() { return participants; }
    public Reminder getReminder() { return reminder; }
}
