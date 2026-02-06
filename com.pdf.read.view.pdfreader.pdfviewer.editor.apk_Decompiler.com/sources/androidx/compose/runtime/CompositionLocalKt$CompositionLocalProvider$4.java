package androidx.compose.runtime;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o00oO0o.C3008OooOO0O;
import oOOO0O0O.o00oO0o.C3048Ooooo00;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;

final class CompositionLocalKt$CompositionLocalProvider$4 extends Lambda implements Function2<C3061cWbN6pumKk, Integer, Unit> {
    final /* synthetic */ int $$changed;
    final /* synthetic */ Function2<C3061cWbN6pumKk, Integer, Unit> $content;
    final /* synthetic */ C3008OooOO0O $context;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public CompositionLocalKt$CompositionLocalProvider$4(C3008OooOO0O oooOO0O, Function2<? super C3061cWbN6pumKk, ? super Integer, Unit> function2, int i) {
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
        int HISPj7KHQ7 = C3048Ooooo00.HISPj7KHQ7(this.$$changed | 1);
        DxDJysLV5r dxDJysLV5r = (DxDJysLV5r) cwbn6pumkk;
        dxDJysLV5r.o0ooOOo(1853897736);
        if ((HISPj7KHQ7 & 6) == 0) {
            i2 = (dxDJysLV5r.OooO0oO((Object) null) ? 4 : 2) | HISPj7KHQ7;
        } else {
            i2 = HISPj7KHQ7;
        }
        if ((HISPj7KHQ7 & 48) == 0) {
            i2 |= dxDJysLV5r.OooO(function2) ? 32 : 16;
        }
        if ((i2 & 19) != 18 || !dxDJysLV5r.OoooO0()) {
            throw null;
        }
        dxDJysLV5r.o0OoOo0();
        C0346OooO0Oo OooOoo0 = dxDJysLV5r.OooOoo0();
        if (OooOoo0 != null) {
            OooOoo0.OooOoO0(new CompositionLocalKt$CompositionLocalProvider$4((C3008OooOO0O) null, function2, HISPj7KHQ7));
        }
    }
}
