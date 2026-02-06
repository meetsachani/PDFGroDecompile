package oOOO0O0O.o0O0o0oo;

import com.dropbox.core.e.a.c;
import com.dropbox.core.e.a.d;
import com.fasterxml.jackson.core.JsonParseException;
import com.fasterxml.jackson.core.JsonToken;
import com.ironsource.dc;
import oOOO0O0O.o0O0o0o.C3849HISPj7KHQ7;
import oOOO0O0O.o0O0o0o.C3851OyIbF7L6XB;
import oOOO0O0O.o0O0o0o.C3856eyd3OXAZgV;
import oOOO0O0O.o0OO00o.C3961eyd3OXAZgV;
import oOOO0O0O.o0OoOoO.C4736DxDJysLV5r;
import oOOO0O0O.o0OoOoO.C4741eyd3OXAZgV;

/* renamed from: oOOO0O0O.o0O0o0oo.Wja3o2vx62  reason: case insensitive filesystem */
public final class C3869Wja3o2vx62 extends C3851OyIbF7L6XB {
    public static final C3869Wja3o2vx62 HISPj7KHQ7 = new Object();

    public final void BsUTWEAMAI(Object obj, C4741eyd3OXAZgV eyd3oxazgv) {
        C3871eyd3OXAZgV eyd3oxazgv2 = (C3871eyd3OXAZgV) obj;
        int i = C3867HISPj7KHQ7.HISPj7KHQ7[eyd3oxazgv2.HISPj7KHQ7().ordinal()];
        String str = "other";
        if (i == 1) {
            eyd3oxazgv.Oooo0o0();
            OooO0Oo("invalid_account_type", eyd3oxazgv);
            eyd3oxazgv.OooO0O0("invalid_account_type");
            int i2 = C3865BsUTWEAMAI.HISPj7KHQ7[eyd3oxazgv2.c.ordinal()];
            if (i2 == 1) {
                str = dc.r;
            } else if (i2 == 2) {
                str = "feature";
            }
            eyd3oxazgv.Oooo0o(str);
        } else if (i != 2) {
            eyd3oxazgv.Oooo0o(str);
            return;
        } else {
            eyd3oxazgv.Oooo0o0();
            OooO0Oo("paper_access_denied", eyd3oxazgv);
            eyd3oxazgv.OooO0O0("paper_access_denied");
            int i3 = C3870cWbN6pumKk.HISPj7KHQ7[eyd3oxazgv2.d.ordinal()];
            if (i3 == 1) {
                str = "paper_disabled";
            } else if (i3 == 2) {
                str = "not_paper_user";
            }
            eyd3oxazgv.Oooo0o(str);
        }
        eyd3oxazgv.OyIbF7L6XB();
    }

    public final Object cWbN6pumKk(C4736DxDJysLV5r dxDJysLV5r) {
        boolean z;
        String str;
        C3871eyd3OXAZgV eyd3oxazgv;
        boolean z2;
        String str2;
        boolean z3;
        String str3;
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
            if ("invalid_account_type".equals(str)) {
                C3856eyd3OXAZgV.R7N8DF4OVS(dxDJysLV5r, "invalid_account_type");
                if (((C3961eyd3OXAZgV) dxDJysLV5r).o0000OO == JsonToken.VALUE_STRING) {
                    str3 = C3856eyd3OXAZgV.SJowARcXwM(dxDJysLV5r);
                    dxDJysLV5r.OyIbF7L6XB();
                    z3 = true;
                } else {
                    C3856eyd3OXAZgV.OyIbF7L6XB(dxDJysLV5r);
                    str3 = C3849HISPj7KHQ7.OooO0o0(dxDJysLV5r);
                    z3 = false;
                }
                if (str3 != null) {
                    c cVar = dc.r.equals(str3) ? c.ENDPOINT : "feature".equals(str3) ? c.FEATURE : c.OTHER;
                    if (!z3) {
                        C3856eyd3OXAZgV.OooO0OO(dxDJysLV5r);
                        C3856eyd3OXAZgV.OooO00o(dxDJysLV5r);
                    }
                    eyd3oxazgv = C3871eyd3OXAZgV.eyd3OXAZgV(cVar);
                } else {
                    throw new JsonParseException(dxDJysLV5r, "Required field missing: .tag");
                }
            } else if ("paper_access_denied".equals(str)) {
                C3856eyd3OXAZgV.R7N8DF4OVS(dxDJysLV5r, "paper_access_denied");
                if (((C3961eyd3OXAZgV) dxDJysLV5r).o0000OO == JsonToken.VALUE_STRING) {
                    str2 = C3856eyd3OXAZgV.SJowARcXwM(dxDJysLV5r);
                    dxDJysLV5r.OyIbF7L6XB();
                    z2 = true;
                } else {
                    C3856eyd3OXAZgV.OyIbF7L6XB(dxDJysLV5r);
                    str2 = C3849HISPj7KHQ7.OooO0o0(dxDJysLV5r);
                    z2 = false;
                }
                if (str2 != null) {
                    d dVar = "paper_disabled".equals(str2) ? d.PAPER_DISABLED : "not_paper_user".equals(str2) ? d.NOT_PAPER_USER : d.OTHER;
                    if (!z2) {
                        C3856eyd3OXAZgV.OooO0OO(dxDJysLV5r);
                        C3856eyd3OXAZgV.OooO00o(dxDJysLV5r);
                    }
                    eyd3oxazgv = C3871eyd3OXAZgV.DxDJysLV5r(dVar);
                } else {
                    throw new JsonParseException(dxDJysLV5r, "Required field missing: .tag");
                }
            } else {
                eyd3oxazgv = C3871eyd3OXAZgV.HISPj7KHQ7;
            }
            if (!z) {
                C3856eyd3OXAZgV.OooO0OO(dxDJysLV5r);
                C3856eyd3OXAZgV.OooO00o(dxDJysLV5r);
            }
            return eyd3oxazgv;
        }
        throw new JsonParseException(dxDJysLV5r, "Required field missing: .tag");
    }
}
