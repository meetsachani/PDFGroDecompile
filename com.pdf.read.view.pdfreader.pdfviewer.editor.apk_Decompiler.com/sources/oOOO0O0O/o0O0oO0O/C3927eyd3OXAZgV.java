package oOOO0O0O.o0O0oO0O;

import com.fasterxml.jackson.core.JsonParseException;
import com.fasterxml.jackson.core.JsonToken;
import java.util.List;
import oOOO0O0O.o0O0o0o.C3847BsUTWEAMAI;
import oOOO0O0O.o0O0o0o.C3848DxDJysLV5r;
import oOOO0O0O.o0O0o0o.C3849HISPj7KHQ7;
import oOOO0O0O.o0O0o0o.C3851OyIbF7L6XB;
import oOOO0O0O.o0O0o0o.C3856eyd3OXAZgV;
import oOOO0O0O.o0OO00o.C3961eyd3OXAZgV;
import oOOO0O0O.o0OoOoO.C4736DxDJysLV5r;
import oOOO0O0O.o0OoOoO.C4741eyd3OXAZgV;

/* renamed from: oOOO0O0O.o0O0oO0O.eyd3OXAZgV  reason: case insensitive filesystem */
public final class C3927eyd3OXAZgV extends C3851OyIbF7L6XB {
    public static final C3927eyd3OXAZgV DxDJysLV5r = new C3927eyd3OXAZgV(2);
    public static final C3927eyd3OXAZgV Wja3o2vx62 = new C3927eyd3OXAZgV(0);
    public static final C3927eyd3OXAZgV eyd3OXAZgV = new C3927eyd3OXAZgV(1);
    public final /* synthetic */ int HISPj7KHQ7;

    public /* synthetic */ C3927eyd3OXAZgV(int i) {
        this.HISPj7KHQ7 = i;
    }

    public static C3923R7N8DF4OVS OooO(C4736DxDJysLV5r dxDJysLV5r) {
        boolean z;
        String str;
        C3923R7N8DF4OVS r7n8df4ovs;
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
            if ("malformed_path".equals(str)) {
                C3856eyd3OXAZgV.R7N8DF4OVS(dxDJysLV5r, "malformed_path");
                r7n8df4ovs = C3923R7N8DF4OVS.eyd3OXAZgV((String) C3848DxDJysLV5r.R7N8DF4OVS.cWbN6pumKk(dxDJysLV5r));
            } else {
                r7n8df4ovs = "not_found".equals(str) ? C3923R7N8DF4OVS.HISPj7KHQ7 : "not_file".equals(str) ? C3923R7N8DF4OVS.Wja3o2vx62 : "not_folder".equals(str) ? C3923R7N8DF4OVS.eyd3OXAZgV : "restricted_content".equals(str) ? C3923R7N8DF4OVS.DxDJysLV5r : C3923R7N8DF4OVS.BsUTWEAMAI;
            }
            if (!z) {
                C3856eyd3OXAZgV.OooO0OO(dxDJysLV5r);
                C3856eyd3OXAZgV.OooO00o(dxDJysLV5r);
            }
            return r7n8df4ovs;
        }
        throw new JsonParseException(dxDJysLV5r, "Required field missing: .tag");
    }

    public static C3918DxDJysLV5r OooO0oo(C4736DxDJysLV5r dxDJysLV5r) {
        boolean z;
        String str;
        C3918DxDJysLV5r dxDJysLV5r2;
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
            if ("template_not_found".equals(str)) {
                C3856eyd3OXAZgV.R7N8DF4OVS(dxDJysLV5r, "template_not_found");
                dxDJysLV5r2 = C3918DxDJysLV5r.eyd3OXAZgV((String) C3848DxDJysLV5r.R7N8DF4OVS.cWbN6pumKk(dxDJysLV5r));
            } else if ("restricted_content".equals(str)) {
                dxDJysLV5r2 = C3918DxDJysLV5r.HISPj7KHQ7;
            } else if ("other".equals(str)) {
                dxDJysLV5r2 = C3918DxDJysLV5r.Wja3o2vx62;
            } else if ("path".equals(str)) {
                C3856eyd3OXAZgV.R7N8DF4OVS(dxDJysLV5r, "path");
                dxDJysLV5r2 = C3918DxDJysLV5r.DxDJysLV5r(OooO(dxDJysLV5r));
            } else if ("unsupported_folder".equals(str)) {
                dxDJysLV5r2 = C3918DxDJysLV5r.eyd3OXAZgV;
            } else if ("property_field_too_large".equals(str)) {
                dxDJysLV5r2 = C3918DxDJysLV5r.DxDJysLV5r;
            } else if ("does_not_fit_template".equals(str)) {
                dxDJysLV5r2 = C3918DxDJysLV5r.BsUTWEAMAI;
            } else {
                throw new JsonParseException(dxDJysLV5r, "Unknown tag: ".concat(str));
            }
            if (!z) {
                C3856eyd3OXAZgV.OooO0OO(dxDJysLV5r);
                C3856eyd3OXAZgV.OooO00o(dxDJysLV5r);
            }
            return dxDJysLV5r2;
        }
        throw new JsonParseException(dxDJysLV5r, "Required field missing: .tag");
    }

    public final void BsUTWEAMAI(Object obj, C4741eyd3OXAZgV eyd3oxazgv) {
        switch (this.HISPj7KHQ7) {
            case 0:
                OooO0o((C3918DxDJysLV5r) obj, eyd3oxazgv);
                return;
            case 1:
                OooO0oO((C3923R7N8DF4OVS) obj, eyd3oxazgv);
                return;
            default:
                C3921OooO0O0 oooO0O0 = (C3921OooO0O0) obj;
                if (C3920OooO00o.HISPj7KHQ7[oooO0O0.HISPj7KHQ7().ordinal()] != 1) {
                    eyd3oxazgv.Oooo0o("other");
                    return;
                }
                eyd3oxazgv.Oooo0o0();
                OooO0Oo("filter_some", eyd3oxazgv);
                eyd3oxazgv.OooO0O0("filter_some");
                new C3847BsUTWEAMAI(C3848DxDJysLV5r.R7N8DF4OVS).BsUTWEAMAI(oooO0O0.c, eyd3oxazgv);
                eyd3oxazgv.OyIbF7L6XB();
                return;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x004a, code lost:
        r4.Oooo0o(r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0060, code lost:
        r4.OyIbF7L6XB();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:13:?, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:14:?, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void OooO0o(oOOO0O0O.o0O0oO0O.C3918DxDJysLV5r r3, oOOO0O0O.o0OoOoO.C4741eyd3OXAZgV r4) {
        /*
            r2 = this;
            int[] r0 = oOOO0O0O.o0O0oO0O.C3925Wja3o2vx62.HISPj7KHQ7
            com.dropbox.core.e.e.b$b r1 = r3.HISPj7KHQ7()
            int r1 = r1.ordinal()
            r0 = r0[r1]
            switch(r0) {
                case 1: goto L_0x004e;
                case 2: goto L_0x0048;
                case 3: goto L_0x0045;
                case 4: goto L_0x0030;
                case 5: goto L_0x002d;
                case 6: goto L_0x002a;
                case 7: goto L_0x0027;
                default: goto L_0x000f;
            }
        L_0x000f:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r0 = "Unrecognized tag: "
            r4.<init>(r0)
            com.dropbox.core.e.e.b$b r3 = r3.HISPj7KHQ7()
            r4.append(r3)
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.String r4 = r4.toString()
            r3.<init>(r4)
            throw r3
        L_0x0027:
            java.lang.String r3 = "does_not_fit_template"
            goto L_0x004a
        L_0x002a:
            java.lang.String r3 = "property_field_too_large"
            goto L_0x004a
        L_0x002d:
            java.lang.String r3 = "unsupported_folder"
            goto L_0x004a
        L_0x0030:
            r4.Oooo0o0()
            java.lang.String r0 = "path"
            r2.OooO0Oo(r0, r4)
            r4.OooO0O0(r0)
            oOOO0O0O.o0O0oO0O.eyd3OXAZgV r0 = eyd3OXAZgV
            oOOO0O0O.o0O0oO0O.R7N8DF4OVS r3 = r3.h
            r0.OooO0oO(r3, r4)
            goto L_0x0060
        L_0x0045:
            java.lang.String r3 = "other"
            goto L_0x004a
        L_0x0048:
            java.lang.String r3 = "restricted_content"
        L_0x004a:
            r4.Oooo0o(r3)
            goto L_0x0063
        L_0x004e:
            r4.Oooo0o0()
            java.lang.String r0 = "template_not_found"
            r2.OooO0Oo(r0, r4)
            r4.OooO0O0(r0)
            java.lang.String r3 = r3.g
            r4.Oooo0o(r3)
        L_0x0060:
            r4.OyIbF7L6XB()
        L_0x0063:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0O0oO0O.C3927eyd3OXAZgV.OooO0o(oOOO0O0O.o0O0oO0O.DxDJysLV5r, oOOO0O0O.o0OoOoO.eyd3OXAZgV):void");
    }

    public void OooO0oO(C3923R7N8DF4OVS r7n8df4ovs, C4741eyd3OXAZgV eyd3oxazgv) {
        int i = C3917BsUTWEAMAI.HISPj7KHQ7[r7n8df4ovs.HISPj7KHQ7().ordinal()];
        if (i != 1) {
            eyd3oxazgv.Oooo0o(i != 2 ? i != 3 ? i != 4 ? i != 5 ? "other" : "restricted_content" : "not_folder" : "not_file" : "not_found");
            return;
        }
        eyd3oxazgv.Oooo0o0();
        OooO0Oo("malformed_path", eyd3oxazgv);
        eyd3oxazgv.OooO0O0("malformed_path");
        eyd3oxazgv.Oooo0o(r7n8df4ovs.g);
        eyd3oxazgv.OyIbF7L6XB();
    }

    public final Object cWbN6pumKk(C4736DxDJysLV5r dxDJysLV5r) {
        boolean z;
        String str;
        C3921OooO0O0 oooO0O0;
        switch (this.HISPj7KHQ7) {
            case 0:
                return OooO0oo(dxDJysLV5r);
            case 1:
                return OooO(dxDJysLV5r);
            default:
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
                    if ("filter_some".equals(str)) {
                        C3856eyd3OXAZgV.R7N8DF4OVS(dxDJysLV5r, "filter_some");
                        oooO0O0 = C3921OooO0O0.eyd3OXAZgV((List) new C3847BsUTWEAMAI(C3848DxDJysLV5r.R7N8DF4OVS).cWbN6pumKk(dxDJysLV5r));
                    } else {
                        oooO0O0 = C3921OooO0O0.HISPj7KHQ7;
                    }
                    if (!z) {
                        C3856eyd3OXAZgV.OooO0OO(dxDJysLV5r);
                        C3856eyd3OXAZgV.OooO00o(dxDJysLV5r);
                    }
                    return oooO0O0;
                }
                throw new JsonParseException(dxDJysLV5r, "Required field missing: .tag");
        }
    }
}
