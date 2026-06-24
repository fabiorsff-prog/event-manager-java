package application;

import entities.Event;
import entities.EventTicket;
import entities.Speaker;
import entities.enums.EventStatus;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import java.util.Scanner;

public class Program {
    public static void main(String[] args) {

        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy");

        System.out.println("Enter speaker data:");
        System.out.print("Name: ");
        String name = sc.nextLine();
        System.out.print("Email: ");
        String email = sc.nextLine();
        System.out.print("Birth Date (DD/MM/YYYY): ");
        LocalDate birthDate = LocalDate.parse(sc.next(), fmt);
        Speaker speaker = new Speaker(name, email, birthDate);

        System.out.println();
        System.out.println("Enter event data:");
        System.out.print("Title: ");
        sc.nextLine();
        String title = sc.nextLine();
        System.out.print("Date (DD/MM/YYYY): ");
        LocalDate date = LocalDate.parse(sc.next(), fmt);
        System.out.print("Status: ");
        sc.nextLine();
        String status = sc.nextLine();
        Event event = new Event(title, date, EventStatus.valueOf(status.toUpperCase()), speaker);

        System.out.print("How many ticket categories were sold? ");
        int n = sc.nextInt();

        for(int i = 1; i <= n; i++){
            System.out.println();
            System.out.println("Enter #" + i + " ticket data:");
            System.out.print("Ticket type: ");
            sc.nextLine();
            String ticketType = sc.nextLine();
            System.out.print("Ticket price: ");
            double price = sc.nextDouble();
            System.out.print("Quantity: ");
            int quantity = sc.nextInt();
            EventTicket ticket = new EventTicket(ticketType, price, quantity);
            event.addTicket(ticket);
        }

        System.out.println();
        System.out.println("EVENT SUMMARY:");
        System.out.println(event);

        sc.close();
    }
}
