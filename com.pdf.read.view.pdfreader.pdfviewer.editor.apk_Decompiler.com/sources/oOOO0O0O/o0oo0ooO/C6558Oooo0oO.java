package oOOO0O0O.o0oo0OOO;

import android.app.Activity;
import android.view.KeyEvent;
import android.view.View;
import com.inmobi.media.C5925n0;
import com.inmobi.media.La;

/* renamed from: oOOO0O0O.o0oo0OOO.Oooo0oO  reason: case insensitive filesystem */
public final /* synthetic */ class C6558Oooo0oO implements Runnable {
    public final /* synthetic */ C5925n0 o0000OO;
    public final /* synthetic */ int o0000OO0;
    public final /* synthetic */ long o0000OOO;
    public final /* synthetic */ boolean o0000OOo;
    public final /* synthetic */ KeyEvent.Callback o0000Oo;
    public final /* synthetic */ La o0000Oo0;

    public /* synthetic */ C6558Oooo0oO(C5925n0 n0Var, KeyEvent.Callback callback, long j, boolean z, La la, int i) {
        this.o0000OO0 = i;
        this.o0000OO = n0Var;
        this.o0000Oo = callback;
        this.o0000OOO = j;
        this.o0000OOo = z;
        this.o0000Oo0 = la;
    }

    public final void run() {
        switch (this.o0000OO0) {
            case 0:
                C5925n0.a(this.o0000OO, (Activity) this.o0000Oo, this.o0000OOO, this.o0000OOo, this.o0000Oo0);
                return;
            default:
                C5925n0.a(this.o0000OO, (View) this.o0000Oo, this.o0000OOO, this.o0000OOo, this.o0000Oo0);
                return;
        }
    }
}
