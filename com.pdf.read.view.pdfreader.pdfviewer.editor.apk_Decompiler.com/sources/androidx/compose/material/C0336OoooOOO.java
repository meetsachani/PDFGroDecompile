package androidx.compose.material;

import androidx.compose.foundation.interaction.HISPj7KHQ7;
import androidx.compose.foundation.layout.OooO;
import androidx.compose.runtime.C0346OooO0Oo;
import androidx.compose.runtime.DxDJysLV5r;
import com.artifex.mupdf.fitz.PDFWidget;
import com.itextpdf.text.pdf.PdfFormField;
import java.util.List;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.OooooOO.C0932OooO0O0;
import oOOO0O0O.OooooOo.C0971OooOoO;
import oOOO0O0O.o000000o.OooO0O0;
import oOOO0O0O.o000000o.OyIbF7L6XB;
import oOOO0O0O.o00000Oo.OooOO0O;
import oOOO0O0O.o0000OO.C1175OooO0o0;
import oOOO0O0O.o0000OO.C1186OooOoO;
import oOOO0O0O.o0000o0O.OooOOO;
import oOOO0O0O.o0000oo0.C1385OooOOOo;
import oOOO0O0O.o0000oo0.C1386OooOOo;
import oOOO0O0O.o00Ooo.C2610o00O0O;
import oOOO0O0O.o00Ooo.C2613o00o0O;
import oOOO0O0O.o00oO0o.C3058R7N8DF4OVS;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7;

/* renamed from: androidx.compose.material.OoooOOO  reason: case insensitive filesystem */
public abstract class C0336OoooOOO {
    private static final float HorizontalIconPadding = ((float) 12);
    private static final OooO0O0 IconDefaultSizeModifier;
    private static final int PlaceholderAnimationDelayOrDuration = 67;
    private static final int PlaceholderAnimationDuration = 83;
    private static final float TextFieldPadding = ((float) 16);
    private static final long ZeroConstraints = C8275HISPj7KHQ7.HISPj7KHQ7(0, 0, 0, 0);

    static {
        float f = (float) 48;
        IconDefaultSizeModifier = OooO.Wja3o2vx62(OyIbF7L6XB.o0000OO0, f, f);
    }

    public static final Object BsUTWEAMAI(oOOO0O0O.o0000OO.OooO0O0 oooO0O0) {
        C8255OooO0o0.OooOOO0(oooO0O0, "<this>");
        Object Wja3o2vx62 = oooO0O0.Wja3o2vx62();
        C1175OooO0o0 oooO0o0 = Wja3o2vx62 instanceof C1175OooO0o0 ? (C1175OooO0o0) Wja3o2vx62 : null;
        if (oooO0o0 != null) {
            return oooO0o0.R7N8DF4OVS();
        }
        return null;
    }

    public static final OooO0O0 DxDJysLV5r() {
        return IconDefaultSizeModifier;
    }

    public static final void HISPj7KHQ7(TextFieldType textFieldType, String str, Function2 function2, C1386OooOOo oooOOo, Function2 function22, Function2 function23, Function2 function24, Function2 function25, boolean z, boolean z2, boolean z3, C0932OooO0O0 oooO0O0, C0971OooOoO oooOoO, C2610o00O0O o00o0o, Function2 function26, C3061cWbN6pumKk cwbn6pumkk, int i, int i2, int i3) {
        int i4;
        int i5;
        boolean z4;
        Function2 function27;
        DxDJysLV5r dxDJysLV5r;
        boolean z5;
        boolean z6;
        Function2 function28;
        Function2 function29;
        Function2 function210;
        TextFieldType textFieldType2 = textFieldType;
        String str2 = str;
        Function2 function211 = function2;
        C1386OooOOo oooOOo2 = oooOOo;
        Function2 function212 = function22;
        C0932OooO0O0 oooO0O02 = oooO0O0;
        C0971OooOoO oooOoO2 = oooOoO;
        C2610o00O0O o00o0o2 = o00o0o;
        int i6 = i;
        int i7 = i2;
        int i8 = i3;
        C8255OooO0o0.OooOOO0(textFieldType2, "type");
        C8255OooO0o0.OooOOO0(str2, "value");
        C8255OooO0o0.OooOOO0(function211, "innerTextField");
        C8255OooO0o0.OooOOO0(oooOOo2, "visualTransformation");
        C8255OooO0o0.OooOOO0(oooO0O02, "interactionSource");
        C8255OooO0o0.OooOOO0(oooOoO2, "contentPadding");
        C8255OooO0o0.OooOOO0(o00o0o2, "colors");
        DxDJysLV5r dxDJysLV5r2 = (DxDJysLV5r) cwbn6pumkk;
        dxDJysLV5r2.o0ooOOo(-712568069);
        if ((i8 & 1) != 0) {
            i4 = i6 | 6;
        } else if ((i6 & 14) == 0) {
            i4 = (dxDJysLV5r2.OooO0oO(textFieldType2) ? 4 : 2) | i6;
        } else {
            i4 = i6;
        }
        int i9 = 32;
        if ((i8 & 2) != 0) {
            i4 |= 48;
        } else if ((i6 & 112) == 0) {
            i4 |= dxDJysLV5r2.OooO0oO(str2) ? 32 : 16;
        }
        int i10 = 256;
        if ((i8 & 4) != 0) {
            i4 |= 384;
        } else if ((i6 & 896) == 0) {
            i4 |= dxDJysLV5r2.OooO0oO(function211) ? 256 : 128;
        }
        int i11 = 2048;
        if ((i8 & 8) != 0) {
            i4 |= 3072;
        } else if ((i6 & 7168) == 0) {
            i4 |= dxDJysLV5r2.OooO0oO(oooOOo2) ? 2048 : 1024;
        }
        int i12 = 16384;
        if ((i8 & 16) != 0) {
            i4 |= 24576;
        } else if ((i6 & 57344) == 0) {
            i4 |= dxDJysLV5r2.OooO0oO(function212) ? 16384 : 8192;
        }
        int i13 = i8 & 32;
        if (i13 != 0) {
            i4 |= 196608;
            Function2 function213 = function23;
        } else {
            Function2 function214 = function23;
            if ((i6 & 458752) == 0) {
                i4 |= dxDJysLV5r2.OooO0oO(function214) ? 131072 : 65536;
            }
        }
        int i14 = i8 & 64;
        if (i14 != 0) {
            i4 |= 1572864;
            Function2 function215 = function24;
        } else {
            Function2 function216 = function24;
            if ((i6 & 3670016) == 0) {
                i4 |= dxDJysLV5r2.OooO0oO(function216) ? 1048576 : PDFWidget.PDF_CH_FIELD_IS_SORT;
            }
        }
        int i15 = i8 & 128;
        if (i15 != 0) {
            i4 |= 12582912;
            Function2 function217 = function25;
        } else {
            Function2 function218 = function25;
            if ((i6 & 29360128) == 0) {
                i4 |= dxDJysLV5r2.OooO0oO(function218) ? PdfFormField.FF_DONOTSCROLL : PdfFormField.FF_DONOTSPELLCHECK;
            }
        }
        int i16 = i8 & 256;
        if (i16 != 0) {
            i4 |= 100663296;
            boolean z7 = z;
        } else {
            boolean z8 = z;
            if ((i6 & 234881024) == 0) {
                i4 |= dxDJysLV5r2.OooO0oo(z8) ? 67108864 : 33554432;
            }
        }
        int i17 = i8 & 512;
        if (i17 != 0) {
            i4 |= 805306368;
            boolean z9 = z2;
        } else {
            int i18 = i6 & 1879048192;
            boolean z10 = z2;
            if (i18 == 0) {
                i4 |= dxDJysLV5r2.OooO0oo(z10) ? 536870912 : 268435456;
            }
        }
        int i19 = i4;
        int i20 = i8 & 1024;
        if (i20 != 0) {
            i5 = i7 | 6;
            boolean z11 = z3;
        } else {
            boolean z12 = z3;
            if ((i7 & 14) == 0) {
                i5 = i7 | (dxDJysLV5r2.OooO0oo(z12) ? 4 : 2);
            } else {
                i5 = i7;
            }
        }
        if ((i8 & 2048) != 0) {
            i5 |= 48;
        } else if ((i7 & 112) == 0) {
            if (!dxDJysLV5r2.OooO0oO(oooO0O02)) {
                i9 = 16;
            }
            i5 |= i9;
        }
        int i21 = i5;
        if ((i8 & 4096) != 0) {
            i21 |= 384;
        } else if ((i7 & 896) == 0) {
            if (!dxDJysLV5r2.OooO0oO(oooOoO2)) {
                i10 = 128;
            }
            i21 |= i10;
        }
        if ((i8 & 8192) != 0) {
            i21 |= 3072;
        } else if ((i7 & 7168) == 0) {
            if (!dxDJysLV5r2.OooO0oO(o00o0o2)) {
                i11 = 1024;
            }
            i21 |= i11;
        }
        int i22 = i8 & 16384;
        if (i22 != 0) {
            i21 |= 24576;
            Function2 function219 = function26;
        } else {
            Function2 function220 = function26;
            if ((i7 & 57344) == 0) {
                if (!dxDJysLV5r2.OooO0oO(function220)) {
                    i12 = 8192;
                }
                i21 |= i12;
            }
        }
        if ((i19 & 1533916891) == 306783378 && (46811 & i21) == 9362 && dxDJysLV5r2.OoooO0()) {
            dxDJysLV5r2.o0OoOo0();
            function210 = function23;
            function29 = function24;
            function28 = function25;
            z6 = z;
            z5 = z2;
            z4 = z3;
            function27 = function26;
            dxDJysLV5r = dxDJysLV5r2;
        } else {
            Function2 function221 = i13 != 0 ? null : function23;
            Function2 function222 = i14 != 0 ? null : function24;
            Function2 function223 = i15 != 0 ? null : function25;
            boolean z13 = i16 != 0 ? false : z;
            boolean z14 = i17 != 0 ? true : z2;
            z4 = i20 != 0 ? false : z3;
            Function2 function224 = i22 != 0 ? null : function26;
            dxDJysLV5r2.o0ooOO0(511388516);
            boolean OooO0oO = dxDJysLV5r2.OooO0oO(str2) | dxDJysLV5r2.OooO0oO(oooOOo2);
            Object OooooOo = dxDJysLV5r2.OooooOo();
            if (OooO0oO || OooooOo == C3058R7N8DF4OVS.HISPj7KHQ7()) {
                OooooOo = ((com.facebook.OyIbF7L6XB) oooOOo2).Wja3o2vx62(new oOOO0O0O.o0000o0O.DxDJysLV5r(str2, (List) null, 6));
                dxDJysLV5r2.o000000(OooooOo);
            }
            dxDJysLV5r2.OooOo(false);
            String BsUTWEAMAI = ((C1385OooOOOo) OooooOo).Wja3o2vx62().BsUTWEAMAI();
            InputPhase inputPhase = ((Boolean) HISPj7KHQ7.HISPj7KHQ7(oooO0O02, dxDJysLV5r2, (i21 >> 3) & 14).getValue()).booleanValue() ? InputPhase.Focused : BsUTWEAMAI.length() == 0 ? InputPhase.UnfocusedEmpty : InputPhase.UnfocusedNotEmpty;
            DxDJysLV5r dxDJysLV5r3 = dxDJysLV5r2;
            TextFieldImplKt$CommonDecorationBox$labelColor$1 textFieldImplKt$CommonDecorationBox$labelColor$1 = r0;
            TextFieldImplKt$CommonDecorationBox$labelColor$1 textFieldImplKt$CommonDecorationBox$labelColor$12 = new TextFieldImplKt$CommonDecorationBox$labelColor$1(o00o0o, z14, z4, oooO0O0, i19, i21);
            C2613o00o0O o00o0o3 = (C2613o00o0O) dxDJysLV5r3.OooOOOO(C0345OooooOo.Wja3o2vx62());
            OooOOO cWbN6pumKk = o00o0o3.cWbN6pumKk();
            OooOOO DxDJysLV5r = o00o0o3.DxDJysLV5r();
            boolean z15 = (OooOO0O.OooO00o(cWbN6pumKk.DxDJysLV5r(), OooOO0O.Unspecified) && !OooOO0O.OooO00o(DxDJysLV5r.DxDJysLV5r(), OooOO0O.Unspecified)) || (!OooOO0O.OooO00o(cWbN6pumKk.DxDJysLV5r(), OooOO0O.Unspecified) && OooOO0O.OooO00o(DxDJysLV5r.DxDJysLV5r(), OooOO0O.Unspecified));
            C0340OoooOoo ooooOoo = C0340OoooOoo.HISPj7KHQ7;
            dxDJysLV5r3.o0ooOO0(2129141006);
            long DxDJysLV5r2 = ((C2613o00o0O) dxDJysLV5r3.OooOOOO(C0345OooooOo.Wja3o2vx62())).DxDJysLV5r().DxDJysLV5r();
            if (z15 && DxDJysLV5r2 == OooOO0O.Unspecified) {
                DxDJysLV5r2 = ((OooOO0O) textFieldImplKt$CommonDecorationBox$labelColor$1.invoke(inputPhase, dxDJysLV5r3, 0)).OooO0oo();
            }
            long j = DxDJysLV5r2;
            dxDJysLV5r3.OooOo(false);
            long DxDJysLV5r3 = ((C2613o00o0O) dxDJysLV5r3.OooOOOO(C0345OooooOo.Wja3o2vx62())).cWbN6pumKk().DxDJysLV5r();
            if (z15 && DxDJysLV5r3 == OooOO0O.Unspecified) {
                DxDJysLV5r3 = ((OooOO0O) textFieldImplKt$CommonDecorationBox$labelColor$1.invoke(inputPhase, dxDJysLV5r3, 0)).OooO0oo();
            }
            long j2 = DxDJysLV5r3;
            boolean z16 = function212 != null;
            TextFieldImplKt$CommonDecorationBox$3 textFieldImplKt$CommonDecorationBox$3 = r0;
            TextFieldImplKt$CommonDecorationBox$3 textFieldImplKt$CommonDecorationBox$32 = new TextFieldImplKt$CommonDecorationBox$3(function22, function221, BsUTWEAMAI, z4, i21, o00o0o, z14, oooO0O0, i19, function222, function223, textFieldType, function2, z13, oooOoO, z15, function224);
            dxDJysLV5r = dxDJysLV5r3;
            ooooOoo.HISPj7KHQ7(inputPhase, j, j2, textFieldImplKt$CommonDecorationBox$labelColor$1, z16, oOOO0O0O.o0O0O00.HISPj7KHQ7.Wja3o2vx62(dxDJysLV5r, 341865432, textFieldImplKt$CommonDecorationBox$3), dxDJysLV5r, 1769472);
            function210 = function221;
            function29 = function222;
            function28 = function223;
            z6 = z13;
            z5 = z14;
            function27 = function224;
        }
        C0346OooO0Oo OooOoo0 = dxDJysLV5r.OooOoo0();
        if (OooOoo0 != null) {
            TextFieldImplKt$CommonDecorationBox$4 textFieldImplKt$CommonDecorationBox$4 = r0;
            TextFieldImplKt$CommonDecorationBox$4 textFieldImplKt$CommonDecorationBox$42 = new TextFieldImplKt$CommonDecorationBox$4(textFieldType, str, function2, oooOOo, function22, function210, function29, function28, z6, z5, z4, oooO0O0, oooOoO, o00o0o, function27, i, i2, i3);
            OooOoo0.OooOoO0(textFieldImplKt$CommonDecorationBox$4);
        }
    }

    public static final int OyIbF7L6XB(C1186OooOoO oooOoO) {
        if (oooOoO != null) {
            return oooOoO.OooOoOO();
        }
        return 0;
    }

    public static final float R7N8DF4OVS() {
        return TextFieldPadding;
    }

    public static final int SJowARcXwM(C1186OooOoO oooOoO) {
        if (oooOoO != null) {
            return oooOoO.OooO0oO();
        }
        return 0;
    }

    /* JADX WARNING: Removed duplicated region for block: B:24:0x004b  */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x0050  */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x0066  */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x006a  */
    /* JADX WARNING: Removed duplicated region for block: B:48:0x0088  */
    /* JADX WARNING: Removed duplicated region for block: B:49:0x008d  */
    /* JADX WARNING: Removed duplicated region for block: B:64:0x00d8  */
    /* JADX WARNING: Removed duplicated region for block: B:66:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final void Wja3o2vx62(long r15, oOOO0O0O.o0000o0O.OooOOO r17, java.lang.Float r18, kotlin.jvm.functions.Function2 r19, oOOO0O0O.o00oO0o.C3061cWbN6pumKk r20, int r21, int r22) {
        /*
            r6 = r19
            r7 = r21
            java.lang.String r0 = "content"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r6, r0)
            r8 = r20
            androidx.compose.runtime.DxDJysLV5r r8 = (androidx.compose.runtime.DxDJysLV5r) r8
            r0 = -399493340(0xffffffffe8303724, float:-3.3286147E24)
            r8.o0ooOOo(r0)
            r0 = r22 & 1
            if (r0 == 0) goto L_0x001b
            r0 = r7 | 6
            r9 = r15
            goto L_0x002c
        L_0x001b:
            r0 = r7 & 14
            r9 = r15
            if (r0 != 0) goto L_0x002b
            boolean r0 = r8.OooO0o(r9)
            if (r0 == 0) goto L_0x0028
            r0 = 4
            goto L_0x0029
        L_0x0028:
            r0 = 2
        L_0x0029:
            r0 = r0 | r7
            goto L_0x002c
        L_0x002b:
            r0 = r7
        L_0x002c:
            r1 = r22 & 2
            if (r1 == 0) goto L_0x0035
            r0 = r0 | 48
        L_0x0032:
            r2 = r17
            goto L_0x0047
        L_0x0035:
            r2 = r7 & 112(0x70, float:1.57E-43)
            if (r2 != 0) goto L_0x0032
            r2 = r17
            boolean r3 = r8.OooO0oO(r2)
            if (r3 == 0) goto L_0x0044
            r3 = 32
            goto L_0x0046
        L_0x0044:
            r3 = 16
        L_0x0046:
            r0 = r0 | r3
        L_0x0047:
            r3 = r22 & 4
            if (r3 == 0) goto L_0x0050
            r0 = r0 | 384(0x180, float:5.38E-43)
        L_0x004d:
            r4 = r18
            goto L_0x0062
        L_0x0050:
            r4 = r7 & 896(0x380, float:1.256E-42)
            if (r4 != 0) goto L_0x004d
            r4 = r18
            boolean r5 = r8.OooO0oO(r4)
            if (r5 == 0) goto L_0x005f
            r5 = 256(0x100, float:3.59E-43)
            goto L_0x0061
        L_0x005f:
            r5 = 128(0x80, float:1.794E-43)
        L_0x0061:
            r0 = r0 | r5
        L_0x0062:
            r5 = r22 & 8
            if (r5 == 0) goto L_0x006a
            r0 = r0 | 3072(0xc00, float:4.305E-42)
        L_0x0068:
            r11 = r0
            goto L_0x007b
        L_0x006a:
            r5 = r7 & 7168(0x1c00, float:1.0045E-41)
            if (r5 != 0) goto L_0x0068
            boolean r5 = r8.OooO0oO(r6)
            if (r5 == 0) goto L_0x0077
            r5 = 2048(0x800, float:2.87E-42)
            goto L_0x0079
        L_0x0077:
            r5 = 1024(0x400, float:1.435E-42)
        L_0x0079:
            r0 = r0 | r5
            goto L_0x0068
        L_0x007b:
            r0 = r11 & 5851(0x16db, float:8.199E-42)
            r5 = 1170(0x492, float:1.64E-42)
            if (r0 != r5) goto L_0x008d
            boolean r0 = r8.OoooO0()
            if (r0 != 0) goto L_0x0088
            goto L_0x008d
        L_0x0088:
            r8.o0OoOo0()
            r3 = r2
            goto L_0x00d1
        L_0x008d:
            r0 = 0
            if (r1 == 0) goto L_0x0092
            r12 = r0
            goto L_0x0093
        L_0x0092:
            r12 = r2
        L_0x0093:
            if (r3 == 0) goto L_0x0097
            r13 = r0
            goto L_0x0098
        L_0x0097:
            r13 = r4
        L_0x0098:
            androidx.compose.material.TextFieldImplKt$Decoration$colorAndEmphasis$1 r14 = new androidx.compose.material.TextFieldImplKt$Decoration$colorAndEmphasis$1
            r0 = r14
            r1 = r15
            r3 = r13
            r4 = r19
            r5 = r11
            r0.<init>(r1, r3, r4, r5)
            r0 = 494684590(0x1d7c49ae, float:3.3390014E-21)
            androidx.compose.runtime.internal.HISPj7KHQ7 r0 = oOOO0O0O.o0O0O00.HISPj7KHQ7.Wja3o2vx62(r8, r0, r14)
            r1 = 0
            if (r12 == 0) goto L_0x00c0
            r2 = -2009952864(0xffffffff88328da0, float:-5.3731406E-34)
            r8.o0ooOO0(r2)
            int r2 = r11 >> 3
            r2 = r2 & 14
            r2 = r2 | 48
            androidx.compose.material.C0341Ooooo00.HISPj7KHQ7(r12, r0, r8, r2)
        L_0x00bc:
            r8.OooOo(r1)
            goto L_0x00cf
        L_0x00c0:
            r2 = -2009952812(0xffffffff88328dd4, float:-5.3731645E-34)
            r8.o0ooOO0(r2)
            r2 = 6
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r0.invoke(r8, r2)
            goto L_0x00bc
        L_0x00cf:
            r3 = r12
            r4 = r13
        L_0x00d1:
            androidx.compose.runtime.OooO0Oo r8 = r8.OooOoo0()
            if (r8 != 0) goto L_0x00d8
            goto L_0x00e8
        L_0x00d8:
            androidx.compose.material.TextFieldImplKt$Decoration$1 r11 = new androidx.compose.material.TextFieldImplKt$Decoration$1
            r0 = r11
            r1 = r15
            r5 = r19
            r6 = r21
            r7 = r22
            r0.<init>(r1, r3, r4, r5, r6, r7)
            r8.OooOoO0(r11)
        L_0x00e8:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material.C0336OoooOOO.Wja3o2vx62(long, oOOO0O0O.o0000o0O.OooOOO, java.lang.Float, kotlin.jvm.functions.Function2, oOOO0O0O.o00oO0o.cWbN6pumKk, int, int):void");
    }

    public static final long cWbN6pumKk() {
        return ZeroConstraints;
    }

    public static final float eyd3OXAZgV() {
        return HorizontalIconPadding;
    }
}
