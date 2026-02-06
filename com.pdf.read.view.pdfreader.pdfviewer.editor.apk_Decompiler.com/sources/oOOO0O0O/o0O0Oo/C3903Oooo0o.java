package oOOO0O0O.o0O0oO;

import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* renamed from: oOOO0O0O.o0O0oO.Oooo0o  reason: case insensitive filesystem */
public final class C3903Oooo0o {
    public final List HISPj7KHQ7;
    public final String Wja3o2vx62;
    public final boolean eyd3OXAZgV;

    public C3903Oooo0o(String str, List list, boolean z) {
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            if (((C3909OoooO0O) it2.next()) == null) {
                throw new IllegalArgumentException("An item in list 'entries' is null");
            }
        }
        this.HISPj7KHQ7 = list;
        if (str.length() >= 1) {
            this.Wja3o2vx62 = str;
            this.eyd3OXAZgV = z;
            return;
        }
        throw new IllegalArgumentException("String 'cursor' is shorter than 1");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0022, code lost:
        r2 = r4.Wja3o2vx62;
        r3 = r5.Wja3o2vx62;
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
            java.lang.Class<oOOO0O0O.o0O0oO.Oooo0o> r3 = oOOO0O0O.o0O0oO.C3903Oooo0o.class
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto L_0x0037
            oOOO0O0O.o0O0oO.Oooo0o r5 = (oOOO0O0O.o0O0oO.C3903Oooo0o) r5
            java.util.List r2 = r4.HISPj7KHQ7
            java.util.List r3 = r5.HISPj7KHQ7
            if (r2 == r3) goto L_0x0022
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto L_0x0035
        L_0x0022:
            java.lang.String r2 = r4.Wja3o2vx62
            java.lang.String r3 = r5.Wja3o2vx62
            if (r2 == r3) goto L_0x002e
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto L_0x0035
        L_0x002e:
            boolean r2 = r4.eyd3OXAZgV
            boolean r5 = r5.eyd3OXAZgV
            if (r2 != r5) goto L_0x0035
            goto L_0x0036
        L_0x0035:
            r0 = r1
        L_0x0036:
            return r0
        L_0x0037:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0O0oO.C3903Oooo0o.equals(java.lang.Object):boolean");
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.HISPj7KHQ7, this.Wja3o2vx62, Boolean.valueOf(this.eyd3OXAZgV)});
    }

    public final String toString() {
        return C3874HISPj7KHQ7.OooOOOo.eyd3OXAZgV(this, false);
    }
}
