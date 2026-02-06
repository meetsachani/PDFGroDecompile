package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.rewardedcountdowntimer;

import androidx.compose.animation.core.HISPj7KHQ7;
import androidx.core.app.NotificationCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import kotlinx.coroutines.CoroutineStart;
import oOOO0O0O.o00oO0o.C3036Oooo0oO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

public final class eyd3OXAZgV implements LifecycleEventObserver {
    public final /* synthetic */ HISPj7KHQ7 o0000OO;
    public final /* synthetic */ C8365OooOo0 o0000OO0;
    public final /* synthetic */ C3036Oooo0oO o0000OOO;

    public eyd3OXAZgV(C8365OooOo0 oooOo0, HISPj7KHQ7 hISPj7KHQ7, C3036Oooo0oO oooo0oO) {
        this.o0000OO0 = oooOo0;
        this.o0000OO = hISPj7KHQ7;
        this.o0000OOO = oooo0oO;
    }

    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        C8255OooO0o0.OooOOO0(lifecycleOwner, "<anonymous parameter 0>");
        C8255OooO0o0.OooOOO0(event, NotificationCompat.CATEGORY_EVENT);
        int i = Wja3o2vx62.HISPj7KHQ7[event.ordinal()];
        C3036Oooo0oO oooo0oO = this.o0000OOO;
        HISPj7KHQ7 hISPj7KHQ7 = this.o0000OO;
        if (i == 1) {
            oooo0oO.setValue(Boolean.FALSE);
            kotlinx.coroutines.HISPj7KHQ7.SJowARcXwM(this.o0000OO0, (C9869SJowARcXwM) null, (CoroutineStart) null, new RewardedCountDownTimerCustomKt$RewardedCountDownTimerCustom$3$observer$1$b(hISPj7KHQ7, (C9872eyd3OXAZgV<? super RewardedCountDownTimerCustomKt$RewardedCountDownTimerCustom$3$observer$1$b>) null), 3);
        } else if (i == 2 && ((Number) hISPj7KHQ7.OooO00o()).floatValue() > 0.0f) {
            oooo0oO.setValue(Boolean.TRUE);
        }
    }
}
