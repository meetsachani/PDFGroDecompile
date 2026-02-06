package androidx.compose.foundation.text.selection;

import androidx.compose.runtime.BsUTWEAMAI;
import androidx.compose.runtime.C0346OooO0Oo;
import androidx.compose.runtime.DxDJysLV5r;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o00oO0o.C3046OoooOoO;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class SelectionContainerKt$DisableSelection$1 extends Lambda implements Function2<C3061cWbN6pumKk, Integer, Unit> {
    final /* synthetic */ int $$changed;
    final /* synthetic */ Function2<C3061cWbN6pumKk, Integer, Unit> $content;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public SelectionContainerKt$DisableSelection$1(Function2<? super C3061cWbN6pumKk, ? super Integer, Unit> function2, int i) {
        super(2);
        this.$content = function2;
        this.$$changed = i;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((C3061cWbN6pumKk) obj, ((Number) obj2).intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(C3061cWbN6pumKk cwbn6pumkk, int i) {
        int i2;
        Function2<C3061cWbN6pumKk, Integer, Unit> function2 = this.$content;
        int i3 = this.$$changed | 1;
        C8255OooO0o0.OooOOO0(function2, "content");
        DxDJysLV5r dxDJysLV5r = (DxDJysLV5r) cwbn6pumkk;
        dxDJysLV5r.o0ooOOo(336063542);
        if ((i3 & 14) == 0) {
            i2 = (dxDJysLV5r.OooO0oO(function2) ? 4 : 2) | i3;
        } else {
            i2 = i3;
        }
        if ((i2 & 11) != 2 || !dxDJysLV5r.OoooO0()) {
            BsUTWEAMAI.Wja3o2vx62(new C3046OoooOoO[]{R7N8DF4OVS.HISPj7KHQ7().eyd3OXAZgV((Object) null)}, function2, dxDJysLV5r, ((i2 << 3) & 112) | 8);
        } else {
            dxDJysLV5r.o0OoOo0();
        }
        C0346OooO0Oo OooOoo0 = dxDJysLV5r.OooOoo0();
        if (OooOoo0 != null) {
            OooOoo0.OooOoO0(new SelectionContainerKt$DisableSelection$1(function2, i3));
        }
    }
}
