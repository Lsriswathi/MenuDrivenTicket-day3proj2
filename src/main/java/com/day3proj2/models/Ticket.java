package com.day3proj2.models;

public class Ticket extends User {
    private String title;
    private String description;
    public Ticket(String name, int age, String title, String description) {
        super(name, age);
        this.title = title;
        this.description = description;
    }
    
    public void displayTickets(){
        System.out.println("Name:"+getName());
        System.out.println("Age:"+getAge());
        System.out.println("Title:"+title);
        System.out.println("Description:"+description);
    }
}
