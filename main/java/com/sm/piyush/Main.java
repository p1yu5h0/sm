package com.sm.piyush;

import com.sm.piyush.command.CommandRegistry;
import com.sm.piyush.service.BookingService;
import java.util.Scanner;


public class Main {
    public static void main(String[] args) {
        BookingService bookingService = new BookingService();
        CommandRegistry commandRegistry = new CommandRegistry();
        Scanner scanner = new Scanner(System.in);
        commandRegistry.register("ADD_ROOM", tokens ->
              bookingService.addRoom(tokens[1], tokens[2], Integer.parseInt(tokens[3]))
        );
        commandRegistry.register("BOOK", tokens ->
                bookingService.bookRoom(tokens[1], tokens[2], tokens[3], tokens[4])
        );
        commandRegistry.register("CANCEL", tokens ->
                bookingService.cancelBooking(tokens[1], tokens[2], tokens[3])
        );
        commandRegistry.register("LIST_BOOKINGS", tokens ->
                bookingService.listBookings(tokens[1])
        );
        commandRegistry.register("SUGGEST", tokens ->
                bookingService.suggestRooms(tokens[1], tokens[2], Integer.parseInt(tokens[3]))
        );
        while (scanner.hasNextLine()) {
            commandRegistry.execute(scanner.nextLine());
        }
        scanner.close();
    }
}
