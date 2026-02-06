package androidx.compose.material;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.OooooOo.C0974OooOoo;
import oOOO0O0O.o000000o.OooO0O0;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;

final class AppBarKt$TopAppBar$2 extends Lambda implements Function2<C3061cWbN6pumKk, Integer, Unit> {
    final /* synthetic */ int $$changed;
    final /* synthetic */ int $$default;
    final /* synthetic */ Function3<C0974OooOoo, C3061cWbN6pumKk, Integer, Unit> $actions;
    final /* synthetic */ long $backgroundColor;
    final /* synthetic */ long $contentColor;
    final /* synthetic */ float $elevation;
    final /* synthetic */ OooO0O0 $modifier;
    final /* synthetic */ Function2<C3061cWbN6pumKk, Integer, Unit> $navigationIcon;
    final /* synthetic */ Function2<C3061cWbN6pumKk, Integer, Unit> $title;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public AppBarKt$TopAppBar$2(Function2<? super C3061cWbN6pumKk, ? super Integer, Unit> function2, OooO0O0 oooO0O0, Function2<? super C3061cWbN6pumKk, ? super Integer, Unit> function22, Function3<? super C0974OooOoo, ? super C3061cWbN6pumKk, ? super Integer, Unit> function3, long j, long j2, float f, int i, int i2) {
        super(2);
        this.$title = function2;
        this.$modifier = oooO0O0;
        this.$navigationIcon = function22;
        this.$actions = function3;
        this.$backgroundColor = j;
        this.$contentColor = j2;
        this.$elevation = f;
        this.$$changed = i;
        this.$$default = i2;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((C3061cWbN6pumKk) obj, ((Number) obj2).intValue());
        return Unit.INSTANCE;
    }

    /* JADX WARNING: Removed duplicated region for block: B:104:0x0197  */
    /* JADX WARNING: Removed duplicated region for block: B:106:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:74:0x00e7  */
    /* JADX WARNING: Removed duplicated region for block: B:75:0x00f4  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void invoke(oOOO0O0O.o00oO0o.C3061cWbN6pumKk r30, int r31) {
        /*
            r29 = this;
            r0 = r29
            r1 = 2
            kotlin.jvm.functions.Function2<oOOO0O0O.o00oO0o.cWbN6pumKk, java.lang.Integer, kotlin.Unit> r6 = r0.$title
            oOOO0O0O.o000000o.OooO0O0 r5 = r0.$modifier
            kotlin.jvm.functions.Function2<oOOO0O0O.o00oO0o.cWbN6pumKk, java.lang.Integer, kotlin.Unit> r7 = r0.$navigationIcon
            kotlin.jvm.functions.Function3<oOOO0O0O.OooooOo.OooOoo, oOOO0O0O.o00oO0o.cWbN6pumKk, java.lang.Integer, kotlin.Unit> r8 = r0.$actions
            long r9 = r0.$backgroundColor
            long r11 = r0.$contentColor
            float r13 = r0.$elevation
            int r14 = r0.$$changed
            r15 = r14 | 1
            int r4 = r0.$$default
            int r16 = androidx.compose.material.BsUTWEAMAI.HISPj7KHQ7
            java.lang.String r3 = "title"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r6, r3)
            r3 = r30
            androidx.compose.runtime.DxDJysLV5r r3 = (androidx.compose.runtime.DxDJysLV5r) r3
            r2 = -2087748139(0xffffffff838f7dd5, float:-8.433674E-37)
            r3.o0ooOOo(r2)
            r2 = r4 & 1
            if (r2 == 0) goto L_0x002f
            r2 = r14 | 7
            goto L_0x003f
        L_0x002f:
            r2 = r15 & 14
            if (r2 != 0) goto L_0x003e
            boolean r2 = r3.OooO0oO(r6)
            if (r2 == 0) goto L_0x003b
            r2 = 4
            goto L_0x003c
        L_0x003b:
            r2 = r1
        L_0x003c:
            r2 = r2 | r15
            goto L_0x003f
        L_0x003e:
            r2 = r15
        L_0x003f:
            r1 = r1 & r4
            if (r1 == 0) goto L_0x0046
            r2 = r2 | 48
        L_0x0044:
            r14 = 4
            goto L_0x0057
        L_0x0046:
            r14 = r15 & 112(0x70, float:1.57E-43)
            if (r14 != 0) goto L_0x0044
            boolean r14 = r3.OooO0oO(r5)
            if (r14 == 0) goto L_0x0053
            r14 = 32
            goto L_0x0055
        L_0x0053:
            r14 = 16
        L_0x0055:
            r2 = r2 | r14
            goto L_0x0044
        L_0x0057:
            r14 = r14 & r4
            if (r14 == 0) goto L_0x005d
            r2 = r2 | 384(0x180, float:5.38E-43)
            goto L_0x006d
        L_0x005d:
            r0 = r15 & 896(0x380, float:1.256E-42)
            if (r0 != 0) goto L_0x006d
            boolean r0 = r3.OooO0oO(r7)
            if (r0 == 0) goto L_0x006a
            r0 = 256(0x100, float:3.59E-43)
            goto L_0x006c
        L_0x006a:
            r0 = 128(0x80, float:1.794E-43)
        L_0x006c:
            r2 = r2 | r0
        L_0x006d:
            r0 = r4 & 8
            if (r0 == 0) goto L_0x0076
            r2 = r2 | 3072(0xc00, float:4.305E-42)
            r17 = r5
            goto L_0x0088
        L_0x0076:
            r17 = r5
            r5 = r15 & 7168(0x1c00, float:1.0045E-41)
            if (r5 != 0) goto L_0x0088
            boolean r5 = r3.OooO0oO(r8)
            if (r5 == 0) goto L_0x0085
            r5 = 2048(0x800, float:2.87E-42)
            goto L_0x0087
        L_0x0085:
            r5 = 1024(0x400, float:1.435E-42)
        L_0x0087:
            r2 = r2 | r5
        L_0x0088:
            r5 = 57344(0xe000, float:8.0356E-41)
            r5 = r5 & r15
            if (r5 != 0) goto L_0x00a0
            r5 = 16
            r18 = r4 & 16
            if (r18 != 0) goto L_0x009d
            boolean r5 = r3.OooO0o(r9)
            if (r5 == 0) goto L_0x009d
            r5 = 16384(0x4000, float:2.2959E-41)
            goto L_0x009f
        L_0x009d:
            r5 = 8192(0x2000, float:1.14794E-41)
        L_0x009f:
            r2 = r2 | r5
        L_0x00a0:
            r5 = 458752(0x70000, float:6.42848E-40)
            r18 = r15 & r5
            if (r18 != 0) goto L_0x00b9
            r18 = 32
            r19 = r4 & 32
            if (r19 != 0) goto L_0x00b5
            boolean r18 = r3.OooO0o(r11)
            if (r18 == 0) goto L_0x00b5
            r18 = 131072(0x20000, float:1.83671E-40)
            goto L_0x00b7
        L_0x00b5:
            r18 = 65536(0x10000, float:9.18355E-41)
        L_0x00b7:
            r2 = r2 | r18
        L_0x00b9:
            r18 = r4 & 64
            if (r18 == 0) goto L_0x00c2
            r19 = 1572864(0x180000, float:2.204052E-39)
        L_0x00bf:
            r2 = r2 | r19
            goto L_0x00d4
        L_0x00c2:
            r19 = 3670016(0x380000, float:5.142788E-39)
            r19 = r15 & r19
            if (r19 != 0) goto L_0x00d4
            boolean r19 = r3.OooO0Oo(r13)
            if (r19 == 0) goto L_0x00d1
            r19 = 1048576(0x100000, float:1.469368E-39)
            goto L_0x00bf
        L_0x00d1:
            r19 = 524288(0x80000, float:7.34684E-40)
            goto L_0x00bf
        L_0x00d4:
            r19 = 2995931(0x2db6db, float:4.198194E-39)
            r5 = r2 & r19
            r19 = r7
            r7 = 599186(0x92492, float:8.39638E-40)
            if (r5 != r7) goto L_0x00f4
            boolean r5 = r3.OoooO0()
            if (r5 != 0) goto L_0x00e7
            goto L_0x00f4
        L_0x00e7:
            r3.o0OoOo0()
            r14 = r13
            r7 = r17
            r12 = r11
            r10 = r9
            r9 = r8
            r8 = r19
            goto L_0x0190
        L_0x00f4:
            r3.o00O0O()
            boolean r5 = r3.Oooo0oO()
            r7 = -458753(0xfffffffffff8ffff, float:NaN)
            r20 = -57345(0xffffffffffff1fff, float:NaN)
            if (r5 == 0) goto L_0x013b
            if (r1 == 0) goto L_0x0108
            oOOO0O0O.o000000o.OyIbF7L6XB r5 = oOOO0O0O.o000000o.OyIbF7L6XB.o0000OO0
            goto L_0x010a
        L_0x0108:
            r5 = r17
        L_0x010a:
            if (r14 == 0) goto L_0x010e
            r1 = 0
            goto L_0x0110
        L_0x010e:
            r1 = r19
        L_0x0110:
            if (r0 == 0) goto L_0x0114
            androidx.compose.runtime.internal.HISPj7KHQ7 r8 = androidx.compose.material.C0303OooO0Oo.HISPj7KHQ7
        L_0x0114:
            r0 = 16
            r0 = r0 & r4
            if (r0 == 0) goto L_0x0129
            oOOO0O0O.o00oO0o.OoooOo0 r0 = androidx.compose.material.OooO0OO.eyd3OXAZgV()
            java.lang.Object r0 = r3.OooOOOO(r0)
            oOOO0O0O.o00Ooo.OooOO0O r0 = (oOOO0O0O.o00Ooo.C2552OooOO0O) r0
            long r9 = androidx.compose.material.OooO0OO.DxDJysLV5r(r0)
            r2 = r2 & r20
        L_0x0129:
            r0 = 32
            r0 = r0 & r4
            if (r0 == 0) goto L_0x0133
            long r11 = androidx.compose.material.OooO0OO.Wja3o2vx62(r9, r3)
            r2 = r2 & r7
        L_0x0133:
            if (r18 == 0) goto L_0x0139
            float r13 = oOOO0O0O.o00Ooo.C2541HISPj7KHQ7.eyd3OXAZgV()
        L_0x0139:
            r7 = r1
            goto L_0x014f
        L_0x013b:
            r3.o0OoOo0()
            r0 = 16
            r0 = r0 & r4
            if (r0 == 0) goto L_0x0145
            r2 = r2 & r20
        L_0x0145:
            r0 = 32
            r0 = r0 & r4
            if (r0 == 0) goto L_0x014b
            r2 = r2 & r7
        L_0x014b:
            r5 = r17
            r7 = r19
        L_0x014f:
            r3.OooOoO0()
            oOOO0O0O.OooooOo.OooOoO r22 = oOOO0O0O.o00Ooo.C2541HISPj7KHQ7.Wja3o2vx62()
            oOOO0O0O.o00000Oo.Oooo0o r23 = oOOO0O0O.o00000Oo.Oooo000.HISPj7KHQ7()
            androidx.compose.material.AppBarKt$TopAppBar$1 r0 = new androidx.compose.material.AppBarKt$TopAppBar$1
            r0.<init>(r7, r2, r6, r8)
            r1 = -1484077694(0xffffffffa78ac582, float:-3.8516833E-15)
            androidx.compose.runtime.internal.HISPj7KHQ7 r25 = oOOO0O0O.o0O0O00.HISPj7KHQ7.Wja3o2vx62(r3, r1, r0)
            int r0 = r2 >> 12
            r1 = r0 & 14
            r14 = 1600512(0x186c00, float:2.242795E-39)
            r1 = r1 | r14
            r14 = r0 & 112(0x70, float:1.57E-43)
            r1 = r1 | r14
            r0 = r0 & 896(0x380, float:1.256E-42)
            r0 = r0 | r1
            int r1 = r2 << 12
            r2 = 458752(0x70000, float:6.42848E-40)
            r1 = r1 & r2
            r27 = r0 | r1
            r28 = 0
            r17 = r9
            r19 = r11
            r21 = r13
            r24 = r5
            r26 = r3
            androidx.compose.material.BsUTWEAMAI.HISPj7KHQ7(r17, r19, r21, r22, r23, r24, r25, r26, r27, r28)
            r14 = r13
            r12 = r11
            r10 = r9
            r9 = r8
            r8 = r7
            r7 = r5
        L_0x0190:
            androidx.compose.runtime.OooO0Oo r0 = r3.OooOoo0()
            if (r0 != 0) goto L_0x0197
            goto L_0x01a2
        L_0x0197:
            androidx.compose.material.AppBarKt$TopAppBar$2 r1 = new androidx.compose.material.AppBarKt$TopAppBar$2
            r5 = r1
            r16 = r4
            r5.<init>(r6, r7, r8, r9, r10, r12, r14, r15, r16)
            r0.OooOoO0(r1)
        L_0x01a2:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material.AppBarKt$TopAppBar$2.invoke(oOOO0O0O.o00oO0o.cWbN6pumKk, int):void");
    }
}
