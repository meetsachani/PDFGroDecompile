package androidx.lifecycle.compose;

import androidx.lifecycle.LifecycleOwner;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

public final class LifecycleStartStopEffectScope$onStopOrDispose$1 implements LifecycleStopOrDisposeEffectResult {
    final /* synthetic */ Function1<LifecycleOwner, Unit> $onStopOrDisposeEffect;
    final /* synthetic */ LifecycleStartStopEffectScope this$0;

    public LifecycleStartStopEffectScope$onStopOrDispose$1(Function1<? super LifecycleOwner, Unit> function1, LifecycleStartStopEffectScope lifecycleStartStopEffectScope) {
        this.$onStopOrDisposeEffect = function1;
        this.this$0 = lifecycleStartStopEffectScope;
    }

    public void runStopOrDisposeEffect() {
        this.$onStopOrDisposeEffect.invoke(this.this$0);
    }
}
