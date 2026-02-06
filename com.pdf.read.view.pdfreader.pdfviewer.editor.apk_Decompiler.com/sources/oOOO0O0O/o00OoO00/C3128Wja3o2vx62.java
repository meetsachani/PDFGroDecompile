package oOOO0O0O.o00oOo00;

import android.app.ActivityManager;
import android.content.Context;
import oOOO0O0O.o000OOo0.Wja3o2vx62;
import oOOO0O0O.o00OO0o.C2264OooO0o0;
import oOOO0O0O.o00oOoOO.C3167R7N8DF4OVS;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o00oOo00.Wja3o2vx62  reason: case insensitive filesystem */
public final class C3128Wja3o2vx62 {
    private final Context context;
    private int maxSizeBytes;
    private double maxSizePercent;
    private boolean strongReferencesEnabled;
    private boolean weakReferencesEnabled;

    public C3128Wja3o2vx62(Context context2) {
        this.context = context2;
        int i = C3167R7N8DF4OVS.HISPj7KHQ7;
        double d = 0.2d;
        try {
            Object systemService = Wja3o2vx62.getSystemService(context2, ActivityManager.class);
            C8255OooO0o0.OooOO0(systemService);
            if (((ActivityManager) systemService).isLowRamDevice()) {
                d = 0.15d;
            }
        } catch (Exception unused) {
        }
        this.maxSizePercent = d;
        this.strongReferencesEnabled = true;
        this.weakReferencesEnabled = true;
    }

    public final C3129cWbN6pumKk HISPj7KHQ7() {
        C3124OooO0Oo oooO0Oo;
        int i;
        int i2;
        C3125OooO0o0 oooO0OO = this.weakReferencesEnabled ? new OooO0OO() : new C2264OooO0o0(15);
        if (this.strongReferencesEnabled) {
            double d = this.maxSizePercent;
            if (d > 0.0d) {
                Context context2 = this.context;
                int i3 = C3167R7N8DF4OVS.HISPj7KHQ7;
                try {
                    Object systemService = Wja3o2vx62.getSystemService(context2, ActivityManager.class);
                    C8255OooO0o0.OooOO0(systemService);
                    ActivityManager activityManager = (ActivityManager) systemService;
                    i2 = (context2.getApplicationInfo().flags & 1048576) != 0 ? activityManager.getLargeMemoryClass() : activityManager.getMemoryClass();
                } catch (Exception unused) {
                    i2 = 256;
                }
                double d2 = d * ((double) i2);
                double d3 = (double) 1024;
                i = (int) (d2 * d3 * d3);
            } else {
                i = this.maxSizeBytes;
            }
            oooO0Oo = i > 0 ? new OooO00o(i, oooO0OO) : new C3123HISPj7KHQ7(oooO0OO);
        } else {
            oooO0Oo = new C3123HISPj7KHQ7(oooO0OO);
        }
        return new C3129cWbN6pumKk(oooO0Oo, oooO0OO);
    }
}
