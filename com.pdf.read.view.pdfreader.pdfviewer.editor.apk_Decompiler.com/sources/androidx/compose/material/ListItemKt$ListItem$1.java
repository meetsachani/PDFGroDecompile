package androidx.compose.material;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o000000o.OooO0O0;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;

final class ListItemKt$ListItem$1 extends Lambda implements Function2<C3061cWbN6pumKk, Integer, Unit> {
    final /* synthetic */ int $$changed;
    final /* synthetic */ int $$default;
    final /* synthetic */ Function2<C3061cWbN6pumKk, Integer, Unit> $icon;
    final /* synthetic */ OooO0O0 $modifier;
    final /* synthetic */ Function2<C3061cWbN6pumKk, Integer, Unit> $overlineText;
    final /* synthetic */ Function2<C3061cWbN6pumKk, Integer, Unit> $secondaryText;
    final /* synthetic */ boolean $singleLineSecondaryText;
    final /* synthetic */ Function2<C3061cWbN6pumKk, Integer, Unit> $text;
    final /* synthetic */ Function2<C3061cWbN6pumKk, Integer, Unit> $trailing;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ListItemKt$ListItem$1(OooO0O0 oooO0O0, Function2<? super C3061cWbN6pumKk, ? super Integer, Unit> function2, Function2<? super C3061cWbN6pumKk, ? super Integer, Unit> function22, boolean z, Function2<? super C3061cWbN6pumKk, ? super Integer, Unit> function23, Function2<? super C3061cWbN6pumKk, ? super Integer, Unit> function24, Function2<? super C3061cWbN6pumKk, ? super Integer, Unit> function25, int i, int i2) {
        super(2);
        this.$modifier = oooO0O0;
        this.$icon = function2;
        this.$secondaryText = function22;
        this.$singleLineSecondaryText = z;
        this.$overlineText = function23;
        this.$trailing = function24;
        this.$text = function25;
        this.$$changed = i;
        this.$$default = i2;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((C3061cWbN6pumKk) obj, ((Number) obj2).intValue());
        return Unit.INSTANCE;
    }

    /* JADX WARNING: Removed duplicated region for block: B:104:0x01b5  */
    /* JADX WARNING: Removed duplicated region for block: B:106:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:63:0x00bd  */
    /* JADX WARNING: Removed duplicated region for block: B:64:0x00c0  */
    /* JADX WARNING: Removed duplicated region for block: B:75:0x00e8  */
    /* JADX WARNING: Removed duplicated region for block: B:76:0x00f4  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void invoke(oOOO0O0O.o00oO0o.C3061cWbN6pumKk r27, int r28) {
        /*
            r26 = this;
            r0 = r26
            oOOO0O0O.o000000o.OooO0O0 r1 = r0.$modifier
            kotlin.jvm.functions.Function2<oOOO0O0O.o00oO0o.cWbN6pumKk, java.lang.Integer, kotlin.Unit> r2 = r0.$icon
            kotlin.jvm.functions.Function2<oOOO0O0O.o00oO0o.cWbN6pumKk, java.lang.Integer, kotlin.Unit> r3 = r0.$secondaryText
            boolean r4 = r0.$singleLineSecondaryText
            kotlin.jvm.functions.Function2<oOOO0O0O.o00oO0o.cWbN6pumKk, java.lang.Integer, kotlin.Unit> r5 = r0.$overlineText
            kotlin.jvm.functions.Function2<oOOO0O0O.o00oO0o.cWbN6pumKk, java.lang.Integer, kotlin.Unit> r6 = r0.$trailing
            kotlin.jvm.functions.Function2<oOOO0O0O.o00oO0o.cWbN6pumKk, java.lang.Integer, kotlin.Unit> r14 = r0.$text
            int r7 = r0.$$changed
            r15 = r7 | 1
            int r13 = r0.$$default
            java.lang.String r8 = "text"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r14, r8)
            r8 = r27
            androidx.compose.runtime.DxDJysLV5r r8 = (androidx.compose.runtime.DxDJysLV5r) r8
            r9 = -450923337(0xffffffffe51f74b7, float:-4.706308E22)
            r8.o0ooOOo(r9)
            r9 = r13 & 1
            if (r9 == 0) goto L_0x002c
            r7 = r7 | 7
            goto L_0x003c
        L_0x002c:
            r7 = r15 & 14
            if (r7 != 0) goto L_0x003b
            boolean r7 = r8.OooO0oO(r1)
            if (r7 == 0) goto L_0x0038
            r7 = 4
            goto L_0x0039
        L_0x0038:
            r7 = 2
        L_0x0039:
            r7 = r7 | r15
            goto L_0x003c
        L_0x003b:
            r7 = r15
        L_0x003c:
            r10 = r13 & 2
            if (r10 == 0) goto L_0x0043
            r7 = r7 | 48
            goto L_0x0053
        L_0x0043:
            r11 = r15 & 112(0x70, float:1.57E-43)
            if (r11 != 0) goto L_0x0053
            boolean r11 = r8.OooO0oO(r2)
            if (r11 == 0) goto L_0x0050
            r11 = 32
            goto L_0x0052
        L_0x0050:
            r11 = 16
        L_0x0052:
            r7 = r7 | r11
        L_0x0053:
            r11 = r13 & 4
            if (r11 == 0) goto L_0x005a
            r7 = r7 | 384(0x180, float:5.38E-43)
            goto L_0x006a
        L_0x005a:
            r12 = r15 & 896(0x380, float:1.256E-42)
            if (r12 != 0) goto L_0x006a
            boolean r12 = r8.OooO0oO(r3)
            if (r12 == 0) goto L_0x0067
            r12 = 256(0x100, float:3.59E-43)
            goto L_0x0069
        L_0x0067:
            r12 = 128(0x80, float:1.794E-43)
        L_0x0069:
            r7 = r7 | r12
        L_0x006a:
            r12 = r13 & 8
            if (r12 == 0) goto L_0x0071
            r7 = r7 | 3072(0xc00, float:4.305E-42)
            goto L_0x0081
        L_0x0071:
            r0 = r15 & 7168(0x1c00, float:1.0045E-41)
            if (r0 != 0) goto L_0x0081
            boolean r0 = r8.OooO0oo(r4)
            if (r0 == 0) goto L_0x007e
            r0 = 2048(0x800, float:2.87E-42)
            goto L_0x0080
        L_0x007e:
            r0 = 1024(0x400, float:1.435E-42)
        L_0x0080:
            r7 = r7 | r0
        L_0x0081:
            r0 = r13 & 16
            if (r0 == 0) goto L_0x0088
            r7 = r7 | 24576(0x6000, float:3.4438E-41)
            goto L_0x009c
        L_0x0088:
            r16 = 57344(0xe000, float:8.0356E-41)
            r16 = r15 & r16
            if (r16 != 0) goto L_0x009c
            boolean r16 = r8.OooO0oO(r5)
            if (r16 == 0) goto L_0x0098
            r16 = 16384(0x4000, float:2.2959E-41)
            goto L_0x009a
        L_0x0098:
            r16 = 8192(0x2000, float:1.14794E-41)
        L_0x009a:
            r7 = r7 | r16
        L_0x009c:
            r16 = r13 & 32
            if (r16 == 0) goto L_0x00a5
            r17 = 196608(0x30000, float:2.75506E-40)
        L_0x00a2:
            r7 = r7 | r17
            goto L_0x00b7
        L_0x00a5:
            r17 = 458752(0x70000, float:6.42848E-40)
            r17 = r15 & r17
            if (r17 != 0) goto L_0x00b7
            boolean r17 = r8.OooO0oO(r6)
            if (r17 == 0) goto L_0x00b4
            r17 = 131072(0x20000, float:1.83671E-40)
            goto L_0x00a2
        L_0x00b4:
            r17 = 65536(0x10000, float:9.18355E-41)
            goto L_0x00a2
        L_0x00b7:
            r17 = r13 & 64
            r18 = 1572864(0x180000, float:2.204052E-39)
            if (r17 == 0) goto L_0x00c0
            r7 = r7 | r18
            goto L_0x00d3
        L_0x00c0:
            r17 = 3670016(0x380000, float:5.142788E-39)
            r17 = r15 & r17
            if (r17 != 0) goto L_0x00d3
            boolean r17 = r8.OooO0oO(r14)
            if (r17 == 0) goto L_0x00cf
            r17 = 1048576(0x100000, float:1.469368E-39)
            goto L_0x00d1
        L_0x00cf:
            r17 = 524288(0x80000, float:7.34684E-40)
        L_0x00d1:
            r7 = r7 | r17
        L_0x00d3:
            r17 = 2995931(0x2db6db, float:4.198194E-39)
            r19 = r1
            r1 = r7 & r17
            r17 = r2
            r2 = 599186(0x92492, float:8.39638E-40)
            if (r1 != r2) goto L_0x00f4
            boolean r1 = r8.OoooO0()
            if (r1 != 0) goto L_0x00e8
            goto L_0x00f4
        L_0x00e8:
            r8.o0OoOo0()
            r10 = r3
            r11 = r4
            r12 = r5
            r9 = r17
            r1 = r19
            goto L_0x01ae
        L_0x00f4:
            if (r9 == 0) goto L_0x00f9
            oOOO0O0O.o000000o.OyIbF7L6XB r1 = oOOO0O0O.o000000o.OyIbF7L6XB.o0000OO0
            goto L_0x00fb
        L_0x00f9:
            r1 = r19
        L_0x00fb:
            r2 = 0
            if (r10 == 0) goto L_0x0100
            r9 = r2
            goto L_0x0102
        L_0x0100:
            r9 = r17
        L_0x0102:
            if (r11 == 0) goto L_0x0105
            r3 = r2
        L_0x0105:
            r10 = 1
            if (r12 == 0) goto L_0x0109
            r4 = r10
        L_0x0109:
            if (r0 == 0) goto L_0x010c
            r5 = r2
        L_0x010c:
            if (r16 == 0) goto L_0x010f
            r6 = r2
        L_0x010f:
            oOOO0O0O.o00oO0o.OoooOo0 r0 = androidx.compose.material.C0345OooooOo.Wja3o2vx62()
            java.lang.Object r0 = r8.OooOOOO(r0)
            oOOO0O0O.o00Ooo.o00o0O r0 = (oOOO0O0O.o00Ooo.C2613o00o0O) r0
            oOOO0O0O.o0000o0O.OooOOO r2 = r0.cWbN6pumKk()
            float r11 = oOOO0O0O.oO0oOO0O.C8259OooOO0O.OooOooO(r8)
            androidx.compose.runtime.internal.HISPj7KHQ7 r19 = androidx.compose.material.DxDJysLV5r.OooO0oO(r11, r2, r14)
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r19)
            oOOO0O0O.o0000o0O.OooOOO r2 = r0.Wja3o2vx62()
            float r11 = oOOO0O0O.oO0oOO0O.C8259OooOO0O.OooOooo(r8)
            androidx.compose.runtime.internal.HISPj7KHQ7 r20 = androidx.compose.material.DxDJysLV5r.OooO0oO(r11, r2, r3)
            oOOO0O0O.o0000o0O.OooOOO r2 = r0.R7N8DF4OVS()
            float r11 = oOOO0O0O.oO0oOO0O.C8259OooOO0O.OooOooO(r8)
            androidx.compose.runtime.internal.HISPj7KHQ7 r21 = androidx.compose.material.DxDJysLV5r.OooO0oO(r11, r2, r5)
            oOOO0O0O.o0000o0O.OooOOO r0 = r0.DxDJysLV5r()
            float r2 = oOOO0O0O.oO0oOO0O.C8259OooOO0O.OooOooO(r8)
            androidx.compose.runtime.internal.HISPj7KHQ7 r22 = androidx.compose.material.DxDJysLV5r.OooO0oO(r2, r0, r6)
            androidx.compose.material.ListItemKt$ListItem$semanticsModifier$1 r0 = androidx.compose.material.ListItemKt$ListItem$semanticsModifier$1.INSTANCE
            oOOO0O0O.o000000o.OooO0O0 r17 = androidx.compose.ui.semantics.eyd3OXAZgV.Wja3o2vx62(r1, r10, r0)
            r0 = 0
            if (r20 != 0) goto L_0x0174
            if (r21 != 0) goto L_0x0174
            r2 = -210280579(0xfffffffff3775f7d, float:-1.9598908E31)
            r8.o0ooOO0(r2)
            androidx.compose.material.OooOoO r16 = androidx.compose.material.C0315OooOoO.HISPj7KHQ7
            r2 = r7 & 112(0x70, float:1.57E-43)
            r2 = r2 | 24576(0x6000, float:3.4438E-41)
            r23 = 0
            r18 = r9
            r20 = r22
            r21 = r8
            r22 = r2
            r16.HISPj7KHQ7(r17, r18, r19, r20, r21, r22, r23)
            r8.OooOo(r0)
            goto L_0x01ab
        L_0x0174:
            if (r21 != 0) goto L_0x0178
            if (r4 != 0) goto L_0x017a
        L_0x0178:
            if (r20 != 0) goto L_0x0193
        L_0x017a:
            r2 = -210280382(0xfffffffff3776042, float:-1.9599146E31)
            r8.o0ooOO0(r2)
            androidx.compose.material.OooooOO r16 = androidx.compose.material.C0344OooooOO.HISPj7KHQ7
            r2 = r7 & 112(0x70, float:1.57E-43)
            r24 = r2 | r18
            r25 = 0
            r18 = r9
            r23 = r8
            r16.HISPj7KHQ7(r17, r18, r19, r20, r21, r22, r23, r24, r25)
            r8.OooOo(r0)
            goto L_0x01ab
        L_0x0193:
            r2 = -210280168(0xfffffffff3776118, float:-1.9599405E31)
            r8.o0ooOO0(r2)
            androidx.compose.material.Ooooo0o r16 = androidx.compose.material.C0342Ooooo0o.HISPj7KHQ7
            r2 = r7 & 112(0x70, float:1.57E-43)
            r24 = r2 | r18
            r25 = 0
            r18 = r9
            r23 = r8
            r16.HISPj7KHQ7(r17, r18, r19, r20, r21, r22, r23, r24, r25)
            r8.OooOo(r0)
        L_0x01ab:
            r10 = r3
            r11 = r4
            r12 = r5
        L_0x01ae:
            androidx.compose.runtime.OooO0Oo r0 = r8.OooOoo0()
            if (r0 != 0) goto L_0x01b5
            goto L_0x01c3
        L_0x01b5:
            androidx.compose.material.ListItemKt$ListItem$1 r2 = new androidx.compose.material.ListItemKt$ListItem$1
            r7 = r2
            r8 = r1
            r1 = r13
            r13 = r6
            r16 = r1
            r7.<init>(r8, r9, r10, r11, r12, r13, r14, r15, r16)
            r0.OooOoO0(r2)
        L_0x01c3:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material.ListItemKt$ListItem$1.invoke(oOOO0O0O.o00oO0o.cWbN6pumKk, int):void");
    }
}
