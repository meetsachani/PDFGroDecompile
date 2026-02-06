package oOOO0O0O.o00ooOo;

import android.app.Activity;
import com.applovin.impl.mediation.h;
import com.applovin.mediation.adapter.parameters.MaxAdapterResponseParameters;

/* renamed from: oOOO0O0O.o00ooOo.DxDJysLV5r  reason: case insensitive filesystem */
public final /* synthetic */ class C3413DxDJysLV5r implements Runnable {
    public final /* synthetic */ h o0000OO;
    public final /* synthetic */ int o0000OO0;
    public final /* synthetic */ MaxAdapterResponseParameters o0000OOO;
    public final /* synthetic */ Activity o0000OOo;

    public /* synthetic */ C3413DxDJysLV5r(h hVar, MaxAdapterResponseParameters maxAdapterResponseParameters, Activity activity, int i) {
        this.o0000OO0 = i;
        this.o0000OO = hVar;
        this.o0000OOO = maxAdapterResponseParameters;
        this.o0000OOo = activity;
    }

    public final void run() {
        switch (this.o0000OO0) {
            case 0:
                this.o0000OO.a(this.o0000OOO, this.o0000OOo);
                return;
            case 1:
                this.o0000OO.b(this.o0000OOO, this.o0000OOo);
                return;
            case 2:
                this.o0000OO.c(this.o0000OOO, this.o0000OOo);
                return;
            default:
                this.o0000OO.d(this.o0000OOO, this.o0000OOo);
                return;
        }
    }
}
