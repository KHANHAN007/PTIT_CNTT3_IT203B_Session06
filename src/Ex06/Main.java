package Ex06;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        CinemaSystem system = new CinemaSystem();
        while (true) {
            System.out.println("""
                        1. Bắt đầu mô phỏng
                        2. Tạm dừng
                        3. Tiếp tục
                        5. Xem thống kê
                        6. Phát hiện deadlock
                        7. Thoát
                        """);
            int choice = sc.nextInt();
            switch (choice) {
                case 1 -> {
                    System.out.print("Số phòng: ");
                    int rooms = sc.nextInt();
                    System.out.print("Số vé/phòng: ");
                    int tickets = sc.nextInt();
                    System.out.print("Số quầy: ");
                    int counters = sc.nextInt();
                    system.start(rooms, tickets, counters);
                }
                case 2 ->
                        system.pause();
                case 3 ->
                        system.resume();
                case 5 ->
                        system.stats();
                case 6 ->
                        DeadlockDetector.detect();
                case 7 -> {
                    system.stop();
                    System.out.println("Kết thúc chương trình.");
                    return;
                }
            }
        }
    }
}