package com.ironsource;

import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

public final class tt {
    @Nullable
    private ad a;

    public final class a extends st {
        public a() {
        }

        public void run() {
            JSONObject mediationAdditionalData = IronSourceUtils.getMediationAdditionalData(false);
            try {
                mediationAdditionalData.put(IronSourceConstants.EVENTS_DURATION, a());
            } catch (JSONException e) {
                q9.d().a((Throwable) e);
                IronLog.INTERNAL.error(e.toString());
            }
            kq.P.a(new zb(ac.APP_ENTER_BACKGROUND, mediationAdditionalData));
        }
    }

    public final void a(@NotNull jf jfVar) {
        C8255OooO0o0.OooOOO0(jfVar, "applicationLifecycleService");
        this.a = new ad(jfVar, new a());
    }
}
