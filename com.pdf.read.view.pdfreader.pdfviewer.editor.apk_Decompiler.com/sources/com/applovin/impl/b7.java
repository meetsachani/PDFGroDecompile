package com.applovin.impl;

import android.net.Uri;
import android.text.TextUtils;
import com.applovin.impl.sdk.k;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.facebook.gamingservices.Wja3o2vx62;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import oOOO0O0O.OoooOO0.C0761HISPj7KHQ7;
import oOOO0O0O.o00oO0o.C3038OoooO;
import org.json.JSONArray;
import org.json.JSONObject;

public class b7 extends com.applovin.impl.sdk.ad.b implements d4 {
    private final String m;
    private final String n;
    private final k7 o;
    private final long p;
    private final o7 q;
    private final e7 r;
    private final String s;
    private final d7 t;
    private final y3 u;
    private final Set v;
    private final Set w;

    public enum c {
        COMPANION_AD,
        VIDEO
    }

    public enum d {
        IMPRESSION,
        VIDEO_CLICK,
        COMPANION_CLICK,
        VIDEO,
        COMPANION,
        INDUSTRY_ICON_IMPRESSION,
        INDUSTRY_ICON_CLICK,
        ERROR
    }

    private Set p1() {
        e7 e7Var = this.r;
        return e7Var != null ? e7Var.b() : Collections.emptySet();
    }

    private String s1() {
        String stringFromAdObject = getStringFromAdObject("vimp_url", (String) null);
        if (stringFromAdObject != null) {
            return stringFromAdObject.replace("{CLCODE}", getClCode());
        }
        return null;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ List t(v4 v4Var) {
        return a7.a(v4Var.a("vimp_urls", new JSONObject()), getClCode(), (Map) null, s1(), T(), Z0(), this.sdk);
    }

    private Set w1() {
        o7 o7Var = this.q;
        return o7Var != null ? o7Var.b() : Collections.emptySet();
    }

    public boolean A1() {
        return getBooleanFromAdObject("vast_immediate_ad_load", Boolean.TRUE);
    }

    public void B1() {
        v4 v4Var = this.synchronizedAdObject;
        if (v4Var != null) {
            v4Var.c("vast_is_streaming");
            return;
        }
        synchronized (this.adObjectLock) {
            this.adObject.remove("vast_is_streaming");
        }
    }

    public boolean C1() {
        return getBooleanFromAdObject("cache_companion_ad", Boolean.TRUE);
    }

    public boolean D1() {
        return getBooleanFromAdObject("cache_video", Boolean.TRUE);
    }

    public boolean E1() {
        return getBooleanFromAdObject("vast_fire_click_trackers_on_html_clicks", Boolean.FALSE);
    }

    public boolean F1() {
        return getBooleanFromAdObject("iopms", Boolean.FALSE);
    }

    public boolean G1() {
        return getBooleanFromAdObject("iopmsfsr", Boolean.TRUE);
    }

    public List J() {
        List a2;
        v4 v4Var = this.synchronizedAdObject;
        if (v4Var != null) {
            return (List) v4Var.a((C0761HISPj7KHQ7) new Wja3o2vx62(this, 22));
        }
        synchronized (this.adObjectLock) {
            a2 = a7.a(getJsonObjectFromAdObject("vimp_urls", new JSONObject()), getClCode(), (Map) null, s1(), T(), Z0(), this.sdk);
        }
        return a2;
    }

    public boolean M0() {
        return getBooleanFromFullResponse("is_persisted_ad", false);
    }

    public boolean P0() {
        return getBooleanFromAdObject("video_clickable", Boolean.FALSE) && m() != null;
    }

    public boolean Q0() {
        return getBooleanFromAdObject("vast_is_streaming", Boolean.FALSE);
    }

    public String S() {
        return this.s;
    }

    public void S0() {
    }

    public Set a(d dVar, String str) {
        return a(dVar, new String[]{str});
    }

    public void d(String str) {
        v4 v4Var = this.synchronizedAdObject;
        if (v4Var != null) {
            v4Var.b("html_template", str);
            return;
        }
        synchronized (this.adObjectLock) {
            JsonUtils.putString(this.adObject, "html_template", str);
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b7) || !super.equals(obj)) {
            return false;
        }
        b7 b7Var = (b7) obj;
        String str = this.m;
        if (str == null ? b7Var.m != null : !str.equals(b7Var.m)) {
            return false;
        }
        String str2 = this.n;
        if (str2 == null ? b7Var.n != null : !str2.equals(b7Var.n)) {
            return false;
        }
        k7 k7Var = this.o;
        if (k7Var == null ? b7Var.o != null : !k7Var.equals(b7Var.o)) {
            return false;
        }
        o7 o7Var = this.q;
        if (o7Var == null ? b7Var.q != null : !o7Var.equals(b7Var.q)) {
            return false;
        }
        e7 e7Var = this.r;
        if (e7Var == null ? b7Var.r != null : !e7Var.equals(b7Var.r)) {
            return false;
        }
        d7 d7Var = this.t;
        if (d7Var == null ? b7Var.t != null : !d7Var.equals(b7Var.t)) {
            return false;
        }
        Set set = this.v;
        if (set == null ? b7Var.v != null : !set.equals(b7Var.v)) {
            return false;
        }
        Set set2 = this.w;
        Set set3 = b7Var.w;
        return set2 != null ? set2.equals(set3) : set3 == null;
    }

    public long getCreatedAtMillis() {
        return this.p;
    }

    public JSONObject getOriginalFullResponse() {
        return this.fullResponse;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0005, code lost:
        r0 = r0.g();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean hasVideoUrl() {
        /*
            r2 = this;
            com.applovin.impl.o7 r0 = r2.q
            r1 = 0
            if (r0 == 0) goto L_0x0012
            java.util.List r0 = r0.g()
            if (r0 == 0) goto L_0x0012
            int r0 = r0.size()
            if (r0 <= 0) goto L_0x0012
            r1 = 1
        L_0x0012:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.applovin.impl.b7.hasVideoUrl():boolean");
    }

    public int hashCode() {
        int hashCode = super.hashCode() * 31;
        String str = this.m;
        int i = 0;
        int hashCode2 = (hashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.n;
        int hashCode3 = (hashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31;
        k7 k7Var = this.o;
        int hashCode4 = (hashCode3 + (k7Var != null ? k7Var.hashCode() : 0)) * 31;
        o7 o7Var = this.q;
        int hashCode5 = (hashCode4 + (o7Var != null ? o7Var.hashCode() : 0)) * 31;
        e7 e7Var = this.r;
        int hashCode6 = (hashCode5 + (e7Var != null ? e7Var.hashCode() : 0)) * 31;
        d7 d7Var = this.t;
        int hashCode7 = (hashCode6 + (d7Var != null ? d7Var.hashCode() : 0)) * 31;
        Set set = this.v;
        int hashCode8 = (hashCode7 + (set != null ? set.hashCode() : 0)) * 31;
        Set set2 = this.w;
        if (set2 != null) {
            i = set2.hashCode();
        }
        return hashCode8 + i;
    }

    public boolean isOpenMeasurementEnabled() {
        return getBooleanFromAdObject("omsdk_enabled", Boolean.TRUE) && this.t != null;
    }

    public Uri m() {
        o7 o7Var = this.q;
        if (o7Var != null) {
            return o7Var.c();
        }
        return null;
    }

    public Uri n0() {
        return m();
    }

    public d7 n1() {
        return this.t;
    }

    public e7 o1() {
        return this.r;
    }

    public String q1() {
        return getStringFromAdObject("html_template", "");
    }

    public c r1() {
        return "companion_ad".equalsIgnoreCase(getStringFromAdObject("vast_first_caching_operation", "companion_ad")) ? c.COMPANION_AD : c.VIDEO;
    }

    public h7 t1() {
        o7 o7Var = this.q;
        if (o7Var != null) {
            return o7Var.f();
        }
        return null;
    }

    public String toString() {
        return "VastAd{title='" + this.m + "', adDescription='" + this.n + "', systemInfo=" + this.o + ", videoCreative=" + this.q + ", companionAd=" + this.r + ", adVerifications=" + this.t + ", impressionTrackers=" + this.v + ", errorTrackers=" + this.w + '}';
    }

    public long u1() {
        return getLongFromAdObject("real_close_delay", 0);
    }

    public k7 v1() {
        return this.o;
    }

    public Uri w0() {
        p7 y1 = y1();
        if (y1 != null) {
            return y1.e();
        }
        return null;
    }

    public o7 x1() {
        return this.q;
    }

    public p7 y1() {
        Long f = n0.f(this.sdk);
        return this.q.a(f != null ? f.longValue() : 0);
    }

    public boolean z1() {
        return t1() != null;
    }

    private b7(b bVar) {
        super(bVar.a, bVar.f3280b, bVar.c);
        this.m = bVar.e;
        this.o = bVar.g;
        this.n = bVar.f;
        this.q = bVar.h;
        this.r = bVar.i;
        this.t = bVar.j;
        this.v = bVar.k;
        this.w = bVar.l;
        this.u = new y3(this);
        Uri w0 = w0();
        if (w0 != null) {
            this.s = w0.toString();
        } else {
            this.s = "";
        }
        this.p = bVar.d;
    }

    public Set a(d dVar, String[] strArr) {
        this.sdk.O();
        if (o.a()) {
            o O = this.sdk.O();
            O.a("VastAd", "Retrieving trackers of type '" + dVar + "' and events '" + Arrays.toString(strArr) + "'...");
        }
        if (dVar == d.IMPRESSION) {
            return this.v;
        }
        if (dVar == d.VIDEO_CLICK) {
            return w1();
        }
        if (dVar == d.COMPANION_CLICK) {
            return p1();
        }
        if (dVar == d.VIDEO) {
            return a(c.VIDEO, strArr);
        }
        if (dVar == d.COMPANION) {
            return a(c.COMPANION_AD, strArr);
        }
        if (dVar == d.INDUSTRY_ICON_CLICK) {
            return t1().b();
        }
        if (dVar == d.INDUSTRY_ICON_IMPRESSION) {
            return t1().f();
        }
        if (dVar == d.ERROR) {
            return this.w;
        }
        this.sdk.O();
        if (o.a()) {
            o O2 = this.sdk.O();
            O2.b("VastAd", "Failed to retrieve trackers of invalid type '" + dVar + "' and events '" + Arrays.toString(strArr) + "'");
        }
        return Collections.emptySet();
    }

    public y3 getAdEventTracker() {
        return this.u;
    }

    public static class b {
        /* access modifiers changed from: private */
        public JSONObject a;
        /* access modifiers changed from: private */

        /* renamed from: b  reason: collision with root package name */
        public JSONObject f3280b;
        /* access modifiers changed from: private */
        public k c;
        /* access modifiers changed from: private */
        public long d;
        /* access modifiers changed from: private */
        public String e;
        /* access modifiers changed from: private */
        public String f;
        /* access modifiers changed from: private */
        public k7 g;
        /* access modifiers changed from: private */
        public o7 h;
        /* access modifiers changed from: private */
        public e7 i;
        /* access modifiers changed from: private */
        public d7 j;
        /* access modifiers changed from: private */
        public Set k;
        /* access modifiers changed from: private */
        public Set l;

        public b b(JSONObject jSONObject) {
            if (jSONObject != null) {
                this.f3280b = jSONObject;
                return this;
            }
            throw new IllegalArgumentException("No full ad response specified.");
        }

        public b b(String str) {
            this.e = str;
            return this;
        }

        public b b(Set set) {
            this.k = set;
            return this;
        }

        public b a(JSONObject jSONObject) {
            if (jSONObject != null) {
                this.a = jSONObject;
                return this;
            }
            throw new IllegalArgumentException("No ad object specified.");
        }

        public b a(k kVar) {
            if (kVar != null) {
                this.c = kVar;
                return this;
            }
            throw new IllegalArgumentException("No sdk specified.");
        }

        public b a(String str) {
            this.f = str;
            return this;
        }

        public b a(k7 k7Var) {
            this.g = k7Var;
            return this;
        }

        public b a(o7 o7Var) {
            this.h = o7Var;
            return this;
        }

        public b a(e7 e7Var) {
            this.i = e7Var;
            return this;
        }

        public b a(d7 d7Var) {
            this.j = d7Var;
            return this;
        }

        public b a(Set set) {
            this.l = set;
            return this;
        }

        public b a(long j2) {
            this.d = j2;
            return this;
        }

        public b7 a() {
            return new b7(this);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x0016, code lost:
        r6 = r5.r;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private java.util.Set a(com.applovin.impl.b7.c r6, java.lang.String[] r7) {
        /*
            r5 = this;
            if (r7 == 0) goto L_0x004a
            int r0 = r7.length
            if (r0 <= 0) goto L_0x004a
            com.applovin.impl.b7$c r0 = com.applovin.impl.b7.c.VIDEO
            if (r6 != r0) goto L_0x0012
            com.applovin.impl.o7 r0 = r5.q
            if (r0 == 0) goto L_0x0012
            java.util.Map r6 = r0.e()
            goto L_0x0020
        L_0x0012:
            com.applovin.impl.b7$c r0 = com.applovin.impl.b7.c.COMPANION_AD
            if (r6 != r0) goto L_0x001f
            com.applovin.impl.e7 r6 = r5.r
            if (r6 == 0) goto L_0x001f
            java.util.Map r6 = r6.d()
            goto L_0x0020
        L_0x001f:
            r6 = 0
        L_0x0020:
            java.util.HashSet r0 = new java.util.HashSet
            r0.<init>()
            if (r6 == 0) goto L_0x0045
            boolean r1 = r6.isEmpty()
            if (r1 != 0) goto L_0x0045
            int r1 = r7.length
            r2 = 0
        L_0x002f:
            if (r2 >= r1) goto L_0x0045
            r3 = r7[r2]
            boolean r4 = r6.containsKey(r3)
            if (r4 == 0) goto L_0x0042
            java.lang.Object r3 = r6.get(r3)
            java.util.Collection r3 = (java.util.Collection) r3
            r0.addAll(r3)
        L_0x0042:
            int r2 = r2 + 1
            goto L_0x002f
        L_0x0045:
            java.util.Set r6 = java.util.Collections.unmodifiableSet(r0)
            return r6
        L_0x004a:
            java.util.Set r6 = java.util.Collections.emptySet()
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.applovin.impl.b7.a(com.applovin.impl.b7$c, java.lang.String[]):java.util.Set");
    }

    public static b7 a(JSONObject jSONObject, k kVar) {
        if (jSONObject == null) {
            return null;
        }
        b bVar = new b();
        JSONObject jSONObject2 = JsonUtils.getJSONObject(jSONObject, "full_response", (JSONObject) null);
        if (jSONObject2 == null) {
            return null;
        }
        JSONObject unused = bVar.f3280b = jSONObject2;
        JSONObject jSONObject3 = JsonUtils.getJSONObject(JsonUtils.getJSONArray(jSONObject2, com.mbridge.msdk.foundation.entity.b.JSON_KEY_ADS, new JSONArray()), 0, (JSONObject) null);
        if (jSONObject3 == null) {
            return null;
        }
        JSONObject unused2 = bVar.a = jSONObject3;
        k unused3 = bVar.c = kVar;
        long unused4 = bVar.d = JsonUtils.getLong(jSONObject, "created_at_millis", 0);
        String unused5 = bVar.e = JsonUtils.getString(jSONObject, "title", "");
        String unused6 = bVar.f = JsonUtils.getString(jSONObject, "ad_description", "");
        k7 unused7 = bVar.g = k7.a(JsonUtils.getJSONObject(jSONObject, "system_info", (JSONObject) null), kVar);
        o7 unused8 = bVar.h = o7.a(JsonUtils.getJSONObject(jSONObject, "video_creative", (JSONObject) null), kVar);
        e7 unused9 = bVar.i = e7.a(JsonUtils.getJSONObject(jSONObject, "companion_ad", (JSONObject) null), kVar);
        d7 unused10 = bVar.j = d7.a(JsonUtils.getJSONObject(jSONObject, "ad_verifications", (JSONObject) null), kVar);
        JSONArray jSONArray = JsonUtils.getJSONArray(jSONObject, "impression_trackers", new JSONArray());
        HashSet hashSet = new HashSet();
        for (int i = 0; i < jSONArray.length(); i++) {
            l7 a2 = l7.a(JsonUtils.getJSONObject(jSONArray, i, (JSONObject) null), kVar);
            if (a2 != null) {
                hashSet.add(a2);
            }
        }
        Set unused11 = bVar.k = hashSet;
        JSONArray jSONArray2 = JsonUtils.getJSONArray(jSONObject, "error_trackers", new JSONArray());
        HashSet hashSet2 = new HashSet();
        for (int i2 = 0; i2 < jSONArray2.length(); i2++) {
            l7 a3 = l7.a(JsonUtils.getJSONObject(jSONArray2, i2, (JSONObject) null), kVar);
            if (a3 != null) {
                hashSet2.add(a3);
            }
        }
        Set unused12 = bVar.l = hashSet2;
        b7 b7Var = new b7(bVar);
        JSONArray OooO = C3038OoooO.OooO(jSONObject, "cached_ad_html_resources_urls");
        for (int i3 = 0; i3 < OooO.length(); i3++) {
            Object objectAtIndex = JsonUtils.getObjectAtIndex(OooO, i3, (Object) null);
            if (objectAtIndex instanceof String) {
                String str = (String) objectAtIndex;
                if (!TextUtils.isEmpty(str)) {
                    b7Var.a(Uri.parse(str));
                }
            }
        }
        return b7Var;
    }

    public JSONObject a() {
        JSONObject jSONObject = new JSONObject();
        JsonUtils.putLong(jSONObject, "created_at_millis", this.p);
        JsonUtils.putString(jSONObject, "title", this.m);
        JsonUtils.putString(jSONObject, "ad_description", this.n);
        k7 k7Var = this.o;
        if (k7Var != null) {
            JsonUtils.putJSONObject(jSONObject, "system_info", k7Var.a());
        }
        o7 o7Var = this.q;
        if (o7Var != null) {
            JsonUtils.putJSONObject(jSONObject, "video_creative", o7Var.a());
        }
        e7 e7Var = this.r;
        if (e7Var != null) {
            JsonUtils.putJSONObject(jSONObject, "companion_ad", e7Var.a());
        }
        d7 d7Var = this.t;
        if (d7Var != null) {
            JsonUtils.putJSONObject(jSONObject, "ad_verifications", d7Var.a());
        }
        if (this.v != null) {
            JSONArray jSONArray = new JSONArray();
            for (l7 a2 : this.v) {
                jSONArray.put(a2.a());
            }
            JsonUtils.putJsonArray(jSONObject, "impression_trackers", jSONArray);
        }
        if (this.w != null) {
            JSONArray jSONArray2 = new JSONArray();
            for (l7 a3 : this.w) {
                jSONArray2.put(a3.a());
            }
            JsonUtils.putJsonArray(jSONObject, "error_trackers", jSONArray2);
        }
        ArrayList arrayList = new ArrayList();
        for (Uri uri : l()) {
            arrayList.add(uri.toString());
        }
        JsonUtils.putJsonArray(jSONObject, "cached_ad_html_resources_urls", new JSONArray(arrayList));
        v4 v4Var = this.synchronizedFullResponse;
        if (v4Var != null) {
            JsonUtils.putJSONObject(jSONObject, "full_response", v4Var.a());
        } else {
            synchronized (this.fullResponseLock) {
                JsonUtils.putJSONObject(jSONObject, "full_response", this.fullResponse);
            }
        }
        return jSONObject;
    }
}
