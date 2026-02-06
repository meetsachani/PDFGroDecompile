package oOOO0O0O.o0O0oO;

import com.dropbox.core.e.g.aw;
import com.fasterxml.jackson.core.JsonParseException;
import com.fasterxml.jackson.core.JsonToken;
import oOOO0O0O.o00oO0o.C3038OoooO;
import oOOO0O0O.o0O0o0o.C3848DxDJysLV5r;
import oOOO0O0O.o0O0o0o.C3849HISPj7KHQ7;
import oOOO0O0O.o0O0o0o.C3851OyIbF7L6XB;
import oOOO0O0O.o0O0o0o.C3852R7N8DF4OVS;
import oOOO0O0O.o0O0o0o.C3856eyd3OXAZgV;
import oOOO0O0O.o0O0oO0O.C3927eyd3OXAZgV;
import oOOO0O0O.o0OO00o.C3961eyd3OXAZgV;
import oOOO0O0O.o0OoOoO.C4736DxDJysLV5r;
import oOOO0O0O.o0OoOoO.C4741eyd3OXAZgV;

/* renamed from: oOOO0O0O.o0O0oO.R7N8DF4OVS  reason: case insensitive filesystem */
public final class C3911R7N8DF4OVS extends C3851OyIbF7L6XB {
    public static final C3911R7N8DF4OVS BsUTWEAMAI = new C3911R7N8DF4OVS(3);
    public static final C3911R7N8DF4OVS DxDJysLV5r = new C3911R7N8DF4OVS(2);
    public static final C3911R7N8DF4OVS OooO00o = new C3911R7N8DF4OVS(8);
    public static final C3911R7N8DF4OVS OooO0O0 = new C3911R7N8DF4OVS(9);
    public static final C3911R7N8DF4OVS OooO0OO = new C3911R7N8DF4OVS(10);
    public static final C3911R7N8DF4OVS OyIbF7L6XB = new C3911R7N8DF4OVS(7);
    public static final C3911R7N8DF4OVS R7N8DF4OVS = new C3911R7N8DF4OVS(4);
    public static final C3911R7N8DF4OVS SJowARcXwM = new C3911R7N8DF4OVS(6);
    public static final C3911R7N8DF4OVS Wja3o2vx62 = new C3911R7N8DF4OVS(0);
    public static final C3911R7N8DF4OVS cWbN6pumKk = new C3911R7N8DF4OVS(5);
    public static final C3911R7N8DF4OVS eyd3OXAZgV = new C3911R7N8DF4OVS(1);
    public final /* synthetic */ int HISPj7KHQ7;

    public /* synthetic */ C3911R7N8DF4OVS(int i) {
        this.HISPj7KHQ7 = i;
    }

    public static OooO OooOO0(C4736DxDJysLV5r dxDJysLV5r) {
        boolean z;
        String str;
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
            OooO Wja3o2vx622 = "not_found".equals(str) ? OooO.HISPj7KHQ7 : "incorrect_offset".equals(str) ? OooO.Wja3o2vx62(C3874HISPj7KHQ7.OooOOO(dxDJysLV5r, true)) : "closed".equals(str) ? OooO.Wja3o2vx62 : "not_closed".equals(str) ? OooO.eyd3OXAZgV : "too_large".equals(str) ? OooO.DxDJysLV5r : OooO.BsUTWEAMAI;
            if (!z) {
                C3856eyd3OXAZgV.OooO0OO(dxDJysLV5r);
                C3856eyd3OXAZgV.OooO00o(dxDJysLV5r);
            }
            return Wja3o2vx622;
        }
        throw new JsonParseException(dxDJysLV5r, "Required field missing: .tag");
    }

    public static C3884OooOOOo OooOO0O(C4736DxDJysLV5r dxDJysLV5r) {
        boolean z;
        String str;
        C3884OooOOOo oooOOOo;
        boolean z2;
        String str2;
        String str3;
        C3961eyd3OXAZgV eyd3oxazgv = (C3961eyd3OXAZgV) dxDJysLV5r;
        if (eyd3oxazgv.o0000OO == JsonToken.VALUE_STRING) {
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
                if (eyd3oxazgv.o0000OO != JsonToken.END_OBJECT) {
                    C3856eyd3OXAZgV.R7N8DF4OVS(dxDJysLV5r, "malformed_path");
                    str3 = (String) C3038OoooO.OooO0OO(C3848DxDJysLV5r.R7N8DF4OVS, dxDJysLV5r);
                } else {
                    str3 = null;
                }
                oooOOOo = str3 == null ? C3884OooOOOo.BsUTWEAMAI((String) null) : C3884OooOOOo.BsUTWEAMAI(str3);
            } else if ("conflict".equals(str)) {
                C3856eyd3OXAZgV.R7N8DF4OVS(dxDJysLV5r, "conflict");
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
                    aw awVar = "file".equals(str2) ? aw.FILE : "folder".equals(str2) ? aw.FOLDER : "file_ancestor".equals(str2) ? aw.FILE_ANCESTOR : aw.OTHER;
                    if (!z2) {
                        C3856eyd3OXAZgV.OooO0OO(dxDJysLV5r);
                        C3856eyd3OXAZgV.OooO00o(dxDJysLV5r);
                    }
                    oooOOOo = C3884OooOOOo.eyd3OXAZgV(awVar);
                } else {
                    throw new JsonParseException(dxDJysLV5r, "Required field missing: .tag");
                }
            } else {
                oooOOOo = "no_write_permission".equals(str) ? C3884OooOOOo.HISPj7KHQ7 : "insufficient_space".equals(str) ? C3884OooOOOo.Wja3o2vx62 : "disallowed_name".equals(str) ? C3884OooOOOo.eyd3OXAZgV : "team_folder".equals(str) ? C3884OooOOOo.DxDJysLV5r : "too_many_write_operations".equals(str) ? C3884OooOOOo.BsUTWEAMAI : C3884OooOOOo.R7N8DF4OVS;
            }
            if (!z) {
                C3856eyd3OXAZgV.OooO0OO(dxDJysLV5r);
                C3856eyd3OXAZgV.OooO00o(dxDJysLV5r);
            }
            return oooOOOo;
        }
        throw new JsonParseException(dxDJysLV5r, "Required field missing: .tag");
    }

    public static C3885OooOOo OooOO0o(C4736DxDJysLV5r dxDJysLV5r) {
        boolean z;
        String str;
        C3885OooOOo oooOOo;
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
            if ("add".equals(str)) {
                oooOOo = C3885OooOOo.HISPj7KHQ7;
            } else if ("overwrite".equals(str)) {
                oooOOo = C3885OooOOo.Wja3o2vx62;
            } else if ("update".equals(str)) {
                C3856eyd3OXAZgV.R7N8DF4OVS(dxDJysLV5r, "update");
                oooOOo = C3885OooOOo.eyd3OXAZgV((String) C3848DxDJysLV5r.R7N8DF4OVS.cWbN6pumKk(dxDJysLV5r));
            } else {
                throw new JsonParseException(dxDJysLV5r, "Unknown tag: ".concat(str));
            }
            if (!z) {
                C3856eyd3OXAZgV.OooO0OO(dxDJysLV5r);
                C3856eyd3OXAZgV.OooO00o(dxDJysLV5r);
            }
            return oooOOo;
        }
        throw new JsonParseException(dxDJysLV5r, "Required field missing: .tag");
    }

    public static C3906Oooo0oo OooOOO0(C4736DxDJysLV5r dxDJysLV5r) {
        boolean z;
        String str;
        C3906Oooo0oo oooo0oo;
        String str2;
        C3961eyd3OXAZgV eyd3oxazgv = (C3961eyd3OXAZgV) dxDJysLV5r;
        if (eyd3oxazgv.o0000OO == JsonToken.VALUE_STRING) {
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
                if (eyd3oxazgv.o0000OO != JsonToken.END_OBJECT) {
                    C3856eyd3OXAZgV.R7N8DF4OVS(dxDJysLV5r, "malformed_path");
                    str2 = (String) C3038OoooO.OooO0OO(C3848DxDJysLV5r.R7N8DF4OVS, dxDJysLV5r);
                } else {
                    str2 = null;
                }
                oooo0oo = str2 == null ? C3906Oooo0oo.eyd3OXAZgV((String) null) : C3906Oooo0oo.eyd3OXAZgV(str2);
            } else {
                oooo0oo = "not_found".equals(str) ? C3906Oooo0oo.HISPj7KHQ7 : "not_file".equals(str) ? C3906Oooo0oo.Wja3o2vx62 : "not_folder".equals(str) ? C3906Oooo0oo.eyd3OXAZgV : "restricted_content".equals(str) ? C3906Oooo0oo.DxDJysLV5r : C3906Oooo0oo.BsUTWEAMAI;
            }
            if (!z) {
                C3856eyd3OXAZgV.OooO0OO(dxDJysLV5r);
                C3856eyd3OXAZgV.OooO00o(dxDJysLV5r);
            }
            return oooo0oo;
        }
        throw new JsonParseException(dxDJysLV5r, "Required field missing: .tag");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:76:0x01f1, code lost:
        r5.Oooo0o(r4);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:79:0x0214, code lost:
        r0.OooO0oO(r4, r5);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:81:0x022c, code lost:
        r5.OyIbF7L6XB();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:92:?, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:93:?, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void BsUTWEAMAI(java.lang.Object r4, oOOO0O0O.o0OoOoO.C4741eyd3OXAZgV r5) {
        /*
            r3 = this;
            int r0 = r3.HISPj7KHQ7
            switch(r0) {
                case 0: goto L_0x01c4;
                case 1: goto L_0x0159;
                case 2: goto L_0x0153;
                case 3: goto L_0x014d;
                case 4: goto L_0x0147;
                case 5: goto L_0x00f4;
                case 6: goto L_0x00c5;
                case 7: goto L_0x0084;
                case 8: goto L_0x0055;
                case 9: goto L_0x004f;
                default: goto L_0x0005;
            }
        L_0x0005:
            oOOO0O0O.o0O0oO.OoooO00 r4 = (oOOO0O0O.o0O0oO.C3908OoooO00) r4
            int[] r0 = oOOO0O0O.o0O0oO.C3898Oooo.HISPj7KHQ7
            com.dropbox.core.e.g.x$b r1 = r4.HISPj7KHQ7()
            int r1 = r1.ordinal()
            r0 = r0[r1]
            r1 = 1
            if (r0 == r1) goto L_0x0049
            r1 = 2
            if (r0 != r1) goto L_0x0031
            r5.Oooo0o0()
            java.lang.String r0 = "metadata"
            r3.OooO0Oo(r0, r5)
            r5.OooO0O0(r0)
            oOOO0O0O.o0O0oO.HISPj7KHQ7 r0 = oOOO0O0O.o0O0oO.C3874HISPj7KHQ7.OooOOo0
            oOOO0O0O.o0O0oO.OoooO0 r4 = r4.c
            r0.BsUTWEAMAI(r4, r5)
            r5.OyIbF7L6XB()
            goto L_0x004e
        L_0x0031:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r0 = "Unrecognized tag: "
            r5.<init>(r0)
            com.dropbox.core.e.g.x$b r4 = r4.HISPj7KHQ7()
            r5.append(r4)
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
            java.lang.String r5 = r5.toString()
            r4.<init>(r5)
            throw r4
        L_0x0049:
            java.lang.String r4 = "pending"
            r5.Oooo0o(r4)
        L_0x004e:
            return
        L_0x004f:
            oOOO0O0O.o0O0oO.Oooo0oo r4 = (oOOO0O0O.o0O0oO.C3906Oooo0oo) r4
            r3.OooO(r4, r5)
            return
        L_0x0055:
            oOOO0O0O.o0O0oO.Oooo0o0 r4 = (oOOO0O0O.o0O0oO.C3904Oooo0o0) r4
            int[] r0 = oOOO0O0O.o0O0oO.C3902Oooo0OO.HISPj7KHQ7
            com.dropbox.core.e.g.t$b r1 = r4.HISPj7KHQ7()
            int r1 = r1.ordinal()
            r0 = r0[r1]
            r1 = 1
            if (r0 == r1) goto L_0x006c
            java.lang.String r4 = "other"
            r5.Oooo0o(r4)
            goto L_0x0083
        L_0x006c:
            r5.Oooo0o0()
            java.lang.String r0 = "path"
            r3.OooO0Oo(r0, r5)
            r5.OooO0O0(r0)
            oOOO0O0O.o0O0oO.R7N8DF4OVS r0 = OooO0O0
            oOOO0O0O.o0O0oO.Oooo0oo r4 = r4.c
            r0.OooO(r4, r5)
            r5.OyIbF7L6XB()
        L_0x0083:
            return
        L_0x0084:
            oOOO0O0O.o0O0oO.Oooo00o r4 = (oOOO0O0O.o0O0oO.C3900Oooo00o) r4
            int[] r0 = oOOO0O0O.o0O0oO.C3899Oooo00O.HISPj7KHQ7
            com.dropbox.core.e.g.p$b r1 = r4.HISPj7KHQ7()
            int r1 = r1.ordinal()
            r0 = r0[r1]
            r1 = 1
            if (r0 != r1) goto L_0x00ad
            r5.Oooo0o0()
            java.lang.String r0 = "path"
            r3.OooO0Oo(r0, r5)
            r5.OooO0O0(r0)
            oOOO0O0O.o0O0oO.R7N8DF4OVS r0 = OooO0O0
            oOOO0O0O.o0O0oO.Oooo0oo r4 = r4.f4123b
            r0.OooO(r4, r5)
            r5.OyIbF7L6XB()
            return
        L_0x00ad:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r0 = "Unrecognized tag: "
            r5.<init>(r0)
            com.dropbox.core.e.g.p$b r4 = r4.HISPj7KHQ7()
            r5.append(r4)
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
            java.lang.String r5 = r5.toString()
            r4.<init>(r5)
            throw r4
        L_0x00c5:
            oOOO0O0O.o0O0oO.OooOoOO r4 = (oOOO0O0O.o0O0oO.C3893OooOoOO) r4
            int[] r0 = oOOO0O0O.o0O0oO.C3891OooOoO.HISPj7KHQ7
            com.dropbox.core.e.g.i$b r1 = r4.HISPj7KHQ7()
            int r1 = r1.ordinal()
            r0 = r0[r1]
            r1 = 1
            if (r0 == r1) goto L_0x00dc
            java.lang.String r4 = "other"
            r5.Oooo0o(r4)
            goto L_0x00f3
        L_0x00dc:
            r5.Oooo0o0()
            java.lang.String r0 = "path"
            r3.OooO0Oo(r0, r5)
            r5.OooO0O0(r0)
            oOOO0O0O.o0O0oO.R7N8DF4OVS r0 = OooO0O0
            oOOO0O0O.o0O0oO.Oooo0oo r4 = r4.c
            r0.OooO(r4, r5)
            r5.OyIbF7L6XB()
        L_0x00f3:
            return
        L_0x00f4:
            oOOO0O0O.o0O0oO.OooOo0O r4 = (oOOO0O0O.o0O0oO.C3889OooOo0O) r4
            int[] r0 = oOOO0O0O.o0O0oO.C3888OooOo0.HISPj7KHQ7
            com.dropbox.core.e.g.d$b r1 = r4.HISPj7KHQ7()
            int r1 = r1.ordinal()
            r0 = r0[r1]
            r1 = 1
            if (r0 == r1) goto L_0x012f
            r1 = 2
            if (r0 == r1) goto L_0x011a
            r4 = 3
            if (r0 == r4) goto L_0x0114
            r4 = 4
            if (r0 == r4) goto L_0x0111
            java.lang.String r4 = "other"
            goto L_0x0116
        L_0x0111:
            java.lang.String r4 = "too_many_files"
            goto L_0x0116
        L_0x0114:
            java.lang.String r4 = "too_many_write_operations"
        L_0x0116:
            r5.Oooo0o(r4)
            goto L_0x0146
        L_0x011a:
            r5.Oooo0o0()
            java.lang.String r0 = "path_write"
            r3.OooO0Oo(r0, r5)
            r5.OooO0O0(r0)
            oOOO0O0O.o0O0oO.R7N8DF4OVS r0 = BsUTWEAMAI
            oOOO0O0O.o0O0oO.OooOOOo r4 = r4.f
            r0.OooO0oO(r4, r5)
            goto L_0x0143
        L_0x012f:
            r5.Oooo0o0()
            java.lang.String r0 = "path_lookup"
            r3.OooO0Oo(r0, r5)
            r5.OooO0O0(r0)
            oOOO0O0O.o0O0oO.R7N8DF4OVS r0 = OooO0O0
            oOOO0O0O.o0O0oO.Oooo0oo r4 = r4.e
            r0.OooO(r4, r5)
        L_0x0143:
            r5.OyIbF7L6XB()
        L_0x0146:
            return
        L_0x0147:
            oOOO0O0O.o0O0oO.OooOOo r4 = (oOOO0O0O.o0O0oO.C3885OooOOo) r4
            r3.OooO0oo(r4, r5)
            return
        L_0x014d:
            oOOO0O0O.o0O0oO.OooOOOo r4 = (oOOO0O0O.o0O0oO.C3884OooOOOo) r4
            r3.OooO0oO(r4, r5)
            return
        L_0x0153:
            oOOO0O0O.o0O0oO.OooO r4 = (oOOO0O0O.o0O0oO.OooO) r4
            r3.OooO0o(r4, r5)
            return
        L_0x0159:
            oOOO0O0O.o0O0oO.OooO0oO r4 = (oOOO0O0O.o0O0oO.C3881OooO0oO) r4
            int[] r0 = oOOO0O0O.o0O0oO.C3879OooO0o.HISPj7KHQ7
            com.dropbox.core.e.g.am$b r1 = r4.HISPj7KHQ7()
            int r1 = r1.ordinal()
            r0 = r0[r1]
            r1 = 1
            if (r0 == r1) goto L_0x01ac
            r1 = 2
            if (r0 == r1) goto L_0x0197
            r1 = 3
            if (r0 == r1) goto L_0x0182
            r4 = 4
            if (r0 == r4) goto L_0x017c
            r4 = 5
            if (r0 == r4) goto L_0x0179
            java.lang.String r4 = "other"
            goto L_0x017e
        L_0x0179:
            java.lang.String r4 = "too_many_write_operations"
            goto L_0x017e
        L_0x017c:
            java.lang.String r4 = "too_many_shared_folder_targets"
        L_0x017e:
            r5.Oooo0o(r4)
            goto L_0x01c3
        L_0x0182:
            r5.Oooo0o0()
            java.lang.String r0 = "properties_error"
            r3.OooO0Oo(r0, r5)
            r5.OooO0O0(r0)
            oOOO0O0O.o0O0oO0O.eyd3OXAZgV r0 = oOOO0O0O.o0O0oO0O.C3927eyd3OXAZgV.Wja3o2vx62
            oOOO0O0O.o0O0oO0O.DxDJysLV5r r4 = r4.g
            r0.OooO0o(r4, r5)
            goto L_0x01c0
        L_0x0197:
            r5.Oooo0o0()
            java.lang.String r0 = "path"
            r3.OooO0Oo(r0, r5)
            r5.OooO0O0(r0)
            oOOO0O0O.o0O0oO.R7N8DF4OVS r0 = BsUTWEAMAI
            oOOO0O0O.o0O0oO.OooOOOo r4 = r4.f
            r0.OooO0oO(r4, r5)
            goto L_0x01c0
        L_0x01ac:
            r5.Oooo0o0()
            java.lang.String r0 = "lookup_failed"
            r3.OooO0Oo(r0, r5)
            r5.OooO0O0(r0)
            oOOO0O0O.o0O0oO.R7N8DF4OVS r0 = DxDJysLV5r
            oOOO0O0O.o0O0oO.OooO r4 = r4.e
            r0.OooO0o(r4, r5)
        L_0x01c0:
            r5.OyIbF7L6XB()
        L_0x01c3:
            return
        L_0x01c4:
            oOOO0O0O.o0O0oO.cWbN6pumKk r4 = (oOOO0O0O.o0O0oO.C3914cWbN6pumKk) r4
            oOOO0O0O.o0O0oO.R7N8DF4OVS r0 = BsUTWEAMAI
            int[] r1 = oOOO0O0O.o0O0oO.C3872BsUTWEAMAI.HISPj7KHQ7
            com.dropbox.core.e.g.ac$b r2 = r4.HISPj7KHQ7()
            int r2 = r2.ordinal()
            r1 = r1[r2]
            switch(r1) {
                case 1: goto L_0x0218;
                case 2: goto L_0x0205;
                case 3: goto L_0x01f5;
                case 4: goto L_0x01ef;
                case 5: goto L_0x01ec;
                case 6: goto L_0x01e9;
                case 7: goto L_0x01e6;
                case 8: goto L_0x01e3;
                case 9: goto L_0x01e0;
                case 10: goto L_0x01dd;
                case 11: goto L_0x01da;
                default: goto L_0x01d7;
            }
        L_0x01d7:
            java.lang.String r4 = "other"
            goto L_0x01f1
        L_0x01da:
            java.lang.String r4 = "internal_error"
            goto L_0x01f1
        L_0x01dd:
            java.lang.String r4 = "insufficient_quota"
            goto L_0x01f1
        L_0x01e0:
            java.lang.String r4 = "cant_transfer_ownership"
            goto L_0x01f1
        L_0x01e3:
            java.lang.String r4 = "duplicated_or_nested_paths"
            goto L_0x01f1
        L_0x01e6:
            java.lang.String r4 = "too_many_files"
            goto L_0x01f1
        L_0x01e9:
            java.lang.String r4 = "cant_move_folder_into_itself"
            goto L_0x01f1
        L_0x01ec:
            java.lang.String r4 = "cant_nest_shared_folder"
            goto L_0x01f1
        L_0x01ef:
            java.lang.String r4 = "cant_copy_shared_folder"
        L_0x01f1:
            r5.Oooo0o(r4)
            goto L_0x022f
        L_0x01f5:
            r5.Oooo0o0()
            java.lang.String r1 = "to"
            r3.OooO0Oo(r1, r5)
            r5.OooO0O0(r1)
            oOOO0O0O.o0O0oO.OooOOOo r4 = r4.m
            goto L_0x0214
        L_0x0205:
            r5.Oooo0o0()
            java.lang.String r1 = "from_write"
            r3.OooO0Oo(r1, r5)
            r5.OooO0O0(r1)
            oOOO0O0O.o0O0oO.OooOOOo r4 = r4.l
        L_0x0214:
            r0.OooO0oO(r4, r5)
            goto L_0x022c
        L_0x0218:
            r5.Oooo0o0()
            java.lang.String r0 = "from_lookup"
            r3.OooO0Oo(r0, r5)
            r5.OooO0O0(r0)
            oOOO0O0O.o0O0oO.R7N8DF4OVS r0 = OooO0O0
            oOOO0O0O.o0O0oO.Oooo0oo r4 = r4.k
            r0.OooO(r4, r5)
        L_0x022c:
            r5.OyIbF7L6XB()
        L_0x022f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0O0oO.C3911R7N8DF4OVS.BsUTWEAMAI(java.lang.Object, oOOO0O0O.o0OoOoO.eyd3OXAZgV):void");
    }

    public void OooO(C3906Oooo0oo oooo0oo, C4741eyd3OXAZgV eyd3oxazgv) {
        int i = C3905Oooo0oO.HISPj7KHQ7[oooo0oo.HISPj7KHQ7().ordinal()];
        if (i != 1) {
            eyd3oxazgv.Oooo0o(i != 2 ? i != 3 ? i != 4 ? i != 5 ? "other" : "restricted_content" : "not_folder" : "not_file" : "not_found");
            return;
        }
        eyd3oxazgv.Oooo0o0();
        OooO0Oo("malformed_path", eyd3oxazgv);
        eyd3oxazgv.OooO0O0("malformed_path");
        new C3852R7N8DF4OVS(C3848DxDJysLV5r.R7N8DF4OVS).BsUTWEAMAI(oooo0oo.g, eyd3oxazgv);
        eyd3oxazgv.OyIbF7L6XB();
    }

    public void OooO0o(OooO oooO, C4741eyd3OXAZgV eyd3oxazgv) {
        String str;
        int i = C3882OooO0oo.HISPj7KHQ7[oooO.HISPj7KHQ7().ordinal()];
        if (i == 1) {
            str = "not_found";
        } else if (i != 2) {
            str = i != 3 ? i != 4 ? i != 5 ? "other" : "too_large" : "not_closed" : "closed";
        } else {
            eyd3oxazgv.Oooo0o0();
            OooO0Oo("incorrect_offset", eyd3oxazgv);
            OooOO0 eyd3OXAZgV2 = oooO.g;
            eyd3oxazgv.OooO0O0("correct_offset");
            C3848DxDJysLV5r.BsUTWEAMAI.BsUTWEAMAI(Long.valueOf(eyd3OXAZgV2.HISPj7KHQ7), eyd3oxazgv);
            eyd3oxazgv.OyIbF7L6XB();
            return;
        }
        eyd3oxazgv.Oooo0o(str);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:21:0x006c, code lost:
        r4.OyIbF7L6XB();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:?, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:?, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:8:0x0020, code lost:
        r4.Oooo0o(r3);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void OooO0oO(oOOO0O0O.o0O0oO.C3884OooOOOo r3, oOOO0O0O.o0OoOoO.C4741eyd3OXAZgV r4) {
        /*
            r2 = this;
            int[] r0 = oOOO0O0O.o0O0oO.OooOOOO.HISPj7KHQ7
            com.dropbox.core.e.g.ax$b r1 = r3.HISPj7KHQ7()
            int r1 = r1.ordinal()
            r0 = r0[r1]
            switch(r0) {
                case 1: goto L_0x0053;
                case 2: goto L_0x0024;
                case 3: goto L_0x001e;
                case 4: goto L_0x001b;
                case 5: goto L_0x0018;
                case 6: goto L_0x0015;
                case 7: goto L_0x0012;
                default: goto L_0x000f;
            }
        L_0x000f:
            java.lang.String r3 = "other"
            goto L_0x0020
        L_0x0012:
            java.lang.String r3 = "too_many_write_operations"
            goto L_0x0020
        L_0x0015:
            java.lang.String r3 = "team_folder"
            goto L_0x0020
        L_0x0018:
            java.lang.String r3 = "disallowed_name"
            goto L_0x0020
        L_0x001b:
            java.lang.String r3 = "insufficient_space"
            goto L_0x0020
        L_0x001e:
            java.lang.String r3 = "no_write_permission"
        L_0x0020:
            r4.Oooo0o(r3)
            goto L_0x006f
        L_0x0024:
            r4.Oooo0o0()
            java.lang.String r0 = "conflict"
            r2.OooO0Oo(r0, r4)
            r4.OooO0O0(r0)
            com.dropbox.core.e.g.aw r3 = r3.i
            int[] r0 = oOOO0O0O.o0O0oO.OooOOO.HISPj7KHQ7
            int r3 = r3.ordinal()
            r3 = r0[r3]
            r0 = 1
            if (r3 == r0) goto L_0x004d
            r0 = 2
            if (r3 == r0) goto L_0x004a
            r0 = 3
            if (r3 == r0) goto L_0x0047
            java.lang.String r3 = "other"
            goto L_0x004f
        L_0x0047:
            java.lang.String r3 = "file_ancestor"
            goto L_0x004f
        L_0x004a:
            java.lang.String r3 = "folder"
            goto L_0x004f
        L_0x004d:
            java.lang.String r3 = "file"
        L_0x004f:
            r4.Oooo0o(r3)
            goto L_0x006c
        L_0x0053:
            r4.Oooo0o0()
            java.lang.String r0 = "malformed_path"
            r2.OooO0Oo(r0, r4)
            r4.OooO0O0(r0)
            oOOO0O0O.o0O0o0o.DxDJysLV5r r0 = oOOO0O0O.o0O0o0o.C3848DxDJysLV5r.R7N8DF4OVS
            oOOO0O0O.o0O0o0o.R7N8DF4OVS r1 = new oOOO0O0O.o0O0o0o.R7N8DF4OVS
            r1.<init>(r0)
            java.lang.String r3 = r3.h
            r1.BsUTWEAMAI(r3, r4)
        L_0x006c:
            r4.OyIbF7L6XB()
        L_0x006f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0O0oO.C3911R7N8DF4OVS.OooO0oO(oOOO0O0O.o0O0oO.OooOOOo, oOOO0O0O.o0OoOoO.eyd3OXAZgV):void");
    }

    public void OooO0oo(C3885OooOOo oooOOo, C4741eyd3OXAZgV eyd3oxazgv) {
        String str;
        int i = C3886OooOOo0.HISPj7KHQ7[oooOOo.HISPj7KHQ7().ordinal()];
        if (i == 1) {
            str = "add";
        } else if (i == 2) {
            str = "overwrite";
        } else if (i == 3) {
            eyd3oxazgv.Oooo0o0();
            OooO0Oo("update", eyd3oxazgv);
            eyd3oxazgv.OooO0O0("update");
            eyd3oxazgv.Oooo0o(oooOOo.d);
            eyd3oxazgv.OyIbF7L6XB();
            return;
        } else {
            throw new IllegalArgumentException("Unrecognized tag: " + oooOOo.HISPj7KHQ7());
        }
        eyd3oxazgv.Oooo0o(str);
    }

    public final Object cWbN6pumKk(C4736DxDJysLV5r dxDJysLV5r) {
        boolean z;
        String str;
        C3914cWbN6pumKk cwbn6pumkk;
        boolean z2;
        String str2;
        C3881OooO0oO oooO0oO;
        boolean z3;
        String str3;
        C3889OooOo0O oooOo0O;
        boolean z4;
        String str4;
        C3893OooOoOO oooOoOO;
        boolean z5;
        String str5;
        boolean z6;
        String str6;
        C3904Oooo0o0 oooo0o0;
        boolean z7;
        String str7;
        C3908OoooO00 ooooO00;
        switch (this.HISPj7KHQ7) {
            case 0:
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
                    if ("from_lookup".equals(str)) {
                        C3856eyd3OXAZgV.R7N8DF4OVS(dxDJysLV5r, "from_lookup");
                        cwbn6pumkk = C3914cWbN6pumKk.DxDJysLV5r(OooOOO0(dxDJysLV5r));
                    } else if ("from_write".equals(str)) {
                        C3856eyd3OXAZgV.R7N8DF4OVS(dxDJysLV5r, "from_write");
                        cwbn6pumkk = C3914cWbN6pumKk.eyd3OXAZgV(OooOO0O(dxDJysLV5r));
                    } else if ("to".equals(str)) {
                        C3856eyd3OXAZgV.R7N8DF4OVS(dxDJysLV5r, "to");
                        cwbn6pumkk = C3914cWbN6pumKk.R7N8DF4OVS(OooOO0O(dxDJysLV5r));
                    } else {
                        cwbn6pumkk = "cant_copy_shared_folder".equals(str) ? C3914cWbN6pumKk.HISPj7KHQ7 : "cant_nest_shared_folder".equals(str) ? C3914cWbN6pumKk.Wja3o2vx62 : "cant_move_folder_into_itself".equals(str) ? C3914cWbN6pumKk.eyd3OXAZgV : "too_many_files".equals(str) ? C3914cWbN6pumKk.DxDJysLV5r : "duplicated_or_nested_paths".equals(str) ? C3914cWbN6pumKk.BsUTWEAMAI : "cant_transfer_ownership".equals(str) ? C3914cWbN6pumKk.R7N8DF4OVS : "insufficient_quota".equals(str) ? C3914cWbN6pumKk.cWbN6pumKk : "internal_error".equals(str) ? C3914cWbN6pumKk.SJowARcXwM : C3914cWbN6pumKk.OyIbF7L6XB;
                    }
                    if (!z) {
                        C3856eyd3OXAZgV.OooO0OO(dxDJysLV5r);
                        C3856eyd3OXAZgV.OooO00o(dxDJysLV5r);
                    }
                    return cwbn6pumkk;
                }
                throw new JsonParseException(dxDJysLV5r, "Required field missing: .tag");
            case 1:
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
                    if ("lookup_failed".equals(str2)) {
                        C3856eyd3OXAZgV.R7N8DF4OVS(dxDJysLV5r, "lookup_failed");
                        oooO0oO = C3881OooO0oO.Wja3o2vx62(OooOO0(dxDJysLV5r));
                    } else if ("path".equals(str2)) {
                        C3856eyd3OXAZgV.R7N8DF4OVS(dxDJysLV5r, "path");
                        oooO0oO = C3881OooO0oO.eyd3OXAZgV(OooOO0O(dxDJysLV5r));
                    } else if ("properties_error".equals(str2)) {
                        C3856eyd3OXAZgV.R7N8DF4OVS(dxDJysLV5r, "properties_error");
                        oooO0oO = C3881OooO0oO.DxDJysLV5r(C3927eyd3OXAZgV.OooO0oo(dxDJysLV5r));
                    } else {
                        oooO0oO = "too_many_shared_folder_targets".equals(str2) ? C3881OooO0oO.HISPj7KHQ7 : "too_many_write_operations".equals(str2) ? C3881OooO0oO.Wja3o2vx62 : C3881OooO0oO.eyd3OXAZgV;
                    }
                    if (!z2) {
                        C3856eyd3OXAZgV.OooO0OO(dxDJysLV5r);
                        C3856eyd3OXAZgV.OooO00o(dxDJysLV5r);
                    }
                    return oooO0oO;
                }
                throw new JsonParseException(dxDJysLV5r, "Required field missing: .tag");
            case 2:
                return OooOO0(dxDJysLV5r);
            case 3:
                return OooOO0O(dxDJysLV5r);
            case 4:
                return OooOO0o(dxDJysLV5r);
            case 5:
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
                    if ("path_lookup".equals(str3)) {
                        C3856eyd3OXAZgV.R7N8DF4OVS(dxDJysLV5r, "path_lookup");
                        oooOo0O = C3889OooOo0O.eyd3OXAZgV(OooOOO0(dxDJysLV5r));
                    } else if ("path_write".equals(str3)) {
                        C3856eyd3OXAZgV.R7N8DF4OVS(dxDJysLV5r, "path_write");
                        oooOo0O = C3889OooOo0O.Wja3o2vx62(OooOO0O(dxDJysLV5r));
                    } else {
                        oooOo0O = "too_many_write_operations".equals(str3) ? C3889OooOo0O.HISPj7KHQ7 : "too_many_files".equals(str3) ? C3889OooOo0O.Wja3o2vx62 : C3889OooOo0O.eyd3OXAZgV;
                    }
                    if (!z3) {
                        C3856eyd3OXAZgV.OooO0OO(dxDJysLV5r);
                        C3856eyd3OXAZgV.OooO00o(dxDJysLV5r);
                    }
                    return oooOo0O;
                }
                throw new JsonParseException(dxDJysLV5r, "Required field missing: .tag");
            case 6:
                if (((C3961eyd3OXAZgV) dxDJysLV5r).o0000OO == JsonToken.VALUE_STRING) {
                    str4 = C3856eyd3OXAZgV.SJowARcXwM(dxDJysLV5r);
                    dxDJysLV5r.OyIbF7L6XB();
                    z4 = true;
                } else {
                    C3856eyd3OXAZgV.OyIbF7L6XB(dxDJysLV5r);
                    str4 = C3849HISPj7KHQ7.OooO0o0(dxDJysLV5r);
                    z4 = false;
                }
                if (str4 != null) {
                    if ("path".equals(str4)) {
                        C3856eyd3OXAZgV.R7N8DF4OVS(dxDJysLV5r, "path");
                        oooOoOO = C3893OooOoOO.Wja3o2vx62(OooOOO0(dxDJysLV5r));
                    } else {
                        oooOoOO = C3893OooOoOO.HISPj7KHQ7;
                    }
                    if (!z4) {
                        C3856eyd3OXAZgV.OooO0OO(dxDJysLV5r);
                        C3856eyd3OXAZgV.OooO00o(dxDJysLV5r);
                    }
                    return oooOoOO;
                }
                throw new JsonParseException(dxDJysLV5r, "Required field missing: .tag");
            case 7:
                if (((C3961eyd3OXAZgV) dxDJysLV5r).o0000OO == JsonToken.VALUE_STRING) {
                    str5 = C3856eyd3OXAZgV.SJowARcXwM(dxDJysLV5r);
                    dxDJysLV5r.OyIbF7L6XB();
                    z5 = true;
                } else {
                    C3856eyd3OXAZgV.OyIbF7L6XB(dxDJysLV5r);
                    str5 = C3849HISPj7KHQ7.OooO0o0(dxDJysLV5r);
                    z5 = false;
                }
                if (str5 == null) {
                    throw new JsonParseException(dxDJysLV5r, "Required field missing: .tag");
                } else if ("path".equals(str5)) {
                    C3856eyd3OXAZgV.R7N8DF4OVS(dxDJysLV5r, "path");
                    C3900Oooo00o Wja3o2vx622 = C3900Oooo00o.Wja3o2vx62(OooOOO0(dxDJysLV5r));
                    if (!z5) {
                        C3856eyd3OXAZgV.OooO0OO(dxDJysLV5r);
                        C3856eyd3OXAZgV.OooO00o(dxDJysLV5r);
                    }
                    return Wja3o2vx622;
                } else {
                    throw new JsonParseException(dxDJysLV5r, "Unknown tag: ".concat(str5));
                }
            case 8:
                if (((C3961eyd3OXAZgV) dxDJysLV5r).o0000OO == JsonToken.VALUE_STRING) {
                    str6 = C3856eyd3OXAZgV.SJowARcXwM(dxDJysLV5r);
                    dxDJysLV5r.OyIbF7L6XB();
                    z6 = true;
                } else {
                    C3856eyd3OXAZgV.OyIbF7L6XB(dxDJysLV5r);
                    str6 = C3849HISPj7KHQ7.OooO0o0(dxDJysLV5r);
                    z6 = false;
                }
                if (str6 != null) {
                    if ("path".equals(str6)) {
                        C3856eyd3OXAZgV.R7N8DF4OVS(dxDJysLV5r, "path");
                        oooo0o0 = C3904Oooo0o0.Wja3o2vx62(OooOOO0(dxDJysLV5r));
                    } else {
                        oooo0o0 = C3904Oooo0o0.HISPj7KHQ7;
                    }
                    if (!z6) {
                        C3856eyd3OXAZgV.OooO0OO(dxDJysLV5r);
                        C3856eyd3OXAZgV.OooO00o(dxDJysLV5r);
                    }
                    return oooo0o0;
                }
                throw new JsonParseException(dxDJysLV5r, "Required field missing: .tag");
            case 9:
                return OooOOO0(dxDJysLV5r);
            default:
                if (((C3961eyd3OXAZgV) dxDJysLV5r).o0000OO == JsonToken.VALUE_STRING) {
                    str7 = C3856eyd3OXAZgV.SJowARcXwM(dxDJysLV5r);
                    dxDJysLV5r.OyIbF7L6XB();
                    z7 = true;
                } else {
                    C3856eyd3OXAZgV.OyIbF7L6XB(dxDJysLV5r);
                    str7 = C3849HISPj7KHQ7.OooO0o0(dxDJysLV5r);
                    z7 = false;
                }
                if (str7 != null) {
                    if ("pending".equals(str7)) {
                        ooooO00 = C3908OoooO00.HISPj7KHQ7;
                    } else if (TtmlNode.TAG_METADATA.equals(str7)) {
                        C3856eyd3OXAZgV.R7N8DF4OVS(dxDJysLV5r, TtmlNode.TAG_METADATA);
                        ooooO00 = C3908OoooO00.Wja3o2vx62((C3907OoooO0) C3874HISPj7KHQ7.OooOOo0.cWbN6pumKk(dxDJysLV5r));
                    } else {
                        throw new JsonParseException(dxDJysLV5r, "Unknown tag: ".concat(str7));
                    }
                    if (!z7) {
                        C3856eyd3OXAZgV.OooO0OO(dxDJysLV5r);
                        C3856eyd3OXAZgV.OooO00o(dxDJysLV5r);
                    }
                    return ooooO00;
                }
                throw new JsonParseException(dxDJysLV5r, "Required field missing: .tag");
        }
    }
}
