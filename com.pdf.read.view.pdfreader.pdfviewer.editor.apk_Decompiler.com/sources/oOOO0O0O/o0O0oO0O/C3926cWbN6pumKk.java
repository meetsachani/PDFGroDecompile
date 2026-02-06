package oOOO0O0O.o0O0oO0O;

import com.facebook.GraphRequest;
import com.fasterxml.jackson.core.JsonParseException;
import com.fasterxml.jackson.core.JsonToken;
import java.util.List;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o0O0o0o.C3847BsUTWEAMAI;
import oOOO0O0O.o0O0o0o.C3848DxDJysLV5r;
import oOOO0O0O.o0O0o0o.C3849HISPj7KHQ7;
import oOOO0O0O.o0O0o0o.C3853SJowARcXwM;
import oOOO0O0O.o0O0o0o.C3854Wja3o2vx62;
import oOOO0O0O.o0O0o0o.C3856eyd3OXAZgV;
import oOOO0O0O.o0OO00o.C3961eyd3OXAZgV;
import oOOO0O0O.o0OoOoO.C4736DxDJysLV5r;
import oOOO0O0O.o0OoOoO.C4741eyd3OXAZgV;

/* renamed from: oOOO0O0O.o0O0oO0O.cWbN6pumKk  reason: case insensitive filesystem */
public final class C3926cWbN6pumKk extends C3853SJowARcXwM {
    public static final C3926cWbN6pumKk Wja3o2vx62 = new C3926cWbN6pumKk(0);
    public static final C3926cWbN6pumKk eyd3OXAZgV = new C3926cWbN6pumKk(1);
    public final /* synthetic */ int HISPj7KHQ7;

    public /* synthetic */ C3926cWbN6pumKk(int i) {
        this.HISPj7KHQ7 = i;
    }

    public final Object OooO0o(C4736DxDJysLV5r dxDJysLV5r) {
        switch (this.HISPj7KHQ7) {
            case 0:
                C3856eyd3OXAZgV.OyIbF7L6XB(dxDJysLV5r);
                String OooO0o0 = C3849HISPj7KHQ7.OooO0o0(dxDJysLV5r);
                if (OooO0o0 == null) {
                    String str = null;
                    String str2 = null;
                    while (((C3961eyd3OXAZgV) dxDJysLV5r).o0000OO == JsonToken.FIELD_NAME) {
                        String eyd3OXAZgV2 = dxDJysLV5r.eyd3OXAZgV();
                        dxDJysLV5r.OyIbF7L6XB();
                        boolean equals = "name".equals(eyd3OXAZgV2);
                        C3848DxDJysLV5r dxDJysLV5r2 = C3848DxDJysLV5r.R7N8DF4OVS;
                        if (equals) {
                            str = (String) dxDJysLV5r2.cWbN6pumKk(dxDJysLV5r);
                        } else if ("value".equals(eyd3OXAZgV2)) {
                            str2 = (String) dxDJysLV5r2.cWbN6pumKk(dxDJysLV5r);
                        } else {
                            C3856eyd3OXAZgV.OooO0O0(dxDJysLV5r);
                        }
                    }
                    if (str == null) {
                        throw new JsonParseException(dxDJysLV5r, "Required field \"name\" missing.");
                    } else if (str2 != null) {
                        C3924SJowARcXwM sJowARcXwM = new C3924SJowARcXwM(str, str2);
                        C3856eyd3OXAZgV.OooO00o(dxDJysLV5r);
                        Wja3o2vx62.eyd3OXAZgV(sJowARcXwM, true);
                        C3854Wja3o2vx62.HISPj7KHQ7(sJowARcXwM);
                        return sJowARcXwM;
                    } else {
                        throw new JsonParseException(dxDJysLV5r, "Required field \"value\" missing.");
                    }
                } else {
                    throw new JsonParseException(dxDJysLV5r, C2371HISPj7KHQ7.OooOOO0("No subtype found that matches tag: \"", OooO0o0, "\"").toString());
                }
            default:
                C3856eyd3OXAZgV.OyIbF7L6XB(dxDJysLV5r);
                String OooO0o02 = C3849HISPj7KHQ7.OooO0o0(dxDJysLV5r);
                if (OooO0o02 == null) {
                    String str3 = null;
                    List list = null;
                    while (((C3961eyd3OXAZgV) dxDJysLV5r).o0000OO == JsonToken.FIELD_NAME) {
                        String eyd3OXAZgV3 = dxDJysLV5r.eyd3OXAZgV();
                        dxDJysLV5r.OyIbF7L6XB();
                        if ("template_id".equals(eyd3OXAZgV3)) {
                            str3 = (String) C3848DxDJysLV5r.R7N8DF4OVS.cWbN6pumKk(dxDJysLV5r);
                        } else if (GraphRequest.FIELDS_PARAM.equals(eyd3OXAZgV3)) {
                            list = (List) new C3847BsUTWEAMAI(Wja3o2vx62).cWbN6pumKk(dxDJysLV5r);
                        } else {
                            C3856eyd3OXAZgV.OooO0O0(dxDJysLV5r);
                        }
                    }
                    if (str3 == null) {
                        throw new JsonParseException(dxDJysLV5r, "Required field \"template_id\" missing.");
                    } else if (list != null) {
                        C3922OyIbF7L6XB oyIbF7L6XB = new C3922OyIbF7L6XB(str3, list);
                        C3856eyd3OXAZgV.OooO00o(dxDJysLV5r);
                        eyd3OXAZgV.eyd3OXAZgV(oyIbF7L6XB, true);
                        C3854Wja3o2vx62.HISPj7KHQ7(oyIbF7L6XB);
                        return oyIbF7L6XB;
                    } else {
                        throw new JsonParseException(dxDJysLV5r, "Required field \"fields\" missing.");
                    }
                } else {
                    throw new JsonParseException(dxDJysLV5r, C2371HISPj7KHQ7.OooOOO0("No subtype found that matches tag: \"", OooO0o02, "\"").toString());
                }
        }
    }

    public final void OooO0oO(Object obj, C4741eyd3OXAZgV eyd3oxazgv) {
        switch (this.HISPj7KHQ7) {
            case 0:
                C3924SJowARcXwM sJowARcXwM = (C3924SJowARcXwM) obj;
                eyd3oxazgv.Oooo0o0();
                eyd3oxazgv.OooO0O0("name");
                eyd3oxazgv.Oooo0o(sJowARcXwM.HISPj7KHQ7);
                eyd3oxazgv.OooO0O0("value");
                eyd3oxazgv.Oooo0o(sJowARcXwM.Wja3o2vx62);
                eyd3oxazgv.OyIbF7L6XB();
                return;
            default:
                C3922OyIbF7L6XB oyIbF7L6XB = (C3922OyIbF7L6XB) obj;
                eyd3oxazgv.Oooo0o0();
                eyd3oxazgv.OooO0O0("template_id");
                eyd3oxazgv.Oooo0o(oyIbF7L6XB.HISPj7KHQ7);
                eyd3oxazgv.OooO0O0(GraphRequest.FIELDS_PARAM);
                new C3847BsUTWEAMAI(Wja3o2vx62).BsUTWEAMAI(oyIbF7L6XB.Wja3o2vx62, eyd3oxazgv);
                eyd3oxazgv.OyIbF7L6XB();
                return;
        }
    }
}
