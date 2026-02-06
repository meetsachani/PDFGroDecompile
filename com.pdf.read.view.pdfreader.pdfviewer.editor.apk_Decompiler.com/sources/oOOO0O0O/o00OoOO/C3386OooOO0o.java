package oOOO0O0O.o00ooOO;

import android.app.Activity;
import com.applovin.impl.d;
import com.applovin.impl.d2;
import com.applovin.impl.m;
import com.applovin.impl.n;
import com.applovin.impl.o;
import com.applovin.impl.sdk.k;
import com.applovin.impl.v7;
import com.applovin.mediation.MaxDebuggerAdUnitDetailActivity;
import com.applovin.mediation.MaxDebuggerWaterfallSegmentsActivity;

/* renamed from: oOOO0O0O.o00ooOO.OooOO0o  reason: case insensitive filesystem */
public final /* synthetic */ class C3386OooOO0o implements d.b {
    public final /* synthetic */ m o0000OO;
    public final /* synthetic */ int o0000OO0;
    public final /* synthetic */ d2 o0000OOO;
    public final /* synthetic */ k o0000OOo;

    public /* synthetic */ C3386OooOO0o(m mVar, d2 d2Var, k kVar, int i) {
        this.o0000OO0 = i;
        this.o0000OO = mVar;
        this.o0000OOO = d2Var;
        this.o0000OOo = kVar;
    }

    public final void a(Activity activity) {
        switch (this.o0000OO0) {
            case 0:
                ((MaxDebuggerAdUnitDetailActivity) activity).initialize(this.o0000OO, (n) this.o0000OO.g().get(this.o0000OOO.b()), (v7) null, this.o0000OOo);
                return;
            default:
                o.a(this.o0000OO, this.o0000OOO, this.o0000OOo, (MaxDebuggerWaterfallSegmentsActivity) activity);
                return;
        }
    }
}
