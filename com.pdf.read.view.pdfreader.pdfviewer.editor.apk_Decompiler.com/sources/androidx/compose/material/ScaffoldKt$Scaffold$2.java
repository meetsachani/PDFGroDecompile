package androidx.compose.material;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.OooooOo.C0947OooO;
import oOOO0O0O.OooooOo.C0971OooOoO;
import oOOO0O0O.o000000o.OooO0O0;
import oOOO0O0O.o00000Oo.C1113Oooo0o;
import oOOO0O0O.o00Ooo.C2590OoooOOo;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;

final class ScaffoldKt$Scaffold$2 extends Lambda implements Function2<C3061cWbN6pumKk, Integer, Unit> {
    final /* synthetic */ int $$changed;
    final /* synthetic */ int $$changed1;
    final /* synthetic */ int $$default;
    final /* synthetic */ long $backgroundColor;
    final /* synthetic */ Function2<C3061cWbN6pumKk, Integer, Unit> $bottomBar;
    final /* synthetic */ Function3<C0971OooOoO, C3061cWbN6pumKk, Integer, Unit> $content;
    final /* synthetic */ long $contentColor;
    final /* synthetic */ long $drawerBackgroundColor;
    final /* synthetic */ Function3<C0947OooO, C3061cWbN6pumKk, Integer, Unit> $drawerContent;
    final /* synthetic */ long $drawerContentColor;
    final /* synthetic */ float $drawerElevation;
    final /* synthetic */ boolean $drawerGesturesEnabled;
    final /* synthetic */ long $drawerScrimColor;
    final /* synthetic */ C1113Oooo0o $drawerShape;
    final /* synthetic */ Function2<C3061cWbN6pumKk, Integer, Unit> $floatingActionButton;
    final /* synthetic */ int $floatingActionButtonPosition;
    final /* synthetic */ boolean $isFloatingActionButtonDocked;
    final /* synthetic */ OooO0O0 $modifier;
    final /* synthetic */ C2590OoooOOo $scaffoldState;
    final /* synthetic */ Function3<C0328Oooo0o0, C3061cWbN6pumKk, Integer, Unit> $snackbarHost;
    final /* synthetic */ Function2<C3061cWbN6pumKk, Integer, Unit> $topBar;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ScaffoldKt$Scaffold$2(OooO0O0 oooO0O0, C2590OoooOOo ooooOOo, Function2<? super C3061cWbN6pumKk, ? super Integer, Unit> function2, Function2<? super C3061cWbN6pumKk, ? super Integer, Unit> function22, Function3<? super C0328Oooo0o0, ? super C3061cWbN6pumKk, ? super Integer, Unit> function3, Function2<? super C3061cWbN6pumKk, ? super Integer, Unit> function23, int i, boolean z, Function3<? super C0947OooO, ? super C3061cWbN6pumKk, ? super Integer, Unit> function32, boolean z2, C1113Oooo0o oooo0o, float f, long j, long j2, long j3, long j4, long j5, Function3<? super C0971OooOoO, ? super C3061cWbN6pumKk, ? super Integer, Unit> function33, int i2, int i3, int i4) {
        super(2);
        this.$modifier = oooO0O0;
        this.$scaffoldState = ooooOOo;
        this.$topBar = function2;
        this.$bottomBar = function22;
        this.$snackbarHost = function3;
        this.$floatingActionButton = function23;
        this.$floatingActionButtonPosition = i;
        this.$isFloatingActionButtonDocked = z;
        this.$drawerContent = function32;
        this.$drawerGesturesEnabled = z2;
        this.$drawerShape = oooo0o;
        this.$drawerElevation = f;
        this.$drawerBackgroundColor = j;
        this.$drawerContentColor = j2;
        this.$drawerScrimColor = j3;
        this.$backgroundColor = j4;
        this.$contentColor = j5;
        this.$content = function33;
        this.$$changed = i2;
        this.$$changed1 = i3;
        this.$$default = i4;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((C3061cWbN6pumKk) obj, ((Number) obj2).intValue());
        return Unit.INSTANCE;
    }

    /* JADX WARNING: Removed duplicated region for block: B:106:0x018c  */
    /* JADX WARNING: Removed duplicated region for block: B:113:0x01a6  */
    /* JADX WARNING: Removed duplicated region for block: B:116:0x01b2  */
    /* JADX WARNING: Removed duplicated region for block: B:117:0x01b5  */
    /* JADX WARNING: Removed duplicated region for block: B:125:0x01cc  */
    /* JADX WARNING: Removed duplicated region for block: B:133:0x01e6  */
    /* JADX WARNING: Removed duplicated region for block: B:136:0x01ec  */
    /* JADX WARNING: Removed duplicated region for block: B:144:0x0204  */
    /* JADX WARNING: Removed duplicated region for block: B:147:0x020c  */
    /* JADX WARNING: Removed duplicated region for block: B:155:0x0224  */
    /* JADX WARNING: Removed duplicated region for block: B:158:0x022d  */
    /* JADX WARNING: Removed duplicated region for block: B:165:0x0243  */
    /* JADX WARNING: Removed duplicated region for block: B:168:0x024b  */
    /* JADX WARNING: Removed duplicated region for block: B:174:0x025e  */
    /* JADX WARNING: Removed duplicated region for block: B:177:0x0266  */
    /* JADX WARNING: Removed duplicated region for block: B:178:0x026d  */
    /* JADX WARNING: Removed duplicated region for block: B:190:0x029a  */
    /* JADX WARNING: Removed duplicated region for block: B:192:0x02c3  */
    /* JADX WARNING: Removed duplicated region for block: B:284:0x0517  */
    /* JADX WARNING: Removed duplicated region for block: B:286:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:64:0x0113  */
    /* JADX WARNING: Removed duplicated region for block: B:67:0x011c  */
    /* JADX WARNING: Removed duplicated region for block: B:75:0x0138  */
    /* JADX WARNING: Removed duplicated region for block: B:77:0x013f  */
    /* JADX WARNING: Removed duplicated region for block: B:86:0x0157  */
    /* JADX WARNING: Removed duplicated region for block: B:88:0x015c  */
    /* JADX WARNING: Removed duplicated region for block: B:96:0x0172  */
    /* JADX WARNING: Removed duplicated region for block: B:97:0x0175  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void invoke(oOOO0O0O.o00oO0o.C3061cWbN6pumKk r64, int r65) {
        /*
            r63 = this;
            r0 = r63
            oOOO0O0O.o000000o.OooO0O0 r12 = r0.$modifier
            oOOO0O0O.o00Ooo.OoooOOo r13 = r0.$scaffoldState
            kotlin.jvm.functions.Function2<oOOO0O0O.o00oO0o.cWbN6pumKk, java.lang.Integer, kotlin.Unit> r14 = r0.$topBar
            kotlin.jvm.functions.Function2<oOOO0O0O.o00oO0o.cWbN6pumKk, java.lang.Integer, kotlin.Unit> r15 = r0.$bottomBar
            kotlin.jvm.functions.Function3<androidx.compose.material.Oooo0o0, oOOO0O0O.o00oO0o.cWbN6pumKk, java.lang.Integer, kotlin.Unit> r1 = r0.$snackbarHost
            kotlin.jvm.functions.Function2<oOOO0O0O.o00oO0o.cWbN6pumKk, java.lang.Integer, kotlin.Unit> r8 = r0.$floatingActionButton
            int r9 = r0.$floatingActionButtonPosition
            boolean r2 = r0.$isFloatingActionButtonDocked
            kotlin.jvm.functions.Function3<oOOO0O0O.OooooOo.OooO, oOOO0O0O.o00oO0o.cWbN6pumKk, java.lang.Integer, kotlin.Unit> r10 = r0.$drawerContent
            boolean r3 = r0.$drawerGesturesEnabled
            oOOO0O0O.o00000Oo.Oooo0o r4 = r0.$drawerShape
            float r5 = r0.$drawerElevation
            long r6 = r0.$drawerBackgroundColor
            r26 = r12
            long r11 = r0.$drawerContentColor
            r27 = r11
            long r11 = r0.$drawerScrimColor
            r29 = r11
            long r11 = r0.$backgroundColor
            r31 = r11
            long r11 = r0.$contentColor
            r33 = r11
            kotlin.jvm.functions.Function3<oOOO0O0O.OooooOo.OooOoO, oOOO0O0O.o00oO0o.cWbN6pumKk, java.lang.Integer, kotlin.Unit> r11 = r0.$content
            int r12 = r0.$$changed
            r35 = 1
            r36 = r6
            r6 = r12 | 1
            int r7 = r0.$$changed1
            r38 = r5
            int r5 = r0.$$default
            int r39 = androidx.compose.material.Oooo000.HISPj7KHQ7
            java.lang.String r0 = "content"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r11, r0)
            r0 = r64
            androidx.compose.runtime.DxDJysLV5r r0 = (androidx.compose.runtime.DxDJysLV5r) r0
            r56 = r11
            r11 = 1037492569(0x3dd6e159, float:0.104922004)
            r0.o0ooOOo(r11)
            r11 = r5 & 1
            if (r11 == 0) goto L_0x005e
            r12 = r12 | 7
            r62 = r26
            r26 = r12
            r12 = r62
            goto L_0x0076
        L_0x005e:
            r12 = r6 & 14
            if (r12 != 0) goto L_0x0072
            r12 = r26
            boolean r26 = r0.OooO0oO(r12)
            if (r26 == 0) goto L_0x006d
            r26 = 4
            goto L_0x006f
        L_0x006d:
            r26 = 2
        L_0x006f:
            r26 = r6 | r26
            goto L_0x0076
        L_0x0072:
            r12 = r26
            r26 = r6
        L_0x0076:
            r39 = r6 & 112(0x70, float:1.57E-43)
            if (r39 != 0) goto L_0x008d
            r25 = 2
            r39 = r5 & 2
            if (r39 != 0) goto L_0x0089
            boolean r39 = r0.OooO0oO(r13)
            if (r39 == 0) goto L_0x0089
            r39 = 32
            goto L_0x008b
        L_0x0089:
            r39 = 16
        L_0x008b:
            r26 = r26 | r39
        L_0x008d:
            r39 = r12
            r12 = r26
            r24 = 4
            r26 = r5 & 4
            if (r26 == 0) goto L_0x009c
            r12 = r12 | 384(0x180, float:5.38E-43)
            r40 = r13
            goto L_0x00ae
        L_0x009c:
            r40 = r13
            r13 = r6 & 896(0x380, float:1.256E-42)
            if (r13 != 0) goto L_0x00ae
            boolean r13 = r0.OooO0oO(r14)
            if (r13 == 0) goto L_0x00ab
            r13 = 256(0x100, float:3.59E-43)
            goto L_0x00ad
        L_0x00ab:
            r13 = 128(0x80, float:1.794E-43)
        L_0x00ad:
            r12 = r12 | r13
        L_0x00ae:
            r13 = r5 & 8
            if (r13 == 0) goto L_0x00b9
            r12 = r12 | 3072(0xc00, float:4.305E-42)
            r41 = r14
        L_0x00b6:
            r14 = 16
            goto L_0x00cc
        L_0x00b9:
            r41 = r14
            r14 = r6 & 7168(0x1c00, float:1.0045E-41)
            if (r14 != 0) goto L_0x00b6
            boolean r14 = r0.OooO0oO(r15)
            if (r14 == 0) goto L_0x00c8
            r14 = 2048(0x800, float:2.87E-42)
            goto L_0x00ca
        L_0x00c8:
            r14 = 1024(0x400, float:1.435E-42)
        L_0x00ca:
            r12 = r12 | r14
            goto L_0x00b6
        L_0x00cc:
            r23 = r5 & 16
            r48 = 57344(0xe000, float:8.0356E-41)
            if (r23 == 0) goto L_0x00d8
            r12 = r12 | 24576(0x6000, float:3.4438E-41)
        L_0x00d5:
            r22 = 32
            goto L_0x00ea
        L_0x00d8:
            r42 = r6 & r48
            if (r42 != 0) goto L_0x00d5
            boolean r42 = r0.OooO0oO(r1)
            if (r42 == 0) goto L_0x00e5
            r42 = 16384(0x4000, float:2.2959E-41)
            goto L_0x00e7
        L_0x00e5:
            r42 = 8192(0x2000, float:1.14794E-41)
        L_0x00e7:
            r12 = r12 | r42
            goto L_0x00d5
        L_0x00ea:
            r42 = r5 & 32
            r43 = 131072(0x20000, float:1.83671E-40)
            r49 = 458752(0x70000, float:6.42848E-40)
            r44 = 65536(0x10000, float:9.18355E-41)
            if (r42 == 0) goto L_0x00f9
            r45 = 196608(0x30000, float:2.75506E-40)
        L_0x00f6:
            r12 = r12 | r45
            goto L_0x0109
        L_0x00f9:
            r45 = r6 & r49
            if (r45 != 0) goto L_0x0109
            boolean r45 = r0.OooO0oO(r8)
            if (r45 == 0) goto L_0x0106
            r45 = r43
            goto L_0x00f6
        L_0x0106:
            r45 = r44
            goto L_0x00f6
        L_0x0109:
            r45 = r5 & 64
            r46 = 524288(0x80000, float:7.34684E-40)
            r47 = 1048576(0x100000, float:1.469368E-39)
            r50 = 3670016(0x380000, float:5.142788E-39)
            if (r45 == 0) goto L_0x011c
            r51 = 1572864(0x180000, float:2.204052E-39)
        L_0x0115:
            r12 = r12 | r51
        L_0x0117:
            r21 = r1
            r14 = 128(0x80, float:1.794E-43)
            goto L_0x012c
        L_0x011c:
            r51 = r6 & r50
            if (r51 != 0) goto L_0x0117
            boolean r51 = r0.OooO0o0(r9)
            if (r51 == 0) goto L_0x0129
            r51 = r47
            goto L_0x0115
        L_0x0129:
            r51 = r46
            goto L_0x0115
        L_0x012c:
            r1 = r5 & 128(0x80, float:1.794E-43)
            r51 = 4194304(0x400000, float:5.877472E-39)
            r52 = 8388608(0x800000, float:1.17549435E-38)
            r53 = 12582912(0xc00000, float:1.7632415E-38)
            r54 = 29360128(0x1c00000, float:7.052966E-38)
            if (r1 == 0) goto L_0x013f
            r12 = r12 | r53
        L_0x013a:
            r55 = r2
            r14 = 256(0x100, float:3.59E-43)
            goto L_0x0151
        L_0x013f:
            r55 = r6 & r54
            if (r55 != 0) goto L_0x013a
            boolean r55 = r0.OooO0oo(r2)
            if (r55 == 0) goto L_0x014c
            r55 = r52
            goto L_0x014e
        L_0x014c:
            r55 = r51
        L_0x014e:
            r12 = r12 | r55
            goto L_0x013a
        L_0x0151:
            r2 = r5 & 256(0x100, float:3.59E-43)
            r57 = 234881024(0xe000000, float:1.5777218E-30)
            if (r2 == 0) goto L_0x015c
            r58 = 100663296(0x6000000, float:2.4074124E-35)
        L_0x0159:
            r12 = r12 | r58
            goto L_0x016c
        L_0x015c:
            r58 = r6 & r57
            if (r58 != 0) goto L_0x016c
            boolean r58 = r0.OooO0oO(r10)
            if (r58 == 0) goto L_0x0169
            r58 = 67108864(0x4000000, float:1.5046328E-36)
            goto L_0x0159
        L_0x0169:
            r58 = 33554432(0x2000000, float:9.403955E-38)
            goto L_0x0159
        L_0x016c:
            r14 = r5 & 512(0x200, float:7.175E-43)
            r59 = 805306368(0x30000000, float:4.656613E-10)
            if (r14 == 0) goto L_0x0175
            r12 = r12 | r59
            goto L_0x0188
        L_0x0175:
            r60 = 1879048192(0x70000000, float:1.58456325E29)
            r60 = r6 & r60
            if (r60 != 0) goto L_0x0188
            boolean r60 = r0.OooO0oo(r3)
            if (r60 == 0) goto L_0x0184
            r60 = 536870912(0x20000000, float:1.0842022E-19)
            goto L_0x0186
        L_0x0184:
            r60 = 268435456(0x10000000, float:2.5243549E-29)
        L_0x0186:
            r12 = r12 | r60
        L_0x0188:
            r60 = r7 & 14
            if (r60 != 0) goto L_0x01a6
            r60 = r3
            r61 = r8
            r3 = 1024(0x400, float:1.435E-42)
            r8 = r5 & 1024(0x400, float:1.435E-42)
            if (r8 != 0) goto L_0x019d
            boolean r3 = r0.OooO0oO(r4)
            if (r3 == 0) goto L_0x019d
            goto L_0x019f
        L_0x019d:
            r24 = 2
        L_0x019f:
            r3 = r7 | r24
            r18 = r4
        L_0x01a3:
            r8 = 2048(0x800, float:2.87E-42)
            goto L_0x01ae
        L_0x01a6:
            r60 = r3
            r61 = r8
            r18 = r4
            r3 = r7
            goto L_0x01a3
        L_0x01ae:
            r4 = r5 & 2048(0x800, float:2.87E-42)
            if (r4 == 0) goto L_0x01b5
            r3 = r3 | 48
            goto L_0x01c8
        L_0x01b5:
            r24 = r7 & 112(0x70, float:1.57E-43)
            if (r24 != 0) goto L_0x01c8
            r8 = r38
            boolean r38 = r0.OooO0Oo(r8)
            if (r38 == 0) goto L_0x01c2
            goto L_0x01c4
        L_0x01c2:
            r22 = 16
        L_0x01c4:
            r3 = r3 | r22
            r38 = r8
        L_0x01c8:
            r8 = r7 & 896(0x380, float:1.256E-42)
            if (r8 != 0) goto L_0x01e6
            r8 = r5 & 4096(0x1000, float:5.74E-42)
            r22 = r9
            if (r8 != 0) goto L_0x01dd
            r8 = r36
            boolean r36 = r0.OooO0o(r8)
            if (r36 == 0) goto L_0x01df
            r20 = 256(0x100, float:3.59E-43)
            goto L_0x01e1
        L_0x01dd:
            r8 = r36
        L_0x01df:
            r20 = 128(0x80, float:1.794E-43)
        L_0x01e1:
            r3 = r3 | r20
            r36 = r8
            goto L_0x01e8
        L_0x01e6:
            r22 = r9
        L_0x01e8:
            r8 = r7 & 7168(0x1c00, float:1.0045E-41)
            if (r8 != 0) goto L_0x0204
            r8 = 8192(0x2000, float:1.14794E-41)
            r9 = r5 & 8192(0x2000, float:1.14794E-41)
            if (r9 != 0) goto L_0x01fd
            r8 = r27
            boolean r20 = r0.OooO0o(r8)
            if (r20 == 0) goto L_0x01ff
            r24 = 2048(0x800, float:2.87E-42)
            goto L_0x0201
        L_0x01fd:
            r8 = r27
        L_0x01ff:
            r24 = 1024(0x400, float:1.435E-42)
        L_0x0201:
            r3 = r3 | r24
            goto L_0x0206
        L_0x0204:
            r8 = r27
        L_0x0206:
            r20 = r7 & r48
            r27 = r8
            if (r20 != 0) goto L_0x0224
            r8 = 16384(0x4000, float:2.2959E-41)
            r9 = r5 & 16384(0x4000, float:2.2959E-41)
            if (r9 != 0) goto L_0x021d
            r8 = r29
            boolean r20 = r0.OooO0o(r8)
            if (r20 == 0) goto L_0x021f
            r20 = 16384(0x4000, float:2.2959E-41)
            goto L_0x0221
        L_0x021d:
            r8 = r29
        L_0x021f:
            r20 = 8192(0x2000, float:1.14794E-41)
        L_0x0221:
            r3 = r3 | r20
            goto L_0x0226
        L_0x0224:
            r8 = r29
        L_0x0226:
            r20 = r7 & r49
            r24 = 32768(0x8000, float:4.5918E-41)
            if (r20 != 0) goto L_0x0243
            r20 = r5 & r24
            r29 = r8
            r8 = r31
            if (r20 != 0) goto L_0x023e
            boolean r20 = r0.OooO0o(r8)
            if (r20 == 0) goto L_0x023e
            r20 = r43
            goto L_0x0240
        L_0x023e:
            r20 = r44
        L_0x0240:
            r3 = r3 | r20
            goto L_0x0247
        L_0x0243:
            r29 = r8
            r8 = r31
        L_0x0247:
            r20 = r7 & r50
            if (r20 != 0) goto L_0x025e
            r20 = r5 & r44
            r31 = r8
            r8 = r33
            if (r20 != 0) goto L_0x025b
            boolean r20 = r0.OooO0o(r8)
            if (r20 == 0) goto L_0x025b
            r46 = r47
        L_0x025b:
            r3 = r3 | r46
            goto L_0x0262
        L_0x025e:
            r31 = r8
            r8 = r33
        L_0x0262:
            r20 = r5 & r43
            if (r20 == 0) goto L_0x026d
            r3 = r3 | r53
            r33 = r8
            r8 = r56
            goto L_0x027f
        L_0x026d:
            r20 = r7 & r54
            r33 = r8
            r8 = r56
            if (r20 != 0) goto L_0x027f
            boolean r9 = r0.OooO0oO(r8)
            if (r9 == 0) goto L_0x027d
            r51 = r52
        L_0x027d:
            r3 = r3 | r51
        L_0x027f:
            r9 = 1533916891(0x5b6db6db, float:6.6910621E16)
            r9 = r9 & r12
            r20 = r10
            r10 = 306783378(0x12492492, float:6.3469493E-28)
            if (r9 != r10) goto L_0x02c3
            r9 = 23967451(0x16db6db, float:4.3661218E-38)
            r9 = r9 & r3
            r10 = 4793490(0x492492, float:6.71711E-39)
            if (r9 != r10) goto L_0x02c3
            boolean r9 = r0.OoooO0()
            if (r9 != 0) goto L_0x029a
            goto L_0x02c3
        L_0x029a:
            r0.o0OoOo0()
            r24 = r5
            r44 = r18
            r42 = r20
            r48 = r27
            r50 = r29
            r52 = r31
            r46 = r36
            r45 = r38
            r35 = r40
            r36 = r41
            r41 = r55
            r43 = r60
            r37 = r15
            r38 = r21
            r40 = r22
            r54 = r33
            r34 = r39
        L_0x02bf:
            r39 = r61
            goto L_0x0510
        L_0x02c3:
            r0.o00O0O()
            boolean r9 = r0.Oooo0oO()
            if (r9 == 0) goto L_0x03fe
            if (r11 == 0) goto L_0x02d2
            oOOO0O0O.o000000o.OyIbF7L6XB r9 = oOOO0O0O.o000000o.OyIbF7L6XB.o0000OO0
            r39 = r9
        L_0x02d2:
            r9 = 2
            r9 = r9 & r5
            if (r9 == 0) goto L_0x0328
            r9 = 1569641925(0x5d8ed5c5, float:1.28654364E18)
            r0.o0ooOO0(r9)
            androidx.compose.material.DrawerValue r9 = androidx.compose.material.DrawerValue.Closed
            oOOO0O0O.o00Ooo.OooOoO0 r9 = androidx.compose.material.C0308OooOOOo.cWbN6pumKk(r9, r0)
            r11 = -492369756(0xffffffffe2a708a4, float:-1.5406144E21)
            r0.o0ooOO0(r11)
            java.lang.Object r11 = r0.OooooOo()
            java.lang.Object r10 = oOOO0O0O.o00oO0o.C3058R7N8DF4OVS.HISPj7KHQ7()
            if (r11 != r10) goto L_0x02fa
            androidx.compose.material.Oooo0o0 r11 = new androidx.compose.material.Oooo0o0
            r11.<init>()
            r0.o000000(r11)
        L_0x02fa:
            r10 = 0
            r0.OooOo(r10)
            androidx.compose.material.Oooo0o0 r11 = (androidx.compose.material.C0328Oooo0o0) r11
            r10 = -492369756(0xffffffffe2a708a4, float:-1.5406144E21)
            r0.o0ooOO0(r10)
            java.lang.Object r10 = r0.OooooOo()
            r43 = r15
            java.lang.Object r15 = oOOO0O0O.o00oO0o.C3058R7N8DF4OVS.HISPj7KHQ7()
            if (r10 != r15) goto L_0x031a
            oOOO0O0O.o00Ooo.OoooOOo r10 = new oOOO0O0O.o00Ooo.OoooOOo
            r10.<init>(r9, r11)
            r0.o000000(r10)
        L_0x031a:
            r9 = 0
            r0.OooOo(r9)
            oOOO0O0O.o00Ooo.OoooOOo r10 = (oOOO0O0O.o00Ooo.C2590OoooOOo) r10
            r0.OooOo(r9)
            r12 = r12 & -113(0xffffffffffffff8f, float:NaN)
            r40 = r10
            goto L_0x032a
        L_0x0328:
            r43 = r15
        L_0x032a:
            if (r26 == 0) goto L_0x032f
            androidx.compose.runtime.internal.HISPj7KHQ7 r9 = androidx.compose.material.C0305OooO0oO.HISPj7KHQ7
            goto L_0x0331
        L_0x032f:
            r9 = r41
        L_0x0331:
            if (r13 == 0) goto L_0x0336
            androidx.compose.runtime.internal.HISPj7KHQ7 r15 = androidx.compose.material.C0305OooO0oO.Wja3o2vx62
            goto L_0x0338
        L_0x0336:
            r15 = r43
        L_0x0338:
            if (r23 == 0) goto L_0x033e
            androidx.compose.runtime.internal.HISPj7KHQ7 r10 = androidx.compose.material.C0305OooO0oO.eyd3OXAZgV
            r21 = r10
        L_0x033e:
            if (r42 == 0) goto L_0x0344
            androidx.compose.runtime.internal.HISPj7KHQ7 r10 = androidx.compose.material.C0305OooO0oO.DxDJysLV5r
            r61 = r10
        L_0x0344:
            if (r45 == 0) goto L_0x034c
            int r10 = oOOO0O0O.o00Ooo.C2576Oooo00O.End
            r22 = r10
        L_0x034c:
            if (r1 == 0) goto L_0x0350
            r55 = 0
        L_0x0350:
            if (r2 == 0) goto L_0x0354
            r10 = 0
            goto L_0x0356
        L_0x0354:
            r10 = r20
        L_0x0356:
            if (r14 == 0) goto L_0x035b
        L_0x0358:
            r1 = 1024(0x400, float:1.435E-42)
            goto L_0x035e
        L_0x035b:
            r35 = r60
            goto L_0x0358
        L_0x035e:
            r1 = r1 & r5
            if (r1 == 0) goto L_0x0372
            oOOO0O0O.o00oO0o.OoooOo0 r1 = androidx.compose.material.C0324Oooo00o.HISPj7KHQ7()
            java.lang.Object r1 = r0.OooOOOO(r1)
            oOOO0O0O.o00Ooo.OoooOoO r1 = (oOOO0O0O.o00Ooo.C2592OoooOoO) r1
            oOOO0O0O.ooOO.HISPj7KHQ7 r1 = r1.HISPj7KHQ7()
            r3 = r3 & -15
            goto L_0x0374
        L_0x0372:
            r1 = r18
        L_0x0374:
            if (r4 == 0) goto L_0x037b
            float r2 = oOOO0O0O.o00Ooo.C2561OooOo.HISPj7KHQ7()
            goto L_0x037d
        L_0x037b:
            r2 = r38
        L_0x037d:
            r4 = r5 & 4096(0x1000, float:5.74E-42)
            if (r4 == 0) goto L_0x0394
            oOOO0O0O.o00oO0o.OoooOo0 r4 = androidx.compose.material.OooO0OO.eyd3OXAZgV()
            java.lang.Object r4 = r0.OooOOOO(r4)
            oOOO0O0O.o00Ooo.OooOO0O r4 = (oOOO0O0O.o00Ooo.C2552OooOO0O) r4
            long r13 = r4.OooO0OO()
            r3 = r3 & -897(0xfffffffffffffc7f, float:NaN)
        L_0x0391:
            r4 = 8192(0x2000, float:1.14794E-41)
            goto L_0x0397
        L_0x0394:
            r13 = r36
            goto L_0x0391
        L_0x0397:
            r4 = r4 & r5
            if (r4 == 0) goto L_0x03a3
            long r17 = androidx.compose.material.OooO0OO.Wja3o2vx62(r13, r0)
            r3 = r3 & -7169(0xffffffffffffe3ff, float:NaN)
        L_0x03a0:
            r4 = 16384(0x4000, float:2.2959E-41)
            goto L_0x03a6
        L_0x03a3:
            r17 = r27
            goto L_0x03a0
        L_0x03a6:
            r4 = r4 & r5
            if (r4 == 0) goto L_0x03b3
            long r19 = oOOO0O0O.o00Ooo.C2561OooOo.Wja3o2vx62(r0)
            r4 = -57345(0xffffffffffff1fff, float:NaN)
            r3 = r3 & r4
            r29 = r19
        L_0x03b3:
            r4 = r5 & r24
            if (r4 == 0) goto L_0x03d0
            oOOO0O0O.o00oO0o.OoooOo0 r4 = androidx.compose.material.OooO0OO.eyd3OXAZgV()
            java.lang.Object r4 = r0.OooOOOO(r4)
            oOOO0O0O.o00Ooo.OooOO0O r4 = (oOOO0O0O.o00Ooo.C2552OooOO0O) r4
            long r19 = r4.HISPj7KHQ7()
            r4 = -458753(0xfffffffffff8ffff, float:NaN)
            r3 = r3 & r4
            r64 = r1
            r65 = r2
            r1 = r19
            goto L_0x03d6
        L_0x03d0:
            r64 = r1
            r65 = r2
            r1 = r31
        L_0x03d6:
            r4 = r5 & r44
            if (r4 == 0) goto L_0x03f7
            long r19 = androidx.compose.material.OooO0OO.Wja3o2vx62(r1, r0)
            r4 = -3670017(0xffffffffffc7ffff, float:NaN)
            r3 = r3 & r4
            r4 = r64
            r23 = r15
        L_0x03e6:
            r60 = r35
            r64 = r39
            r16 = r40
            r15 = r12
            r11 = r1
            r1 = r21
            r2 = r55
            r21 = r9
            r9 = r65
            goto L_0x0452
        L_0x03f7:
            r4 = r64
            r23 = r15
            r19 = r33
            goto L_0x03e6
        L_0x03fe:
            r43 = r15
            r0.o0OoOo0()
            r1 = 2
            r1 = r1 & r5
            if (r1 == 0) goto L_0x0409
            r12 = r12 & -113(0xffffffffffffff8f, float:NaN)
        L_0x0409:
            r1 = 1024(0x400, float:1.435E-42)
            r1 = r1 & r5
            if (r1 == 0) goto L_0x0410
            r3 = r3 & -15
        L_0x0410:
            r1 = r5 & 4096(0x1000, float:5.74E-42)
            if (r1 == 0) goto L_0x0416
            r3 = r3 & -897(0xfffffffffffffc7f, float:NaN)
        L_0x0416:
            r1 = 8192(0x2000, float:1.14794E-41)
            r1 = r1 & r5
            if (r1 == 0) goto L_0x041d
            r3 = r3 & -7169(0xffffffffffffe3ff, float:NaN)
        L_0x041d:
            r1 = 16384(0x4000, float:2.2959E-41)
            r1 = r1 & r5
            if (r1 == 0) goto L_0x0426
            r1 = -57345(0xffffffffffff1fff, float:NaN)
            r3 = r3 & r1
        L_0x0426:
            r1 = r5 & r24
            if (r1 == 0) goto L_0x042f
            r1 = -458753(0xfffffffffff8ffff, float:NaN)
            r1 = r1 & r3
            r3 = r1
        L_0x042f:
            r1 = r5 & r44
            if (r1 == 0) goto L_0x0437
            r1 = -3670017(0xffffffffffc7ffff, float:NaN)
            r3 = r3 & r1
        L_0x0437:
            r15 = r12
            r4 = r18
            r10 = r20
            r1 = r21
            r17 = r27
            r11 = r31
            r19 = r33
            r13 = r36
            r9 = r38
            r64 = r39
            r16 = r40
            r21 = r41
            r23 = r43
            r2 = r55
        L_0x0452:
            r0.OooOoO0()
            r24 = r5
            androidx.compose.material.ScaffoldKt$Scaffold$child$1 r5 = new androidx.compose.material.ScaffoldKt$Scaffold$child$1
            r33 = r5
            r34 = r11
            r36 = r19
            r38 = r3
            r39 = r2
            r40 = r22
            r41 = r21
            r42 = r8
            r43 = r61
            r44 = r23
            r45 = r15
            r46 = r1
            r47 = r16
            r33.<init>(r34, r36, r38, r39, r40, r41, r42, r43, r44, r45, r46, r47)
            r65 = r1
            r1 = 1823402604(0x6caeea6c, float:1.691681E27)
            androidx.compose.runtime.internal.HISPj7KHQ7 r1 = oOOO0O0O.o0O0O00.HISPj7KHQ7.Wja3o2vx62(r0, r1, r5)
            if (r10 == 0) goto L_0x04d7
            r5 = -1013848234(0xffffffffc391e756, float:-291.8073)
            r0.o0ooOO0(r5)
            oOOO0O0O.o00Ooo.OooOoO0 r41 = r16.HISPj7KHQ7()
            androidx.compose.material.ScaffoldKt$Scaffold$1 r5 = new androidx.compose.material.ScaffoldKt$Scaffold$1
            r5.<init>(r1)
            r1 = 100842932(0x602bdb4, float:2.4589654E-35)
            androidx.compose.runtime.internal.HISPj7KHQ7 r51 = oOOO0O0O.o0O0O00.HISPj7KHQ7.Wja3o2vx62(r0, r1, r5)
            int r1 = r15 >> 24
            r1 = r1 & 14
            r1 = r1 | r59
            int r5 = r15 << 3
            r5 = r5 & 112(0x70, float:1.57E-43)
            r1 = r1 | r5
            int r5 = r15 >> 18
            r5 = r5 & 7168(0x1c00, float:1.0045E-41)
            r1 = r1 | r5
            int r3 = r3 << 12
            r5 = r3 & r48
            r1 = r1 | r5
            r5 = r3 & r49
            r1 = r1 | r5
            r5 = r3 & r50
            r1 = r1 | r5
            r5 = r3 & r54
            r1 = r1 | r5
            r3 = r3 & r57
            r53 = r1 | r3
            r54 = 0
            r39 = r10
            r40 = r64
            r42 = r60
            r43 = r4
            r44 = r9
            r45 = r13
            r47 = r17
            r49 = r29
            r52 = r0
            androidx.compose.material.C0308OooOOOo.HISPj7KHQ7(r39, r40, r41, r42, r43, r44, r45, r47, r49, r51, r52, r53, r54)
            r3 = 0
            r0.OooOo(r3)
            r15 = r64
            goto L_0x04ee
        L_0x04d7:
            r3 = 0
            r5 = -1013847725(0xffffffffc391e953, float:-291.82285)
            r0.o0ooOO0(r5)
            r5 = r15 & 14
            r5 = r5 | 48
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            r15 = r64
            r1.invoke(r15, r0, r5)
            r0.OooOo(r3)
        L_0x04ee:
            r38 = r65
            r41 = r2
            r44 = r4
            r45 = r9
            r42 = r10
            r52 = r11
            r46 = r13
            r34 = r15
            r35 = r16
            r48 = r17
            r54 = r19
            r36 = r21
            r40 = r22
            r37 = r23
            r50 = r29
            r43 = r60
            goto L_0x02bf
        L_0x0510:
            androidx.compose.runtime.OooO0Oo r0 = r0.OooOoo0()
            if (r0 != 0) goto L_0x0517
            goto L_0x0529
        L_0x0517:
            androidx.compose.material.ScaffoldKt$Scaffold$2 r1 = new androidx.compose.material.ScaffoldKt$Scaffold$2
            r33 = r1
            r56 = r8
            r57 = r6
            r58 = r7
            r59 = r24
            r33.<init>(r34, r35, r36, r37, r38, r39, r40, r41, r42, r43, r44, r45, r46, r48, r50, r52, r54, r56, r57, r58, r59)
            r0.OooOoO0(r1)
        L_0x0529:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material.ScaffoldKt$Scaffold$2.invoke(oOOO0O0O.o00oO0o.cWbN6pumKk, int):void");
    }
}
