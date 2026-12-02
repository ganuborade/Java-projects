package com.HashSet;

import java.util.*;

public class RemoveDuplicteArryUsingset {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Service service = new Service();

        if (sc.hasNextInt()) {
            int n = sc.nextInt();

            for (int i = 0; i < n; i++) {
                int id = sc.nextInt();
                sc.nextLine();

                String name = sc.nextLine();
                String mName = sc.nextLine();

                Ticket ticket = new Ticket(id, name, mName);
                service.bookTicket(ticket);
            }

            // Read cancel ID
            if (sc.hasNextInt()) {
                int id1 = sc.nextInt();
                service.cancel(id1);
            }
        }

        sc.close();
    }
}

class Service {
    private LinkedList<Ticket> tickets = new LinkedList<>();

    public void bookTicket(Ticket t) {

        for (Ticket ticket : tickets) {
            if (ticket.getId() == t.getId()) {
                System.out.println("Ticket Already Booked");
                return;
            }
        }

        tickets.add(t);
        System.out.println("Ticket Booked Successfully");
    }

    public void cancel(int cancelId) {

        Iterator<Ticket> it = tickets.iterator();

        while (it.hasNext()) {
            Ticket ticket = it.next();

            if (ticket.getId() == cancelId) {
                it.remove();
                System.out.println("Ticket Cancelled Successfully");
                return;
            }
        }

        System.out.println("Ticket Not Found");
    }
}

class Ticket {
    private int id;
    private String name;
    private String mName;

    public Ticket(int id, String name, String mName) {
        this.id = id;
        this.name = name;
        this.mName = mName;
    }

    public int getId() {
        return id;
    }

    @Override
    public String toString() {
        return id + " " + name + " " + mName;
    }
}