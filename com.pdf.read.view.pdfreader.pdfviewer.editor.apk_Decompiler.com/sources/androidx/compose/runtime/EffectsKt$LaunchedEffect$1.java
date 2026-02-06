package androidx.compose.runtime;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o00oO0o.C3048Ooooo00;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

final class EffectsKt$LaunchedEffect$1 extends Lambda implements Function2<C3061cWbN6pumKk, Integer, Unit> {
    final /* synthetic */ int $$changed;
    final /* synthetic */ Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> $block;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public EffectsKt$LaunchedEffect$1(Function2<? super C8365OooOo0, ? super C9872eyd3OXAZgV<? super Unit>, ? extends Object> function2, int i) {
        super(2);
        this.$block = function2;
        this.$$changed = i;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((C3061cWbN6pumKk) obj, ((Number) obj2).intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(C3061cWbN6pumKk cwbn6pumkk, int i) {
        Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> function2 = this.$block;
        int HISPj7KHQ7 = C3048Ooooo00.HISPj7KHQ7(this.$$changed | 1);
        DxDJysLV5r dxDJysLV5r = (DxDJysLV5r) cwbn6pumkk;
        dxDJysLV5r.o0ooOOo(-805415771);
        if ((HISPj7KHQ7 & 1) != 0 || !dxDJysLV5r.OoooO0()) {
            throw new IllegalStateException("LaunchedEffect must provide one or more 'key' parameters that define the identity of the LaunchedEffect and determine when its previous effect coroutine should be cancelled and a new effect launched for the new key.".toString());
        }
        dxDJysLV5r.o0OoOo0();
        C0346OooO0Oo OooOoo0 = dxDJysLV5r.OooOoo0();
        if (OooOoo0 != null) {
            OooOoo0.OooOoO0(new EffectsKt$LaunchedEffect$1(function2, HISPj7KHQ7));
        }
    }
}
