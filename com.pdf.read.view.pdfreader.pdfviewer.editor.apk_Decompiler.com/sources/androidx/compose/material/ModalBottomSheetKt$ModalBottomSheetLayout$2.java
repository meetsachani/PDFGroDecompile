package androidx.compose.material;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.OooooOo.C0947OooO;
import oOOO0O0O.o000000o.OooO0O0;
import oOOO0O0O.o00000Oo.C1113Oooo0o;
import oOOO0O0O.o00Ooo.C2586OoooO00;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;

final class ModalBottomSheetKt$ModalBottomSheetLayout$2 extends Lambda implements Function2<C3061cWbN6pumKk, Integer, Unit> {
    final /* synthetic */ int $$changed;
    final /* synthetic */ int $$default;
    final /* synthetic */ Function2<C3061cWbN6pumKk, Integer, Unit> $content;
    final /* synthetic */ OooO0O0 $modifier;
    final /* synthetic */ long $scrimColor;
    final /* synthetic */ long $sheetBackgroundColor;
    final /* synthetic */ Function3<C0947OooO, C3061cWbN6pumKk, Integer, Unit> $sheetContent;
    final /* synthetic */ long $sheetContentColor;
    final /* synthetic */ float $sheetElevation;
    final /* synthetic */ C1113Oooo0o $sheetShape;
    final /* synthetic */ C2586OoooO00 $sheetState;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ModalBottomSheetKt$ModalBottomSheetLayout$2(Function3<? super C0947OooO, ? super C3061cWbN6pumKk, ? super Integer, Unit> function3, OooO0O0 oooO0O0, C2586OoooO00 ooooO00, C1113Oooo0o oooo0o, float f, long j, long j2, long j3, Function2<? super C3061cWbN6pumKk, ? super Integer, Unit> function2, int i, int i2) {
        super(2);
        this.$sheetContent = function3;
        this.$modifier = oooO0O0;
        this.$sheetState = ooooO00;
        this.$sheetShape = oooo0o;
        this.$sheetElevation = f;
        this.$sheetBackgroundColor = j;
        this.$sheetContentColor = j2;
        this.$scrimColor = j3;
        this.$content = function2;
        this.$$changed = i;
        this.$$default = i2;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((C3061cWbN6pumKk) obj, ((Number) obj2).intValue());
        return Unit.INSTANCE;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v46, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v14, resolved type: oOOO0O0O.o00Ooo.OoooO00} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void invoke(oOOO0O0O.o00oO0o.C3061cWbN6pumKk r39, int r40) {
        /*
            r38 = this;
            r0 = r38
            kotlin.jvm.functions.Function3<oOOO0O0O.OooooOo.OooO, oOOO0O0O.o00oO0o.cWbN6pumKk, java.lang.Integer, kotlin.Unit> r15 = r0.$sheetContent
            oOOO0O0O.o000000o.OooO0O0 r7 = r0.$modifier
            oOOO0O0O.o00Ooo.OoooO00 r8 = r0.$sheetState
            oOOO0O0O.o00000Oo.Oooo0o r9 = r0.$sheetShape
            float r10 = r0.$sheetElevation
            long r11 = r0.$sheetBackgroundColor
            long r13 = r0.$sheetContentColor
            long r4 = r0.$scrimColor
            kotlin.jvm.functions.Function2<oOOO0O0O.o00oO0o.cWbN6pumKk, java.lang.Integer, kotlin.Unit> r1 = r0.$content
            int r2 = r0.$$changed
            r6 = r2 | 1
            int r3 = r0.$$default
            java.lang.String r0 = "sheetContent"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r15, r0)
            java.lang.String r0 = "content"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r1, r0)
            r0 = r39
            androidx.compose.runtime.DxDJysLV5r r0 = (androidx.compose.runtime.DxDJysLV5r) r0
            r28 = r1
            r1 = -1633763156(0xffffffff9e9ec0ac, float:-1.6808588E-20)
            r0.o0ooOOo(r1)
            r1 = r3 & 1
            if (r1 == 0) goto L_0x0038
            r1 = r2 | 7
        L_0x0036:
            r2 = 2
            goto L_0x0049
        L_0x0038:
            r1 = r6 & 14
            if (r1 != 0) goto L_0x0047
            boolean r1 = r0.OooO0oO(r15)
            if (r1 == 0) goto L_0x0044
            r1 = 4
            goto L_0x0045
        L_0x0044:
            r1 = 2
        L_0x0045:
            r1 = r1 | r6
            goto L_0x0036
        L_0x0047:
            r1 = r6
            goto L_0x0036
        L_0x0049:
            r2 = r2 & r3
            if (r2 == 0) goto L_0x004f
            r1 = r1 | 48
            goto L_0x0060
        L_0x004f:
            r20 = r6 & 112(0x70, float:1.57E-43)
            if (r20 != 0) goto L_0x0060
            boolean r20 = r0.OooO0oO(r7)
            if (r20 == 0) goto L_0x005c
            r20 = 32
            goto L_0x005e
        L_0x005c:
            r20 = 16
        L_0x005e:
            r1 = r1 | r20
        L_0x0060:
            r20 = r7
            r7 = r6 & 896(0x380, float:1.256E-42)
            if (r7 != 0) goto L_0x0077
            r7 = 4
            r21 = r3 & 4
            if (r21 != 0) goto L_0x0074
            boolean r7 = r0.OooO0oO(r8)
            if (r7 == 0) goto L_0x0074
            r7 = 256(0x100, float:3.59E-43)
            goto L_0x0076
        L_0x0074:
            r7 = 128(0x80, float:1.794E-43)
        L_0x0076:
            r1 = r1 | r7
        L_0x0077:
            r7 = r6 & 7168(0x1c00, float:1.0045E-41)
            if (r7 != 0) goto L_0x008b
            r7 = r3 & 8
            if (r7 != 0) goto L_0x0088
            boolean r7 = r0.OooO0oO(r9)
            if (r7 == 0) goto L_0x0088
            r7 = 2048(0x800, float:2.87E-42)
            goto L_0x008a
        L_0x0088:
            r7 = 1024(0x400, float:1.435E-42)
        L_0x008a:
            r1 = r1 | r7
        L_0x008b:
            r7 = 16
            r7 = r7 & r3
            if (r7 == 0) goto L_0x0093
            r1 = r1 | 24576(0x6000, float:3.4438E-41)
            goto L_0x00a7
        L_0x0093:
            r18 = 57344(0xe000, float:8.0356E-41)
            r18 = r6 & r18
            if (r18 != 0) goto L_0x00a7
            boolean r18 = r0.OooO0Oo(r10)
            if (r18 == 0) goto L_0x00a3
            r18 = 16384(0x4000, float:2.2959E-41)
            goto L_0x00a5
        L_0x00a3:
            r18 = 8192(0x2000, float:1.14794E-41)
        L_0x00a5:
            r1 = r1 | r18
        L_0x00a7:
            r18 = 458752(0x70000, float:6.42848E-40)
            r18 = r6 & r18
            if (r18 != 0) goto L_0x00c0
            r16 = 32
            r18 = r3 & 32
            if (r18 != 0) goto L_0x00bc
            boolean r18 = r0.OooO0o(r11)
            if (r18 == 0) goto L_0x00bc
            r18 = 131072(0x20000, float:1.83671E-40)
            goto L_0x00be
        L_0x00bc:
            r18 = 65536(0x10000, float:9.18355E-41)
        L_0x00be:
            r1 = r1 | r18
        L_0x00c0:
            r18 = 3670016(0x380000, float:5.142788E-39)
            r18 = r6 & r18
            if (r18 != 0) goto L_0x00d7
            r18 = r3 & 64
            if (r18 != 0) goto L_0x00d3
            boolean r18 = r0.OooO0o(r13)
            if (r18 == 0) goto L_0x00d3
            r18 = 1048576(0x100000, float:1.469368E-39)
            goto L_0x00d5
        L_0x00d3:
            r18 = 524288(0x80000, float:7.34684E-40)
        L_0x00d5:
            r1 = r1 | r18
        L_0x00d7:
            r18 = 29360128(0x1c00000, float:7.052966E-38)
            r18 = r6 & r18
            if (r18 != 0) goto L_0x00f6
            r18 = r8
            r27 = r9
            r8 = 128(0x80, float:1.794E-43)
            r9 = r3 & 128(0x80, float:1.794E-43)
            if (r9 != 0) goto L_0x00f0
            boolean r8 = r0.OooO0o(r4)
            if (r8 == 0) goto L_0x00f0
            r8 = 8388608(0x800000, float:1.17549435E-38)
            goto L_0x00f2
        L_0x00f0:
            r8 = 4194304(0x400000, float:5.877472E-39)
        L_0x00f2:
            r1 = r1 | r8
        L_0x00f3:
            r8 = 256(0x100, float:3.59E-43)
            goto L_0x00fb
        L_0x00f6:
            r18 = r8
            r27 = r9
            goto L_0x00f3
        L_0x00fb:
            r8 = r8 & r3
            if (r8 == 0) goto L_0x0104
            r8 = 100663296(0x6000000, float:2.4074124E-35)
            r1 = r1 | r8
            r9 = r28
            goto L_0x0117
        L_0x0104:
            r8 = 234881024(0xe000000, float:1.5777218E-30)
            r8 = r8 & r6
            r9 = r28
            if (r8 != 0) goto L_0x0117
            boolean r8 = r0.OooO0oO(r9)
            if (r8 == 0) goto L_0x0114
            r8 = 67108864(0x4000000, float:1.5046328E-36)
            goto L_0x0116
        L_0x0114:
            r8 = 33554432(0x2000000, float:9.403955E-38)
        L_0x0116:
            r1 = r1 | r8
        L_0x0117:
            r8 = 191739611(0xb6db6db, float:4.5782105E-32)
            r8 = r8 & r1
            r29 = r4
            r4 = 38347922(0x2492492, float:1.4777643E-37)
            if (r8 != r4) goto L_0x013f
            boolean r4 = r0.OoooO0()
            if (r4 != 0) goto L_0x0129
            goto L_0x013f
        L_0x0129:
            r0.o0OoOo0()
            r31 = r3
            r32 = r15
            r15 = r13
            r13 = r11
            r11 = r27
            r12 = r10
            r10 = r18
            r17 = r29
            r30 = r9
            r9 = r20
            goto L_0x02fb
        L_0x013f:
            r0.o00O0O()
            boolean r4 = r0.Oooo0oO()
            r17 = -458753(0xfffffffffff8ffff, float:NaN)
            if (r4 == 0) goto L_0x024f
            if (r2 == 0) goto L_0x0151
            oOOO0O0O.o000000o.OyIbF7L6XB r2 = oOOO0O0O.o000000o.OyIbF7L6XB.o0000OO0
        L_0x014f:
            r4 = 4
            goto L_0x0154
        L_0x0151:
            r2 = r20
            goto L_0x014f
        L_0x0154:
            r4 = r4 & r3
            if (r4 == 0) goto L_0x01ba
            androidx.compose.material.ModalBottomSheetValue r4 = androidx.compose.material.ModalBottomSheetValue.Hidden
            java.lang.String r8 = "initialValue"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r4, r8)
            r8 = -1928569212(0xffffffff8d0c5e84, float:-4.32546E-31)
            r0.o0ooOO0(r8)
            oOOO0O0O.Ooooo00.OooOoO r8 = oOOO0O0O.o00Ooo.C2598OooooOo.HISPj7KHQ7()
            androidx.compose.material.ModalBottomSheetKt$rememberModalBottomSheetState$3 r5 = androidx.compose.material.ModalBottomSheetKt$rememberModalBottomSheetState$3.INSTANCE
            r19 = r2
            r2 = -409288536(0xffffffffe79ac0a8, float:-1.4615966E24)
            r0.o0ooOO0(r2)
            java.lang.Boolean r2 = java.lang.Boolean.FALSE
            java.lang.Object[] r21 = new java.lang.Object[]{r4, r8, r2, r5}
            java.lang.String r2 = "animationSpec"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r8, r2)
            java.lang.String r2 = "confirmStateChange"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r5, r2)
            androidx.compose.material.ModalBottomSheetState$Companion$Saver$1 r2 = androidx.compose.material.ModalBottomSheetState$Companion$Saver$1.INSTANCE
            r32 = r9
            androidx.compose.material.ModalBottomSheetState$Companion$Saver$2 r9 = new androidx.compose.material.ModalBottomSheetState$Companion$Saver$2
            r33 = r10
            r10 = 0
            r9.<init>(r8, r10, r5)
            int r18 = androidx.compose.runtime.saveable.cWbN6pumKk.HISPj7KHQ7
            com.moloco.sdk.acm.eventprocessing.Wja3o2vx62 r10 = new com.moloco.sdk.acm.eventprocessing.Wja3o2vx62
            r34 = r11
            r11 = 15
            r10.<init>((int) r11, (java.lang.Object) r2, (java.lang.Object) r9)
            androidx.compose.material.ModalBottomSheetKt$rememberModalBottomSheetState$2 r2 = new androidx.compose.material.ModalBottomSheetKt$rememberModalBottomSheetState$2
            r9 = 0
            r2.<init>(r4, r8, r9, r5)
            r25 = 72
            r26 = 4
            r22 = r10
            r23 = r2
            r24 = r0
            java.lang.Object r2 = androidx.compose.runtime.saveable.Wja3o2vx62.Wja3o2vx62(r21, r22, r23, r24, r25, r26)
            r8 = r2
            oOOO0O0O.o00Ooo.OoooO00 r8 = (oOOO0O0O.o00Ooo.C2586OoooO00) r8
            r2 = 0
            r0.OooOo(r2)
            r0.OooOo(r2)
            r1 = r1 & -897(0xfffffffffffffc7f, float:NaN)
            goto L_0x01c4
        L_0x01ba:
            r19 = r2
            r32 = r9
            r33 = r10
            r34 = r11
            r8 = r18
        L_0x01c4:
            r2 = r3 & 8
            if (r2 == 0) goto L_0x01d9
            oOOO0O0O.o00oO0o.OoooOo0 r2 = androidx.compose.material.C0324Oooo00o.HISPj7KHQ7()
            java.lang.Object r2 = r0.OooOOOO(r2)
            oOOO0O0O.o00Ooo.OoooOoO r2 = (oOOO0O0O.o00Ooo.C2592OoooOoO) r2
            oOOO0O0O.ooOO.HISPj7KHQ7 r9 = r2.HISPj7KHQ7()
            r1 = r1 & -7169(0xffffffffffffe3ff, float:NaN)
            goto L_0x01db
        L_0x01d9:
            r9 = r27
        L_0x01db:
            if (r7 == 0) goto L_0x01e4
            float r10 = oOOO0O0O.o00Ooo.C2573Oooo.HISPj7KHQ7()
        L_0x01e1:
            r2 = 32
            goto L_0x01e7
        L_0x01e4:
            r10 = r33
            goto L_0x01e1
        L_0x01e7:
            r2 = r2 & r3
            if (r2 == 0) goto L_0x01fb
            oOOO0O0O.o00oO0o.OoooOo0 r2 = androidx.compose.material.OooO0OO.eyd3OXAZgV()
            java.lang.Object r2 = r0.OooOOOO(r2)
            oOOO0O0O.o00Ooo.OooOO0O r2 = (oOOO0O0O.o00Ooo.C2552OooOO0O) r2
            long r11 = r2.OooO0OO()
            r1 = r1 & r17
            goto L_0x01fd
        L_0x01fb:
            r11 = r34
        L_0x01fd:
            r2 = r3 & 64
            if (r2 == 0) goto L_0x0209
            long r13 = androidx.compose.material.OooO0OO.Wja3o2vx62(r11, r0)
            r2 = -3670017(0xffffffffffc7ffff, float:NaN)
            r1 = r1 & r2
        L_0x0209:
            r2 = 128(0x80, float:1.794E-43)
            r2 = r2 & r3
            if (r2 == 0) goto L_0x0240
            int r2 = oOOO0O0O.o00Ooo.C2573Oooo.HISPj7KHQ7
            r2 = -112572414(0xfffffffff94a4802, float:-6.564403E34)
            r0.o0ooOO0(r2)
            oOOO0O0O.o00oO0o.OoooOo0 r2 = androidx.compose.material.OooO0OO.eyd3OXAZgV()
            java.lang.Object r2 = r0.OooOOOO(r2)
            oOOO0O0O.o00Ooo.OooOO0O r2 = (oOOO0O0O.o00Ooo.C2552OooOO0O) r2
            long r4 = r2.cWbN6pumKk()
            r2 = 1050924810(0x3ea3d70a, float:0.32)
            long r4 = oOOO0O0O.o00000Oo.OooOO0O.OyIbF7L6XB(r4, r2)
            r2 = 0
            r0.OooOo(r2)
            r2 = -29360129(0xfffffffffe3fffff, float:-6.380294E37)
            r1 = r1 & r2
            r28 = r8
            r29 = r9
            r33 = r10
            r34 = r11
            r36 = r13
            r2 = r19
            goto L_0x0286
        L_0x0240:
            r28 = r8
            r33 = r10
            r34 = r11
            r36 = r13
            r2 = r19
            r4 = r29
            r29 = r9
            goto L_0x0286
        L_0x024f:
            r32 = r9
            r33 = r10
            r34 = r11
            r0.o0OoOo0()
            r2 = 4
            r2 = r2 & r3
            if (r2 == 0) goto L_0x025e
            r1 = r1 & -897(0xfffffffffffffc7f, float:NaN)
        L_0x025e:
            r2 = r3 & 8
            if (r2 == 0) goto L_0x0264
            r1 = r1 & -7169(0xffffffffffffe3ff, float:NaN)
        L_0x0264:
            r2 = 32
            r2 = r2 & r3
            if (r2 == 0) goto L_0x026b
            r1 = r1 & r17
        L_0x026b:
            r2 = r3 & 64
            if (r2 == 0) goto L_0x0273
            r2 = -3670017(0xffffffffffc7ffff, float:NaN)
            r1 = r1 & r2
        L_0x0273:
            r2 = 128(0x80, float:1.794E-43)
            r2 = r2 & r3
            if (r2 == 0) goto L_0x027c
            r2 = -29360129(0xfffffffffe3fffff, float:-6.380294E37)
            r1 = r1 & r2
        L_0x027c:
            r36 = r13
            r28 = r18
            r2 = r20
            r4 = r29
            r29 = r27
        L_0x0286:
            r0.OooOoO0()
            r7 = 773894976(0x2e20b340, float:3.6538994E-11)
            r0.o0ooOO0(r7)
            r7 = -492369756(0xffffffffe2a708a4, float:-1.5406144E21)
            r0.o0ooOO0(r7)
            java.lang.Object r7 = r0.OooooOo()
            java.lang.Object r8 = oOOO0O0O.o00oO0o.C3058R7N8DF4OVS.HISPj7KHQ7()
            if (r7 != r8) goto L_0x02a9
            kotlin.coroutines.EmptyCoroutineContext r7 = kotlin.coroutines.EmptyCoroutineContext.INSTANCE
            oOOO0O0O.oO0oo00O.R7N8DF4OVS r7 = oOOO0O0O.o00oO0o.C3017OooOo.SJowARcXwM(r7, r0)
            androidx.compose.runtime.R7N8DF4OVS r7 = oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.DxDJysLV5r(r7, r0)
        L_0x02a9:
            r8 = 0
            r0.OooOo(r8)
            androidx.compose.runtime.R7N8DF4OVS r7 = (androidx.compose.runtime.R7N8DF4OVS) r7
            oOOO0O0O.oO0oOoO0.OooOo0 r19 = r7.eyd3OXAZgV()
            r0.OooOo(r8)
            androidx.compose.material.ModalBottomSheetKt$ModalBottomSheetLayout$1 r13 = new androidx.compose.material.ModalBottomSheetKt$ModalBottomSheetLayout$1
            r7 = r13
            r8 = r28
            r30 = r32
            r9 = r1
            r10 = r29
            r11 = r34
            r31 = r3
            r3 = r13
            r13 = r36
            r32 = r15
            r15 = r33
            r16 = r30
            r17 = r4
            r20 = r32
            r7.<init>(r8, r9, r10, r11, r13, r15, r16, r17, r19, r20)
            r7 = 1607356310(0x5fce4f96, float:2.9732532E19)
            androidx.compose.runtime.internal.HISPj7KHQ7 r24 = oOOO0O0O.o0O0O00.HISPj7KHQ7.Wja3o2vx62(r0, r7, r3)
            int r1 = r1 >> 3
            r1 = r1 & 14
            r1 = r1 | 3072(0xc00, float:4.305E-42)
            r23 = 0
            r27 = 6
            r22 = 0
            r21 = r2
            r25 = r0
            r26 = r1
            androidx.compose.foundation.layout.R7N8DF4OVS.HISPj7KHQ7(r21, r22, r23, r24, r25, r26, r27)
            r9 = r2
            r10 = r28
            r11 = r29
            r12 = r33
            r13 = r34
            r15 = r36
        L_0x02fb:
            androidx.compose.runtime.OooO0Oo r0 = r0.OooOoo0()
            if (r0 != 0) goto L_0x0302
            goto L_0x0313
        L_0x0302:
            androidx.compose.material.ModalBottomSheetKt$ModalBottomSheetLayout$2 r1 = new androidx.compose.material.ModalBottomSheetKt$ModalBottomSheetLayout$2
            r7 = r1
            r8 = r32
            r19 = r30
            r20 = r6
            r21 = r31
            r7.<init>(r8, r9, r10, r11, r12, r13, r15, r17, r19, r20, r21)
            r0.OooOoO0(r1)
        L_0x0313:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material.ModalBottomSheetKt$ModalBottomSheetLayout$2.invoke(oOOO0O0O.o00oO0o.cWbN6pumKk, int):void");
    }
}
