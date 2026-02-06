package oOOO0O0O.o000O00O;

import oOOO0O0O.o0Ooooo0.C5537OooOoOO;

public final class BsUTWEAMAI implements Runnable {
    public final C5537OooOoOO o0000OO;
    public final SJowARcXwM o0000OO0;

    public BsUTWEAMAI(SJowARcXwM sJowARcXwM, C5537OooOoOO oooOoOO) {
        this.o0000OO0 = sJowARcXwM;
        this.o0000OO = oooOoOO;
    }

    public final void run() {
        if (this.o0000OO0.value == this) {
            if (SJowARcXwM.ATOMIC_HELPER.Wja3o2vx62(this.o0000OO0, this, SJowARcXwM.getFutureValue(this.o0000OO))) {
                SJowARcXwM.complete(this.o0000OO0);
            }
        }
    }
}
