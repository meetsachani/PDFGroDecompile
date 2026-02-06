package androidx.compose.foundation.text;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o000000o.OooO0O0;
import oOOO0O0O.o0000o0O.DxDJysLV5r;
import oOOO0O0O.o0000o0O.OooOO0O;
import oOOO0O0O.o0000o0O.OooOOO;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;

final class ClickableTextKt$ClickableText$3 extends Lambda implements Function2<C3061cWbN6pumKk, Integer, Unit> {
    final /* synthetic */ int $$changed;
    final /* synthetic */ int $$default;
    final /* synthetic */ int $maxLines;
    final /* synthetic */ OooO0O0 $modifier;
    final /* synthetic */ Function1<Integer, Unit> $onClick;
    final /* synthetic */ Function1<OooOO0O, Unit> $onTextLayout;
    final /* synthetic */ int $overflow;
    final /* synthetic */ boolean $softWrap;
    final /* synthetic */ OooOOO $style;
    final /* synthetic */ DxDJysLV5r $text;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ClickableTextKt$ClickableText$3(DxDJysLV5r dxDJysLV5r, OooO0O0 oooO0O0, OooOOO oooOOO, boolean z, int i, int i2, Function1<? super OooOO0O, Unit> function1, Function1<? super Integer, Unit> function12, int i3, int i4) {
        super(2);
        this.$text = dxDJysLV5r;
        this.$modifier = oooO0O0;
        this.$style = oooOOO;
        this.$softWrap = z;
        this.$overflow = i;
        this.$maxLines = i2;
        this.$onTextLayout = function1;
        this.$onClick = function12;
        this.$$changed = i3;
        this.$$default = i4;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((C3061cWbN6pumKk) obj, ((Number) obj2).intValue());
        return Unit.INSTANCE;
    }

    /* JADX WARNING: Removed duplicated region for block: B:120:0x01f0  */
    /* JADX WARNING: Removed duplicated region for block: B:122:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:63:0x00c4  */
    /* JADX WARNING: Removed duplicated region for block: B:65:0x00c9  */
    /* JADX WARNING: Removed duplicated region for block: B:73:0x00df  */
    /* JADX WARNING: Removed duplicated region for block: B:75:0x00e3  */
    /* JADX WARNING: Removed duplicated region for block: B:85:0x0106  */
    /* JADX WARNING: Removed duplicated region for block: B:86:0x0115  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void invoke(oOOO0O0O.o00oO0o.C3061cWbN6pumKk r24, int r25) {
        /*
            r23 = this;
            r0 = r23
            oOOO0O0O.o0000o0O.DxDJysLV5r r12 = r0.$text
            oOOO0O0O.o000000o.OooO0O0 r1 = r0.$modifier
            oOOO0O0O.o0000o0O.OooOOO r2 = r0.$style
            boolean r3 = r0.$softWrap
            int r4 = r0.$overflow
            int r5 = r0.$maxLines
            kotlin.jvm.functions.Function1<oOOO0O0O.o0000o0O.OooOO0O, kotlin.Unit> r6 = r0.$onTextLayout
            kotlin.jvm.functions.Function1<java.lang.Integer, kotlin.Unit> r13 = r0.$onClick
            int r7 = r0.$$changed
            r14 = r7 | 1
            int r15 = r0.$$default
            java.lang.String r8 = "text"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r12, r8)
            java.lang.String r8 = "onClick"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r13, r8)
            r11 = r24
            androidx.compose.runtime.DxDJysLV5r r11 = (androidx.compose.runtime.DxDJysLV5r) r11
            r8 = -246609449(0xfffffffff14d09d7, float:-1.0153012E30)
            r11.o0ooOOo(r8)
            r8 = r15 & 1
            if (r8 == 0) goto L_0x0033
            r7 = r7 | 7
            goto L_0x0043
        L_0x0033:
            r7 = r14 & 14
            if (r7 != 0) goto L_0x0042
            boolean r7 = r11.OooO0oO(r12)
            if (r7 == 0) goto L_0x003f
            r7 = 4
            goto L_0x0040
        L_0x003f:
            r7 = 2
        L_0x0040:
            r7 = r7 | r14
            goto L_0x0043
        L_0x0042:
            r7 = r14
        L_0x0043:
            r8 = r15 & 2
            if (r8 == 0) goto L_0x004a
            r7 = r7 | 48
            goto L_0x005a
        L_0x004a:
            r9 = r14 & 112(0x70, float:1.57E-43)
            if (r9 != 0) goto L_0x005a
            boolean r9 = r11.OooO0oO(r1)
            if (r9 == 0) goto L_0x0057
            r9 = 32
            goto L_0x0059
        L_0x0057:
            r9 = 16
        L_0x0059:
            r7 = r7 | r9
        L_0x005a:
            r9 = r15 & 4
            if (r9 == 0) goto L_0x0061
            r7 = r7 | 384(0x180, float:5.38E-43)
            goto L_0x0071
        L_0x0061:
            r10 = r14 & 896(0x380, float:1.256E-42)
            if (r10 != 0) goto L_0x0071
            boolean r10 = r11.OooO0oO(r2)
            if (r10 == 0) goto L_0x006e
            r10 = 256(0x100, float:3.59E-43)
            goto L_0x0070
        L_0x006e:
            r10 = 128(0x80, float:1.794E-43)
        L_0x0070:
            r7 = r7 | r10
        L_0x0071:
            r10 = r15 & 8
            if (r10 == 0) goto L_0x0078
            r7 = r7 | 3072(0xc00, float:4.305E-42)
            goto L_0x0088
        L_0x0078:
            r0 = r14 & 7168(0x1c00, float:1.0045E-41)
            if (r0 != 0) goto L_0x0088
            boolean r0 = r11.OooO0oo(r3)
            if (r0 == 0) goto L_0x0085
            r0 = 2048(0x800, float:2.87E-42)
            goto L_0x0087
        L_0x0085:
            r0 = 1024(0x400, float:1.435E-42)
        L_0x0087:
            r7 = r7 | r0
        L_0x0088:
            r0 = r15 & 16
            if (r0 == 0) goto L_0x008f
            r7 = r7 | 24576(0x6000, float:3.4438E-41)
            goto L_0x00a3
        L_0x008f:
            r16 = 57344(0xe000, float:8.0356E-41)
            r16 = r14 & r16
            if (r16 != 0) goto L_0x00a3
            boolean r16 = r11.OooO0o0(r4)
            if (r16 == 0) goto L_0x009f
            r16 = 16384(0x4000, float:2.2959E-41)
            goto L_0x00a1
        L_0x009f:
            r16 = 8192(0x2000, float:1.14794E-41)
        L_0x00a1:
            r7 = r7 | r16
        L_0x00a3:
            r16 = r15 & 32
            r17 = 458752(0x70000, float:6.42848E-40)
            if (r16 == 0) goto L_0x00ae
            r18 = 196608(0x30000, float:2.75506E-40)
        L_0x00ab:
            r7 = r7 | r18
            goto L_0x00be
        L_0x00ae:
            r18 = r14 & r17
            if (r18 != 0) goto L_0x00be
            boolean r18 = r11.OooO0o0(r5)
            if (r18 == 0) goto L_0x00bb
            r18 = 131072(0x20000, float:1.83671E-40)
            goto L_0x00ab
        L_0x00bb:
            r18 = 65536(0x10000, float:9.18355E-41)
            goto L_0x00ab
        L_0x00be:
            r18 = r15 & 64
            r19 = 3670016(0x380000, float:5.142788E-39)
            if (r18 == 0) goto L_0x00c9
            r20 = 1572864(0x180000, float:2.204052E-39)
        L_0x00c6:
            r7 = r7 | r20
            goto L_0x00d9
        L_0x00c9:
            r20 = r14 & r19
            if (r20 != 0) goto L_0x00d9
            boolean r20 = r11.OooO0oO(r6)
            if (r20 == 0) goto L_0x00d6
            r20 = 1048576(0x100000, float:1.469368E-39)
            goto L_0x00c6
        L_0x00d6:
            r20 = 524288(0x80000, float:7.34684E-40)
            goto L_0x00c6
        L_0x00d9:
            r20 = r1
            r1 = r15 & 128(0x80, float:1.794E-43)
            if (r1 == 0) goto L_0x00e3
            r1 = 12582912(0xc00000, float:1.7632415E-38)
        L_0x00e1:
            r7 = r7 | r1
            goto L_0x00f4
        L_0x00e3:
            r1 = 29360128(0x1c00000, float:7.052966E-38)
            r1 = r1 & r14
            if (r1 != 0) goto L_0x00f4
            boolean r1 = r11.OooO0oO(r13)
            if (r1 == 0) goto L_0x00f1
            r1 = 8388608(0x800000, float:1.17549435E-38)
            goto L_0x00e1
        L_0x00f1:
            r1 = 4194304(0x400000, float:5.877472E-39)
            goto L_0x00e1
        L_0x00f4:
            r1 = 23967451(0x16db6db, float:4.3661218E-38)
            r1 = r1 & r7
            r25 = r2
            r2 = 4793490(0x492492, float:6.71711E-39)
            if (r1 != r2) goto L_0x0115
            boolean r1 = r11.OoooO0()
            if (r1 != 0) goto L_0x0106
            goto L_0x0115
        L_0x0106:
            r11.o0OoOo0()
            r7 = r5
            r8 = r6
            r17 = r11
            r5 = r3
            r6 = r4
            r3 = r20
            r4 = r25
            goto L_0x01e9
        L_0x0115:
            oOOO0O0O.o000000o.OyIbF7L6XB r1 = oOOO0O0O.o000000o.OyIbF7L6XB.o0000OO0
            if (r8 == 0) goto L_0x011b
            r8 = r1
            goto L_0x011d
        L_0x011b:
            r8 = r20
        L_0x011d:
            if (r9 == 0) goto L_0x0126
            oOOO0O0O.o0000o0O.OooOOO r2 = oOOO0O0O.o0000o0O.OooOOO.Default
            r20 = r2
            goto L_0x0128
        L_0x0126:
            r20 = r25
        L_0x0128:
            if (r10 == 0) goto L_0x012b
            r3 = 1
        L_0x012b:
            r21 = r3
            if (r0 == 0) goto L_0x0133
            int r4 = oOOO0O0O.o000O0o.C1406OooO0Oo.Clip
        L_0x0133:
            r0 = r4
            if (r16 == 0) goto L_0x0139
            r5 = 2147483647(0x7fffffff, float:NaN)
        L_0x0139:
            r16 = r5
            if (r18 == 0) goto L_0x013f
            androidx.compose.foundation.text.ClickableTextKt$ClickableText$1 r6 = androidx.compose.foundation.text.ClickableTextKt$ClickableText$1.INSTANCE
        L_0x013f:
            r10 = r6
            r2 = -492369756(0xffffffffe2a708a4, float:-1.5406144E21)
            r11.o0ooOO0(r2)
            java.lang.Object r2 = r11.OooooOo()
            java.lang.Object r3 = oOOO0O0O.o00oO0o.C3058R7N8DF4OVS.HISPj7KHQ7()
            r4 = 0
            if (r2 != r3) goto L_0x015a
            oOOO0O0O.o00oO0o.Oooo00o r2 = oOOO0O0O.o00oO0o.C3031Oooo00o.o0000Oo
            androidx.compose.runtime.ParcelableSnapshotMutableState r2 = androidx.compose.runtime.BsUTWEAMAI.cWbN6pumKk(r4, r2)
            r11.o000000(r2)
        L_0x015a:
            r3 = 0
            r11.OooOo(r3)
            oOOO0O0O.o00oO0o.Oooo0oO r2 = (oOOO0O0O.o00oO0o.C3036Oooo0oO) r2
            r5 = 511388516(0x1e7b2b64, float:1.3296802E-20)
            r11.o0ooOO0(r5)
            boolean r6 = r11.OooO0oO(r2)
            boolean r9 = r11.OooO0oO(r13)
            r6 = r6 | r9
            java.lang.Object r9 = r11.OooooOo()
            if (r6 != 0) goto L_0x017b
            java.lang.Object r6 = oOOO0O0O.o00oO0o.C3058R7N8DF4OVS.HISPj7KHQ7()
            if (r9 != r6) goto L_0x0183
        L_0x017b:
            androidx.compose.foundation.text.ClickableTextKt$ClickableText$pressIndicator$1$1 r9 = new androidx.compose.foundation.text.ClickableTextKt$ClickableText$pressIndicator$1$1
            r9.<init>(r2, r13, r4)
            r11.o000000(r9)
        L_0x0183:
            r11.OooOo(r3)
            kotlin.jvm.functions.Function2 r9 = (kotlin.jvm.functions.Function2) r9
            oOOO0O0O.o000000o.OooO0O0 r1 = androidx.compose.ui.input.pointer.BsUTWEAMAI.eyd3OXAZgV(r1, r13, r9)
            oOOO0O0O.o000000o.OooO0O0 r4 = r8.OoooO0O(r1)
            r11.o0ooOO0(r5)
            boolean r1 = r11.OooO0oO(r2)
            boolean r5 = r11.OooO0oO(r10)
            r1 = r1 | r5
            java.lang.Object r5 = r11.OooooOo()
            if (r1 != 0) goto L_0x01a8
            java.lang.Object r1 = oOOO0O0O.o00oO0o.C3058R7N8DF4OVS.HISPj7KHQ7()
            if (r5 != r1) goto L_0x01b0
        L_0x01a8:
            androidx.compose.foundation.text.ClickableTextKt$ClickableText$2$1 r5 = new androidx.compose.foundation.text.ClickableTextKt$ClickableText$2$1
            r5.<init>(r2, r10)
            r11.o000000(r5)
        L_0x01b0:
            r11.OooOo(r3)
            kotlin.jvm.functions.Function1 r5 = (kotlin.jvm.functions.Function1) r5
            r1 = 58254(0xe38e, float:8.1631E-41)
            r1 = r1 & r7
            int r2 = r7 << 6
            r2 = r2 & r17
            r1 = r1 | r2
            int r2 = r7 << 3
            r2 = r2 & r19
            r17 = r1 | r2
            r18 = 128(0x80, float:1.794E-43)
            r9 = 0
            r1 = r12
            r2 = r4
            r3 = r20
            r4 = r5
            r5 = r0
            r6 = r21
            r7 = r16
            r19 = r8
            r8 = r9
            r9 = r11
            r22 = r10
            r10 = r17
            r17 = r11
            r11 = r18
            androidx.compose.foundation.text.Wja3o2vx62.HISPj7KHQ7(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            r6 = r0
            r3 = r19
            r4 = r20
            r5 = r21
            r8 = r22
        L_0x01e9:
            androidx.compose.runtime.OooO0Oo r0 = r17.OooOoo0()
            if (r0 != 0) goto L_0x01f0
            goto L_0x01fe
        L_0x01f0:
            androidx.compose.foundation.text.ClickableTextKt$ClickableText$3 r11 = new androidx.compose.foundation.text.ClickableTextKt$ClickableText$3
            r1 = r11
            r2 = r12
            r9 = r13
            r10 = r14
            r12 = r11
            r11 = r15
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            r0.OooOoO0(r12)
        L_0x01fe:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.ClickableTextKt$ClickableText$3.invoke(oOOO0O0O.o00oO0o.cWbN6pumKk, int):void");
    }
}
