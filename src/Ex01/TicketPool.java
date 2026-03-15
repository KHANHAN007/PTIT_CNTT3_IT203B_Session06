package Ex01;

import java.util.LinkedList;
import java.util.Queue;

public class TicketPool {
    private String roomName;
    private Queue<String> tickets = new LinkedList<>();

    public TicketPool(String roomName, int totalTickets) {
        this.roomName = roomName;

        for(int i = 0; i < totalTickets; i++){
            tickets.add(roomName + "-" + String.format("%03d", i));
        }
    }

    public String getTicket(){
        return tickets.poll();
    }
    public void returnTicket(String ticket){
        if(ticket != null){
            tickets.add(ticket);
        }
    }

    public boolean hasTickets(){
        return !tickets.isEmpty();
    }

    public String getRoomName(){
        return roomName;
    }
}
