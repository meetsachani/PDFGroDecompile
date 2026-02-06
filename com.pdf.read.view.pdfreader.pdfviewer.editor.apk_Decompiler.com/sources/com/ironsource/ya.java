package com.ironsource;

import android.content.Context;
import android.text.TextUtils;
import com.ironsource.d9;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.sdk.utils.IronSourceStorageUtils;
import com.ironsource.sdk.utils.Logger;
import com.ironsource.sdk.utils.SDKUtils;
import java.util.Locale;
import org.json.JSONObject;

public class ya {
    private static final String a = "ya";

    public static JSONObject a(Context context) {
        SDKUtils.loadGoogleAdvertiserInfo(context);
        String advertiserId = SDKUtils.getAdvertiserId();
        String limitAdTracking = SDKUtils.getLimitAdTracking();
        JSONObject jSONObject = new JSONObject();
        try {
            if (!TextUtils.isEmpty(advertiserId)) {
                Logger.i(a, "add AID");
                jSONObject.put("deviceIds[AID]", SDKUtils.encodeString(advertiserId));
            }
            if (!TextUtils.isEmpty(limitAdTracking)) {
                Logger.i(a, "add LAT");
                jSONObject.put(d9.i.M, Boolean.parseBoolean(limitAdTracking));
            }
        } catch (Exception e) {
            q9.d().a((Throwable) e);
            IronLog.INTERNAL.error(e.toString());
        }
        return jSONObject;
    }

    public static JSONObject b(Context context) {
        JSONObject jSONObject = new JSONObject();
        a(jSONObject);
        d(context, jSONObject);
        c(jSONObject);
        b(context, jSONObject);
        g(context, jSONObject);
        e(context, jSONObject);
        b(jSONObject);
        f(context, jSONObject);
        c(context, jSONObject);
        a(context, jSONObject);
        h(context, jSONObject);
        return jSONObject;
    }

    public static JSONObject c(Context context) {
        vf f = on.U().f();
        za b2 = za.b(context);
        JSONObject jSONObject = new JSONObject();
        try {
            String d = b2.d();
            if (d != null) {
                jSONObject.put(SDKUtils.encodeString(d9.i.k), SDKUtils.encodeString(d));
            }
            String c = b2.c();
            if (c != null) {
                jSONObject.put(SDKUtils.encodeString(d9.i.l), SDKUtils.encodeString(c));
            }
            String e = b2.e();
            if (e != null) {
                jSONObject.put(SDKUtils.encodeString(d9.i.m), SDKUtils.encodeString(e));
            }
            String f2 = b2.f();
            if (f2 != null) {
                jSONObject.put(SDKUtils.encodeString(d9.i.n), f2.replaceAll("[^0-9/.]", ""));
            }
            String f3 = b2.f();
            if (f3 != null) {
                jSONObject.put(SDKUtils.encodeString(d9.i.o), SDKUtils.encodeString(f3));
            }
            jSONObject.put(SDKUtils.encodeString(d9.i.p), String.valueOf(b2.a()));
            jSONObject.put(SDKUtils.encodeString(d9.i.q), SDKUtils.encodeString(SDKUtils.getSDKVersion()));
            if (b2.b() != null && b2.b().length() > 0) {
                jSONObject.put(SDKUtils.encodeString(d9.i.r), SDKUtils.encodeString(b2.b()));
            }
            String language = context.getResources().getConfiguration().locale.getLanguage();
            if (!TextUtils.isEmpty(language)) {
                jSONObject.put(SDKUtils.encodeString(d9.i.x), SDKUtils.encodeString(language.toUpperCase(Locale.getDefault())));
            }
            if (a(d9.i.j0)) {
                jSONObject.put(SDKUtils.encodeString(d9.i.j0), SDKUtils.encodeString(String.valueOf(f.h(context))));
            }
            String g = b4.g(context);
            if (!TextUtils.isEmpty(g)) {
                jSONObject.put(SDKUtils.encodeString("bundleId"), SDKUtils.encodeString(g));
            }
            String valueOf = String.valueOf(f.h());
            if (!TextUtils.isEmpty(valueOf)) {
                jSONObject.put(SDKUtils.encodeString(d9.i.K), SDKUtils.encodeString(valueOf));
            }
            String valueOf2 = String.valueOf(f.f());
            if (!TextUtils.isEmpty(valueOf2)) {
                jSONObject.put(SDKUtils.encodeString(d9.i.O), SDKUtils.encodeString(valueOf2));
            }
            jSONObject.put(SDKUtils.encodeString("gpi"), fq.d(context));
            jSONObject.put("mcc", z8.b(context));
            jSONObject.put("mnc", z8.c(context));
            jSONObject.put(SDKUtils.encodeString(d9.i.S), z8.f(context));
            jSONObject.put(SDKUtils.encodeString(d9.i.R), SDKUtils.encodeString(z8.g(context)));
            jSONObject.put(SDKUtils.encodeString(d9.i.V), b4.f(context));
            jSONObject.put(SDKUtils.encodeString(d9.i.X), b4.d(context));
            jSONObject.put(SDKUtils.encodeString("appVersion"), SDKUtils.encodeString(b4.b(context)));
            jSONObject.put(SDKUtils.encodeString("stid"), fq.c(context));
            String e2 = b4.e(context);
            if (!TextUtils.isEmpty(e2)) {
                jSONObject.put(SDKUtils.encodeString(d9.i.c0), SDKUtils.encodeString(e2));
            }
            jSONObject.put(d9.i.d0, SDKUtils.encodeString(String.valueOf(f.j())));
            jSONObject.put(d9.i.e0, SDKUtils.encodeString(String.valueOf(f.q())));
            String n = f.n(context);
            if (!TextUtils.isEmpty(n)) {
                jSONObject.put("icc", n);
            }
            String b3 = f.b();
            if (!TextUtils.isEmpty(b3)) {
                jSONObject.put("tz", SDKUtils.encodeString(b3));
            }
            jSONObject.put("uxt", IronSourceStorageUtils.isUxt());
        } catch (Exception e3) {
            q9.d().a((Throwable) e3);
            IronLog.INTERNAL.error(e3.toString());
        }
        return jSONObject;
    }

    private static void d(Context context, JSONObject jSONObject) {
        try {
            String b2 = a9.b(context);
            String d = a9.d(context);
            if (!TextUtils.isEmpty(d)) {
                jSONObject.put(SDKUtils.encodeString(d9.i.u), SDKUtils.encodeString(d));
            }
            if (!TextUtils.isEmpty(b2) && !b2.equals("none")) {
                jSONObject.put(SDKUtils.encodeString(d9.i.t), SDKUtils.encodeString(b2));
            }
            jSONObject.put(SDKUtils.encodeString(d9.i.v), a9.e(context));
        } catch (Exception e) {
            q9.d().a((Throwable) e);
            IronLog.INTERNAL.error(e.toString());
        }
    }

    private static void e(Context context, JSONObject jSONObject) {
        try {
            jSONObject.put(SDKUtils.encodeString(d9.i.P), (double) za.b(context).a(context));
        } catch (Exception e) {
            q9.d().a((Throwable) e);
            IronLog.INTERNAL.error(e.toString());
        }
    }

    private static void f(Context context, JSONObject jSONObject) {
        vf f = on.U().f();
        try {
            if (a(d9.i.k0)) {
                jSONObject.put(SDKUtils.encodeString(d9.i.k0), f.J(context));
            }
        } catch (Exception e) {
            q9.d().a((Throwable) e);
            IronLog.INTERNAL.error(e.toString());
        }
    }

    private static void g(Context context, JSONObject jSONObject) {
        try {
            jSONObject.put(SDKUtils.encodeString(ne.X0), on.U().f().q(context));
        } catch (Exception e) {
            q9.d().a((Throwable) e);
            IronLog.INTERNAL.error(e.toString());
        }
    }

    private static void h(Context context, JSONObject jSONObject) {
        vf f = on.U().f();
        try {
            if (a(d9.i.n0)) {
                jSONObject.put(SDKUtils.encodeString(d9.i.n0), f.d(context));
            }
        } catch (Exception e) {
            q9.d().a((Throwable) e);
            IronLog.INTERNAL.error(e.toString());
        }
    }

    private static void a(Context context, JSONObject jSONObject) {
        vf f = on.U().f();
        try {
            if (a(d9.i.m0)) {
                jSONObject.put(SDKUtils.encodeString(d9.i.m0), f.c(context));
            }
        } catch (Exception e) {
            q9.d().a((Throwable) e);
            IronLog.INTERNAL.error(e.toString());
        }
    }

    private static void b(Context context, JSONObject jSONObject) {
        try {
            jSONObject.put(SDKUtils.encodeString(d9.i.Y), on.U().f().y(context));
        } catch (Exception e) {
            q9.d().a((Throwable) e);
            IronLog.INTERNAL.error(e.toString());
        }
    }

    private static void c(Context context, JSONObject jSONObject) {
        vf f = on.U().f();
        try {
            if (a(d9.i.l0)) {
                jSONObject.put(SDKUtils.encodeString(d9.i.l0), f.l(context));
            }
        } catch (Exception e) {
            q9.d().a((Throwable) e);
            IronLog.INTERNAL.error(e.toString());
        }
    }

    private static void a(JSONObject jSONObject) {
        vf f = on.U().f();
        try {
            a(jSONObject, d9.i.H, String.valueOf(f.d()));
            a(jSONObject, d9.i.I, String.valueOf(f.k()));
        } catch (Exception e) {
            q9.d().a((Throwable) e);
            IronLog.INTERNAL.error(e.toString());
        }
    }

    private static void b(JSONObject jSONObject) {
        vf f = on.U().f();
        try {
            if (a(d9.i.i0)) {
                jSONObject.put(SDKUtils.encodeString(d9.i.i0), f.c());
            }
        } catch (Exception e) {
            q9.d().a((Throwable) e);
            IronLog.INTERNAL.error(e.toString());
        }
    }

    private static void c(JSONObject jSONObject) {
        try {
            jSONObject.put(SDKUtils.encodeString(d9.i.y), SDKUtils.encodeString(String.valueOf(on.U().f().o())));
        } catch (Exception e) {
            q9.d().a((Throwable) e);
            IronLog.INTERNAL.error(e.toString());
        }
    }

    private static void a(JSONObject jSONObject, String str, String str2) {
        try {
            if (!TextUtils.isEmpty(str2)) {
                jSONObject.put(str, SDKUtils.encodeString(str2));
            }
        } catch (Exception e) {
            q9.d().a((Throwable) e);
            IronLog.INTERNAL.error(e.toString());
        }
    }

    private static boolean a(String str) {
        return SDKUtils.getControllerConfigAsJSONObject().optBoolean(str);
    }
}
