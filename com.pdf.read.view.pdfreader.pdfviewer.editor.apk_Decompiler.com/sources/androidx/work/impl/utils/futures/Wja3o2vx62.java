package androidx.work.impl.utils.futures;

import oOOO0O0O.o00o0oOo.C2942DxDJysLV5r;
import oOOO0O0O.o00o0oOo.C2943HISPj7KHQ7;
import oOOO0O0O.o00o0oOo.C2946cWbN6pumKk;
import oOOO0O0O.o0Ooooo0.C5537OooOoOO;

public final class Wja3o2vx62 extends C2946cWbN6pumKk {
    public final boolean OooO0O0(Throwable th) {
        th.getClass();
        if (!C2946cWbN6pumKk.o0000Oo0.OooOO0o(this, (Object) null, new HISPj7KHQ7(th))) {
            return false;
        }
        C2946cWbN6pumKk.eyd3OXAZgV(this);
        return true;
    }

    public final boolean OooO0OO(C5537OooOoOO oooOoOO) {
        C2942DxDJysLV5r dxDJysLV5r;
        HISPj7KHQ7 hISPj7KHQ7;
        oooOoOO.getClass();
        Object obj = this.o0000OO0;
        if (obj == null) {
            if (oooOoOO.isDone()) {
                if (!C2946cWbN6pumKk.o0000Oo0.OooOO0o(this, (Object) null, C2946cWbN6pumKk.R7N8DF4OVS(oooOoOO))) {
                    return false;
                }
                C2946cWbN6pumKk.eyd3OXAZgV(this);
            } else {
                dxDJysLV5r = new C2942DxDJysLV5r(this, oooOoOO);
                if (C2946cWbN6pumKk.o0000Oo0.OooOO0o(this, (Object) null, dxDJysLV5r)) {
                    try {
                        oooOoOO.addListener(dxDJysLV5r, DirectExecutor.INSTANCE);
                    } catch (Throwable unused) {
                        hISPj7KHQ7 = HISPj7KHQ7.Wja3o2vx62;
                    }
                } else {
                    obj = this.o0000OO0;
                }
            }
            return true;
        }
        if (!(obj instanceof C2943HISPj7KHQ7)) {
            return false;
        }
        oooOoOO.cancel(((C2943HISPj7KHQ7) obj).HISPj7KHQ7);
        return false;
        C2946cWbN6pumKk.o0000Oo0.OooOO0o(this, dxDJysLV5r, hISPj7KHQ7);
        return true;
    }
}
