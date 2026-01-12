package com.sm.piyush.model;

public class Booking {
    private final TimeSlot timeSlot;
    private final String personName;

    public Booking(TimeSlot timeSlot, String personName) {
        this.timeSlot = timeSlot;
        this.personName = personName;
    }

    public TimeSlot getTimeSlot() {
        return timeSlot;
    }
    public String getPersonName() {
        return personName;
    }
}
