package oOOO0O0O.o0O0oO;

import java.util.Arrays;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;
import oOOO0O0O.o00O0O.SJowARcXwM;
import oOOO0O0O.o0O0oO0O.C3922OyIbF7L6XB;

/* renamed from: oOOO0O0O.o0O0oO.Wja3o2vx62  reason: case insensitive filesystem */
public final class C3913Wja3o2vx62 {
    public final boolean BsUTWEAMAI;
    public final Date DxDJysLV5r;
    public final String HISPj7KHQ7;
    public final List R7N8DF4OVS;
    public final C3885OooOOo Wja3o2vx62;
    public final boolean cWbN6pumKk;
    public final boolean eyd3OXAZgV;

    public C3913Wja3o2vx62(String str, C3885OooOOo oooOOo, boolean z, Date date, boolean z2, List list, boolean z3) {
        if (str == null) {
            throw new IllegalArgumentException("Required value for 'path' is null");
        } else if (Pattern.matches("(/(.|[\\r\\n])*)|(ns:[0-9]+(/.*)?)|(id:.*)", str)) {
            this.HISPj7KHQ7 = str;
            if (oooOOo != null) {
                this.Wja3o2vx62 = oooOOo;
                this.eyd3OXAZgV = z;
                this.DxDJysLV5r = SJowARcXwM.cWbN6pumKk(date);
                this.BsUTWEAMAI = z2;
                if (list != null) {
                    Iterator it2 = list.iterator();
                    while (it2.hasNext()) {
                        if (((C3922OyIbF7L6XB) it2.next()) == null) {
                            throw new IllegalArgumentException("An item in list 'propertyGroups' is null");
                        }
                    }
                }
                this.R7N8DF4OVS = list;
                this.cWbN6pumKk = z3;
                return;
            }
            throw new IllegalArgumentException("Required value for 'mode' is null");
        } else {
            throw new IllegalArgumentException("String 'path' does not match pattern");
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0022, code lost:
        r2 = r4.Wja3o2vx62;
        r3 = r5.Wja3o2vx62;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x0034, code lost:
        r2 = r4.DxDJysLV5r;
        r3 = r5.DxDJysLV5r;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x0048, code lost:
        r2 = r4.R7N8DF4OVS;
        r3 = r5.R7N8DF4OVS;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean equals(java.lang.Object r5) {
        /*
            r4 = this;
            r0 = 1
            if (r5 != r4) goto L_0x0004
            return r0
        L_0x0004:
            r1 = 0
            if (r5 != 0) goto L_0x0008
            return r1
        L_0x0008:
            java.lang.Class r2 = r5.getClass()
            java.lang.Class<oOOO0O0O.o0O0oO.Wja3o2vx62> r3 = oOOO0O0O.o0O0oO.C3913Wja3o2vx62.class
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto L_0x005f
            oOOO0O0O.o0O0oO.Wja3o2vx62 r5 = (oOOO0O0O.o0O0oO.C3913Wja3o2vx62) r5
            java.lang.String r2 = r4.HISPj7KHQ7
            java.lang.String r3 = r5.HISPj7KHQ7
            if (r2 == r3) goto L_0x0022
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto L_0x005d
        L_0x0022:
            oOOO0O0O.o0O0oO.OooOOo r2 = r4.Wja3o2vx62
            oOOO0O0O.o0O0oO.OooOOo r3 = r5.Wja3o2vx62
            if (r2 == r3) goto L_0x002e
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto L_0x005d
        L_0x002e:
            boolean r2 = r4.eyd3OXAZgV
            boolean r3 = r5.eyd3OXAZgV
            if (r2 != r3) goto L_0x005d
            java.util.Date r2 = r4.DxDJysLV5r
            java.util.Date r3 = r5.DxDJysLV5r
            if (r2 == r3) goto L_0x0042
            if (r2 == 0) goto L_0x005d
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto L_0x005d
        L_0x0042:
            boolean r2 = r4.BsUTWEAMAI
            boolean r3 = r5.BsUTWEAMAI
            if (r2 != r3) goto L_0x005d
            java.util.List r2 = r4.R7N8DF4OVS
            java.util.List r3 = r5.R7N8DF4OVS
            if (r2 == r3) goto L_0x0056
            if (r2 == 0) goto L_0x005d
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto L_0x005d
        L_0x0056:
            boolean r2 = r4.cWbN6pumKk
            boolean r5 = r5.cWbN6pumKk
            if (r2 != r5) goto L_0x005d
            goto L_0x005e
        L_0x005d:
            r0 = r1
        L_0x005e:
            return r0
        L_0x005f:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0O0oO.C3913Wja3o2vx62.equals(java.lang.Object):boolean");
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.HISPj7KHQ7, this.Wja3o2vx62, Boolean.valueOf(this.eyd3OXAZgV), this.DxDJysLV5r, Boolean.valueOf(this.BsUTWEAMAI), this.R7N8DF4OVS, Boolean.valueOf(this.cWbN6pumKk)});
    }

    public final String toString() {
        return C3874HISPj7KHQ7.Wja3o2vx62.eyd3OXAZgV(this, false);
    }
}
