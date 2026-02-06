package androidx.compose.foundation.text;

import androidx.compose.foundation.text.selection.SJowARcXwM;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;

final class CoreTextFieldKt$TextFieldCursorHandle$3 extends Lambda implements Function2<C3061cWbN6pumKk, Integer, Unit> {
    final /* synthetic */ int $$changed;
    final /* synthetic */ SJowARcXwM $manager;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public CoreTextFieldKt$TextFieldCursorHandle$3(SJowARcXwM sJowARcXwM, int i) {
        super(2);
        this.$manager = sJowARcXwM;
        this.$$changed = i;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((C3061cWbN6pumKk) obj, ((Number) obj2).intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(C3061cWbN6pumKk cwbn6pumkk, int i) {
        Wja3o2vx62.OyIbF7L6XB(this.$manager, cwbn6pumkk, this.$$changed | 1);
    }
}
