package androidx.compose.material;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.OooooOo.C0947OooO;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;

final class AlertDialogKt$AlertDialogBaselineLayout$3 extends Lambda implements Function2<C3061cWbN6pumKk, Integer, Unit> {
    final /* synthetic */ int $$changed;
    final /* synthetic */ Function2<C3061cWbN6pumKk, Integer, Unit> $text;
    final /* synthetic */ C0947OooO $this_AlertDialogBaselineLayout;
    final /* synthetic */ Function2<C3061cWbN6pumKk, Integer, Unit> $title;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public AlertDialogKt$AlertDialogBaselineLayout$3(C0947OooO oooO, Function2<? super C3061cWbN6pumKk, ? super Integer, Unit> function2, Function2<? super C3061cWbN6pumKk, ? super Integer, Unit> function22, int i) {
        super(2);
        this.$this_AlertDialogBaselineLayout = oooO;
        this.$title = function2;
        this.$text = function22;
        this.$$changed = i;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((C3061cWbN6pumKk) obj, ((Number) obj2).intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(C3061cWbN6pumKk cwbn6pumkk, int i) {
        eyd3OXAZgV.HISPj7KHQ7(this.$this_AlertDialogBaselineLayout, this.$title, this.$text, cwbn6pumkk, this.$$changed | 1);
    }
}
