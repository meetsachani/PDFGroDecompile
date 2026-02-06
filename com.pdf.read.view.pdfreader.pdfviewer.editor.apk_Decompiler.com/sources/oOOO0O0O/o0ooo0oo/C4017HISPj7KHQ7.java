package oOOO0O0O.o0OOO0Oo;

import android.content.Intent;
import android.net.Uri;
import com.five_corp.ad.FiveAdErrorCode;
import com.five_corp.ad.FiveAdLoadListener;
import com.five_corp.ad.HISPj7KHQ7;
import com.five_corp.ad.internal.context.g;
import com.five_corp.ad.internal.hub.ad_instance.f;
import com.five_corp.ad.internal.hub.ad_instance.i;
import java.util.Collections;
import java.util.Iterator;
import oOOO0O0O.o0OO0o00.C3981OooO0Oo;
import oOOO0O0O.o0OO0o00.C3982OooO0o0;
import oOOO0O0O.o0OO0o00.OooO0O0;
import oOOO0O0O.o0OO0o0O.C3986HISPj7KHQ7;
import oOOO0O0O.o0OOOOOo.C4022HISPj7KHQ7;

/* renamed from: oOOO0O0O.o0OOO0Oo.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C4017HISPj7KHQ7 {
    public final C4022HISPj7KHQ7 BsUTWEAMAI = new C4022HISPj7KHQ7(0);
    public final C4022HISPj7KHQ7 DxDJysLV5r = new C4022HISPj7KHQ7(0);
    public final C4022HISPj7KHQ7 HISPj7KHQ7 = new C4022HISPj7KHQ7(0);
    public final C4022HISPj7KHQ7 OooO00o = new C4022HISPj7KHQ7(0);
    public final C4022HISPj7KHQ7 OooO0O0 = new C4022HISPj7KHQ7(0);
    public final C4022HISPj7KHQ7 OooO0OO = new C4022HISPj7KHQ7(0);
    public final C4022HISPj7KHQ7 OyIbF7L6XB = new C4022HISPj7KHQ7(0);
    public final C4022HISPj7KHQ7 R7N8DF4OVS = new C4022HISPj7KHQ7(0);
    public final C4022HISPj7KHQ7 SJowARcXwM = new C4022HISPj7KHQ7(0);
    public final C4022HISPj7KHQ7 Wja3o2vx62 = new C4022HISPj7KHQ7(0);
    public final C4022HISPj7KHQ7 cWbN6pumKk = new C4022HISPj7KHQ7(0);
    public final C4022HISPj7KHQ7 eyd3OXAZgV = new C4022HISPj7KHQ7(0);

    public final void HISPj7KHQ7() {
        Iterator it2 = this.Wja3o2vx62.OooOOOo().iterator();
        while (it2.hasNext()) {
            HISPj7KHQ7 hISPj7KHQ7 = (HISPj7KHQ7) ((f) it2.next());
            g gVar = g.c;
            g gVar2 = hISPj7KHQ7.OooO0OO.BsUTWEAMAI;
            if (gVar == gVar2 || g.d == gVar2) {
                hISPj7KHQ7.DxDJysLV5r();
            } else {
                int currentPositionMs = hISPj7KHQ7.SJowARcXwM.getCurrentPositionMs();
                hISPj7KHQ7.HISPj7KHQ7(currentPositionMs);
                double d = hISPj7KHQ7.OooOO0O;
                C3981OooO0Oo oooO0Oo = hISPj7KHQ7.OooO0o;
                oooO0Oo.HISPj7KHQ7.post(new OooO0O0(oooO0Oo, (long) currentPositionMs, d, 0));
            }
        }
    }

    public final void Wja3o2vx62(FiveAdErrorCode fiveAdErrorCode) {
        Iterator it2 = this.cWbN6pumKk.OooOOOo().iterator();
        while (it2.hasNext()) {
            C3982OooO0o0 oooO0o0 = (C3982OooO0o0) it2.next();
            FiveAdLoadListener fiveAdLoadListener = (FiveAdLoadListener) oooO0o0.Wja3o2vx62.get();
            if (fiveAdLoadListener != null) {
                fiveAdLoadListener.onFiveAdLoadError(oooO0o0.HISPj7KHQ7, fiveAdErrorCode);
            }
        }
    }

    public final void eyd3OXAZgV(String str) {
        Iterator it2 = this.HISPj7KHQ7.OooOOOo().iterator();
        while (it2.hasNext()) {
            HISPj7KHQ7 hISPj7KHQ7 = (HISPj7KHQ7) ((i) it2.next());
            C3981OooO0Oo oooO0Oo = hISPj7KHQ7.OooO0o;
            double d = hISPj7KHQ7.OooOO0O;
            oooO0Oo.getClass();
            oooO0Oo.Wja3o2vx62(15, (long) hISPj7KHQ7.SJowARcXwM.getCurrentPositionMs(), d, (C3986HISPj7KHQ7) null, Collections.singletonMap("to", str));
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str));
            intent.setFlags(268435456);
            hISPj7KHQ7.HISPj7KHQ7.startActivity(intent);
        }
    }
}
