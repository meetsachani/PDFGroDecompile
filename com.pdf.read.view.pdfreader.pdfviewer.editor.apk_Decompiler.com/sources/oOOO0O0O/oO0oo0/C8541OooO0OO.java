package oOOO0O0O.oO0oo0;

import java.util.concurrent.TimeUnit;
import oOOO0O0O.oO0oo00O.C8553HISPj7KHQ7;
import oOOO0O0O.oO0oo00O.C8571OooOOo0;

/* renamed from: oOOO0O0O.oO0oo0.OooO0OO  reason: case insensitive filesystem */
public abstract class C8541OooO0OO {
    public static final long BsUTWEAMAI = TimeUnit.SECONDS.toNanos(C8553HISPj7KHQ7.R7N8DF4OVS("kotlinx.coroutines.scheduler.keep.alive.sec", 60, 1, Long.MAX_VALUE));
    public static final int DxDJysLV5r = C8553HISPj7KHQ7.cWbN6pumKk("kotlinx.coroutines.scheduler.max.pool.size", 2097150, 0, 2097150, 4);
    public static final String HISPj7KHQ7;
    public static final C8548cWbN6pumKk R7N8DF4OVS = C8548cWbN6pumKk.HISPj7KHQ7;
    public static final C8539OooO00o SJowARcXwM = new C8539OooO00o(1);
    public static final long Wja3o2vx62 = C8553HISPj7KHQ7.R7N8DF4OVS("kotlinx.coroutines.scheduler.resolution.ns", 100000, 1, Long.MAX_VALUE);
    public static final C8539OooO00o cWbN6pumKk = new C8539OooO00o(0);
    public static final int eyd3OXAZgV;

    static {
        String str;
        int i = C8571OooOOo0.HISPj7KHQ7;
        try {
            str = System.getProperty("kotlinx.coroutines.scheduler.default.name");
        } catch (SecurityException unused) {
            str = null;
        }
        if (str == null) {
            str = "DefaultDispatcher";
        }
        HISPj7KHQ7 = str;
        int HISPj7KHQ72 = C8571OooOOo0.HISPj7KHQ7();
        if (HISPj7KHQ72 < 2) {
            HISPj7KHQ72 = 2;
        }
        eyd3OXAZgV = C8553HISPj7KHQ7.cWbN6pumKk("kotlinx.coroutines.scheduler.core.pool.size", HISPj7KHQ72, 1, 0, 8);
    }
}
