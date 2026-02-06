package oOOO0O0O.o0OO0o00;

import android.os.Handler;
import android.os.Looper;
import com.five_corp.ad.internal.ad.beacon.e;
import com.moloco.sdk.internal.publisher.R7N8DF4OVS;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.dec.Wja3o2vx62;
import java.util.EnumMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import oOOO0O0O.o0O00Ooo.C3711cWbN6pumKk;
import oOOO0O0O.o0OO.DxDJysLV5r;
import oOOO0O0O.o0OO0o0O.C3986HISPj7KHQ7;
import oOOO0O0O.o0OO0o0O.C3987Wja3o2vx62;
import oOOO0O0O.o0OO0oo0.C3998HISPj7KHQ7;

/* renamed from: oOOO0O0O.o0OO0o00.OooO0Oo  reason: case insensitive filesystem */
public final class C3981OooO0Oo {
    public final C3711cWbN6pumKk BsUTWEAMAI;
    public final R7N8DF4OVS DxDJysLV5r;
    public final Handler HISPj7KHQ7 = new Handler(Looper.getMainLooper());
    public boolean OooO00o = false;
    public boolean OooO0O0 = false;
    public boolean OooO0OO = false;
    public boolean OooO0Oo = false;
    public int OyIbF7L6XB;
    public final DxDJysLV5r R7N8DF4OVS;
    public final Wja3o2vx62 SJowARcXwM;
    public final C3982OooO0o0 Wja3o2vx62;
    public final EnumMap cWbN6pumKk = new EnumMap(e.class);
    public final OooO0o eyd3OXAZgV;

    public C3981OooO0Oo(C3982OooO0o0 oooO0o0, OooO0o oooO0o, R7N8DF4OVS r7n8df4ovs, C3711cWbN6pumKk cwbn6pumkk, DxDJysLV5r dxDJysLV5r, Wja3o2vx62 wja3o2vx62) {
        this.Wja3o2vx62 = oooO0o0;
        this.eyd3OXAZgV = oooO0o;
        this.DxDJysLV5r = r7n8df4ovs;
        this.BsUTWEAMAI = cwbn6pumkk;
        this.R7N8DF4OVS = dxDJysLV5r;
        this.SJowARcXwM = wja3o2vx62;
        this.OyIbF7L6XB = 1;
    }

    public final C3998HISPj7KHQ7 HISPj7KHQ7(long j, double d, boolean z) {
        C3998HISPj7KHQ7 hISPj7KHQ7 = new C3998HISPj7KHQ7(this.R7N8DF4OVS, 3, this.DxDJysLV5r.DxDJysLV5r(), j, d);
        hISPj7KHQ7.OooO0Oo = z;
        return hISPj7KHQ7;
    }

    public final void Wja3o2vx62(int i, long j, double d, C3986HISPj7KHQ7 hISPj7KHQ7, Map map) {
        C3998HISPj7KHQ7 hISPj7KHQ72 = new C3998HISPj7KHQ7(this.R7N8DF4OVS, i, this.DxDJysLV5r.DxDJysLV5r(), j, d);
        hISPj7KHQ72.OooO0O0 = hISPj7KHQ7;
        hISPj7KHQ72.OooO0OO = map;
        this.SJowARcXwM.cWbN6pumKk(hISPj7KHQ72);
    }

    public final void eyd3OXAZgV(e eVar) {
        List<C3987Wja3o2vx62> list = this.R7N8DF4OVS.HISPj7KHQ7.OooOO0o;
        if (list != null) {
            for (C3987Wja3o2vx62 wja3o2vx62 : list) {
                if (wja3o2vx62.HISPj7KHQ7 == eVar) {
                    boolean z = eVar.f4085b;
                    String str = wja3o2vx62.Wja3o2vx62;
                    if (!z) {
                        EnumMap enumMap = this.cWbN6pumKk;
                        Set set = (Set) enumMap.get(eVar);
                        if (set == null) {
                            set = new HashSet();
                            enumMap.put(eVar, set);
                        }
                        if (!set.add(str)) {
                        }
                    }
                    this.SJowARcXwM.DxDJysLV5r(str);
                }
            }
        }
    }
}
