package oOOO0O0O.o00o0oOO;

import android.content.Context;
import android.os.PowerManager;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import oOOO0O0O.o00o0Oo0.C2830OooO0oo;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o00o0oOO.OooOO0  reason: case insensitive filesystem */
public abstract class C2927OooOO0 {
    private static final String TAG;

    static {
        String OyIbF7L6XB = C2830OooO0oo.OyIbF7L6XB("WakeLocks");
        C8255OooO0o0.OooOO0o(OyIbF7L6XB, "tagWithPrefix(\"WakeLocks\")");
        TAG = OyIbF7L6XB;
    }

    public static final void HISPj7KHQ7() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        synchronized (C2928OooOO0O.HISPj7KHQ7) {
            linkedHashMap.putAll(C2928OooOO0O.HISPj7KHQ7());
            Unit unit = Unit.INSTANCE;
        }
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            PowerManager.WakeLock wakeLock = (PowerManager.WakeLock) entry.getKey();
            String str = (String) entry.getValue();
            if (wakeLock != null && wakeLock.isHeld()) {
                C2830OooO0oo BsUTWEAMAI = C2830OooO0oo.BsUTWEAMAI();
                String str2 = TAG;
                BsUTWEAMAI.OooO0O0(str2, "WakeLock held for " + str);
            }
        }
    }

    public static final PowerManager.WakeLock Wja3o2vx62(Context context, String str) {
        C8255OooO0o0.OooOOO0(context, "context");
        C8255OooO0o0.OooOOO0(str, "tag");
        Object systemService = context.getApplicationContext().getSystemService("power");
        C8255OooO0o0.OooOO0O(systemService, "null cannot be cast to non-null type android.os.PowerManager");
        String concat = "WorkManager: ".concat(str);
        PowerManager.WakeLock newWakeLock = ((PowerManager) systemService).newWakeLock(1, concat);
        synchronized (C2928OooOO0O.HISPj7KHQ7) {
            String str2 = (String) C2928OooOO0O.HISPj7KHQ7().put(newWakeLock, concat);
        }
        C8255OooO0o0.OooOO0o(newWakeLock, "wakeLock");
        return newWakeLock;
    }
}
