package com.mbridge.msdk.foundation.tools;

import android.content.ContentResolver;
import android.content.Context;
import android.os.Build;
import android.provider.Settings;
import android.text.TextUtils;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.controller.authoritycontroller.b;
import com.mbridge.msdk.foundation.controller.authoritycontroller.c;
import com.mbridge.msdk.foundation.tools.b;
import com.mbridge.msdk.mbsignalcommon.webEnvCheck.WebEnvCheckEntry;
import org.json.JSONObject;

public class f {
    public static volatile String a = null;

    /* renamed from: b  reason: collision with root package name */
    public static String f5632b = null;
    public static boolean c = false;
    public static int d = 0;
    private static String e = "";
    private static boolean f = false;
    private static String g = "";
    private static boolean h = false;
    private static boolean i = false;

    public class a implements Runnable {
        final /* synthetic */ Context a;

        public a(Context context) {
            this.a = context;
        }

        public void run() {
            if (c.m().c(MBridgeConstans.AUTHORITY_DEVICE_ID) && b.i()) {
                try {
                    AdvertisingIdClient.Info advertisingIdInfo = AdvertisingIdClient.getAdvertisingIdInfo(this.a);
                    f.a(advertisingIdInfo.getId());
                    f.d = advertisingIdInfo.isLimitAdTrackingEnabled() ? 1 : 0;
                    f.b(this.a, advertisingIdInfo.getId(), f.d);
                } catch (Exception unused) {
                    o0.d("DomainSameDiTool", "GET ADID ERROR TRY TO GET FROM GOOGLE PLAY APP");
                    try {
                        b.C0182b a2 = new b().a(this.a);
                        f.a(a2.a());
                        f.d = a2.b() ? 1 : 0;
                        f.b(this.a, a2.a(), f.d);
                    } catch (Exception unused2) {
                        o0.d("DomainSameDiTool", "GET ADID FROM GOOGLE PLAY APP ERROR");
                    }
                } catch (Throwable th) {
                    o0.b("DomainSameDiTool", th.getMessage());
                }
            }
        }
    }

    /* access modifiers changed from: private */
    public static void b(Context context, String str, int i2) {
        try {
            if (y0.b(str)) {
                w0.b(context, MBridgeConstans.SP_GA_ID, str);
            }
            w0.b(context, MBridgeConstans.SP_GA_ID_LIMIT, Integer.valueOf(i2));
        } catch (Exception e2) {
            o0.b("DomainSameDiTool", e2.getMessage());
        }
    }

    public static String c() {
        if (!c.l() || !c.m().c(MBridgeConstans.AUTHORITY_DEVICE_ID)) {
            return "";
        }
        if (!com.mbridge.msdk.foundation.controller.authoritycontroller.b.i()) {
            if (TextUtils.isEmpty(f5632b)) {
                return "";
            }
            return f5632b;
        } else if (TextUtils.isEmpty(f5632b)) {
            if (!c) {
                a(com.mbridge.msdk.foundation.controller.c.m().d());
                c = true;
            }
            return "";
        } else if (com.mbridge.msdk.foundation.controller.authoritycontroller.b.j()) {
            return f5632b;
        } else {
            if (d == 0) {
                return f5632b;
            }
            return "";
        }
    }

    public static String d() {
        if (!c.l() || !c.m().c(MBridgeConstans.AUTHORITY_DEVICE_ID)) {
            return "";
        }
        if (!com.mbridge.msdk.foundation.controller.authoritycontroller.b.i()) {
            return TextUtils.isEmpty(a) ? "" : a;
        }
        if (!TextUtils.isEmpty(a)) {
            return !com.mbridge.msdk.foundation.controller.authoritycontroller.b.j() ? d == 0 ? a : "" : a;
        }
        k0.k();
        if (!c) {
            a(com.mbridge.msdk.foundation.controller.c.m().d());
            c = true;
        }
        return TextUtils.isEmpty(a) ? "" : a;
    }

    public static String e() {
        if (TextUtils.isEmpty(g) && !f) {
            b();
        }
        return g;
    }

    public static int a() {
        return d;
    }

    public static void a(int i2) {
        d = i2;
    }

    public static void a(Context context) {
        new Thread(new a(context)).start();
    }

    public static String b() {
        if (!c.l() || !c.m().c(MBridgeConstans.AUTHORITY_DEVICE_ID)) {
            return "";
        }
        if (f) {
            return e;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            ContentResolver contentResolver = com.mbridge.msdk.foundation.controller.c.m().d().getContentResolver();
            int i2 = Settings.Secure.getInt(contentResolver, "limit_ad_tracking");
            String string = Settings.Secure.getString(contentResolver, "advertising_id");
            jSONObject.put("status", i2);
            jSONObject.put("amazonId", string);
            String jSONObject2 = jSONObject.toString();
            if (!TextUtils.isEmpty(jSONObject2)) {
                g = jSONObject2;
                e = i0.b(jSONObject2);
            }
        } catch (Settings.SettingNotFoundException e2) {
            o0.b("DomainSameDiTool", e2.getMessage());
        } catch (Throwable th) {
            o0.b("DomainSameDiTool", th.getMessage());
        }
        f = true;
        return e;
    }

    public static void a(String str) {
        f5632b = i0.b(str);
        a = str;
    }

    public static void c(Context context) {
        if (context != null) {
            Class<WebEnvCheckEntry> cls = WebEnvCheckEntry.class;
            try {
                cls.getMethod("check", new Class[]{Context.class}).invoke(cls.newInstance(), new Object[]{context});
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    public static boolean b(Context context) {
        try {
            if (i) {
                return h;
            }
            if (Build.VERSION.SDK_INT >= 30) {
                h = context.getPackageManager().checkPermission(i0.a("DkP3hrKuHoPMH+zwL+fALkK/WQc5x5zH+TcincKNNVfWNVJcVM=="), context.getPackageName()) == 0;
            } else {
                h = true;
            }
            i = true;
            return h;
        } catch (Exception unused) {
            h = false;
        }
    }
}
