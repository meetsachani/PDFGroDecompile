package oOOO0O0O.oo00o;

import android.net.Uri;
import com.google.common.primitives.HISPj7KHQ7;
import java.util.Map;
import oOOO0O0O.o00O000.C1881OooOoo;
import oOOO0O0O.o00O000.OooOo00;
import oOOO0O0O.o00O00O.C1919OooOo0o;
import oOOO0O0O.o00O00OO.BsUTWEAMAI;
import oOOO0O0O.o00O00OO.OooO0OO;
import oOOO0O0O.o00O0Oo0.C2152OooO0Oo;
import oOOO0O0O.o0Ooo.oOO00O;

/* renamed from: oOOO0O0O.oo00o.OooO0Oo  reason: case insensitive filesystem */
public final class C3520OooO0Oo implements OooOOO0 {
    private OooOo00 drmConfiguration;
    private BsUTWEAMAI drmHttpDataSourceFactory;
    private C2152OooO0Oo drmLoadErrorHandlingPolicy;
    private final Object lock = new Object();
    private C3524OooOO0o manager;
    private String userAgent;

    public final OooO0OO HISPj7KHQ7(OooOo00 oooOo00) {
        BsUTWEAMAI bsUTWEAMAI = this.drmHttpDataSourceFactory;
        OooO0OO oooO0OO = bsUTWEAMAI;
        if (bsUTWEAMAI == null) {
            OooO0OO oooO0OO2 = new OooO0OO();
            oooO0OO2.HISPj7KHQ7(this.userAgent);
            oooO0OO = oooO0OO2;
        }
        Uri uri = oooOo00.Wja3o2vx62;
        C3533OooOoO0 oooOoO0 = new C3533OooOoO0(uri == null ? null : uri.toString(), oooOo00.R7N8DF4OVS, oooO0OO);
        oOO00O it2 = oooOo00.eyd3OXAZgV.entrySet().iterator();
        while (it2.hasNext()) {
            Map.Entry entry = (Map.Entry) it2.next();
            oooOoO0.DxDJysLV5r((String) entry.getKey(), (String) entry.getValue());
        }
        SJowARcXwM sJowARcXwM = new SJowARcXwM();
        sJowARcXwM.R7N8DF4OVS(oooOo00.HISPj7KHQ7);
        sJowARcXwM.eyd3OXAZgV(oooOo00.DxDJysLV5r);
        sJowARcXwM.DxDJysLV5r(oooOo00.BsUTWEAMAI);
        sJowARcXwM.BsUTWEAMAI(HISPj7KHQ7.BsUTWEAMAI(oooOo00.cWbN6pumKk));
        C2152OooO0Oo oooO0Oo = this.drmLoadErrorHandlingPolicy;
        if (oooO0Oo != null) {
            sJowARcXwM.Wja3o2vx62(oooO0Oo);
        }
        OooO0OO HISPj7KHQ7 = sJowARcXwM.HISPj7KHQ7(oooOoO0);
        HISPj7KHQ7.OooOOOO(oooOo00.Wja3o2vx62());
        return HISPj7KHQ7;
    }

    public final C3524OooOO0o Wja3o2vx62(C1881OooOoo oooOoo) {
        C3524OooOO0o oooOO0o;
        oooOoo.Wja3o2vx62.getClass();
        OooOo00 oooOo00 = oooOoo.Wja3o2vx62.eyd3OXAZgV;
        if (oooOo00 == null) {
            return C3524OooOO0o.HISPj7KHQ7;
        }
        synchronized (this.lock) {
            try {
                OooOo00 oooOo002 = this.drmConfiguration;
                int i = C1919OooOo0o.HISPj7KHQ7;
                if (!oooOo00.equals(oooOo002)) {
                    this.drmConfiguration = oooOo00;
                    this.manager = HISPj7KHQ7(oooOo00);
                }
                oooOO0o = this.manager;
                oooOO0o.getClass();
            } catch (Throwable th) {
                throw th;
            }
        }
        return oooOO0o;
    }
}
