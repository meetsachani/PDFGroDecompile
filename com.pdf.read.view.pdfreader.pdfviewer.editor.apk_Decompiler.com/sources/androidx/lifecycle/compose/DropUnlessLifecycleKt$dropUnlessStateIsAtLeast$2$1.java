package androidx.lifecycle.compose;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

public final class DropUnlessLifecycleKt$dropUnlessStateIsAtLeast$2$1 extends Lambda implements Function0<Unit> {
    final /* synthetic */ Function0<Unit> $block;
    final /* synthetic */ LifecycleOwner $lifecycleOwner;
    final /* synthetic */ Lifecycle.State $state;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public DropUnlessLifecycleKt$dropUnlessStateIsAtLeast$2$1(LifecycleOwner lifecycleOwner, Lifecycle.State state, Function0<Unit> function0) {
        super(0);
        this.$lifecycleOwner = lifecycleOwner;
        this.$state = state;
        this.$block = function0;
    }

    public final void invoke() {
        if (this.$lifecycleOwner.getLifecycle().getCurrentState().isAtLeast(this.$state)) {
            this.$block.invoke();
        }
    }
}
