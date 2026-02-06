package oOOO0O0O.OoooO0O;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* renamed from: oOOO0O0O.OoooO0O.DxDJysLV5r  reason: case insensitive filesystem */
public final class C0757DxDJysLV5r extends C0756BsUTWEAMAI {
    private final ExecutorService mDiskIO = Executors.newFixedThreadPool(4, new C0760eyd3OXAZgV());
    private final Object mLock = new Object();
    private volatile Handler mMainHandler;

    public final void HISPj7KHQ7(Runnable runnable) {
        this.mDiskIO.execute(runnable);
    }

    public final boolean Wja3o2vx62() {
        return Looper.getMainLooper().getThread() == Thread.currentThread();
    }

    public final void eyd3OXAZgV(Runnable runnable) {
        if (this.mMainHandler == null) {
            synchronized (this.mLock) {
                try {
                    if (this.mMainHandler == null) {
                        this.mMainHandler = Handler.createAsync(Looper.getMainLooper());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        this.mMainHandler.post(runnable);
    }
}
