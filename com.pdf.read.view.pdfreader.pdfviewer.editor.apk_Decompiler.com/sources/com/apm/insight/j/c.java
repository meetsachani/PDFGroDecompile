package com.apm.insight.j;

import android.os.Handler;
import android.text.TextUtils;
import com.apm.insight.a;
import com.apm.insight.e;
import com.mbridge.msdk.interstitial.view.MBInterstitialActivity;

public final class c extends a {
    public c(Handler handler) {
        super(handler, MBInterstitialActivity.WEB_LOAD_TIME);
    }

    public final void run() {
        if (!e.c().b()) {
            String d = e.a().d();
            if (TextUtils.isEmpty(d) || "0".equals(d)) {
                a(b());
                a.a((Object) "[DeviceIdTask] did is null, continue check.");
                return;
            }
            e.c().a(d);
            a.a((Object) "[DeviceIdTask] did is ".concat(String.valueOf(d)));
        }
    }
}
