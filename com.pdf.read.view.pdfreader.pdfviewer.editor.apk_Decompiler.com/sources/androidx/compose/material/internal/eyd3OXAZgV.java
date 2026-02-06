package androidx.compose.material.internal;

import android.view.View;
import androidx.compose.runtime.BsUTWEAMAI;
import androidx.compose.runtime.C0346OooO0Oo;
import androidx.compose.runtime.DxDJysLV5r;
import androidx.compose.runtime.internal.HISPj7KHQ7;
import androidx.compose.runtime.saveable.Wja3o2vx62;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.unit.LayoutDirection;
import java.util.UUID;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.o000000o.OyIbF7L6XB;
import oOOO0O0O.o0000OOo.C1197HISPj7KHQ7;
import oOOO0O0O.o0000Oo0.o00O0O;
import oOOO0O0O.o000O00.OooO0O0;
import oOOO0O0O.o000OOo.C1439BsUTWEAMAI;
import oOOO0O0O.o000Ooo.C1491Wja3o2vx62;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o00oO0o.C2996DxDJysLV5r;
import oOOO0O0O.o00oO0o.C3017OooOo;
import oOOO0O0O.o00oO0o.C3036Oooo0oO;
import oOOO0O0O.o00oO0o.C3045OoooOo0;
import oOOO0O0O.o00oO0o.C3057OyIbF7L6XB;
import oOOO0O0O.o00oO0o.C3058R7N8DF4OVS;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;
import oOOO0O0O.o00oO0o.o0OoOo0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public abstract class eyd3OXAZgV {
    public static final /* synthetic */ int HISPj7KHQ7 = 0;
    private static final C3045OoooOo0 LocalPopupTestTag = BsUTWEAMAI.DxDJysLV5r(ExposedDropdownMenuPopupKt$LocalPopupTestTag$1.INSTANCE);

    public static final void HISPj7KHQ7(Function0 function0, OooO0O0 oooO0O0, Function2 function2, C3061cWbN6pumKk cwbn6pumkk, int i, int i2) {
        int i3;
        Function0 function02;
        boolean z;
        OooO0O0 oooO0O02 = oooO0O0;
        Function2 function22 = function2;
        int i4 = i;
        C8255OooO0o0.OooOOO0(oooO0O02, "popupPositionProvider");
        C8255OooO0o0.OooOOO0(function22, "content");
        DxDJysLV5r dxDJysLV5r = (DxDJysLV5r) cwbn6pumkk;
        dxDJysLV5r.o0ooOOo(-841446797);
        int i5 = i2 & 1;
        if (i5 != 0) {
            i3 = i4 | 6;
            function02 = function0;
        } else if ((i4 & 14) == 0) {
            function02 = function0;
            i3 = (dxDJysLV5r.OooO0oO(function02) ? 4 : 2) | i4;
        } else {
            function02 = function0;
            i3 = i4;
        }
        if ((i2 & 2) != 0) {
            i3 |= 48;
        } else if ((i4 & 112) == 0) {
            i3 |= dxDJysLV5r.OooO0oO(oooO0O02) ? 32 : 16;
        }
        if ((i2 & 4) != 0) {
            i3 |= 384;
        } else if ((i4 & 896) == 0) {
            i3 |= dxDJysLV5r.OooO0oO(function22) ? 256 : 128;
        }
        if ((i3 & 731) != 146 || !dxDJysLV5r.OoooO0()) {
            Function0 function03 = i5 != 0 ? null : function02;
            View view = (View) dxDJysLV5r.OooOOOO(AndroidCompositionLocals_androidKt.cWbN6pumKk());
            C1491Wja3o2vx62 wja3o2vx62 = (C1491Wja3o2vx62) dxDJysLV5r.OooOOOO(androidx.compose.ui.platform.OooO0O0.BsUTWEAMAI());
            String str = (String) dxDJysLV5r.OooOOOO(LocalPopupTestTag);
            LayoutDirection layoutDirection = (LayoutDirection) dxDJysLV5r.OooOOOO(androidx.compose.ui.platform.OooO0O0.OooO00o());
            C3057OyIbF7L6XB OooO0OO = dxDJysLV5r.OooO0OO();
            C3036Oooo0oO OyIbF7L6XB = BsUTWEAMAI.OyIbF7L6XB(function22, dxDJysLV5r);
            C3057OyIbF7L6XB oyIbF7L6XB = OooO0OO;
            UUID uuid = (UUID) Wja3o2vx62.Wja3o2vx62(new Object[0], (C1439BsUTWEAMAI) null, ExposedDropdownMenuPopupKt$ExposedDropdownMenuPopup$popupId$1.INSTANCE, dxDJysLV5r, 3080, 6);
            dxDJysLV5r.o0ooOO0(-492369756);
            Object OooooOo = dxDJysLV5r.OooooOo();
            if (OooooOo == C3058R7N8DF4OVS.HISPj7KHQ7()) {
                C8255OooO0o0.OooOO0o(uuid, "popupId");
                DxDJysLV5r dxDJysLV5r2 = r0;
                z = true;
                DxDJysLV5r dxDJysLV5r3 = new DxDJysLV5r(function03, str, view, wja3o2vx62, oooO0O0, uuid);
                dxDJysLV5r2.OooO0OO(oyIbF7L6XB, new HISPj7KHQ7(144472904, new ExposedDropdownMenuPopupKt$ExposedDropdownMenuPopup$popupLayout$1$1$1(dxDJysLV5r2, OyIbF7L6XB), true));
                dxDJysLV5r.o000000(dxDJysLV5r2);
                OooooOo = dxDJysLV5r2;
            } else {
                z = true;
            }
            dxDJysLV5r.OooOo(false);
            DxDJysLV5r dxDJysLV5r4 = (DxDJysLV5r) OooooOo;
            C3017OooOo.Wja3o2vx62(dxDJysLV5r4, new ExposedDropdownMenuPopupKt$ExposedDropdownMenuPopup$1(dxDJysLV5r4, function03, str, layoutDirection), dxDJysLV5r);
            dxDJysLV5r.OooooO0(new ExposedDropdownMenuPopupKt$ExposedDropdownMenuPopup$2(dxDJysLV5r4, function03, str, layoutDirection));
            OooO0O0 oooO0O03 = oooO0O0;
            boolean z2 = z;
            C3017OooOo.Wja3o2vx62(oooO0O03, new ExposedDropdownMenuPopupKt$ExposedDropdownMenuPopup$3(dxDJysLV5r4, oooO0O03), dxDJysLV5r);
            oOOO0O0O.o000000o.OooO0O0 OooOOo = oOOO0O0O.HISPj7KHQ7.eyd3OXAZgV.OooOOo(OyIbF7L6XB.o0000OO0, new ExposedDropdownMenuPopupKt$ExposedDropdownMenuPopup$5(dxDJysLV5r4));
            Wja3o2vx62 wja3o2vx622 = new Wja3o2vx62(dxDJysLV5r4, layoutDirection);
            dxDJysLV5r.o0ooOO0(-1323940314);
            C1491Wja3o2vx62 wja3o2vx623 = (C1491Wja3o2vx62) dxDJysLV5r.OooOOOO(androidx.compose.ui.platform.OooO0O0.BsUTWEAMAI());
            LayoutDirection layoutDirection2 = (LayoutDirection) dxDJysLV5r.OooOOOO(androidx.compose.ui.platform.OooO0O0.OooO00o());
            o00O0O o00o0o = (o00O0O) dxDJysLV5r.OooOOOO(androidx.compose.ui.platform.OooO0O0.OooO0o0());
            C1197HISPj7KHQ7.cWbN6pumKk.getClass();
            Function0 HISPj7KHQ72 = androidx.compose.ui.node.HISPj7KHQ7.HISPj7KHQ7();
            HISPj7KHQ7 eyd3OXAZgV = androidx.compose.ui.layout.DxDJysLV5r.eyd3OXAZgV(OooOOo);
            if (dxDJysLV5r.Oooo00O() instanceof C2996DxDJysLV5r) {
                dxDJysLV5r.o0OOO0o();
                if (dxDJysLV5r.Oooo()) {
                    dxDJysLV5r.OooOOOo(HISPj7KHQ72);
                } else {
                    dxDJysLV5r.o00000();
                }
                dxDJysLV5r.OooOOoo();
                BsUTWEAMAI.OooO00o(wja3o2vx622, androidx.compose.ui.node.HISPj7KHQ7.DxDJysLV5r(), dxDJysLV5r);
                BsUTWEAMAI.OooO00o(wja3o2vx623, androidx.compose.ui.node.HISPj7KHQ7.Wja3o2vx62(), dxDJysLV5r);
                BsUTWEAMAI.OooO00o(layoutDirection2, androidx.compose.ui.node.HISPj7KHQ7.eyd3OXAZgV(), dxDJysLV5r);
                BsUTWEAMAI.OooO00o(o00o0o, androidx.compose.ui.node.HISPj7KHQ7.R7N8DF4OVS(), dxDJysLV5r);
                dxDJysLV5r.OooOo0o();
                C2371HISPj7KHQ7.OooOOOo(0, eyd3OXAZgV, new o0OoOo0(dxDJysLV5r), dxDJysLV5r, 2058660585);
                dxDJysLV5r.o0ooOO0(-261830998);
                dxDJysLV5r.OooOo(false);
                dxDJysLV5r.OooOo(false);
                dxDJysLV5r.OooOo(z2);
                dxDJysLV5r.OooOo(false);
                function02 = function03;
            } else {
                oOOO0O0O.HISPj7KHQ7.eyd3OXAZgV.OooOO0();
                throw null;
            }
        } else {
            dxDJysLV5r.o0OoOo0();
            OooO0O0 oooO0O04 = oooO0O02;
        }
        C0346OooO0Oo OooOoo0 = dxDJysLV5r.OooOoo0();
        if (OooOoo0 != null) {
            OooOoo0.OooOoO0(new ExposedDropdownMenuPopupKt$ExposedDropdownMenuPopup$7(function02, oooO0O0, function2, i, i2));
        }
    }
}
