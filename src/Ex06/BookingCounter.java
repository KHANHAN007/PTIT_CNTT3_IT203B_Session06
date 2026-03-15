package Ex06;
import java.util.*;

public class BookingCounter implements Runnable {
    String name;
    List<TicketPool> pools;
    Random random = new Random();

    volatile boolean running = true;
    volatile boolean paused = false;

    public BookingCounter(String name, List<TicketPool> pools) {
        this.name = name;
        this.pools = pools;
    }

    public void pause() {
        paused = true;
    }

    public void resume() {
        paused = false;
    }

    public void stop() {
        running = false;
    }

    @Override
    public void run() {
        System.out.println(name + " bắt đầu bán vé...");
        while (running) {
            if (paused) continue;
            TicketPool pool = pools.get(random.nextInt(pools.size()));
            Ticket t = pool.sellTicket();
            if (t != null) {
                System.out.println(name + " đã bán vé " + t.id);
                try {
                    Thread.sleep(500);
                } catch (Exception e) {}
            }
        }
    }
}