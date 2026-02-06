package oOOO0O0O.o0O0o0O;

import com.fasterxml.jackson.core.JsonParseException;
import com.fasterxml.jackson.core.JsonToken;
import oOOO0O0O.o0O0o0o.C3848DxDJysLV5r;
import oOOO0O0O.o0O0o0o.C3856eyd3OXAZgV;
import oOOO0O0O.o0OO00o.C3961eyd3OXAZgV;
import oOOO0O0O.o0OoOoO.C4736DxDJysLV5r;
import oOOO0O0O.o0OoOoO.C4741eyd3OXAZgV;

public final class OooO0O0 extends C3856eyd3OXAZgV {
    public final void BsUTWEAMAI(Object obj, C4741eyd3OXAZgV eyd3oxazgv) {
        OooO0OO oooO0OO = (OooO0OO) obj;
        throw new UnsupportedOperationException("Error wrapper serialization not supported.");
    }

    public final Object cWbN6pumKk(C4736DxDJysLV5r dxDJysLV5r) {
        C3856eyd3OXAZgV.OyIbF7L6XB(dxDJysLV5r);
        String str = null;
        String str2 = null;
        while (((C3961eyd3OXAZgV) dxDJysLV5r).o0000OO == JsonToken.FIELD_NAME) {
            String eyd3OXAZgV = dxDJysLV5r.eyd3OXAZgV();
            dxDJysLV5r.OyIbF7L6XB();
            boolean equals = "text".equals(eyd3OXAZgV);
            C3848DxDJysLV5r dxDJysLV5r2 = C3848DxDJysLV5r.R7N8DF4OVS;
            if (equals) {
                str = (String) dxDJysLV5r2.cWbN6pumKk(dxDJysLV5r);
            } else if ("locale".equals(eyd3OXAZgV)) {
                str2 = (String) dxDJysLV5r2.cWbN6pumKk(dxDJysLV5r);
            } else {
                C3856eyd3OXAZgV.OooO0O0(dxDJysLV5r);
            }
        }
        if (str == null) {
            throw new JsonParseException(dxDJysLV5r, "Required field \"text\" missing.");
        } else if (str2 != null) {
            OooO0OO oooO0OO = new OooO0OO(str, str2);
            C3856eyd3OXAZgV.OooO00o(dxDJysLV5r);
            return oooO0OO;
        } else {
            throw new JsonParseException(dxDJysLV5r, "Required field \"locale\" missing.");
        }
    }
}
