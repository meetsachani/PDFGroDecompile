package oOOO0O0O.o00o0o;

import android.content.Context;
import oOOO0O0O.o00o0oo0.C2951Wja3o2vx62;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o00o0o.OooO0Oo  reason: case insensitive filesystem */
public final class C2868OooO0Oo {
    private final C2873cWbN6pumKk batteryChargingTracker;
    private final C2874eyd3OXAZgV batteryNotLowTracker;
    private final C2873cWbN6pumKk networkStateTracker;
    private final C2873cWbN6pumKk storageNotLowTracker;

    /* JADX WARNING: type inference failed for: r1v1, types: [oOOO0O0O.o00o0o.BsUTWEAMAI, oOOO0O0O.o00o0o.eyd3OXAZgV] */
    public C2868OooO0Oo(Context context, C2951Wja3o2vx62 wja3o2vx62) {
        C8255OooO0o0.OooOOO0(context, "context");
        Context applicationContext = context.getApplicationContext();
        C8255OooO0o0.OooOO0o(applicationContext, "context.applicationContext");
        C2864HISPj7KHQ7 hISPj7KHQ7 = new C2864HISPj7KHQ7(applicationContext, wja3o2vx62, 0);
        Context applicationContext2 = context.getApplicationContext();
        C8255OooO0o0.OooOO0o(applicationContext2, "context.applicationContext");
        ? bsUTWEAMAI = new C2862BsUTWEAMAI(applicationContext2, wja3o2vx62);
        Context applicationContext3 = context.getApplicationContext();
        C8255OooO0o0.OooOO0o(applicationContext3, "context.applicationContext");
        int i = C2866OooO0O0.HISPj7KHQ7;
        C2865OooO00o oooO00o = new C2865OooO00o(applicationContext3, wja3o2vx62);
        Context applicationContext4 = context.getApplicationContext();
        C8255OooO0o0.OooOO0o(applicationContext4, "context.applicationContext");
        C2864HISPj7KHQ7 hISPj7KHQ72 = new C2864HISPj7KHQ7(applicationContext4, wja3o2vx62, 1);
        this.batteryChargingTracker = hISPj7KHQ7;
        this.batteryNotLowTracker = bsUTWEAMAI;
        this.networkStateTracker = oooO00o;
        this.storageNotLowTracker = hISPj7KHQ72;
    }

    public final C2873cWbN6pumKk DxDJysLV5r() {
        return this.storageNotLowTracker;
    }

    public final C2873cWbN6pumKk HISPj7KHQ7() {
        return this.batteryChargingTracker;
    }

    public final C2874eyd3OXAZgV Wja3o2vx62() {
        return this.batteryNotLowTracker;
    }

    public final C2873cWbN6pumKk eyd3OXAZgV() {
        return this.networkStateTracker;
    }
}
