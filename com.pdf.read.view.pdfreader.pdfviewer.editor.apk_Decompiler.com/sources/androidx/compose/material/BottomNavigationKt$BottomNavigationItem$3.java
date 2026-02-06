package androidx.compose.material;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.OooooOO.C0933OooO0OO;
import oOOO0O0O.OooooOo.C0974OooOoo;
import oOOO0O0O.o000000o.OooO0O0;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;

final class BottomNavigationKt$BottomNavigationItem$3 extends Lambda implements Function2<C3061cWbN6pumKk, Integer, Unit> {
    final /* synthetic */ int $$changed;
    final /* synthetic */ int $$changed1;
    final /* synthetic */ int $$default;
    final /* synthetic */ boolean $alwaysShowLabel;
    final /* synthetic */ boolean $enabled;
    final /* synthetic */ Function2<C3061cWbN6pumKk, Integer, Unit> $icon;
    final /* synthetic */ C0933OooO0OO $interactionSource;
    final /* synthetic */ Function2<C3061cWbN6pumKk, Integer, Unit> $label;
    final /* synthetic */ OooO0O0 $modifier;
    final /* synthetic */ Function0<Unit> $onClick;
    final /* synthetic */ boolean $selected;
    final /* synthetic */ long $selectedContentColor;
    final /* synthetic */ C0974OooOoo $this_BottomNavigationItem;
    final /* synthetic */ long $unselectedContentColor;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public BottomNavigationKt$BottomNavigationItem$3(C0974OooOoo oooOoo, boolean z, Function0<Unit> function0, Function2<? super C3061cWbN6pumKk, ? super Integer, Unit> function2, OooO0O0 oooO0O0, boolean z2, Function2<? super C3061cWbN6pumKk, ? super Integer, Unit> function22, boolean z3, C0933OooO0OO oooO0OO, long j, long j2, int i, int i2, int i3) {
        super(2);
        this.$this_BottomNavigationItem = oooOoo;
        this.$selected = z;
        this.$onClick = function0;
        this.$icon = function2;
        this.$modifier = oooO0O0;
        this.$enabled = z2;
        this.$label = function22;
        this.$alwaysShowLabel = z3;
        this.$interactionSource = oooO0OO;
        this.$selectedContentColor = j;
        this.$unselectedContentColor = j2;
        this.$$changed = i;
        this.$$changed1 = i2;
        this.$$default = i3;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((C3061cWbN6pumKk) obj, ((Number) obj2).intValue());
        return Unit.INSTANCE;
    }

    /* JADX WARNING: Removed duplicated region for block: B:106:0x014b  */
    /* JADX WARNING: Removed duplicated region for block: B:109:0x0151  */
    /* JADX WARNING: Removed duplicated region for block: B:116:0x0168  */
    /* JADX WARNING: Removed duplicated region for block: B:123:0x0186  */
    /* JADX WARNING: Removed duplicated region for block: B:124:0x01a2  */
    /* JADX WARNING: Removed duplicated region for block: B:160:0x0254  */
    /* JADX WARNING: Removed duplicated region for block: B:161:0x0262  */
    /* JADX WARNING: Removed duplicated region for block: B:164:0x02e9  */
    /* JADX WARNING: Removed duplicated region for block: B:171:0x0366  */
    /* JADX WARNING: Removed duplicated region for block: B:172:0x0380  */
    /* JADX WARNING: Removed duplicated region for block: B:175:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:68:0x00e2  */
    /* JADX WARNING: Removed duplicated region for block: B:70:0x00e7  */
    /* JADX WARNING: Removed duplicated region for block: B:78:0x00fd  */
    /* JADX WARNING: Removed duplicated region for block: B:81:0x0106  */
    /* JADX WARNING: Removed duplicated region for block: B:89:0x011b  */
    /* JADX WARNING: Removed duplicated region for block: B:91:0x0120  */
    /* JADX WARNING: Removed duplicated region for block: B:99:0x0138  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void invoke(oOOO0O0O.o00oO0o.C3061cWbN6pumKk r37, int r38) {
        /*
            r36 = this;
            r0 = r36
            oOOO0O0O.OooooOo.OooOoo r9 = r0.$this_BottomNavigationItem
            boolean r8 = r0.$selected
            kotlin.jvm.functions.Function0<kotlin.Unit> r15 = r0.$onClick
            kotlin.jvm.functions.Function2<oOOO0O0O.o00oO0o.cWbN6pumKk, java.lang.Integer, kotlin.Unit> r14 = r0.$icon
            oOOO0O0O.o000000o.OooO0O0 r10 = r0.$modifier
            boolean r11 = r0.$enabled
            kotlin.jvm.functions.Function2<oOOO0O0O.o00oO0o.cWbN6pumKk, java.lang.Integer, kotlin.Unit> r12 = r0.$label
            boolean r13 = r0.$alwaysShowLabel
            oOOO0O0O.OooooOO.OooO0OO r7 = r0.$interactionSource
            long r1 = r0.$selectedContentColor
            long r3 = r0.$unselectedContentColor
            int r6 = r0.$$changed
            r5 = 1
            r22 = r3
            r3 = r6 | 1
            int r4 = r0.$$changed1
            int r5 = r0.$$default
            int r25 = androidx.compose.material.OyIbF7L6XB.HISPj7KHQ7
            java.lang.String r0 = "$this$BottomNavigationItem"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r9, r0)
            java.lang.String r0 = "onClick"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r15, r0)
            java.lang.String r0 = "icon"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r14, r0)
            r0 = r37
            androidx.compose.runtime.DxDJysLV5r r0 = (androidx.compose.runtime.DxDJysLV5r) r0
            r32 = r4
            r4 = -1473735525(0xffffffffa828949b, float:-9.358097E-15)
            r0.o0ooOOo(r4)
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r4 & r5
            if (r4 == 0) goto L_0x0049
            r4 = r6 | 7
        L_0x0047:
            r6 = 1
            goto L_0x005a
        L_0x0049:
            r4 = r3 & 14
            if (r4 != 0) goto L_0x0058
            boolean r4 = r0.OooO0oO(r9)
            if (r4 == 0) goto L_0x0055
            r4 = 4
            goto L_0x0056
        L_0x0055:
            r4 = 2
        L_0x0056:
            r4 = r4 | r3
            goto L_0x0047
        L_0x0058:
            r4 = r3
            goto L_0x0047
        L_0x005a:
            r25 = r5 & 1
            if (r25 == 0) goto L_0x0062
            r4 = r4 | 48
        L_0x0060:
            r6 = 2
            goto L_0x0073
        L_0x0062:
            r6 = r3 & 112(0x70, float:1.57E-43)
            if (r6 != 0) goto L_0x0060
            boolean r6 = r0.OooO0oo(r8)
            if (r6 == 0) goto L_0x006f
            r6 = 32
            goto L_0x0071
        L_0x006f:
            r6 = 16
        L_0x0071:
            r4 = r4 | r6
            goto L_0x0060
        L_0x0073:
            r25 = r5 & 2
            if (r25 == 0) goto L_0x007b
            r4 = r4 | 384(0x180, float:5.38E-43)
        L_0x0079:
            r6 = 4
            goto L_0x008c
        L_0x007b:
            r6 = r3 & 896(0x380, float:1.256E-42)
            if (r6 != 0) goto L_0x0079
            boolean r6 = r0.OooO0oO(r15)
            if (r6 == 0) goto L_0x0088
            r6 = 256(0x100, float:3.59E-43)
            goto L_0x008a
        L_0x0088:
            r6 = 128(0x80, float:1.794E-43)
        L_0x008a:
            r4 = r4 | r6
            goto L_0x0079
        L_0x008c:
            r20 = r5 & 4
            if (r20 == 0) goto L_0x0093
            r4 = r4 | 3072(0xc00, float:4.305E-42)
            goto L_0x00a3
        L_0x0093:
            r6 = r3 & 7168(0x1c00, float:1.0045E-41)
            if (r6 != 0) goto L_0x00a3
            boolean r6 = r0.OooO0oO(r14)
            if (r6 == 0) goto L_0x00a0
            r6 = 2048(0x800, float:2.87E-42)
            goto L_0x00a2
        L_0x00a0:
            r6 = 1024(0x400, float:1.435E-42)
        L_0x00a2:
            r4 = r4 | r6
        L_0x00a3:
            r6 = r5 & 8
            if (r6 == 0) goto L_0x00ac
            r4 = r4 | 24576(0x6000, float:3.4438E-41)
        L_0x00a9:
            r18 = 16
            goto L_0x00c1
        L_0x00ac:
            r25 = 57344(0xe000, float:8.0356E-41)
            r25 = r3 & r25
            if (r25 != 0) goto L_0x00a9
            boolean r25 = r0.OooO0oO(r10)
            if (r25 == 0) goto L_0x00bc
            r25 = 16384(0x4000, float:2.2959E-41)
            goto L_0x00be
        L_0x00bc:
            r25 = 8192(0x2000, float:1.14794E-41)
        L_0x00be:
            r4 = r4 | r25
            goto L_0x00a9
        L_0x00c1:
            r18 = r5 & 16
            if (r18 == 0) goto L_0x00cc
            r25 = 196608(0x30000, float:2.75506E-40)
        L_0x00c7:
            r4 = r4 | r25
        L_0x00c9:
            r19 = 32
            goto L_0x00de
        L_0x00cc:
            r25 = 458752(0x70000, float:6.42848E-40)
            r25 = r3 & r25
            if (r25 != 0) goto L_0x00c9
            boolean r25 = r0.OooO0oo(r11)
            if (r25 == 0) goto L_0x00db
            r25 = 131072(0x20000, float:1.83671E-40)
            goto L_0x00c7
        L_0x00db:
            r25 = 65536(0x10000, float:9.18355E-41)
            goto L_0x00c7
        L_0x00de:
            r19 = r5 & 32
            if (r19 == 0) goto L_0x00e7
            r25 = 1572864(0x180000, float:2.204052E-39)
        L_0x00e4:
            r4 = r4 | r25
            goto L_0x00f9
        L_0x00e7:
            r25 = 3670016(0x380000, float:5.142788E-39)
            r25 = r3 & r25
            if (r25 != 0) goto L_0x00f9
            boolean r25 = r0.OooO0oO(r12)
            if (r25 == 0) goto L_0x00f6
            r25 = 1048576(0x100000, float:1.469368E-39)
            goto L_0x00e4
        L_0x00f6:
            r25 = 524288(0x80000, float:7.34684E-40)
            goto L_0x00e4
        L_0x00f9:
            r25 = r5 & 64
            if (r25 == 0) goto L_0x0106
            r26 = 12582912(0xc00000, float:1.7632415E-38)
        L_0x00ff:
            r4 = r4 | r26
        L_0x0101:
            r17 = r10
            r10 = 128(0x80, float:1.794E-43)
            goto L_0x0118
        L_0x0106:
            r26 = 29360128(0x1c00000, float:7.052966E-38)
            r26 = r3 & r26
            if (r26 != 0) goto L_0x0101
            boolean r26 = r0.OooO0oo(r13)
            if (r26 == 0) goto L_0x0115
            r26 = 8388608(0x800000, float:1.17549435E-38)
            goto L_0x00ff
        L_0x0115:
            r26 = 4194304(0x400000, float:5.877472E-39)
            goto L_0x00ff
        L_0x0118:
            r10 = r10 & r5
            if (r10 == 0) goto L_0x0120
            r26 = 100663296(0x6000000, float:2.4074124E-35)
        L_0x011d:
            r4 = r4 | r26
            goto L_0x0132
        L_0x0120:
            r26 = 234881024(0xe000000, float:1.5777218E-30)
            r26 = r3 & r26
            if (r26 != 0) goto L_0x0132
            boolean r26 = r0.OooO0oO(r7)
            if (r26 == 0) goto L_0x012f
            r26 = 67108864(0x4000000, float:1.5046328E-36)
            goto L_0x011d
        L_0x012f:
            r26 = 33554432(0x2000000, float:9.403955E-38)
            goto L_0x011d
        L_0x0132:
            r26 = 1879048192(0x70000000, float:1.58456325E29)
            r26 = r3 & r26
            if (r26 != 0) goto L_0x014b
            r26 = r7
            r7 = r5 & 512(0x200, float:7.175E-43)
            if (r7 != 0) goto L_0x0147
            boolean r7 = r0.OooO0o(r1)
            if (r7 == 0) goto L_0x0147
            r7 = 536870912(0x20000000, float:1.0842022E-19)
            goto L_0x0149
        L_0x0147:
            r7 = 268435456(0x10000000, float:2.5243549E-29)
        L_0x0149:
            r4 = r4 | r7
            goto L_0x014d
        L_0x014b:
            r26 = r7
        L_0x014d:
            r7 = r32 & 14
            if (r7 != 0) goto L_0x0168
            r7 = 1024(0x400, float:1.435E-42)
            r7 = r7 & r5
            r27 = r1
            r1 = r22
            if (r7 != 0) goto L_0x0163
            boolean r7 = r0.OooO0o(r1)
            if (r7 == 0) goto L_0x0163
            r20 = 4
            goto L_0x0165
        L_0x0163:
            r20 = 2
        L_0x0165:
            r7 = r32 | r20
            goto L_0x016e
        L_0x0168:
            r27 = r1
            r1 = r22
            r7 = r32
        L_0x016e:
            r16 = 1533916891(0x5b6db6db, float:6.6910621E16)
            r22 = r1
            r1 = r4 & r16
            r2 = 306783378(0x12492492, float:6.3469493E-28)
            if (r1 != r2) goto L_0x01a2
            r1 = r7 & 11
            r2 = 2
            if (r1 != r2) goto L_0x01a2
            boolean r1 = r0.OoooO0()
            if (r1 != 0) goto L_0x0186
            goto L_0x01a2
        L_0x0186:
            r0.o0OoOo0()
            r33 = r3
            r25 = r5
            r16 = r13
            r7 = r14
            r21 = r15
            r13 = r17
            r3 = r22
            r17 = r26
            r18 = r27
            r22 = r8
            r26 = r9
            r14 = r11
            r15 = r12
            goto L_0x035f
        L_0x01a2:
            r0.o00O0O()
            boolean r1 = r0.Oooo0oO()
            r16 = -1879048193(0xffffffff8fffffff, float:-2.5243547E-29)
            r2 = 0
            if (r1 == 0) goto L_0x022f
            if (r6 == 0) goto L_0x01b4
            oOOO0O0O.o000000o.OyIbF7L6XB r1 = oOOO0O0O.o000000o.OyIbF7L6XB.o0000OO0
            goto L_0x01b6
        L_0x01b4:
            r1 = r17
        L_0x01b6:
            if (r18 == 0) goto L_0x01b9
            r11 = 1
        L_0x01b9:
            if (r19 == 0) goto L_0x01bc
            r12 = 0
        L_0x01bc:
            if (r25 == 0) goto L_0x01bf
            r13 = 1
        L_0x01bf:
            if (r10 == 0) goto L_0x01dd
            r6 = -492369756(0xffffffffe2a708a4, float:-1.5406144E21)
            r0.o0ooOO0(r6)
            java.lang.Object r6 = r0.OooooOo()
            java.lang.Object r10 = oOOO0O0O.o00oO0o.C3058R7N8DF4OVS.HISPj7KHQ7()
            if (r6 != r10) goto L_0x01d5
            oOOO0O0O.OooooOO.OooO0Oo r6 = oOOO0O0O.OoooOoo.C0810OooO0o.OooOOOo(r0)
        L_0x01d5:
            r0.OooOo(r2)
            oOOO0O0O.OooooOO.OooO0OO r6 = (oOOO0O0O.OooooOO.C0933OooO0OO) r6
        L_0x01da:
            r10 = 256(0x100, float:3.59E-43)
            goto L_0x01e0
        L_0x01dd:
            r6 = r26
            goto L_0x01da
        L_0x01e0:
            r10 = r10 & r5
            if (r10 == 0) goto L_0x01f8
            oOOO0O0O.o00oO0o.OoooOo0 r10 = androidx.compose.material.OooOO0O.HISPj7KHQ7()
            java.lang.Object r10 = r0.OooOOOO(r10)
            oOOO0O0O.o00000Oo.OooOO0O r10 = (oOOO0O0O.o00000Oo.OooOO0O) r10
            long r17 = r10.OooO0oo()
            r4 = r4 & r16
            r33 = r3
            r2 = r17
            goto L_0x01fc
        L_0x01f8:
            r33 = r3
            r2 = r27
        L_0x01fc:
            r10 = r5 & 512(0x200, float:7.175E-43)
            if (r10 == 0) goto L_0x021e
            float r10 = oOOO0O0O.oO0oOO0O.C8259OooOO0O.OooOooo(r0)
            long r16 = oOOO0O0O.o00000Oo.OooOO0O.OyIbF7L6XB(r2, r10)
            r7 = r7 & -15
            r19 = r1
            r1 = r2
            r20 = r11
            r34 = r6
            r6 = r4
            r3 = r16
            r17 = r7
            r7 = r34
            r35 = r13
            r13 = r12
            r12 = r35
            goto L_0x024f
        L_0x021e:
            r19 = r1
            r1 = r2
            r17 = r7
            r20 = r11
            r7 = r6
            r6 = r4
            r3 = r22
        L_0x0229:
            r34 = r13
            r13 = r12
            r12 = r34
            goto L_0x024f
        L_0x022f:
            r33 = r3
            r0.o0OoOo0()
            r1 = 256(0x100, float:3.59E-43)
            r1 = r1 & r5
            if (r1 == 0) goto L_0x023b
            r4 = r4 & r16
        L_0x023b:
            r1 = r5 & 512(0x200, float:7.175E-43)
            if (r1 == 0) goto L_0x0241
            r7 = r7 & -15
        L_0x0241:
            r6 = r4
            r20 = r11
            r19 = r17
            r3 = r22
            r1 = r27
            r17 = r7
            r7 = r26
            goto L_0x0229
        L_0x024f:
            r0.OooOoO0()
            if (r13 == 0) goto L_0x0262
            androidx.compose.material.BottomNavigationKt$BottomNavigationItem$styledLabel$1$1 r10 = new androidx.compose.material.BottomNavigationKt$BottomNavigationItem$styledLabel$1$1
            r10.<init>(r13, r6)
            r11 = 1343298261(0x50111ad5, float:9.7378191E9)
            androidx.compose.runtime.internal.HISPj7KHQ7 r10 = oOOO0O0O.o0O0O00.HISPj7KHQ7.Wja3o2vx62(r0, r11, r10)
            r11 = r10
            goto L_0x0263
        L_0x0262:
            r11 = 0
        L_0x0263:
            int r10 = r6 >> 21
            r10 = r10 & 896(0x380, float:1.256E-42)
            r30 = r10 | 6
            r26 = 0
            r31 = 2
            r25 = 0
            r27 = r1
            r29 = r0
            oOOO0O0O.oo000o.Wja3o2vx62 r16 = oOOO0O0O.oo000o.OyIbF7L6XB.eyd3OXAZgV(r25, r26, r27, r29, r30, r31)
            int r10 = oOOO0O0O.o0000o0.C1292BsUTWEAMAI.Tab
            r21 = r15
            oOOO0O0O.o0000o0.BsUTWEAMAI r15 = new oOOO0O0O.o0000o0.BsUTWEAMAI
            r15.<init>(r10)
            r10 = r19
            r25 = r5
            r5 = r11
            r11 = r8
            r22 = r8
            r8 = r12
            r12 = r7
            r23 = r13
            r13 = r16
            r38 = r7
            r7 = r14
            r14 = r20
            r16 = r21
            oOOO0O0O.o000000o.OooO0O0 r10 = androidx.compose.foundation.selection.HISPj7KHQ7.HISPj7KHQ7(r10, r11, r12, r13, r14, r15, r16)
            oOOO0O0O.o000000o.OooO0O0 r10 = oOOO0O0O.OooooOo.C0974OooOoo.HISPj7KHQ7(r9, r10)
            oOOO0O0O.o000000o.DxDJysLV5r r11 = oOOO0O0O.o000000o.C1079HISPj7KHQ7.BsUTWEAMAI()
            r12 = 733328855(0x2bb5b5d7, float:1.2911294E-12)
            r0.o0ooOO0(r12)
            r12 = 0
            oOOO0O0O.o0000OO.OooOOO0 r11 = androidx.compose.foundation.layout.BsUTWEAMAI.eyd3OXAZgV(r11, r12, r0)
            r12 = -1323940314(0xffffffffb1164626, float:-2.1867748E-9)
            r0.o0ooOO0(r12)
            oOOO0O0O.o00oO0o.OoooOo0 r12 = androidx.compose.ui.platform.OooO0O0.BsUTWEAMAI()
            java.lang.Object r12 = r0.OooOOOO(r12)
            oOOO0O0O.o000Ooo.Wja3o2vx62 r12 = (oOOO0O0O.o000Ooo.C1491Wja3o2vx62) r12
            oOOO0O0O.o00oO0o.OoooOo0 r13 = androidx.compose.ui.platform.OooO0O0.OooO00o()
            java.lang.Object r13 = r0.OooOOOO(r13)
            androidx.compose.ui.unit.LayoutDirection r13 = (androidx.compose.ui.unit.LayoutDirection) r13
            oOOO0O0O.o00oO0o.OoooOo0 r14 = androidx.compose.ui.platform.OooO0O0.OooO0o0()
            java.lang.Object r14 = r0.OooOOOO(r14)
            oOOO0O0O.o0000Oo0.o00O0O r14 = (oOOO0O0O.o0000Oo0.o00O0O) r14
            androidx.compose.ui.node.HISPj7KHQ7 r15 = oOOO0O0O.o0000OOo.C1197HISPj7KHQ7.cWbN6pumKk
            r15.getClass()
            kotlin.jvm.functions.Function0 r15 = androidx.compose.ui.node.HISPj7KHQ7.HISPj7KHQ7()
            androidx.compose.runtime.internal.HISPj7KHQ7 r10 = androidx.compose.ui.layout.DxDJysLV5r.eyd3OXAZgV(r10)
            r26 = r9
            oOOO0O0O.o00oO0o.DxDJysLV5r r9 = r0.Oooo00O()
            boolean r9 = r9 instanceof oOOO0O0O.o00oO0o.C2996DxDJysLV5r
            if (r9 == 0) goto L_0x0380
            r0.o0OOO0o()
            boolean r9 = r0.Oooo()
            if (r9 == 0) goto L_0x02f6
            r0.OooOOOo(r15)
            goto L_0x02f9
        L_0x02f6:
            r0.o00000()
        L_0x02f9:
            kotlin.jvm.functions.Function2 r9 = oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OooOOO(r0, r0, r11, r0, r12)
            androidx.compose.runtime.BsUTWEAMAI.OooO00o(r13, r9, r0)
            kotlin.jvm.functions.Function2 r9 = androidx.compose.ui.node.HISPj7KHQ7.R7N8DF4OVS()
            androidx.compose.runtime.BsUTWEAMAI.OooO00o(r14, r9, r0)
            r0.OooOo0o()
            oOOO0O0O.o00oO0o.o0OoOo0 r9 = new oOOO0O0O.o00oO0o.o0OoOo0
            r9.<init>(r0)
            r11 = 2058660585(0x7ab4aae9, float:4.6903995E35)
            r12 = 0
            oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OooOOOo(r12, r10, r9, r0, r11)
            r9 = -2137368960(0xffffffff809a5680, float:-1.4173697E-38)
            r0.o0ooOO0(r9)
            r9 = -1538530399(0xffffffffa44be3a1, float:-4.4211417E-17)
            r0.o0ooOO0(r9)
            androidx.compose.material.BottomNavigationKt$BottomNavigationItem$2$1 r9 = new androidx.compose.material.BottomNavigationKt$BottomNavigationItem$2$1
            r9.<init>(r8, r7, r5, r6)
            r5 = -1411872801(0xffffffffabd887df, float:-1.5385435E-12)
            androidx.compose.runtime.internal.HISPj7KHQ7 r15 = oOOO0O0O.o0O0O00.HISPj7KHQ7.Wja3o2vx62(r0, r5, r9)
            int r5 = r6 >> 27
            r5 = r5 & 14
            r5 = r5 | 3072(0xc00, float:4.305E-42)
            int r9 = r17 << 3
            r9 = r9 & 112(0x70, float:1.57E-43)
            r5 = r5 | r9
            int r6 = r6 << 3
            r6 = r6 & 896(0x380, float:1.256E-42)
            r17 = r5 | r6
            r10 = r1
            r12 = r3
            r14 = r22
            r16 = r0
            androidx.compose.material.OyIbF7L6XB.HISPj7KHQ7(r10, r12, r14, r15, r16, r17)
            r5 = 1
            r6 = 0
            oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OooOOoo(r0, r6, r6, r6, r5)
            r0.OooOo(r6)
            r0.OooOo(r6)
            r17 = r38
            r16 = r8
            r13 = r19
            r14 = r20
            r15 = r23
            r18 = r1
        L_0x035f:
            androidx.compose.runtime.OooO0Oo r0 = r0.OooOoo0()
            if (r0 != 0) goto L_0x0366
            goto L_0x037f
        L_0x0366:
            androidx.compose.material.BottomNavigationKt$BottomNavigationItem$3 r1 = new androidx.compose.material.BottomNavigationKt$BottomNavigationItem$3
            r2 = r22
            r8 = r1
            r9 = r26
            r10 = r2
            r11 = r21
            r12 = r7
            r20 = r3
            r22 = r33
            r23 = r32
            r24 = r25
            r8.<init>(r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r20, r22, r23, r24)
            r0.OooOoO0(r1)
        L_0x037f:
            return
        L_0x0380:
            oOOO0O0O.HISPj7KHQ7.eyd3OXAZgV.OooOO0()
            r0 = 0
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material.BottomNavigationKt$BottomNavigationItem$3.invoke(oOOO0O0O.o00oO0o.cWbN6pumKk, int):void");
    }
}
