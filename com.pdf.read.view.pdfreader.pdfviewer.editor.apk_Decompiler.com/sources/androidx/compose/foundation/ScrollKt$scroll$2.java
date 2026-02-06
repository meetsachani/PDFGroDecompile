package androidx.compose.foundation;

import androidx.compose.foundation.gestures.OooO0OO;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.runtime.DxDJysLV5r;
import androidx.compose.runtime.R7N8DF4OVS;
import androidx.compose.ui.semantics.eyd3OXAZgV;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.Ooooo0o.C0901SJowARcXwM;
import oOOO0O0O.Ooooo0o.OooOOO;
import oOOO0O0O.OooooO0.C0911OooO0OO;
import oOOO0O0O.o000000o.OooO0O0;
import oOOO0O0O.o000000o.OyIbF7L6XB;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o00oO0o.C3017OooOo;
import oOOO0O0O.o00oO0o.C3058R7N8DF4OVS;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;
import oOOO0O0O.oO0oOO0O.C8252OooO0OO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;

final class ScrollKt$scroll$2 extends Lambda implements Function3<OooO0O0, C3061cWbN6pumKk, Integer, OooO0O0> {
    final /* synthetic */ C0911OooO0OO $flingBehavior;
    final /* synthetic */ boolean $isScrollable;
    final /* synthetic */ boolean $isVertical;
    final /* synthetic */ boolean $reverseScrolling;
    final /* synthetic */ C0290OooO0Oo $state;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ScrollKt$scroll$2(boolean z, C0290OooO0Oo oooO0Oo, boolean z2, C0911OooO0OO oooO0OO, boolean z3) {
        super(3);
        this.$isVertical = z;
        this.$state = oooO0Oo;
        this.$isScrollable = z2;
        this.$flingBehavior = oooO0OO;
        this.$reverseScrolling = z3;
    }

    public final OooO0O0 invoke(OooO0O0 oooO0O0, C3061cWbN6pumKk cwbn6pumkk, int i) {
        C8255OooO0o0.OooOOO0(oooO0O0, "$this$composed");
        DxDJysLV5r dxDJysLV5r = (DxDJysLV5r) cwbn6pumkk;
        dxDJysLV5r.o0ooOO0(1478351300);
        dxDJysLV5r.o0ooOO0(1809802212);
        OooOOO Wja3o2vx62 = Wja3o2vx62.Wja3o2vx62(dxDJysLV5r);
        dxDJysLV5r.OooOo(false);
        Object cWbN6pumKk = C0810OooO0o.cWbN6pumKk(dxDJysLV5r, 773894976, -492369756);
        if (cWbN6pumKk == C3058R7N8DF4OVS.HISPj7KHQ7()) {
            cWbN6pumKk = C2371HISPj7KHQ7.DxDJysLV5r(C3017OooOo.SJowARcXwM(EmptyCoroutineContext.INSTANCE, dxDJysLV5r), dxDJysLV5r);
        }
        dxDJysLV5r.OooOo(false);
        C8365OooOo0 eyd3OXAZgV = ((R7N8DF4OVS) cWbN6pumKk).eyd3OXAZgV();
        dxDJysLV5r.OooOo(false);
        OyIbF7L6XB oyIbF7L6XB = OyIbF7L6XB.o0000OO0;
        OooO0O0 Wja3o2vx622 = eyd3OXAZgV.Wja3o2vx62(oyIbF7L6XB, false, new ScrollKt$scroll$2$semantics$1(this.$reverseScrolling, this.$isVertical, this.$isScrollable, this.$state, eyd3OXAZgV));
        boolean z = this.$isVertical;
        Orientation orientation = z ? Orientation.Vertical : Orientation.Horizontal;
        boolean z2 = this.$reverseScrolling;
        OooO0O0 OoooO0O = C8252OooO0OO.OooOo0(C0901SJowARcXwM.HISPj7KHQ7(Wja3o2vx622, orientation), Wja3o2vx62).OoooO0O(OooO0OO.DxDJysLV5r(oyIbF7L6XB, this.$state, orientation, Wja3o2vx62, this.$isScrollable, (dxDJysLV5r.OooOOOO(androidx.compose.ui.platform.OooO0O0.OooO00o()) != LayoutDirection.Rtl || z) ? !z2 : z2, this.$flingBehavior, this.$state.cWbN6pumKk())).OoooO0O(new C0291OooO0o0(this.$state, this.$reverseScrolling, this.$isVertical, Wja3o2vx62));
        dxDJysLV5r.OooOo(false);
        return OoooO0O;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        return invoke((OooO0O0) obj, (C3061cWbN6pumKk) obj2, ((Number) obj3).intValue());
    }
}
