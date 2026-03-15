package Ex06;

public class Ticket {
    String id;
    String room;

    boolean sold = false;

    public Ticket(String id, String room) {
        this.id = id;
        this.room = room;
    }
}