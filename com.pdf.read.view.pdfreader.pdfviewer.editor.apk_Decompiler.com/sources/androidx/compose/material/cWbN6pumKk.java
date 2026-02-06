package androidx.compose.material;

import oOOO0O0O.o000Ooo.C1485OooO0O0;

public abstract class cWbN6pumKk {
    /* access modifiers changed from: private */
    public static final long BadgeContentFontSize = C1485OooO0O0.eyd3OXAZgV(10);
    private static final float BadgeHorizontalOffset;
    private static final float BadgeRadius;
    private static final float BadgeWithContentHorizontalOffset = (-((float) 6));
    private static final float BadgeWithContentHorizontalPadding;
    private static final float BadgeWithContentRadius = ((float) 8);
    public static final /* synthetic */ int HISPj7KHQ7 = 0;

    static {
        float f = (float) 4;
        BadgeRadius = f;
        BadgeWithContentHorizontalPadding = f;
        BadgeHorizontalOffset = -f;
    }

    public static final float BsUTWEAMAI() {
        return BadgeWithContentHorizontalOffset;
    }

    public static final float DxDJysLV5r() {
        return BadgeRadius;
    }

    /* JADX WARNING: Removed duplicated region for block: B:48:0x0089  */
    /* JADX WARNING: Removed duplicated region for block: B:50:0x0092  */
    /* JADX WARNING: Removed duplicated region for block: B:88:0x01ba  */
    /* JADX WARNING: Removed duplicated region for block: B:92:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final void HISPj7KHQ7(oOOO0O0O.o000000o.OooO0O0 r16, long r17, long r19, kotlin.jvm.functions.Function3 r21, oOOO0O0O.o00oO0o.C3061cWbN6pumKk r22, int r23, int r24) {
        /*
            r7 = r23
            r0 = r22
            androidx.compose.runtime.DxDJysLV5r r0 = (androidx.compose.runtime.DxDJysLV5r) r0
            r1 = 1133484502(0x438f99d6, float:287.20184)
            r0.o0ooOOo(r1)
            r1 = r24 & 1
            r2 = 2
            if (r1 == 0) goto L_0x0017
            r3 = r7 | 6
            r4 = r3
            r3 = r16
            goto L_0x002b
        L_0x0017:
            r3 = r7 & 14
            if (r3 != 0) goto L_0x0028
            r3 = r16
            boolean r4 = r0.OooO0oO(r3)
            if (r4 == 0) goto L_0x0025
            r4 = 4
            goto L_0x0026
        L_0x0025:
            r4 = r2
        L_0x0026:
            r4 = r4 | r7
            goto L_0x002b
        L_0x0028:
            r3 = r16
            r4 = r7
        L_0x002b:
            r5 = r7 & 112(0x70, float:1.57E-43)
            if (r5 != 0) goto L_0x0044
            r5 = r24 & 2
            if (r5 != 0) goto L_0x003e
            r5 = r17
            boolean r8 = r0.OooO0o(r5)
            if (r8 == 0) goto L_0x0040
            r8 = 32
            goto L_0x0042
        L_0x003e:
            r5 = r17
        L_0x0040:
            r8 = 16
        L_0x0042:
            r4 = r4 | r8
            goto L_0x0046
        L_0x0044:
            r5 = r17
        L_0x0046:
            r8 = r7 & 896(0x380, float:1.256E-42)
            if (r8 != 0) goto L_0x005f
            r8 = r24 & 4
            if (r8 != 0) goto L_0x0059
            r8 = r19
            boolean r10 = r0.OooO0o(r8)
            if (r10 == 0) goto L_0x005b
            r10 = 256(0x100, float:3.59E-43)
            goto L_0x005d
        L_0x0059:
            r8 = r19
        L_0x005b:
            r10 = 128(0x80, float:1.794E-43)
        L_0x005d:
            r4 = r4 | r10
            goto L_0x0061
        L_0x005f:
            r8 = r19
        L_0x0061:
            r10 = r24 & 8
            if (r10 == 0) goto L_0x006a
            r4 = r4 | 3072(0xc00, float:4.305E-42)
        L_0x0067:
            r11 = r21
            goto L_0x007c
        L_0x006a:
            r11 = r7 & 7168(0x1c00, float:1.0045E-41)
            if (r11 != 0) goto L_0x0067
            r11 = r21
            boolean r12 = r0.OooO0oO(r11)
            if (r12 == 0) goto L_0x0079
            r12 = 2048(0x800, float:2.87E-42)
            goto L_0x007b
        L_0x0079:
            r12 = 1024(0x400, float:1.435E-42)
        L_0x007b:
            r4 = r4 | r12
        L_0x007c:
            r12 = r4 & 5851(0x16db, float:8.199E-42)
            r13 = 1170(0x492, float:1.64E-42)
            if (r12 != r13) goto L_0x0092
            boolean r12 = r0.OoooO0()
            if (r12 != 0) goto L_0x0089
            goto L_0x0092
        L_0x0089:
            r0.o0OoOo0()
            r1 = r3
        L_0x008d:
            r2 = r5
            r4 = r8
            r6 = r11
            goto L_0x01b3
        L_0x0092:
            r0.o00O0O()
            r12 = r7 & 1
            if (r12 == 0) goto L_0x00b1
            boolean r12 = r0.Oooo0oO()
            if (r12 == 0) goto L_0x00a0
            goto L_0x00b1
        L_0x00a0:
            r0.o0OoOo0()
            r1 = r24 & 2
            if (r1 == 0) goto L_0x00a9
            r4 = r4 & -113(0xffffffffffffff8f, float:NaN)
        L_0x00a9:
            r1 = r24 & 4
            if (r1 == 0) goto L_0x00af
            r4 = r4 & -897(0xfffffffffffffc7f, float:NaN)
        L_0x00af:
            r1 = r3
            goto L_0x00d9
        L_0x00b1:
            if (r1 == 0) goto L_0x00b6
            oOOO0O0O.o000000o.OyIbF7L6XB r1 = oOOO0O0O.o000000o.OyIbF7L6XB.o0000OO0
            goto L_0x00b7
        L_0x00b6:
            r1 = r3
        L_0x00b7:
            r3 = r24 & 2
            if (r3 == 0) goto L_0x00cb
            oOOO0O0O.o00oO0o.OoooOo0 r3 = androidx.compose.material.OooO0OO.eyd3OXAZgV()
            java.lang.Object r3 = r0.OooOOOO(r3)
            oOOO0O0O.o00Ooo.OooOO0O r3 = (oOOO0O0O.o00Ooo.C2552OooOO0O) r3
            long r5 = r3.Wja3o2vx62()
            r4 = r4 & -113(0xffffffffffffff8f, float:NaN)
        L_0x00cb:
            r3 = r24 & 4
            if (r3 == 0) goto L_0x00d6
            long r8 = androidx.compose.material.OooO0OO.Wja3o2vx62(r5, r0)
            r3 = r4 & -897(0xfffffffffffffc7f, float:NaN)
            r4 = r3
        L_0x00d6:
            if (r10 == 0) goto L_0x00d9
            r11 = 0
        L_0x00d9:
            r0.OooOoO0()
            if (r11 == 0) goto L_0x00e1
            float r3 = BadgeWithContentRadius
            goto L_0x00e3
        L_0x00e1:
            float r3 = BadgeRadius
        L_0x00e3:
            oOOO0O0O.ooOO.R7N8DF4OVS r10 = oOOO0O0O.ooOO.C3551cWbN6pumKk.HISPj7KHQ7(r3)
            float r12 = (float) r2
            float r3 = r3 * r12
            oOOO0O0O.o000000o.OooO0O0 r3 = androidx.compose.foundation.layout.OooO.Wja3o2vx62(r1, r3, r3)
            oOOO0O0O.o000000o.OooO0O0 r3 = oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62.OooO0OO(r3, r5, r10)
            oOOO0O0O.o000000o.OooO0O0 r3 = oOOO0O0O.oO0oOoO0.C8368OooOo0o.OooOOoo(r3, r10)
            float r10 = BadgeWithContentHorizontalPadding
            r12 = 0
            oOOO0O0O.o000000o.OooO0O0 r2 = oOOO0O0O.oO0oOoO0.C8368OooOo0o.Oooo(r3, r10, r12, r2)
            oOOO0O0O.o000000o.eyd3OXAZgV r3 = oOOO0O0O.o000000o.C1079HISPj7KHQ7.OyIbF7L6XB()
            oOOO0O0O.OooooOo.cWbN6pumKk r10 = androidx.compose.foundation.layout.Wja3o2vx62.Wja3o2vx62()
            r12 = 693286680(0x2952b718, float:4.6788176E-14)
            r0.o0ooOO0(r12)
            oOOO0O0O.o0000OO.OooOOO0 r3 = androidx.compose.foundation.layout.C0297OooO0oo.HISPj7KHQ7(r10, r3, r0)
            r10 = -1323940314(0xffffffffb1164626, float:-2.1867748E-9)
            r0.o0ooOO0(r10)
            oOOO0O0O.o00oO0o.OoooOo0 r10 = androidx.compose.ui.platform.OooO0O0.BsUTWEAMAI()
            java.lang.Object r10 = r0.OooOOOO(r10)
            oOOO0O0O.o000Ooo.Wja3o2vx62 r10 = (oOOO0O0O.o000Ooo.C1491Wja3o2vx62) r10
            oOOO0O0O.o00oO0o.OoooOo0 r12 = androidx.compose.ui.platform.OooO0O0.OooO00o()
            java.lang.Object r12 = r0.OooOOOO(r12)
            androidx.compose.ui.unit.LayoutDirection r12 = (androidx.compose.ui.unit.LayoutDirection) r12
            oOOO0O0O.o00oO0o.OoooOo0 r14 = androidx.compose.ui.platform.OooO0O0.OooO0o0()
            java.lang.Object r14 = r0.OooOOOO(r14)
            oOOO0O0O.o0000Oo0.o00O0O r14 = (oOOO0O0O.o0000Oo0.o00O0O) r14
            androidx.compose.ui.node.HISPj7KHQ7 r15 = oOOO0O0O.o0000OOo.C1197HISPj7KHQ7.cWbN6pumKk
            r15.getClass()
            kotlin.jvm.functions.Function0 r15 = androidx.compose.ui.node.HISPj7KHQ7.HISPj7KHQ7()
            androidx.compose.runtime.internal.HISPj7KHQ7 r2 = androidx.compose.ui.layout.DxDJysLV5r.eyd3OXAZgV(r2)
            oOOO0O0O.o00oO0o.DxDJysLV5r r13 = r0.Oooo00O()
            boolean r13 = r13 instanceof oOOO0O0O.o00oO0o.C2996DxDJysLV5r
            if (r13 == 0) goto L_0x01c8
            r0.o0OOO0o()
            boolean r13 = r0.Oooo()
            if (r13 == 0) goto L_0x0154
            r0.OooOOOo(r15)
            goto L_0x0157
        L_0x0154:
            r0.o00000()
        L_0x0157:
            kotlin.jvm.functions.Function2 r3 = oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OooOOO(r0, r0, r3, r0, r10)
            androidx.compose.runtime.BsUTWEAMAI.OooO00o(r12, r3, r0)
            kotlin.jvm.functions.Function2 r3 = androidx.compose.ui.node.HISPj7KHQ7.R7N8DF4OVS()
            androidx.compose.runtime.BsUTWEAMAI.OooO00o(r14, r3, r0)
            r0.OooOo0o()
            oOOO0O0O.o00oO0o.o0OoOo0 r3 = new oOOO0O0O.o00oO0o.o0OoOo0
            r3.<init>(r0)
            r10 = 0
            r12 = 2058660585(0x7ab4aae9, float:4.6903995E35)
            oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OooOOOo(r10, r2, r3, r0, r12)
            r2 = -678309503(0xffffffffd791d181, float:-3.20657997E14)
            r0.o0ooOO0(r2)
            oOOO0O0O.OooooOo.OooOooO r2 = oOOO0O0O.OooooOo.C0976OooOooO.HISPj7KHQ7
            r3 = -1024875974(0xffffffffc2e9a23a, float:-116.81685)
            r0.o0ooOO0(r3)
            if (r11 == 0) goto L_0x01a7
            oOOO0O0O.o00oO0o.OoooOo0 r3 = androidx.compose.material.OooOO0O.HISPj7KHQ7()
            oOOO0O0O.o00000Oo.OooOO0O r12 = new oOOO0O0O.o00000Oo.OooOO0O
            r12.<init>(r8)
            oOOO0O0O.o00oO0o.OoooOoO r3 = r3.eyd3OXAZgV(r12)
            oOOO0O0O.o00oO0o.OoooOoO[] r3 = new oOOO0O0O.o00oO0o.C3046OoooOoO[]{r3}
            androidx.compose.material.BadgeKt$Badge$1$1 r12 = new androidx.compose.material.BadgeKt$Badge$1$1
            r13 = 6
            r12.<init>(r11, r2, r13, r4)
            r2 = 1784526485(0x6a5db695, float:6.7008706E25)
            androidx.compose.runtime.internal.HISPj7KHQ7 r2 = oOOO0O0O.o0O0O00.HISPj7KHQ7.Wja3o2vx62(r0, r2, r12)
            r4 = 56
            androidx.compose.runtime.BsUTWEAMAI.Wja3o2vx62(r3, r2, r0, r4)
        L_0x01a7:
            r2 = 1
            oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OooOOoo(r0, r10, r10, r10, r2)
            r0.OooOo(r10)
            r0.OooOo(r10)
            goto L_0x008d
        L_0x01b3:
            androidx.compose.runtime.OooO0Oo r9 = r0.OooOoo0()
            if (r9 != 0) goto L_0x01ba
            goto L_0x01c7
        L_0x01ba:
            androidx.compose.material.BadgeKt$Badge$2 r10 = new androidx.compose.material.BadgeKt$Badge$2
            r0 = r10
            r7 = r23
            r8 = r24
            r0.<init>(r1, r2, r4, r6, r7, r8)
            r9.OooOoO0(r10)
        L_0x01c7:
            return
        L_0x01c8:
            oOOO0O0O.HISPj7KHQ7.eyd3OXAZgV.OooOO0()
            r0 = 0
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material.cWbN6pumKk.HISPj7KHQ7(oOOO0O0O.o000000o.OooO0O0, long, long, kotlin.jvm.functions.Function3, oOOO0O0O.o00oO0o.cWbN6pumKk, int, int):void");
    }

    public static final float eyd3OXAZgV() {
        return BadgeHorizontalOffset;
    }
}
