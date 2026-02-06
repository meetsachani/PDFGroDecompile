package oOOO0O0O.o0O0O0Oo;

import androidx.annotation.NonNull;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import oOOO0O0O.o0O0OO0O.OooO0o;

public final class OooO00o implements OyIbF7L6XB, LifecycleObserver {
    @NonNull
    private final Lifecycle lifecycle;
    @NonNull
    private final Set<OooO0O0> lifecycleListeners = new HashSet();

    public OooO00o(Lifecycle lifecycle2) {
        this.lifecycle = lifecycle2;
        lifecycle2.addObserver(this);
    }

    public final void OyIbF7L6XB(OooO0O0 oooO0O0) {
        this.lifecycleListeners.add(oooO0O0);
        if (this.lifecycle.getCurrentState() == Lifecycle.State.DESTROYED) {
            oooO0O0.onDestroy();
        } else if (this.lifecycle.getCurrentState().isAtLeast(Lifecycle.State.STARTED)) {
            oooO0O0.onStart();
        } else {
            oooO0O0.onStop();
        }
    }

    public final void cWbN6pumKk(OooO0O0 oooO0O0) {
        this.lifecycleListeners.remove(oooO0O0);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public void onDestroy(@NonNull LifecycleOwner lifecycleOwner) {
        Iterator it2 = OooO0o.BsUTWEAMAI(this.lifecycleListeners).iterator();
        while (it2.hasNext()) {
            ((OooO0O0) it2.next()).onDestroy();
        }
        lifecycleOwner.getLifecycle().removeObserver(this);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_START)
    public void onStart(@NonNull LifecycleOwner lifecycleOwner) {
        Iterator it2 = OooO0o.BsUTWEAMAI(this.lifecycleListeners).iterator();
        while (it2.hasNext()) {
            ((OooO0O0) it2.next()).onStart();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
    public void onStop(@NonNull LifecycleOwner lifecycleOwner) {
        Iterator it2 = OooO0o.BsUTWEAMAI(this.lifecycleListeners).iterator();
        while (it2.hasNext()) {
            ((OooO0O0) it2.next()).onStop();
        }
    }
}
