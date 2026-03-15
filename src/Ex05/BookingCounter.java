package Ex05;

import java.util.*;

public class BookingCounter implements Runnable {
    private String counterName;
    private List<TicketPool> pools;

    Random random = new Random();

    public BookingCounter(String counterName, List<TicketPool> pools) {
        this.counterName = counterName;
        this.pools = pools;
    }

    @Override
    public void run() {

        while (true) {

            TicketPool pool =
                    pools.get(random.nextInt(pools.size()));

            boolean vip = random.nextBoolean();

            Ticket t = pool.holdTicket(vip, counterName);

            if (t == null) continue;

            try {
                Thread.sleep(3000);
            } catch (Exception e) {
            }

            pool.sellHeldTicket(t, counterName);

        }
    }
}