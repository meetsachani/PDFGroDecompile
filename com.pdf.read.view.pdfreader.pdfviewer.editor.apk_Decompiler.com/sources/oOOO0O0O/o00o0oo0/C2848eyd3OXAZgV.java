package oOOO0O0O.o00o0Oo0;

import androidx.work.NetworkType;
import java.util.LinkedHashSet;
import java.util.Set;
import oOOO0O0O.oO0oO0.OooOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o00o0Oo0.eyd3OXAZgV  reason: case insensitive filesystem */
public final class C2848eyd3OXAZgV {
    private Set<C2820DxDJysLV5r> contentUriTriggers = new LinkedHashSet();
    private NetworkType requiredNetworkType = NetworkType.NOT_REQUIRED;
    private boolean requiresBatteryNotLow;
    private boolean requiresCharging;
    private boolean requiresDeviceIdle;
    private boolean requiresStorageNotLow;
    private long triggerContentMaxDelay = -1;
    private long triggerContentUpdateDelay = -1;

    public final C2819BsUTWEAMAI HISPj7KHQ7() {
        Set o000OoO = OooOO0.o000OoO(this.contentUriTriggers);
        long j = this.triggerContentUpdateDelay;
        long j2 = this.triggerContentMaxDelay;
        return new C2819BsUTWEAMAI(this.requiredNetworkType, this.requiresCharging, this.requiresDeviceIdle, this.requiresBatteryNotLow, this.requiresStorageNotLow, j, j2, o000OoO);
    }

    public final void Wja3o2vx62(NetworkType networkType) {
        C8255OooO0o0.OooOOO0(networkType, "networkType");
        this.requiredNetworkType = networkType;
    }
}
