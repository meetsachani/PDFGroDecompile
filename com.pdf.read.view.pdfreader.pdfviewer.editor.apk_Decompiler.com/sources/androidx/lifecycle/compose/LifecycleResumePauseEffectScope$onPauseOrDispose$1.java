package androidx.lifecycle.compose;

import androidx.lifecycle.LifecycleOwner;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

public final class LifecycleResumePauseEffectScope$onPauseOrDispose$1 implements LifecyclePauseOrDisposeEffectResult {
    final /* synthetic */ Function1<LifecycleOwner, Unit> $onPauseOrDisposeEffect;
    final /* synthetic */ LifecycleResumePauseEffectScope this$0;

    public LifecycleResumePauseEffectScope$onPauseOrDispose$1(Function1<? super LifecycleOwner, Unit> function1, LifecycleResumePauseEffectScope lifecycleResumePauseEffectScope) {
        this.$onPauseOrDisposeEffect = function1;
        this.this$0 = lifecycleResumePauseEffectScope;
    }

    public void runPauseOrOnDisposeEffect() {
        this.$onPauseOrDisposeEffect.invoke(this.this$0);
    }
}
