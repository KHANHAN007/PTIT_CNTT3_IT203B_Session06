package Ex01;

public class BookingCounter implements Runnable{
    private TicketPool firstRoom;
    private TicketPool secondRoom;
    private String counterName;

    public BookingCounter(String counterName, TicketPool firstRoom, TicketPool secondRoom){
        this.counterName = counterName;
        this.firstRoom = firstRoom;
        this.secondRoom = secondRoom;
    }

    public void sellCombo() {
        synchronized (firstRoom){
            String ticket1 = firstRoom.getTicket();
            if(ticket1 == null){
                System.out.println(counterName + ": Hết vé phòng " + firstRoom.getRoomName() );
                return;
            }

            System.out.println(counterName + ": Bán vé " + ticket1);

            try{
                Thread.sleep(500);
            }catch(InterruptedException e){
                e.printStackTrace();
            }

            synchronized (secondRoom) {

                String ticket2 = secondRoom.getTicket();

                if (ticket2 == null) {
                    System.out.println(counterName + ": Không lấy được vé phòng " + secondRoom.getRoomName());
                    firstRoom.returnTicket(ticket1);
                    return;
                }

                System.out.println(counterName + " bán combo thành công: "
                        + ticket1 + " & " + ticket2);
            }
        }
    }
    @Override
    public void run() {
        sellCombo();
    }
}
