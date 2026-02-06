package androidx.compose.foundation.selection;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

final class ToggleableKt$toggleable$4$1 extends Lambda implements Function0<Unit> {
    final /* synthetic */ Function1<Boolean, Unit> $onValueChange;
    final /* synthetic */ boolean $value;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ToggleableKt$toggleable$4$1(Function1<? super Boolean, Unit> function1, boolean z) {
        super(0);
        this.$onValueChange = function1;
        this.$value = z;
    }

    public final void invoke() {
        this.$onValueChange.invoke(Boolean.valueOf(!this.$value));
    }
}
