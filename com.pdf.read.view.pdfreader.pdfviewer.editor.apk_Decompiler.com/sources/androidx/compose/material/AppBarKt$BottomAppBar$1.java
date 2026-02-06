package androidx.compose.material;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.OooooOo.C0971OooOoO;
import oOOO0O0O.OooooOo.C0974OooOoo;
import oOOO0O0O.o000000o.OooO0O0;
import oOOO0O0O.o00000Oo.C1113Oooo0o;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;

final class AppBarKt$BottomAppBar$1 extends Lambda implements Function2<C3061cWbN6pumKk, Integer, Unit> {
    final /* synthetic */ int $$changed;
    final /* synthetic */ int $$default;
    final /* synthetic */ long $backgroundColor;
    final /* synthetic */ Function3<C0974OooOoo, C3061cWbN6pumKk, Integer, Unit> $content;
    final /* synthetic */ long $contentColor;
    final /* synthetic */ C0971OooOoO $contentPadding;
    final /* synthetic */ C1113Oooo0o $cutoutShape;
    final /* synthetic */ float $elevation;
    final /* synthetic */ OooO0O0 $modifier;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public AppBarKt$BottomAppBar$1(OooO0O0 oooO0O0, long j, long j2, C1113Oooo0o oooo0o, float f, C0971OooOoO oooOoO, Function3<? super C0974OooOoo, ? super C3061cWbN6pumKk, ? super Integer, Unit> function3, int i, int i2) {
        super(2);
        this.$modifier = oooO0O0;
        this.$backgroundColor = j;
        this.$contentColor = j2;
        this.$cutoutShape = oooo0o;
        this.$elevation = f;
        this.$contentPadding = oooOoO;
        this.$content = function3;
        this.$$changed = i;
        this.$$default = i2;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((C3061cWbN6pumKk) obj, ((Number) obj2).intValue());
        return Unit.INSTANCE;
    }

    /* JADX WARNING: Removed duplicated region for block: B:113:0x01b3  */
    /* JADX WARNING: Removed duplicated region for block: B:115:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:63:0x00c3  */
    /* JADX WARNING: Removed duplicated region for block: B:65:0x00c8  */
    /* JADX WARNING: Removed duplicated region for block: B:75:0x00ed  */
    /* JADX WARNING: Removed duplicated region for block: B:76:0x00ff  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void invoke(oOOO0O0O.o00oO0o.C3061cWbN6pumKk r28, int r29) {
        /*
            r27 = this;
            r0 = r27
            oOOO0O0O.o000000o.OooO0O0 r5 = r0.$modifier
            long r6 = r0.$backgroundColor
            long r8 = r0.$contentColor
            oOOO0O0O.o00000Oo.Oooo0o r10 = r0.$cutoutShape
            float r11 = r0.$elevation
            oOOO0O0O.OooooOo.OooOoO r12 = r0.$contentPadding
            kotlin.jvm.functions.Function3<oOOO0O0O.OooooOo.OooOoo, oOOO0O0O.o00oO0o.cWbN6pumKk, java.lang.Integer, kotlin.Unit> r15 = r0.$content
            int r13 = r0.$$changed
            r14 = 1
            r2 = r13 | 1
            int r1 = r0.$$default
            int r17 = androidx.compose.material.BsUTWEAMAI.HISPj7KHQ7
            java.lang.String r4 = "content"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r15, r4)
            r4 = r28
            androidx.compose.runtime.DxDJysLV5r r4 = (androidx.compose.runtime.DxDJysLV5r) r4
            r3 = -1651948973(0xffffffff9d894253, float:-3.6332176E-21)
            r4.o0ooOOo(r3)
            r3 = r1 & 1
            if (r3 == 0) goto L_0x002f
            r13 = r13 | 7
            goto L_0x003f
        L_0x002f:
            r13 = r2 & 14
            if (r13 != 0) goto L_0x003e
            boolean r13 = r4.OooO0oO(r5)
            if (r13 == 0) goto L_0x003b
            r13 = 4
            goto L_0x003c
        L_0x003b:
            r13 = 2
        L_0x003c:
            r13 = r13 | r2
            goto L_0x003f
        L_0x003e:
            r13 = r2
        L_0x003f:
            r19 = r2 & 112(0x70, float:1.57E-43)
            if (r19 != 0) goto L_0x0056
            r18 = 2
            r19 = r1 & 2
            if (r19 != 0) goto L_0x0052
            boolean r19 = r4.OooO0o(r6)
            if (r19 == 0) goto L_0x0052
            r19 = 32
            goto L_0x0054
        L_0x0052:
            r19 = 16
        L_0x0054:
            r13 = r13 | r19
        L_0x0056:
            r14 = r2 & 896(0x380, float:1.256E-42)
            if (r14 != 0) goto L_0x006b
            r14 = 4
            r20 = r1 & 4
            if (r20 != 0) goto L_0x0068
            boolean r14 = r4.OooO0o(r8)
            if (r14 == 0) goto L_0x0068
            r14 = 256(0x100, float:3.59E-43)
            goto L_0x006a
        L_0x0068:
            r14 = 128(0x80, float:1.794E-43)
        L_0x006a:
            r13 = r13 | r14
        L_0x006b:
            r14 = r1 & 8
            if (r14 == 0) goto L_0x0074
            r13 = r13 | 3072(0xc00, float:4.305E-42)
        L_0x0071:
            r0 = 16
            goto L_0x0085
        L_0x0074:
            r0 = r2 & 7168(0x1c00, float:1.0045E-41)
            if (r0 != 0) goto L_0x0071
            boolean r0 = r4.OooO0oO(r10)
            if (r0 == 0) goto L_0x0081
            r0 = 2048(0x800, float:2.87E-42)
            goto L_0x0083
        L_0x0081:
            r0 = 1024(0x400, float:1.435E-42)
        L_0x0083:
            r13 = r13 | r0
            goto L_0x0071
        L_0x0085:
            r0 = r0 & r1
            if (r0 == 0) goto L_0x008d
            r13 = r13 | 24576(0x6000, float:3.4438E-41)
        L_0x008a:
            r16 = 32
            goto L_0x00a2
        L_0x008d:
            r16 = 57344(0xe000, float:8.0356E-41)
            r16 = r2 & r16
            if (r16 != 0) goto L_0x008a
            boolean r16 = r4.OooO0Oo(r11)
            if (r16 == 0) goto L_0x009d
            r16 = 16384(0x4000, float:2.2959E-41)
            goto L_0x009f
        L_0x009d:
            r16 = 8192(0x2000, float:1.14794E-41)
        L_0x009f:
            r13 = r13 | r16
            goto L_0x008a
        L_0x00a2:
            r16 = r1 & 32
            r20 = 458752(0x70000, float:6.42848E-40)
            if (r16 == 0) goto L_0x00ad
            r21 = 196608(0x30000, float:2.75506E-40)
        L_0x00aa:
            r13 = r13 | r21
            goto L_0x00bd
        L_0x00ad:
            r21 = r2 & r20
            if (r21 != 0) goto L_0x00bd
            boolean r21 = r4.OooO0oO(r12)
            if (r21 == 0) goto L_0x00ba
            r21 = 131072(0x20000, float:1.83671E-40)
            goto L_0x00aa
        L_0x00ba:
            r21 = 65536(0x10000, float:9.18355E-41)
            goto L_0x00aa
        L_0x00bd:
            r21 = r1 & 64
            r22 = 3670016(0x380000, float:5.142788E-39)
            if (r21 == 0) goto L_0x00c8
            r21 = 1572864(0x180000, float:2.204052E-39)
        L_0x00c5:
            r13 = r13 | r21
            goto L_0x00d8
        L_0x00c8:
            r21 = r2 & r22
            if (r21 != 0) goto L_0x00d8
            boolean r21 = r4.OooO0oO(r15)
            if (r21 == 0) goto L_0x00d5
            r21 = 1048576(0x100000, float:1.469368E-39)
            goto L_0x00c5
        L_0x00d5:
            r21 = 524288(0x80000, float:7.34684E-40)
            goto L_0x00c5
        L_0x00d8:
            r21 = 2995931(0x2db6db, float:4.198194E-39)
            r23 = r5
            r5 = r13 & r21
            r25 = r6
            r6 = 599186(0x92492, float:8.39638E-40)
            if (r5 != r6) goto L_0x00ff
            boolean r5 = r4.OoooO0()
            if (r5 != 0) goto L_0x00ed
            goto L_0x00ff
        L_0x00ed:
            r4.o0OoOo0()
            r17 = r8
            r19 = r10
            r20 = r11
            r21 = r12
            r0 = r15
            r14 = r23
            r15 = r25
            goto L_0x01ac
        L_0x00ff:
            r4.o00O0O()
            boolean r5 = r4.Oooo0oO()
            if (r5 == 0) goto L_0x0142
            if (r3 == 0) goto L_0x010e
            oOOO0O0O.o000000o.OyIbF7L6XB r5 = oOOO0O0O.o000000o.OyIbF7L6XB.o0000OO0
        L_0x010c:
            r3 = 2
            goto L_0x0111
        L_0x010e:
            r5 = r23
            goto L_0x010c
        L_0x0111:
            r3 = r3 & r1
            if (r3 == 0) goto L_0x0126
            oOOO0O0O.o00oO0o.OoooOo0 r3 = androidx.compose.material.OooO0OO.eyd3OXAZgV()
            java.lang.Object r3 = r4.OooOOOO(r3)
            oOOO0O0O.o00Ooo.OooOO0O r3 = (oOOO0O0O.o00Ooo.C2552OooOO0O) r3
            long r6 = androidx.compose.material.OooO0OO.DxDJysLV5r(r3)
            r13 = r13 & -113(0xffffffffffffff8f, float:NaN)
        L_0x0124:
            r3 = 4
            goto L_0x0129
        L_0x0126:
            r6 = r25
            goto L_0x0124
        L_0x0129:
            r3 = r3 & r1
            if (r3 == 0) goto L_0x0132
            long r8 = androidx.compose.material.OooO0OO.Wja3o2vx62(r6, r4)
            r13 = r13 & -897(0xfffffffffffffc7f, float:NaN)
        L_0x0132:
            if (r14 == 0) goto L_0x0135
            r10 = 0
        L_0x0135:
            if (r0 == 0) goto L_0x013b
            float r11 = oOOO0O0O.o00Ooo.C2541HISPj7KHQ7.HISPj7KHQ7()
        L_0x013b:
            if (r16 == 0) goto L_0x0155
            oOOO0O0O.OooooOo.OooOoO r12 = oOOO0O0O.o00Ooo.C2541HISPj7KHQ7.Wja3o2vx62()
            goto L_0x0155
        L_0x0142:
            r4.o0OoOo0()
            r0 = 2
            r0 = r0 & r1
            if (r0 == 0) goto L_0x014b
            r13 = r13 & -113(0xffffffffffffff8f, float:NaN)
        L_0x014b:
            r0 = 4
            r0 = r0 & r1
            if (r0 == 0) goto L_0x0151
            r13 = r13 & -897(0xfffffffffffffc7f, float:NaN)
        L_0x0151:
            r5 = r23
            r6 = r25
        L_0x0155:
            r4.OooOoO0()
            oOOO0O0O.o00oO0o.OoooOo0 r0 = androidx.compose.material.Oooo000.eyd3OXAZgV()
            java.lang.Object r0 = r4.OooOOOO(r0)
            oOOO0O0O.o00Ooo.Oooo000 r0 = (oOOO0O0O.o00Ooo.C2575Oooo000) r0
            if (r10 == 0) goto L_0x0175
            if (r0 == 0) goto L_0x0175
            boolean r3 = r0.DxDJysLV5r()
            r14 = 1
            if (r3 != r14) goto L_0x0175
            oOOO0O0O.o00Ooo.DxDJysLV5r r3 = new oOOO0O0O.o00Ooo.DxDJysLV5r
            r3.<init>(r10, r0)
            r19 = r3
            goto L_0x017b
        L_0x0175:
            oOOO0O0O.o00000Oo.Oooo0o r0 = oOOO0O0O.o00000Oo.Oooo000.HISPj7KHQ7()
            r19 = r0
        L_0x017b:
            int r0 = r13 >> 3
            r0 = r0 & 126(0x7e, float:1.77E-43)
            int r3 = r13 >> 6
            r14 = r3 & 896(0x380, float:1.256E-42)
            r0 = r0 | r14
            r3 = r3 & 7168(0x1c00, float:1.0045E-41)
            r0 = r0 | r3
            int r3 = r13 << 15
            r3 = r3 & r20
            r0 = r0 | r3
            r3 = r13 & r22
            r23 = r0 | r3
            r24 = 0
            r13 = r6
            r0 = r15
            r15 = r8
            r17 = r11
            r18 = r12
            r20 = r5
            r21 = r0
            r22 = r4
            androidx.compose.material.BsUTWEAMAI.HISPj7KHQ7(r13, r15, r17, r18, r19, r20, r21, r22, r23, r24)
            r14 = r5
            r15 = r6
            r17 = r8
            r19 = r10
            r20 = r11
            r21 = r12
        L_0x01ac:
            androidx.compose.runtime.OooO0Oo r3 = r4.OooOoo0()
            if (r3 != 0) goto L_0x01b3
            goto L_0x01c2
        L_0x01b3:
            androidx.compose.material.AppBarKt$BottomAppBar$1 r4 = new androidx.compose.material.AppBarKt$BottomAppBar$1
            r13 = r4
            r22 = r0
            r23 = r2
            r24 = r1
            r13.<init>(r14, r15, r17, r19, r20, r21, r22, r23, r24)
            r3.OooOoO0(r4)
        L_0x01c2:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material.AppBarKt$BottomAppBar$1.invoke(oOOO0O0O.o00oO0o.cWbN6pumKk, int):void");
    }
}
