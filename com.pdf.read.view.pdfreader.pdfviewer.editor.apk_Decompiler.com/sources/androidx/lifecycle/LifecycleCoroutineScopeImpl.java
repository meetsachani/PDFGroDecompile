package androidx.lifecycle;

import androidx.core.app.NotificationCompat;
import androidx.lifecycle.Lifecycle;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.HISPj7KHQ7;
import oOOO0O0O.o00O0O.SJowARcXwM;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8374OooOooO;
import oOOO0O0O.oO0oo00O.C8562OooO0oo;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

public final class LifecycleCoroutineScopeImpl extends LifecycleCoroutineScope implements LifecycleEventObserver {
    private final C9869SJowARcXwM coroutineContext;
    private final Lifecycle lifecycle;

    public LifecycleCoroutineScopeImpl(Lifecycle lifecycle2, C9869SJowARcXwM sJowARcXwM) {
        C8255OooO0o0.OooOOO0(lifecycle2, "lifecycle");
        C8255OooO0o0.OooOOO0(sJowARcXwM, "coroutineContext");
        this.lifecycle = lifecycle2;
        this.coroutineContext = sJowARcXwM;
        if (getLifecycle$lifecycle_common().getCurrentState() == Lifecycle.State.DESTROYED) {
            SJowARcXwM.OooO0o(getCoroutineContext());
        }
    }

    public C9869SJowARcXwM getCoroutineContext() {
        return this.coroutineContext;
    }

    public Lifecycle getLifecycle$lifecycle_common() {
        return this.lifecycle;
    }

    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        C8255OooO0o0.OooOOO0(lifecycleOwner, "source");
        C8255OooO0o0.OooOOO0(event, NotificationCompat.CATEGORY_EVENT);
        if (getLifecycle$lifecycle_common().getCurrentState().compareTo(Lifecycle.State.DESTROYED) <= 0) {
            getLifecycle$lifecycle_common().removeObserver(this);
            SJowARcXwM.OooO0o(getCoroutineContext());
        }
    }

    public final void register() {
        int i = C8374OooOooO.HISPj7KHQ7;
        HISPj7KHQ7.SJowARcXwM(this, C8562OooO0oo.HISPj7KHQ7.OooO0O0(), (CoroutineStart) null, new LifecycleCoroutineScopeImpl$register$1(this, (C9872eyd3OXAZgV<? super LifecycleCoroutineScopeImpl$register$1>) null), 2);
    }
}
