package com.sm.piyush.service;

import com.sm.piyush.model.Booking;
import com.sm.piyush.model.Room;
import com.sm.piyush.model.TimeSlot;

import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class BookingService {
    private final Map<String, Room> roomRepository = new HashMap<>();

    public void addRoom(String building, String name, int capacity){
        if(!roomRepository.containsKey(name)){
            roomRepository.put(name, new Room(building, name, capacity));
            System.out.println("Room '" + name + "' added to " + building + ".");
        }
    }

    public void bookRoom(String roomName, String start, String end, String person) {
        Room room = roomRepository.get(roomName);
        if (room == null) {
            System.out.println("Booking Failed: Room " + roomName + " does not exist.");
            return;
        }
        TimeSlot slot = new TimeSlot(start, end);
        for (Booking existing : room.getBookings()) {
            if (existing.getTimeSlot().overlap(slot)) {
                System.out.println("Booking Failed: " + roomName + " is already booked during " + existing.getTimeSlot()); //existing slot need to print if failed booking
                return;
            }
        }
        Booking booking = new Booking(slot, person);
        room.addBooking(booking); // no conflict case, used in sout
        System.out.println("Booking Created: " + roomName + " (" + slot + ") for " + person);
    }

    public void cancelBooking(String roomName, String start, String end) {
        Room room = roomRepository.get(roomName);
        if (room == null) {
            System.out.println("Booking Cancel Failed: Room " + roomName + " does not exist.");
            return;
        }

        TimeSlot slot = new TimeSlot(start, end);
        if (room.removeBooking(slot)) {
            System.out.println("Booking Cancelled: " + roomName + " (" + slot + ")");
        } else {
            System.out.println("Booking Cancel Failed: No booking found for " + roomName + " (" + slot + ")");
        }
    }

    public void listBookings(String roomName) {
        Room room = roomRepository.get(roomName);
        System.out.println("Bookings for " + roomName + ":");
        if (room == null || room.getBookings().isEmpty()) {
            System.out.println("(No bookings found)");
            return;
        }
        for (Booking b : room.getBookings()) {
            System.out.println("- " + b.getTimeSlot() + " " + b.getPersonName());
        }
    }

    public void suggestRooms(String Start, String end, int minCapacity) {
        TimeSlot slot = new TimeSlot(Start, end);
        List<Room> suggestions = roomRepository.values().stream()
                .filter(r->r.getCapacity() >= minCapacity)
                .filter(r->r.isAvailable(slot))
                .sorted(Comparator.comparing(Room::getName))
                .toList();
        if (suggestions.isEmpty()){
            System.out.println("Suggestions for " + slot + " (Min Capacity: " + minCapacity + "):");
            System.out.println("(no rooms available)");
            return;
        }
        int minFound = suggestions.stream()
                .mapToInt(Room::getCapacity)
                .min()
                .orElse(minCapacity);

        System.out.println("Suggestions for " + slot + " (Min Capacity: " + minCapacity + "):");
        for (Room r : suggestions) {
            System.out.println("- " + r.getName() + " (Capacity: " + r.getCapacity() + ")");
        }
    }
}
