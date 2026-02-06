package androidx.compose.material;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o000000o.OooO0O0;
import oOOO0O0O.o00000Oo.C1113Oooo0o;
import oOOO0O0O.o000O00.DxDJysLV5r;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;

final class AndroidAlertDialog_androidKt$AlertDialog$2 extends Lambda implements Function2<C3061cWbN6pumKk, Integer, Unit> {
    final /* synthetic */ int $$changed;
    final /* synthetic */ int $$default;
    final /* synthetic */ long $backgroundColor;
    final /* synthetic */ Function2<C3061cWbN6pumKk, Integer, Unit> $confirmButton;
    final /* synthetic */ long $contentColor;
    final /* synthetic */ Function2<C3061cWbN6pumKk, Integer, Unit> $dismissButton;
    final /* synthetic */ OooO0O0 $modifier;
    final /* synthetic */ Function0<Unit> $onDismissRequest;
    final /* synthetic */ DxDJysLV5r $properties;
    final /* synthetic */ C1113Oooo0o $shape;
    final /* synthetic */ Function2<C3061cWbN6pumKk, Integer, Unit> $text;
    final /* synthetic */ Function2<C3061cWbN6pumKk, Integer, Unit> $title;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public AndroidAlertDialog_androidKt$AlertDialog$2(Function0<Unit> function0, Function2<? super C3061cWbN6pumKk, ? super Integer, Unit> function2, OooO0O0 oooO0O0, Function2<? super C3061cWbN6pumKk, ? super Integer, Unit> function22, Function2<? super C3061cWbN6pumKk, ? super Integer, Unit> function23, Function2<? super C3061cWbN6pumKk, ? super Integer, Unit> function24, C1113Oooo0o oooo0o, long j, long j2, DxDJysLV5r dxDJysLV5r, int i, int i2) {
        super(2);
        this.$onDismissRequest = function0;
        this.$confirmButton = function2;
        this.$modifier = oooO0O0;
        this.$dismissButton = function22;
        this.$title = function23;
        this.$text = function24;
        this.$shape = oooo0o;
        this.$backgroundColor = j;
        this.$contentColor = j2;
        this.$properties = dxDJysLV5r;
        this.$$changed = i;
        this.$$default = i2;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((C3061cWbN6pumKk) obj, ((Number) obj2).intValue());
        return Unit.INSTANCE;
    }

    /* JADX WARNING: Removed duplicated region for block: B:104:0x0146  */
    /* JADX WARNING: Removed duplicated region for block: B:105:0x015d  */
    /* JADX WARNING: Removed duplicated region for block: B:145:0x024e  */
    /* JADX WARNING: Removed duplicated region for block: B:147:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:63:0x00d2  */
    /* JADX WARNING: Removed duplicated region for block: B:72:0x00e9  */
    /* JADX WARNING: Removed duplicated region for block: B:79:0x00fc  */
    /* JADX WARNING: Removed duplicated region for block: B:82:0x0104  */
    /* JADX WARNING: Removed duplicated region for block: B:91:0x0119  */
    /* JADX WARNING: Removed duplicated region for block: B:99:0x012f  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void invoke(oOOO0O0O.o00oO0o.C3061cWbN6pumKk r32, int r33) {
        /*
            r31 = this;
            r0 = r31
            kotlin.jvm.functions.Function0<kotlin.Unit> r15 = r0.$onDismissRequest
            kotlin.jvm.functions.Function2<oOOO0O0O.o00oO0o.cWbN6pumKk, java.lang.Integer, kotlin.Unit> r14 = r0.$confirmButton
            oOOO0O0O.o000000o.OooO0O0 r1 = r0.$modifier
            kotlin.jvm.functions.Function2<oOOO0O0O.o00oO0o.cWbN6pumKk, java.lang.Integer, kotlin.Unit> r2 = r0.$dismissButton
            kotlin.jvm.functions.Function2<oOOO0O0O.o00oO0o.cWbN6pumKk, java.lang.Integer, kotlin.Unit> r3 = r0.$title
            kotlin.jvm.functions.Function2<oOOO0O0O.o00oO0o.cWbN6pumKk, java.lang.Integer, kotlin.Unit> r4 = r0.$text
            oOOO0O0O.o00000Oo.Oooo0o r5 = r0.$shape
            long r6 = r0.$backgroundColor
            long r8 = r0.$contentColor
            oOOO0O0O.o000O00.DxDJysLV5r r10 = r0.$properties
            int r11 = r0.$$changed
            r13 = r11 | 1
            int r12 = r0.$$default
            java.lang.String r0 = "onDismissRequest"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r15, r0)
            java.lang.String r0 = "confirmButton"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r14, r0)
            r0 = r32
            androidx.compose.runtime.DxDJysLV5r r0 = (androidx.compose.runtime.DxDJysLV5r) r0
            r33 = r10
            r10 = -606536823(0xffffffffdbd8fb89, float:-1.22150322E17)
            r0.o0ooOOo(r10)
            r10 = r12 & 1
            if (r10 == 0) goto L_0x0039
            r10 = r11 | 7
            goto L_0x0049
        L_0x0039:
            r10 = r13 & 14
            if (r10 != 0) goto L_0x0048
            boolean r10 = r0.OooO0oO(r15)
            if (r10 == 0) goto L_0x0045
            r10 = 4
            goto L_0x0046
        L_0x0045:
            r10 = 2
        L_0x0046:
            r10 = r10 | r13
            goto L_0x0049
        L_0x0048:
            r10 = r13
        L_0x0049:
            r11 = r12 & 2
            if (r11 == 0) goto L_0x0050
            r10 = r10 | 48
            goto L_0x0060
        L_0x0050:
            r11 = r13 & 112(0x70, float:1.57E-43)
            if (r11 != 0) goto L_0x0060
            boolean r11 = r0.OooO0oO(r14)
            if (r11 == 0) goto L_0x005d
            r11 = 32
            goto L_0x005f
        L_0x005d:
            r11 = 16
        L_0x005f:
            r10 = r10 | r11
        L_0x0060:
            r11 = r12 & 4
            if (r11 == 0) goto L_0x0069
            r10 = r10 | 384(0x180, float:5.38E-43)
            r16 = r15
            goto L_0x007b
        L_0x0069:
            r16 = r15
            r15 = r13 & 896(0x380, float:1.256E-42)
            if (r15 != 0) goto L_0x007b
            boolean r15 = r0.OooO0oO(r1)
            if (r15 == 0) goto L_0x0078
            r15 = 256(0x100, float:3.59E-43)
            goto L_0x007a
        L_0x0078:
            r15 = 128(0x80, float:1.794E-43)
        L_0x007a:
            r10 = r10 | r15
        L_0x007b:
            r15 = r12 & 8
            if (r15 == 0) goto L_0x0084
            r10 = r10 | 3072(0xc00, float:4.305E-42)
            r17 = r1
            goto L_0x0096
        L_0x0084:
            r17 = r1
            r1 = r13 & 7168(0x1c00, float:1.0045E-41)
            if (r1 != 0) goto L_0x0096
            boolean r1 = r0.OooO0oO(r2)
            if (r1 == 0) goto L_0x0093
            r1 = 2048(0x800, float:2.87E-42)
            goto L_0x0095
        L_0x0093:
            r1 = 1024(0x400, float:1.435E-42)
        L_0x0095:
            r10 = r10 | r1
        L_0x0096:
            r1 = r12 & 16
            r18 = 57344(0xe000, float:8.0356E-41)
            if (r1 == 0) goto L_0x00a0
            r10 = r10 | 24576(0x6000, float:3.4438E-41)
            goto L_0x00b1
        L_0x00a0:
            r19 = r13 & r18
            if (r19 != 0) goto L_0x00b1
            boolean r19 = r0.OooO0oO(r3)
            if (r19 == 0) goto L_0x00ad
            r19 = 16384(0x4000, float:2.2959E-41)
            goto L_0x00af
        L_0x00ad:
            r19 = 8192(0x2000, float:1.14794E-41)
        L_0x00af:
            r10 = r10 | r19
        L_0x00b1:
            r19 = r12 & 32
            r20 = 458752(0x70000, float:6.42848E-40)
            if (r19 == 0) goto L_0x00bc
            r21 = 196608(0x30000, float:2.75506E-40)
        L_0x00b9:
            r10 = r10 | r21
            goto L_0x00cc
        L_0x00bc:
            r21 = r13 & r20
            if (r21 != 0) goto L_0x00cc
            boolean r21 = r0.OooO0oO(r4)
            if (r21 == 0) goto L_0x00c9
            r21 = 131072(0x20000, float:1.83671E-40)
            goto L_0x00b9
        L_0x00c9:
            r21 = 65536(0x10000, float:9.18355E-41)
            goto L_0x00b9
        L_0x00cc:
            r21 = 3670016(0x380000, float:5.142788E-39)
            r22 = r13 & r21
            if (r22 != 0) goto L_0x00e3
            r22 = r12 & 64
            if (r22 != 0) goto L_0x00df
            boolean r22 = r0.OooO0oO(r5)
            if (r22 == 0) goto L_0x00df
            r22 = 1048576(0x100000, float:1.469368E-39)
            goto L_0x00e1
        L_0x00df:
            r22 = 524288(0x80000, float:7.34684E-40)
        L_0x00e1:
            r10 = r10 | r22
        L_0x00e3:
            r22 = 29360128(0x1c00000, float:7.052966E-38)
            r23 = r13 & r22
            if (r23 != 0) goto L_0x00fc
            r23 = r2
            r2 = r12 & 128(0x80, float:1.794E-43)
            if (r2 != 0) goto L_0x00f8
            boolean r2 = r0.OooO0o(r6)
            if (r2 == 0) goto L_0x00f8
            r2 = 8388608(0x800000, float:1.17549435E-38)
            goto L_0x00fa
        L_0x00f8:
            r2 = 4194304(0x400000, float:5.877472E-39)
        L_0x00fa:
            r10 = r10 | r2
            goto L_0x00fe
        L_0x00fc:
            r23 = r2
        L_0x00fe:
            r2 = 234881024(0xe000000, float:1.5777218E-30)
            r24 = r13 & r2
            if (r24 != 0) goto L_0x0114
            r2 = r12 & 256(0x100, float:3.59E-43)
            if (r2 != 0) goto L_0x0111
            boolean r2 = r0.OooO0o(r8)
            if (r2 == 0) goto L_0x0111
            r2 = 67108864(0x4000000, float:1.5046328E-36)
            goto L_0x0113
        L_0x0111:
            r2 = 33554432(0x2000000, float:9.403955E-38)
        L_0x0113:
            r10 = r10 | r2
        L_0x0114:
            r2 = 1879048192(0x70000000, float:1.58456325E29)
            r2 = r2 & r13
            if (r2 != 0) goto L_0x012f
            r2 = r12 & 512(0x200, float:7.175E-43)
            if (r2 != 0) goto L_0x0128
            r2 = r33
            boolean r24 = r0.OooO0oO(r2)
            if (r24 == 0) goto L_0x012a
            r24 = 536870912(0x20000000, float:1.0842022E-19)
            goto L_0x012c
        L_0x0128:
            r2 = r33
        L_0x012a:
            r24 = 268435456(0x10000000, float:2.5243549E-29)
        L_0x012c:
            r10 = r10 | r24
            goto L_0x0131
        L_0x012f:
            r2 = r33
        L_0x0131:
            r24 = 1533916891(0x5b6db6db, float:6.6910621E16)
            r33 = r2
            r2 = r10 & r24
            r24 = r3
            r3 = 306783378(0x12492492, float:6.3469493E-28)
            if (r2 != r3) goto L_0x015d
            boolean r2 = r0.OoooO0()
            if (r2 != 0) goto L_0x0146
            goto L_0x015d
        L_0x0146:
            r0.o0OoOo0()
            r21 = r12
            r22 = r13
            r18 = r14
            r13 = r33
            r11 = r8
            r8 = r5
            r9 = r6
            r5 = r23
            r6 = r24
            r7 = r4
            r4 = r17
            goto L_0x0247
        L_0x015d:
            r0.o00O0O()
            boolean r2 = r0.Oooo0oO()
            r3 = -1879048193(0xffffffff8fffffff, float:-2.5243547E-29)
            r25 = -234881025(0xfffffffff1ffffff, float:-2.535301E30)
            r26 = -29360129(0xfffffffffe3fffff, float:-6.380294E37)
            r27 = -3670017(0xffffffffffc7ffff, float:NaN)
            if (r2 == 0) goto L_0x01d0
            if (r11 == 0) goto L_0x0178
            oOOO0O0O.o000000o.OyIbF7L6XB r2 = oOOO0O0O.o000000o.OyIbF7L6XB.o0000OO0
            r17 = r2
        L_0x0178:
            r2 = 0
            if (r15 == 0) goto L_0x017d
            r23 = r2
        L_0x017d:
            if (r1 == 0) goto L_0x0181
            r24 = r2
        L_0x0181:
            if (r19 == 0) goto L_0x0184
            r4 = r2
        L_0x0184:
            r1 = r12 & 64
            if (r1 == 0) goto L_0x0198
            oOOO0O0O.o00oO0o.OoooOo0 r1 = androidx.compose.material.C0324Oooo00o.HISPj7KHQ7()
            java.lang.Object r1 = r0.OooOOOO(r1)
            oOOO0O0O.o00Ooo.OoooOoO r1 = (oOOO0O0O.o00Ooo.C2592OoooOoO) r1
            oOOO0O0O.ooOO.HISPj7KHQ7 r5 = r1.Wja3o2vx62()
            r10 = r10 & r27
        L_0x0198:
            r1 = r12 & 128(0x80, float:1.794E-43)
            if (r1 == 0) goto L_0x01ac
            oOOO0O0O.o00oO0o.OoooOo0 r1 = androidx.compose.material.OooO0OO.eyd3OXAZgV()
            java.lang.Object r1 = r0.OooOOOO(r1)
            oOOO0O0O.o00Ooo.OooOO0O r1 = (oOOO0O0O.o00Ooo.C2552OooOO0O) r1
            long r6 = r1.OooO0OO()
            r10 = r10 & r26
        L_0x01ac:
            r1 = r12 & 256(0x100, float:3.59E-43)
            if (r1 == 0) goto L_0x01b6
            long r8 = androidx.compose.material.OooO0OO.Wja3o2vx62(r6, r0)
            r10 = r10 & r25
        L_0x01b6:
            r1 = r12 & 512(0x200, float:7.175E-43)
            if (r1 == 0) goto L_0x01cd
            oOOO0O0O.o000O00.DxDJysLV5r r1 = new oOOO0O0O.o000O00.DxDJysLV5r
            r1.<init>()
            r10 = r10 & r3
            r29 = r1
        L_0x01c2:
            r19 = r4
            r25 = r6
            r27 = r8
            r15 = r23
            r23 = r5
            goto L_0x01ec
        L_0x01cd:
            r29 = r33
            goto L_0x01c2
        L_0x01d0:
            r0.o0OoOo0()
            r1 = r12 & 64
            if (r1 == 0) goto L_0x01d9
            r10 = r10 & r27
        L_0x01d9:
            r1 = r12 & 128(0x80, float:1.794E-43)
            if (r1 == 0) goto L_0x01df
            r10 = r10 & r26
        L_0x01df:
            r1 = r12 & 256(0x100, float:3.59E-43)
            if (r1 == 0) goto L_0x01e6
            r1 = r10 & r25
            r10 = r1
        L_0x01e6:
            r1 = r12 & 512(0x200, float:7.175E-43)
            if (r1 == 0) goto L_0x01cd
            r10 = r10 & r3
            goto L_0x01cd
        L_0x01ec:
            r0.OooOoO0()
            androidx.compose.material.AndroidAlertDialog_androidKt$AlertDialog$1 r1 = new androidx.compose.material.AndroidAlertDialog_androidKt$AlertDialog$1
            r1.<init>(r15, r10, r14)
            r2 = -1849673151(0xffffffff91c03a41, float:-3.032816E-28)
            androidx.compose.runtime.internal.HISPj7KHQ7 r2 = oOOO0O0O.o0O0O00.HISPj7KHQ7.Wja3o2vx62(r0, r2, r1)
            r1 = r10 & 14
            r1 = r1 | 48
            r3 = r10 & 896(0x380, float:1.256E-42)
            r1 = r1 | r3
            int r3 = r10 >> 3
            r4 = r3 & 7168(0x1c00, float:1.0045E-41)
            r1 = r1 | r4
            r4 = r3 & r18
            r1 = r1 | r4
            r4 = r3 & r20
            r1 = r1 | r4
            r4 = r3 & r21
            r1 = r1 | r4
            r4 = r3 & r22
            r1 = r1 | r4
            r4 = 234881024(0xe000000, float:1.5777218E-30)
            r3 = r3 & r4
            r18 = r1 | r3
            r20 = 0
            r1 = r16
            r3 = r17
            r4 = r24
            r5 = r19
            r6 = r23
            r7 = r25
            r9 = r27
            r11 = r29
            r21 = r12
            r12 = r0
            r22 = r13
            r13 = r18
            r18 = r14
            r14 = r20
            androidx.compose.material.DxDJysLV5r.HISPj7KHQ7(r1, r2, r3, r4, r5, r6, r7, r9, r11, r12, r13, r14)
            r5 = r15
            r4 = r17
            r7 = r19
            r8 = r23
            r6 = r24
            r9 = r25
            r11 = r27
            r13 = r29
        L_0x0247:
            androidx.compose.runtime.OooO0Oo r0 = r0.OooOoo0()
            if (r0 != 0) goto L_0x024e
            goto L_0x0263
        L_0x024e:
            androidx.compose.material.AndroidAlertDialog_androidKt$AlertDialog$2 r15 = new androidx.compose.material.AndroidAlertDialog_androidKt$AlertDialog$2
            r1 = r15
            r2 = r16
            r3 = r18
            r14 = r22
            r30 = r15
            r15 = r21
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9, r11, r13, r14, r15)
            r1 = r30
            r0.OooOoO0(r1)
        L_0x0263:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material.AndroidAlertDialog_androidKt$AlertDialog$2.invoke(oOOO0O0O.o00oO0o.cWbN6pumKk, int):void");
    }
}
