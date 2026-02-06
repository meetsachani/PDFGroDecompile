package oOOO0O0O.oOO0O0o;

import java.util.concurrent.ConcurrentLinkedDeque;

public final class DxDJysLV5r implements Runnable {
    private final ConcurrentLinkedDeque<Runnable> tasks = new ConcurrentLinkedDeque<>();

    public final void HISPj7KHQ7(R7N8DF4OVS r7n8df4ovs) {
        this.tasks.add(r7n8df4ovs);
    }

    public final void run() {
        while (true) {
            Runnable pollFirst = this.tasks.pollFirst();
            if (pollFirst != null) {
                try {
                    pollFirst.run();
                } catch (Throwable unused) {
                }
            } else {
                try {
                    Thread.sleep(5000);
                } catch (InterruptedException unused2) {
                    Thread.currentThread().interrupt();
                }
            }
        }
    }
}
