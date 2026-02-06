package androidx.compose.material;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.OooooOo.C0971OooOoO;
import oOOO0O0O.o000000o.OooO0O0;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;

final class TextFieldKt$TextFieldLayout$2 extends Lambda implements Function2<C3061cWbN6pumKk, Integer, Unit> {
    final /* synthetic */ int $$changed;
    final /* synthetic */ float $animationProgress;
    final /* synthetic */ Function2<C3061cWbN6pumKk, Integer, Unit> $label;
    final /* synthetic */ Function2<C3061cWbN6pumKk, Integer, Unit> $leading;
    final /* synthetic */ OooO0O0 $modifier;
    final /* synthetic */ C0971OooOoO $paddingValues;
    final /* synthetic */ Function3<OooO0O0, C3061cWbN6pumKk, Integer, Unit> $placeholder;
    final /* synthetic */ boolean $singleLine;
    final /* synthetic */ Function2<C3061cWbN6pumKk, Integer, Unit> $textField;
    final /* synthetic */ Function2<C3061cWbN6pumKk, Integer, Unit> $trailing;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public TextFieldKt$TextFieldLayout$2(OooO0O0 oooO0O0, Function2<? super C3061cWbN6pumKk, ? super Integer, Unit> function2, Function2<? super C3061cWbN6pumKk, ? super Integer, Unit> function22, Function3<? super OooO0O0, ? super C3061cWbN6pumKk, ? super Integer, Unit> function3, Function2<? super C3061cWbN6pumKk, ? super Integer, Unit> function23, Function2<? super C3061cWbN6pumKk, ? super Integer, Unit> function24, boolean z, float f, C0971OooOoO oooOoO, int i) {
        super(2);
        this.$modifier = oooO0O0;
        this.$textField = function2;
        this.$label = function22;
        this.$placeholder = function3;
        this.$leading = function23;
        this.$trailing = function24;
        this.$singleLine = z;
        this.$animationProgress = f;
        this.$paddingValues = oooOoO;
        this.$$changed = i;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((C3061cWbN6pumKk) obj, ((Number) obj2).intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(C3061cWbN6pumKk cwbn6pumkk, int i) {
        C0337OoooOOo.HISPj7KHQ7(this.$modifier, this.$textField, this.$label, this.$placeholder, this.$leading, this.$trailing, this.$singleLine, this.$animationProgress, this.$paddingValues, cwbn6pumkk, this.$$changed | 1);
    }
}
