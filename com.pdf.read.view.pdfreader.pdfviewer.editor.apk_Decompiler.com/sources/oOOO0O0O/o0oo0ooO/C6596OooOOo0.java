package oOOO0O0O.o0oo0OoO;

import com.ironsource.qm;
import com.unity3d.mediation.LevelPlayAdInfo;

/* renamed from: oOOO0O0O.o0oo0OoO.OooOOo0  reason: case insensitive filesystem */
public final /* synthetic */ class C6596OooOOo0 implements Runnable {
    public final /* synthetic */ qm o0000OO;
    public final /* synthetic */ int o0000OO0;
    public final /* synthetic */ LevelPlayAdInfo o0000OOO;

    public /* synthetic */ C6596OooOOo0(qm qmVar, LevelPlayAdInfo levelPlayAdInfo, int i) {
        this.o0000OO0 = i;
        this.o0000OO = qmVar;
        this.o0000OOO = levelPlayAdInfo;
    }

    public final void run() {
        switch (this.o0000OO0) {
            case 0:
                qm.b(this.o0000OO, this.o0000OOO);
                return;
            default:
                qm.a(this.o0000OO, this.o0000OOO);
                return;
        }
    }
}
