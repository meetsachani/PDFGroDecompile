package androidx.compose.material;

import androidx.compose.foundation.layout.C0297OooO0oo;
import androidx.compose.foundation.layout.OooO;
import androidx.compose.foundation.layout.Wja3o2vx62;
import androidx.compose.runtime.BsUTWEAMAI;
import androidx.compose.runtime.DxDJysLV5r;
import androidx.compose.ui.node.HISPj7KHQ7;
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
import oOOO0O0O.o000000o.eyd3OXAZgV;
import oOOO0O0O.o0000OO.OooOOO0;
import oOOO0O0O.o0000OOo.C1197HISPj7KHQ7;
import oOOO0O0O.o0000Oo0.o00O0O;
import oOOO0O0O.o000Ooo.C1491Wja3o2vx62;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o00Ooo.C2613o00o0O;
import oOOO0O0O.o00oO0o.C2996DxDJysLV5r;
import oOOO0O0O.o00oO0o.C3046OoooOoO;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;
import oOOO0O0O.o00oO0o.o0OoOo0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8259OooOO0O;
import oOOO0O0O.oOOoOoOO.C9591OooOO0o;

final class AppBarKt$TopAppBar$1 extends Lambda implements Function3<C0974OooOoo, C3061cWbN6pumKk, Integer, Unit> {
    final /* synthetic */ int $$dirty;
    final /* synthetic */ Function3<C0974OooOoo, C3061cWbN6pumKk, Integer, Unit> $actions;
    final /* synthetic */ Function2<C3061cWbN6pumKk, Integer, Unit> $navigationIcon;
    final /* synthetic */ Function2<C3061cWbN6pumKk, Integer, Unit> $title;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public AppBarKt$TopAppBar$1(Function2<? super C3061cWbN6pumKk, ? super Integer, Unit> function2, int i, Function2<? super C3061cWbN6pumKk, ? super Integer, Unit> function22, Function3<? super C0974OooOoo, ? super C3061cWbN6pumKk, ? super Integer, Unit> function3) {
        super(3);
        this.$navigationIcon = function2;
        this.$$dirty = i;
        this.$title = function22;
        this.$actions = function3;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        invoke((C0974OooOoo) obj, (C3061cWbN6pumKk) obj2, ((Number) obj3).intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(C0974OooOoo oooOoo, C3061cWbN6pumKk cwbn6pumkk, int i) {
        int i2;
        C0974OooOoo oooOoo2 = oooOoo;
        C8255OooO0o0.OooOOO0(oooOoo2, "$this$AppBar");
        if ((i & 14) == 0) {
            i2 = i | (((DxDJysLV5r) cwbn6pumkk).OooO0oO(oooOoo2) ? 4 : 2);
        } else {
            i2 = i;
        }
        if ((i2 & 91) == 18) {
            DxDJysLV5r dxDJysLV5r = (DxDJysLV5r) cwbn6pumkk;
            if (dxDJysLV5r.OoooO0()) {
                dxDJysLV5r.o0OoOo0();
                return;
            }
        }
        if (this.$navigationIcon == null) {
            DxDJysLV5r dxDJysLV5r2 = (DxDJysLV5r) cwbn6pumkk;
            dxDJysLV5r2.o0ooOO0(-512812651);
            C9591OooOO0o.DxDJysLV5r(BsUTWEAMAI.TitleInsetWithoutIcon, dxDJysLV5r2);
            dxDJysLV5r2.OooOo(false);
        } else {
            DxDJysLV5r dxDJysLV5r3 = (DxDJysLV5r) cwbn6pumkk;
            dxDJysLV5r3.o0ooOO0(-512812592);
            OooO0O0 R7N8DF4OVS = BsUTWEAMAI.TitleIconModifier;
            eyd3OXAZgV OyIbF7L6XB = C1079HISPj7KHQ7.OyIbF7L6XB();
            Function2<C3061cWbN6pumKk, Integer, Unit> function2 = this.$navigationIcon;
            int i3 = this.$$dirty;
            dxDJysLV5r3.o0ooOO0(693286680);
            OooOOO0 HISPj7KHQ7 = C0297OooO0oo.HISPj7KHQ7(Wja3o2vx62.BsUTWEAMAI(), OyIbF7L6XB, dxDJysLV5r3);
            dxDJysLV5r3.o0ooOO0(-1323940314);
            C1491Wja3o2vx62 wja3o2vx62 = (C1491Wja3o2vx62) dxDJysLV5r3.OooOOOO(androidx.compose.ui.platform.OooO0O0.BsUTWEAMAI());
            LayoutDirection layoutDirection = (LayoutDirection) dxDJysLV5r3.OooOOOO(androidx.compose.ui.platform.OooO0O0.OooO00o());
            o00O0O o00o0o = (o00O0O) dxDJysLV5r3.OooOOOO(androidx.compose.ui.platform.OooO0O0.OooO0o0());
            C1197HISPj7KHQ7.cWbN6pumKk.getClass();
            Function0 HISPj7KHQ72 = HISPj7KHQ7.HISPj7KHQ7();
            androidx.compose.runtime.internal.HISPj7KHQ7 eyd3OXAZgV = androidx.compose.ui.layout.DxDJysLV5r.eyd3OXAZgV(R7N8DF4OVS);
            if (dxDJysLV5r3.Oooo00O() instanceof C2996DxDJysLV5r) {
                dxDJysLV5r3.o0OOO0o();
                if (dxDJysLV5r3.Oooo()) {
                    dxDJysLV5r3.OooOOOo(HISPj7KHQ72);
                } else {
                    dxDJysLV5r3.o00000();
                }
                BsUTWEAMAI.OooO00o(layoutDirection, C2371HISPj7KHQ7.OooOOO(dxDJysLV5r3, dxDJysLV5r3, HISPj7KHQ7, dxDJysLV5r3, wja3o2vx62), dxDJysLV5r3);
                BsUTWEAMAI.OooO00o(o00o0o, HISPj7KHQ7.R7N8DF4OVS(), dxDJysLV5r3);
                dxDJysLV5r3.OooOo0o();
                C2371HISPj7KHQ7.OooOOOo(0, eyd3OXAZgV, new o0OoOo0(dxDJysLV5r3), dxDJysLV5r3, 2058660585);
                dxDJysLV5r3.o0ooOO0(-678309503);
                dxDJysLV5r3.o0ooOO0(1485618042);
                BsUTWEAMAI.Wja3o2vx62(new C3046OoooOoO[]{OooOO0.HISPj7KHQ7().eyd3OXAZgV(Float.valueOf(C8259OooOO0O.OooOooO(dxDJysLV5r3)))}, function2, dxDJysLV5r3, ((i3 >> 3) & 112) | 8);
                C2371HISPj7KHQ7.OooOOoo(dxDJysLV5r3, false, false, false, true);
                dxDJysLV5r3.OooOo(false);
                dxDJysLV5r3.OooOo(false);
                dxDJysLV5r3.OooOo(false);
            } else {
                oOOO0O0O.HISPj7KHQ7.eyd3OXAZgV.OooOO0();
                throw null;
            }
        }
        OooO0O0 HISPj7KHQ73 = C0974OooOoo.HISPj7KHQ7(oooOoo2, OooO.DxDJysLV5r());
        eyd3OXAZgV OyIbF7L6XB2 = C1079HISPj7KHQ7.OyIbF7L6XB();
        Function2<C3061cWbN6pumKk, Integer, Unit> function22 = this.$title;
        int i4 = this.$$dirty;
        DxDJysLV5r dxDJysLV5r4 = (DxDJysLV5r) cwbn6pumkk;
        dxDJysLV5r4.o0ooOO0(693286680);
        OooOOO0 HISPj7KHQ74 = C0297OooO0oo.HISPj7KHQ7(Wja3o2vx62.BsUTWEAMAI(), OyIbF7L6XB2, dxDJysLV5r4);
        dxDJysLV5r4.o0ooOO0(-1323940314);
        C1491Wja3o2vx62 wja3o2vx622 = (C1491Wja3o2vx62) dxDJysLV5r4.OooOOOO(androidx.compose.ui.platform.OooO0O0.BsUTWEAMAI());
        LayoutDirection layoutDirection2 = (LayoutDirection) dxDJysLV5r4.OooOOOO(androidx.compose.ui.platform.OooO0O0.OooO00o());
        o00O0O o00o0o2 = (o00O0O) dxDJysLV5r4.OooOOOO(androidx.compose.ui.platform.OooO0O0.OooO0o0());
        C1197HISPj7KHQ7.cWbN6pumKk.getClass();
        Function0 HISPj7KHQ75 = HISPj7KHQ7.HISPj7KHQ7();
        androidx.compose.runtime.internal.HISPj7KHQ7 eyd3OXAZgV2 = androidx.compose.ui.layout.DxDJysLV5r.eyd3OXAZgV(HISPj7KHQ73);
        if (dxDJysLV5r4.Oooo00O() instanceof C2996DxDJysLV5r) {
            dxDJysLV5r4.o0OOO0o();
            if (dxDJysLV5r4.Oooo()) {
                dxDJysLV5r4.OooOOOo(HISPj7KHQ75);
            } else {
                dxDJysLV5r4.o00000();
            }
            BsUTWEAMAI.OooO00o(layoutDirection2, C2371HISPj7KHQ7.OooOOO(dxDJysLV5r4, dxDJysLV5r4, HISPj7KHQ74, dxDJysLV5r4, wja3o2vx622), dxDJysLV5r4);
            BsUTWEAMAI.OooO00o(o00o0o2, HISPj7KHQ7.R7N8DF4OVS(), dxDJysLV5r4);
            dxDJysLV5r4.OooOo0o();
            C2371HISPj7KHQ7.OooOOOo(0, eyd3OXAZgV2, new o0OoOo0(dxDJysLV5r4), dxDJysLV5r4, 2058660585);
            dxDJysLV5r4.o0ooOO0(-678309503);
            dxDJysLV5r4.o0ooOO0(159489950);
            C0341Ooooo00.HISPj7KHQ7(((C2613o00o0O) dxDJysLV5r4.OooOOOO(C0345OooooOo.Wja3o2vx62())).BsUTWEAMAI(), oOOO0O0O.o0O0O00.HISPj7KHQ7.Wja3o2vx62(dxDJysLV5r4, -2021518195, new AppBarKt$TopAppBar$1$2$1(function22, i4)), dxDJysLV5r4, 48);
            C2371HISPj7KHQ7.OooOOoo(dxDJysLV5r4, false, false, false, true);
            dxDJysLV5r4.OooOo(false);
            dxDJysLV5r4.OooOo(false);
            final Function3<C0974OooOoo, C3061cWbN6pumKk, Integer, Unit> function3 = this.$actions;
            final int i5 = this.$$dirty;
            BsUTWEAMAI.Wja3o2vx62(new C3046OoooOoO[]{OooOO0.HISPj7KHQ7().eyd3OXAZgV(Float.valueOf(C8259OooOO0O.OooOooo(dxDJysLV5r4)))}, oOOO0O0O.o0O0O00.HISPj7KHQ7.Wja3o2vx62(dxDJysLV5r4, 1157662914, new Function2<C3061cWbN6pumKk, Integer, Unit>() {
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
                    OooO0O0 DxDJysLV5r = OooO.DxDJysLV5r();
                    C0992R7N8DF4OVS eyd3OXAZgV = Wja3o2vx62.eyd3OXAZgV();
                    eyd3OXAZgV OyIbF7L6XB = C1079HISPj7KHQ7.OyIbF7L6XB();
                    Function3<C0974OooOoo, C3061cWbN6pumKk, Integer, Unit> function3 = function3;
                    int i2 = (i5 & 7168) | 438;
                    DxDJysLV5r dxDJysLV5r2 = (DxDJysLV5r) cwbn6pumkk;
                    dxDJysLV5r2.o0ooOO0(693286680);
                    OooOOO0 HISPj7KHQ7 = C0297OooO0oo.HISPj7KHQ7(eyd3OXAZgV, OyIbF7L6XB, dxDJysLV5r2);
                    C1491Wja3o2vx62 wja3o2vx62 = (C1491Wja3o2vx62) C2371HISPj7KHQ7.R7N8DF4OVS(dxDJysLV5r2, -1323940314);
                    LayoutDirection layoutDirection = (LayoutDirection) dxDJysLV5r2.OooOOOO(androidx.compose.ui.platform.OooO0O0.OooO00o());
                    o00O0O o00o0o = (o00O0O) dxDJysLV5r2.OooOOOO(androidx.compose.ui.platform.OooO0O0.OooO0o0());
                    C1197HISPj7KHQ7.cWbN6pumKk.getClass();
                    Function0 HISPj7KHQ72 = HISPj7KHQ7.HISPj7KHQ7();
                    androidx.compose.runtime.internal.HISPj7KHQ7 eyd3OXAZgV2 = androidx.compose.ui.layout.DxDJysLV5r.eyd3OXAZgV(DxDJysLV5r);
                    if (dxDJysLV5r2.Oooo00O() instanceof C2996DxDJysLV5r) {
                        dxDJysLV5r2.o0OOO0o();
                        if (dxDJysLV5r2.Oooo()) {
                            dxDJysLV5r2.OooOOOo(HISPj7KHQ72);
                        } else {
                            dxDJysLV5r2.o00000();
                        }
                        BsUTWEAMAI.OooO00o(layoutDirection, C2371HISPj7KHQ7.OooOOO(dxDJysLV5r2, dxDJysLV5r2, HISPj7KHQ7, dxDJysLV5r2, wja3o2vx62), dxDJysLV5r2);
                        BsUTWEAMAI.OooO00o(o00o0o, HISPj7KHQ7.R7N8DF4OVS(), dxDJysLV5r2);
                        dxDJysLV5r2.OooOo0o();
                        C2371HISPj7KHQ7.OooOOOo(0, eyd3OXAZgV2, new o0OoOo0(dxDJysLV5r2), dxDJysLV5r2, 2058660585);
                        dxDJysLV5r2.o0ooOO0(-678309503);
                        function3.invoke(C0976OooOooO.HISPj7KHQ7, dxDJysLV5r2, Integer.valueOf(((i2 >> 6) & 112) | 6));
                        dxDJysLV5r2.OooOo(false);
                        C2371HISPj7KHQ7.OooOOoo(dxDJysLV5r2, false, true, false, false);
                        return;
                    }
                    oOOO0O0O.HISPj7KHQ7.eyd3OXAZgV.OooOO0();
                    throw null;
                }
            }), dxDJysLV5r4, 56);
            return;
        }
        oOOO0O0O.HISPj7KHQ7.eyd3OXAZgV.OooOO0();
        throw null;
    }
}
