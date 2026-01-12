package com.sm.piyush.command;

import java.util.HashMap;
import java.util.Map;

public class CommandRegistry {
    private final Map<String, Command> commands = new HashMap<>();

    public void register(String name, Command cmd){
        commands.put(name, cmd);
    }

    public void execute(String input){
        if(input == null || input.trim().isEmpty()) return;

        String[] tokens = input.trim().split("\\s+");
        String commandName = tokens[0].toUpperCase();

        Command command = commands.get(commandName);
        if(command != null){
            command.execute(tokens);
        } else {
            System.out.println("Unknown command: " + commandName);
        }
    }
}
