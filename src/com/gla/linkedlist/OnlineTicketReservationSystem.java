package com.gla.linkedlist;

public class OnlineTicketReservationSystem {
    private static class Ticket {
        int id;
        String customer, movie, seat, bookingTime;
        Ticket next;

        Ticket(int id, String customer, String movie, String seat, String bookingTime) {
            this.id = id;
            this.customer = customer;
            this.movie = movie;
            this.seat = seat;
            this.bookingTime = bookingTime;
        }

        public String toString() {
            return id + " | " + customer + " | " + movie + " | " + seat + " | " + bookingTime;
        }
    }

    private Ticket head, tail;
    private int size;

    private void add(Ticket ticket) {
        if (head == null) head = ticket;
        else tail.next = ticket;
        tail = ticket;
        tail.next = head;
        size++;
    }

    private boolean remove(int id) {
        if (head == null) return false;
        Ticket previous = tail;
        Ticket ticket = head;
        do {
            if (ticket.id == id) {
                if (size == 1) {
                    head = tail = null;
                } else {
                    previous.next = ticket.next;
                    if (ticket == head) head = ticket.next;
                    if (ticket == tail) tail = previous;
                }
                ticket.next = null;
                size--;
                return true;
            }
            previous = ticket;
            ticket = ticket.next;
        } while (ticket != head);
        return false;
    }

    private void display() {
        Ticket ticket = head;
        for (int i = 0; i < size; i++) {
            System.out.println(ticket);
            ticket = ticket.next;
        }
    }

    private void search(String value, boolean byCustomer) {
        Ticket ticket = head;
        for (int i = 0; i < size; i++) {
            String field = byCustomer ? ticket.customer : ticket.movie;
            if (field.equalsIgnoreCase(value)) System.out.println(ticket);
            ticket = ticket.next;
        }
    }

    private int count() {
        return size;
    }

    public static void main(String[] args) {
        OnlineTicketReservationSystem list = new OnlineTicketReservationSystem();
        list.add(new Ticket(1, "Aman", "Interstellar", "A3", "10:00"));
        list.add(new Ticket(2, "Riya", "Inception", "B1", "10:15"));
        list.add(new Ticket(3, "Neha", "Interstellar", "A4", "10:30"));
        System.out.println("Customer search:");
        list.search("Riya", true);
        System.out.println("Movie search:");
        list.search("Interstellar", false);
        list.remove(2);
        System.out.println("Current tickets:");
        list.display();
        System.out.println("Total tickets: " + list.count());
    }
}
