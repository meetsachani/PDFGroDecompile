package oOOO0O0O.o00o0oOO;

import oOOO0O0O.o00o0Oo0.C2830OooO0oo;
import oOOO0O0O.o00o0Ooo.C2860cWbN6pumKk;
import oOOO0O0O.o00o0oO.C2904OyIbF7L6XB;

/* renamed from: oOOO0O0O.o00o0oOO.OooOOOo  reason: case insensitive filesystem */
public final class C2933OooOOOo implements Runnable {
    private final C2904OyIbF7L6XB mWorkGenerationalId;
    private final C2934OooOOo0 mWorkTimer;

    public C2933OooOOOo(C2934OooOOo0 oooOOo0, C2904OyIbF7L6XB oyIbF7L6XB) {
        this.mWorkTimer = oooOOo0;
        this.mWorkGenerationalId = oyIbF7L6XB;
    }

    public final void run() {
        synchronized (this.mWorkTimer.DxDJysLV5r) {
            try {
                if (((C2933OooOOOo) this.mWorkTimer.Wja3o2vx62.remove(this.mWorkGenerationalId)) != null) {
                    C2932OooOOOO oooOOOO = (C2932OooOOOO) this.mWorkTimer.eyd3OXAZgV.remove(this.mWorkGenerationalId);
                    if (oooOOOO != null) {
                        ((C2860cWbN6pumKk) oooOOOO).SJowARcXwM(this.mWorkGenerationalId);
                    }
                } else {
                    C2830OooO0oo BsUTWEAMAI = C2830OooO0oo.BsUTWEAMAI();
                    C2904OyIbF7L6XB oyIbF7L6XB = this.mWorkGenerationalId;
                    BsUTWEAMAI.HISPj7KHQ7("WrkTimerRunnable", "Timer with " + oyIbF7L6XB + " is already marked as complete.");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
