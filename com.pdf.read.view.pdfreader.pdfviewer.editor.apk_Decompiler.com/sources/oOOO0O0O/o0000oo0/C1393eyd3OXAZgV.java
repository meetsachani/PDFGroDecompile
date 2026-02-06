package oOOO0O0O.o0000oo0;

import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7;

/* renamed from: oOOO0O0O.o0000oo0.eyd3OXAZgV  reason: case insensitive filesystem */
public final class C1393eyd3OXAZgV implements C1368DxDJysLV5r {
    private final int lengthAfterCursor;
    private final int lengthBeforeCursor;

    public C1393eyd3OXAZgV(int i, int i2) {
        this.lengthBeforeCursor = i;
        this.lengthAfterCursor = i2;
        if (i < 0 || i2 < 0) {
            throw new IllegalArgumentException(C5436HISPj7KHQ7.BsUTWEAMAI(i, i2, "Expected lengthBeforeCursor and lengthAfterCursor to be non-negative, were ", " and ", " respectively.").toString());
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x003e A[LOOP:0: B:1:0x000a->B:12:0x003e, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x0082 A[LOOP:1: B:14:0x0044->B:25:0x0082, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x0041 A[EDGE_INSN: B:29:0x0041->B:13:0x0041 ?: BREAK  , SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x0085 A[EDGE_INSN: B:30:0x0085->B:26:0x0085 ?: BREAK  , SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void HISPj7KHQ7(oOOO0O0O.o0000oo0.C1389R7N8DF4OVS r8) {
        /*
            r7 = this;
            java.lang.String r0 = "buffer"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r8, r0)
            int r0 = r7.lengthBeforeCursor
            r1 = 0
            r2 = r1
            r3 = r2
        L_0x000a:
            if (r2 >= r0) goto L_0x0041
            int r4 = r3 + 1
            int r5 = r8.OooO0O0()
            if (r5 <= r4) goto L_0x0037
            int r5 = r8.OooO0O0()
            int r5 = r5 - r4
            int r5 = r5 + -1
            char r5 = r8.eyd3OXAZgV(r5)
            int r6 = r8.OooO0O0()
            int r6 = r6 - r4
            char r6 = r8.eyd3OXAZgV(r6)
            boolean r5 = java.lang.Character.isHighSurrogate(r5)
            if (r5 == 0) goto L_0x0037
            boolean r5 = java.lang.Character.isLowSurrogate(r6)
            if (r5 == 0) goto L_0x0037
            int r3 = r3 + 2
            goto L_0x0038
        L_0x0037:
            r3 = r4
        L_0x0038:
            int r4 = r8.OooO0O0()
            if (r3 == r4) goto L_0x0041
            int r2 = r2 + 1
            goto L_0x000a
        L_0x0041:
            int r0 = r7.lengthAfterCursor
            r2 = r1
        L_0x0044:
            if (r1 >= r0) goto L_0x0085
            int r4 = r2 + 1
            int r5 = r8.OooO00o()
            int r5 = r5 + r4
            int r6 = r8.SJowARcXwM()
            if (r5 >= r6) goto L_0x0076
            int r5 = r8.OooO00o()
            int r5 = r5 + r4
            int r5 = r5 + -1
            char r5 = r8.eyd3OXAZgV(r5)
            int r6 = r8.OooO00o()
            int r6 = r6 + r4
            char r6 = r8.eyd3OXAZgV(r6)
            boolean r5 = java.lang.Character.isHighSurrogate(r5)
            if (r5 == 0) goto L_0x0076
            boolean r5 = java.lang.Character.isLowSurrogate(r6)
            if (r5 == 0) goto L_0x0076
            int r2 = r2 + 2
            goto L_0x0077
        L_0x0076:
            r2 = r4
        L_0x0077:
            int r4 = r8.OooO00o()
            int r4 = r4 + r2
            int r5 = r8.SJowARcXwM()
            if (r4 == r5) goto L_0x0085
            int r1 = r1 + 1
            goto L_0x0044
        L_0x0085:
            int r0 = r8.OooO00o()
            int r1 = r8.OooO00o()
            int r1 = r1 + r2
            r8.Wja3o2vx62(r0, r1)
            int r0 = r8.OooO0O0()
            int r0 = r0 - r3
            int r1 = r8.OooO0O0()
            r8.Wja3o2vx62(r0, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0000oo0.C1393eyd3OXAZgV.HISPj7KHQ7(oOOO0O0O.o0000oo0.R7N8DF4OVS):void");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1393eyd3OXAZgV)) {
            return false;
        }
        C1393eyd3OXAZgV eyd3oxazgv = (C1393eyd3OXAZgV) obj;
        return this.lengthBeforeCursor == eyd3oxazgv.lengthBeforeCursor && this.lengthAfterCursor == eyd3oxazgv.lengthAfterCursor;
    }

    public final int hashCode() {
        return (this.lengthBeforeCursor * 31) + this.lengthAfterCursor;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DeleteSurroundingTextInCodePointsCommand(lengthBeforeCursor=");
        sb.append(this.lengthBeforeCursor);
        sb.append(", lengthAfterCursor=");
        return C2371HISPj7KHQ7.OooO0Oo(sb, this.lengthAfterCursor, ')');
    }
}
