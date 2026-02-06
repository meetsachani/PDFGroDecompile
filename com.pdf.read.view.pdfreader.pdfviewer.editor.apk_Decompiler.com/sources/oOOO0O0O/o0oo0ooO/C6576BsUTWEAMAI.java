package oOOO0O0O.o0oo0OoO;

import android.content.Context;
import com.ironsource.ct;
import com.ironsource.ts;
import com.ironsource.vs;

/* renamed from: oOOO0O0O.o0oo0OoO.BsUTWEAMAI  reason: case insensitive filesystem */
public final /* synthetic */ class C6576BsUTWEAMAI implements Runnable {
    public final /* synthetic */ Context o0000OO;
    public final /* synthetic */ int o0000OO0;
    public final /* synthetic */ vs o0000OOO;
    public final /* synthetic */ ts o0000OOo;

    public /* synthetic */ C6576BsUTWEAMAI(Context context, vs vsVar, ts tsVar, int i) {
        this.o0000OO0 = i;
        this.o0000OO = context;
        this.o0000OOO = vsVar;
        this.o0000OOo = tsVar;
    }

    public final void run() {
        switch (this.o0000OO0) {
            case 0:
                ct.d(this.o0000OO, this.o0000OOO, this.o0000OOo);
                return;
            default:
                ct.b(this.o0000OO, this.o0000OOO, this.o0000OOo);
                return;
        }
    }
}
