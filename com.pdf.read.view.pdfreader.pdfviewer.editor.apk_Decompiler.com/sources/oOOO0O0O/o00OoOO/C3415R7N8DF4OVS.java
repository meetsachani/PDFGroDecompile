package oOOO0O0O.o00ooOo;

import android.app.Activity;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import com.applovin.impl.mediation.h;

/* renamed from: oOOO0O0O.o00ooOo.R7N8DF4OVS  reason: case insensitive filesystem */
public final /* synthetic */ class C3415R7N8DF4OVS implements Runnable {
    public final /* synthetic */ h o0000OO;
    public final /* synthetic */ int o0000OO0;
    public final /* synthetic */ ViewGroup o0000OOO;
    public final /* synthetic */ Lifecycle o0000OOo;
    public final /* synthetic */ Activity o0000Oo0;

    public /* synthetic */ C3415R7N8DF4OVS(h hVar, ViewGroup viewGroup, Lifecycle lifecycle, Activity activity, int i) {
        this.o0000OO0 = i;
        this.o0000OO = hVar;
        this.o0000OOO = viewGroup;
        this.o0000OOo = lifecycle;
        this.o0000Oo0 = activity;
    }

    public final void run() {
        switch (this.o0000OO0) {
            case 0:
                this.o0000OO.a(this.o0000OOO, this.o0000OOo, this.o0000Oo0);
                return;
            default:
                this.o0000OO.b(this.o0000OOO, this.o0000OOo, this.o0000Oo0);
                return;
        }
    }
}
