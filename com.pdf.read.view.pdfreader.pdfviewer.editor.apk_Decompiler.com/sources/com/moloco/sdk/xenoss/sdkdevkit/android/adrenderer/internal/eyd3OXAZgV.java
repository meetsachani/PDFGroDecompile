package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal;

import androidx.core.app.NotificationCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOooo.C8524OooO0o0;
import oOOO0O0O.oO0oOooo.C8529R7N8DF4OVS;

public final class eyd3OXAZgV implements LifecycleEventObserver {
    public final /* synthetic */ C8524OooO0o0 o0000OO0;

    public eyd3OXAZgV(C8524OooO0o0 oooO0o0) {
        this.o0000OO0 = oooO0o0;
    }

    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        C8255OooO0o0.OooOOO0(lifecycleOwner, "<anonymous parameter 0>");
        C8255OooO0o0.OooOOO0(event, NotificationCompat.CATEGORY_EVENT);
        int i = Wja3o2vx62.HISPj7KHQ7[event.ordinal()];
        C8524OooO0o0 oooO0o0 = this.o0000OO0;
        if (i == 1) {
            ((C8529R7N8DF4OVS) oooO0o0).SJowARcXwM(Boolean.FALSE);
        } else if (i == 2) {
            ((C8529R7N8DF4OVS) oooO0o0).SJowARcXwM(Boolean.TRUE);
        }
    }
}
