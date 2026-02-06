package com.moloco.sdk.internal.services.bidtoken.providers;

import android.app.ActivityManager;
import com.moloco.sdk.internal.MolocoLogger;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class OooOO0 implements OooO00o {
    public final ActivityManager HISPj7KHQ7;
    public OooO Wja3o2vx62 = HISPj7KHQ7();

    public OooOO0(ActivityManager activityManager) {
        C8255OooO0o0.OooOOO0(activityManager, "activityManager");
        this.HISPj7KHQ7 = activityManager;
    }

    public final OooO HISPj7KHQ7() {
        try {
            ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
            this.HISPj7KHQ7.getMemoryInfo(memoryInfo);
            return new OooO(Long.valueOf(memoryInfo.threshold), Long.valueOf(memoryInfo.totalMem), Boolean.valueOf(memoryInfo.lowMemory));
        } catch (Exception e) {
            MolocoLogger.error$default(MolocoLogger.INSTANCE, "MemorySignalProvider", "[CBT] MI Error", e, false, 8, (Object) null);
            return new OooO((Long) null, (Long) null, (Boolean) null);
        }
    }

    public final OooO Wja3o2vx62() {
        OooO oooO = this.Wja3o2vx62;
        MolocoLogger molocoLogger = MolocoLogger.INSTANCE;
        MolocoLogger.debugBuildLog$default(molocoLogger, "MemorySignalProvider", "[CBT] lm: " + oooO.HISPj7KHQ7 + ", t: " + oooO.Wja3o2vx62 + ", tm: " + oooO.eyd3OXAZgV, false, 4, (Object) null);
        return oooO;
    }

    public final void a() {
        MolocoLogger.debugBuildLog$default(MolocoLogger.INSTANCE, "MemorySignalProvider", "[CBT] Updating m state", false, 4, (Object) null);
        this.Wja3o2vx62 = HISPj7KHQ7();
    }

    public final boolean b() {
        OooO HISPj7KHQ72 = HISPj7KHQ7();
        MolocoLogger molocoLogger = MolocoLogger.INSTANCE;
        MolocoLogger.debugBuildLog$default(molocoLogger, "MemorySignalProvider", "[CBT] cached lm: " + this.Wja3o2vx62.HISPj7KHQ7 + ", t: " + this.Wja3o2vx62.Wja3o2vx62 + ", tm: " + this.Wja3o2vx62.eyd3OXAZgV, false, 4, (Object) null);
        StringBuilder sb = new StringBuilder("[CBT] current lm: ");
        Boolean bool = HISPj7KHQ72.HISPj7KHQ7;
        sb.append(bool);
        sb.append(", t: ");
        Long l = HISPj7KHQ72.Wja3o2vx62;
        sb.append(l);
        sb.append(", tm: ");
        Long l2 = HISPj7KHQ72.eyd3OXAZgV;
        sb.append(l2);
        MolocoLogger.debugBuildLog$default(molocoLogger, "MemorySignalProvider", sb.toString(), false, 4, (Object) null);
        OooO oooO = this.Wja3o2vx62;
        boolean z = !C8255OooO0o0.OooO0o(bool, oooO.HISPj7KHQ7) || !C8255OooO0o0.OooO0o(l, oooO.Wja3o2vx62) || !C8255OooO0o0.OooO0o(l2, oooO.eyd3OXAZgV);
        MolocoLogger.debugBuildLog$default(molocoLogger, "MemorySignalProvider", "[CBT] m needsRefresh: " + z, false, 4, (Object) null);
        return z;
    }

    public final String c() {
        return "MemorySignalProvider";
    }
}
