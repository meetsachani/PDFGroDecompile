package androidx.compose.material;

import androidx.compose.foundation.layout.C0297OooO0oo;
import androidx.compose.foundation.layout.OooO;
import androidx.compose.foundation.layout.Wja3o2vx62;
import androidx.compose.runtime.BsUTWEAMAI;
import androidx.compose.runtime.DxDJysLV5r;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.OooooOo.C0974OooOoo;
import oOOO0O0O.OooooOo.C0976OooOooO;
import oOOO0O0O.OooooOo.C0992R7N8DF4OVS;
import oOOO0O0O.o000000o.C1079HISPj7KHQ7;
import oOOO0O0O.o000000o.OooO0O0;
import oOOO0O0O.o000000o.OyIbF7L6XB;
import oOOO0O0O.o000000o.eyd3OXAZgV;
import oOOO0O0O.o00000Oo.OooOO0O;
import oOOO0O0O.o0000OO.OooOOO0;
import oOOO0O0O.o0000OOo.C1197HISPj7KHQ7;
import oOOO0O0O.o0000Oo0.o00O0O;
import oOOO0O0O.o0000o0O.OooOOO;
import oOOO0O0O.o000Ooo.C1491Wja3o2vx62;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o00Ooo.C2542OooO;
import oOOO0O0O.o00Ooo.C2551OooOO0;
import oOOO0O0O.o00Ooo.C2560OooOOoo;
import oOOO0O0O.o00Ooo.C2591OoooOo0;
import oOOO0O0O.o00Ooo.C2613o00o0O;
import oOOO0O0O.o00oO0o.C2996DxDJysLV5r;
import oOOO0O0O.o00oO0o.C3036Oooo0oO;
import oOOO0O0O.o00oO0o.C3046OoooOoO;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;
import oOOO0O0O.o00oO0o.o00000O;
import oOOO0O0O.o00oO0o.o0OoOo0;
import oOOO0O0O.o0O0O00.HISPj7KHQ7;
import oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62;
import oOOO0O0O.oO0oOoO0.C8368OooOo0o;
import oOOO0O0O.oOOoOoOO.C9591OooOO0o;
import oOOO0O0O.ooOO.C3551cWbN6pumKk;

final class ChipKt$FilterChip$3 extends Lambda implements Function2<C3061cWbN6pumKk, Integer, Unit> {
    final /* synthetic */ int $$dirty;
    final /* synthetic */ int $$dirty1;
    final /* synthetic */ C2591OoooOo0 $colors;
    final /* synthetic */ Function3<C0974OooOoo, C3061cWbN6pumKk, Integer, Unit> $content;
    final /* synthetic */ o00000O $contentColor;
    final /* synthetic */ boolean $enabled;
    final /* synthetic */ Function2<C3061cWbN6pumKk, Integer, Unit> $leadingIcon;
    final /* synthetic */ boolean $selected;
    final /* synthetic */ Function2<C3061cWbN6pumKk, Integer, Unit> $selectedIcon;
    final /* synthetic */ Function2<C3061cWbN6pumKk, Integer, Unit> $trailingIcon;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ChipKt$FilterChip$3(o00000O o00000o, Function2<? super C3061cWbN6pumKk, ? super Integer, Unit> function2, boolean z, Function2<? super C3061cWbN6pumKk, ? super Integer, Unit> function22, Function2<? super C3061cWbN6pumKk, ? super Integer, Unit> function23, Function3<? super C0974OooOoo, ? super C3061cWbN6pumKk, ? super Integer, Unit> function3, int i, C2591OoooOo0 ooooOo0, boolean z2, int i2) {
        super(2);
        this.$contentColor = o00000o;
        this.$leadingIcon = function2;
        this.$selected = z;
        this.$selectedIcon = function22;
        this.$trailingIcon = function23;
        this.$content = function3;
        this.$$dirty1 = i;
        this.$colors = ooooOo0;
        this.$enabled = z2;
        this.$$dirty = i2;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((C3061cWbN6pumKk) obj, ((Number) obj2).intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(C3061cWbN6pumKk cwbn6pumkk, int i) {
        if ((i & 11) == 2) {
            DxDJysLV5r dxDJysLV5r = (DxDJysLV5r) cwbn6pumkk;
            if (dxDJysLV5r.OoooO0()) {
                dxDJysLV5r.o0OoOo0();
                return;
            }
        }
        final Function2<C3061cWbN6pumKk, Integer, Unit> function2 = this.$leadingIcon;
        final boolean z = this.$selected;
        final Function2<C3061cWbN6pumKk, Integer, Unit> function22 = this.$selectedIcon;
        final Function2<C3061cWbN6pumKk, Integer, Unit> function23 = this.$trailingIcon;
        final Function3<C0974OooOoo, C3061cWbN6pumKk, Integer, Unit> function3 = this.$content;
        final int i2 = this.$$dirty1;
        final C2591OoooOo0 ooooOo0 = this.$colors;
        final boolean z2 = this.$enabled;
        final int i3 = this.$$dirty;
        final o00000O o00000o = this.$contentColor;
        BsUTWEAMAI.Wja3o2vx62(new C3046OoooOoO[]{OooOO0.HISPj7KHQ7().eyd3OXAZgV(Float.valueOf(OooOO0O.OooO0O0(((OooOO0O) this.$contentColor.getValue()).OooO0oo())))}, HISPj7KHQ7.Wja3o2vx62(cwbn6pumkk, 1582291359, new Function2<C3061cWbN6pumKk, Integer, Unit>() {
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                invoke((C3061cWbN6pumKk) obj, ((Number) obj2).intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(C3061cWbN6pumKk cwbn6pumkk, int i) {
                if ((i & 11) == 2) {
                    DxDJysLV5r dxDJysLV5r = (DxDJysLV5r) cwbn6pumkk;
                    if (dxDJysLV5r.OoooO0()) {
                        dxDJysLV5r.o0OoOo0();
                        return;
                    }
                }
                OooOOO Wja3o2vx62 = ((C2613o00o0O) ((DxDJysLV5r) cwbn6pumkk).OooOOOO(C0345OooooOo.Wja3o2vx62())).Wja3o2vx62();
                final Function2<C3061cWbN6pumKk, Integer, Unit> function2 = function2;
                final boolean z = z;
                final Function2<C3061cWbN6pumKk, Integer, Unit> function22 = function22;
                final Function2<C3061cWbN6pumKk, Integer, Unit> function23 = function23;
                final Function3<C0974OooOoo, C3061cWbN6pumKk, Integer, Unit> function3 = function3;
                final int i2 = i2;
                final C2591OoooOo0 ooooOo0 = ooooOo0;
                final boolean z2 = z2;
                final int i3 = i3;
                final o00000O o00000o = o00000o;
                C0341Ooooo00.HISPj7KHQ7(Wja3o2vx62, HISPj7KHQ7.Wja3o2vx62(cwbn6pumkk, -1543702066, new Function2<C3061cWbN6pumKk, Integer, Unit>() {
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((C3061cWbN6pumKk) obj, ((Number) obj2).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(C3061cWbN6pumKk cwbn6pumkk, int i) {
                        C0976OooOooO oooOooO;
                        boolean z;
                        OooO0O0 oooO0O0;
                        if ((i & 11) == 2) {
                            DxDJysLV5r dxDJysLV5r = (DxDJysLV5r) cwbn6pumkk;
                            if (dxDJysLV5r.OoooO0()) {
                                dxDJysLV5r.o0OoOo0();
                                return;
                            }
                        }
                        OyIbF7L6XB oyIbF7L6XB = OyIbF7L6XB.o0000OO0;
                        OooO0O0 OoooO00 = C8368OooOo0o.OoooO00(OooO.eyd3OXAZgV(C2542OooO.HISPj7KHQ7(), 1), (function2 != null || (z && function22 != null)) ? (float) 0 : C2551OooOO0.HorizontalPadding, 0.0f, function23 == null ? C2551OooOO0.HorizontalPadding : (float) 0, 0.0f, 10);
                        C0992R7N8DF4OVS BsUTWEAMAI = Wja3o2vx62.BsUTWEAMAI();
                        eyd3OXAZgV OyIbF7L6XB = C1079HISPj7KHQ7.OyIbF7L6XB();
                        Function2<C3061cWbN6pumKk, Integer, Unit> function2 = function2;
                        boolean z2 = z;
                        Function2<C3061cWbN6pumKk, Integer, Unit> function22 = function22;
                        Function3<C0974OooOoo, C3061cWbN6pumKk, Integer, Unit> function3 = function3;
                        int i2 = i2;
                        Function2<C3061cWbN6pumKk, Integer, Unit> function23 = function23;
                        C2591OoooOo0 ooooOo0 = ooooOo0;
                        boolean z3 = z2;
                        int i3 = i3;
                        o00000O o00000o = o00000o;
                        DxDJysLV5r dxDJysLV5r2 = (DxDJysLV5r) cwbn6pumkk;
                        dxDJysLV5r2.o0ooOO0(693286680);
                        OooOOO0 HISPj7KHQ7 = C0297OooO0oo.HISPj7KHQ7(BsUTWEAMAI, OyIbF7L6XB, dxDJysLV5r2);
                        C1491Wja3o2vx62 wja3o2vx62 = (C1491Wja3o2vx62) C2371HISPj7KHQ7.R7N8DF4OVS(dxDJysLV5r2, -1323940314);
                        LayoutDirection layoutDirection = (LayoutDirection) dxDJysLV5r2.OooOOOO(androidx.compose.ui.platform.OooO0O0.OooO00o());
                        Function2<C3061cWbN6pumKk, Integer, Unit> function24 = function23;
                        o00O0O o00o0o = (o00O0O) dxDJysLV5r2.OooOOOO(androidx.compose.ui.platform.OooO0O0.OooO0o0());
                        C1197HISPj7KHQ7.cWbN6pumKk.getClass();
                        Function3<C0974OooOoo, C3061cWbN6pumKk, Integer, Unit> function32 = function3;
                        Function0 HISPj7KHQ72 = androidx.compose.ui.node.HISPj7KHQ7.HISPj7KHQ7();
                        androidx.compose.runtime.internal.HISPj7KHQ7 eyd3OXAZgV = androidx.compose.ui.layout.DxDJysLV5r.eyd3OXAZgV(OoooO00);
                        int i4 = i2;
                        if (dxDJysLV5r2.Oooo00O() instanceof C2996DxDJysLV5r) {
                            dxDJysLV5r2.o0OOO0o();
                            if (dxDJysLV5r2.Oooo()) {
                                dxDJysLV5r2.OooOOOo(HISPj7KHQ72);
                            } else {
                                dxDJysLV5r2.o00000();
                            }
                            BsUTWEAMAI.OooO00o(layoutDirection, C2371HISPj7KHQ7.OooOOO(dxDJysLV5r2, dxDJysLV5r2, HISPj7KHQ7, dxDJysLV5r2, wja3o2vx62), dxDJysLV5r2);
                            BsUTWEAMAI.OooO00o(o00o0o, androidx.compose.ui.node.HISPj7KHQ7.R7N8DF4OVS(), dxDJysLV5r2);
                            dxDJysLV5r2.OooOo0o();
                            C2371HISPj7KHQ7.OooOOOo(0, eyd3OXAZgV, new o0OoOo0(dxDJysLV5r2), dxDJysLV5r2, 2058660585);
                            dxDJysLV5r2.o0ooOO0(-678309503);
                            C0976OooOooO oooOooO2 = C0976OooOooO.HISPj7KHQ7;
                            dxDJysLV5r2.o0ooOO0(1218705642);
                            dxDJysLV5r2.o0ooOO0(-1943412137);
                            if (function2 != null || (z2 && function22 != null)) {
                                C9591OooOO0o.DxDJysLV5r(OooO.OooO0o(oyIbF7L6XB, C2551OooOO0.LeadingIconStartSpacing), dxDJysLV5r2);
                                dxDJysLV5r2.o0ooOO0(733328855);
                                OooOOO0 eyd3OXAZgV2 = androidx.compose.foundation.layout.BsUTWEAMAI.eyd3OXAZgV(C1079HISPj7KHQ7.OooO0o(), false, dxDJysLV5r2);
                                C1491Wja3o2vx62 wja3o2vx622 = (C1491Wja3o2vx62) C2371HISPj7KHQ7.R7N8DF4OVS(dxDJysLV5r2, -1323940314);
                                LayoutDirection layoutDirection2 = (LayoutDirection) dxDJysLV5r2.OooOOOO(androidx.compose.ui.platform.OooO0O0.OooO00o());
                                o00O0O o00o0o2 = (o00O0O) dxDJysLV5r2.OooOOOO(androidx.compose.ui.platform.OooO0O0.OooO0o0());
                                Function0 HISPj7KHQ73 = androidx.compose.ui.node.HISPj7KHQ7.HISPj7KHQ7();
                                androidx.compose.runtime.internal.HISPj7KHQ7 eyd3OXAZgV3 = androidx.compose.ui.layout.DxDJysLV5r.eyd3OXAZgV(oyIbF7L6XB);
                                oooOooO = oooOooO2;
                                if (dxDJysLV5r2.Oooo00O() instanceof C2996DxDJysLV5r) {
                                    dxDJysLV5r2.o0OOO0o();
                                    if (dxDJysLV5r2.Oooo()) {
                                        dxDJysLV5r2.OooOOOo(HISPj7KHQ73);
                                    } else {
                                        dxDJysLV5r2.o00000();
                                    }
                                    BsUTWEAMAI.OooO00o(layoutDirection2, C2371HISPj7KHQ7.OooOOO(dxDJysLV5r2, dxDJysLV5r2, eyd3OXAZgV2, dxDJysLV5r2, wja3o2vx622), dxDJysLV5r2);
                                    BsUTWEAMAI.OooO00o(o00o0o2, androidx.compose.ui.node.HISPj7KHQ7.R7N8DF4OVS(), dxDJysLV5r2);
                                    dxDJysLV5r2.OooOo0o();
                                    C2371HISPj7KHQ7.OooOOOo(0, eyd3OXAZgV3, new o0OoOo0(dxDJysLV5r2), dxDJysLV5r2, 2058660585);
                                    dxDJysLV5r2.o0ooOO0(-2137368960);
                                    dxDJysLV5r2.o0ooOO0(-626917591);
                                    dxDJysLV5r2.o0ooOO0(649985595);
                                    if (function2 != null) {
                                        C3036Oooo0oO eyd3OXAZgV4 = ((C2560OooOOoo) ooooOo0).eyd3OXAZgV(z3, z2, dxDJysLV5r2);
                                        BsUTWEAMAI.Wja3o2vx62(new C3046OoooOoO[]{OooOO0O.HISPj7KHQ7().eyd3OXAZgV(eyd3OXAZgV4.getValue()), OooOO0.HISPj7KHQ7().eyd3OXAZgV(Float.valueOf(OooOO0O.OooO0O0(((OooOO0O) eyd3OXAZgV4.getValue()).OooO0oo())))}, function2, dxDJysLV5r2, ((i3 >> 21) & 112) | 8);
                                    }
                                    dxDJysLV5r2.OooOo(false);
                                    dxDJysLV5r2.o0ooOO0(-1943411323);
                                    if (!z2 || function22 == null) {
                                        z = false;
                                    } else {
                                        long OooO0oo = ((OooOO0O) o00000o.getValue()).OooO0oo();
                                        dxDJysLV5r2.o0ooOO0(649986426);
                                        if (function2 != null) {
                                            oooO0O0 = C8368OooOo0o.OooOOoo(C4651Wja3o2vx62.OooO0OO(OooO.OyIbF7L6XB(oyIbF7L6XB, C2551OooOO0.SelectedIconContainerSize), ((OooOO0O) o00000o.getValue()).OooO0oo(), C3551cWbN6pumKk.Wja3o2vx62()), C3551cWbN6pumKk.Wja3o2vx62());
                                            OooO0oo = ((OooOO0O) ((C2560OooOOoo) ooooOo0).HISPj7KHQ7(z3, z2, dxDJysLV5r2).getValue()).OooO0oo();
                                        } else {
                                            oooO0O0 = oyIbF7L6XB;
                                        }
                                        dxDJysLV5r2.OooOo(false);
                                        oOOO0O0O.o000000o.DxDJysLV5r BsUTWEAMAI2 = C1079HISPj7KHQ7.BsUTWEAMAI();
                                        dxDJysLV5r2.o0ooOO0(733328855);
                                        OooOOO0 eyd3OXAZgV5 = androidx.compose.foundation.layout.BsUTWEAMAI.eyd3OXAZgV(BsUTWEAMAI2, false, dxDJysLV5r2);
                                        C1491Wja3o2vx62 wja3o2vx623 = (C1491Wja3o2vx62) C2371HISPj7KHQ7.R7N8DF4OVS(dxDJysLV5r2, -1323940314);
                                        LayoutDirection layoutDirection3 = (LayoutDirection) dxDJysLV5r2.OooOOOO(androidx.compose.ui.platform.OooO0O0.OooO00o());
                                        o00O0O o00o0o3 = (o00O0O) dxDJysLV5r2.OooOOOO(androidx.compose.ui.platform.OooO0O0.OooO0o0());
                                        Function0 HISPj7KHQ74 = androidx.compose.ui.node.HISPj7KHQ7.HISPj7KHQ7();
                                        androidx.compose.runtime.internal.HISPj7KHQ7 eyd3OXAZgV6 = androidx.compose.ui.layout.DxDJysLV5r.eyd3OXAZgV(oooO0O0);
                                        if (dxDJysLV5r2.Oooo00O() instanceof C2996DxDJysLV5r) {
                                            dxDJysLV5r2.o0OOO0o();
                                            if (dxDJysLV5r2.Oooo()) {
                                                dxDJysLV5r2.OooOOOo(HISPj7KHQ74);
                                            } else {
                                                dxDJysLV5r2.o00000();
                                            }
                                            BsUTWEAMAI.OooO00o(layoutDirection3, C2371HISPj7KHQ7.OooOOO(dxDJysLV5r2, dxDJysLV5r2, eyd3OXAZgV5, dxDJysLV5r2, wja3o2vx623), dxDJysLV5r2);
                                            BsUTWEAMAI.OooO00o(o00o0o3, androidx.compose.ui.node.HISPj7KHQ7.R7N8DF4OVS(), dxDJysLV5r2);
                                            dxDJysLV5r2.OooOo0o();
                                            C2371HISPj7KHQ7.OooOOOo(0, eyd3OXAZgV6, new o0OoOo0(dxDJysLV5r2), dxDJysLV5r2, 2058660585);
                                            dxDJysLV5r2.o0ooOO0(-2137368960);
                                            dxDJysLV5r2.o0ooOO0(-370889391);
                                            BsUTWEAMAI.Wja3o2vx62(new C3046OoooOoO[]{OooOO0O.HISPj7KHQ7().eyd3OXAZgV(new OooOO0O(OooO0oo))}, function22, dxDJysLV5r2, ((i3 >> 24) & 112) | 8);
                                            z = false;
                                            C2371HISPj7KHQ7.OooOOoo(dxDJysLV5r2, false, false, false, true);
                                            dxDJysLV5r2.OooOo(false);
                                            dxDJysLV5r2.OooOo(false);
                                        } else {
                                            oOOO0O0O.HISPj7KHQ7.eyd3OXAZgV.OooOO0();
                                            throw null;
                                        }
                                    }
                                    C2371HISPj7KHQ7.OooOOoo(dxDJysLV5r2, z, z, z, z);
                                    dxDJysLV5r2.OooOo(true);
                                    dxDJysLV5r2.OooOo(z);
                                    dxDJysLV5r2.OooOo(z);
                                    C9591OooOO0o.DxDJysLV5r(OooO.OooO0o(oyIbF7L6XB, C2551OooOO0.LeadingIconEndSpacing), dxDJysLV5r2);
                                } else {
                                    oOOO0O0O.HISPj7KHQ7.eyd3OXAZgV.OooOO0();
                                    throw null;
                                }
                            } else {
                                oooOooO = oooOooO2;
                                z = false;
                            }
                            dxDJysLV5r2.OooOo(z);
                            function32.invoke(oooOooO, dxDJysLV5r2, Integer.valueOf((i4 & 112) | 6));
                            if (function24 != null) {
                                C9591OooOO0o.DxDJysLV5r(OooO.OooO0o(oyIbF7L6XB, C2551OooOO0.TrailingIconSpacing), dxDJysLV5r2);
                                function24.invoke(dxDJysLV5r2, Integer.valueOf(i4 & 14));
                                C9591OooOO0o.DxDJysLV5r(OooO.OooO0o(oyIbF7L6XB, C2551OooOO0.TrailingIconSpacing), dxDJysLV5r2);
                            }
                            C2371HISPj7KHQ7.OooOOoo(dxDJysLV5r2, false, false, false, true);
                            dxDJysLV5r2.OooOo(false);
                            dxDJysLV5r2.OooOo(false);
                            return;
                        }
                        oOOO0O0O.HISPj7KHQ7.eyd3OXAZgV.OooOO0();
                        throw null;
                    }
                }), cwbn6pumkk, 48);
            }
        }), cwbn6pumkk, 56);
    }
}
