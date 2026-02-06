package oOOO0O0O.o0OO0oo0;

import com.five_corp.ad.HISPj7KHQ7;
import com.five_corp.ad.internal.ad.beacon.e;
import com.five_corp.ad.internal.beacon.d;
import com.five_corp.ad.internal.n;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import oOOO0O0O.o0OO0o0.C3975HISPj7KHQ7;
import oOOO0O0O.o0OO0o00.C3981OooO0Oo;
import oOOO0O0O.o0OO0o00.OooO0O0;
import oOOO0O0O.o0OO0o00.cWbN6pumKk;
import oOOO0O0O.o0OO0o0O.C3986HISPj7KHQ7;
import oOOO0O0O.o0OO0o0O.C3987Wja3o2vx62;
import oOOO0O0O.o0OO0o0O.C3988eyd3OXAZgV;

public final class BsUTWEAMAI implements d {
    public final /* synthetic */ int HISPj7KHQ7;
    public final /* synthetic */ HISPj7KHQ7 Wja3o2vx62;

    public /* synthetic */ BsUTWEAMAI(HISPj7KHQ7 hISPj7KHQ7, int i) {
        this.HISPj7KHQ7 = i;
        this.Wja3o2vx62 = hISPj7KHQ7;
    }

    public final void a(long j, C3986HISPj7KHQ7 hISPj7KHQ7) {
        int i;
        String str;
        C3988eyd3OXAZgV eyd3oxazgv;
        List<C3987Wja3o2vx62> list;
        switch (this.HISPj7KHQ7) {
            case 0:
                HISPj7KHQ7 hISPj7KHQ72 = this.Wja3o2vx62;
                synchronized (hISPj7KHQ72.OooO0Oo) {
                    i = hISPj7KHQ72.OooOO0o;
                }
                if (i != 1) {
                    n nVar = n.AD_CONTROLLER_UNEXPECTED_STATE_ON_IMPRESSION;
                    if (i == 1) {
                        str = "LOADED";
                    } else if (i == 2) {
                        str = "CLOSED";
                    } else if (i == 3) {
                        str = "ERROR";
                    } else {
                        throw null;
                    }
                    hISPj7KHQ72.Wja3o2vx62(0, new cWbN6pumKk(nVar, "CurrentState: ".concat(str), (Throwable) null));
                    return;
                }
                C3981OooO0Oo oooO0Oo = hISPj7KHQ72.OooO0o;
                oooO0Oo.HISPj7KHQ7.post(new OooO0O0(oooO0Oo, j, hISPj7KHQ72.OooOO0O, 10));
                return;
            case 1:
                HISPj7KHQ7 hISPj7KHQ73 = this.Wja3o2vx62;
                C3981OooO0Oo oooO0Oo2 = hISPj7KHQ73.OooO0o;
                oooO0Oo2.Wja3o2vx62(14, j, hISPj7KHQ73.OooOO0O, oooO0Oo2.R7N8DF4OVS.HISPj7KHQ7.OooOOO.Wja3o2vx62, (Map) null);
                oooO0Oo2.eyd3OXAZgV(e.VIEWABLE_IMPRESSION);
                return;
            default:
                HISPj7KHQ7 hISPj7KHQ74 = this.Wja3o2vx62;
                C3981OooO0Oo oooO0Oo3 = hISPj7KHQ74.OooO0o;
                double d = hISPj7KHQ74.OooOO0O;
                ArrayList arrayList = oooO0Oo3.R7N8DF4OVS.HISPj7KHQ7.OooOOOo;
                if (arrayList != null) {
                    Iterator it2 = arrayList.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            eyd3oxazgv = (C3988eyd3OXAZgV) it2.next();
                            if (hISPj7KHQ7.equals(eyd3oxazgv.Wja3o2vx62)) {
                            }
                        }
                    }
                }
                eyd3oxazgv = null;
                if (eyd3oxazgv != null) {
                    oooO0Oo3.Wja3o2vx62(eyd3oxazgv.HISPj7KHQ7, j, d, hISPj7KHQ7, (Map) null);
                }
                C3975HISPj7KHQ7 hISPj7KHQ75 = oooO0Oo3.R7N8DF4OVS.HISPj7KHQ7;
                if (hISPj7KHQ75.OooOO0o == null) {
                    list = Collections.emptyList();
                } else {
                    ArrayList arrayList2 = new ArrayList();
                    for (C3987Wja3o2vx62 wja3o2vx62 : hISPj7KHQ75.OooOO0o) {
                        if (hISPj7KHQ7.equals(wja3o2vx62.eyd3OXAZgV)) {
                            arrayList2.add(wja3o2vx62);
                        }
                    }
                    list = arrayList2;
                }
                for (C3987Wja3o2vx62 wja3o2vx622 : list) {
                    oooO0Oo3.SJowARcXwM.DxDJysLV5r(wja3o2vx622.Wja3o2vx62);
                }
                return;
        }
    }
}
