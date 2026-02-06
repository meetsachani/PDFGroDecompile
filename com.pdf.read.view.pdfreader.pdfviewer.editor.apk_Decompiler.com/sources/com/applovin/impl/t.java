package com.applovin.impl;

import android.text.TextUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.mediation.AppLovinUtils;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.sdk.AppLovinAdSize;
import com.applovin.sdk.AppLovinAdType;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.Map;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import org.json.JSONObject;

public final class t {
    private static final Map e = new HashMap();
    private static final Object f = new Object();
    private JSONObject a;

    /* renamed from: b  reason: collision with root package name */
    private final String f3530b;
    private AppLovinAdSize c;
    private AppLovinAdType d;

    private t(AppLovinAdSize appLovinAdSize, AppLovinAdType appLovinAdType, String str, boolean z, boolean z2) {
        String str2;
        if (!TextUtils.isEmpty(str) || !(appLovinAdType == null || appLovinAdSize == null)) {
            this.c = appLovinAdSize;
            this.d = appLovinAdType;
            if (StringUtils.isValidString(str)) {
                str2 = str.trim().toLowerCase(Locale.ENGLISH);
            } else {
                str2 = (appLovinAdSize.getLabel() + "_" + appLovinAdType.getLabel()).toLowerCase(Locale.ENGLISH);
            }
            str2 = z ? C2371HISPj7KHQ7.OyIbF7L6XB(str2, "_bidding") : str2;
            this.f3530b = z2 ? C2371HISPj7KHQ7.OyIbF7L6XB(str2, "_direct_sold") : str2;
            return;
        }
        throw new IllegalArgumentException("No zone identifier or type or size specified");
    }

    public static t a(String str) {
        return a((AppLovinAdSize) null, (AppLovinAdType) null, str);
    }

    public static t b(String str) {
        return a(AppLovinAdSize.INTERSTITIAL, AppLovinAdType.INCENTIVIZED, str);
    }

    public static t c() {
        return a(AppLovinAdSize.BANNER, AppLovinAdType.REGULAR);
    }

    public static t h() {
        return a(AppLovinAdSize.INTERSTITIAL, AppLovinAdType.INCENTIVIZED);
    }

    public static t j() {
        return a(AppLovinAdSize.LEADER, AppLovinAdType.REGULAR);
    }

    public static t k() {
        return a(AppLovinAdSize.MREC, AppLovinAdType.REGULAR);
    }

    public static t l() {
        return a(AppLovinAdSize.NATIVE, AppLovinAdType.NATIVE);
    }

    public static t m() {
        return a(AppLovinAdSize.INTERSTITIAL, AppLovinAdType.REGULAR);
    }

    public MaxAdFormat d() {
        AppLovinAdSize f2 = f();
        if (f2 == AppLovinAdSize.BANNER) {
            return MaxAdFormat.BANNER;
        }
        if (f2 == AppLovinAdSize.LEADER) {
            return MaxAdFormat.LEADER;
        }
        if (f2 == AppLovinAdSize.MREC) {
            return MaxAdFormat.MREC;
        }
        if (f2 == AppLovinAdSize.INTERSTITIAL) {
            if (g() == AppLovinAdType.REGULAR) {
                return MaxAdFormat.INTERSTITIAL;
            }
            if (g() == AppLovinAdType.APP_OPEN) {
                return MaxAdFormat.APP_OPEN;
            }
            if (g() == AppLovinAdType.INCENTIVIZED) {
                return MaxAdFormat.REWARDED;
            }
            return null;
        } else if (f2 == AppLovinAdSize.NATIVE) {
            return MaxAdFormat.NATIVE;
        } else {
            return null;
        }
    }

    public String e() {
        return this.f3530b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || t.class != obj.getClass()) {
            return false;
        }
        return this.f3530b.equalsIgnoreCase(((t) obj).f3530b);
    }

    public AppLovinAdSize f() {
        if (this.c == null && JsonUtils.valueExists(this.a, "ad_size")) {
            this.c = AppLovinAdSize.fromString(JsonUtils.getString(this.a, "ad_size", (String) null));
        }
        return this.c;
    }

    public AppLovinAdType g() {
        if (this.d == null && JsonUtils.valueExists(this.a, "ad_type")) {
            this.d = AppLovinAdType.fromString(JsonUtils.getString(this.a, "ad_type", (String) null));
        }
        return this.d;
    }

    public int hashCode() {
        return this.f3530b.hashCode();
    }

    public boolean i() {
        return a().contains(this);
    }

    public String toString() {
        return "AdZone{id=" + this.f3530b + ", zoneObject=" + this.a + '}';
    }

    public static t a(AppLovinAdSize appLovinAdSize, AppLovinAdType appLovinAdType) {
        return a(appLovinAdSize, appLovinAdType, (String) null);
    }

    public static t b() {
        return a(AppLovinAdSize.INTERSTITIAL, AppLovinAdType.APP_OPEN);
    }

    public static t a(AppLovinAdSize appLovinAdSize, AppLovinAdType appLovinAdType, String str) {
        return a(appLovinAdSize, appLovinAdType, str, false, false);
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v3, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v2, resolved type: com.applovin.impl.t} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static com.applovin.impl.t a(com.applovin.sdk.AppLovinAdSize r7, com.applovin.sdk.AppLovinAdType r8, java.lang.String r9, boolean r10, boolean r11) {
        /*
            com.applovin.impl.t r6 = new com.applovin.impl.t
            r0 = r6
            r1 = r7
            r2 = r8
            r3 = r9
            r4 = r10
            r5 = r11
            r0.<init>(r1, r2, r3, r4, r5)
            java.lang.Object r7 = f
            monitor-enter(r7)
            java.lang.String r8 = r6.f3530b     // Catch:{ all -> 0x0020 }
            java.util.Map r9 = e     // Catch:{ all -> 0x0020 }
            boolean r10 = r9.containsKey(r8)     // Catch:{ all -> 0x0020 }
            if (r10 == 0) goto L_0x0022
            java.lang.Object r8 = r9.get(r8)     // Catch:{ all -> 0x0020 }
            r6 = r8
            com.applovin.impl.t r6 = (com.applovin.impl.t) r6     // Catch:{ all -> 0x0020 }
            goto L_0x0025
        L_0x0020:
            r8 = move-exception
            goto L_0x0027
        L_0x0022:
            r9.put(r8, r6)     // Catch:{ all -> 0x0020 }
        L_0x0025:
            monitor-exit(r7)     // Catch:{ all -> 0x0020 }
            return r6
        L_0x0027:
            monitor-exit(r7)     // Catch:{ all -> 0x0020 }
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.applovin.impl.t.a(com.applovin.sdk.AppLovinAdSize, com.applovin.sdk.AppLovinAdType, java.lang.String, boolean, boolean):com.applovin.impl.t");
    }

    public static void a(JSONObject jSONObject) {
        if (jSONObject != null && jSONObject.has("ad_size") && jSONObject.has("ad_type")) {
            synchronized (f) {
                try {
                    t tVar = (t) e.get(JsonUtils.getString(jSONObject, AppLovinUtils.ServerParameterKeys.ZONE_ID, ""));
                    if (tVar != null) {
                        tVar.c = AppLovinAdSize.fromString(JsonUtils.getString(jSONObject, "ad_size", ""));
                        tVar.d = AppLovinAdType.fromString(JsonUtils.getString(jSONObject, "ad_type", ""));
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public static Collection a() {
        LinkedHashSet linkedHashSet = new LinkedHashSet(7);
        Collections.addAll(linkedHashSet, new t[]{c(), k(), j(), m(), b(), h(), l()});
        return Collections.unmodifiableSet(linkedHashSet);
    }
}
