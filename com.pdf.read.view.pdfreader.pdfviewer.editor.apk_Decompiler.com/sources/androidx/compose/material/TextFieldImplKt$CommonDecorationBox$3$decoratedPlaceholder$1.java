package androidx.compose.material;

import androidx.compose.runtime.BsUTWEAMAI;
import androidx.compose.runtime.DxDJysLV5r;
import androidx.compose.ui.node.HISPj7KHQ7;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.HISPj7KHQ7.eyd3OXAZgV;
import oOOO0O0O.o000000o.OooO0O0;
import oOOO0O0O.o00000Oo.OooOO0O;
import oOOO0O0O.o0000OO.OooOOO0;
import oOOO0O0O.o0000OOo.C1197HISPj7KHQ7;
import oOOO0O0O.o0000Oo0.o00O0O;
import oOOO0O0O.o000Ooo.C1491Wja3o2vx62;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o00Ooo.C2564OooOo0O;
import oOOO0O0O.o00Ooo.C2610o00O0O;
import oOOO0O0O.o00Ooo.C2613o00o0O;
import oOOO0O0O.o00oO0o.C2996DxDJysLV5r;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;
import oOOO0O0O.o00oO0o.o0OoOo0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7;

public final class TextFieldImplKt$CommonDecorationBox$3$decoratedPlaceholder$1 extends Lambda implements Function3<OooO0O0, C3061cWbN6pumKk, Integer, Unit> {
    final /* synthetic */ int $$dirty;
    final /* synthetic */ int $$dirty1;
    final /* synthetic */ C2610o00O0O $colors;
    final /* synthetic */ boolean $enabled;
    final /* synthetic */ Function2<C3061cWbN6pumKk, Integer, Unit> $placeholder;
    final /* synthetic */ float $placeholderAlphaProgress;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public TextFieldImplKt$CommonDecorationBox$3$decoratedPlaceholder$1(float f, C2610o00O0O o00o0o, boolean z, int i, int i2, Function2<? super C3061cWbN6pumKk, ? super Integer, Unit> function2) {
        super(3);
        this.$placeholderAlphaProgress = f;
        this.$colors = o00o0o;
        this.$enabled = z;
        this.$$dirty = i;
        this.$$dirty1 = i2;
        this.$placeholder = function2;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        invoke((OooO0O0) obj, (C3061cWbN6pumKk) obj2, ((Number) obj3).intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(OooO0O0 oooO0O0, C3061cWbN6pumKk cwbn6pumkk, int i) {
        C8255OooO0o0.OooOOO0(oooO0O0, "modifier");
        if ((i & 14) == 0) {
            i |= ((DxDJysLV5r) cwbn6pumkk).OooO0oO(oooO0O0) ? 4 : 2;
        }
        if ((i & 91) == 18) {
            DxDJysLV5r dxDJysLV5r = (DxDJysLV5r) cwbn6pumkk;
            if (dxDJysLV5r.OoooO0()) {
                dxDJysLV5r.o0OoOo0();
                return;
            }
        }
        OooO0O0 OooO0OO = C8275HISPj7KHQ7.OooO0OO(oooO0O0, this.$placeholderAlphaProgress);
        C2610o00O0O o00o0o = this.$colors;
        boolean z = this.$enabled;
        int i2 = this.$$dirty;
        Function2<C3061cWbN6pumKk, Integer, Unit> function2 = this.$placeholder;
        DxDJysLV5r dxDJysLV5r2 = (DxDJysLV5r) cwbn6pumkk;
        OooOOO0 OooOOOO = C2371HISPj7KHQ7.OooOOOO(dxDJysLV5r2, 733328855, false, dxDJysLV5r2, -1323940314);
        C1491Wja3o2vx62 wja3o2vx62 = (C1491Wja3o2vx62) dxDJysLV5r2.OooOOOO(androidx.compose.ui.platform.OooO0O0.BsUTWEAMAI());
        LayoutDirection layoutDirection = (LayoutDirection) dxDJysLV5r2.OooOOOO(androidx.compose.ui.platform.OooO0O0.OooO00o());
        o00O0O o00o0o2 = (o00O0O) dxDJysLV5r2.OooOOOO(androidx.compose.ui.platform.OooO0O0.OooO0o0());
        C1197HISPj7KHQ7.cWbN6pumKk.getClass();
        Function0 HISPj7KHQ7 = HISPj7KHQ7.HISPj7KHQ7();
        androidx.compose.runtime.internal.HISPj7KHQ7 eyd3OXAZgV = androidx.compose.ui.layout.DxDJysLV5r.eyd3OXAZgV(OooO0OO);
        if (dxDJysLV5r2.Oooo00O() instanceof C2996DxDJysLV5r) {
            dxDJysLV5r2.o0OOO0o();
            if (dxDJysLV5r2.Oooo()) {
                dxDJysLV5r2.OooOOOo(HISPj7KHQ7);
            } else {
                dxDJysLV5r2.o00000();
            }
            BsUTWEAMAI.OooO00o(layoutDirection, C2371HISPj7KHQ7.OooOOO(dxDJysLV5r2, dxDJysLV5r2, OooOOOO, dxDJysLV5r2, wja3o2vx62), dxDJysLV5r2);
            BsUTWEAMAI.OooO00o(o00o0o2, HISPj7KHQ7.R7N8DF4OVS(), dxDJysLV5r2);
            dxDJysLV5r2.OooOo0o();
            C2371HISPj7KHQ7.OooOOOo(0, eyd3OXAZgV, new o0OoOo0(dxDJysLV5r2), dxDJysLV5r2, 2058660585);
            dxDJysLV5r2.o0ooOO0(-2137368960);
            dxDJysLV5r2.o0ooOO0(1188063364);
            C0336OoooOOO.Wja3o2vx62(((OooOO0O) ((C2564OooOo0O) o00o0o).R7N8DF4OVS(z, dxDJysLV5r2).getValue()).OooO0oo(), ((C2613o00o0O) dxDJysLV5r2.OooOOOO(C0345OooooOo.Wja3o2vx62())).cWbN6pumKk(), (Float) null, function2, dxDJysLV5r2, (i2 >> 6) & 7168, 4);
            C2371HISPj7KHQ7.OooOOoo(dxDJysLV5r2, false, false, false, true);
            dxDJysLV5r2.OooOo(false);
            dxDJysLV5r2.OooOo(false);
            return;
        }
        eyd3OXAZgV.OooOO0();
        throw null;
    }
}
