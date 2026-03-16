package org.example.ui;

import org.example.service.TrackerService;

import java.time.Month;
import java.util.Scanner;

public class AppRunner {

    private final TrackerService service;
    private final Scanner scanner;

    public AppRunner(TrackerService service){
        this.service = service;
        this.scanner = new Scanner(System.in);
    }

    public void run(){
        System.out.println("Tracker started. Type 'help' for commands.");
        boolean running = true;
        while(running){
            System.out.print(">");
            String input = scanner.nextLine();
            running = processCommand(input);
        }
    }

    public boolean processCommand(String input){
        String[] parts = input.split("\\s+");
        String command = parts[0].toLowerCase();
        switch(command.toLowerCase()){
            case "add":
                handleAdd(parts);
                break;

            case "update":
                if(parts.length >= 4){
                    service.update(Integer.parseInt(parts[1]), parts[2], Integer.parseInt(parts[3]));
                }
                else{
                    System.out.println("Usage: update <id> <description> <amount>");
                }
                break;
            case "delete":
                if(parts.length >= 2){
                    int id = Integer.parseInt(parts[1]);
                    service.delete(id);
                }
                else{
                    System.out.println("Usage: delete <id>");
                }
                break;
            case "list":
                service.getList();
                break;
            case "sum":
            case "summary":
                if(parts.length == 1){
                    System.out.println("Total sum: " + service.summary());
                }
                else{
                    Month targetMonth = parseMonth(parts[1]);
                    if(targetMonth != null){
                        int monthlySum = service.getSumByMonth(targetMonth);
                        System.out.println("Total for " + targetMonth + ": " + monthlySum);
                    }
                    else{
                        System.out.println("Invalid month. Use 1-12 or month name (e.g., June, july");
                    }
                }
                break;
            case "help":
                System.out.println("""
                        Commands:
                        add <description> <amount>
                        update <id> <description> <amount>
                        delete <id>
                        list
                        sum / summary
                        sum <month> / sum <month number>
                        exit
                        """);
                break;
            case "exit":
                System.out.println("Exiting tracker.");
                return false;
            default:
                System.out.println("Unknown command. Type 'help'.");
        }
        return true;
    }

    private void handleAdd(String[] parts){
        if(parts.length >= 3){
            service.add(parts[1], Integer.parseInt(parts[2]));
        }
        else{
            System.out.println("Usage: add <description> <amount>");
        }
    }

    private Month parseMonth(String input){
        try{
            int monthValue = Integer.parseInt(input);
            if(monthValue >= 1 && monthValue <= 12){
                return Month.of(monthValue);
            }
        }
        catch(NumberFormatException e){
            try{
                return Month.valueOf(input.toUpperCase());
            }
            catch(IllegalArgumentException ignored){
                return null;
            }
        }
        return null;
    }
}
