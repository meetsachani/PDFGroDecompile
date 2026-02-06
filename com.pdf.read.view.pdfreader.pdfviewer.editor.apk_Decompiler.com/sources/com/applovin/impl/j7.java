package com.applovin.impl;

import android.net.Uri;
import android.webkit.URLUtil;
import com.applovin.impl.sdk.k;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import org.json.JSONObject;

public class j7 implements d4 {
    private a a;

    /* renamed from: b  reason: collision with root package name */
    private Uri f3336b;
    private String c;

    public enum a {
        UNSPECIFIED,
        STATIC,
        IFRAME,
        HTML
    }

    private j7() {
    }

    public static j7 a(c8 c8Var, j7 j7Var, k kVar) {
        if (c8Var == null) {
            throw new IllegalArgumentException("No node specified.");
        } else if (kVar != null) {
            if (j7Var == null) {
                try {
                    j7Var = new j7();
                } catch (Throwable th) {
                    kVar.O();
                    if (o.a()) {
                        kVar.O().a("VastNonVideoResource", "Error occurred while initializing", th);
                    }
                    kVar.E().a("VastNonVideoResource", th);
                    return null;
                }
            }
            if (j7Var.f3336b == null && !StringUtils.isValidString(j7Var.c)) {
                String a2 = a(c8Var, "StaticResource");
                if (URLUtil.isValidUrl(a2)) {
                    j7Var.f3336b = Uri.parse(a2);
                    j7Var.a = a.STATIC;
                    return j7Var;
                }
                String a3 = a(c8Var, "IFrameResource");
                if (StringUtils.isValidString(a3)) {
                    j7Var.a = a.IFRAME;
                    if (URLUtil.isValidUrl(a3)) {
                        j7Var.f3336b = Uri.parse(a3);
                    } else {
                        j7Var.c = a3;
                    }
                    return j7Var;
                }
                String a4 = a(c8Var, "HTMLResource");
                if (StringUtils.isValidString(a4)) {
                    j7Var.a = a.HTML;
                    if (URLUtil.isValidUrl(a4)) {
                        j7Var.f3336b = Uri.parse(a4);
                    } else {
                        j7Var.c = a4;
                    }
                }
            }
            return j7Var;
        } else {
            throw new IllegalArgumentException("No sdk specified.");
        }
    }

    public String b() {
        return this.c;
    }

    public Uri c() {
        return this.f3336b;
    }

    public a d() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j7)) {
            return false;
        }
        j7 j7Var = (j7) obj;
        if (this.a != j7Var.a) {
            return false;
        }
        Uri uri = this.f3336b;
        if (uri == null ? j7Var.f3336b != null : !uri.equals(j7Var.f3336b)) {
            return false;
        }
        String str = this.c;
        String str2 = j7Var.c;
        return str != null ? str.equals(str2) : str2 == null;
    }

    public int hashCode() {
        a aVar = this.a;
        int i = 0;
        int hashCode = (aVar != null ? aVar.hashCode() : 0) * 31;
        Uri uri = this.f3336b;
        int hashCode2 = (hashCode + (uri != null ? uri.hashCode() : 0)) * 31;
        String str = this.c;
        if (str != null) {
            i = str.hashCode();
        }
        return hashCode2 + i;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("VastNonVideoResource{type=");
        sb.append(this.a);
        sb.append(", resourceUri=");
        sb.append(this.f3336b);
        sb.append(", resourceContents='");
        return C2371HISPj7KHQ7.OooO0oO(sb, this.c, "'}");
    }

    private static String a(c8 c8Var, String str) {
        c8 c2 = c8Var.c(str);
        if (c2 != null) {
            return c2.d();
        }
        return null;
    }

    public void a(Uri uri) {
        this.f3336b = uri;
    }

    public void a(String str) {
        this.c = str;
    }

    public static j7 a(JSONObject jSONObject, k kVar) {
        a aVar;
        if (jSONObject == null) {
            return null;
        }
        String string = JsonUtils.getString(jSONObject, "type", (String) null);
        if (string == null) {
            aVar = null;
        } else {
            aVar = a.valueOf(string);
        }
        String string2 = JsonUtils.getString(jSONObject, "resource_uri", (String) null);
        Uri parse = StringUtils.isValidString(string2) ? Uri.parse(string2) : null;
        j7 j7Var = new j7();
        j7Var.a = aVar;
        j7Var.f3336b = parse;
        j7Var.c = JsonUtils.getString(jSONObject, "resource_contents", (String) null);
        return j7Var;
    }

    public JSONObject a() {
        JSONObject jSONObject = new JSONObject();
        a aVar = this.a;
        String str = null;
        JsonUtils.putString(jSONObject, "type", aVar == null ? null : aVar.toString());
        Uri uri = this.f3336b;
        if (uri != null) {
            str = uri.toString();
        }
        JsonUtils.putString(jSONObject, "resource_uri", str);
        JsonUtils.putString(jSONObject, "resource_contents", this.c);
        return jSONObject;
    }
}
