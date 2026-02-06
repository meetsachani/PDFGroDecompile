package oOOO0O0O.oO0O000;

import java.net.SocketAddress;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import oOOO0O0O.o0Ooo.C5205OoooOOO;

public final class OooO0o extends C5205OoooOOO {
    private final Map<SocketAddress, C7667OooO0o0> trackerMap = new HashMap();

    public final void BsUTWEAMAI(Long l) {
        for (C7667OooO0o0 next : this.trackerMap.values()) {
            if (!next.OooO0Oo()) {
                next.eyd3OXAZgV();
            }
            if (next.OooO0Oo() && next.SJowARcXwM(l.longValue())) {
                next.OooO0oO();
            }
        }
    }

    public final double DxDJysLV5r() {
        if (this.trackerMap.isEmpty()) {
            return 0.0d;
        }
        int i = 0;
        int i2 = 0;
        for (C7667OooO0o0 OooO0Oo : this.trackerMap.values()) {
            i2++;
            if (OooO0Oo.OooO0Oo()) {
                i++;
            }
        }
        return (((double) i) / ((double) i2)) * 100.0d;
    }

    public final void HISPj7KHQ7() {
        for (C7667OooO0o0 next : this.trackerMap.values()) {
            if (next.OooO0Oo()) {
                next.OooO0oO();
            }
            next.OooO0O0();
        }
    }

    public final void OooO00o(OooO oooO) {
        for (C7667OooO0o0 OooO0OO : this.trackerMap.values()) {
            OooO0OO.OooO0OO(oooO);
        }
    }

    public final void R7N8DF4OVS(OooO oooO, ArrayList arrayList) {
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            SocketAddress socketAddress = (SocketAddress) it2.next();
            if (!this.trackerMap.containsKey(socketAddress)) {
                this.trackerMap.put(socketAddress, new C7667OooO0o0(oooO));
            }
        }
    }

    public final void SJowARcXwM() {
        for (C7667OooO0o0 OooO0o : this.trackerMap.values()) {
            OooO0o.OooO0o();
        }
    }

    public final void cWbN6pumKk() {
        for (C7667OooO0o0 OooO00o : this.trackerMap.values()) {
            OooO00o.OooO00o();
        }
    }

    public final Object delegate() {
        return this.trackerMap;
    }

    /* renamed from: delegate  reason: collision with other method in class */
    public final Map m4413delegate() {
        return this.trackerMap;
    }
}
