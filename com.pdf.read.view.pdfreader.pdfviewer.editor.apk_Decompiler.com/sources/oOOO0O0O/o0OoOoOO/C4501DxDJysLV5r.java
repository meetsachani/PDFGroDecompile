package oOOO0O0O.o0OOoooO;

import android.os.Handler;
import android.os.Looper;
import com.five_corp.ad.internal.adselector.b;
import com.five_corp.ad.internal.context.g;
import com.moloco.sdk.internal.publisher.C6889OooOOOo;
import oOOO0O0O.o0OO.OooO00o;
import oOOO0O0O.o0OO.OooO0O0;
import oOOO0O0O.o0OO.eyd3OXAZgV;
import oOOO0O0O.o0OO0o00.C3983OooO0oO;
import oOOO0O0O.o0OO0o00.cWbN6pumKk;
import oOOO0O0O.o0OOOO0o.HISPj7KHQ7;

/* renamed from: oOOO0O0O.o0OOoooO.DxDJysLV5r  reason: case insensitive filesystem */
public final class C4501DxDJysLV5r {
    public final Handler DxDJysLV5r = new Handler(Looper.getMainLooper());
    public final C6889OooOOOo HISPj7KHQ7;
    public final C3983OooO0oO Wja3o2vx62;
    public final OooO0O0 eyd3OXAZgV;

    static {
        C4501DxDJysLV5r.class.toString();
    }

    public C4501DxDJysLV5r(C6889OooOOOo oooOOOo, C3983OooO0oO oooO0oO, OooO0O0 oooO0O0) {
        this.HISPj7KHQ7 = oooOOOo;
        this.Wja3o2vx62 = oooO0oO;
        this.eyd3OXAZgV = oooO0O0;
    }

    public final void HISPj7KHQ7(b bVar, cWbN6pumKk cwbn6pumkk) {
        this.DxDJysLV5r.post(new C4502HISPj7KHQ7(bVar, cwbn6pumkk, 1));
    }

    public final void Wja3o2vx62(eyd3OXAZgV eyd3oxazgv, g gVar, HISPj7KHQ7 hISPj7KHQ7, b bVar) {
        long currentTimeMillis = System.currentTimeMillis();
        com.facebook.login.cWbN6pumKk cwbn6pumkk = new com.facebook.login.cWbN6pumKk((Object) this, (Object) gVar, (Object) hISPj7KHQ7, (Object) bVar);
        C4503Wja3o2vx62 wja3o2vx62 = new C4503Wja3o2vx62(this, bVar, 0);
        OooO0O0 oooO0O0 = this.eyd3OXAZgV;
        oooO0O0.BsUTWEAMAI.post(new OooO00o(oooO0O0, wja3o2vx62, eyd3oxazgv, cwbn6pumkk, currentTimeMillis, 10000));
    }
}
