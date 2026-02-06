package androidx.compose.material;

import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o000000o.OooO0O0;
import oOOO0O0O.o00Ooo.C2614o0OoOo0;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;

final class TabRowKt$ScrollableTabRow$3 extends Lambda implements Function2<C3061cWbN6pumKk, Integer, Unit> {
    final /* synthetic */ int $$changed;
    final /* synthetic */ int $$default;
    final /* synthetic */ long $backgroundColor;
    final /* synthetic */ long $contentColor;
    final /* synthetic */ Function2<C3061cWbN6pumKk, Integer, Unit> $divider;
    final /* synthetic */ float $edgePadding;
    final /* synthetic */ Function3<List<C2614o0OoOo0>, C3061cWbN6pumKk, Integer, Unit> $indicator;
    final /* synthetic */ OooO0O0 $modifier;
    final /* synthetic */ int $selectedTabIndex;
    final /* synthetic */ Function2<C3061cWbN6pumKk, Integer, Unit> $tabs;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public TabRowKt$ScrollableTabRow$3(int i, OooO0O0 oooO0O0, long j, long j2, float f, Function3<? super List<C2614o0OoOo0>, ? super C3061cWbN6pumKk, ? super Integer, Unit> function3, Function2<? super C3061cWbN6pumKk, ? super Integer, Unit> function2, Function2<? super C3061cWbN6pumKk, ? super Integer, Unit> function22, int i2, int i3) {
        super(2);
        this.$selectedTabIndex = i;
        this.$modifier = oooO0O0;
        this.$backgroundColor = j;
        this.$contentColor = j2;
        this.$edgePadding = f;
        this.$indicator = function3;
        this.$divider = function2;
        this.$tabs = function22;
        this.$$changed = i2;
        this.$$default = i3;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((C3061cWbN6pumKk) obj, ((Number) obj2).intValue());
        return Unit.INSTANCE;
    }

    /* JADX WARNING: Removed duplicated region for block: B:118:0x01cc  */
    /* JADX WARNING: Removed duplicated region for block: B:120:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:63:0x00c2  */
    /* JADX WARNING: Removed duplicated region for block: B:65:0x00c9  */
    /* JADX WARNING: Removed duplicated region for block: B:74:0x00e0  */
    /* JADX WARNING: Removed duplicated region for block: B:76:0x00e4  */
    /* JADX WARNING: Removed duplicated region for block: B:86:0x0107  */
    /* JADX WARNING: Removed duplicated region for block: B:87:0x0115  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void invoke(oOOO0O0O.o00oO0o.C3061cWbN6pumKk r34, int r35) {
        /*
            r33 = this;
            r0 = r33
            int r13 = r0.$selectedTabIndex
            oOOO0O0O.o000000o.OooO0O0 r6 = r0.$modifier
            long r7 = r0.$backgroundColor
            long r9 = r0.$contentColor
            float r11 = r0.$edgePadding
            kotlin.jvm.functions.Function3<java.util.List<oOOO0O0O.o00Ooo.o0OoOo0>, oOOO0O0O.o00oO0o.cWbN6pumKk, java.lang.Integer, kotlin.Unit> r12 = r0.$indicator
            kotlin.jvm.functions.Function2<oOOO0O0O.o00oO0o.cWbN6pumKk, java.lang.Integer, kotlin.Unit> r14 = r0.$divider
            kotlin.jvm.functions.Function2<oOOO0O0O.o00oO0o.cWbN6pumKk, java.lang.Integer, kotlin.Unit> r15 = r0.$tabs
            int r1 = r0.$$changed
            r3 = r1 | 1
            int r2 = r0.$$default
            int r18 = oOOO0O0O.o00Ooo.C2615ooOO.HISPj7KHQ7
            java.lang.String r5 = "tabs"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r15, r5)
            r5 = r34
            androidx.compose.runtime.DxDJysLV5r r5 = (androidx.compose.runtime.DxDJysLV5r) r5
            r4 = -1473476840(0xffffffffa82c8718, float:-9.577212E-15)
            r5.o0ooOOo(r4)
            r4 = r2 & 1
            if (r4 == 0) goto L_0x0031
            r1 = r1 | 7
        L_0x002f:
            r4 = 2
            goto L_0x0042
        L_0x0031:
            r1 = r3 & 14
            if (r1 != 0) goto L_0x0040
            boolean r1 = r5.OooO0o0(r13)
            if (r1 == 0) goto L_0x003d
            r1 = 4
            goto L_0x003e
        L_0x003d:
            r1 = 2
        L_0x003e:
            r1 = r1 | r3
            goto L_0x002f
        L_0x0040:
            r1 = r3
            goto L_0x002f
        L_0x0042:
            r4 = r4 & r2
            if (r4 == 0) goto L_0x0048
            r1 = r1 | 48
            goto L_0x0059
        L_0x0048:
            r19 = r3 & 112(0x70, float:1.57E-43)
            if (r19 != 0) goto L_0x0059
            boolean r19 = r5.OooO0oO(r6)
            if (r19 == 0) goto L_0x0055
            r19 = 32
            goto L_0x0057
        L_0x0055:
            r19 = 16
        L_0x0057:
            r1 = r1 | r19
        L_0x0059:
            r0 = r3 & 896(0x380, float:1.256E-42)
            if (r0 != 0) goto L_0x006e
            r0 = 4
            r19 = r2 & 4
            if (r19 != 0) goto L_0x006b
            boolean r0 = r5.OooO0o(r7)
            if (r0 == 0) goto L_0x006b
            r0 = 256(0x100, float:3.59E-43)
            goto L_0x006d
        L_0x006b:
            r0 = 128(0x80, float:1.794E-43)
        L_0x006d:
            r1 = r1 | r0
        L_0x006e:
            r0 = r3 & 7168(0x1c00, float:1.0045E-41)
            if (r0 != 0) goto L_0x0082
            r0 = r2 & 8
            if (r0 != 0) goto L_0x007f
            boolean r0 = r5.OooO0o(r9)
            if (r0 == 0) goto L_0x007f
            r0 = 2048(0x800, float:2.87E-42)
            goto L_0x0081
        L_0x007f:
            r0 = 1024(0x400, float:1.435E-42)
        L_0x0081:
            r1 = r1 | r0
        L_0x0082:
            r0 = 16
            r0 = r0 & r2
            if (r0 == 0) goto L_0x008c
            r1 = r1 | 24576(0x6000, float:3.4438E-41)
        L_0x0089:
            r16 = 32
            goto L_0x00a1
        L_0x008c:
            r17 = 57344(0xe000, float:8.0356E-41)
            r17 = r3 & r17
            if (r17 != 0) goto L_0x0089
            boolean r17 = r5.OooO0Oo(r11)
            if (r17 == 0) goto L_0x009c
            r17 = 16384(0x4000, float:2.2959E-41)
            goto L_0x009e
        L_0x009c:
            r17 = 8192(0x2000, float:1.14794E-41)
        L_0x009e:
            r1 = r1 | r17
            goto L_0x0089
        L_0x00a1:
            r16 = r2 & 32
            if (r16 == 0) goto L_0x00aa
            r17 = 196608(0x30000, float:2.75506E-40)
        L_0x00a7:
            r1 = r1 | r17
            goto L_0x00bc
        L_0x00aa:
            r17 = 458752(0x70000, float:6.42848E-40)
            r17 = r3 & r17
            if (r17 != 0) goto L_0x00bc
            boolean r17 = r5.OooO0oO(r12)
            if (r17 == 0) goto L_0x00b9
            r17 = 131072(0x20000, float:1.83671E-40)
            goto L_0x00a7
        L_0x00b9:
            r17 = 65536(0x10000, float:9.18355E-41)
            goto L_0x00a7
        L_0x00bc:
            r17 = r2 & 64
            r19 = 1572864(0x180000, float:2.204052E-39)
            if (r17 == 0) goto L_0x00c9
            r1 = r1 | r19
        L_0x00c4:
            r20 = r6
            r6 = 128(0x80, float:1.794E-43)
            goto L_0x00dd
        L_0x00c9:
            r20 = 3670016(0x380000, float:5.142788E-39)
            r20 = r3 & r20
            if (r20 != 0) goto L_0x00c4
            boolean r20 = r5.OooO0oO(r14)
            if (r20 == 0) goto L_0x00d8
            r20 = 1048576(0x100000, float:1.469368E-39)
            goto L_0x00da
        L_0x00d8:
            r20 = 524288(0x80000, float:7.34684E-40)
        L_0x00da:
            r1 = r1 | r20
            goto L_0x00c4
        L_0x00dd:
            r6 = r6 & r2
            if (r6 == 0) goto L_0x00e4
            r6 = 12582912(0xc00000, float:1.7632415E-38)
        L_0x00e2:
            r1 = r1 | r6
            goto L_0x00f5
        L_0x00e4:
            r6 = 29360128(0x1c00000, float:7.052966E-38)
            r6 = r6 & r3
            if (r6 != 0) goto L_0x00f5
            boolean r6 = r5.OooO0oO(r15)
            if (r6 == 0) goto L_0x00f2
            r6 = 8388608(0x800000, float:1.17549435E-38)
            goto L_0x00e2
        L_0x00f2:
            r6 = 4194304(0x400000, float:5.877472E-39)
            goto L_0x00e2
        L_0x00f5:
            r6 = 23967451(0x16db6db, float:4.3661218E-38)
            r6 = r6 & r1
            r21 = r7
            r7 = 4793490(0x492492, float:6.71711E-39)
            if (r6 != r7) goto L_0x0115
            boolean r6 = r5.OoooO0()
            if (r6 != 0) goto L_0x0107
            goto L_0x0115
        L_0x0107:
            r5.o0OoOo0()
            r0 = r11
            r18 = r14
            r8 = r20
            r14 = r12
            r11 = r9
            r9 = r21
            goto L_0x01c5
        L_0x0115:
            r5.o00O0O()
            boolean r6 = r5.Oooo0oO()
            if (r6 == 0) goto L_0x016b
            if (r4 == 0) goto L_0x0124
            oOOO0O0O.o000000o.OyIbF7L6XB r6 = oOOO0O0O.o000000o.OyIbF7L6XB.o0000OO0
        L_0x0122:
            r4 = 4
            goto L_0x0127
        L_0x0124:
            r6 = r20
            goto L_0x0122
        L_0x0127:
            r4 = r4 & r2
            if (r4 == 0) goto L_0x013b
            oOOO0O0O.o00oO0o.OoooOo0 r4 = androidx.compose.material.OooO0OO.eyd3OXAZgV()
            java.lang.Object r4 = r5.OooOOOO(r4)
            oOOO0O0O.o00Ooo.OooOO0O r4 = (oOOO0O0O.o00Ooo.C2552OooOO0O) r4
            long r7 = androidx.compose.material.OooO0OO.DxDJysLV5r(r4)
            r1 = r1 & -897(0xfffffffffffffc7f, float:NaN)
            goto L_0x013d
        L_0x013b:
            r7 = r21
        L_0x013d:
            r4 = r2 & 8
            if (r4 == 0) goto L_0x0147
            long r9 = androidx.compose.material.OooO0OO.Wja3o2vx62(r7, r5)
            r1 = r1 & -7169(0xffffffffffffe3ff, float:NaN)
        L_0x0147:
            if (r0 == 0) goto L_0x014f
            androidx.compose.material.OoooOO0 r0 = androidx.compose.material.C0335OoooOO0.HISPj7KHQ7
            float r11 = androidx.compose.material.C0335OoooOO0.DxDJysLV5r()
        L_0x014f:
            if (r16 == 0) goto L_0x015d
            androidx.compose.material.TabRowKt$ScrollableTabRow$1 r0 = new androidx.compose.material.TabRowKt$ScrollableTabRow$1
            r0.<init>(r13)
            r4 = -655609869(0xffffffffd8ec2ff3, float:-2.07752548E15)
            androidx.compose.runtime.internal.HISPj7KHQ7 r12 = oOOO0O0O.o0O0O00.HISPj7KHQ7.Wja3o2vx62(r5, r4, r0)
        L_0x015d:
            if (r17 == 0) goto L_0x0161
            androidx.compose.runtime.internal.HISPj7KHQ7 r14 = androidx.compose.material.OooO.Wja3o2vx62
        L_0x0161:
            r0 = r6
            r16 = r7
            r31 = r9
            r4 = r11
            r18 = r14
        L_0x0169:
            r14 = r12
            goto L_0x0184
        L_0x016b:
            r5.o0OoOo0()
            r0 = 4
            r0 = r0 & r2
            if (r0 == 0) goto L_0x0174
            r1 = r1 & -897(0xfffffffffffffc7f, float:NaN)
        L_0x0174:
            r0 = r2 & 8
            if (r0 == 0) goto L_0x017a
            r1 = r1 & -7169(0xffffffffffffe3ff, float:NaN)
        L_0x017a:
            r31 = r9
            r4 = r11
            r18 = r14
            r0 = r20
            r16 = r21
            goto L_0x0169
        L_0x0184:
            r5.OooOoO0()
            androidx.compose.material.TabRowKt$ScrollableTabRow$2 r12 = new androidx.compose.material.TabRowKt$ScrollableTabRow$2
            r6 = r12
            r7 = r4
            r8 = r15
            r9 = r18
            r10 = r13
            r11 = r14
            r34 = r4
            r4 = r12
            r12 = r1
            r6.<init>(r7, r8, r9, r10, r11, r12)
            r6 = 1455860572(0x56c6ab5c, float:1.09219643E14)
            androidx.compose.runtime.internal.HISPj7KHQ7 r27 = oOOO0O0O.o0O0O00.HISPj7KHQ7.Wja3o2vx62(r5, r6, r4)
            int r4 = r1 >> 3
            r4 = r4 & 14
            r4 = r4 | r19
            r6 = r1 & 896(0x380, float:1.256E-42)
            r4 = r4 | r6
            r1 = r1 & 7168(0x1c00, float:1.0045E-41)
            r29 = r4 | r1
            r20 = 0
            r30 = 50
            r25 = 0
            r26 = 0
            r19 = r0
            r21 = r16
            r23 = r31
            r28 = r5
            androidx.compose.material.DxDJysLV5r.BsUTWEAMAI(r19, r20, r21, r23, r25, r26, r27, r28, r29, r30)
            r8 = r0
            r9 = r16
            r11 = r31
            r0 = r34
        L_0x01c5:
            androidx.compose.runtime.OooO0Oo r1 = r5.OooOoo0()
            if (r1 != 0) goto L_0x01cc
            goto L_0x01e0
        L_0x01cc:
            androidx.compose.material.TabRowKt$ScrollableTabRow$3 r4 = new androidx.compose.material.TabRowKt$ScrollableTabRow$3
            r6 = r4
            r7 = r13
            r13 = r0
            r0 = r15
            r15 = r18
            r16 = r0
            r17 = r3
            r18 = r2
            r6.<init>(r7, r8, r9, r11, r13, r14, r15, r16, r17, r18)
            r1.OooOoO0(r4)
        L_0x01e0:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material.TabRowKt$ScrollableTabRow$3.invoke(oOOO0O0O.o00oO0o.cWbN6pumKk, int):void");
    }
}
