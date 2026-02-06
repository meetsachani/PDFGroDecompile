package oOOO0O0O.o000oOoO;

import android.os.Bundle;

/* renamed from: oOOO0O0O.o000oOoO.BsUTWEAMAI  reason: case insensitive filesystem */
public final class C1648BsUTWEAMAI implements Runnable {
    public final /* synthetic */ Bundle o0000OO;
    public final /* synthetic */ int o0000OO0;
    public final /* synthetic */ C1652OooO00o o0000OOO;

    public /* synthetic */ C1648BsUTWEAMAI(C1652OooO00o oooO00o, Bundle bundle, int i) {
        this.o0000OO0 = i;
        this.o0000OOO = oooO00o;
        this.o0000OO = bundle;
    }

    public final void run() {
        switch (this.o0000OO0) {
            case 0:
                this.o0000OOO.o0000OO0.onUnminimized(this.o0000OO);
                return;
            case 1:
                this.o0000OOO.o0000OO0.onMessageChannelReady(this.o0000OO);
                return;
            case 2:
                this.o0000OOO.o0000OO0.onWarmupCompleted(this.o0000OO);
                return;
            default:
                this.o0000OOO.o0000OO0.onMinimized(this.o0000OO);
                return;
        }
    }
}
