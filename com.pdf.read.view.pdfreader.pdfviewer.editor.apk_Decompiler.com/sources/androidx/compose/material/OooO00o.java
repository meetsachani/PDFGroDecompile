package androidx.compose.material;

import androidx.compose.runtime.C0346OooO0Oo;
import androidx.compose.runtime.DxDJysLV5r;
import com.artifex.mupdf.fitz.PDFWidget;
import com.itextpdf.text.pdf.PdfFormField;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import oOOO0O0O.o000000o.OooO0O0;
import oOOO0O0O.o000Ooo.C1482DxDJysLV5r;
import oOOO0O0O.o00Ooo.C2543OooO00o;
import oOOO0O0O.o00Ooo.C2576Oooo00O;
import oOOO0O0O.o00oO0o.C3058R7N8DF4OVS;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;
import oOOO0O0O.o00oO0o.o00000O;

public abstract class OooO00o {
    /* access modifiers changed from: private */
    public static final float FabSpacing = ((float) 16);
    public static final /* synthetic */ int HISPj7KHQ7 = 0;

    public static final void HISPj7KHQ7(Function2 function2, Function3 function3, Function3 function32, Function2 function22, Function2 function23, float f, int i, o00000O o00000o, C2543OooO00o oooO00o, C3061cWbN6pumKk cwbn6pumkk, int i2) {
        int i3;
        boolean z;
        float f2 = f;
        int i4 = i;
        int i5 = i2;
        DxDJysLV5r dxDJysLV5r = (DxDJysLV5r) cwbn6pumkk;
        dxDJysLV5r.o0ooOOo(499725572);
        Function2 function24 = function2;
        if ((i5 & 14) == 0) {
            i3 = (dxDJysLV5r.OooO0oO(function24) ? 4 : 2) | i5;
        } else {
            i3 = i5;
        }
        Function3 function33 = function3;
        if ((i5 & 112) == 0) {
            i3 |= dxDJysLV5r.OooO0oO(function33) ? 32 : 16;
        }
        Function3 function34 = function32;
        if ((i5 & 896) == 0) {
            i3 |= dxDJysLV5r.OooO0oO(function34) ? 256 : 128;
        }
        Function2 function25 = function22;
        if ((i5 & 7168) == 0) {
            i3 |= dxDJysLV5r.OooO0oO(function25) ? 2048 : 1024;
        }
        Function2 function26 = function23;
        if ((57344 & i5) == 0) {
            i3 |= dxDJysLV5r.OooO0oO(function26) ? 16384 : 8192;
        }
        if ((458752 & i5) == 0) {
            i3 |= dxDJysLV5r.OooO0Oo(f2) ? 131072 : 65536;
        }
        if ((3670016 & i5) == 0) {
            i3 |= dxDJysLV5r.OooO0o0(i4) ? 1048576 : PDFWidget.PDF_CH_FIELD_IS_SORT;
        }
        o00000O o00000o2 = o00000o;
        if ((29360128 & i5) == 0) {
            i3 |= dxDJysLV5r.OooO0oO(o00000o2) ? PdfFormField.FF_DONOTSCROLL : PdfFormField.FF_DONOTSPELLCHECK;
        }
        C2543OooO00o oooO00o2 = oooO00o;
        if ((234881024 & i5) == 0) {
            i3 |= dxDJysLV5r.OooO0oO(oooO00o2) ? 67108864 : 33554432;
        }
        int i6 = i3;
        if ((i6 & 191739611) != 38347922 || !dxDJysLV5r.OoooO0()) {
            Object[] objArr = {function32, o00000o, function2, function3, new C1482DxDJysLV5r(f2), function22, new C2576Oooo00O(i4), function23, oooO00o};
            dxDJysLV5r.o0ooOO0(-568225417);
            boolean z2 = false;
            for (int i7 = 0; i7 < 9; i7++) {
                z2 |= dxDJysLV5r.OooO0oO(objArr[i7]);
            }
            Object OooooOo = dxDJysLV5r.OooooOo();
            if (z2 || OooooOo == C3058R7N8DF4OVS.HISPj7KHQ7()) {
                BottomSheetScaffoldKt$BottomSheetScaffoldLayout$1$1 bottomSheetScaffoldKt$BottomSheetScaffoldLayout$1$1 = r0;
                z = false;
                BottomSheetScaffoldKt$BottomSheetScaffoldLayout$1$1 bottomSheetScaffoldKt$BottomSheetScaffoldLayout$1$12 = new BottomSheetScaffoldKt$BottomSheetScaffoldLayout$1$1(o00000o, function2, function22, i, f, function23, oooO00o, function32, i6, function3);
                dxDJysLV5r.o000000(bottomSheetScaffoldKt$BottomSheetScaffoldLayout$1$1);
                OooooOo = bottomSheetScaffoldKt$BottomSheetScaffoldLayout$1$1;
            } else {
                z = false;
            }
            dxDJysLV5r.OooOo(z);
            androidx.compose.ui.layout.DxDJysLV5r.Wja3o2vx62((OooO0O0) null, (Function2) OooooOo, dxDJysLV5r, z ? 1 : 0, 1);
        } else {
            dxDJysLV5r.o0OoOo0();
        }
        C0346OooO0Oo OooOoo0 = dxDJysLV5r.OooOoo0();
        if (OooOoo0 != null) {
            OooOoo0.OooOoO0(new BottomSheetScaffoldKt$BottomSheetScaffoldLayout$2(function2, function3, function32, function22, function23, f, i, o00000o, oooO00o, i2));
        }
    }
}
