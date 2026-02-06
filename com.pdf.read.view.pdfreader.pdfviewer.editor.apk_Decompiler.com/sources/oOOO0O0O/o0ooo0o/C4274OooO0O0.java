package oOOO0O0O.o0OOo0o;

import android.net.Uri;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.drm.Wja3o2vx62;
import com.google.common.primitives.HISPj7KHQ7;
import java.util.Map;
import oOOO0O0O.o0OOo0O.C4178OoooO00;
import oOOO0O0O.o0OOo0O.C4184OoooOoO;
import oOOO0O0O.o0Oo0Oo.C4650Oooo0o0;
import oOOO0O0O.o0Oo0Oo0.OooO0OO;
import oOOO0O0O.o0Oo0Oo0.OooOOO;
import oOOO0O0O.o0Ooo.oOO00O;

/* renamed from: oOOO0O0O.o0OOo0o.OooO0O0  reason: case insensitive filesystem */
public final class C4274OooO0O0 implements C4282OooOO0O {
    private C4178OoooO00 drmConfiguration;
    @Nullable
    private OooO0OO drmHttpDataSourceFactory;
    private final Object lock = new Object();
    private C4281OooOO0 manager;
    @Nullable
    private String userAgent;

    public final Wja3o2vx62 HISPj7KHQ7(C4178OoooO00 ooooO00) {
        OooO0OO oooO0OO = this.drmHttpDataSourceFactory;
        OooOOO oooOOO = oooO0OO;
        if (oooO0OO == null) {
            OooOOO oooOOO2 = new OooOOO();
            oooOOO2.HISPj7KHQ7(this.userAgent);
            oooOOO = oooOOO2;
        }
        Uri uri = ooooO00.Wja3o2vx62;
        C4293OooOo0O oooOo0O = new C4293OooOo0O(uri == null ? null : uri.toString(), ooooO00.R7N8DF4OVS, oooOOO);
        oOO00O it2 = ooooO00.eyd3OXAZgV.entrySet().iterator();
        while (it2.hasNext()) {
            Map.Entry entry = (Map.Entry) it2.next();
            oooOo0O.DxDJysLV5r((String) entry.getKey(), (String) entry.getValue());
        }
        C4296R7N8DF4OVS r7n8df4ovs = new C4296R7N8DF4OVS();
        r7n8df4ovs.BsUTWEAMAI(ooooO00.HISPj7KHQ7);
        r7n8df4ovs.Wja3o2vx62(ooooO00.DxDJysLV5r);
        r7n8df4ovs.eyd3OXAZgV(ooooO00.BsUTWEAMAI);
        r7n8df4ovs.DxDJysLV5r(HISPj7KHQ7.BsUTWEAMAI(ooooO00.cWbN6pumKk));
        Wja3o2vx62 HISPj7KHQ7 = r7n8df4ovs.HISPj7KHQ7(oooOo0O);
        HISPj7KHQ7.OooOOOO(ooooO00.Wja3o2vx62());
        return HISPj7KHQ7;
    }

    public final C4281OooOO0 Wja3o2vx62(C4184OoooOoO ooooOoO) {
        C4281OooOO0 oooOO0;
        ooooOoO.o0000OO.getClass();
        C4178OoooO00 ooooO00 = ooooOoO.o0000OO.eyd3OXAZgV;
        if (ooooO00 == null || C4650Oooo0o0.HISPj7KHQ7 < 18) {
            return C4281OooOO0.HISPj7KHQ7;
        }
        synchronized (this.lock) {
            try {
                if (!ooooO00.equals(this.drmConfiguration)) {
                    this.drmConfiguration = ooooO00;
                    this.manager = HISPj7KHQ7(ooooO00);
                }
                oooOO0 = this.manager;
                oooOO0.getClass();
            } catch (Throwable th) {
                throw th;
            }
        }
        return oooOO0;
    }
}
