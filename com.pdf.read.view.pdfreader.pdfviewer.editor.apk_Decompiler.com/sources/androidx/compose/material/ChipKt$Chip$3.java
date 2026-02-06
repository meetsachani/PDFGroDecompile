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
import oOOO0O0O.o00Ooo.C2550OooO0oo;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;

final class ChipKt$Chip$3 extends Lambda implements Function2<C3061cWbN6pumKk, Integer, Unit> {
    final /* synthetic */ int $$changed;
    final /* synthetic */ int $$default;
    final /* synthetic */ C0886BsUTWEAMAI $border;
    final /* synthetic */ C2550OooO0oo $colors;
    final /* synthetic */ Function3<C0974OooOoo, C3061cWbN6pumKk, Integer, Unit> $content;
    final /* synthetic */ boolean $enabled;
    final /* synthetic */ C0933OooO0OO $interactionSource;
    final /* synthetic */ Function2<C3061cWbN6pumKk, Integer, Unit> $leadingIcon;
    final /* synthetic */ OooO0O0 $modifier;
    final /* synthetic */ Function0<Unit> $onClick;
    final /* synthetic */ C1113Oooo0o $shape;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ChipKt$Chip$3(Function0<Unit> function0, OooO0O0 oooO0O0, boolean z, C0933OooO0OO oooO0OO, C1113Oooo0o oooo0o, C0886BsUTWEAMAI bsUTWEAMAI, C2550OooO0oo oooO0oo, Function2<? super C3061cWbN6pumKk, ? super Integer, Unit> function2, Function3<? super C0974OooOoo, ? super C3061cWbN6pumKk, ? super Integer, Unit> function3, int i, int i2) {
        super(2);
        this.$onClick = function0;
        this.$modifier = oooO0O0;
        this.$enabled = z;
        this.$interactionSource = oooO0OO;
        this.$shape = oooo0o;
        this.$border = bsUTWEAMAI;
        this.$colors = oooO0oo;
        this.$leadingIcon = function2;
        this.$content = function3;
        this.$$changed = i;
        this.$$default = i2;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((C3061cWbN6pumKk) obj, ((Number) obj2).intValue());
        return Unit.INSTANCE;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v0, resolved type: oOOO0O0O.o00Ooo.OooO0oo} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v2, resolved type: oOOO0O0O.o00Ooo.OooOOOo} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v15, resolved type: oOOO0O0O.OooooOO.OooO0OO} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v20, resolved type: oOOO0O0O.o00Ooo.OooOOOo} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r26v6, resolved type: oOOO0O0O.o00Ooo.OooOOOo} */
    /* JADX WARNING: type inference failed for: r12v5 */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:136:0x0318  */
    /* JADX WARNING: Removed duplicated region for block: B:138:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:63:0x00cd  */
    /* JADX WARNING: Removed duplicated region for block: B:72:0x00e5  */
    /* JADX WARNING: Removed duplicated region for block: B:75:0x00ee  */
    /* JADX WARNING: Removed duplicated region for block: B:83:0x0105  */
    /* JADX WARNING: Removed duplicated region for block: B:85:0x0109  */
    /* JADX WARNING: Removed duplicated region for block: B:95:0x012b  */
    /* JADX WARNING: Removed duplicated region for block: B:96:0x0141  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void invoke(oOOO0O0O.o00oO0o.C3061cWbN6pumKk r42, int r43) {
        /*
            r41 = this;
            r0 = r41
            r4 = 2
            kotlin.jvm.functions.Function0<kotlin.Unit> r15 = r0.$onClick
            oOOO0O0O.o000000o.OooO0O0 r7 = r0.$modifier
            boolean r8 = r0.$enabled
            oOOO0O0O.OooooOO.OooO0OO r9 = r0.$interactionSource
            oOOO0O0O.o00000Oo.Oooo0o r10 = r0.$shape
            oOOO0O0O.Ooooo0o.BsUTWEAMAI r11 = r0.$border
            oOOO0O0O.o00Ooo.OooO0oo r12 = r0.$colors
            kotlin.jvm.functions.Function2<oOOO0O0O.o00oO0o.cWbN6pumKk, java.lang.Integer, kotlin.Unit> r13 = r0.$leadingIcon
            kotlin.jvm.functions.Function3<oOOO0O0O.OooooOo.OooOoo, oOOO0O0O.o00oO0o.cWbN6pumKk, java.lang.Integer, kotlin.Unit> r14 = r0.$content
            int r2 = r0.$$changed
            r16 = 1
            r1 = r2 | 1
            int r3 = r0.$$default
            int r19 = oOOO0O0O.o00Ooo.C2551OooOO0.HISPj7KHQ7
            java.lang.String r6 = "onClick"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r15, r6)
            java.lang.String r6 = "content"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r14, r6)
            r6 = r42
            androidx.compose.runtime.DxDJysLV5r r6 = (androidx.compose.runtime.DxDJysLV5r) r6
            r5 = -368396408(0xffffffffea0ab788, float:-4.1924616E25)
            r6.o0ooOOo(r5)
            r5 = r3 & 1
            if (r5 == 0) goto L_0x003a
            r2 = r2 | 7
            goto L_0x004a
        L_0x003a:
            r2 = r1 & 14
            if (r2 != 0) goto L_0x0049
            boolean r2 = r6.OooO0oO(r15)
            if (r2 == 0) goto L_0x0046
            r2 = 4
            goto L_0x0047
        L_0x0046:
            r2 = r4
        L_0x0047:
            r2 = r2 | r1
            goto L_0x004a
        L_0x0049:
            r2 = r1
        L_0x004a:
            r4 = r4 & r3
            if (r4 == 0) goto L_0x0051
            r2 = r2 | 48
        L_0x004f:
            r5 = 4
            goto L_0x0062
        L_0x0051:
            r5 = r1 & 112(0x70, float:1.57E-43)
            if (r5 != 0) goto L_0x004f
            boolean r5 = r6.OooO0oO(r7)
            if (r5 == 0) goto L_0x005e
            r5 = 32
            goto L_0x0060
        L_0x005e:
            r5 = 16
        L_0x0060:
            r2 = r2 | r5
            goto L_0x004f
        L_0x0062:
            r5 = r5 & r3
            if (r5 == 0) goto L_0x0068
            r2 = r2 | 384(0x180, float:5.38E-43)
            goto L_0x0078
        L_0x0068:
            r0 = r1 & 896(0x380, float:1.256E-42)
            if (r0 != 0) goto L_0x0078
            boolean r0 = r6.OooO0oo(r8)
            if (r0 == 0) goto L_0x0075
            r0 = 256(0x100, float:3.59E-43)
            goto L_0x0077
        L_0x0075:
            r0 = 128(0x80, float:1.794E-43)
        L_0x0077:
            r2 = r2 | r0
        L_0x0078:
            r0 = r3 & 8
            if (r0 == 0) goto L_0x0081
            r2 = r2 | 3072(0xc00, float:4.305E-42)
            r20 = r7
            goto L_0x0093
        L_0x0081:
            r20 = r7
            r7 = r1 & 7168(0x1c00, float:1.0045E-41)
            if (r7 != 0) goto L_0x0093
            boolean r7 = r6.OooO0oO(r9)
            if (r7 == 0) goto L_0x0090
            r7 = 2048(0x800, float:2.87E-42)
            goto L_0x0092
        L_0x0090:
            r7 = 1024(0x400, float:1.435E-42)
        L_0x0092:
            r2 = r2 | r7
        L_0x0093:
            r7 = 57344(0xe000, float:8.0356E-41)
            r7 = r7 & r1
            if (r7 != 0) goto L_0x00ab
            r7 = 16
            r21 = r3 & 16
            if (r21 != 0) goto L_0x00a8
            boolean r7 = r6.OooO0oO(r10)
            if (r7 == 0) goto L_0x00a8
            r7 = 16384(0x4000, float:2.2959E-41)
            goto L_0x00aa
        L_0x00a8:
            r7 = 8192(0x2000, float:1.14794E-41)
        L_0x00aa:
            r2 = r2 | r7
        L_0x00ab:
            r7 = 32
            r7 = r7 & r3
            if (r7 == 0) goto L_0x00b5
            r18 = 196608(0x30000, float:2.75506E-40)
        L_0x00b2:
            r2 = r2 | r18
            goto L_0x00c7
        L_0x00b5:
            r18 = 458752(0x70000, float:6.42848E-40)
            r18 = r1 & r18
            if (r18 != 0) goto L_0x00c7
            boolean r18 = r6.OooO0oO(r11)
            if (r18 == 0) goto L_0x00c4
            r18 = 131072(0x20000, float:1.83671E-40)
            goto L_0x00b2
        L_0x00c4:
            r18 = 65536(0x10000, float:9.18355E-41)
            goto L_0x00b2
        L_0x00c7:
            r23 = 3670016(0x380000, float:5.142788E-39)
            r18 = r1 & r23
            if (r18 != 0) goto L_0x00de
            r18 = r3 & 64
            if (r18 != 0) goto L_0x00da
            boolean r18 = r6.OooO0oO(r12)
            if (r18 == 0) goto L_0x00da
            r18 = 1048576(0x100000, float:1.469368E-39)
            goto L_0x00dc
        L_0x00da:
            r18 = 524288(0x80000, float:7.34684E-40)
        L_0x00dc:
            r2 = r2 | r18
        L_0x00de:
            r17 = r8
            r8 = 128(0x80, float:1.794E-43)
            r8 = r8 & r3
            if (r8 == 0) goto L_0x00ee
            r18 = 12582912(0xc00000, float:1.7632415E-38)
        L_0x00e7:
            r2 = r2 | r18
        L_0x00e9:
            r18 = r9
            r9 = 256(0x100, float:3.59E-43)
            goto L_0x0100
        L_0x00ee:
            r18 = 29360128(0x1c00000, float:7.052966E-38)
            r18 = r1 & r18
            if (r18 != 0) goto L_0x00e9
            boolean r18 = r6.OooO0oO(r13)
            if (r18 == 0) goto L_0x00fd
            r18 = 8388608(0x800000, float:1.17549435E-38)
            goto L_0x00e7
        L_0x00fd:
            r18 = 4194304(0x400000, float:5.877472E-39)
            goto L_0x00e7
        L_0x0100:
            r9 = r9 & r3
            r24 = 234881024(0xe000000, float:1.5777218E-30)
            if (r9 == 0) goto L_0x0109
            r9 = 100663296(0x6000000, float:2.4074124E-35)
        L_0x0107:
            r2 = r2 | r9
            goto L_0x0119
        L_0x0109:
            r9 = r1 & r24
            if (r9 != 0) goto L_0x0119
            boolean r9 = r6.OooO0oO(r14)
            if (r9 == 0) goto L_0x0116
            r9 = 67108864(0x4000000, float:1.5046328E-36)
            goto L_0x0107
        L_0x0116:
            r9 = 33554432(0x2000000, float:9.403955E-38)
            goto L_0x0107
        L_0x0119:
            r9 = 191739611(0xb6db6db, float:4.5782105E-32)
            r9 = r9 & r2
            r21 = r10
            r10 = 38347922(0x2492492, float:1.4777643E-37)
            if (r9 != r10) goto L_0x0141
            boolean r9 = r6.OoooO0()
            if (r9 != 0) goto L_0x012b
            goto L_0x0141
        L_0x012b:
            r6.o0OoOo0()
            r25 = r1
            r0 = r6
            r2 = r14
            r23 = r15
            r10 = r17
            r9 = r20
            r14 = r12
            r15 = r13
            r12 = r21
            r13 = r11
            r11 = r18
            goto L_0x0311
        L_0x0141:
            r6.o00O0O()
            boolean r9 = r6.Oooo0oO()
            r22 = -57345(0xffffffffffff1fff, float:NaN)
            if (r9 == 0) goto L_0x0276
            if (r4 == 0) goto L_0x0152
            oOOO0O0O.o000000o.OyIbF7L6XB r4 = oOOO0O0O.o000000o.OyIbF7L6XB.o0000OO0
            goto L_0x0154
        L_0x0152:
            r4 = r20
        L_0x0154:
            if (r5 == 0) goto L_0x0157
            goto L_0x0159
        L_0x0157:
            r16 = r17
        L_0x0159:
            r5 = 0
            if (r0 == 0) goto L_0x0179
            r0 = -492369756(0xffffffffe2a708a4, float:-1.5406144E21)
            r6.o0ooOO0(r0)
            java.lang.Object r0 = r6.OooooOo()
            java.lang.Object r9 = oOOO0O0O.o00oO0o.C3058R7N8DF4OVS.HISPj7KHQ7()
            if (r0 != r9) goto L_0x0170
            oOOO0O0O.OooooOO.OooO0Oo r0 = oOOO0O0O.OoooOoo.C0810OooO0o.OooOOOo(r6)
        L_0x0170:
            r6.OooOo(r5)
            r9 = r0
            oOOO0O0O.OooooOO.OooO0OO r9 = (oOOO0O0O.OooooOO.C0933OooO0OO) r9
        L_0x0176:
            r0 = 16
            goto L_0x017c
        L_0x0179:
            r9 = r18
            goto L_0x0176
        L_0x017c:
            r0 = r0 & r3
            if (r0 == 0) goto L_0x019f
            oOOO0O0O.o00oO0o.OoooOo0 r0 = androidx.compose.material.C0324Oooo00o.HISPj7KHQ7()
            java.lang.Object r0 = r6.OooOOOO(r0)
            oOOO0O0O.o00Ooo.OoooOoO r0 = (oOOO0O0O.o00Ooo.C2592OoooOoO) r0
            oOOO0O0O.ooOO.HISPj7KHQ7 r0 = r0.eyd3OXAZgV()
            oOOO0O0O.ooOO.BsUTWEAMAI r10 = new oOOO0O0O.ooOO.BsUTWEAMAI
            r5 = 50
            float r5 = (float) r5
            r10.<init>(r5)
            r0.getClass()
            oOOO0O0O.ooOO.R7N8DF4OVS r10 = r0.Wja3o2vx62(r10, r10, r10, r10)
            r2 = r2 & r22
            goto L_0x01a1
        L_0x019f:
            r10 = r21
        L_0x01a1:
            if (r7 == 0) goto L_0x01a4
            r11 = 0
        L_0x01a4:
            r5 = r3 & 64
            if (r5 == 0) goto L_0x025c
            int r5 = oOOO0O0O.o00Ooo.C2542OooO.HISPj7KHQ7
            r5 = 1838505436(0x6d955ddc, float:5.778342E27)
            r6.o0ooOO0(r5)
            oOOO0O0O.o00oO0o.OoooOo0 r5 = androidx.compose.material.OooO0OO.eyd3OXAZgV()
            java.lang.Object r5 = r6.OooOOOO(r5)
            oOOO0O0O.o00Ooo.OooOO0O r5 = (oOOO0O0O.o00Ooo.C2552OooOO0O) r5
            r25 = r1
            long r0 = r5.cWbN6pumKk()
            r5 = 1039516303(0x3df5c28f, float:0.12)
            long r0 = oOOO0O0O.o00000Oo.OooOO0O.OyIbF7L6XB(r0, r5)
            oOOO0O0O.o00oO0o.OoooOo0 r12 = androidx.compose.material.OooO0OO.eyd3OXAZgV()
            java.lang.Object r12 = r6.OooOOOO(r12)
            oOOO0O0O.o00Ooo.OooOO0O r12 = (oOOO0O0O.o00Ooo.C2552OooOO0O) r12
            r19 = r8
            long r7 = r12.OooO0OO()
            long r27 = oOOO0O0O.o0ooO00o.C6676OooO0o.OoooOO0(r0, r7)
            oOOO0O0O.o00oO0o.OoooOo0 r0 = androidx.compose.material.OooO0OO.eyd3OXAZgV()
            java.lang.Object r0 = r6.OooOOOO(r0)
            oOOO0O0O.o00Ooo.OooOO0O r0 = (oOOO0O0O.o00Ooo.C2552OooOO0O) r0
            long r0 = r0.cWbN6pumKk()
            r7 = 1063172178(0x3f5eb852, float:0.87)
            long r0 = oOOO0O0O.o00000Oo.OooOO0O.OyIbF7L6XB(r0, r7)
            r8 = 1057635697(0x3f0a3d71, float:0.54)
            r39 = r6
            long r5 = oOOO0O0O.o00000Oo.OooOO0O.OyIbF7L6XB(r0, r8)
            oOOO0O0O.o00oO0o.OoooOo0 r12 = androidx.compose.material.OooO0OO.eyd3OXAZgV()
            r8 = r39
            java.lang.Object r12 = r8.OooOOOO(r12)
            oOOO0O0O.o00Ooo.OooOO0O r12 = (oOOO0O0O.o00Ooo.C2552OooOO0O) r12
            r39 = r9
            r21 = r10
            long r9 = r12.cWbN6pumKk()
            float r12 = oOOO0O0O.oO0oOO0O.C8259OooOO0O.OooOoo0(r8)
            r18 = 1039516303(0x3df5c28f, float:0.12)
            float r12 = r12 * r18
            long r9 = oOOO0O0O.o00000Oo.OooOO0O.OyIbF7L6XB(r9, r12)
            oOOO0O0O.o00oO0o.OoooOo0 r12 = androidx.compose.material.OooO0OO.eyd3OXAZgV()
            java.lang.Object r12 = r8.OooOOOO(r12)
            oOOO0O0O.o00Ooo.OooOO0O r12 = (oOOO0O0O.o00Ooo.C2552OooOO0O) r12
            r40 = r8
            long r7 = r12.OooO0OO()
            long r33 = oOOO0O0O.o0ooO00o.C6676OooO0o.OoooOO0(r9, r7)
            float r7 = oOOO0O0O.oO0oOO0O.C8259OooOO0O.OooOoo0(r40)
            r8 = 1063172178(0x3f5eb852, float:0.87)
            float r7 = r7 * r8
            long r35 = oOOO0O0O.o00000Oo.OooOO0O.OyIbF7L6XB(r0, r7)
            float r7 = oOOO0O0O.oO0oOO0O.C8259OooOO0O.OooOoo0(r40)
            r8 = 1057635697(0x3f0a3d71, float:0.54)
            float r7 = r7 * r8
            long r37 = oOOO0O0O.o00000Oo.OooOO0O.OyIbF7L6XB(r5, r7)
            oOOO0O0O.o00Ooo.OooOOOo r12 = new oOOO0O0O.o00Ooo.OooOOOo
            r26 = r12
            r29 = r0
            r31 = r5
            r26.<init>(r27, r29, r31, r33, r35, r37)
            r0 = r40
            r1 = 0
            r0.OooOo(r1)
            r1 = -3670017(0xffffffffffc7ffff, float:NaN)
            r2 = r2 & r1
            goto L_0x0265
        L_0x025c:
            r25 = r1
            r0 = r6
            r19 = r8
            r39 = r9
            r21 = r10
        L_0x0265:
            r6 = r11
            if (r19 == 0) goto L_0x026f
            r1 = r16
            r5 = r21
            r26 = 0
            goto L_0x0295
        L_0x026f:
            r26 = r13
            r1 = r16
        L_0x0273:
            r5 = r21
            goto L_0x0295
        L_0x0276:
            r25 = r1
            r0 = r6
            r0.o0OoOo0()
            r1 = 16
            r1 = r1 & r3
            if (r1 == 0) goto L_0x0283
            r2 = r2 & r22
        L_0x0283:
            r1 = r3 & 64
            if (r1 == 0) goto L_0x028b
            r1 = -3670017(0xffffffffffc7ffff, float:NaN)
            r2 = r2 & r1
        L_0x028b:
            r6 = r11
            r26 = r13
            r1 = r17
            r39 = r18
            r4 = r20
            goto L_0x0273
        L_0x0295:
            r0.OooOoO0()
            r13 = r12
            oOOO0O0O.o00Ooo.OooOOOo r13 = (oOOO0O0O.o00Ooo.C2557OooOOOo) r13
            oOOO0O0O.o00oO0o.Oooo0oO r17 = r13.Wja3o2vx62(r1, r0)
            oOOO0O0O.o00oO0o.Oooo0oO r7 = r13.HISPj7KHQ7(r1, r0)
            java.lang.Object r7 = r7.getValue()
            oOOO0O0O.o00000Oo.OooOO0O r7 = (oOOO0O0O.o00000Oo.OooOO0O) r7
            long r11 = r7.OooO0oo()
            java.lang.Object r7 = r17.getValue()
            oOOO0O0O.o00000Oo.OooOO0O r7 = (oOOO0O0O.o00000Oo.OooOO0O) r7
            long r7 = r7.OooO0oo()
            r9 = 1065353216(0x3f800000, float:1.0)
            long r27 = oOOO0O0O.o00000Oo.OooOO0O.OyIbF7L6XB(r7, r9)
            androidx.compose.material.ChipKt$Chip$2 r7 = new androidx.compose.material.ChipKt$Chip$2
            r16 = r7
            r18 = r26
            r19 = r13
            r20 = r1
            r21 = r2
            r22 = r14
            r16.<init>(r17, r18, r19, r20, r21, r22)
            r8 = 139076687(0x84a244f, float:6.0829844E-34)
            androidx.compose.runtime.internal.HISPj7KHQ7 r18 = oOOO0O0O.o0O0O00.HISPj7KHQ7.Wja3o2vx62(r0, r8, r7)
            r7 = r2 & 14
            r8 = 805306368(0x30000000, float:4.656613E-10)
            r7 = r7 | r8
            r8 = r2 & 112(0x70, float:1.57E-43)
            r7 = r7 | r8
            r8 = r2 & 896(0x380, float:1.256E-42)
            r7 = r7 | r8
            int r8 = r2 >> 3
            r8 = r8 & 7168(0x1c00, float:1.0045E-41)
            r7 = r7 | r8
            int r8 = r2 << 3
            r8 = r8 & r23
            r7 = r7 | r8
            int r2 = r2 << 15
            r2 = r2 & r24
            r20 = r7 | r2
            r21 = 128(0x80, float:1.794E-43)
            r16 = 0
            r7 = r15
            r8 = r4
            r9 = r1
            r10 = r5
            r22 = r13
            r2 = r14
            r13 = r27
            r23 = r15
            r15 = r6
            r17 = r39
            r19 = r0
            androidx.compose.material.DxDJysLV5r.R7N8DF4OVS(r7, r8, r9, r10, r11, r13, r15, r16, r17, r18, r19, r20, r21)
            r10 = r1
            r9 = r4
            r12 = r5
            r13 = r6
            r14 = r22
            r15 = r26
            r11 = r39
        L_0x0311:
            androidx.compose.runtime.OooO0Oo r0 = r0.OooOoo0()
            if (r0 != 0) goto L_0x0318
            goto L_0x0329
        L_0x0318:
            androidx.compose.material.ChipKt$Chip$3 r1 = new androidx.compose.material.ChipKt$Chip$3
            r7 = r1
            r8 = r23
            r16 = r2
            r17 = r25
            r18 = r3
            r7.<init>(r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18)
            r0.OooOoO0(r1)
        L_0x0329:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material.ChipKt$Chip$3.invoke(oOOO0O0O.o00oO0o.cWbN6pumKk, int):void");
    }
}
