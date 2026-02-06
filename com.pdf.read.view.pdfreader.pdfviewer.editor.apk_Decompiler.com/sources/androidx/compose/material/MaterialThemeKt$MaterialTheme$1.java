package androidx.compose.material;

import androidx.compose.runtime.DxDJysLV5r;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o0000o0O.OooOOO;
import oOOO0O0O.o00Ooo.C2613o00o0O;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;
import oOOO0O0O.o0O0O00.HISPj7KHQ7;

final class MaterialThemeKt$MaterialTheme$1 extends Lambda implements Function2<C3061cWbN6pumKk, Integer, Unit> {
    final /* synthetic */ int $$dirty;
    final /* synthetic */ Function2<C3061cWbN6pumKk, Integer, Unit> $content;
    final /* synthetic */ C2613o00o0O $typography;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public MaterialThemeKt$MaterialTheme$1(C2613o00o0O o00o0o, Function2<? super C3061cWbN6pumKk, ? super Integer, Unit> function2, int i) {
        super(2);
        this.$typography = o00o0o;
        this.$content = function2;
        this.$$dirty = i;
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
        OooOOO HISPj7KHQ7 = this.$typography.HISPj7KHQ7();
        final Function2<C3061cWbN6pumKk, Integer, Unit> function2 = this.$content;
        final int i2 = this.$$dirty;
        C0341Ooooo00.HISPj7KHQ7(HISPj7KHQ7, HISPj7KHQ7.Wja3o2vx62(cwbn6pumkk, 181426554, new Function2<C3061cWbN6pumKk, Integer, Unit>() {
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
                DxDJysLV5r.DxDJysLV5r(function2, cwbn6pumkk, (i2 >> 9) & 14);
            }
        }), cwbn6pumkk, 48);
    }
}
