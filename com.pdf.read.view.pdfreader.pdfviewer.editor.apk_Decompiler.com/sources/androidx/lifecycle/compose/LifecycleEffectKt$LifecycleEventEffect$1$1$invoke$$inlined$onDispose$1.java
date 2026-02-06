package androidx.lifecycle.compose;

import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import oOOO0O0O.o00oO0o.C3019OooOo00;

public final class LifecycleEffectKt$LifecycleEventEffect$1$1$invoke$$inlined$onDispose$1 implements C3019OooOo00 {
    final /* synthetic */ LifecycleOwner $lifecycleOwner$inlined;
    final /* synthetic */ LifecycleEventObserver $observer$inlined;

    public LifecycleEffectKt$LifecycleEventEffect$1$1$invoke$$inlined$onDispose$1(LifecycleOwner lifecycleOwner, LifecycleEventObserver lifecycleEventObserver) {
        this.$lifecycleOwner$inlined = lifecycleOwner;
        this.$observer$inlined = lifecycleEventObserver;
    }

    public void dispose() {
        this.$lifecycleOwner$inlined.getLifecycle().removeObserver(this.$observer$inlined);
    }
}
