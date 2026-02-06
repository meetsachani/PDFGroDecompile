package androidx.compose.material;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o00Ooo.C2552OooOO0O;
import oOOO0O0O.o00Ooo.C2592OoooOoO;
import oOOO0O0O.o00Ooo.C2613o00o0O;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;

final class MaterialThemeKt$MaterialTheme$2 extends Lambda implements Function2<C3061cWbN6pumKk, Integer, Unit> {
    final /* synthetic */ int $$changed;
    final /* synthetic */ int $$default;
    final /* synthetic */ C2552OooOO0O $colors;
    final /* synthetic */ Function2<C3061cWbN6pumKk, Integer, Unit> $content;
    final /* synthetic */ C2592OoooOoO $shapes;
    final /* synthetic */ C2613o00o0O $typography;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public MaterialThemeKt$MaterialTheme$2(C2552OooOO0O oooOO0O, C2613o00o0O o00o0o, C2592OoooOoO ooooOoO, Function2<? super C3061cWbN6pumKk, ? super Integer, Unit> function2, int i, int i2) {
        super(2);
        this.$colors = oooOO0O;
        this.$typography = o00o0o;
        this.$shapes = ooooOoO;
        this.$content = function2;
        this.$$changed = i;
        this.$$default = i2;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((C3061cWbN6pumKk) obj, ((Number) obj2).intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(C3061cWbN6pumKk cwbn6pumkk, int i) {
        DxDJysLV5r.eyd3OXAZgV(this.$colors, this.$typography, this.$shapes, this.$content, cwbn6pumkk, this.$$changed | 1, this.$$default);
    }
}
