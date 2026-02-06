package com.moloco.sdk.internal.services.bidtoken.providers;

import android.content.BroadcastReceiver;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.PowerManager;
import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.internal.services.OooOO0O;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class OyIbF7L6XB implements OooO00o {
    public final OooOO0O HISPj7KHQ7;
    public SJowARcXwM Wja3o2vx62 = HISPj7KHQ7();

    public OyIbF7L6XB(OooOO0O oooOO0O) {
        C8255OooO0o0.OooOOO0(oooOO0O, "batteryInfoService");
        this.HISPj7KHQ7 = oooOO0O;
    }

    public final SJowARcXwM HISPj7KHQ7() {
        OooOO0O oooOO0O = this.HISPj7KHQ7;
        try {
            oooOO0O.getClass();
            Intent registerReceiver = oooOO0O.HISPj7KHQ7.registerReceiver((BroadcastReceiver) null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
            int i = -1;
            if (registerReceiver != null) {
                i = registerReceiver.getIntExtra("scale", -1);
            }
            Integer valueOf = Integer.valueOf(i);
            oooOO0O.getClass();
            Intent registerReceiver2 = oooOO0O.HISPj7KHQ7.registerReceiver((BroadcastReceiver) null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
            int i2 = 1;
            if (registerReceiver2 != null) {
                i2 = registerReceiver2.getIntExtra("status", 1);
            }
            Integer valueOf2 = Integer.valueOf(i2);
            Object systemService = oooOO0O.HISPj7KHQ7.getSystemService("power");
            C8255OooO0o0.OooOO0O(systemService, "null cannot be cast to non-null type android.os.PowerManager");
            Boolean valueOf3 = Boolean.valueOf(((PowerManager) systemService).isPowerSaveMode());
            SJowARcXwM sJowARcXwM = new SJowARcXwM(valueOf, valueOf2, valueOf3);
            MolocoLogger molocoLogger = MolocoLogger.INSTANCE;
            MolocoLogger.debugBuildLog$default(molocoLogger, "BInfoSignalProvider", "[CBT][BIS]: blev: " + valueOf + ", bst: " + valueOf2 + ", psm: " + valueOf3, false, 4, (Object) null);
            return sJowARcXwM;
        } catch (Exception e) {
            MolocoLogger.error$default(MolocoLogger.INSTANCE, "BInfoSignalProvider", "[CBT][BIS]: Error", e, false, 8, (Object) null);
            return new SJowARcXwM((Integer) null, (Integer) null, (Boolean) null);
        }
    }

    public final void a() {
        this.Wja3o2vx62 = HISPj7KHQ7();
    }

    public final boolean b() {
        boolean z = !C8255OooO0o0.OooO0o(this.Wja3o2vx62, HISPj7KHQ7());
        MolocoLogger.debugBuildLog$default(MolocoLogger.INSTANCE, "BInfoSignalProvider", "[CBT][BIS]: needsRefresh: " + z, false, 4, (Object) null);
        return z;
    }

    public final String c() {
        return "BInfoSignalProvider";
    }
}
