package com.applovin.impl;

import android.net.Uri;
import android.text.TextUtils;
import android.webkit.URLUtil;
import com.applovin.impl.sdk.k;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.ironsource.s;
import java.util.Locale;
import java.util.Map;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import org.json.JSONObject;

public class p7 implements d4 {
    private Uri a;

    /* renamed from: b  reason: collision with root package name */
    private Uri f3429b;
    private a c;
    private String d;
    private int e;
    private int f;
    private long g;

    public enum a {
        Progressive,
        Streaming
    }

    private p7() {
    }

    public static p7 a(c8 c8Var, k kVar) {
        if (c8Var == null) {
            throw new IllegalArgumentException("No node specified.");
        } else if (kVar != null) {
            try {
                String d2 = c8Var.d();
                if (URLUtil.isValidUrl(d2)) {
                    Uri parse = Uri.parse(d2);
                    p7 p7Var = new p7();
                    p7Var.a = parse;
                    p7Var.f3429b = parse;
                    p7Var.g = a(c8Var);
                    p7Var.c = a((String) c8Var.a().get(s.g));
                    p7Var.f = StringUtils.parseInt((String) c8Var.a().get("height"));
                    p7Var.e = StringUtils.parseInt((String) c8Var.a().get("width"));
                    p7Var.d = ((String) c8Var.a().get("type")).toLowerCase(Locale.ENGLISH);
                    return p7Var;
                }
                kVar.O();
                if (!o.a()) {
                    return null;
                }
                kVar.O().b("VastVideoFile", "Unable to create video file. Could not find URL.");
                return null;
            } catch (Throwable th) {
                kVar.O();
                if (o.a()) {
                    kVar.O().a("VastVideoFile", "Error occurred while initializing", th);
                }
                kVar.E().a("VastVideoFile", th);
                return null;
            }
        } else {
            throw new IllegalArgumentException("No sdk specified.");
        }
    }

    public long b() {
        return this.g;
    }

    public String c() {
        return this.d;
    }

    public Uri d() {
        return this.a;
    }

    public Uri e() {
        return this.f3429b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p7)) {
            return false;
        }
        p7 p7Var = (p7) obj;
        if (this.e != p7Var.e || this.f != p7Var.f || this.g != p7Var.g) {
            return false;
        }
        Uri uri = this.a;
        if (uri == null ? p7Var.a != null : !uri.equals(p7Var.a)) {
            return false;
        }
        Uri uri2 = this.f3429b;
        if (uri2 == null ? p7Var.f3429b != null : !uri2.equals(p7Var.f3429b)) {
            return false;
        }
        if (this.c != p7Var.c) {
            return false;
        }
        String str = this.d;
        String str2 = p7Var.d;
        return str != null ? str.equals(str2) : str2 == null;
    }

    public int hashCode() {
        Uri uri = this.a;
        int i = 0;
        int hashCode = (uri != null ? uri.hashCode() : 0) * 31;
        Uri uri2 = this.f3429b;
        int hashCode2 = (hashCode + (uri2 != null ? uri2.hashCode() : 0)) * 31;
        a aVar = this.c;
        int hashCode3 = (hashCode2 + (aVar != null ? aVar.hashCode() : 0)) * 31;
        String str = this.d;
        if (str != null) {
            i = str.hashCode();
        }
        return Long.valueOf(this.g).hashCode() + ((((((hashCode3 + i) * 31) + this.e) * 31) + this.f) * 31);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("VastVideoFile{sourceVideoUri=");
        sb.append(this.a);
        sb.append(", videoUri=");
        sb.append(this.f3429b);
        sb.append(", deliveryType=");
        sb.append(this.c);
        sb.append(", fileType='");
        sb.append(this.d);
        sb.append("', width=");
        sb.append(this.e);
        sb.append(", height=");
        sb.append(this.f);
        sb.append(", bitrate=");
        return C0810OooO0o.OooO(sb, this.g, '}');
    }

    private static a a(String str) {
        if (StringUtils.isValidString(str)) {
            if ("progressive".equalsIgnoreCase(str)) {
                return a.Progressive;
            }
            if ("streaming".equalsIgnoreCase(str)) {
                return a.Streaming;
            }
        }
        return a.Progressive;
    }

    private static long a(c8 c8Var) {
        Map a2 = c8Var.a();
        long parseLong = StringUtils.parseLong((String) a2.get("bitrate"), 0);
        if (parseLong != 0) {
            return parseLong;
        }
        return (StringUtils.parseLong((String) a2.get("maxBitrate"), 0) + StringUtils.parseLong((String) a2.get("minBitrate"), 0)) / 2;
    }

    public void a(Uri uri) {
        this.f3429b = uri;
    }

    public static p7 a(JSONObject jSONObject, k kVar) {
        if (jSONObject == null) {
            return null;
        }
        String string = JsonUtils.getString(jSONObject, "source_video_uri", (String) null);
        if (TextUtils.isEmpty(string)) {
            return null;
        }
        Uri parse = Uri.parse(string);
        if (TextUtils.isEmpty(JsonUtils.getString(jSONObject, "video_uri", (String) null))) {
            return null;
        }
        Uri parse2 = Uri.parse(string);
        String string2 = JsonUtils.getString(jSONObject, "file_type", (String) null);
        if (TextUtils.isEmpty(string2)) {
            return null;
        }
        a valueOf = a.valueOf(JsonUtils.getString(jSONObject, "delivery_type", a.Progressive.toString()));
        int i = JsonUtils.getInt(jSONObject, "width", 0);
        int i2 = JsonUtils.getInt(jSONObject, "height", 0);
        int i3 = JsonUtils.getInt(jSONObject, "bitrate", 0);
        p7 p7Var = new p7();
        p7Var.a = parse;
        p7Var.f3429b = parse2;
        p7Var.c = valueOf;
        p7Var.d = string2;
        p7Var.e = i;
        p7Var.f = i2;
        p7Var.g = (long) i3;
        return p7Var;
    }

    public JSONObject a() {
        JSONObject jSONObject = new JSONObject();
        Uri uri = this.a;
        if (uri != null) {
            JsonUtils.putString(jSONObject, "source_video_uri", uri.toString());
        }
        Uri uri2 = this.f3429b;
        if (uri2 != null) {
            JsonUtils.putString(jSONObject, "video_uri", uri2.toString());
        }
        a aVar = this.c;
        JsonUtils.putString(jSONObject, "delivery_type", aVar == null ? null : aVar.toString());
        JsonUtils.putString(jSONObject, "file_type", this.d);
        JsonUtils.putInt(jSONObject, "width", this.e);
        JsonUtils.putInt(jSONObject, "height", this.f);
        JsonUtils.putLong(jSONObject, "bitrate", this.g);
        return jSONObject;
    }
}
