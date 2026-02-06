package com.inmobi.media;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Bundle;
import com.inmobi.commons.core.configs.SignalsConfig;
import java.util.LinkedHashMap;
import kotlin.HISPj7KHQ7;
import oOOO0O0O.oO0oO0.OooOO0;
import oOOO0O0O.oO0oO00o.C8218SJowARcXwM;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: com.inmobi.media.fa  reason: case insensitive filesystem */
public final class C5815fa {
    public static String a;

    /* renamed from: b  reason: collision with root package name */
    public static C6063wa f4493b;
    public static final SignalsConfig c = ((SignalsConfig) V4.a("signals", "null cannot be cast to non-null type com.inmobi.commons.core.configs.SignalsConfig", (J2) null));
    public static int d;
    public static final C8218SJowARcXwM e = HISPj7KHQ7.Wja3o2vx62(C5800ea.a);

    static {
        LinkedHashMap linkedHashMap = K2.a;
    }

    public static boolean a(Context context) {
        boolean z;
        C8255OooO0o0.OooOOO0(context, "context");
        if (!E3.G()) {
            return false;
        }
        if (!((Boolean) e.getValue()).booleanValue()) {
            C5920ma.a(new C5860ia(2230));
            return false;
        }
        try {
            ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128);
            C8255OooO0o0.OooOO0o(applicationInfo, "getApplicationInfo(...)");
            Bundle bundle = applicationInfo.metaData;
            String string = bundle != null ? bundle.getString("com.google.android.play.billingclient.version") : null;
            z = OooOO0.o00000(c.getPurchases().getVersionList(), string);
            if (!z) {
                C5920ma.a(new C5890ka(string));
            }
        } catch (Exception unused) {
            z = false;
        }
        if (!z) {
            return false;
        }
        int i = d;
        if (i != 1 && i != 2) {
            return true;
        }
        C5920ma.a(new C5860ia(i != 1 ? i != 2 ? (short) 0 : 2232 : 2231));
        return false;
    }
}
