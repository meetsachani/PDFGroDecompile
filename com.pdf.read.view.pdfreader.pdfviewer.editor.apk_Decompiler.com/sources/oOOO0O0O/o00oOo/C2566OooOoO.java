package oOOO0O0O.o00Ooo;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.o000O00.OooO0O0;
import oOOO0O0O.o000Ooo.C1481BsUTWEAMAI;
import oOOO0O0O.o000Ooo.C1490SJowARcXwM;
import oOOO0O0O.o000Ooo.C1491Wja3o2vx62;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o00Ooo.OooOoO  reason: case insensitive filesystem */
public final class C2566OooOoO implements OooO0O0 {
    private final long contentOffset;
    private final C1491Wja3o2vx62 density;
    private final Function2<C1490SJowARcXwM, C1490SJowARcXwM, Unit> onPositionCalculated;

    public C2566OooOoO(long j, C1491Wja3o2vx62 wja3o2vx62, Function2 function2) {
        this.contentOffset = j;
        this.density = wja3o2vx62;
        this.onPositionCalculated = function2;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v2, resolved type: java.lang.Integer} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v3, resolved type: java.lang.Integer} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v8, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r15v3, resolved type: java.lang.Number} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v5, resolved type: java.lang.Integer} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final long HISPj7KHQ7(oOOO0O0O.o000Ooo.C1490SJowARcXwM r10, long r11, androidx.compose.ui.unit.LayoutDirection r13, long r14) {
        /*
            r9 = this;
            java.lang.String r0 = "anchorBounds"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r10, r0)
            java.lang.String r0 = "layoutDirection"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r13, r0)
            oOOO0O0O.o000Ooo.Wja3o2vx62 r0 = r9.density
            float r1 = androidx.compose.material.C0314OooOo0o.R7N8DF4OVS()
            int r0 = r0.OooOo00(r1)
            oOOO0O0O.o000Ooo.Wja3o2vx62 r1 = r9.density
            long r2 = r9.contentOffset
            float r2 = oOOO0O0O.o000Ooo.C1481BsUTWEAMAI.Wja3o2vx62(r2)
            int r1 = r1.OooOo00(r2)
            oOOO0O0O.o000Ooo.Wja3o2vx62 r2 = r9.density
            long r3 = r9.contentOffset
            float r3 = oOOO0O0O.o000Ooo.C1481BsUTWEAMAI.eyd3OXAZgV(r3)
            int r2 = r2.OooOo00(r3)
            int r3 = r10.eyd3OXAZgV()
            int r3 = r3 + r1
            int r4 = r10.DxDJysLV5r()
            int r4 = r4 - r1
            r1 = 32
            long r5 = r14 >> r1
            int r5 = (int) r5
            int r4 = r4 - r5
            long r6 = r11 >> r1
            int r1 = (int) r6
            int r6 = r1 - r5
            androidx.compose.ui.unit.LayoutDirection r7 = androidx.compose.ui.unit.LayoutDirection.Ltr
            r8 = 0
            if (r13 != r7) goto L_0x0063
            java.lang.Integer r13 = java.lang.Integer.valueOf(r3)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r4)
            int r7 = r10.eyd3OXAZgV()
            if (r7 < 0) goto L_0x0055
            goto L_0x0056
        L_0x0055:
            r6 = r8
        L_0x0056:
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            java.lang.Integer[] r13 = new java.lang.Integer[]{r13, r3, r6}
            oOOO0O0O.oO0oOOoo.OooO00o r13 = oOOO0O0O.oO0oOOoo.C8313OooO0Oo.OooO00o(r13)
            goto L_0x007e
        L_0x0063:
            java.lang.Integer r13 = java.lang.Integer.valueOf(r4)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            int r7 = r10.DxDJysLV5r()
            if (r7 > r1) goto L_0x0072
            r6 = r8
        L_0x0072:
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            java.lang.Integer[] r13 = new java.lang.Integer[]{r13, r3, r6}
            oOOO0O0O.oO0oOOoo.OooO00o r13 = oOOO0O0O.oO0oOOoo.C8313OooO0Oo.OooO00o(r13)
        L_0x007e:
            java.util.Iterator r13 = r13.iterator()
        L_0x0082:
            boolean r3 = r13.hasNext()
            r6 = 0
            if (r3 == 0) goto L_0x009a
            java.lang.Object r3 = r13.next()
            r7 = r3
            java.lang.Number r7 = (java.lang.Number) r7
            int r7 = r7.intValue()
            if (r7 < 0) goto L_0x0082
            int r7 = r7 + r5
            if (r7 > r1) goto L_0x0082
            goto L_0x009b
        L_0x009a:
            r3 = r6
        L_0x009b:
            java.lang.Integer r3 = (java.lang.Integer) r3
            if (r3 == 0) goto L_0x00a3
            int r4 = r3.intValue()
        L_0x00a3:
            int r13 = r10.HISPj7KHQ7()
            int r13 = r13 + r2
            int r13 = java.lang.Math.max(r13, r0)
            int r1 = r10.BsUTWEAMAI()
            int r1 = r1 - r2
            r2 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r14 = r14 & r2
            int r14 = (int) r14
            int r1 = r1 - r14
            int r15 = r10.BsUTWEAMAI()
            int r7 = r14 / 2
            int r15 = r15 - r7
            long r11 = r11 & r2
            int r11 = (int) r11
            int r12 = r11 - r14
            int r12 = r12 - r0
            java.lang.Integer r13 = java.lang.Integer.valueOf(r13)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r1)
            java.lang.Integer r15 = java.lang.Integer.valueOf(r15)
            java.lang.Integer r12 = java.lang.Integer.valueOf(r12)
            java.lang.Integer[] r12 = new java.lang.Integer[]{r13, r2, r15, r12}
            oOOO0O0O.oO0oOOoo.OooO00o r12 = oOOO0O0O.oO0oOOoo.C8313OooO0Oo.OooO00o(r12)
            java.util.Iterator r12 = r12.iterator()
        L_0x00e1:
            boolean r13 = r12.hasNext()
            if (r13 == 0) goto L_0x00fa
            java.lang.Object r13 = r12.next()
            r15 = r13
            java.lang.Number r15 = (java.lang.Number) r15
            int r15 = r15.intValue()
            if (r15 < r0) goto L_0x00e1
            int r15 = r15 + r14
            int r2 = r11 - r0
            if (r15 > r2) goto L_0x00e1
            r6 = r13
        L_0x00fa:
            java.lang.Integer r6 = (java.lang.Integer) r6
            if (r6 == 0) goto L_0x0102
            int r1 = r6.intValue()
        L_0x0102:
            kotlin.jvm.functions.Function2<oOOO0O0O.o000Ooo.SJowARcXwM, oOOO0O0O.o000Ooo.SJowARcXwM, kotlin.Unit> r11 = r9.onPositionCalculated
            oOOO0O0O.o000Ooo.SJowARcXwM r12 = new oOOO0O0O.o000Ooo.SJowARcXwM
            int r5 = r5 + r4
            int r14 = r14 + r1
            r12.<init>(r4, r1, r5, r14)
            r11.invoke(r10, r12)
            long r10 = oOOO0O0O.oOOO0OO0.Wja3o2vx62.HISPj7KHQ7(r4, r1)
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o00Ooo.C2566OooOoO.HISPj7KHQ7(oOOO0O0O.o000Ooo.SJowARcXwM, long, androidx.compose.ui.unit.LayoutDirection, long):long");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2566OooOoO)) {
            return false;
        }
        C2566OooOoO oooOoO = (C2566OooOoO) obj;
        long j = this.contentOffset;
        long j2 = oooOoO.contentOffset;
        int i = C1481BsUTWEAMAI.HISPj7KHQ7;
        return j == j2 && C8255OooO0o0.OooO0o(this.density, oooOoO.density) && C8255OooO0o0.OooO0o(this.onPositionCalculated, oooOoO.onPositionCalculated);
    }

    public final int hashCode() {
        long j = this.contentOffset;
        int i = C1481BsUTWEAMAI.HISPj7KHQ7;
        int hashCode = this.density.hashCode();
        return this.onPositionCalculated.hashCode() + ((hashCode + (Long.hashCode(j) * 31)) * 31);
    }

    public final String toString() {
        return "DropdownMenuPositionProvider(contentOffset=" + C1481BsUTWEAMAI.DxDJysLV5r(this.contentOffset) + ", density=" + this.density + ", onPositionCalculated=" + this.onPositionCalculated + ')';
    }
}
