package Ex02;

public class TicketPool2 {
    private String roomName;
    private int tickets;
    private int ticketNumber = 1;

    public TicketPool2(String roomName, int tickets){
        this.roomName = roomName;
        this.tickets = tickets;
    }

    public synchronized void sellTicked(String counterName){
        try{
            while(tickets == 0){
                System.out.println(counterName + ": Hết vé phòng " + roomName + ", đang chờ...");
                wait();
            }

            String ticket = roomName + "-" + String.format("%03d", ticketNumber);
            tickets--;
            System.out.println(counterName + " bán vé " + ticket);
        }catch(InterruptedException e){
            e.printStackTrace();
        }
    }
    public synchronized void addTickets(int amount){
        tickets += amount;
        System.out.println("Đã thêm " + amount + " vé vào phòng " + roomName);
        notifyAll();
    }
}
