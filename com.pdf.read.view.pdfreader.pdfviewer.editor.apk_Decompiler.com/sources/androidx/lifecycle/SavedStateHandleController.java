package androidx.lifecycle;

import androidx.core.app.NotificationCompat;
import androidx.lifecycle.Lifecycle;
import java.io.Closeable;
import oOOO0O0O.o00Ooo00.R7N8DF4OVS;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class SavedStateHandleController implements LifecycleEventObserver, Closeable {
    private final SavedStateHandle handle;
    private boolean isAttached;
    private final String key;

    public SavedStateHandleController(String str, SavedStateHandle savedStateHandle) {
        C8255OooO0o0.OooOOO0(str, "key");
        C8255OooO0o0.OooOOO0(savedStateHandle, "handle");
        this.key = str;
        this.handle = savedStateHandle;
    }

    public final void attachToLifecycle(R7N8DF4OVS r7n8df4ovs, Lifecycle lifecycle) {
        C8255OooO0o0.OooOOO0(r7n8df4ovs, "registry");
        C8255OooO0o0.OooOOO0(lifecycle, "lifecycle");
        if (!this.isAttached) {
            this.isAttached = true;
            lifecycle.addObserver(this);
            r7n8df4ovs.cWbN6pumKk(this.key, this.handle.savedStateProvider());
            return;
        }
        throw new IllegalStateException("Already attached to lifecycleOwner".toString());
    }

    public void close() {
    }

    public final SavedStateHandle getHandle() {
        return this.handle;
    }

    public final boolean isAttached() {
        return this.isAttached;
    }

    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        C8255OooO0o0.OooOOO0(lifecycleOwner, "source");
        C8255OooO0o0.OooOOO0(event, NotificationCompat.CATEGORY_EVENT);
        if (event == Lifecycle.Event.ON_DESTROY) {
            this.isAttached = false;
            lifecycleOwner.getLifecycle().removeObserver(this);
        }
    }
}
