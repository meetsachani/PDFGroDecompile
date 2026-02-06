package oOOO0O0O.o0Oo0OoO;

import android.hardware.display.DisplayManager;
import android.os.Handler;
import androidx.annotation.Nullable;
import oOOO0O0O.o0OO.R7N8DF4OVS;
import oOOO0O0O.o0Oo0Oo.C4650Oooo0o0;

/* renamed from: oOOO0O0O.o0Oo0OoO.OooO0oo  reason: case insensitive filesystem */
public final class C4691OooO0oo implements C4688OooO0o, DisplayManager.DisplayListener {
    private final DisplayManager displayManager;
    @Nullable
    private C4689OooO0o0 listener;

    public C4691OooO0oo(DisplayManager displayManager2) {
        this.displayManager = displayManager2;
    }

    public final void HISPj7KHQ7(R7N8DF4OVS r7n8df4ovs) {
        this.listener = r7n8df4ovs;
        this.displayManager.registerDisplayListener(this, C4650Oooo0o0.OooO0Oo((Handler.Callback) null));
        C4692OooOO0.HISPj7KHQ7((C4692OooOO0) r7n8df4ovs.o0000OO, this.displayManager.getDisplay(0));
    }

    public final void onDisplayAdded(int i) {
    }

    public final void onDisplayChanged(int i) {
        C4689OooO0o0 oooO0o0 = this.listener;
        if (oooO0o0 != null && i == 0) {
            C4692OooOO0.HISPj7KHQ7((C4692OooOO0) ((R7N8DF4OVS) oooO0o0).o0000OO, this.displayManager.getDisplay(0));
        }
    }

    public final void onDisplayRemoved(int i) {
    }

    public final void unregister() {
        this.displayManager.unregisterDisplayListener(this);
        this.listener = null;
    }
}
