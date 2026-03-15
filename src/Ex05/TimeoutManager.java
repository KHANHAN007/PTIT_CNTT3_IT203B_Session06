package Ex05;

import java.util.*;

public class TimeoutManager implements Runnable {
    private List<TicketPool> pools;

    public TimeoutManager(List<TicketPool> pools) {
        this.pools = pools;
    }

    @Override
    public void run() {
        while (true) {
            try {
                Thread.sleep(1000);
            } catch (Exception e) {
            }
            for (TicketPool p : pools) {

                p.releaseExpiredTickets();
            }
        }
    }
}