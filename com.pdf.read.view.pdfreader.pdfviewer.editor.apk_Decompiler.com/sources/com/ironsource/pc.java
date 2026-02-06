package com.ironsource;

import android.content.Context;
import com.ironsource.d9;
import com.ironsource.environment.ContextProvider;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.p;
import com.ironsource.mediationsdk.server.HttpFunctions;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import java.util.List;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

public final class pc implements op {
    private boolean a = true;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private String f5063b = qc.j;

    public static final class a implements ff {
        public void a(boolean z) {
            if (!z) {
                IronLog.API.error("failed to send impression data");
            }
        }
    }

    private final JSONObject b() {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("deviceOS", "android");
        Context applicationContext = ContextProvider.getInstance().getApplicationContext();
        if (applicationContext != null) {
            jSONObject.put("deviceType", IronSourceUtils.getDeviceType(applicationContext));
            ek ironSourceAdvId = IronSourceUtils.getIronSourceAdvId(applicationContext);
            if (ironSourceAdvId != null) {
                jSONObject.put("advId", ironSourceAdvId.c());
                jSONObject.put("advIdType", ironSourceAdvId.d());
            }
        }
        String k = p.j().k();
        if (k != null) {
            jSONObject.put(d9.i.g, k);
        }
        return jSONObject;
    }

    public void a() {
    }

    public void d(@Nullable String str) {
    }

    public final void a(@NotNull String str, @NotNull JSONObject jSONObject) {
        C8255OooO0o0.OooOOO0(str, "dataSource");
        C8255OooO0o0.OooOOO0(jSONObject, "impressionData");
        if (!this.a) {
            IronLog.INTERNAL.verbose("disabled from server");
            return;
        }
        try {
            JSONObject b2 = b();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.putOpt("externalMediationSource", str);
            jSONObject2.putOpt("externalMediationData", jSONObject);
            jSONObject2.putOpt("clientParams", b2);
            IronLog ironLog = IronLog.API;
            ironLog.info("impressionData: " + jSONObject2);
            HttpFunctions.sendPostRequest(this.f5063b, jSONObject2.toString(), (ff) new a());
        } catch (Exception e) {
            q9.d().a((Throwable) e);
            IronLog ironLog2 = IronLog.API;
            ironLog2.error("exception " + e.getMessage() + " sending impression data");
        }
    }

    public void a(@Nullable List<IronSource.AD_UNIT> list, boolean z, @Nullable u8 u8Var) {
        if (u8Var != null) {
            z3 b2 = u8Var.b();
            j4 f = b2 != null ? b2.f() : null;
            C8255OooO0o0.OooOO0(f);
            this.a = f.l();
            this.f5063b = u8Var.b().f().d();
        }
    }
}
