package Ex05;

import java.util.ArrayList;
import java.util.List;

public class TicketPool {
    private String roomName;
    private List<Ticket> tickets = new ArrayList<>();

    public TicketPool(String roomName, int capacity){
        this.roomName = roomName;
        for(int i = 1; i <= capacity; i++){
            String id = roomName + "-" + String.format("%03d", i);
            tickets.add(new Ticket(id, roomName));
        }
    }

    public synchronized Ticket holdTicet(boolean vip, String counter) {
        for (Ticket t : tickets) {
            if (!t.isSold && !t.isHeld) {
                t.isHeld = true;
                t.isVIP = vip;

                t.holdExpiryTime = System.currentTimeMillis() + 5000;

                System.out.println(counter + ": Đã giữ vé " + t.ticketId +
                        (vip ? " (VIP)" : "") +
                        ". Vui lòng thanh toán trong 5s");

                return t;
            }
        }

        return null;
    }

    public synchronized Ticket holdTicket(boolean vip, String counter) {
        for (Ticket t : tickets) {
            if (!t.isSold && !t.isHeld) {
                t.isHeld = true;
                t.isVIP = vip;
                t.holdExpiryTime = System.currentTimeMillis() + 5000;
                System.out.println(counter + ": Đã giữ vé " + t.ticketId +
                        (vip ? " (VIP)" : "") +
                        ". Vui lòng thanh toán trong 5s");

                return t;
            }
        }

        return null;
    }

    public synchronized void sellHeldTicket(Ticket t, String counter) {
        if (t != null && t.isHeld && !t.isSold) {
            t.isHeld = false;
            t.isSold = true;

            System.out.println(counter +
                    ": Thanh toán thành công vé " + t.ticketId);
        }
    }

    public synchronized void releaseExpiredTickets() {
        long now = System.currentTimeMillis();
        for (Ticket t : tickets) {
            if (t.isHeld && !t.isSold && now > t.holdExpiryTime) {
                t.isHeld = false;
                System.out.println(
                        "TimeoutManager: Vé "
                                + t.ticketId +
                                " hết hạn giữ, đã trả lại kho"
                );
            }
        }
    }
}

