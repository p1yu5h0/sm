package com.sm.piyush.model;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Room {
    private final String building;
    private final String name;
    private final int capacity;
    private final List<Booking> bookings = new ArrayList<>();

    public Room(String building, String name, int capacity) {
        this.building = building;
        this.name = name;
        this.capacity = capacity;
    }

    public boolean addBooking(Booking booking) {
        for(Booking b : bookings) {
            if(b.getTimeSlot().overlap(booking.getTimeSlot())) {
                return false;
            }
        }
        bookings.add(booking);
        bookings.sort(Comparator.comparing(Booking::getTimeSlot));
        return true;
    }

    public boolean removeBooking(TimeSlot timeSlot) {
        return bookings.removeIf(b -> b.getTimeSlot().getStart() == timeSlot.getStart() && b.getTimeSlot().getEnd() == timeSlot.getEnd());
    }

    public boolean isAvailable(TimeSlot timeSlot) {
        for(Booking b : bookings) {
            if(b.getTimeSlot().overlap(timeSlot)) {
                return false;
            }
        }
        return true;
    }

    public List<Booking> getBookings() {
        return bookings;
    }

    public String getName(){
        return name;
    }

    public int getCapacity() {
        return capacity;
    }
}
