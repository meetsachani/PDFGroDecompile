package oOOO0O0O.o000oOoO;

import android.os.Bundle;

/* renamed from: oOOO0O0O.o000oOoO.OooOO0  reason: case insensitive filesystem */
public final /* synthetic */ class C1660OooOO0 implements Runnable {
    public final /* synthetic */ C1663OooOOO0 o0000OO;
    public final /* synthetic */ int o0000OO0;
    public final /* synthetic */ boolean o0000OOO;
    public final /* synthetic */ Bundle o0000OOo;

    public /* synthetic */ C1660OooOO0(C1663OooOOO0 oooOOO0, boolean z, Bundle bundle, int i) {
        this.o0000OO0 = i;
        this.o0000OO = oooOOO0;
        this.o0000OOO = z;
        this.o0000OOo = bundle;
    }

    public final void run() {
        switch (this.o0000OO0) {
            case 0:
                this.o0000OO.onSessionEnded(this.o0000OOO, this.o0000OOo);
                return;
            default:
                this.o0000OO.onVerticalScrollEvent(this.o0000OOO, this.o0000OOo);
                return;
        }
    }
}
