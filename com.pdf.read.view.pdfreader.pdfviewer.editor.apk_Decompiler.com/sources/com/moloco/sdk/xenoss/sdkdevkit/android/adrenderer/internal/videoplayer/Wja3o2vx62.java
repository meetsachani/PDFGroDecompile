package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.videoplayer;

import androidx.core.app.NotificationCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import kotlin.jvm.functions.Function0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class Wja3o2vx62 implements LifecycleEventObserver {
    public final /* synthetic */ Function0 o0000OO;
    public final /* synthetic */ Function0 o0000OO0;

    public Wja3o2vx62(c$e c_e, c$f c_f) {
        this.o0000OO0 = c_e;
        this.o0000OO = c_f;
    }

    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        C8255OooO0o0.OooOOO0(lifecycleOwner, "<anonymous parameter 0>");
        C8255OooO0o0.OooOOO0(event, NotificationCompat.CATEGORY_EVENT);
        int i = HISPj7KHQ7.HISPj7KHQ7[event.ordinal()];
        if (i == 1) {
            this.o0000OO0.invoke();
        } else if (i != 2 && i != 3 && i == 4) {
            this.o0000OO.invoke();
        }
    }
}
