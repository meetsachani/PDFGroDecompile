package oOOO0O0O.o00o0oOO;

import android.content.ComponentName;
import android.content.Context;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.ironsource.x4;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o00o0Oo0.C2830OooO0oo;

/* renamed from: oOOO0O0O.o00o0oOO.OooO0Oo  reason: case insensitive filesystem */
public abstract class C2922OooO0Oo {
    private static final String TAG = C2830OooO0oo.OyIbF7L6XB("PackageManagerHelper");

    public static void HISPj7KHQ7(Context context, Class cls, boolean z) {
        String str = x4.e;
        try {
            context.getPackageManager().setComponentEnabledSetting(new ComponentName(context, cls.getName()), z ? 1 : 2, 1);
            C2830OooO0oo BsUTWEAMAI = C2830OooO0oo.BsUTWEAMAI();
            String str2 = TAG;
            StringBuilder sb = new StringBuilder();
            sb.append(cls.getName());
            sb.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
            sb.append(z ? "enabled" : str);
            BsUTWEAMAI.HISPj7KHQ7(str2, sb.toString());
        } catch (Exception e) {
            C2830OooO0oo BsUTWEAMAI2 = C2830OooO0oo.BsUTWEAMAI();
            String str3 = TAG;
            StringBuilder sb2 = new StringBuilder();
            C0810OooO0o.OooOOo0(cls, sb2, "could not be ");
            if (z) {
                str = "enabled";
            }
            sb2.append(str);
            BsUTWEAMAI2.Wja3o2vx62(str3, sb2.toString(), e);
        }
    }
}
