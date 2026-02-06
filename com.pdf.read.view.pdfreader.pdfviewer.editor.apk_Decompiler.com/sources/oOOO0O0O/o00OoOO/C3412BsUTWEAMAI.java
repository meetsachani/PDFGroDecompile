package oOOO0O0O.o00ooOo;

import android.app.Activity;
import com.applovin.impl.mediation.h;

/* renamed from: oOOO0O0O.o00ooOo.BsUTWEAMAI  reason: case insensitive filesystem */
public final /* synthetic */ class C3412BsUTWEAMAI implements Runnable {
    public final /* synthetic */ h o0000OO;
    public final /* synthetic */ int o0000OO0;
    public final /* synthetic */ Activity o0000OOO;

    public /* synthetic */ C3412BsUTWEAMAI(h hVar, Activity activity, int i) {
        this.o0000OO0 = i;
        this.o0000OO = hVar;
        this.o0000OOO = activity;
    }

    public final void run() {
        switch (this.o0000OO0) {
            case 0:
                this.o0000OO.a(this.o0000OOO);
                return;
            case 1:
                this.o0000OO.b(this.o0000OOO);
                return;
            default:
                this.o0000OO.c(this.o0000OOO);
                return;
        }
    }
}
