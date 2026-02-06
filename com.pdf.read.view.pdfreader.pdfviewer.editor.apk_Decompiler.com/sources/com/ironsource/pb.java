package com.ironsource;

import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.xf;
import java.util.Locale;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOo00.C8337OooOOo0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

public final class pb implements xf, xf.a {
    @NotNull
    private JSONObject a = new JSONObject();

    private final JSONObject h() {
        JSONObject optJSONObject = this.a.optJSONObject(qb.a);
        return optJSONObject == null ? new JSONObject() : optJSONObject;
    }

    public void a(@Nullable JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = this.a;
        }
        this.a = jSONObject;
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose("setEpConfig: " + this.a);
    }

    public long b() {
        String optString = h().optString(sb.d);
        C8255OooO0o0.OooOO0o(optString, "traits.optString(LPM_DEL…_TIME_AFTER_INIT_PROCESS)");
        Long o0OOO0o = C8337OooOOo0.o0OOO0o(optString);
        if (o0OOO0o != null) {
            return o0OOO0o.longValue();
        }
        return 2000;
    }

    public int c() {
        String optString = h().optString(sb.f5125b);
        C8255OooO0o0.OooOO0o(optString, "traits.optString(ISN_CTRL_INIT_DELAY)");
        Integer o0ooOoO = C8337OooOOo0.o0ooOoO(optString);
        if (o0ooOoO != null) {
            return o0ooOoO.intValue();
        }
        return 0;
    }

    @NotNull
    public JSONObject config() {
        return this.a;
    }

    public boolean d() {
        return h().optBoolean(sb.e, true);
    }

    public long e() {
        String optString = h().optString(sb.c);
        C8255OooO0o0.OooOO0o(optString, "traits.optString(LPM_BN_…FRESH_ANIMATION_DURATION)");
        Long o0OOO0o = C8337OooOOo0.o0OOO0o(optString);
        if (o0OOO0o != null) {
            return o0OOO0o.longValue();
        }
        return 0;
    }

    public boolean f() {
        return h().optBoolean(sb.g, true);
    }

    public boolean g() {
        String optString = h().optString(sb.a);
        C8255OooO0o0.OooOO0o(optString, "traits.optString(IS_EP_CONFIG_ENABLED)");
        String lowerCase = optString.toLowerCase(Locale.ROOT);
        C8255OooO0o0.OooOO0o(lowerCase, "this as java.lang.String).toLowerCase(Locale.ROOT)");
        return lowerCase.equals("true");
    }

    public boolean a() {
        return h().optBoolean(sb.f, true);
    }
}
