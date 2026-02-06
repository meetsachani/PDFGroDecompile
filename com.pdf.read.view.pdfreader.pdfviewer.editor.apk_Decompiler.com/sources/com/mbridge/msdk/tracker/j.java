package com.mbridge.msdk.tracker;

import android.util.Log;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

class j {
    private volatile ThreadPoolExecutor a;

    public class a implements ThreadFactory {
        public a() {
        }

        public Thread newThread(Runnable runnable) {
            return new Thread(runnable, "MBridgeTrackThread");
        }
    }

    public static final class b implements Runnable {
        private final Runnable a;

        public b(Runnable runnable) {
            this.a = runnable;
        }

        public void run() {
            if (!y.b((Object) this.a)) {
                try {
                    this.a.run();
                } catch (Exception e) {
                    if (a.a) {
                        Log.e("TrackManager", "execute error", e);
                    }
                }
            }
        }
    }

    public void a(Runnable runnable) {
        if (this.a == null) {
            this.a = a();
        }
        if (!this.a.isShutdown()) {
            this.a.execute(new b(runnable));
        }
    }

    private ThreadPoolExecutor a() {
        return new ThreadPoolExecutor(1, 1, 0, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(), new a(), new ThreadPoolExecutor.DiscardPolicy());
    }
}
