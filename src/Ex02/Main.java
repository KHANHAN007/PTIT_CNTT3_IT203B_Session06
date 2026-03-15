package Ex02;

public class Main {
    public static void main(String[] args) {
        TicketPool2 roomA = new TicketPool2("A", 2);
        TicketPool2 roomB = new TicketPool2("B", 5);

        BookingCounter2 counter1 = new BookingCounter2("Quầy 1", roomA);
        BookingCounter2 counter2 = new BookingCounter2("Quầy 2", roomB);

        Supplier supplier = new Supplier(roomA);

        counter1.start();
        counter2.start();
        supplier.start();
    }
}