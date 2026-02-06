package androidx.compose.ui.layout;

import androidx.compose.runtime.C0346OooO0Oo;
import androidx.compose.runtime.DxDJysLV5r;
import androidx.compose.ui.node.BsUTWEAMAI;
import androidx.compose.ui.node.HISPj7KHQ7;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.HISPj7KHQ7.eyd3OXAZgV;
import oOOO0O0O.o0000OO.C1194Oooo00o;
import oOOO0O0O.o0000OOo.C1197HISPj7KHQ7;
import oOOO0O0O.o00oO0o.C2996DxDJysLV5r;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class TestModifierUpdaterKt$TestModifierUpdaterLayout$2 extends Lambda implements Function2<C3061cWbN6pumKk, Integer, Unit> {
    final /* synthetic */ int $$changed;
    final /* synthetic */ Function1<C1194Oooo00o, Unit> $onAttached;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public TestModifierUpdaterKt$TestModifierUpdaterLayout$2(Function1<? super C1194Oooo00o, Unit> function1, int i) {
        super(2);
        this.$onAttached = function1;
        this.$$changed = i;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((C3061cWbN6pumKk) obj, ((Number) obj2).intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(C3061cWbN6pumKk cwbn6pumkk, int i) {
        int i2;
        Function1<C1194Oooo00o, Unit> function1 = this.$onAttached;
        int i3 = this.$$changed | 1;
        C8255OooO0o0.OooOOO0(function1, "onAttached");
        DxDJysLV5r dxDJysLV5r = (DxDJysLV5r) cwbn6pumkk;
        dxDJysLV5r.o0ooOOo(-1673066036);
        if ((i3 & 14) == 0) {
            i2 = (dxDJysLV5r.OooO0oO(function1) ? 4 : 2) | i3;
        } else {
            i2 = i3;
        }
        if ((i2 & 11) != 2 || !dxDJysLV5r.OoooO0()) {
            OooO0O0 oooO0O0 = OooO0O0.HISPj7KHQ7;
            Function0 SJowARcXwM = BsUTWEAMAI.Constructor;
            dxDJysLV5r.o0ooOO0(1886828752);
            if (dxDJysLV5r.Oooo00O() instanceof C2996DxDJysLV5r) {
                dxDJysLV5r.o00o0O();
                if (dxDJysLV5r.Oooo()) {
                    dxDJysLV5r.OooOOOo(new TestModifierUpdaterKt$TestModifierUpdaterLayout$$inlined$ComposeNode$1(SJowARcXwM));
                } else {
                    dxDJysLV5r.o00000();
                }
                C1197HISPj7KHQ7.cWbN6pumKk.getClass();
                androidx.compose.runtime.BsUTWEAMAI.OooO00o(oooO0O0, HISPj7KHQ7.DxDJysLV5r(), dxDJysLV5r);
                androidx.compose.runtime.BsUTWEAMAI.R7N8DF4OVS(new TestModifierUpdaterKt$TestModifierUpdaterLayout$1$1(function1), dxDJysLV5r);
                dxDJysLV5r.OooOo(true);
                dxDJysLV5r.OooOo(false);
            } else {
                eyd3OXAZgV.OooOO0();
                throw null;
            }
        } else {
            dxDJysLV5r.o0OoOo0();
        }
        C0346OooO0Oo OooOoo0 = dxDJysLV5r.OooOoo0();
        if (OooOoo0 != null) {
            OooOoo0.OooOoO0(new TestModifierUpdaterKt$TestModifierUpdaterLayout$2(function1, i3));
        }
    }
}
