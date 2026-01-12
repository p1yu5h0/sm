package com.sm.piyush.model;

public class TimeSlot implements Comparable<TimeSlot> {
    private final int start;
    private final int end;

    public TimeSlot(String startStr, String endStr) {
        this.start = parse(startStr);
        this.end = parse(endStr);
    }

    private int parse(String time) {
        String[] parts = time.split(":");
        return Integer.parseInt(parts[0]) * 60 + Integer.parseInt(parts[1]);
    }

    public boolean overlap(TimeSlot other) {
        return this.start < other.end && other.start < this.end;
    }

    public int getStart() {
        return start;
    }
    public int getEnd() {
        return end;
    }

    @Override
    public int compareTo(TimeSlot o) {
        return this.start - o.start;
    }

    @Override
    public String toString() {
        return String.format("%02d:%02d - %02d:%02d", start / 60, start % 60, end / 60, end % 60);
    }
}
