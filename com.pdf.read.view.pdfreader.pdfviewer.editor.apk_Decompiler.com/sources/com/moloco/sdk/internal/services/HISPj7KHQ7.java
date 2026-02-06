package com.moloco.sdk.internal.services;

import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.internal.services.analytics.b$a;
import com.moloco.sdk.internal.services.analytics.b$b;
import com.moloco.sdk.internal.services.events.BsUTWEAMAI;
import kotlinx.coroutines.CoroutineStart;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

public final class HISPj7KHQ7 implements DefaultLifecycleObserver {
    public final OooO0o o0000OO;
    public final com.moloco.sdk.internal.services.analytics.HISPj7KHQ7 o0000OO0;
    public Long o0000OOO;
    public boolean o0000OOo;

    public HISPj7KHQ7(com.moloco.sdk.internal.services.analytics.HISPj7KHQ7 hISPj7KHQ7, OooO0o oooO0o) {
        C8255OooO0o0.OooOOO0(hISPj7KHQ7, "analyticsService");
        C8255OooO0o0.OooOOO0(oooO0o, "timeProviderService");
        this.o0000OO0 = hISPj7KHQ7;
        this.o0000OO = oooO0o;
    }

    public final void onStart(LifecycleOwner lifecycleOwner) {
        C8255OooO0o0.OooOOO0(lifecycleOwner, "owner");
        super.onStart(lifecycleOwner);
        MolocoLogger molocoLogger = MolocoLogger.INSTANCE;
        MolocoLogger.debug$default(molocoLogger, "SingleObserverBackgroundThenForegroundAnalyticsListener", "Application onStart", false, 4, (Object) null);
        Long l = this.o0000OOO;
        if (l != null) {
            MolocoLogger.debug$default(molocoLogger, "SingleObserverBackgroundThenForegroundAnalyticsListener", "Background event has been recorded, recording foreground", false, 4, (Object) null);
            this.o0000OO.getClass();
            long currentTimeMillis = System.currentTimeMillis();
            long longValue = l.longValue();
            com.moloco.sdk.internal.services.analytics.HISPj7KHQ7 hISPj7KHQ7 = this.o0000OO0;
            BsUTWEAMAI bsUTWEAMAI = hISPj7KHQ7.eyd3OXAZgV.HISPj7KHQ7;
            if (bsUTWEAMAI.HISPj7KHQ7 && bsUTWEAMAI.eyd3OXAZgV.length() > 0) {
                StringBuilder OooOO0o = C0810OooO0o.OooOO0o("Recording applicationForeground with timestamp: ", ", lastBgTimestamp: ", currentTimeMillis);
                OooOO0o.append(longValue);
                MolocoLogger.debug$default(molocoLogger, "AnalyticsService", OooOO0o.toString(), false, 4, (Object) null);
                kotlinx.coroutines.HISPj7KHQ7.SJowARcXwM(com.moloco.sdk.internal.scheduling.HISPj7KHQ7.HISPj7KHQ7, (C9869SJowARcXwM) null, (CoroutineStart) null, new b$b(hISPj7KHQ7, currentTimeMillis, longValue, (C9872eyd3OXAZgV<? super b$b>) null), 3);
            }
            this.o0000OOO = null;
            this.o0000OOo = false;
        }
    }

    public final void onStop(LifecycleOwner lifecycleOwner) {
        C8255OooO0o0.OooOOO0(lifecycleOwner, "owner");
        super.onStop(lifecycleOwner);
        MolocoLogger molocoLogger = MolocoLogger.INSTANCE;
        MolocoLogger.debug$default(molocoLogger, "SingleObserverBackgroundThenForegroundAnalyticsListener", "Application onStop", false, 4, (Object) null);
        if (this.o0000OOo) {
            MolocoLogger.debug$default(molocoLogger, "SingleObserverBackgroundThenForegroundAnalyticsListener", "Tracking of event is true. Recording background", false, 4, (Object) null);
            this.o0000OO.getClass();
            long currentTimeMillis = System.currentTimeMillis();
            this.o0000OOO = Long.valueOf(currentTimeMillis);
            com.moloco.sdk.internal.services.analytics.HISPj7KHQ7 hISPj7KHQ7 = this.o0000OO0;
            BsUTWEAMAI bsUTWEAMAI = hISPj7KHQ7.eyd3OXAZgV.HISPj7KHQ7;
            if (bsUTWEAMAI.HISPj7KHQ7 && bsUTWEAMAI.DxDJysLV5r.length() > 0) {
                MolocoLogger.debug$default(molocoLogger, "AnalyticsService", OooOOO0.BsUTWEAMAI(currentTimeMillis, "Recording applicationBackground with timestamp: "), false, 4, (Object) null);
                kotlinx.coroutines.HISPj7KHQ7.SJowARcXwM(com.moloco.sdk.internal.scheduling.HISPj7KHQ7.HISPj7KHQ7, (C9869SJowARcXwM) null, (CoroutineStart) null, new b$a(hISPj7KHQ7, currentTimeMillis, (C9872eyd3OXAZgV<? super b$a>) null), 3);
            }
        }
    }
}
