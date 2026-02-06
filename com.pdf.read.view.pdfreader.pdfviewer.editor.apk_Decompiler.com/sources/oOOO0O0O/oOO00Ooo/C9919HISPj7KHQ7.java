package oOOO0O0O.oOo00ooo;

import android.content.Context;
import android.telephony.TelephonyManager;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oOo00ooo.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C9919HISPj7KHQ7 {
    private C9919HISPj7KHQ7() {
    }

    public final String getCarrierName$vungle_ads_release(@NotNull Context context) {
        C8255OooO0o0.OooOOO0(context, "context");
        Object systemService = context.getSystemService("phone");
        C8255OooO0o0.OooOO0O(systemService, "null cannot be cast to non-null type android.telephony.TelephonyManager");
        return ((TelephonyManager) systemService).getNetworkOperatorName();
    }

    public /* synthetic */ C9919HISPj7KHQ7(C8263OyIbF7L6XB oyIbF7L6XB) {
        this();
    }
}
