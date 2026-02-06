package androidx.compose.material;

/* renamed from: androidx.compose.material.Ooooo0o  reason: case insensitive filesystem */
public final class C0342Ooooo0o {
    private static final float ContentLeftPadding;
    private static final float ContentRightPadding;
    public static final C0342Ooooo0o HISPj7KHQ7 = new Object();
    private static final float IconLeftPadding;
    private static final float IconMinPaddedWidth = ((float) 40);
    private static final float IconThreeLineVerticalPadding;
    private static final float MinHeight = ((float) 88);
    private static final float ThreeLineBaselineFirstOffset = ((float) 28);
    private static final float ThreeLineBaselineSecondOffset;
    private static final float ThreeLineBaselineThirdOffset;
    private static final float ThreeLineTrailingTopPadding;
    private static final float TrailingRightPadding;

    /* JADX WARNING: type inference failed for: r0v0, types: [androidx.compose.material.Ooooo0o, java.lang.Object] */
    static {
        float f = (float) 16;
        IconLeftPadding = f;
        IconThreeLineVerticalPadding = f;
        ContentLeftPadding = f;
        ContentRightPadding = f;
        float f2 = (float) 20;
        ThreeLineBaselineSecondOffset = f2;
        ThreeLineBaselineThirdOffset = f2;
        ThreeLineTrailingTopPadding = f;
        TrailingRightPadding = f;
    }

    /* JADX WARNING: Removed duplicated region for block: B:105:0x02b6  */
    /* JADX WARNING: Removed duplicated region for block: B:109:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:63:0x00ba  */
    /* JADX WARNING: Removed duplicated region for block: B:65:0x00c1  */
    /* JADX WARNING: Removed duplicated region for block: B:76:0x00e5  */
    /* JADX WARNING: Removed duplicated region for block: B:77:0x00eb  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void HISPj7KHQ7(oOOO0O0O.o000000o.OooO0O0 r24, kotlin.jvm.functions.Function2 r25, kotlin.jvm.functions.Function2 r26, kotlin.jvm.functions.Function2 r27, kotlin.jvm.functions.Function2 r28, kotlin.jvm.functions.Function2 r29, oOOO0O0O.o00oO0o.C3061cWbN6pumKk r30, int r31, int r32) {
        /*
            r23 = this;
            r3 = r25
            r4 = r26
            r5 = r27
            r6 = r28
            r13 = r29
            r14 = r31
            java.lang.String r0 = "text"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r4, r0)
            java.lang.String r0 = "secondaryText"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r5, r0)
            r0 = r30
            androidx.compose.runtime.DxDJysLV5r r0 = (androidx.compose.runtime.DxDJysLV5r) r0
            r1 = 1749738797(0x684ae52d, float:3.8325823E24)
            r0.o0ooOOo(r1)
            r1 = r32 & 1
            r2 = 2
            if (r1 == 0) goto L_0x002b
            r7 = r14 | 6
            r8 = r7
            r7 = r24
            goto L_0x003f
        L_0x002b:
            r7 = r14 & 14
            if (r7 != 0) goto L_0x003c
            r7 = r24
            boolean r8 = r0.OooO0oO(r7)
            if (r8 == 0) goto L_0x0039
            r8 = 4
            goto L_0x003a
        L_0x0039:
            r8 = r2
        L_0x003a:
            r8 = r8 | r14
            goto L_0x003f
        L_0x003c:
            r7 = r24
            r8 = r14
        L_0x003f:
            r9 = r32 & 2
            if (r9 == 0) goto L_0x0046
            r8 = r8 | 48
            goto L_0x0056
        L_0x0046:
            r9 = r14 & 112(0x70, float:1.57E-43)
            if (r9 != 0) goto L_0x0056
            boolean r9 = r0.OooO0oO(r3)
            if (r9 == 0) goto L_0x0053
            r9 = 32
            goto L_0x0055
        L_0x0053:
            r9 = 16
        L_0x0055:
            r8 = r8 | r9
        L_0x0056:
            r9 = r32 & 4
            if (r9 == 0) goto L_0x005d
            r8 = r8 | 384(0x180, float:5.38E-43)
            goto L_0x006d
        L_0x005d:
            r9 = r14 & 896(0x380, float:1.256E-42)
            if (r9 != 0) goto L_0x006d
            boolean r9 = r0.OooO0oO(r4)
            if (r9 == 0) goto L_0x006a
            r9 = 256(0x100, float:3.59E-43)
            goto L_0x006c
        L_0x006a:
            r9 = 128(0x80, float:1.794E-43)
        L_0x006c:
            r8 = r8 | r9
        L_0x006d:
            r9 = r32 & 8
            if (r9 == 0) goto L_0x0074
            r8 = r8 | 3072(0xc00, float:4.305E-42)
            goto L_0x0084
        L_0x0074:
            r9 = r14 & 7168(0x1c00, float:1.0045E-41)
            if (r9 != 0) goto L_0x0084
            boolean r9 = r0.OooO0oO(r5)
            if (r9 == 0) goto L_0x0081
            r9 = 2048(0x800, float:2.87E-42)
            goto L_0x0083
        L_0x0081:
            r9 = 1024(0x400, float:1.435E-42)
        L_0x0083:
            r8 = r8 | r9
        L_0x0084:
            r9 = r32 & 16
            if (r9 == 0) goto L_0x008b
            r8 = r8 | 24576(0x6000, float:3.4438E-41)
            goto L_0x009d
        L_0x008b:
            r9 = 57344(0xe000, float:8.0356E-41)
            r9 = r9 & r14
            if (r9 != 0) goto L_0x009d
            boolean r9 = r0.OooO0oO(r6)
            if (r9 == 0) goto L_0x009a
            r9 = 16384(0x4000, float:2.2959E-41)
            goto L_0x009c
        L_0x009a:
            r9 = 8192(0x2000, float:1.14794E-41)
        L_0x009c:
            r8 = r8 | r9
        L_0x009d:
            r9 = r32 & 32
            if (r9 == 0) goto L_0x00a5
            r9 = 196608(0x30000, float:2.75506E-40)
        L_0x00a3:
            r8 = r8 | r9
            goto L_0x00b6
        L_0x00a5:
            r9 = 458752(0x70000, float:6.42848E-40)
            r9 = r9 & r14
            if (r9 != 0) goto L_0x00b6
            boolean r9 = r0.OooO0oO(r13)
            if (r9 == 0) goto L_0x00b3
            r9 = 131072(0x20000, float:1.83671E-40)
            goto L_0x00a3
        L_0x00b3:
            r9 = 65536(0x10000, float:9.18355E-41)
            goto L_0x00a3
        L_0x00b6:
            r9 = r32 & 64
            if (r9 == 0) goto L_0x00c1
            r9 = 1572864(0x180000, float:2.204052E-39)
            r8 = r8 | r9
            r15 = r23
        L_0x00bf:
            r12 = r8
            goto L_0x00d5
        L_0x00c1:
            r9 = 3670016(0x380000, float:5.142788E-39)
            r9 = r9 & r14
            r15 = r23
            if (r9 != 0) goto L_0x00bf
            boolean r9 = r0.OooO0oO(r15)
            if (r9 == 0) goto L_0x00d1
            r9 = 1048576(0x100000, float:1.469368E-39)
            goto L_0x00d3
        L_0x00d1:
            r9 = 524288(0x80000, float:7.34684E-40)
        L_0x00d3:
            r8 = r8 | r9
            goto L_0x00bf
        L_0x00d5:
            r8 = 2995931(0x2db6db, float:4.198194E-39)
            r8 = r8 & r12
            r9 = 599186(0x92492, float:8.39638E-40)
            if (r8 != r9) goto L_0x00eb
            boolean r8 = r0.OoooO0()
            if (r8 != 0) goto L_0x00e5
            goto L_0x00eb
        L_0x00e5:
            r0.o0OoOo0()
            r2 = r7
            goto L_0x02af
        L_0x00eb:
            oOOO0O0O.o000000o.OyIbF7L6XB r11 = oOOO0O0O.o000000o.OyIbF7L6XB.o0000OO0
            if (r1 == 0) goto L_0x00f1
            r1 = r11
            goto L_0x00f2
        L_0x00f1:
            r1 = r7
        L_0x00f2:
            float r7 = MinHeight
            r8 = 0
            oOOO0O0O.o000000o.OooO0O0 r2 = androidx.compose.foundation.layout.OooO.SJowARcXwM(r1, r7, r8, r2)
            r7 = 693286680(0x2952b718, float:4.6788176E-14)
            r0.o0ooOO0(r7)
            oOOO0O0O.OooooOo.R7N8DF4OVS r7 = androidx.compose.foundation.layout.Wja3o2vx62.BsUTWEAMAI()
            oOOO0O0O.o000000o.eyd3OXAZgV r8 = oOOO0O0O.o000000o.C1079HISPj7KHQ7.OooO0OO()
            oOOO0O0O.o0000OO.OooOOO0 r7 = androidx.compose.foundation.layout.C0297OooO0oo.HISPj7KHQ7(r7, r8, r0)
            r8 = -1323940314(0xffffffffb1164626, float:-2.1867748E-9)
            r0.o0ooOO0(r8)
            oOOO0O0O.o00oO0o.OoooOo0 r9 = androidx.compose.ui.platform.OooO0O0.BsUTWEAMAI()
            java.lang.Object r9 = r0.OooOOOO(r9)
            oOOO0O0O.o000Ooo.Wja3o2vx62 r9 = (oOOO0O0O.o000Ooo.C1491Wja3o2vx62) r9
            oOOO0O0O.o00oO0o.OoooOo0 r10 = androidx.compose.ui.platform.OooO0O0.OooO00o()
            java.lang.Object r10 = r0.OooOOOO(r10)
            androidx.compose.ui.unit.LayoutDirection r10 = (androidx.compose.ui.unit.LayoutDirection) r10
            oOOO0O0O.o00oO0o.OoooOo0 r8 = androidx.compose.ui.platform.OooO0O0.OooO0o0()
            java.lang.Object r8 = r0.OooOOOO(r8)
            oOOO0O0O.o0000Oo0.o00O0O r8 = (oOOO0O0O.o0000Oo0.o00O0O) r8
            androidx.compose.ui.node.HISPj7KHQ7 r16 = oOOO0O0O.o0000OOo.C1197HISPj7KHQ7.cWbN6pumKk
            r16.getClass()
            r30 = r1
            kotlin.jvm.functions.Function0 r1 = androidx.compose.ui.node.HISPj7KHQ7.HISPj7KHQ7()
            androidx.compose.runtime.internal.HISPj7KHQ7 r2 = androidx.compose.ui.layout.DxDJysLV5r.eyd3OXAZgV(r2)
            oOOO0O0O.o00oO0o.DxDJysLV5r r14 = r0.Oooo00O()
            boolean r14 = r14 instanceof oOOO0O0O.o00oO0o.C2996DxDJysLV5r
            r22 = 0
            if (r14 == 0) goto L_0x02d0
            r0.o0OOO0o()
            boolean r14 = r0.Oooo()
            if (r14 == 0) goto L_0x0155
            r0.OooOOOo(r1)
            goto L_0x0158
        L_0x0155:
            r0.o00000()
        L_0x0158:
            kotlin.jvm.functions.Function2 r1 = oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OooOOO(r0, r0, r7, r0, r9)
            androidx.compose.runtime.BsUTWEAMAI.OooO00o(r10, r1, r0)
            kotlin.jvm.functions.Function2 r1 = androidx.compose.ui.node.HISPj7KHQ7.R7N8DF4OVS()
            androidx.compose.runtime.BsUTWEAMAI.OooO00o(r8, r1, r0)
            r0.OooOo0o()
            oOOO0O0O.o00oO0o.o0OoOo0 r1 = new oOOO0O0O.o00oO0o.o0OoOo0
            r1.<init>(r0)
            r14 = 0
            r7 = 2058660585(0x7ab4aae9, float:4.6903995E35)
            oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OooOOOo(r14, r2, r1, r0, r7)
            r1 = -678309503(0xffffffffd791d181, float:-3.20657997E14)
            r0.o0ooOO0(r1)
            oOOO0O0O.OooooOo.OooOooO r1 = oOOO0O0O.OooooOo.C0976OooOooO.HISPj7KHQ7
            r2 = 1483377809(0x586a8c91, float:1.0315578E15)
            r0.o0ooOO0(r2)
            r2 = -280382992(0xffffffffef49b1f0, float:-6.24216E28)
            r0.o0ooOO0(r2)
            if (r3 == 0) goto L_0x0237
            float r8 = IconLeftPadding
            float r9 = IconMinPaddedWidth
            float r18 = r8 + r9
            r19 = 0
            r20 = 0
            r21 = 12
            r16 = r11
            r17 = r18
            oOOO0O0O.o000000o.OooO0O0 r16 = androidx.compose.foundation.layout.OooO.OooO0o0(r16, r17, r18, r19, r20, r21)
            float r20 = IconThreeLineVerticalPadding
            r21 = 4
            r17 = r8
            r18 = r20
            oOOO0O0O.o000000o.OooO0O0 r8 = oOOO0O0O.oO0oOoO0.C8368OooOo0o.OoooO00(r16, r17, r18, r19, r20, r21)
            oOOO0O0O.o000000o.DxDJysLV5r r9 = oOOO0O0O.o000000o.C1079HISPj7KHQ7.SJowARcXwM()
            r10 = 733328855(0x2bb5b5d7, float:1.2911294E-12)
            r0.o0ooOO0(r10)
            oOOO0O0O.o0000OO.OooOOO0 r9 = androidx.compose.foundation.layout.BsUTWEAMAI.eyd3OXAZgV(r9, r14, r0)
            r10 = -1323940314(0xffffffffb1164626, float:-2.1867748E-9)
            r0.o0ooOO0(r10)
            oOOO0O0O.o00oO0o.OoooOo0 r10 = androidx.compose.ui.platform.OooO0O0.BsUTWEAMAI()
            java.lang.Object r10 = r0.OooOOOO(r10)
            oOOO0O0O.o000Ooo.Wja3o2vx62 r10 = (oOOO0O0O.o000Ooo.C1491Wja3o2vx62) r10
            oOOO0O0O.o00oO0o.OoooOo0 r2 = androidx.compose.ui.platform.OooO0O0.OooO00o()
            java.lang.Object r2 = r0.OooOOOO(r2)
            androidx.compose.ui.unit.LayoutDirection r2 = (androidx.compose.ui.unit.LayoutDirection) r2
            oOOO0O0O.o00oO0o.OoooOo0 r7 = androidx.compose.ui.platform.OooO0O0.OooO0o0()
            java.lang.Object r7 = r0.OooOOOO(r7)
            oOOO0O0O.o0000Oo0.o00O0O r7 = (oOOO0O0O.o0000Oo0.o00O0O) r7
            kotlin.jvm.functions.Function0 r14 = androidx.compose.ui.node.HISPj7KHQ7.HISPj7KHQ7()
            androidx.compose.runtime.internal.HISPj7KHQ7 r8 = androidx.compose.ui.layout.DxDJysLV5r.eyd3OXAZgV(r8)
            oOOO0O0O.o00oO0o.DxDJysLV5r r15 = r0.Oooo00O()
            boolean r15 = r15 instanceof oOOO0O0O.o00oO0o.C2996DxDJysLV5r
            if (r15 == 0) goto L_0x0233
            r0.o0OOO0o()
            boolean r15 = r0.Oooo()
            if (r15 == 0) goto L_0x01fa
            r0.OooOOOo(r14)
            goto L_0x01fd
        L_0x01fa:
            r0.o00000()
        L_0x01fd:
            kotlin.jvm.functions.Function2 r9 = oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OooOOO(r0, r0, r9, r0, r10)
            androidx.compose.runtime.BsUTWEAMAI.OooO00o(r2, r9, r0)
            kotlin.jvm.functions.Function2 r2 = androidx.compose.ui.node.HISPj7KHQ7.R7N8DF4OVS()
            androidx.compose.runtime.BsUTWEAMAI.OooO00o(r7, r2, r0)
            r0.OooOo0o()
            oOOO0O0O.o00oO0o.o0OoOo0 r2 = new oOOO0O0O.o00oO0o.o0OoOo0
            r2.<init>(r0)
            r7 = 0
            r9 = 2058660585(0x7ab4aae9, float:4.6903995E35)
            oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OooOOOo(r7, r8, r2, r0, r9)
            r2 = -2137368960(0xffffffff809a5680, float:-1.4173697E-38)
            r0.o0ooOO0(r2)
            r2 = 2007028978(0x77a0d4f2, float:6.5241136E33)
            r0.o0ooOO0(r2)
            int r2 = r12 >> 3
            r2 = r2 & 14
            r7 = 0
            oOOO0O0O.o000ooo0.OooOOO0.OooOO0o(r2, r3, r0, r7, r7)
            r2 = 1
            oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OooOOoo(r0, r7, r2, r7, r7)
            goto L_0x0238
        L_0x0233:
            oOOO0O0O.HISPj7KHQ7.eyd3OXAZgV.OooOO0()
            throw r22
        L_0x0237:
            r7 = r14
        L_0x0238:
            r0.OooOo(r7)
            float r2 = ThreeLineBaselineFirstOffset
            oOOO0O0O.o000Ooo.DxDJysLV5r r7 = new oOOO0O0O.o000Ooo.DxDJysLV5r
            r7.<init>(r2)
            float r8 = ThreeLineBaselineSecondOffset
            oOOO0O0O.o000Ooo.DxDJysLV5r r9 = new oOOO0O0O.o000Ooo.DxDJysLV5r
            r9.<init>(r8)
            float r8 = ThreeLineBaselineThirdOffset
            oOOO0O0O.o000Ooo.DxDJysLV5r r10 = new oOOO0O0O.o000Ooo.DxDJysLV5r
            r10.<init>(r8)
            oOOO0O0O.o000Ooo.DxDJysLV5r[] r7 = new oOOO0O0O.o000Ooo.C1482DxDJysLV5r[]{r7, r9, r10}
            java.util.List r7 = oOOO0O0O.oO0oO0.OooOO0O.o00Ooo(r7)
            oOOO0O0O.o000000o.OooO0O0 r14 = oOOO0O0O.OooooOo.C0974OooOoo.HISPj7KHQ7(r1, r11)
            float r15 = ContentLeftPadding
            float r17 = ContentRightPadding
            r16 = 0
            r18 = 0
            r19 = 10
            oOOO0O0O.o000000o.OooO0O0 r8 = oOOO0O0O.oO0oOoO0.C8368OooOo0o.OoooO00(r14, r15, r16, r17, r18, r19)
            androidx.compose.material.ThreeLine$ListItem$1$2 r1 = new androidx.compose.material.ThreeLine$ListItem$1$2
            r1.<init>(r6, r12, r4, r5)
            r9 = -318094245(0xffffffffed0a445b, float:-2.674473E27)
            androidx.compose.runtime.internal.HISPj7KHQ7 r9 = oOOO0O0O.o0O0O00.HISPj7KHQ7.Wja3o2vx62(r0, r9, r1)
            r1 = 384(0x180, float:5.38E-43)
            r14 = 0
            r10 = r0
            r15 = r11
            r11 = r1
            r1 = r12
            r12 = r14
            androidx.compose.material.DxDJysLV5r.OyIbF7L6XB(r7, r8, r9, r10, r11, r12)
            if (r13 == 0) goto L_0x02a2
            float r18 = ThreeLineTrailingTopPadding
            float r7 = r2 - r18
            float r19 = TrailingRightPadding
            r17 = 0
            r20 = 0
            r21 = 9
            r16 = r15
            oOOO0O0O.o000000o.OooO0O0 r8 = oOOO0O0O.oO0oOoO0.C8368OooOo0o.OoooO00(r16, r17, r18, r19, r20, r21)
            int r1 = r1 >> 9
            r1 = r1 & 896(0x380, float:1.256E-42)
            r11 = r1 | 54
            r12 = 0
            r9 = r29
            r10 = r0
            androidx.compose.material.DxDJysLV5r.OooO00o(r7, r8, r9, r10, r11, r12)
        L_0x02a2:
            r1 = 0
            r2 = 1
            oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OooOOoo(r0, r1, r1, r1, r2)
            r0.OooOo(r1)
            r0.OooOo(r1)
            r2 = r30
        L_0x02af:
            androidx.compose.runtime.OooO0Oo r10 = r0.OooOoo0()
            if (r10 != 0) goto L_0x02b6
            goto L_0x02cf
        L_0x02b6:
            androidx.compose.material.ThreeLine$ListItem$2 r11 = new androidx.compose.material.ThreeLine$ListItem$2
            r0 = r11
            r1 = r23
            r3 = r25
            r4 = r26
            r5 = r27
            r6 = r28
            r7 = r29
            r8 = r31
            r9 = r32
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            r10.OooOoO0(r11)
        L_0x02cf:
            return
        L_0x02d0:
            oOOO0O0O.HISPj7KHQ7.eyd3OXAZgV.OooOO0()
            throw r22
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material.C0342Ooooo0o.HISPj7KHQ7(oOOO0O0O.o000000o.OooO0O0, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, oOOO0O0O.o00oO0o.cWbN6pumKk, int, int):void");
    }
}
