package oOOO0O0O.oO0OooO0;

import android.os.Handler;
import oOOO0O0O.o0000O0.DxDJysLV5r;
import oOOO0O0O.oO0OOOO0.Wja3o2vx62;

/* renamed from: oOOO0O0O.oO0OooO0.BsUTWEAMAI  reason: case insensitive filesystem */
public final class C8017BsUTWEAMAI implements Runnable, Wja3o2vx62 {
    private final Runnable delegate;
    private volatile boolean disposed;
    private final Handler handler;

    public C8017BsUTWEAMAI(Handler handler2, Runnable runnable) {
        this.handler = handler2;
        this.delegate = runnable;
    }

    public final void dispose() {
        this.handler.removeCallbacks(this);
        this.disposed = true;
    }

    public final boolean isDisposed() {
        return this.disposed;
    }

    public final void run() {
        try {
            this.delegate.run();
        } catch (Throwable th) {
            DxDJysLV5r.OooOOo(th);
        }
    }
}
