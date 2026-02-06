package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.rewardedcountdowntimer;

import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import oOOO0O0O.o00oO0o.C3019OooOo00;

public final class HISPj7KHQ7 implements C3019OooOo00 {
    public final /* synthetic */ int HISPj7KHQ7;
    public final /* synthetic */ LifecycleOwner Wja3o2vx62;
    public final /* synthetic */ LifecycleEventObserver eyd3OXAZgV;

    public /* synthetic */ HISPj7KHQ7(LifecycleOwner lifecycleOwner, LifecycleEventObserver lifecycleEventObserver, int i) {
        this.HISPj7KHQ7 = i;
        this.Wja3o2vx62 = lifecycleOwner;
        this.eyd3OXAZgV = lifecycleEventObserver;
    }

    public final void dispose() {
        switch (this.HISPj7KHQ7) {
            case 0:
                this.Wja3o2vx62.getLifecycle().removeObserver(this.eyd3OXAZgV);
                return;
            default:
                this.Wja3o2vx62.getLifecycle().removeObserver(this.eyd3OXAZgV);
                return;
        }
    }
}
