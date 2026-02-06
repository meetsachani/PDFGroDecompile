package oOOO0O0O.o00ooOO;

import android.content.Context;
import com.applovin.impl.w4;
import com.facebook.appevents.internal.ActivityLifecycleTracker;
import com.five_corp.ad.FiveAdErrorCode;
import com.five_corp.ad.FiveAdViewEventListener;
import com.five_corp.ad.internal.ad.beacon.e;
import com.five_corp.ad.internal.context.g;
import com.five_corp.ad.internal.f;
import com.five_corp.ad.internal.hub.global.c;
import com.inmobi.media.C5810f5;
import com.inmobi.media.r;
import com.ironsource.hm;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.dec.Wja3o2vx62;
import com.unity3d.mediation.LevelPlayAdError;
import java.util.Iterator;
import oOOO0O0O.o0OO.DxDJysLV5r;
import oOOO0O0O.o0OO.eyd3OXAZgV;
import oOOO0O0O.o0OO0o0.C3975HISPj7KHQ7;
import oOOO0O0O.o0OO0o00.C3981OooO0Oo;
import oOOO0O0O.o0OO0o00.C3982OooO0o0;
import oOOO0O0O.o0OO0o00.C3983OooO0oO;
import oOOO0O0O.o0OO0o00.cWbN6pumKk;
import oOOO0O0O.o0OO0oo0.C4000eyd3OXAZgV;
import oOOO0O0O.o0OO0ooO.C4006eyd3OXAZgV;
import oOOO0O0O.o0OOOO0o.HISPj7KHQ7;
import oOOO0O0O.o0OOOOOo.C4022HISPj7KHQ7;
import oOOO0O0O.o0Oo0OoO.C4696OooOOO0;
import oOOO0O0O.oo0oOO0.C3542OooOOoo;

/* renamed from: oOOO0O0O.o00ooOO.OooOooo  reason: case insensitive filesystem */
public final /* synthetic */ class C3400OooOooo implements Runnable {
    public final /* synthetic */ long o0000OO;
    public final /* synthetic */ int o0000OO0;
    public final /* synthetic */ Object o0000OOO;
    public final /* synthetic */ Object o0000OOo;

    public /* synthetic */ C3400OooOooo(Context context, String str, long j) {
        this.o0000OO0 = 1;
        this.o0000OO = j;
        this.o0000OOO = str;
        this.o0000OOo = context;
    }

    public final void run() {
        long j;
        switch (this.o0000OO0) {
            case 0:
                long j2 = this.o0000OO;
                ((w4) this.o0000OOO).a((Thread) this.o0000OOo, j2);
                return;
            case 1:
                ActivityLifecycleTracker.Wja3o2vx62((Context) this.o0000OOo, (String) this.o0000OOO, this.o0000OO);
                return;
            case 2:
                C3981OooO0Oo oooO0Oo = (C3981OooO0Oo) this.o0000OOO;
                cWbN6pumKk cwbn6pumkk = (cWbN6pumKk) this.o0000OOo;
                long j3 = this.o0000OO;
                Wja3o2vx62 wja3o2vx62 = oooO0Oo.SJowARcXwM;
                DxDJysLV5r dxDJysLV5r = oooO0Oo.R7N8DF4OVS;
                C3975HISPj7KHQ7 hISPj7KHQ7 = dxDJysLV5r.HISPj7KHQ7;
                eyd3OXAZgV eyd3oxazgv = dxDJysLV5r.eyd3OXAZgV.HISPj7KHQ7;
                g gVar = dxDJysLV5r.BsUTWEAMAI;
                HISPj7KHQ7 DxDJysLV5r = oooO0Oo.DxDJysLV5r.DxDJysLV5r();
                DxDJysLV5r dxDJysLV5r2 = oooO0Oo.R7N8DF4OVS;
                synchronized (dxDJysLV5r2) {
                    j = dxDJysLV5r2.OyIbF7L6XB;
                }
                C4000eyd3OXAZgV eyd3oxazgv2 = new C4000eyd3OXAZgV(hISPj7KHQ7, eyd3oxazgv, gVar, cwbn6pumkk, DxDJysLV5r, j3, Long.valueOf(j), oooO0Oo.R7N8DF4OVS.SJowARcXwM);
                Iterator it2 = ((C4022HISPj7KHQ7) wja3o2vx62.DxDJysLV5r).OooOOOo().iterator();
                while (it2.hasNext()) {
                    C3983OooO0oO oooO0oO = (C3983OooO0oO) ((c) it2.next());
                    synchronized (oooO0oO.R7N8DF4OVS) {
                        try {
                            oOOO0O0O.o0OOOOOO.HISPj7KHQ7 hISPj7KHQ72 = oooO0oO.SJowARcXwM;
                            if (hISPj7KHQ72 == null || !hISPj7KHQ72.HISPj7KHQ7()) {
                                if (!oooO0oO.cWbN6pumKk.contains(Integer.valueOf(eyd3oxazgv2.DxDJysLV5r.HISPj7KHQ7.a))) {
                                    oooO0oO.eyd3OXAZgV.OooO0o0(new C4006eyd3OXAZgV(eyd3oxazgv2, oooO0oO.HISPj7KHQ7, oooO0oO.Wja3o2vx62));
                                }
                            }
                        } finally {
                            while (true) {
                                break;
                            }
                        }
                    }
                }
                oooO0Oo.eyd3OXAZgV(e.ERROR);
                if (!oooO0Oo.OooO0Oo) {
                    C3982OooO0o0 oooO0o0 = oooO0Oo.Wja3o2vx62;
                    FiveAdErrorCode fiveAdErrorCode = cwbn6pumkk.HISPj7KHQ7.f4090b;
                    FiveAdViewEventListener fiveAdViewEventListener = (FiveAdViewEventListener) oooO0o0.eyd3OXAZgV.get();
                    if (fiveAdViewEventListener != null) {
                        fiveAdViewEventListener.onFiveAdViewError(oooO0o0.HISPj7KHQ7, fiveAdErrorCode);
                    }
                    f fVar = (f) oooO0o0.DxDJysLV5r.get();
                    if (fVar != null) {
                        fVar.a(fiveAdErrorCode);
                    }
                    oooO0Oo.OooO0Oo = true;
                    return;
                }
                return;
            case 3:
                C4696OooOOO0.DxDJysLV5r((C4696OooOOO0) this.o0000OOO, this.o0000OOo, this.o0000OO);
                return;
            case 4:
                long j4 = this.o0000OO;
                r.a((C5810f5) this.o0000OOO, (Context) this.o0000OOo, j4);
                return;
            case 5:
                hm.a((hm) this.o0000OOO, this.o0000OO, (LevelPlayAdError) this.o0000OOo);
                return;
            default:
                C3542OooOOoo.OooO00o((C3542OooOOoo) this.o0000OOO, this.o0000OOo, this.o0000OO);
                return;
        }
    }

    public /* synthetic */ C3400OooOooo(hm hmVar, long j, LevelPlayAdError levelPlayAdError) {
        this.o0000OO0 = 5;
        this.o0000OOO = hmVar;
        this.o0000OO = j;
        this.o0000OOo = levelPlayAdError;
    }

    public /* synthetic */ C3400OooOooo(Object obj, Object obj2, long j, int i) {
        this.o0000OO0 = i;
        this.o0000OOO = obj;
        this.o0000OOo = obj2;
        this.o0000OO = j;
    }
}
