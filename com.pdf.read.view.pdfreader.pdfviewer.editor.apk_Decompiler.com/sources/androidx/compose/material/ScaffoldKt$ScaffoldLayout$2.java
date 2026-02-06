package androidx.compose.material;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.OooooOo.C0971OooOoO;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;

final class ScaffoldKt$ScaffoldLayout$2 extends Lambda implements Function2<C3061cWbN6pumKk, Integer, Unit> {
    final /* synthetic */ int $$changed;
    final /* synthetic */ Function2<C3061cWbN6pumKk, Integer, Unit> $bottomBar;
    final /* synthetic */ Function3<C0971OooOoO, C3061cWbN6pumKk, Integer, Unit> $content;
    final /* synthetic */ Function2<C3061cWbN6pumKk, Integer, Unit> $fab;
    final /* synthetic */ int $fabPosition;
    final /* synthetic */ boolean $isFabDocked;
    final /* synthetic */ Function2<C3061cWbN6pumKk, Integer, Unit> $snackbar;
    final /* synthetic */ Function2<C3061cWbN6pumKk, Integer, Unit> $topBar;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ScaffoldKt$ScaffoldLayout$2(boolean z, int i, Function2<? super C3061cWbN6pumKk, ? super Integer, Unit> function2, Function3<? super C0971OooOoO, ? super C3061cWbN6pumKk, ? super Integer, Unit> function3, Function2<? super C3061cWbN6pumKk, ? super Integer, Unit> function22, Function2<? super C3061cWbN6pumKk, ? super Integer, Unit> function23, Function2<? super C3061cWbN6pumKk, ? super Integer, Unit> function24, int i2) {
        super(2);
        this.$isFabDocked = z;
        this.$fabPosition = i;
        this.$topBar = function2;
        this.$content = function3;
        this.$snackbar = function22;
        this.$fab = function23;
        this.$bottomBar = function24;
        this.$$changed = i2;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((C3061cWbN6pumKk) obj, ((Number) obj2).intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(C3061cWbN6pumKk cwbn6pumkk, int i) {
        Oooo000.HISPj7KHQ7(this.$isFabDocked, this.$fabPosition, this.$topBar, this.$content, this.$snackbar, this.$fab, this.$bottomBar, cwbn6pumkk, this.$$changed | 1);
    }
}
