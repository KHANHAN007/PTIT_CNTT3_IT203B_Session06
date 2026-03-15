package Ex06;

import java.util.*;
import java.util.concurrent.*;

public class CinemaSystem {
    List<TicketPool> pools = new ArrayList<>();
    List<BookingCounter> counters = new ArrayList<>();
    ExecutorService executor;

    public void start(int rooms, int tickets, int countersNum) {
        executor = Executors.newFixedThreadPool(countersNum);
        for (int i = 0; i < rooms; i++) {
            char room = (char) ('A' + i);
            pools.add(new TicketPool("" + room, tickets));
        }

        for (int i = 1; i <= countersNum; i++) {
            BookingCounter c = new BookingCounter("Quầy " + i, pools);
            counters.add(c);
            executor.submit(c);
        }
        System.out.println("Đã khởi tạo hệ thống với "
                + rooms + " phòng, "
                + (rooms * tickets)
                + " vé, "
                + countersNum + " quầy");
    }

    public void pause() {
        for (BookingCounter c : counters)
            c.pause();
        System.out.println("Đã tạm dừng tất cả quầy bán vé.");
    }

    public void resume() {
        for (BookingCounter c : counters)
            c.resume();
        System.out.println("Đã tiếp tục hoạt động.");
    }

    public void stop() {
        for (BookingCounter c : counters)
            c.stop();
        executor.shutdownNow();
        System.out.println("Đang dừng hệ thống...");
    }

    public void stats() {
        System.out.println("=== THỐNG KÊ HIỆN TẠI ===");
        int revenue = 0;
        for (TicketPool p : pools) {
            int sold = p.soldCount();
            System.out.println("Phòng "
                    + p.roomName + ": Đã bán "
                    + sold + "/" + p.total());
            revenue += sold * 250000;
        }
        System.out.println("Tổng doanh thu: "
                + revenue + " VNĐ");
    }
}