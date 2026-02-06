package androidx.compose.material.internal;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o000O00.OooO0O0;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;

final class ExposedDropdownMenuPopupKt$ExposedDropdownMenuPopup$7 extends Lambda implements Function2<C3061cWbN6pumKk, Integer, Unit> {
    final /* synthetic */ int $$changed;
    final /* synthetic */ int $$default;
    final /* synthetic */ Function2<C3061cWbN6pumKk, Integer, Unit> $content;
    final /* synthetic */ Function0<Unit> $onDismissRequest;
    final /* synthetic */ OooO0O0 $popupPositionProvider;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ExposedDropdownMenuPopupKt$ExposedDropdownMenuPopup$7(Function0<Unit> function0, OooO0O0 oooO0O0, Function2<? super C3061cWbN6pumKk, ? super Integer, Unit> function2, int i, int i2) {
        super(2);
        this.$onDismissRequest = function0;
        this.$popupPositionProvider = oooO0O0;
        this.$content = function2;
        this.$$changed = i;
        this.$$default = i2;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((C3061cWbN6pumKk) obj, ((Number) obj2).intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(C3061cWbN6pumKk cwbn6pumkk, int i) {
        eyd3OXAZgV.HISPj7KHQ7(this.$onDismissRequest, this.$popupPositionProvider, this.$content, cwbn6pumkk, this.$$changed | 1, this.$$default);
    }
}
