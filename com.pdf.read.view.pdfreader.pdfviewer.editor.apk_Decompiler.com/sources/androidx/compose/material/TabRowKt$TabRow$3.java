package androidx.compose.material;

import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o000000o.OooO0O0;
import oOOO0O0O.o00Ooo.C2614o0OoOo0;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;

final class TabRowKt$TabRow$3 extends Lambda implements Function2<C3061cWbN6pumKk, Integer, Unit> {
    final /* synthetic */ int $$changed;
    final /* synthetic */ int $$default;
    final /* synthetic */ long $backgroundColor;
    final /* synthetic */ long $contentColor;
    final /* synthetic */ Function2<C3061cWbN6pumKk, Integer, Unit> $divider;
    final /* synthetic */ Function3<List<C2614o0OoOo0>, C3061cWbN6pumKk, Integer, Unit> $indicator;
    final /* synthetic */ OooO0O0 $modifier;
    final /* synthetic */ int $selectedTabIndex;
    final /* synthetic */ Function2<C3061cWbN6pumKk, Integer, Unit> $tabs;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public TabRowKt$TabRow$3(int i, OooO0O0 oooO0O0, long j, long j2, Function3<? super List<C2614o0OoOo0>, ? super C3061cWbN6pumKk, ? super Integer, Unit> function3, Function2<? super C3061cWbN6pumKk, ? super Integer, Unit> function2, Function2<? super C3061cWbN6pumKk, ? super Integer, Unit> function22, int i2, int i3) {
        super(2);
        this.$selectedTabIndex = i;
        this.$modifier = oooO0O0;
        this.$backgroundColor = j;
        this.$contentColor = j2;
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

    /* JADX WARNING: Removed duplicated region for block: B:101:0x017d  */
    /* JADX WARNING: Removed duplicated region for block: B:103:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:62:0x00be  */
    /* JADX WARNING: Removed duplicated region for block: B:63:0x00c1  */
    /* JADX WARNING: Removed duplicated region for block: B:74:0x00e7  */
    /* JADX WARNING: Removed duplicated region for block: B:75:0x00f2  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void invoke(oOOO0O0O.o00oO0o.C3061cWbN6pumKk r30, int r31) {
        /*
            r29 = this;
            r0 = r29
            r3 = 2
            int r6 = r0.$selectedTabIndex
            oOOO0O0O.o000000o.OooO0O0 r5 = r0.$modifier
            long r7 = r0.$backgroundColor
            long r9 = r0.$contentColor
            kotlin.jvm.functions.Function3<java.util.List<oOOO0O0O.o00Ooo.o0OoOo0>, oOOO0O0O.o00oO0o.cWbN6pumKk, java.lang.Integer, kotlin.Unit> r11 = r0.$indicator
            kotlin.jvm.functions.Function2<oOOO0O0O.o00oO0o.cWbN6pumKk, java.lang.Integer, kotlin.Unit> r12 = r0.$divider
            kotlin.jvm.functions.Function2<oOOO0O0O.o00oO0o.cWbN6pumKk, java.lang.Integer, kotlin.Unit> r14 = r0.$tabs
            int r13 = r0.$$changed
            r15 = r13 | 1
            int r2 = r0.$$default
            int r16 = oOOO0O0O.o00Ooo.C2615ooOO.HISPj7KHQ7
            java.lang.String r1 = "tabs"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r14, r1)
            r1 = r30
            androidx.compose.runtime.DxDJysLV5r r1 = (androidx.compose.runtime.DxDJysLV5r) r1
            r4 = -249175289(0xfffffffff125e307, float:-8.214318E29)
            r1.o0ooOOo(r4)
            r4 = r2 & 1
            if (r4 == 0) goto L_0x002f
            r4 = r13 | 7
            goto L_0x003f
        L_0x002f:
            r4 = r15 & 14
            if (r4 != 0) goto L_0x003e
            boolean r4 = r1.OooO0o0(r6)
            if (r4 == 0) goto L_0x003b
            r4 = 4
            goto L_0x003c
        L_0x003b:
            r4 = r3
        L_0x003c:
            r4 = r4 | r15
            goto L_0x003f
        L_0x003e:
            r4 = r15
        L_0x003f:
            r3 = r3 & r2
            if (r3 == 0) goto L_0x0045
            r4 = r4 | 48
            goto L_0x0055
        L_0x0045:
            r13 = r15 & 112(0x70, float:1.57E-43)
            if (r13 != 0) goto L_0x0055
            boolean r13 = r1.OooO0oO(r5)
            if (r13 == 0) goto L_0x0052
            r13 = 32
            goto L_0x0054
        L_0x0052:
            r13 = 16
        L_0x0054:
            r4 = r4 | r13
        L_0x0055:
            r13 = r15 & 896(0x380, float:1.256E-42)
            if (r13 != 0) goto L_0x006a
            r13 = 4
            r18 = r2 & 4
            if (r18 != 0) goto L_0x0067
            boolean r13 = r1.OooO0o(r7)
            if (r13 == 0) goto L_0x0067
            r13 = 256(0x100, float:3.59E-43)
            goto L_0x0069
        L_0x0067:
            r13 = 128(0x80, float:1.794E-43)
        L_0x0069:
            r4 = r4 | r13
        L_0x006a:
            r13 = r15 & 7168(0x1c00, float:1.0045E-41)
            if (r13 != 0) goto L_0x007e
            r13 = r2 & 8
            if (r13 != 0) goto L_0x007b
            boolean r13 = r1.OooO0o(r9)
            if (r13 == 0) goto L_0x007b
            r13 = 2048(0x800, float:2.87E-42)
            goto L_0x007d
        L_0x007b:
            r13 = 1024(0x400, float:1.435E-42)
        L_0x007d:
            r4 = r4 | r13
        L_0x007e:
            r13 = 16
            r13 = r13 & r2
            if (r13 == 0) goto L_0x0088
            r4 = r4 | 24576(0x6000, float:3.4438E-41)
        L_0x0085:
            r16 = 32
            goto L_0x009d
        L_0x0088:
            r16 = 57344(0xe000, float:8.0356E-41)
            r16 = r15 & r16
            if (r16 != 0) goto L_0x0085
            boolean r16 = r1.OooO0oO(r11)
            if (r16 == 0) goto L_0x0098
            r16 = 16384(0x4000, float:2.2959E-41)
            goto L_0x009a
        L_0x0098:
            r16 = 8192(0x2000, float:1.14794E-41)
        L_0x009a:
            r4 = r4 | r16
            goto L_0x0085
        L_0x009d:
            r16 = r2 & 32
            if (r16 == 0) goto L_0x00a6
            r18 = 196608(0x30000, float:2.75506E-40)
        L_0x00a3:
            r4 = r4 | r18
            goto L_0x00b8
        L_0x00a6:
            r18 = 458752(0x70000, float:6.42848E-40)
            r18 = r15 & r18
            if (r18 != 0) goto L_0x00b8
            boolean r18 = r1.OooO0oO(r12)
            if (r18 == 0) goto L_0x00b5
            r18 = 131072(0x20000, float:1.83671E-40)
            goto L_0x00a3
        L_0x00b5:
            r18 = 65536(0x10000, float:9.18355E-41)
            goto L_0x00a3
        L_0x00b8:
            r18 = r2 & 64
            r19 = 1572864(0x180000, float:2.204052E-39)
            if (r18 == 0) goto L_0x00c1
            r4 = r4 | r19
            goto L_0x00d4
        L_0x00c1:
            r18 = 3670016(0x380000, float:5.142788E-39)
            r18 = r15 & r18
            if (r18 != 0) goto L_0x00d4
            boolean r18 = r1.OooO0oO(r14)
            if (r18 == 0) goto L_0x00d0
            r18 = 1048576(0x100000, float:1.469368E-39)
            goto L_0x00d2
        L_0x00d0:
            r18 = 524288(0x80000, float:7.34684E-40)
        L_0x00d2:
            r4 = r4 | r18
        L_0x00d4:
            r18 = 2995931(0x2db6db, float:4.198194E-39)
            r0 = r4 & r18
            r18 = r5
            r5 = 599186(0x92492, float:8.39638E-40)
            if (r0 != r5) goto L_0x00f2
            boolean r0 = r1.OoooO0()
            if (r0 != 0) goto L_0x00e7
            goto L_0x00f2
        L_0x00e7:
            r1.o0OoOo0()
            r13 = r12
            r12 = r11
            r10 = r9
            r8 = r7
            r7 = r18
            goto L_0x0176
        L_0x00f2:
            r1.o00O0O()
            boolean r0 = r1.Oooo0oO()
            if (r0 == 0) goto L_0x0134
            if (r3 == 0) goto L_0x0101
            oOOO0O0O.o000000o.OyIbF7L6XB r5 = oOOO0O0O.o000000o.OyIbF7L6XB.o0000OO0
        L_0x00ff:
            r0 = 4
            goto L_0x0104
        L_0x0101:
            r5 = r18
            goto L_0x00ff
        L_0x0104:
            r0 = r0 & r2
            if (r0 == 0) goto L_0x0117
            oOOO0O0O.o00oO0o.OoooOo0 r0 = androidx.compose.material.OooO0OO.eyd3OXAZgV()
            java.lang.Object r0 = r1.OooOOOO(r0)
            oOOO0O0O.o00Ooo.OooOO0O r0 = (oOOO0O0O.o00Ooo.C2552OooOO0O) r0
            long r7 = androidx.compose.material.OooO0OO.DxDJysLV5r(r0)
            r4 = r4 & -897(0xfffffffffffffc7f, float:NaN)
        L_0x0117:
            r0 = r2 & 8
            if (r0 == 0) goto L_0x0121
            long r9 = androidx.compose.material.OooO0OO.Wja3o2vx62(r7, r1)
            r4 = r4 & -7169(0xffffffffffffe3ff, float:NaN)
        L_0x0121:
            if (r13 == 0) goto L_0x012f
            androidx.compose.material.TabRowKt$TabRow$1 r0 = new androidx.compose.material.TabRowKt$TabRow$1
            r0.<init>(r6)
            r3 = -553782708(0xffffffffdefdf24c, float:-9.1493859E18)
            androidx.compose.runtime.internal.HISPj7KHQ7 r11 = oOOO0O0O.o0O0O00.HISPj7KHQ7.Wja3o2vx62(r1, r3, r0)
        L_0x012f:
            if (r16 == 0) goto L_0x0145
            androidx.compose.runtime.internal.HISPj7KHQ7 r12 = androidx.compose.material.OooO.HISPj7KHQ7
            goto L_0x0145
        L_0x0134:
            r1.o0OoOo0()
            r0 = 4
            r0 = r0 & r2
            if (r0 == 0) goto L_0x013d
            r4 = r4 & -897(0xfffffffffffffc7f, float:NaN)
        L_0x013d:
            r0 = r2 & 8
            if (r0 == 0) goto L_0x0143
            r4 = r4 & -7169(0xffffffffffffe3ff, float:NaN)
        L_0x0143:
            r5 = r18
        L_0x0145:
            r1.OooOoO0()
            oOOO0O0O.o000000o.OooO0O0 r17 = androidx.compose.foundation.selection.HISPj7KHQ7.Wja3o2vx62(r5)
            androidx.compose.material.TabRowKt$TabRow$2 r0 = new androidx.compose.material.TabRowKt$TabRow$2
            r0.<init>(r14, r12, r11, r4)
            r3 = -1961746365(0xffffffff8b122043, float:-2.8142848E-32)
            androidx.compose.runtime.internal.HISPj7KHQ7 r25 = oOOO0O0O.o0O0O00.HISPj7KHQ7.Wja3o2vx62(r1, r3, r0)
            r0 = r4 & 896(0x380, float:1.256E-42)
            r0 = r0 | r19
            r3 = r4 & 7168(0x1c00, float:1.0045E-41)
            r27 = r0 | r3
            r18 = 0
            r28 = 50
            r23 = 0
            r24 = 0
            r19 = r7
            r21 = r9
            r26 = r1
            androidx.compose.material.DxDJysLV5r.BsUTWEAMAI(r17, r18, r19, r21, r23, r24, r25, r26, r27, r28)
            r13 = r12
            r12 = r11
            r10 = r9
            r8 = r7
            r7 = r5
        L_0x0176:
            androidx.compose.runtime.OooO0Oo r0 = r1.OooOoo0()
            if (r0 != 0) goto L_0x017d
            goto L_0x0188
        L_0x017d:
            androidx.compose.material.TabRowKt$TabRow$3 r1 = new androidx.compose.material.TabRowKt$TabRow$3
            r5 = r1
            r16 = r2
            r5.<init>(r6, r7, r8, r10, r12, r13, r14, r15, r16)
            r0.OooOoO0(r1)
        L_0x0188:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material.TabRowKt$TabRow$3.invoke(oOOO0O0O.o00oO0o.cWbN6pumKk, int):void");
    }
}
