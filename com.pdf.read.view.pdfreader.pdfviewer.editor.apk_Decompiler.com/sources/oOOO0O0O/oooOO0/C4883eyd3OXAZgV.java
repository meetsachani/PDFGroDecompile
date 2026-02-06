package oOOO0O0O.oooOO0;

import com.fasterxml.jackson.core.JsonParseException;
import com.fasterxml.jackson.core.JsonToken;
import oOOO0O0O.o0O0o0o.C3849HISPj7KHQ7;
import oOOO0O0O.o0O0o0o.C3851OyIbF7L6XB;
import oOOO0O0O.o0O0o0o.C3856eyd3OXAZgV;
import oOOO0O0O.o0OO00o.C3961eyd3OXAZgV;
import oOOO0O0O.o0OoOoO.C4736DxDJysLV5r;
import oOOO0O0O.o0OoOoO.C4741eyd3OXAZgV;

/* renamed from: oOOO0O0O.oooOO0.eyd3OXAZgV  reason: case insensitive filesystem */
public final class C4883eyd3OXAZgV extends C3851OyIbF7L6XB {
    public static final C4883eyd3OXAZgV HISPj7KHQ7 = new Object();

    public final void BsUTWEAMAI(Object obj, C4741eyd3OXAZgV eyd3oxazgv) {
        C4877DxDJysLV5r dxDJysLV5r = (C4877DxDJysLV5r) obj;
        int i = C4881Wja3o2vx62.HISPj7KHQ7[dxDJysLV5r.HISPj7KHQ7().ordinal()];
        if (i != 1) {
            eyd3oxazgv.Oooo0o(i != 2 ? "other" : "no_permission");
            return;
        }
        eyd3oxazgv.Oooo0o0();
        OooO0Oo("invalid_root", eyd3oxazgv);
        eyd3oxazgv.OooO0O0("invalid_root");
        C4876BsUTWEAMAI.Wja3o2vx62.BsUTWEAMAI(dxDJysLV5r.d, eyd3oxazgv);
        eyd3oxazgv.OyIbF7L6XB();
    }

    public final Object cWbN6pumKk(C4736DxDJysLV5r dxDJysLV5r) {
        boolean z;
        String str;
        C4877DxDJysLV5r dxDJysLV5r2;
        if (((C3961eyd3OXAZgV) dxDJysLV5r).o0000OO == JsonToken.VALUE_STRING) {
            str = C3856eyd3OXAZgV.SJowARcXwM(dxDJysLV5r);
            dxDJysLV5r.OyIbF7L6XB();
            z = true;
        } else {
            C3856eyd3OXAZgV.OyIbF7L6XB(dxDJysLV5r);
            str = C3849HISPj7KHQ7.OooO0o0(dxDJysLV5r);
            z = false;
        }
        if (str != null) {
            if ("invalid_root".equals(str)) {
                C3856eyd3OXAZgV.R7N8DF4OVS(dxDJysLV5r, "invalid_root");
                dxDJysLV5r2 = C4877DxDJysLV5r.Wja3o2vx62((C4879R7N8DF4OVS) C4876BsUTWEAMAI.Wja3o2vx62.cWbN6pumKk(dxDJysLV5r));
            } else {
                dxDJysLV5r2 = "no_permission".equals(str) ? C4877DxDJysLV5r.HISPj7KHQ7 : C4877DxDJysLV5r.Wja3o2vx62;
            }
            if (!z) {
                C3856eyd3OXAZgV.OooO0OO(dxDJysLV5r);
                C3856eyd3OXAZgV.OooO00o(dxDJysLV5r);
            }
            return dxDJysLV5r2;
        }
        throw new JsonParseException(dxDJysLV5r, "Required field missing: .tag");
    }
}
