package com.moloco.sdk.internal.services;

import android.content.Context;
import android.content.res.Resources;
import android.os.Build;
import android.os.SystemClock;
import android.telephony.TelephonyManager;
import java.util.Locale;
import kotlin.HISPj7KHQ7;
import oOOO0O0O.o000OOo0.Wja3o2vx62;
import oOOO0O0O.oO0oO00o.C8218SJowARcXwM;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: com.moloco.sdk.internal.services.OooO0o0  reason: case insensitive filesystem */
public final class C6899OooO0o0 {
    public final Context HISPj7KHQ7;
    public final C8218SJowARcXwM Wja3o2vx62 = HISPj7KHQ7.Wja3o2vx62(new i$a(this));

    public C6899OooO0o0(Context context) {
        this.HISPj7KHQ7 = context;
    }

    public final OooOOOO HISPj7KHQ7() {
        String str = Build.MANUFACTURER;
        String str2 = str == null ? "" : str;
        String str3 = Build.MODEL;
        String str4 = str3 == null ? "" : str3;
        String str5 = Build.HARDWARE;
        String str6 = str5 == null ? "" : str5;
        boolean booleanValue = ((Boolean) this.Wja3o2vx62.getValue()).booleanValue();
        String str7 = Build.VERSION.RELEASE;
        C8255OooO0o0.OooOO0o(str7, "RELEASE");
        int i = Build.VERSION.SDK_INT;
        String language = Locale.getDefault().getLanguage();
        C8255OooO0o0.OooOO0o(language, "getDefault().language");
        TelephonyManager telephonyManager = (TelephonyManager) Wja3o2vx62.getSystemService(this.HISPj7KHQ7, TelephonyManager.class);
        String networkOperatorName = telephonyManager != null ? telephonyManager.getNetworkOperatorName() : null;
        if (networkOperatorName == null) {
            networkOperatorName = "";
        }
        float f = Resources.getSystem().getDisplayMetrics().density;
        long currentTimeMillis = System.currentTimeMillis() - SystemClock.elapsedRealtime();
        String str8 = str5 == null ? "" : str5;
        String str9 = Build.BRAND;
        return new OooOOOO(str2, str4, str6, booleanValue, str7, i, language, networkOperatorName, f, currentTimeMillis, str8, str9 == null ? "" : str9);
    }
}
