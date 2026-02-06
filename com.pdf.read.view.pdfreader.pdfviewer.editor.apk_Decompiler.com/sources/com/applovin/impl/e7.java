package com.applovin.impl;

import android.net.Uri;
import com.applovin.impl.sdk.k;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import oOOO0O0O.o00oO0o.C3038OoooO;
import org.json.JSONArray;
import org.json.JSONObject;

public class e7 implements d4 {
    private int a;

    /* renamed from: b  reason: collision with root package name */
    private int f3305b;
    private Uri c;
    private j7 d;
    private final Set e = new HashSet();
    private final Map f = new HashMap();

    private e7() {
    }

    public static e7 a(c8 c8Var, e7 e7Var, f7 f7Var, k kVar) {
        c8 c2;
        if (c8Var == null) {
            throw new IllegalArgumentException("No node specified.");
        } else if (kVar != null) {
            if (e7Var == null) {
                try {
                    e7Var = new e7();
                } catch (Throwable th) {
                    kVar.O();
                    if (o.a()) {
                        kVar.O().a("VastCompanionAd", "Error occurred while initializing", th);
                    }
                    kVar.E().a("VastCompanionAd", th);
                    return null;
                }
            }
            if (e7Var.a == 0 && e7Var.f3305b == 0) {
                int parseInt = StringUtils.parseInt((String) c8Var.a().get("width"));
                int parseInt2 = StringUtils.parseInt((String) c8Var.a().get("height"));
                if (parseInt > 0 && parseInt2 > 0) {
                    e7Var.a = parseInt;
                    e7Var.f3305b = parseInt2;
                }
            }
            e7Var.d = j7.a(c8Var, e7Var.d, kVar);
            if (e7Var.c == null && (c2 = c8Var.c("CompanionClickThrough")) != null) {
                String d2 = c2.d();
                if (StringUtils.isValidString(d2)) {
                    e7Var.c = Uri.parse(d2);
                }
            }
            n7.a(c8Var.a("CompanionClickTracking"), e7Var.e, f7Var, kVar);
            n7.a(c8Var, e7Var.f, f7Var, kVar);
            return e7Var;
        } else {
            throw new IllegalArgumentException("No sdk specified.");
        }
    }

    public Set b() {
        return this.e;
    }

    public Uri c() {
        return this.c;
    }

    public Map d() {
        return this.f;
    }

    public j7 e() {
        return this.d;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e7)) {
            return false;
        }
        e7 e7Var = (e7) obj;
        if (this.a != e7Var.a || this.f3305b != e7Var.f3305b) {
            return false;
        }
        Uri uri = this.c;
        if (uri == null ? e7Var.c != null : !uri.equals(e7Var.c)) {
            return false;
        }
        j7 j7Var = this.d;
        if (j7Var == null ? e7Var.d != null : !j7Var.equals(e7Var.d)) {
            return false;
        }
        Set set = this.e;
        if (set == null ? e7Var.e != null : !set.equals(e7Var.e)) {
            return false;
        }
        Map map = this.f;
        Map map2 = e7Var.f;
        return map != null ? map.equals(map2) : map2 == null;
    }

    public int hashCode() {
        int i = ((this.a * 31) + this.f3305b) * 31;
        Uri uri = this.c;
        int i2 = 0;
        int hashCode = (i + (uri != null ? uri.hashCode() : 0)) * 31;
        j7 j7Var = this.d;
        int hashCode2 = (hashCode + (j7Var != null ? j7Var.hashCode() : 0)) * 31;
        Set set = this.e;
        int hashCode3 = (hashCode2 + (set != null ? set.hashCode() : 0)) * 31;
        Map map = this.f;
        if (map != null) {
            i2 = map.hashCode();
        }
        return hashCode3 + i2;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("VastCompanionAd{width=");
        sb.append(this.a);
        sb.append(", height=");
        sb.append(this.f3305b);
        sb.append(", destinationUri=");
        sb.append(this.c);
        sb.append(", nonVideoResource=");
        sb.append(this.d);
        sb.append(", clickTrackers=");
        sb.append(this.e);
        sb.append(", eventTrackers=");
        return C3038OoooO.OooO0oO(sb, this.f, '}');
    }

    public static e7 a(JSONObject jSONObject, k kVar) {
        if (jSONObject == null) {
            return null;
        }
        int i = JsonUtils.getInt(jSONObject, "width", 0);
        int i2 = JsonUtils.getInt(jSONObject, "height", 0);
        String string = JsonUtils.getString(jSONObject, "destination_uri", (String) null);
        Uri parse = StringUtils.isValidString(string) ? Uri.parse(string) : null;
        j7 a2 = j7.a(JsonUtils.getJSONObject(jSONObject, "non_video_resource", (JSONObject) null), kVar);
        JSONArray OooO = C3038OoooO.OooO(jSONObject, "click_trackers");
        HashSet hashSet = new HashSet();
        for (int i3 = 0; i3 < OooO.length(); i3++) {
            l7 a3 = l7.a(JsonUtils.getJSONObject(OooO, i3, (JSONObject) null), kVar);
            if (a3 != null) {
                hashSet.add(a3);
            }
        }
        e7 e7Var = new e7();
        e7Var.a = i;
        e7Var.f3305b = i2;
        e7Var.c = parse;
        e7Var.d = a2;
        e7Var.e.addAll(hashSet);
        return e7Var;
    }

    public JSONObject a() {
        JSONObject jSONObject = new JSONObject();
        JsonUtils.putInt(jSONObject, "width", this.a);
        JsonUtils.putInt(jSONObject, "height", this.f3305b);
        Uri uri = this.c;
        JSONObject jSONObject2 = null;
        JsonUtils.putString(jSONObject, "destination_uri", uri == null ? null : uri.toString());
        j7 j7Var = this.d;
        if (j7Var != null) {
            jSONObject2 = j7Var.a();
        }
        JsonUtils.putJSONObject(jSONObject, "non_video_resource", jSONObject2);
        JSONArray jSONArray = new JSONArray();
        for (l7 a2 : this.e) {
            jSONArray.put(a2.a());
        }
        JsonUtils.putJsonArray(jSONObject, "click_trackers", jSONArray);
        return jSONObject;
    }
}
