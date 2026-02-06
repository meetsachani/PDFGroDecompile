package oOOO0O0O.DxDJysLV5r;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public final class Wja3o2vx62 extends eyd3OXAZgV {
    private final Object a = new Object();

    /* renamed from: b  reason: collision with root package name */
    private ExecutorService f3620b = Executors.newFixedThreadPool(2);
    private volatile Handler c;

    public final void HISPj7KHQ7(Runnable runnable) {
        this.f3620b.execute(runnable);
    }

    public final void Wja3o2vx62(Runnable runnable) {
        if (this.c == null) {
            synchronized (this.a) {
                try {
                    if (this.c == null) {
                        this.c = new Handler(Looper.getMainLooper());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        this.c.post(runnable);
    }

    public final boolean eyd3OXAZgV() {
        return Looper.getMainLooper().getThread() == Thread.currentThread();
    }
}
