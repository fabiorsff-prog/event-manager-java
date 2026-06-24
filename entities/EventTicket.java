package entities;

public class EventTicket {

    private String ticketType;
    private Double price;
    private Integer quantity;

    public EventTicket(){
    }

    public EventTicket(String ticketType, Double price, Integer quantity) {
        this.ticketType = ticketType;
        this.price = price;
        this.quantity = quantity;
    }

    public String getTicketType() {
        return ticketType;
    }

    public void setTicketType(String ticketType) {
        this.ticketType = ticketType;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }

    public double subTotal(){
        return price * quantity;
    }

    public String toString(){
        return  ticketType + ", $" + String.format("%.2f", price) + ", Quantity: " + quantity + ", Subtotal: $"  + String.format("%.2f", subTotal());
    }
}
