package androidx.compose.material;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o000000o.OooO0O0;
import oOOO0O0O.o00Ooo.C2569OooOoo;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;

final class ExposedDropdownMenuKt$ExposedDropdownMenuBox$6 extends Lambda implements Function2<C3061cWbN6pumKk, Integer, Unit> {
    final /* synthetic */ int $$changed;
    final /* synthetic */ int $$default;
    final /* synthetic */ Function3<C2569OooOoo, C3061cWbN6pumKk, Integer, Unit> $content;
    final /* synthetic */ boolean $expanded;
    final /* synthetic */ OooO0O0 $modifier;
    final /* synthetic */ Function1<Boolean, Unit> $onExpandedChange;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ExposedDropdownMenuKt$ExposedDropdownMenuBox$6(boolean z, Function1<? super Boolean, Unit> function1, OooO0O0 oooO0O0, Function3<? super C2569OooOoo, ? super C3061cWbN6pumKk, ? super Integer, Unit> function3, int i, int i2) {
        super(2);
        this.$expanded = z;
        this.$onExpandedChange = function1;
        this.$modifier = oooO0O0;
        this.$content = function3;
        this.$$changed = i;
        this.$$default = i2;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((C3061cWbN6pumKk) obj, ((Number) obj2).intValue());
        return Unit.INSTANCE;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v6, resolved type: oOOO0O0O.o00Ooo.OooOooo} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void invoke(oOOO0O0O.o00oO0o.C3061cWbN6pumKk r22, int r23) {
        /*
            r21 = this;
            r0 = r21
            boolean r2 = r0.$expanded
            kotlin.jvm.functions.Function1<java.lang.Boolean, kotlin.Unit> r3 = r0.$onExpandedChange
            oOOO0O0O.o000000o.OooO0O0 r1 = r0.$modifier
            kotlin.jvm.functions.Function3<oOOO0O0O.o00Ooo.OooOoo, oOOO0O0O.o00oO0o.cWbN6pumKk, java.lang.Integer, kotlin.Unit> r5 = r0.$content
            int r4 = r0.$$changed
            r6 = r4 | 1
            int r7 = r0.$$default
            java.lang.String r8 = "onExpandedChange"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r3, r8)
            java.lang.String r8 = "content"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r5, r8)
            r8 = r22
            androidx.compose.runtime.DxDJysLV5r r8 = (androidx.compose.runtime.DxDJysLV5r) r8
            r9 = 1456052980(0x56c99af4, float:1.10833678E14)
            r8.o0ooOOo(r9)
            r9 = r7 & 1
            if (r9 == 0) goto L_0x002b
            r4 = r4 | 7
            goto L_0x003b
        L_0x002b:
            r4 = r6 & 14
            if (r4 != 0) goto L_0x003a
            boolean r4 = r8.OooO0oo(r2)
            if (r4 == 0) goto L_0x0037
            r4 = 4
            goto L_0x0038
        L_0x0037:
            r4 = 2
        L_0x0038:
            r4 = r4 | r6
            goto L_0x003b
        L_0x003a:
            r4 = r6
        L_0x003b:
            r9 = r7 & 2
            if (r9 == 0) goto L_0x0042
            r4 = r4 | 48
            goto L_0x0052
        L_0x0042:
            r9 = r6 & 112(0x70, float:1.57E-43)
            if (r9 != 0) goto L_0x0052
            boolean r9 = r8.OooO0oO(r3)
            if (r9 == 0) goto L_0x004f
            r9 = 32
            goto L_0x0051
        L_0x004f:
            r9 = 16
        L_0x0051:
            r4 = r4 | r9
        L_0x0052:
            r9 = r7 & 4
            if (r9 == 0) goto L_0x0059
            r4 = r4 | 384(0x180, float:5.38E-43)
            goto L_0x0069
        L_0x0059:
            r10 = r6 & 896(0x380, float:1.256E-42)
            if (r10 != 0) goto L_0x0069
            boolean r10 = r8.OooO0oO(r1)
            if (r10 == 0) goto L_0x0066
            r10 = 256(0x100, float:3.59E-43)
            goto L_0x0068
        L_0x0066:
            r10 = 128(0x80, float:1.794E-43)
        L_0x0068:
            r4 = r4 | r10
        L_0x0069:
            r10 = r7 & 8
            if (r10 == 0) goto L_0x0070
            r4 = r4 | 3072(0xc00, float:4.305E-42)
            goto L_0x0080
        L_0x0070:
            r10 = r6 & 7168(0x1c00, float:1.0045E-41)
            if (r10 != 0) goto L_0x0080
            boolean r10 = r8.OooO0oO(r5)
            if (r10 == 0) goto L_0x007d
            r10 = 2048(0x800, float:2.87E-42)
            goto L_0x007f
        L_0x007d:
            r10 = 1024(0x400, float:1.435E-42)
        L_0x007f:
            r4 = r4 | r10
        L_0x0080:
            r10 = r4 & 5851(0x16db, float:8.199E-42)
            r11 = 1170(0x492, float:1.64E-42)
            if (r10 != r11) goto L_0x0095
            boolean r10 = r8.OoooO0()
            if (r10 != 0) goto L_0x008d
            goto L_0x0095
        L_0x008d:
            r8.o0OoOo0()
            r4 = r1
            r19 = r7
            goto L_0x0299
        L_0x0095:
            if (r9 == 0) goto L_0x0099
            oOOO0O0O.o000000o.OyIbF7L6XB r1 = oOOO0O0O.o000000o.OyIbF7L6XB.o0000OO0
        L_0x0099:
            oOOO0O0O.o00oO0o.OoooOo0 r9 = androidx.compose.ui.platform.OooO0O0.BsUTWEAMAI()
            java.lang.Object r9 = r8.OooOOOO(r9)
            oOOO0O0O.o000Ooo.Wja3o2vx62 r9 = (oOOO0O0O.o000Ooo.C1491Wja3o2vx62) r9
            oOOO0O0O.o00oO0o.OoooOo0 r10 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.cWbN6pumKk()
            java.lang.Object r10 = r8.OooOOOO(r10)
            android.view.View r10 = (android.view.View) r10
            r11 = -492369756(0xffffffffe2a708a4, float:-1.5406144E21)
            r8.o0ooOO0(r11)
            java.lang.Object r12 = r8.OooooOo()
            java.lang.Object r13 = oOOO0O0O.o00oO0o.C3058R7N8DF4OVS.HISPj7KHQ7()
            oOOO0O0O.o00oO0o.Oooo00o r14 = oOOO0O0O.o00oO0o.C3031Oooo00o.o0000Oo
            r15 = 0
            if (r12 != r13) goto L_0x00cb
            java.lang.Integer r12 = java.lang.Integer.valueOf(r15)
            androidx.compose.runtime.ParcelableSnapshotMutableState r12 = androidx.compose.runtime.BsUTWEAMAI.cWbN6pumKk(r12, r14)
            r8.o000000(r12)
        L_0x00cb:
            r8.OooOo(r15)
            r13 = r12
            oOOO0O0O.o00oO0o.Oooo0oO r13 = (oOOO0O0O.o00oO0o.C3036Oooo0oO) r13
            r8.o0ooOO0(r11)
            java.lang.Object r12 = r8.OooooOo()
            java.lang.Object r11 = oOOO0O0O.o00oO0o.C3058R7N8DF4OVS.HISPj7KHQ7()
            if (r12 != r11) goto L_0x00e9
            java.lang.Integer r11 = java.lang.Integer.valueOf(r15)
            androidx.compose.runtime.ParcelableSnapshotMutableState r12 = androidx.compose.runtime.BsUTWEAMAI.cWbN6pumKk(r11, r14)
            r8.o000000(r12)
        L_0x00e9:
            r8.OooOo(r15)
            r14 = r12
            oOOO0O0O.o00oO0o.Oooo0oO r14 = (oOOO0O0O.o00oO0o.C3036Oooo0oO) r14
            float r11 = androidx.compose.material.C0314OooOo0o.R7N8DF4OVS()
            int r12 = r9.OooOo00(r11)
            r11 = -492369756(0xffffffffe2a708a4, float:-1.5406144E21)
            r8.o0ooOO0(r11)
            java.lang.Object r11 = r8.OooooOo()
            java.lang.Object r15 = oOOO0O0O.o00oO0o.C3058R7N8DF4OVS.HISPj7KHQ7()
            if (r11 != r15) goto L_0x010f
            oOOO0O0O.o0000OOo.OooOoO0 r11 = new oOOO0O0O.o0000OOo.OooOoO0
            r11.<init>()
            r8.o000000(r11)
        L_0x010f:
            r15 = 0
            r8.OooOo(r15)
            r15 = r11
            oOOO0O0O.o0000OOo.OooOoO0 r15 = (oOOO0O0O.o0000OOo.C1211OooOoO0) r15
            java.lang.Object r11 = r14.getValue()
            java.lang.Number r11 = (java.lang.Number) r11
            int r11 = r11.intValue()
            java.lang.Integer r11 = java.lang.Integer.valueOf(r11)
            java.lang.Object r16 = r13.getValue()
            java.lang.Number r16 = (java.lang.Number) r16
            int r16 = r16.intValue()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r16)
            r16 = r12
            r12 = 1618982084(0x607fb4c4, float:7.370227E19)
            r8.o0ooOO0(r12)
            boolean r12 = r8.OooO0oO(r9)
            boolean r11 = r8.OooO0oO(r11)
            r11 = r11 | r12
            boolean r0 = r8.OooO0oO(r0)
            r0 = r0 | r11
            java.lang.Object r11 = r8.OooooOo()
            if (r0 != 0) goto L_0x0157
            java.lang.Object r0 = oOOO0O0O.o00oO0o.C3058R7N8DF4OVS.HISPj7KHQ7()
            if (r11 != r0) goto L_0x0155
            goto L_0x0157
        L_0x0155:
            r0 = 0
            goto L_0x0160
        L_0x0157:
            oOOO0O0O.o00Ooo.OooOooo r11 = new oOOO0O0O.o00Ooo.OooOooo
            r11.<init>(r9, r14, r13)
            r8.o000000(r11)
            goto L_0x0155
        L_0x0160:
            r8.OooOo(r0)
            r0 = r11
            oOOO0O0O.o00Ooo.OooOooo r0 = (oOOO0O0O.o00Ooo.C2572OooOooo) r0
            r9 = -492369756(0xffffffffe2a708a4, float:-1.5406144E21)
            r8.o0ooOO0(r9)
            java.lang.Object r9 = r8.OooooOo()
            java.lang.Object r11 = oOOO0O0O.o00oO0o.C3058R7N8DF4OVS.HISPj7KHQ7()
            if (r9 != r11) goto L_0x017e
            oOOO0O0O.o00000O.OooO0o r9 = new oOOO0O0O.o00000O.OooO0o
            r9.<init>()
            r8.o000000(r9)
        L_0x017e:
            r12 = 0
            r8.OooOo(r12)
            oOOO0O0O.o00000O.OooO0o r9 = (oOOO0O0O.o00000O.OooO0o) r9
            androidx.compose.material.ExposedDropdownMenuKt$ExposedDropdownMenuBox$1 r11 = new androidx.compose.material.ExposedDropdownMenuKt$ExposedDropdownMenuBox$1
            r22 = r11
            r23 = r16
            r16 = r12
            r12 = r15
            r17 = r13
            r13 = r10
            r18 = r14
            r14 = r23
            r19 = r7
            r20 = r15
            r7 = r16
            r15 = r17
            r16 = r18
            r11.<init>(r12, r13, r14, r15, r16)
            oOOO0O0O.o000000o.OooO0O0 r11 = oOOO0O0O.HISPj7KHQ7.eyd3OXAZgV.OooOOo(r1, r11)
            java.lang.Boolean r12 = java.lang.Boolean.valueOf(r2)
            r13 = 511388516(0x1e7b2b64, float:1.3296802E-20)
            r8.o0ooOO0(r13)
            boolean r13 = r8.OooO0oO(r3)
            boolean r12 = r8.OooO0oO(r12)
            r12 = r12 | r13
            java.lang.Object r13 = r8.OooooOo()
            if (r12 != 0) goto L_0x01c4
            java.lang.Object r12 = oOOO0O0O.o00oO0o.C3058R7N8DF4OVS.HISPj7KHQ7()
            if (r13 != r12) goto L_0x01cc
        L_0x01c4:
            androidx.compose.material.ExposedDropdownMenuKt$ExposedDropdownMenuBox$2$1 r13 = new androidx.compose.material.ExposedDropdownMenuKt$ExposedDropdownMenuBox$2$1
            r13.<init>(r3, r2)
            r8.o000000(r13)
        L_0x01cc:
            r8.OooOo(r7)
            kotlin.jvm.functions.Function0 r13 = (kotlin.jvm.functions.Function0) r13
            int r12 = oOOO0O0O.o00Ooo.C2597OooooOO.ExposedDropdownMenu
            java.lang.String r12 = oOOO0O0O.oOOoOoOO.C9591OooOO0o.OooOo0O(r8, r12)
            kotlin.Unit r14 = kotlin.Unit.INSTANCE
            androidx.compose.material.ExposedDropdownMenuKt$expandable$1 r15 = new androidx.compose.material.ExposedDropdownMenuKt$expandable$1
            r7 = 0
            r15.<init>(r13, r7)
            oOOO0O0O.o000000o.OooO0O0 r11 = androidx.compose.ui.input.pointer.BsUTWEAMAI.eyd3OXAZgV(r11, r14, r15)
            androidx.compose.material.ExposedDropdownMenuKt$expandable$2 r14 = new androidx.compose.material.ExposedDropdownMenuKt$expandable$2
            r14.<init>(r12, r13)
            r12 = 0
            oOOO0O0O.o000000o.OooO0O0 r11 = androidx.compose.ui.semantics.eyd3OXAZgV.Wja3o2vx62(r11, r12, r14)
            oOOO0O0O.o000000o.OooO0O0 r11 = androidx.compose.ui.focus.cWbN6pumKk.HISPj7KHQ7(r11, r9)
            r13 = 733328855(0x2bb5b5d7, float:1.2911294E-12)
            r14 = -1323940314(0xffffffffb1164626, float:-2.1867748E-9)
            oOOO0O0O.o0000OO.OooOOO0 r13 = oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OooOOOO(r8, r13, r12, r8, r14)
            oOOO0O0O.o00oO0o.OoooOo0 r12 = androidx.compose.ui.platform.OooO0O0.BsUTWEAMAI()
            java.lang.Object r12 = r8.OooOOOO(r12)
            oOOO0O0O.o000Ooo.Wja3o2vx62 r12 = (oOOO0O0O.o000Ooo.C1491Wja3o2vx62) r12
            oOOO0O0O.o00oO0o.OoooOo0 r14 = androidx.compose.ui.platform.OooO0O0.OooO00o()
            java.lang.Object r14 = r8.OooOOOO(r14)
            androidx.compose.ui.unit.LayoutDirection r14 = (androidx.compose.ui.unit.LayoutDirection) r14
            oOOO0O0O.o00oO0o.OoooOo0 r15 = androidx.compose.ui.platform.OooO0O0.OooO0o0()
            java.lang.Object r15 = r8.OooOOOO(r15)
            oOOO0O0O.o0000Oo0.o00O0O r15 = (oOOO0O0O.o0000Oo0.o00O0O) r15
            androidx.compose.ui.node.HISPj7KHQ7 r17 = oOOO0O0O.o0000OOo.C1197HISPj7KHQ7.cWbN6pumKk
            r17.getClass()
            kotlin.jvm.functions.Function0 r7 = androidx.compose.ui.node.HISPj7KHQ7.HISPj7KHQ7()
            androidx.compose.runtime.internal.HISPj7KHQ7 r11 = androidx.compose.ui.layout.DxDJysLV5r.eyd3OXAZgV(r11)
            r17 = r1
            oOOO0O0O.o00oO0o.DxDJysLV5r r1 = r8.Oooo00O()
            boolean r1 = r1 instanceof oOOO0O0O.o00oO0o.C2996DxDJysLV5r
            if (r1 == 0) goto L_0x02ac
            r8.o0OOO0o()
            boolean r1 = r8.Oooo()
            if (r1 == 0) goto L_0x023f
            r8.OooOOOo(r7)
            goto L_0x0242
        L_0x023f:
            r8.o00000()
        L_0x0242:
            kotlin.jvm.functions.Function2 r1 = oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OooOOO(r8, r8, r13, r8, r12)
            androidx.compose.runtime.BsUTWEAMAI.OooO00o(r14, r1, r8)
            kotlin.jvm.functions.Function2 r1 = androidx.compose.ui.node.HISPj7KHQ7.R7N8DF4OVS()
            androidx.compose.runtime.BsUTWEAMAI.OooO00o(r15, r1, r8)
            r8.OooOo0o()
            oOOO0O0O.o00oO0o.o0OoOo0 r1 = new oOOO0O0O.o00oO0o.o0OoOo0
            r1.<init>(r8)
            r7 = 2058660585(0x7ab4aae9, float:4.6903995E35)
            r12 = 0
            oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OooOOOo(r12, r11, r1, r8, r7)
            r1 = -2137368960(0xffffffff809a5680, float:-1.4173697E-38)
            r8.o0ooOO0(r1)
            r1 = -443225682(0xffffffffe594e9ae, float:-8.790261E22)
            r8.o0ooOO0(r1)
            int r1 = r4 >> 6
            r1 = r1 & 112(0x70, float:1.57E-43)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r5.invoke(r0, r8, r1)
            r0 = 0
            r8.OooOo(r0)
            r1 = 1
            oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OooOOoo(r8, r0, r0, r1, r0)
            r8.OooOo(r0)
            androidx.compose.material.ExposedDropdownMenuKt$ExposedDropdownMenuBox$4 r0 = new androidx.compose.material.ExposedDropdownMenuKt$ExposedDropdownMenuBox$4
            r0.<init>(r2, r9)
            r8.OooooO0(r0)
            androidx.compose.material.ExposedDropdownMenuKt$ExposedDropdownMenuBox$5 r0 = new androidx.compose.material.ExposedDropdownMenuKt$ExposedDropdownMenuBox$5
            r1 = r23
            r12 = r18
            r11 = r20
            r0.<init>(r10, r11, r1, r12)
            oOOO0O0O.o00oO0o.C3017OooOo.Wja3o2vx62(r10, r0, r8)
            r4 = r17
        L_0x0299:
            androidx.compose.runtime.OooO0Oo r0 = r8.OooOoo0()
            if (r0 != 0) goto L_0x02a0
            goto L_0x02ab
        L_0x02a0:
            androidx.compose.material.ExposedDropdownMenuKt$ExposedDropdownMenuBox$6 r8 = new androidx.compose.material.ExposedDropdownMenuKt$ExposedDropdownMenuBox$6
            r1 = r8
            r7 = r19
            r1.<init>(r2, r3, r4, r5, r6, r7)
            r0.OooOoO0(r8)
        L_0x02ab:
            return
        L_0x02ac:
            oOOO0O0O.HISPj7KHQ7.eyd3OXAZgV.OooOO0()
            r0 = 0
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material.ExposedDropdownMenuKt$ExposedDropdownMenuBox$6.invoke(oOOO0O0O.o00oO0o.cWbN6pumKk, int):void");
    }
}
