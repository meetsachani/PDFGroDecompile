package androidx.compose.material;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.OooooOo.C0947OooO;
import oOOO0O0O.o000000o.OooO0O0;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;

final class NavigationRailKt$NavigationRail$2 extends Lambda implements Function2<C3061cWbN6pumKk, Integer, Unit> {
    final /* synthetic */ int $$changed;
    final /* synthetic */ int $$default;
    final /* synthetic */ long $backgroundColor;
    final /* synthetic */ Function3<C0947OooO, C3061cWbN6pumKk, Integer, Unit> $content;
    final /* synthetic */ long $contentColor;
    final /* synthetic */ float $elevation;
    final /* synthetic */ Function3<C0947OooO, C3061cWbN6pumKk, Integer, Unit> $header;
    final /* synthetic */ OooO0O0 $modifier;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public NavigationRailKt$NavigationRail$2(OooO0O0 oooO0O0, long j, long j2, float f, Function3<? super C0947OooO, ? super C3061cWbN6pumKk, ? super Integer, Unit> function3, Function3<? super C0947OooO, ? super C3061cWbN6pumKk, ? super Integer, Unit> function32, int i, int i2) {
        super(2);
        this.$modifier = oooO0O0;
        this.$backgroundColor = j;
        this.$contentColor = j2;
        this.$elevation = f;
        this.$header = function3;
        this.$content = function32;
        this.$$changed = i;
        this.$$default = i2;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((C3061cWbN6pumKk) obj, ((Number) obj2).intValue());
        return Unit.INSTANCE;
    }

    /* JADX WARNING: Removed duplicated region for block: B:65:0x00cc  */
    /* JADX WARNING: Removed duplicated region for block: B:67:0x00d5  */
    /* JADX WARNING: Removed duplicated region for block: B:93:0x015d  */
    /* JADX WARNING: Removed duplicated region for block: B:95:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void invoke(oOOO0O0O.o00oO0o.C3061cWbN6pumKk r29, int r30) {
        /*
            r28 = this;
            r0 = r28
            r3 = 2
            r4 = 4
            oOOO0O0O.o000000o.OooO0O0 r5 = r0.$modifier
            long r6 = r0.$backgroundColor
            long r8 = r0.$contentColor
            float r10 = r0.$elevation
            kotlin.jvm.functions.Function3<oOOO0O0O.OooooOo.OooO, oOOO0O0O.o00oO0o.cWbN6pumKk, java.lang.Integer, kotlin.Unit> r11 = r0.$header
            kotlin.jvm.functions.Function3<oOOO0O0O.OooooOo.OooO, oOOO0O0O.o00oO0o.cWbN6pumKk, java.lang.Integer, kotlin.Unit> r14 = r0.$content
            int r12 = r0.$$changed
            r15 = r12 | 1
            int r13 = r0.$$default
            int r16 = androidx.compose.material.C0316OooOoO0.HISPj7KHQ7
            java.lang.String r2 = "content"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r14, r2)
            r2 = r29
            androidx.compose.runtime.DxDJysLV5r r2 = (androidx.compose.runtime.DxDJysLV5r) r2
            r1 = 1790971523(0x6ac00e83, float:1.1609114E26)
            r2.o0ooOOo(r1)
            r1 = r13 & 1
            if (r1 == 0) goto L_0x002e
            r12 = r12 | 7
            goto L_0x003e
        L_0x002e:
            r12 = r15 & 14
            if (r12 != 0) goto L_0x003d
            boolean r12 = r2.OooO0oO(r5)
            if (r12 == 0) goto L_0x003a
            r12 = r4
            goto L_0x003b
        L_0x003a:
            r12 = r3
        L_0x003b:
            r12 = r12 | r15
            goto L_0x003e
        L_0x003d:
            r12 = r15
        L_0x003e:
            r17 = r15 & 112(0x70, float:1.57E-43)
            if (r17 != 0) goto L_0x0053
            r17 = r13 & 2
            if (r17 != 0) goto L_0x004f
            boolean r17 = r2.OooO0o(r6)
            if (r17 == 0) goto L_0x004f
            r17 = 32
            goto L_0x0051
        L_0x004f:
            r17 = 16
        L_0x0051:
            r12 = r12 | r17
        L_0x0053:
            r3 = r15 & 896(0x380, float:1.256E-42)
            if (r3 != 0) goto L_0x0067
            r3 = r13 & 4
            if (r3 != 0) goto L_0x0064
            boolean r3 = r2.OooO0o(r8)
            if (r3 == 0) goto L_0x0064
            r3 = 256(0x100, float:3.59E-43)
            goto L_0x0066
        L_0x0064:
            r3 = 128(0x80, float:1.794E-43)
        L_0x0066:
            r12 = r12 | r3
        L_0x0067:
            r3 = r13 & 8
            if (r3 == 0) goto L_0x0070
            r12 = r12 | 3072(0xc00, float:4.305E-42)
        L_0x006d:
            r4 = 16
            goto L_0x0081
        L_0x0070:
            r4 = r15 & 7168(0x1c00, float:1.0045E-41)
            if (r4 != 0) goto L_0x006d
            boolean r4 = r2.OooO0Oo(r10)
            if (r4 == 0) goto L_0x007d
            r4 = 2048(0x800, float:2.87E-42)
            goto L_0x007f
        L_0x007d:
            r4 = 1024(0x400, float:1.435E-42)
        L_0x007f:
            r12 = r12 | r4
            goto L_0x006d
        L_0x0081:
            r4 = r4 & r13
            if (r4 == 0) goto L_0x0089
            r12 = r12 | 24576(0x6000, float:3.4438E-41)
        L_0x0086:
            r16 = 32
            goto L_0x009e
        L_0x0089:
            r16 = 57344(0xe000, float:8.0356E-41)
            r16 = r15 & r16
            if (r16 != 0) goto L_0x0086
            boolean r16 = r2.OooO0oO(r11)
            if (r16 == 0) goto L_0x0099
            r16 = 16384(0x4000, float:2.2959E-41)
            goto L_0x009b
        L_0x0099:
            r16 = 8192(0x2000, float:1.14794E-41)
        L_0x009b:
            r12 = r12 | r16
            goto L_0x0086
        L_0x009e:
            r16 = r13 & 32
            r19 = 458752(0x70000, float:6.42848E-40)
            if (r16 == 0) goto L_0x00a9
            r16 = 196608(0x30000, float:2.75506E-40)
        L_0x00a6:
            r12 = r12 | r16
            goto L_0x00b9
        L_0x00a9:
            r16 = r15 & r19
            if (r16 != 0) goto L_0x00b9
            boolean r16 = r2.OooO0oO(r14)
            if (r16 == 0) goto L_0x00b6
            r16 = 131072(0x20000, float:1.83671E-40)
            goto L_0x00a6
        L_0x00b6:
            r16 = 65536(0x10000, float:9.18355E-41)
            goto L_0x00a6
        L_0x00b9:
            r16 = 374491(0x5b6db, float:5.24774E-40)
            r0 = r12 & r16
            r16 = r5
            r5 = 74898(0x12492, float:1.04954E-40)
            if (r0 != r5) goto L_0x00d5
            boolean r0 = r2.OoooO0()
            if (r0 != 0) goto L_0x00cc
            goto L_0x00d5
        L_0x00cc:
            r2.o0OoOo0()
        L_0x00cf:
            r18 = r10
            r19 = r11
            goto L_0x0156
        L_0x00d5:
            r2.o00O0O()
            boolean r0 = r2.Oooo0oO()
            if (r0 == 0) goto L_0x010e
            if (r1 == 0) goto L_0x00e4
            oOOO0O0O.o000000o.OyIbF7L6XB r5 = oOOO0O0O.o000000o.OyIbF7L6XB.o0000OO0
        L_0x00e2:
            r0 = 2
            goto L_0x00e7
        L_0x00e4:
            r5 = r16
            goto L_0x00e2
        L_0x00e7:
            r0 = r0 & r13
            if (r0 == 0) goto L_0x00fa
            oOOO0O0O.o00oO0o.OoooOo0 r0 = androidx.compose.material.OooO0OO.eyd3OXAZgV()
            java.lang.Object r0 = r2.OooOOOO(r0)
            oOOO0O0O.o00Ooo.OooOO0O r0 = (oOOO0O0O.o00Ooo.C2552OooOO0O) r0
            long r6 = r0.OooO0OO()
            r12 = r12 & -113(0xffffffffffffff8f, float:NaN)
        L_0x00fa:
            r0 = 4
            r0 = r0 & r13
            if (r0 == 0) goto L_0x0104
            long r8 = androidx.compose.material.OooO0OO.Wja3o2vx62(r6, r2)
            r12 = r12 & -897(0xfffffffffffffc7f, float:NaN)
        L_0x0104:
            if (r3 == 0) goto L_0x010a
            float r10 = oOOO0O0O.o00Ooo.C2585OoooO0.HISPj7KHQ7()
        L_0x010a:
            if (r4 == 0) goto L_0x011f
            r11 = 0
            goto L_0x011f
        L_0x010e:
            r2.o0OoOo0()
            r0 = 2
            r0 = r0 & r13
            if (r0 == 0) goto L_0x0117
            r12 = r12 & -113(0xffffffffffffff8f, float:NaN)
        L_0x0117:
            r0 = 4
            r0 = r0 & r13
            if (r0 == 0) goto L_0x011d
            r12 = r12 & -897(0xfffffffffffffc7f, float:NaN)
        L_0x011d:
            r5 = r16
        L_0x011f:
            r2.OooOoO0()
            androidx.compose.material.NavigationRailKt$NavigationRail$1 r0 = new androidx.compose.material.NavigationRailKt$NavigationRail$1
            r0.<init>(r11, r12, r14)
            r1 = -1571506489(0xffffffffa254b6c7, float:-2.882812E-18)
            androidx.compose.runtime.internal.HISPj7KHQ7 r24 = oOOO0O0O.o0O0O00.HISPj7KHQ7.Wja3o2vx62(r2, r1, r0)
            r0 = r12 & 14
            r1 = 1572864(0x180000, float:2.204052E-39)
            r0 = r0 | r1
            int r1 = r12 << 3
            r3 = r1 & 896(0x380, float:1.256E-42)
            r0 = r0 | r3
            r1 = r1 & 7168(0x1c00, float:1.0045E-41)
            r0 = r0 | r1
            int r1 = r12 << 6
            r1 = r1 & r19
            r26 = r0 | r1
            r22 = 0
            r27 = 18
            r17 = 0
            r16 = r5
            r18 = r6
            r20 = r8
            r23 = r10
            r25 = r2
            androidx.compose.material.DxDJysLV5r.BsUTWEAMAI(r16, r17, r18, r20, r22, r23, r24, r25, r26, r27)
            goto L_0x00cf
        L_0x0156:
            androidx.compose.runtime.OooO0Oo r0 = r2.OooOoo0()
            if (r0 != 0) goto L_0x015d
            goto L_0x0174
        L_0x015d:
            androidx.compose.material.NavigationRailKt$NavigationRail$2 r1 = new androidx.compose.material.NavigationRailKt$NavigationRail$2
            r12 = r1
            r2 = r13
            r13 = r16
            r3 = r14
            r4 = r15
            r14 = r6
            r16 = r8
            r20 = r3
            r21 = r4
            r22 = r2
            r12.<init>(r13, r14, r16, r18, r19, r20, r21, r22)
            r0.OooOoO0(r1)
        L_0x0174:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material.NavigationRailKt$NavigationRail$2.invoke(oOOO0O0O.o00oO0o.cWbN6pumKk, int):void");
    }
}
