package oOOO0O0O.oO0OOO0;

import io.reactivex.internal.schedulers.HISPj7KHQ7;
import oOOO0O0O.oO0OOOO0.Wja3o2vx62;

/* renamed from: oOOO0O0O.oO0OOO0.OooOO0  reason: case insensitive filesystem */
public final class C7790OooOO0 implements Wja3o2vx62, Runnable {
    public final C7794OooOOO0 o0000OO;
    public final Runnable o0000OO0;
    public Thread o0000OOO;

    public C7790OooOO0(Runnable runnable, C7794OooOOO0 oooOOO0) {
        this.o0000OO0 = runnable;
        this.o0000OO = oooOOO0;
    }

    public final void dispose() {
        Thread thread = this.o0000OOO;
        Thread currentThread = Thread.currentThread();
        C7794OooOOO0 oooOOO0 = this.o0000OO;
        if (thread != currentThread || !(oooOOO0 instanceof HISPj7KHQ7)) {
            oooOOO0.dispose();
        } else {
            ((HISPj7KHQ7) oooOOO0).R7N8DF4OVS();
        }
    }

    public final boolean isDisposed() {
        return this.o0000OO.isDisposed();
    }

    public final void run() {
        this.o0000OOO = Thread.currentThread();
        try {
            this.o0000OO0.run();
        } finally {
            dispose();
            this.o0000OOO = null;
        }
    }
}
