package oOOO0O0O.o00oOo0O;

import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import java.util.concurrent.CancellationException;
import oOOO0O0O.oO0oOoO0.C8395OoooOoO;

/* renamed from: oOOO0O0O.o00oOo0O.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C3133HISPj7KHQ7 implements DefaultLifecycleObserver {
    private final C8395OoooOoO job;
    private final Lifecycle lifecycle;

    public C3133HISPj7KHQ7(Lifecycle lifecycle2, C8395OoooOoO ooooOoO) {
        this.lifecycle = lifecycle2;
        this.job = ooooOoO;
    }

    public final void HISPj7KHQ7() {
        this.lifecycle.removeObserver(this);
    }

    public final void Wja3o2vx62() {
        this.lifecycle.addObserver(this);
    }

    public final void onDestroy(LifecycleOwner lifecycleOwner) {
        this.job.Wja3o2vx62((CancellationException) null);
    }
}
