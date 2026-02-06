package androidx.privacysandbox.ads.adservices.measurement;

import android.content.Context;
import android.os.Build;
import android.util.Log;
import oOOO0O0O.o.Wja3o2vx62;
import oOOO0O0O.o00Oo.C2351Wja3o2vx62;
import oOOO0O0O.o00Oo00o.C2366HISPj7KHQ7;
import oOOO0O0O.o00Oo00o.C2367Wja3o2vx62;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public abstract class HISPj7KHQ7 {
    public static C2351Wja3o2vx62 HISPj7KHQ7(Context context) {
        C8255OooO0o0.OooOOO0(context, "context");
        StringBuilder sb = new StringBuilder("AdServicesInfo.version=");
        int i = Build.VERSION.SDK_INT;
        C2367Wja3o2vx62 wja3o2vx62 = C2367Wja3o2vx62.HISPj7KHQ7;
        int i2 = 0;
        sb.append(i >= 33 ? wja3o2vx62.HISPj7KHQ7() : 0);
        Log.d("MeasurementManager", sb.toString());
        if ((i >= 33 ? wja3o2vx62.HISPj7KHQ7() : 0) >= 5) {
            Object systemService = context.getSystemService(Wja3o2vx62.OooO0oo());
            C8255OooO0o0.OooOO0o(systemService, "context.getSystemService…ementManager::class.java)");
            return new MeasurementManagerImplCommon(Wja3o2vx62.OooO0o(systemService));
        }
        C2366HISPj7KHQ7 hISPj7KHQ7 = C2366HISPj7KHQ7.HISPj7KHQ7;
        Object obj = null;
        if (((i == 31 || i == 32) ? hISPj7KHQ7.HISPj7KHQ7() : 0) < 9) {
            return null;
        }
        try {
            obj = new MeasurementManager$Companion$obtain$1(context).invoke(context);
        } catch (NoClassDefFoundError unused) {
            StringBuilder sb2 = new StringBuilder("Unable to find adservices code, check manifest for uses-library tag, versionS=");
            int i3 = Build.VERSION.SDK_INT;
            if (i3 == 31 || i3 == 32) {
                i2 = hISPj7KHQ7.HISPj7KHQ7();
            }
            sb2.append(i2);
            Log.d("MeasurementManager", sb2.toString());
        }
        return (C2351Wja3o2vx62) obj;
    }
}
