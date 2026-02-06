package androidx.lifecycle.compose;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import oOOO0O0O.o00oO0o.o00000O;

public final /* synthetic */ class HISPj7KHQ7 implements LifecycleEventObserver {
    public final /* synthetic */ o00000O o0000OO;
    public final /* synthetic */ Lifecycle.Event o0000OO0;

    public /* synthetic */ HISPj7KHQ7(Lifecycle.Event event, o00000O o00000o) {
        this.o0000OO0 = event;
        this.o0000OO = o00000o;
    }

    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        LifecycleEffectKt$LifecycleEventEffect$1$1.invoke$lambda$0(this.o0000OO0, this.o0000OO, lifecycleOwner, event);
    }
}
