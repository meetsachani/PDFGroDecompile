package oOOO0O0O.oO0OooO0;

import android.os.Handler;
import android.os.Message;
import io.reactivex.internal.disposables.EmptyDisposable;
import java.util.concurrent.TimeUnit;
import oOOO0O0O.oO0OOO0.C7794OooOOO0;
import oOOO0O0O.oO0OOOO0.Wja3o2vx62;

/* renamed from: oOOO0O0O.oO0OooO0.DxDJysLV5r  reason: case insensitive filesystem */
public final class C8018DxDJysLV5r extends C7794OooOOO0 {
    private final boolean async;
    private volatile boolean disposed;
    private final Handler handler;

    public C8018DxDJysLV5r(Handler handler2, boolean z) {
        this.handler = handler2;
        this.async = z;
    }

    public final Wja3o2vx62 Wja3o2vx62(Runnable runnable, long j, TimeUnit timeUnit) {
        if (runnable == null) {
            throw new NullPointerException("run == null");
        } else if (timeUnit == null) {
            throw new NullPointerException("unit == null");
        } else if (this.disposed) {
            return EmptyDisposable.INSTANCE;
        } else {
            Handler handler2 = this.handler;
            C8017BsUTWEAMAI bsUTWEAMAI = new C8017BsUTWEAMAI(handler2, runnable);
            Message obtain = Message.obtain(handler2, bsUTWEAMAI);
            obtain.obj = this;
            if (this.async) {
                obtain.setAsynchronous(true);
            }
            this.handler.sendMessageDelayed(obtain, timeUnit.toMillis(j));
            if (!this.disposed) {
                return bsUTWEAMAI;
            }
            this.handler.removeCallbacks(bsUTWEAMAI);
            return EmptyDisposable.INSTANCE;
        }
    }

    public final void dispose() {
        this.disposed = true;
        this.handler.removeCallbacksAndMessages(this);
    }

    public final boolean isDisposed() {
        return this.disposed;
    }
}
