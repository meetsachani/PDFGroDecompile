package com.mbridge.msdk.foundation.same.net.wrapper;

import android.text.TextUtils;
import com.ironsource.d9;
import com.ironsource.dc;
import com.mbridge.msdk.foundation.same.net.model.a;
import com.mbridge.msdk.foundation.tools.o0;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.LinkedHashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

public final class e {
    private static final String c = "e";
    public static String d = "h";
    public static String e = "i";
    public static String f = "coppa";
    public static String g = "d";
    public static String h = "e";
    public static String i = "a";
    public static String j = "f";
    public static String k = "g";
    private Map<String, a> a = new LinkedHashMap();

    /* renamed from: b  reason: collision with root package name */
    private Map<String, String> f5586b = new LinkedHashMap();

    public void a(String str, String str2) {
        if (str2 == null) {
            o0.b(c, "add() value is null!");
        }
        if (!TextUtils.isEmpty(str) && str2 != null) {
            this.f5586b.put(str, str2);
        }
    }

    public String b() {
        StringBuilder sb = new StringBuilder();
        try {
            for (Map.Entry next : this.f5586b.entrySet()) {
                if (sb.length() > 0) {
                    sb.append('&');
                }
                sb.append(URLEncoder.encode((String) next.getKey(), C.UTF8_NAME));
                sb.append(d9.i.f4696b);
                sb.append(URLEncoder.encode((String) next.getValue(), C.UTF8_NAME));
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        return sb.toString();
    }

    public JSONObject c() {
        JSONObject jSONObject = new JSONObject();
        try {
            for (Map.Entry next : this.f5586b.entrySet()) {
                jSONObject.put(URLEncoder.encode((String) next.getKey(), C.UTF8_NAME), URLEncoder.encode((String) next.getValue(), C.UTF8_NAME));
            }
            for (Map.Entry next2 : this.a.entrySet()) {
                jSONObject.put(URLEncoder.encode((String) next2.getKey(), C.UTF8_NAME), URLEncoder.encode("FILE_NAME_" + ((a) next2.getValue()).a().getName(), C.UTF8_NAME));
            }
        } catch (JSONException e2) {
            o0.b(c, e2.getMessage());
        } catch (UnsupportedEncodingException unused) {
        }
        return jSONObject;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(28);
        try {
            for (Map.Entry next : this.f5586b.entrySet()) {
                if (sb.length() > 0) {
                    sb.append('&');
                }
                sb.append(URLEncoder.encode((String) next.getKey(), C.UTF8_NAME));
                sb.append(dc.T);
                sb.append(URLEncoder.encode((String) next.getValue(), C.UTF8_NAME));
            }
            for (Map.Entry next2 : this.a.entrySet()) {
                if (sb.length() > 0) {
                    sb.append('&');
                }
                sb.append(URLEncoder.encode((String) next2.getKey(), C.UTF8_NAME));
                sb.append(dc.T);
                sb.append(URLEncoder.encode("FILE_NAME_" + ((a) next2.getValue()).a().getName(), C.UTF8_NAME));
            }
        } catch (UnsupportedEncodingException e2) {
            o0.b(c, e2.getMessage());
        }
        return sb.toString();
    }

    public Map<String, String> a() {
        return this.f5586b;
    }

    public void a(String str) {
        this.f5586b.remove(str);
        this.a.remove(str);
    }
}
