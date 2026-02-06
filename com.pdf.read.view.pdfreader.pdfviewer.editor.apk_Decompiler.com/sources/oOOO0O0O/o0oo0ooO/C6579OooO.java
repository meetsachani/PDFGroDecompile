package oOOO0O0O.o0oo0OoO;

import com.ironsource.ml;
import com.unity3d.mediation.LevelPlayAdInfo;

/* renamed from: oOOO0O0O.o0oo0OoO.OooO  reason: case insensitive filesystem */
public final /* synthetic */ class C6579OooO implements Runnable {
    public final /* synthetic */ LevelPlayAdInfo o0000OO;
    public final /* synthetic */ int o0000OO0;
    public final /* synthetic */ ml o0000OOO;

    public /* synthetic */ C6579OooO(LevelPlayAdInfo levelPlayAdInfo, ml mlVar, int i) {
        this.o0000OO0 = i;
        this.o0000OO = levelPlayAdInfo;
        this.o0000OOO = mlVar;
    }

    public final void run() {
        switch (this.o0000OO0) {
            case 0:
                ml.e(this.o0000OO, this.o0000OOO);
                return;
            case 1:
                ml.d(this.o0000OO, this.o0000OOO);
                return;
            case 2:
                ml.b(this.o0000OO, this.o0000OOO);
                return;
            case 3:
                ml.c(this.o0000OO, this.o0000OOO);
                return;
            default:
                ml.a(this.o0000OO, this.o0000OOO);
                return;
        }
    }
}
