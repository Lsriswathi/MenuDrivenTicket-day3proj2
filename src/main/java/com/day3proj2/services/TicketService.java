package com.day3proj2.services;

import java.util.ArrayList;

import com.day3proj2.models.Ticket;

public class TicketService {

    ArrayList<Ticket> tickets =new ArrayList<>();
    public void addTicket(Ticket ticket) {
        tickets.add(ticket);
    }

    public void displayTickets() {
        for(Ticket ticket : tickets) {
            ticket.displayTickets();
            System.out.println("******************");
        }
    }
}