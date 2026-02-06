package androidx.compose.foundation;

import androidx.compose.runtime.DxDJysLV5r;
import androidx.compose.ui.draw.HISPj7KHQ7;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o000000o.OooO0O0;
import oOOO0O0O.o00000O0.Wja3o2vx62;
import oOOO0O0O.o00000O0.cWbN6pumKk;
import oOOO0O0O.o00000Oo.C1089OooO0Oo;
import oOOO0O0O.o00000Oo.C1113Oooo0o;
import oOOO0O0O.o0000OOo.C1211OooOoO0;
import oOOO0O0O.o00oO0o.C3058R7N8DF4OVS;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class BorderKt$border$2 extends Lambda implements Function3<OooO0O0, C3061cWbN6pumKk, Integer, OooO0O0> {
    final /* synthetic */ C1089OooO0Oo $brush;
    final /* synthetic */ C1113Oooo0o $shape;
    final /* synthetic */ float $width;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public BorderKt$border$2(float f, C1113Oooo0o oooo0o, C1089OooO0Oo oooO0Oo) {
        super(3);
        this.$width = f;
        this.$shape = oooo0o;
        this.$brush = oooO0Oo;
    }

    public final OooO0O0 invoke(OooO0O0 oooO0O0, C3061cWbN6pumKk cwbn6pumkk, int i) {
        C8255OooO0o0.OooOOO0(oooO0O0, "$this$composed");
        DxDJysLV5r dxDJysLV5r = (DxDJysLV5r) cwbn6pumkk;
        Object cWbN6pumKk = C0810OooO0o.cWbN6pumKk(dxDJysLV5r, -1498088849, -492369756);
        if (cWbN6pumKk == C3058R7N8DF4OVS.HISPj7KHQ7()) {
            cWbN6pumKk = new Object();
            dxDJysLV5r.o000000(cWbN6pumKk);
        }
        dxDJysLV5r.OooOo(false);
        final C1211OooOoO0 oooOoO0 = (C1211OooOoO0) cWbN6pumKk;
        final float f = this.$width;
        final C1113Oooo0o oooo0o = this.$shape;
        final C1089OooO0Oo oooO0Oo = this.$brush;
        OooO0O0 OoooO0O = oooO0O0.OoooO0O(HISPj7KHQ7.Wja3o2vx62(new Function1<Wja3o2vx62, cWbN6pumKk>() {
            /* JADX WARNING: Code restructure failed: missing block: B:49:0x019d, code lost:
                if (r5 == false) goto L_0x01a3;
             */
            /* JADX WARNING: Removed duplicated region for block: B:47:0x018c  */
            /* JADX WARNING: Removed duplicated region for block: B:54:0x01c7  */
            /* Code decompiled incorrectly, please refer to instructions dump. */
            public final oOOO0O0O.o00000O0.cWbN6pumKk invoke(oOOO0O0O.o00000O0.Wja3o2vx62 r40) {
                /*
                    r39 = this;
                    r0 = r39
                    r1 = r40
                    java.lang.String r2 = "$this$drawWithCache"
                    oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r1, r2)
                    float r2 = r2
                    float r3 = r40.R7N8DF4OVS()
                    float r3 = r3 * r2
                    r2 = 0
                    int r3 = (r3 > r2 ? 1 : (r3 == r2 ? 0 : -1))
                    if (r3 < 0) goto L_0x0404
                    long r3 = r40.SJowARcXwM()
                    float r3 = oOOO0O0O.o00000OO.R7N8DF4OVS.R7N8DF4OVS(r3)
                    int r2 = (r3 > r2 ? 1 : (r3 == r2 ? 0 : -1))
                    if (r2 <= 0) goto L_0x0404
                    float r2 = r2
                    float r3 = oOOO0O0O.o000Ooo.C1482DxDJysLV5r.Hairline
                    boolean r2 = oOOO0O0O.o000Ooo.C1482DxDJysLV5r.eyd3OXAZgV(r2, r3)
                    if (r2 == 0) goto L_0x0030
                    r2 = 1065353216(0x3f800000, float:1.0)
                    goto L_0x003d
                L_0x0030:
                    float r2 = r2
                    float r3 = r40.R7N8DF4OVS()
                    float r3 = r3 * r2
                    double r2 = (double) r3
                    double r2 = java.lang.Math.ceil(r2)
                    float r2 = (float) r2
                L_0x003d:
                    long r3 = r40.SJowARcXwM()
                    float r3 = oOOO0O0O.o00000OO.R7N8DF4OVS.R7N8DF4OVS(r3)
                    r4 = 2
                    float r4 = (float) r4
                    float r3 = r3 / r4
                    double r5 = (double) r3
                    double r5 = java.lang.Math.ceil(r5)
                    float r3 = (float) r5
                    float r2 = java.lang.Math.min(r2, r3)
                    float r3 = r2 / r4
                    long r12 = oOOO0O0O.HISPj7KHQ7.Wja3o2vx62.BsUTWEAMAI(r3, r3)
                    long r5 = r40.SJowARcXwM()
                    float r5 = oOOO0O0O.o00000OO.R7N8DF4OVS.cWbN6pumKk(r5)
                    float r5 = r5 - r2
                    long r6 = r40.SJowARcXwM()
                    float r6 = oOOO0O0O.o00000OO.R7N8DF4OVS.BsUTWEAMAI(r6)
                    float r6 = r6 - r2
                    long r14 = oOOO0O0O.o00O00O.HISPj7KHQ7.SJowARcXwM(r5, r6)
                    float r8 = r2 * r4
                    long r4 = r40.SJowARcXwM()
                    float r4 = oOOO0O0O.o00000OO.R7N8DF4OVS.R7N8DF4OVS(r4)
                    int r4 = (r8 > r4 ? 1 : (r8 == r4 ? 0 : -1))
                    if (r4 <= 0) goto L_0x007e
                    r4 = 1
                    goto L_0x007f
                L_0x007e:
                    r4 = 0
                L_0x007f:
                    oOOO0O0O.o00000Oo.Oooo0o r6 = r3
                    long r9 = r40.SJowARcXwM()
                    androidx.compose.ui.unit.LayoutDirection r7 = r40.getLayoutDirection()
                    oOOO0O0O.o00000Oo.OooOo0o r6 = r6.HISPj7KHQ7(r9, r7, r1)
                    boolean r7 = r6 instanceof oOOO0O0O.o00000Oo.OooOo00
                    if (r7 == 0) goto L_0x0310
                    oOOO0O0O.o0000OOo.OooOoO0 r2 = r8
                    oOOO0O0O.o00000Oo.OooO0Oo r3 = r4
                    oOOO0O0O.o00000Oo.OooOo00 r6 = (oOOO0O0O.o00000Oo.OooOo00) r6
                    if (r4 == 0) goto L_0x00a4
                    androidx.compose.foundation.BorderKt$drawGenericBorder$1 r2 = new androidx.compose.foundation.BorderKt$drawGenericBorder$1
                    r2.<init>(r6, r3)
                    oOOO0O0O.o00000O0.cWbN6pumKk r1 = r1.Wja3o2vx62(r2)
                    goto L_0x030c
                L_0x00a4:
                    boolean r4 = r3 instanceof oOOO0O0O.o00000Oo.C1115Oooo0oO
                    r7 = 0
                    if (r4 == 0) goto L_0x00db
                    int r4 = oOOO0O0O.o00000Oo.C1095OooOOo.Alpha8
                    r9 = r3
                    oOOO0O0O.o00000Oo.Oooo0oO r9 = (oOOO0O0O.o00000Oo.C1115Oooo0oO) r9
                    long r9 = r9.Wja3o2vx62()
                    int r12 = oOOO0O0O.o00000Oo.OooO00o.SrcIn
                    int r13 = android.os.Build.VERSION.SDK_INT
                    r14 = 29
                    if (r13 < r14) goto L_0x00c5
                    oOOO0O0O.o00000Oo.OooO0O0 r13 = oOOO0O0O.o00000Oo.OooO0O0.HISPj7KHQ7
                    android.graphics.BlendModeColorFilter r9 = r13.HISPj7KHQ7(r9, r12)
                    goto L_0x00d3
                L_0x00c5:
                    android.graphics.PorterDuffColorFilter r13 = new android.graphics.PorterDuffColorFilter
                    int r9 = oOOO0O0O.o0ooO00o.C6676OooO0o.o0000O00(r9)
                    android.graphics.PorterDuff$Mode r10 = oOOO0O0O.o00O0O.SJowARcXwM.Oooo0OO(r12)
                    r13.<init>(r9, r10)
                    r9 = r13
                L_0x00d3:
                    oOOO0O0O.o00000Oo.OooOO0o r10 = new oOOO0O0O.o00000Oo.OooOO0o
                    r10.<init>(r9)
                    r19 = r10
                    goto L_0x00e1
                L_0x00db:
                    int r4 = oOOO0O0O.o00000Oo.C1095OooOOo.Argb8888
                    r19 = r7
                L_0x00e1:
                    oOOO0O0O.o00000Oo.OooOoO r9 = r6.HISPj7KHQ7()
                    oOOO0O0O.o00000Oo.cWbN6pumKk r9 = (oOOO0O0O.o00000Oo.cWbN6pumKk) r9
                    oOOO0O0O.o00000OO.DxDJysLV5r r15 = r9.cWbN6pumKk()
                    java.lang.Object r9 = r2.HISPj7KHQ7()
                    oOOO0O0O.Ooooo0o.DxDJysLV5r r9 = (oOOO0O0O.Ooooo0o.C0887DxDJysLV5r) r9
                    if (r9 != 0) goto L_0x00fb
                    oOOO0O0O.Ooooo0o.DxDJysLV5r r9 = new oOOO0O0O.Ooooo0o.DxDJysLV5r
                    r9.<init>()
                    r2.Wja3o2vx62(r9)
                L_0x00fb:
                    oOOO0O0O.o00000Oo.OooOoO r2 = r9.cWbN6pumKk()
                    r10 = r2
                    oOOO0O0O.o00000Oo.cWbN6pumKk r10 = (oOOO0O0O.o00000Oo.cWbN6pumKk) r10
                    r10.OooOO0()
                    r10.eyd3OXAZgV(r15)
                    oOOO0O0O.o00000Oo.OooOoO r12 = r6.HISPj7KHQ7()
                    int r13 = oOOO0O0O.o00000Oo.C1106OooOooO.Difference
                    r10.OooO0Oo(r10, r12, r13)
                    kotlin.jvm.internal.Ref$ObjectRef r14 = new kotlin.jvm.internal.Ref$ObjectRef
                    r14.<init>()
                    float r10 = r15.OooO0o0()
                    double r12 = (double) r10
                    double r12 = java.lang.Math.ceil(r12)
                    float r10 = (float) r12
                    int r10 = (int) r10
                    float r12 = r15.SJowARcXwM()
                    double r12 = (double) r12
                    double r12 = java.lang.Math.ceil(r12)
                    float r12 = (float) r12
                    int r12 = (int) r12
                    long r20 = oOOO0O0O.oOOoOoOO.C9591OooOO0o.eyd3OXAZgV(r10, r12)
                    oOOO0O0O.o00000Oo.OooOOo0 r10 = r9.imageBitmap
                    oOOO0O0O.o00000Oo.OooO0o r12 = r9.canvas
                    if (r10 == 0) goto L_0x0149
                    r13 = r10
                    oOOO0O0O.o00000Oo.DxDJysLV5r r13 = (oOOO0O0O.o00000Oo.C1087DxDJysLV5r) r13
                    int r13 = r13.Wja3o2vx62()
                    oOOO0O0O.o00000Oo.OooOOo r5 = new oOOO0O0O.o00000Oo.OooOOo
                    r5.<init>(r13)
                    goto L_0x014a
                L_0x0149:
                    r5 = r7
                L_0x014a:
                    int r13 = oOOO0O0O.o00000Oo.C1095OooOOo.Argb8888
                    if (r5 != 0) goto L_0x0152
                    r5 = 0
                    goto L_0x015a
                L_0x0152:
                    int r5 = r5.SJowARcXwM()
                    boolean r5 = oOOO0O0O.o00000Oo.C1095OooOOo.cWbN6pumKk(r5, r13)
                L_0x015a:
                    if (r5 != 0) goto L_0x0173
                    if (r10 == 0) goto L_0x016a
                    r5 = r10
                    oOOO0O0O.o00000Oo.DxDJysLV5r r5 = (oOOO0O0O.o00000Oo.C1087DxDJysLV5r) r5
                    int r5 = r5.Wja3o2vx62()
                    oOOO0O0O.o00000Oo.OooOOo r7 = new oOOO0O0O.o00000Oo.OooOOo
                    r7.<init>(r5)
                L_0x016a:
                    boolean r5 = oOOO0O0O.o00000Oo.C1095OooOOo.R7N8DF4OVS(r4, r7)
                    if (r5 == 0) goto L_0x0171
                    goto L_0x0173
                L_0x0171:
                    r5 = 0
                    goto L_0x0174
                L_0x0173:
                    r5 = 1
                L_0x0174:
                    if (r10 == 0) goto L_0x01a3
                    if (r12 == 0) goto L_0x01a3
                    long r16 = r40.SJowARcXwM()
                    float r7 = oOOO0O0O.o00000OO.R7N8DF4OVS.cWbN6pumKk(r16)
                    r13 = r10
                    oOOO0O0O.o00000Oo.DxDJysLV5r r13 = (oOOO0O0O.o00000Oo.C1087DxDJysLV5r) r13
                    int r11 = r13.DxDJysLV5r()
                    float r11 = (float) r11
                    int r7 = (r7 > r11 ? 1 : (r7 == r11 ? 0 : -1))
                    if (r7 > 0) goto L_0x01a3
                    long r16 = r40.SJowARcXwM()
                    float r7 = oOOO0O0O.o00000OO.R7N8DF4OVS.BsUTWEAMAI(r16)
                    int r11 = r13.eyd3OXAZgV()
                    float r11 = (float) r11
                    int r7 = (r7 > r11 ? 1 : (r7 == r11 ? 0 : -1))
                    if (r7 > 0) goto L_0x01a3
                    if (r5 != 0) goto L_0x01a0
                    goto L_0x01a3
                L_0x01a0:
                    r4 = r10
                    r11 = r12
                    goto L_0x01c1
                L_0x01a3:
                    r5 = 32
                    long r10 = r20 >> r5
                    int r5 = (int) r10
                    r10 = 4294967295(0xffffffff, double:2.1219957905E-314)
                    long r10 = r20 & r10
                    int r7 = (int) r10
                    r10 = 24
                    oOOO0O0O.o00000Oo.DxDJysLV5r r10 = oOOO0O0O.oO0oOO0O.C8253OooO0Oo.OyIbF7L6XB(r5, r7, r4, r10)
                    r9.imageBitmap = r10
                    oOOO0O0O.o00000Oo.Wja3o2vx62 r12 = oOOO0O0O.o0OoooOo.C5505OooOOO0.OooOo(r10)
                    r9.canvas = r12
                    goto L_0x01a0
                L_0x01c1:
                    oOOO0O0O.o0000Ooo.eyd3OXAZgV r5 = r9.canvasDrawScope
                    if (r5 != 0) goto L_0x01cf
                    oOOO0O0O.o0000Ooo.eyd3OXAZgV r5 = new oOOO0O0O.o0000Ooo.eyd3OXAZgV
                    r5.<init>()
                    r9.canvasDrawScope = r5
                L_0x01cf:
                    r34 = r5
                    long r9 = oOOO0O0O.oOOoOoOO.C9591OooOO0o.Oooo0oo(r20)
                    androidx.compose.ui.unit.LayoutDirection r5 = r40.getLayoutDirection()
                    oOOO0O0O.o0000Ooo.HISPj7KHQ7 r7 = r34.BsUTWEAMAI()
                    oOOO0O0O.o000Ooo.Wja3o2vx62 r13 = r7.HISPj7KHQ7()
                    androidx.compose.ui.unit.LayoutDirection r12 = r7.Wja3o2vx62()
                    oOOO0O0O.o00000Oo.OooO0o r0 = r7.eyd3OXAZgV()
                    r16 = r8
                    long r7 = r7.DxDJysLV5r()
                    r17 = r7
                    oOOO0O0O.o0000Ooo.HISPj7KHQ7 r7 = r34.BsUTWEAMAI()
                    r7.OooO00o(r1)
                    r7.OooO0O0(r5)
                    r7.OyIbF7L6XB(r11)
                    r7.OooO0OO(r9)
                    r11.OooO0OO()
                    long r24 = oOOO0O0O.o00000Oo.OooOO0O.Black
                    int r32 = oOOO0O0O.o00000Oo.OooO00o.Clear
                    r30 = 0
                    r31 = 0
                    r26 = 0
                    r33 = 58
                    r23 = r34
                    r28 = r9
                    oOOO0O0O.o0000Ooo.C1286SJowARcXwM.OoooO00(r23, r24, r26, r28, r30, r31, r32, r33)
                    float r5 = r15.OyIbF7L6XB()
                    float r10 = -r5
                    float r5 = r15.OooO0O0()
                    float r9 = -r5
                    oOOO0O0O.o0000Ooo.R7N8DF4OVS r5 = r34.OoooO0()
                    oOOO0O0O.o0000Ooo.Wja3o2vx62 r5 = (oOOO0O0O.o0000Ooo.C1287Wja3o2vx62) r5
                    oOOO0O0O.o0000Ooo.OooO00o r5 = r5.eyd3OXAZgV()
                    com.moloco.sdk.acm.eventprocessing.eyd3OXAZgV r5 = (com.moloco.sdk.acm.eventprocessing.eyd3OXAZgV) r5
                    r5.OooOOOO(r10, r9)
                    oOOO0O0O.o00000Oo.OooOoO r23 = r6.HISPj7KHQ7()
                    oOOO0O0O.o0000Ooo.OooO0Oo r24 = new oOOO0O0O.o0000Ooo.OooO0Oo
                    r6 = 0
                    r7 = 0
                    r25 = 0
                    r26 = 30
                    r5 = r24
                    r35 = r17
                    r8 = r16
                    r37 = r9
                    r9 = r25
                    r38 = r10
                    r10 = r26
                    r5.<init>(r6, r7, r8, r9, r10)
                    r5 = 0
                    r17 = 0
                    r18 = 52
                    r6 = r12
                    r12 = r34
                    r7 = r13
                    r13 = r23
                    r8 = r14
                    r14 = r3
                    r9 = r15
                    r15 = r5
                    r16 = r24
                    oOOO0O0O.o0000Ooo.C1286SJowARcXwM.OooOo0o(r12, r13, r14, r15, r16, r17, r18)
                    long r12 = r34.SJowARcXwM()
                    float r5 = oOOO0O0O.o00000OO.R7N8DF4OVS.cWbN6pumKk(r12)
                    r10 = 1
                    float r10 = (float) r10
                    float r5 = r5 + r10
                    long r12 = r34.SJowARcXwM()
                    float r12 = oOOO0O0O.o00000OO.R7N8DF4OVS.cWbN6pumKk(r12)
                    float r5 = r5 / r12
                    long r12 = r34.SJowARcXwM()
                    float r12 = oOOO0O0O.o00000OO.R7N8DF4OVS.BsUTWEAMAI(r12)
                    float r12 = r12 + r10
                    long r13 = r34.SJowARcXwM()
                    float r10 = oOOO0O0O.o00000OO.R7N8DF4OVS.BsUTWEAMAI(r13)
                    float r12 = r12 / r10
                    long r13 = r34.OoooOOO()
                    oOOO0O0O.o0000Ooo.R7N8DF4OVS r10 = r34.OoooO0()
                    oOOO0O0O.o0000Ooo.Wja3o2vx62 r10 = (oOOO0O0O.o0000Ooo.C1287Wja3o2vx62) r10
                    r22 = r8
                    r23 = r9
                    long r8 = r10.Wja3o2vx62()
                    oOOO0O0O.o00000Oo.OooO0o r15 = r10.HISPj7KHQ7()
                    r15.OooO0OO()
                    oOOO0O0O.o0000Ooo.OooO00o r15 = r10.eyd3OXAZgV()
                    com.moloco.sdk.acm.eventprocessing.eyd3OXAZgV r15 = (com.moloco.sdk.acm.eventprocessing.eyd3OXAZgV) r15
                    r15.OooOOO(r5, r12, r13)
                    int r17 = oOOO0O0O.o00000Oo.OooO00o.Clear
                    r15 = 0
                    r16 = 0
                    r18 = 28
                    r12 = r34
                    r13 = r2
                    r14 = r3
                    oOOO0O0O.o0000Ooo.C1286SJowARcXwM.OooOo0o(r12, r13, r14, r15, r16, r17, r18)
                    oOOO0O0O.o00000Oo.OooO0o r2 = r10.HISPj7KHQ7()
                    r2.OyIbF7L6XB()
                    r10.DxDJysLV5r(r8)
                    oOOO0O0O.o0000Ooo.R7N8DF4OVS r2 = r34.OoooO0()
                    oOOO0O0O.o0000Ooo.Wja3o2vx62 r2 = (oOOO0O0O.o0000Ooo.C1287Wja3o2vx62) r2
                    oOOO0O0O.o0000Ooo.OooO00o r2 = r2.eyd3OXAZgV()
                    r3 = r38
                    float r3 = -r3
                    r5 = r37
                    float r5 = -r5
                    com.moloco.sdk.acm.eventprocessing.eyd3OXAZgV r2 = (com.moloco.sdk.acm.eventprocessing.eyd3OXAZgV) r2
                    r2.OooOOOO(r3, r5)
                    r11.OyIbF7L6XB()
                    oOOO0O0O.o0000Ooo.HISPj7KHQ7 r2 = r34.BsUTWEAMAI()
                    r2.OooO00o(r7)
                    r2.OooO0O0(r6)
                    r2.OyIbF7L6XB(r0)
                    r5 = r35
                    r2.OooO0OO(r5)
                    r0 = r4
                    oOOO0O0O.o00000Oo.DxDJysLV5r r0 = (oOOO0O0O.o00000Oo.C1087DxDJysLV5r) r0
                    r0.BsUTWEAMAI()
                    r0 = r22
                    r0.element = r4
                    androidx.compose.foundation.BorderKt$drawGenericBorder$3 r2 = new androidx.compose.foundation.BorderKt$drawGenericBorder$3
                    r12 = r2
                    r13 = r23
                    r14 = r0
                    r15 = r20
                    r17 = r19
                    r12.<init>(r13, r14, r15, r17)
                    oOOO0O0O.o00000O0.cWbN6pumKk r1 = r1.Wja3o2vx62(r2)
                L_0x030c:
                    r0 = r39
                    goto L_0x040a
                L_0x0310:
                    boolean r0 = r6 instanceof oOOO0O0O.o00000Oo.C1099OooOo0O
                    if (r0 == 0) goto L_0x03c7
                    r0 = r39
                    oOOO0O0O.o0000OOo.OooOoO0 r5 = r8
                    oOOO0O0O.o00000Oo.OooO0Oo r11 = r4
                    oOOO0O0O.o00000Oo.OooOo0O r6 = (oOOO0O0O.o00000Oo.C1099OooOo0O) r6
                    oOOO0O0O.o00000OO.BsUTWEAMAI r7 = r6.HISPj7KHQ7()
                    boolean r7 = oOOO0O0O.o0000O0.DxDJysLV5r.OooOOOo(r7)
                    if (r7 == 0) goto L_0x034f
                    oOOO0O0O.o00000OO.BsUTWEAMAI r5 = r6.HISPj7KHQ7()
                    long r16 = r5.SJowARcXwM()
                    oOOO0O0O.o0000Ooo.OooO0Oo r18 = new oOOO0O0O.o0000Ooo.OooO0Oo
                    r6 = 0
                    r7 = 0
                    r9 = 0
                    r10 = 30
                    r5 = r18
                    r8 = r2
                    r5.<init>(r6, r7, r8, r9, r10)
                    androidx.compose.foundation.BorderKt$drawRoundRectBorder$1 r10 = new androidx.compose.foundation.BorderKt$drawRoundRectBorder$1
                    r5 = r10
                    r6 = r4
                    r7 = r11
                    r8 = r16
                    r4 = r10
                    r10 = r3
                    r11 = r2
                    r16 = r18
                    r5.<init>(r6, r7, r8, r10, r11, r12, r14, r16)
                    oOOO0O0O.o00000O0.cWbN6pumKk r1 = r1.Wja3o2vx62(r4)
                    goto L_0x030c
                L_0x034f:
                    java.lang.Object r3 = r5.HISPj7KHQ7()
                    oOOO0O0O.Ooooo0o.DxDJysLV5r r3 = (oOOO0O0O.Ooooo0o.C0887DxDJysLV5r) r3
                    if (r3 != 0) goto L_0x035f
                    oOOO0O0O.Ooooo0o.DxDJysLV5r r3 = new oOOO0O0O.Ooooo0o.DxDJysLV5r
                    r3.<init>()
                    r5.Wja3o2vx62(r3)
                L_0x035f:
                    oOOO0O0O.o00000Oo.OooOoO r3 = r3.cWbN6pumKk()
                    oOOO0O0O.o00000OO.BsUTWEAMAI r5 = r6.HISPj7KHQ7()
                    oOOO0O0O.o00000Oo.cWbN6pumKk r3 = (oOOO0O0O.o00000Oo.cWbN6pumKk) r3
                    r3.OooOO0()
                    r3.DxDJysLV5r(r5)
                    if (r4 != 0) goto L_0x03ba
                    oOOO0O0O.o00000Oo.cWbN6pumKk r4 = oOOO0O0O.o0O000oo.C3595DxDJysLV5r.HISPj7KHQ7()
                    float r6 = r5.OooO00o()
                    float r8 = r6 - r2
                    float r6 = r5.DxDJysLV5r()
                    float r9 = r6 - r2
                    long r6 = r5.SJowARcXwM()
                    long r12 = androidx.compose.foundation.eyd3OXAZgV.OooO0o0(r6, r2)
                    long r6 = r5.OyIbF7L6XB()
                    long r14 = androidx.compose.foundation.eyd3OXAZgV.OooO0o0(r6, r2)
                    long r6 = r5.Wja3o2vx62()
                    long r16 = androidx.compose.foundation.eyd3OXAZgV.OooO0o0(r6, r2)
                    long r5 = r5.eyd3OXAZgV()
                    long r18 = androidx.compose.foundation.eyd3OXAZgV.OooO0o0(r5, r2)
                    oOOO0O0O.o00000OO.BsUTWEAMAI r10 = new oOOO0O0O.o00000OO.BsUTWEAMAI
                    r5 = r10
                    r6 = r2
                    r7 = r2
                    r0 = r10
                    r2 = r11
                    r10 = r12
                    r12 = r14
                    r14 = r18
                    r5.<init>(r6, r7, r8, r9, r10, r12, r14, r16)
                    r4.DxDJysLV5r(r0)
                    int r0 = oOOO0O0O.o00000Oo.C1106OooOooO.Difference
                    r3.OooO0Oo(r3, r4, r0)
                    goto L_0x03bb
                L_0x03ba:
                    r2 = r11
                L_0x03bb:
                    androidx.compose.foundation.BorderKt$drawRoundRectBorder$2 r0 = new androidx.compose.foundation.BorderKt$drawRoundRectBorder$2
                    r0.<init>(r3, r2)
                    oOOO0O0O.o00000O0.cWbN6pumKk r0 = r1.Wja3o2vx62(r0)
                    r1 = r0
                    goto L_0x030c
                L_0x03c7:
                    boolean r0 = r6 instanceof oOOO0O0O.o00000Oo.C1098OooOo0
                    if (r0 == 0) goto L_0x03fc
                    r0 = r39
                    oOOO0O0O.o00000Oo.OooO0Oo r3 = r4
                    if (r4 == 0) goto L_0x03d5
                    long r12 = oOOO0O0O.o00000OO.eyd3OXAZgV.Zero
                L_0x03d5:
                    if (r4 == 0) goto L_0x03db
                    long r14 = r40.SJowARcXwM()
                L_0x03db:
                    if (r4 == 0) goto L_0x03e1
                    oOOO0O0O.o0000Ooo.OooO0OO r2 = oOOO0O0O.o0000Ooo.C1282OooO0OO.HISPj7KHQ7
                    r11 = r2
                    goto L_0x03ee
                L_0x03e1:
                    oOOO0O0O.o0000Ooo.OooO0Oo r4 = new oOOO0O0O.o0000Ooo.OooO0Oo
                    r6 = 0
                    r7 = 0
                    r9 = 0
                    r10 = 30
                    r5 = r4
                    r8 = r2
                    r5.<init>(r6, r7, r8, r9, r10)
                    r11 = r4
                L_0x03ee:
                    androidx.compose.foundation.BorderKt$drawRectBorder$1 r2 = new androidx.compose.foundation.BorderKt$drawRectBorder$1
                    r5 = r2
                    r6 = r3
                    r7 = r12
                    r9 = r14
                    r5.<init>(r6, r7, r9, r11)
                    oOOO0O0O.o00000O0.cWbN6pumKk r1 = r1.Wja3o2vx62(r2)
                    goto L_0x040a
                L_0x03fc:
                    r0 = r39
                    kotlin.NoWhenBranchMatchedException r1 = new kotlin.NoWhenBranchMatchedException
                    r1.<init>()
                    throw r1
                L_0x0404:
                    androidx.compose.foundation.BorderKt$drawContentWithoutBorder$1 r2 = androidx.compose.foundation.BorderKt$drawContentWithoutBorder$1.INSTANCE
                    oOOO0O0O.o00000O0.cWbN6pumKk r1 = r1.Wja3o2vx62(r2)
                L_0x040a:
                    return r1
                */
                throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.BorderKt$border$2.AnonymousClass1.invoke(oOOO0O0O.o00000O0.Wja3o2vx62):oOOO0O0O.o00000O0.cWbN6pumKk");
            }
        }));
        dxDJysLV5r.OooOo(false);
        return OoooO0O;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        return invoke((OooO0O0) obj, (C3061cWbN6pumKk) obj2, ((Number) obj3).intValue());
    }
}
