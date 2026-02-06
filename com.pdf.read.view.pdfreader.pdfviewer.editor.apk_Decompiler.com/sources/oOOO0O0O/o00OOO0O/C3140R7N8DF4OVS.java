package oOOO0O0O.o00oOo0O;

import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.LifecycleOwner;

/* renamed from: oOOO0O0O.o00oOo0O.R7N8DF4OVS  reason: case insensitive filesystem */
public final class C3140R7N8DF4OVS extends Lifecycle {
    public static final C3140R7N8DF4OVS HISPj7KHQ7 = new Lifecycle();
    private static final LifecycleOwner owner = new Object();

    public final void addObserver(LifecycleObserver lifecycleObserver) {
        if (lifecycleObserver instanceof DefaultLifecycleObserver) {
            DefaultLifecycleObserver defaultLifecycleObserver = (DefaultLifecycleObserver) lifecycleObserver;
            LifecycleOwner lifecycleOwner = owner;
            defaultLifecycleObserver.onCreate(lifecycleOwner);
            defaultLifecycleObserver.onStart(lifecycleOwner);
            defaultLifecycleObserver.onResume(lifecycleOwner);
            return;
        }
        throw new IllegalArgumentException((lifecycleObserver + " must implement androidx.lifecycle.DefaultLifecycleObserver.").toString());
    }

    public final Lifecycle.State getCurrentState() {
        return Lifecycle.State.RESUMED;
    }

    public final void removeObserver(LifecycleObserver lifecycleObserver) {
    }

    public final String toString() {
        return "coil.request.GlobalLifecycle";
    }
}
