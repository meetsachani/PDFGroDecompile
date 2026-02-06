package androidx.compose.material;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.OooooOO.C0933OooO0OO;
import oOOO0O0O.o000000o.OooO0O0;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;

final class TabKt$LeadingIconTab$3 extends Lambda implements Function2<C3061cWbN6pumKk, Integer, Unit> {
    final /* synthetic */ int $$changed;
    final /* synthetic */ int $$default;
    final /* synthetic */ boolean $enabled;
    final /* synthetic */ Function2<C3061cWbN6pumKk, Integer, Unit> $icon;
    final /* synthetic */ C0933OooO0OO $interactionSource;
    final /* synthetic */ OooO0O0 $modifier;
    final /* synthetic */ Function0<Unit> $onClick;
    final /* synthetic */ boolean $selected;
    final /* synthetic */ long $selectedContentColor;
    final /* synthetic */ Function2<C3061cWbN6pumKk, Integer, Unit> $text;
    final /* synthetic */ long $unselectedContentColor;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public TabKt$LeadingIconTab$3(boolean z, Function0<Unit> function0, Function2<? super C3061cWbN6pumKk, ? super Integer, Unit> function2, Function2<? super C3061cWbN6pumKk, ? super Integer, Unit> function22, OooO0O0 oooO0O0, boolean z2, C0933OooO0OO oooO0OO, long j, long j2, int i, int i2) {
        super(2);
        this.$selected = z;
        this.$onClick = function0;
        this.$text = function2;
        this.$icon = function22;
        this.$modifier = oooO0O0;
        this.$enabled = z2;
        this.$interactionSource = oooO0OO;
        this.$selectedContentColor = j;
        this.$unselectedContentColor = j2;
        this.$$changed = i;
        this.$$default = i2;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((C3061cWbN6pumKk) obj, ((Number) obj2).intValue());
        return Unit.INSTANCE;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v7, resolved type: oOOO0O0O.OooooOO.OooO0OO} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:128:0x021f  */
    /* JADX WARNING: Removed duplicated region for block: B:130:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:67:0x00d4  */
    /* JADX WARNING: Removed duplicated region for block: B:69:0x00d9  */
    /* JADX WARNING: Removed duplicated region for block: B:77:0x00f1  */
    /* JADX WARNING: Removed duplicated region for block: B:84:0x0108  */
    /* JADX WARNING: Removed duplicated region for block: B:87:0x0111  */
    /* JADX WARNING: Removed duplicated region for block: B:98:0x0133  */
    /* JADX WARNING: Removed duplicated region for block: B:99:0x0148  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void invoke(oOOO0O0O.o00oO0o.C3061cWbN6pumKk r32, int r33) {
        /*
            r31 = this;
            r0 = r31
            boolean r15 = r0.$selected
            kotlin.jvm.functions.Function0<kotlin.Unit> r14 = r0.$onClick
            kotlin.jvm.functions.Function2<oOOO0O0O.o00oO0o.cWbN6pumKk, java.lang.Integer, kotlin.Unit> r13 = r0.$text
            kotlin.jvm.functions.Function2<oOOO0O0O.o00oO0o.cWbN6pumKk, java.lang.Integer, kotlin.Unit> r12 = r0.$icon
            oOOO0O0O.o000000o.OooO0O0 r7 = r0.$modifier
            boolean r8 = r0.$enabled
            oOOO0O0O.OooooOO.OooO0OO r9 = r0.$interactionSource
            long r10 = r0.$selectedContentColor
            long r5 = r0.$unselectedContentColor
            int r2 = r0.$$changed
            r18 = 1
            r1 = r2 | 1
            int r4 = r0.$$default
            int r21 = androidx.compose.material.C0331OoooO.HISPj7KHQ7
            java.lang.String r3 = "onClick"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r14, r3)
            java.lang.String r3 = "text"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r13, r3)
            java.lang.String r3 = "icon"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r12, r3)
            r3 = r32
            androidx.compose.runtime.DxDJysLV5r r3 = (androidx.compose.runtime.DxDJysLV5r) r3
            r0 = -1499861761(0xffffffffa699ecff, float:-1.0680746E-15)
            r3.o0ooOOo(r0)
            r0 = r4 & 1
            if (r0 == 0) goto L_0x003f
            r0 = r2 | 7
        L_0x003d:
            r2 = 2
            goto L_0x0050
        L_0x003f:
            r0 = r1 & 14
            if (r0 != 0) goto L_0x004e
            boolean r0 = r3.OooO0oo(r15)
            if (r0 == 0) goto L_0x004b
            r0 = 4
            goto L_0x004c
        L_0x004b:
            r0 = 2
        L_0x004c:
            r0 = r0 | r1
            goto L_0x003d
        L_0x004e:
            r0 = r1
            goto L_0x003d
        L_0x0050:
            r2 = r2 & r4
            if (r2 == 0) goto L_0x0057
            r0 = r0 | 48
        L_0x0055:
            r2 = 4
            goto L_0x0068
        L_0x0057:
            r2 = r1 & 112(0x70, float:1.57E-43)
            if (r2 != 0) goto L_0x0055
            boolean r2 = r3.OooO0oO(r14)
            if (r2 == 0) goto L_0x0064
            r2 = 32
            goto L_0x0066
        L_0x0064:
            r2 = 16
        L_0x0066:
            r0 = r0 | r2
            goto L_0x0055
        L_0x0068:
            r2 = r2 & r4
            if (r2 == 0) goto L_0x006e
            r0 = r0 | 384(0x180, float:5.38E-43)
            goto L_0x007e
        L_0x006e:
            r2 = r1 & 896(0x380, float:1.256E-42)
            if (r2 != 0) goto L_0x007e
            boolean r2 = r3.OooO0oO(r13)
            if (r2 == 0) goto L_0x007b
            r2 = 256(0x100, float:3.59E-43)
            goto L_0x007d
        L_0x007b:
            r2 = 128(0x80, float:1.794E-43)
        L_0x007d:
            r0 = r0 | r2
        L_0x007e:
            r2 = r4 & 8
            if (r2 == 0) goto L_0x0087
            r0 = r0 | 3072(0xc00, float:4.305E-42)
        L_0x0084:
            r2 = 16
            goto L_0x0098
        L_0x0087:
            r2 = r1 & 7168(0x1c00, float:1.0045E-41)
            if (r2 != 0) goto L_0x0084
            boolean r2 = r3.OooO0oO(r12)
            if (r2 == 0) goto L_0x0094
            r2 = 2048(0x800, float:2.87E-42)
            goto L_0x0096
        L_0x0094:
            r2 = 1024(0x400, float:1.435E-42)
        L_0x0096:
            r0 = r0 | r2
            goto L_0x0084
        L_0x0098:
            r2 = r2 & r4
            if (r2 == 0) goto L_0x00a0
            r0 = r0 | 24576(0x6000, float:3.4438E-41)
        L_0x009d:
            r17 = 32
            goto L_0x00b5
        L_0x00a0:
            r19 = 57344(0xe000, float:8.0356E-41)
            r19 = r1 & r19
            if (r19 != 0) goto L_0x009d
            boolean r19 = r3.OooO0oO(r7)
            if (r19 == 0) goto L_0x00b0
            r19 = 16384(0x4000, float:2.2959E-41)
            goto L_0x00b2
        L_0x00b0:
            r19 = 8192(0x2000, float:1.14794E-41)
        L_0x00b2:
            r0 = r0 | r19
            goto L_0x009d
        L_0x00b5:
            r17 = r4 & 32
            if (r17 == 0) goto L_0x00be
            r19 = 196608(0x30000, float:2.75506E-40)
        L_0x00bb:
            r0 = r0 | r19
            goto L_0x00d0
        L_0x00be:
            r19 = 458752(0x70000, float:6.42848E-40)
            r19 = r1 & r19
            if (r19 != 0) goto L_0x00d0
            boolean r19 = r3.OooO0oo(r8)
            if (r19 == 0) goto L_0x00cd
            r19 = 131072(0x20000, float:1.83671E-40)
            goto L_0x00bb
        L_0x00cd:
            r19 = 65536(0x10000, float:9.18355E-41)
            goto L_0x00bb
        L_0x00d0:
            r19 = r4 & 64
            if (r19 == 0) goto L_0x00d9
            r20 = 1572864(0x180000, float:2.204052E-39)
        L_0x00d6:
            r0 = r0 | r20
            goto L_0x00eb
        L_0x00d9:
            r20 = 3670016(0x380000, float:5.142788E-39)
            r20 = r1 & r20
            if (r20 != 0) goto L_0x00eb
            boolean r20 = r3.OooO0oO(r9)
            if (r20 == 0) goto L_0x00e8
            r20 = 1048576(0x100000, float:1.469368E-39)
            goto L_0x00d6
        L_0x00e8:
            r20 = 524288(0x80000, float:7.34684E-40)
            goto L_0x00d6
        L_0x00eb:
            r20 = 29360128(0x1c00000, float:7.052966E-38)
            r20 = r1 & r20
            if (r20 != 0) goto L_0x0108
            r20 = r7
            r21 = r8
            r7 = 128(0x80, float:1.794E-43)
            r8 = r4 & 128(0x80, float:1.794E-43)
            if (r8 != 0) goto L_0x0104
            boolean r7 = r3.OooO0o(r10)
            if (r7 == 0) goto L_0x0104
            r7 = 8388608(0x800000, float:1.17549435E-38)
            goto L_0x0106
        L_0x0104:
            r7 = 4194304(0x400000, float:5.877472E-39)
        L_0x0106:
            r0 = r0 | r7
            goto L_0x010c
        L_0x0108:
            r20 = r7
            r21 = r8
        L_0x010c:
            r7 = 234881024(0xe000000, float:1.5777218E-30)
            r7 = r7 & r1
            if (r7 != 0) goto L_0x0123
            r7 = 256(0x100, float:3.59E-43)
            r8 = r4 & 256(0x100, float:3.59E-43)
            if (r8 != 0) goto L_0x0120
            boolean r7 = r3.OooO0o(r5)
            if (r7 == 0) goto L_0x0120
            r7 = 67108864(0x4000000, float:1.5046328E-36)
            goto L_0x0122
        L_0x0120:
            r7 = 33554432(0x2000000, float:9.403955E-38)
        L_0x0122:
            r0 = r0 | r7
        L_0x0123:
            r7 = 191739611(0xb6db6db, float:4.5782105E-32)
            r7 = r7 & r0
            r8 = 38347922(0x2492492, float:1.4777643E-37)
            if (r7 != r8) goto L_0x0148
            boolean r7 = r3.OoooO0()
            if (r7 != 0) goto L_0x0133
            goto L_0x0148
        L_0x0133:
            r3.o0OoOo0()
            r17 = r12
            r19 = r13
            r22 = r14
            r23 = r15
            r12 = r20
            r13 = r21
            r21 = r4
            r14 = r9
            r15 = r10
            goto L_0x0218
        L_0x0148:
            r3.o00O0O()
            boolean r7 = r3.Oooo0oO()
            r8 = -234881025(0xfffffffff1ffffff, float:-2.535301E30)
            r22 = -29360129(0xfffffffffe3fffff, float:-6.380294E37)
            if (r7 == 0) goto L_0x01a9
            if (r2 == 0) goto L_0x015c
            oOOO0O0O.o000000o.OyIbF7L6XB r7 = oOOO0O0O.o000000o.OyIbF7L6XB.o0000OO0
            goto L_0x015e
        L_0x015c:
            r7 = r20
        L_0x015e:
            if (r17 == 0) goto L_0x0161
            goto L_0x0163
        L_0x0161:
            r18 = r21
        L_0x0163:
            if (r19 == 0) goto L_0x0180
            r2 = -492369756(0xffffffffe2a708a4, float:-1.5406144E21)
            r3.o0ooOO0(r2)
            java.lang.Object r2 = r3.OooooOo()
            java.lang.Object r9 = oOOO0O0O.o00oO0o.C3058R7N8DF4OVS.HISPj7KHQ7()
            if (r2 != r9) goto L_0x0179
            oOOO0O0O.OooooOO.OooO0Oo r2 = oOOO0O0O.OoooOoo.C0810OooO0o.OooOOOo(r3)
        L_0x0179:
            r9 = 0
            r3.OooOo(r9)
            r9 = r2
            oOOO0O0O.OooooOO.OooO0OO r9 = (oOOO0O0O.OooooOO.C0933OooO0OO) r9
        L_0x0180:
            r2 = 128(0x80, float:1.794E-43)
            r2 = r2 & r4
            if (r2 == 0) goto L_0x0195
            oOOO0O0O.o00oO0o.OoooOo0 r2 = androidx.compose.material.OooOO0O.HISPj7KHQ7()
            java.lang.Object r2 = r3.OooOOOO(r2)
            oOOO0O0O.o00000Oo.OooOO0O r2 = (oOOO0O0O.o00000Oo.OooOO0O) r2
            long r10 = r2.OooO0oo()
            r0 = r0 & r22
        L_0x0195:
            r2 = 256(0x100, float:3.59E-43)
            r2 = r2 & r4
            if (r2 == 0) goto L_0x01a3
            float r2 = oOOO0O0O.oO0oOO0O.C8259OooOO0O.OooOooo(r3)
            long r5 = oOOO0O0O.o00000Oo.OooOO0O.OyIbF7L6XB(r10, r2)
            r0 = r0 & r8
        L_0x01a3:
            r20 = r7
            r2 = r9
            r29 = r10
            goto L_0x01be
        L_0x01a9:
            r3.o0OoOo0()
            r2 = 128(0x80, float:1.794E-43)
            r2 = r2 & r4
            if (r2 == 0) goto L_0x01b3
            r0 = r0 & r22
        L_0x01b3:
            r2 = 256(0x100, float:3.59E-43)
            r2 = r2 & r4
            if (r2 == 0) goto L_0x01b9
            r0 = r0 & r8
        L_0x01b9:
            r2 = r9
            r29 = r10
            r18 = r21
        L_0x01be:
            r3.OooOoO0()
            int r7 = r0 >> 15
            r7 = r7 & 896(0x380, float:1.256E-42)
            r27 = r7 | 6
            r23 = 0
            r28 = 2
            r22 = 1
            r24 = r29
            r26 = r3
            oOOO0O0O.oo000o.Wja3o2vx62 r11 = oOOO0O0O.oo000o.OyIbF7L6XB.eyd3OXAZgV(r22, r23, r24, r26, r27, r28)
            androidx.compose.material.TabKt$LeadingIconTab$2 r10 = new androidx.compose.material.TabKt$LeadingIconTab$2
            r7 = r10
            r8 = r20
            r9 = r15
            r21 = r4
            r4 = r10
            r10 = r2
            r17 = r12
            r12 = r18
            r19 = r13
            r13 = r14
            r22 = r14
            r14 = r17
            r23 = r15
            r15 = r0
            r16 = r19
            r7.<init>(r8, r9, r10, r11, r12, r13, r14, r15, r16)
            r7 = 866677691(0x33a873bb, float:7.844161E-8)
            androidx.compose.runtime.internal.HISPj7KHQ7 r12 = oOOO0O0O.o0O0O00.HISPj7KHQ7.Wja3o2vx62(r3, r7, r4)
            int r4 = r0 >> 21
            r7 = r4 & 14
            r7 = r7 | 3072(0xc00, float:4.305E-42)
            r4 = r4 & 112(0x70, float:1.57E-43)
            r4 = r4 | r7
            int r0 = r0 << 6
            r0 = r0 & 896(0x380, float:1.256E-42)
            r14 = r4 | r0
            r7 = r29
            r9 = r5
            r11 = r23
            r13 = r3
            androidx.compose.material.C0331OoooO.Wja3o2vx62(r7, r9, r11, r12, r13, r14)
            r14 = r2
            r13 = r18
            r12 = r20
            r15 = r29
        L_0x0218:
            androidx.compose.runtime.OooO0Oo r0 = r3.OooOoo0()
            if (r0 != 0) goto L_0x021f
            goto L_0x0236
        L_0x021f:
            androidx.compose.material.TabKt$LeadingIconTab$3 r2 = new androidx.compose.material.TabKt$LeadingIconTab$3
            r7 = r2
            r8 = r23
            r9 = r22
            r10 = r19
            r11 = r17
            r17 = r5
            r19 = r1
            r20 = r21
            r7.<init>(r8, r9, r10, r11, r12, r13, r14, r15, r17, r19, r20)
            r0.OooOoO0(r2)
        L_0x0236:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material.TabKt$LeadingIconTab$3.invoke(oOOO0O0O.o00oO0o.cWbN6pumKk, int):void");
    }
}
