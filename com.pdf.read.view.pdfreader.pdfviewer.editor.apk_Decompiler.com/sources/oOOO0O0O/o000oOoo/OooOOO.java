package oOOO0O0O.o000Oooo;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;

public final class OooOOO {
    public final Lifecycle HISPj7KHQ7;
    private LifecycleEventObserver mObserver;

    public OooOOO(Lifecycle lifecycle, LifecycleEventObserver lifecycleEventObserver) {
        this.HISPj7KHQ7 = lifecycle;
        this.mObserver = lifecycleEventObserver;
        lifecycle.addObserver(lifecycleEventObserver);
    }

    public final void HISPj7KHQ7() {
        this.HISPj7KHQ7.removeObserver(this.mObserver);
        this.mObserver = null;
    }
}
