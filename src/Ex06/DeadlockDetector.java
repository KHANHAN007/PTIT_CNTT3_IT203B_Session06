package Ex06;

import java.lang.management.*;

public class DeadlockDetector {
    public static void detect() {
        ThreadMXBean bean =
                ManagementFactory.getThreadMXBean();
        long[] ids = bean.findDeadlockedThreads();
        System.out.println("Đang quét deadlock...");
        if (ids == null) {
            System.out.println("Không phát hiện deadlock.");
        } else {
            System.out.println("Phát hiện deadlock!");

        }
    }
}