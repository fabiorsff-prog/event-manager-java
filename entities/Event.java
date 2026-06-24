package entities;

import entities.enums.EventStatus;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class Event {

    private String title;
    private LocalDate date;
    private EventStatus status;
    private Speaker speaker;
    List<EventTicket> tickets = new ArrayList<>();
    private static final DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    public Event(){
    }

    public Event(String title, LocalDate date, EventStatus status, Speaker speaker) {
        this.title = title;
        this.date = date;
        this.status = status;
        this.speaker = speaker;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public EventStatus getStatus() {
        return status;
    }

    public void setStatus(EventStatus status) {
        this.status = status;
    }

    public Speaker getSpeaker() {
        return speaker;
    }

    public void setSpeaker(Speaker speaker) {
        this.speaker = speaker;
    }

    public List<EventTicket> getTickets() {
        return tickets;
    }

    public void addTicket(EventTicket ticket){
        tickets.add(ticket);
    }
    public void removeTicket(EventTicket ticket){
        tickets.remove(ticket);
    }

    public double totalRevenue(){
        double sum = 0;
        for (EventTicket ticket : tickets){
            sum += ticket.subTotal();
        }
        return sum;
    }

    @Override
    public String toString(){
        StringBuilder sb = new StringBuilder();
        sb.append("Event Title: " + title + "\n");
        sb.append("Event Date: " + date.format(fmt) + "\n");
        sb.append("Status: " + status + "\n");
        sb.append("Speaker: " + speaker + "\n");
        sb.append("Tickets Sold: \n");
        for (EventTicket ticket : tickets){
            sb.append(ticket + "\n");
        }
        sb.append("Total Revenue: $" + String.format("%.2f", totalRevenue()));
        return sb.toString();
    }
}
