package oOOO0O0O.o0OO;

import com.five_corp.ad.internal.context.q;
import com.five_corp.ad.internal.context.r;
import com.five_corp.ad.internal.n;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.dec.Wja3o2vx62;
import java.util.Iterator;
import oOOO0O0O.o00OoOO0.C2483OooOoo0;
import oOOO0O0O.o00ooOO.C3381OooO0Oo;
import oOOO0O0O.o0OO0o00.cWbN6pumKk;
import oOOO0O0O.o0OOOOOO.HISPj7KHQ7;
import oOOO0O0O.o0OOOOoO.C4038Wja3o2vx62;

public final /* synthetic */ class OooO00o implements Runnable {
    public final /* synthetic */ r o0000OO;
    public final /* synthetic */ OooO0O0 o0000OO0;
    public final /* synthetic */ eyd3OXAZgV o0000OOO;
    public final /* synthetic */ q o0000OOo;
    public final /* synthetic */ long o0000Oo;
    public final /* synthetic */ long o0000Oo0;

    public /* synthetic */ OooO00o(OooO0O0 oooO0O0, r rVar, eyd3OXAZgV eyd3oxazgv, q qVar, long j, long j2) {
        this.o0000OO0 = oooO0O0;
        this.o0000OO = rVar;
        this.o0000OOO = eyd3oxazgv;
        this.o0000OOo = qVar;
        this.o0000Oo0 = j;
        this.o0000Oo = j2;
    }

    public final void run() {
        eyd3OXAZgV eyd3oxazgv;
        OooO0OO oooO0OO;
        OooO0O0 oooO0O0 = this.o0000OO0;
        HISPj7KHQ7 hISPj7KHQ7 = oooO0O0.OyIbF7L6XB;
        r rVar = this.o0000OO;
        if (hISPj7KHQ7 == null || !hISPj7KHQ7.HISPj7KHQ7()) {
            C2483OooOoo0 eyd3OXAZgV = oooO0O0.Wja3o2vx62.eyd3OXAZgV();
            Iterator it2 = oooO0O0.SJowARcXwM.HISPj7KHQ7.iterator();
            while (true) {
                boolean hasNext = it2.hasNext();
                eyd3oxazgv = this.o0000OOO;
                if (!hasNext) {
                    oooO0OO = null;
                    break;
                }
                C4038Wja3o2vx62 wja3o2vx62 = (C4038Wja3o2vx62) it2.next();
                if (wja3o2vx62.HISPj7KHQ7.equals(eyd3oxazgv.Wja3o2vx62)) {
                    oooO0OO = new OooO0OO(eyd3oxazgv, oooO0O0.SJowARcXwM, wja3o2vx62, eyd3OXAZgV);
                    break;
                }
            }
            q qVar = this.o0000OOo;
            long j = this.o0000Oo0;
            Wja3o2vx62 wja3o2vx622 = oooO0O0.eyd3OXAZgV;
            if (oooO0OO != null) {
                if (!oooO0OO.eyd3OXAZgV.Wja3o2vx62) {
                    rVar.a(new cWbN6pumKk(n.LOAD_AD_ERROR_SIGNAL_COLLECT_NOT_DELIVERABLE_SLOT, (String) null, (Throwable) null));
                } else {
                    qVar.a(oooO0OO);
                }
                if (j - oooO0O0.cWbN6pumKk > oooO0O0.SJowARcXwM.eyd3OXAZgV) {
                    wja3o2vx622.Wja3o2vx62(3);
                    return;
                }
                return;
            }
            wja3o2vx622.Wja3o2vx62(oooO0O0.cWbN6pumKk == 0 ? 4 : 5);
            if (oooO0O0.R7N8DF4OVS.isEmpty()) {
                oooO0O0.BsUTWEAMAI.postDelayed(new C3381OooO0Oo(oooO0O0, 23), oooO0O0.DxDJysLV5r);
            }
            oooO0O0.R7N8DF4OVS.add(new OyIbF7L6XB(eyd3oxazgv, j + this.o0000Oo, qVar, rVar));
            return;
        }
        rVar.a(new cWbN6pumKk(n.LOAD_AD_ERROR_SIGNAL_COLLECT_GDPR_USER, (String) null, (Throwable) null));
    }
}
