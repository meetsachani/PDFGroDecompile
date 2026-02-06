package androidx.privacysandbox.ads.adservices.topics;

import android.content.Context;
import android.os.Build;
import android.util.Log;
import oOOO0O0O.eyd3OXAZgV.eyd3OXAZgV;
import oOOO0O0O.o00Oo00o.C2366HISPj7KHQ7;
import oOOO0O0O.o00Oo00o.C2367Wja3o2vx62;
import oOOO0O0O.o00OoO0.C2454BsUTWEAMAI;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oOO000oo.C8900eyd3OXAZgV;

public abstract class HISPj7KHQ7 {
    public static C2454BsUTWEAMAI HISPj7KHQ7(Context context) {
        C8255OooO0o0.OooOOO0(context, "context");
        int i = Build.VERSION.SDK_INT;
        C2367Wja3o2vx62 wja3o2vx62 = C2367Wja3o2vx62.HISPj7KHQ7;
        int i2 = 0;
        Object obj = null;
        Class cls = eyd3OXAZgV.class;
        if ((i >= 33 ? wja3o2vx62.HISPj7KHQ7() : 0) < 11) {
            if ((i >= 33 ? wja3o2vx62.HISPj7KHQ7() : 0) < 5) {
                if ((i >= 33 ? wja3o2vx62.HISPj7KHQ7() : 0) != 4) {
                    C2366HISPj7KHQ7 hISPj7KHQ7 = C2366HISPj7KHQ7.HISPj7KHQ7;
                    if (((i == 31 || i == 32) ? hISPj7KHQ7.HISPj7KHQ7() : 0) >= 11) {
                        try {
                            obj = new TopicsManager$Companion$obtain$1(context).invoke(context);
                        } catch (NoClassDefFoundError unused) {
                            StringBuilder sb = new StringBuilder("Unable to find adservices code, check manifest for uses-library tag, versionS=");
                            int i3 = Build.VERSION.SDK_INT;
                            if (i3 == 31 || i3 == 32) {
                                i2 = hISPj7KHQ7.HISPj7KHQ7();
                            }
                            sb.append(i2);
                            Log.d("TopicsManager", sb.toString());
                        }
                        return (C2454BsUTWEAMAI) obj;
                    }
                    if (((i == 31 || i == 32) ? hISPj7KHQ7.HISPj7KHQ7() : 0) < 9) {
                        return null;
                    }
                    try {
                        obj = new TopicsManager$Companion$obtain$2(context).invoke(context);
                    } catch (NoClassDefFoundError unused2) {
                        StringBuilder sb2 = new StringBuilder("Unable to find adservices code, check manifest for uses-library tag, versionS=");
                        int i4 = Build.VERSION.SDK_INT;
                        if (i4 == 31 || i4 == 32) {
                            i2 = hISPj7KHQ7.HISPj7KHQ7();
                        }
                        sb2.append(i2);
                        Log.d("TopicsManager", sb2.toString());
                    }
                    return (C2454BsUTWEAMAI) obj;
                }
                Object systemService = context.getSystemService(cls);
                C8255OooO0o0.OooOO0o(systemService, "context.getSystemService…opicsManager::class.java)");
                C8900eyd3OXAZgV.OooO0O0(systemService);
                throw null;
            }
            Object systemService2 = context.getSystemService(cls);
            C8255OooO0o0.OooOO0o(systemService2, "context.getSystemService…opicsManager::class.java)");
            C8900eyd3OXAZgV.OooO0O0(systemService2);
            throw null;
        }
        Object systemService3 = context.getSystemService(cls);
        C8255OooO0o0.OooOO0o(systemService3, "context.getSystemService…opicsManager::class.java)");
        C8900eyd3OXAZgV.OooO0O0(systemService3);
        throw null;
    }
}
