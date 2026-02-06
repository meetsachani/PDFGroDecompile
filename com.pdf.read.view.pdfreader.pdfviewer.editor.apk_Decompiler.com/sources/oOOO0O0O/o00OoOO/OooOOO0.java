package oOOO0O0O.o00ooOO;

import android.app.Activity;
import com.applovin.impl.d;
import com.applovin.impl.m;
import com.applovin.impl.n;
import com.applovin.impl.sdk.k;
import com.applovin.impl.v7;
import com.applovin.mediation.MaxDebuggerAdUnitDetailActivity;
import com.applovin.mediation.MaxDebuggerAdUnitWaterfallsListActivity;

public final /* synthetic */ class OooOOO0 implements d.b {
    public final /* synthetic */ m o0000OO;
    public final /* synthetic */ int o0000OO0;
    public final /* synthetic */ k o0000OOO;

    public /* synthetic */ OooOOO0(m mVar, k kVar, int i) {
        this.o0000OO0 = i;
        this.o0000OO = mVar;
        this.o0000OOO = kVar;
    }

    public final void a(Activity activity) {
        switch (this.o0000OO0) {
            case 0:
                ((MaxDebuggerAdUnitDetailActivity) activity).initialize(this.o0000OO, (n) null, (v7) null, this.o0000OOO);
                return;
            default:
                ((MaxDebuggerAdUnitWaterfallsListActivity) activity).initialize(this.o0000OO, this.o0000OOO);
                return;
        }
    }
}
