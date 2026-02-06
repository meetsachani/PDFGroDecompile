package androidx.compose.material;

import androidx.compose.runtime.BsUTWEAMAI;
import androidx.compose.runtime.C0346OooO0Oo;
import androidx.compose.runtime.DxDJysLV5r;
import androidx.compose.ui.node.HISPj7KHQ7;
import androidx.compose.ui.unit.LayoutDirection;
import com.artifex.mupdf.fitz.PDFWidget;
import com.itextpdf.text.pdf.PdfFormField;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import oOOO0O0O.HISPj7KHQ7.eyd3OXAZgV;
import oOOO0O0O.OooooOo.C0971OooOoO;
import oOOO0O0O.OooooOo.C0973OooOoOO;
import oOOO0O0O.o000000o.C1079HISPj7KHQ7;
import oOOO0O0O.o000000o.OooO0O0;
import oOOO0O0O.o000000o.OyIbF7L6XB;
import oOOO0O0O.o0000OO.OooOOO0;
import oOOO0O0O.o0000OOo.C1197HISPj7KHQ7;
import oOOO0O0O.o0000Oo0.o00O0O;
import oOOO0O0O.o000Ooo.C1483HISPj7KHQ7;
import oOOO0O0O.o000Ooo.C1491Wja3o2vx62;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o00oO0o.C2996DxDJysLV5r;
import oOOO0O0O.o00oO0o.C3058R7N8DF4OVS;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;
import oOOO0O0O.o00oO0o.o0OoOo0;
import oOOO0O0O.o0ooO00o.C6676OooO0o;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7;
import oOOO0O0O.oO0oOoO0.C8368OooOo0o;
import oOOO0O0O.oOOoOoOO.C9591OooOO0o;

/* renamed from: androidx.compose.material.OooOoOO  reason: case insensitive filesystem */
public abstract class C0317OooOoOO {
    public static final /* synthetic */ int HISPj7KHQ7 = 0;
    /* access modifiers changed from: private */
    public static final float OutlinedTextFieldInnerPadding = ((float) 4);
    private static final float OutlinedTextFieldTopPadding = ((float) 8);

    public static final int DxDJysLV5r(int i, int i2, int i3, int i4, int i5, long j, float f, C0971OooOoO oooOoO) {
        C0973OooOoOO oooOoOO = (C0973OooOoOO) oooOoO;
        float max = Math.max(oooOoOO.DxDJysLV5r() * f, ((float) i4) / 2.0f);
        return Math.max(C1483HISPj7KHQ7.OooO00o(j), Math.max(i, Math.max(i2, C8275HISPj7KHQ7.OoooOO0(max + ((float) Math.max(i3, i5)) + (oooOoOO.HISPj7KHQ7() * f)))));
    }

    /* JADX WARNING: Removed duplicated region for block: B:107:0x015a  */
    /* JADX WARNING: Removed duplicated region for block: B:109:0x015f  */
    /* JADX WARNING: Removed duplicated region for block: B:118:0x0177  */
    /* JADX WARNING: Removed duplicated region for block: B:119:0x017a  */
    /* JADX WARNING: Removed duplicated region for block: B:128:0x0191  */
    /* JADX WARNING: Removed duplicated region for block: B:136:0x01a7  */
    /* JADX WARNING: Removed duplicated region for block: B:139:0x01ad  */
    /* JADX WARNING: Removed duplicated region for block: B:147:0x01c7  */
    /* JADX WARNING: Removed duplicated region for block: B:150:0x01ce  */
    /* JADX WARNING: Removed duplicated region for block: B:151:0x01d3  */
    /* JADX WARNING: Removed duplicated region for block: B:160:0x01ed  */
    /* JADX WARNING: Removed duplicated region for block: B:161:0x01f4  */
    /* JADX WARNING: Removed duplicated region for block: B:170:0x020d  */
    /* JADX WARNING: Removed duplicated region for block: B:171:0x0214  */
    /* JADX WARNING: Removed duplicated region for block: B:180:0x022b  */
    /* JADX WARNING: Removed duplicated region for block: B:187:0x023f  */
    /* JADX WARNING: Removed duplicated region for block: B:190:0x0247  */
    /* JADX WARNING: Removed duplicated region for block: B:197:0x025b  */
    /* JADX WARNING: Removed duplicated region for block: B:204:0x0277  */
    /* JADX WARNING: Removed duplicated region for block: B:205:0x029e  */
    /* JADX WARNING: Removed duplicated region for block: B:290:0x041a  */
    /* JADX WARNING: Removed duplicated region for block: B:293:0x0461  */
    /* JADX WARNING: Removed duplicated region for block: B:294:0x0479  */
    /* JADX WARNING: Removed duplicated region for block: B:298:0x054e  */
    /* JADX WARNING: Removed duplicated region for block: B:300:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x0085  */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x008a  */
    /* JADX WARNING: Removed duplicated region for block: B:46:0x00a4  */
    /* JADX WARNING: Removed duplicated region for block: B:47:0x00a9  */
    /* JADX WARNING: Removed duplicated region for block: B:56:0x00c4  */
    /* JADX WARNING: Removed duplicated region for block: B:63:0x00d8  */
    /* JADX WARNING: Removed duplicated region for block: B:66:0x00e0  */
    /* JADX WARNING: Removed duplicated region for block: B:67:0x00e4  */
    /* JADX WARNING: Removed duplicated region for block: B:76:0x00fd  */
    /* JADX WARNING: Removed duplicated region for block: B:77:0x0104  */
    /* JADX WARNING: Removed duplicated region for block: B:86:0x011d  */
    /* JADX WARNING: Removed duplicated region for block: B:87:0x0124  */
    /* JADX WARNING: Removed duplicated region for block: B:96:0x013b  */
    /* JADX WARNING: Removed duplicated region for block: B:99:0x0142  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final void HISPj7KHQ7(androidx.compose.ui.text.input.Wja3o2vx62 r43, kotlin.jvm.functions.Function1 r44, oOOO0O0O.o000000o.OooO0O0 r45, boolean r46, boolean r47, oOOO0O0O.o0000o0O.OooOOO r48, kotlin.jvm.functions.Function2 r49, kotlin.jvm.functions.Function2 r50, kotlin.jvm.functions.Function2 r51, kotlin.jvm.functions.Function2 r52, boolean r53, oOOO0O0O.o0000oo0.C1386OooOOo r54, oOOO0O0O.o00O0O.R7N8DF4OVS r55, oOOO0O0O.o00O0O.BsUTWEAMAI r56, boolean r57, int r58, oOOO0O0O.OooooOO.C0933OooO0OO r59, oOOO0O0O.o00000Oo.C1113Oooo0o r60, oOOO0O0O.o00Ooo.C2610o00O0O r61, oOOO0O0O.o00oO0o.C3061cWbN6pumKk r62, int r63, int r64, int r65) {
        /*
            r15 = r43
            r12 = r44
            r10 = r63
            r9 = r64
            r8 = r65
            r1 = 1572864(0x180000, float:2.204052E-39)
            r2 = 458752(0x70000, float:6.42848E-40)
            r6 = 128(0x80, float:1.794E-43)
            r7 = 256(0x100, float:3.59E-43)
            r11 = 16
            r14 = 32
            java.lang.String r0 = "value"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r15, r0)
            java.lang.String r0 = "onValueChange"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r12, r0)
            r0 = r62
            androidx.compose.runtime.DxDJysLV5r r0 = (androidx.compose.runtime.DxDJysLV5r) r0
            r3 = -288998816(0xffffffffeec63a60, float:-3.0674301E28)
            r0.o0ooOOo(r3)
            r3 = 1
            r18 = r8 & 1
            r19 = 2
            r20 = 4
            if (r18 == 0) goto L_0x0036
            r18 = r10 | 6
            goto L_0x004a
        L_0x0036:
            r18 = r10 & 14
            if (r18 != 0) goto L_0x0048
            boolean r18 = r0.OooO0oO(r15)
            if (r18 == 0) goto L_0x0043
            r18 = r20
            goto L_0x0045
        L_0x0043:
            r18 = r19
        L_0x0045:
            r18 = r10 | r18
            goto L_0x004a
        L_0x0048:
            r18 = r10
        L_0x004a:
            r21 = r8 & 2
            if (r21 == 0) goto L_0x0053
            r18 = r18 | 48
        L_0x0050:
            r3 = r18
            goto L_0x0065
        L_0x0053:
            r21 = r10 & 112(0x70, float:1.57E-43)
            if (r21 != 0) goto L_0x0050
            boolean r21 = r0.OooO0oO(r12)
            if (r21 == 0) goto L_0x0060
            r21 = r14
            goto L_0x0062
        L_0x0060:
            r21 = r11
        L_0x0062:
            r18 = r18 | r21
            goto L_0x0050
        L_0x0065:
            r18 = r8 & 4
            if (r18 == 0) goto L_0x006e
            r3 = r3 | 384(0x180, float:5.38E-43)
        L_0x006b:
            r13 = r45
            goto L_0x0081
        L_0x006e:
            r13 = r10 & 896(0x380, float:1.256E-42)
            if (r13 != 0) goto L_0x006b
            r13 = r45
            boolean r22 = r0.OooO0oO(r13)
            if (r22 == 0) goto L_0x007d
            r22 = r7
            goto L_0x007f
        L_0x007d:
            r22 = r6
        L_0x007f:
            r3 = r3 | r22
        L_0x0081:
            r22 = r8 & 8
            if (r22 == 0) goto L_0x008a
            r3 = r3 | 3072(0xc00, float:4.305E-42)
        L_0x0087:
            r5 = r46
            goto L_0x009d
        L_0x008a:
            r5 = r10 & 7168(0x1c00, float:1.0045E-41)
            if (r5 != 0) goto L_0x0087
            r5 = r46
            boolean r24 = r0.OooO0oo(r5)
            if (r24 == 0) goto L_0x0099
            r24 = 2048(0x800, float:2.87E-42)
            goto L_0x009b
        L_0x0099:
            r24 = 1024(0x400, float:1.435E-42)
        L_0x009b:
            r3 = r3 | r24
        L_0x009d:
            r24 = r8 & 16
            r25 = 57344(0xe000, float:8.0356E-41)
            if (r24 == 0) goto L_0x00a9
            r3 = r3 | 24576(0x6000, float:3.4438E-41)
            r11 = r47
            goto L_0x00bc
        L_0x00a9:
            r26 = r10 & r25
            r11 = r47
            if (r26 != 0) goto L_0x00bc
            boolean r27 = r0.OooO0oo(r11)
            if (r27 == 0) goto L_0x00b8
            r27 = 16384(0x4000, float:2.2959E-41)
            goto L_0x00ba
        L_0x00b8:
            r27 = 8192(0x2000, float:1.14794E-41)
        L_0x00ba:
            r3 = r3 | r27
        L_0x00bc:
            r27 = r10 & r2
            r28 = 65536(0x10000, float:9.18355E-41)
            r29 = 131072(0x20000, float:1.83671E-40)
            if (r27 != 0) goto L_0x00d8
            r27 = r8 & 32
            r14 = r48
            if (r27 != 0) goto L_0x00d3
            boolean r30 = r0.OooO0oO(r14)
            if (r30 == 0) goto L_0x00d3
            r30 = r29
            goto L_0x00d5
        L_0x00d3:
            r30 = r28
        L_0x00d5:
            r3 = r3 | r30
            goto L_0x00da
        L_0x00d8:
            r14 = r48
        L_0x00da:
            r30 = r8 & 64
            r31 = 3670016(0x380000, float:5.142788E-39)
            if (r30 == 0) goto L_0x00e4
            r3 = r3 | r1
            r1 = r49
            goto L_0x00f7
        L_0x00e4:
            r32 = r10 & r31
            r1 = r49
            if (r32 != 0) goto L_0x00f7
            boolean r33 = r0.OooO0oO(r1)
            if (r33 == 0) goto L_0x00f3
            r33 = 1048576(0x100000, float:1.469368E-39)
            goto L_0x00f5
        L_0x00f3:
            r33 = 524288(0x80000, float:7.34684E-40)
        L_0x00f5:
            r3 = r3 | r33
        L_0x00f7:
            r2 = r8 & 128(0x80, float:1.794E-43)
            r34 = 29360128(0x1c00000, float:7.052966E-38)
            if (r2 == 0) goto L_0x0104
            r35 = 12582912(0xc00000, float:1.7632415E-38)
            r3 = r3 | r35
            r6 = r50
            goto L_0x0117
        L_0x0104:
            r35 = r10 & r34
            r6 = r50
            if (r35 != 0) goto L_0x0117
            boolean r36 = r0.OooO0oO(r6)
            if (r36 == 0) goto L_0x0113
            r36 = 8388608(0x800000, float:1.17549435E-38)
            goto L_0x0115
        L_0x0113:
            r36 = 4194304(0x400000, float:5.877472E-39)
        L_0x0115:
            r3 = r3 | r36
        L_0x0117:
            r4 = r8 & 256(0x100, float:3.59E-43)
            r37 = 234881024(0xe000000, float:1.5777218E-30)
            if (r4 == 0) goto L_0x0124
            r38 = 100663296(0x6000000, float:2.4074124E-35)
            r3 = r3 | r38
            r7 = r51
            goto L_0x0137
        L_0x0124:
            r38 = r10 & r37
            r7 = r51
            if (r38 != 0) goto L_0x0137
            boolean r39 = r0.OooO0oO(r7)
            if (r39 == 0) goto L_0x0133
            r39 = 67108864(0x4000000, float:1.5046328E-36)
            goto L_0x0135
        L_0x0133:
            r39 = 33554432(0x2000000, float:9.403955E-38)
        L_0x0135:
            r3 = r3 | r39
        L_0x0137:
            r1 = r8 & 512(0x200, float:7.175E-43)
            if (r1 == 0) goto L_0x0142
            r39 = 805306368(0x30000000, float:4.656613E-10)
        L_0x013d:
            r3 = r3 | r39
        L_0x013f:
            r5 = 1024(0x400, float:1.435E-42)
            goto L_0x0156
        L_0x0142:
            r39 = 1879048192(0x70000000, float:1.58456325E29)
            r39 = r10 & r39
            r5 = r52
            if (r39 != 0) goto L_0x013f
            boolean r39 = r0.OooO0oO(r5)
            if (r39 == 0) goto L_0x0153
            r39 = 536870912(0x20000000, float:1.0842022E-19)
            goto L_0x013d
        L_0x0153:
            r39 = 268435456(0x10000000, float:2.5243549E-29)
            goto L_0x013d
        L_0x0156:
            r6 = r8 & 1024(0x400, float:1.435E-42)
            if (r6 == 0) goto L_0x015f
            r19 = r9 | 6
        L_0x015c:
            r5 = 2048(0x800, float:2.87E-42)
            goto L_0x0173
        L_0x015f:
            r36 = r9 & 14
            r5 = r53
            if (r36 != 0) goto L_0x0170
            boolean r39 = r0.OooO0oo(r5)
            if (r39 == 0) goto L_0x016d
            r19 = r20
        L_0x016d:
            r19 = r9 | r19
            goto L_0x015c
        L_0x0170:
            r19 = r9
            goto L_0x015c
        L_0x0173:
            r7 = r8 & 2048(0x800, float:2.87E-42)
            if (r7 == 0) goto L_0x017a
            r19 = r19 | 48
            goto L_0x018d
        L_0x017a:
            r20 = r9 & 112(0x70, float:1.57E-43)
            r5 = r54
            if (r20 != 0) goto L_0x018d
            boolean r20 = r0.OooO0oO(r5)
            if (r20 == 0) goto L_0x0189
            r26 = 32
            goto L_0x018b
        L_0x0189:
            r26 = 16
        L_0x018b:
            r19 = r19 | r26
        L_0x018d:
            r5 = r9 & 896(0x380, float:1.256E-42)
            if (r5 != 0) goto L_0x01a7
            r5 = r8 & 4096(0x1000, float:5.74E-42)
            if (r5 != 0) goto L_0x01a0
            r5 = r55
            boolean r20 = r0.OooO0oO(r5)
            if (r20 == 0) goto L_0x01a2
            r35 = 256(0x100, float:3.59E-43)
            goto L_0x01a4
        L_0x01a0:
            r5 = r55
        L_0x01a2:
            r35 = 128(0x80, float:1.794E-43)
        L_0x01a4:
            r19 = r19 | r35
            goto L_0x01a9
        L_0x01a7:
            r5 = r55
        L_0x01a9:
            r5 = r9 & 7168(0x1c00, float:1.0045E-41)
            if (r5 != 0) goto L_0x01c7
            r5 = 8192(0x2000, float:1.14794E-41)
            r11 = r8 & 8192(0x2000, float:1.14794E-41)
            r5 = r56
            if (r11 != 0) goto L_0x01be
            boolean r11 = r0.OooO0oO(r5)
            if (r11 == 0) goto L_0x01be
            r36 = 2048(0x800, float:2.87E-42)
            goto L_0x01c0
        L_0x01be:
            r36 = 1024(0x400, float:1.435E-42)
        L_0x01c0:
            r19 = r19 | r36
        L_0x01c2:
            r11 = r19
            r5 = 16384(0x4000, float:2.2959E-41)
            goto L_0x01ca
        L_0x01c7:
            r5 = r56
            goto L_0x01c2
        L_0x01ca:
            r12 = r8 & 16384(0x4000, float:2.2959E-41)
            if (r12 == 0) goto L_0x01d3
            r11 = r11 | 24576(0x6000, float:3.4438E-41)
            r5 = r57
            goto L_0x01e6
        L_0x01d3:
            r17 = r9 & r25
            r5 = r57
            if (r17 != 0) goto L_0x01e6
            boolean r19 = r0.OooO0oo(r5)
            if (r19 == 0) goto L_0x01e2
            r17 = 16384(0x4000, float:2.2959E-41)
            goto L_0x01e4
        L_0x01e2:
            r17 = 8192(0x2000, float:1.14794E-41)
        L_0x01e4:
            r11 = r11 | r17
        L_0x01e6:
            r17 = 32768(0x8000, float:4.5918E-41)
            r17 = r8 & r17
            if (r17 == 0) goto L_0x01f4
            r19 = 196608(0x30000, float:2.75506E-40)
            r11 = r11 | r19
            r5 = r58
            goto L_0x0209
        L_0x01f4:
            r19 = 458752(0x70000, float:6.42848E-40)
            r19 = r9 & r19
            r5 = r58
            if (r19 != 0) goto L_0x0209
            boolean r19 = r0.OooO0o0(r5)
            if (r19 == 0) goto L_0x0205
            r19 = r29
            goto L_0x0207
        L_0x0205:
            r19 = r28
        L_0x0207:
            r11 = r11 | r19
        L_0x0209:
            r19 = r8 & r28
            if (r19 == 0) goto L_0x0214
            r20 = 1572864(0x180000, float:2.204052E-39)
            r11 = r11 | r20
            r5 = r59
            goto L_0x0227
        L_0x0214:
            r20 = r9 & r31
            r5 = r59
            if (r20 != 0) goto L_0x0227
            boolean r20 = r0.OooO0oO(r5)
            if (r20 == 0) goto L_0x0223
            r16 = 1048576(0x100000, float:1.469368E-39)
            goto L_0x0225
        L_0x0223:
            r16 = 524288(0x80000, float:7.34684E-40)
        L_0x0225:
            r11 = r11 | r16
        L_0x0227:
            r16 = r9 & r34
            if (r16 != 0) goto L_0x023f
            r16 = r8 & r29
            r5 = r60
            if (r16 != 0) goto L_0x023a
            boolean r16 = r0.OooO0oO(r5)
            if (r16 == 0) goto L_0x023a
            r16 = 8388608(0x800000, float:1.17549435E-38)
            goto L_0x023c
        L_0x023a:
            r16 = 4194304(0x400000, float:5.877472E-39)
        L_0x023c:
            r11 = r11 | r16
            goto L_0x0241
        L_0x023f:
            r5 = r60
        L_0x0241:
            r16 = r9 & r37
            r20 = 262144(0x40000, float:3.67342E-40)
            if (r16 != 0) goto L_0x025b
            r16 = r8 & r20
            r5 = r61
            if (r16 != 0) goto L_0x0256
            boolean r16 = r0.OooO0oO(r5)
            if (r16 == 0) goto L_0x0256
            r16 = 67108864(0x4000000, float:1.5046328E-36)
            goto L_0x0258
        L_0x0256:
            r16 = 33554432(0x2000000, float:9.403955E-38)
        L_0x0258:
            r11 = r11 | r16
            goto L_0x025d
        L_0x025b:
            r5 = r61
        L_0x025d:
            r16 = 1533916891(0x5b6db6db, float:6.6910621E16)
            r5 = r3 & r16
            r9 = 306783378(0x12492492, float:6.3469493E-28)
            if (r5 != r9) goto L_0x029e
            r5 = 191739611(0xb6db6db, float:4.5782105E-32)
            r5 = r5 & r11
            r9 = 38347922(0x2492492, float:1.4777643E-37)
            if (r5 != r9) goto L_0x029e
            boolean r5 = r0.OoooO0()
            if (r5 != 0) goto L_0x0277
            goto L_0x029e
        L_0x0277:
            r0.o0OoOo0()
            r4 = r46
            r5 = r47
            r7 = r49
            r8 = r50
            r9 = r51
            r10 = r52
            r11 = r53
            r12 = r54
            r15 = r57
            r16 = r58
            r17 = r59
            r18 = r60
            r19 = r61
            r31 = r0
            r3 = r13
            r6 = r14
            r13 = r55
            r14 = r56
            goto L_0x0547
        L_0x029e:
            r0.o00O0O()
            r5 = 1
            r9 = r10 & 1
            if (r9 == 0) goto L_0x02f9
            boolean r9 = r0.Oooo0oO()
            if (r9 == 0) goto L_0x02ad
            goto L_0x02f9
        L_0x02ad:
            r0.o0OoOo0()
            r1 = 32
            r1 = r1 & r8
            if (r1 == 0) goto L_0x02b9
            r1 = -458753(0xfffffffffff8ffff, float:NaN)
            r3 = r3 & r1
        L_0x02b9:
            r1 = r8 & 4096(0x1000, float:5.74E-42)
            if (r1 == 0) goto L_0x02bf
            r11 = r11 & -897(0xfffffffffffffc7f, float:NaN)
        L_0x02bf:
            r1 = 8192(0x2000, float:1.14794E-41)
            r1 = r1 & r8
            if (r1 == 0) goto L_0x02c6
            r11 = r11 & -7169(0xffffffffffffe3ff, float:NaN)
        L_0x02c6:
            r1 = r8 & r29
            if (r1 == 0) goto L_0x02ce
            r1 = -29360129(0xfffffffffe3fffff, float:-6.380294E37)
            r11 = r11 & r1
        L_0x02ce:
            r1 = r8 & r20
            if (r1 == 0) goto L_0x02d6
            r1 = -234881025(0xfffffffff1ffffff, float:-2.535301E30)
            r11 = r11 & r1
        L_0x02d6:
            r12 = r46
            r20 = r47
            r22 = r49
            r21 = r50
            r23 = r51
            r24 = r52
            r7 = r53
            r25 = r54
            r26 = r55
            r27 = r56
            r28 = r57
            r29 = r58
            r30 = r59
            r6 = r60
            r1 = r61
            r19 = r13
        L_0x02f6:
            r9 = r14
            goto L_0x0403
        L_0x02f9:
            if (r18 == 0) goto L_0x02fe
            oOOO0O0O.o000000o.OyIbF7L6XB r9 = oOOO0O0O.o000000o.OyIbF7L6XB.o0000OO0
            goto L_0x02ff
        L_0x02fe:
            r9 = r13
        L_0x02ff:
            if (r22 == 0) goto L_0x0303
            r13 = 1
            goto L_0x0305
        L_0x0303:
            r13 = r46
        L_0x0305:
            if (r24 == 0) goto L_0x030c
            r16 = 0
        L_0x0309:
            r18 = 32
            goto L_0x030f
        L_0x030c:
            r16 = r47
            goto L_0x0309
        L_0x030f:
            r18 = r8 & 32
            if (r18 == 0) goto L_0x0322
            oOOO0O0O.o00oO0o.OoooOo0 r14 = androidx.compose.material.C0341Ooooo00.DxDJysLV5r()
            java.lang.Object r14 = r0.OooOOOO(r14)
            oOOO0O0O.o0000o0O.OooOOO r14 = (oOOO0O0O.o0000o0O.OooOOO) r14
            r18 = -458753(0xfffffffffff8ffff, float:NaN)
            r3 = r3 & r18
        L_0x0322:
            r18 = 0
            if (r30 == 0) goto L_0x0329
            r22 = r18
            goto L_0x032b
        L_0x0329:
            r22 = r49
        L_0x032b:
            if (r2 == 0) goto L_0x0330
            r2 = r18
            goto L_0x0332
        L_0x0330:
            r2 = r50
        L_0x0332:
            if (r4 == 0) goto L_0x0337
            r4 = r18
            goto L_0x0339
        L_0x0337:
            r4 = r51
        L_0x0339:
            if (r1 == 0) goto L_0x033c
            goto L_0x033e
        L_0x033c:
            r18 = r52
        L_0x033e:
            if (r6 == 0) goto L_0x0342
            r1 = 0
            goto L_0x0344
        L_0x0342:
            r1 = r53
        L_0x0344:
            if (r7 == 0) goto L_0x034b
            oOOO0O0O.o0000oo0.OooOOo r6 = oOOO0O0O.o0000oo0.C1387OooOOo0.HISPj7KHQ7()
            goto L_0x034d
        L_0x034b:
            r6 = r54
        L_0x034d:
            r7 = r8 & 4096(0x1000, float:5.74E-42)
            if (r7 == 0) goto L_0x035a
            oOOO0O0O.o00O0O.R7N8DF4OVS r7 = oOOO0O0O.o00O0O.R7N8DF4OVS.Default
            r11 = r11 & -897(0xfffffffffffffc7f, float:NaN)
        L_0x0357:
            r5 = 8192(0x2000, float:1.14794E-41)
            goto L_0x035d
        L_0x035a:
            r7 = r55
            goto L_0x0357
        L_0x035d:
            r5 = r5 & r8
            if (r5 == 0) goto L_0x0368
            oOOO0O0O.o00O0O.BsUTWEAMAI r5 = new oOOO0O0O.o00O0O.BsUTWEAMAI
            r5.<init>()
            r11 = r11 & -7169(0xffffffffffffe3ff, float:NaN)
            goto L_0x036a
        L_0x0368:
            r5 = r56
        L_0x036a:
            if (r12 == 0) goto L_0x036e
            r12 = 0
            goto L_0x0370
        L_0x036e:
            r12 = r57
        L_0x0370:
            if (r17 == 0) goto L_0x0376
            r17 = 2147483647(0x7fffffff, float:NaN)
            goto L_0x0378
        L_0x0376:
            r17 = r58
        L_0x0378:
            r45 = r1
            if (r19 == 0) goto L_0x0399
            r1 = -492369756(0xffffffffe2a708a4, float:-1.5406144E21)
            r0.o0ooOO0(r1)
            java.lang.Object r1 = r0.OooooOo()
            r46 = r2
            java.lang.Object r2 = oOOO0O0O.o00oO0o.C3058R7N8DF4OVS.HISPj7KHQ7()
            if (r1 != r2) goto L_0x0392
            oOOO0O0O.OooooOO.OooO0Oo r1 = oOOO0O0O.OoooOoo.C0810OooO0o.OooOOOo(r0)
        L_0x0392:
            r2 = 0
            r0.OooOo(r2)
            oOOO0O0O.OooooOO.OooO0OO r1 = (oOOO0O0O.OooooOO.C0933OooO0OO) r1
            goto L_0x039d
        L_0x0399:
            r46 = r2
            r1 = r59
        L_0x039d:
            r2 = r8 & r29
            if (r2 == 0) goto L_0x03b7
            androidx.compose.material.o000oOoO r2 = androidx.compose.material.o000oOoO.HISPj7KHQ7
            oOOO0O0O.o00oO0o.OoooOo0 r2 = androidx.compose.material.C0324Oooo00o.HISPj7KHQ7()
            java.lang.Object r2 = r0.OooOOOO(r2)
            oOOO0O0O.o00Ooo.OoooOoO r2 = (oOOO0O0O.o00Ooo.C2592OoooOoO) r2
            oOOO0O0O.ooOO.HISPj7KHQ7 r2 = r2.eyd3OXAZgV()
            r19 = -29360129(0xfffffffffe3fffff, float:-6.380294E37)
            r11 = r11 & r19
            goto L_0x03b9
        L_0x03b7:
            r2 = r60
        L_0x03b9:
            r19 = r8 & r20
            if (r19 == 0) goto L_0x03e6
            androidx.compose.material.o000oOoO r19 = androidx.compose.material.o000oOoO.HISPj7KHQ7
            oOOO0O0O.o00Ooo.OooOo0O r19 = androidx.compose.material.o000oOoO.cWbN6pumKk(r0)
            r20 = -234881025(0xfffffffff1ffffff, float:-2.535301E30)
            r11 = r11 & r20
            r21 = r46
            r30 = r1
            r23 = r4
            r27 = r5
            r25 = r6
            r26 = r7
            r28 = r12
            r12 = r13
            r20 = r16
            r29 = r17
            r24 = r18
            r1 = r19
            r7 = r45
            r6 = r2
            r19 = r9
            goto L_0x02f6
        L_0x03e6:
            r21 = r46
            r30 = r1
            r23 = r4
            r27 = r5
            r25 = r6
            r26 = r7
            r19 = r9
            r28 = r12
            r12 = r13
            r9 = r14
            r20 = r16
            r29 = r17
            r24 = r18
            r7 = r45
            r1 = r61
            r6 = r2
        L_0x0403:
            r0.OooOoO0()
            r2 = 1961402586(0x74e8a0da, float:1.4744572E32)
            r0.o0ooOO0(r2)
            long r4 = r9.DxDJysLV5r()
            long r13 = oOOO0O0O.o00000Oo.OooOO0O.Unspecified
            int r2 = (r4 > r13 ? 1 : (r4 == r13 ? 0 : -1))
            if (r2 == 0) goto L_0x041a
        L_0x0418:
            r2 = 0
            goto L_0x042c
        L_0x041a:
            r2 = r1
            oOOO0O0O.o00Ooo.OooOo0O r2 = (oOOO0O0O.o00Ooo.C2564OooOo0O) r2
            oOOO0O0O.o00oO0o.Oooo0oO r2 = r2.cWbN6pumKk(r12, r0)
            java.lang.Object r2 = r2.getValue()
            oOOO0O0O.o00000Oo.OooOO0O r2 = (oOOO0O0O.o00000Oo.OooOO0O) r2
            long r4 = r2.OooO0oo()
            goto L_0x0418
        L_0x042c:
            r0.OooOo(r2)
            oOOO0O0O.o0000o0O.OooOOO r2 = new oOOO0O0O.o0000o0O.OooOOO
            r13 = 0
            r16 = 0
            r32 = 0
            r14 = 0
            r18 = 0
            r35 = 0
            r38 = 0
            r36 = 0
            r40 = 262142(0x3fffe, float:3.67339E-40)
            r45 = r2
            r46 = r4
            r48 = r32
            r50 = r14
            r51 = r18
            r52 = r35
            r53 = r38
            r55 = r36
            r56 = r13
            r57 = r16
            r59 = r40
            r45.<init>(r46, r48, r50, r51, r52, r53, r55, r56, r57, r59)
            oOOO0O0O.o0000o0O.OooOOO r5 = r9.OooOOO0(r2)
            if (r22 == 0) goto L_0x0479
            float r2 = OutlinedTextFieldTopPadding
            r4 = 0
            r13 = 0
            r14 = 0
            r16 = 13
            r47 = r19
            r48 = r14
            r49 = r2
            r50 = r4
            r51 = r13
            r52 = r16
            oOOO0O0O.o000000o.OooO0O0 r2 = oOOO0O0O.oO0oOoO0.C8368OooOo0o.OoooO00(r47, r48, r49, r50, r51, r52)
            goto L_0x047b
        L_0x0479:
            r2 = r19
        L_0x047b:
            r4 = r1
            oOOO0O0O.o00Ooo.OooOo0O r4 = (oOOO0O0O.o00Ooo.C2564OooOo0O) r4
            oOOO0O0O.o00oO0o.Oooo0oO r1 = r4.HISPj7KHQ7(r0)
            java.lang.Object r1 = r1.getValue()
            oOOO0O0O.o00000Oo.OooOO0O r1 = (oOOO0O0O.o00000Oo.OooOO0O) r1
            long r13 = r1.OooO0oo()
            oOOO0O0O.o000000o.OooO0O0 r1 = oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62.OooO0OO(r2, r13, r6)
            androidx.compose.material.o000oOoO r2 = androidx.compose.material.o000oOoO.HISPj7KHQ7
            float r2 = androidx.compose.material.o000oOoO.BsUTWEAMAI()
            float r13 = androidx.compose.material.o000oOoO.DxDJysLV5r()
            oOOO0O0O.o000000o.OooO0O0 r2 = androidx.compose.foundation.layout.OooO.Wja3o2vx62(r1, r2, r13)
            oOOO0O0O.o00000Oo.Oooo0oO r1 = new oOOO0O0O.o00000Oo.Oooo0oO
            r13 = r1
            oOOO0O0O.o00oO0o.Oooo0oO r14 = r4.Wja3o2vx62(r7, r0)
            java.lang.Object r14 = r14.getValue()
            oOOO0O0O.o00000Oo.OooOO0O r14 = (oOOO0O0O.o00000Oo.OooOO0O) r14
            r60 = r9
            long r8 = r14.OooO0oo()
            r1.<init>(r8)
            androidx.compose.material.OutlinedTextFieldKt$OutlinedTextField$5 r1 = new androidx.compose.material.OutlinedTextFieldKt$OutlinedTextField$5
            r45 = r1
            r46 = r43
            r47 = r12
            r48 = r28
            r49 = r25
            r50 = r30
            r51 = r7
            r52 = r22
            r53 = r21
            r54 = r23
            r55 = r24
            r56 = r4
            r57 = r3
            r58 = r11
            r59 = r6
            r45.<init>(r46, r47, r48, r49, r50, r51, r52, r53, r54, r55, r56, r57, r58, r59)
            r8 = -1219079113(0xffffffffb7565437, float:-1.2775002E-5)
            androidx.compose.runtime.internal.HISPj7KHQ7 r14 = oOOO0O0O.o0O0O00.HISPj7KHQ7.Wja3o2vx62(r0, r8, r1)
            r1 = 64638(0xfc7e, float:9.0577E-41)
            r1 = r1 & r3
            int r3 = r11 << 12
            r8 = r3 & r31
            r1 = r1 | r8
            r8 = r3 & r34
            r1 = r1 | r8
            r8 = r3 & r37
            r1 = r1 | r8
            r8 = 1879048192(0x70000000, float:1.58456325E29)
            r3 = r3 & r8
            r16 = r1 | r3
            int r1 = r11 >> 3
            r1 = r1 & 14
            r1 = r1 | 24576(0x6000, float:3.4438E-41)
            int r3 = r11 >> 12
            r3 = r3 & 896(0x380, float:1.256E-42)
            r17 = r1 | r3
            r18 = 2048(0x800, float:2.87E-42)
            r11 = 0
            r31 = r0
            r0 = r43
            r1 = r44
            r3 = r12
            r32 = r4
            r4 = r20
            r33 = r6
            r6 = r26
            r34 = r7
            r7 = r27
            r8 = r28
            r35 = r60
            r9 = r29
            r10 = r25
            r36 = r12
            r12 = r30
            r15 = r31
            androidx.compose.foundation.text.Wja3o2vx62.eyd3OXAZgV(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18)
            r3 = r19
            r5 = r20
            r8 = r21
            r7 = r22
            r9 = r23
            r10 = r24
            r12 = r25
            r13 = r26
            r14 = r27
            r15 = r28
            r16 = r29
            r17 = r30
            r19 = r32
            r18 = r33
            r11 = r34
            r6 = r35
            r4 = r36
        L_0x0547:
            androidx.compose.runtime.OooO0Oo r2 = r31.OooOoo0()
            if (r2 != 0) goto L_0x054e
            goto L_0x0569
        L_0x054e:
            androidx.compose.material.OutlinedTextFieldKt$OutlinedTextField$6 r1 = new androidx.compose.material.OutlinedTextFieldKt$OutlinedTextField$6
            r0 = r1
            r41 = r1
            r1 = r43
            r42 = r2
            r2 = r44
            r20 = r63
            r21 = r64
            r22 = r65
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22)
            r1 = r41
            r0 = r42
            r0.OooOoO0(r1)
        L_0x0569:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material.C0317OooOoOO.HISPj7KHQ7(androidx.compose.ui.text.input.Wja3o2vx62, kotlin.jvm.functions.Function1, oOOO0O0O.o000000o.OooO0O0, boolean, boolean, oOOO0O0O.o0000o0O.OooOOO, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, boolean, oOOO0O0O.o0000oo0.OooOOo, oOOO0O0O.o00O0O.R7N8DF4OVS, oOOO0O0O.o00O0O.BsUTWEAMAI, boolean, int, oOOO0O0O.OooooOO.OooO0OO, oOOO0O0O.o00000Oo.Oooo0o, oOOO0O0O.o00Ooo.o00O0O, oOOO0O0O.o00oO0o.cWbN6pumKk, int, int, int):void");
    }

    /* JADX WARNING: Removed duplicated region for block: B:107:0x015a  */
    /* JADX WARNING: Removed duplicated region for block: B:109:0x015f  */
    /* JADX WARNING: Removed duplicated region for block: B:118:0x0177  */
    /* JADX WARNING: Removed duplicated region for block: B:119:0x017a  */
    /* JADX WARNING: Removed duplicated region for block: B:128:0x0191  */
    /* JADX WARNING: Removed duplicated region for block: B:136:0x01a7  */
    /* JADX WARNING: Removed duplicated region for block: B:139:0x01ad  */
    /* JADX WARNING: Removed duplicated region for block: B:147:0x01c7  */
    /* JADX WARNING: Removed duplicated region for block: B:150:0x01ce  */
    /* JADX WARNING: Removed duplicated region for block: B:151:0x01d3  */
    /* JADX WARNING: Removed duplicated region for block: B:160:0x01ed  */
    /* JADX WARNING: Removed duplicated region for block: B:161:0x01f4  */
    /* JADX WARNING: Removed duplicated region for block: B:170:0x020d  */
    /* JADX WARNING: Removed duplicated region for block: B:171:0x0214  */
    /* JADX WARNING: Removed duplicated region for block: B:180:0x022b  */
    /* JADX WARNING: Removed duplicated region for block: B:187:0x023f  */
    /* JADX WARNING: Removed duplicated region for block: B:190:0x0247  */
    /* JADX WARNING: Removed duplicated region for block: B:197:0x025b  */
    /* JADX WARNING: Removed duplicated region for block: B:204:0x0277  */
    /* JADX WARNING: Removed duplicated region for block: B:205:0x029e  */
    /* JADX WARNING: Removed duplicated region for block: B:290:0x0417  */
    /* JADX WARNING: Removed duplicated region for block: B:293:0x045e  */
    /* JADX WARNING: Removed duplicated region for block: B:294:0x0476  */
    /* JADX WARNING: Removed duplicated region for block: B:298:0x054b  */
    /* JADX WARNING: Removed duplicated region for block: B:300:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x0085  */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x008a  */
    /* JADX WARNING: Removed duplicated region for block: B:46:0x00a4  */
    /* JADX WARNING: Removed duplicated region for block: B:47:0x00a9  */
    /* JADX WARNING: Removed duplicated region for block: B:56:0x00c4  */
    /* JADX WARNING: Removed duplicated region for block: B:63:0x00d8  */
    /* JADX WARNING: Removed duplicated region for block: B:66:0x00e0  */
    /* JADX WARNING: Removed duplicated region for block: B:67:0x00e4  */
    /* JADX WARNING: Removed duplicated region for block: B:76:0x00fd  */
    /* JADX WARNING: Removed duplicated region for block: B:77:0x0104  */
    /* JADX WARNING: Removed duplicated region for block: B:86:0x011d  */
    /* JADX WARNING: Removed duplicated region for block: B:87:0x0124  */
    /* JADX WARNING: Removed duplicated region for block: B:96:0x013b  */
    /* JADX WARNING: Removed duplicated region for block: B:99:0x0142  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final void Wja3o2vx62(java.lang.String r43, kotlin.jvm.functions.Function1 r44, oOOO0O0O.o000000o.OooO0O0 r45, boolean r46, boolean r47, oOOO0O0O.o0000o0O.OooOOO r48, kotlin.jvm.functions.Function2 r49, kotlin.jvm.functions.Function2 r50, kotlin.jvm.functions.Function2 r51, kotlin.jvm.functions.Function2 r52, boolean r53, oOOO0O0O.o0000oo0.C1386OooOOo r54, oOOO0O0O.o00O0O.R7N8DF4OVS r55, oOOO0O0O.o00O0O.BsUTWEAMAI r56, boolean r57, int r58, oOOO0O0O.OooooOO.C0933OooO0OO r59, oOOO0O0O.o00000Oo.C1113Oooo0o r60, oOOO0O0O.o00Ooo.C2610o00O0O r61, oOOO0O0O.o00oO0o.C3061cWbN6pumKk r62, int r63, int r64, int r65) {
        /*
            r15 = r43
            r12 = r44
            r10 = r63
            r9 = r64
            r8 = r65
            r1 = 1572864(0x180000, float:2.204052E-39)
            r2 = 458752(0x70000, float:6.42848E-40)
            r6 = 128(0x80, float:1.794E-43)
            r7 = 256(0x100, float:3.59E-43)
            r11 = 16
            r14 = 32
            java.lang.String r0 = "value"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r15, r0)
            java.lang.String r0 = "onValueChange"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r12, r0)
            r0 = r62
            androidx.compose.runtime.DxDJysLV5r r0 = (androidx.compose.runtime.DxDJysLV5r) r0
            r3 = -2099955827(0xffffffff82d5378d, float:-3.1329422E-37)
            r0.o0ooOOo(r3)
            r3 = 1
            r18 = r8 & 1
            r19 = 2
            r20 = 4
            if (r18 == 0) goto L_0x0036
            r18 = r10 | 6
            goto L_0x004a
        L_0x0036:
            r18 = r10 & 14
            if (r18 != 0) goto L_0x0048
            boolean r18 = r0.OooO0oO(r15)
            if (r18 == 0) goto L_0x0043
            r18 = r20
            goto L_0x0045
        L_0x0043:
            r18 = r19
        L_0x0045:
            r18 = r10 | r18
            goto L_0x004a
        L_0x0048:
            r18 = r10
        L_0x004a:
            r21 = r8 & 2
            if (r21 == 0) goto L_0x0053
            r18 = r18 | 48
        L_0x0050:
            r3 = r18
            goto L_0x0065
        L_0x0053:
            r21 = r10 & 112(0x70, float:1.57E-43)
            if (r21 != 0) goto L_0x0050
            boolean r21 = r0.OooO0oO(r12)
            if (r21 == 0) goto L_0x0060
            r21 = r14
            goto L_0x0062
        L_0x0060:
            r21 = r11
        L_0x0062:
            r18 = r18 | r21
            goto L_0x0050
        L_0x0065:
            r18 = r8 & 4
            if (r18 == 0) goto L_0x006e
            r3 = r3 | 384(0x180, float:5.38E-43)
        L_0x006b:
            r13 = r45
            goto L_0x0081
        L_0x006e:
            r13 = r10 & 896(0x380, float:1.256E-42)
            if (r13 != 0) goto L_0x006b
            r13 = r45
            boolean r22 = r0.OooO0oO(r13)
            if (r22 == 0) goto L_0x007d
            r22 = r7
            goto L_0x007f
        L_0x007d:
            r22 = r6
        L_0x007f:
            r3 = r3 | r22
        L_0x0081:
            r22 = r8 & 8
            if (r22 == 0) goto L_0x008a
            r3 = r3 | 3072(0xc00, float:4.305E-42)
        L_0x0087:
            r5 = r46
            goto L_0x009d
        L_0x008a:
            r5 = r10 & 7168(0x1c00, float:1.0045E-41)
            if (r5 != 0) goto L_0x0087
            r5 = r46
            boolean r24 = r0.OooO0oo(r5)
            if (r24 == 0) goto L_0x0099
            r24 = 2048(0x800, float:2.87E-42)
            goto L_0x009b
        L_0x0099:
            r24 = 1024(0x400, float:1.435E-42)
        L_0x009b:
            r3 = r3 | r24
        L_0x009d:
            r24 = r8 & 16
            r25 = 57344(0xe000, float:8.0356E-41)
            if (r24 == 0) goto L_0x00a9
            r3 = r3 | 24576(0x6000, float:3.4438E-41)
            r11 = r47
            goto L_0x00bc
        L_0x00a9:
            r26 = r10 & r25
            r11 = r47
            if (r26 != 0) goto L_0x00bc
            boolean r27 = r0.OooO0oo(r11)
            if (r27 == 0) goto L_0x00b8
            r27 = 16384(0x4000, float:2.2959E-41)
            goto L_0x00ba
        L_0x00b8:
            r27 = 8192(0x2000, float:1.14794E-41)
        L_0x00ba:
            r3 = r3 | r27
        L_0x00bc:
            r27 = r10 & r2
            r28 = 65536(0x10000, float:9.18355E-41)
            r29 = 131072(0x20000, float:1.83671E-40)
            if (r27 != 0) goto L_0x00d8
            r27 = r8 & 32
            r14 = r48
            if (r27 != 0) goto L_0x00d3
            boolean r30 = r0.OooO0oO(r14)
            if (r30 == 0) goto L_0x00d3
            r30 = r29
            goto L_0x00d5
        L_0x00d3:
            r30 = r28
        L_0x00d5:
            r3 = r3 | r30
            goto L_0x00da
        L_0x00d8:
            r14 = r48
        L_0x00da:
            r30 = r8 & 64
            r31 = 3670016(0x380000, float:5.142788E-39)
            if (r30 == 0) goto L_0x00e4
            r3 = r3 | r1
            r1 = r49
            goto L_0x00f7
        L_0x00e4:
            r32 = r10 & r31
            r1 = r49
            if (r32 != 0) goto L_0x00f7
            boolean r33 = r0.OooO0oO(r1)
            if (r33 == 0) goto L_0x00f3
            r33 = 1048576(0x100000, float:1.469368E-39)
            goto L_0x00f5
        L_0x00f3:
            r33 = 524288(0x80000, float:7.34684E-40)
        L_0x00f5:
            r3 = r3 | r33
        L_0x00f7:
            r2 = r8 & 128(0x80, float:1.794E-43)
            r34 = 29360128(0x1c00000, float:7.052966E-38)
            if (r2 == 0) goto L_0x0104
            r35 = 12582912(0xc00000, float:1.7632415E-38)
            r3 = r3 | r35
            r6 = r50
            goto L_0x0117
        L_0x0104:
            r35 = r10 & r34
            r6 = r50
            if (r35 != 0) goto L_0x0117
            boolean r36 = r0.OooO0oO(r6)
            if (r36 == 0) goto L_0x0113
            r36 = 8388608(0x800000, float:1.17549435E-38)
            goto L_0x0115
        L_0x0113:
            r36 = 4194304(0x400000, float:5.877472E-39)
        L_0x0115:
            r3 = r3 | r36
        L_0x0117:
            r4 = r8 & 256(0x100, float:3.59E-43)
            r37 = 234881024(0xe000000, float:1.5777218E-30)
            if (r4 == 0) goto L_0x0124
            r38 = 100663296(0x6000000, float:2.4074124E-35)
            r3 = r3 | r38
            r7 = r51
            goto L_0x0137
        L_0x0124:
            r38 = r10 & r37
            r7 = r51
            if (r38 != 0) goto L_0x0137
            boolean r39 = r0.OooO0oO(r7)
            if (r39 == 0) goto L_0x0133
            r39 = 67108864(0x4000000, float:1.5046328E-36)
            goto L_0x0135
        L_0x0133:
            r39 = 33554432(0x2000000, float:9.403955E-38)
        L_0x0135:
            r3 = r3 | r39
        L_0x0137:
            r1 = r8 & 512(0x200, float:7.175E-43)
            if (r1 == 0) goto L_0x0142
            r39 = 805306368(0x30000000, float:4.656613E-10)
        L_0x013d:
            r3 = r3 | r39
        L_0x013f:
            r5 = 1024(0x400, float:1.435E-42)
            goto L_0x0156
        L_0x0142:
            r39 = 1879048192(0x70000000, float:1.58456325E29)
            r39 = r10 & r39
            r5 = r52
            if (r39 != 0) goto L_0x013f
            boolean r39 = r0.OooO0oO(r5)
            if (r39 == 0) goto L_0x0153
            r39 = 536870912(0x20000000, float:1.0842022E-19)
            goto L_0x013d
        L_0x0153:
            r39 = 268435456(0x10000000, float:2.5243549E-29)
            goto L_0x013d
        L_0x0156:
            r6 = r8 & 1024(0x400, float:1.435E-42)
            if (r6 == 0) goto L_0x015f
            r19 = r9 | 6
        L_0x015c:
            r5 = 2048(0x800, float:2.87E-42)
            goto L_0x0173
        L_0x015f:
            r36 = r9 & 14
            r5 = r53
            if (r36 != 0) goto L_0x0170
            boolean r39 = r0.OooO0oo(r5)
            if (r39 == 0) goto L_0x016d
            r19 = r20
        L_0x016d:
            r19 = r9 | r19
            goto L_0x015c
        L_0x0170:
            r19 = r9
            goto L_0x015c
        L_0x0173:
            r7 = r8 & 2048(0x800, float:2.87E-42)
            if (r7 == 0) goto L_0x017a
            r19 = r19 | 48
            goto L_0x018d
        L_0x017a:
            r20 = r9 & 112(0x70, float:1.57E-43)
            r5 = r54
            if (r20 != 0) goto L_0x018d
            boolean r20 = r0.OooO0oO(r5)
            if (r20 == 0) goto L_0x0189
            r26 = 32
            goto L_0x018b
        L_0x0189:
            r26 = 16
        L_0x018b:
            r19 = r19 | r26
        L_0x018d:
            r5 = r9 & 896(0x380, float:1.256E-42)
            if (r5 != 0) goto L_0x01a7
            r5 = r8 & 4096(0x1000, float:5.74E-42)
            if (r5 != 0) goto L_0x01a0
            r5 = r55
            boolean r20 = r0.OooO0oO(r5)
            if (r20 == 0) goto L_0x01a2
            r35 = 256(0x100, float:3.59E-43)
            goto L_0x01a4
        L_0x01a0:
            r5 = r55
        L_0x01a2:
            r35 = 128(0x80, float:1.794E-43)
        L_0x01a4:
            r19 = r19 | r35
            goto L_0x01a9
        L_0x01a7:
            r5 = r55
        L_0x01a9:
            r5 = r9 & 7168(0x1c00, float:1.0045E-41)
            if (r5 != 0) goto L_0x01c7
            r5 = 8192(0x2000, float:1.14794E-41)
            r11 = r8 & 8192(0x2000, float:1.14794E-41)
            r5 = r56
            if (r11 != 0) goto L_0x01be
            boolean r11 = r0.OooO0oO(r5)
            if (r11 == 0) goto L_0x01be
            r36 = 2048(0x800, float:2.87E-42)
            goto L_0x01c0
        L_0x01be:
            r36 = 1024(0x400, float:1.435E-42)
        L_0x01c0:
            r19 = r19 | r36
        L_0x01c2:
            r11 = r19
            r5 = 16384(0x4000, float:2.2959E-41)
            goto L_0x01ca
        L_0x01c7:
            r5 = r56
            goto L_0x01c2
        L_0x01ca:
            r12 = r8 & 16384(0x4000, float:2.2959E-41)
            if (r12 == 0) goto L_0x01d3
            r11 = r11 | 24576(0x6000, float:3.4438E-41)
            r5 = r57
            goto L_0x01e6
        L_0x01d3:
            r17 = r9 & r25
            r5 = r57
            if (r17 != 0) goto L_0x01e6
            boolean r19 = r0.OooO0oo(r5)
            if (r19 == 0) goto L_0x01e2
            r17 = 16384(0x4000, float:2.2959E-41)
            goto L_0x01e4
        L_0x01e2:
            r17 = 8192(0x2000, float:1.14794E-41)
        L_0x01e4:
            r11 = r11 | r17
        L_0x01e6:
            r17 = 32768(0x8000, float:4.5918E-41)
            r17 = r8 & r17
            if (r17 == 0) goto L_0x01f4
            r19 = 196608(0x30000, float:2.75506E-40)
            r11 = r11 | r19
            r5 = r58
            goto L_0x0209
        L_0x01f4:
            r19 = 458752(0x70000, float:6.42848E-40)
            r19 = r9 & r19
            r5 = r58
            if (r19 != 0) goto L_0x0209
            boolean r19 = r0.OooO0o0(r5)
            if (r19 == 0) goto L_0x0205
            r19 = r29
            goto L_0x0207
        L_0x0205:
            r19 = r28
        L_0x0207:
            r11 = r11 | r19
        L_0x0209:
            r19 = r8 & r28
            if (r19 == 0) goto L_0x0214
            r20 = 1572864(0x180000, float:2.204052E-39)
            r11 = r11 | r20
            r5 = r59
            goto L_0x0227
        L_0x0214:
            r20 = r9 & r31
            r5 = r59
            if (r20 != 0) goto L_0x0227
            boolean r20 = r0.OooO0oO(r5)
            if (r20 == 0) goto L_0x0223
            r16 = 1048576(0x100000, float:1.469368E-39)
            goto L_0x0225
        L_0x0223:
            r16 = 524288(0x80000, float:7.34684E-40)
        L_0x0225:
            r11 = r11 | r16
        L_0x0227:
            r16 = r9 & r34
            if (r16 != 0) goto L_0x023f
            r16 = r8 & r29
            r5 = r60
            if (r16 != 0) goto L_0x023a
            boolean r16 = r0.OooO0oO(r5)
            if (r16 == 0) goto L_0x023a
            r16 = 8388608(0x800000, float:1.17549435E-38)
            goto L_0x023c
        L_0x023a:
            r16 = 4194304(0x400000, float:5.877472E-39)
        L_0x023c:
            r11 = r11 | r16
            goto L_0x0241
        L_0x023f:
            r5 = r60
        L_0x0241:
            r16 = r9 & r37
            r20 = 262144(0x40000, float:3.67342E-40)
            if (r16 != 0) goto L_0x025b
            r16 = r8 & r20
            r5 = r61
            if (r16 != 0) goto L_0x0256
            boolean r16 = r0.OooO0oO(r5)
            if (r16 == 0) goto L_0x0256
            r16 = 67108864(0x4000000, float:1.5046328E-36)
            goto L_0x0258
        L_0x0256:
            r16 = 33554432(0x2000000, float:9.403955E-38)
        L_0x0258:
            r11 = r11 | r16
            goto L_0x025d
        L_0x025b:
            r5 = r61
        L_0x025d:
            r16 = 1533916891(0x5b6db6db, float:6.6910621E16)
            r5 = r3 & r16
            r9 = 306783378(0x12492492, float:6.3469493E-28)
            if (r5 != r9) goto L_0x029e
            r5 = 191739611(0xb6db6db, float:4.5782105E-32)
            r5 = r5 & r11
            r9 = 38347922(0x2492492, float:1.4777643E-37)
            if (r5 != r9) goto L_0x029e
            boolean r5 = r0.OoooO0()
            if (r5 != 0) goto L_0x0277
            goto L_0x029e
        L_0x0277:
            r0.o0OoOo0()
            r4 = r46
            r5 = r47
            r7 = r49
            r8 = r50
            r9 = r51
            r10 = r52
            r11 = r53
            r12 = r54
            r15 = r57
            r16 = r58
            r17 = r59
            r18 = r60
            r19 = r61
            r31 = r0
            r3 = r13
            r6 = r14
            r13 = r55
            r14 = r56
            goto L_0x0544
        L_0x029e:
            r0.o00O0O()
            r5 = 1
            r9 = r10 & 1
            if (r9 == 0) goto L_0x02f9
            boolean r9 = r0.Oooo0oO()
            if (r9 == 0) goto L_0x02ad
            goto L_0x02f9
        L_0x02ad:
            r0.o0OoOo0()
            r1 = 32
            r1 = r1 & r8
            if (r1 == 0) goto L_0x02b9
            r1 = -458753(0xfffffffffff8ffff, float:NaN)
            r3 = r3 & r1
        L_0x02b9:
            r1 = r8 & 4096(0x1000, float:5.74E-42)
            if (r1 == 0) goto L_0x02bf
            r11 = r11 & -897(0xfffffffffffffc7f, float:NaN)
        L_0x02bf:
            r1 = 8192(0x2000, float:1.14794E-41)
            r1 = r1 & r8
            if (r1 == 0) goto L_0x02c6
            r11 = r11 & -7169(0xffffffffffffe3ff, float:NaN)
        L_0x02c6:
            r1 = r8 & r29
            if (r1 == 0) goto L_0x02ce
            r1 = -29360129(0xfffffffffe3fffff, float:-6.380294E37)
            r11 = r11 & r1
        L_0x02ce:
            r1 = r8 & r20
            if (r1 == 0) goto L_0x02d6
            r1 = -234881025(0xfffffffff1ffffff, float:-2.535301E30)
            r11 = r11 & r1
        L_0x02d6:
            r12 = r46
            r20 = r47
            r22 = r49
            r21 = r50
            r23 = r51
            r24 = r52
            r7 = r53
            r25 = r54
            r26 = r55
            r27 = r56
            r28 = r57
            r29 = r58
            r30 = r59
            r6 = r60
            r1 = r61
            r19 = r13
        L_0x02f6:
            r9 = r14
            goto L_0x0400
        L_0x02f9:
            if (r18 == 0) goto L_0x02fe
            oOOO0O0O.o000000o.OyIbF7L6XB r9 = oOOO0O0O.o000000o.OyIbF7L6XB.o0000OO0
            goto L_0x02ff
        L_0x02fe:
            r9 = r13
        L_0x02ff:
            if (r22 == 0) goto L_0x0303
            r13 = 1
            goto L_0x0305
        L_0x0303:
            r13 = r46
        L_0x0305:
            if (r24 == 0) goto L_0x030c
            r16 = 0
        L_0x0309:
            r18 = 32
            goto L_0x030f
        L_0x030c:
            r16 = r47
            goto L_0x0309
        L_0x030f:
            r18 = r8 & 32
            if (r18 == 0) goto L_0x0322
            oOOO0O0O.o00oO0o.OoooOo0 r14 = androidx.compose.material.C0341Ooooo00.DxDJysLV5r()
            java.lang.Object r14 = r0.OooOOOO(r14)
            oOOO0O0O.o0000o0O.OooOOO r14 = (oOOO0O0O.o0000o0O.OooOOO) r14
            r18 = -458753(0xfffffffffff8ffff, float:NaN)
            r3 = r3 & r18
        L_0x0322:
            r18 = 0
            if (r30 == 0) goto L_0x0329
            r22 = r18
            goto L_0x032b
        L_0x0329:
            r22 = r49
        L_0x032b:
            if (r2 == 0) goto L_0x0330
            r2 = r18
            goto L_0x0332
        L_0x0330:
            r2 = r50
        L_0x0332:
            if (r4 == 0) goto L_0x0337
            r4 = r18
            goto L_0x0339
        L_0x0337:
            r4 = r51
        L_0x0339:
            if (r1 == 0) goto L_0x033c
            goto L_0x033e
        L_0x033c:
            r18 = r52
        L_0x033e:
            if (r6 == 0) goto L_0x0342
            r1 = 0
            goto L_0x0344
        L_0x0342:
            r1 = r53
        L_0x0344:
            if (r7 == 0) goto L_0x034b
            oOOO0O0O.o0000oo0.OooOOo r6 = oOOO0O0O.o0000oo0.C1387OooOOo0.HISPj7KHQ7()
            goto L_0x034d
        L_0x034b:
            r6 = r54
        L_0x034d:
            r7 = r8 & 4096(0x1000, float:5.74E-42)
            if (r7 == 0) goto L_0x035a
            oOOO0O0O.o00O0O.R7N8DF4OVS r7 = oOOO0O0O.o00O0O.R7N8DF4OVS.Default
            r11 = r11 & -897(0xfffffffffffffc7f, float:NaN)
        L_0x0357:
            r5 = 8192(0x2000, float:1.14794E-41)
            goto L_0x035d
        L_0x035a:
            r7 = r55
            goto L_0x0357
        L_0x035d:
            r5 = r5 & r8
            if (r5 == 0) goto L_0x0367
            oOOO0O0O.o00O0O.BsUTWEAMAI r5 = oOOO0O0O.o00O0O.BsUTWEAMAI.Default
            r11 = r11 & -7169(0xffffffffffffe3ff, float:NaN)
            goto L_0x0369
        L_0x0367:
            r5 = r56
        L_0x0369:
            if (r12 == 0) goto L_0x036d
            r12 = 0
            goto L_0x036f
        L_0x036d:
            r12 = r57
        L_0x036f:
            if (r17 == 0) goto L_0x0375
            r17 = 2147483647(0x7fffffff, float:NaN)
            goto L_0x0377
        L_0x0375:
            r17 = r58
        L_0x0377:
            r45 = r1
            if (r19 == 0) goto L_0x0398
            r1 = -492369756(0xffffffffe2a708a4, float:-1.5406144E21)
            r0.o0ooOO0(r1)
            java.lang.Object r1 = r0.OooooOo()
            r46 = r2
            java.lang.Object r2 = oOOO0O0O.o00oO0o.C3058R7N8DF4OVS.HISPj7KHQ7()
            if (r1 != r2) goto L_0x0391
            oOOO0O0O.OooooOO.OooO0Oo r1 = oOOO0O0O.OoooOoo.C0810OooO0o.OooOOOo(r0)
        L_0x0391:
            r2 = 0
            r0.OooOo(r2)
            oOOO0O0O.OooooOO.OooO0OO r1 = (oOOO0O0O.OooooOO.C0933OooO0OO) r1
            goto L_0x039c
        L_0x0398:
            r46 = r2
            r1 = r59
        L_0x039c:
            r2 = r8 & r29
            if (r2 == 0) goto L_0x03b4
            oOOO0O0O.o00oO0o.OoooOo0 r2 = androidx.compose.material.C0324Oooo00o.HISPj7KHQ7()
            java.lang.Object r2 = r0.OooOOOO(r2)
            oOOO0O0O.o00Ooo.OoooOoO r2 = (oOOO0O0O.o00Ooo.C2592OoooOoO) r2
            oOOO0O0O.ooOO.HISPj7KHQ7 r2 = r2.eyd3OXAZgV()
            r19 = -29360129(0xfffffffffe3fffff, float:-6.380294E37)
            r11 = r11 & r19
            goto L_0x03b6
        L_0x03b4:
            r2 = r60
        L_0x03b6:
            r19 = r8 & r20
            if (r19 == 0) goto L_0x03e3
            androidx.compose.material.o000oOoO r19 = androidx.compose.material.o000oOoO.HISPj7KHQ7
            oOOO0O0O.o00Ooo.OooOo0O r19 = androidx.compose.material.o000oOoO.cWbN6pumKk(r0)
            r20 = -234881025(0xfffffffff1ffffff, float:-2.535301E30)
            r11 = r11 & r20
            r21 = r46
            r30 = r1
            r23 = r4
            r27 = r5
            r25 = r6
            r26 = r7
            r28 = r12
            r12 = r13
            r20 = r16
            r29 = r17
            r24 = r18
            r1 = r19
            r7 = r45
            r6 = r2
            r19 = r9
            goto L_0x02f6
        L_0x03e3:
            r21 = r46
            r30 = r1
            r23 = r4
            r27 = r5
            r25 = r6
            r26 = r7
            r19 = r9
            r28 = r12
            r12 = r13
            r9 = r14
            r20 = r16
            r29 = r17
            r24 = r18
            r7 = r45
            r1 = r61
            r6 = r2
        L_0x0400:
            r0.OooOoO0()
            r2 = 1961394975(0x74e8831f, float:1.4737211E32)
            r0.o0ooOO0(r2)
            long r4 = r9.DxDJysLV5r()
            long r13 = oOOO0O0O.o00000Oo.OooOO0O.Unspecified
            int r2 = (r4 > r13 ? 1 : (r4 == r13 ? 0 : -1))
            if (r2 == 0) goto L_0x0417
        L_0x0415:
            r2 = 0
            goto L_0x0429
        L_0x0417:
            r2 = r1
            oOOO0O0O.o00Ooo.OooOo0O r2 = (oOOO0O0O.o00Ooo.C2564OooOo0O) r2
            oOOO0O0O.o00oO0o.Oooo0oO r2 = r2.cWbN6pumKk(r12, r0)
            java.lang.Object r2 = r2.getValue()
            oOOO0O0O.o00000Oo.OooOO0O r2 = (oOOO0O0O.o00000Oo.OooOO0O) r2
            long r4 = r2.OooO0oo()
            goto L_0x0415
        L_0x0429:
            r0.OooOo(r2)
            oOOO0O0O.o0000o0O.OooOOO r2 = new oOOO0O0O.o0000o0O.OooOOO
            r13 = 0
            r16 = 0
            r32 = 0
            r14 = 0
            r18 = 0
            r35 = 0
            r38 = 0
            r36 = 0
            r40 = 262142(0x3fffe, float:3.67339E-40)
            r45 = r2
            r46 = r4
            r48 = r32
            r50 = r14
            r51 = r18
            r52 = r35
            r53 = r38
            r55 = r36
            r56 = r13
            r57 = r16
            r59 = r40
            r45.<init>(r46, r48, r50, r51, r52, r53, r55, r56, r57, r59)
            oOOO0O0O.o0000o0O.OooOOO r5 = r9.OooOOO0(r2)
            if (r22 == 0) goto L_0x0476
            float r2 = OutlinedTextFieldTopPadding
            r4 = 0
            r13 = 0
            r14 = 0
            r16 = 13
            r47 = r19
            r48 = r14
            r49 = r2
            r50 = r4
            r51 = r13
            r52 = r16
            oOOO0O0O.o000000o.OooO0O0 r2 = oOOO0O0O.oO0oOoO0.C8368OooOo0o.OoooO00(r47, r48, r49, r50, r51, r52)
            goto L_0x0478
        L_0x0476:
            r2 = r19
        L_0x0478:
            r4 = r1
            oOOO0O0O.o00Ooo.OooOo0O r4 = (oOOO0O0O.o00Ooo.C2564OooOo0O) r4
            oOOO0O0O.o00oO0o.Oooo0oO r1 = r4.HISPj7KHQ7(r0)
            java.lang.Object r1 = r1.getValue()
            oOOO0O0O.o00000Oo.OooOO0O r1 = (oOOO0O0O.o00000Oo.OooOO0O) r1
            long r13 = r1.OooO0oo()
            oOOO0O0O.o000000o.OooO0O0 r1 = oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62.OooO0OO(r2, r13, r6)
            androidx.compose.material.o000oOoO r2 = androidx.compose.material.o000oOoO.HISPj7KHQ7
            float r2 = androidx.compose.material.o000oOoO.BsUTWEAMAI()
            float r13 = androidx.compose.material.o000oOoO.DxDJysLV5r()
            oOOO0O0O.o000000o.OooO0O0 r2 = androidx.compose.foundation.layout.OooO.Wja3o2vx62(r1, r2, r13)
            oOOO0O0O.o00000Oo.Oooo0oO r1 = new oOOO0O0O.o00000Oo.Oooo0oO
            r13 = r1
            oOOO0O0O.o00oO0o.Oooo0oO r14 = r4.Wja3o2vx62(r7, r0)
            java.lang.Object r14 = r14.getValue()
            oOOO0O0O.o00000Oo.OooOO0O r14 = (oOOO0O0O.o00000Oo.OooOO0O) r14
            r60 = r9
            long r8 = r14.OooO0oo()
            r1.<init>(r8)
            androidx.compose.material.OutlinedTextFieldKt$OutlinedTextField$2 r1 = new androidx.compose.material.OutlinedTextFieldKt$OutlinedTextField$2
            r45 = r1
            r46 = r43
            r47 = r12
            r48 = r28
            r49 = r25
            r50 = r30
            r51 = r7
            r52 = r22
            r53 = r21
            r54 = r23
            r55 = r24
            r56 = r4
            r57 = r3
            r58 = r11
            r59 = r6
            r45.<init>(r46, r47, r48, r49, r50, r51, r52, r53, r54, r55, r56, r57, r58, r59)
            r8 = 986454116(0x3acc1864, float:0.0015571234)
            androidx.compose.runtime.internal.HISPj7KHQ7 r14 = oOOO0O0O.o0O0O00.HISPj7KHQ7.Wja3o2vx62(r0, r8, r1)
            r1 = 64638(0xfc7e, float:9.0577E-41)
            r1 = r1 & r3
            int r3 = r11 << 12
            r8 = r3 & r31
            r1 = r1 | r8
            r8 = r3 & r34
            r1 = r1 | r8
            r8 = r3 & r37
            r1 = r1 | r8
            r8 = 1879048192(0x70000000, float:1.58456325E29)
            r3 = r3 & r8
            r16 = r1 | r3
            int r1 = r11 >> 3
            r1 = r1 & 14
            r1 = r1 | 24576(0x6000, float:3.4438E-41)
            int r3 = r11 >> 12
            r3 = r3 & 896(0x380, float:1.256E-42)
            r17 = r1 | r3
            r18 = 2048(0x800, float:2.87E-42)
            r11 = 0
            r31 = r0
            r0 = r43
            r1 = r44
            r3 = r12
            r32 = r4
            r4 = r20
            r33 = r6
            r6 = r26
            r34 = r7
            r7 = r27
            r8 = r28
            r35 = r60
            r9 = r29
            r10 = r25
            r36 = r12
            r12 = r30
            r15 = r31
            androidx.compose.foundation.text.Wja3o2vx62.DxDJysLV5r(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18)
            r3 = r19
            r5 = r20
            r8 = r21
            r7 = r22
            r9 = r23
            r10 = r24
            r12 = r25
            r13 = r26
            r14 = r27
            r15 = r28
            r16 = r29
            r17 = r30
            r19 = r32
            r18 = r33
            r11 = r34
            r6 = r35
            r4 = r36
        L_0x0544:
            androidx.compose.runtime.OooO0Oo r2 = r31.OooOoo0()
            if (r2 != 0) goto L_0x054b
            goto L_0x0566
        L_0x054b:
            androidx.compose.material.OutlinedTextFieldKt$OutlinedTextField$3 r1 = new androidx.compose.material.OutlinedTextFieldKt$OutlinedTextField$3
            r0 = r1
            r41 = r1
            r1 = r43
            r42 = r2
            r2 = r44
            r20 = r63
            r21 = r64
            r22 = r65
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22)
            r1 = r41
            r0 = r42
            r0.OooOoO0(r1)
        L_0x0566:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material.C0317OooOoOO.Wja3o2vx62(java.lang.String, kotlin.jvm.functions.Function1, oOOO0O0O.o000000o.OooO0O0, boolean, boolean, oOOO0O0O.o0000o0O.OooOOO, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, boolean, oOOO0O0O.o0000oo0.OooOOo, oOOO0O0O.o00O0O.R7N8DF4OVS, oOOO0O0O.o00O0O.BsUTWEAMAI, boolean, int, oOOO0O0O.OooooOO.OooO0OO, oOOO0O0O.o00000Oo.Oooo0o, oOOO0O0O.o00Ooo.o00O0O, oOOO0O0O.o00oO0o.cWbN6pumKk, int, int, int):void");
    }

    public static final void eyd3OXAZgV(OooO0O0 oooO0O0, Function2 function2, Function3 function3, Function2 function22, Function2 function23, Function2 function24, boolean z, float f, Function1 function1, Function2 function25, C0971OooOoO oooOoO, C3061cWbN6pumKk cwbn6pumkk, int i, int i2) {
        int i3;
        int i4;
        boolean z2;
        boolean z3;
        boolean z4;
        OooO0O0 oooO0O02 = oooO0O0;
        Function2 function26 = function2;
        Function3 function32 = function3;
        Function2 function27 = function22;
        Function2 function28 = function23;
        Function2 function29 = function24;
        boolean z5 = z;
        float f2 = f;
        Function1 function12 = function1;
        Function2 function210 = function25;
        C0971OooOoO oooOoO2 = oooOoO;
        int i5 = i;
        C8255OooO0o0.OooOOO0(oooO0O02, "modifier");
        C8255OooO0o0.OooOOO0(function26, "textField");
        C8255OooO0o0.OooOOO0(function12, "onLabelMeasured");
        C8255OooO0o0.OooOOO0(function210, "border");
        C8255OooO0o0.OooOOO0(oooOoO2, "paddingValues");
        DxDJysLV5r dxDJysLV5r = (DxDJysLV5r) cwbn6pumkk;
        dxDJysLV5r.o0ooOOo(-2049536174);
        if ((i5 & 14) == 0) {
            i3 = (dxDJysLV5r.OooO0oO(oooO0O02) ? 4 : 2) | i5;
        } else {
            i3 = i5;
        }
        if ((i5 & 112) == 0) {
            i3 |= dxDJysLV5r.OooO0oO(function26) ? 32 : 16;
        }
        if ((i5 & 896) == 0) {
            i3 |= dxDJysLV5r.OooO0oO(function32) ? 256 : 128;
        }
        if ((i5 & 7168) == 0) {
            i3 |= dxDJysLV5r.OooO0oO(function27) ? 2048 : 1024;
        }
        if ((57344 & i5) == 0) {
            i3 |= dxDJysLV5r.OooO0oO(function28) ? 16384 : 8192;
        }
        if ((458752 & i5) == 0) {
            i3 |= dxDJysLV5r.OooO0oO(function29) ? 131072 : 65536;
        }
        if ((3670016 & i5) == 0) {
            i3 |= dxDJysLV5r.OooO0oo(z5) ? 1048576 : PDFWidget.PDF_CH_FIELD_IS_SORT;
        }
        if ((29360128 & i5) == 0) {
            i3 |= dxDJysLV5r.OooO0Oo(f2) ? PdfFormField.FF_DONOTSCROLL : PdfFormField.FF_DONOTSPELLCHECK;
        }
        if ((234881024 & i5) == 0) {
            i3 |= dxDJysLV5r.OooO0oO(function12) ? 67108864 : 33554432;
        }
        if ((1879048192 & i5) == 0) {
            i3 |= dxDJysLV5r.OooO0oO(function210) ? 536870912 : 268435456;
        }
        if ((i2 & 14) == 0) {
            i4 = i2 | (dxDJysLV5r.OooO0oO(oooOoO2) ? 4 : 2);
        } else {
            i4 = i2;
        }
        if ((i3 & 1533916891) == 306783378 && (i4 & 11) == 2 && dxDJysLV5r.OoooO0()) {
            dxDJysLV5r.o0OoOo0();
        } else {
            Object[] objArr = {function12, Boolean.valueOf(z), Float.valueOf(f), oooOoO2};
            dxDJysLV5r.o0ooOO0(-568225417);
            int i6 = 0;
            boolean z6 = false;
            for (int i7 = 4; i6 < i7; i7 = 4) {
                z6 |= dxDJysLV5r.OooO0oO(objArr[i6]);
                i6++;
            }
            Object OooooOo = dxDJysLV5r.OooooOo();
            if (z6 || OooooOo == C3058R7N8DF4OVS.HISPj7KHQ7()) {
                OooooOo = new C0319OooOoo0(function12, z5, f2, oooOoO2);
                dxDJysLV5r.o000000(OooooOo);
            }
            dxDJysLV5r.OooOo(false);
            C0319OooOoo0 oooOoo0 = (C0319OooOoo0) OooooOo;
            LayoutDirection layoutDirection = (LayoutDirection) dxDJysLV5r.OooOOOO(androidx.compose.ui.platform.OooO0O0.OooO00o());
            C1491Wja3o2vx62 wja3o2vx62 = (C1491Wja3o2vx62) C2371HISPj7KHQ7.R7N8DF4OVS(dxDJysLV5r, -1323940314);
            LayoutDirection layoutDirection2 = (LayoutDirection) dxDJysLV5r.OooOOOO(androidx.compose.ui.platform.OooO0O0.OooO00o());
            o00O0O o00o0o = (o00O0O) dxDJysLV5r.OooOOOO(androidx.compose.ui.platform.OooO0O0.OooO0o0());
            C1197HISPj7KHQ7.cWbN6pumKk.getClass();
            Function0 HISPj7KHQ72 = HISPj7KHQ7.HISPj7KHQ7();
            androidx.compose.runtime.internal.HISPj7KHQ7 eyd3OXAZgV = androidx.compose.ui.layout.DxDJysLV5r.eyd3OXAZgV(oooO0O0);
            if (dxDJysLV5r.Oooo00O() instanceof C2996DxDJysLV5r) {
                dxDJysLV5r.o0OOO0o();
                if (dxDJysLV5r.Oooo()) {
                    dxDJysLV5r.OooOOOo(HISPj7KHQ72);
                } else {
                    dxDJysLV5r.o00000();
                }
                dxDJysLV5r.OooOOoo();
                BsUTWEAMAI.OooO00o(oooOoo0, HISPj7KHQ7.DxDJysLV5r(), dxDJysLV5r);
                BsUTWEAMAI.OooO00o(wja3o2vx62, HISPj7KHQ7.Wja3o2vx62(), dxDJysLV5r);
                BsUTWEAMAI.OooO00o(layoutDirection2, HISPj7KHQ7.eyd3OXAZgV(), dxDJysLV5r);
                BsUTWEAMAI.OooO00o(o00o0o, HISPj7KHQ7.R7N8DF4OVS(), dxDJysLV5r);
                dxDJysLV5r.OooOo0o();
                C2371HISPj7KHQ7.OooOOOo(0, eyd3OXAZgV, new o0OoOo0(dxDJysLV5r), dxDJysLV5r, 2058660585);
                dxDJysLV5r.o0ooOO0(118153609);
                function210.invoke(dxDJysLV5r, Integer.valueOf((i3 >> 27) & 14));
                dxDJysLV5r.o0ooOO0(1169914108);
                OyIbF7L6XB oyIbF7L6XB = OyIbF7L6XB.o0000OO0;
                if (function28 != null) {
                    OooO0O0 OoooO0O = C9591OooOO0o.OooOoO(oyIbF7L6XB, "Leading").OoooO0O(C0336OoooOOO.DxDJysLV5r());
                    oOOO0O0O.o000000o.DxDJysLV5r BsUTWEAMAI = C1079HISPj7KHQ7.BsUTWEAMAI();
                    dxDJysLV5r.o0ooOO0(733328855);
                    OooOOO0 eyd3OXAZgV2 = androidx.compose.foundation.layout.BsUTWEAMAI.eyd3OXAZgV(BsUTWEAMAI, false, dxDJysLV5r);
                    dxDJysLV5r.o0ooOO0(-1323940314);
                    C1491Wja3o2vx62 wja3o2vx622 = (C1491Wja3o2vx62) dxDJysLV5r.OooOOOO(androidx.compose.ui.platform.OooO0O0.BsUTWEAMAI());
                    LayoutDirection layoutDirection3 = (LayoutDirection) dxDJysLV5r.OooOOOO(androidx.compose.ui.platform.OooO0O0.OooO00o());
                    o00O0O o00o0o2 = (o00O0O) dxDJysLV5r.OooOOOO(androidx.compose.ui.platform.OooO0O0.OooO0o0());
                    Function0 HISPj7KHQ73 = HISPj7KHQ7.HISPj7KHQ7();
                    androidx.compose.runtime.internal.HISPj7KHQ7 eyd3OXAZgV3 = androidx.compose.ui.layout.DxDJysLV5r.eyd3OXAZgV(OoooO0O);
                    if (dxDJysLV5r.Oooo00O() instanceof C2996DxDJysLV5r) {
                        dxDJysLV5r.o0OOO0o();
                        if (dxDJysLV5r.Oooo()) {
                            dxDJysLV5r.OooOOOo(HISPj7KHQ73);
                        } else {
                            dxDJysLV5r.o00000();
                        }
                        BsUTWEAMAI.OooO00o(layoutDirection3, C2371HISPj7KHQ7.OooOOO(dxDJysLV5r, dxDJysLV5r, eyd3OXAZgV2, dxDJysLV5r, wja3o2vx622), dxDJysLV5r);
                        BsUTWEAMAI.OooO00o(o00o0o2, HISPj7KHQ7.R7N8DF4OVS(), dxDJysLV5r);
                        dxDJysLV5r.OooOo0o();
                        z2 = false;
                        C2371HISPj7KHQ7.OooOOOo(0, eyd3OXAZgV3, new o0OoOo0(dxDJysLV5r), dxDJysLV5r, 2058660585);
                        dxDJysLV5r.o0ooOO0(-2137368960);
                        dxDJysLV5r.o0ooOO0(1691709354);
                        oOOO0O0O.o000ooo0.OooOOO0.OooOO0o((i3 >> 12) & 14, function28, dxDJysLV5r, false, false);
                        C2371HISPj7KHQ7.OooOOoo(dxDJysLV5r, false, true, false, false);
                    } else {
                        eyd3OXAZgV.OooOO0();
                        throw null;
                    }
                } else {
                    z2 = false;
                }
                dxDJysLV5r.OooOo(z2);
                dxDJysLV5r.o0ooOO0(1169914393);
                if (function29 != null) {
                    OooO0O0 OoooO0O2 = C9591OooOO0o.OooOoO(oyIbF7L6XB, "Trailing").OoooO0O(C0336OoooOOO.DxDJysLV5r());
                    oOOO0O0O.o000000o.DxDJysLV5r BsUTWEAMAI2 = C1079HISPj7KHQ7.BsUTWEAMAI();
                    dxDJysLV5r.o0ooOO0(733328855);
                    OooOOO0 eyd3OXAZgV4 = androidx.compose.foundation.layout.BsUTWEAMAI.eyd3OXAZgV(BsUTWEAMAI2, z2, dxDJysLV5r);
                    dxDJysLV5r.o0ooOO0(-1323940314);
                    C1491Wja3o2vx62 wja3o2vx623 = (C1491Wja3o2vx62) dxDJysLV5r.OooOOOO(androidx.compose.ui.platform.OooO0O0.BsUTWEAMAI());
                    LayoutDirection layoutDirection4 = (LayoutDirection) dxDJysLV5r.OooOOOO(androidx.compose.ui.platform.OooO0O0.OooO00o());
                    o00O0O o00o0o3 = (o00O0O) dxDJysLV5r.OooOOOO(androidx.compose.ui.platform.OooO0O0.OooO0o0());
                    Function0 HISPj7KHQ74 = HISPj7KHQ7.HISPj7KHQ7();
                    androidx.compose.runtime.internal.HISPj7KHQ7 eyd3OXAZgV5 = androidx.compose.ui.layout.DxDJysLV5r.eyd3OXAZgV(OoooO0O2);
                    if (dxDJysLV5r.Oooo00O() instanceof C2996DxDJysLV5r) {
                        dxDJysLV5r.o0OOO0o();
                        if (dxDJysLV5r.Oooo()) {
                            dxDJysLV5r.OooOOOo(HISPj7KHQ74);
                        } else {
                            dxDJysLV5r.o00000();
                        }
                        BsUTWEAMAI.OooO00o(layoutDirection4, C2371HISPj7KHQ7.OooOOO(dxDJysLV5r, dxDJysLV5r, eyd3OXAZgV4, dxDJysLV5r, wja3o2vx623), dxDJysLV5r);
                        BsUTWEAMAI.OooO00o(o00o0o3, HISPj7KHQ7.R7N8DF4OVS(), dxDJysLV5r);
                        dxDJysLV5r.OooOo0o();
                        z3 = false;
                        C2371HISPj7KHQ7.OooOOOo(0, eyd3OXAZgV5, new o0OoOo0(dxDJysLV5r), dxDJysLV5r, 2058660585);
                        dxDJysLV5r.o0ooOO0(-2137368960);
                        dxDJysLV5r.o0ooOO0(-1351586719);
                        oOOO0O0O.o000ooo0.OooOOO0.OooOO0o((i3 >> 15) & 14, function29, dxDJysLV5r, false, false);
                        C2371HISPj7KHQ7.OooOOoo(dxDJysLV5r, false, true, false, false);
                    } else {
                        eyd3OXAZgV.OooOO0();
                        throw null;
                    }
                } else {
                    z3 = z2;
                }
                dxDJysLV5r.OooOo(z3);
                float OooOO0 = C8368OooOo0o.OooOO0(oooOoO2, layoutDirection);
                float OooO = C8368OooOo0o.OooO(oooOoO2, layoutDirection);
                if (function28 != null) {
                    OooOO0 = C6676OooO0o.Oooo0o0(OooOO0 - C0336OoooOOO.eyd3OXAZgV(), z3 ? 1.0f : 0.0f);
                }
                OooO0O0 OoooO00 = C8368OooOo0o.OoooO00(oyIbF7L6XB, OooOO0, 0.0f, function29 != null ? C6676OooO0o.Oooo0o0(OooO - C0336OoooOOO.eyd3OXAZgV(), z3 ? 1.0f : 0.0f) : OooO, 0.0f, 10);
                dxDJysLV5r.o0ooOO0(1169915404);
                if (function32 != null) {
                    function32.invoke(C9591OooOO0o.OooOoO(oyIbF7L6XB, "Hint").OoooO0O(OoooO00), dxDJysLV5r, Integer.valueOf((i3 >> 3) & 112));
                }
                dxDJysLV5r.OooOo(false);
                OooO0O0 OoooO0O3 = C9591OooOO0o.OooOoO(oyIbF7L6XB, "TextField").OoooO0O(OoooO00);
                OooOOO0 OooOOOO = C2371HISPj7KHQ7.OooOOOO(dxDJysLV5r, 733328855, true, dxDJysLV5r, -1323940314);
                C1491Wja3o2vx62 wja3o2vx624 = (C1491Wja3o2vx62) dxDJysLV5r.OooOOOO(androidx.compose.ui.platform.OooO0O0.BsUTWEAMAI());
                LayoutDirection layoutDirection5 = (LayoutDirection) dxDJysLV5r.OooOOOO(androidx.compose.ui.platform.OooO0O0.OooO00o());
                o00O0O o00o0o4 = (o00O0O) dxDJysLV5r.OooOOOO(androidx.compose.ui.platform.OooO0O0.OooO0o0());
                Function0 HISPj7KHQ75 = HISPj7KHQ7.HISPj7KHQ7();
                androidx.compose.runtime.internal.HISPj7KHQ7 eyd3OXAZgV6 = androidx.compose.ui.layout.DxDJysLV5r.eyd3OXAZgV(OoooO0O3);
                if (dxDJysLV5r.Oooo00O() instanceof C2996DxDJysLV5r) {
                    dxDJysLV5r.o0OOO0o();
                    if (dxDJysLV5r.Oooo()) {
                        dxDJysLV5r.OooOOOo(HISPj7KHQ75);
                    } else {
                        dxDJysLV5r.o00000();
                    }
                    BsUTWEAMAI.OooO00o(layoutDirection5, C2371HISPj7KHQ7.OooOOO(dxDJysLV5r, dxDJysLV5r, OooOOOO, dxDJysLV5r, wja3o2vx624), dxDJysLV5r);
                    BsUTWEAMAI.OooO00o(o00o0o4, HISPj7KHQ7.R7N8DF4OVS(), dxDJysLV5r);
                    dxDJysLV5r.OooOo0o();
                    boolean z7 = false;
                    C2371HISPj7KHQ7.OooOOOo(0, eyd3OXAZgV6, new o0OoOo0(dxDJysLV5r), dxDJysLV5r, 2058660585);
                    dxDJysLV5r.o0ooOO0(-2137368960);
                    dxDJysLV5r.o0ooOO0(-1205597937);
                    oOOO0O0O.o000ooo0.OooOOO0.OooOO0o((i3 >> 3) & 14, function26, dxDJysLV5r, false, false);
                    C2371HISPj7KHQ7.OooOOoo(dxDJysLV5r, false, true, false, false);
                    Function2 function211 = function22;
                    if (function211 != null) {
                        OooO0O0 OooOoO = C9591OooOO0o.OooOoO(oyIbF7L6XB, "Label");
                        OooOOO0 OooOOOO2 = C2371HISPj7KHQ7.OooOOOO(dxDJysLV5r, 733328855, false, dxDJysLV5r, -1323940314);
                        C1491Wja3o2vx62 wja3o2vx625 = (C1491Wja3o2vx62) dxDJysLV5r.OooOOOO(androidx.compose.ui.platform.OooO0O0.BsUTWEAMAI());
                        LayoutDirection layoutDirection6 = (LayoutDirection) dxDJysLV5r.OooOOOO(androidx.compose.ui.platform.OooO0O0.OooO00o());
                        o00O0O o00o0o5 = (o00O0O) dxDJysLV5r.OooOOOO(androidx.compose.ui.platform.OooO0O0.OooO0o0());
                        Function0 HISPj7KHQ76 = HISPj7KHQ7.HISPj7KHQ7();
                        androidx.compose.runtime.internal.HISPj7KHQ7 eyd3OXAZgV7 = androidx.compose.ui.layout.DxDJysLV5r.eyd3OXAZgV(OooOoO);
                        if (dxDJysLV5r.Oooo00O() instanceof C2996DxDJysLV5r) {
                            dxDJysLV5r.o0OOO0o();
                            if (dxDJysLV5r.Oooo()) {
                                dxDJysLV5r.OooOOOo(HISPj7KHQ76);
                            } else {
                                dxDJysLV5r.o00000();
                            }
                            BsUTWEAMAI.OooO00o(layoutDirection6, C2371HISPj7KHQ7.OooOOO(dxDJysLV5r, dxDJysLV5r, OooOOOO2, dxDJysLV5r, wja3o2vx625), dxDJysLV5r);
                            BsUTWEAMAI.OooO00o(o00o0o5, HISPj7KHQ7.R7N8DF4OVS(), dxDJysLV5r);
                            dxDJysLV5r.OooOo0o();
                            z7 = false;
                            C2371HISPj7KHQ7.OooOOOo(0, eyd3OXAZgV7, new o0OoOo0(dxDJysLV5r), dxDJysLV5r, 2058660585);
                            dxDJysLV5r.o0ooOO0(-2137368960);
                            dxDJysLV5r.o0ooOO0(-55131805);
                            oOOO0O0O.o000ooo0.OooOOO0.OooOO0o((i3 >> 9) & 14, function211, dxDJysLV5r, false, false);
                            z4 = true;
                            C2371HISPj7KHQ7.OooOOoo(dxDJysLV5r, false, true, false, false);
                        } else {
                            eyd3OXAZgV.OooOO0();
                            throw null;
                        }
                    } else {
                        z4 = true;
                    }
                    C2371HISPj7KHQ7.OooOOoo(dxDJysLV5r, z7, z7, z4, z7);
                } else {
                    eyd3OXAZgV.OooOO0();
                    throw null;
                }
            } else {
                eyd3OXAZgV.OooOO0();
                throw null;
            }
        }
        C0346OooO0Oo OooOoo0 = dxDJysLV5r.OooOoo0();
        if (OooOoo0 != null) {
            OooOoo0.OooOoO0(new OutlinedTextFieldKt$OutlinedTextFieldLayout$2(oooO0O0, function2, function3, function22, function23, function24, z, f, function1, function25, oooOoO, i, i2));
        }
    }
}
