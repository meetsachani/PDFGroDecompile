package androidx.compose.material;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o000000o.OooO0O0;
import oOOO0O0O.o00000Oo.C1113Oooo0o;
import oOOO0O0O.o00Ooo.C2608eyd3OXAZgV;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;

final class BackdropScaffoldKt$BackdropScaffold$2 extends Lambda implements Function2<C3061cWbN6pumKk, Integer, Unit> {
    final /* synthetic */ int $$changed;
    final /* synthetic */ int $$changed1;
    final /* synthetic */ int $$default;
    final /* synthetic */ Function2<C3061cWbN6pumKk, Integer, Unit> $appBar;
    final /* synthetic */ long $backLayerBackgroundColor;
    final /* synthetic */ Function2<C3061cWbN6pumKk, Integer, Unit> $backLayerContent;
    final /* synthetic */ long $backLayerContentColor;
    final /* synthetic */ long $frontLayerBackgroundColor;
    final /* synthetic */ Function2<C3061cWbN6pumKk, Integer, Unit> $frontLayerContent;
    final /* synthetic */ long $frontLayerContentColor;
    final /* synthetic */ float $frontLayerElevation;
    final /* synthetic */ long $frontLayerScrimColor;
    final /* synthetic */ C1113Oooo0o $frontLayerShape;
    final /* synthetic */ boolean $gesturesEnabled;
    final /* synthetic */ float $headerHeight;
    final /* synthetic */ OooO0O0 $modifier;
    final /* synthetic */ float $peekHeight;
    final /* synthetic */ boolean $persistentAppBar;
    final /* synthetic */ C2608eyd3OXAZgV $scaffoldState;
    final /* synthetic */ Function3<C0328Oooo0o0, C3061cWbN6pumKk, Integer, Unit> $snackbarHost;
    final /* synthetic */ boolean $stickyFrontLayer;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public BackdropScaffoldKt$BackdropScaffold$2(Function2<? super C3061cWbN6pumKk, ? super Integer, Unit> function2, Function2<? super C3061cWbN6pumKk, ? super Integer, Unit> function22, Function2<? super C3061cWbN6pumKk, ? super Integer, Unit> function23, OooO0O0 oooO0O0, C2608eyd3OXAZgV eyd3oxazgv, boolean z, float f, float f2, boolean z2, boolean z3, long j, long j2, C1113Oooo0o oooo0o, float f3, long j3, long j4, long j5, Function3<? super C0328Oooo0o0, ? super C3061cWbN6pumKk, ? super Integer, Unit> function3, int i, int i2, int i3) {
        super(2);
        this.$appBar = function2;
        this.$backLayerContent = function22;
        this.$frontLayerContent = function23;
        this.$modifier = oooO0O0;
        this.$scaffoldState = eyd3oxazgv;
        this.$gesturesEnabled = z;
        this.$peekHeight = f;
        this.$headerHeight = f2;
        this.$persistentAppBar = z2;
        this.$stickyFrontLayer = z3;
        this.$backLayerBackgroundColor = j;
        this.$backLayerContentColor = j2;
        this.$frontLayerShape = oooo0o;
        this.$frontLayerElevation = f3;
        this.$frontLayerBackgroundColor = j3;
        this.$frontLayerContentColor = j4;
        this.$frontLayerScrimColor = j5;
        this.$snackbarHost = function3;
        this.$$changed = i;
        this.$$changed1 = i2;
        this.$$default = i3;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((C3061cWbN6pumKk) obj, ((Number) obj2).intValue());
        return Unit.INSTANCE;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r19v1, resolved type: kotlin.jvm.functions.Function1} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r55v10, resolved type: androidx.compose.runtime.internal.HISPj7KHQ7} */
    /* JADX WARNING: Code restructure failed: missing block: B:109:0x0190, code lost:
        if (r6.OooO0o(r3) != false) goto L_0x0197;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:119:0x01b4, code lost:
        if (r6.OooO0o(r3) != false) goto L_0x01bb;
     */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:106:0x0180  */
    /* JADX WARNING: Removed duplicated region for block: B:113:0x019a  */
    /* JADX WARNING: Removed duplicated region for block: B:116:0x01a8  */
    /* JADX WARNING: Removed duplicated region for block: B:125:0x01c3  */
    /* JADX WARNING: Removed duplicated region for block: B:135:0x01e4  */
    /* JADX WARNING: Removed duplicated region for block: B:138:0x01ec  */
    /* JADX WARNING: Removed duplicated region for block: B:147:0x0206  */
    /* JADX WARNING: Removed duplicated region for block: B:155:0x0221  */
    /* JADX WARNING: Removed duplicated region for block: B:158:0x022d  */
    /* JADX WARNING: Removed duplicated region for block: B:165:0x0243  */
    /* JADX WARNING: Removed duplicated region for block: B:168:0x024b  */
    /* JADX WARNING: Removed duplicated region for block: B:174:0x025e  */
    /* JADX WARNING: Removed duplicated region for block: B:177:0x0266  */
    /* JADX WARNING: Removed duplicated region for block: B:178:0x026d  */
    /* JADX WARNING: Removed duplicated region for block: B:190:0x029d  */
    /* JADX WARNING: Removed duplicated region for block: B:191:0x02c6  */
    /* JADX WARNING: Removed duplicated region for block: B:280:0x05cb  */
    /* JADX WARNING: Removed duplicated region for block: B:282:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:64:0x0108  */
    /* JADX WARNING: Removed duplicated region for block: B:66:0x010f  */
    /* JADX WARNING: Removed duplicated region for block: B:75:0x012d  */
    /* JADX WARNING: Removed duplicated region for block: B:77:0x0134  */
    /* JADX WARNING: Removed duplicated region for block: B:86:0x014a  */
    /* JADX WARNING: Removed duplicated region for block: B:88:0x014f  */
    /* JADX WARNING: Removed duplicated region for block: B:96:0x0165  */
    /* JADX WARNING: Removed duplicated region for block: B:98:0x016a  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void invoke(oOOO0O0O.o00oO0o.C3061cWbN6pumKk r69, int r70) {
        /*
            r68 = this;
            r0 = r68
            kotlin.jvm.functions.Function2<oOOO0O0O.o00oO0o.cWbN6pumKk, java.lang.Integer, kotlin.Unit> r15 = r0.$appBar
            kotlin.jvm.functions.Function2<oOOO0O0O.o00oO0o.cWbN6pumKk, java.lang.Integer, kotlin.Unit> r14 = r0.$backLayerContent
            kotlin.jvm.functions.Function2<oOOO0O0O.o00oO0o.cWbN6pumKk, java.lang.Integer, kotlin.Unit> r13 = r0.$frontLayerContent
            oOOO0O0O.o000000o.OooO0O0 r1 = r0.$modifier
            oOOO0O0O.o00Ooo.eyd3OXAZgV r2 = r0.$scaffoldState
            boolean r9 = r0.$gesturesEnabled
            float r3 = r0.$peekHeight
            float r10 = r0.$headerHeight
            boolean r11 = r0.$persistentAppBar
            boolean r4 = r0.$stickyFrontLayer
            long r5 = r0.$backLayerBackgroundColor
            long r7 = r0.$backLayerContentColor
            oOOO0O0O.o00000Oo.Oooo0o r12 = r0.$frontLayerShape
            r27 = r12
            float r12 = r0.$frontLayerElevation
            r28 = r7
            long r7 = r0.$frontLayerBackgroundColor
            r30 = r7
            long r7 = r0.$frontLayerContentColor
            r32 = r7
            long r7 = r0.$frontLayerScrimColor
            r34 = r7
            kotlin.jvm.functions.Function3<androidx.compose.material.Oooo0o0, oOOO0O0O.o00oO0o.cWbN6pumKk, java.lang.Integer, kotlin.Unit> r7 = r0.$snackbarHost
            int r8 = r0.$$changed
            r36 = 1
            r37 = r7
            r7 = r8 | 1
            r38 = r12
            int r12 = r0.$$changed1
            r39 = r5
            int r5 = r0.$$default
            int r6 = androidx.compose.material.R7N8DF4OVS.HISPj7KHQ7
            java.lang.String r6 = "appBar"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r15, r6)
            java.lang.String r6 = "backLayerContent"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r14, r6)
            java.lang.String r6 = "frontLayerContent"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r13, r6)
            r6 = r69
            androidx.compose.runtime.DxDJysLV5r r6 = (androidx.compose.runtime.DxDJysLV5r) r6
            r0 = 1397420093(0x534af03d, float:8.7161392E11)
            r6.o0ooOOo(r0)
            r0 = r5 & 1
            if (r0 == 0) goto L_0x0063
            r0 = r8 | 7
        L_0x0061:
            r8 = 2
            goto L_0x0074
        L_0x0063:
            r0 = r7 & 14
            if (r0 != 0) goto L_0x0072
            boolean r0 = r6.OooO0oO(r15)
            if (r0 == 0) goto L_0x006f
            r0 = 4
            goto L_0x0070
        L_0x006f:
            r0 = 2
        L_0x0070:
            r0 = r0 | r7
            goto L_0x0061
        L_0x0072:
            r0 = r7
            goto L_0x0061
        L_0x0074:
            r25 = r5 & 2
            if (r25 == 0) goto L_0x007d
            r0 = r0 | 48
        L_0x007a:
            r24 = 4
            goto L_0x008f
        L_0x007d:
            r25 = r7 & 112(0x70, float:1.57E-43)
            if (r25 != 0) goto L_0x007a
            boolean r25 = r6.OooO0oO(r14)
            if (r25 == 0) goto L_0x008a
            r25 = 32
            goto L_0x008c
        L_0x008a:
            r25 = 16
        L_0x008c:
            r0 = r0 | r25
            goto L_0x007a
        L_0x008f:
            r25 = r5 & 4
            if (r25 == 0) goto L_0x0096
            r0 = r0 | 384(0x180, float:5.38E-43)
            goto L_0x00a6
        L_0x0096:
            r8 = r7 & 896(0x380, float:1.256E-42)
            if (r8 != 0) goto L_0x00a6
            boolean r8 = r6.OooO0oO(r13)
            if (r8 == 0) goto L_0x00a3
            r8 = 256(0x100, float:3.59E-43)
            goto L_0x00a5
        L_0x00a3:
            r8 = 128(0x80, float:1.794E-43)
        L_0x00a5:
            r0 = r0 | r8
        L_0x00a6:
            r8 = r5 & 8
            if (r8 == 0) goto L_0x00af
            r0 = r0 | 3072(0xc00, float:4.305E-42)
            r47 = r13
            goto L_0x00c1
        L_0x00af:
            r47 = r13
            r13 = r7 & 7168(0x1c00, float:1.0045E-41)
            if (r13 != 0) goto L_0x00c1
            boolean r13 = r6.OooO0oO(r1)
            if (r13 == 0) goto L_0x00be
            r13 = 2048(0x800, float:2.87E-42)
            goto L_0x00c0
        L_0x00be:
            r13 = 1024(0x400, float:1.435E-42)
        L_0x00c0:
            r0 = r0 | r13
        L_0x00c1:
            r13 = 57344(0xe000, float:8.0356E-41)
            r41 = r7 & r13
            if (r41 != 0) goto L_0x00db
            r26 = 16
            r41 = r5 & 16
            if (r41 != 0) goto L_0x00d7
            boolean r41 = r6.OooO0oO(r2)
            if (r41 == 0) goto L_0x00d7
            r41 = 16384(0x4000, float:2.2959E-41)
            goto L_0x00d9
        L_0x00d7:
            r41 = 8192(0x2000, float:1.14794E-41)
        L_0x00d9:
            r0 = r0 | r41
        L_0x00db:
            r23 = 32
            r48 = r5 & 32
            r41 = 458752(0x70000, float:6.42848E-40)
            r42 = 131072(0x20000, float:1.83671E-40)
            r49 = 65536(0x10000, float:9.18355E-41)
            if (r48 == 0) goto L_0x00ec
            r43 = 196608(0x30000, float:2.75506E-40)
        L_0x00e9:
            r0 = r0 | r43
            goto L_0x00fc
        L_0x00ec:
            r43 = r7 & r41
            if (r43 != 0) goto L_0x00fc
            boolean r43 = r6.OooO0oo(r9)
            if (r43 == 0) goto L_0x00f9
            r43 = r42
            goto L_0x00e9
        L_0x00f9:
            r43 = r49
            goto L_0x00e9
        L_0x00fc:
            r50 = r5 & 64
            r43 = 524288(0x80000, float:7.34684E-40)
            r44 = 1048576(0x100000, float:1.469368E-39)
            r45 = 3670016(0x380000, float:5.142788E-39)
            r51 = 1572864(0x180000, float:2.204052E-39)
            if (r50 == 0) goto L_0x010f
            r0 = r0 | r51
        L_0x010a:
            r22 = r1
            r13 = 128(0x80, float:1.794E-43)
            goto L_0x0121
        L_0x010f:
            r46 = r7 & r45
            if (r46 != 0) goto L_0x010a
            boolean r46 = r6.OooO0Oo(r3)
            if (r46 == 0) goto L_0x011c
            r46 = r44
            goto L_0x011e
        L_0x011c:
            r46 = r43
        L_0x011e:
            r0 = r0 | r46
            goto L_0x010a
        L_0x0121:
            r1 = r5 & 128(0x80, float:1.794E-43)
            r46 = 4194304(0x400000, float:5.877472E-39)
            r52 = 8388608(0x800000, float:1.17549435E-38)
            r53 = 29360128(0x1c00000, float:7.052966E-38)
            r54 = 12582912(0xc00000, float:1.7632415E-38)
            if (r1 == 0) goto L_0x0134
            r0 = r0 | r54
        L_0x012f:
            r55 = r2
            r13 = 256(0x100, float:3.59E-43)
            goto L_0x0146
        L_0x0134:
            r55 = r7 & r53
            if (r55 != 0) goto L_0x012f
            boolean r55 = r6.OooO0Oo(r10)
            if (r55 == 0) goto L_0x0141
            r55 = r52
            goto L_0x0143
        L_0x0141:
            r55 = r46
        L_0x0143:
            r0 = r0 | r55
            goto L_0x012f
        L_0x0146:
            r2 = r5 & 256(0x100, float:3.59E-43)
            if (r2 == 0) goto L_0x014f
            r56 = 100663296(0x6000000, float:2.4074124E-35)
        L_0x014c:
            r0 = r0 | r56
            goto L_0x0161
        L_0x014f:
            r56 = 234881024(0xe000000, float:1.5777218E-30)
            r56 = r7 & r56
            if (r56 != 0) goto L_0x0161
            boolean r56 = r6.OooO0oo(r11)
            if (r56 == 0) goto L_0x015e
            r56 = 67108864(0x4000000, float:1.5046328E-36)
            goto L_0x014c
        L_0x015e:
            r56 = 33554432(0x2000000, float:9.403955E-38)
            goto L_0x014c
        L_0x0161:
            r13 = r5 & 512(0x200, float:7.175E-43)
            if (r13 == 0) goto L_0x016a
            r57 = 805306368(0x30000000, float:4.656613E-10)
        L_0x0167:
            r0 = r0 | r57
            goto L_0x017c
        L_0x016a:
            r57 = 1879048192(0x70000000, float:1.58456325E29)
            r57 = r7 & r57
            if (r57 != 0) goto L_0x017c
            boolean r57 = r6.OooO0oo(r4)
            if (r57 == 0) goto L_0x0179
            r57 = 536870912(0x20000000, float:1.0842022E-19)
            goto L_0x0167
        L_0x0179:
            r57 = 268435456(0x10000000, float:2.5243549E-29)
            goto L_0x0167
        L_0x017c:
            r57 = r12 & 14
            if (r57 != 0) goto L_0x019a
            r57 = r3
            r58 = r4
            r3 = 1024(0x400, float:1.435E-42)
            r4 = r5 & 1024(0x400, float:1.435E-42)
            if (r4 != 0) goto L_0x0193
            r3 = r39
            boolean r39 = r6.OooO0o(r3)
            if (r39 == 0) goto L_0x0195
            goto L_0x0197
        L_0x0193:
            r3 = r39
        L_0x0195:
            r24 = 2
        L_0x0197:
            r24 = r12 | r24
            goto L_0x01a2
        L_0x019a:
            r57 = r3
            r58 = r4
            r3 = r39
            r24 = r12
        L_0x01a2:
            r25 = r12 & 112(0x70, float:1.57E-43)
            r39 = r3
            if (r25 != 0) goto L_0x01bf
            r3 = 2048(0x800, float:2.87E-42)
            r4 = r5 & 2048(0x800, float:2.87E-42)
            if (r4 != 0) goto L_0x01b7
            r3 = r28
            boolean r25 = r6.OooO0o(r3)
            if (r25 == 0) goto L_0x01b9
            goto L_0x01bb
        L_0x01b7:
            r3 = r28
        L_0x01b9:
            r23 = 16
        L_0x01bb:
            r24 = r24 | r23
            r28 = r3
        L_0x01bf:
            r3 = r12 & 896(0x380, float:1.256E-42)
            if (r3 != 0) goto L_0x01da
            r3 = r5 & 4096(0x1000, float:5.74E-42)
            if (r3 != 0) goto L_0x01d2
            r3 = r27
            boolean r4 = r6.OooO0oO(r3)
            if (r4 == 0) goto L_0x01d4
            r4 = 256(0x100, float:3.59E-43)
            goto L_0x01d6
        L_0x01d2:
            r3 = r27
        L_0x01d4:
            r4 = 128(0x80, float:1.794E-43)
        L_0x01d6:
            r24 = r24 | r4
            r27 = r3
        L_0x01da:
            r18 = r9
            r4 = r24
            r3 = 8192(0x2000, float:1.14794E-41)
            r9 = r5 & 8192(0x2000, float:1.14794E-41)
            if (r9 == 0) goto L_0x01ec
            r4 = r4 | 3072(0xc00, float:4.305E-42)
        L_0x01e6:
            r3 = r38
        L_0x01e8:
            r23 = 57344(0xe000, float:8.0356E-41)
            goto L_0x0200
        L_0x01ec:
            r3 = r12 & 7168(0x1c00, float:1.0045E-41)
            if (r3 != 0) goto L_0x01e6
            r3 = r38
            boolean r23 = r6.OooO0Oo(r3)
            if (r23 == 0) goto L_0x01fb
            r23 = 2048(0x800, float:2.87E-42)
            goto L_0x01fd
        L_0x01fb:
            r23 = 1024(0x400, float:1.435E-42)
        L_0x01fd:
            r4 = r4 | r23
            goto L_0x01e8
        L_0x0200:
            r23 = r12 & r23
            r38 = r3
            if (r23 != 0) goto L_0x0221
            r23 = r10
            r3 = 16384(0x4000, float:2.2959E-41)
            r10 = r5 & 16384(0x4000, float:2.2959E-41)
            r3 = r11
            if (r10 != 0) goto L_0x021a
            r10 = r30
            boolean r24 = r6.OooO0o(r10)
            if (r24 == 0) goto L_0x021c
            r21 = 16384(0x4000, float:2.2959E-41)
            goto L_0x021e
        L_0x021a:
            r10 = r30
        L_0x021c:
            r21 = 8192(0x2000, float:1.14794E-41)
        L_0x021e:
            r4 = r4 | r21
            goto L_0x0226
        L_0x0221:
            r23 = r10
            r3 = r11
            r10 = r30
        L_0x0226:
            r21 = r12 & r41
            r24 = 32768(0x8000, float:4.5918E-41)
            if (r21 != 0) goto L_0x0243
            r21 = r5 & r24
            r30 = r10
            r10 = r32
            if (r21 != 0) goto L_0x023e
            boolean r21 = r6.OooO0o(r10)
            if (r21 == 0) goto L_0x023e
            r21 = r42
            goto L_0x0240
        L_0x023e:
            r21 = r49
        L_0x0240:
            r4 = r4 | r21
            goto L_0x0247
        L_0x0243:
            r30 = r10
            r10 = r32
        L_0x0247:
            r21 = r12 & r45
            if (r21 != 0) goto L_0x025e
            r21 = r5 & r49
            r32 = r10
            r10 = r34
            if (r21 != 0) goto L_0x025b
            boolean r21 = r6.OooO0o(r10)
            if (r21 == 0) goto L_0x025b
            r43 = r44
        L_0x025b:
            r4 = r4 | r43
            goto L_0x0262
        L_0x025e:
            r32 = r10
            r10 = r34
        L_0x0262:
            r21 = r5 & r42
            if (r21 == 0) goto L_0x026d
            r4 = r4 | r54
            r69 = r3
            r3 = r37
            goto L_0x027f
        L_0x026d:
            r25 = r12 & r53
            r69 = r3
            r3 = r37
            if (r25 != 0) goto L_0x027f
            boolean r25 = r6.OooO0oO(r3)
            if (r25 == 0) goto L_0x027d
            r46 = r52
        L_0x027d:
            r4 = r4 | r46
        L_0x027f:
            r25 = 1533916891(0x5b6db6db, float:6.6910621E16)
            r37 = r3
            r3 = r0 & r25
            r34 = r10
            r10 = 306783378(0x12492492, float:6.3469493E-28)
            if (r3 != r10) goto L_0x02c6
            r3 = 23967451(0x16db6db, float:4.3661218E-38)
            r3 = r3 & r4
            r10 = 4793490(0x492492, float:6.71711E-39)
            if (r3 != r10) goto L_0x02c6
            boolean r3 = r6.OoooO0()
            if (r3 != 0) goto L_0x029d
            goto L_0x02c6
        L_0x029d:
            r6.o0OoOo0()
            r59 = r7
            r56 = r12
            r53 = r14
            r54 = r15
            r19 = r18
            r17 = r22
            r21 = r23
            r36 = r37
            r24 = r39
            r64 = r47
            r18 = r55
            r20 = r57
            r23 = r58
            r22 = r69
            r66 = r28
            r28 = r27
            r26 = r66
            r29 = r38
            goto L_0x05c4
        L_0x02c6:
            r6.o00O0O()
            boolean r3 = r6.Oooo0oO()
            if (r3 == 0) goto L_0x048f
            if (r8 == 0) goto L_0x02d6
            oOOO0O0O.o000000o.OyIbF7L6XB r3 = oOOO0O0O.o000000o.OyIbF7L6XB.o0000OO0
        L_0x02d3:
            r8 = 16
            goto L_0x02d9
        L_0x02d6:
            r3 = r22
            goto L_0x02d3
        L_0x02d9:
            r22 = r5 & 16
            if (r22 == 0) goto L_0x0359
            androidx.compose.material.BackdropValue r8 = androidx.compose.material.BackdropValue.Concealed
            java.lang.String r11 = "initialValue"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r8, r11)
            r11 = -862178912(0xffffffffcc9c31a0, float:-8.189056E7)
            r6.o0ooOO0(r11)
            oOOO0O0O.Ooooo00.OooOoO r11 = oOOO0O0O.o00Ooo.C2598OooooOo.HISPj7KHQ7()
            androidx.compose.material.BackdropScaffoldKt$rememberBackdropScaffoldState$1 r10 = androidx.compose.material.BackdropScaffoldKt$rememberBackdropScaffoldState$1.INSTANCE
            r22 = r3
            r3 = -492369756(0xffffffffe2a708a4, float:-1.5406144E21)
            r6.o0ooOO0(r3)
            java.lang.Object r3 = r6.OooooOo()
            r53 = r14
            java.lang.Object r14 = oOOO0O0O.o00oO0o.C3058R7N8DF4OVS.HISPj7KHQ7()
            if (r3 != r14) goto L_0x030c
            androidx.compose.material.Oooo0o0 r3 = new androidx.compose.material.Oooo0o0
            r3.<init>()
            r6.o000000(r3)
        L_0x030c:
            r14 = 0
            r6.OooOo(r14)
            androidx.compose.material.Oooo0o0 r3 = (androidx.compose.material.C0328Oooo0o0) r3
            java.lang.Object[] r41 = new java.lang.Object[]{r11, r10, r3}
            java.lang.String r14 = "animationSpec"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r11, r14)
            java.lang.String r14 = "confirmStateChange"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r10, r14)
            java.lang.String r14 = "snackbarHostState"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r3, r14)
            androidx.compose.material.BackdropScaffoldState$Companion$Saver$1 r14 = androidx.compose.material.BackdropScaffoldState$Companion$Saver$1.INSTANCE
            r54 = r15
            androidx.compose.material.BackdropScaffoldState$Companion$Saver$2 r15 = new androidx.compose.material.BackdropScaffoldState$Companion$Saver$2
            r15.<init>(r11, r10, r3)
            int r42 = androidx.compose.runtime.saveable.cWbN6pumKk.HISPj7KHQ7
            r56 = r12
            com.moloco.sdk.acm.eventprocessing.Wja3o2vx62 r12 = new com.moloco.sdk.acm.eventprocessing.Wja3o2vx62
            r59 = r7
            r7 = 15
            r12.<init>((int) r7, (java.lang.Object) r14, (java.lang.Object) r15)
            androidx.compose.material.BackdropScaffoldKt$rememberBackdropScaffoldState$3 r7 = new androidx.compose.material.BackdropScaffoldKt$rememberBackdropScaffoldState$3
            r7.<init>(r8, r11, r10, r3)
            r45 = 72
            r46 = 4
            r42 = r12
            r43 = r7
            r44 = r6
            java.lang.Object r3 = androidx.compose.runtime.saveable.Wja3o2vx62.Wja3o2vx62(r41, r42, r43, r44, r45, r46)
            oOOO0O0O.o00Ooo.eyd3OXAZgV r3 = (oOOO0O0O.o00Ooo.C2608eyd3OXAZgV) r3
            r7 = 0
            r6.OooOo(r7)
            r7 = -57345(0xffffffffffff1fff, float:NaN)
            r0 = r0 & r7
            goto L_0x0365
        L_0x0359:
            r22 = r3
            r59 = r7
            r56 = r12
            r53 = r14
            r54 = r15
            r3 = r55
        L_0x0365:
            if (r48 == 0) goto L_0x0369
            r18 = r36
        L_0x0369:
            if (r50 == 0) goto L_0x0370
            float r7 = oOOO0O0O.o00Ooo.C2606Wja3o2vx62.eyd3OXAZgV()
            goto L_0x0372
        L_0x0370:
            r7 = r57
        L_0x0372:
            if (r1 == 0) goto L_0x0379
            float r10 = oOOO0O0O.o00Ooo.C2606Wja3o2vx62.Wja3o2vx62()
            goto L_0x037b
        L_0x0379:
            r10 = r23
        L_0x037b:
            if (r2 == 0) goto L_0x0380
            r11 = r36
            goto L_0x0382
        L_0x0380:
            r11 = r69
        L_0x0382:
            if (r13 == 0) goto L_0x0387
        L_0x0384:
            r1 = 1024(0x400, float:1.435E-42)
            goto L_0x038a
        L_0x0387:
            r36 = r58
            goto L_0x0384
        L_0x038a:
            r1 = r1 & r5
            if (r1 == 0) goto L_0x03a0
            oOOO0O0O.o00oO0o.OoooOo0 r1 = androidx.compose.material.OooO0OO.eyd3OXAZgV()
            java.lang.Object r1 = r6.OooOOOO(r1)
            oOOO0O0O.o00Ooo.OooOO0O r1 = (oOOO0O0O.o00Ooo.C2552OooOO0O) r1
            long r1 = r1.SJowARcXwM()
            r4 = r4 & -15
        L_0x039d:
            r8 = 2048(0x800, float:2.87E-42)
            goto L_0x03a3
        L_0x03a0:
            r1 = r39
            goto L_0x039d
        L_0x03a3:
            r8 = r8 & r5
            if (r8 == 0) goto L_0x03ad
            long r12 = androidx.compose.material.OooO0OO.Wja3o2vx62(r1, r6)
            r4 = r4 & -113(0xffffffffffffff8f, float:NaN)
            goto L_0x03af
        L_0x03ad:
            r12 = r28
        L_0x03af:
            r8 = r5 & 4096(0x1000, float:5.74E-42)
            if (r8 == 0) goto L_0x03eb
            int r8 = oOOO0O0O.o00Ooo.C2606Wja3o2vx62.HISPj7KHQ7
            r8 = 1580588700(0x5e35de9c, float:3.27627087E18)
            r6.o0ooOO0(r8)
            oOOO0O0O.o00oO0o.OoooOo0 r8 = androidx.compose.material.C0324Oooo00o.HISPj7KHQ7()
            java.lang.Object r8 = r6.OooOOOO(r8)
            oOOO0O0O.o00Ooo.OoooOoO r8 = (oOOO0O0O.o00Ooo.C2592OoooOoO) r8
            oOOO0O0O.ooOO.HISPj7KHQ7 r39 = r8.HISPj7KHQ7()
            r8 = 16
            float r8 = (float) r8
            oOOO0O0O.ooOO.DxDJysLV5r r14 = new oOOO0O0O.ooOO.DxDJysLV5r
            r14.<init>(r8)
            oOOO0O0O.ooOO.DxDJysLV5r r15 = new oOOO0O0O.ooOO.DxDJysLV5r
            r15.<init>(r8)
            r42 = 0
            r43 = 0
            r44 = 12
            r40 = r14
            r41 = r15
            oOOO0O0O.ooOO.R7N8DF4OVS r8 = oOOO0O0O.ooOO.C3548HISPj7KHQ7.eyd3OXAZgV(r39, r40, r41, r42, r43, r44)
            r14 = 0
            r6.OooOo(r14)
            r4 = r4 & -897(0xfffffffffffffc7f, float:NaN)
            goto L_0x03ed
        L_0x03eb:
            r8 = r27
        L_0x03ed:
            if (r9 == 0) goto L_0x03f5
            float r9 = oOOO0O0O.o00Ooo.C2606Wja3o2vx62.HISPj7KHQ7()
            r38 = r9
        L_0x03f5:
            r9 = 16384(0x4000, float:2.2959E-41)
            r9 = r9 & r5
            if (r9 == 0) goto L_0x040d
            oOOO0O0O.o00oO0o.OoooOo0 r9 = androidx.compose.material.OooO0OO.eyd3OXAZgV()
            java.lang.Object r9 = r6.OooOOOO(r9)
            oOOO0O0O.o00Ooo.OooOO0O r9 = (oOOO0O0O.o00Ooo.C2552OooOO0O) r9
            long r14 = r9.OooO0OO()
            r9 = -57345(0xffffffffffff1fff, float:NaN)
            r4 = r4 & r9
            goto L_0x040f
        L_0x040d:
            r14 = r30
        L_0x040f:
            r9 = r5 & r24
            if (r9 == 0) goto L_0x041d
            long r19 = androidx.compose.material.OooO0OO.Wja3o2vx62(r14, r6)
            r9 = -458753(0xfffffffffff8ffff, float:NaN)
            r4 = r4 & r9
            r32 = r19
        L_0x041d:
            r9 = r5 & r49
            if (r9 == 0) goto L_0x044b
            int r9 = oOOO0O0O.o00Ooo.C2606Wja3o2vx62.HISPj7KHQ7
            r9 = 1806270648(0x6ba980b8, float:4.0983264E26)
            r6.o0ooOO0(r9)
            oOOO0O0O.o00oO0o.OoooOo0 r9 = androidx.compose.material.OooO0OO.eyd3OXAZgV()
            java.lang.Object r9 = r6.OooOOOO(r9)
            oOOO0O0O.o00Ooo.OooOO0O r9 = (oOOO0O0O.o00Ooo.C2552OooOO0O) r9
            r16 = r0
            r19 = r1
            long r0 = r9.OooO0OO()
            r2 = 1058642330(0x3f19999a, float:0.6)
            long r0 = oOOO0O0O.o00000Oo.OooOO0O.OyIbF7L6XB(r0, r2)
            r2 = 0
            r6.OooOo(r2)
            r2 = -3670017(0xffffffffffc7ffff, float:NaN)
            r4 = r4 & r2
            goto L_0x0451
        L_0x044b:
            r16 = r0
            r19 = r1
            r0 = r34
        L_0x0451:
            if (r21 == 0) goto L_0x0476
            androidx.compose.runtime.internal.HISPj7KHQ7 r2 = androidx.compose.material.C0304OooO0o0.HISPj7KHQ7
            r57 = r0
            r55 = r2
            r2 = r3
            r0 = r4
            r3 = r7
            r62 = r8
            r61 = r11
            r7 = r12
            r25 = r16
            r60 = r18
            r39 = r19
            r1 = r22
            r11 = r32
            r4 = r36
        L_0x046d:
            r63 = r38
            r66 = r14
            r15 = r10
            r9 = r66
            goto L_0x04f0
        L_0x0476:
            r57 = r0
            r2 = r3
            r0 = r4
            r3 = r7
            r62 = r8
            r61 = r11
            r7 = r12
            r25 = r16
            r60 = r18
            r39 = r19
            r1 = r22
            r11 = r32
            r4 = r36
            r55 = r37
            goto L_0x046d
        L_0x048f:
            r59 = r7
            r56 = r12
            r53 = r14
            r54 = r15
            r6.o0OoOo0()
            r1 = 16
            r1 = r1 & r5
            if (r1 == 0) goto L_0x04a3
            r1 = -57345(0xffffffffffff1fff, float:NaN)
            r0 = r0 & r1
        L_0x04a3:
            r1 = 1024(0x400, float:1.435E-42)
            r1 = r1 & r5
            if (r1 == 0) goto L_0x04aa
            r4 = r4 & -15
        L_0x04aa:
            r1 = 2048(0x800, float:2.87E-42)
            r1 = r1 & r5
            if (r1 == 0) goto L_0x04b1
            r4 = r4 & -113(0xffffffffffffff8f, float:NaN)
        L_0x04b1:
            r1 = r5 & 4096(0x1000, float:5.74E-42)
            if (r1 == 0) goto L_0x04b7
            r4 = r4 & -897(0xfffffffffffffc7f, float:NaN)
        L_0x04b7:
            r1 = 16384(0x4000, float:2.2959E-41)
            r1 = r1 & r5
            if (r1 == 0) goto L_0x04c0
            r1 = -57345(0xffffffffffff1fff, float:NaN)
            r4 = r4 & r1
        L_0x04c0:
            r1 = r5 & r24
            if (r1 == 0) goto L_0x04c9
            r1 = -458753(0xfffffffffff8ffff, float:NaN)
            r1 = r1 & r4
            r4 = r1
        L_0x04c9:
            r1 = r5 & r49
            if (r1 == 0) goto L_0x04d1
            r1 = -3670017(0xffffffffffc7ffff, float:NaN)
            r4 = r4 & r1
        L_0x04d1:
            r61 = r69
            r25 = r0
            r0 = r4
            r60 = r18
            r1 = r22
            r15 = r23
            r62 = r27
            r7 = r28
            r9 = r30
            r11 = r32
            r63 = r38
            r2 = r55
            r3 = r57
            r4 = r58
            r57 = r34
            r55 = r37
        L_0x04f0:
            r6.OooOoO0()
            oOOO0O0O.o00oO0o.OoooOo0 r13 = androidx.compose.ui.platform.OooO0O0.BsUTWEAMAI()
            java.lang.Object r13 = r6.OooOOOO(r13)
            oOOO0O0O.o000Ooo.Wja3o2vx62 r13 = (oOOO0O0O.o000Ooo.C1491Wja3o2vx62) r13
            float r24 = r13.Oooo(r3)
            oOOO0O0O.o00oO0o.OoooOo0 r13 = androidx.compose.ui.platform.OooO0O0.BsUTWEAMAI()
            java.lang.Object r13 = r6.OooOOOO(r13)
            oOOO0O0O.o000Ooo.Wja3o2vx62 r13 = (oOOO0O0O.o000Ooo.C1491Wja3o2vx62) r13
            float r14 = r13.Oooo(r15)
            androidx.compose.material.BackdropScaffoldKt$BackdropScaffold$backLayer$1 r13 = new androidx.compose.material.BackdropScaffoldKt$BackdropScaffold$backLayer$1
            r69 = r13
            r64 = r47
            r70 = r14
            r14 = r61
            r65 = r15
            r15 = r2
            r16 = r54
            r17 = r53
            r18 = r25
            r13.<init>(r14, r15, r16, r17, r18)
            r13 = 1744778315(0x67ff344b, float:2.4103362E24)
            r14 = r69
            androidx.compose.runtime.internal.HISPj7KHQ7 r18 = oOOO0O0O.o0O0O00.HISPj7KHQ7.Wja3o2vx62(r6, r13, r14)
            java.lang.Float r13 = java.lang.Float.valueOf(r70)
            r14 = 1157296644(0x44faf204, float:2007.563)
            r6.o0ooOO0(r14)
            boolean r13 = r6.OooO0oO(r13)
            java.lang.Object r14 = r6.OooooOo()
            if (r13 != 0) goto L_0x054d
            java.lang.Object r13 = oOOO0O0O.o00oO0o.C3058R7N8DF4OVS.HISPj7KHQ7()
            if (r14 != r13) goto L_0x0549
            goto L_0x054d
        L_0x0549:
            r13 = r70
        L_0x054b:
            r15 = 0
            goto L_0x0558
        L_0x054d:
            androidx.compose.material.BackdropScaffoldKt$BackdropScaffold$calculateBackLayerConstraints$1$1 r14 = new androidx.compose.material.BackdropScaffoldKt$BackdropScaffold$calculateBackLayerConstraints$1$1
            r13 = r70
            r14.<init>(r13)
            r6.o000000(r14)
            goto L_0x054b
        L_0x0558:
            r6.OooOo(r15)
            r19 = r14
            kotlin.jvm.functions.Function1 r19 = (kotlin.jvm.functions.Function1) r19
            androidx.compose.material.BackdropScaffoldKt$BackdropScaffold$1 r14 = new androidx.compose.material.BackdropScaffoldKt$BackdropScaffold$1
            r16 = r14
            r17 = r1
            r20 = r13
            r21 = r4
            r22 = r60
            r23 = r2
            r26 = r62
            r27 = r9
            r29 = r11
            r31 = r63
            r32 = r0
            r33 = r65
            r34 = r3
            r35 = r64
            r36 = r57
            r38 = r55
            r16.<init>(r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r29, r31, r32, r33, r34, r35, r36, r38)
            r13 = -1049909631(0xffffffffc16ba681, float:-14.72815)
            androidx.compose.runtime.internal.HISPj7KHQ7 r49 = oOOO0O0O.o0O0O00.HISPj7KHQ7.Wja3o2vx62(r6, r13, r14)
            int r0 = r0 << 6
            r13 = r0 & 896(0x380, float:1.256E-42)
            r13 = r13 | r51
            r0 = r0 & 7168(0x1c00, float:1.0045E-41)
            r51 = r13 | r0
            r42 = 0
            r52 = 51
            r41 = 0
            r47 = 0
            r48 = 0
            r43 = r39
            r45 = r7
            r50 = r6
            androidx.compose.material.DxDJysLV5r.BsUTWEAMAI(r41, r42, r43, r45, r47, r48, r49, r50, r51, r52)
            r18 = r2
            r20 = r3
            r23 = r4
            r26 = r7
            r30 = r9
            r32 = r11
            r24 = r39
            r36 = r55
            r34 = r57
            r19 = r60
            r22 = r61
            r28 = r62
            r29 = r63
            r21 = r65
        L_0x05c4:
            androidx.compose.runtime.OooO0Oo r0 = r6.OooOoo0()
            if (r0 != 0) goto L_0x05cb
            goto L_0x05e0
        L_0x05cb:
            androidx.compose.material.BackdropScaffoldKt$BackdropScaffold$2 r1 = new androidx.compose.material.BackdropScaffoldKt$BackdropScaffold$2
            r13 = r1
            r14 = r54
            r15 = r53
            r16 = r64
            r37 = r59
            r38 = r56
            r39 = r5
            r13.<init>(r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r26, r28, r29, r30, r32, r34, r36, r37, r38, r39)
            r0.OooOoO0(r1)
        L_0x05e0:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material.BackdropScaffoldKt$BackdropScaffold$2.invoke(oOOO0O0O.o00oO0o.cWbN6pumKk, int):void");
    }
}
