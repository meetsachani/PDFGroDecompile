package oOOO0O0O.o00o0Oo0;

import androidx.work.NetworkType;
import java.util.Set;
import kotlin.collections.EmptySet;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o00o0Oo0.BsUTWEAMAI  reason: case insensitive filesystem */
public final class C2819BsUTWEAMAI {
    public static final C2819BsUTWEAMAI HISPj7KHQ7 = new C2819BsUTWEAMAI(NetworkType.NOT_REQUIRED, false, false, false, false, -1, -1, EmptySet.INSTANCE);
    private final long contentTriggerMaxDelayMillis;
    private final long contentTriggerUpdateDelayMillis;
    private final Set<C2820DxDJysLV5r> contentUriTriggers;
    private final NetworkType requiredNetworkType;
    private final boolean requiresBatteryNotLow;
    private final boolean requiresCharging;
    private final boolean requiresDeviceIdle;
    private final boolean requiresStorageNotLow;

    public C2819BsUTWEAMAI(NetworkType networkType, boolean z, boolean z2, boolean z3, boolean z4, long j, long j2, Set set) {
        C8255OooO0o0.OooOOO0(networkType, "requiredNetworkType");
        C8255OooO0o0.OooOOO0(set, "contentUriTriggers");
        this.requiredNetworkType = networkType;
        this.requiresCharging = z;
        this.requiresDeviceIdle = z2;
        this.requiresBatteryNotLow = z3;
        this.requiresStorageNotLow = z4;
        this.contentTriggerUpdateDelayMillis = j;
        this.contentTriggerMaxDelayMillis = j2;
        this.contentUriTriggers = set;
    }

    public final boolean BsUTWEAMAI() {
        return !this.contentUriTriggers.isEmpty();
    }

    public final NetworkType DxDJysLV5r() {
        return this.requiredNetworkType;
    }

    public final long HISPj7KHQ7() {
        return this.contentTriggerMaxDelayMillis;
    }

    public final boolean OyIbF7L6XB() {
        return this.requiresStorageNotLow;
    }

    public final boolean R7N8DF4OVS() {
        return this.requiresBatteryNotLow;
    }

    public final boolean SJowARcXwM() {
        return this.requiresDeviceIdle;
    }

    public final long Wja3o2vx62() {
        return this.contentTriggerUpdateDelayMillis;
    }

    public final boolean cWbN6pumKk() {
        return this.requiresCharging;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (!C2819BsUTWEAMAI.class.equals(obj.getClass())) {
            return false;
        }
        C2819BsUTWEAMAI bsUTWEAMAI = (C2819BsUTWEAMAI) obj;
        if (this.requiresCharging == bsUTWEAMAI.requiresCharging && this.requiresDeviceIdle == bsUTWEAMAI.requiresDeviceIdle && this.requiresBatteryNotLow == bsUTWEAMAI.requiresBatteryNotLow && this.requiresStorageNotLow == bsUTWEAMAI.requiresStorageNotLow && this.contentTriggerUpdateDelayMillis == bsUTWEAMAI.contentTriggerUpdateDelayMillis && this.contentTriggerMaxDelayMillis == bsUTWEAMAI.contentTriggerMaxDelayMillis && this.requiredNetworkType == bsUTWEAMAI.requiredNetworkType) {
            return C8255OooO0o0.OooO0o(this.contentUriTriggers, bsUTWEAMAI.contentUriTriggers);
        }
        return false;
    }

    public final Set eyd3OXAZgV() {
        return this.contentUriTriggers;
    }

    public final int hashCode() {
        long j = this.contentTriggerUpdateDelayMillis;
        long j2 = this.contentTriggerMaxDelayMillis;
        return this.contentUriTriggers.hashCode() + (((((((((((((this.requiredNetworkType.hashCode() * 31) + (this.requiresCharging ? 1 : 0)) * 31) + (this.requiresDeviceIdle ? 1 : 0)) * 31) + (this.requiresBatteryNotLow ? 1 : 0)) * 31) + (this.requiresStorageNotLow ? 1 : 0)) * 31) + ((int) (j ^ (j >>> 32)))) * 31) + ((int) (j2 ^ (j2 >>> 32)))) * 31);
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public C2819BsUTWEAMAI(oOOO0O0O.o00o0Oo0.C2819BsUTWEAMAI r13) {
        /*
            r12 = this;
            java.lang.String r0 = "other"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r13, r0)
            boolean r3 = r13.requiresCharging
            boolean r4 = r13.requiresDeviceIdle
            androidx.work.NetworkType r2 = r13.requiredNetworkType
            boolean r5 = r13.requiresBatteryNotLow
            boolean r6 = r13.requiresStorageNotLow
            java.util.Set<oOOO0O0O.o00o0Oo0.DxDJysLV5r> r11 = r13.contentUriTriggers
            long r7 = r13.contentTriggerUpdateDelayMillis
            long r9 = r13.contentTriggerMaxDelayMillis
            r1 = r12
            r1.<init>(r2, r3, r4, r5, r6, r7, r9, r11)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o00o0Oo0.C2819BsUTWEAMAI.<init>(oOOO0O0O.o00o0Oo0.BsUTWEAMAI):void");
    }
}
