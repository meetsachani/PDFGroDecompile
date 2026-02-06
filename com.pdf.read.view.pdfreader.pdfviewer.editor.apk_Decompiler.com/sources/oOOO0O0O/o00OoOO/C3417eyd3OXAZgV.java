package oOOO0O0O.o00ooOo;

import android.app.Activity;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import com.applovin.impl.mediation.MaxAdapterParametersImpl;
import com.applovin.impl.mediation.MediationServiceImpl;
import com.applovin.impl.mediation.ads.a;
import com.applovin.impl.mediation.h;
import com.applovin.impl.q2;
import com.applovin.impl.t2;
import com.five_corp.ad.i;
import com.five_corp.ad.internal.context.g;
import com.five_corp.ad.internal.n;
import oOOO0O0O.o0OO.OooO0OO;
import oOOO0O0O.o0OO0Ooo.BsUTWEAMAI;
import oOOO0O0O.o0OO0Ooo.C3972eyd3OXAZgV;
import oOOO0O0O.o0OO0o0.C3975HISPj7KHQ7;
import oOOO0O0O.o0OO0o00.OyIbF7L6XB;
import oOOO0O0O.o0OO0o00.cWbN6pumKk;

/* renamed from: oOOO0O0O.o00ooOo.eyd3OXAZgV  reason: case insensitive filesystem */
public final /* synthetic */ class C3417eyd3OXAZgV implements Runnable {
    public final /* synthetic */ Object o0000OO;
    public final /* synthetic */ int o0000OO0 = 0;
    public final /* synthetic */ Object o0000OOO;
    public final /* synthetic */ Object o0000OOo;
    public final /* synthetic */ Object o0000Oo;
    public final /* synthetic */ Object o0000Oo0;
    public final /* synthetic */ Object o0000OoO;
    public final /* synthetic */ Object o0000o0;

    public /* synthetic */ C3417eyd3OXAZgV(MediationServiceImpl mediationServiceImpl, h hVar, String str, MaxAdapterParametersImpl maxAdapterParametersImpl, q2 q2Var, Activity activity, a.C0012a aVar) {
        this.o0000OO = mediationServiceImpl;
        this.o0000OOO = hVar;
        this.o0000Oo = str;
        this.o0000OoO = maxAdapterParametersImpl;
        this.o0000o0 = q2Var;
        this.o0000OOo = activity;
        this.o0000Oo0 = aVar;
    }

    public final void run() {
        switch (this.o0000OO0) {
            case 0:
                ((MediationServiceImpl) this.o0000OO).a((h) this.o0000OOO, (String) this.o0000Oo, (MaxAdapterParametersImpl) this.o0000OoO, (q2) this.o0000o0, (Activity) this.o0000OOo, (a.C0012a) this.o0000Oo0);
                return;
            case 1:
                ((MediationServiceImpl) this.o0000OO).a((t2) this.o0000Oo, (h) this.o0000OOO, (ViewGroup) this.o0000OoO, (Lifecycle) this.o0000o0, (Activity) this.o0000OOo, (a.C0012a) this.o0000Oo0);
                return;
            default:
                BsUTWEAMAI bsUTWEAMAI = (BsUTWEAMAI) this.o0000OO;
                bsUTWEAMAI.getClass();
                OooO0OO oooO0OO = (OooO0OO) this.o0000OoO;
                String str = oooO0OO.HISPj7KHQ7.Wja3o2vx62;
                C3975HISPj7KHQ7 hISPj7KHQ7 = (C3975HISPj7KHQ7) this.o0000OOO;
                g gVar = (g) this.o0000o0;
                boolean HISPj7KHQ7 = OyIbF7L6XB.HISPj7KHQ7(hISPj7KHQ7, str, gVar);
                i iVar = (i) this.o0000OOo;
                if (!HISPj7KHQ7) {
                    bsUTWEAMAI.SJowARcXwM.post(new C3416Wja3o2vx62(bsUTWEAMAI, iVar, new cWbN6pumKk(n.LOAD_AD_ERROR_LOAD_ERROR_BID_RESPONSE_AD_UNLOADABLE, (String) null, (Throwable) null), hISPj7KHQ7, oooO0OO.HISPj7KHQ7, gVar, 4));
                    return;
                }
                C3975HISPj7KHQ7 hISPj7KHQ72 = hISPj7KHQ7;
                bsUTWEAMAI.BsUTWEAMAI.eyd3OXAZgV(hISPj7KHQ72, (String) this.o0000Oo, oooO0OO, gVar, new com.facebook.login.BsUTWEAMAI(15, bsUTWEAMAI, (com.five_corp.ad.h) this.o0000Oo0), new C3972eyd3OXAZgV(bsUTWEAMAI, hISPj7KHQ72, oooO0OO, gVar, iVar, 1));
                return;
        }
    }

    public /* synthetic */ C3417eyd3OXAZgV(MediationServiceImpl mediationServiceImpl, t2 t2Var, h hVar, ViewGroup viewGroup, Lifecycle lifecycle, Activity activity, a.C0012a aVar) {
        this.o0000OO = mediationServiceImpl;
        this.o0000Oo = t2Var;
        this.o0000OOO = hVar;
        this.o0000OoO = viewGroup;
        this.o0000o0 = lifecycle;
        this.o0000OOo = activity;
        this.o0000Oo0 = aVar;
    }

    public /* synthetic */ C3417eyd3OXAZgV(BsUTWEAMAI bsUTWEAMAI, C3975HISPj7KHQ7 hISPj7KHQ7, OooO0OO oooO0OO, g gVar, i iVar, String str, com.five_corp.ad.h hVar) {
        this.o0000OO = bsUTWEAMAI;
        this.o0000OOO = hISPj7KHQ7;
        this.o0000OoO = oooO0OO;
        this.o0000o0 = gVar;
        this.o0000OOo = iVar;
        this.o0000Oo = str;
        this.o0000Oo0 = hVar;
    }
}
