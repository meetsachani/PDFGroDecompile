package oOOO0O0O.oo0oOO0;

import android.hardware.display.DisplayManager;
import android.os.Handler;
import oOOO0O0O.o00O00O.C1919OooOo0o;

/* renamed from: oOOO0O0O.oo0oOO0.OooOO0o  reason: case insensitive filesystem */
public final class C3538OooOO0o implements DisplayManager.DisplayListener {
    public final /* synthetic */ OooOOO HISPj7KHQ7;
    private final DisplayManager displayManager;

    public C3538OooOO0o(OooOOO oooOOO, DisplayManager displayManager2) {
        this.HISPj7KHQ7 = oooOOO;
        this.displayManager = displayManager2;
    }

    public final void HISPj7KHQ7() {
        this.displayManager.registerDisplayListener(this, C1919OooOo0o.OooO0Oo((Handler.Callback) null));
        OooOOO.HISPj7KHQ7(this.HISPj7KHQ7, this.displayManager.getDisplay(0));
    }

    public final void Wja3o2vx62() {
        this.displayManager.unregisterDisplayListener(this);
    }

    public final void onDisplayAdded(int i) {
    }

    public final void onDisplayChanged(int i) {
        if (i == 0) {
            OooOOO.HISPj7KHQ7(this.HISPj7KHQ7, this.displayManager.getDisplay(0));
        }
    }

    public final void onDisplayRemoved(int i) {
    }
}
