package Ex04;

import java.util.ArrayList;
import java.util.List;

public class TicketPool {
    private String roomName;
    private List<Ticket> tickets = new ArrayList<>();

    public TicketPool(String roomName, int count){
        this.roomName = roomName;
        for(int i = 0;i<count;i++){
            addTicket(i);
        }
    }

    private void addTicket(int number) {
        String id = roomName + "-" + String.format("%03d", number);
        tickets.add(new Ticket(id, roomName));
    }

    public synchronized Ticket sellTicket() {
        for (Ticket t : tickets) {
            if (!t.isSold()) {
                t.setSold(true);
                return t;
            }

        }
        return null;
    }

    public int getRemainingTickets() {
        int count = 0;
        for (Ticket t : tickets) {
            if (!t.isSold()) count++;
        }

        return count;
    }
}
