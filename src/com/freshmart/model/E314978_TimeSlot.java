package com.freshmart.model;

public enum E314978_TimeSlot {
    MORNING("Morning", "08:00 - 12:00"),
    AFTERNOON("Afternoon", "12:00 - 16:00"),
    EVENING("Evening", "16:00 - 20:00");

    private final String label;
    private final String timeRange;

    E314978_TimeSlot(String label, String timeRange) {
        this.label = label;
        this.timeRange = timeRange;
    }

    public String getTimeRange() {
        return timeRange;
    }

    @Override
    public String toString() {
        return label + " (" + timeRange + ")";
    }
}
