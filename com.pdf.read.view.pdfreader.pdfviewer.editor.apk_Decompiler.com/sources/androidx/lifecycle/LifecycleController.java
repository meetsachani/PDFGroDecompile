package androidx.lifecycle;

import androidx.lifecycle.Lifecycle;
import java.util.concurrent.CancellationException;
import oOOO0O0O.Oooo000.cWbN6pumKk;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8395OoooOoO;

public final class LifecycleController {
    private final DispatchQueue dispatchQueue;
    private final Lifecycle lifecycle;
    private final Lifecycle.State minState;
    private final LifecycleEventObserver observer;

    public LifecycleController(Lifecycle lifecycle2, Lifecycle.State state, DispatchQueue dispatchQueue2, C8395OoooOoO ooooOoO) {
        C8255OooO0o0.OooOOO0(lifecycle2, "lifecycle");
        C8255OooO0o0.OooOOO0(state, "minState");
        C8255OooO0o0.OooOOO0(dispatchQueue2, "dispatchQueue");
        C8255OooO0o0.OooOOO0(ooooOoO, "parentJob");
        this.lifecycle = lifecycle2;
        this.minState = state;
        this.dispatchQueue = dispatchQueue2;
        cWbN6pumKk cwbn6pumkk = new cWbN6pumKk(1, this, ooooOoO);
        this.observer = cwbn6pumkk;
        if (lifecycle2.getCurrentState() == Lifecycle.State.DESTROYED) {
            ooooOoO.Wja3o2vx62((CancellationException) null);
            finish();
            return;
        }
        lifecycle2.addObserver(cwbn6pumkk);
    }

    private final void handleDestroy(C8395OoooOoO ooooOoO) {
        ooooOoO.Wja3o2vx62((CancellationException) null);
        finish();
    }

    /* access modifiers changed from: private */
    public static final void observer$lambda$0(LifecycleController lifecycleController, C8395OoooOoO ooooOoO, LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        C8255OooO0o0.OooOOO0(lifecycleController, "this$0");
        C8255OooO0o0.OooOOO0(ooooOoO, "$parentJob");
        C8255OooO0o0.OooOOO0(lifecycleOwner, "source");
        C8255OooO0o0.OooOOO0(event, "<anonymous parameter 1>");
        if (lifecycleOwner.getLifecycle().getCurrentState() == Lifecycle.State.DESTROYED) {
            ooooOoO.Wja3o2vx62((CancellationException) null);
            lifecycleController.finish();
        } else if (lifecycleOwner.getLifecycle().getCurrentState().compareTo(lifecycleController.minState) < 0) {
            lifecycleController.dispatchQueue.pause();
        } else {
            lifecycleController.dispatchQueue.resume();
        }
    }

    public final void finish() {
        this.lifecycle.removeObserver(this.observer);
        this.dispatchQueue.finish();
    }
}
