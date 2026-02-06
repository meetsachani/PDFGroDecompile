package androidx.compose.material;

import androidx.compose.runtime.DxDJysLV5r;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;
import oOOO0O0O.o00oO0o.o00000O;

final class BottomNavigationKt$BottomNavigationTransition$1 extends Lambda implements Function2<C3061cWbN6pumKk, Integer, Unit> {
    final /* synthetic */ int $$dirty;
    final /* synthetic */ o00000O $animationProgress$delegate;
    final /* synthetic */ Function3<Float, C3061cWbN6pumKk, Integer, Unit> $content;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public BottomNavigationKt$BottomNavigationTransition$1(Function3<? super Float, ? super C3061cWbN6pumKk, ? super Integer, Unit> function3, int i, o00000O o00000o) {
        super(2);
        this.$content = function3;
        this.$$dirty = i;
        this.$animationProgress$delegate = o00000o;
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
        Function3<Float, C3061cWbN6pumKk, Integer, Unit> function3 = this.$content;
        o00000O o00000o = this.$animationProgress$delegate;
        int i2 = OyIbF7L6XB.HISPj7KHQ7;
        function3.invoke(Float.valueOf(((Number) o00000o.getValue()).floatValue()), cwbn6pumkk, Integer.valueOf((this.$$dirty >> 6) & 112));
    }
}
