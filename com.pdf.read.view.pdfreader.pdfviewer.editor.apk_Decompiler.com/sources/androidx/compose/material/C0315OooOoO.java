package androidx.compose.material;

/* renamed from: androidx.compose.material.OooOoO  reason: case insensitive filesystem */
public final class C0315OooOoO {
    private static final float ContentLeftPadding;
    private static final float ContentRightPadding;
    public static final C0315OooOoO HISPj7KHQ7 = new Object();
    private static final float IconLeftPadding;
    private static final float IconMinPaddedWidth = ((float) 40);
    private static final float IconVerticalPadding = ((float) 8);
    private static final float MinHeight = ((float) 48);
    private static final float MinHeightWithIcon = ((float) 56);
    private static final float TrailingRightPadding;

    /* JADX WARNING: type inference failed for: r0v0, types: [androidx.compose.material.OooOoO, java.lang.Object] */
    static {
        float f = (float) 16;
        IconLeftPadding = f;
        ContentLeftPadding = f;
        ContentRightPadding = f;
        TrailingRightPadding = f;
    }

    /* JADX WARNING: Removed duplicated region for block: B:102:0x034b  */
    /* JADX WARNING: Removed duplicated region for block: B:108:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:56:0x00a7  */
    /* JADX WARNING: Removed duplicated region for block: B:58:0x00ad  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void HISPj7KHQ7(oOOO0O0O.o000000o.OooO0O0 r31, kotlin.jvm.functions.Function2 r32, kotlin.jvm.functions.Function2 r33, kotlin.jvm.functions.Function2 r34, oOOO0O0O.o00oO0o.C3061cWbN6pumKk r35, int r36, int r37) {
        /*
            r30 = this;
            r3 = r32
            r4 = r33
            r5 = r34
            r6 = r36
            java.lang.String r0 = "text"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r4, r0)
            r0 = r35
            androidx.compose.runtime.DxDJysLV5r r0 = (androidx.compose.runtime.DxDJysLV5r) r0
            r1 = -1884451315(0xffffffff8fad8e0d, float:-1.7113833E-29)
            r0.o0ooOOo(r1)
            r1 = r37 & 1
            r2 = 2
            if (r1 == 0) goto L_0x0022
            r7 = r6 | 6
            r8 = r7
            r7 = r31
            goto L_0x0036
        L_0x0022:
            r7 = r6 & 14
            if (r7 != 0) goto L_0x0033
            r7 = r31
            boolean r8 = r0.OooO0oO(r7)
            if (r8 == 0) goto L_0x0030
            r8 = 4
            goto L_0x0031
        L_0x0030:
            r8 = r2
        L_0x0031:
            r8 = r8 | r6
            goto L_0x0036
        L_0x0033:
            r7 = r31
            r8 = r6
        L_0x0036:
            r9 = r37 & 2
            if (r9 == 0) goto L_0x003d
            r8 = r8 | 48
            goto L_0x004d
        L_0x003d:
            r9 = r6 & 112(0x70, float:1.57E-43)
            if (r9 != 0) goto L_0x004d
            boolean r9 = r0.OooO0oO(r3)
            if (r9 == 0) goto L_0x004a
            r9 = 32
            goto L_0x004c
        L_0x004a:
            r9 = 16
        L_0x004c:
            r8 = r8 | r9
        L_0x004d:
            r9 = r37 & 4
            if (r9 == 0) goto L_0x0054
            r8 = r8 | 384(0x180, float:5.38E-43)
            goto L_0x0064
        L_0x0054:
            r9 = r6 & 896(0x380, float:1.256E-42)
            if (r9 != 0) goto L_0x0064
            boolean r9 = r0.OooO0oO(r4)
            if (r9 == 0) goto L_0x0061
            r9 = 256(0x100, float:3.59E-43)
            goto L_0x0063
        L_0x0061:
            r9 = 128(0x80, float:1.794E-43)
        L_0x0063:
            r8 = r8 | r9
        L_0x0064:
            r9 = r37 & 8
            if (r9 == 0) goto L_0x006b
            r8 = r8 | 3072(0xc00, float:4.305E-42)
            goto L_0x007b
        L_0x006b:
            r9 = r6 & 7168(0x1c00, float:1.0045E-41)
            if (r9 != 0) goto L_0x007b
            boolean r9 = r0.OooO0oO(r5)
            if (r9 == 0) goto L_0x0078
            r9 = 2048(0x800, float:2.87E-42)
            goto L_0x007a
        L_0x0078:
            r9 = 1024(0x400, float:1.435E-42)
        L_0x007a:
            r8 = r8 | r9
        L_0x007b:
            r9 = r37 & 16
            if (r9 == 0) goto L_0x0084
            r8 = r8 | 24576(0x6000, float:3.4438E-41)
        L_0x0081:
            r9 = r30
            goto L_0x0098
        L_0x0084:
            r9 = 57344(0xe000, float:8.0356E-41)
            r9 = r9 & r6
            if (r9 != 0) goto L_0x0081
            r9 = r30
            boolean r10 = r0.OooO0oO(r9)
            if (r10 == 0) goto L_0x0095
            r10 = 16384(0x4000, float:2.2959E-41)
            goto L_0x0097
        L_0x0095:
            r10 = 8192(0x2000, float:1.14794E-41)
        L_0x0097:
            r8 = r8 | r10
        L_0x0098:
            r10 = 46811(0xb6db, float:6.5596E-41)
            r10 = r10 & r8
            r11 = 9362(0x2492, float:1.3119E-41)
            if (r10 != r11) goto L_0x00ad
            boolean r10 = r0.OoooO0()
            if (r10 != 0) goto L_0x00a7
            goto L_0x00ad
        L_0x00a7:
            r0.o0OoOo0()
        L_0x00aa:
            r2 = r7
            goto L_0x0344
        L_0x00ad:
            oOOO0O0O.o000000o.OyIbF7L6XB r10 = oOOO0O0O.o000000o.OyIbF7L6XB.o0000OO0
            if (r1 == 0) goto L_0x00b2
            r7 = r10
        L_0x00b2:
            if (r3 != 0) goto L_0x00b7
            float r1 = MinHeight
            goto L_0x00b9
        L_0x00b7:
            float r1 = MinHeightWithIcon
        L_0x00b9:
            r11 = 0
            oOOO0O0O.o000000o.OooO0O0 r1 = androidx.compose.foundation.layout.OooO.SJowARcXwM(r7, r1, r11, r2)
            r12 = 693286680(0x2952b718, float:4.6788176E-14)
            r0.o0ooOO0(r12)
            oOOO0O0O.OooooOo.R7N8DF4OVS r12 = androidx.compose.foundation.layout.Wja3o2vx62.BsUTWEAMAI()
            oOOO0O0O.o000000o.eyd3OXAZgV r13 = oOOO0O0O.o000000o.C1079HISPj7KHQ7.OooO0OO()
            oOOO0O0O.o0000OO.OooOOO0 r12 = androidx.compose.foundation.layout.C0297OooO0oo.HISPj7KHQ7(r12, r13, r0)
            r13 = -1323940314(0xffffffffb1164626, float:-2.1867748E-9)
            r0.o0ooOO0(r13)
            oOOO0O0O.o00oO0o.OoooOo0 r14 = androidx.compose.ui.platform.OooO0O0.BsUTWEAMAI()
            java.lang.Object r14 = r0.OooOOOO(r14)
            oOOO0O0O.o000Ooo.Wja3o2vx62 r14 = (oOOO0O0O.o000Ooo.C1491Wja3o2vx62) r14
            oOOO0O0O.o00oO0o.OoooOo0 r15 = androidx.compose.ui.platform.OooO0O0.OooO00o()
            java.lang.Object r15 = r0.OooOOOO(r15)
            androidx.compose.ui.unit.LayoutDirection r15 = (androidx.compose.ui.unit.LayoutDirection) r15
            oOOO0O0O.o00oO0o.OoooOo0 r13 = androidx.compose.ui.platform.OooO0O0.OooO0o0()
            java.lang.Object r13 = r0.OooOOOO(r13)
            oOOO0O0O.o0000Oo0.o00O0O r13 = (oOOO0O0O.o0000Oo0.o00O0O) r13
            androidx.compose.ui.node.HISPj7KHQ7 r16 = oOOO0O0O.o0000OOo.C1197HISPj7KHQ7.cWbN6pumKk
            r16.getClass()
            kotlin.jvm.functions.Function0 r2 = androidx.compose.ui.node.HISPj7KHQ7.HISPj7KHQ7()
            androidx.compose.runtime.internal.HISPj7KHQ7 r1 = androidx.compose.ui.layout.DxDJysLV5r.eyd3OXAZgV(r1)
            oOOO0O0O.o00oO0o.DxDJysLV5r r11 = r0.Oooo00O()
            boolean r11 = r11 instanceof oOOO0O0O.o00oO0o.C2996DxDJysLV5r
            r17 = 0
            if (r11 == 0) goto L_0x0365
            r0.o0OOO0o()
            boolean r11 = r0.Oooo()
            if (r11 == 0) goto L_0x0118
            r0.OooOOOo(r2)
            goto L_0x011b
        L_0x0118:
            r0.o00000()
        L_0x011b:
            kotlin.jvm.functions.Function2 r2 = oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OooOOO(r0, r0, r12, r0, r14)
            androidx.compose.runtime.BsUTWEAMAI.OooO00o(r15, r2, r0)
            kotlin.jvm.functions.Function2 r2 = androidx.compose.ui.node.HISPj7KHQ7.R7N8DF4OVS()
            androidx.compose.runtime.BsUTWEAMAI.OooO00o(r13, r2, r0)
            r0.OooOo0o()
            oOOO0O0O.o00oO0o.o0OoOo0 r2 = new oOOO0O0O.o00oO0o.o0OoOo0
            r2.<init>(r0)
            r11 = 0
            r12 = 2058660585(0x7ab4aae9, float:4.6903995E35)
            oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OooOOOo(r11, r1, r2, r0, r12)
            r1 = -678309503(0xffffffffd791d181, float:-3.20657997E14)
            r0.o0ooOO0(r1)
            oOOO0O0O.OooooOo.OooOooO r1 = oOOO0O0O.OooooOo.C0976OooOooO.HISPj7KHQ7
            r2 = -2040473487(0xffffffff8660d871, float:-4.2288734E-35)
            r0.o0ooOO0(r2)
            r2 = 1825884304(0x6cd4c890, float:2.0579152E27)
            r0.o0ooOO0(r2)
            r14 = 733328855(0x2bb5b5d7, float:1.2911294E-12)
            if (r3 == 0) goto L_0x01f9
            oOOO0O0O.o000000o.eyd3OXAZgV r15 = oOOO0O0O.o000000o.C1079HISPj7KHQ7.OyIbF7L6XB()
            oOOO0O0O.o000000o.OooO0O0 r15 = r1.Wja3o2vx62(r10, r15)
            float r19 = IconLeftPadding
            float r18 = IconMinPaddedWidth
            float r2 = r19 + r18
            r12 = 0
            r13 = 2
            oOOO0O0O.o000000o.OooO0O0 r18 = androidx.compose.foundation.layout.OooO.OooO0oO(r15, r2, r12, r13)
            float r22 = IconVerticalPadding
            r23 = 4
            r21 = 0
            r20 = r22
            oOOO0O0O.o000000o.OooO0O0 r2 = oOOO0O0O.oO0oOoO0.C8368OooOo0o.OoooO00(r18, r19, r20, r21, r22, r23)
            oOOO0O0O.o000000o.DxDJysLV5r r12 = oOOO0O0O.o000000o.C1079HISPj7KHQ7.SJowARcXwM()
            r0.o0ooOO0(r14)
            oOOO0O0O.o0000OO.OooOOO0 r12 = androidx.compose.foundation.layout.BsUTWEAMAI.eyd3OXAZgV(r12, r11, r0)
            r13 = -1323940314(0xffffffffb1164626, float:-2.1867748E-9)
            r0.o0ooOO0(r13)
            oOOO0O0O.o00oO0o.OoooOo0 r13 = androidx.compose.ui.platform.OooO0O0.BsUTWEAMAI()
            java.lang.Object r13 = r0.OooOOOO(r13)
            oOOO0O0O.o000Ooo.Wja3o2vx62 r13 = (oOOO0O0O.o000Ooo.C1491Wja3o2vx62) r13
            oOOO0O0O.o00oO0o.OoooOo0 r15 = androidx.compose.ui.platform.OooO0O0.OooO00o()
            java.lang.Object r15 = r0.OooOOOO(r15)
            androidx.compose.ui.unit.LayoutDirection r15 = (androidx.compose.ui.unit.LayoutDirection) r15
            oOOO0O0O.o00oO0o.OoooOo0 r14 = androidx.compose.ui.platform.OooO0O0.OooO0o0()
            java.lang.Object r14 = r0.OooOOOO(r14)
            oOOO0O0O.o0000Oo0.o00O0O r14 = (oOOO0O0O.o0000Oo0.o00O0O) r14
            kotlin.jvm.functions.Function0 r11 = androidx.compose.ui.node.HISPj7KHQ7.HISPj7KHQ7()
            androidx.compose.runtime.internal.HISPj7KHQ7 r2 = androidx.compose.ui.layout.DxDJysLV5r.eyd3OXAZgV(r2)
            oOOO0O0O.o00oO0o.DxDJysLV5r r6 = r0.Oooo00O()
            boolean r6 = r6 instanceof oOOO0O0O.o00oO0o.C2996DxDJysLV5r
            if (r6 == 0) goto L_0x01f5
            r0.o0OOO0o()
            boolean r6 = r0.Oooo()
            if (r6 == 0) goto L_0x01bd
            r0.OooOOOo(r11)
            goto L_0x01c0
        L_0x01bd:
            r0.o00000()
        L_0x01c0:
            kotlin.jvm.functions.Function2 r6 = oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OooOOO(r0, r0, r12, r0, r13)
            androidx.compose.runtime.BsUTWEAMAI.OooO00o(r15, r6, r0)
            kotlin.jvm.functions.Function2 r6 = androidx.compose.ui.node.HISPj7KHQ7.R7N8DF4OVS()
            androidx.compose.runtime.BsUTWEAMAI.OooO00o(r14, r6, r0)
            r0.OooOo0o()
            oOOO0O0O.o00oO0o.o0OoOo0 r6 = new oOOO0O0O.o00oO0o.o0OoOo0
            r6.<init>(r0)
            r11 = 0
            r12 = 2058660585(0x7ab4aae9, float:4.6903995E35)
            oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OooOOOo(r11, r2, r6, r0, r12)
            r2 = -2137368960(0xffffffff809a5680, float:-1.4173697E-38)
            r0.o0ooOO0(r2)
            r2 = 722575250(0x2b119f92, float:5.1735797E-13)
            r0.o0ooOO0(r2)
            int r2 = r8 >> 3
            r2 = r2 & 14
            oOOO0O0O.o000ooo0.OooOOO0.OooOO0o(r2, r3, r0, r11, r11)
            r2 = 1
            oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OooOOoo(r0, r11, r2, r11, r11)
            goto L_0x01f9
        L_0x01f5:
            oOOO0O0O.HISPj7KHQ7.eyd3OXAZgV.OooOO0()
            throw r17
        L_0x01f9:
            r0.OooOo(r11)
            oOOO0O0O.o000000o.OooO0O0 r2 = oOOO0O0O.OooooOo.C0974OooOoo.HISPj7KHQ7(r1, r10)
            oOOO0O0O.o000000o.eyd3OXAZgV r6 = oOOO0O0O.o000000o.C1079HISPj7KHQ7.OyIbF7L6XB()
            oOOO0O0O.o000000o.OooO0O0 r24 = r1.Wja3o2vx62(r2, r6)
            float r25 = ContentLeftPadding
            float r27 = ContentRightPadding
            r26 = 0
            r28 = 0
            r29 = 10
            oOOO0O0O.o000000o.OooO0O0 r2 = oOOO0O0O.oO0oOoO0.C8368OooOo0o.OoooO00(r24, r25, r26, r27, r28, r29)
            oOOO0O0O.o000000o.DxDJysLV5r r6 = oOOO0O0O.o000000o.C1079HISPj7KHQ7.SJowARcXwM()
            r11 = 733328855(0x2bb5b5d7, float:1.2911294E-12)
            r0.o0ooOO0(r11)
            r11 = 0
            oOOO0O0O.o0000OO.OooOOO0 r6 = androidx.compose.foundation.layout.BsUTWEAMAI.eyd3OXAZgV(r6, r11, r0)
            r11 = -1323940314(0xffffffffb1164626, float:-2.1867748E-9)
            r0.o0ooOO0(r11)
            oOOO0O0O.o00oO0o.OoooOo0 r11 = androidx.compose.ui.platform.OooO0O0.BsUTWEAMAI()
            java.lang.Object r11 = r0.OooOOOO(r11)
            oOOO0O0O.o000Ooo.Wja3o2vx62 r11 = (oOOO0O0O.o000Ooo.C1491Wja3o2vx62) r11
            oOOO0O0O.o00oO0o.OoooOo0 r12 = androidx.compose.ui.platform.OooO0O0.OooO00o()
            java.lang.Object r12 = r0.OooOOOO(r12)
            androidx.compose.ui.unit.LayoutDirection r12 = (androidx.compose.ui.unit.LayoutDirection) r12
            oOOO0O0O.o00oO0o.OoooOo0 r13 = androidx.compose.ui.platform.OooO0O0.OooO0o0()
            java.lang.Object r13 = r0.OooOOOO(r13)
            oOOO0O0O.o0000Oo0.o00O0O r13 = (oOOO0O0O.o0000Oo0.o00O0O) r13
            kotlin.jvm.functions.Function0 r14 = androidx.compose.ui.node.HISPj7KHQ7.HISPj7KHQ7()
            androidx.compose.runtime.internal.HISPj7KHQ7 r2 = androidx.compose.ui.layout.DxDJysLV5r.eyd3OXAZgV(r2)
            oOOO0O0O.o00oO0o.DxDJysLV5r r15 = r0.Oooo00O()
            boolean r15 = r15 instanceof oOOO0O0O.o00oO0o.C2996DxDJysLV5r
            if (r15 == 0) goto L_0x0361
            r0.o0OOO0o()
            boolean r15 = r0.Oooo()
            if (r15 == 0) goto L_0x0266
            r0.OooOOOo(r14)
            goto L_0x0269
        L_0x0266:
            r0.o00000()
        L_0x0269:
            kotlin.jvm.functions.Function2 r6 = oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OooOOO(r0, r0, r6, r0, r11)
            androidx.compose.runtime.BsUTWEAMAI.OooO00o(r12, r6, r0)
            kotlin.jvm.functions.Function2 r6 = androidx.compose.ui.node.HISPj7KHQ7.R7N8DF4OVS()
            androidx.compose.runtime.BsUTWEAMAI.OooO00o(r13, r6, r0)
            r0.OooOo0o()
            oOOO0O0O.o00oO0o.o0OoOo0 r6 = new oOOO0O0O.o00oO0o.o0OoOo0
            r6.<init>(r0)
            r11 = 0
            r12 = 2058660585(0x7ab4aae9, float:4.6903995E35)
            oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OooOOOo(r11, r2, r6, r0, r12)
            r2 = -2137368960(0xffffffff809a5680, float:-1.4173697E-38)
            r0.o0ooOO0(r2)
            r2 = -869001737(0xffffffffcc3415f7, float:-4.7208412E7)
            r0.o0ooOO0(r2)
            int r2 = r8 >> 6
            r2 = r2 & 14
            oOOO0O0O.o000ooo0.OooOOO0.OooOO0o(r2, r4, r0, r11, r11)
            r2 = 1
            oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OooOOoo(r0, r11, r2, r11, r11)
            if (r5 == 0) goto L_0x0337
            oOOO0O0O.o000000o.eyd3OXAZgV r2 = oOOO0O0O.o000000o.C1079HISPj7KHQ7.OyIbF7L6XB()
            oOOO0O0O.o000000o.OooO0O0 r24 = r1.Wja3o2vx62(r10, r2)
            float r27 = TrailingRightPadding
            r26 = 0
            r28 = 0
            r25 = 0
            r29 = 11
            oOOO0O0O.o000000o.OooO0O0 r1 = oOOO0O0O.oO0oOoO0.C8368OooOo0o.OoooO00(r24, r25, r26, r27, r28, r29)
            r2 = -1323940314(0xffffffffb1164626, float:-2.1867748E-9)
            r6 = 0
            r10 = 733328855(0x2bb5b5d7, float:1.2911294E-12)
            oOOO0O0O.o0000OO.OooOOO0 r2 = oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OooOOOO(r0, r10, r6, r0, r2)
            oOOO0O0O.o00oO0o.OoooOo0 r6 = androidx.compose.ui.platform.OooO0O0.BsUTWEAMAI()
            java.lang.Object r6 = r0.OooOOOO(r6)
            oOOO0O0O.o000Ooo.Wja3o2vx62 r6 = (oOOO0O0O.o000Ooo.C1491Wja3o2vx62) r6
            oOOO0O0O.o00oO0o.OoooOo0 r10 = androidx.compose.ui.platform.OooO0O0.OooO00o()
            java.lang.Object r10 = r0.OooOOOO(r10)
            androidx.compose.ui.unit.LayoutDirection r10 = (androidx.compose.ui.unit.LayoutDirection) r10
            oOOO0O0O.o00oO0o.OoooOo0 r11 = androidx.compose.ui.platform.OooO0O0.OooO0o0()
            java.lang.Object r11 = r0.OooOOOO(r11)
            oOOO0O0O.o0000Oo0.o00O0O r11 = (oOOO0O0O.o0000Oo0.o00O0O) r11
            kotlin.jvm.functions.Function0 r12 = androidx.compose.ui.node.HISPj7KHQ7.HISPj7KHQ7()
            androidx.compose.runtime.internal.HISPj7KHQ7 r1 = androidx.compose.ui.layout.DxDJysLV5r.eyd3OXAZgV(r1)
            oOOO0O0O.o00oO0o.DxDJysLV5r r13 = r0.Oooo00O()
            boolean r13 = r13 instanceof oOOO0O0O.o00oO0o.C2996DxDJysLV5r
            if (r13 == 0) goto L_0x0333
            r0.o0OOO0o()
            boolean r13 = r0.Oooo()
            if (r13 == 0) goto L_0x02fb
            r0.OooOOOo(r12)
            goto L_0x02fe
        L_0x02fb:
            r0.o00000()
        L_0x02fe:
            kotlin.jvm.functions.Function2 r2 = oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OooOOO(r0, r0, r2, r0, r6)
            androidx.compose.runtime.BsUTWEAMAI.OooO00o(r10, r2, r0)
            kotlin.jvm.functions.Function2 r2 = androidx.compose.ui.node.HISPj7KHQ7.R7N8DF4OVS()
            androidx.compose.runtime.BsUTWEAMAI.OooO00o(r11, r2, r0)
            r0.OooOo0o()
            oOOO0O0O.o00oO0o.o0OoOo0 r2 = new oOOO0O0O.o00oO0o.o0OoOo0
            r2.<init>(r0)
            r6 = 0
            r10 = 2058660585(0x7ab4aae9, float:4.6903995E35)
            oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OooOOOo(r6, r1, r2, r0, r10)
            r1 = -2137368960(0xffffffff809a5680, float:-1.4173697E-38)
            r0.o0ooOO0(r1)
            r1 = 9272137(0x8d7b49, float:1.2993031E-38)
            r0.o0ooOO0(r1)
            int r1 = r8 >> 9
            r1 = r1 & 14
            oOOO0O0O.o000ooo0.OooOOO0.OooOO0o(r1, r5, r0, r6, r6)
            r1 = 1
            oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OooOOoo(r0, r6, r1, r6, r6)
            goto L_0x0339
        L_0x0333:
            oOOO0O0O.HISPj7KHQ7.eyd3OXAZgV.OooOO0()
            throw r17
        L_0x0337:
            r1 = 1
            r6 = 0
        L_0x0339:
            oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OooOOoo(r0, r6, r6, r6, r1)
            r0.OooOo(r6)
            r0.OooOo(r6)
            goto L_0x00aa
        L_0x0344:
            androidx.compose.runtime.OooO0Oo r8 = r0.OooOoo0()
            if (r8 != 0) goto L_0x034b
            goto L_0x0360
        L_0x034b:
            androidx.compose.material.OneLine$ListItem$2 r10 = new androidx.compose.material.OneLine$ListItem$2
            r0 = r10
            r1 = r30
            r3 = r32
            r4 = r33
            r5 = r34
            r6 = r36
            r7 = r37
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            r8.OooOoO0(r10)
        L_0x0360:
            return
        L_0x0361:
            oOOO0O0O.HISPj7KHQ7.eyd3OXAZgV.OooOO0()
            throw r17
        L_0x0365:
            oOOO0O0O.HISPj7KHQ7.eyd3OXAZgV.OooOO0()
            throw r17
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material.C0315OooOoO.HISPj7KHQ7(oOOO0O0O.o000000o.OooO0O0, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, oOOO0O0O.o00oO0o.cWbN6pumKk, int, int):void");
    }
}
