package androidx.lifecycle.compose;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$ObjectRef;

public final /* synthetic */ class Wja3o2vx62 implements LifecycleEventObserver {
    public final /* synthetic */ Ref$ObjectRef o0000OO;
    public final /* synthetic */ int o0000OO0;
    public final /* synthetic */ Function1 o0000OOO;
    public final /* synthetic */ LifecycleOwner o0000OOo;

    public /* synthetic */ Wja3o2vx62(LifecycleOwner lifecycleOwner, Ref$ObjectRef ref$ObjectRef, Function1 function1, int i) {
        this.o0000OO0 = i;
        this.o0000OOo = lifecycleOwner;
        this.o0000OO = ref$ObjectRef;
        this.o0000OOO = function1;
    }

    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        switch (this.o0000OO0) {
            case 0:
                LifecycleEffectKt$LifecycleResumeEffectImpl$1$1.invoke$lambda$1((LifecycleResumePauseEffectScope) this.o0000OOo, this.o0000OO, this.o0000OOO, lifecycleOwner, event);
                return;
            default:
                LifecycleEffectKt$LifecycleStartEffectImpl$1$1.invoke$lambda$1((LifecycleStartStopEffectScope) this.o0000OOo, this.o0000OO, this.o0000OOO, lifecycleOwner, event);
                return;
        }
    }
}
