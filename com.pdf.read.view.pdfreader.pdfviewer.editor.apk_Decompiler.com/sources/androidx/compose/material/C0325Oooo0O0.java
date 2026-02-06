package androidx.compose.material;

import androidx.compose.foundation.eyd3OXAZgV;
import androidx.compose.foundation.layout.OooO;
import androidx.compose.runtime.BsUTWEAMAI;
import androidx.compose.runtime.C0346OooO0Oo;
import androidx.compose.runtime.DxDJysLV5r;
import androidx.compose.ui.node.HISPj7KHQ7;
import androidx.compose.ui.unit.LayoutDirection;
import com.artifex.mupdf.fitz.PDFWidget;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.Ooooo00.C0842OooO0oo;
import oOOO0O0O.Ooooo00.C0866Oooo00o;
import oOOO0O0O.OooooOO.C0933OooO0OO;
import oOOO0O0O.OooooOo.C0952OooO0o;
import oOOO0O0O.OooooOo.C0953OooO0o0;
import oOOO0O0O.o000000o.C1079HISPj7KHQ7;
import oOOO0O0O.o000000o.OooO0O0;
import oOOO0O0O.o000000o.OyIbF7L6XB;
import oOOO0O0O.o00000Oo.OooOO0O;
import oOOO0O0O.o0000OO.OooOOO0;
import oOOO0O0O.o0000OOo.C1197HISPj7KHQ7;
import oOOO0O0O.o0000Oo0.o00O0O;
import oOOO0O0O.o000Ooo.C1491Wja3o2vx62;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o00Ooo.C2563OooOo00;
import oOOO0O0O.o00Ooo.C2593OoooOoo;
import oOOO0O0O.o00Ooo.C2597OooooOO;
import oOOO0O0O.o00oO0o.C2996DxDJysLV5r;
import oOOO0O0O.o00oO0o.C3017OooOo;
import oOOO0O0O.o00oO0o.C3058R7N8DF4OVS;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;
import oOOO0O0O.o00oO0o.o0OoOo0;
import oOOO0O0O.o0O000oo.C3595DxDJysLV5r;
import oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62;
import oOOO0O0O.o0ooO00o.C6676OooO0o;
import oOOO0O0O.oO0oOOoO.C8295BsUTWEAMAI;
import oOOO0O0O.oO0oOOoO.C8296DxDJysLV5r;
import oOOO0O0O.oO0oOoO0.C8368OooOo0o;
import oOOO0O0O.oOOoOoOO.C9591OooOO0o;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import oOOO0O0O.ooOO.C3551cWbN6pumKk;

/* renamed from: androidx.compose.material.Oooo0O0  reason: case insensitive filesystem */
public abstract class C0325Oooo0O0 {
    private static final OooO0O0 DefaultSliderConstraints;
    public static final /* synthetic */ int HISPj7KHQ7 = 0;
    private static final float SliderHeight;
    private static final float SliderMinWidth;
    /* access modifiers changed from: private */
    public static final C0866Oooo00o SliderToTickAnimation = new C0866Oooo00o(100, (C0842OooO0oo) null, 6);
    private static final float ThumbDefaultElevation = ((float) 1);
    private static final float ThumbPressedElevation = ((float) 6);
    private static final float ThumbRadius = ((float) 10);
    private static final float ThumbRippleRadius = ((float) 24);
    private static final float TrackHeight = ((float) 4);

    static {
        float f = (float) 48;
        SliderHeight = f;
        float f2 = (float) 144;
        SliderMinWidth = f2;
        DefaultSliderConstraints = OooO.SJowARcXwM(OooO.OooO0oO(OyIbF7L6XB.o0000OO0, f2, 0.0f, 2), 0.0f, f, 1);
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v11, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v26, resolved type: androidx.compose.material.SliderKt$CorrectValueSideEffect$1$1} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v5, resolved type: androidx.compose.material.SliderKt$CorrectValueSideEffect$1$1} */
    /* JADX WARNING: type inference failed for: r0v12 */
    /* JADX WARNING: Code restructure failed: missing block: B:48:0x0095, code lost:
        if (r0 == oOOO0O0O.o00oO0o.C3058R7N8DF4OVS.HISPj7KHQ7()) goto L_0x0097;
     */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final void BsUTWEAMAI(kotlin.jvm.functions.Function1 r9, oOOO0O0O.oO0oOOoO.C8295BsUTWEAMAI r10, oOOO0O0O.oO0oOOoO.C8295BsUTWEAMAI r11, oOOO0O0O.o00oO0o.C3036Oooo0oO r12, float r13, oOOO0O0O.o00oO0o.C3061cWbN6pumKk r14, int r15) {
        /*
            androidx.compose.runtime.DxDJysLV5r r14 = (androidx.compose.runtime.DxDJysLV5r) r14
            r0 = -743965752(0xffffffffd3a7fbc8, float:-1.44296745E12)
            r14.o0ooOOo(r0)
            r0 = r15 & 14
            if (r0 != 0) goto L_0x0017
            boolean r0 = r14.OooO0oO(r9)
            if (r0 == 0) goto L_0x0014
            r0 = 4
            goto L_0x0015
        L_0x0014:
            r0 = 2
        L_0x0015:
            r0 = r0 | r15
            goto L_0x0018
        L_0x0017:
            r0 = r15
        L_0x0018:
            r1 = r15 & 112(0x70, float:1.57E-43)
            if (r1 != 0) goto L_0x0028
            boolean r1 = r14.OooO0oO(r10)
            if (r1 == 0) goto L_0x0025
            r1 = 32
            goto L_0x0027
        L_0x0025:
            r1 = 16
        L_0x0027:
            r0 = r0 | r1
        L_0x0028:
            r1 = r15 & 896(0x380, float:1.256E-42)
            if (r1 != 0) goto L_0x0038
            boolean r1 = r14.OooO0oO(r11)
            if (r1 == 0) goto L_0x0035
            r1 = 256(0x100, float:3.59E-43)
            goto L_0x0037
        L_0x0035:
            r1 = 128(0x80, float:1.794E-43)
        L_0x0037:
            r0 = r0 | r1
        L_0x0038:
            r1 = r15 & 7168(0x1c00, float:1.0045E-41)
            if (r1 != 0) goto L_0x0048
            boolean r1 = r14.OooO0oO(r12)
            if (r1 == 0) goto L_0x0045
            r1 = 2048(0x800, float:2.87E-42)
            goto L_0x0047
        L_0x0045:
            r1 = 1024(0x400, float:1.435E-42)
        L_0x0047:
            r0 = r0 | r1
        L_0x0048:
            r1 = 57344(0xe000, float:8.0356E-41)
            r1 = r1 & r15
            if (r1 != 0) goto L_0x005a
            boolean r1 = r14.OooO0Oo(r13)
            if (r1 == 0) goto L_0x0057
            r1 = 16384(0x4000, float:2.2959E-41)
            goto L_0x0059
        L_0x0057:
            r1 = 8192(0x2000, float:1.14794E-41)
        L_0x0059:
            r0 = r0 | r1
        L_0x005a:
            r1 = 46811(0xb6db, float:6.5596E-41)
            r0 = r0 & r1
            r1 = 9362(0x2492, float:1.3119E-41)
            if (r0 != r1) goto L_0x006d
            boolean r0 = r14.OoooO0()
            if (r0 != 0) goto L_0x0069
            goto L_0x006d
        L_0x0069:
            r14.o0OoOo0()
            goto L_0x00ad
        L_0x006d:
            java.lang.Float r0 = java.lang.Float.valueOf(r13)
            java.lang.Object[] r0 = new java.lang.Object[]{r10, r9, r0, r12, r11}
            r1 = -568225417(0xffffffffde219177, float:-2.91055434E18)
            r14.o0ooOO0(r1)
            r1 = 0
            r2 = r1
            r3 = r2
        L_0x007e:
            r4 = 5
            if (r2 >= r4) goto L_0x008b
            r4 = r0[r2]
            boolean r4 = r14.OooO0oO(r4)
            r3 = r3 | r4
            int r2 = r2 + 1
            goto L_0x007e
        L_0x008b:
            java.lang.Object r0 = r14.OooooOo()
            if (r3 != 0) goto L_0x0097
            java.lang.Object r2 = oOOO0O0O.o00oO0o.C3058R7N8DF4OVS.HISPj7KHQ7()
            if (r0 != r2) goto L_0x00a5
        L_0x0097:
            androidx.compose.material.SliderKt$CorrectValueSideEffect$1$1 r0 = new androidx.compose.material.SliderKt$CorrectValueSideEffect$1$1
            r3 = r0
            r4 = r10
            r5 = r9
            r6 = r13
            r7 = r12
            r8 = r11
            r3.<init>(r4, r5, r6, r7, r8)
            r14.o000000(r0)
        L_0x00a5:
            r14.OooOo(r1)
            kotlin.jvm.functions.Function0 r0 = (kotlin.jvm.functions.Function0) r0
            r14.OooooO0(r0)
        L_0x00ad:
            androidx.compose.runtime.OooO0Oo r14 = r14.OooOoo0()
            if (r14 != 0) goto L_0x00b4
            goto L_0x00c3
        L_0x00b4:
            androidx.compose.material.SliderKt$CorrectValueSideEffect$2 r7 = new androidx.compose.material.SliderKt$CorrectValueSideEffect$2
            r0 = r7
            r1 = r9
            r2 = r10
            r3 = r11
            r4 = r12
            r5 = r13
            r6 = r15
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r14.OooOoO0(r7)
        L_0x00c3:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material.C0325Oooo0O0.BsUTWEAMAI(kotlin.jvm.functions.Function1, oOOO0O0O.oO0oOOoO.BsUTWEAMAI, oOOO0O0O.oO0oOOoO.BsUTWEAMAI, oOOO0O0O.o00oO0o.Oooo0oO, float, oOOO0O0O.o00oO0o.cWbN6pumKk, int):void");
    }

    public static final void DxDJysLV5r(OooO0O0 oooO0O0, C2593OoooOoo ooooOoo, boolean z, float f, float f2, List list, float f3, float f4, C3061cWbN6pumKk cwbn6pumkk, int i) {
        boolean z2 = z;
        DxDJysLV5r dxDJysLV5r = (DxDJysLV5r) cwbn6pumkk;
        dxDJysLV5r.o0ooOOo(1833126050);
        C2563OooOo00 oooOo00 = (C2563OooOo00) ooooOoo;
        OooO0O0 oooO0O02 = oooO0O0;
        eyd3OXAZgV.HISPj7KHQ7(oooO0O0, new SliderKt$Track$1(f3, oooOo00.eyd3OXAZgV(z2, false, dxDJysLV5r), f4, f2, f, oooOo00.eyd3OXAZgV(z2, true, dxDJysLV5r), list, oooOo00.Wja3o2vx62(z2, false, dxDJysLV5r), oooOo00.Wja3o2vx62(z2, true, dxDJysLV5r)), dxDJysLV5r, i & 14);
        C0346OooO0Oo OooOoo0 = dxDJysLV5r.OooOoo0();
        if (OooOoo0 != null) {
            OooOoo0.OooOoO0(new SliderKt$Track$2(oooO0O0, oooOo00, z, f, f2, list, f3, f4, i));
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v2, resolved type: java.util.List} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r22v3, resolved type: oOOO0O0O.o00Ooo.OooOo00} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v9, resolved type: oOOO0O0O.oO0oOOoO.DxDJysLV5r} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:136:0x0240  */
    /* JADX WARNING: Removed duplicated region for block: B:140:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x0069  */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x006e  */
    /* JADX WARNING: Removed duplicated region for block: B:45:0x0086  */
    /* JADX WARNING: Removed duplicated region for block: B:53:0x009b  */
    /* JADX WARNING: Removed duplicated region for block: B:56:0x00a1  */
    /* JADX WARNING: Removed duplicated region for block: B:58:0x00a7  */
    /* JADX WARNING: Removed duplicated region for block: B:67:0x00be  */
    /* JADX WARNING: Removed duplicated region for block: B:68:0x00c5  */
    /* JADX WARNING: Removed duplicated region for block: B:77:0x00e0  */
    /* JADX WARNING: Removed duplicated region for block: B:85:0x00f6  */
    /* JADX WARNING: Removed duplicated region for block: B:90:0x0109  */
    /* JADX WARNING: Removed duplicated region for block: B:91:0x0117  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final void HISPj7KHQ7(oOOO0O0O.oO0oOOoO.C8295BsUTWEAMAI r23, kotlin.jvm.functions.Function1 r24, oOOO0O0O.o000000o.OooO0O0 r25, boolean r26, oOOO0O0O.oO0oOOoO.C8295BsUTWEAMAI r27, int r28, kotlin.jvm.functions.Function0 r29, oOOO0O0O.o00Ooo.C2593OoooOoo r30, oOOO0O0O.o00oO0o.C3061cWbN6pumKk r31, int r32, int r33) {
        /*
            r12 = r23
            r13 = r24
            r14 = r32
            r15 = r33
            java.lang.String r0 = "values"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r12, r0)
            java.lang.String r0 = "onValueChange"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r13, r0)
            r11 = r31
            androidx.compose.runtime.DxDJysLV5r r11 = (androidx.compose.runtime.DxDJysLV5r) r11
            r0 = -1556183027(0xffffffffa33e880d, float:-1.03287305E-17)
            r11.o0ooOOo(r0)
            r0 = r15 & 1
            if (r0 == 0) goto L_0x0023
            r0 = r14 | 6
            goto L_0x0033
        L_0x0023:
            r0 = r14 & 14
            if (r0 != 0) goto L_0x0032
            boolean r0 = r11.OooO0oO(r12)
            if (r0 == 0) goto L_0x002f
            r0 = 4
            goto L_0x0030
        L_0x002f:
            r0 = 2
        L_0x0030:
            r0 = r0 | r14
            goto L_0x0033
        L_0x0032:
            r0 = r14
        L_0x0033:
            r3 = r15 & 2
            if (r3 == 0) goto L_0x003a
            r0 = r0 | 48
            goto L_0x004a
        L_0x003a:
            r3 = r14 & 112(0x70, float:1.57E-43)
            if (r3 != 0) goto L_0x004a
            boolean r3 = r11.OooO0oO(r13)
            if (r3 == 0) goto L_0x0047
            r3 = 32
            goto L_0x0049
        L_0x0047:
            r3 = 16
        L_0x0049:
            r0 = r0 | r3
        L_0x004a:
            r3 = r15 & 4
            if (r3 == 0) goto L_0x0053
            r0 = r0 | 384(0x180, float:5.38E-43)
        L_0x0050:
            r4 = r25
            goto L_0x0065
        L_0x0053:
            r4 = r14 & 896(0x380, float:1.256E-42)
            if (r4 != 0) goto L_0x0050
            r4 = r25
            boolean r5 = r11.OooO0oO(r4)
            if (r5 == 0) goto L_0x0062
            r5 = 256(0x100, float:3.59E-43)
            goto L_0x0064
        L_0x0062:
            r5 = 128(0x80, float:1.794E-43)
        L_0x0064:
            r0 = r0 | r5
        L_0x0065:
            r5 = r15 & 8
            if (r5 == 0) goto L_0x006e
            r0 = r0 | 3072(0xc00, float:4.305E-42)
        L_0x006b:
            r6 = r26
            goto L_0x0080
        L_0x006e:
            r6 = r14 & 7168(0x1c00, float:1.0045E-41)
            if (r6 != 0) goto L_0x006b
            r6 = r26
            boolean r7 = r11.OooO0oo(r6)
            if (r7 == 0) goto L_0x007d
            r7 = 2048(0x800, float:2.87E-42)
            goto L_0x007f
        L_0x007d:
            r7 = 1024(0x400, float:1.435E-42)
        L_0x007f:
            r0 = r0 | r7
        L_0x0080:
            r7 = 57344(0xe000, float:8.0356E-41)
            r7 = r7 & r14
            if (r7 != 0) goto L_0x009b
            r7 = r15 & 16
            if (r7 != 0) goto L_0x0095
            r7 = r27
            boolean r8 = r11.OooO0oO(r7)
            if (r8 == 0) goto L_0x0097
            r8 = 16384(0x4000, float:2.2959E-41)
            goto L_0x0099
        L_0x0095:
            r7 = r27
        L_0x0097:
            r8 = 8192(0x2000, float:1.14794E-41)
        L_0x0099:
            r0 = r0 | r8
            goto L_0x009d
        L_0x009b:
            r7 = r27
        L_0x009d:
            r8 = r15 & 32
            if (r8 == 0) goto L_0x00a7
            r9 = 196608(0x30000, float:2.75506E-40)
            r0 = r0 | r9
        L_0x00a4:
            r9 = r28
            goto L_0x00ba
        L_0x00a7:
            r9 = 458752(0x70000, float:6.42848E-40)
            r9 = r9 & r14
            if (r9 != 0) goto L_0x00a4
            r9 = r28
            boolean r10 = r11.OooO0o0(r9)
            if (r10 == 0) goto L_0x00b7
            r10 = 131072(0x20000, float:1.83671E-40)
            goto L_0x00b9
        L_0x00b7:
            r10 = 65536(0x10000, float:9.18355E-41)
        L_0x00b9:
            r0 = r0 | r10
        L_0x00ba:
            r10 = r15 & 64
            if (r10 == 0) goto L_0x00c5
            r16 = 1572864(0x180000, float:2.204052E-39)
            r0 = r0 | r16
            r1 = r29
            goto L_0x00da
        L_0x00c5:
            r16 = 3670016(0x380000, float:5.142788E-39)
            r16 = r14 & r16
            r1 = r29
            if (r16 != 0) goto L_0x00da
            boolean r16 = r11.OooO0oO(r1)
            if (r16 == 0) goto L_0x00d6
            r16 = 1048576(0x100000, float:1.469368E-39)
            goto L_0x00d8
        L_0x00d6:
            r16 = 524288(0x80000, float:7.34684E-40)
        L_0x00d8:
            r0 = r0 | r16
        L_0x00da:
            r16 = 29360128(0x1c00000, float:7.052966E-38)
            r16 = r14 & r16
            if (r16 != 0) goto L_0x00f6
            r2 = r15 & 128(0x80, float:1.794E-43)
            if (r2 != 0) goto L_0x00ef
            r2 = r30
            boolean r17 = r11.OooO0oO(r2)
            if (r17 == 0) goto L_0x00f1
            r17 = 8388608(0x800000, float:1.17549435E-38)
            goto L_0x00f3
        L_0x00ef:
            r2 = r30
        L_0x00f1:
            r17 = 4194304(0x400000, float:5.877472E-39)
        L_0x00f3:
            r0 = r0 | r17
            goto L_0x00f8
        L_0x00f6:
            r2 = r30
        L_0x00f8:
            r17 = 23967451(0x16db6db, float:4.3661218E-38)
            r1 = r0 & r17
            r2 = 4793490(0x492492, float:6.71711E-39)
            if (r1 != r2) goto L_0x0117
            boolean r1 = r11.OoooO0()
            if (r1 != 0) goto L_0x0109
            goto L_0x0117
        L_0x0109:
            r11.o0OoOo0()
            r8 = r30
            r3 = r4
            r4 = r6
            r5 = r7
            r6 = r9
            r13 = r11
            r7 = r29
            goto L_0x0239
        L_0x0117:
            r11.o00O0O()
            r1 = r14 & 1
            r17 = -57345(0xffffffffffff1fff, float:NaN)
            r2 = 0
            if (r1 == 0) goto L_0x0148
            boolean r1 = r11.Oooo0oO()
            if (r1 == 0) goto L_0x0129
            goto L_0x0148
        L_0x0129:
            r11.o0OoOo0()
            r1 = r15 & 16
            if (r1 == 0) goto L_0x0132
            r0 = r0 & r17
        L_0x0132:
            r1 = r15 & 128(0x80, float:1.794E-43)
            if (r1 == 0) goto L_0x013a
            r1 = -29360129(0xfffffffffe3fffff, float:-6.380294E37)
            r0 = r0 & r1
        L_0x013a:
            r21 = r29
            r22 = r30
            r3 = r0
            r17 = r4
            r18 = r6
            r19 = r7
            r20 = r9
            goto L_0x018b
        L_0x0148:
            if (r3 == 0) goto L_0x014d
            oOOO0O0O.o000000o.OyIbF7L6XB r1 = oOOO0O0O.o000000o.OyIbF7L6XB.o0000OO0
            goto L_0x014e
        L_0x014d:
            r1 = r4
        L_0x014e:
            if (r5 == 0) goto L_0x0152
            r3 = 1
            r6 = r3
        L_0x0152:
            r3 = r15 & 16
            if (r3 == 0) goto L_0x0161
            oOOO0O0O.oO0oOOoO.DxDJysLV5r r3 = new oOOO0O0O.oO0oOOoO.DxDJysLV5r
            r4 = 0
            r5 = 1065353216(0x3f800000, float:1.0)
            r3.<init>(r4, r5)
            r0 = r0 & r17
            r7 = r3
        L_0x0161:
            if (r8 == 0) goto L_0x0164
            r9 = r2
        L_0x0164:
            if (r10 == 0) goto L_0x0168
            r3 = 0
            goto L_0x016a
        L_0x0168:
            r3 = r29
        L_0x016a:
            r4 = r15 & 128(0x80, float:1.794E-43)
            if (r4 == 0) goto L_0x0184
            oOOO0O0O.o00Ooo.OooOo00 r4 = oOOO0O0O.oOOO0OO0.Wja3o2vx62.OooO0o(r11)
            r5 = -29360129(0xfffffffffe3fffff, float:-6.380294E37)
            r0 = r0 & r5
            r17 = r1
            r21 = r3
            r22 = r4
        L_0x017c:
            r18 = r6
            r19 = r7
            r20 = r9
            r3 = r0
            goto L_0x018b
        L_0x0184:
            r22 = r30
            r17 = r1
            r21 = r3
            goto L_0x017c
        L_0x018b:
            r11.OooOoO0()
            r0 = -492369756(0xffffffffe2a708a4, float:-1.5406144E21)
            r11.o0ooOO0(r0)
            java.lang.Object r1 = r11.OooooOo()
            java.lang.Object r4 = oOOO0O0O.o00oO0o.C3058R7N8DF4OVS.HISPj7KHQ7()
            if (r1 != r4) goto L_0x01a2
            oOOO0O0O.OooooOO.OooO0Oo r1 = oOOO0O0O.OoooOoo.C0810OooO0o.OooOOOo(r11)
        L_0x01a2:
            r11.OooOo(r2)
            r5 = r1
            oOOO0O0O.OooooOO.OooO0OO r5 = (oOOO0O0O.OooooOO.C0933OooO0OO) r5
            r11.o0ooOO0(r0)
            java.lang.Object r0 = r11.OooooOo()
            java.lang.Object r1 = oOOO0O0O.o00oO0o.C3058R7N8DF4OVS.HISPj7KHQ7()
            if (r0 != r1) goto L_0x01b9
            oOOO0O0O.OooooOO.OooO0Oo r0 = oOOO0O0O.OoooOoo.C0810OooO0o.OooOOOo(r11)
        L_0x01b9:
            r11.OooOo(r2)
            r6 = r0
            oOOO0O0O.OooooOO.OooO0OO r6 = (oOOO0O0O.OooooOO.C0933OooO0OO) r6
            if (r20 < 0) goto L_0x0252
            oOOO0O0O.o00oO0o.Oooo0oO r4 = androidx.compose.runtime.BsUTWEAMAI.OyIbF7L6XB(r13, r11)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r20)
            r1 = 1157296644(0x44faf204, float:2007.563)
            r11.o0ooOO0(r1)
            boolean r0 = r11.OooO0oO(r0)
            java.lang.Object r1 = r11.OooooOo()
            if (r0 != 0) goto L_0x01df
            java.lang.Object r0 = oOOO0O0O.o00oO0o.C3058R7N8DF4OVS.HISPj7KHQ7()
            if (r1 != r0) goto L_0x01e6
        L_0x01df:
            java.util.List r1 = OooO0o(r20)
            r11.o000000(r1)
        L_0x01e6:
            r11.OooOo(r2)
            r8 = r1
            java.util.List r8 = (java.util.List) r8
            oOOO0O0O.o000000o.OooO0O0 r0 = androidx.compose.material.C0343OooooO0.Wja3o2vx62(r17)
            float r1 = ThumbRadius
            r2 = 4
            float r2 = (float) r2
            float r2 = r2 * r1
            r7 = 2
            float r7 = (float) r7
            float r1 = r1 * r7
            oOOO0O0O.o000000o.OooO0O0 r16 = androidx.compose.foundation.layout.OooO.OooO00o(r0, r2, r1)
            androidx.compose.material.SliderKt$RangeSlider$2 r10 = new androidx.compose.material.SliderKt$RangeSlider$2
            r0 = r10
            r1 = r19
            r2 = r23
            r7 = r18
            r9 = r20
            r12 = r10
            r10 = r22
            r13 = r11
            r11 = r21
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            r0 = 652589923(0x26e5bb63, float:1.5940858E-15)
            androidx.compose.runtime.internal.HISPj7KHQ7 r0 = oOOO0O0O.o0O0O00.HISPj7KHQ7.Wja3o2vx62(r13, r0, r12)
            r1 = 0
            r2 = 0
            r3 = 3072(0xc00, float:4.305E-42)
            r4 = 6
            r25 = r16
            r26 = r1
            r27 = r2
            r28 = r0
            r29 = r13
            r30 = r3
            r31 = r4
            androidx.compose.foundation.layout.R7N8DF4OVS.HISPj7KHQ7(r25, r26, r27, r28, r29, r30, r31)
            r3 = r17
            r4 = r18
            r5 = r19
            r6 = r20
            r7 = r21
            r8 = r22
        L_0x0239:
            androidx.compose.runtime.OooO0Oo r11 = r13.OooOoo0()
            if (r11 != 0) goto L_0x0240
            goto L_0x0251
        L_0x0240:
            androidx.compose.material.SliderKt$RangeSlider$3 r12 = new androidx.compose.material.SliderKt$RangeSlider$3
            r0 = r12
            r1 = r23
            r2 = r24
            r9 = r32
            r10 = r33
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            r11.OooOoO0(r12)
        L_0x0251:
            return
        L_0x0252:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "steps should be >= 0"
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material.C0325Oooo0O0.HISPj7KHQ7(oOOO0O0O.oO0oOOoO.BsUTWEAMAI, kotlin.jvm.functions.Function1, oOOO0O0O.o000000o.OooO0O0, boolean, oOOO0O0O.oO0oOOoO.BsUTWEAMAI, int, kotlin.jvm.functions.Function0, oOOO0O0O.o00Ooo.OoooOoo, oOOO0O0O.o00oO0o.cWbN6pumKk, int, int):void");
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v1, resolved type: java.lang.Number} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final float OooO00o(float r5, java.util.List r6, float r7, float r8) {
        /*
            java.lang.Iterable r6 = (java.lang.Iterable) r6
            java.util.Iterator r6 = r6.iterator()
            boolean r0 = r6.hasNext()
            if (r0 != 0) goto L_0x000e
            r6 = 0
            goto L_0x004d
        L_0x000e:
            java.lang.Object r0 = r6.next()
            boolean r1 = r6.hasNext()
            if (r1 != 0) goto L_0x001a
        L_0x0018:
            r6 = r0
            goto L_0x004d
        L_0x001a:
            r1 = r0
            java.lang.Number r1 = (java.lang.Number) r1
            float r1 = r1.floatValue()
            float r1 = oOOO0O0O.o0O000oo.C3595DxDJysLV5r.Oooo0(r7, r8, r1)
            float r1 = r1 - r5
            float r1 = java.lang.Math.abs(r1)
        L_0x002a:
            java.lang.Object r2 = r6.next()
            r3 = r2
            java.lang.Number r3 = (java.lang.Number) r3
            float r3 = r3.floatValue()
            float r3 = oOOO0O0O.o0O000oo.C3595DxDJysLV5r.Oooo0(r7, r8, r3)
            float r3 = r3 - r5
            float r3 = java.lang.Math.abs(r3)
            int r4 = java.lang.Float.compare(r1, r3)
            if (r4 <= 0) goto L_0x0046
            r0 = r2
            r1 = r3
        L_0x0046:
            boolean r2 = r6.hasNext()
            if (r2 != 0) goto L_0x002a
            goto L_0x0018
        L_0x004d:
            java.lang.Float r6 = (java.lang.Float) r6
            if (r6 == 0) goto L_0x0059
            float r5 = r6.floatValue()
            float r5 = oOOO0O0O.o0O000oo.C3595DxDJysLV5r.Oooo0(r7, r8, r5)
        L_0x0059:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material.C0325Oooo0O0.OooO00o(float, java.util.List, float, float):float");
    }

    public static final float OooO0O0(float f, float f2, float f3) {
        float f4 = f2 - f;
        return C6676OooO0o.Oooo(f4 == 0.0f ? 0.0f : (f3 - f) / f4, 0.0f, 1.0f);
    }

    public static final float OooO0OO() {
        return ThumbRadius;
    }

    public static final float OooO0Oo(float f, float f2, float f3, float f4, float f5) {
        return C3595DxDJysLV5r.Oooo0(f4, f5, OooO0O0(f, f2, f3));
    }

    public static final List OooO0o(int i) {
        if (i == 0) {
            return EmptyList.INSTANCE;
        }
        int i2 = i + 2;
        ArrayList arrayList = new ArrayList(i2);
        for (int i3 = 0; i3 < i2; i3++) {
            arrayList.add(Float.valueOf(((float) i3) / ((float) (i + 1))));
        }
        return arrayList;
    }

    public static final OooO0O0 OooO0o0(OooO0O0 oooO0O0, float f, List list, boolean z, Function1 function1, C8295BsUTWEAMAI bsUTWEAMAI, int i) {
        C8296DxDJysLV5r dxDJysLV5r = (C8296DxDJysLV5r) bsUTWEAMAI;
        return eyd3OXAZgV.OooO0O0(androidx.compose.ui.semantics.eyd3OXAZgV.Wja3o2vx62(oooO0O0, false, new SliderKt$sliderSemantics$1(z, dxDJysLV5r, i, list, C6676OooO0o.Oooo(f, ((Number) dxDJysLV5r.eyd3OXAZgV()).floatValue(), ((Number) dxDJysLV5r.Wja3o2vx62()).floatValue()), function1)), f, dxDJysLV5r, i);
    }

    public static final void R7N8DF4OVS(boolean z, float f, float f2, List list, C2593OoooOoo ooooOoo, float f3, C0933OooO0OO oooO0OO, C0933OooO0OO oooO0OO2, OooO0O0 oooO0O0, OooO0O0 oooO0O02, OooO0O0 oooO0O03, C3061cWbN6pumKk cwbn6pumkk, int i, int i2) {
        DxDJysLV5r dxDJysLV5r = (DxDJysLV5r) cwbn6pumkk;
        dxDJysLV5r.o0ooOOo(-278895713);
        String OooOo0O = C9591OooOO0o.OooOo0O(dxDJysLV5r, C2597OooooOO.SliderRangeStart);
        String OooOo0O2 = C9591OooOO0o.OooOo0O(dxDJysLV5r, C2597OooooOO.SliderRangeEnd);
        OooO0O0 OoooO0O = oooO0O0.OoooO0O(DefaultSliderConstraints);
        OooOOO0 OooOOOO = C2371HISPj7KHQ7.OooOOOO(dxDJysLV5r, 733328855, false, dxDJysLV5r, -1323940314);
        C1491Wja3o2vx62 wja3o2vx62 = (C1491Wja3o2vx62) dxDJysLV5r.OooOOOO(androidx.compose.ui.platform.OooO0O0.BsUTWEAMAI());
        LayoutDirection layoutDirection = (LayoutDirection) dxDJysLV5r.OooOOOO(androidx.compose.ui.platform.OooO0O0.OooO00o());
        o00O0O o00o0o = (o00O0O) dxDJysLV5r.OooOOOO(androidx.compose.ui.platform.OooO0O0.OooO0o0());
        C1197HISPj7KHQ7.cWbN6pumKk.getClass();
        Function0 HISPj7KHQ72 = HISPj7KHQ7.HISPj7KHQ7();
        androidx.compose.runtime.internal.HISPj7KHQ7 eyd3OXAZgV = androidx.compose.ui.layout.DxDJysLV5r.eyd3OXAZgV(OoooO0O);
        if (dxDJysLV5r.Oooo00O() instanceof C2996DxDJysLV5r) {
            dxDJysLV5r.o0OOO0o();
            if (dxDJysLV5r.Oooo()) {
                dxDJysLV5r.OooOOOo(HISPj7KHQ72);
            } else {
                dxDJysLV5r.o00000();
            }
            BsUTWEAMAI.OooO00o(layoutDirection, C2371HISPj7KHQ7.OooOOO(dxDJysLV5r, dxDJysLV5r, OooOOOO, dxDJysLV5r, wja3o2vx62), dxDJysLV5r);
            BsUTWEAMAI.OooO00o(o00o0o, HISPj7KHQ7.R7N8DF4OVS(), dxDJysLV5r);
            dxDJysLV5r.OooOo0o();
            C2371HISPj7KHQ7.OooOOOo(0, eyd3OXAZgV, new o0OoOo0(dxDJysLV5r), dxDJysLV5r, 2058660585);
            dxDJysLV5r.o0ooOO0(-2137368960);
            C0952OooO0o oooO0o = C0952OooO0o.HISPj7KHQ7;
            C1491Wja3o2vx62 wja3o2vx622 = (C1491Wja3o2vx62) C2371HISPj7KHQ7.R7N8DF4OVS(dxDJysLV5r, 2044256857);
            float Oooo = wja3o2vx622.Oooo(TrackHeight);
            float f4 = ThumbRadius;
            float Oooo2 = wja3o2vx622.Oooo(f4);
            float Oooo0o = wja3o2vx622.Oooo0o(f3);
            Unit unit = Unit.INSTANCE;
            float f5 = f4 * ((float) 2);
            float f6 = Oooo0o * f;
            float f7 = Oooo0o * f2;
            OyIbF7L6XB oyIbF7L6XB = OyIbF7L6XB.o0000OO0;
            int i3 = i >> 9;
            int i4 = i << 6;
            int i5 = i3;
            OyIbF7L6XB oyIbF7L6XB2 = oyIbF7L6XB;
            DxDJysLV5r(OooO.BsUTWEAMAI(oooO0o.HISPj7KHQ7(oyIbF7L6XB, C1079HISPj7KHQ7.SJowARcXwM())), ooooOoo, z, f, f2, list, Oooo2, Oooo, dxDJysLV5r, (i3 & 112) | 262144 | (i4 & 896) | (i4 & 7168) | (i4 & 57344));
            dxDJysLV5r.o0ooOO0(1157296644);
            boolean OooO0oO = dxDJysLV5r.OooO0oO(OooOo0O);
            Object OooooOo = dxDJysLV5r.OooooOo();
            if (OooO0oO || OooooOo == C3058R7N8DF4OVS.HISPj7KHQ7()) {
                OooooOo = new SliderKt$RangeSliderImpl$1$2$1(OooOo0O);
                dxDJysLV5r.o000000(OooooOo);
            }
            dxDJysLV5r.OooOo(false);
            OyIbF7L6XB oyIbF7L6XB3 = oyIbF7L6XB2;
            int i6 = i & 57344;
            int i7 = (i << 15) & 458752;
            OyIbF7L6XB oyIbF7L6XB4 = oyIbF7L6XB3;
            eyd3OXAZgV(oooO0o, androidx.compose.foundation.BsUTWEAMAI.Wja3o2vx62(oooO0OO, androidx.compose.ui.semantics.eyd3OXAZgV.Wja3o2vx62(oyIbF7L6XB3, true, (Function1) OooooOo), true).OoooO0O(oooO0O02), f6, oooO0OO, ooooOoo, z, f5, dxDJysLV5r, 1572870 | (i5 & 7168) | i6 | i7);
            dxDJysLV5r.o0ooOO0(1157296644);
            boolean OooO0oO2 = dxDJysLV5r.OooO0oO(OooOo0O2);
            Object OooooOo2 = dxDJysLV5r.OooooOo();
            if (OooO0oO2 || OooooOo2 == C3058R7N8DF4OVS.HISPj7KHQ7()) {
                OooooOo2 = new SliderKt$RangeSliderImpl$1$3$1(OooOo0O2);
                dxDJysLV5r.o000000(OooooOo2);
            }
            dxDJysLV5r.OooOo(false);
            C0933OooO0OO oooO0OO3 = oooO0OO2;
            eyd3OXAZgV(oooO0o, androidx.compose.foundation.BsUTWEAMAI.Wja3o2vx62(oooO0OO3, androidx.compose.ui.semantics.eyd3OXAZgV.Wja3o2vx62(oyIbF7L6XB4, true, (Function1) OooooOo2), true).OoooO0O(oooO0O03), f7, oooO0OO2, ooooOoo, z, f5, dxDJysLV5r, 1572870 | ((i >> 12) & 7168) | i6 | i7);
            C2371HISPj7KHQ7.OooOOoo(dxDJysLV5r, false, false, false, true);
            dxDJysLV5r.OooOo(false);
            dxDJysLV5r.OooOo(false);
            C0346OooO0Oo OooOoo0 = dxDJysLV5r.OooOoo0();
            if (OooOoo0 != null) {
                OooOoo0.OooOoO0(new SliderKt$RangeSliderImpl$2(z, f, f2, list, ooooOoo, f3, oooO0OO, oooO0OO2, oooO0O0, oooO0O02, oooO0O03, i, i2));
                return;
            }
            return;
        }
        oOOO0O0O.HISPj7KHQ7.eyd3OXAZgV.OooOO0();
        throw null;
    }

    /* JADX WARNING: Removed duplicated region for block: B:13:0x0035  */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x0057  */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x0065  */
    /* JADX WARNING: Removed duplicated region for block: B:9:0x0023  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.io.Serializable SJowARcXwM(oOOO0O0O.o000OO.Wja3o2vx62 r8, long r9, int r11, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r12) {
        /*
            boolean r0 = r12 instanceof androidx.compose.material.SliderKt$awaitSlop$1
            if (r0 == 0) goto L_0x0014
            r0 = r12
            androidx.compose.material.SliderKt$awaitSlop$1 r0 = (androidx.compose.material.SliderKt$awaitSlop$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0014
            int r1 = r1 - r2
            r0.label = r1
        L_0x0012:
            r6 = r0
            goto L_0x001a
        L_0x0014:
            androidx.compose.material.SliderKt$awaitSlop$1 r0 = new androidx.compose.material.SliderKt$awaitSlop$1
            r0.<init>(r12)
            goto L_0x0012
        L_0x001a:
            java.lang.Object r12 = r6.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r6.label
            r2 = 1
            if (r1 == 0) goto L_0x0035
            if (r1 != r2) goto L_0x002d
            java.lang.Object r8 = r6.L$0
            kotlin.jvm.internal.Ref$FloatRef r8 = (kotlin.jvm.internal.Ref$FloatRef) r8
            kotlin.Wja3o2vx62.Wja3o2vx62(r12)
            goto L_0x0053
        L_0x002d:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L_0x0035:
            kotlin.Wja3o2vx62.Wja3o2vx62(r12)
            kotlin.jvm.internal.Ref$FloatRef r12 = new kotlin.jvm.internal.Ref$FloatRef
            r12.<init>()
            androidx.compose.material.SliderKt$awaitSlop$postPointerSlop$1 r5 = new androidx.compose.material.SliderKt$awaitSlop$postPointerSlop$1
            r5.<init>(r12)
            r6.L$0 = r12
            r6.label = r2
            r1 = r8
            r2 = r9
            r4 = r11
            java.lang.Object r8 = androidx.compose.material.OooOOOO.HISPj7KHQ7(r1, r2, r4, r5, r6)
            if (r8 != r0) goto L_0x0050
            goto L_0x0067
        L_0x0050:
            r7 = r12
            r12 = r8
            r8 = r7
        L_0x0053:
            oOOO0O0O.o000OO.OooO0oO r12 = (oOOO0O0O.o000OO.C1415OooO0oO) r12
            if (r12 == 0) goto L_0x0065
            float r8 = r8.element
            java.lang.Float r9 = new java.lang.Float
            r9.<init>(r8)
            kotlin.Pair r8 = new kotlin.Pair
            r8.<init>(r12, r9)
        L_0x0063:
            r0 = r8
            goto L_0x0067
        L_0x0065:
            r8 = 0
            goto L_0x0063
        L_0x0067:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material.C0325Oooo0O0.SJowARcXwM(oOOO0O0O.o000OO.Wja3o2vx62, long, int, oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.io.Serializable");
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r18v0, resolved type: java.util.List} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:101:0x0127  */
    /* JADX WARNING: Removed duplicated region for block: B:102:0x0136  */
    /* JADX WARNING: Removed duplicated region for block: B:150:0x025b  */
    /* JADX WARNING: Removed duplicated region for block: B:154:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x0069  */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x006e  */
    /* JADX WARNING: Removed duplicated region for block: B:45:0x0086  */
    /* JADX WARNING: Removed duplicated region for block: B:53:0x009b  */
    /* JADX WARNING: Removed duplicated region for block: B:56:0x00a1  */
    /* JADX WARNING: Removed duplicated region for block: B:58:0x00a7  */
    /* JADX WARNING: Removed duplicated region for block: B:67:0x00be  */
    /* JADX WARNING: Removed duplicated region for block: B:69:0x00c4  */
    /* JADX WARNING: Removed duplicated region for block: B:78:0x00dc  */
    /* JADX WARNING: Removed duplicated region for block: B:79:0x00e3  */
    /* JADX WARNING: Removed duplicated region for block: B:88:0x00fe  */
    /* JADX WARNING: Removed duplicated region for block: B:96:0x0114  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final void Wja3o2vx62(float r23, kotlin.jvm.functions.Function1 r24, oOOO0O0O.o000000o.OooO0O0 r25, boolean r26, oOOO0O0O.oO0oOOoO.C8295BsUTWEAMAI r27, int r28, kotlin.jvm.functions.Function0 r29, oOOO0O0O.OooooOO.C0933OooO0OO r30, oOOO0O0O.o00Ooo.C2593OoooOoo r31, oOOO0O0O.o00oO0o.C3061cWbN6pumKk r32, int r33, int r34) {
        /*
            r2 = r24
            r10 = r33
            r11 = r34
            java.lang.String r0 = "onValueChange"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r2, r0)
            r0 = r32
            androidx.compose.runtime.DxDJysLV5r r0 = (androidx.compose.runtime.DxDJysLV5r) r0
            r1 = -1962335196(0xffffffff8b092424, float:-2.641243E-32)
            r0.o0ooOOo(r1)
            r1 = r11 & 1
            if (r1 == 0) goto L_0x001f
            r1 = r10 | 6
            r4 = r1
            r1 = r23
            goto L_0x0033
        L_0x001f:
            r1 = r10 & 14
            if (r1 != 0) goto L_0x0030
            r1 = r23
            boolean r4 = r0.OooO0Oo(r1)
            if (r4 == 0) goto L_0x002d
            r4 = 4
            goto L_0x002e
        L_0x002d:
            r4 = 2
        L_0x002e:
            r4 = r4 | r10
            goto L_0x0033
        L_0x0030:
            r1 = r23
            r4 = r10
        L_0x0033:
            r5 = r11 & 2
            if (r5 == 0) goto L_0x003a
            r4 = r4 | 48
            goto L_0x004a
        L_0x003a:
            r5 = r10 & 112(0x70, float:1.57E-43)
            if (r5 != 0) goto L_0x004a
            boolean r5 = r0.OooO0oO(r2)
            if (r5 == 0) goto L_0x0047
            r5 = 32
            goto L_0x0049
        L_0x0047:
            r5 = 16
        L_0x0049:
            r4 = r4 | r5
        L_0x004a:
            r5 = r11 & 4
            if (r5 == 0) goto L_0x0053
            r4 = r4 | 384(0x180, float:5.38E-43)
        L_0x0050:
            r6 = r25
            goto L_0x0065
        L_0x0053:
            r6 = r10 & 896(0x380, float:1.256E-42)
            if (r6 != 0) goto L_0x0050
            r6 = r25
            boolean r7 = r0.OooO0oO(r6)
            if (r7 == 0) goto L_0x0062
            r7 = 256(0x100, float:3.59E-43)
            goto L_0x0064
        L_0x0062:
            r7 = 128(0x80, float:1.794E-43)
        L_0x0064:
            r4 = r4 | r7
        L_0x0065:
            r7 = r11 & 8
            if (r7 == 0) goto L_0x006e
            r4 = r4 | 3072(0xc00, float:4.305E-42)
        L_0x006b:
            r8 = r26
            goto L_0x0080
        L_0x006e:
            r8 = r10 & 7168(0x1c00, float:1.0045E-41)
            if (r8 != 0) goto L_0x006b
            r8 = r26
            boolean r9 = r0.OooO0oo(r8)
            if (r9 == 0) goto L_0x007d
            r9 = 2048(0x800, float:2.87E-42)
            goto L_0x007f
        L_0x007d:
            r9 = 1024(0x400, float:1.435E-42)
        L_0x007f:
            r4 = r4 | r9
        L_0x0080:
            r9 = 57344(0xe000, float:8.0356E-41)
            r9 = r9 & r10
            if (r9 != 0) goto L_0x009b
            r9 = r11 & 16
            if (r9 != 0) goto L_0x0095
            r9 = r27
            boolean r12 = r0.OooO0oO(r9)
            if (r12 == 0) goto L_0x0097
            r12 = 16384(0x4000, float:2.2959E-41)
            goto L_0x0099
        L_0x0095:
            r9 = r27
        L_0x0097:
            r12 = 8192(0x2000, float:1.14794E-41)
        L_0x0099:
            r4 = r4 | r12
            goto L_0x009d
        L_0x009b:
            r9 = r27
        L_0x009d:
            r12 = r11 & 32
            if (r12 == 0) goto L_0x00a7
            r13 = 196608(0x30000, float:2.75506E-40)
            r4 = r4 | r13
        L_0x00a4:
            r13 = r28
            goto L_0x00ba
        L_0x00a7:
            r13 = 458752(0x70000, float:6.42848E-40)
            r13 = r13 & r10
            if (r13 != 0) goto L_0x00a4
            r13 = r28
            boolean r14 = r0.OooO0o0(r13)
            if (r14 == 0) goto L_0x00b7
            r14 = 131072(0x20000, float:1.83671E-40)
            goto L_0x00b9
        L_0x00b7:
            r14 = 65536(0x10000, float:9.18355E-41)
        L_0x00b9:
            r4 = r4 | r14
        L_0x00ba:
            r14 = r11 & 64
            if (r14 == 0) goto L_0x00c4
            r15 = 1572864(0x180000, float:2.204052E-39)
            r4 = r4 | r15
        L_0x00c1:
            r15 = r29
            goto L_0x00d8
        L_0x00c4:
            r15 = 3670016(0x380000, float:5.142788E-39)
            r15 = r15 & r10
            if (r15 != 0) goto L_0x00c1
            r15 = r29
            boolean r16 = r0.OooO0oO(r15)
            if (r16 == 0) goto L_0x00d4
            r16 = 1048576(0x100000, float:1.469368E-39)
            goto L_0x00d6
        L_0x00d4:
            r16 = 524288(0x80000, float:7.34684E-40)
        L_0x00d6:
            r4 = r4 | r16
        L_0x00d8:
            r3 = r11 & 128(0x80, float:1.794E-43)
            if (r3 == 0) goto L_0x00e3
            r16 = 12582912(0xc00000, float:1.7632415E-38)
            r4 = r4 | r16
            r1 = r30
            goto L_0x00f8
        L_0x00e3:
            r16 = 29360128(0x1c00000, float:7.052966E-38)
            r16 = r10 & r16
            r1 = r30
            if (r16 != 0) goto L_0x00f8
            boolean r16 = r0.OooO0oO(r1)
            if (r16 == 0) goto L_0x00f4
            r16 = 8388608(0x800000, float:1.17549435E-38)
            goto L_0x00f6
        L_0x00f4:
            r16 = 4194304(0x400000, float:5.877472E-39)
        L_0x00f6:
            r4 = r4 | r16
        L_0x00f8:
            r16 = 234881024(0xe000000, float:1.5777218E-30)
            r16 = r10 & r16
            if (r16 != 0) goto L_0x0114
            r1 = r11 & 256(0x100, float:3.59E-43)
            if (r1 != 0) goto L_0x010d
            r1 = r31
            boolean r16 = r0.OooO0oO(r1)
            if (r16 == 0) goto L_0x010f
            r16 = 67108864(0x4000000, float:1.5046328E-36)
            goto L_0x0111
        L_0x010d:
            r1 = r31
        L_0x010f:
            r16 = 33554432(0x2000000, float:9.403955E-38)
        L_0x0111:
            r4 = r4 | r16
            goto L_0x0116
        L_0x0114:
            r1 = r31
        L_0x0116:
            r16 = 191739611(0xb6db6db, float:4.5782105E-32)
            r1 = r4 & r16
            r6 = 38347922(0x2492492, float:1.4777643E-37)
            if (r1 != r6) goto L_0x0136
            boolean r1 = r0.OoooO0()
            if (r1 != 0) goto L_0x0127
            goto L_0x0136
        L_0x0127:
            r0.o0OoOo0()
            r3 = r25
            r4 = r8
            r5 = r9
            r6 = r13
            r7 = r15
            r8 = r30
            r9 = r31
            goto L_0x0254
        L_0x0136:
            r0.o00O0O()
            r1 = r10 & 1
            r16 = -57345(0xffffffffffff1fff, float:NaN)
            r6 = 0
            if (r1 == 0) goto L_0x0170
            boolean r1 = r0.Oooo0oO()
            if (r1 == 0) goto L_0x0148
            goto L_0x0170
        L_0x0148:
            r0.o0OoOo0()
            r1 = r11 & 16
            if (r1 == 0) goto L_0x0151
            r4 = r4 & r16
        L_0x0151:
            r1 = r11 & 256(0x100, float:3.59E-43)
            if (r1 == 0) goto L_0x0166
            r1 = -234881025(0xfffffffff1ffffff, float:-2.535301E30)
            r1 = r1 & r4
            r4 = r30
            r14 = r1
            r5 = r8
            r7 = r9
            r3 = r13
            r8 = r15
            r1 = r25
        L_0x0162:
            r9 = r31
            goto L_0x01c5
        L_0x0166:
            r1 = r25
            r14 = r4
            r5 = r8
            r7 = r9
            r3 = r13
            r8 = r15
            r4 = r30
            goto L_0x0162
        L_0x0170:
            if (r5 == 0) goto L_0x0175
            oOOO0O0O.o000000o.OyIbF7L6XB r1 = oOOO0O0O.o000000o.OyIbF7L6XB.o0000OO0
            goto L_0x0177
        L_0x0175:
            r1 = r25
        L_0x0177:
            if (r7 == 0) goto L_0x017b
            r5 = 1
            goto L_0x017c
        L_0x017b:
            r5 = r8
        L_0x017c:
            r7 = r11 & 16
            if (r7 == 0) goto L_0x018b
            oOOO0O0O.oO0oOOoO.DxDJysLV5r r7 = new oOOO0O0O.oO0oOOoO.DxDJysLV5r
            r8 = 0
            r9 = 1065353216(0x3f800000, float:1.0)
            r7.<init>(r8, r9)
            r4 = r4 & r16
            goto L_0x018c
        L_0x018b:
            r7 = r9
        L_0x018c:
            if (r12 == 0) goto L_0x018f
            r13 = r6
        L_0x018f:
            if (r14 == 0) goto L_0x0193
            r8 = 0
            goto L_0x0194
        L_0x0193:
            r8 = r15
        L_0x0194:
            if (r3 == 0) goto L_0x01b0
            r3 = -492369756(0xffffffffe2a708a4, float:-1.5406144E21)
            r0.o0ooOO0(r3)
            java.lang.Object r3 = r0.OooooOo()
            java.lang.Object r9 = oOOO0O0O.o00oO0o.C3058R7N8DF4OVS.HISPj7KHQ7()
            if (r3 != r9) goto L_0x01aa
            oOOO0O0O.OooooOO.OooO0Oo r3 = oOOO0O0O.OoooOoo.C0810OooO0o.OooOOOo(r0)
        L_0x01aa:
            r0.OooOo(r6)
            oOOO0O0O.OooooOO.OooO0OO r3 = (oOOO0O0O.OooooOO.C0933OooO0OO) r3
            goto L_0x01b2
        L_0x01b0:
            r3 = r30
        L_0x01b2:
            r9 = r11 & 256(0x100, float:3.59E-43)
            if (r9 == 0) goto L_0x01c2
            oOOO0O0O.o00Ooo.OooOo00 r9 = oOOO0O0O.oOOO0OO0.Wja3o2vx62.OooO0o(r0)
            r12 = -234881025(0xfffffffff1ffffff, float:-2.535301E30)
            r4 = r4 & r12
        L_0x01be:
            r14 = r4
            r4 = r3
            r3 = r13
            goto L_0x01c5
        L_0x01c2:
            r9 = r31
            goto L_0x01be
        L_0x01c5:
            r0.OooOoO0()
            if (r3 < 0) goto L_0x026d
            oOOO0O0O.o00oO0o.Oooo0oO r20 = androidx.compose.runtime.BsUTWEAMAI.OyIbF7L6XB(r2, r0)
            java.lang.Integer r12 = java.lang.Integer.valueOf(r3)
            r13 = 1157296644(0x44faf204, float:2007.563)
            r0.o0ooOO0(r13)
            boolean r12 = r0.OooO0oO(r12)
            java.lang.Object r13 = r0.OooooOo()
            if (r12 != 0) goto L_0x01e8
            java.lang.Object r12 = oOOO0O0O.o00oO0o.C3058R7N8DF4OVS.HISPj7KHQ7()
            if (r13 != r12) goto L_0x01ef
        L_0x01e8:
            java.util.List r13 = OooO0o(r3)
            r0.o000000(r13)
        L_0x01ef:
            r0.OooOo(r6)
            r18 = r13
            java.util.List r18 = (java.util.List) r18
            oOOO0O0O.o000000o.OooO0O0 r6 = androidx.compose.material.C0343OooooO0.Wja3o2vx62(r1)
            float r12 = ThumbRadius
            r13 = 2
            float r13 = (float) r13
            float r12 = r12 * r13
            oOOO0O0O.o000000o.OooO0O0 r6 = androidx.compose.foundation.layout.OooO.OooO00o(r6, r12, r12)
            r25 = r6
            r26 = r23
            r27 = r18
            r28 = r5
            r29 = r24
            r30 = r7
            r31 = r3
            oOOO0O0O.o000000o.OooO0O0 r6 = OooO0o0(r25, r26, r27, r28, r29, r30, r31)
            oOOO0O0O.o000000o.OooO0O0 r6 = androidx.compose.foundation.BsUTWEAMAI.Wja3o2vx62(r4, r6, r5)
            androidx.compose.material.SliderKt$Slider$3 r15 = new androidx.compose.material.SliderKt$Slider$3
            r12 = r15
            r13 = r7
            r32 = r1
            r1 = r15
            r15 = r23
            r16 = r4
            r17 = r5
            r19 = r9
            r21 = r8
            r12.<init>(r13, r14, r15, r16, r17, r18, r19, r20, r21)
            r12 = 2085116814(0x7c485b8e, float:4.1612653E36)
            androidx.compose.runtime.internal.HISPj7KHQ7 r1 = oOOO0O0O.o0O0O00.HISPj7KHQ7.Wja3o2vx62(r0, r12, r1)
            r12 = 0
            r13 = 0
            r14 = 3072(0xc00, float:4.305E-42)
            r15 = 6
            r25 = r6
            r26 = r12
            r27 = r13
            r28 = r1
            r29 = r0
            r30 = r14
            r31 = r15
            androidx.compose.foundation.layout.R7N8DF4OVS.HISPj7KHQ7(r25, r26, r27, r28, r29, r30, r31)
            r6 = r3
            r3 = r32
            r22 = r8
            r8 = r4
            r4 = r5
            r5 = r7
            r7 = r22
        L_0x0254:
            androidx.compose.runtime.OooO0Oo r12 = r0.OooOoo0()
            if (r12 != 0) goto L_0x025b
            goto L_0x026c
        L_0x025b:
            androidx.compose.material.SliderKt$Slider$4 r13 = new androidx.compose.material.SliderKt$Slider$4
            r0 = r13
            r1 = r23
            r2 = r24
            r10 = r33
            r11 = r34
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            r12.OooOoO0(r13)
        L_0x026c:
            return
        L_0x026d:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "steps should be >= 0"
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material.C0325Oooo0O0.Wja3o2vx62(float, kotlin.jvm.functions.Function1, oOOO0O0O.o000000o.OooO0O0, boolean, oOOO0O0O.oO0oOOoO.BsUTWEAMAI, int, kotlin.jvm.functions.Function0, oOOO0O0O.OooooOO.OooO0OO, oOOO0O0O.o00Ooo.OoooOoo, oOOO0O0O.o00oO0o.cWbN6pumKk, int, int):void");
    }

    public static final void cWbN6pumKk(boolean z, float f, List list, C2593OoooOoo ooooOoo, float f2, C0933OooO0OO oooO0OO, OooO0O0 oooO0O0, C3061cWbN6pumKk cwbn6pumkk, int i) {
        DxDJysLV5r dxDJysLV5r = (DxDJysLV5r) cwbn6pumkk;
        dxDJysLV5r.o0ooOOo(1679682785);
        OooO0O0 OoooO0O = oooO0O0.OoooO0O(DefaultSliderConstraints);
        OooOOO0 OooOOOO = C2371HISPj7KHQ7.OooOOOO(dxDJysLV5r, 733328855, false, dxDJysLV5r, -1323940314);
        C1491Wja3o2vx62 wja3o2vx62 = (C1491Wja3o2vx62) dxDJysLV5r.OooOOOO(androidx.compose.ui.platform.OooO0O0.BsUTWEAMAI());
        LayoutDirection layoutDirection = (LayoutDirection) dxDJysLV5r.OooOOOO(androidx.compose.ui.platform.OooO0O0.OooO00o());
        o00O0O o00o0o = (o00O0O) dxDJysLV5r.OooOOOO(androidx.compose.ui.platform.OooO0O0.OooO0o0());
        C1197HISPj7KHQ7.cWbN6pumKk.getClass();
        Function0 HISPj7KHQ72 = HISPj7KHQ7.HISPj7KHQ7();
        androidx.compose.runtime.internal.HISPj7KHQ7 eyd3OXAZgV = androidx.compose.ui.layout.DxDJysLV5r.eyd3OXAZgV(OoooO0O);
        if (dxDJysLV5r.Oooo00O() instanceof C2996DxDJysLV5r) {
            dxDJysLV5r.o0OOO0o();
            if (dxDJysLV5r.Oooo()) {
                dxDJysLV5r.OooOOOo(HISPj7KHQ72);
            } else {
                dxDJysLV5r.o00000();
            }
            BsUTWEAMAI.OooO00o(layoutDirection, C2371HISPj7KHQ7.OooOOO(dxDJysLV5r, dxDJysLV5r, OooOOOO, dxDJysLV5r, wja3o2vx62), dxDJysLV5r);
            BsUTWEAMAI.OooO00o(o00o0o, HISPj7KHQ7.R7N8DF4OVS(), dxDJysLV5r);
            dxDJysLV5r.OooOo0o();
            C2371HISPj7KHQ7.OooOOOo(0, eyd3OXAZgV, new o0OoOo0(dxDJysLV5r), dxDJysLV5r, 2058660585);
            dxDJysLV5r.o0ooOO0(-2137368960);
            C0952OooO0o oooO0o = C0952OooO0o.HISPj7KHQ7;
            C1491Wja3o2vx62 wja3o2vx622 = (C1491Wja3o2vx62) C2371HISPj7KHQ7.R7N8DF4OVS(dxDJysLV5r, 231316251);
            float Oooo = wja3o2vx622.Oooo(TrackHeight);
            float f3 = ThumbRadius;
            float Oooo2 = wja3o2vx622.Oooo(f3);
            float Oooo0o = wja3o2vx622.Oooo0o(f2) * f;
            OyIbF7L6XB oyIbF7L6XB = OyIbF7L6XB.o0000OO0;
            int i2 = i >> 6;
            DxDJysLV5r(OooO.BsUTWEAMAI(oyIbF7L6XB), ooooOoo, z, 0.0f, f, list, Oooo2, Oooo, dxDJysLV5r, (i2 & 112) | 265222 | ((i << 6) & 896) | ((i << 9) & 57344));
            eyd3OXAZgV(oooO0o, oyIbF7L6XB, Oooo0o, oooO0OO, ooooOoo, z, f3 * ((float) 2), dxDJysLV5r, (i2 & 7168) | 1572918 | ((i << 3) & 57344) | ((i << 15) & 458752));
            C2371HISPj7KHQ7.OooOOoo(dxDJysLV5r, false, false, false, true);
            dxDJysLV5r.OooOo(false);
            dxDJysLV5r.OooOo(false);
            C0346OooO0Oo OooOoo0 = dxDJysLV5r.OooOoo0();
            if (OooOoo0 != null) {
                OooOoo0.OooOoO0(new SliderKt$SliderImpl$2(z, f, list, ooooOoo, f2, oooO0OO, oooO0O0, i));
                return;
            }
            return;
        }
        oOOO0O0O.HISPj7KHQ7.eyd3OXAZgV.OooOO0();
        throw null;
    }

    public static final void eyd3OXAZgV(C0953OooO0o0 oooO0o0, OooO0O0 oooO0O0, float f, C0933OooO0OO oooO0OO, C2593OoooOoo ooooOoo, boolean z, float f2, C3061cWbN6pumKk cwbn6pumkk, int i) {
        int i2;
        C0953OooO0o0 oooO0o02 = oooO0o0;
        OooO0O0 oooO0O02 = oooO0O0;
        C0933OooO0OO oooO0OO2 = oooO0OO;
        C2593OoooOoo ooooOoo2 = ooooOoo;
        boolean z2 = z;
        float f3 = f2;
        int i3 = i;
        DxDJysLV5r dxDJysLV5r = (DxDJysLV5r) cwbn6pumkk;
        dxDJysLV5r.o0ooOOo(428907178);
        if ((i3 & 14) == 0) {
            i2 = (dxDJysLV5r.OooO0oO(oooO0o02) ? 4 : 2) | i3;
        } else {
            i2 = i3;
        }
        if ((i3 & 112) == 0) {
            i2 |= dxDJysLV5r.OooO0oO(oooO0O02) ? 32 : 16;
        }
        if ((i3 & 896) == 0) {
            i2 |= dxDJysLV5r.OooO0Oo(f) ? 256 : 128;
        } else {
            float f4 = f;
        }
        if ((i3 & 7168) == 0) {
            i2 |= dxDJysLV5r.OooO0oO(oooO0OO2) ? 2048 : 1024;
        }
        if ((57344 & i3) == 0) {
            i2 |= dxDJysLV5r.OooO0oO(ooooOoo2) ? 16384 : 8192;
        }
        if ((458752 & i3) == 0) {
            i2 |= dxDJysLV5r.OooO0oo(z2) ? 131072 : 65536;
        }
        if ((3670016 & i3) == 0) {
            i2 |= dxDJysLV5r.OooO0Oo(f3) ? 1048576 : PDFWidget.PDF_CH_FIELD_IS_SORT;
        }
        if ((i2 & 2995931) != 599186 || !dxDJysLV5r.OoooO0()) {
            OooO0O0 HISPj7KHQ72 = oooO0o02.HISPj7KHQ7(C8368OooOo0o.OoooO00(OyIbF7L6XB.o0000OO0, f, 0.0f, 0.0f, 0.0f, 14), C1079HISPj7KHQ7.SJowARcXwM());
            dxDJysLV5r.o0ooOO0(733328855);
            OooOOO0 eyd3OXAZgV = androidx.compose.foundation.layout.BsUTWEAMAI.eyd3OXAZgV(C1079HISPj7KHQ7.OooO0o(), false, dxDJysLV5r);
            dxDJysLV5r.o0ooOO0(-1323940314);
            C1491Wja3o2vx62 wja3o2vx62 = (C1491Wja3o2vx62) dxDJysLV5r.OooOOOO(androidx.compose.ui.platform.OooO0O0.BsUTWEAMAI());
            LayoutDirection layoutDirection = (LayoutDirection) dxDJysLV5r.OooOOOO(androidx.compose.ui.platform.OooO0O0.OooO00o());
            o00O0O o00o0o = (o00O0O) dxDJysLV5r.OooOOOO(androidx.compose.ui.platform.OooO0O0.OooO0o0());
            C1197HISPj7KHQ7.cWbN6pumKk.getClass();
            Function0 HISPj7KHQ73 = HISPj7KHQ7.HISPj7KHQ7();
            androidx.compose.runtime.internal.HISPj7KHQ7 eyd3OXAZgV2 = androidx.compose.ui.layout.DxDJysLV5r.eyd3OXAZgV(HISPj7KHQ72);
            if (dxDJysLV5r.Oooo00O() instanceof C2996DxDJysLV5r) {
                dxDJysLV5r.o0OOO0o();
                if (dxDJysLV5r.Oooo()) {
                    dxDJysLV5r.OooOOOo(HISPj7KHQ73);
                } else {
                    dxDJysLV5r.o00000();
                }
                BsUTWEAMAI.OooO00o(layoutDirection, C2371HISPj7KHQ7.OooOOO(dxDJysLV5r, dxDJysLV5r, eyd3OXAZgV, dxDJysLV5r, wja3o2vx62), dxDJysLV5r);
                BsUTWEAMAI.OooO00o(o00o0o, HISPj7KHQ7.R7N8DF4OVS(), dxDJysLV5r);
                dxDJysLV5r.OooOo0o();
                C2371HISPj7KHQ7.OooOOOo(0, eyd3OXAZgV2, new o0OoOo0(dxDJysLV5r), dxDJysLV5r, 2058660585);
                dxDJysLV5r.o0ooOO0(-2137368960);
                dxDJysLV5r.o0ooOO0(-587645648);
                dxDJysLV5r.o0ooOO0(-492369756);
                Object OooooOo = dxDJysLV5r.OooooOo();
                if (OooooOo == C3058R7N8DF4OVS.HISPj7KHQ7()) {
                    OooooOo = new androidx.compose.runtime.snapshots.DxDJysLV5r();
                    dxDJysLV5r.o000000(OooooOo);
                }
                dxDJysLV5r.OooOo(false);
                androidx.compose.runtime.snapshots.DxDJysLV5r dxDJysLV5r2 = (androidx.compose.runtime.snapshots.DxDJysLV5r) OooooOo;
                dxDJysLV5r.o0ooOO0(511388516);
                boolean OooO0oO = dxDJysLV5r.OooO0oO(oooO0OO2) | dxDJysLV5r.OooO0oO(dxDJysLV5r2);
                Object OooooOo2 = dxDJysLV5r.OooooOo();
                if (OooO0oO || OooooOo2 == C3058R7N8DF4OVS.HISPj7KHQ7()) {
                    OooooOo2 = new SliderKt$SliderThumb$1$1$1(oooO0OO2, dxDJysLV5r2, (C9872eyd3OXAZgV<? super SliderKt$SliderThumb$1$1$1>) null);
                    dxDJysLV5r.o000000(OooooOo2);
                }
                dxDJysLV5r.OooOo(false);
                C3017OooOo.BsUTWEAMAI(oooO0OO2, (Function2) OooooOo2, dxDJysLV5r);
                float f5 = dxDJysLV5r2.isEmpty() ^ true ? ThumbPressedElevation : ThumbDefaultElevation;
                OooO0O0 OyIbF7L6XB = eyd3OXAZgV.OyIbF7L6XB(oooO0OO2, androidx.compose.foundation.OyIbF7L6XB.Wja3o2vx62(OooO.OooO0OO(oooO0O02, f3, f3), oooO0OO2, oOOO0O0O.oo000o.OyIbF7L6XB.eyd3OXAZgV(false, ThumbRippleRadius, 0, dxDJysLV5r, 54, 4)), true);
                if (!z2) {
                    f5 = (float) 0;
                }
                C9591OooOO0o.DxDJysLV5r(C4651Wja3o2vx62.OooO0OO(androidx.compose.ui.draw.HISPj7KHQ7.DxDJysLV5r(OyIbF7L6XB, f5, C3551cWbN6pumKk.Wja3o2vx62()), ((OooOO0O) ((C2563OooOo00) ooooOoo2).HISPj7KHQ7(z2, dxDJysLV5r).getValue()).OooO0oo(), C3551cWbN6pumKk.Wja3o2vx62()), dxDJysLV5r);
                dxDJysLV5r.OooOo(false);
                C2371HISPj7KHQ7.OooOOoo(dxDJysLV5r, false, false, true, false);
                dxDJysLV5r.OooOo(false);
            } else {
                oOOO0O0O.HISPj7KHQ7.eyd3OXAZgV.OooOO0();
                throw null;
            }
        } else {
            dxDJysLV5r.o0OoOo0();
        }
        C0346OooO0Oo OooOoo0 = dxDJysLV5r.OooOoo0();
        if (OooOoo0 != null) {
            OooOoo0.OooOoO0(new SliderKt$SliderThumb$2(oooO0o0, oooO0O0, f, oooO0OO, ooooOoo, z, f2, i));
        }
    }
}
