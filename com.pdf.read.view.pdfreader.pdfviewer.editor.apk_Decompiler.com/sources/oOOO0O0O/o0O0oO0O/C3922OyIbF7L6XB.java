package oOOO0O0O.o0O0oO0O;

import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;

/* renamed from: oOOO0O0O.o0O0oO0O.OyIbF7L6XB  reason: case insensitive filesystem */
public final class C3922OyIbF7L6XB {
    public final String HISPj7KHQ7;
    public final List Wja3o2vx62;

    public C3922OyIbF7L6XB(String str, List list) {
        if (str.length() < 1) {
            throw new IllegalArgumentException("String 'templateId' is shorter than 1");
        } else if (Pattern.matches("(/|ptid:).*", str)) {
            this.HISPj7KHQ7 = str;
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                if (((C3924SJowARcXwM) it2.next()) == null) {
                    throw new IllegalArgumentException("An item in list 'fields' is null");
                }
            }
            this.Wja3o2vx62 = list;
        } else {
            throw new IllegalArgumentException("String 'templateId' does not match pattern");
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0022, code lost:
        r2 = r4.Wja3o2vx62;
        r5 = r5.Wja3o2vx62;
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
            java.lang.Class<oOOO0O0O.o0O0oO0O.OyIbF7L6XB> r3 = oOOO0O0O.o0O0oO0O.C3922OyIbF7L6XB.class
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto L_0x0031
            oOOO0O0O.o0O0oO0O.OyIbF7L6XB r5 = (oOOO0O0O.o0O0oO0O.C3922OyIbF7L6XB) r5
            java.lang.String r2 = r4.HISPj7KHQ7
            java.lang.String r3 = r5.HISPj7KHQ7
            if (r2 == r3) goto L_0x0022
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto L_0x002f
        L_0x0022:
            java.util.List r2 = r4.Wja3o2vx62
            java.util.List r5 = r5.Wja3o2vx62
            if (r2 == r5) goto L_0x0030
            boolean r5 = r2.equals(r5)
            if (r5 == 0) goto L_0x002f
            goto L_0x0030
        L_0x002f:
            r0 = r1
        L_0x0030:
            return r0
        L_0x0031:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0O0oO0O.C3922OyIbF7L6XB.equals(java.lang.Object):boolean");
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.HISPj7KHQ7, this.Wja3o2vx62});
    }

    public final String toString() {
        return C3926cWbN6pumKk.eyd3OXAZgV.eyd3OXAZgV(this, false);
    }
}
