package androidx.compose.material;

import androidx.compose.animation.core.Wja3o2vx62;
import androidx.compose.runtime.BsUTWEAMAI;
import androidx.compose.runtime.C0346OooO0Oo;
import androidx.compose.runtime.DxDJysLV5r;
import androidx.compose.ui.layout.HISPj7KHQ7;
import androidx.compose.ui.platform.OooO0O0;
import androidx.compose.ui.unit.LayoutDirection;
import com.google.logging.type.LogSeverity;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import oOOO0O0O.HISPj7KHQ7.eyd3OXAZgV;
import oOOO0O0O.Ooooo00.C0831BsUTWEAMAI;
import oOOO0O0O.Ooooo00.C0843OooOO0;
import oOOO0O0O.Ooooo00.C0866Oooo00o;
import oOOO0O0O.o000000o.C1079HISPj7KHQ7;
import oOOO0O0O.o00000Oo.OooOO0O;
import oOOO0O0O.o0000OO.C1179OooOOOo;
import oOOO0O0O.o0000OO.C1186OooOoO;
import oOOO0O0O.o0000OO.OooOOO;
import oOOO0O0O.o0000OO.OooOOO0;
import oOOO0O0O.o0000OOo.C1197HISPj7KHQ7;
import oOOO0O0O.o0000Oo0.o00O0O;
import oOOO0O0O.o000Ooo.C1483HISPj7KHQ7;
import oOOO0O0O.o000Ooo.C1491Wja3o2vx62;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o00oO0o.C2996DxDJysLV5r;
import oOOO0O0O.o00oO0o.C3046OoooOoO;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;
import oOOO0O0O.o00oO0o.o0OoOo0;
import oOOO0O0O.o0ooO00o.C6676OooO0o;
import oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7;
import oOOO0O0O.oO0oOoO0.C8368OooOo0o;
import oOOO0O0O.oOOoOoOO.C9591OooOO0o;

public abstract class OyIbF7L6XB {
    private static final C0866Oooo00o BottomNavigationAnimationSpec = new C0866Oooo00o((int) LogSeverity.NOTICE_VALUE, C0843OooOO0.HISPj7KHQ7(), 2);
    /* access modifiers changed from: private */
    public static final float BottomNavigationHeight = ((float) 56);
    private static final float BottomNavigationItemHorizontalPadding;
    private static final float CombinedItemTextBaseline;
    public static final /* synthetic */ int HISPj7KHQ7 = 0;

    static {
        float f = (float) 12;
        BottomNavigationItemHorizontalPadding = f;
        CombinedItemTextBaseline = f;
    }

    public static final OooOOO DxDJysLV5r(C1179OooOOOo oooOOOo, C1186OooOoO oooOoO, C1186OooOoO oooOoO2, long j, float f) {
        int SJowARcXwM = C1483HISPj7KHQ7.SJowARcXwM(j);
        int OooO00o = oooOoO.OooO00o(HISPj7KHQ7.Wja3o2vx62());
        int OooOo00 = oooOOOo.OooOo00(CombinedItemTextBaseline);
        int i = (SJowARcXwM - OooO00o) - OooOo00;
        int OooO0oO = (SJowARcXwM - (OooOo00 * 2)) - oooOoO2.OooO0oO();
        int max = Math.max(oooOoO.OooOoOO(), oooOoO2.OooOoOO());
        return oooOOOo.OooOooo(max, SJowARcXwM, kotlin.collections.HISPj7KHQ7.BsUTWEAMAI(), new BottomNavigationKt$placeLabelAndIcon$1(f, oooOoO, (max - oooOoO.OooOoOO()) / 2, i, C8275HISPj7KHQ7.OoooOO0((((float) 1) - f) * ((float) (((SJowARcXwM - oooOoO2.OooO0oO()) / 2) - OooO0oO))), oooOoO2, (max - oooOoO2.OooOoOO()) / 2, OooO0oO));
    }

    public static final void HISPj7KHQ7(long j, long j2, boolean z, Function3 function3, C3061cWbN6pumKk cwbn6pumkk, int i) {
        int i2;
        long j3 = j;
        long j4 = j2;
        boolean z2 = z;
        Function3 function32 = function3;
        int i3 = i;
        DxDJysLV5r dxDJysLV5r = (DxDJysLV5r) cwbn6pumkk;
        dxDJysLV5r.o0ooOOo(-985175058);
        if ((i3 & 14) == 0) {
            i2 = (dxDJysLV5r.OooO0o(j3) ? 4 : 2) | i3;
        } else {
            i2 = i3;
        }
        if ((i3 & 112) == 0) {
            i2 |= dxDJysLV5r.OooO0o(j4) ? 32 : 16;
        }
        if ((i3 & 896) == 0) {
            i2 |= dxDJysLV5r.OooO0oo(z2) ? 256 : 128;
        }
        if ((i3 & 7168) == 0) {
            i2 |= dxDJysLV5r.OooO0oO(function32) ? 2048 : 1024;
        }
        if ((i2 & 5851) != 1170 || !dxDJysLV5r.OoooO0()) {
            C0831BsUTWEAMAI Wja3o2vx62 = Wja3o2vx62.Wja3o2vx62(z2 ? 1.0f : 0.0f, BottomNavigationAnimationSpec, dxDJysLV5r, 48);
            long o0OO00O = C6676OooO0o.o0OO00O(j4, ((Number) Wja3o2vx62.getValue()).floatValue(), j3);
            BsUTWEAMAI.Wja3o2vx62(new C3046OoooOoO[]{OooOO0O.HISPj7KHQ7().eyd3OXAZgV(new OooOO0O(OooOO0O.OyIbF7L6XB(o0OO00O, 1.0f))), OooOO0.HISPj7KHQ7().eyd3OXAZgV(Float.valueOf(OooOO0O.OooO0O0(o0OO00O)))}, oOOO0O0O.o0O0O00.HISPj7KHQ7.Wja3o2vx62(dxDJysLV5r, -138092754, new BottomNavigationKt$BottomNavigationTransition$1(function32, i2, Wja3o2vx62)), dxDJysLV5r, 56);
        } else {
            dxDJysLV5r.o0OoOo0();
        }
        C0346OooO0Oo OooOoo0 = dxDJysLV5r.OooOoo0();
        if (OooOoo0 != null) {
            OooOoo0.OooOoO0(new BottomNavigationKt$BottomNavigationTransition$2(j, j2, z, function3, i));
        }
    }

    public static final void Wja3o2vx62(Function2 function2, Function2 function22, float f, C3061cWbN6pumKk cwbn6pumkk, int i) {
        int i2;
        boolean z;
        Function2 function23 = function2;
        Function2 function24 = function22;
        float f2 = f;
        int i3 = i;
        DxDJysLV5r dxDJysLV5r = (DxDJysLV5r) cwbn6pumkk;
        dxDJysLV5r.o0ooOOo(-1162995092);
        if ((i3 & 14) == 0) {
            i2 = (dxDJysLV5r.OooO0oO(function23) ? 4 : 2) | i3;
        } else {
            i2 = i3;
        }
        if ((i3 & 112) == 0) {
            i2 |= dxDJysLV5r.OooO0oO(function24) ? 32 : 16;
        }
        if ((i3 & 896) == 0) {
            i2 |= dxDJysLV5r.OooO0Oo(f2) ? 256 : 128;
        }
        if ((i2 & 731) != 146 || !dxDJysLV5r.OoooO0()) {
            SJowARcXwM sJowARcXwM = new SJowARcXwM(f2, function24, 0);
            dxDJysLV5r.o0ooOO0(-1323940314);
            oOOO0O0O.o000000o.OyIbF7L6XB oyIbF7L6XB = oOOO0O0O.o000000o.OyIbF7L6XB.o0000OO0;
            C1491Wja3o2vx62 wja3o2vx62 = (C1491Wja3o2vx62) dxDJysLV5r.OooOOOO(OooO0O0.BsUTWEAMAI());
            LayoutDirection layoutDirection = (LayoutDirection) dxDJysLV5r.OooOOOO(OooO0O0.OooO00o());
            o00O0O o00o0o = (o00O0O) dxDJysLV5r.OooOOOO(OooO0O0.OooO0o0());
            C1197HISPj7KHQ7.cWbN6pumKk.getClass();
            Function0 HISPj7KHQ72 = androidx.compose.ui.node.HISPj7KHQ7.HISPj7KHQ7();
            androidx.compose.runtime.internal.HISPj7KHQ7 eyd3OXAZgV = androidx.compose.ui.layout.DxDJysLV5r.eyd3OXAZgV(oyIbF7L6XB);
            if (dxDJysLV5r.Oooo00O() instanceof C2996DxDJysLV5r) {
                dxDJysLV5r.o0OOO0o();
                if (dxDJysLV5r.Oooo()) {
                    dxDJysLV5r.OooOOOo(HISPj7KHQ72);
                } else {
                    dxDJysLV5r.o00000();
                }
                dxDJysLV5r.OooOOoo();
                BsUTWEAMAI.OooO00o(sJowARcXwM, androidx.compose.ui.node.HISPj7KHQ7.DxDJysLV5r(), dxDJysLV5r);
                BsUTWEAMAI.OooO00o(wja3o2vx62, androidx.compose.ui.node.HISPj7KHQ7.Wja3o2vx62(), dxDJysLV5r);
                BsUTWEAMAI.OooO00o(layoutDirection, androidx.compose.ui.node.HISPj7KHQ7.eyd3OXAZgV(), dxDJysLV5r);
                BsUTWEAMAI.OooO00o(o00o0o, androidx.compose.ui.node.HISPj7KHQ7.R7N8DF4OVS(), dxDJysLV5r);
                dxDJysLV5r.OooOo0o();
                C2371HISPj7KHQ7.OooOOOo(0, eyd3OXAZgV, new o0OoOo0(dxDJysLV5r), dxDJysLV5r, 2058660585);
                dxDJysLV5r.o0ooOO0(395677717);
                oOOO0O0O.o000000o.OooO0O0 OooOoO = C9591OooOO0o.OooOoO(oyIbF7L6XB, "icon");
                dxDJysLV5r.o0ooOO0(733328855);
                OooOOO0 eyd3OXAZgV2 = androidx.compose.foundation.layout.BsUTWEAMAI.eyd3OXAZgV(C1079HISPj7KHQ7.OooO0o(), false, dxDJysLV5r);
                dxDJysLV5r.o0ooOO0(-1323940314);
                C1491Wja3o2vx62 wja3o2vx622 = (C1491Wja3o2vx62) dxDJysLV5r.OooOOOO(OooO0O0.BsUTWEAMAI());
                LayoutDirection layoutDirection2 = (LayoutDirection) dxDJysLV5r.OooOOOO(OooO0O0.OooO00o());
                o00O0O o00o0o2 = (o00O0O) dxDJysLV5r.OooOOOO(OooO0O0.OooO0o0());
                Function0 HISPj7KHQ73 = androidx.compose.ui.node.HISPj7KHQ7.HISPj7KHQ7();
                androidx.compose.runtime.internal.HISPj7KHQ7 eyd3OXAZgV3 = androidx.compose.ui.layout.DxDJysLV5r.eyd3OXAZgV(OooOoO);
                if (dxDJysLV5r.Oooo00O() instanceof C2996DxDJysLV5r) {
                    dxDJysLV5r.o0OOO0o();
                    if (dxDJysLV5r.Oooo()) {
                        dxDJysLV5r.OooOOOo(HISPj7KHQ73);
                    } else {
                        dxDJysLV5r.o00000();
                    }
                    BsUTWEAMAI.OooO00o(layoutDirection2, C2371HISPj7KHQ7.OooOOO(dxDJysLV5r, dxDJysLV5r, eyd3OXAZgV2, dxDJysLV5r, wja3o2vx622), dxDJysLV5r);
                    BsUTWEAMAI.OooO00o(o00o0o2, androidx.compose.ui.node.HISPj7KHQ7.R7N8DF4OVS(), dxDJysLV5r);
                    dxDJysLV5r.OooOo0o();
                    C2371HISPj7KHQ7.OooOOOo(0, eyd3OXAZgV3, new o0OoOo0(dxDJysLV5r), dxDJysLV5r, 2058660585);
                    dxDJysLV5r.o0ooOO0(-2137368960);
                    dxDJysLV5r.o0ooOO0(-1943403697);
                    oOOO0O0O.o000ooo0.OooOOO0.OooOO0o(i2 & 14, function23, dxDJysLV5r, false, false);
                    C2371HISPj7KHQ7.OooOOoo(dxDJysLV5r, false, true, false, false);
                    if (function24 != null) {
                        oOOO0O0O.o000000o.OooO0O0 Oooo = C8368OooOo0o.Oooo(C8275HISPj7KHQ7.OooO0OO(C9591OooOO0o.OooOoO(oyIbF7L6XB, "label"), f2), BottomNavigationItemHorizontalPadding, 0.0f, 2);
                        OooOOO0 OooOOOO = C2371HISPj7KHQ7.OooOOOO(dxDJysLV5r, 733328855, false, dxDJysLV5r, -1323940314);
                        C1491Wja3o2vx62 wja3o2vx623 = (C1491Wja3o2vx62) dxDJysLV5r.OooOOOO(OooO0O0.BsUTWEAMAI());
                        LayoutDirection layoutDirection3 = (LayoutDirection) dxDJysLV5r.OooOOOO(OooO0O0.OooO00o());
                        o00O0O o00o0o3 = (o00O0O) dxDJysLV5r.OooOOOO(OooO0O0.OooO0o0());
                        Function0 HISPj7KHQ74 = androidx.compose.ui.node.HISPj7KHQ7.HISPj7KHQ7();
                        androidx.compose.runtime.internal.HISPj7KHQ7 eyd3OXAZgV4 = androidx.compose.ui.layout.DxDJysLV5r.eyd3OXAZgV(Oooo);
                        if (dxDJysLV5r.Oooo00O() instanceof C2996DxDJysLV5r) {
                            dxDJysLV5r.o0OOO0o();
                            if (dxDJysLV5r.Oooo()) {
                                dxDJysLV5r.OooOOOo(HISPj7KHQ74);
                            } else {
                                dxDJysLV5r.o00000();
                            }
                            BsUTWEAMAI.OooO00o(layoutDirection3, C2371HISPj7KHQ7.OooOOO(dxDJysLV5r, dxDJysLV5r, OooOOOO, dxDJysLV5r, wja3o2vx623), dxDJysLV5r);
                            BsUTWEAMAI.OooO00o(o00o0o3, androidx.compose.ui.node.HISPj7KHQ7.R7N8DF4OVS(), dxDJysLV5r);
                            dxDJysLV5r.OooOo0o();
                            C2371HISPj7KHQ7.OooOOOo(0, eyd3OXAZgV4, new o0OoOo0(dxDJysLV5r), dxDJysLV5r, 2058660585);
                            dxDJysLV5r.o0ooOO0(-2137368960);
                            dxDJysLV5r.o0ooOO0(150842644);
                            oOOO0O0O.o000ooo0.OooOOO0.OooOO0o((i2 >> 3) & 14, function24, dxDJysLV5r, false, false);
                            z = true;
                            C2371HISPj7KHQ7.OooOOoo(dxDJysLV5r, false, true, false, false);
                        } else {
                            eyd3OXAZgV.OooOO0();
                            throw null;
                        }
                    } else {
                        z = true;
                    }
                    C2371HISPj7KHQ7.OooOOoo(dxDJysLV5r, false, false, z, false);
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
            OooOoo0.OooOoO0(new BottomNavigationKt$BottomNavigationItemBaselineLayout$3(function23, function24, f2, i3));
        }
    }
}
