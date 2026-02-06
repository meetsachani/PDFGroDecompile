package androidx.lifecycle;

import androidx.core.app.NotificationCompat;
import androidx.lifecycle.Lifecycle;
import oOOO0O0O.o00Ooo00.R7N8DF4OVS;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class LegacySavedStateHandleController$tryToAddRecreator$1 implements LifecycleEventObserver {
    final /* synthetic */ Lifecycle $lifecycle;
    final /* synthetic */ R7N8DF4OVS $registry;

    public LegacySavedStateHandleController$tryToAddRecreator$1(Lifecycle lifecycle, R7N8DF4OVS r7n8df4ovs) {
        this.$lifecycle = lifecycle;
        this.$registry = r7n8df4ovs;
    }

    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        C8255OooO0o0.OooOOO0(lifecycleOwner, "source");
        C8255OooO0o0.OooOOO0(event, NotificationCompat.CATEGORY_EVENT);
        if (event == Lifecycle.Event.ON_START) {
            this.$lifecycle.removeObserver(this);
            this.$registry.SJowARcXwM();
        }
    }
}
