package com.day3proj2;

import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

import com.day3proj2.exceptions.InvalidAgeException;
import com.day3proj2.exceptions.InvalidTitleException;
import com.day3proj2.models.Ticket;
import com.day3proj2.services.TicketService;

public class App {
    public static void logError(String error) {

        try {
            FileWriter writer =new FileWriter("error.log", true);
            writer.write(error + "\n");
            writer.close();
        } catch(IOException e) {
            System.out.println("Error writing log file");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        TicketService service =new TicketService();
        int choice;
        do {
            System.out.println("\n===== TICKET SYSTEM =====");
            System.out.println( "1. Add Ticket");
            System.out.println( "2. List Tickets");
            System.out.println("3. Exit");
            System.out.print("Enter Choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch(choice) {
                case 1:
                    try {
                        System.out.print("Enter Name: ");
                        String name = sc.nextLine();
                        System.out.print( "Enter Age: ");
                        int age =sc.nextInt();
                        sc.nextLine();

                        if(age < 18) {
                            throw new InvalidAgeException( "Age must be 18+");
                        }

                        System.out.print("Enter Title: ");

                        String title = sc.nextLine();
                        if(title.length() < 3) {
                            throw new InvalidTitleException("Title must contain minimum 3 characters");
                        }

                        System.out.print("Enter Description: ");
                        String description =sc.nextLine();
                        Ticket ticket =new Ticket(name,age,title,description);

                        service.addTicket(ticket);
                        System.out.println( "Ticket Added Successfully");

                    } catch(Exception e) {
                        System.out.println("Error: " +e.getMessage());
                        logError(e.toString());
                    }
                    break;

                case 2:
                    service.displayTickets();
                    break;

                case 3:
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Invalid Choice");
            }

        } 
        while(choice != 3);
        sc.close();
    }
}