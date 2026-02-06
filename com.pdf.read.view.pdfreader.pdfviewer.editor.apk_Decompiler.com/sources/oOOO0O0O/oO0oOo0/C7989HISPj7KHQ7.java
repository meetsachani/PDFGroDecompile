package oOOO0O0O.oO0Ooo0;

import io.reactivex.internal.disposables.EmptyDisposable;
import java.util.concurrent.TimeUnit;
import oOOO0O0O.oO0OOO0.C7794OooOOO0;
import oOOO0O0O.oO0OOOO0.HISPj7KHQ7;
import oOOO0O0O.oO0OOo.Wja3o2vx62;

/* renamed from: oOOO0O0O.oO0Ooo0.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C7989HISPj7KHQ7 extends C7794OooOOO0 {
    private final Wja3o2vx62 both;
    public volatile boolean o0000OO0;
    private final C8004eyd3OXAZgV poolWorker;
    private final Wja3o2vx62 serial;
    private final HISPj7KHQ7 timed;

    /* JADX WARNING: type inference failed for: r3v1, types: [oOOO0O0O.oO0OOo.Wja3o2vx62, java.lang.Object, oOOO0O0O.oO0OOOO0.Wja3o2vx62] */
    /* JADX WARNING: type inference failed for: r0v0, types: [oOOO0O0O.oO0OOOO0.HISPj7KHQ7, java.lang.Object, oOOO0O0O.oO0OOOO0.Wja3o2vx62] */
    /* JADX WARNING: type inference failed for: r1v0, types: [oOOO0O0O.oO0OOo.Wja3o2vx62, java.lang.Object] */
    public C7989HISPj7KHQ7(C8004eyd3OXAZgV eyd3oxazgv) {
        this.poolWorker = eyd3oxazgv;
        ? obj = new Object();
        this.serial = obj;
        ? obj2 = new Object();
        this.timed = obj2;
        ? obj3 = new Object();
        this.both = obj3;
        obj3.Wja3o2vx62(obj);
        obj3.Wja3o2vx62(obj2);
    }

    public final oOOO0O0O.oO0OOOO0.Wja3o2vx62 HISPj7KHQ7(Runnable runnable) {
        if (this.o0000OO0) {
            return EmptyDisposable.INSTANCE;
        }
        return this.poolWorker.eyd3OXAZgV(runnable, 0, TimeUnit.MILLISECONDS, this.serial);
    }

    public final oOOO0O0O.oO0OOOO0.Wja3o2vx62 Wja3o2vx62(Runnable runnable, long j, TimeUnit timeUnit) {
        if (this.o0000OO0) {
            return EmptyDisposable.INSTANCE;
        }
        return this.poolWorker.eyd3OXAZgV(runnable, j, timeUnit, this.timed);
    }

    public final void dispose() {
        if (!this.o0000OO0) {
            this.o0000OO0 = true;
            this.both.dispose();
        }
    }

    public final boolean isDisposed() {
        return this.o0000OO0;
    }
}
