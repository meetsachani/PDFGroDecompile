package oOOO0O0O.o0oo0OoO;

import android.content.Context;
import com.ironsource.ib;
import com.ironsource.ns;
import com.ironsource.wm;
import com.unity3d.mediation.LevelPlayInitListener;
import com.unity3d.mediation.LevelPlayInitRequest;

/* renamed from: oOOO0O0O.o0oo0OoO.OooOo0o  reason: case insensitive filesystem */
public final /* synthetic */ class C6602OooOo0o implements Runnable {
    public final /* synthetic */ LevelPlayInitRequest o0000OO;
    public final /* synthetic */ int o0000OO0;
    public final /* synthetic */ ns o0000OOO;
    public final /* synthetic */ Context o0000OOo;
    public final /* synthetic */ LevelPlayInitListener o0000Oo;
    public final /* synthetic */ ib o0000Oo0;

    public /* synthetic */ C6602OooOo0o(LevelPlayInitRequest levelPlayInitRequest, ns nsVar, Context context, ib ibVar, LevelPlayInitListener levelPlayInitListener, int i) {
        this.o0000OO0 = i;
        this.o0000OO = levelPlayInitRequest;
        this.o0000OOO = nsVar;
        this.o0000OOo = context;
        this.o0000Oo0 = ibVar;
        this.o0000Oo = levelPlayInitListener;
    }

    public final void run() {
        switch (this.o0000OO0) {
            case 0:
                wm.a.a(this.o0000OO, this.o0000OOO, this.o0000OOo, this.o0000Oo0, this.o0000Oo);
                return;
            default:
                wm.b.a(this.o0000OO, this.o0000OOO, this.o0000OOo, this.o0000Oo0, this.o0000Oo);
                return;
        }
    }
}
