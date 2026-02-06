package androidx.compose.ui.input.rotary;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o0000OO0.HISPj7KHQ7;
import oOOO0O0O.o0000oO.C1318HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class RotaryInputModifierKt$focusAwareCallback$1 extends Lambda implements Function1<C1318HISPj7KHQ7, Boolean> {
    final /* synthetic */ Function1<HISPj7KHQ7, Boolean> $this_focusAwareCallback;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public RotaryInputModifierKt$focusAwareCallback$1(Function1<? super HISPj7KHQ7, Boolean> function1) {
        super(1);
        this.$this_focusAwareCallback = function1;
    }

    public final Boolean invoke(C1318HISPj7KHQ7 hISPj7KHQ7) {
        C8255OooO0o0.OooOOO0(hISPj7KHQ7, "e");
        if (hISPj7KHQ7 instanceof HISPj7KHQ7) {
            return this.$this_focusAwareCallback.invoke(hISPj7KHQ7);
        }
        throw new IllegalStateException("FocusAwareEvent is dispatched to the wrong FocusAwareParent.".toString());
    }
}
