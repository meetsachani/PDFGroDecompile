package oOOO0O0O.Oooo000;

import androidx.activity.DxDJysLV5r;
import androidx.core.app.NotificationCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.Oooo000.OooOo0o  reason: case insensitive filesystem */
public final class C0598OooOo0o implements LifecycleEventObserver, eyd3OXAZgV {
    private eyd3OXAZgV currentCancellable;
    private final Lifecycle lifecycle;
    public final /* synthetic */ DxDJysLV5r o0000OO0;
    private final OooOo00 onBackPressedCallback;

    public C0598OooOo0o(DxDJysLV5r dxDJysLV5r, Lifecycle lifecycle2, OooOo00 oooOo00) {
        C8255OooO0o0.OooOOO0(oooOo00, "onBackPressedCallback");
        this.o0000OO0 = dxDJysLV5r;
        this.lifecycle = lifecycle2;
        this.onBackPressedCallback = oooOo00;
        lifecycle2.addObserver(this);
    }

    public final void cancel() {
        this.lifecycle.removeObserver(this);
        this.onBackPressedCallback.OyIbF7L6XB(this);
        eyd3OXAZgV eyd3oxazgv = this.currentCancellable;
        if (eyd3oxazgv != null) {
            eyd3oxazgv.cancel();
        }
        this.currentCancellable = null;
    }

    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        C8255OooO0o0.OooOOO0(lifecycleOwner, "source");
        C8255OooO0o0.OooOOO0(event, NotificationCompat.CATEGORY_EVENT);
        if (event == Lifecycle.Event.ON_START) {
            this.currentCancellable = this.o0000OO0.cWbN6pumKk(this.onBackPressedCallback);
        } else if (event == Lifecycle.Event.ON_STOP) {
            eyd3OXAZgV eyd3oxazgv = this.currentCancellable;
            if (eyd3oxazgv != null) {
                eyd3oxazgv.cancel();
            }
        } else if (event == Lifecycle.Event.ON_DESTROY) {
            cancel();
        }
    }
}
