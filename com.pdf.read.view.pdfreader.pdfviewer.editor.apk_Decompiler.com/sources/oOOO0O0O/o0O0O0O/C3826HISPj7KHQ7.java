package oOOO0O0O.o0O0o0O;

import com.fasterxml.jackson.core.JsonParseException;
import com.fasterxml.jackson.core.JsonToken;
import oOOO0O0O.o0O0o0o.C3856eyd3OXAZgV;
import oOOO0O0O.o0OO00o.C3961eyd3OXAZgV;
import oOOO0O0O.o0OoOoO.C4736DxDJysLV5r;
import oOOO0O0O.o0OoOoO.C4741eyd3OXAZgV;

/* renamed from: oOOO0O0O.o0O0o0O.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C3826HISPj7KHQ7 extends C3856eyd3OXAZgV {
    private C3856eyd3OXAZgV a;

    public C3826HISPj7KHQ7(C3856eyd3OXAZgV eyd3oxazgv) {
        this.a = eyd3oxazgv;
    }

    public final void BsUTWEAMAI(Object obj, C4741eyd3OXAZgV eyd3oxazgv) {
        C3830Wja3o2vx62 wja3o2vx62 = (C3830Wja3o2vx62) obj;
        throw new UnsupportedOperationException("Error wrapper serialization not supported.");
    }

    public final Object cWbN6pumKk(C4736DxDJysLV5r dxDJysLV5r) {
        C3856eyd3OXAZgV.OyIbF7L6XB(dxDJysLV5r);
        Object obj = null;
        OooO0OO oooO0OO = null;
        while (((C3961eyd3OXAZgV) dxDJysLV5r).o0000OO == JsonToken.FIELD_NAME) {
            String eyd3OXAZgV = dxDJysLV5r.eyd3OXAZgV();
            dxDJysLV5r.OyIbF7L6XB();
            if ("error".equals(eyd3OXAZgV)) {
                obj = this.a.cWbN6pumKk(dxDJysLV5r);
            } else if ("user_message".equals(eyd3OXAZgV)) {
                oooO0OO = (OooO0OO) OooO0OO.HISPj7KHQ7.cWbN6pumKk(dxDJysLV5r);
            } else {
                C3856eyd3OXAZgV.OooO0O0(dxDJysLV5r);
            }
        }
        if (obj != null) {
            C3830Wja3o2vx62 wja3o2vx62 = new C3830Wja3o2vx62(obj, oooO0OO);
            C3856eyd3OXAZgV.OooO00o(dxDJysLV5r);
            return wja3o2vx62;
        }
        throw new JsonParseException(dxDJysLV5r, "Required field \"error\" missing.");
    }
}
