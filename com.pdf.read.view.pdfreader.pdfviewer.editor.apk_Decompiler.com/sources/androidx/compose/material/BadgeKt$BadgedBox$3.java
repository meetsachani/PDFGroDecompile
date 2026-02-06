package androidx.compose.material;

import androidx.compose.runtime.BsUTWEAMAI;
import androidx.compose.runtime.C0346OooO0Oo;
import androidx.compose.runtime.DxDJysLV5r;
import androidx.compose.ui.node.HISPj7KHQ7;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.HISPj7KHQ7.eyd3OXAZgV;
import oOOO0O0O.OooooOo.C0952OooO0o;
import oOOO0O0O.OooooOo.C0953OooO0o0;
import oOOO0O0O.o000000o.C1079HISPj7KHQ7;
import oOOO0O0O.o000000o.OooO0O0;
import oOOO0O0O.o000000o.OyIbF7L6XB;
import oOOO0O0O.o0000OO.OooOOO0;
import oOOO0O0O.o0000OOo.C1197HISPj7KHQ7;
import oOOO0O0O.o0000Oo0.o00O0O;
import oOOO0O0O.o000Ooo.C1491Wja3o2vx62;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o00oO0o.C2996DxDJysLV5r;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;
import oOOO0O0O.o00oO0o.o0OoOo0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oOOoOoOO.C9591OooOO0o;

final class BadgeKt$BadgedBox$3 extends Lambda implements Function2<C3061cWbN6pumKk, Integer, Unit> {
    final /* synthetic */ int $$changed;
    final /* synthetic */ int $$default;
    final /* synthetic */ Function3<C0953OooO0o0, C3061cWbN6pumKk, Integer, Unit> $badge;
    final /* synthetic */ Function3<C0953OooO0o0, C3061cWbN6pumKk, Integer, Unit> $content;
    final /* synthetic */ OooO0O0 $modifier;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public BadgeKt$BadgedBox$3(Function3<? super C0953OooO0o0, ? super C3061cWbN6pumKk, ? super Integer, Unit> function3, OooO0O0 oooO0O0, Function3<? super C0953OooO0o0, ? super C3061cWbN6pumKk, ? super Integer, Unit> function32, int i, int i2) {
        super(2);
        this.$badge = function3;
        this.$modifier = oooO0O0;
        this.$content = function32;
        this.$$changed = i;
        this.$$default = i2;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((C3061cWbN6pumKk) obj, ((Number) obj2).intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(C3061cWbN6pumKk cwbn6pumkk, int i) {
        int i2;
        OooO0O0 oooO0O0;
        Function3<C0953OooO0o0, C3061cWbN6pumKk, Integer, Unit> function3 = this.$badge;
        OooO0O0 oooO0O02 = this.$modifier;
        Function3<C0953OooO0o0, C3061cWbN6pumKk, Integer, Unit> function32 = this.$content;
        int i3 = this.$$changed;
        int i4 = i3 | 1;
        int i5 = this.$$default;
        int i6 = cWbN6pumKk.HISPj7KHQ7;
        C8255OooO0o0.OooOOO0(function3, "badge");
        C8255OooO0o0.OooOOO0(function32, "content");
        DxDJysLV5r dxDJysLV5r = (DxDJysLV5r) cwbn6pumkk;
        dxDJysLV5r.o0ooOOo(859805272);
        if ((i5 & 1) != 0) {
            i2 = i3 | 7;
        } else if ((i4 & 14) == 0) {
            i2 = (dxDJysLV5r.OooO0oO(function3) ? 4 : 2) | i4;
        } else {
            i2 = i4;
        }
        int i7 = 2 & i5;
        if (i7 != 0) {
            i2 |= 48;
        } else if ((i4 & 112) == 0) {
            i2 |= dxDJysLV5r.OooO0oO(oooO0O02) ? 32 : 16;
        }
        if ((4 & i5) != 0) {
            i2 |= 384;
        } else if ((i4 & 896) == 0) {
            i2 |= dxDJysLV5r.OooO0oO(function32) ? 256 : 128;
        }
        if ((i2 & 731) != 146 || !dxDJysLV5r.OoooO0()) {
            OyIbF7L6XB oyIbF7L6XB = OyIbF7L6XB.o0000OO0;
            if (i7 != 0) {
                oooO0O02 = oyIbF7L6XB;
            }
            HISPj7KHQ7 hISPj7KHQ7 = HISPj7KHQ7.eyd3OXAZgV;
            C1491Wja3o2vx62 wja3o2vx62 = (C1491Wja3o2vx62) C2371HISPj7KHQ7.R7N8DF4OVS(dxDJysLV5r, -1323940314);
            LayoutDirection layoutDirection = (LayoutDirection) dxDJysLV5r.OooOOOO(androidx.compose.ui.platform.OooO0O0.OooO00o());
            o00O0O o00o0o = (o00O0O) dxDJysLV5r.OooOOOO(androidx.compose.ui.platform.OooO0O0.OooO0o0());
            C1197HISPj7KHQ7.cWbN6pumKk.getClass();
            Function0 HISPj7KHQ7 = HISPj7KHQ7.HISPj7KHQ7();
            androidx.compose.runtime.internal.HISPj7KHQ7 eyd3OXAZgV = androidx.compose.ui.layout.DxDJysLV5r.eyd3OXAZgV(oooO0O02);
            if (dxDJysLV5r.Oooo00O() instanceof C2996DxDJysLV5r) {
                dxDJysLV5r.o0OOO0o();
                if (dxDJysLV5r.Oooo()) {
                    dxDJysLV5r.OooOOOo(HISPj7KHQ7);
                } else {
                    dxDJysLV5r.o00000();
                }
                dxDJysLV5r.OooOOoo();
                BsUTWEAMAI.OooO00o(hISPj7KHQ7, HISPj7KHQ7.DxDJysLV5r(), dxDJysLV5r);
                BsUTWEAMAI.OooO00o(wja3o2vx62, HISPj7KHQ7.Wja3o2vx62(), dxDJysLV5r);
                BsUTWEAMAI.OooO00o(layoutDirection, HISPj7KHQ7.eyd3OXAZgV(), dxDJysLV5r);
                BsUTWEAMAI.OooO00o(o00o0o, HISPj7KHQ7.R7N8DF4OVS(), dxDJysLV5r);
                dxDJysLV5r.OooOo0o();
                C2371HISPj7KHQ7.OooOOOo(0, eyd3OXAZgV, new o0OoOo0(dxDJysLV5r), dxDJysLV5r, 2058660585);
                dxDJysLV5r.o0ooOO0(1799938959);
                OooO0O0 OooOoO = C9591OooOO0o.OooOoO(oyIbF7L6XB, "anchor");
                oOOO0O0O.o000000o.DxDJysLV5r BsUTWEAMAI = C1079HISPj7KHQ7.BsUTWEAMAI();
                int i8 = ((i2 << 3) & 7168) | 54;
                dxDJysLV5r.o0ooOO0(733328855);
                OooOOO0 eyd3OXAZgV2 = androidx.compose.foundation.layout.BsUTWEAMAI.eyd3OXAZgV(BsUTWEAMAI, false, dxDJysLV5r);
                C1491Wja3o2vx62 wja3o2vx622 = (C1491Wja3o2vx62) C2371HISPj7KHQ7.R7N8DF4OVS(dxDJysLV5r, -1323940314);
                LayoutDirection layoutDirection2 = (LayoutDirection) dxDJysLV5r.OooOOOO(androidx.compose.ui.platform.OooO0O0.OooO00o());
                o00O0O o00o0o2 = (o00O0O) dxDJysLV5r.OooOOOO(androidx.compose.ui.platform.OooO0O0.OooO0o0());
                Function0 HISPj7KHQ72 = HISPj7KHQ7.HISPj7KHQ7();
                androidx.compose.runtime.internal.HISPj7KHQ7 eyd3OXAZgV3 = androidx.compose.ui.layout.DxDJysLV5r.eyd3OXAZgV(OooOoO);
                OooO0O0 oooO0O03 = oooO0O02;
                if (dxDJysLV5r.Oooo00O() instanceof C2996DxDJysLV5r) {
                    dxDJysLV5r.o0OOO0o();
                    if (dxDJysLV5r.Oooo()) {
                        dxDJysLV5r.OooOOOo(HISPj7KHQ72);
                    } else {
                        dxDJysLV5r.o00000();
                    }
                    BsUTWEAMAI.OooO00o(layoutDirection2, C2371HISPj7KHQ7.OooOOO(dxDJysLV5r, dxDJysLV5r, eyd3OXAZgV2, dxDJysLV5r, wja3o2vx622), dxDJysLV5r);
                    BsUTWEAMAI.OooO00o(o00o0o2, HISPj7KHQ7.R7N8DF4OVS(), dxDJysLV5r);
                    dxDJysLV5r.OooOo0o();
                    C2371HISPj7KHQ7.OooOOOo(0, eyd3OXAZgV3, new o0OoOo0(dxDJysLV5r), dxDJysLV5r, 2058660585);
                    dxDJysLV5r.o0ooOO0(-2137368960);
                    C0952OooO0o oooO0o = C0952OooO0o.HISPj7KHQ7;
                    function32.invoke(oooO0o, dxDJysLV5r, Integer.valueOf(((i8 >> 6) & 112) | 6));
                    dxDJysLV5r.OooOo(false);
                    C2371HISPj7KHQ7.OooOOoo(dxDJysLV5r, false, true, false, false);
                    OooO0O0 OooOoO2 = C9591OooOO0o.OooOoO(oyIbF7L6XB, "badge");
                    int i9 = ((i2 << 9) & 7168) | 6;
                    OooOOO0 OooOOOO = C2371HISPj7KHQ7.OooOOOO(dxDJysLV5r, 733328855, false, dxDJysLV5r, -1323940314);
                    C1491Wja3o2vx62 wja3o2vx623 = (C1491Wja3o2vx62) dxDJysLV5r.OooOOOO(androidx.compose.ui.platform.OooO0O0.BsUTWEAMAI());
                    LayoutDirection layoutDirection3 = (LayoutDirection) dxDJysLV5r.OooOOOO(androidx.compose.ui.platform.OooO0O0.OooO00o());
                    o00O0O o00o0o3 = (o00O0O) dxDJysLV5r.OooOOOO(androidx.compose.ui.platform.OooO0O0.OooO0o0());
                    Function0 HISPj7KHQ73 = HISPj7KHQ7.HISPj7KHQ7();
                    androidx.compose.runtime.internal.HISPj7KHQ7 eyd3OXAZgV4 = androidx.compose.ui.layout.DxDJysLV5r.eyd3OXAZgV(OooOoO2);
                    if (dxDJysLV5r.Oooo00O() instanceof C2996DxDJysLV5r) {
                        dxDJysLV5r.o0OOO0o();
                        if (dxDJysLV5r.Oooo()) {
                            dxDJysLV5r.OooOOOo(HISPj7KHQ73);
                        } else {
                            dxDJysLV5r.o00000();
                        }
                        BsUTWEAMAI.OooO00o(layoutDirection3, C2371HISPj7KHQ7.OooOOO(dxDJysLV5r, dxDJysLV5r, OooOOOO, dxDJysLV5r, wja3o2vx623), dxDJysLV5r);
                        BsUTWEAMAI.OooO00o(o00o0o3, HISPj7KHQ7.R7N8DF4OVS(), dxDJysLV5r);
                        dxDJysLV5r.OooOo0o();
                        C2371HISPj7KHQ7.OooOOOo(0, eyd3OXAZgV4, new o0OoOo0(dxDJysLV5r), dxDJysLV5r, 2058660585);
                        dxDJysLV5r.o0ooOO0(-2137368960);
                        function3.invoke(oooO0o, dxDJysLV5r, Integer.valueOf(((i9 >> 6) & 112) | 6));
                        dxDJysLV5r.OooOo(false);
                        C2371HISPj7KHQ7.OooOOoo(dxDJysLV5r, false, true, false, false);
                        C2371HISPj7KHQ7.OooOOoo(dxDJysLV5r, false, false, true, false);
                        oooO0O0 = oooO0O03;
                    } else {
                        eyd3OXAZgV.OooOO0();
                        throw null;
                    }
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
            oooO0O0 = oooO0O02;
        }
        C0346OooO0Oo OooOoo0 = dxDJysLV5r.OooOoo0();
        if (OooOoo0 != null) {
            OooOoo0.OooOoO0(new BadgeKt$BadgedBox$3(function3, oooO0O0, function32, i4, i5));
        }
    }
}
