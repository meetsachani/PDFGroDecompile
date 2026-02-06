package com.applovin.impl;

import android.content.Context;
import android.content.SharedPreferences;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.preference.PreferenceManager;
import com.applovin.impl.m0;
import com.applovin.impl.sdk.k;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.ironsource.z8;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

public abstract class n0 {
    private static final int[] a = {7, 4, 2, 1, 11};

    /* renamed from: b  reason: collision with root package name */
    private static final int[] f3408b = {5, 6, 12, 10, 3, 9, 8, 14};
    private static final int[] c = {15, 13};
    private static final int[] d = {20};

    public static String a(String str, k kVar) {
        return a((String) kVar.a(l4.s0), str, kVar);
    }

    public static String b(String str, k kVar) {
        return a((String) kVar.a(l4.r0), str, kVar);
    }

    public static Map c(k kVar) {
        HashMap hashMap = new HashMap();
        String str = (String) kVar.a(l4.j);
        if (StringUtils.isValidString(str)) {
            hashMap.put("device_token", str);
        } else if (!((Boolean) kVar.a(l4.L4)).booleanValue()) {
            hashMap.put("api_key", kVar.i0());
        }
        hashMap.putAll(a7.a(kVar.B().e()));
        return hashMap;
    }

    public static String d(k kVar) {
        return a((String) kVar.a(l4.q0), "4.0/ad", kVar);
    }

    public static String e(k kVar) {
        return a((String) kVar.a(l4.p0), "4.0/ad", kVar);
    }

    public static Long f(k kVar) {
        m0.d a2 = kVar.x().a();
        if (a2 == null) {
            return null;
        }
        double c2 = a7.c(a2.b());
        double d2 = a7.d(a2.a());
        if (d2 == 0.0d) {
            return null;
        }
        return Long.valueOf((long) (c2 / d2));
    }

    public static String g(k kVar) {
        NetworkInfo b2 = b(k.o());
        if (b2 == null) {
            return "unknown";
        }
        int type = b2.getType();
        int subtype = b2.getSubtype();
        return type == 1 ? z8.f5374b : type == 0 ? a(subtype, a) ? "2g" : a(subtype, f3408b) ? z8.a : a(subtype, c) ? "4g" : a(subtype, d) ? "5g" : "mobile" : "unknown";
    }

    public static void a(JSONObject jSONObject, boolean z, k kVar) {
        kVar.u().a(jSONObject, z);
    }

    public static void b(JSONObject jSONObject, k kVar) {
        String string = JsonUtils.getString(jSONObject, "persisted_data", (String) null);
        if (StringUtils.isValidString(string)) {
            kVar.b(n4.F, (Object) string);
            kVar.O();
            if (o.a()) {
                kVar.O().d("ConnectionUtils", "Updated persisted data");
            }
        }
    }

    public static void a(int i, k kVar) {
        if (i == 401) {
            o.h("AppLovinSdk", "SDK key \"" + kVar.i0() + "\" is rejected by AppLovin. Please make sure the SDK key is correct.");
        } else if (i == 418) {
            kVar.o0().a(l4.e, Boolean.TRUE);
            kVar.o0().e();
        } else if (i < 400 || i >= 500) {
            if (i == -1 && ((Boolean) kVar.a(l4.g)).booleanValue()) {
                kVar.U0();
            }
        } else if (((Boolean) kVar.a(l4.g)).booleanValue()) {
            kVar.U0();
        }
    }

    private static NetworkInfo b(Context context) {
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        if (connectivityManager != null) {
            return connectivityManager.getActiveNetworkInfo();
        }
        return null;
    }

    public static void c(JSONObject jSONObject, k kVar) {
        if (jSONObject == null) {
            throw new IllegalArgumentException("No response specified");
        } else if (kVar != null) {
            try {
                if (jSONObject.has("settings")) {
                    m4 o0 = kVar.o0();
                    if (!jSONObject.isNull("settings")) {
                        JSONObject jSONObject2 = jSONObject.getJSONObject("settings");
                        o0.a(jSONObject2);
                        o0.e();
                        String b2 = l4.f6.b();
                        if (JsonUtils.valueExists(jSONObject2, b2)) {
                            o4.b(n4.H, (Object) JsonUtils.getBoolean(jSONObject2, b2, Boolean.FALSE), k.o());
                        }
                    }
                }
            } catch (JSONException e) {
                kVar.O();
                if (o.a()) {
                    kVar.O().a("ConnectionUtils", "Unable to parse settings out of API response", e);
                }
            }
        } else {
            throw new IllegalArgumentException("No sdk specified");
        }
    }

    public static String b(k kVar) {
        return a((String) kVar.a(l4.p0), ((Boolean) kVar.a(l4.Z2)).booleanValue() ? "5.0/ad" : "4.0/ad", kVar);
    }

    public static String a(String str, String str2, k kVar) {
        if (str == null || str.length() < 4) {
            throw new IllegalArgumentException("Invalid domain specified");
        } else if (str2 == null) {
            throw new IllegalArgumentException("No endpoint specified");
        } else if (kVar != null) {
            return str.concat(str2);
        } else {
            throw new IllegalArgumentException("No sdk specified");
        }
    }

    public static void a(JSONObject jSONObject, k kVar) {
        JSONObject jSONObject2 = JsonUtils.getJSONObject(jSONObject, "filesystem_values", (JSONObject) null);
        if (jSONObject2 != null) {
            SharedPreferences.Editor edit = PreferenceManager.getDefaultSharedPreferences(k.o()).edit();
            Iterator<String> keys = jSONObject2.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                Object object = JsonUtils.getObject(jSONObject2, next, (Object) null);
                if (object != null) {
                    o4.a(next, object, (SharedPreferences) null, edit);
                }
            }
            if (((Boolean) kVar.a(l4.b6)).booleanValue()) {
                o4.a(edit);
            } else {
                edit.apply();
            }
        }
    }

    public static byte[] a(InputStream inputStream, k kVar) {
        if (inputStream == null) {
            return null;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[((Integer) kVar.a(l4.S2)).intValue()];
        while (true) {
            int read = inputStream.read(bArr);
            if (read <= 0) {
                return byteArrayOutputStream.toByteArray();
            }
            byteArrayOutputStream.write(bArr, 0, read);
        }
    }

    public static boolean a(Context context) {
        if (context.getSystemService("connectivity") == null) {
            return true;
        }
        NetworkInfo b2 = b(context);
        if (b2 != null) {
            return b2.isConnected();
        }
        return false;
    }

    private static boolean a(int i, int[] iArr) {
        for (int i2 : iArr) {
            if (i2 == i) {
                return true;
            }
        }
        return false;
    }

    public static String a(k kVar) {
        return a((String) kVar.a(l4.q0), ((Boolean) kVar.a(l4.Z2)).booleanValue() ? "5.0/ad" : "4.0/ad", kVar);
    }
}
