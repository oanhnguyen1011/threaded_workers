package org.weather.workers;

import org.weather.rc_exploiter.ResourcesExploiter;

public class ThreadedWorkerWithoutSync extends Thread {
    // Tài nguyên chia sẻ
    private ResourcesExploiter rExp;

    // Phương thức khởi tạo
    public ThreadedWorkerWithoutSync(ResourcesExploiter rExp) {
        this.rExp = rExp;
    }

    // Override phương thức run
    @Override
    public void run() {
        for (int i = 0; i < 1000; i++) {
            rExp.exploit();
        }
    }
}

