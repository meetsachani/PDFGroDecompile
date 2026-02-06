package oOOO0O0O.oooOO0;

import oOOO0O0O.o0O0o0o.C3853SJowARcXwM;
import oOOO0O0O.o0OoOoO.C4736DxDJysLV5r;
import oOOO0O0O.o0OoOoO.C4741eyd3OXAZgV;

/* renamed from: oOOO0O0O.oooOO0.BsUTWEAMAI  reason: case insensitive filesystem */
public final class C4876BsUTWEAMAI extends C3853SJowARcXwM {
    public static final C4876BsUTWEAMAI DxDJysLV5r = new C4876BsUTWEAMAI(2);
    public static final C4876BsUTWEAMAI Wja3o2vx62 = new C4876BsUTWEAMAI(0);
    public static final C4876BsUTWEAMAI eyd3OXAZgV = new C4876BsUTWEAMAI(1);
    public final /* synthetic */ int HISPj7KHQ7;

    public /* synthetic */ C4876BsUTWEAMAI(int i) {
        this.HISPj7KHQ7 = i;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:3:0x0010, code lost:
        if ("".equals(r2) != false) goto L_0x0012;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static oOOO0O0O.oooOO0.C4879R7N8DF4OVS OooOO0(oOOO0O0O.o0OoOoO.C4736DxDJysLV5r r5, boolean r6) {
        /*
            java.lang.String r0 = ""
            r1 = 0
            if (r6 != 0) goto L_0x0012
            oOOO0O0O.o0O0o0o.C3856eyd3OXAZgV.OyIbF7L6XB(r5)
            java.lang.String r2 = oOOO0O0O.o0O0o0o.C3849HISPj7KHQ7.OooO0o0(r5)
            boolean r3 = r0.equals(r2)
            if (r3 == 0) goto L_0x0013
        L_0x0012:
            r2 = r1
        L_0x0013:
            if (r2 != 0) goto L_0x0064
            r0 = r1
        L_0x0016:
            r2 = r5
            oOOO0O0O.o0OO00o.eyd3OXAZgV r2 = (oOOO0O0O.o0OO00o.C3961eyd3OXAZgV) r2
            com.fasterxml.jackson.core.JsonToken r2 = r2.o0000OO
            com.fasterxml.jackson.core.JsonToken r3 = com.fasterxml.jackson.core.JsonToken.FIELD_NAME
            if (r2 != r3) goto L_0x004a
            java.lang.String r2 = r5.eyd3OXAZgV()
            r5.OyIbF7L6XB()
            java.lang.String r3 = "root_namespace_id"
            boolean r3 = r3.equals(r2)
            oOOO0O0O.o0O0o0o.DxDJysLV5r r4 = oOOO0O0O.o0O0o0o.C3848DxDJysLV5r.R7N8DF4OVS
            if (r3 == 0) goto L_0x0037
            java.lang.Object r1 = r4.cWbN6pumKk(r5)
            java.lang.String r1 = (java.lang.String) r1
            goto L_0x0016
        L_0x0037:
            java.lang.String r3 = "home_namespace_id"
            boolean r2 = r3.equals(r2)
            if (r2 == 0) goto L_0x0046
            java.lang.Object r0 = r4.cWbN6pumKk(r5)
            java.lang.String r0 = (java.lang.String) r0
            goto L_0x0016
        L_0x0046:
            oOOO0O0O.o0O0o0o.C3856eyd3OXAZgV.OooO0O0(r5)
            goto L_0x0016
        L_0x004a:
            if (r1 == 0) goto L_0x005c
            if (r0 == 0) goto L_0x0054
            oOOO0O0O.oooOO0.R7N8DF4OVS r2 = new oOOO0O0O.oooOO0.R7N8DF4OVS
            r2.<init>(r1, r0)
            goto L_0x0089
        L_0x0054:
            com.fasterxml.jackson.core.JsonParseException r6 = new com.fasterxml.jackson.core.JsonParseException
            java.lang.String r0 = "Required field \"home_namespace_id\" missing."
            r6.<init>((oOOO0O0O.o0OoOoO.C4736DxDJysLV5r) r5, (java.lang.String) r0)
            throw r6
        L_0x005c:
            com.fasterxml.jackson.core.JsonParseException r6 = new com.fasterxml.jackson.core.JsonParseException
            java.lang.String r0 = "Required field \"root_namespace_id\" missing."
            r6.<init>((oOOO0O0O.o0OoOoO.C4736DxDJysLV5r) r5, (java.lang.String) r0)
            throw r6
        L_0x0064:
            boolean r0 = r0.equals(r2)
            r1 = 1
            if (r0 == 0) goto L_0x0070
            oOOO0O0O.oooOO0.R7N8DF4OVS r2 = OooOO0(r5, r1)
            goto L_0x0089
        L_0x0070:
            java.lang.String r0 = "team"
            boolean r0 = r0.equals(r2)
            if (r0 == 0) goto L_0x007d
            oOOO0O0O.oooOO0.cWbN6pumKk r2 = OooOO0O(r5, r1)
            goto L_0x0089
        L_0x007d:
            java.lang.String r0 = "user"
            boolean r0 = r0.equals(r2)
            if (r0 == 0) goto L_0x0095
            oOOO0O0O.oooOO0.SJowARcXwM r2 = OooOO0o(r5, r1)
        L_0x0089:
            if (r6 != 0) goto L_0x008e
            oOOO0O0O.o0O0o0o.C3856eyd3OXAZgV.OooO00o(r5)
        L_0x008e:
            r2.HISPj7KHQ7()
            oOOO0O0O.o0O0o0o.C3854Wja3o2vx62.HISPj7KHQ7(r2)
            return r2
        L_0x0095:
            java.lang.String r6 = "No subtype found that matches tag: \""
            java.lang.String r0 = "\""
            java.lang.StringBuilder r6 = oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OooOOO0(r6, r2, r0)
            com.fasterxml.jackson.core.JsonParseException r0 = new com.fasterxml.jackson.core.JsonParseException
            java.lang.String r6 = r6.toString()
            r0.<init>((oOOO0O0O.o0OoOoO.C4736DxDJysLV5r) r5, (java.lang.String) r6)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oooOO0.C4876BsUTWEAMAI.OooOO0(oOOO0O0O.o0OoOoO.DxDJysLV5r, boolean):oOOO0O0O.oooOO0.R7N8DF4OVS");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:3:0x0010, code lost:
        if ("team".equals(r1) != false) goto L_0x0012;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static oOOO0O0O.oooOO0.C4882cWbN6pumKk OooOO0O(oOOO0O0O.o0OoOoO.C4736DxDJysLV5r r6, boolean r7) {
        /*
            r0 = 0
            if (r7 != 0) goto L_0x0012
            oOOO0O0O.o0O0o0o.C3856eyd3OXAZgV.OyIbF7L6XB(r6)
            java.lang.String r1 = oOOO0O0O.o0O0o0o.C3849HISPj7KHQ7.OooO0o0(r6)
            java.lang.String r2 = "team"
            boolean r2 = r2.equals(r1)
            if (r2 == 0) goto L_0x0013
        L_0x0012:
            r1 = r0
        L_0x0013:
            if (r1 != 0) goto L_0x0089
            r1 = r0
            r2 = r1
        L_0x0017:
            r3 = r6
            oOOO0O0O.o0OO00o.eyd3OXAZgV r3 = (oOOO0O0O.o0OO00o.C3961eyd3OXAZgV) r3
            com.fasterxml.jackson.core.JsonToken r3 = r3.o0000OO
            com.fasterxml.jackson.core.JsonToken r4 = com.fasterxml.jackson.core.JsonToken.FIELD_NAME
            if (r3 != r4) goto L_0x005a
            java.lang.String r3 = r6.eyd3OXAZgV()
            r6.OyIbF7L6XB()
            java.lang.String r4 = "root_namespace_id"
            boolean r4 = r4.equals(r3)
            oOOO0O0O.o0O0o0o.DxDJysLV5r r5 = oOOO0O0O.o0O0o0o.C3848DxDJysLV5r.R7N8DF4OVS
            if (r4 == 0) goto L_0x0038
            java.lang.Object r0 = r5.cWbN6pumKk(r6)
            java.lang.String r0 = (java.lang.String) r0
            goto L_0x0017
        L_0x0038:
            java.lang.String r4 = "home_namespace_id"
            boolean r4 = r4.equals(r3)
            if (r4 == 0) goto L_0x0047
            java.lang.Object r1 = r5.cWbN6pumKk(r6)
            java.lang.String r1 = (java.lang.String) r1
            goto L_0x0017
        L_0x0047:
            java.lang.String r4 = "home_path"
            boolean r3 = r4.equals(r3)
            if (r3 == 0) goto L_0x0056
            java.lang.Object r2 = r5.cWbN6pumKk(r6)
            java.lang.String r2 = (java.lang.String) r2
            goto L_0x0017
        L_0x0056:
            oOOO0O0O.o0O0o0o.C3856eyd3OXAZgV.OooO0O0(r6)
            goto L_0x0017
        L_0x005a:
            if (r0 == 0) goto L_0x0081
            if (r1 == 0) goto L_0x0079
            if (r2 == 0) goto L_0x0071
            oOOO0O0O.oooOO0.cWbN6pumKk r3 = new oOOO0O0O.oooOO0.cWbN6pumKk
            r3.<init>(r0, r1, r2)
            if (r7 != 0) goto L_0x006a
            oOOO0O0O.o0O0o0o.C3856eyd3OXAZgV.OooO00o(r6)
        L_0x006a:
            r3.HISPj7KHQ7()
            oOOO0O0O.o0O0o0o.C3854Wja3o2vx62.HISPj7KHQ7(r3)
            return r3
        L_0x0071:
            com.fasterxml.jackson.core.JsonParseException r7 = new com.fasterxml.jackson.core.JsonParseException
            java.lang.String r0 = "Required field \"home_path\" missing."
            r7.<init>((oOOO0O0O.o0OoOoO.C4736DxDJysLV5r) r6, (java.lang.String) r0)
            throw r7
        L_0x0079:
            com.fasterxml.jackson.core.JsonParseException r7 = new com.fasterxml.jackson.core.JsonParseException
            java.lang.String r0 = "Required field \"home_namespace_id\" missing."
            r7.<init>((oOOO0O0O.o0OoOoO.C4736DxDJysLV5r) r6, (java.lang.String) r0)
            throw r7
        L_0x0081:
            com.fasterxml.jackson.core.JsonParseException r7 = new com.fasterxml.jackson.core.JsonParseException
            java.lang.String r0 = "Required field \"root_namespace_id\" missing."
            r7.<init>((oOOO0O0O.o0OoOoO.C4736DxDJysLV5r) r6, (java.lang.String) r0)
            throw r7
        L_0x0089:
            java.lang.String r7 = "No subtype found that matches tag: \""
            java.lang.String r0 = "\""
            java.lang.StringBuilder r7 = oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OooOOO0(r7, r1, r0)
            com.fasterxml.jackson.core.JsonParseException r0 = new com.fasterxml.jackson.core.JsonParseException
            java.lang.String r7 = r7.toString()
            r0.<init>((oOOO0O0O.o0OoOoO.C4736DxDJysLV5r) r6, (java.lang.String) r7)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oooOO0.C4876BsUTWEAMAI.OooOO0O(oOOO0O0O.o0OoOoO.DxDJysLV5r, boolean):oOOO0O0O.oooOO0.cWbN6pumKk");
    }

    /* JADX WARNING: type inference failed for: r2v3, types: [oOOO0O0O.oooOO0.R7N8DF4OVS, java.lang.Object, oOOO0O0O.oooOO0.SJowARcXwM] */
    /* JADX WARNING: Code restructure failed: missing block: B:3:0x0010, code lost:
        if ("user".equals(r1) != false) goto L_0x0012;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static oOOO0O0O.oooOO0.C4880SJowARcXwM OooOO0o(oOOO0O0O.o0OoOoO.C4736DxDJysLV5r r5, boolean r6) {
        /*
            r0 = 0
            if (r6 != 0) goto L_0x0012
            oOOO0O0O.o0O0o0o.C3856eyd3OXAZgV.OyIbF7L6XB(r5)
            java.lang.String r1 = oOOO0O0O.o0O0o0o.C3849HISPj7KHQ7.OooO0o0(r5)
            java.lang.String r2 = "user"
            boolean r2 = r2.equals(r1)
            if (r2 == 0) goto L_0x0013
        L_0x0012:
            r1 = r0
        L_0x0013:
            if (r1 != 0) goto L_0x006f
            r1 = r0
        L_0x0016:
            r2 = r5
            oOOO0O0O.o0OO00o.eyd3OXAZgV r2 = (oOOO0O0O.o0OO00o.C3961eyd3OXAZgV) r2
            com.fasterxml.jackson.core.JsonToken r2 = r2.o0000OO
            com.fasterxml.jackson.core.JsonToken r3 = com.fasterxml.jackson.core.JsonToken.FIELD_NAME
            if (r2 != r3) goto L_0x004a
            java.lang.String r2 = r5.eyd3OXAZgV()
            r5.OyIbF7L6XB()
            java.lang.String r3 = "root_namespace_id"
            boolean r3 = r3.equals(r2)
            oOOO0O0O.o0O0o0o.DxDJysLV5r r4 = oOOO0O0O.o0O0o0o.C3848DxDJysLV5r.R7N8DF4OVS
            if (r3 == 0) goto L_0x0037
            java.lang.Object r0 = r4.cWbN6pumKk(r5)
            java.lang.String r0 = (java.lang.String) r0
            goto L_0x0016
        L_0x0037:
            java.lang.String r3 = "home_namespace_id"
            boolean r2 = r3.equals(r2)
            if (r2 == 0) goto L_0x0046
            java.lang.Object r1 = r4.cWbN6pumKk(r5)
            java.lang.String r1 = (java.lang.String) r1
            goto L_0x0016
        L_0x0046:
            oOOO0O0O.o0O0o0o.C3856eyd3OXAZgV.OooO0O0(r5)
            goto L_0x0016
        L_0x004a:
            if (r0 == 0) goto L_0x0067
            if (r1 == 0) goto L_0x005f
            oOOO0O0O.oooOO0.SJowARcXwM r2 = new oOOO0O0O.oooOO0.SJowARcXwM
            r2.<init>(r0, r1)
            if (r6 != 0) goto L_0x0058
            oOOO0O0O.o0O0o0o.C3856eyd3OXAZgV.OooO00o(r5)
        L_0x0058:
            r2.HISPj7KHQ7()
            oOOO0O0O.o0O0o0o.C3854Wja3o2vx62.HISPj7KHQ7(r2)
            return r2
        L_0x005f:
            com.fasterxml.jackson.core.JsonParseException r6 = new com.fasterxml.jackson.core.JsonParseException
            java.lang.String r0 = "Required field \"home_namespace_id\" missing."
            r6.<init>((oOOO0O0O.o0OoOoO.C4736DxDJysLV5r) r5, (java.lang.String) r0)
            throw r6
        L_0x0067:
            com.fasterxml.jackson.core.JsonParseException r6 = new com.fasterxml.jackson.core.JsonParseException
            java.lang.String r0 = "Required field \"root_namespace_id\" missing."
            r6.<init>((oOOO0O0O.o0OoOoO.C4736DxDJysLV5r) r5, (java.lang.String) r0)
            throw r6
        L_0x006f:
            java.lang.String r6 = "No subtype found that matches tag: \""
            java.lang.String r0 = "\""
            java.lang.StringBuilder r6 = oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OooOOO0(r6, r1, r0)
            com.fasterxml.jackson.core.JsonParseException r0 = new com.fasterxml.jackson.core.JsonParseException
            java.lang.String r6 = r6.toString()
            r0.<init>((oOOO0O0O.o0OoOoO.C4736DxDJysLV5r) r5, (java.lang.String) r6)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oooOO0.C4876BsUTWEAMAI.OooOO0o(oOOO0O0O.o0OoOoO.DxDJysLV5r, boolean):oOOO0O0O.oooOO0.SJowARcXwM");
    }

    public void OooO(C4880SJowARcXwM sJowARcXwM, C4741eyd3OXAZgV eyd3oxazgv) {
        eyd3oxazgv.Oooo0o0();
        OooO0Oo("user", eyd3oxazgv);
        eyd3oxazgv.OooO0O0("root_namespace_id");
        eyd3oxazgv.Oooo0o(sJowARcXwM.HISPj7KHQ7);
        eyd3oxazgv.OooO0O0("home_namespace_id");
        eyd3oxazgv.Oooo0o(sJowARcXwM.Wja3o2vx62);
        eyd3oxazgv.OyIbF7L6XB();
    }

    public final /* synthetic */ Object OooO0o(C4736DxDJysLV5r dxDJysLV5r) {
        switch (this.HISPj7KHQ7) {
            case 0:
                return OooOO0(dxDJysLV5r, false);
            case 1:
                return OooOO0O(dxDJysLV5r, false);
            default:
                return OooOO0o(dxDJysLV5r, false);
        }
    }

    public final void OooO0oO(Object obj, C4741eyd3OXAZgV eyd3oxazgv) {
        switch (this.HISPj7KHQ7) {
            case 0:
                C4879R7N8DF4OVS r7n8df4ovs = (C4879R7N8DF4OVS) obj;
                if (r7n8df4ovs instanceof C4882cWbN6pumKk) {
                    eyd3OXAZgV.OooO0oo((C4882cWbN6pumKk) r7n8df4ovs, eyd3oxazgv);
                    return;
                } else if (r7n8df4ovs instanceof C4880SJowARcXwM) {
                    DxDJysLV5r.OooO((C4880SJowARcXwM) r7n8df4ovs, eyd3oxazgv);
                    return;
                } else {
                    eyd3oxazgv.Oooo0o0();
                    eyd3oxazgv.OooO0O0("root_namespace_id");
                    eyd3oxazgv.Oooo0o(r7n8df4ovs.HISPj7KHQ7);
                    eyd3oxazgv.OooO0O0("home_namespace_id");
                    eyd3oxazgv.Oooo0o(r7n8df4ovs.Wja3o2vx62);
                    eyd3oxazgv.OyIbF7L6XB();
                    return;
                }
            case 1:
                OooO0oo((C4882cWbN6pumKk) obj, eyd3oxazgv);
                return;
            default:
                OooO((C4880SJowARcXwM) obj, eyd3oxazgv);
                return;
        }
    }

    public void OooO0oo(C4882cWbN6pumKk cwbn6pumkk, C4741eyd3OXAZgV eyd3oxazgv) {
        eyd3oxazgv.Oooo0o0();
        OooO0Oo("team", eyd3oxazgv);
        eyd3oxazgv.OooO0O0("root_namespace_id");
        eyd3oxazgv.Oooo0o(cwbn6pumkk.HISPj7KHQ7);
        eyd3oxazgv.OooO0O0("home_namespace_id");
        eyd3oxazgv.Oooo0o(cwbn6pumkk.Wja3o2vx62);
        eyd3oxazgv.OooO0O0("home_path");
        eyd3oxazgv.Oooo0o(cwbn6pumkk.eyd3OXAZgV);
        eyd3oxazgv.OyIbF7L6XB();
    }
}
