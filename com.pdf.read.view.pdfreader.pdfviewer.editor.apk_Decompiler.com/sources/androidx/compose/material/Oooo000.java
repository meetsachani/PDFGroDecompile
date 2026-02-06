package androidx.compose.material;

import androidx.compose.runtime.C0346OooO0Oo;
import androidx.compose.runtime.DxDJysLV5r;
import com.artifex.mupdf.fitz.PDFWidget;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import oOOO0O0O.o000000o.OooO0O0;
import oOOO0O0O.o00Ooo.C2576Oooo00O;
import oOOO0O0O.o00oO0o.C2998OooO;
import oOOO0O0O.o00oO0o.C3045OoooOo0;
import oOOO0O0O.o00oO0o.C3058R7N8DF4OVS;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;

public abstract class Oooo000 {
    /* access modifiers changed from: private */
    public static final float FabSpacing = ((float) 16);
    public static final /* synthetic */ int HISPj7KHQ7 = 0;
    private static final C3045OoooOo0 LocalFabPlacement = new C2998OooO(ScaffoldKt$LocalFabPlacement$1.INSTANCE);

    public static final void HISPj7KHQ7(boolean z, int i, Function2 function2, Function3 function3, Function2 function22, Function2 function23, Function2 function24, C3061cWbN6pumKk cwbn6pumkk, int i2) {
        int i3;
        boolean z2;
        int i4 = i;
        int i5 = i2;
        DxDJysLV5r dxDJysLV5r = (DxDJysLV5r) cwbn6pumkk;
        dxDJysLV5r.o0ooOOo(-1401632215);
        boolean z3 = z;
        if ((i5 & 14) == 0) {
            i3 = (dxDJysLV5r.OooO0oo(z3) ? 4 : 2) | i5;
        } else {
            i3 = i5;
        }
        if ((i5 & 112) == 0) {
            i3 |= dxDJysLV5r.OooO0o0(i4) ? 32 : 16;
        }
        Function2 function25 = function2;
        if ((i5 & 896) == 0) {
            i3 |= dxDJysLV5r.OooO0oO(function25) ? 256 : 128;
        }
        Function3 function32 = function3;
        if ((i5 & 7168) == 0) {
            i3 |= dxDJysLV5r.OooO0oO(function32) ? 2048 : 1024;
        }
        Function2 function26 = function22;
        if ((57344 & i5) == 0) {
            i3 |= dxDJysLV5r.OooO0oO(function26) ? 16384 : 8192;
        }
        if ((458752 & i5) == 0) {
            i3 |= dxDJysLV5r.OooO0oO(function23) ? 131072 : 65536;
        } else {
            Function2 function27 = function23;
        }
        Function2 function28 = function24;
        if ((3670016 & i5) == 0) {
            i3 |= dxDJysLV5r.OooO0oO(function28) ? 1048576 : PDFWidget.PDF_CH_FIELD_IS_SORT;
        }
        int i6 = i3;
        if ((i6 & 2995931) != 599186 || !dxDJysLV5r.OoooO0()) {
            Object[] objArr = {function2, function22, function23, new C2576Oooo00O(i4), Boolean.valueOf(z), function24, function3};
            dxDJysLV5r.o0ooOO0(-568225417);
            boolean z4 = false;
            for (int i7 = 0; i7 < 7; i7++) {
                z4 |= dxDJysLV5r.OooO0oO(objArr[i7]);
            }
            Object OooooOo = dxDJysLV5r.OooooOo();
            if (z4 || OooooOo == C3058R7N8DF4OVS.HISPj7KHQ7()) {
                ScaffoldKt$ScaffoldLayout$1$1 scaffoldKt$ScaffoldLayout$1$1 = r0;
                z2 = false;
                ScaffoldKt$ScaffoldLayout$1$1 scaffoldKt$ScaffoldLayout$1$12 = new ScaffoldKt$ScaffoldLayout$1$1(function2, function22, function23, i, z, function24, i6, function3);
                dxDJysLV5r.o000000(scaffoldKt$ScaffoldLayout$1$1);
                OooooOo = scaffoldKt$ScaffoldLayout$1$1;
            } else {
                z2 = false;
            }
            dxDJysLV5r.OooOo(z2);
            androidx.compose.ui.layout.DxDJysLV5r.Wja3o2vx62((OooO0O0) null, (Function2) OooooOo, dxDJysLV5r, z2 ? 1 : 0, 1);
        } else {
            dxDJysLV5r.o0OoOo0();
        }
        C0346OooO0Oo OooOoo0 = dxDJysLV5r.OooOoo0();
        if (OooOoo0 != null) {
            OooOoo0.OooOoO0(new ScaffoldKt$ScaffoldLayout$2(z, i, function2, function3, function22, function23, function24, i2));
        }
    }

    public static final C3045OoooOo0 eyd3OXAZgV() {
        return LocalFabPlacement;
    }
}
