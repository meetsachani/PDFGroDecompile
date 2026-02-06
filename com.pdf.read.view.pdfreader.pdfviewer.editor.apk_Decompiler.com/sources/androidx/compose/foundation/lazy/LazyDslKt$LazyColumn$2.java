package androidx.compose.foundation.lazy;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.OooooO0.C0911OooO0OO;
import oOOO0O0O.OooooOo.C0950OooO0OO;
import oOOO0O0O.OooooOo.C0971OooOoO;
import oOOO0O0O.o000000o.C1080Wja3o2vx62;
import oOOO0O0O.o000000o.OooO0O0;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;

final class LazyDslKt$LazyColumn$2 extends Lambda implements Function2<C3061cWbN6pumKk, Integer, Unit> {
    final /* synthetic */ int $$changed;
    final /* synthetic */ int $$default;
    final /* synthetic */ Function1<Object, Unit> $content;
    final /* synthetic */ C0971OooOoO $contentPadding;
    final /* synthetic */ C0911OooO0OO $flingBehavior;
    final /* synthetic */ C1080Wja3o2vx62 $horizontalAlignment;
    final /* synthetic */ OooO0O0 $modifier;
    final /* synthetic */ boolean $reverseLayout;
    final /* synthetic */ R7N8DF4OVS $state;
    final /* synthetic */ C0950OooO0OO $verticalArrangement;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public LazyDslKt$LazyColumn$2(OooO0O0 oooO0O0, R7N8DF4OVS r7n8df4ovs, C0971OooOoO oooOoO, boolean z, C0950OooO0OO oooO0OO, C1080Wja3o2vx62 wja3o2vx62, C0911OooO0OO oooO0OO2, Function1<Object, Unit> function1, int i, int i2) {
        super(2);
        this.$modifier = oooO0O0;
        this.$state = r7n8df4ovs;
        this.$contentPadding = oooOoO;
        this.$reverseLayout = z;
        this.$verticalArrangement = oooO0OO;
        this.$horizontalAlignment = wja3o2vx62;
        this.$flingBehavior = oooO0OO2;
        this.$content = function1;
        this.$$changed = i;
        this.$$default = i2;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((C3061cWbN6pumKk) obj, ((Number) obj2).intValue());
        return Unit.INSTANCE;
    }

    /* JADX WARNING: Removed duplicated region for block: B:122:0x01b9  */
    /* JADX WARNING: Removed duplicated region for block: B:124:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:61:0x00b9  */
    /* JADX WARNING: Removed duplicated region for block: B:70:0x00d0  */
    /* JADX WARNING: Removed duplicated region for block: B:71:0x00d3  */
    /* JADX WARNING: Removed duplicated region for block: B:82:0x00f6  */
    /* JADX WARNING: Removed duplicated region for block: B:84:0x010b  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void invoke(oOOO0O0O.o00oO0o.C3061cWbN6pumKk r25, int r26) {
        /*
            r24 = this;
            r0 = r24
            oOOO0O0O.o000000o.OooO0O0 r1 = r0.$modifier
            androidx.compose.foundation.lazy.R7N8DF4OVS r2 = r0.$state
            oOOO0O0O.OooooOo.OooOoO r3 = r0.$contentPadding
            boolean r4 = r0.$reverseLayout
            oOOO0O0O.OooooOo.OooO0OO r5 = r0.$verticalArrangement
            oOOO0O0O.o000000o.Wja3o2vx62 r6 = r0.$horizontalAlignment
            oOOO0O0O.OooooO0.OooO0OO r7 = r0.$flingBehavior
            kotlin.jvm.functions.Function1<java.lang.Object, kotlin.Unit> r15 = r0.$content
            int r8 = r0.$$changed
            r14 = r8 | 1
            int r13 = r0.$$default
            java.lang.String r9 = "content"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r15, r9)
            r12 = r25
            androidx.compose.runtime.DxDJysLV5r r12 = (androidx.compose.runtime.DxDJysLV5r) r12
            r9 = -563353797(0xffffffffde6be73b, float:-4.24965505E18)
            r12.o0ooOOo(r9)
            r9 = r13 & 1
            if (r9 == 0) goto L_0x002e
            r8 = r8 | 7
            goto L_0x003e
        L_0x002e:
            r8 = r14 & 14
            if (r8 != 0) goto L_0x003d
            boolean r8 = r12.OooO0oO(r1)
            if (r8 == 0) goto L_0x003a
            r8 = 4
            goto L_0x003b
        L_0x003a:
            r8 = 2
        L_0x003b:
            r8 = r8 | r14
            goto L_0x003e
        L_0x003d:
            r8 = r14
        L_0x003e:
            r10 = r14 & 112(0x70, float:1.57E-43)
            if (r10 != 0) goto L_0x0052
            r10 = r13 & 2
            if (r10 != 0) goto L_0x004f
            boolean r10 = r12.OooO0oO(r2)
            if (r10 == 0) goto L_0x004f
            r10 = 32
            goto L_0x0051
        L_0x004f:
            r10 = 16
        L_0x0051:
            r8 = r8 | r10
        L_0x0052:
            r10 = r13 & 4
            if (r10 == 0) goto L_0x0059
            r8 = r8 | 384(0x180, float:5.38E-43)
            goto L_0x0069
        L_0x0059:
            r11 = r14 & 896(0x380, float:1.256E-42)
            if (r11 != 0) goto L_0x0069
            boolean r11 = r12.OooO0oO(r3)
            if (r11 == 0) goto L_0x0066
            r11 = 256(0x100, float:3.59E-43)
            goto L_0x0068
        L_0x0066:
            r11 = 128(0x80, float:1.794E-43)
        L_0x0068:
            r8 = r8 | r11
        L_0x0069:
            r11 = r13 & 8
            if (r11 == 0) goto L_0x0070
            r8 = r8 | 3072(0xc00, float:4.305E-42)
            goto L_0x0080
        L_0x0070:
            r0 = r14 & 7168(0x1c00, float:1.0045E-41)
            if (r0 != 0) goto L_0x0080
            boolean r0 = r12.OooO0oo(r4)
            if (r0 == 0) goto L_0x007d
            r0 = 2048(0x800, float:2.87E-42)
            goto L_0x007f
        L_0x007d:
            r0 = 1024(0x400, float:1.435E-42)
        L_0x007f:
            r8 = r8 | r0
        L_0x0080:
            r0 = 57344(0xe000, float:8.0356E-41)
            r16 = r14 & r0
            if (r16 != 0) goto L_0x0098
            r16 = r13 & 16
            if (r16 != 0) goto L_0x0094
            boolean r16 = r12.OooO0oO(r5)
            if (r16 == 0) goto L_0x0094
            r16 = 16384(0x4000, float:2.2959E-41)
            goto L_0x0096
        L_0x0094:
            r16 = 8192(0x2000, float:1.14794E-41)
        L_0x0096:
            r8 = r8 | r16
        L_0x0098:
            r16 = r13 & 32
            r17 = 458752(0x70000, float:6.42848E-40)
            if (r16 == 0) goto L_0x00a3
            r18 = 196608(0x30000, float:2.75506E-40)
        L_0x00a0:
            r8 = r8 | r18
            goto L_0x00b3
        L_0x00a3:
            r18 = r14 & r17
            if (r18 != 0) goto L_0x00b3
            boolean r18 = r12.OooO0oO(r6)
            if (r18 == 0) goto L_0x00b0
            r18 = 131072(0x20000, float:1.83671E-40)
            goto L_0x00a0
        L_0x00b0:
            r18 = 65536(0x10000, float:9.18355E-41)
            goto L_0x00a0
        L_0x00b3:
            r18 = 3670016(0x380000, float:5.142788E-39)
            r19 = r14 & r18
            if (r19 != 0) goto L_0x00ca
            r19 = r13 & 64
            if (r19 != 0) goto L_0x00c6
            boolean r19 = r12.OooO0oO(r7)
            if (r19 == 0) goto L_0x00c6
            r19 = 1048576(0x100000, float:1.469368E-39)
            goto L_0x00c8
        L_0x00c6:
            r19 = 524288(0x80000, float:7.34684E-40)
        L_0x00c8:
            r8 = r8 | r19
        L_0x00ca:
            r0 = r13 & 128(0x80, float:1.794E-43)
            r19 = 12582912(0xc00000, float:1.7632415E-38)
            if (r0 == 0) goto L_0x00d3
            r8 = r8 | r19
            goto L_0x00e4
        L_0x00d3:
            r0 = 29360128(0x1c00000, float:7.052966E-38)
            r0 = r0 & r14
            if (r0 != 0) goto L_0x00e4
            boolean r0 = r12.OooO0oO(r15)
            if (r0 == 0) goto L_0x00e1
            r0 = 8388608(0x800000, float:1.17549435E-38)
            goto L_0x00e3
        L_0x00e1:
            r0 = 4194304(0x400000, float:5.877472E-39)
        L_0x00e3:
            r8 = r8 | r0
        L_0x00e4:
            r0 = 23967451(0x16db6db, float:4.3661218E-38)
            r0 = r0 & r8
            r26 = r1
            r1 = 4793490(0x492492, float:6.71711E-39)
            if (r0 != r1) goto L_0x010b
            boolean r0 = r12.OoooO0()
            if (r0 != 0) goto L_0x00f6
            goto L_0x010b
        L_0x00f6:
            r12.o0OoOo0()
            r9 = r26
            r10 = r2
            r11 = r3
            r20 = r12
            r21 = r13
            r22 = r14
            r23 = r15
        L_0x0105:
            r12 = r4
            r13 = r5
            r14 = r6
            r15 = r7
            goto L_0x01b2
        L_0x010b:
            r12.o00O0O()
            boolean r0 = r12.Oooo0oO()
            r1 = -3670017(0xffffffffffc7ffff, float:NaN)
            r20 = -57345(0xffffffffffff1fff, float:NaN)
            if (r0 == 0) goto L_0x015a
            if (r9 == 0) goto L_0x011f
            oOOO0O0O.o000000o.OyIbF7L6XB r0 = oOOO0O0O.o000000o.OyIbF7L6XB.o0000OO0
            goto L_0x0121
        L_0x011f:
            r0 = r26
        L_0x0121:
            r9 = r13 & 2
            if (r9 == 0) goto L_0x012b
            androidx.compose.foundation.lazy.R7N8DF4OVS r2 = androidx.compose.foundation.lazy.Wja3o2vx62.BsUTWEAMAI(r12)
            r8 = r8 & -113(0xffffffffffffff8f, float:NaN)
        L_0x012b:
            r9 = 0
            if (r10 == 0) goto L_0x0135
            float r3 = (float) r9
            oOOO0O0O.OooooOo.OooOoOO r10 = new oOOO0O0O.OooooOo.OooOoOO
            r10.<init>(r3, r3, r3, r3)
            r3 = r10
        L_0x0135:
            if (r11 == 0) goto L_0x0138
            r4 = r9
        L_0x0138:
            r9 = r13 & 16
            if (r9 == 0) goto L_0x0149
            if (r4 != 0) goto L_0x0143
            oOOO0O0O.OooooOo.OooO0OO r5 = androidx.compose.foundation.layout.Wja3o2vx62.R7N8DF4OVS()
            goto L_0x0147
        L_0x0143:
            oOOO0O0O.OooooOo.OooO0OO r5 = androidx.compose.foundation.layout.Wja3o2vx62.HISPj7KHQ7()
        L_0x0147:
            r8 = r8 & r20
        L_0x0149:
            if (r16 == 0) goto L_0x014f
            oOOO0O0O.o000000o.Wja3o2vx62 r6 = oOOO0O0O.o000000o.C1079HISPj7KHQ7.OooO0O0()
        L_0x014f:
            r9 = r13 & 64
            if (r9 == 0) goto L_0x0158
            androidx.compose.foundation.gestures.eyd3OXAZgV r7 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOoOO(r12)
            r8 = r8 & r1
        L_0x0158:
            r1 = r0
            goto L_0x0171
        L_0x015a:
            r12.o0OoOo0()
            r0 = r13 & 2
            if (r0 == 0) goto L_0x0163
            r8 = r8 & -113(0xffffffffffffff8f, float:NaN)
        L_0x0163:
            r0 = r13 & 16
            if (r0 == 0) goto L_0x016a
            r0 = r8 & r20
            r8 = r0
        L_0x016a:
            r0 = r13 & 64
            if (r0 == 0) goto L_0x016f
            r8 = r8 & r1
        L_0x016f:
            r1 = r26
        L_0x0171:
            r12.OooOoO0()
            r0 = r8 & 14
            r0 = r0 | r19
            r9 = r8 & 112(0x70, float:1.57E-43)
            r0 = r0 | r9
            r9 = r8 & 896(0x380, float:1.256E-42)
            r0 = r0 | r9
            r9 = r8 & 7168(0x1c00, float:1.0045E-41)
            r0 = r0 | r9
            r9 = 57344(0xe000, float:8.0356E-41)
            r9 = r9 & r8
            r0 = r0 | r9
            r9 = r8 & r17
            r0 = r0 | r9
            r9 = r8 & r18
            r0 = r0 | r9
            r9 = 234881024(0xe000000, float:1.5777218E-30)
            int r8 = r8 << 3
            r8 = r8 & r9
            r18 = r0 | r8
            r19 = 0
            r0 = 1
            r8 = r1
            r9 = r2
            r10 = r3
            r11 = r4
            r20 = r12
            r12 = r5
            r21 = r13
            r13 = r6
            r22 = r14
            r14 = r7
            r23 = r15
            r15 = r0
            r16 = r23
            r17 = r20
            androidx.compose.foundation.lazy.Wja3o2vx62.HISPj7KHQ7(r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19)
            r9 = r1
            r10 = r2
            r11 = r3
            goto L_0x0105
        L_0x01b2:
            androidx.compose.runtime.OooO0Oo r0 = r20.OooOoo0()
            if (r0 != 0) goto L_0x01b9
            goto L_0x01c8
        L_0x01b9:
            androidx.compose.foundation.lazy.LazyDslKt$LazyColumn$2 r1 = new androidx.compose.foundation.lazy.LazyDslKt$LazyColumn$2
            r8 = r1
            r16 = r23
            r17 = r22
            r18 = r21
            r8.<init>(r9, r10, r11, r12, r13, r14, r15, r16, r17, r18)
            r0.OooOoO0(r1)
        L_0x01c8:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.lazy.LazyDslKt$LazyColumn$2.invoke(oOOO0O0O.o00oO0o.cWbN6pumKk, int):void");
    }
}
