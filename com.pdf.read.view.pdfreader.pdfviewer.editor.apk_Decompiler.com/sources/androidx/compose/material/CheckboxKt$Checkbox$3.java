package androidx.compose.material;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.OooooOO.C0933OooO0OO;
import oOOO0O0O.o000000o.OooO0O0;
import oOOO0O0O.o00Ooo.C2547OooO0o;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;

final class CheckboxKt$Checkbox$3 extends Lambda implements Function2<C3061cWbN6pumKk, Integer, Unit> {
    final /* synthetic */ int $$changed;
    final /* synthetic */ int $$default;
    final /* synthetic */ boolean $checked;
    final /* synthetic */ C2547OooO0o $colors;
    final /* synthetic */ boolean $enabled;
    final /* synthetic */ C0933OooO0OO $interactionSource;
    final /* synthetic */ OooO0O0 $modifier;
    final /* synthetic */ Function1<Boolean, Unit> $onCheckedChange;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public CheckboxKt$Checkbox$3(boolean z, Function1<? super Boolean, Unit> function1, OooO0O0 oooO0O0, boolean z2, C0933OooO0OO oooO0OO, C2547OooO0o oooO0o, int i, int i2) {
        super(2);
        this.$checked = z;
        this.$onCheckedChange = function1;
        this.$modifier = oooO0O0;
        this.$enabled = z2;
        this.$interactionSource = oooO0OO;
        this.$colors = oooO0o;
        this.$$changed = i;
        this.$$default = i2;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((C3061cWbN6pumKk) obj, ((Number) obj2).intValue());
        return Unit.INSTANCE;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v4, resolved type: oOOO0O0O.OooooOO.OooO0OO} */
    /* JADX WARNING: Code restructure failed: missing block: B:82:0x010c, code lost:
        if ((32 & r14) != 0) goto L_0x0101;
     */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:85:0x0114  */
    /* JADX WARNING: Removed duplicated region for block: B:86:0x0117  */
    /* JADX WARNING: Removed duplicated region for block: B:89:0x0121  */
    /* JADX WARNING: Removed duplicated region for block: B:95:0x0150  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void invoke(oOOO0O0O.o00oO0o.C3061cWbN6pumKk r25, int r26) {
        /*
            r24 = this;
            r0 = r24
            r1 = 16
            r2 = 2
            r3 = 4
            boolean r6 = r0.$checked
            kotlin.jvm.functions.Function1<java.lang.Boolean, kotlin.Unit> r7 = r0.$onCheckedChange
            oOOO0O0O.o000000o.OooO0O0 r5 = r0.$modifier
            boolean r8 = r0.$enabled
            oOOO0O0O.OooooOO.OooO0OO r9 = r0.$interactionSource
            oOOO0O0O.o00Ooo.OooO0o r10 = r0.$colors
            int r11 = r0.$$changed
            r12 = 1
            r13 = r11 | 1
            int r14 = r0.$$default
            int r15 = androidx.compose.material.OooO0O0.HISPj7KHQ7
            r15 = r25
            androidx.compose.runtime.DxDJysLV5r r15 = (androidx.compose.runtime.DxDJysLV5r) r15
            r4 = -2118660998(0xffffffff81b7cc7a, float:-6.751699E-38)
            r15.o0ooOOo(r4)
            r4 = r14 & 1
            if (r4 == 0) goto L_0x002c
            r4 = r11 | 7
            goto L_0x003c
        L_0x002c:
            r4 = r13 & 14
            if (r4 != 0) goto L_0x003b
            boolean r4 = r15.OooO0oo(r6)
            if (r4 == 0) goto L_0x0038
            r4 = r3
            goto L_0x0039
        L_0x0038:
            r4 = r2
        L_0x0039:
            r4 = r4 | r13
            goto L_0x003c
        L_0x003b:
            r4 = r13
        L_0x003c:
            r2 = r2 & r14
            if (r2 == 0) goto L_0x0042
            r4 = r4 | 48
            goto L_0x0051
        L_0x0042:
            r2 = r13 & 112(0x70, float:1.57E-43)
            if (r2 != 0) goto L_0x0051
            boolean r2 = r15.OooO0oO(r7)
            if (r2 == 0) goto L_0x004f
            r2 = 32
            goto L_0x0050
        L_0x004f:
            r2 = r1
        L_0x0050:
            r4 = r4 | r2
        L_0x0051:
            r2 = r14 & 4
            if (r2 == 0) goto L_0x0058
            r4 = r4 | 384(0x180, float:5.38E-43)
            goto L_0x0068
        L_0x0058:
            r3 = r13 & 896(0x380, float:1.256E-42)
            if (r3 != 0) goto L_0x0068
            boolean r3 = r15.OooO0oO(r5)
            if (r3 == 0) goto L_0x0065
            r3 = 256(0x100, float:3.59E-43)
            goto L_0x0067
        L_0x0065:
            r3 = 128(0x80, float:1.794E-43)
        L_0x0067:
            r4 = r4 | r3
        L_0x0068:
            r3 = r14 & 8
            if (r3 == 0) goto L_0x006f
            r4 = r4 | 3072(0xc00, float:4.305E-42)
            goto L_0x007f
        L_0x006f:
            r11 = r13 & 7168(0x1c00, float:1.0045E-41)
            if (r11 != 0) goto L_0x007f
            boolean r11 = r15.OooO0oo(r8)
            if (r11 == 0) goto L_0x007c
            r11 = 2048(0x800, float:2.87E-42)
            goto L_0x007e
        L_0x007c:
            r11 = 1024(0x400, float:1.435E-42)
        L_0x007e:
            r4 = r4 | r11
        L_0x007f:
            r1 = r1 & r14
            if (r1 == 0) goto L_0x0085
            r4 = r4 | 24576(0x6000, float:3.4438E-41)
            goto L_0x0097
        L_0x0085:
            r11 = 57344(0xe000, float:8.0356E-41)
            r11 = r11 & r13
            if (r11 != 0) goto L_0x0097
            boolean r11 = r15.OooO0oO(r9)
            if (r11 == 0) goto L_0x0094
            r11 = 16384(0x4000, float:2.2959E-41)
            goto L_0x0096
        L_0x0094:
            r11 = 8192(0x2000, float:1.14794E-41)
        L_0x0096:
            r4 = r4 | r11
        L_0x0097:
            r11 = 458752(0x70000, float:6.42848E-40)
            r11 = r11 & r13
            if (r11 != 0) goto L_0x00ae
            r11 = 32
            r16 = r14 & 32
            if (r16 != 0) goto L_0x00ab
            boolean r11 = r15.OooO0oO(r10)
            if (r11 == 0) goto L_0x00ab
            r11 = 131072(0x20000, float:1.83671E-40)
            goto L_0x00ad
        L_0x00ab:
            r11 = 65536(0x10000, float:9.18355E-41)
        L_0x00ad:
            r4 = r4 | r11
        L_0x00ae:
            r11 = 374491(0x5b6db, float:5.24774E-40)
            r11 = r11 & r4
            r12 = 74898(0x12492, float:1.04954E-40)
            if (r11 != r12) goto L_0x00c8
            boolean r11 = r15.OoooO0()
            if (r11 != 0) goto L_0x00be
            goto L_0x00c8
        L_0x00be:
            r15.o0OoOo0()
            r11 = r10
            r2 = r15
        L_0x00c3:
            r10 = r9
            r9 = r8
            r8 = r5
            goto L_0x016f
        L_0x00c8:
            r15.o00O0O()
            boolean r11 = r15.Oooo0oO()
            r12 = 0
            if (r11 == 0) goto L_0x0103
            if (r2 == 0) goto L_0x00d6
            oOOO0O0O.o000000o.OyIbF7L6XB r5 = oOOO0O0O.o000000o.OyIbF7L6XB.o0000OO0
        L_0x00d6:
            if (r3 == 0) goto L_0x00d9
            r8 = 1
        L_0x00d9:
            if (r1 == 0) goto L_0x00f5
            r1 = -492369756(0xffffffffe2a708a4, float:-1.5406144E21)
            r15.o0ooOO0(r1)
            java.lang.Object r1 = r15.OooooOo()
            java.lang.Object r2 = oOOO0O0O.o00oO0o.C3058R7N8DF4OVS.HISPj7KHQ7()
            if (r1 != r2) goto L_0x00ef
            oOOO0O0O.OooooOO.OooO0Oo r1 = oOOO0O0O.OoooOoo.C0810OooO0o.OooOOOo(r15)
        L_0x00ef:
            r15.OooOo(r12)
            r9 = r1
            oOOO0O0O.OooooOO.OooO0OO r9 = (oOOO0O0O.OooooOO.C0933OooO0OO) r9
        L_0x00f5:
            r1 = 32
            r1 = r1 & r14
            if (r1 == 0) goto L_0x010f
            oOOO0O0O.o00Ooo.OooOOOO r10 = oOOO0O0O.oO0oOO0O.C8258OooOO0.OooOO0(r15)
            r2 = -458753(0xfffffffffff8ffff, float:NaN)
        L_0x0101:
            r4 = r4 & r2
            goto L_0x010f
        L_0x0103:
            r1 = 32
            r2 = -458753(0xfffffffffff8ffff, float:NaN)
            r15.o0OoOo0()
            r1 = r1 & r14
            if (r1 == 0) goto L_0x010f
            goto L_0x0101
        L_0x010f:
            r15.OooOoO0()
            if (r6 == 0) goto L_0x0117
            androidx.compose.ui.state.ToggleableState r1 = androidx.compose.ui.state.ToggleableState.On
            goto L_0x0119
        L_0x0117:
            androidx.compose.ui.state.ToggleableState r1 = androidx.compose.ui.state.ToggleableState.Off
        L_0x0119:
            r2 = 1433125990(0x556bc466, float:1.62017973E13)
            r15.o0ooOO0(r2)
            if (r7 == 0) goto L_0x0150
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r6)
            r3 = 511388516(0x1e7b2b64, float:1.3296802E-20)
            r15.o0ooOO0(r3)
            boolean r3 = r15.OooO0oO(r7)
            boolean r2 = r15.OooO0oO(r2)
            r2 = r2 | r3
            java.lang.Object r3 = r15.OooooOo()
            if (r2 != 0) goto L_0x0140
            java.lang.Object r2 = oOOO0O0O.o00oO0o.C3058R7N8DF4OVS.HISPj7KHQ7()
            if (r3 != r2) goto L_0x0148
        L_0x0140:
            androidx.compose.material.CheckboxKt$Checkbox$2$1 r3 = new androidx.compose.material.CheckboxKt$Checkbox$2$1
            r3.<init>(r7, r6)
            r15.o000000(r3)
        L_0x0148:
            r15.OooOo(r12)
            kotlin.jvm.functions.Function0 r3 = (kotlin.jvm.functions.Function0) r3
            r16 = r3
            goto L_0x0153
        L_0x0150:
            r2 = 0
            r16 = r2
        L_0x0153:
            r15.OooOo(r12)
            r2 = 524160(0x7ff80, float:7.34505E-40)
            r22 = r4 & r2
            r23 = 0
            r2 = r15
            r15 = r1
            r17 = r5
            r18 = r8
            r19 = r9
            r20 = r10
            r21 = r2
            androidx.compose.material.OooO0O0.Wja3o2vx62(r15, r16, r17, r18, r19, r20, r21, r22, r23)
            r11 = r10
            goto L_0x00c3
        L_0x016f:
            androidx.compose.runtime.OooO0Oo r1 = r2.OooOoo0()
            if (r1 != 0) goto L_0x0176
            goto L_0x0181
        L_0x0176:
            androidx.compose.material.CheckboxKt$Checkbox$3 r2 = new androidx.compose.material.CheckboxKt$Checkbox$3
            r5 = r2
            r12 = r13
            r13 = r14
            r5.<init>(r6, r7, r8, r9, r10, r11, r12, r13)
            r1.OooOoO0(r2)
        L_0x0181:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material.CheckboxKt$Checkbox$3.invoke(oOOO0O0O.o00oO0o.cWbN6pumKk, int):void");
    }
}
