package com.mbridge.msdk.foundation.tools;

import android.app.ActivityManager;
import android.content.Context;
import android.content.res.Resources;
import android.media.AudioManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.PowerManager;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;
import android.webkit.WebSettings;
import com.facebook.internal.ServerProtocol;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.google.firebase.crashlytics.internal.common.IdManager;
import com.ironsource.nw;
import com.ironsource.x4;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.text.DecimalFormat;
import java.util.HashMap;
import java.util.Locale;
import java.util.TimeZone;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO0OOO0O.C7804OooO0Oo;
import org.json.JSONObject;

public class k0 extends t {
    private static int A = 0;
    private static String B = "";
    private static Object C = null;
    private static int D = 0;
    private static int E = 0;
    /* access modifiers changed from: private */
    public static long F = -1;
    /* access modifiers changed from: private */
    public static long G = -1;
    private static String H = "";
    private static String I = "";
    private static String j = "";
    private static String k = "";
    private static int l = -1;
    private static String m = "";
    private static int n = -1;
    private static int o = 0;
    private static String p = "";
    private static int q = -1;
    private static String r = "";
    private static String s = "";
    /* access modifiers changed from: private */
    public static volatile int t = -1;
    private static String u = "";
    private static String v = "";
    private static int w = 0;
    /* access modifiers changed from: private */
    public static String x = "";
    /* access modifiers changed from: private */
    public static String y = "";
    private static int z = -1;

    public class a implements Runnable {
        final /* synthetic */ Context a;

        public a(Context context) {
            this.a = context;
        }

        public void run() {
            f.c(this.a);
        }
    }

    public class b implements Runnable {
        final /* synthetic */ Context a;

        public b(Context context) {
            this.a = context;
        }

        public void run() {
            String str;
            try {
                str = WebSettings.getDefaultUserAgent(this.a);
            } catch (Throwable unused) {
                str = null;
            }
            try {
                if (!TextUtils.isEmpty(str) && !str.equals(k0.y)) {
                    String unused2 = k0.y = str;
                    k0.G(this.a);
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    public class c implements Runnable {
        final /* synthetic */ Context a;

        public c(Context context) {
            this.a = context;
        }

        public void run() {
            try {
                ConnectivityManager connectivityManager = (ConnectivityManager) this.a.getSystemService("connectivity");
                if (connectivityManager != null && com.mbridge.msdk.foundation.same.a.z) {
                    NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
                    if (activeNetworkInfo == null) {
                        int unused = k0.t = 0;
                    } else if (activeNetworkInfo.getType() == 1) {
                        int unused2 = k0.t = 9;
                    } else {
                        TelephonyManager telephonyManager = (TelephonyManager) this.a.getSystemService("phone");
                        if (telephonyManager == null) {
                            int unused3 = k0.t = 0;
                        } else {
                            int unused4 = k0.t = k0.c(telephonyManager.getNetworkType());
                        }
                    }
                }
            } catch (Exception unused5) {
                int unused6 = k0.t = 0;
            }
        }
    }

    public class d implements Runnable {
        public void run() {
            try {
                String unused = k0.x = TimeZone.getDefault().getDisplayName(false, 0, Locale.ENGLISH);
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    public class e implements Runnable {
        public void run() {
            try {
                com.mbridge.msdk.util.c.a();
            } catch (Exception e) {
                o0.b("SameDiTool", e.getMessage());
            }
        }
    }

    public class f implements Runnable {
        public void run() {
            Context d = com.mbridge.msdk.foundation.controller.c.m().d();
            if (d != null) {
                ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
                ((ActivityManager) d.getSystemService("activity")).getMemoryInfo(memoryInfo);
                long unused = k0.G = memoryInfo.totalMem;
                long unused2 = k0.F = memoryInfo.availMem;
            }
        }
    }

    public static int A() {
        return z;
    }

    public static int B() {
        if (D == 0) {
            D = t0.e();
        }
        return D;
    }

    public static void C(Context context) {
        try {
            t.e(context);
            o();
            q();
            t(context);
            B(context);
            A(context);
            F(context);
            n();
            s();
            p(context);
            w();
            com.mbridge.msdk.foundation.same.a.B = false;
            com.mbridge.msdk.foundation.same.a.z = t0.b("android.permission.ACCESS_NETWORK_STATE", context);
            w(context);
            l();
            f.b();
            g();
        } catch (Throwable th) {
            o0.b("SameDiTool", th.getMessage());
        }
    }

    public static int D(Context context) {
        if (l == -1) {
            l = t0.c(context, "com.tencent.mm") ? 1 : 0;
        }
        return l;
    }

    private static void E() {
        String str = Build.VERSION.RELEASE;
        String n2 = n();
        String str2 = Build.DISPLAY;
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(n2)) {
            y = "Mozilla/5.0 (Linux; Android 4.0.4; Galaxy Nexus Build/IMM76B) AppleWebKit/535.19 (KHTML, like Gecko) Chrome/18.0.1025.133 Mobile Safari/535.19";
            return;
        }
        StringBuilder OooO0oo = OooOOO0.OooO0oo("Mozilla/5.0 (Linux; Android ", str, "; ", n2, " Build/");
        if (TextUtils.isEmpty(str2)) {
            str2 = "";
        }
        y = C2371HISPj7KHQ7.OooO0oO(OooO0oo, str2, ") AppleWebKit/535.19 (KHTML, like Gecko) Chrome/18.0.1025.133 Mobile Safari/535.19");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:4:0x000a, code lost:
        r2 = r2.getResources().getConfiguration();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static int F(android.content.Context r2) {
        /*
            r0 = 1
            if (r2 == 0) goto L_0x001b
            android.content.res.Resources r1 = r2.getResources()
            if (r1 != 0) goto L_0x000a
            goto L_0x001b
        L_0x000a:
            android.content.res.Resources r2 = r2.getResources()
            android.content.res.Configuration r2 = r2.getConfiguration()
            if (r2 != 0) goto L_0x0015
            return r0
        L_0x0015:
            int r2 = r2.orientation
            r1 = 2
            if (r2 != r1) goto L_0x001b
            return r1
        L_0x001b:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.foundation.tools.k0.F(android.content.Context):int");
    }

    /* access modifiers changed from: private */
    public static void G(Context context) {
        try {
            w0.b(context, "mbridge_ua", y);
        } catch (Throwable th) {
            o0.b("SameDiTool", th.getMessage(), th);
        }
    }

    public static int c(int i) {
        switch (i) {
            case 1:
            case 2:
            case 4:
            case 7:
            case 11:
            case 16:
                return 2;
            case 3:
            case 5:
            case 6:
            case 8:
            case 9:
            case 10:
            case 12:
            case 14:
            case 15:
            case 17:
                return 3;
            case 13:
            case 18:
            case 19:
                return 4;
            case 20:
                return 5;
            default:
                return 0;
        }
    }

    public static Object d(String str) {
        if (C == null) {
            C = t0.g(str);
        }
        return C;
    }

    public static int e(String str) {
        if (E == 0) {
            E = t0.f(str);
        }
        return E;
    }

    public static void g(Context context) {
        try {
            c cVar = new c(context);
            if (com.mbridge.msdk.foundation.same.threadpool.a.d().getActiveCount() < 1) {
                com.mbridge.msdk.foundation.same.threadpool.a.d().execute(cVar);
            }
        } catch (Throwable th) {
            o0.b("SameDiTool", th.getMessage());
        }
    }

    public static void h(Context context) {
        if (context != null) {
            try {
                if (Looper.myLooper() == Looper.getMainLooper()) {
                    f.c(context);
                } else {
                    new Handler(context.getMainLooper()).post(new a(context));
                }
            } catch (Exception e2) {
                o0.b("SameDiTool", "", e2);
            }
        }
    }

    public static String i() {
        if (TextUtils.isEmpty(y)) {
            l(com.mbridge.msdk.foundation.controller.c.m().d());
        }
        return y;
    }

    public static String j() {
        com.mbridge.msdk.foundation.controller.authoritycontroller.c.m().c(MBridgeConstans.AUTHORITY_GENERAL_DATA);
        return "";
    }

    public static void k() {
        try {
            Object a2 = w0.a(com.mbridge.msdk.foundation.controller.c.m().d(), MBridgeConstans.SP_GA_ID, "");
            Object a3 = w0.a(com.mbridge.msdk.foundation.controller.c.m().d(), MBridgeConstans.SP_GA_ID_LIMIT, 0);
            if (a2 instanceof String) {
                String str = (String) a2;
                if (!TextUtils.isEmpty(str)) {
                    f.a(str);
                }
                if (a3 instanceof Integer) {
                    f.a(((Integer) a3).intValue());
                }
            }
        } catch (Exception e2) {
            if (MBridgeConstans.DEBUG) {
                o0.b("SameDiTool", e2.getMessage());
            }
        }
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(5:11|12|13|14|(7:16|17|18|22|(2:24|25)|31|(1:33))) */
    /* JADX WARNING: Missing exception handler attribute for start block: B:13:0x002d */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x0035  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.lang.String l(android.content.Context r4) {
        /*
            com.mbridge.msdk.foundation.controller.authoritycontroller.c r0 = com.mbridge.msdk.foundation.controller.authoritycontroller.c.m()
            java.lang.String r1 = "authority_general_data"
            boolean r0 = r0.c((java.lang.String) r1)
            r1 = 0
            if (r0 != 0) goto L_0x000e
            return r1
        L_0x000e:
            i(r4)
            android.os.Looper r0 = android.os.Looper.myLooper()     // Catch:{ all -> 0x007d }
            android.os.Looper r2 = android.os.Looper.getMainLooper()     // Catch:{ all -> 0x007d }
            if (r0 != r2) goto L_0x008f
            boolean r0 = com.mbridge.msdk.MBridgeConstans.DNT_GUA_ON_UI     // Catch:{ all -> 0x007d }
            if (r0 != 0) goto L_0x008f
            java.lang.String r0 = y     // Catch:{ all -> 0x007d }
            boolean r0 = android.text.TextUtils.isEmpty(r0)     // Catch:{ all -> 0x007d }
            if (r0 == 0) goto L_0x008b
            java.lang.String r0 = android.webkit.WebSettings.getDefaultUserAgent(r4)     // Catch:{ all -> 0x002d }
            y = r0     // Catch:{ all -> 0x002d }
        L_0x002d:
            java.lang.String r0 = y     // Catch:{ all -> 0x007d }
            boolean r0 = android.text.TextUtils.isEmpty(r0)     // Catch:{ all -> 0x007d }
            if (r0 == 0) goto L_0x00a7
            java.lang.Class<android.webkit.WebSettings> r0 = android.webkit.WebSettings.class
            java.lang.Class<android.content.Context> r2 = android.content.Context.class
            java.lang.Class<android.webkit.WebView> r3 = android.webkit.WebView.class
            java.lang.Class[] r2 = new java.lang.Class[]{r2, r3}     // Catch:{ all -> 0x005c }
            java.lang.reflect.Constructor r0 = r0.getDeclaredConstructor(r2)     // Catch:{ all -> 0x005c }
            r2 = 1
            r0.setAccessible(r2)     // Catch:{ all -> 0x005c }
            java.lang.Object[] r1 = new java.lang.Object[]{r4, r1}     // Catch:{ all -> 0x005c }
            java.lang.Object r1 = r0.newInstance(r1)     // Catch:{ all -> 0x005c }
            android.webkit.WebSettings r1 = (android.webkit.WebSettings) r1     // Catch:{ all -> 0x005c }
            java.lang.String r1 = r1.getUserAgentString()     // Catch:{ all -> 0x005c }
            y = r1     // Catch:{ all -> 0x005c }
            r1 = 0
            r0.setAccessible(r1)     // Catch:{ all -> 0x005c }
            goto L_0x0060
        L_0x005c:
            r0 = move-exception
            r0.printStackTrace()     // Catch:{ all -> 0x007d }
        L_0x0060:
            java.lang.String r0 = y     // Catch:{ all -> 0x007d }
            boolean r0 = android.text.TextUtils.isEmpty(r0)     // Catch:{ all -> 0x007d }
            if (r0 == 0) goto L_0x007f
            android.webkit.WebView r0 = new android.webkit.WebView     // Catch:{ all -> 0x0078 }
            r0.<init>(r4)     // Catch:{ all -> 0x0078 }
            android.webkit.WebSettings r0 = r0.getSettings()     // Catch:{ all -> 0x0078 }
            java.lang.String r0 = r0.getUserAgentString()     // Catch:{ all -> 0x0078 }
            y = r0     // Catch:{ all -> 0x0078 }
            goto L_0x007f
        L_0x0078:
            r0 = move-exception
            r0.printStackTrace()     // Catch:{ all -> 0x007d }
            goto L_0x007f
        L_0x007d:
            r0 = move-exception
            goto L_0x009e
        L_0x007f:
            java.lang.String r0 = y     // Catch:{ all -> 0x007d }
            boolean r0 = android.text.TextUtils.isEmpty(r0)     // Catch:{ all -> 0x007d }
            if (r0 == 0) goto L_0x00a7
            E()     // Catch:{ all -> 0x007d }
            goto L_0x00a7
        L_0x008b:
            z(r4)     // Catch:{ all -> 0x007d }
            goto L_0x00a7
        L_0x008f:
            java.lang.String r0 = y     // Catch:{ all -> 0x007d }
            boolean r0 = android.text.TextUtils.isEmpty(r0)     // Catch:{ all -> 0x007d }
            if (r0 == 0) goto L_0x009a
            E()     // Catch:{ all -> 0x007d }
        L_0x009a:
            z(r4)     // Catch:{ all -> 0x007d }
            goto L_0x00a7
        L_0x009e:
            java.lang.String r1 = r0.getMessage()
            java.lang.String r2 = "SameDiTool"
            com.mbridge.msdk.foundation.tools.o0.b(r2, r1, r0)
        L_0x00a7:
            G(r4)
            java.lang.String r4 = y
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.foundation.tools.k0.l(android.content.Context):java.lang.String");
    }

    public static int m(Context context) {
        if (!com.mbridge.msdk.foundation.controller.authoritycontroller.c.m().c(MBridgeConstans.AUTHORITY_GENERAL_DATA) || context == null) {
            return 0;
        }
        try {
            DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
            HashMap v2 = v(context);
            return v2.get("height") == null ? displayMetrics.heightPixels : ((Integer) v2.get("height")).intValue();
        } catch (Exception e2) {
            e2.printStackTrace();
            return 0;
        }
    }

    public static String n() {
        if (!com.mbridge.msdk.foundation.controller.authoritycontroller.c.m().c(MBridgeConstans.AUTHORITY_GENERAL_DATA)) {
            return "";
        }
        return Build.MODEL;
    }

    private static void o() {
        try {
            com.mbridge.msdk.foundation.same.threadpool.a.e().execute(new f());
        } catch (Throwable th) {
            o0.b("SameDiTool", th.getMessage());
        }
    }

    public static String p() {
        if (!com.mbridge.msdk.foundation.controller.authoritycontroller.c.m().c(MBridgeConstans.AUTHORITY_GENERAL_DATA)) {
            return "";
        }
        return Build.MANUFACTURER;
    }

    public static String q(Context context) {
        try {
            if (!com.mbridge.msdk.foundation.controller.authoritycontroller.c.m().c(MBridgeConstans.AUTHORITY_GENERAL_DATA)) {
                r = "";
            } else if (TextUtils.isEmpty(r)) {
                if (context == null) {
                    r = "";
                    return "";
                }
                String simOperator = ((TelephonyManager) context.getSystemService("phone")).getSimOperator();
                if (t0.j(simOperator)) {
                    r = simOperator.substring(0, Math.min(3, simOperator.length()));
                }
            }
        } catch (Exception e2) {
            e2.printStackTrace();
            r = "";
        }
        return r;
    }

    public static String r(Context context) {
        try {
            if (!com.mbridge.msdk.foundation.controller.authoritycontroller.c.m().c(MBridgeConstans.AUTHORITY_GENERAL_DATA)) {
                s = "";
            } else if (TextUtils.isEmpty(s)) {
                if (context == null) {
                    s = "";
                    return r;
                }
                String simOperator = ((TelephonyManager) context.getSystemService("phone")).getSimOperator();
                if (t0.j(simOperator)) {
                    s = simOperator.substring(Math.min(3, simOperator.length()));
                }
            }
        } catch (Exception e2) {
            e2.printStackTrace();
            s = "";
        }
        return s;
    }

    public static int s(Context context) {
        try {
            Context d2 = com.mbridge.msdk.foundation.controller.c.m().d();
            if (!com.mbridge.msdk.foundation.controller.authoritycontroller.c.m().c(MBridgeConstans.AUTHORITY_GENERAL_DATA)) {
                return t;
            }
            if (d2 == null) {
                return t;
            }
            if (t != -1) {
                g(d2);
                return t;
            }
            t = 0;
            return t;
        } catch (Exception e2) {
            o0.b("SameDiTool", e2.getMessage(), e2);
            t = 0;
            return t;
        }
    }

    public static String t(Context context) {
        if (context == null) {
            return v;
        }
        try {
            if (!TextUtils.isEmpty(v)) {
                return v;
            }
            String str = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).packageName;
            v = str;
            return str;
        } catch (Exception e2) {
            e2.printStackTrace();
            return "";
        }
    }

    public static String u() {
        try {
            if (TextUtils.isEmpty(I)) {
                Context d2 = com.mbridge.msdk.foundation.controller.c.m().d();
                long a2 = j0.a();
                String j2 = j(d2);
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("1", j2);
                    jSONObject.put("2", String.valueOf(G));
                    jSONObject.put(C7804OooO0Oo.AD_VISIBILITY_VISIBLE_LATER, String.valueOf(a2));
                    jSONObject.put("4", "");
                    jSONObject.put(CampaignEx.CLICKMODE_ON, "");
                } catch (Exception e2) {
                    o0.b("SameDiTool", e2.getMessage());
                }
                String b2 = a.b(jSONObject.toString());
                I = b2;
                if (b2 == null) {
                    I = "";
                }
            }
        } catch (Exception e3) {
            o0.b("SameDiTool", e3.getMessage());
        }
        return I;
    }

    public static HashMap v(Context context) {
        HashMap hashMap = new HashMap();
        if (context == null) {
            return hashMap;
        }
        try {
            Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
            DisplayMetrics displayMetrics = new DisplayMetrics();
            defaultDisplay.getRealMetrics(displayMetrics);
            hashMap.put("height", Integer.valueOf(displayMetrics.heightPixels));
            hashMap.put("width", Integer.valueOf(displayMetrics.widthPixels));
        } catch (Exception e2) {
            o0.b("SameDiTool", e2.getMessage(), e2);
        }
        return hashMap;
    }

    public static String w() {
        try {
            if (!com.mbridge.msdk.foundation.controller.authoritycontroller.c.m().c(MBridgeConstans.AUTHORITY_OTHER)) {
                return "";
            }
            if (TextUtils.isEmpty(x)) {
                new Thread(new d()).start();
                return x;
            }
            return x;
        } catch (Throwable th) {
            o0.b("SameDiTool", th.getMessage(), th);
        }
    }

    public static String x(Context context) {
        if (!com.mbridge.msdk.foundation.controller.authoritycontroller.c.m().c(MBridgeConstans.AUTHORITY_GENERAL_DATA) || context == null) {
            return "";
        }
        try {
            return Settings.System.getString(context.getContentResolver(), "time_12_24");
        } catch (Exception e2) {
            o0.b("SameDiTool", e2.getMessage(), e2);
            return "";
        } catch (Throwable th) {
            o0.b("SameDiTool", th.getMessage(), th);
            return "";
        }
    }

    public static String y(Context context) {
        if (com.mbridge.msdk.foundation.controller.authoritycontroller.c.m().c(MBridgeConstans.AUTHORITY_GENERAL_DATA) && context != null) {
            return String.valueOf(G);
        }
        return "";
    }

    private static void z(Context context) {
        try {
            new Thread(new b(context)).start();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public static int A(Context context) {
        if (context == null) {
            return A;
        }
        int i = A;
        if (i != 0) {
            return i;
        }
        try {
            int i2 = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode;
            A = i2;
            return i2;
        } catch (Exception e2) {
            e2.printStackTrace();
            return -1;
        }
    }

    public static String a(Context context, int i) {
        TelephonyManager telephonyManager;
        if (i == 0 || i == 9) {
            return "";
        }
        try {
            if (!com.mbridge.msdk.foundation.same.a.z || (telephonyManager = (TelephonyManager) context.getSystemService("phone")) == null) {
                return "";
            }
            return String.valueOf(telephonyManager.getNetworkType());
        } catch (Throwable th) {
            o0.b("SameDiTool", th.getMessage(), th);
            return "";
        }
    }

    public static String j(Context context) {
        try {
            if (!com.mbridge.msdk.foundation.controller.authoritycontroller.c.m().c(MBridgeConstans.AUTHORITY_GENERAL_DATA)) {
                k = "";
            } else if (TextUtils.isEmpty(k)) {
                k = ((TelephonyManager) context.getSystemService("phone")).getSimOperatorName();
            }
        } catch (Exception e2) {
            e2.printStackTrace();
            k = "";
        }
        return k;
    }

    public static float o(Context context) {
        Resources resources;
        try {
            if (!(!com.mbridge.msdk.foundation.controller.authoritycontroller.c.m().c(MBridgeConstans.AUTHORITY_OTHER) || context == null || (resources = context.getResources()) == null)) {
                return resources.getConfiguration().fontScale;
            }
        } catch (Throwable th) {
            o0.b("SameDiTool", th.getMessage());
        }
        return -1.0f;
    }

    public static int y() {
        try {
            if (!q0.a().a("v_a_d_p", false)) {
                return 0;
            }
            if (t0.i()) {
                o = 1;
            } else if (t0.j()) {
                o = 2;
            } else {
                o = 0;
            }
            return o;
        } catch (Exception e2) {
            o = 0;
            o0.b("SameDiTool", e2.getMessage());
        }
    }

    public static String B(Context context) {
        if (context == null) {
            return B;
        }
        try {
            if (!TextUtils.isEmpty(B)) {
                return B;
            }
            String str = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
            B = str;
            return str;
        } catch (Exception e2) {
            e2.printStackTrace();
            return "";
        }
    }

    public static int D() {
        if (n == -1) {
            n = t0.g() ? 1 : 0;
        }
        return n;
    }

    public static void d(int i) {
        q = i;
    }

    private static void i(Context context) {
        if (TextUtils.isEmpty(y)) {
            try {
                y = w0.a(context, "mbridge_ua", "").toString();
            } catch (Throwable th) {
                o0.b("SameDiTool", th.getMessage(), th);
            }
        }
    }

    public static int n(Context context) {
        if (!com.mbridge.msdk.foundation.controller.authoritycontroller.c.m().c(MBridgeConstans.AUTHORITY_GENERAL_DATA) || context == null) {
            return 0;
        }
        try {
            DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
            HashMap v2 = v(context);
            return v2.get("width") == null ? displayMetrics.widthPixels : ((Integer) v2.get("width")).intValue();
        } catch (Exception e2) {
            e2.printStackTrace();
            return 0;
        }
    }

    public static String p(Context context) {
        if (!com.mbridge.msdk.foundation.controller.authoritycontroller.c.m().c(MBridgeConstans.AUTHORITY_GENERAL_DATA)) {
            return "";
        }
        if (TextUtils.isEmpty(p)) {
            if (context == null) {
                return "en-US";
            }
            try {
                if (context.getResources() != null) {
                    if (context.getResources().getConfiguration() != null) {
                        Locale locale = context.getResources().getConfiguration().locale;
                        if (locale == null) {
                            return "en-US";
                        }
                        String languageTag = locale.toLanguageTag();
                        p = languageTag;
                        return languageTag;
                    }
                }
                return "en-US";
            } catch (Throwable th) {
                o0.a("SameDiTool", th.getMessage());
                p = "en-US";
            }
        }
        return p;
    }

    public static int z() {
        try {
            if (t0.i()) {
                return 1;
            }
            if (t0.j()) {
                return 2;
            }
            return 0;
        } catch (Exception e2) {
            o0.b("SameDiTool", e2.getMessage());
            return 0;
        }
    }

    public static void g() {
        try {
            com.mbridge.msdk.foundation.same.threadpool.a.e().execute(new e());
        } catch (Throwable th) {
            o0.b("SameDiTool", th.getMessage());
        }
    }

    public static int h() {
        try {
            if (!com.mbridge.msdk.foundation.controller.authoritycontroller.c.m().c(MBridgeConstans.AUTHORITY_GENERAL_DATA)) {
                return 0;
            }
            long j2 = F;
            if (j2 > 0) {
                return Long.valueOf((j2 / 1000) / 1000).intValue();
            }
            return -1;
        } catch (Throwable th) {
            o0.b("SameDiTool", th.getMessage(), th);
            return -1;
        }
    }

    public static int m() {
        if (!com.mbridge.msdk.foundation.controller.authoritycontroller.c.m().c(MBridgeConstans.AUTHORITY_GENERAL_DATA)) {
            return -1;
        }
        return Build.VERSION.SDK_INT;
    }

    public static String x() {
        if (!com.mbridge.msdk.foundation.controller.authoritycontroller.c.m().c(MBridgeConstans.AUTHORITY_GENERAL_DATA)) {
            return "";
        }
        if (TextUtils.isEmpty(H)) {
            long j2 = G;
            if (j2 > 0) {
                double ceil = Math.ceil(Float.valueOf(((float) j2) / 1.07374182E9f).doubleValue());
                H = ceil + "GB";
            }
        }
        return H;
    }

    public static String a(String str, Context context) {
        try {
            if (!TextUtils.isEmpty(j)) {
                return j;
            }
            if (!TextUtils.isEmpty(str) && context != null) {
                j = context.getPackageManager().getInstallerPackageName(str);
                o0.a("SameDiTool", "PKGSource:" + j);
            }
            return j;
        } catch (Exception e2) {
            o0.b("SameDiTool", e2.getMessage(), e2);
        }
    }

    public static String t() {
        if (!com.mbridge.msdk.foundation.controller.authoritycontroller.c.m().c(MBridgeConstans.AUTHORITY_GENERAL_DATA)) {
            return "";
        }
        return Build.MANUFACTURER + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + Build.MODEL;
    }

    public static int v() {
        if (!com.mbridge.msdk.foundation.controller.authoritycontroller.c.m().c(MBridgeConstans.AUTHORITY_GENERAL_DATA)) {
            return 0;
        }
        long j2 = G;
        if (j2 > 0) {
            return Long.valueOf((j2 / 1000) / 1000).intValue();
        }
        return -1;
    }

    public static int w(Context context) {
        if (context == null) {
            return w;
        }
        if (w == 0) {
            try {
                w = context.getApplicationInfo().targetSdkVersion;
            } catch (Exception e2) {
                o0.b("SameDiTool", e2.getMessage());
            }
        }
        return w;
    }

    public static String k(Context context) {
        try {
            if (!com.mbridge.msdk.foundation.controller.authoritycontroller.c.m().c(MBridgeConstans.AUTHORITY_OTHER) || context == null) {
                return x4.f;
            }
            AudioManager audioManager = (AudioManager) context.getApplicationContext().getSystemService(MimeTypes.BASE_TYPE_AUDIO);
            int i = -1;
            int streamMaxVolume = audioManager != null ? audioManager.getStreamMaxVolume(3) : -1;
            if (audioManager != null) {
                i = audioManager.getStreamVolume(3);
            }
            String format = new DecimalFormat(IdManager.DEFAULT_VERSION_NAME).format((double) (((float) i) / ((float) streamMaxVolume)));
            if (TextUtils.isEmpty(format)) {
                return x4.f;
            }
            return format;
        } catch (Throwable th) {
            o0.b("SameDiTool", th.getMessage());
            return x4.f;
        }
    }

    public static String q() {
        if (!com.mbridge.msdk.foundation.controller.authoritycontroller.c.m().c(MBridgeConstans.AUTHORITY_GENERAL_DATA)) {
            return "";
        }
        if (TextUtils.isEmpty(u)) {
            u = OooOOO0.DxDJysLV5r(r(), "");
        }
        return u;
    }

    public static int r() {
        try {
            return Build.VERSION.SDK_INT;
        } catch (Exception e2) {
            e2.printStackTrace();
            return 0;
        }
    }

    public static String s() {
        if (!com.mbridge.msdk.foundation.controller.authoritycontroller.c.m().c(MBridgeConstans.AUTHORITY_GENERAL_DATA)) {
            return "";
        }
        return Build.BRAND;
    }

    public static int u(Context context) {
        try {
            if (com.mbridge.msdk.foundation.controller.authoritycontroller.c.m().c(MBridgeConstans.AUTHORITY_OTHER) && context != null) {
                return ((PowerManager) context.getSystemService("power")).isPowerSaveMode() ? 1 : 0;
            }
            return -1;
        } catch (Throwable th) {
            o0.b("SameDiTool", th.getMessage());
            return -1;
        }
    }

    public static int C() {
        return q;
    }

    public static boolean E(Context context) {
        return (context.getResources().getConfiguration().screenLayout & 15) >= 3;
    }

    public static String l() {
        String str;
        if (!TextUtils.isEmpty(m)) {
            return m;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            Class<?> cls = Class.forName("com.huawei.system.BuildEx");
            str = (String) cls.getMethod("getOsBrand", (Class[]) null).invoke(cls, (Object[]) null);
        } catch (Throwable th) {
            o0.b("SameDiTool", th.getMessage());
            str = null;
        }
        try {
            if (TextUtils.isEmpty(str) || !str.equals("harmony")) {
                m = "android";
                return m;
            }
            jSONObject.put("osType", str);
            Class<?> cls2 = Class.forName("ohos.system.version.SystemVersion");
            jSONObject.put(ServerProtocol.FALLBACK_DIALOG_PARAM_VERSION, (String) cls2.getMethod(nw.f5031b, (Class[]) null).invoke(cls2, (Object[]) null));
            try {
                jSONObject.put("pure_state", Settings.Secure.getInt(com.mbridge.msdk.foundation.controller.c.m().d().getContentResolver(), "pure_mode_state", -1));
            } catch (Throwable th2) {
                o0.b("SameDiTool", th2.getMessage());
            }
            String jSONObject2 = jSONObject.toString();
            if (!TextUtils.isEmpty(jSONObject2)) {
                jSONObject2 = i0.b(jSONObject2);
            }
            m = jSONObject2;
            return m;
        } catch (Throwable th3) {
            o0.b("SameDiTool", th3.getMessage());
        }
    }
}
