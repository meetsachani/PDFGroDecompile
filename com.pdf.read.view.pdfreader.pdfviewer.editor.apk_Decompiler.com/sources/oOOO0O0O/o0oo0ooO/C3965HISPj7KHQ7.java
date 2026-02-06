package oOOO0O0O.o0OO0Ooo;

import com.five_corp.ad.AdLoader$CollectSignalCallback;
import com.google.ads.mediation.line.LineMediationAdapter$collectSignals$1;
import oOOO0O0O.o0OO0o00.cWbN6pumKk;
import oOOO0O0O.o0OOOOOo.C4023Wja3o2vx62;

/* renamed from: oOOO0O0O.o0OO0Ooo.HISPj7KHQ7  reason: case insensitive filesystem */
public final /* synthetic */ class C3965HISPj7KHQ7 implements Runnable {
    public final /* synthetic */ AdLoader$CollectSignalCallback o0000OO;
    public final /* synthetic */ int o0000OO0;
    public final /* synthetic */ C4023Wja3o2vx62 o0000OOO;

    public /* synthetic */ C3965HISPj7KHQ7(LineMediationAdapter$collectSignals$1 lineMediationAdapter$collectSignals$1, C4023Wja3o2vx62 wja3o2vx62, int i) {
        this.o0000OO0 = i;
        this.o0000OO = lineMediationAdapter$collectSignals$1;
        this.o0000OOO = wja3o2vx62;
    }

    public final void run() {
        switch (this.o0000OO0) {
            case 0:
                this.o0000OO.onError(((cWbN6pumKk) this.o0000OOO.o0000OO).HISPj7KHQ7.f4090b);
                return;
            default:
                this.o0000OO.onCollect((String) this.o0000OOO.o0000OOO);
                return;
        }
    }
}
