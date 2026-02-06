package androidx.compose.animation;

import java.util.List;
import oOOO0O0O.OoooOoo.C0803DxDJysLV5r;
import oOOO0O0O.o0000OO.C1179OooOOOo;
import oOOO0O0O.o0000OO.OooOOO0;
import oOOO0O0O.oO0oO0.OooOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOOoo.C8313OooO0Oo;

public final class Wja3o2vx62 implements OooOOO0 {
    private final C0803DxDJysLV5r rootScope;

    public Wja3o2vx62(C0803DxDJysLV5r dxDJysLV5r) {
        this.rootScope = dxDJysLV5r;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v0, resolved type: oOOO0O0O.o0000OO.OooOoO[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v0, resolved type: java.lang.Object[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v6, resolved type: oOOO0O0O.OoooOoo.eyd3OXAZgV} */
    /* JADX WARNING: type inference failed for: r6v0 */
    /* JADX WARNING: type inference failed for: r12v1, types: [oOOO0O0O.o0000OO.OooOoO] */
    /* JADX WARNING: type inference failed for: r6v1, types: [oOOO0O0O.o0000OO.OooOoO] */
    /* JADX WARNING: type inference failed for: r6v2, types: [oOOO0O0O.o0000OO.OooOoO] */
    /* JADX WARNING: type inference failed for: r6v3 */
    /* JADX WARNING: type inference failed for: r14v0, types: [oOOO0O0O.o0000OO.OooOoO] */
    /* JADX WARNING: type inference failed for: r6v4 */
    /* JADX WARNING: type inference failed for: r6v5 */
    /* JADX WARNING: type inference failed for: r12v5, types: [oOOO0O0O.o0000OO.OooOoO] */
    /* JADX WARNING: type inference failed for: r12v6 */
    /* JADX WARNING: type inference failed for: r4v5, types: [oOOO0O0O.o0000OO.OooOoO] */
    /* JADX WARNING: type inference failed for: r12v7 */
    /* JADX WARNING: type inference failed for: r12v8 */
    /* JADX WARNING: type inference failed for: r12v9 */
    /* JADX WARNING: type inference failed for: r6v10 */
    /* JADX WARNING: type inference failed for: r6v11 */
    /* JADX WARNING: type inference failed for: r6v12 */
    /* JADX WARNING: type inference failed for: r12v10 */
    /* JADX WARNING: type inference failed for: r12v11 */
    /* JADX WARNING: type inference failed for: r12v12 */
    /* JADX WARNING: type inference failed for: r6v13 */
    /* JADX WARNING: Failed to insert additional move for type inference */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Unknown variable types count: 2 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final oOOO0O0O.o0000OO.OooOOO BsUTWEAMAI(oOOO0O0O.o0000OO.C1179OooOOOo r11, java.util.List r12, long r13) {
        /*
            r10 = this;
            java.lang.String r0 = "$this$measure"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r11, r0)
            int r0 = r12.size()
            oOOO0O0O.o0000OO.OooOoO[] r1 = new oOOO0O0O.o0000OO.C1186OooOoO[r0]
            int r2 = r12.size()
            r3 = 0
            r4 = r3
        L_0x0011:
            r5 = 1
            r6 = 0
            if (r4 >= r2) goto L_0x0037
            java.lang.Object r7 = r12.get(r4)
            oOOO0O0O.o0000OO.OooOO0o r7 = (oOOO0O0O.o0000OO.C1178OooOO0o) r7
            java.lang.Object r8 = r7.Wja3o2vx62()
            boolean r9 = r8 instanceof oOOO0O0O.OoooOoo.C0830eyd3OXAZgV
            if (r9 == 0) goto L_0x0026
            r6 = r8
            oOOO0O0O.OoooOoo.eyd3OXAZgV r6 = (oOOO0O0O.OoooOoo.C0830eyd3OXAZgV) r6
        L_0x0026:
            if (r6 == 0) goto L_0x0034
            boolean r6 = r6.R7N8DF4OVS()
            if (r6 != r5) goto L_0x0034
            oOOO0O0O.o0000OO.OooOoO r5 = r7.cWbN6pumKk(r13)
            r1[r4] = r5
        L_0x0034:
            int r4 = r4 + 1
            goto L_0x0011
        L_0x0037:
            int r2 = r12.size()
            r4 = r3
        L_0x003c:
            if (r4 >= r2) goto L_0x0051
            java.lang.Object r7 = r12.get(r4)
            oOOO0O0O.o0000OO.OooOO0o r7 = (oOOO0O0O.o0000OO.C1178OooOO0o) r7
            r8 = r1[r4]
            if (r8 != 0) goto L_0x004e
            oOOO0O0O.o0000OO.OooOoO r7 = r7.cWbN6pumKk(r13)
            r1[r4] = r7
        L_0x004e:
            int r4 = r4 + 1
            goto L_0x003c
        L_0x0051:
            if (r0 != 0) goto L_0x0055
            r12 = r6
            goto L_0x007a
        L_0x0055:
            r12 = r1[r3]
            int r13 = r0 + -1
            if (r13 != 0) goto L_0x005c
            goto L_0x007a
        L_0x005c:
            if (r12 == 0) goto L_0x0063
            int r14 = r12.OooOoOO()
            goto L_0x0064
        L_0x0063:
            r14 = r3
        L_0x0064:
            if (r5 > r13) goto L_0x007a
            r2 = r5
        L_0x0067:
            r4 = r1[r2]
            if (r4 == 0) goto L_0x0070
            int r7 = r4.OooOoOO()
            goto L_0x0071
        L_0x0070:
            r7 = r3
        L_0x0071:
            if (r14 >= r7) goto L_0x0075
            r12 = r4
            r14 = r7
        L_0x0075:
            if (r2 == r13) goto L_0x007a
            int r2 = r2 + 1
            goto L_0x0067
        L_0x007a:
            if (r12 == 0) goto L_0x0081
            int r12 = r12.OooOoOO()
            goto L_0x0082
        L_0x0081:
            r12 = r3
        L_0x0082:
            if (r0 != 0) goto L_0x0085
            goto L_0x00a8
        L_0x0085:
            r6 = r1[r3]
            int r0 = r0 - r5
            if (r0 != 0) goto L_0x008b
            goto L_0x00a8
        L_0x008b:
            if (r6 == 0) goto L_0x0092
            int r13 = r6.OooO0oO()
            goto L_0x0093
        L_0x0092:
            r13 = r3
        L_0x0093:
            if (r5 > r0) goto L_0x00a8
        L_0x0095:
            r14 = r1[r5]
            if (r14 == 0) goto L_0x009e
            int r2 = r14.OooO0oO()
            goto L_0x009f
        L_0x009e:
            r2 = r3
        L_0x009f:
            if (r13 >= r2) goto L_0x00a3
            r6 = r14
            r13 = r2
        L_0x00a3:
            if (r5 == r0) goto L_0x00a8
            int r5 = r5 + 1
            goto L_0x0095
        L_0x00a8:
            if (r6 == 0) goto L_0x00ae
            int r3 = r6.OooO0oO()
        L_0x00ae:
            oOOO0O0O.OoooOoo.DxDJysLV5r r13 = r10.rootScope
            long r4 = oOOO0O0O.oOOoOoOO.C9591OooOO0o.eyd3OXAZgV(r12, r3)
            r13.OooO0Oo(r4)
            androidx.compose.animation.AnimatedContentMeasurePolicy$measure$3 r13 = new androidx.compose.animation.AnimatedContentMeasurePolicy$measure$3
            r13.<init>(r1, r10, r12, r3)
            oOOO0O0O.o0000OO.OooOOO r11 = r11.OooOooo(r12, r3, kotlin.collections.HISPj7KHQ7.BsUTWEAMAI(), r13)
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.animation.Wja3o2vx62.BsUTWEAMAI(oOOO0O0O.o0000OO.OooOOOo, java.util.List, long):oOOO0O0O.o0000OO.OooOOO");
    }

    public final int DxDJysLV5r(C1179OooOOOo oooOOOo, List list, int i) {
        C8255OooO0o0.OooOOO0(oooOOOo, "<this>");
        Integer num = (Integer) C8313OooO0Oo.OyIbF7L6XB(C8313OooO0Oo.cWbN6pumKk(OooOO0.o000000(list), new AnimatedContentMeasurePolicy$maxIntrinsicWidth$1(i)));
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    public final int HISPj7KHQ7(C1179OooOOOo oooOOOo, List list, int i) {
        C8255OooO0o0.OooOOO0(oooOOOo, "<this>");
        Integer num = (Integer) C8313OooO0Oo.OyIbF7L6XB(C8313OooO0Oo.cWbN6pumKk(OooOO0.o000000(list), new AnimatedContentMeasurePolicy$minIntrinsicWidth$1(i)));
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    public final C0803DxDJysLV5r R7N8DF4OVS() {
        return this.rootScope;
    }

    public final int Wja3o2vx62(C1179OooOOOo oooOOOo, List list, int i) {
        C8255OooO0o0.OooOOO0(oooOOOo, "<this>");
        Integer num = (Integer) C8313OooO0Oo.OyIbF7L6XB(C8313OooO0Oo.cWbN6pumKk(OooOO0.o000000(list), new AnimatedContentMeasurePolicy$minIntrinsicHeight$1(i)));
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    public final int eyd3OXAZgV(C1179OooOOOo oooOOOo, List list, int i) {
        C8255OooO0o0.OooOOO0(oooOOOo, "<this>");
        Integer num = (Integer) C8313OooO0Oo.OyIbF7L6XB(C8313OooO0Oo.cWbN6pumKk(OooOO0.o000000(list), new AnimatedContentMeasurePolicy$maxIntrinsicHeight$1(i)));
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }
}
