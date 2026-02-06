package androidx.compose.material;

import androidx.compose.ui.text.input.Wja3o2vx62;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.OooooOO.C0933OooO0OO;
import oOOO0O0O.o000000o.OooO0O0;
import oOOO0O0O.o00000Oo.C1113Oooo0o;
import oOOO0O0O.o0000o0O.OooOOO;
import oOOO0O0O.o0000oo0.C1386OooOOo;
import oOOO0O0O.o00O0O.BsUTWEAMAI;
import oOOO0O0O.o00O0O.R7N8DF4OVS;
import oOOO0O0O.o00Ooo.C2610o00O0O;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;

final class TextFieldKt$TextField$6 extends Lambda implements Function2<C3061cWbN6pumKk, Integer, Unit> {
    final /* synthetic */ int $$changed;
    final /* synthetic */ int $$changed1;
    final /* synthetic */ int $$default;
    final /* synthetic */ C2610o00O0O $colors;
    final /* synthetic */ boolean $enabled;
    final /* synthetic */ C0933OooO0OO $interactionSource;
    final /* synthetic */ boolean $isError;
    final /* synthetic */ BsUTWEAMAI $keyboardActions;
    final /* synthetic */ R7N8DF4OVS $keyboardOptions;
    final /* synthetic */ Function2<C3061cWbN6pumKk, Integer, Unit> $label;
    final /* synthetic */ Function2<C3061cWbN6pumKk, Integer, Unit> $leadingIcon;
    final /* synthetic */ int $maxLines;
    final /* synthetic */ OooO0O0 $modifier;
    final /* synthetic */ Function1<Wja3o2vx62, Unit> $onValueChange;
    final /* synthetic */ Function2<C3061cWbN6pumKk, Integer, Unit> $placeholder;
    final /* synthetic */ boolean $readOnly;
    final /* synthetic */ C1113Oooo0o $shape;
    final /* synthetic */ boolean $singleLine;
    final /* synthetic */ OooOOO $textStyle;
    final /* synthetic */ Function2<C3061cWbN6pumKk, Integer, Unit> $trailingIcon;
    final /* synthetic */ Wja3o2vx62 $value;
    final /* synthetic */ C1386OooOOo $visualTransformation;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public TextFieldKt$TextField$6(Wja3o2vx62 wja3o2vx62, Function1<? super Wja3o2vx62, Unit> function1, OooO0O0 oooO0O0, boolean z, boolean z2, OooOOO oooOOO, Function2<? super C3061cWbN6pumKk, ? super Integer, Unit> function2, Function2<? super C3061cWbN6pumKk, ? super Integer, Unit> function22, Function2<? super C3061cWbN6pumKk, ? super Integer, Unit> function23, Function2<? super C3061cWbN6pumKk, ? super Integer, Unit> function24, boolean z3, C1386OooOOo oooOOo, R7N8DF4OVS r7n8df4ovs, BsUTWEAMAI bsUTWEAMAI, boolean z4, int i, C0933OooO0OO oooO0OO, C1113Oooo0o oooo0o, C2610o00O0O o00o0o, int i2, int i3, int i4) {
        super(2);
        this.$value = wja3o2vx62;
        this.$onValueChange = function1;
        this.$modifier = oooO0O0;
        this.$enabled = z;
        this.$readOnly = z2;
        this.$textStyle = oooOOO;
        this.$label = function2;
        this.$placeholder = function22;
        this.$leadingIcon = function23;
        this.$trailingIcon = function24;
        this.$isError = z3;
        this.$visualTransformation = oooOOo;
        this.$keyboardOptions = r7n8df4ovs;
        this.$keyboardActions = bsUTWEAMAI;
        this.$singleLine = z4;
        this.$maxLines = i;
        this.$interactionSource = oooO0OO;
        this.$shape = oooo0o;
        this.$colors = o00o0o;
        this.$$changed = i2;
        this.$$changed1 = i3;
        this.$$default = i4;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((C3061cWbN6pumKk) obj, ((Number) obj2).intValue());
        return Unit.INSTANCE;
    }

    /* JADX WARNING: Removed duplicated region for block: B:100:0x016d  */
    /* JADX WARNING: Removed duplicated region for block: B:108:0x0183  */
    /* JADX WARNING: Removed duplicated region for block: B:111:0x018a  */
    /* JADX WARNING: Removed duplicated region for block: B:120:0x01a7  */
    /* JADX WARNING: Removed duplicated region for block: B:121:0x01aa  */
    /* JADX WARNING: Removed duplicated region for block: B:130:0x01c3  */
    /* JADX WARNING: Removed duplicated region for block: B:140:0x01e0  */
    /* JADX WARNING: Removed duplicated region for block: B:149:0x0201  */
    /* JADX WARNING: Removed duplicated region for block: B:150:0x0206  */
    /* JADX WARNING: Removed duplicated region for block: B:159:0x0220  */
    /* JADX WARNING: Removed duplicated region for block: B:160:0x0229  */
    /* JADX WARNING: Removed duplicated region for block: B:169:0x0242  */
    /* JADX WARNING: Removed duplicated region for block: B:171:0x0249  */
    /* JADX WARNING: Removed duplicated region for block: B:179:0x025f  */
    /* JADX WARNING: Removed duplicated region for block: B:186:0x0277  */
    /* JADX WARNING: Removed duplicated region for block: B:189:0x0281  */
    /* JADX WARNING: Removed duplicated region for block: B:197:0x029b  */
    /* JADX WARNING: Removed duplicated region for block: B:204:0x02bd  */
    /* JADX WARNING: Removed duplicated region for block: B:205:0x02ec  */
    /* JADX WARNING: Removed duplicated region for block: B:280:0x054f  */
    /* JADX WARNING: Removed duplicated region for block: B:282:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:87:0x0149  */
    /* JADX WARNING: Removed duplicated region for block: B:89:0x014e  */
    /* JADX WARNING: Removed duplicated region for block: B:97:0x0162  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void invoke(oOOO0O0O.o00oO0o.C3061cWbN6pumKk r77, int r78) {
        /*
            r76 = this;
            r0 = r76
            androidx.compose.ui.text.input.Wja3o2vx62 r15 = r0.$value
            kotlin.jvm.functions.Function1<androidx.compose.ui.text.input.Wja3o2vx62, kotlin.Unit> r3 = r0.$onValueChange
            oOOO0O0O.o000000o.OooO0O0 r4 = r0.$modifier
            boolean r1 = r0.$enabled
            boolean r5 = r0.$readOnly
            oOOO0O0O.o0000o0O.OooOOO r13 = r0.$textStyle
            kotlin.jvm.functions.Function2<oOOO0O0O.o00oO0o.cWbN6pumKk, java.lang.Integer, kotlin.Unit> r6 = r0.$label
            kotlin.jvm.functions.Function2<oOOO0O0O.o00oO0o.cWbN6pumKk, java.lang.Integer, kotlin.Unit> r7 = r0.$placeholder
            kotlin.jvm.functions.Function2<oOOO0O0O.o00oO0o.cWbN6pumKk, java.lang.Integer, kotlin.Unit> r2 = r0.$leadingIcon
            kotlin.jvm.functions.Function2<oOOO0O0O.o00oO0o.cWbN6pumKk, java.lang.Integer, kotlin.Unit> r8 = r0.$trailingIcon
            boolean r9 = r0.$isError
            oOOO0O0O.o0000oo0.OooOOo r14 = r0.$visualTransformation
            oOOO0O0O.o00O0O.R7N8DF4OVS r10 = r0.$keyboardOptions
            oOOO0O0O.o00O0O.BsUTWEAMAI r11 = r0.$keyboardActions
            boolean r12 = r0.$singleLine
            r28 = r12
            int r12 = r0.$maxLines
            r30 = r12
            oOOO0O0O.OooooOO.OooO0OO r12 = r0.$interactionSource
            r31 = r12
            oOOO0O0O.o00000Oo.Oooo0o r12 = r0.$shape
            r32 = r12
            oOOO0O0O.o00Ooo.o00O0O r12 = r0.$colors
            r33 = r12
            int r12 = r0.$$changed
            r34 = 1
            r35 = r11
            r11 = r12 | 1
            r36 = r10
            int r10 = r0.$$changed1
            r37 = r14
            int r14 = r0.$$default
            int r38 = androidx.compose.material.C0337OoooOOo.HISPj7KHQ7
            java.lang.String r0 = "value"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r15, r0)
            java.lang.String r0 = "onValueChange"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r3, r0)
            r0 = r77
            androidx.compose.runtime.DxDJysLV5r r0 = (androidx.compose.runtime.DxDJysLV5r) r0
            r38 = r9
            r9 = -1576622884(0xffffffffa206a4dc, float:-1.8247662E-18)
            r0.o0ooOOo(r9)
            r9 = r14 & 1
            if (r9 == 0) goto L_0x0062
            r9 = r12 | 7
        L_0x0060:
            r12 = 2
            goto L_0x0073
        L_0x0062:
            r9 = r11 & 14
            if (r9 != 0) goto L_0x0071
            boolean r9 = r0.OooO0oO(r15)
            if (r9 == 0) goto L_0x006e
            r9 = 4
            goto L_0x006f
        L_0x006e:
            r9 = 2
        L_0x006f:
            r9 = r9 | r11
            goto L_0x0060
        L_0x0071:
            r9 = r11
            goto L_0x0060
        L_0x0073:
            r27 = r14 & 2
            if (r27 == 0) goto L_0x007c
            r9 = r9 | 48
        L_0x0079:
            r26 = 4
            goto L_0x008e
        L_0x007c:
            r27 = r11 & 112(0x70, float:1.57E-43)
            if (r27 != 0) goto L_0x0079
            boolean r27 = r0.OooO0oO(r3)
            if (r27 == 0) goto L_0x0089
            r27 = 32
            goto L_0x008b
        L_0x0089:
            r27 = 16
        L_0x008b:
            r9 = r9 | r27
            goto L_0x0079
        L_0x008e:
            r27 = r14 & 4
            if (r27 == 0) goto L_0x0095
            r9 = r9 | 384(0x180, float:5.38E-43)
            goto L_0x00a5
        L_0x0095:
            r12 = r11 & 896(0x380, float:1.256E-42)
            if (r12 != 0) goto L_0x00a5
            boolean r12 = r0.OooO0oO(r4)
            if (r12 == 0) goto L_0x00a2
            r12 = 256(0x100, float:3.59E-43)
            goto L_0x00a4
        L_0x00a2:
            r12 = 128(0x80, float:1.794E-43)
        L_0x00a4:
            r9 = r9 | r12
        L_0x00a5:
            r12 = r14 & 8
            if (r12 == 0) goto L_0x00b0
            r9 = r9 | 3072(0xc00, float:4.305E-42)
            r39 = r4
        L_0x00ad:
            r4 = 16
            goto L_0x00c3
        L_0x00b0:
            r39 = r4
            r4 = r11 & 7168(0x1c00, float:1.0045E-41)
            if (r4 != 0) goto L_0x00ad
            boolean r4 = r0.OooO0oo(r1)
            if (r4 == 0) goto L_0x00bf
            r4 = 2048(0x800, float:2.87E-42)
            goto L_0x00c1
        L_0x00bf:
            r4 = 1024(0x400, float:1.435E-42)
        L_0x00c1:
            r9 = r9 | r4
            goto L_0x00ad
        L_0x00c3:
            r25 = r14 & 16
            r40 = 57344(0xe000, float:8.0356E-41)
            if (r25 == 0) goto L_0x00cd
            r9 = r9 | 24576(0x6000, float:3.4438E-41)
            goto L_0x00de
        L_0x00cd:
            r41 = r11 & r40
            if (r41 != 0) goto L_0x00de
            boolean r41 = r0.OooO0oo(r5)
            if (r41 == 0) goto L_0x00da
            r41 = 16384(0x4000, float:2.2959E-41)
            goto L_0x00dc
        L_0x00da:
            r41 = 8192(0x2000, float:1.14794E-41)
        L_0x00dc:
            r9 = r9 | r41
        L_0x00de:
            r41 = 458752(0x70000, float:6.42848E-40)
            r42 = r11 & r41
            r43 = 65536(0x10000, float:9.18355E-41)
            r44 = 131072(0x20000, float:1.83671E-40)
            if (r42 != 0) goto L_0x00fb
            r24 = 32
            r42 = r14 & 32
            if (r42 != 0) goto L_0x00f7
            boolean r42 = r0.OooO0oO(r13)
            if (r42 == 0) goto L_0x00f7
            r42 = r44
            goto L_0x00f9
        L_0x00f7:
            r42 = r43
        L_0x00f9:
            r9 = r9 | r42
        L_0x00fb:
            r42 = r14 & 64
            r45 = 524288(0x80000, float:7.34684E-40)
            r46 = 1048576(0x100000, float:1.469368E-39)
            r47 = 1572864(0x180000, float:2.204052E-39)
            r48 = 3670016(0x380000, float:5.142788E-39)
            if (r42 == 0) goto L_0x010e
            r9 = r9 | r47
        L_0x0109:
            r49 = r1
            r4 = 128(0x80, float:1.794E-43)
            goto L_0x0120
        L_0x010e:
            r49 = r11 & r48
            if (r49 != 0) goto L_0x0109
            boolean r49 = r0.OooO0oO(r6)
            if (r49 == 0) goto L_0x011b
            r49 = r46
            goto L_0x011d
        L_0x011b:
            r49 = r45
        L_0x011d:
            r9 = r9 | r49
            goto L_0x0109
        L_0x0120:
            r1 = r14 & 128(0x80, float:1.794E-43)
            r50 = 4194304(0x400000, float:5.877472E-39)
            r51 = 8388608(0x800000, float:1.17549435E-38)
            r52 = 29360128(0x1c00000, float:7.052966E-38)
            if (r1 == 0) goto L_0x0133
            r53 = 12582912(0xc00000, float:1.7632415E-38)
        L_0x012c:
            r9 = r9 | r53
        L_0x012e:
            r53 = r5
            r4 = 256(0x100, float:3.59E-43)
            goto L_0x0143
        L_0x0133:
            r53 = r11 & r52
            if (r53 != 0) goto L_0x012e
            boolean r53 = r0.OooO0oO(r7)
            if (r53 == 0) goto L_0x0140
            r53 = r51
            goto L_0x012c
        L_0x0140:
            r53 = r50
            goto L_0x012c
        L_0x0143:
            r5 = r14 & 256(0x100, float:3.59E-43)
            r54 = 234881024(0xe000000, float:1.5777218E-30)
            if (r5 == 0) goto L_0x014e
            r55 = 100663296(0x6000000, float:2.4074124E-35)
        L_0x014b:
            r9 = r9 | r55
            goto L_0x015e
        L_0x014e:
            r55 = r11 & r54
            if (r55 != 0) goto L_0x015e
            boolean r55 = r0.OooO0oO(r2)
            if (r55 == 0) goto L_0x015b
            r55 = 67108864(0x4000000, float:1.5046328E-36)
            goto L_0x014b
        L_0x015b:
            r55 = 33554432(0x2000000, float:9.403955E-38)
            goto L_0x014b
        L_0x015e:
            r4 = r14 & 512(0x200, float:7.175E-43)
            if (r4 == 0) goto L_0x016d
            r56 = 805306368(0x30000000, float:4.656613E-10)
        L_0x0164:
            r9 = r9 | r56
        L_0x0166:
            r21 = r2
            r56 = r6
            r2 = 1024(0x400, float:1.435E-42)
            goto L_0x017f
        L_0x016d:
            r29 = 1879048192(0x70000000, float:1.58456325E29)
            r56 = r11 & r29
            if (r56 != 0) goto L_0x0166
            boolean r56 = r0.OooO0oO(r8)
            if (r56 == 0) goto L_0x017c
            r56 = 536870912(0x20000000, float:1.0842022E-19)
            goto L_0x0164
        L_0x017c:
            r56 = 268435456(0x10000000, float:2.5243549E-29)
            goto L_0x0164
        L_0x017f:
            r6 = r14 & 1024(0x400, float:1.435E-42)
            if (r6 == 0) goto L_0x018a
            r26 = r10 | 6
        L_0x0185:
            r20 = r7
        L_0x0187:
            r2 = 2048(0x800, float:2.87E-42)
            goto L_0x01a3
        L_0x018a:
            r57 = r10 & 14
            if (r57 != 0) goto L_0x019e
            r2 = r38
            boolean r38 = r0.OooO0oo(r2)
            if (r38 == 0) goto L_0x0197
            goto L_0x0199
        L_0x0197:
            r26 = 2
        L_0x0199:
            r26 = r10 | r26
            r38 = r2
            goto L_0x0185
        L_0x019e:
            r20 = r7
            r26 = r10
            goto L_0x0187
        L_0x01a3:
            r7 = r14 & 2048(0x800, float:2.87E-42)
            if (r7 == 0) goto L_0x01aa
            r26 = r26 | 48
            goto L_0x01bf
        L_0x01aa:
            r58 = r10 & 112(0x70, float:1.57E-43)
            if (r58 != 0) goto L_0x01bf
            r2 = r37
            boolean r37 = r0.OooO0oO(r2)
            if (r37 == 0) goto L_0x01b9
            r23 = 32
            goto L_0x01bb
        L_0x01b9:
            r23 = 16
        L_0x01bb:
            r26 = r26 | r23
            r37 = r2
        L_0x01bf:
            r2 = r10 & 896(0x380, float:1.256E-42)
            if (r2 != 0) goto L_0x01da
            r2 = r14 & 4096(0x1000, float:5.74E-42)
            if (r2 != 0) goto L_0x01d2
            r2 = r36
            boolean r23 = r0.OooO0oO(r2)
            if (r23 == 0) goto L_0x01d4
            r22 = 256(0x100, float:3.59E-43)
            goto L_0x01d6
        L_0x01d2:
            r2 = r36
        L_0x01d4:
            r22 = 128(0x80, float:1.794E-43)
        L_0x01d6:
            r26 = r26 | r22
            r36 = r2
        L_0x01da:
            r2 = r10 & 7168(0x1c00, float:1.0045E-41)
            r22 = r8
            if (r2 != 0) goto L_0x01f7
            r2 = 8192(0x2000, float:1.14794E-41)
            r8 = r14 & 8192(0x2000, float:1.14794E-41)
            r2 = r35
            if (r8 != 0) goto L_0x01f1
            boolean r8 = r0.OooO0oO(r2)
            if (r8 == 0) goto L_0x01f1
            r57 = 2048(0x800, float:2.87E-42)
            goto L_0x01f3
        L_0x01f1:
            r57 = 1024(0x400, float:1.435E-42)
        L_0x01f3:
            r26 = r26 | r57
            r35 = r2
        L_0x01f7:
            r18 = r13
            r8 = r26
            r2 = 16384(0x4000, float:2.2959E-41)
            r13 = r14 & 16384(0x4000, float:2.2959E-41)
            if (r13 == 0) goto L_0x0206
            r8 = r8 | 24576(0x6000, float:3.4438E-41)
            r2 = r28
            goto L_0x0219
        L_0x0206:
            r23 = r10 & r40
            r2 = r28
            if (r23 != 0) goto L_0x0219
            boolean r26 = r0.OooO0oo(r2)
            if (r26 == 0) goto L_0x0215
            r23 = 16384(0x4000, float:2.2959E-41)
            goto L_0x0217
        L_0x0215:
            r23 = 8192(0x2000, float:1.14794E-41)
        L_0x0217:
            r8 = r8 | r23
        L_0x0219:
            r23 = 32768(0x8000, float:4.5918E-41)
            r23 = r14 & r23
            if (r23 == 0) goto L_0x0229
            r26 = 196608(0x30000, float:2.75506E-40)
            r8 = r8 | r26
            r28 = r2
            r2 = r30
            goto L_0x023e
        L_0x0229:
            r26 = r10 & r41
            r28 = r2
            r2 = r30
            if (r26 != 0) goto L_0x023e
            boolean r26 = r0.OooO0o0(r2)
            if (r26 == 0) goto L_0x023a
            r26 = r44
            goto L_0x023c
        L_0x023a:
            r26 = r43
        L_0x023c:
            r8 = r8 | r26
        L_0x023e:
            r26 = r14 & r43
            if (r26 == 0) goto L_0x0249
            r8 = r8 | r47
        L_0x0244:
            r30 = r2
            r2 = r31
            goto L_0x025b
        L_0x0249:
            r30 = r10 & r48
            if (r30 != 0) goto L_0x0244
            r30 = r2
            r2 = r31
            boolean r31 = r0.OooO0oO(r2)
            if (r31 == 0) goto L_0x0259
            r45 = r46
        L_0x0259:
            r8 = r8 | r45
        L_0x025b:
            r31 = r10 & r52
            if (r31 != 0) goto L_0x0277
            r31 = r14 & r44
            if (r31 != 0) goto L_0x0270
            r31 = r2
            r2 = r32
            boolean r32 = r0.OooO0oO(r2)
            if (r32 == 0) goto L_0x0274
            r50 = r51
            goto L_0x0274
        L_0x0270:
            r31 = r2
            r2 = r32
        L_0x0274:
            r8 = r8 | r50
            goto L_0x027b
        L_0x0277:
            r31 = r2
            r2 = r32
        L_0x027b:
            r32 = r10 & r54
            r40 = 262144(0x40000, float:3.67342E-40)
            if (r32 != 0) goto L_0x029b
            r32 = r14 & r40
            if (r32 != 0) goto L_0x0292
            r32 = r2
            r2 = r33
            boolean r33 = r0.OooO0oO(r2)
            if (r33 == 0) goto L_0x0296
            r16 = 67108864(0x4000000, float:1.5046328E-36)
            goto L_0x0298
        L_0x0292:
            r32 = r2
            r2 = r33
        L_0x0296:
            r16 = 33554432(0x2000000, float:9.403955E-38)
        L_0x0298:
            r8 = r8 | r16
            goto L_0x029f
        L_0x029b:
            r32 = r2
            r2 = r33
        L_0x029f:
            r16 = 1533916891(0x5b6db6db, float:6.6910621E16)
            r33 = r2
            r2 = r9 & r16
            r16 = r15
            r15 = 306783378(0x12492492, float:6.3469493E-28)
            if (r2 != r15) goto L_0x02ec
            r2 = 191739611(0xb6db6db, float:4.5782105E-32)
            r2 = r2 & r8
            r15 = 38347922(0x2492492, float:1.4777643E-37)
            if (r2 != r15) goto L_0x02ec
            boolean r2 = r0.OoooO0()
            if (r2 != 0) goto L_0x02bd
            goto L_0x02ec
        L_0x02bd:
            r0.o0OoOo0()
            r57 = r10
            r78 = r11
            r10 = r16
            r23 = r20
            r24 = r21
            r25 = r22
            r34 = r33
            r29 = r35
            r27 = r37
            r26 = r38
            r19 = r49
            r20 = r53
            r22 = r56
            r56 = r14
            r21 = r18
            r33 = r32
            r18 = r39
            r32 = r31
            r31 = r30
            r30 = r28
            r28 = r36
            goto L_0x0548
        L_0x02ec:
            r0.o00O0O()
            boolean r2 = r0.Oooo0oO()
            r15 = 0
            if (r2 == 0) goto L_0x03df
            if (r27 == 0) goto L_0x02fb
            oOOO0O0O.o000000o.OyIbF7L6XB r2 = oOOO0O0O.o000000o.OyIbF7L6XB.o0000OO0
            goto L_0x02fd
        L_0x02fb:
            r2 = r39
        L_0x02fd:
            if (r12 == 0) goto L_0x0301
            r49 = r34
        L_0x0301:
            if (r25 == 0) goto L_0x0305
            r53 = r15
        L_0x0305:
            r12 = 32
            r12 = r12 & r14
            if (r12 == 0) goto L_0x031b
            oOOO0O0O.o00oO0o.OoooOo0 r12 = androidx.compose.material.C0341Ooooo00.DxDJysLV5r()
            java.lang.Object r12 = r0.OooOOOO(r12)
            oOOO0O0O.o0000o0O.OooOOO r12 = (oOOO0O0O.o0000o0O.OooOOO) r12
            r17 = -458753(0xfffffffffff8ffff, float:NaN)
            r9 = r9 & r17
            r18 = r12
        L_0x031b:
            r12 = 0
            if (r42 == 0) goto L_0x0320
            r56 = r12
        L_0x0320:
            if (r1 == 0) goto L_0x0324
            r20 = r12
        L_0x0324:
            if (r5 == 0) goto L_0x0328
            r21 = r12
        L_0x0328:
            if (r4 == 0) goto L_0x032c
            r22 = r12
        L_0x032c:
            if (r6 == 0) goto L_0x0330
            r38 = r15
        L_0x0330:
            if (r7 == 0) goto L_0x0337
            oOOO0O0O.o0000oo0.OooOOo r1 = oOOO0O0O.o0000oo0.C1387OooOOo0.HISPj7KHQ7()
            goto L_0x0339
        L_0x0337:
            r1 = r37
        L_0x0339:
            r4 = r14 & 4096(0x1000, float:5.74E-42)
            if (r4 == 0) goto L_0x0346
            oOOO0O0O.o00O0O.R7N8DF4OVS r4 = oOOO0O0O.o00O0O.R7N8DF4OVS.Default
            r8 = r8 & -897(0xfffffffffffffc7f, float:NaN)
        L_0x0343:
            r5 = 8192(0x2000, float:1.14794E-41)
            goto L_0x0349
        L_0x0346:
            r4 = r36
            goto L_0x0343
        L_0x0349:
            r5 = r5 & r14
            if (r5 == 0) goto L_0x0355
            oOOO0O0O.o00O0O.BsUTWEAMAI r5 = new oOOO0O0O.o00O0O.BsUTWEAMAI
            r5.<init>()
            r8 = r8 & -7169(0xffffffffffffe3ff, float:NaN)
            r35 = r5
        L_0x0355:
            if (r13 == 0) goto L_0x0359
            r12 = r15
            goto L_0x035b
        L_0x0359:
            r12 = r28
        L_0x035b:
            if (r23 == 0) goto L_0x0362
            r5 = 2147483647(0x7fffffff, float:NaN)
            r30 = r5
        L_0x0362:
            if (r26 == 0) goto L_0x037f
            r5 = -492369756(0xffffffffe2a708a4, float:-1.5406144E21)
            r0.o0ooOO0(r5)
            java.lang.Object r5 = r0.OooooOo()
            java.lang.Object r6 = oOOO0O0O.o00oO0o.C3058R7N8DF4OVS.HISPj7KHQ7()
            if (r5 != r6) goto L_0x0378
            oOOO0O0O.OooooOO.OooO0Oo r5 = oOOO0O0O.OoooOoo.C0810OooO0o.OooOOOo(r0)
        L_0x0378:
            r0.OooOo(r15)
            oOOO0O0O.OooooOO.OooO0OO r5 = (oOOO0O0O.OooooOO.C0933OooO0OO) r5
            r31 = r5
        L_0x037f:
            r5 = r14 & r44
            if (r5 == 0) goto L_0x03ab
            androidx.compose.material.o000oOoO r5 = androidx.compose.material.o000oOoO.HISPj7KHQ7
            oOOO0O0O.o00oO0o.OoooOo0 r5 = androidx.compose.material.C0324Oooo00o.HISPj7KHQ7()
            java.lang.Object r5 = r0.OooOOOO(r5)
            oOOO0O0O.o00Ooo.OoooOoO r5 = (oOOO0O0O.o00Ooo.C2592OoooOoO) r5
            oOOO0O0O.ooOO.HISPj7KHQ7 r23 = r5.eyd3OXAZgV()
            oOOO0O0O.ooOO.Wja3o2vx62 r26 = oOOO0O0O.ooOO.C3552eyd3OXAZgV.HISPj7KHQ7()
            oOOO0O0O.ooOO.Wja3o2vx62 r27 = oOOO0O0O.ooOO.C3552eyd3OXAZgV.HISPj7KHQ7()
            r24 = 0
            r25 = 0
            r28 = 3
            oOOO0O0O.ooOO.R7N8DF4OVS r5 = oOOO0O0O.ooOO.C3548HISPj7KHQ7.eyd3OXAZgV(r23, r24, r25, r26, r27, r28)
            r6 = -29360129(0xfffffffffe3fffff, float:-6.380294E37)
            r8 = r8 & r6
            r32 = r5
        L_0x03ab:
            r5 = r14 & r40
            if (r5 == 0) goto L_0x03dc
            androidx.compose.material.o000oOoO r5 = androidx.compose.material.o000oOoO.HISPj7KHQ7
            oOOO0O0O.o00Ooo.OooOo0O r5 = androidx.compose.material.o000oOoO.SJowARcXwM(r0)
            r6 = -234881025(0xfffffffff1ffffff, float:-2.535301E30)
            r8 = r8 & r6
            r55 = r1
            r33 = r5
        L_0x03bd:
            r51 = r12
            r77 = r18
            r7 = r20
            r60 = r31
            r59 = r32
            r50 = r35
            r13 = r38
            r1 = r49
            r5 = r53
            r6 = r56
            r49 = r4
            r12 = r9
            r9 = r22
            r53 = r30
            r4 = r2
            r2 = r21
            goto L_0x042a
        L_0x03dc:
            r55 = r1
            goto L_0x03bd
        L_0x03df:
            r0.o0OoOo0()
            r1 = 32
            r1 = r1 & r14
            if (r1 == 0) goto L_0x03eb
            r1 = -458753(0xfffffffffff8ffff, float:NaN)
            r9 = r9 & r1
        L_0x03eb:
            r1 = r14 & 4096(0x1000, float:5.74E-42)
            if (r1 == 0) goto L_0x03f1
            r8 = r8 & -897(0xfffffffffffffc7f, float:NaN)
        L_0x03f1:
            r1 = 8192(0x2000, float:1.14794E-41)
            r1 = r1 & r14
            if (r1 == 0) goto L_0x03f8
            r8 = r8 & -7169(0xffffffffffffe3ff, float:NaN)
        L_0x03f8:
            r1 = r14 & r44
            if (r1 == 0) goto L_0x0401
            r1 = -29360129(0xfffffffffe3fffff, float:-6.380294E37)
            r1 = r1 & r8
            r8 = r1
        L_0x0401:
            r1 = r14 & r40
            if (r1 == 0) goto L_0x0409
            r1 = -234881025(0xfffffffff1ffffff, float:-2.535301E30)
            r8 = r8 & r1
        L_0x0409:
            r12 = r9
            r77 = r18
            r7 = r20
            r2 = r21
            r9 = r22
            r51 = r28
            r60 = r31
            r59 = r32
            r50 = r35
            r55 = r37
            r13 = r38
            r4 = r39
            r1 = r49
            r5 = r53
            r6 = r56
            r53 = r30
            r49 = r36
        L_0x042a:
            r0.OooOoO0()
            r15 = -833020145(0xffffffffce591f0f, float:-9.1067283E8)
            r0.o0ooOO0(r15)
            long r17 = r77.DxDJysLV5r()
            long r19 = oOOO0O0O.o00000Oo.OooOO0O.Unspecified
            int r15 = (r17 > r19 ? 1 : (r17 == r19 ? 0 : -1))
            if (r15 == 0) goto L_0x0443
        L_0x043f:
            r62 = r17
            r15 = 0
            goto L_0x0456
        L_0x0443:
            r15 = r33
            oOOO0O0O.o00Ooo.OooOo0O r15 = (oOOO0O0O.o00Ooo.C2564OooOo0O) r15
            oOOO0O0O.o00oO0o.Oooo0oO r15 = r15.cWbN6pumKk(r1, r0)
            java.lang.Object r15 = r15.getValue()
            oOOO0O0O.o00000Oo.OooOO0O r15 = (oOOO0O0O.o00000Oo.OooOO0O) r15
            long r17 = r15.OooO0oo()
            goto L_0x043f
        L_0x0456:
            r0.OooOo(r15)
            oOOO0O0O.o0000o0O.OooOOO r15 = new oOOO0O0O.o0000o0O.OooOOO
            r72 = 0
            r75 = 262142(0x3fffe, float:3.67339E-40)
            r64 = 0
            r66 = 0
            r67 = 0
            r68 = 0
            r69 = 0
            r71 = 0
            r73 = 0
            r61 = r15
            r61.<init>(r62, r64, r66, r67, r68, r69, r71, r72, r73, r75)
            r56 = r14
            r14 = r77
            oOOO0O0O.o0000o0O.OooOOO r34 = r14.OooOOO0(r15)
            androidx.compose.material.o000oOoO r15 = androidx.compose.material.o000oOoO.HISPj7KHQ7
            r15 = r33
            oOOO0O0O.o00Ooo.OooOo0O r15 = (oOOO0O0O.o00Ooo.C2564OooOo0O) r15
            oOOO0O0O.o00oO0o.Oooo0oO r17 = r15.HISPj7KHQ7(r0)
            java.lang.Object r17 = r17.getValue()
            oOOO0O0O.o00000Oo.OooOO0O r17 = (oOOO0O0O.o00000Oo.OooOO0O) r17
            r57 = r10
            r78 = r11
            long r10 = r17.OooO0oo()
            r58 = r14
            r14 = r59
            oOOO0O0O.o000000o.OooO0O0 r10 = oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62.OooO0OO(r4, r10, r14)
            r11 = r60
            oOOO0O0O.o000000o.OooO0O0 r10 = androidx.compose.material.o000oOoO.R7N8DF4OVS(r10, r1, r13, r11, r15)
            r59 = r4
            float r4 = androidx.compose.material.o000oOoO.BsUTWEAMAI()
            r60 = r14
            float r14 = androidx.compose.material.o000oOoO.DxDJysLV5r()
            oOOO0O0O.o000000o.OooO0O0 r31 = androidx.compose.foundation.layout.OooO.Wja3o2vx62(r10, r4, r14)
            oOOO0O0O.o00000Oo.Oooo0oO r4 = new oOOO0O0O.o00000Oo.Oooo0oO
            r42 = r4
            oOOO0O0O.o00oO0o.Oooo0oO r10 = r15.Wja3o2vx62(r13, r0)
            java.lang.Object r10 = r10.getValue()
            oOOO0O0O.o00000Oo.OooOO0O r10 = (oOOO0O0O.o00000Oo.OooOO0O) r10
            r77 = r15
            long r14 = r10.OooO0oo()
            r4.<init>(r14)
            androidx.compose.material.TextFieldKt$TextField$5 r4 = new androidx.compose.material.TextFieldKt$TextField$5
            r14 = r77
            r10 = r16
            r15 = r4
            r17 = r1
            r18 = r51
            r19 = r55
            r20 = r11
            r21 = r13
            r22 = r6
            r23 = r7
            r24 = r2
            r25 = r9
            r26 = r14
            r27 = r12
            r28 = r8
            r15.<init>(r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28)
            r15 = -2078585677(0xffffffff841b4cb3, float:-1.8255381E-36)
            androidx.compose.runtime.internal.HISPj7KHQ7 r43 = oOOO0O0O.o0O0O00.HISPj7KHQ7.Wja3o2vx62(r0, r15, r4)
            r4 = 64638(0xfc7e, float:9.0577E-41)
            r4 = r4 & r12
            int r12 = r8 << 12
            r15 = r12 & r48
            r4 = r4 | r15
            r15 = r12 & r52
            r4 = r4 | r15
            r15 = r12 & r54
            r4 = r4 | r15
            r15 = 1879048192(0x70000000, float:1.58456325E29)
            r12 = r12 & r15
            r45 = r4 | r12
            int r4 = r8 >> 3
            r4 = r4 & 14
            r4 = r4 | 24576(0x6000, float:3.4438E-41)
            int r8 = r8 >> 12
            r8 = r8 & 896(0x380, float:1.256E-42)
            r46 = r4 | r8
            r47 = 2048(0x800, float:2.87E-42)
            r40 = 0
            r29 = r10
            r30 = r3
            r32 = r1
            r33 = r5
            r35 = r49
            r36 = r50
            r37 = r51
            r38 = r53
            r39 = r55
            r41 = r11
            r44 = r0
            androidx.compose.foundation.text.Wja3o2vx62.eyd3OXAZgV(r29, r30, r31, r32, r33, r34, r35, r36, r37, r38, r39, r40, r41, r42, r43, r44, r45, r46, r47)
            r19 = r1
            r20 = r5
            r32 = r11
            r26 = r13
            r34 = r14
            r28 = r49
            r29 = r50
            r30 = r51
            r31 = r53
            r27 = r55
            r21 = r58
            r18 = r59
            r33 = r60
        L_0x0548:
            androidx.compose.runtime.OooO0Oo r0 = r0.OooOoo0()
            if (r0 != 0) goto L_0x054f
            goto L_0x0562
        L_0x054f:
            androidx.compose.material.TextFieldKt$TextField$6 r1 = new androidx.compose.material.TextFieldKt$TextField$6
            r15 = r1
            r16 = r10
            r17 = r3
            r35 = r78
            r36 = r57
            r37 = r56
            r15.<init>(r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, r36, r37)
            r0.OooOoO0(r1)
        L_0x0562:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material.TextFieldKt$TextField$6.invoke(oOOO0O0O.o00oO0o.cWbN6pumKk, int):void");
    }
}
