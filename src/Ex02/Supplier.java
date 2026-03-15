package Ex02;

public class Supplier extends Thread {
    private TicketPool2 pool;

    public Supplier(TicketPool2 pool) {
        this.pool = pool;
    }

    @Override
    public void run() {
        try {
            Thread.sleep(5000);
            pool.addTickets(3);

        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}