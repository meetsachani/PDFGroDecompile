package androidx.compose.foundation.text;

import androidx.compose.foundation.text.selection.SJowARcXwM;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;

final class CoreTextFieldKt$SelectionToolbarAndHandles$2 extends Lambda implements Function2<C3061cWbN6pumKk, Integer, Unit> {
    final /* synthetic */ int $$changed;
    final /* synthetic */ SJowARcXwM $manager;
    final /* synthetic */ boolean $show;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public CoreTextFieldKt$SelectionToolbarAndHandles$2(SJowARcXwM sJowARcXwM, boolean z, int i) {
        super(2);
        this.$manager = sJowARcXwM;
        this.$show = z;
        this.$$changed = i;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((C3061cWbN6pumKk) obj, ((Number) obj2).intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(C3061cWbN6pumKk cwbn6pumkk, int i) {
        Wja3o2vx62.OooO00o(this.$manager, this.$show, cwbn6pumkk, this.$$changed | 1);
    }
}
