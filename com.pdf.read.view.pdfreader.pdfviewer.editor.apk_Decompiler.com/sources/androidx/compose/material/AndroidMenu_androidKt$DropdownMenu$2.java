package androidx.compose.material;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.OooooOo.C0947OooO;
import oOOO0O0O.o000000o.OooO0O0;
import oOOO0O0O.o000O00.OooO0OO;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;

final class AndroidMenu_androidKt$DropdownMenu$2 extends Lambda implements Function2<C3061cWbN6pumKk, Integer, Unit> {
    final /* synthetic */ int $$changed;
    final /* synthetic */ int $$default;
    final /* synthetic */ Function3<C0947OooO, C3061cWbN6pumKk, Integer, Unit> $content;
    final /* synthetic */ boolean $expanded;
    final /* synthetic */ OooO0O0 $modifier;
    final /* synthetic */ long $offset;
    final /* synthetic */ Function0<Unit> $onDismissRequest;
    final /* synthetic */ OooO0OO $properties;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public AndroidMenu_androidKt$DropdownMenu$2(boolean z, Function0<Unit> function0, OooO0O0 oooO0O0, long j, OooO0OO oooO0OO, Function3<? super C0947OooO, ? super C3061cWbN6pumKk, ? super Integer, Unit> function3, int i, int i2) {
        super(2);
        this.$expanded = z;
        this.$onDismissRequest = function0;
        this.$modifier = oooO0O0;
        this.$offset = j;
        this.$properties = oooO0OO;
        this.$content = function3;
        this.$$changed = i;
        this.$$default = i2;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((C3061cWbN6pumKk) obj, ((Number) obj2).intValue());
        return Unit.INSTANCE;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:77:0x0103, code lost:
        if ((r7 & 16) != 0) goto L_0x00f4;
     */
    /* JADX WARNING: Removed duplicated region for block: B:100:0x01ee  */
    /* JADX WARNING: Removed duplicated region for block: B:102:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:64:0x00c3  */
    /* JADX WARNING: Removed duplicated region for block: B:65:0x00d0  */
    /* JADX WARNING: Removed duplicated region for block: B:80:0x0119  */
    /* JADX WARNING: Removed duplicated region for block: B:85:0x0149  */
    /* JADX WARNING: Removed duplicated region for block: B:86:0x0151  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void invoke(oOOO0O0O.o00oO0o.C3061cWbN6pumKk r22, int r23) {
        /*
            r21 = this;
            r0 = r21
            boolean r2 = r0.$expanded
            kotlin.jvm.functions.Function0<kotlin.Unit> r10 = r0.$onDismissRequest
            oOOO0O0O.o000000o.OooO0O0 r1 = r0.$modifier
            long r3 = r0.$offset
            oOOO0O0O.o000O00.OooO0OO r5 = r0.$properties
            kotlin.jvm.functions.Function3<oOOO0O0O.OooooOo.OooO, oOOO0O0O.o00oO0o.cWbN6pumKk, java.lang.Integer, kotlin.Unit> r9 = r0.$content
            int r6 = r0.$$changed
            r8 = r6 | 1
            int r7 = r0.$$default
            java.lang.String r11 = "onDismissRequest"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r10, r11)
            java.lang.String r11 = "content"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r9, r11)
            r15 = r22
            androidx.compose.runtime.DxDJysLV5r r15 = (androidx.compose.runtime.DxDJysLV5r) r15
            r11 = -840283139(0xffffffffcdea4bfd, float:-4.91356064E8)
            r15.o0ooOOo(r11)
            r11 = r7 & 1
            if (r11 == 0) goto L_0x002f
            r6 = r6 | 7
            goto L_0x003f
        L_0x002f:
            r6 = r8 & 14
            if (r6 != 0) goto L_0x003e
            boolean r6 = r15.OooO0oo(r2)
            if (r6 == 0) goto L_0x003b
            r6 = 4
            goto L_0x003c
        L_0x003b:
            r6 = 2
        L_0x003c:
            r6 = r6 | r8
            goto L_0x003f
        L_0x003e:
            r6 = r8
        L_0x003f:
            r11 = r7 & 2
            if (r11 == 0) goto L_0x0046
            r6 = r6 | 48
            goto L_0x0056
        L_0x0046:
            r11 = r8 & 112(0x70, float:1.57E-43)
            if (r11 != 0) goto L_0x0056
            boolean r11 = r15.OooO0oO(r10)
            if (r11 == 0) goto L_0x0053
            r11 = 32
            goto L_0x0055
        L_0x0053:
            r11 = 16
        L_0x0055:
            r6 = r6 | r11
        L_0x0056:
            r11 = r7 & 4
            if (r11 == 0) goto L_0x005d
            r6 = r6 | 384(0x180, float:5.38E-43)
            goto L_0x006d
        L_0x005d:
            r12 = r8 & 896(0x380, float:1.256E-42)
            if (r12 != 0) goto L_0x006d
            boolean r12 = r15.OooO0oO(r1)
            if (r12 == 0) goto L_0x006a
            r12 = 256(0x100, float:3.59E-43)
            goto L_0x006c
        L_0x006a:
            r12 = 128(0x80, float:1.794E-43)
        L_0x006c:
            r6 = r6 | r12
        L_0x006d:
            r12 = r7 & 8
            if (r12 == 0) goto L_0x0074
            r6 = r6 | 3072(0xc00, float:4.305E-42)
            goto L_0x0084
        L_0x0074:
            r13 = r8 & 7168(0x1c00, float:1.0045E-41)
            if (r13 != 0) goto L_0x0084
            boolean r13 = r15.OooO0o(r3)
            if (r13 == 0) goto L_0x0081
            r13 = 2048(0x800, float:2.87E-42)
            goto L_0x0083
        L_0x0081:
            r13 = 1024(0x400, float:1.435E-42)
        L_0x0083:
            r6 = r6 | r13
        L_0x0084:
            r13 = 57344(0xe000, float:8.0356E-41)
            r13 = r13 & r8
            if (r13 != 0) goto L_0x009a
            r13 = r7 & 16
            if (r13 != 0) goto L_0x0097
            boolean r13 = r15.OooO0oO(r5)
            if (r13 == 0) goto L_0x0097
            r13 = 16384(0x4000, float:2.2959E-41)
            goto L_0x0099
        L_0x0097:
            r13 = 8192(0x2000, float:1.14794E-41)
        L_0x0099:
            r6 = r6 | r13
        L_0x009a:
            r13 = r7 & 32
            if (r13 == 0) goto L_0x00a2
            r13 = 196608(0x30000, float:2.75506E-40)
        L_0x00a0:
            r6 = r6 | r13
            goto L_0x00b3
        L_0x00a2:
            r13 = 458752(0x70000, float:6.42848E-40)
            r13 = r13 & r8
            if (r13 != 0) goto L_0x00b3
            boolean r13 = r15.OooO0oO(r9)
            if (r13 == 0) goto L_0x00b0
            r13 = 131072(0x20000, float:1.83671E-40)
            goto L_0x00a0
        L_0x00b0:
            r13 = 65536(0x10000, float:9.18355E-41)
            goto L_0x00a0
        L_0x00b3:
            r13 = 374491(0x5b6db, float:5.24774E-40)
            r13 = r13 & r6
            r14 = 74898(0x12492, float:1.04954E-40)
            if (r13 != r14) goto L_0x00d0
            boolean r13 = r15.OoooO0()
            if (r13 != 0) goto L_0x00c3
            goto L_0x00d0
        L_0x00c3:
            r15.o0OoOo0()
            r11 = r7
            r16 = r8
            r12 = r9
            r0 = r15
            r7 = r5
            r5 = r3
            r4 = r1
            goto L_0x01e7
        L_0x00d0:
            r15.o00O0O()
            boolean r13 = r15.Oooo0oO()
            r14 = 0
            r16 = -57345(0xffffffffffff1fff, float:NaN)
            if (r13 == 0) goto L_0x00fe
            if (r11 == 0) goto L_0x00e1
            oOOO0O0O.o000000o.OyIbF7L6XB r1 = oOOO0O0O.o000000o.OyIbF7L6XB.o0000OO0
        L_0x00e1:
            if (r12 == 0) goto L_0x00e8
            float r3 = (float) r14
            long r3 = oOOO0O0O.oO0oOoO0.C8368OooOo0o.OooO00o(r3, r3)
        L_0x00e8:
            r11 = r7 & 16
            if (r11 == 0) goto L_0x00f6
            oOOO0O0O.o000O00.OooO0OO r5 = new oOOO0O0O.o000O00.OooO0OO
            r11 = 62
            r12 = 1
            r5.<init>(r11, r12, r14)
        L_0x00f4:
            r6 = r6 & r16
        L_0x00f6:
            r17 = r5
            r19 = r3
            r3 = r6
            r5 = r19
            goto L_0x0106
        L_0x00fe:
            r15.o0OoOo0()
            r11 = r7 & 16
            if (r11 == 0) goto L_0x00f6
            goto L_0x00f4
        L_0x0106:
            r15.OooOoO0()
            r4 = -492369756(0xffffffffe2a708a4, float:-1.5406144E21)
            r15.o0ooOO0(r4)
            java.lang.Object r11 = r15.OooooOo()
            java.lang.Object r12 = oOOO0O0O.o00oO0o.C3058R7N8DF4OVS.HISPj7KHQ7()
            if (r11 != r12) goto L_0x0123
            oOOO0O0O.Ooooo00.OooOo0 r11 = new oOOO0O0O.Ooooo00.OooOo0
            java.lang.Boolean r12 = java.lang.Boolean.FALSE
            r11.<init>(r12)
            r15.o000000(r11)
        L_0x0123:
            r15.OooOo(r14)
            r12 = r11
            oOOO0O0O.Ooooo00.OooOo0 r12 = (oOOO0O0O.Ooooo00.C0853OooOo0) r12
            java.lang.Boolean r11 = java.lang.Boolean.valueOf(r2)
            r12.BsUTWEAMAI(r11)
            java.lang.Object r11 = r12.HISPj7KHQ7()
            java.lang.Boolean r11 = (java.lang.Boolean) r11
            boolean r11 = r11.booleanValue()
            if (r11 != 0) goto L_0x0151
            java.lang.Object r11 = r12.Wja3o2vx62()
            java.lang.Boolean r11 = (java.lang.Boolean) r11
            boolean r11 = r11.booleanValue()
            if (r11 == 0) goto L_0x0149
            goto L_0x0151
        L_0x0149:
            r11 = r7
            r16 = r8
            r12 = r9
            r0 = r15
            r14 = r5
            goto L_0x01e3
        L_0x0151:
            r15.o0ooOO0(r4)
            java.lang.Object r4 = r15.OooooOo()
            java.lang.Object r11 = oOOO0O0O.o00oO0o.C3058R7N8DF4OVS.HISPj7KHQ7()
            if (r4 != r11) goto L_0x0176
            r22 = r15
            long r14 = oOOO0O0O.o00000Oo.C1120OoooO0O.Center
            oOOO0O0O.o00000Oo.OoooO0O r4 = new oOOO0O0O.o00000Oo.OoooO0O
            r4.<init>(r14)
            oOOO0O0O.o00oO0o.Oooo00o r11 = oOOO0O0O.o00oO0o.C3031Oooo00o.o0000Oo
            androidx.compose.runtime.ParcelableSnapshotMutableState r4 = androidx.compose.runtime.BsUTWEAMAI.cWbN6pumKk(r4, r11)
            r15 = r22
            r15.o000000(r4)
            r11 = 0
            goto L_0x0177
        L_0x0176:
            r11 = r14
        L_0x0177:
            r15.OooOo(r11)
            r13 = r4
            oOOO0O0O.o00oO0o.Oooo0oO r13 = (oOOO0O0O.o00oO0o.C3036Oooo0oO) r13
            oOOO0O0O.o00oO0o.OoooOo0 r4 = androidx.compose.ui.platform.OooO0O0.BsUTWEAMAI()
            java.lang.Object r4 = r15.OooOOOO(r4)
            oOOO0O0O.o000Ooo.Wja3o2vx62 r4 = (oOOO0O0O.o000Ooo.C1491Wja3o2vx62) r4
            r11 = 1157296644(0x44faf204, float:2007.563)
            r15.o0ooOO0(r11)
            boolean r11 = r15.OooO0oO(r13)
            java.lang.Object r14 = r15.OooooOo()
            if (r11 != 0) goto L_0x01a0
            java.lang.Object r11 = oOOO0O0O.o00oO0o.C3058R7N8DF4OVS.HISPj7KHQ7()
            if (r14 != r11) goto L_0x019e
            goto L_0x01a0
        L_0x019e:
            r11 = 0
            goto L_0x01a9
        L_0x01a0:
            androidx.compose.material.AndroidMenu_androidKt$DropdownMenu$popupPositionProvider$1$1 r14 = new androidx.compose.material.AndroidMenu_androidKt$DropdownMenu$popupPositionProvider$1$1
            r14.<init>(r13)
            r15.o000000(r14)
            goto L_0x019e
        L_0x01a9:
            r15.OooOo(r11)
            kotlin.jvm.functions.Function2 r14 = (kotlin.jvm.functions.Function2) r14
            oOOO0O0O.o00Ooo.OooOoO r11 = new oOOO0O0O.o00Ooo.OooOoO
            r11.<init>(r5, r4, r14)
            androidx.compose.material.AndroidMenu_androidKt$DropdownMenu$1 r4 = new androidx.compose.material.AndroidMenu_androidKt$DropdownMenu$1
            r18 = r11
            r11 = r4
            r14 = r1
            r0 = r15
            r15 = r9
            r16 = r3
            r11.<init>(r12, r13, r14, r15, r16)
            r11 = 79632374(0x4bf17f6, float:4.492589E-36)
            androidx.compose.runtime.internal.HISPj7KHQ7 r11 = oOOO0O0O.o0O0O00.HISPj7KHQ7.Wja3o2vx62(r0, r11, r4)
            r4 = r3 & 112(0x70, float:1.57E-43)
            r4 = r4 | 3072(0xc00, float:4.305E-42)
            int r3 = r3 >> 6
            r3 = r3 & 896(0x380, float:1.256E-42)
            r12 = r4 | r3
            r13 = 0
            r3 = r18
            r4 = r10
            r14 = r5
            r5 = r17
            r6 = r11
            r11 = r7
            r7 = r0
            r16 = r8
            r8 = r12
            r12 = r9
            r9 = r13
            androidx.compose.ui.window.DxDJysLV5r.HISPj7KHQ7(r3, r4, r5, r6, r7, r8, r9)
        L_0x01e3:
            r4 = r1
            r5 = r14
            r7 = r17
        L_0x01e7:
            androidx.compose.runtime.OooO0Oo r0 = r0.OooOoo0()
            if (r0 != 0) goto L_0x01ee
            goto L_0x01fc
        L_0x01ee:
            androidx.compose.material.AndroidMenu_androidKt$DropdownMenu$2 r13 = new androidx.compose.material.AndroidMenu_androidKt$DropdownMenu$2
            r1 = r13
            r3 = r10
            r8 = r12
            r9 = r16
            r10 = r11
            r1.<init>(r2, r3, r4, r5, r7, r8, r9, r10)
            r0.OooOoO0(r13)
        L_0x01fc:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material.AndroidMenu_androidKt$DropdownMenu$2.invoke(oOOO0O0O.o00oO0o.cWbN6pumKk, int):void");
    }
}
