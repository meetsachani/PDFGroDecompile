package oOOO0O0O.oO0OOO0;

import io.reactivex.internal.util.HISPj7KHQ7;
import oOOO0O0O.o0000O0.DxDJysLV5r;
import oOOO0O0O.oO0OOOO0.Wja3o2vx62;

/* renamed from: oOOO0O0O.oO0OOO0.OooOO0O  reason: case insensitive filesystem */
public final class C7791OooOO0O implements Wja3o2vx62, Runnable {
    public final C7794OooOOO0 o0000OO;
    public final Runnable o0000OO0;
    public volatile boolean o0000OOO;

    public C7791OooOO0O(Runnable runnable, C7794OooOOO0 oooOOO0) {
        this.o0000OO0 = runnable;
        this.o0000OO = oooOOO0;
    }

    public final void dispose() {
        this.o0000OOO = true;
        this.o0000OO.dispose();
    }

    public final boolean isDisposed() {
        return this.o0000OOO;
    }

    public final void run() {
        if (!this.o0000OOO) {
            try {
                this.o0000OO0.run();
            } catch (Throwable th) {
                DxDJysLV5r.OooOoo0(th);
                this.o0000OO.dispose();
                throw HISPj7KHQ7.DxDJysLV5r(th);
            }
        }
    }
}
