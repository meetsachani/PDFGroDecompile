package androidx.compose.material;

/* renamed from: androidx.compose.material.OooooOO  reason: case insensitive filesystem */
public final class C0344OooooOO {
    private static final float ContentLeftPadding;
    private static final float ContentRightPadding;
    public static final C0344OooooOO HISPj7KHQ7 = new Object();
    private static final float IconLeftPadding;
    private static final float IconMinPaddedWidth = ((float) 40);
    private static final float IconVerticalPadding;
    private static final float MinHeight = ((float) 64);
    private static final float MinHeightWithIcon = ((float) 72);
    private static final float OverlineBaselineOffset = ((float) 24);
    private static final float OverlineToPrimaryBaselineOffset;
    private static final float PrimaryBaselineOffsetNoIcon = ((float) 28);
    private static final float PrimaryBaselineOffsetWithIcon = ((float) 32);
    private static final float PrimaryToSecondaryBaselineOffsetNoIcon;
    private static final float PrimaryToSecondaryBaselineOffsetWithIcon;
    /* access modifiers changed from: private */
    public static final float TrailingRightPadding;

    /* JADX WARNING: type inference failed for: r0v0, types: [androidx.compose.material.OooooOO, java.lang.Object] */
    static {
        float f = (float) 16;
        IconLeftPadding = f;
        IconVerticalPadding = f;
        ContentLeftPadding = f;
        ContentRightPadding = f;
        float f2 = (float) 20;
        OverlineToPrimaryBaselineOffset = f2;
        PrimaryToSecondaryBaselineOffsetNoIcon = f2;
        PrimaryToSecondaryBaselineOffsetWithIcon = f2;
        TrailingRightPadding = f;
    }

    /* JADX WARNING: Removed duplicated region for block: B:123:0x02fe  */
    /* JADX WARNING: Removed duplicated region for block: B:127:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:63:0x00b5  */
    /* JADX WARNING: Removed duplicated region for block: B:65:0x00bc  */
    /* JADX WARNING: Removed duplicated region for block: B:76:0x00e0  */
    /* JADX WARNING: Removed duplicated region for block: B:77:0x00e6  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void HISPj7KHQ7(oOOO0O0O.o000000o.OooO0O0 r24, kotlin.jvm.functions.Function2 r25, kotlin.jvm.functions.Function2 r26, kotlin.jvm.functions.Function2 r27, kotlin.jvm.functions.Function2 r28, kotlin.jvm.functions.Function2 r29, oOOO0O0O.o00oO0o.C3061cWbN6pumKk r30, int r31, int r32) {
        /*
            r23 = this;
            r3 = r25
            r4 = r26
            r5 = r27
            r6 = r28
            r7 = r29
            r8 = r31
            java.lang.String r0 = "text"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r4, r0)
            r0 = r30
            androidx.compose.runtime.DxDJysLV5r r0 = (androidx.compose.runtime.DxDJysLV5r) r0
            r1 = -1340612993(0xffffffffb017de7f, float:-5.5249666E-10)
            r0.o0ooOOo(r1)
            r1 = r32 & 1
            r2 = 2
            if (r1 == 0) goto L_0x0026
            r9 = r8 | 6
            r10 = r9
            r9 = r24
            goto L_0x003a
        L_0x0026:
            r9 = r8 & 14
            if (r9 != 0) goto L_0x0037
            r9 = r24
            boolean r10 = r0.OooO0oO(r9)
            if (r10 == 0) goto L_0x0034
            r10 = 4
            goto L_0x0035
        L_0x0034:
            r10 = r2
        L_0x0035:
            r10 = r10 | r8
            goto L_0x003a
        L_0x0037:
            r9 = r24
            r10 = r8
        L_0x003a:
            r11 = r32 & 2
            if (r11 == 0) goto L_0x0041
            r10 = r10 | 48
            goto L_0x0051
        L_0x0041:
            r11 = r8 & 112(0x70, float:1.57E-43)
            if (r11 != 0) goto L_0x0051
            boolean r11 = r0.OooO0oO(r3)
            if (r11 == 0) goto L_0x004e
            r11 = 32
            goto L_0x0050
        L_0x004e:
            r11 = 16
        L_0x0050:
            r10 = r10 | r11
        L_0x0051:
            r11 = r32 & 4
            if (r11 == 0) goto L_0x0058
            r10 = r10 | 384(0x180, float:5.38E-43)
            goto L_0x0068
        L_0x0058:
            r11 = r8 & 896(0x380, float:1.256E-42)
            if (r11 != 0) goto L_0x0068
            boolean r11 = r0.OooO0oO(r4)
            if (r11 == 0) goto L_0x0065
            r11 = 256(0x100, float:3.59E-43)
            goto L_0x0067
        L_0x0065:
            r11 = 128(0x80, float:1.794E-43)
        L_0x0067:
            r10 = r10 | r11
        L_0x0068:
            r11 = r32 & 8
            if (r11 == 0) goto L_0x006f
            r10 = r10 | 3072(0xc00, float:4.305E-42)
            goto L_0x007f
        L_0x006f:
            r11 = r8 & 7168(0x1c00, float:1.0045E-41)
            if (r11 != 0) goto L_0x007f
            boolean r11 = r0.OooO0oO(r5)
            if (r11 == 0) goto L_0x007c
            r11 = 2048(0x800, float:2.87E-42)
            goto L_0x007e
        L_0x007c:
            r11 = 1024(0x400, float:1.435E-42)
        L_0x007e:
            r10 = r10 | r11
        L_0x007f:
            r11 = r32 & 16
            if (r11 == 0) goto L_0x0086
            r10 = r10 | 24576(0x6000, float:3.4438E-41)
            goto L_0x0098
        L_0x0086:
            r11 = 57344(0xe000, float:8.0356E-41)
            r11 = r11 & r8
            if (r11 != 0) goto L_0x0098
            boolean r11 = r0.OooO0oO(r6)
            if (r11 == 0) goto L_0x0095
            r11 = 16384(0x4000, float:2.2959E-41)
            goto L_0x0097
        L_0x0095:
            r11 = 8192(0x2000, float:1.14794E-41)
        L_0x0097:
            r10 = r10 | r11
        L_0x0098:
            r11 = r32 & 32
            if (r11 == 0) goto L_0x00a0
            r11 = 196608(0x30000, float:2.75506E-40)
        L_0x009e:
            r10 = r10 | r11
            goto L_0x00b1
        L_0x00a0:
            r11 = 458752(0x70000, float:6.42848E-40)
            r11 = r11 & r8
            if (r11 != 0) goto L_0x00b1
            boolean r11 = r0.OooO0oO(r7)
            if (r11 == 0) goto L_0x00ae
            r11 = 131072(0x20000, float:1.83671E-40)
            goto L_0x009e
        L_0x00ae:
            r11 = 65536(0x10000, float:9.18355E-41)
            goto L_0x009e
        L_0x00b1:
            r11 = r32 & 64
            if (r11 == 0) goto L_0x00bc
            r11 = 1572864(0x180000, float:2.204052E-39)
            r10 = r10 | r11
            r15 = r23
        L_0x00ba:
            r14 = r10
            goto L_0x00d0
        L_0x00bc:
            r11 = 3670016(0x380000, float:5.142788E-39)
            r11 = r11 & r8
            r15 = r23
            if (r11 != 0) goto L_0x00ba
            boolean r11 = r0.OooO0oO(r15)
            if (r11 == 0) goto L_0x00cc
            r11 = 1048576(0x100000, float:1.469368E-39)
            goto L_0x00ce
        L_0x00cc:
            r11 = 524288(0x80000, float:7.34684E-40)
        L_0x00ce:
            r10 = r10 | r11
            goto L_0x00ba
        L_0x00d0:
            r10 = 2995931(0x2db6db, float:4.198194E-39)
            r10 = r10 & r14
            r11 = 599186(0x92492, float:8.39638E-40)
            if (r10 != r11) goto L_0x00e6
            boolean r10 = r0.OoooO0()
            if (r10 != 0) goto L_0x00e0
            goto L_0x00e6
        L_0x00e0:
            r0.o0OoOo0()
            r2 = r9
            goto L_0x02f7
        L_0x00e6:
            oOOO0O0O.o000000o.OyIbF7L6XB r10 = oOOO0O0O.o000000o.OyIbF7L6XB.o0000OO0
            if (r1 == 0) goto L_0x00ec
            r1 = r10
            goto L_0x00ed
        L_0x00ec:
            r1 = r9
        L_0x00ed:
            if (r3 != 0) goto L_0x00f3
            float r9 = MinHeight
        L_0x00f1:
            r13 = r9
            goto L_0x00f6
        L_0x00f3:
            float r9 = MinHeightWithIcon
            goto L_0x00f1
        L_0x00f6:
            r9 = 0
            oOOO0O0O.o000000o.OooO0O0 r2 = androidx.compose.foundation.layout.OooO.SJowARcXwM(r1, r13, r9, r2)
            r9 = 693286680(0x2952b718, float:4.6788176E-14)
            r0.o0ooOO0(r9)
            oOOO0O0O.OooooOo.R7N8DF4OVS r9 = androidx.compose.foundation.layout.Wja3o2vx62.BsUTWEAMAI()
            oOOO0O0O.o000000o.eyd3OXAZgV r11 = oOOO0O0O.o000000o.C1079HISPj7KHQ7.OooO0OO()
            oOOO0O0O.o0000OO.OooOOO0 r9 = androidx.compose.foundation.layout.C0297OooO0oo.HISPj7KHQ7(r9, r11, r0)
            r11 = -1323940314(0xffffffffb1164626, float:-2.1867748E-9)
            r0.o0ooOO0(r11)
            oOOO0O0O.o00oO0o.OoooOo0 r12 = androidx.compose.ui.platform.OooO0O0.BsUTWEAMAI()
            java.lang.Object r12 = r0.OooOOOO(r12)
            oOOO0O0O.o000Ooo.Wja3o2vx62 r12 = (oOOO0O0O.o000Ooo.C1491Wja3o2vx62) r12
            oOOO0O0O.o00oO0o.OoooOo0 r11 = androidx.compose.ui.platform.OooO0O0.OooO00o()
            java.lang.Object r11 = r0.OooOOOO(r11)
            androidx.compose.ui.unit.LayoutDirection r11 = (androidx.compose.ui.unit.LayoutDirection) r11
            r30 = r1
            oOOO0O0O.o00oO0o.OoooOo0 r1 = androidx.compose.ui.platform.OooO0O0.OooO0o0()
            java.lang.Object r1 = r0.OooOOOO(r1)
            oOOO0O0O.o0000Oo0.o00O0O r1 = (oOOO0O0O.o0000Oo0.o00O0O) r1
            androidx.compose.ui.node.HISPj7KHQ7 r16 = oOOO0O0O.o0000OOo.C1197HISPj7KHQ7.cWbN6pumKk
            r16.getClass()
            kotlin.jvm.functions.Function0 r8 = androidx.compose.ui.node.HISPj7KHQ7.HISPj7KHQ7()
            androidx.compose.runtime.internal.HISPj7KHQ7 r2 = androidx.compose.ui.layout.DxDJysLV5r.eyd3OXAZgV(r2)
            oOOO0O0O.o00oO0o.DxDJysLV5r r15 = r0.Oooo00O()
            boolean r15 = r15 instanceof oOOO0O0O.o00oO0o.C2996DxDJysLV5r
            r22 = 0
            if (r15 == 0) goto L_0x0318
            r0.o0OOO0o()
            boolean r15 = r0.Oooo()
            if (r15 == 0) goto L_0x0157
            r0.OooOOOo(r8)
            goto L_0x015a
        L_0x0157:
            r0.o00000()
        L_0x015a:
            kotlin.jvm.functions.Function2 r8 = oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OooOOO(r0, r0, r9, r0, r12)
            androidx.compose.runtime.BsUTWEAMAI.OooO00o(r11, r8, r0)
            kotlin.jvm.functions.Function2 r8 = androidx.compose.ui.node.HISPj7KHQ7.R7N8DF4OVS()
            androidx.compose.runtime.BsUTWEAMAI.OooO00o(r1, r8, r0)
            r0.OooOo0o()
            oOOO0O0O.o00oO0o.o0OoOo0 r1 = new oOOO0O0O.o00oO0o.o0OoOo0
            r1.<init>(r0)
            r8 = 0
            r9 = 2058660585(0x7ab4aae9, float:4.6903995E35)
            oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OooOOOo(r8, r2, r1, r0, r9)
            r1 = -678309503(0xffffffffd791d181, float:-3.20657997E14)
            r0.o0ooOO0(r1)
            oOOO0O0O.OooooOo.OooOooO r1 = oOOO0O0O.OooooOo.C0976OooOooO.HISPj7KHQ7
            r2 = 1912737507(0x72020ee3, float:2.576067E30)
            r0.o0ooOO0(r2)
            oOOO0O0O.o000000o.OooO0O0 r15 = oOOO0O0O.OooooOo.C0974OooOoo.HISPj7KHQ7(r1, r10)
            float r16 = ContentLeftPadding
            float r18 = ContentRightPadding
            r17 = 0
            r19 = 0
            r20 = 10
            oOOO0O0O.o000000o.OooO0O0 r1 = oOOO0O0O.oO0oOoO0.C8368OooOo0o.OoooO00(r15, r16, r17, r18, r19, r20)
            r2 = -269995367(0xffffffffefe83299, float:-1.4372338E29)
            r0.o0ooOO0(r2)
            if (r3 == 0) goto L_0x024d
            float r11 = IconLeftPadding
            float r12 = IconMinPaddedWidth
            float r17 = r11 + r12
            r19 = 0
            r20 = 0
            r21 = 12
            r16 = r10
            r18 = r13
            oOOO0O0O.o000000o.OooO0O0 r15 = androidx.compose.foundation.layout.OooO.OooO0o0(r16, r17, r18, r19, r20, r21)
            float r19 = IconVerticalPadding
            r20 = 4
            r18 = 0
            r16 = r11
            r17 = r19
            oOOO0O0O.o000000o.OooO0O0 r10 = oOOO0O0O.oO0oOoO0.C8368OooOo0o.OoooO00(r15, r16, r17, r18, r19, r20)
            oOOO0O0O.o000000o.DxDJysLV5r r11 = oOOO0O0O.o000000o.C1079HISPj7KHQ7.OooO0o()
            r12 = 733328855(0x2bb5b5d7, float:1.2911294E-12)
            r0.o0ooOO0(r12)
            oOOO0O0O.o0000OO.OooOOO0 r11 = androidx.compose.foundation.layout.BsUTWEAMAI.eyd3OXAZgV(r11, r8, r0)
            r12 = -1323940314(0xffffffffb1164626, float:-2.1867748E-9)
            r0.o0ooOO0(r12)
            oOOO0O0O.o00oO0o.OoooOo0 r12 = androidx.compose.ui.platform.OooO0O0.BsUTWEAMAI()
            java.lang.Object r12 = r0.OooOOOO(r12)
            oOOO0O0O.o000Ooo.Wja3o2vx62 r12 = (oOOO0O0O.o000Ooo.C1491Wja3o2vx62) r12
            oOOO0O0O.o00oO0o.OoooOo0 r15 = androidx.compose.ui.platform.OooO0O0.OooO00o()
            java.lang.Object r15 = r0.OooOOOO(r15)
            androidx.compose.ui.unit.LayoutDirection r15 = (androidx.compose.ui.unit.LayoutDirection) r15
            oOOO0O0O.o00oO0o.OoooOo0 r2 = androidx.compose.ui.platform.OooO0O0.OooO0o0()
            java.lang.Object r2 = r0.OooOOOO(r2)
            oOOO0O0O.o0000Oo0.o00O0O r2 = (oOOO0O0O.o0000Oo0.o00O0O) r2
            kotlin.jvm.functions.Function0 r8 = androidx.compose.ui.node.HISPj7KHQ7.HISPj7KHQ7()
            androidx.compose.runtime.internal.HISPj7KHQ7 r10 = androidx.compose.ui.layout.DxDJysLV5r.eyd3OXAZgV(r10)
            oOOO0O0O.o00oO0o.DxDJysLV5r r9 = r0.Oooo00O()
            boolean r9 = r9 instanceof oOOO0O0O.o00oO0o.C2996DxDJysLV5r
            if (r9 == 0) goto L_0x0249
            r0.o0OOO0o()
            boolean r9 = r0.Oooo()
            if (r9 == 0) goto L_0x0210
            r0.OooOOOo(r8)
            goto L_0x0213
        L_0x0210:
            r0.o00000()
        L_0x0213:
            kotlin.jvm.functions.Function2 r8 = oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OooOOO(r0, r0, r11, r0, r12)
            androidx.compose.runtime.BsUTWEAMAI.OooO00o(r15, r8, r0)
            kotlin.jvm.functions.Function2 r8 = androidx.compose.ui.node.HISPj7KHQ7.R7N8DF4OVS()
            androidx.compose.runtime.BsUTWEAMAI.OooO00o(r2, r8, r0)
            r0.OooOo0o()
            oOOO0O0O.o00oO0o.o0OoOo0 r2 = new oOOO0O0O.o00oO0o.o0OoOo0
            r2.<init>(r0)
            r8 = 0
            r9 = 2058660585(0x7ab4aae9, float:4.6903995E35)
            oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OooOOOo(r8, r10, r2, r0, r9)
            r2 = -2137368960(0xffffffff809a5680, float:-1.4173697E-38)
            r0.o0ooOO0(r2)
            r2 = 1698757508(0x6540fb84, float:5.6958376E22)
            r0.o0ooOO0(r2)
            int r2 = r14 >> 3
            r2 = r2 & 14
            r8 = 0
            oOOO0O0O.o000ooo0.OooOOO0.OooOO0o(r2, r3, r0, r8, r8)
            r2 = 1
            oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OooOOoo(r0, r8, r2, r8, r8)
            goto L_0x024d
        L_0x0249:
            oOOO0O0O.HISPj7KHQ7.eyd3OXAZgV.OooOO0()
            throw r22
        L_0x024d:
            r0.OooOo(r8)
            if (r6 == 0) goto L_0x028b
            r2 = -269994745(0xffffffffefe83507, float:-1.4372926E29)
            r0.o0ooOO0(r2)
            float r2 = OverlineBaselineOffset
            oOOO0O0O.o000Ooo.DxDJysLV5r r8 = new oOOO0O0O.o000Ooo.DxDJysLV5r
            r8.<init>(r2)
            float r2 = OverlineToPrimaryBaselineOffset
            oOOO0O0O.o000Ooo.DxDJysLV5r r9 = new oOOO0O0O.o000Ooo.DxDJysLV5r
            r9.<init>(r2)
            oOOO0O0O.o000Ooo.DxDJysLV5r[] r2 = new oOOO0O0O.o000Ooo.C1482DxDJysLV5r[]{r8, r9}
            java.util.List r9 = oOOO0O0O.oO0oO0.OooOO0O.o00Ooo(r2)
            androidx.compose.material.TwoLine$ListItem$1$2 r2 = new androidx.compose.material.TwoLine$ListItem$1$2
            r2.<init>(r6, r14, r4)
            r8 = -1675021441(0xffffffff9c29337f, float:-5.5983967E-22)
            androidx.compose.runtime.internal.HISPj7KHQ7 r11 = oOOO0O0O.o0O0O00.HISPj7KHQ7.Wja3o2vx62(r0, r8, r2)
            r2 = 384(0x180, float:5.38E-43)
            r8 = 0
            r10 = r1
            r12 = r0
            r15 = r13
            r13 = r2
            r2 = r14
            r14 = r8
            androidx.compose.material.DxDJysLV5r.OyIbF7L6XB(r9, r10, r11, r12, r13, r14)
            r1 = 0
            r0.OooOo(r1)
            goto L_0x02cb
        L_0x028b:
            r15 = r13
            r2 = r14
            r8 = -269994465(0xffffffffefe8361f, float:-1.437319E29)
            r0.o0ooOO0(r8)
            if (r3 == 0) goto L_0x0298
            float r8 = PrimaryBaselineOffsetWithIcon
            goto L_0x029a
        L_0x0298:
            float r8 = PrimaryBaselineOffsetNoIcon
        L_0x029a:
            oOOO0O0O.o000Ooo.DxDJysLV5r r9 = new oOOO0O0O.o000Ooo.DxDJysLV5r
            r9.<init>(r8)
            if (r3 == 0) goto L_0x02a4
            float r8 = PrimaryToSecondaryBaselineOffsetWithIcon
            goto L_0x02a6
        L_0x02a4:
            float r8 = PrimaryToSecondaryBaselineOffsetNoIcon
        L_0x02a6:
            oOOO0O0O.o000Ooo.DxDJysLV5r r10 = new oOOO0O0O.o000Ooo.DxDJysLV5r
            r10.<init>(r8)
            oOOO0O0O.o000Ooo.DxDJysLV5r[] r8 = new oOOO0O0O.o000Ooo.C1482DxDJysLV5r[]{r9, r10}
            java.util.List r9 = oOOO0O0O.oO0oO0.OooOO0O.o00Ooo(r8)
            androidx.compose.material.TwoLine$ListItem$1$3 r8 = new androidx.compose.material.TwoLine$ListItem$1$3
            r8.<init>(r4, r2, r5)
            r10 = 993836488(0x3b3cbdc8, float:0.0028799642)
            androidx.compose.runtime.internal.HISPj7KHQ7 r11 = oOOO0O0O.o0O0O00.HISPj7KHQ7.Wja3o2vx62(r0, r10, r8)
            r13 = 384(0x180, float:5.38E-43)
            r14 = 0
            r10 = r1
            r12 = r0
            androidx.compose.material.DxDJysLV5r.OyIbF7L6XB(r9, r10, r11, r12, r13, r14)
            r1 = 0
            r0.OooOo(r1)
        L_0x02cb:
            if (r7 == 0) goto L_0x02ea
            if (r3 == 0) goto L_0x02d3
            float r1 = PrimaryBaselineOffsetWithIcon
        L_0x02d1:
            r9 = r1
            goto L_0x02d6
        L_0x02d3:
            float r1 = PrimaryBaselineOffsetNoIcon
            goto L_0x02d1
        L_0x02d6:
            androidx.compose.material.TwoLine$ListItem$1$4 r1 = new androidx.compose.material.TwoLine$ListItem$1$4
            r1.<init>(r15, r7, r2)
            r2 = -1696992176(0xffffffff9ad9f450, float:-9.0143805E-23)
            androidx.compose.runtime.internal.HISPj7KHQ7 r11 = oOOO0O0O.o0O0O00.HISPj7KHQ7.Wja3o2vx62(r0, r2, r1)
            r14 = 2
            r10 = 0
            r13 = 384(0x180, float:5.38E-43)
            r12 = r0
            androidx.compose.material.DxDJysLV5r.OooO00o(r9, r10, r11, r12, r13, r14)
        L_0x02ea:
            r1 = 0
            r2 = 1
            oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OooOOoo(r0, r1, r1, r1, r2)
            r0.OooOo(r1)
            r0.OooOo(r1)
            r2 = r30
        L_0x02f7:
            androidx.compose.runtime.OooO0Oo r10 = r0.OooOoo0()
            if (r10 != 0) goto L_0x02fe
            goto L_0x0317
        L_0x02fe:
            androidx.compose.material.TwoLine$ListItem$2 r11 = new androidx.compose.material.TwoLine$ListItem$2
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
        L_0x0317:
            return
        L_0x0318:
            oOOO0O0O.HISPj7KHQ7.eyd3OXAZgV.OooOO0()
            throw r22
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material.C0344OooooOO.HISPj7KHQ7(oOOO0O0O.o000000o.OooO0O0, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, oOOO0O0O.o00oO0o.cWbN6pumKk, int, int):void");
    }
}
