package Ex03;

public class BookingCounter implements Runnable {
    private String counterName;
    private TicketPool pool;
    private int sold = 0;

    public BookingCounter(String counterName, TicketPool pool) {
        this.counterName = counterName;
        this.pool = pool;
    }

    public int getSold() {
        return sold;
    }

    @Override
    public void run(){
        while(true){
            Ticket ticket = pool.sellTicket();
            if(ticket == null){
                break;
            }
            sold++;
            System.out.println(counterName + " đã bán vé " + ticket.getId());

            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }        }
    }
}
