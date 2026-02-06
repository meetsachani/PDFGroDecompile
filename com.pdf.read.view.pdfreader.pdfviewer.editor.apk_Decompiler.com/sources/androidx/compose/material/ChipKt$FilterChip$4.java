package androidx.compose.material;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.Ooooo0o.C0886BsUTWEAMAI;
import oOOO0O0O.OooooOO.C0933OooO0OO;
import oOOO0O0O.OooooOo.C0974OooOoo;
import oOOO0O0O.o000000o.OooO0O0;
import oOOO0O0O.o00000Oo.C1113Oooo0o;
import oOOO0O0O.o00Ooo.C2591OoooOo0;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;

final class ChipKt$FilterChip$4 extends Lambda implements Function2<C3061cWbN6pumKk, Integer, Unit> {
    final /* synthetic */ int $$changed;
    final /* synthetic */ int $$changed1;
    final /* synthetic */ int $$default;
    final /* synthetic */ C0886BsUTWEAMAI $border;
    final /* synthetic */ C2591OoooOo0 $colors;
    final /* synthetic */ Function3<C0974OooOoo, C3061cWbN6pumKk, Integer, Unit> $content;
    final /* synthetic */ boolean $enabled;
    final /* synthetic */ C0933OooO0OO $interactionSource;
    final /* synthetic */ Function2<C3061cWbN6pumKk, Integer, Unit> $leadingIcon;
    final /* synthetic */ OooO0O0 $modifier;
    final /* synthetic */ Function0<Unit> $onClick;
    final /* synthetic */ boolean $selected;
    final /* synthetic */ Function2<C3061cWbN6pumKk, Integer, Unit> $selectedIcon;
    final /* synthetic */ C1113Oooo0o $shape;
    final /* synthetic */ Function2<C3061cWbN6pumKk, Integer, Unit> $trailingIcon;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ChipKt$FilterChip$4(boolean z, Function0<Unit> function0, OooO0O0 oooO0O0, boolean z2, C0933OooO0OO oooO0OO, C1113Oooo0o oooo0o, C0886BsUTWEAMAI bsUTWEAMAI, C2591OoooOo0 ooooOo0, Function2<? super C3061cWbN6pumKk, ? super Integer, Unit> function2, Function2<? super C3061cWbN6pumKk, ? super Integer, Unit> function22, Function2<? super C3061cWbN6pumKk, ? super Integer, Unit> function23, Function3<? super C0974OooOoo, ? super C3061cWbN6pumKk, ? super Integer, Unit> function3, int i, int i2, int i3) {
        super(2);
        this.$selected = z;
        this.$onClick = function0;
        this.$modifier = oooO0O0;
        this.$enabled = z2;
        this.$interactionSource = oooO0OO;
        this.$shape = oooo0o;
        this.$border = bsUTWEAMAI;
        this.$colors = ooooOo0;
        this.$leadingIcon = function2;
        this.$selectedIcon = function22;
        this.$trailingIcon = function23;
        this.$content = function3;
        this.$$changed = i;
        this.$$changed1 = i2;
        this.$$default = i3;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((C3061cWbN6pumKk) obj, ((Number) obj2).intValue());
        return Unit.INSTANCE;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r17v10, resolved type: oOOO0O0O.o00Ooo.OooOOoo} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r17v13, resolved type: oOOO0O0O.o00Ooo.OooOOoo} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v13, resolved type: oOOO0O0O.OooooOO.OooO0OO} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:105:0x014c  */
    /* JADX WARNING: Removed duplicated region for block: B:107:0x0155  */
    /* JADX WARNING: Removed duplicated region for block: B:116:0x0173  */
    /* JADX WARNING: Removed duplicated region for block: B:118:0x017a  */
    /* JADX WARNING: Removed duplicated region for block: B:131:0x01a8  */
    /* JADX WARNING: Removed duplicated region for block: B:132:0x01c5  */
    /* JADX WARNING: Removed duplicated region for block: B:177:0x0425  */
    /* JADX WARNING: Removed duplicated region for block: B:179:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:75:0x00fe  */
    /* JADX WARNING: Removed duplicated region for block: B:84:0x0115  */
    /* JADX WARNING: Removed duplicated region for block: B:86:0x0119  */
    /* JADX WARNING: Removed duplicated region for block: B:94:0x0130  */
    /* JADX WARNING: Removed duplicated region for block: B:97:0x0139  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void invoke(oOOO0O0O.o00oO0o.C3061cWbN6pumKk r58, int r59) {
        /*
            r57 = this;
            r0 = r57
            boolean r15 = r0.$selected
            kotlin.jvm.functions.Function0<kotlin.Unit> r14 = r0.$onClick
            oOOO0O0O.o000000o.OooO0O0 r9 = r0.$modifier
            boolean r10 = r0.$enabled
            oOOO0O0O.OooooOO.OooO0OO r11 = r0.$interactionSource
            oOOO0O0O.o00000Oo.Oooo0o r12 = r0.$shape
            oOOO0O0O.Ooooo0o.BsUTWEAMAI r13 = r0.$border
            oOOO0O0O.o00Ooo.OoooOo0 r2 = r0.$colors
            kotlin.jvm.functions.Function2<oOOO0O0O.o00oO0o.cWbN6pumKk, java.lang.Integer, kotlin.Unit> r1 = r0.$leadingIcon
            kotlin.jvm.functions.Function2<oOOO0O0O.o00oO0o.cWbN6pumKk, java.lang.Integer, kotlin.Unit> r3 = r0.$selectedIcon
            kotlin.jvm.functions.Function2<oOOO0O0O.o00oO0o.cWbN6pumKk, java.lang.Integer, kotlin.Unit> r7 = r0.$trailingIcon
            kotlin.jvm.functions.Function3<oOOO0O0O.OooooOo.OooOoo, oOOO0O0O.o00oO0o.cWbN6pumKk, java.lang.Integer, kotlin.Unit> r8 = r0.$content
            int r4 = r0.$$changed
            r21 = 1
            r5 = r4 | 1
            int r6 = r0.$$changed1
            r24 = r7
            int r7 = r0.$$default
            int r25 = oOOO0O0O.o00Ooo.C2551OooOO0.HISPj7KHQ7
            java.lang.String r0 = "onClick"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r14, r0)
            java.lang.String r0 = "content"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r8, r0)
            r0 = r58
            androidx.compose.runtime.DxDJysLV5r r0 = (androidx.compose.runtime.DxDJysLV5r) r0
            r37 = r8
            r8 = -1259208246(0xffffffffb4f201ca, float:-4.5077314E-7)
            r0.o0ooOOo(r8)
            r8 = r7 & 1
            if (r8 == 0) goto L_0x0046
            r4 = r4 | 7
        L_0x0044:
            r8 = 2
            goto L_0x0057
        L_0x0046:
            r4 = r5 & 14
            if (r4 != 0) goto L_0x0055
            boolean r4 = r0.OooO0oo(r15)
            if (r4 == 0) goto L_0x0052
            r4 = 4
            goto L_0x0053
        L_0x0052:
            r4 = 2
        L_0x0053:
            r4 = r4 | r5
            goto L_0x0044
        L_0x0055:
            r4 = r5
            goto L_0x0044
        L_0x0057:
            r23 = r7 & 2
            if (r23 == 0) goto L_0x0060
            r4 = r4 | 48
        L_0x005d:
            r22 = 4
            goto L_0x0072
        L_0x0060:
            r23 = r5 & 112(0x70, float:1.57E-43)
            if (r23 != 0) goto L_0x005d
            boolean r23 = r0.OooO0oO(r14)
            if (r23 == 0) goto L_0x006d
            r23 = 32
            goto L_0x006f
        L_0x006d:
            r23 = 16
        L_0x006f:
            r4 = r4 | r23
            goto L_0x005d
        L_0x0072:
            r23 = r7 & 4
            if (r23 == 0) goto L_0x0079
            r4 = r4 | 384(0x180, float:5.38E-43)
            goto L_0x0089
        L_0x0079:
            r8 = r5 & 896(0x380, float:1.256E-42)
            if (r8 != 0) goto L_0x0089
            boolean r8 = r0.OooO0oO(r9)
            if (r8 == 0) goto L_0x0086
            r8 = 256(0x100, float:3.59E-43)
            goto L_0x0088
        L_0x0086:
            r8 = 128(0x80, float:1.794E-43)
        L_0x0088:
            r4 = r4 | r8
        L_0x0089:
            r8 = r7 & 8
            if (r8 == 0) goto L_0x0094
            r4 = r4 | 3072(0xc00, float:4.305E-42)
            r25 = r9
        L_0x0091:
            r9 = 16
            goto L_0x00a7
        L_0x0094:
            r25 = r9
            r9 = r5 & 7168(0x1c00, float:1.0045E-41)
            if (r9 != 0) goto L_0x0091
            boolean r9 = r0.OooO0oo(r10)
            if (r9 == 0) goto L_0x00a3
            r9 = 2048(0x800, float:2.87E-42)
            goto L_0x00a5
        L_0x00a3:
            r9 = 1024(0x400, float:1.435E-42)
        L_0x00a5:
            r4 = r4 | r9
            goto L_0x0091
        L_0x00a7:
            r20 = r7 & 16
            r29 = 57344(0xe000, float:8.0356E-41)
            if (r20 == 0) goto L_0x00b1
            r4 = r4 | 24576(0x6000, float:3.4438E-41)
            goto L_0x00c2
        L_0x00b1:
            r26 = r5 & r29
            if (r26 != 0) goto L_0x00c2
            boolean r26 = r0.OooO0oO(r11)
            if (r26 == 0) goto L_0x00be
            r26 = 16384(0x4000, float:2.2959E-41)
            goto L_0x00c0
        L_0x00be:
            r26 = 8192(0x2000, float:1.14794E-41)
        L_0x00c0:
            r4 = r4 | r26
        L_0x00c2:
            r26 = 458752(0x70000, float:6.42848E-40)
            r26 = r5 & r26
            if (r26 != 0) goto L_0x00db
            r19 = 32
            r26 = r7 & 32
            if (r26 != 0) goto L_0x00d7
            boolean r26 = r0.OooO0oO(r12)
            if (r26 == 0) goto L_0x00d7
            r26 = 131072(0x20000, float:1.83671E-40)
            goto L_0x00d9
        L_0x00d7:
            r26 = 65536(0x10000, float:9.18355E-41)
        L_0x00d9:
            r4 = r4 | r26
        L_0x00db:
            r26 = r7 & 64
            if (r26 == 0) goto L_0x00e4
            r27 = 1572864(0x180000, float:2.204052E-39)
        L_0x00e1:
            r4 = r4 | r27
            goto L_0x00f6
        L_0x00e4:
            r27 = 3670016(0x380000, float:5.142788E-39)
            r27 = r5 & r27
            if (r27 != 0) goto L_0x00f6
            boolean r27 = r0.OooO0oO(r13)
            if (r27 == 0) goto L_0x00f3
            r27 = 1048576(0x100000, float:1.469368E-39)
            goto L_0x00e1
        L_0x00f3:
            r27 = 524288(0x80000, float:7.34684E-40)
            goto L_0x00e1
        L_0x00f6:
            r30 = 29360128(0x1c00000, float:7.052966E-38)
            r27 = r5 & r30
            r28 = r10
            if (r27 != 0) goto L_0x0110
            r9 = 128(0x80, float:1.794E-43)
            r10 = r7 & 128(0x80, float:1.794E-43)
            if (r10 != 0) goto L_0x010d
            boolean r9 = r0.OooO0oO(r2)
            if (r9 == 0) goto L_0x010d
            r9 = 8388608(0x800000, float:1.17549435E-38)
            goto L_0x010f
        L_0x010d:
            r9 = 4194304(0x400000, float:5.877472E-39)
        L_0x010f:
            r4 = r4 | r9
        L_0x0110:
            r9 = 256(0x100, float:3.59E-43)
            r9 = r9 & r7
            if (r9 == 0) goto L_0x0119
            r10 = 100663296(0x6000000, float:2.4074124E-35)
        L_0x0117:
            r4 = r4 | r10
            goto L_0x012a
        L_0x0119:
            r10 = 234881024(0xe000000, float:1.5777218E-30)
            r10 = r10 & r5
            if (r10 != 0) goto L_0x012a
            boolean r10 = r0.OooO0oO(r1)
            if (r10 == 0) goto L_0x0127
            r10 = 67108864(0x4000000, float:1.5046328E-36)
            goto L_0x0117
        L_0x0127:
            r10 = 33554432(0x2000000, float:9.403955E-38)
            goto L_0x0117
        L_0x012a:
            r10 = r7 & 512(0x200, float:7.175E-43)
            r31 = 1879048192(0x70000000, float:1.58456325E29)
            if (r10 == 0) goto L_0x0139
            r17 = 805306368(0x30000000, float:4.656613E-10)
        L_0x0132:
            r4 = r4 | r17
        L_0x0134:
            r16 = r1
            r1 = 1024(0x400, float:1.435E-42)
            goto L_0x0149
        L_0x0139:
            r17 = r5 & r31
            if (r17 != 0) goto L_0x0134
            boolean r17 = r0.OooO0oO(r3)
            if (r17 == 0) goto L_0x0146
            r17 = 536870912(0x20000000, float:1.0842022E-19)
            goto L_0x0132
        L_0x0146:
            r17 = 268435456(0x10000000, float:2.5243549E-29)
            goto L_0x0132
        L_0x0149:
            r1 = r1 & r7
            if (r1 == 0) goto L_0x0155
            r17 = r6 | 6
            r22 = r17
            r17 = r2
        L_0x0152:
            r2 = 2048(0x800, float:2.87E-42)
            goto L_0x0170
        L_0x0155:
            r17 = r6 & 14
            if (r17 != 0) goto L_0x016b
            r17 = r2
            r2 = r24
            boolean r24 = r0.OooO0oO(r2)
            if (r24 == 0) goto L_0x0164
            goto L_0x0166
        L_0x0164:
            r22 = 2
        L_0x0166:
            r22 = r6 | r22
            r24 = r2
            goto L_0x0152
        L_0x016b:
            r17 = r2
            r22 = r6
            goto L_0x0152
        L_0x0170:
            r2 = r2 & r7
            if (r2 == 0) goto L_0x017a
            r2 = r22 | 48
            r22 = r2
        L_0x0177:
            r2 = r37
            goto L_0x018d
        L_0x017a:
            r2 = r6 & 112(0x70, float:1.57E-43)
            if (r2 != 0) goto L_0x0177
            r2 = r37
            boolean r32 = r0.OooO0oO(r2)
            if (r32 == 0) goto L_0x0189
            r27 = 32
            goto L_0x018b
        L_0x0189:
            r27 = 16
        L_0x018b:
            r22 = r22 | r27
        L_0x018d:
            r27 = 1533916891(0x5b6db6db, float:6.6910621E16)
            r32 = r3
            r3 = r4 & r27
            r27 = r11
            r11 = 306783378(0x12492492, float:6.3469493E-28)
            if (r3 != r11) goto L_0x01c5
            r3 = r22 & 91
            r11 = 18
            if (r3 != r11) goto L_0x01c5
            boolean r3 = r0.OoooO0()
            if (r3 != 0) goto L_0x01a8
            goto L_0x01c5
        L_0x01a8:
            r0.o0OoOo0()
            r54 = r5
            r55 = r6
            r1 = r7
            r40 = r14
            r42 = r15
            r18 = r16
            r20 = r24
            r14 = r27
            r19 = r32
            r15 = r12
            r16 = r13
            r12 = r25
            r13 = r28
            goto L_0x041e
        L_0x01c5:
            r0.o00O0O()
            boolean r3 = r0.Oooo0oO()
            r33 = -29360129(0xfffffffffe3fffff, float:-6.380294E37)
            r34 = -458753(0xfffffffffff8ffff, float:NaN)
            if (r3 == 0) goto L_0x0365
            if (r23 == 0) goto L_0x01d9
            oOOO0O0O.o000000o.OyIbF7L6XB r3 = oOOO0O0O.o000000o.OyIbF7L6XB.o0000OO0
            goto L_0x01db
        L_0x01d9:
            r3 = r25
        L_0x01db:
            if (r8 == 0) goto L_0x01de
            goto L_0x01e0
        L_0x01de:
            r21 = r28
        L_0x01e0:
            if (r20 == 0) goto L_0x0200
            r8 = -492369756(0xffffffffe2a708a4, float:-1.5406144E21)
            r0.o0ooOO0(r8)
            java.lang.Object r8 = r0.OooooOo()
            java.lang.Object r11 = oOOO0O0O.o00oO0o.C3058R7N8DF4OVS.HISPj7KHQ7()
            if (r8 != r11) goto L_0x01f6
            oOOO0O0O.OooooOO.OooO0Oo r8 = oOOO0O0O.OoooOoo.C0810OooO0o.OooOOOo(r0)
        L_0x01f6:
            r11 = 0
            r0.OooOo(r11)
            r11 = r8
            oOOO0O0O.OooooOO.OooO0OO r11 = (oOOO0O0O.OooooOO.C0933OooO0OO) r11
        L_0x01fd:
            r8 = 32
            goto L_0x0203
        L_0x0200:
            r11 = r27
            goto L_0x01fd
        L_0x0203:
            r8 = r8 & r7
            if (r8 == 0) goto L_0x0228
            oOOO0O0O.o00oO0o.OoooOo0 r8 = androidx.compose.material.C0324Oooo00o.HISPj7KHQ7()
            java.lang.Object r8 = r0.OooOOOO(r8)
            oOOO0O0O.o00Ooo.OoooOoO r8 = (oOOO0O0O.o00Ooo.C2592OoooOoO) r8
            oOOO0O0O.ooOO.HISPj7KHQ7 r8 = r8.eyd3OXAZgV()
            oOOO0O0O.ooOO.BsUTWEAMAI r12 = new oOOO0O0O.ooOO.BsUTWEAMAI
            r59 = r3
            r3 = 50
            float r3 = (float) r3
            r12.<init>(r3)
            r8.getClass()
            oOOO0O0O.ooOO.R7N8DF4OVS r12 = r8.Wja3o2vx62(r12, r12, r12, r12)
            r4 = r4 & r34
            goto L_0x022a
        L_0x0228:
            r59 = r3
        L_0x022a:
            r8 = 128(0x80, float:1.794E-43)
            if (r26 == 0) goto L_0x022f
            r13 = 0
        L_0x022f:
            r8 = r8 & r7
            if (r8 == 0) goto L_0x0330
            int r8 = oOOO0O0O.o00Ooo.C2542OooO.HISPj7KHQ7
            r8 = 830140629(0x317af0d5, float:3.6516685E-9)
            r0.o0ooOO0(r8)
            oOOO0O0O.o00oO0o.OoooOo0 r8 = androidx.compose.material.OooO0OO.eyd3OXAZgV()
            java.lang.Object r8 = r0.OooOOOO(r8)
            oOOO0O0O.o00Ooo.OooOO0O r8 = (oOOO0O0O.o00Ooo.C2552OooOO0O) r8
            r18 = r4
            long r3 = r8.cWbN6pumKk()
            r8 = 1039516303(0x3df5c28f, float:0.12)
            long r3 = oOOO0O0O.o00000Oo.OooOO0O.OyIbF7L6XB(r3, r8)
            oOOO0O0O.o00oO0o.OoooOo0 r8 = androidx.compose.material.OooO0OO.eyd3OXAZgV()
            java.lang.Object r8 = r0.OooOOOO(r8)
            oOOO0O0O.o00Ooo.OooOO0O r8 = (oOOO0O0O.o00Ooo.C2552OooOO0O) r8
            r20 = r11
            r23 = r12
            long r11 = r8.OooO0OO()
            long r3 = oOOO0O0O.o0ooO00o.C6676OooO0o.OoooOO0(r3, r11)
            oOOO0O0O.o00oO0o.OoooOo0 r8 = androidx.compose.material.OooO0OO.eyd3OXAZgV()
            java.lang.Object r8 = r0.OooOOOO(r8)
            oOOO0O0O.o00Ooo.OooOO0O r8 = (oOOO0O0O.o00Ooo.C2552OooOO0O) r8
            long r11 = r8.cWbN6pumKk()
            r8 = 1063172178(0x3f5eb852, float:0.87)
            long r11 = oOOO0O0O.o00000Oo.OooOO0O.OyIbF7L6XB(r11, r8)
            r8 = 1057635697(0x3f0a3d71, float:0.54)
            r26 = r13
            r53 = r14
            long r13 = oOOO0O0O.o00000Oo.OooOO0O.OyIbF7L6XB(r11, r8)
            oOOO0O0O.o00oO0o.OoooOo0 r8 = androidx.compose.material.OooO0OO.eyd3OXAZgV()
            java.lang.Object r8 = r0.OooOOOO(r8)
            oOOO0O0O.o00Ooo.OooOO0O r8 = (oOOO0O0O.o00Ooo.C2552OooOO0O) r8
            r54 = r5
            r55 = r6
            long r5 = r8.cWbN6pumKk()
            float r8 = oOOO0O0O.oO0oOO0O.C8259OooOO0O.OooOoo0(r0)
            r17 = 1039516303(0x3df5c28f, float:0.12)
            float r8 = r8 * r17
            long r5 = oOOO0O0O.o00000Oo.OooOO0O.OyIbF7L6XB(r5, r8)
            oOOO0O0O.o00oO0o.OoooOo0 r8 = androidx.compose.material.OooO0OO.eyd3OXAZgV()
            java.lang.Object r8 = r0.OooOOOO(r8)
            oOOO0O0O.o00Ooo.OooOO0O r8 = (oOOO0O0O.o00Ooo.C2552OooOO0O) r8
            r56 = r7
            long r7 = r8.OooO0OO()
            long r41 = oOOO0O0O.o0ooO00o.C6676OooO0o.OoooOO0(r5, r7)
            float r5 = oOOO0O0O.oO0oOO0O.C8259OooOO0O.OooOoo0(r0)
            r6 = 1063172178(0x3f5eb852, float:0.87)
            float r5 = r5 * r6
            long r43 = oOOO0O0O.o00000Oo.OooOO0O.OyIbF7L6XB(r11, r5)
            float r5 = oOOO0O0O.oO0oOO0O.C8259OooOO0O.OooOoo0(r0)
            r6 = 1057635697(0x3f0a3d71, float:0.54)
            float r5 = r5 * r6
            long r45 = oOOO0O0O.o00000Oo.OooOO0O.OyIbF7L6XB(r13, r5)
            oOOO0O0O.o00oO0o.OoooOo0 r5 = androidx.compose.material.OooO0OO.eyd3OXAZgV()
            java.lang.Object r5 = r0.OooOOOO(r5)
            oOOO0O0O.o00Ooo.OooOO0O r5 = (oOOO0O0O.o00Ooo.C2552OooOO0O) r5
            long r5 = r5.cWbN6pumKk()
            r7 = 1039516303(0x3df5c28f, float:0.12)
            long r5 = oOOO0O0O.o00000Oo.OooOO0O.OyIbF7L6XB(r5, r7)
            long r47 = oOOO0O0O.o0ooO00o.C6676OooO0o.OoooOO0(r5, r3)
            oOOO0O0O.o00oO0o.OoooOo0 r5 = androidx.compose.material.OooO0OO.eyd3OXAZgV()
            java.lang.Object r5 = r0.OooOOOO(r5)
            oOOO0O0O.o00Ooo.OooOO0O r5 = (oOOO0O0O.o00Ooo.C2552OooOO0O) r5
            long r5 = r5.cWbN6pumKk()
            r7 = 1042536202(0x3e23d70a, float:0.16)
            long r5 = oOOO0O0O.o00000Oo.OooOO0O.OyIbF7L6XB(r5, r7)
            long r49 = oOOO0O0O.o0ooO00o.C6676OooO0o.OoooOO0(r5, r11)
            oOOO0O0O.o00oO0o.OoooOo0 r5 = androidx.compose.material.OooO0OO.eyd3OXAZgV()
            java.lang.Object r5 = r0.OooOOOO(r5)
            oOOO0O0O.o00Ooo.OooOO0O r5 = (oOOO0O0O.o00Ooo.C2552OooOO0O) r5
            long r5 = r5.cWbN6pumKk()
            long r5 = oOOO0O0O.o00000Oo.OooOO0O.OyIbF7L6XB(r5, r7)
            long r51 = oOOO0O0O.o0ooO00o.C6676OooO0o.OoooOO0(r5, r13)
            oOOO0O0O.o00Ooo.OooOOoo r5 = new oOOO0O0O.o00Ooo.OooOOoo
            r34 = r5
            r35 = r3
            r37 = r11
            r39 = r13
            r34.<init>(r35, r37, r39, r41, r43, r45, r47, r49, r51)
            r3 = 0
            r0.OooOo(r3)
            r4 = r18 & r33
            r17 = r5
            goto L_0x0340
        L_0x0330:
            r18 = r4
            r54 = r5
            r55 = r6
            r56 = r7
            r20 = r11
            r23 = r12
            r26 = r13
            r53 = r14
        L_0x0340:
            if (r9 == 0) goto L_0x0344
            r16 = 0
        L_0x0344:
            if (r10 == 0) goto L_0x0348
            r3 = 0
            goto L_0x034a
        L_0x0348:
            r3 = r32
        L_0x034a:
            r6 = r59
            r5 = r4
            r37 = r20
            r8 = r21
            r38 = r23
            if (r1 == 0) goto L_0x035e
            r39 = r26
            r1 = r56
            r7 = 0
        L_0x035a:
            r4 = r3
            r3 = r16
            goto L_0x0392
        L_0x035e:
            r7 = r24
            r39 = r26
            r1 = r56
            goto L_0x035a
        L_0x0365:
            r54 = r5
            r55 = r6
            r56 = r7
            r53 = r14
            r0.o0OoOo0()
            r1 = 32
            r1 = r56 & 32
            if (r1 == 0) goto L_0x0378
            r4 = r4 & r34
        L_0x0378:
            r1 = r56
            r3 = 128(0x80, float:1.794E-43)
            r3 = r3 & r1
            if (r3 == 0) goto L_0x0381
            r4 = r4 & r33
        L_0x0381:
            r5 = r4
            r38 = r12
            r39 = r13
            r3 = r16
            r7 = r24
            r6 = r25
            r37 = r27
            r8 = r28
            r4 = r32
        L_0x0392:
            r0.OooOoO0()
            int r20 = r5 << 3
            r14 = r17
            oOOO0O0O.o00Ooo.OooOOoo r14 = (oOOO0O0O.o00Ooo.C2560OooOOoo) r14
            oOOO0O0O.o00oO0o.Oooo0oO r10 = r14.Wja3o2vx62(r8, r15, r0)
            androidx.compose.material.ChipKt$FilterChip$2 r9 = androidx.compose.material.ChipKt$FilterChip$2.INSTANCE
            r11 = 0
            oOOO0O0O.o000000o.OooO0O0 r24 = androidx.compose.ui.semantics.eyd3OXAZgV.Wja3o2vx62(r6, r11, r9)
            oOOO0O0O.o00oO0o.Oooo0oO r9 = r14.HISPj7KHQ7(r8, r15, r0)
            java.lang.Object r9 = r9.getValue()
            oOOO0O0O.o00000Oo.OooOO0O r9 = (oOOO0O0O.o00000Oo.OooOO0O) r9
            long r25 = r9.OooO0oo()
            java.lang.Object r9 = r10.getValue()
            oOOO0O0O.o00000Oo.OooOO0O r9 = (oOOO0O0O.o00000Oo.OooOO0O) r9
            long r11 = r9.OooO0oo()
            r9 = 1065353216(0x3f800000, float:1.0)
            long r27 = oOOO0O0O.o00000Oo.OooOO0O.OyIbF7L6XB(r11, r9)
            androidx.compose.material.ChipKt$FilterChip$3 r13 = new androidx.compose.material.ChipKt$FilterChip$3
            r9 = r13
            r11 = r3
            r12 = r15
            r58 = r3
            r3 = r13
            r13 = r4
            r41 = r14
            r40 = r53
            r14 = r7
            r42 = r15
            r15 = r2
            r16 = r22
            r17 = r41
            r18 = r8
            r19 = r5
            r9.<init>(r10, r11, r12, r13, r14, r15, r16, r17, r18, r19)
            r9 = 722126431(0x2b0ac65f, float:4.9302744E-13)
            androidx.compose.runtime.internal.HISPj7KHQ7 r32 = oOOO0O0O.o0O0O00.HISPj7KHQ7.Wja3o2vx62(r0, r9, r3)
            r3 = r5 & 126(0x7e, float:1.77E-43)
            int r9 = r5 >> 3
            r9 = r9 & r29
            r3 = r3 | r9
            r9 = r20 & r30
            r3 = r3 | r9
            int r5 = r5 << 15
            r5 = r5 & r31
            r34 = r3 | r5
            r35 = 6
            r36 = 264(0x108, float:3.7E-43)
            r23 = 0
            r30 = 0
            r20 = r42
            r21 = r40
            r22 = r24
            r24 = r38
            r29 = r39
            r31 = r37
            r33 = r0
            androidx.compose.material.DxDJysLV5r.cWbN6pumKk(r20, r21, r22, r23, r24, r25, r27, r29, r30, r31, r32, r33, r34, r35, r36)
            r18 = r58
            r19 = r4
            r12 = r6
            r20 = r7
            r13 = r8
            r14 = r37
            r15 = r38
            r16 = r39
        L_0x041e:
            androidx.compose.runtime.OooO0Oo r0 = r0.OooOoo0()
            if (r0 != 0) goto L_0x0425
            goto L_0x043a
        L_0x0425:
            androidx.compose.material.ChipKt$FilterChip$4 r3 = new androidx.compose.material.ChipKt$FilterChip$4
            r9 = r3
            r10 = r42
            r11 = r40
            r21 = r2
            r22 = r54
            r23 = r55
            r24 = r1
            r9.<init>(r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24)
            r0.OooOoO0(r3)
        L_0x043a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material.ChipKt$FilterChip$4.invoke(oOOO0O0O.o00oO0o.cWbN6pumKk, int):void");
    }
}
