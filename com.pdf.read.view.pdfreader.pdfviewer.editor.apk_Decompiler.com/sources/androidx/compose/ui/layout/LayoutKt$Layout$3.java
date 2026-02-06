package androidx.compose.ui.layout;

import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o0000OO.C1178OooOO0o;
import oOOO0O0O.o0000OO.C1179OooOOOo;
import oOOO0O0O.o0000OO.OooO0O0;
import oOOO0O0O.o0000OO.OooOOO;
import oOOO0O0O.o000Ooo.C1483HISPj7KHQ7;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;

final class LayoutKt$Layout$3 extends Lambda implements Function2<C3061cWbN6pumKk, Integer, Unit> {
    final /* synthetic */ int $$changed;
    final /* synthetic */ int $$default;
    final /* synthetic */ Function2<C3061cWbN6pumKk, Integer, Unit> $content;
    final /* synthetic */ Function3<C1179OooOOOo, List<? extends OooO0O0>, Integer, Integer> $maxIntrinsicHeightMeasureBlock;
    final /* synthetic */ Function3<C1179OooOOOo, List<? extends OooO0O0>, Integer, Integer> $maxIntrinsicWidthMeasureBlock;
    final /* synthetic */ Function3<C1179OooOOOo, List<? extends C1178OooOO0o>, C1483HISPj7KHQ7, OooOOO> $measureBlock;
    final /* synthetic */ Function3<C1179OooOOOo, List<? extends OooO0O0>, Integer, Integer> $minIntrinsicHeightMeasureBlock;
    final /* synthetic */ Function3<C1179OooOOOo, List<? extends OooO0O0>, Integer, Integer> $minIntrinsicWidthMeasureBlock;
    final /* synthetic */ oOOO0O0O.o000000o.OooO0O0 $modifier;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public LayoutKt$Layout$3(Function2<? super C3061cWbN6pumKk, ? super Integer, Unit> function2, Function3<? super C1179OooOOOo, ? super List<? extends OooO0O0>, ? super Integer, Integer> function3, Function3<? super C1179OooOOOo, ? super List<? extends OooO0O0>, ? super Integer, Integer> function32, Function3<? super C1179OooOOOo, ? super List<? extends OooO0O0>, ? super Integer, Integer> function33, Function3<? super C1179OooOOOo, ? super List<? extends OooO0O0>, ? super Integer, Integer> function34, oOOO0O0O.o000000o.OooO0O0 oooO0O0, Function3<? super C1179OooOOOo, ? super List<? extends C1178OooOO0o>, ? super C1483HISPj7KHQ7, ? extends OooOOO> function35, int i, int i2) {
        super(2);
        this.$content = function2;
        this.$minIntrinsicWidthMeasureBlock = function3;
        this.$minIntrinsicHeightMeasureBlock = function32;
        this.$maxIntrinsicWidthMeasureBlock = function33;
        this.$maxIntrinsicHeightMeasureBlock = function34;
        this.$modifier = oooO0O0;
        this.$measureBlock = function35;
        this.$$changed = i;
        this.$$default = i2;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((C3061cWbN6pumKk) obj, ((Number) obj2).intValue());
        return Unit.INSTANCE;
    }

    /* JADX WARNING: Removed duplicated region for block: B:63:0x00d0  */
    /* JADX WARNING: Removed duplicated region for block: B:66:0x00d6  */
    /* JADX WARNING: Removed duplicated region for block: B:76:0x00f8  */
    /* JADX WARNING: Removed duplicated region for block: B:77:0x0101  */
    /* JADX WARNING: Removed duplicated region for block: B:88:0x01a7  */
    /* JADX WARNING: Removed duplicated region for block: B:92:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void invoke(oOOO0O0O.o00oO0o.C3061cWbN6pumKk r18, int r19) {
        /*
            r17 = this;
            r0 = r17
            kotlin.jvm.functions.Function2<oOOO0O0O.o00oO0o.cWbN6pumKk, java.lang.Integer, kotlin.Unit> r2 = r0.$content
            kotlin.jvm.functions.Function3<oOOO0O0O.o0000OO.OooOOOo, java.util.List<? extends oOOO0O0O.o0000OO.OooO0O0>, java.lang.Integer, java.lang.Integer> r9 = r0.$minIntrinsicWidthMeasureBlock
            kotlin.jvm.functions.Function3<oOOO0O0O.o0000OO.OooOOOo, java.util.List<? extends oOOO0O0O.o0000OO.OooO0O0>, java.lang.Integer, java.lang.Integer> r10 = r0.$minIntrinsicHeightMeasureBlock
            kotlin.jvm.functions.Function3<oOOO0O0O.o0000OO.OooOOOo, java.util.List<? extends oOOO0O0O.o0000OO.OooO0O0>, java.lang.Integer, java.lang.Integer> r11 = r0.$maxIntrinsicWidthMeasureBlock
            kotlin.jvm.functions.Function3<oOOO0O0O.o0000OO.OooOOOo, java.util.List<? extends oOOO0O0O.o0000OO.OooO0O0>, java.lang.Integer, java.lang.Integer> r12 = r0.$maxIntrinsicHeightMeasureBlock
            oOOO0O0O.o000000o.OooO0O0 r1 = r0.$modifier
            kotlin.jvm.functions.Function3<oOOO0O0O.o0000OO.OooOOOo, java.util.List<? extends oOOO0O0O.o0000OO.OooOO0o>, oOOO0O0O.o000Ooo.HISPj7KHQ7, oOOO0O0O.o0000OO.OooOOO> r13 = r0.$measureBlock
            int r3 = r0.$$changed
            r14 = r3 | 1
            int r15 = r0.$$default
            java.lang.String r4 = "content"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r2, r4)
            java.lang.String r4 = "minIntrinsicWidthMeasureBlock"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r9, r4)
            java.lang.String r4 = "minIntrinsicHeightMeasureBlock"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r10, r4)
            java.lang.String r4 = "maxIntrinsicWidthMeasureBlock"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r11, r4)
            java.lang.String r4 = "maxIntrinsicHeightMeasureBlock"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r12, r4)
            java.lang.String r4 = "measureBlock"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r13, r4)
            r8 = r18
            androidx.compose.runtime.DxDJysLV5r r8 = (androidx.compose.runtime.DxDJysLV5r) r8
            r4 = 1164819031(0x456dba57, float:3803.6462)
            r8.o0ooOOo(r4)
            r4 = r15 & 1
            if (r4 == 0) goto L_0x0045
            r3 = r3 | 7
            goto L_0x0055
        L_0x0045:
            r3 = r14 & 14
            if (r3 != 0) goto L_0x0054
            boolean r3 = r8.OooO0oO(r2)
            if (r3 == 0) goto L_0x0051
            r3 = 4
            goto L_0x0052
        L_0x0051:
            r3 = 2
        L_0x0052:
            r3 = r3 | r14
            goto L_0x0055
        L_0x0054:
            r3 = r14
        L_0x0055:
            r4 = r15 & 2
            if (r4 == 0) goto L_0x005c
            r3 = r3 | 48
            goto L_0x006c
        L_0x005c:
            r4 = r14 & 112(0x70, float:1.57E-43)
            if (r4 != 0) goto L_0x006c
            boolean r4 = r8.OooO0oO(r9)
            if (r4 == 0) goto L_0x0069
            r4 = 32
            goto L_0x006b
        L_0x0069:
            r4 = 16
        L_0x006b:
            r3 = r3 | r4
        L_0x006c:
            r4 = r15 & 4
            if (r4 == 0) goto L_0x0073
            r3 = r3 | 384(0x180, float:5.38E-43)
            goto L_0x0083
        L_0x0073:
            r4 = r14 & 896(0x380, float:1.256E-42)
            if (r4 != 0) goto L_0x0083
            boolean r4 = r8.OooO0oO(r10)
            if (r4 == 0) goto L_0x0080
            r4 = 256(0x100, float:3.59E-43)
            goto L_0x0082
        L_0x0080:
            r4 = 128(0x80, float:1.794E-43)
        L_0x0082:
            r3 = r3 | r4
        L_0x0083:
            r4 = r15 & 8
            if (r4 == 0) goto L_0x008a
            r3 = r3 | 3072(0xc00, float:4.305E-42)
            goto L_0x009a
        L_0x008a:
            r4 = r14 & 7168(0x1c00, float:1.0045E-41)
            if (r4 != 0) goto L_0x009a
            boolean r4 = r8.OooO0oO(r11)
            if (r4 == 0) goto L_0x0097
            r4 = 2048(0x800, float:2.87E-42)
            goto L_0x0099
        L_0x0097:
            r4 = 1024(0x400, float:1.435E-42)
        L_0x0099:
            r3 = r3 | r4
        L_0x009a:
            r4 = r15 & 16
            if (r4 == 0) goto L_0x00a1
            r3 = r3 | 24576(0x6000, float:3.4438E-41)
            goto L_0x00b3
        L_0x00a1:
            r4 = 57344(0xe000, float:8.0356E-41)
            r4 = r4 & r14
            if (r4 != 0) goto L_0x00b3
            boolean r4 = r8.OooO0oO(r12)
            if (r4 == 0) goto L_0x00b0
            r4 = 16384(0x4000, float:2.2959E-41)
            goto L_0x00b2
        L_0x00b0:
            r4 = 8192(0x2000, float:1.14794E-41)
        L_0x00b2:
            r3 = r3 | r4
        L_0x00b3:
            r4 = r15 & 32
            if (r4 == 0) goto L_0x00bb
            r5 = 196608(0x30000, float:2.75506E-40)
        L_0x00b9:
            r3 = r3 | r5
            goto L_0x00cc
        L_0x00bb:
            r5 = 458752(0x70000, float:6.42848E-40)
            r5 = r5 & r14
            if (r5 != 0) goto L_0x00cc
            boolean r5 = r8.OooO0oO(r1)
            if (r5 == 0) goto L_0x00c9
            r5 = 131072(0x20000, float:1.83671E-40)
            goto L_0x00b9
        L_0x00c9:
            r5 = 65536(0x10000, float:9.18355E-41)
            goto L_0x00b9
        L_0x00cc:
            r5 = r15 & 64
            if (r5 == 0) goto L_0x00d6
            r5 = 1572864(0x180000, float:2.204052E-39)
        L_0x00d2:
            r3 = r3 | r5
        L_0x00d3:
            r16 = r3
            goto L_0x00e7
        L_0x00d6:
            r5 = 3670016(0x380000, float:5.142788E-39)
            r5 = r5 & r14
            if (r5 != 0) goto L_0x00d3
            boolean r5 = r8.OooO0oO(r13)
            if (r5 == 0) goto L_0x00e4
            r5 = 1048576(0x100000, float:1.469368E-39)
            goto L_0x00d2
        L_0x00e4:
            r5 = 524288(0x80000, float:7.34684E-40)
            goto L_0x00d2
        L_0x00e7:
            r3 = 2995931(0x2db6db, float:4.198194E-39)
            r3 = r16 & r3
            r5 = 599186(0x92492, float:8.39638E-40)
            if (r3 != r5) goto L_0x0101
            boolean r3 = r8.OoooO0()
            if (r3 != 0) goto L_0x00f8
            goto L_0x0101
        L_0x00f8:
            r8.o0OoOo0()
            r7 = r1
            r19 = r15
            r15 = r8
            goto L_0x01a0
        L_0x0101:
            if (r4 == 0) goto L_0x0105
            oOOO0O0O.o000000o.OyIbF7L6XB r1 = oOOO0O0O.o000000o.OyIbF7L6XB.o0000OO0
        L_0x0105:
            oOOO0O0O.o0000OO.OooO0o r7 = new oOOO0O0O.o0000OO.OooO0o
            r3 = r7
            r4 = r13
            r5 = r9
            r6 = r10
            r0 = r7
            r7 = r11
            r19 = r15
            r15 = r8
            r8 = r12
            r3.<init>(r4, r5, r6, r7, r8)
            r3 = r16 & 14
            int r4 = r16 >> 12
            r4 = r4 & 112(0x70, float:1.57E-43)
            r3 = r3 | r4
            r4 = -1323940314(0xffffffffb1164626, float:-2.1867748E-9)
            java.lang.Object r4 = oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.R7N8DF4OVS(r15, r4)
            oOOO0O0O.o000Ooo.Wja3o2vx62 r4 = (oOOO0O0O.o000Ooo.C1491Wja3o2vx62) r4
            oOOO0O0O.o00oO0o.OoooOo0 r5 = androidx.compose.ui.platform.OooO0O0.OooO00o()
            java.lang.Object r5 = r15.OooOOOO(r5)
            androidx.compose.ui.unit.LayoutDirection r5 = (androidx.compose.ui.unit.LayoutDirection) r5
            oOOO0O0O.o00oO0o.OoooOo0 r6 = androidx.compose.ui.platform.OooO0O0.OooO0o0()
            java.lang.Object r6 = r15.OooOOOO(r6)
            oOOO0O0O.o0000Oo0.o00O0O r6 = (oOOO0O0O.o0000Oo0.o00O0O) r6
            androidx.compose.ui.node.HISPj7KHQ7 r7 = oOOO0O0O.o0000OOo.C1197HISPj7KHQ7.cWbN6pumKk
            r7.getClass()
            kotlin.jvm.functions.Function0 r7 = androidx.compose.ui.node.HISPj7KHQ7.HISPj7KHQ7()
            androidx.compose.runtime.internal.HISPj7KHQ7 r8 = androidx.compose.ui.layout.DxDJysLV5r.eyd3OXAZgV(r1)
            int r3 = r3 << 9
            r3 = r3 & 7168(0x1c00, float:1.0045E-41)
            r3 = r3 | 6
            r18 = r1
            oOOO0O0O.o00oO0o.DxDJysLV5r r1 = r15.Oooo00O()
            boolean r1 = r1 instanceof oOOO0O0O.o00oO0o.C2996DxDJysLV5r
            if (r1 == 0) goto L_0x01b9
            r15.o0OOO0o()
            boolean r1 = r15.Oooo()
            if (r1 == 0) goto L_0x0162
            r15.OooOOOo(r7)
            goto L_0x0165
        L_0x0162:
            r15.o00000()
        L_0x0165:
            r15.OooOOoo()
            kotlin.jvm.functions.Function2 r1 = androidx.compose.ui.node.HISPj7KHQ7.DxDJysLV5r()
            androidx.compose.runtime.BsUTWEAMAI.OooO00o(r0, r1, r15)
            kotlin.jvm.functions.Function2 r0 = androidx.compose.ui.node.HISPj7KHQ7.Wja3o2vx62()
            androidx.compose.runtime.BsUTWEAMAI.OooO00o(r4, r0, r15)
            kotlin.jvm.functions.Function2 r0 = androidx.compose.ui.node.HISPj7KHQ7.eyd3OXAZgV()
            androidx.compose.runtime.BsUTWEAMAI.OooO00o(r5, r0, r15)
            kotlin.jvm.functions.Function2 r0 = androidx.compose.ui.node.HISPj7KHQ7.R7N8DF4OVS()
            androidx.compose.runtime.BsUTWEAMAI.OooO00o(r6, r0, r15)
            r15.OooOo0o()
            oOOO0O0O.o00oO0o.o0OoOo0 r0 = new oOOO0O0O.o00oO0o.o0OoOo0
            r0.<init>(r15)
            r1 = 0
            r4 = 2058660585(0x7ab4aae9, float:4.6903995E35)
            oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OooOOOo(r1, r8, r0, r15, r4)
            int r0 = r3 >> 9
            r0 = r0 & 14
            r3 = 1
            oOOO0O0O.o000ooo0.OooOOO0.OooOO0o(r0, r2, r15, r1, r3)
            r15.OooOo(r1)
            r7 = r18
        L_0x01a0:
            androidx.compose.runtime.OooO0Oo r0 = r15.OooOoo0()
            if (r0 != 0) goto L_0x01a7
            goto L_0x01b8
        L_0x01a7:
            androidx.compose.ui.layout.LayoutKt$Layout$3 r15 = new androidx.compose.ui.layout.LayoutKt$Layout$3
            r1 = r15
            r3 = r9
            r4 = r10
            r5 = r11
            r6 = r12
            r8 = r13
            r9 = r14
            r10 = r19
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9, r10)
            r0.OooOoO0(r15)
        L_0x01b8:
            return
        L_0x01b9:
            oOOO0O0O.HISPj7KHQ7.eyd3OXAZgV.OooOO0()
            r0 = 0
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.layout.LayoutKt$Layout$3.invoke(oOOO0O0O.o00oO0o.cWbN6pumKk, int):void");
    }
}
