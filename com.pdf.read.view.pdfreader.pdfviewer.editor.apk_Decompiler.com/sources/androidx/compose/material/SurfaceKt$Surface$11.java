package androidx.compose.material;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.Ooooo0o.C0886BsUTWEAMAI;
import oOOO0O0O.OooooOO.C0933OooO0OO;
import oOOO0O0O.o000000o.OooO0O0;
import oOOO0O0O.o00000Oo.C1113Oooo0o;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;

final class SurfaceKt$Surface$11 extends Lambda implements Function2<C3061cWbN6pumKk, Integer, Unit> {
    final /* synthetic */ int $$changed;
    final /* synthetic */ int $$changed1;
    final /* synthetic */ int $$default;
    final /* synthetic */ C0886BsUTWEAMAI $border;
    final /* synthetic */ boolean $checked;
    final /* synthetic */ long $color;
    final /* synthetic */ Function2<C3061cWbN6pumKk, Integer, Unit> $content;
    final /* synthetic */ long $contentColor;
    final /* synthetic */ float $elevation;
    final /* synthetic */ boolean $enabled;
    final /* synthetic */ C0933OooO0OO $interactionSource;
    final /* synthetic */ OooO0O0 $modifier;
    final /* synthetic */ Function1<Boolean, Unit> $onCheckedChange;
    final /* synthetic */ C1113Oooo0o $shape;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public SurfaceKt$Surface$11(boolean z, Function1<? super Boolean, Unit> function1, OooO0O0 oooO0O0, boolean z2, C1113Oooo0o oooo0o, long j, long j2, C0886BsUTWEAMAI bsUTWEAMAI, float f, C0933OooO0OO oooO0OO, Function2<? super C3061cWbN6pumKk, ? super Integer, Unit> function2, int i, int i2, int i3) {
        super(2);
        this.$checked = z;
        this.$onCheckedChange = function1;
        this.$modifier = oooO0O0;
        this.$enabled = z2;
        this.$shape = oooo0o;
        this.$color = j;
        this.$contentColor = j2;
        this.$border = bsUTWEAMAI;
        this.$elevation = f;
        this.$interactionSource = oooO0OO;
        this.$content = function2;
        this.$$changed = i;
        this.$$changed1 = i2;
        this.$$default = i3;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((C3061cWbN6pumKk) obj, ((Number) obj2).intValue());
        return Unit.INSTANCE;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v10, resolved type: oOOO0O0O.OooooOO.OooO0OO} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:103:0x0154  */
    /* JADX WARNING: Removed duplicated region for block: B:104:0x015b  */
    /* JADX WARNING: Removed duplicated region for block: B:117:0x018b  */
    /* JADX WARNING: Removed duplicated region for block: B:118:0x01a9  */
    /* JADX WARNING: Removed duplicated region for block: B:160:0x02ce  */
    /* JADX WARNING: Removed duplicated region for block: B:162:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:81:0x010b  */
    /* JADX WARNING: Removed duplicated region for block: B:83:0x0114  */
    /* JADX WARNING: Removed duplicated region for block: B:92:0x012e  */
    /* JADX WARNING: Removed duplicated region for block: B:94:0x0137  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void invoke(oOOO0O0O.o00oO0o.C3061cWbN6pumKk r38, int r39) {
        /*
            r37 = this;
            r0 = r37
            boolean r15 = r0.$checked
            kotlin.jvm.functions.Function1<java.lang.Boolean, kotlin.Unit> r14 = r0.$onCheckedChange
            oOOO0O0O.o000000o.OooO0O0 r1 = r0.$modifier
            boolean r2 = r0.$enabled
            oOOO0O0O.o00000Oo.Oooo0o r3 = r0.$shape
            long r4 = r0.$color
            long r6 = r0.$contentColor
            oOOO0O0O.Ooooo0o.BsUTWEAMAI r8 = r0.$border
            float r9 = r0.$elevation
            oOOO0O0O.OooooOO.OooO0OO r10 = r0.$interactionSource
            kotlin.jvm.functions.Function2<oOOO0O0O.o00oO0o.cWbN6pumKk, java.lang.Integer, kotlin.Unit> r13 = r0.$content
            int r11 = r0.$$changed
            r12 = r11 | 1
            r16 = r10
            int r10 = r0.$$changed1
            r17 = r10
            int r10 = r0.$$default
            java.lang.String r0 = "onCheckedChange"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r14, r0)
            java.lang.String r0 = "content"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r13, r0)
            r0 = r38
            androidx.compose.runtime.DxDJysLV5r r0 = (androidx.compose.runtime.DxDJysLV5r) r0
            r39 = r13
            r13 = 1341569296(0x4ff6b910, float:8.2786468E9)
            r0.o0ooOOo(r13)
            r13 = r10 & 1
            r18 = 4
            r19 = r9
            if (r13 == 0) goto L_0x0045
            r11 = r11 | 7
            goto L_0x0056
        L_0x0045:
            r11 = r12 & 14
            if (r11 != 0) goto L_0x0055
            boolean r11 = r0.OooO0oo(r15)
            if (r11 == 0) goto L_0x0052
            r11 = r18
            goto L_0x0053
        L_0x0052:
            r11 = 2
        L_0x0053:
            r11 = r11 | r12
            goto L_0x0056
        L_0x0055:
            r11 = r12
        L_0x0056:
            r13 = r10 & 2
            if (r13 == 0) goto L_0x005d
            r11 = r11 | 48
            goto L_0x006d
        L_0x005d:
            r13 = r12 & 112(0x70, float:1.57E-43)
            if (r13 != 0) goto L_0x006d
            boolean r13 = r0.OooO0oO(r14)
            if (r13 == 0) goto L_0x006a
            r13 = 32
            goto L_0x006c
        L_0x006a:
            r13 = 16
        L_0x006c:
            r11 = r11 | r13
        L_0x006d:
            r13 = r10 & 4
            if (r13 == 0) goto L_0x0074
            r11 = r11 | 384(0x180, float:5.38E-43)
            goto L_0x0084
        L_0x0074:
            r9 = r12 & 896(0x380, float:1.256E-42)
            if (r9 != 0) goto L_0x0084
            boolean r9 = r0.OooO0oO(r1)
            if (r9 == 0) goto L_0x0081
            r9 = 256(0x100, float:3.59E-43)
            goto L_0x0083
        L_0x0081:
            r9 = 128(0x80, float:1.794E-43)
        L_0x0083:
            r11 = r11 | r9
        L_0x0084:
            r9 = r10 & 8
            if (r9 == 0) goto L_0x008d
            r11 = r11 | 3072(0xc00, float:4.305E-42)
            r20 = r1
            goto L_0x009f
        L_0x008d:
            r20 = r1
            r1 = r12 & 7168(0x1c00, float:1.0045E-41)
            if (r1 != 0) goto L_0x009f
            boolean r1 = r0.OooO0oo(r2)
            if (r1 == 0) goto L_0x009c
            r1 = 2048(0x800, float:2.87E-42)
            goto L_0x009e
        L_0x009c:
            r1 = 1024(0x400, float:1.435E-42)
        L_0x009e:
            r11 = r11 | r1
        L_0x009f:
            r1 = r10 & 16
            if (r1 == 0) goto L_0x00a6
            r11 = r11 | 24576(0x6000, float:3.4438E-41)
            goto L_0x00ba
        L_0x00a6:
            r21 = 57344(0xe000, float:8.0356E-41)
            r21 = r12 & r21
            if (r21 != 0) goto L_0x00ba
            boolean r21 = r0.OooO0oO(r3)
            if (r21 == 0) goto L_0x00b6
            r21 = 16384(0x4000, float:2.2959E-41)
            goto L_0x00b8
        L_0x00b6:
            r21 = 8192(0x2000, float:1.14794E-41)
        L_0x00b8:
            r11 = r11 | r21
        L_0x00ba:
            r21 = 458752(0x70000, float:6.42848E-40)
            r21 = r12 & r21
            if (r21 != 0) goto L_0x00d1
            r21 = r10 & 32
            if (r21 != 0) goto L_0x00cd
            boolean r21 = r0.OooO0o(r4)
            if (r21 == 0) goto L_0x00cd
            r21 = 131072(0x20000, float:1.83671E-40)
            goto L_0x00cf
        L_0x00cd:
            r21 = 65536(0x10000, float:9.18355E-41)
        L_0x00cf:
            r11 = r11 | r21
        L_0x00d1:
            r21 = 3670016(0x380000, float:5.142788E-39)
            r21 = r12 & r21
            if (r21 != 0) goto L_0x00e8
            r21 = r10 & 64
            if (r21 != 0) goto L_0x00e4
            boolean r21 = r0.OooO0o(r6)
            if (r21 == 0) goto L_0x00e4
            r21 = 1048576(0x100000, float:1.469368E-39)
            goto L_0x00e6
        L_0x00e4:
            r21 = 524288(0x80000, float:7.34684E-40)
        L_0x00e6:
            r11 = r11 | r21
        L_0x00e8:
            r21 = r2
            r2 = r10 & 128(0x80, float:1.794E-43)
            if (r2 == 0) goto L_0x00f3
            r22 = 12582912(0xc00000, float:1.7632415E-38)
        L_0x00f0:
            r11 = r11 | r22
            goto L_0x0105
        L_0x00f3:
            r22 = 29360128(0x1c00000, float:7.052966E-38)
            r22 = r12 & r22
            if (r22 != 0) goto L_0x0105
            boolean r22 = r0.OooO0oO(r8)
            if (r22 == 0) goto L_0x0102
            r22 = 8388608(0x800000, float:1.17549435E-38)
            goto L_0x00f0
        L_0x0102:
            r22 = 4194304(0x400000, float:5.877472E-39)
            goto L_0x00f0
        L_0x0105:
            r22 = r3
            r3 = r10 & 256(0x100, float:3.59E-43)
            if (r3 == 0) goto L_0x0114
            r23 = 100663296(0x6000000, float:2.4074124E-35)
            r11 = r11 | r23
        L_0x010f:
            r23 = r4
            r4 = r19
            goto L_0x012a
        L_0x0114:
            r23 = 234881024(0xe000000, float:1.5777218E-30)
            r23 = r12 & r23
            if (r23 != 0) goto L_0x010f
            r23 = r4
            r4 = r19
            boolean r5 = r0.OooO0Oo(r4)
            if (r5 == 0) goto L_0x0127
            r5 = 67108864(0x4000000, float:1.5046328E-36)
            goto L_0x0129
        L_0x0127:
            r5 = 33554432(0x2000000, float:9.403955E-38)
        L_0x0129:
            r11 = r11 | r5
        L_0x012a:
            r5 = r10 & 512(0x200, float:7.175E-43)
            if (r5 == 0) goto L_0x0137
            r19 = 805306368(0x30000000, float:4.656613E-10)
            r11 = r11 | r19
        L_0x0132:
            r19 = r4
            r4 = r16
            goto L_0x014e
        L_0x0137:
            r19 = 1879048192(0x70000000, float:1.58456325E29)
            r19 = r12 & r19
            if (r19 != 0) goto L_0x0132
            r19 = r4
            r4 = r16
            boolean r16 = r0.OooO0oO(r4)
            if (r16 == 0) goto L_0x014a
            r16 = 536870912(0x20000000, float:1.0842022E-19)
            goto L_0x014c
        L_0x014a:
            r16 = 268435456(0x10000000, float:2.5243549E-29)
        L_0x014c:
            r11 = r11 | r16
        L_0x014e:
            r16 = r4
            r4 = r10 & 1024(0x400, float:1.435E-42)
            if (r4 == 0) goto L_0x015b
            r4 = r17 | 6
            r18 = r4
            r4 = r39
            goto L_0x0171
        L_0x015b:
            r4 = r17 & 14
            if (r4 != 0) goto L_0x016d
            r4 = r39
            boolean r25 = r0.OooO0oO(r4)
            if (r25 == 0) goto L_0x0168
            goto L_0x016a
        L_0x0168:
            r18 = 2
        L_0x016a:
            r18 = r17 | r18
            goto L_0x0171
        L_0x016d:
            r4 = r39
            r18 = r17
        L_0x0171:
            r25 = 1533916891(0x5b6db6db, float:6.6910621E16)
            r39 = r4
            r4 = r11 & r25
            r25 = r6
            r6 = 306783378(0x12492492, float:6.3469493E-28)
            if (r4 != r6) goto L_0x01a9
            r4 = r18 & 11
            r6 = 2
            if (r4 != r6) goto L_0x01a9
            boolean r4 = r0.OoooO0()
            if (r4 != 0) goto L_0x018b
            goto L_0x01a9
        L_0x018b:
            r0.o0OoOo0()
            r11 = r8
            r29 = r10
            r31 = r12
            r33 = r14
            r34 = r15
            r13 = r16
            r12 = r19
            r4 = r20
            r5 = r21
            r6 = r22
            r7 = r23
            r9 = r25
            r26 = r39
            goto L_0x02c7
        L_0x01a9:
            r0.o00O0O()
            boolean r4 = r0.Oooo0oO()
            r7 = -458753(0xfffffffffff8ffff, float:NaN)
            if (r4 == 0) goto L_0x0230
            if (r13 == 0) goto L_0x01ba
            oOOO0O0O.o000000o.OyIbF7L6XB r4 = oOOO0O0O.o000000o.OyIbF7L6XB.o0000OO0
            goto L_0x01bc
        L_0x01ba:
            r4 = r20
        L_0x01bc:
            if (r9 == 0) goto L_0x01c1
            r9 = 1
            r21 = r9
        L_0x01c1:
            if (r1 == 0) goto L_0x01c8
            oOOO0O0O.o00000Oo.Oooo0o r1 = oOOO0O0O.o00000Oo.Oooo000.HISPj7KHQ7()
            goto L_0x01ca
        L_0x01c8:
            r1 = r22
        L_0x01ca:
            r9 = r10 & 32
            if (r9 == 0) goto L_0x01e0
            oOOO0O0O.o00oO0o.OoooOo0 r9 = androidx.compose.material.OooO0OO.eyd3OXAZgV()
            java.lang.Object r9 = r0.OooOOOO(r9)
            oOOO0O0O.o00Ooo.OooOO0O r9 = (oOOO0O0O.o00Ooo.C2552OooOO0O) r9
            long r22 = r9.OooO0OO()
            r11 = r11 & r7
            r6 = r22
            goto L_0x01e2
        L_0x01e0:
            r6 = r23
        L_0x01e2:
            r9 = r10 & 64
            if (r9 == 0) goto L_0x01ef
            long r22 = androidx.compose.material.OooO0OO.Wja3o2vx62(r6, r0)
            r9 = -3670017(0xffffffffffc7ffff, float:NaN)
            r11 = r11 & r9
            goto L_0x01f1
        L_0x01ef:
            r22 = r25
        L_0x01f1:
            if (r2 == 0) goto L_0x01f4
            r8 = 0
        L_0x01f4:
            r2 = 0
            if (r3 == 0) goto L_0x01f9
            float r9 = (float) r2
            goto L_0x01fb
        L_0x01f9:
            r9 = r19
        L_0x01fb:
            if (r5 == 0) goto L_0x0227
            r3 = -492369756(0xffffffffe2a708a4, float:-1.5406144E21)
            r0.o0ooOO0(r3)
            java.lang.Object r3 = r0.OooooOo()
            java.lang.Object r5 = oOOO0O0O.o00oO0o.C3058R7N8DF4OVS.HISPj7KHQ7()
            if (r3 != r5) goto L_0x0211
            oOOO0O0O.OooooOO.OooO0Oo r3 = oOOO0O0O.OoooOoo.C0810OooO0o.OooOOOo(r0)
        L_0x0211:
            r0.OooOo(r2)
            r2 = r3
            oOOO0O0O.OooooOO.OooO0OO r2 = (oOOO0O0O.OooooOO.C0933OooO0OO) r2
            r25 = r2
            r20 = r4
            r16 = r8
            r19 = r9
        L_0x021f:
            r8 = r22
            r22 = r1
            r23 = r6
            r7 = r11
            goto L_0x024c
        L_0x0227:
            r20 = r4
            r19 = r9
            r25 = r16
            r16 = r8
            goto L_0x021f
        L_0x0230:
            r0.o0OoOo0()
            r1 = r10 & 32
            if (r1 == 0) goto L_0x0238
            r11 = r11 & r7
        L_0x0238:
            r1 = r10 & 64
            if (r1 == 0) goto L_0x024a
            r1 = -3670017(0xffffffffffc7ffff, float:NaN)
            r1 = r1 & r11
            r7 = r1
        L_0x0241:
            r36 = r16
            r16 = r8
            r8 = r25
            r25 = r36
            goto L_0x024c
        L_0x024a:
            r7 = r11
            goto L_0x0241
        L_0x024c:
            r0.OooOoO0()
            oOOO0O0O.o00oO0o.OoooOo0 r1 = androidx.compose.material.C0310OooOOo0.HISPj7KHQ7()
            java.lang.Object r1 = r0.OooOOOO(r1)
            oOOO0O0O.o000Ooo.DxDJysLV5r r1 = (oOOO0O0O.o000Ooo.C1482DxDJysLV5r) r1
            float r1 = r1.BsUTWEAMAI()
            float r6 = r1 + r19
            oOOO0O0O.o00oO0o.OoooOo0 r1 = androidx.compose.material.OooOO0O.HISPj7KHQ7()
            oOOO0O0O.o00000Oo.OooOO0O r2 = new oOOO0O0O.o00000Oo.OooOO0O
            r2.<init>(r8)
            oOOO0O0O.o00oO0o.OoooOoO r1 = r1.eyd3OXAZgV(r2)
            oOOO0O0O.o00oO0o.OoooOo0 r2 = androidx.compose.material.C0310OooOOo0.HISPj7KHQ7()
            oOOO0O0O.o000Ooo.DxDJysLV5r r3 = new oOOO0O0O.o000Ooo.DxDJysLV5r
            r3.<init>(r6)
            oOOO0O0O.o00oO0o.OoooOoO r2 = r2.eyd3OXAZgV(r3)
            oOOO0O0O.o00oO0o.OoooOoO[] r13 = new oOOO0O0O.o00oO0o.C3046OoooOoO[]{r1, r2}
            androidx.compose.material.SurfaceKt$Surface$10 r11 = new androidx.compose.material.SurfaceKt$Surface$10
            r1 = r11
            r2 = r20
            r3 = r22
            r26 = r39
            r4 = r23
            r27 = r8
            r8 = r16
            r9 = r19
            r29 = r10
            r10 = r15
            r30 = r11
            r11 = r25
            r31 = r12
            r12 = r21
            r32 = r13
            r13 = r14
            r33 = r14
            r14 = r26
            r34 = r15
            r15 = r18
            r1.<init>(r2, r3, r4, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15)
            r1 = -311657392(0xffffffffed6c7c50, float:-4.5742967E27)
            r2 = r30
            androidx.compose.runtime.internal.HISPj7KHQ7 r1 = oOOO0O0O.o0O0O00.HISPj7KHQ7.Wja3o2vx62(r0, r1, r2)
            r2 = 56
            r3 = r32
            androidx.compose.runtime.BsUTWEAMAI.Wja3o2vx62(r3, r1, r0, r2)
            r11 = r16
            r12 = r19
            r4 = r20
            r5 = r21
            r6 = r22
            r7 = r23
            r13 = r25
            r9 = r27
        L_0x02c7:
            androidx.compose.runtime.OooO0Oo r0 = r0.OooOoo0()
            if (r0 != 0) goto L_0x02ce
            goto L_0x02e7
        L_0x02ce:
            androidx.compose.material.SurfaceKt$Surface$11 r15 = new androidx.compose.material.SurfaceKt$Surface$11
            r1 = r15
            r2 = r34
            r3 = r33
            r14 = r26
            r35 = r15
            r15 = r31
            r16 = r17
            r17 = r29
            r1.<init>(r2, r3, r4, r5, r6, r7, r9, r11, r12, r13, r14, r15, r16, r17)
            r1 = r35
            r0.OooOoO0(r1)
        L_0x02e7:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material.SurfaceKt$Surface$11.invoke(oOOO0O0O.o00oO0o.cWbN6pumKk, int):void");
    }
}
