package Ex02;

public class BookingCounter2 extends Thread{
    private TicketPool2 pool;
    private String counterName;

    public BookingCounter2(String counterName, TicketPool2 pool){
        this.counterName = counterName;
        this.pool = pool;
    }

    @Override
    public void run() {
        while(true){
             pool.sellTicked(counterName);
             try{
                 Thread.sleep(1000);
             }catch(InterruptedException e){
                 e.printStackTrace();
             }
         }
    }
}
