package oOOO0O0O.OooOOO0;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import oOOO0O0O.OooOO0o.C0422HISPj7KHQ7;
import oOOO0O0O.OooOO0o.C0423Wja3o2vx62;
import oOOO0O0O.OooOO0o.DxDJysLV5r;
import oOOO0O0O.OooOOoo.R7N8DF4OVS;
import oOOO0O0O.OooOOoo.SJowARcXwM;
import oOOO0O0O.OooOo0.C0449SJowARcXwM;

public abstract class Wja3o2vx62 {
    private static final String TAG = "TypefaceCompat";
    private static final C0449SJowARcXwM sTypefaceCache = new C0449SJowARcXwM(16);
    private static final R7N8DF4OVS sTypefaceCompatImpl = new DxDJysLV5r();

    public static Typeface BsUTWEAMAI(Resources resources, int i, int i2) {
        return (Typeface) sTypefaceCache.HISPj7KHQ7(DxDJysLV5r(resources, i, i2));
    }

    public static String DxDJysLV5r(Resources resources, int i, int i2) {
        return resources.getResourcePackageName(i) + "-" + i + "-" + i2;
    }

    public static Typeface HISPj7KHQ7(Context context, R7N8DF4OVS[] r7n8df4ovsArr, int i) {
        return sTypefaceCompatImpl.Wja3o2vx62(context, r7n8df4ovsArr, i);
    }

    public static Typeface Wja3o2vx62(Context context, C0422HISPj7KHQ7 hISPj7KHQ7, Resources resources, int i, int i2, com.moloco.sdk.acm.eventprocessing.Wja3o2vx62 wja3o2vx62) {
        Typeface typeface;
        if (hISPj7KHQ7 instanceof DxDJysLV5r) {
            DxDJysLV5r dxDJysLV5r = (DxDJysLV5r) hISPj7KHQ7;
            typeface = SJowARcXwM.eyd3OXAZgV(context, dxDJysLV5r.Wja3o2vx62(), wja3o2vx62, dxDJysLV5r.HISPj7KHQ7() == 0, dxDJysLV5r.eyd3OXAZgV(), i2);
        } else {
            typeface = sTypefaceCompatImpl.HISPj7KHQ7(context, (C0423Wja3o2vx62) hISPj7KHQ7, resources, i2);
            if (typeface != null) {
                wja3o2vx62.OooO(typeface);
            } else {
                wja3o2vx62.OooO0oo(-3);
            }
        }
        if (typeface != null) {
            sTypefaceCache.Wja3o2vx62(DxDJysLV5r(resources, i, i2), typeface);
        }
        return typeface;
    }

    public static Typeface eyd3OXAZgV(Context context, Resources resources, int i, String str, int i2) {
        Typeface eyd3OXAZgV = sTypefaceCompatImpl.eyd3OXAZgV(context, resources, i, str, i2);
        if (eyd3OXAZgV != null) {
            sTypefaceCache.Wja3o2vx62(DxDJysLV5r(resources, i, i2), eyd3OXAZgV);
        }
        return eyd3OXAZgV;
    }
}
