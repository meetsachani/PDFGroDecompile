package oOOO0O0O.Oooo000;

import androidx.activity.ComponentActivity;
import androidx.core.app.NotificationCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class SJowARcXwM implements LifecycleEventObserver {
    public final /* synthetic */ ComponentActivity o0000OO0;

    public SJowARcXwM(ComponentActivity componentActivity) {
        this.o0000OO0 = componentActivity;
    }

    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        C8255OooO0o0.OooOOO0(lifecycleOwner, "source");
        C8255OooO0o0.OooOOO0(event, NotificationCompat.CATEGORY_EVENT);
        ComponentActivity componentActivity = this.o0000OO0;
        ComponentActivity.access$ensureViewModelStore(componentActivity);
        componentActivity.getLifecycle().removeObserver(this);
    }
}
