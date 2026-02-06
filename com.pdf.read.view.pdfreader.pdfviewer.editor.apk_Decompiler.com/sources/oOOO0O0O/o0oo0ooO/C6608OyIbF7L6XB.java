package oOOO0O0O.o0oo0OoO;

import com.ironsource.hm;
import com.unity3d.mediation.LevelPlayAdError;

/* renamed from: oOOO0O0O.o0oo0OoO.OyIbF7L6XB  reason: case insensitive filesystem */
public final /* synthetic */ class C6608OyIbF7L6XB implements Runnable {
    public final /* synthetic */ LevelPlayAdError o0000OO;
    public final /* synthetic */ int o0000OO0;
    public final /* synthetic */ hm o0000OOO;

    public /* synthetic */ C6608OyIbF7L6XB(hm hmVar, LevelPlayAdError levelPlayAdError) {
        this.o0000OO0 = 1;
        this.o0000OO = levelPlayAdError;
        this.o0000OOO = hmVar;
    }

    public final void run() {
        switch (this.o0000OO0) {
            case 0:
                hm.a(this.o0000OOO, this.o0000OO);
                return;
            case 1:
                hm.a(this.o0000OO, this.o0000OOO);
                return;
            case 2:
                hm.b(this.o0000OOO, this.o0000OO);
                return;
            default:
                hm.c(this.o0000OOO, this.o0000OO);
                return;
        }
    }

    public /* synthetic */ C6608OyIbF7L6XB(hm hmVar, LevelPlayAdError levelPlayAdError, int i) {
        this.o0000OO0 = i;
        this.o0000OOO = hmVar;
        this.o0000OO = levelPlayAdError;
    }
}
