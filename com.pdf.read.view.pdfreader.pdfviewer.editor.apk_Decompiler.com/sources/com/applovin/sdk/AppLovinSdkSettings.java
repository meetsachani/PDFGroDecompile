package com.applovin.sdk;

import android.content.Context;
import android.text.TextUtils;
import com.applovin.impl.a7;
import com.applovin.impl.p0;
import com.applovin.impl.sdk.k;
import com.applovin.impl.sdk.l;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.y1;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o00oO0o.C3038OoooO;
import org.json.JSONObject;

public class AppLovinSdkSettings {
    private boolean a;

    /* renamed from: b  reason: collision with root package name */
    private boolean f3611b;
    private boolean c = true;
    private boolean d = true;
    private String e;
    private String f;
    private String g;
    private final Map h = C0810OooO0o.OooOOO0();
    private final Map i = C0810OooO0o.OooOOO0();
    private final AppLovinTermsAndPrivacyPolicyFlowSettings j;
    private k k;
    private String l = "";
    private final Map<String, Object> localSettings = new HashMap();

    public AppLovinSdkSettings(Context context) {
        if (context == null) {
            o.h("AppLovinSdkSettings", "context cannot be null. Please provide a valid context.");
        }
        Context d2 = a7.d(context);
        this.a = a7.k(d2);
        this.j = p0.a(d2);
        this.l = d2.getPackageName();
        a(d2);
    }

    private void a(Context context) {
        int identifier = context.getResources().getIdentifier("applovin_settings", "raw", context.getPackageName());
        if (identifier != 0) {
            String a2 = a7.a(identifier, context, (k) null);
            this.h.putAll(JsonUtils.tryToStringMap(StringUtils.isValidString(a2) ? JsonUtils.jsonObjectFromJsonString(a2, new JSONObject()) : new JSONObject()));
        }
    }

    public void attachAppLovinSdk(k kVar) {
        this.k = kVar;
        if (StringUtils.isValidString(this.e)) {
            kVar.s0().a(Arrays.asList(this.e.split(",")));
            this.e = null;
        }
        if (this.f != null) {
            kVar.O();
            if (o.a()) {
                o O = kVar.O();
                O.a("AppLovinSdkSettings", "Setting user id: " + this.f);
            }
            kVar.w0().a(this.f);
            this.f = null;
        }
        if (StringUtils.isValidString(this.g)) {
            l.a(this.g, kVar);
            this.g = null;
        }
        for (Map.Entry entry : this.i.entrySet()) {
            kVar.v0().a(y1.j, "preInitExtraParameter", (Map) CollectionUtils.hashMap("details", ((String) entry.getKey()) + ":" + ((String) entry.getValue())));
        }
        this.i.clear();
    }

    public Map<String, String> getExtraParameters() {
        Map<String, String> map;
        synchronized (this.h) {
            map = CollectionUtils.map(this.h);
        }
        return map;
    }

    public AppLovinTermsAndPrivacyPolicyFlowSettings getTermsAndPrivacyPolicyFlowSettings() {
        return this.j;
    }

    public String getUserIdentifier() {
        k kVar = this.k;
        return kVar == null ? this.f : kVar.w0().e();
    }

    public boolean isCreativeDebuggerEnabled() {
        return this.c;
    }

    public boolean isMuted() {
        return this.f3611b;
    }

    public boolean isVerboseLoggingEnabled() {
        return this.a;
    }

    public void setCreativeDebuggerEnabled(boolean z) {
        o.e("AppLovinSdkSettings", "setCreativeDebuggerEnabled(creativeDebuggerEnabled=" + z + ")");
        if (this.c != z) {
            this.c = z;
            k kVar = this.k;
            if (kVar != null) {
                if (z) {
                    kVar.z().l();
                } else {
                    kVar.z().k();
                }
            }
        }
    }

    public void setExtraParameter(String str, String str2) {
        o.e("AppLovinSdkSettings", C2371HISPj7KHQ7.OooO00o("setExtraParameter(key=", str, ", value=", str2, ")"));
        if (TextUtils.isEmpty(str)) {
            o.h("AppLovinSdkSettings", "Failed to set extra parameter for null or empty key: " + str);
            return;
        }
        String trim = str2 != null ? str2.trim() : null;
        if ("test_mode_network".equalsIgnoreCase(str)) {
            if (this.k == null) {
                this.e = trim;
            } else if (StringUtils.isValidString(trim)) {
                this.k.s0().a(Arrays.asList(trim.split(",")));
            } else {
                this.k.s0().a((String) null);
            }
        } else if ("fan".equals(str) || "esc".equals(str)) {
            if (!this.l.startsWith("com.unity.")) {
                return;
            }
        } else if ("disable_all_logs".equals(str)) {
            o.a(Boolean.parseBoolean(trim));
        } else if ("package_name_override".equals(str)) {
            k kVar = this.k;
            if (kVar != null) {
                l.a(trim, kVar);
            } else {
                this.g = trim;
            }
        }
        if (this.k != null) {
            this.k.v0().a(y1.j, "postInitExtraParameter", (Map) CollectionUtils.hashMap("details", str + ":" + str2));
        } else {
            this.i.put(str, trim);
        }
        this.h.put(str, trim);
    }

    public void setMuted(boolean z) {
        o.e("AppLovinSdkSettings", "setMuted(muted=" + z + ")");
        this.f3611b = z;
    }

    public void setShouldFailAdDisplayIfDontKeepActivitiesIsEnabled(boolean z) {
        o.e("AppLovinSdkSettings", "setShouldFailAdDisplayIfDontKeepActivitiesIsEnabled(shouldFailAdDisplayIfDontKeepActivitiesIsEnabled=" + z + ")");
        this.d = z;
    }

    public void setUserIdentifier(String str) {
        o.e("AppLovinSdkSettings", "setUserIdentifier(userIdentifier=" + str + ")");
        if (StringUtils.isValidString(str) && str.length() > a7.b(8)) {
            o.h("AppLovinSdk", "Provided user id longer than supported (" + str.length() + " bytes, " + a7.b(8) + " maximum)");
        }
        k kVar = this.k;
        if (kVar != null) {
            kVar.O();
            if (o.a()) {
                C3038OoooO.OooOOO0("Setting user id: ", str, this.k.O(), "AppLovinSdkSettings");
            }
            this.k.w0().a(str);
            return;
        }
        this.f = str;
    }

    public void setVerboseLogging(boolean z) {
        o.e("AppLovinSdkSettings", "setVerboseLogging(isVerboseLoggingEnabled=" + z + ")");
        if (a7.k()) {
            o.h("AppLovinSdkSettings", "Ignoring setting of verbose logging - it is configured from Android manifest already.");
            if (a7.k((Context) null) != z) {
                o.h("AppLovinSdkSettings", "Attempted to programmatically set verbose logging flag to value different from value configured in Android Manifest.");
                return;
            }
            return;
        }
        this.a = z;
    }

    public boolean shouldFailAdDisplayIfDontKeepActivitiesIsEnabled() {
        return this.d;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("AppLovinSdkSettings{isVerboseLoggingEnabled=");
        sb.append(this.a);
        sb.append(", muted=");
        sb.append(this.f3611b);
        sb.append(", creativeDebuggerEnabled=");
        return C2371HISPj7KHQ7.OooO0oo(sb, this.c, '}');
    }
}
