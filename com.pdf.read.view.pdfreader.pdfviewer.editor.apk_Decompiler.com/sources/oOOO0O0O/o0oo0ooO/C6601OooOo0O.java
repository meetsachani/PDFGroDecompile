package oOOO0O0O.o0oo0OoO;

import com.ironsource.ib;
import com.ironsource.ps;
import com.ironsource.wm;
import com.unity3d.mediation.LevelPlayInitListener;

/* renamed from: oOOO0O0O.o0oo0OoO.OooOo0O  reason: case insensitive filesystem */
public final /* synthetic */ class C6601OooOo0O implements Runnable {
    public final /* synthetic */ LevelPlayInitListener o0000OO;
    public final /* synthetic */ int o0000OO0;
    public final /* synthetic */ ib o0000OOO;
    public final /* synthetic */ ps o0000OOo;

    public /* synthetic */ C6601OooOo0O(LevelPlayInitListener levelPlayInitListener, ib ibVar, ps psVar, int i) {
        this.o0000OO0 = i;
        this.o0000OO = levelPlayInitListener;
        this.o0000OOO = ibVar;
        this.o0000OOo = psVar;
    }

    public final void run() {
        switch (this.o0000OO0) {
            case 0:
                wm.a.a(this.o0000OO, this.o0000OOO, this.o0000OOo);
                return;
            default:
                wm.b.a(this.o0000OO, this.o0000OOO, this.o0000OOo);
                return;
        }
    }
}
