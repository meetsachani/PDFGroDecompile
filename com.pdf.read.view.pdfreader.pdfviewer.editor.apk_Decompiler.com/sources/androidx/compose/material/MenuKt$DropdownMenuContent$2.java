package androidx.compose.material;

import androidx.compose.foundation.C0290OooO0Oo;
import androidx.compose.foundation.eyd3OXAZgV;
import androidx.compose.foundation.layout.IntrinsicSize;
import androidx.compose.foundation.layout.Wja3o2vx62;
import androidx.compose.foundation.layout.cWbN6pumKk;
import androidx.compose.runtime.BsUTWEAMAI;
import androidx.compose.runtime.DxDJysLV5r;
import androidx.compose.ui.node.HISPj7KHQ7;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.OooooO0.C0911OooO0OO;
import oOOO0O0O.OooooOo.C0947OooO;
import oOOO0O0O.OooooOo.C0956OooOO0;
import oOOO0O0O.OooooOo.C0966OooOo;
import oOOO0O0O.OooooOo.C0967OooOo0;
import oOOO0O0O.OooooOo.C0970OooOo0o;
import oOOO0O0O.o000000o.C1079HISPj7KHQ7;
import oOOO0O0O.o000000o.OooO0O0;
import oOOO0O0O.o0000OO.OooOOO0;
import oOOO0O0O.o0000OOo.C1197HISPj7KHQ7;
import oOOO0O0O.o0000Oo0.o00O0O;
import oOOO0O0O.o000Ooo.C1491Wja3o2vx62;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o00oO0o.C2996DxDJysLV5r;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;
import oOOO0O0O.o00oO0o.o0OoOo0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8368OooOo0o;

final class MenuKt$DropdownMenuContent$2 extends Lambda implements Function2<C3061cWbN6pumKk, Integer, Unit> {
    final /* synthetic */ int $$dirty;
    final /* synthetic */ Function3<C0947OooO, C3061cWbN6pumKk, Integer, Unit> $content;
    final /* synthetic */ OooO0O0 $modifier;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public MenuKt$DropdownMenuContent$2(OooO0O0 oooO0O0, Function3<? super C0947OooO, ? super C3061cWbN6pumKk, ? super Integer, Unit> function3, int i) {
        super(2);
        this.$modifier = oooO0O0;
        this.$content = function3;
        this.$$dirty = i;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((C3061cWbN6pumKk) obj, ((Number) obj2).intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(C3061cWbN6pumKk cwbn6pumkk, int i) {
        OooO0O0 OoooO0O;
        if ((i & 11) == 2) {
            DxDJysLV5r dxDJysLV5r = (DxDJysLV5r) cwbn6pumkk;
            if (dxDJysLV5r.OoooO0()) {
                dxDJysLV5r.o0OoOo0();
                return;
            }
        }
        OooO0O0 Oooo = C8368OooOo0o.Oooo(this.$modifier, 0.0f, C0314OooOo0o.BsUTWEAMAI(), 1);
        IntrinsicSize intrinsicSize = IntrinsicSize.Max;
        C8255OooO0o0.OooOOO0(intrinsicSize, "intrinsicSize");
        int i2 = C0967OooOo0.HISPj7KHQ7[intrinsicSize.ordinal()];
        if (i2 == 1) {
            OoooO0O = Oooo.OoooO0O(C0966OooOo.o0000OO0);
        } else if (i2 == 2) {
            OoooO0O = Oooo.OoooO0O(C0970OooOo0o.o0000OO0);
        } else {
            throw new NoWhenBranchMatchedException();
        }
        OooO0O0 oooO0O0 = OoooO0O;
        C0290OooO0Oo OooO0OO = eyd3OXAZgV.OooO0OO(cwbn6pumkk);
        C8255OooO0o0.OooOOO0(OooO0OO, "state");
        OooO0O0 OooO0Oo = eyd3OXAZgV.OooO0Oo(oooO0O0, OooO0OO, false, (C0911OooO0OO) null, true, true);
        Function3<C0947OooO, C3061cWbN6pumKk, Integer, Unit> function3 = this.$content;
        int i3 = this.$$dirty & 7168;
        DxDJysLV5r dxDJysLV5r2 = (DxDJysLV5r) cwbn6pumkk;
        dxDJysLV5r2.o0ooOO0(-483455358);
        OooOOO0 HISPj7KHQ7 = cWbN6pumKk.HISPj7KHQ7(Wja3o2vx62.R7N8DF4OVS(), C1079HISPj7KHQ7.OooO0O0(), dxDJysLV5r2);
        dxDJysLV5r2.o0ooOO0(-1323940314);
        C1491Wja3o2vx62 wja3o2vx62 = (C1491Wja3o2vx62) dxDJysLV5r2.OooOOOO(androidx.compose.ui.platform.OooO0O0.BsUTWEAMAI());
        LayoutDirection layoutDirection = (LayoutDirection) dxDJysLV5r2.OooOOOO(androidx.compose.ui.platform.OooO0O0.OooO00o());
        o00O0O o00o0o = (o00O0O) dxDJysLV5r2.OooOOOO(androidx.compose.ui.platform.OooO0O0.OooO0o0());
        C1197HISPj7KHQ7.cWbN6pumKk.getClass();
        Function0 HISPj7KHQ72 = HISPj7KHQ7.HISPj7KHQ7();
        androidx.compose.runtime.internal.HISPj7KHQ7 eyd3OXAZgV = androidx.compose.ui.layout.DxDJysLV5r.eyd3OXAZgV(OooO0Oo);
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
            C2371HISPj7KHQ7.OooOOOo(0, eyd3OXAZgV, new o0OoOo0(dxDJysLV5r2), dxDJysLV5r2, 2058660585);
            dxDJysLV5r2.o0ooOO0(-1163856341);
            function3.invoke(C0956OooOO0.HISPj7KHQ7, dxDJysLV5r2, Integer.valueOf(((i3 >> 6) & 112) | 6));
            dxDJysLV5r2.OooOo(false);
            C2371HISPj7KHQ7.OooOOoo(dxDJysLV5r2, false, true, false, false);
            return;
        }
        oOOO0O0O.HISPj7KHQ7.eyd3OXAZgV.OooOO0();
        throw null;
    }
}
