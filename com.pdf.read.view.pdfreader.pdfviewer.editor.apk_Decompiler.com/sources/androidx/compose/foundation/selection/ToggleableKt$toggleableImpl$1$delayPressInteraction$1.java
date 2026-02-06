package androidx.compose.foundation.selection;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o00oO0o.C3036Oooo0oO;

public final class ToggleableKt$toggleableImpl$1$delayPressInteraction$1 extends Lambda implements Function0<Boolean> {
    final /* synthetic */ Function0<Boolean> $isRootInScrollableContainer;
    final /* synthetic */ C3036Oooo0oO $isToggleableInScrollableContainer;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ToggleableKt$toggleableImpl$1$delayPressInteraction$1(C3036Oooo0oO oooo0oO, Function0<Boolean> function0) {
        super(0);
        this.$isToggleableInScrollableContainer = oooo0oO;
        this.$isRootInScrollableContainer = function0;
    }

    public final Boolean invoke() {
        return Boolean.valueOf(((Boolean) this.$isToggleableInScrollableContainer.getValue()).booleanValue() || this.$isRootInScrollableContainer.invoke().booleanValue());
    }
}
