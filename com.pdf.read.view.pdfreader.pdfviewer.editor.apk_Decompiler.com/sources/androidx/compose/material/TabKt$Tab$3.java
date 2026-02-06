package androidx.compose.material;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.OooooOO.C0933OooO0OO;
import oOOO0O0O.o000000o.OooO0O0;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;

final class TabKt$Tab$3 extends Lambda implements Function2<C3061cWbN6pumKk, Integer, Unit> {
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
    public TabKt$Tab$3(boolean z, Function0<Unit> function0, OooO0O0 oooO0O0, boolean z2, Function2<? super C3061cWbN6pumKk, ? super Integer, Unit> function2, Function2<? super C3061cWbN6pumKk, ? super Integer, Unit> function22, C0933OooO0OO oooO0OO, long j, long j2, int i, int i2) {
        super(2);
        this.$selected = z;
        this.$onClick = function0;
        this.$modifier = oooO0O0;
        this.$enabled = z2;
        this.$text = function2;
        this.$icon = function22;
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

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v7, resolved type: oOOO0O0O.OooooOO.OooO0OO} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:137:0x0232  */
    /* JADX WARNING: Removed duplicated region for block: B:139:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:67:0x00d4  */
    /* JADX WARNING: Removed duplicated region for block: B:69:0x00d9  */
    /* JADX WARNING: Removed duplicated region for block: B:77:0x00ef  */
    /* JADX WARNING: Removed duplicated region for block: B:84:0x0106  */
    /* JADX WARNING: Removed duplicated region for block: B:87:0x010f  */
    /* JADX WARNING: Removed duplicated region for block: B:98:0x0131  */
    /* JADX WARNING: Removed duplicated region for block: B:99:0x0145  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void invoke(oOOO0O0O.o00oO0o.C3061cWbN6pumKk r30, int r31) {
        /*
            r29 = this;
            r0 = r29
            boolean r14 = r0.$selected
            kotlin.jvm.functions.Function0<kotlin.Unit> r15 = r0.$onClick
            oOOO0O0O.o000000o.OooO0O0 r7 = r0.$modifier
            boolean r8 = r0.$enabled
            kotlin.jvm.functions.Function2<oOOO0O0O.o00oO0o.cWbN6pumKk, java.lang.Integer, kotlin.Unit> r9 = r0.$text
            kotlin.jvm.functions.Function2<oOOO0O0O.o00oO0o.cWbN6pumKk, java.lang.Integer, kotlin.Unit> r10 = r0.$icon
            oOOO0O0O.OooooOO.OooO0OO r11 = r0.$interactionSource
            long r12 = r0.$selectedContentColor
            long r5 = r0.$unselectedContentColor
            int r2 = r0.$$changed
            r18 = 1
            r1 = r2 | 1
            int r4 = r0.$$default
            int r21 = androidx.compose.material.C0331OoooO.HISPj7KHQ7
            java.lang.String r3 = "onClick"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r15, r3)
            r3 = r30
            androidx.compose.runtime.DxDJysLV5r r3 = (androidx.compose.runtime.DxDJysLV5r) r3
            r0 = -1486097588(0xffffffffa76bf34c, float:-3.2744693E-15)
            r3.o0ooOOo(r0)
            r0 = r4 & 1
            if (r0 == 0) goto L_0x0035
            r0 = r2 | 7
        L_0x0033:
            r2 = 2
            goto L_0x0046
        L_0x0035:
            r0 = r1 & 14
            if (r0 != 0) goto L_0x0044
            boolean r0 = r3.OooO0oo(r14)
            if (r0 == 0) goto L_0x0041
            r0 = 4
            goto L_0x0042
        L_0x0041:
            r0 = 2
        L_0x0042:
            r0 = r0 | r1
            goto L_0x0033
        L_0x0044:
            r0 = r1
            goto L_0x0033
        L_0x0046:
            r2 = r2 & r4
            if (r2 == 0) goto L_0x004d
            r0 = r0 | 48
        L_0x004b:
            r2 = 4
            goto L_0x005e
        L_0x004d:
            r2 = r1 & 112(0x70, float:1.57E-43)
            if (r2 != 0) goto L_0x004b
            boolean r2 = r3.OooO0oO(r15)
            if (r2 == 0) goto L_0x005a
            r2 = 32
            goto L_0x005c
        L_0x005a:
            r2 = 16
        L_0x005c:
            r0 = r0 | r2
            goto L_0x004b
        L_0x005e:
            r2 = r2 & r4
            if (r2 == 0) goto L_0x0066
            r0 = r0 | 384(0x180, float:5.38E-43)
            r20 = r15
            goto L_0x0078
        L_0x0066:
            r20 = r15
            r15 = r1 & 896(0x380, float:1.256E-42)
            if (r15 != 0) goto L_0x0078
            boolean r15 = r3.OooO0oO(r7)
            if (r15 == 0) goto L_0x0075
            r15 = 256(0x100, float:3.59E-43)
            goto L_0x0077
        L_0x0075:
            r15 = 128(0x80, float:1.794E-43)
        L_0x0077:
            r0 = r0 | r15
        L_0x0078:
            r15 = r4 & 8
            if (r15 == 0) goto L_0x0083
            r0 = r0 | 3072(0xc00, float:4.305E-42)
            r21 = r7
        L_0x0080:
            r7 = 16
            goto L_0x0096
        L_0x0083:
            r21 = r7
            r7 = r1 & 7168(0x1c00, float:1.0045E-41)
            if (r7 != 0) goto L_0x0080
            boolean r7 = r3.OooO0oo(r8)
            if (r7 == 0) goto L_0x0092
            r7 = 2048(0x800, float:2.87E-42)
            goto L_0x0094
        L_0x0092:
            r7 = 1024(0x400, float:1.435E-42)
        L_0x0094:
            r0 = r0 | r7
            goto L_0x0080
        L_0x0096:
            r7 = r7 & r4
            r19 = 57344(0xe000, float:8.0356E-41)
            if (r7 == 0) goto L_0x00a1
            r0 = r0 | 24576(0x6000, float:3.4438E-41)
        L_0x009e:
            r17 = 32
            goto L_0x00b3
        L_0x00a1:
            r22 = r1 & r19
            if (r22 != 0) goto L_0x009e
            boolean r22 = r3.OooO0oO(r9)
            if (r22 == 0) goto L_0x00ae
            r22 = 16384(0x4000, float:2.2959E-41)
            goto L_0x00b0
        L_0x00ae:
            r22 = 8192(0x2000, float:1.14794E-41)
        L_0x00b0:
            r0 = r0 | r22
            goto L_0x009e
        L_0x00b3:
            r17 = r4 & 32
            r22 = 458752(0x70000, float:6.42848E-40)
            if (r17 == 0) goto L_0x00be
            r23 = 196608(0x30000, float:2.75506E-40)
        L_0x00bb:
            r0 = r0 | r23
            goto L_0x00ce
        L_0x00be:
            r23 = r1 & r22
            if (r23 != 0) goto L_0x00ce
            boolean r23 = r3.OooO0oO(r10)
            if (r23 == 0) goto L_0x00cb
            r23 = 131072(0x20000, float:1.83671E-40)
            goto L_0x00bb
        L_0x00cb:
            r23 = 65536(0x10000, float:9.18355E-41)
            goto L_0x00bb
        L_0x00ce:
            r23 = r4 & 64
            r24 = 3670016(0x380000, float:5.142788E-39)
            if (r23 == 0) goto L_0x00d9
            r25 = 1572864(0x180000, float:2.204052E-39)
        L_0x00d6:
            r0 = r0 | r25
            goto L_0x00e9
        L_0x00d9:
            r25 = r1 & r24
            if (r25 != 0) goto L_0x00e9
            boolean r25 = r3.OooO0oO(r11)
            if (r25 == 0) goto L_0x00e6
            r25 = 1048576(0x100000, float:1.469368E-39)
            goto L_0x00d6
        L_0x00e6:
            r25 = 524288(0x80000, float:7.34684E-40)
            goto L_0x00d6
        L_0x00e9:
            r25 = 29360128(0x1c00000, float:7.052966E-38)
            r25 = r1 & r25
            if (r25 != 0) goto L_0x0106
            r25 = r8
            r26 = r9
            r8 = 128(0x80, float:1.794E-43)
            r9 = r4 & 128(0x80, float:1.794E-43)
            if (r9 != 0) goto L_0x0102
            boolean r8 = r3.OooO0o(r12)
            if (r8 == 0) goto L_0x0102
            r8 = 8388608(0x800000, float:1.17549435E-38)
            goto L_0x0104
        L_0x0102:
            r8 = 4194304(0x400000, float:5.877472E-39)
        L_0x0104:
            r0 = r0 | r8
            goto L_0x010a
        L_0x0106:
            r25 = r8
            r26 = r9
        L_0x010a:
            r8 = 234881024(0xe000000, float:1.5777218E-30)
            r8 = r8 & r1
            if (r8 != 0) goto L_0x0121
            r8 = 256(0x100, float:3.59E-43)
            r9 = r4 & 256(0x100, float:3.59E-43)
            if (r9 != 0) goto L_0x011e
            boolean r8 = r3.OooO0o(r5)
            if (r8 == 0) goto L_0x011e
            r8 = 67108864(0x4000000, float:1.5046328E-36)
            goto L_0x0120
        L_0x011e:
            r8 = 33554432(0x2000000, float:9.403955E-38)
        L_0x0120:
            r0 = r0 | r8
        L_0x0121:
            r8 = 191739611(0xb6db6db, float:4.5782105E-32)
            r8 = r8 & r0
            r9 = 38347922(0x2492492, float:1.4777643E-37)
            if (r8 != r9) goto L_0x0145
            boolean r8 = r3.OoooO0()
            if (r8 != 0) goto L_0x0131
            goto L_0x0145
        L_0x0131:
            r3.o0OoOo0()
            r17 = r5
            r15 = r12
            r22 = r20
            r12 = r26
            r13 = r10
            r20 = r14
            r10 = r21
            r14 = r11
            r11 = r25
            goto L_0x022b
        L_0x0145:
            r3.o00O0O()
            boolean r8 = r3.Oooo0oO()
            r9 = -234881025(0xfffffffff1ffffff, float:-2.535301E30)
            r27 = -29360129(0xfffffffffe3fffff, float:-6.380294E37)
            r28 = 0
            if (r8 == 0) goto L_0x01b6
            if (r2 == 0) goto L_0x015b
            oOOO0O0O.o000000o.OyIbF7L6XB r2 = oOOO0O0O.o000000o.OyIbF7L6XB.o0000OO0
            goto L_0x015d
        L_0x015b:
            r2 = r21
        L_0x015d:
            if (r15 == 0) goto L_0x0162
            r8 = r18
            goto L_0x0164
        L_0x0162:
            r8 = r25
        L_0x0164:
            if (r7 == 0) goto L_0x0168
            r26 = r28
        L_0x0168:
            if (r17 == 0) goto L_0x016c
            r10 = r28
        L_0x016c:
            if (r23 == 0) goto L_0x0189
            r7 = -492369756(0xffffffffe2a708a4, float:-1.5406144E21)
            r3.o0ooOO0(r7)
            java.lang.Object r7 = r3.OooooOo()
            java.lang.Object r11 = oOOO0O0O.o00oO0o.C3058R7N8DF4OVS.HISPj7KHQ7()
            if (r7 != r11) goto L_0x0182
            oOOO0O0O.OooooOO.OooO0Oo r7 = oOOO0O0O.OoooOoo.C0810OooO0o.OooOOOo(r3)
        L_0x0182:
            r11 = 0
            r3.OooOo(r11)
            r11 = r7
            oOOO0O0O.OooooOO.OooO0OO r11 = (oOOO0O0O.OooooOO.C0933OooO0OO) r11
        L_0x0189:
            r7 = 128(0x80, float:1.794E-43)
            r7 = r7 & r4
            if (r7 == 0) goto L_0x019e
            oOOO0O0O.o00oO0o.OoooOo0 r7 = androidx.compose.material.OooOO0O.HISPj7KHQ7()
            java.lang.Object r7 = r3.OooOOOO(r7)
            oOOO0O0O.o00000Oo.OooOO0O r7 = (oOOO0O0O.o00000Oo.OooOO0O) r7
            long r12 = r7.OooO0oo()
            r0 = r0 & r27
        L_0x019e:
            r7 = 256(0x100, float:3.59E-43)
            r7 = r7 & r4
            if (r7 == 0) goto L_0x01ac
            float r5 = oOOO0O0O.oO0oOO0O.C8259OooOO0O.OooOooo(r3)
            long r5 = oOOO0O0O.o00000Oo.OooOO0O.OyIbF7L6XB(r12, r5)
            r0 = r0 & r9
        L_0x01ac:
            r25 = r8
            r21 = r11
            r15 = r26
        L_0x01b2:
            r26 = r12
            r12 = r10
            goto L_0x01cd
        L_0x01b6:
            r3.o0OoOo0()
            r2 = 128(0x80, float:1.794E-43)
            r2 = r2 & r4
            if (r2 == 0) goto L_0x01c0
            r0 = r0 & r27
        L_0x01c0:
            r2 = 256(0x100, float:3.59E-43)
            r2 = r2 & r4
            if (r2 == 0) goto L_0x01c6
            r0 = r0 & r9
        L_0x01c6:
            r2 = r21
            r15 = r26
            r21 = r11
            goto L_0x01b2
        L_0x01cd:
            r3.OooOoO0()
            if (r15 == 0) goto L_0x01de
            androidx.compose.material.TabKt$Tab$styledText$1$1 r7 = new androidx.compose.material.TabKt$Tab$styledText$1$1
            r7.<init>(r15, r0)
            r8 = -1729014781(0xffffffff98f15403, float:-6.238187E-24)
            androidx.compose.runtime.internal.HISPj7KHQ7 r28 = oOOO0O0O.o0O0O00.HISPj7KHQ7.Wja3o2vx62(r3, r8, r7)
        L_0x01de:
            r7 = r28
            androidx.compose.material.TabKt$Tab$2 r8 = new androidx.compose.material.TabKt$Tab$2
            r8.<init>(r7, r12, r0)
            r7 = -178151495(0xfffffffff5619fb9, float:-2.860123E32)
            androidx.compose.runtime.internal.HISPj7KHQ7 r16 = oOOO0O0O.o0O0O00.HISPj7KHQ7.Wja3o2vx62(r3, r7, r8)
            r7 = 12582912(0xc00000, float:1.7632415E-38)
            r8 = r0 & 14
            r7 = r7 | r8
            r8 = r0 & 112(0x70, float:1.57E-43)
            r7 = r7 | r8
            r8 = r0 & 896(0x380, float:1.256E-42)
            r7 = r7 | r8
            r8 = r0 & 7168(0x1c00, float:1.0045E-41)
            r7 = r7 | r8
            int r0 = r0 >> 6
            r8 = r0 & r19
            r7 = r7 | r8
            r8 = r0 & r22
            r7 = r7 | r8
            r0 = r0 & r24
            r18 = r7 | r0
            r19 = 0
            r7 = r14
            r8 = r20
            r9 = r2
            r10 = r25
            r11 = r21
            r0 = r12
            r12 = r26
            r23 = r15
            r22 = r20
            r20 = r14
            r14 = r5
            r17 = r3
            androidx.compose.material.C0331OoooO.HISPj7KHQ7(r7, r8, r9, r10, r11, r12, r14, r16, r17, r18, r19)
            r13 = r0
            r10 = r2
            r17 = r5
            r14 = r21
            r12 = r23
            r11 = r25
            r15 = r26
        L_0x022b:
            androidx.compose.runtime.OooO0Oo r0 = r3.OooOoo0()
            if (r0 != 0) goto L_0x0232
            goto L_0x0243
        L_0x0232:
            androidx.compose.material.TabKt$Tab$3 r2 = new androidx.compose.material.TabKt$Tab$3
            r7 = r2
            r8 = r20
            r9 = r22
            r19 = r1
            r20 = r4
            r7.<init>(r8, r9, r10, r11, r12, r13, r14, r15, r17, r19, r20)
            r0.OooOoO0(r2)
        L_0x0243:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material.TabKt$Tab$3.invoke(oOOO0O0O.o00oO0o.cWbN6pumKk, int):void");
    }
}
