package com.applovin.impl;

import android.content.Context;
import android.provider.Settings;
import android.view.View;
import com.applovin.adview.AppLovinFullscreenActivity;
import com.applovin.impl.sdk.ad.AppLovinAdImpl;
import com.applovin.impl.sdk.ad.b;
import com.applovin.impl.sdk.k;
import com.applovin.impl.sdk.utils.StringUtils;
import java.util.Map;

public abstract class g {
    public static void a(b bVar, AppLovinFullscreenActivity appLovinFullscreenActivity, k kVar) {
        String b2 = d.b(appLovinFullscreenActivity);
        String a = d.a(appLovinFullscreenActivity);
        String packageName = appLovinFullscreenActivity.getPackageName();
        boolean z = false;
        boolean z2 = StringUtils.isValidString(b2) && !b2.equals(packageName);
        if (StringUtils.isValidString(a) && !a.equals(packageName)) {
            z = true;
        }
        if (z2 || z) {
            Map a2 = a2.a((AppLovinAdImpl) bVar);
            a2.put("activity_task_affinity_mismatch", String.valueOf(z2));
            a2.put("base_activity_task_affinity_mismatch", String.valueOf(z));
            kVar.E().a(y1.l0, "taskAffinityMismatch", a2);
        }
    }

    public static void a(com.applovin.impl.adview.b bVar, k kVar) {
        if (bVar != null) {
            boolean a = r.a((View) bVar);
            boolean a2 = a(bVar.getContext());
            if (a2 || a) {
                Map a3 = a2.a((AppLovinAdImpl) bVar.getCurrentAd());
                a3.put("can_draw_overlays", String.valueOf(a2));
                a3.put("is_ad_view_overlaid", String.valueOf(a));
                kVar.E().a(y1.l0, "overlayViolation", a3);
            }
        }
    }

    private static boolean a(Context context) {
        if (k0.e()) {
            return Settings.canDrawOverlays(context);
        }
        return k0.a("android.permission.SYSTEM_ALERT_WINDOW", context);
    }
}
