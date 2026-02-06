package com.applovin.impl;

import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import com.applovin.impl.sdk.k;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.List;
import java.util.concurrent.TimeUnit;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import org.json.JSONObject;

public class l7 implements d4 {
    private String a;

    /* renamed from: b  reason: collision with root package name */
    private String f3357b;
    private String c;
    private boolean d;
    private long e = -1;
    private int f = -1;

    private l7() {
    }

    public static l7 a(c8 c8Var, f7 f7Var, k kVar) {
        List<String> explode;
        int size;
        long seconds;
        if (c8Var == null) {
            throw new IllegalArgumentException("No node specified.");
        } else if (kVar != null) {
            try {
                String d2 = c8Var.d();
                if (TextUtils.isEmpty(d2)) {
                    kVar.O();
                    if (o.a()) {
                        kVar.O().b("VastTracker", "Unable to create tracker. Could not find URL.");
                    }
                    return null;
                }
                l7 l7Var = new l7();
                l7Var.c = d2;
                l7Var.a = (String) c8Var.a().get("id");
                l7Var.f3357b = (String) c8Var.a().get(NotificationCompat.CATEGORY_EVENT);
                l7Var.d = ((Boolean) kVar.a(l4.K4)).booleanValue();
                if (f7Var != null) {
                    l7Var.d = JsonUtils.getBoolean(f7Var.b(), "vast_fire_trackers_from_webview", Boolean.valueOf(l7Var.d)).booleanValue();
                }
                l7Var.f = a(l7Var.b(), f7Var);
                String str = (String) c8Var.a().get("offset");
                if (StringUtils.isValidString(str)) {
                    String trim = str.trim();
                    if (trim.contains("%")) {
                        l7Var.f = StringUtils.parseInt(trim.substring(0, trim.length() - 1));
                    } else if (trim.contains(":") && (size = explode.size()) > 0) {
                        int i = size - 1;
                        long j = 0;
                        for (int i2 = i; i2 >= 0; i2--) {
                            String str2 = (explode = CollectionUtils.explode(trim, ":")).get(i2);
                            if (StringUtils.isNumeric(str2)) {
                                int parseInt = Integer.parseInt(str2);
                                if (i2 == i) {
                                    seconds = (long) parseInt;
                                } else if (i2 == size - 2) {
                                    seconds = TimeUnit.MINUTES.toSeconds((long) parseInt);
                                } else if (i2 == size - 3) {
                                    seconds = TimeUnit.HOURS.toSeconds((long) parseInt);
                                }
                                j += seconds;
                            }
                        }
                        l7Var.e = j;
                        l7Var.f = -1;
                    }
                }
                return l7Var;
            } catch (Throwable th) {
                kVar.O();
                if (o.a()) {
                    kVar.O().a("VastTracker", "Error occurred while initializing", th);
                }
                kVar.E().a("VastTracker", th);
                return null;
            }
        } else {
            throw new IllegalArgumentException("No sdk specified.");
        }
    }

    public String b() {
        return this.f3357b;
    }

    public String c() {
        return this.c;
    }

    public boolean d() {
        return this.d;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l7)) {
            return false;
        }
        l7 l7Var = (l7) obj;
        if (this.e != l7Var.e || this.f != l7Var.f) {
            return false;
        }
        String str = this.a;
        if (str == null ? l7Var.a != null : !str.equals(l7Var.a)) {
            return false;
        }
        String str2 = this.f3357b;
        if (str2 == null ? l7Var.f3357b == null : str2.equals(l7Var.f3357b)) {
            return this.c.equals(l7Var.c);
        }
        return false;
    }

    public int hashCode() {
        String str = this.a;
        int i = 0;
        int hashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.f3357b;
        if (str2 != null) {
            i = str2.hashCode();
        }
        int HISPj7KHQ7 = OooOOO0.HISPj7KHQ7((hashCode + i) * 31, 31, this.c);
        long j = this.e;
        return ((HISPj7KHQ7 + ((int) (j ^ (j >>> 32)))) * 31) + this.f;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("VastTracker{identifier='");
        sb.append(this.a);
        sb.append("', event='");
        sb.append(this.f3357b);
        sb.append("', uriString='");
        sb.append(this.c);
        sb.append("', offsetSeconds=");
        sb.append(this.e);
        sb.append(", offsetPercent=");
        return C2371HISPj7KHQ7.OooO0Oo(sb, this.f, '}');
    }

    public boolean a(long j, int i) {
        long j2 = this.e;
        boolean z = j2 >= 0;
        boolean z2 = j >= j2;
        int i2 = this.f;
        boolean z3 = i2 >= 0;
        boolean z4 = i >= i2;
        if ((!z || !z2) && (!z3 || !z4)) {
            return false;
        }
        return true;
    }

    private static int a(String str, f7 f7Var) {
        if ("start".equalsIgnoreCase(str)) {
            return 0;
        }
        if ("firstQuartile".equalsIgnoreCase(str)) {
            return 25;
        }
        if (CampaignEx.JSON_NATIVE_VIDEO_MIDPOINT.equalsIgnoreCase(str)) {
            return 50;
        }
        if ("thirdQuartile".equalsIgnoreCase(str)) {
            return 75;
        }
        if (!CampaignEx.JSON_NATIVE_VIDEO_COMPLETE.equalsIgnoreCase(str)) {
            return -1;
        }
        if (f7Var != null) {
            return f7Var.g();
        }
        return 95;
    }

    public static l7 a(JSONObject jSONObject, k kVar) {
        if (jSONObject == null) {
            return null;
        }
        l7 l7Var = new l7();
        String string = JsonUtils.getString(jSONObject, "uri_string", "");
        if (TextUtils.isEmpty(string)) {
            return null;
        }
        l7Var.c = string;
        l7Var.a = JsonUtils.getString(jSONObject, "identifier", "");
        l7Var.f3357b = JsonUtils.getString(jSONObject, NotificationCompat.CATEGORY_EVENT, "");
        l7Var.e = JsonUtils.getLong(jSONObject, "offset_seconds", -1);
        l7Var.f = JsonUtils.getInt(jSONObject, "offset_percent", -1);
        return l7Var;
    }

    public JSONObject a() {
        JSONObject jSONObject = new JSONObject();
        JsonUtils.putString(jSONObject, "identifier", this.a);
        JsonUtils.putString(jSONObject, NotificationCompat.CATEGORY_EVENT, this.f3357b);
        JsonUtils.putString(jSONObject, "uri_string", this.c);
        JsonUtils.putLong(jSONObject, "offset_seconds", this.e);
        JsonUtils.putInt(jSONObject, "offset_percent", this.f);
        return jSONObject;
    }
}
