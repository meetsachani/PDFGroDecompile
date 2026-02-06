package androidx.fragment.app;

import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;

public final class OooO00o implements LifecycleEventObserver {
    public final /* synthetic */ Fragment o0000OO0;

    public OooO00o(Fragment fragment) {
        this.o0000OO0 = fragment;
    }

    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        View view;
        if (event == Lifecycle.Event.ON_STOP && (view = this.o0000OO0.mView) != null) {
            view.cancelPendingInputEvents();
        }
    }
}
