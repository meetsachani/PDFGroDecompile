package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui;

import androidx.compose.foundation.eyd3OXAZgV;
import androidx.compose.foundation.layout.OooO;
import androidx.compose.foundation.layout.Wja3o2vx62;
import androidx.compose.foundation.layout.cWbN6pumKk;
import androidx.compose.material.C0341Ooooo00;
import androidx.compose.runtime.BsUTWEAMAI;
import androidx.compose.runtime.C0346OooO0Oo;
import androidx.compose.runtime.DxDJysLV5r;
import androidx.compose.ui.node.HISPj7KHQ7;
import androidx.compose.ui.unit.LayoutDirection;
import com.ironsource.f9;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.Ooooo0o.C0886BsUTWEAMAI;
import oOOO0O0O.OooooOO.C0933OooO0OO;
import oOOO0O0O.OooooOo.C0971OooOoO;
import oOOO0O0O.OooooOo.C0995cWbN6pumKk;
import oOOO0O0O.o000000o.C1079HISPj7KHQ7;
import oOOO0O0O.o000000o.C1080Wja3o2vx62;
import oOOO0O0O.o000000o.OooO0O0;
import oOOO0O0O.o000000o.OyIbF7L6XB;
import oOOO0O0O.o00000Oo.C1093OooOO0o;
import oOOO0O0O.o00000Oo.OooOO0O;
import oOOO0O0O.o00000Oo.Oooo000;
import oOOO0O0O.o0000OO.OooOOO0;
import oOOO0O0O.o0000OO.R7N8DF4OVS;
import oOOO0O0O.o0000OOo.C1197HISPj7KHQ7;
import oOOO0O0O.o0000Oo0.o00O0O;
import oOOO0O0O.o0000o0.C1292BsUTWEAMAI;
import oOOO0O0O.o0000o0O.OooOOO;
import oOOO0O0O.o0000oOo.C1338OooO00o;
import oOOO0O0O.o0000oOo.C1342OooO0o;
import oOOO0O0O.o0000oOo.C1345OooO0oo;
import oOOO0O0O.o000O0o.C1406OooO0Oo;
import oOOO0O0O.o000O0o.SJowARcXwM;
import oOOO0O0O.o000Ooo.C1491Wja3o2vx62;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o00Ooo.C2545OooO0OO;
import oOOO0O0O.o00Ooo.C2546OooO0Oo;
import oOOO0O0O.o00oO0o.C2996DxDJysLV5r;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;
import oOOO0O0O.o00oO0o.o0OoOo0;
import oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62;
import oOOO0O0O.o0ooO00o.C6676OooO0o;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oOOoOoOO.C9591OooOO0o;
import oOOO0O0O.ooOO.C3551cWbN6pumKk;

public abstract class OooO0o {
    public static final long HISPj7KHQ7 = C6676OooO0o.OooOoO0(-12093714);
    public static final long Wja3o2vx62 = OooOO0O.White;
    public static final /* synthetic */ int eyd3OXAZgV = 0;

    static {
        int i = OooOO0O.HISPj7KHQ7;
    }

    public static final void HISPj7KHQ7(OooO0O0 oooO0O0, String str, String str2, String str3, Function0 function0, C3061cWbN6pumKk cwbn6pumkk, int i, int i2) {
        int i3;
        OooO0O0 oooO0O02;
        OooO0O0 oooO0O03;
        OyIbF7L6XB oyIbF7L6XB;
        String str4 = str2;
        String str5 = str3;
        Function0 function02 = function0;
        int i4 = i;
        C8255OooO0o0.OooOOO0(function02, "onClick");
        DxDJysLV5r dxDJysLV5r = (DxDJysLV5r) cwbn6pumkk;
        dxDJysLV5r.o0ooOOo(267258467);
        int i5 = i2 & 1;
        if (i5 != 0) {
            i3 = i4 | 6;
            oooO0O02 = oooO0O0;
        } else if ((i4 & 14) == 0) {
            oooO0O02 = oooO0O0;
            i3 = (dxDJysLV5r.OooO0oO(oooO0O02) ? 4 : 2) | i4;
        } else {
            oooO0O02 = oooO0O0;
            i3 = i4;
        }
        if ((i2 & 2) != 0) {
            i3 |= 48;
            String str6 = str;
        } else {
            String str7 = str;
            if ((i4 & 112) == 0) {
                i3 |= dxDJysLV5r.OooO0oO(str7) ? 32 : 16;
            }
        }
        if ((i2 & 4) != 0) {
            i3 |= 384;
        } else if ((i4 & 896) == 0) {
            i3 |= dxDJysLV5r.OooO0oO(str4) ? 256 : 128;
        }
        if ((i2 & 8) != 0) {
            i3 |= 3072;
        } else if ((i4 & 7168) == 0) {
            i3 |= dxDJysLV5r.OooO0oO(str5) ? 2048 : 1024;
        }
        if ((i2 & 16) != 0) {
            i3 |= 24576;
        } else if ((57344 & i4) == 0) {
            i3 |= dxDJysLV5r.OooO0oO(function02) ? 16384 : 8192;
        }
        int i6 = i3;
        if ((i6 & 46811) != 9362 || !dxDJysLV5r.OoooO0()) {
            OyIbF7L6XB oyIbF7L6XB2 = OyIbF7L6XB.o0000OO0;
            OyIbF7L6XB oyIbF7L6XB3 = i5 != 0 ? oyIbF7L6XB2 : oooO0O02;
            OooO0O0 R7N8DF4OVS = eyd3OXAZgV.R7N8DF4OVS(C4651Wja3o2vx62.OooO0OO(OooO.BsUTWEAMAI(oyIbF7L6XB3), OooOO0O.Black, Oooo000.HISPj7KHQ7()), (String) null, (C1292BsUTWEAMAI) null, function02, 7);
            C0995cWbN6pumKk Wja3o2vx622 = Wja3o2vx62.Wja3o2vx62();
            C1080Wja3o2vx62 cWbN6pumKk = C1079HISPj7KHQ7.cWbN6pumKk();
            dxDJysLV5r.o0ooOO0(-483455358);
            OooOOO0 HISPj7KHQ72 = cWbN6pumKk.HISPj7KHQ7(Wja3o2vx622, cWbN6pumKk, dxDJysLV5r);
            dxDJysLV5r.o0ooOO0(-1323940314);
            C1491Wja3o2vx62 wja3o2vx62 = (C1491Wja3o2vx62) dxDJysLV5r.OooOOOO(androidx.compose.ui.platform.OooO0O0.BsUTWEAMAI());
            LayoutDirection layoutDirection = (LayoutDirection) dxDJysLV5r.OooOOOO(androidx.compose.ui.platform.OooO0O0.OooO00o());
            o00O0O o00o0o = (o00O0O) dxDJysLV5r.OooOOOO(androidx.compose.ui.platform.OooO0O0.OooO0o0());
            C1197HISPj7KHQ7.cWbN6pumKk.getClass();
            Function0 HISPj7KHQ73 = HISPj7KHQ7.HISPj7KHQ7();
            androidx.compose.runtime.internal.HISPj7KHQ7 eyd3OXAZgV2 = androidx.compose.ui.layout.DxDJysLV5r.eyd3OXAZgV(R7N8DF4OVS);
            if (dxDJysLV5r.Oooo00O() instanceof C2996DxDJysLV5r) {
                dxDJysLV5r.o0OOO0o();
                if (dxDJysLV5r.Oooo()) {
                    dxDJysLV5r.OooOOOo(HISPj7KHQ73);
                } else {
                    dxDJysLV5r.o00000();
                }
                BsUTWEAMAI.OooO00o(layoutDirection, C2371HISPj7KHQ7.OooOOO(dxDJysLV5r, dxDJysLV5r, HISPj7KHQ72, dxDJysLV5r, wja3o2vx62), dxDJysLV5r);
                BsUTWEAMAI.OooO00o(o00o0o, HISPj7KHQ7.R7N8DF4OVS(), dxDJysLV5r);
                dxDJysLV5r.OooOo0o();
                boolean z = false;
                C2371HISPj7KHQ7.OooOOOo(0, eyd3OXAZgV2, new o0OoOo0(dxDJysLV5r), dxDJysLV5r, 2058660585);
                dxDJysLV5r.o0ooOO0(-1163856341);
                coil.compose.Wja3o2vx62.HISPj7KHQ7(str, (String) null, OooO.OooO0O0(oyIbF7L6XB2, (float) 128), (Function1) null, (Function1) null, (oOOO0O0O.o000000o.DxDJysLV5r) null, (R7N8DF4OVS) null, 0.0f, (C1093OooOO0o) null, 0, dxDJysLV5r, ((i6 >> 3) & 14) | 432, f9.l);
                dxDJysLV5r.o0ooOO0(-992665453);
                if (str4 != null) {
                    C9591OooOO0o.DxDJysLV5r(OooO.cWbN6pumKk(oyIbF7L6XB2, (float) 12), dxDJysLV5r);
                    oyIbF7L6XB = oyIbF7L6XB2;
                    DxDJysLV5r dxDJysLV5r2 = dxDJysLV5r;
                    C0341Ooooo00.eyd3OXAZgV(str2, (OooO0O0) null, OooOO0O.White, 0, (C1342OooO0o) null, C1345OooO0oo.Bold, (C1338OooO00o) null, 0, (SJowARcXwM) null, (oOOO0O0O.o000O0o.cWbN6pumKk) null, 0, C1406OooO0Oo.Ellipsis, false, 2, (Function1) null, (OooOOO) null, dxDJysLV5r2, ((i6 >> 6) & 14) | 196992, 3120, 55258);
                    z = false;
                    dxDJysLV5r = dxDJysLV5r2;
                } else {
                    oyIbF7L6XB = oyIbF7L6XB2;
                }
                dxDJysLV5r.OooOo(z);
                C9591OooOO0o.DxDJysLV5r(OooO.cWbN6pumKk(oyIbF7L6XB, (float) 8), dxDJysLV5r);
                int i7 = C2545OooO0OO.HISPj7KHQ7;
                DxDJysLV5r dxDJysLV5r3 = dxDJysLV5r;
                androidx.compose.material.DxDJysLV5r.Wja3o2vx62(function0, (OooO0O0) null, false, (C0933OooO0OO) null, (C2546OooO0Oo) null, C3551cWbN6pumKk.Wja3o2vx62(), (C0886BsUTWEAMAI) null, C2545OooO0OO.HISPj7KHQ7(HISPj7KHQ7, Wja3o2vx62, dxDJysLV5r3, 54, 12), (C0971OooOoO) null, oOOO0O0O.o0O0O00.HISPj7KHQ7.Wja3o2vx62(dxDJysLV5r, 1091822665, new p$a(str3)), dxDJysLV5r3, ((i6 >> 12) & 14) | 805306368, 350);
                C2371HISPj7KHQ7.OooOOoo(dxDJysLV5r, z, z, true, z);
                dxDJysLV5r.OooOo(z);
                oooO0O03 = oyIbF7L6XB3;
            } else {
                oOOO0O0O.HISPj7KHQ7.eyd3OXAZgV.OooOO0();
                throw null;
            }
        } else {
            dxDJysLV5r.o0OoOo0();
            String str8 = str5;
            oooO0O03 = oooO0O02;
        }
        C0346OooO0Oo OooOoo0 = dxDJysLV5r.OooOoo0();
        if (OooOoo0 != null) {
            OooOoo0.OooOoO0(new p$b(oooO0O03, str, str2, str3, function0, i, i2));
        }
    }
}
