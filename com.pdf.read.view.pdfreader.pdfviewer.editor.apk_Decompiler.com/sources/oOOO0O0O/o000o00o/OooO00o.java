package oOOO0O0O.o000O00O;

import androidx.concurrent.futures.Wja3o2vx62;
import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import oOOO0O0O.o0Ooooo0.C5537OooOoOO;

public final class OooO00o implements C5537OooOoOO {
    private final SJowARcXwM delegate = new OyIbF7L6XB(this);
    public final WeakReference o0000OO0;

    public OooO00o(Wja3o2vx62 wja3o2vx62) {
        this.o0000OO0 = new WeakReference(wja3o2vx62);
    }

    public final boolean DxDJysLV5r(Throwable th) {
        return this.delegate.setException(th);
    }

    public final boolean Wja3o2vx62() {
        return this.delegate.cancel(true);
    }

    public final void addListener(Runnable runnable, Executor executor) {
        this.delegate.addListener(runnable, executor);
    }

    public final boolean cancel(boolean z) {
        Wja3o2vx62 wja3o2vx62 = (Wja3o2vx62) this.o0000OO0.get();
        boolean cancel = this.delegate.cancel(z);
        if (cancel && wja3o2vx62 != null) {
            wja3o2vx62.HISPj7KHQ7();
        }
        return cancel;
    }

    public final boolean eyd3OXAZgV(Object obj) {
        return this.delegate.set(obj);
    }

    public final Object get() {
        return this.delegate.get();
    }

    public final boolean isCancelled() {
        return this.delegate.isCancelled();
    }

    public final boolean isDone() {
        return this.delegate.isDone();
    }

    public final String toString() {
        return this.delegate.toString();
    }

    public final Object get(long j, TimeUnit timeUnit) {
        return this.delegate.get(j, timeUnit);
    }
}
