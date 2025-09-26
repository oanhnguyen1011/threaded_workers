package org.weather;

import org.weather.rc_exploiter.ResourcesExploiter;
import org.weather.workers.ThreadedWorkerWithoutSync;

public class Main {
    public static void main(String[] args) {
        // Tạo tài nguyên chia sẻ
        ResourcesExploiter resource = new ResourcesExploiter(0);

        // Tạo 3 worker
        ThreadedWorkerWithoutSync worker1 = new ThreadedWorkerWithoutSync(resource);
        ThreadedWorkerWithoutSync worker2 = new ThreadedWorkerWithoutSync(resource);
        ThreadedWorkerWithoutSync worker3 = new ThreadedWorkerWithoutSync(resource);

        // Khởi động 3 luồng
        worker1.start();
        worker2.start();
        worker3.start();

        // Chờ các luồng hoàn tất
        try {
            worker1.join();
            worker2.join();
            worker3.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        // In kết quả cuối cùng của rsc
        System.out.println("Giá trị cuối cùng của rsc: " + resource.getRsc());
    }
}
