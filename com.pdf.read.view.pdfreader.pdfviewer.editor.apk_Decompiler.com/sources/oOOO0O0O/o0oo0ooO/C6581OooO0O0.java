package oOOO0O0O.o0oo0OoO;

import com.ironsource.hm;
import com.unity3d.mediation.LevelPlayAdInfo;

/* renamed from: oOOO0O0O.o0oo0OoO.OooO0O0  reason: case insensitive filesystem */
public final /* synthetic */ class C6581OooO0O0 implements Runnable {
    public final /* synthetic */ hm o0000OO;
    public final /* synthetic */ int o0000OO0;
    public final /* synthetic */ LevelPlayAdInfo o0000OOO;

    public /* synthetic */ C6581OooO0O0(hm hmVar, LevelPlayAdInfo levelPlayAdInfo, int i) {
        this.o0000OO0 = i;
        this.o0000OO = hmVar;
        this.o0000OOO = levelPlayAdInfo;
    }

    public final void run() {
        switch (this.o0000OO0) {
            case 0:
                hm.b(this.o0000OO, this.o0000OOO);
                return;
            case 1:
                hm.c(this.o0000OO, this.o0000OOO);
                return;
            default:
                hm.a(this.o0000OO, this.o0000OOO);
                return;
        }
    }
}
