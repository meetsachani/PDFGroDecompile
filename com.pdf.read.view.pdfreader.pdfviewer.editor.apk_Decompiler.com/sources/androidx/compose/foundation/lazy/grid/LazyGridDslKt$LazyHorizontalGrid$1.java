package androidx.compose.foundation.lazy.grid;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.OooooO0.C0911OooO0OO;
import oOOO0O0O.OooooOo.C0950OooO0OO;
import oOOO0O0O.OooooOo.C0971OooOoO;
import oOOO0O0O.OooooOo.C0992R7N8DF4OVS;
import oOOO0O0O.Oooooo.C1013Wja3o2vx62;
import oOOO0O0O.o000000o.OooO0O0;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;

final class LazyGridDslKt$LazyHorizontalGrid$1 extends Lambda implements Function2<C3061cWbN6pumKk, Integer, Unit> {
    final /* synthetic */ int $$changed;
    final /* synthetic */ int $$default;
    final /* synthetic */ Function1<Object, Unit> $content;
    final /* synthetic */ C0971OooOoO $contentPadding;
    final /* synthetic */ C0911OooO0OO $flingBehavior;
    final /* synthetic */ C0992R7N8DF4OVS $horizontalArrangement;
    final /* synthetic */ OooO0O0 $modifier;
    final /* synthetic */ boolean $reverseLayout;
    final /* synthetic */ C1013Wja3o2vx62 $rows;
    final /* synthetic */ SJowARcXwM $state;
    final /* synthetic */ boolean $userScrollEnabled;
    final /* synthetic */ C0950OooO0OO $verticalArrangement;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public LazyGridDslKt$LazyHorizontalGrid$1(C1013Wja3o2vx62 wja3o2vx62, OooO0O0 oooO0O0, SJowARcXwM sJowARcXwM, C0971OooOoO oooOoO, boolean z, C0992R7N8DF4OVS r7n8df4ovs, C0950OooO0OO oooO0OO, C0911OooO0OO oooO0OO2, boolean z2, Function1<Object, Unit> function1, int i, int i2) {
        super(2);
        this.$modifier = oooO0O0;
        this.$state = sJowARcXwM;
        this.$contentPadding = oooOoO;
        this.$reverseLayout = z;
        this.$horizontalArrangement = r7n8df4ovs;
        this.$verticalArrangement = oooO0OO;
        this.$flingBehavior = oooO0OO2;
        this.$userScrollEnabled = z2;
        this.$content = function1;
        this.$$changed = i;
        this.$$default = i2;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((C3061cWbN6pumKk) obj, ((Number) obj2).intValue());
        return Unit.INSTANCE;
    }

    /* JADX WARNING: Removed duplicated region for block: B:103:0x013a  */
    /* JADX WARNING: Removed duplicated region for block: B:104:0x0156  */
    /* JADX WARNING: Removed duplicated region for block: B:151:0x026a  */
    /* JADX WARNING: Removed duplicated region for block: B:153:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:71:0x00dc  */
    /* JADX WARNING: Removed duplicated region for block: B:78:0x00ef  */
    /* JADX WARNING: Removed duplicated region for block: B:81:0x00f7  */
    /* JADX WARNING: Removed duplicated region for block: B:83:0x00fc  */
    /* JADX WARNING: Removed duplicated region for block: B:91:0x0114  */
    /* JADX WARNING: Removed duplicated region for block: B:93:0x0118  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void invoke(oOOO0O0O.o00oO0o.C3061cWbN6pumKk r29, int r30) {
        /*
            r28 = this;
            r0 = r28
            oOOO0O0O.o000000o.OooO0O0 r1 = r0.$modifier
            androidx.compose.foundation.lazy.grid.SJowARcXwM r2 = r0.$state
            oOOO0O0O.OooooOo.OooOoO r3 = r0.$contentPadding
            boolean r4 = r0.$reverseLayout
            oOOO0O0O.OooooOo.R7N8DF4OVS r5 = r0.$horizontalArrangement
            oOOO0O0O.OooooOo.OooO0OO r6 = r0.$verticalArrangement
            oOOO0O0O.OooooO0.OooO0OO r7 = r0.$flingBehavior
            boolean r8 = r0.$userScrollEnabled
            kotlin.jvm.functions.Function1<java.lang.Object, kotlin.Unit> r15 = r0.$content
            int r9 = r0.$$changed
            r14 = r9 | 1
            int r13 = r0.$$default
            r12 = 0
            java.lang.String r10 = "rows"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r12, r10)
            java.lang.String r10 = "content"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r15, r10)
            r11 = r29
            androidx.compose.runtime.DxDJysLV5r r11 = (androidx.compose.runtime.DxDJysLV5r) r11
            r10 = 2123608858(0x7e93b31a, float:9.816323E37)
            r11.o0ooOOo(r10)
            r10 = r13 & 1
            if (r10 == 0) goto L_0x0036
            r9 = r9 | 7
            goto L_0x0046
        L_0x0036:
            r9 = r14 & 14
            if (r9 != 0) goto L_0x0045
            boolean r9 = r11.OooO0oO(r12)
            if (r9 == 0) goto L_0x0042
            r9 = 4
            goto L_0x0043
        L_0x0042:
            r9 = 2
        L_0x0043:
            r9 = r9 | r14
            goto L_0x0046
        L_0x0045:
            r9 = r14
        L_0x0046:
            r10 = r13 & 2
            if (r10 == 0) goto L_0x004d
            r9 = r9 | 48
            goto L_0x005e
        L_0x004d:
            r16 = r14 & 112(0x70, float:1.57E-43)
            if (r16 != 0) goto L_0x005e
            boolean r16 = r11.OooO0oO(r1)
            if (r16 == 0) goto L_0x005a
            r16 = 32
            goto L_0x005c
        L_0x005a:
            r16 = 16
        L_0x005c:
            r9 = r9 | r16
        L_0x005e:
            r12 = r14 & 896(0x380, float:1.256E-42)
            if (r12 != 0) goto L_0x0072
            r12 = r13 & 4
            if (r12 != 0) goto L_0x006f
            boolean r12 = r11.OooO0oO(r2)
            if (r12 == 0) goto L_0x006f
            r12 = 256(0x100, float:3.59E-43)
            goto L_0x0071
        L_0x006f:
            r12 = 128(0x80, float:1.794E-43)
        L_0x0071:
            r9 = r9 | r12
        L_0x0072:
            r12 = r13 & 8
            if (r12 == 0) goto L_0x0079
            r9 = r9 | 3072(0xc00, float:4.305E-42)
            goto L_0x0089
        L_0x0079:
            r0 = r14 & 7168(0x1c00, float:1.0045E-41)
            if (r0 != 0) goto L_0x0089
            boolean r0 = r11.OooO0oO(r3)
            if (r0 == 0) goto L_0x0086
            r0 = 2048(0x800, float:2.87E-42)
            goto L_0x0088
        L_0x0086:
            r0 = 1024(0x400, float:1.435E-42)
        L_0x0088:
            r9 = r9 | r0
        L_0x0089:
            r0 = r13 & 16
            r16 = 57344(0xe000, float:8.0356E-41)
            if (r0 == 0) goto L_0x0093
            r9 = r9 | 24576(0x6000, float:3.4438E-41)
            goto L_0x00a4
        L_0x0093:
            r17 = r14 & r16
            if (r17 != 0) goto L_0x00a4
            boolean r17 = r11.OooO0oo(r4)
            if (r17 == 0) goto L_0x00a0
            r17 = 16384(0x4000, float:2.2959E-41)
            goto L_0x00a2
        L_0x00a0:
            r17 = 8192(0x2000, float:1.14794E-41)
        L_0x00a2:
            r9 = r9 | r17
        L_0x00a4:
            r17 = 458752(0x70000, float:6.42848E-40)
            r17 = r14 & r17
            if (r17 != 0) goto L_0x00bb
            r17 = r13 & 32
            if (r17 != 0) goto L_0x00b7
            boolean r17 = r11.OooO0oO(r5)
            if (r17 == 0) goto L_0x00b7
            r17 = 131072(0x20000, float:1.83671E-40)
            goto L_0x00b9
        L_0x00b7:
            r17 = 65536(0x10000, float:9.18355E-41)
        L_0x00b9:
            r9 = r9 | r17
        L_0x00bb:
            r17 = r13 & 64
            r18 = 3670016(0x380000, float:5.142788E-39)
            if (r17 == 0) goto L_0x00c6
            r19 = 1572864(0x180000, float:2.204052E-39)
        L_0x00c3:
            r9 = r9 | r19
            goto L_0x00d6
        L_0x00c6:
            r19 = r14 & r18
            if (r19 != 0) goto L_0x00d6
            boolean r19 = r11.OooO0oO(r6)
            if (r19 == 0) goto L_0x00d3
            r19 = 1048576(0x100000, float:1.469368E-39)
            goto L_0x00c3
        L_0x00d3:
            r19 = 524288(0x80000, float:7.34684E-40)
            goto L_0x00c3
        L_0x00d6:
            r19 = 29360128(0x1c00000, float:7.052966E-38)
            r20 = r14 & r19
            if (r20 != 0) goto L_0x00ef
            r20 = r1
            r1 = r13 & 128(0x80, float:1.794E-43)
            if (r1 != 0) goto L_0x00eb
            boolean r1 = r11.OooO0oO(r7)
            if (r1 == 0) goto L_0x00eb
            r1 = 8388608(0x800000, float:1.17549435E-38)
            goto L_0x00ed
        L_0x00eb:
            r1 = 4194304(0x400000, float:5.877472E-39)
        L_0x00ed:
            r9 = r9 | r1
            goto L_0x00f1
        L_0x00ef:
            r20 = r1
        L_0x00f1:
            r1 = r13 & 256(0x100, float:3.59E-43)
            r21 = 234881024(0xe000000, float:1.5777218E-30)
            if (r1 == 0) goto L_0x00fc
            r22 = 100663296(0x6000000, float:2.4074124E-35)
        L_0x00f9:
            r9 = r9 | r22
            goto L_0x010c
        L_0x00fc:
            r22 = r14 & r21
            if (r22 != 0) goto L_0x010c
            boolean r22 = r11.OooO0oo(r8)
            if (r22 == 0) goto L_0x0109
            r22 = 67108864(0x4000000, float:1.5046328E-36)
            goto L_0x00f9
        L_0x0109:
            r22 = 33554432(0x2000000, float:9.403955E-38)
            goto L_0x00f9
        L_0x010c:
            r22 = r2
            r2 = r13 & 512(0x200, float:7.175E-43)
            r23 = 1879048192(0x70000000, float:1.58456325E29)
            if (r2 == 0) goto L_0x0118
            r2 = 805306368(0x30000000, float:4.656613E-10)
        L_0x0116:
            r9 = r9 | r2
            goto L_0x0128
        L_0x0118:
            r2 = r14 & r23
            if (r2 != 0) goto L_0x0128
            boolean r2 = r11.OooO0oO(r15)
            if (r2 == 0) goto L_0x0125
            r2 = 536870912(0x20000000, float:1.0842022E-19)
            goto L_0x0116
        L_0x0125:
            r2 = 268435456(0x10000000, float:2.5243549E-29)
            goto L_0x0116
        L_0x0128:
            r2 = 1533916891(0x5b6db6db, float:6.6910621E16)
            r2 = r2 & r9
            r24 = r3
            r3 = 306783378(0x12492492, float:6.3469493E-28)
            if (r2 != r3) goto L_0x0156
            boolean r2 = r11.OoooO0()
            if (r2 != 0) goto L_0x013a
            goto L_0x0156
        L_0x013a:
            r11.o0OoOo0()
            r16 = r6
            r17 = r7
            r18 = r8
            r25 = r13
            r26 = r14
            r27 = r15
            r12 = r22
            r13 = r24
            r3 = 0
            r14 = r4
            r15 = r5
            r24 = r11
            r11 = r20
            goto L_0x0263
        L_0x0156:
            r11.o00O0O()
            boolean r2 = r11.Oooo0oO()
            r25 = -458753(0xfffffffffff8ffff, float:NaN)
            r3 = 0
            if (r2 == 0) goto L_0x01b1
            if (r10 == 0) goto L_0x0168
            oOOO0O0O.o000000o.OyIbF7L6XB r2 = oOOO0O0O.o000000o.OyIbF7L6XB.o0000OO0
            goto L_0x016a
        L_0x0168:
            r2 = r20
        L_0x016a:
            r10 = r13 & 4
            if (r10 == 0) goto L_0x0176
            androidx.compose.foundation.lazy.grid.SJowARcXwM r10 = androidx.compose.foundation.lazy.grid.DxDJysLV5r.eyd3OXAZgV(r11)
            r9 = r9 & -897(0xfffffffffffffc7f, float:NaN)
            r22 = r10
        L_0x0176:
            if (r12 == 0) goto L_0x0180
            float r10 = (float) r3
            oOOO0O0O.OooooOo.OooOoOO r12 = new oOOO0O0O.OooooOo.OooOoOO
            r12.<init>(r10, r10, r10, r10)
            r24 = r12
        L_0x0180:
            if (r0 == 0) goto L_0x0183
            r4 = r3
        L_0x0183:
            r0 = r13 & 32
            if (r0 == 0) goto L_0x0196
            if (r4 != 0) goto L_0x018f
            oOOO0O0O.OooooOo.R7N8DF4OVS r0 = androidx.compose.foundation.layout.Wja3o2vx62.BsUTWEAMAI()
        L_0x018d:
            r5 = r0
            goto L_0x0194
        L_0x018f:
            oOOO0O0O.OooooOo.R7N8DF4OVS r0 = androidx.compose.foundation.layout.Wja3o2vx62.eyd3OXAZgV()
            goto L_0x018d
        L_0x0194:
            r9 = r9 & r25
        L_0x0196:
            if (r17 == 0) goto L_0x019c
            oOOO0O0O.OooooOo.OooO0OO r6 = androidx.compose.foundation.layout.Wja3o2vx62.R7N8DF4OVS()
        L_0x019c:
            r0 = r13 & 128(0x80, float:1.794E-43)
            if (r0 == 0) goto L_0x01a8
            androidx.compose.foundation.gestures.eyd3OXAZgV r7 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOoOO(r11)
            r0 = -29360129(0xfffffffffe3fffff, float:-6.380294E37)
            r9 = r9 & r0
        L_0x01a8:
            if (r1 == 0) goto L_0x01ab
            r8 = 1
        L_0x01ab:
            r1 = r2
        L_0x01ac:
            r2 = r22
            r0 = r24
            goto L_0x01cc
        L_0x01b1:
            r11.o0OoOo0()
            r0 = r13 & 4
            if (r0 == 0) goto L_0x01ba
            r9 = r9 & -897(0xfffffffffffffc7f, float:NaN)
        L_0x01ba:
            r0 = r13 & 32
            if (r0 == 0) goto L_0x01c1
            r0 = r9 & r25
            r9 = r0
        L_0x01c1:
            r0 = r13 & 128(0x80, float:1.794E-43)
            if (r0 == 0) goto L_0x01c9
            r0 = -29360129(0xfffffffffe3fffff, float:-6.380294E37)
            r9 = r9 & r0
        L_0x01c9:
            r1 = r20
            goto L_0x01ac
        L_0x01cc:
            r11.OooOoO0()
            int r10 = r9 >> 3
            r12 = 239683573(0xe4947f5, float:2.4809809E-30)
            r11.o0ooOO0(r12)
            r12 = 1618982084(0x607fb4c4, float:7.370227E19)
            r11.o0ooOO0(r12)
            r12 = 0
            boolean r17 = r11.OooO0oO(r12)
            boolean r12 = r11.OooO0oO(r6)
            r12 = r17 | r12
            boolean r17 = r11.OooO0oO(r0)
            r12 = r12 | r17
            java.lang.Object r3 = r11.OooooOo()
            if (r12 != 0) goto L_0x01fd
            java.lang.Object r12 = oOOO0O0O.o00oO0o.C3058R7N8DF4OVS.HISPj7KHQ7()
            if (r3 != r12) goto L_0x01fb
            goto L_0x01fd
        L_0x01fb:
            r12 = 0
            goto L_0x0207
        L_0x01fd:
            androidx.compose.foundation.lazy.grid.LazyGridDslKt$rememberRowHeightSums$1$1 r3 = new androidx.compose.foundation.lazy.grid.LazyGridDslKt$rememberRowHeightSums$1$1
            r12 = 0
            r3.<init>(r0, r12, r6)
            r11.o000000(r3)
            goto L_0x01fb
        L_0x0207:
            r11.OooOo(r12)
            kotlin.jvm.functions.Function2 r3 = (kotlin.jvm.functions.Function2) r3
            r11.OooOo(r12)
            r12 = r10 & 14
            r17 = 196608(0x30000, float:2.75506E-40)
            r12 = r12 | r17
            r17 = r10 & 112(0x70, float:1.57E-43)
            r12 = r12 | r17
            r29 = r11
            r11 = r9 & 7168(0x1c00, float:1.0045E-41)
            r11 = r11 | r12
            r12 = r9 & r16
            r11 = r11 | r12
            r12 = r10 & r18
            r11 = r11 | r12
            r10 = r10 & r19
            r10 = r10 | r11
            int r11 = r9 << 6
            r11 = r11 & r21
            r10 = r10 | r11
            int r11 = r9 << 12
            r11 = r11 & r23
            r21 = r10 | r11
            int r9 = r9 >> 27
            r22 = r9 & 14
            r23 = 0
            r16 = 0
            r9 = r1
            r10 = r2
            r24 = r29
            r11 = r3
            r3 = 0
            r12 = r0
            r25 = r13
            r13 = r4
            r26 = r14
            r14 = r16
            r27 = r15
            r15 = r7
            r16 = r8
            r17 = r6
            r18 = r5
            r19 = r27
            r20 = r24
            androidx.compose.foundation.lazy.grid.DxDJysLV5r.HISPj7KHQ7(r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23)
            r13 = r0
            r11 = r1
            r12 = r2
            r14 = r4
            r15 = r5
            r16 = r6
            r17 = r7
            r18 = r8
        L_0x0263:
            androidx.compose.runtime.OooO0Oo r0 = r24.OooOoo0()
            if (r0 != 0) goto L_0x026a
            goto L_0x027a
        L_0x026a:
            androidx.compose.foundation.lazy.grid.LazyGridDslKt$LazyHorizontalGrid$1 r1 = new androidx.compose.foundation.lazy.grid.LazyGridDslKt$LazyHorizontalGrid$1
            r9 = r1
            r10 = r3
            r19 = r27
            r20 = r26
            r21 = r25
            r9.<init>(r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21)
            r0.OooOoO0(r1)
        L_0x027a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.lazy.grid.LazyGridDslKt$LazyHorizontalGrid$1.invoke(oOOO0O0O.o00oO0o.cWbN6pumKk, int):void");
    }
}
