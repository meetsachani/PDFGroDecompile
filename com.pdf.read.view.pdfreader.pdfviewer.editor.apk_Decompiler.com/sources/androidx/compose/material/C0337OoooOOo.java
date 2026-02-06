package androidx.compose.material;

import androidx.compose.runtime.BsUTWEAMAI;
import androidx.compose.runtime.C0346OooO0Oo;
import androidx.compose.runtime.DxDJysLV5r;
import androidx.compose.ui.node.HISPj7KHQ7;
import androidx.compose.ui.unit.LayoutDirection;
import com.artifex.mupdf.fitz.PDFWidget;
import com.itextpdf.text.pdf.PdfFormField;
import kotlin.jvm.functions.Function0;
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

/* renamed from: androidx.compose.material.OoooOOo  reason: case insensitive filesystem */
public abstract class C0337OoooOOo {
    private static final float FirstBaselineOffset = ((float) 20);
    public static final /* synthetic */ int HISPj7KHQ7 = 0;
    private static final float TextFieldBottomPadding = ((float) 10);
    private static final float TextFieldTopPadding = ((float) 4);

    public static final float BsUTWEAMAI() {
        return TextFieldTopPadding;
    }

    public static final float DxDJysLV5r() {
        return TextFieldBottomPadding;
    }

    public static final void HISPj7KHQ7(OooO0O0 oooO0O0, Function2 function2, Function2 function22, Function3 function3, Function2 function23, Function2 function24, boolean z, float f, C0971OooOoO oooOoO, C3061cWbN6pumKk cwbn6pumkk, int i) {
        int i2;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        OooO0O0 oooO0O02 = oooO0O0;
        Function2 function25 = function2;
        Function2 function26 = function22;
        Function3 function32 = function3;
        Function2 function27 = function23;
        Function2 function28 = function24;
        boolean z6 = z;
        float f2 = f;
        C0971OooOoO oooOoO2 = oooOoO;
        int i3 = i;
        C8255OooO0o0.OooOOO0(oooO0O02, "modifier");
        C8255OooO0o0.OooOOO0(function25, "textField");
        C8255OooO0o0.OooOOO0(oooOoO2, "paddingValues");
        DxDJysLV5r dxDJysLV5r = (DxDJysLV5r) cwbn6pumkk;
        dxDJysLV5r.o0ooOOo(-2112507061);
        if ((i3 & 14) == 0) {
            i2 = (dxDJysLV5r.OooO0oO(oooO0O02) ? 4 : 2) | i3;
        } else {
            i2 = i3;
        }
        if ((i3 & 112) == 0) {
            i2 |= dxDJysLV5r.OooO0oO(function25) ? 32 : 16;
        }
        if ((i3 & 896) == 0) {
            i2 |= dxDJysLV5r.OooO0oO(function26) ? 256 : 128;
        }
        if ((i3 & 7168) == 0) {
            i2 |= dxDJysLV5r.OooO0oO(function32) ? 2048 : 1024;
        }
        if ((57344 & i3) == 0) {
            i2 |= dxDJysLV5r.OooO0oO(function27) ? 16384 : 8192;
        }
        if ((458752 & i3) == 0) {
            i2 |= dxDJysLV5r.OooO0oO(function28) ? 131072 : 65536;
        }
        if ((3670016 & i3) == 0) {
            i2 |= dxDJysLV5r.OooO0oo(z6) ? 1048576 : PDFWidget.PDF_CH_FIELD_IS_SORT;
        }
        if ((29360128 & i3) == 0) {
            i2 |= dxDJysLV5r.OooO0Oo(f2) ? PdfFormField.FF_DONOTSCROLL : PdfFormField.FF_DONOTSPELLCHECK;
        }
        if ((234881024 & i3) == 0) {
            i2 |= dxDJysLV5r.OooO0oO(oooOoO2) ? 67108864 : 33554432;
        }
        if ((191739611 & i2) != 38347922 || !dxDJysLV5r.OoooO0()) {
            Boolean valueOf = Boolean.valueOf(z);
            Float valueOf2 = Float.valueOf(f);
            dxDJysLV5r.o0ooOO0(1618982084);
            boolean OooO0oO = dxDJysLV5r.OooO0oO(valueOf) | dxDJysLV5r.OooO0oO(valueOf2) | dxDJysLV5r.OooO0oO(oooOoO2);
            Object OooooOo = dxDJysLV5r.OooooOo();
            if (OooO0oO || OooooOo == C3058R7N8DF4OVS.HISPj7KHQ7()) {
                OooooOo = new C0338OoooOo0(z6, f2, oooOoO2);
                dxDJysLV5r.o000000(OooooOo);
            }
            dxDJysLV5r.OooOo(false);
            C0338OoooOo0 ooooOo0 = (C0338OoooOo0) OooooOo;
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
                BsUTWEAMAI.OooO00o(ooooOo0, HISPj7KHQ7.DxDJysLV5r(), dxDJysLV5r);
                BsUTWEAMAI.OooO00o(wja3o2vx62, HISPj7KHQ7.Wja3o2vx62(), dxDJysLV5r);
                BsUTWEAMAI.OooO00o(layoutDirection2, HISPj7KHQ7.eyd3OXAZgV(), dxDJysLV5r);
                BsUTWEAMAI.OooO00o(o00o0o, HISPj7KHQ7.R7N8DF4OVS(), dxDJysLV5r);
                dxDJysLV5r.OooOo0o();
                C2371HISPj7KHQ7.OooOOOo(0, eyd3OXAZgV, new o0OoOo0(dxDJysLV5r), dxDJysLV5r, 2058660585);
                dxDJysLV5r.o0ooOO0(642667778);
                dxDJysLV5r.o0ooOO0(254816194);
                OyIbF7L6XB oyIbF7L6XB = OyIbF7L6XB.o0000OO0;
                if (function27 != null) {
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
                        dxDJysLV5r.o0ooOO0(822730659);
                        oOOO0O0O.o000ooo0.OooOOO0.OooOO0o((i2 >> 12) & 14, function27, dxDJysLV5r, false, false);
                        C2371HISPj7KHQ7.OooOOoo(dxDJysLV5r, false, true, false, false);
                    } else {
                        eyd3OXAZgV.OooOO0();
                        throw null;
                    }
                } else {
                    z2 = false;
                }
                dxDJysLV5r.OooOo(z2);
                dxDJysLV5r.o0ooOO0(254816479);
                if (function28 != null) {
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
                        dxDJysLV5r.o0ooOO0(-1007916070);
                        oOOO0O0O.o000ooo0.OooOOO0.OooOO0o((i2 >> 15) & 14, function28, dxDJysLV5r, false, false);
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
                if (function27 != null) {
                    OooOO0 = C6676OooO0o.Oooo0o0(OooOO0 - C0336OoooOOO.eyd3OXAZgV(), z3 ? 1.0f : 0.0f);
                }
                OooO0O0 OoooO00 = C8368OooOo0o.OoooO00(oyIbF7L6XB, OooOO0, 0.0f, function28 != null ? C6676OooO0o.Oooo0o0(OooO - C0336OoooOOO.eyd3OXAZgV(), z3 ? 1.0f : 0.0f) : OooO, 0.0f, 10);
                dxDJysLV5r.o0ooOO0(254817490);
                if (function32 != null) {
                    function32.invoke(C9591OooOO0o.OooOoO(oyIbF7L6XB, "Hint").OoooO0O(OoooO00), dxDJysLV5r, Integer.valueOf((i2 >> 6) & 112));
                }
                dxDJysLV5r.OooOo(false);
                dxDJysLV5r.o0ooOO0(254817619);
                if (function26 != null) {
                    OooO0O0 OoooO0O3 = C9591OooOO0o.OooOoO(oyIbF7L6XB, "Label").OoooO0O(OoooO00);
                    dxDJysLV5r.o0ooOO0(733328855);
                    OooOOO0 eyd3OXAZgV6 = androidx.compose.foundation.layout.BsUTWEAMAI.eyd3OXAZgV(C1079HISPj7KHQ7.OooO0o(), false, dxDJysLV5r);
                    dxDJysLV5r.o0ooOO0(-1323940314);
                    C1491Wja3o2vx62 wja3o2vx624 = (C1491Wja3o2vx62) dxDJysLV5r.OooOOOO(androidx.compose.ui.platform.OooO0O0.BsUTWEAMAI());
                    LayoutDirection layoutDirection5 = (LayoutDirection) dxDJysLV5r.OooOOOO(androidx.compose.ui.platform.OooO0O0.OooO00o());
                    o00O0O o00o0o4 = (o00O0O) dxDJysLV5r.OooOOOO(androidx.compose.ui.platform.OooO0O0.OooO0o0());
                    Function0 HISPj7KHQ75 = HISPj7KHQ7.HISPj7KHQ7();
                    androidx.compose.runtime.internal.HISPj7KHQ7 eyd3OXAZgV7 = androidx.compose.ui.layout.DxDJysLV5r.eyd3OXAZgV(OoooO0O3);
                    if (dxDJysLV5r.Oooo00O() instanceof C2996DxDJysLV5r) {
                        dxDJysLV5r.o0OOO0o();
                        if (dxDJysLV5r.Oooo()) {
                            dxDJysLV5r.OooOOOo(HISPj7KHQ75);
                        } else {
                            dxDJysLV5r.o00000();
                        }
                        BsUTWEAMAI.OooO00o(layoutDirection5, C2371HISPj7KHQ7.OooOOO(dxDJysLV5r, dxDJysLV5r, eyd3OXAZgV6, dxDJysLV5r, wja3o2vx624), dxDJysLV5r);
                        BsUTWEAMAI.OooO00o(o00o0o4, HISPj7KHQ7.R7N8DF4OVS(), dxDJysLV5r);
                        dxDJysLV5r.OooOo0o();
                        z4 = false;
                        C2371HISPj7KHQ7.OooOOOo(0, eyd3OXAZgV7, new o0OoOo0(dxDJysLV5r), dxDJysLV5r, 2058660585);
                        dxDJysLV5r.o0ooOO0(-2137368960);
                        dxDJysLV5r.o0ooOO0(1319246300);
                        oOOO0O0O.o000ooo0.OooOOO0.OooOO0o((i2 >> 6) & 14, function26, dxDJysLV5r, false, false);
                        z5 = true;
                        C2371HISPj7KHQ7.OooOOoo(dxDJysLV5r, false, true, false, false);
                    } else {
                        eyd3OXAZgV.OooOO0();
                        throw null;
                    }
                } else {
                    z4 = false;
                    z5 = true;
                }
                dxDJysLV5r.OooOo(z4);
                OooO0O0 OoooO0O4 = C9591OooOO0o.OooOoO(oyIbF7L6XB, "TextField").OoooO0O(OoooO00);
                OooOOO0 OooOOOO = C2371HISPj7KHQ7.OooOOOO(dxDJysLV5r, 733328855, z5, dxDJysLV5r, -1323940314);
                C1491Wja3o2vx62 wja3o2vx625 = (C1491Wja3o2vx62) dxDJysLV5r.OooOOOO(androidx.compose.ui.platform.OooO0O0.BsUTWEAMAI());
                LayoutDirection layoutDirection6 = (LayoutDirection) dxDJysLV5r.OooOOOO(androidx.compose.ui.platform.OooO0O0.OooO00o());
                o00O0O o00o0o5 = (o00O0O) dxDJysLV5r.OooOOOO(androidx.compose.ui.platform.OooO0O0.OooO0o0());
                Function0 HISPj7KHQ76 = HISPj7KHQ7.HISPj7KHQ7();
                androidx.compose.runtime.internal.HISPj7KHQ7 eyd3OXAZgV8 = androidx.compose.ui.layout.DxDJysLV5r.eyd3OXAZgV(OoooO0O4);
                if (dxDJysLV5r.Oooo00O() instanceof C2996DxDJysLV5r) {
                    dxDJysLV5r.o0OOO0o();
                    if (dxDJysLV5r.Oooo()) {
                        dxDJysLV5r.OooOOOo(HISPj7KHQ76);
                    } else {
                        dxDJysLV5r.o00000();
                    }
                    BsUTWEAMAI.OooO00o(layoutDirection6, C2371HISPj7KHQ7.OooOOO(dxDJysLV5r, dxDJysLV5r, OooOOOO, dxDJysLV5r, wja3o2vx625), dxDJysLV5r);
                    BsUTWEAMAI.OooO00o(o00o0o5, HISPj7KHQ7.R7N8DF4OVS(), dxDJysLV5r);
                    dxDJysLV5r.OooOo0o();
                    C2371HISPj7KHQ7.OooOOOo(0, eyd3OXAZgV8, new o0OoOo0(dxDJysLV5r), dxDJysLV5r, 2058660585);
                    dxDJysLV5r.o0ooOO0(-2137368960);
                    dxDJysLV5r.o0ooOO0(-2048931960);
                    oOOO0O0O.o000ooo0.OooOOO0.OooOO0o((i2 >> 3) & 14, function2, dxDJysLV5r, false, false);
                    C2371HISPj7KHQ7.OooOOoo(dxDJysLV5r, false, true, false, false);
                    C2371HISPj7KHQ7.OooOOoo(dxDJysLV5r, false, false, true, false);
                } else {
                    eyd3OXAZgV.OooOO0();
                    throw null;
                }
            } else {
                eyd3OXAZgV.OooOO0();
                throw null;
            }
        } else {
            dxDJysLV5r.o0OoOo0();
        }
        C0346OooO0Oo OooOoo0 = dxDJysLV5r.OooOoo0();
        if (OooOoo0 != null) {
            OooOoo0.OooOoO0(new TextFieldKt$TextFieldLayout$2(oooO0O0, function2, function22, function3, function23, function24, z, f, oooOoO, i));
        }
    }

    public static final int Wja3o2vx62(int i, boolean z, int i2, int i3, int i4, int i5, long j, float f, C0971OooOoO oooOoO) {
        float f2 = TextFieldTopPadding * f;
        C0973OooOoOO oooOoOO = (C0973OooOoOO) oooOoO;
        float DxDJysLV5r = oooOoOO.DxDJysLV5r() * f;
        float HISPj7KHQ72 = oooOoOO.HISPj7KHQ7() * f;
        int max = Math.max(i, i5);
        return Math.max(C8275HISPj7KHQ7.OoooOO0(z ? ((float) i2) + f2 + ((float) max) + HISPj7KHQ72 : DxDJysLV5r + ((float) max) + HISPj7KHQ72), Math.max(Math.max(i3, i4), C1483HISPj7KHQ7.OooO00o(j)));
    }

    public static final float eyd3OXAZgV() {
        return FirstBaselineOffset;
    }
}
