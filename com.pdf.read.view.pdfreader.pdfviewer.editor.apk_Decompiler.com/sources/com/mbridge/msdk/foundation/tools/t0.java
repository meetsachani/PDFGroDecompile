package com.mbridge.msdk.foundation.tools;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Base64;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.WindowManager;
import android.webkit.WebView;
import android.widget.ImageView;
import com.ironsource.dc;
import com.ironsource.x4;
import com.ironsource.z8;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.db.f;
import com.mbridge.msdk.foundation.db.g;
import com.mbridge.msdk.foundation.db.i;
import com.mbridge.msdk.foundation.download.MBDownloadConfig;
import com.mbridge.msdk.foundation.download.MBDownloadManager;
import com.mbridge.msdk.foundation.download.database.IDatabaseOpenHelper;
import com.mbridge.msdk.foundation.download.resource.ResourceConfig;
import com.mbridge.msdk.foundation.download.utils.ILogger;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.net.utils.d;
import com.mbridge.msdk.setting.h;
import java.lang.reflect.InvocationTargetException;
import java.net.URLEncoder;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Pattern;
import oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class t0 extends w {
    private static int a = 1;

    /* renamed from: b  reason: collision with root package name */
    private static volatile Boolean f5648b;
    private static final Pattern c = Pattern.compile("[一-龥]");
    private static Map<String, String> d;
    private static Map<String, String> e;

    public class a implements View.OnClickListener {
        final /* synthetic */ ImageView a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ CampaignEx f5649b;
        final /* synthetic */ com.mbridge.msdk.foundation.feedback.a c;
        final /* synthetic */ int d;

        public a(ImageView imageView, CampaignEx campaignEx, com.mbridge.msdk.foundation.feedback.a aVar, int i) {
            this.a = imageView;
            this.f5649b = campaignEx;
            this.c = aVar;
            this.d = i;
        }

        public void onClick(View view) {
            try {
                t0.a(this.f5649b, this.c, this.d, (String) this.a.getTag());
            } catch (Exception e) {
                o0.b("SameTools", e.getMessage());
            }
        }
    }

    public class b implements IDatabaseOpenHelper {
        public SQLiteDatabase getReadableDatabase() {
            return g.a(com.mbridge.msdk.foundation.controller.c.m().d()).c();
        }

        public SQLiteDatabase getWritableDatabase() {
            return g.a(com.mbridge.msdk.foundation.controller.c.m().d()).d();
        }
    }

    public class c implements ILogger {
        public void log(String str, String str2) {
            o0.a(str, str2);
        }

        public void log(String str, Exception exc) {
            o0.a(str, exc.getMessage());
        }
    }

    public static int a(int i) {
        if ((i > 100 && i < 199) || i == 2) {
            return 1;
        }
        if ((i <= 200 || i >= 299) && i != 4) {
            return (i <= 500 || i >= 599) ? -1 : 5;
        }
        return 2;
    }

    public static int b(Context context) {
        if (context == null) {
            return 0;
        }
        try {
            PackageInfo currentWebViewPackage = WebView.getCurrentWebViewPackage();
            com.mbridge.msdk.setting.g d2 = h.b().d(com.mbridge.msdk.foundation.controller.c.m().b());
            if (d2 == null) {
                d2 = h.b().a();
            }
            if (currentWebViewPackage == null || TextUtils.isEmpty(currentWebViewPackage.versionName) || !currentWebViewPackage.versionName.equals("77.0.3865.92")) {
                return d2.z0();
            }
            return 5;
        } catch (Exception unused) {
            return 0;
        }
    }

    public static int c(Context context) {
        if (context != null) {
            return 0;
        }
        try {
            if (context.getResources().getIdentifier("config_showNavigationBar", "bool", "android") != 0) {
                return context.getResources().getDimensionPixelSize(context.getResources().getIdentifier("navigation_bar_height", "dimen", "android"));
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        return 0;
    }

    public static float d(Context context) {
        if (context == null) {
            return 2.5f;
        }
        try {
            float f = context.getResources().getDisplayMetrics().density;
            if (f == 0.0f) {
                return 2.5f;
            }
            return f;
        } catch (Exception e2) {
            e2.printStackTrace();
            return 2.5f;
        }
    }

    public static DisplayMetrics e(Context context) {
        if (context == null) {
            return null;
        }
        DisplayMetrics displayMetrics = new DisplayMetrics();
        try {
            ((WindowManager) context.getSystemService("window")).getDefaultDisplay().getRealMetrics(displayMetrics);
            return displayMetrics;
        } catch (Throwable th) {
            th.printStackTrace();
            return context.getResources().getDisplayMetrics();
        }
    }

    public static int f(Context context) {
        if (context == null) {
            return 0;
        }
        try {
            return e(context).heightPixels;
        } catch (Exception e2) {
            e2.printStackTrace();
            return 0;
        }
    }

    public static int g(Context context) {
        if (context == null) {
            return 0;
        }
        try {
            return e(context).widthPixels;
        } catch (Exception e2) {
            e2.printStackTrace();
            return 0;
        }
    }

    public static int h(Context context) {
        if (context == null) {
            return 0;
        }
        try {
            return context.getResources().getDisplayMetrics().heightPixels;
        } catch (Exception e2) {
            e2.printStackTrace();
            return 0;
        }
    }

    public static int i(Context context) {
        if (context == null) {
            return 0;
        }
        try {
            return context.getResources().getDisplayMetrics().widthPixels;
        } catch (Exception e2) {
            e2.printStackTrace();
            return 0;
        }
    }

    public static float j(Context context) {
        return (float) context.getResources().getDisplayMetrics().widthPixels;
    }

    public static int k(Context context) {
        try {
            Class<?> cls = Class.forName("com.android.internal.R$dimen");
            return context.getResources().getDimensionPixelSize(Integer.parseInt(cls.getField("status_bar_height").get(cls.newInstance()).toString()));
        } catch (Exception e2) {
            e2.printStackTrace();
            return 0;
        }
    }

    public static boolean l(Context context) {
        try {
            if (((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo() != null) {
                return true;
            }
            return false;
        } catch (Exception e2) {
            e2.printStackTrace();
            return false;
        }
    }

    public static boolean m(Context context) {
        if (context == null) {
            return false;
        }
        try {
            NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
            if (activeNetworkInfo == null || !activeNetworkInfo.isConnected()) {
                return false;
            }
            return true;
        } catch (Exception e2) {
            if (MBridgeConstans.DEBUG) {
                o0.b("SameTools", "isNetworkAvailable", e2);
            }
            return false;
        }
    }

    public static boolean n(Context context) {
        try {
            NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
            if (activeNetworkInfo == null || !z8.f5374b.equals(activeNetworkInfo.getTypeName().toLowerCase(Locale.US))) {
                return false;
            }
            return true;
        } catch (Exception e2) {
            e2.printStackTrace();
            return false;
        }
    }

    public static String a(String str, String str2, String str3) {
        try {
            if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
                if (!TextUtils.isEmpty(str3)) {
                    HashMap hashMap = new HashMap();
                    hashMap.put(str2, str3);
                    return a(str, (Map<String, String>) hashMap);
                }
            }
            return str;
        } catch (Exception e2) {
            o0.b("SameTools", e2.getMessage());
            return str;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0036, code lost:
        return null;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static synchronized java.lang.String d(java.lang.String r3) {
        /*
            java.lang.Class<com.mbridge.msdk.foundation.tools.t0> r0 = com.mbridge.msdk.foundation.tools.t0.class
            monitor-enter(r0)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch:{ all -> 0x0033 }
            r1.<init>()     // Catch:{ all -> 0x0033 }
            com.mbridge.msdk.foundation.controller.c r2 = com.mbridge.msdk.foundation.controller.c.m()     // Catch:{ all -> 0x0033 }
            java.lang.String r2 = r2.b()     // Catch:{ all -> 0x0033 }
            r1.append(r2)     // Catch:{ all -> 0x0033 }
            java.lang.String r2 = "_"
            r1.append(r2)     // Catch:{ all -> 0x0033 }
            r1.append(r3)     // Catch:{ all -> 0x0033 }
            java.lang.String r3 = r1.toString()     // Catch:{ all -> 0x0033 }
            java.util.Map<java.lang.String, java.lang.String> r1 = e     // Catch:{ all -> 0x0033 }
            if (r1 == 0) goto L_0x0035
            boolean r1 = r1.containsKey(r3)     // Catch:{ all -> 0x0033 }
            if (r1 == 0) goto L_0x0035
            java.util.Map<java.lang.String, java.lang.String> r1 = e     // Catch:{ all -> 0x0033 }
            java.lang.Object r3 = r1.get(r3)     // Catch:{ all -> 0x0033 }
            java.lang.String r3 = (java.lang.String) r3     // Catch:{ all -> 0x0033 }
            monitor-exit(r0)
            return r3
        L_0x0033:
            r3 = move-exception
            goto L_0x0038
        L_0x0035:
            monitor-exit(r0)
            r3 = 0
            return r3
        L_0x0038:
            monitor-exit(r0)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.foundation.tools.t0.d(java.lang.String):java.lang.String");
    }

    public static <T extends String> boolean j(T t) {
        return t != null && t.length() > 0;
    }

    public static int f(String str) {
        try {
            return ((Integer) Class.forName("com.tencent.mm.opensdk.openapi.IWXAPI").getMethod("getWXAppSupportAPI", (Class[]) null).invoke(k0.d(str), (Object[]) null)).intValue();
        } catch (Throwable th) {
            o0.b("SameTools", th.getMessage());
            return 0;
        }
    }

    public static Object g(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            return Class.forName("com.tencent.mm.opensdk.openapi.WXAPIFactory").getMethod("createWXAPI", new Class[]{Context.class, String.class}).invoke((Object) null, new Object[]{com.mbridge.msdk.foundation.controller.c.m().d(), str});
        } catch (ClassNotFoundException e2) {
            o0.b("SameTools", e2.getMessage());
            return null;
        } catch (NoSuchMethodException e3) {
            o0.b("SameTools", e3.getMessage());
            return null;
        } catch (IllegalAccessException e4) {
            o0.b("SameTools", e4.getMessage());
            return null;
        } catch (InvocationTargetException e5) {
            o0.b("SameTools", e5.getMessage());
            return null;
        }
    }

    public static boolean h(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            Uri parse = Uri.parse(str);
            if (parse == null) {
                return false;
            }
            String queryParameter = parse.getQueryParameter(MBridgeConstans.DYNAMIC_VIEW_CAN_ANIM);
            if (!TextUtils.isEmpty(queryParameter)) {
                return queryParameter.equals("1");
            }
            return false;
        } catch (Exception e2) {
            o0.b("SameTools", e2.getMessage());
            return false;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:11:0x0020, code lost:
        r0 = -1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:37:?, code lost:
        return false;
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x0037  */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x0039  */
    /* JADX WARNING: Removed duplicated region for block: B:32:? A[ExcHandler: all (unused java.lang.Throwable), SYNTHETIC, Splitter:B:3:0x0008] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static boolean i(java.lang.String r4) {
        /*
            boolean r0 = android.text.TextUtils.isEmpty(r4)
            r1 = 0
            if (r0 == 0) goto L_0x0008
            return r1
        L_0x0008:
            android.net.Uri r4 = android.net.Uri.parse(r4)     // Catch:{ Exception -> 0x0027, all -> 0x0049 }
            if (r4 == 0) goto L_0x003f
            java.lang.String r0 = "dyview"
            java.lang.String r0 = r4.getQueryParameter(r0)     // Catch:{ Exception -> 0x0027, all -> 0x0049 }
            boolean r2 = android.text.TextUtils.isEmpty(r0)     // Catch:{ Exception -> 0x0027, all -> 0x0049 }
            r3 = 1
            if (r2 != 0) goto L_0x002a
            int r0 = java.lang.Integer.parseInt(r0)     // Catch:{ Exception -> 0x0020, all -> 0x0049 }
            goto L_0x0021
        L_0x0020:
            r0 = -1
        L_0x0021:
            int r0 = r0 % 2
            if (r0 != 0) goto L_0x002a
            r0 = r3
            goto L_0x002b
        L_0x0027:
            r4 = move-exception
            r0 = r1
            goto L_0x0040
        L_0x002a:
            r0 = r1
        L_0x002b:
            java.lang.String r2 = "natmp"
            java.lang.String r4 = r4.getQueryParameter(r2)     // Catch:{ Exception -> 0x003b }
            boolean r4 = android.text.TextUtils.isEmpty(r4)     // Catch:{ Exception -> 0x003b }
            if (r4 != 0) goto L_0x0039
            r1 = r3
            goto L_0x003f
        L_0x0039:
            r1 = r0
            goto L_0x003f
        L_0x003b:
            r4 = move-exception
            goto L_0x0040
        L_0x003d:
            r1 = r0
            goto L_0x0049
        L_0x003f:
            return r1
        L_0x0040:
            java.lang.String r2 = "SameTools"
            java.lang.String r4 = r4.getMessage()     // Catch:{ all -> 0x003d }
            com.mbridge.msdk.foundation.tools.o0.b(r2, r4)     // Catch:{ all -> 0x003d }
        L_0x0049:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.foundation.tools.t0.i(java.lang.String):boolean");
    }

    public static boolean j() {
        try {
            if (com.mbridge.msdk.foundation.controller.c.m().d() == null) {
                return false;
            }
            String property = System.getProperty("http.proxyHost");
            String property2 = System.getProperty("http.proxyPort");
            if (property2 == null) {
                property2 = x4.f;
            }
            int parseInt = Integer.parseInt(property2);
            o0.a("address = ", property + "~");
            o0.a("port = ", parseInt + "~");
            if (TextUtils.isEmpty(property) || parseInt == -1) {
                return false;
            }
            return true;
        } catch (Throwable th) {
            o0.b("SameTools", th.getMessage());
            return false;
        }
    }

    public static boolean l(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            Uri parse = Uri.parse(str);
            if (parse == null) {
                return false;
            }
            String queryParameter = parse.getQueryParameter(MBridgeConstans.ENDCARD_URL_IS_PLAYABLE);
            if (!TextUtils.isEmpty(queryParameter)) {
                return queryParameter.equals("0");
            }
            return false;
        } catch (Exception e2) {
            o0.b("SameTools", e2.getMessage());
            return false;
        }
    }

    public static String c(String str) {
        ConcurrentHashMap<String, com.mbridge.msdk.foundation.entity.c> c2;
        List<String> c3;
        if (TextUtils.isEmpty(str) || (c2 = com.mbridge.msdk.foundation.same.buffer.b.c(str)) == null || c2.size() <= 0) {
            return "";
        }
        ArrayList arrayList = new ArrayList();
        for (com.mbridge.msdk.foundation.entity.c next : c2.values()) {
            if (next != null && a(next.e(), next.f()) && (c3 = next.c()) != null && c3.size() > 0) {
                arrayList.addAll(c3);
            }
        }
        if (arrayList.size() <= 0) {
            return "";
        }
        HashSet hashSet = new HashSet(arrayList);
        arrayList.clear();
        arrayList.addAll(hashSet);
        return arrayList.toString();
    }

    public static BitmapDrawable n(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            byte[] decode = Base64.decode(str, 0);
            Bitmap decodeByteArray = BitmapFactory.decodeByteArray(decode, 0, decode.length);
            if (decodeByteArray != null) {
                BitmapDrawable bitmapDrawable = new BitmapDrawable(decodeByteArray);
                Shader.TileMode tileMode = Shader.TileMode.REPEAT;
                bitmapDrawable.setTileModeXY(tileMode, tileMode);
                return bitmapDrawable;
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return null;
    }

    public static int b(String str) {
        if (TextUtils.isEmpty(str)) {
            return -1;
        }
        try {
            Uri parse = Uri.parse(str);
            if (parse == null) {
                return -1;
            }
            String queryParameter = parse.getQueryParameter(MBridgeConstans.DYNAMIC_VIEW_KEY_DY_VIEW);
            if (TextUtils.isEmpty(queryParameter)) {
                queryParameter = parse.getQueryParameter("view");
            }
            if (TextUtils.isEmpty(queryParameter)) {
                return -1;
            }
            try {
                return Integer.parseInt(queryParameter);
            } catch (Exception unused) {
                return -1;
            }
        } catch (Exception e2) {
            o0.b("SameTools", e2.getMessage());
            return -1;
        }
    }

    public static String d() {
        String str;
        try {
            str = UUID.randomUUID().toString() + System.currentTimeMillis();
        } catch (Throwable th) {
            th.printStackTrace();
            str = "";
        }
        if (!y0.a(str)) {
            return str;
        }
        return System.currentTimeMillis() + "";
    }

    public static double m(String str) {
        try {
            if (!TextUtils.isEmpty(str)) {
                return Double.parseDouble(str);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        return 0.0d;
    }

    public static String a(String str, Map<String, String> map) {
        try {
            if (TextUtils.isEmpty(str)) {
                return str;
            }
            if (map == null) {
                return str;
            }
            StringBuilder sb = new StringBuilder(str);
            for (Map.Entry next : map.entrySet()) {
                if (next != null && !TextUtils.isEmpty((CharSequence) next.getKey())) {
                    if (!TextUtils.isEmpty((CharSequence) next.getValue())) {
                        String str2 = (String) next.getValue();
                        if (str.contains((CharSequence) next.getKey())) {
                            if (str2.equals("0")) {
                                sb = new StringBuilder(str.replaceAll("(" + ((String) next.getKey()) + "[^&]*)", ""));
                            } else {
                                sb = new StringBuilder(str.replaceAll("(" + ((String) next.getKey()) + "[^&]*)", ((String) next.getKey()) + ((String) next.getValue())));
                            }
                        } else if (!str2.equals("0")) {
                            sb.append(((String) next.getKey()) + ((String) next.getValue()));
                        }
                    }
                }
            }
            return sb.toString();
        } catch (Exception e2) {
            o0.b("SameTools", e2.getMessage());
            return str;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:66:0x012f, code lost:
        return r1;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final synchronized java.lang.String e(java.lang.String r9) {
        /*
            java.lang.Class<com.mbridge.msdk.foundation.tools.t0> r0 = com.mbridge.msdk.foundation.tools.t0.class
            monitor-enter(r0)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x0046 }
            r1.<init>()     // Catch:{ Exception -> 0x0046 }
            com.mbridge.msdk.foundation.controller.c r2 = com.mbridge.msdk.foundation.controller.c.m()     // Catch:{ Exception -> 0x0046 }
            java.lang.String r2 = r2.b()     // Catch:{ Exception -> 0x0046 }
            r1.append(r2)     // Catch:{ Exception -> 0x0046 }
            java.lang.String r2 = "_"
            r1.append(r2)     // Catch:{ Exception -> 0x0046 }
            r1.append(r9)     // Catch:{ Exception -> 0x0046 }
            java.lang.String r9 = r1.toString()     // Catch:{ Exception -> 0x0046 }
            com.mbridge.msdk.setting.h r1 = com.mbridge.msdk.setting.h.b()     // Catch:{ Exception -> 0x0046 }
            com.mbridge.msdk.foundation.controller.c r2 = com.mbridge.msdk.foundation.controller.c.m()     // Catch:{ Exception -> 0x0046 }
            java.lang.String r2 = r2.b()     // Catch:{ Exception -> 0x0046 }
            com.mbridge.msdk.setting.g r1 = r1.d(r2)     // Catch:{ Exception -> 0x0046 }
            r2 = 0
            if (r1 == 0) goto L_0x0049
            boolean r3 = r1.A0()     // Catch:{ Exception -> 0x0046 }
            boolean r4 = r1.H0()     // Catch:{ Exception -> 0x0046 }
            int r1 = r1.b0()     // Catch:{ Exception -> 0x0046 }
            int r1 = java.lang.Math.max(r2, r1)     // Catch:{ Exception -> 0x0046 }
            goto L_0x004c
        L_0x0043:
            r9 = move-exception
            goto L_0x0145
        L_0x0046:
            r9 = move-exception
            goto L_0x0138
        L_0x0049:
            r3 = 1
            r1 = 3
            r4 = r2
        L_0x004c:
            if (r4 == 0) goto L_0x0134
            if (r1 != 0) goto L_0x0052
            goto L_0x0134
        L_0x0052:
            if (r3 == 0) goto L_0x0068
            java.util.Map<java.lang.String, java.lang.String> r4 = d     // Catch:{ Exception -> 0x0046 }
            if (r4 == 0) goto L_0x0068
            boolean r4 = r4.containsKey(r9)     // Catch:{ Exception -> 0x0046 }
            if (r4 == 0) goto L_0x0068
            java.util.Map<java.lang.String, java.lang.String> r1 = d     // Catch:{ Exception -> 0x0046 }
            java.lang.Object r9 = r1.get(r9)     // Catch:{ Exception -> 0x0046 }
            java.lang.String r9 = (java.lang.String) r9     // Catch:{ Exception -> 0x0046 }
            monitor-exit(r0)
            return r9
        L_0x0068:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x0046 }
            java.lang.String r5 = ""
            r4.<init>(r5)     // Catch:{ Exception -> 0x0046 }
            java.lang.Exception r5 = new java.lang.Exception     // Catch:{ Exception -> 0x0046 }
            r5.<init>()     // Catch:{ Exception -> 0x0046 }
            java.lang.StackTraceElement[] r5 = r5.getStackTrace()     // Catch:{ Exception -> 0x0046 }
            if (r5 == 0) goto L_0x0141
            int r6 = r5.length     // Catch:{ Exception -> 0x0046 }
            if (r6 <= 0) goto L_0x0141
            java.util.List r5 = a((java.lang.StackTraceElement[]) r5)     // Catch:{ Exception -> 0x0046 }
            java.util.Collections.reverse(r5)     // Catch:{ Exception -> 0x0046 }
            java.util.Iterator r5 = r5.iterator()     // Catch:{ Exception -> 0x0046 }
            java.util.ArrayList r6 = new java.util.ArrayList     // Catch:{ Exception -> 0x0046 }
            r6.<init>()     // Catch:{ Exception -> 0x0046 }
        L_0x008d:
            boolean r7 = r5.hasNext()     // Catch:{ Exception -> 0x0046 }
            if (r7 == 0) goto L_0x00cb
            java.lang.Object r7 = r5.next()     // Catch:{ Exception -> 0x0046 }
            java.lang.String r7 = (java.lang.String) r7     // Catch:{ Exception -> 0x0046 }
            java.lang.String r8 = "com.android"
            boolean r8 = r7.startsWith(r8)     // Catch:{ Exception -> 0x0046 }
            if (r8 != 0) goto L_0x008d
            java.lang.String r8 = "android.os"
            boolean r8 = r7.startsWith(r8)     // Catch:{ Exception -> 0x0046 }
            if (r8 != 0) goto L_0x008d
            java.lang.String r8 = "android.app"
            boolean r8 = r7.startsWith(r8)     // Catch:{ Exception -> 0x0046 }
            if (r8 != 0) goto L_0x008d
            java.lang.String r8 = "java.lang.reflect.Method"
            boolean r8 = r7.startsWith(r8)     // Catch:{ Exception -> 0x0046 }
            if (r8 != 0) goto L_0x008d
            java.lang.String r8 = "android.view"
            boolean r8 = r7.startsWith(r8)     // Catch:{ Exception -> 0x0046 }
            if (r8 != 0) goto L_0x008d
            boolean r8 = r6.contains(r7)     // Catch:{ Exception -> 0x0046 }
            if (r8 != 0) goto L_0x008d
            r6.add(r7)     // Catch:{ Exception -> 0x0046 }
            goto L_0x008d
        L_0x00cb:
            int r5 = r6.size()     // Catch:{ Exception -> 0x0046 }
            int r1 = java.lang.Math.min(r5, r1)     // Catch:{ Exception -> 0x0046 }
            if (r1 <= 0) goto L_0x00ec
        L_0x00d5:
            if (r2 >= r1) goto L_0x00ec
            java.lang.Object r5 = r6.get(r2)     // Catch:{ Exception -> 0x0046 }
            java.lang.String r5 = (java.lang.String) r5     // Catch:{ Exception -> 0x0046 }
            r4.append(r5)     // Catch:{ Exception -> 0x0046 }
            int r5 = r1 + -1
            if (r2 >= r5) goto L_0x00e9
            java.lang.String r5 = "|"
            r4.append(r5)     // Catch:{ Exception -> 0x0046 }
        L_0x00e9:
            int r2 = r2 + 1
            goto L_0x00d5
        L_0x00ec:
            java.lang.String r1 = r4.toString()     // Catch:{ Exception -> 0x0046 }
            boolean r1 = android.text.TextUtils.isEmpty(r1)     // Catch:{ Exception -> 0x0046 }
            if (r1 != 0) goto L_0x0105
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch:{ Exception -> 0x0046 }
            r1.<init>()     // Catch:{ Exception -> 0x0046 }
            java.lang.String r2 = "1"
            java.lang.String r4 = r4.toString()     // Catch:{ Exception -> 0x0046 }
            r1.put(r2, r4)     // Catch:{ Exception -> 0x0046 }
            goto L_0x0106
        L_0x0105:
            r1 = 0
        L_0x0106:
            if (r1 == 0) goto L_0x0130
            int r2 = r1.length()     // Catch:{ Exception -> 0x0046 }
            if (r2 <= 0) goto L_0x0130
            java.lang.String r1 = r1.toString()     // Catch:{ Exception -> 0x0046 }
            java.lang.String r1 = com.mbridge.msdk.foundation.tools.a.b(r1)     // Catch:{ Exception -> 0x0046 }
            if (r3 == 0) goto L_0x012e
            boolean r2 = android.text.TextUtils.isEmpty(r1)     // Catch:{ Exception -> 0x0046 }
            if (r2 != 0) goto L_0x012e
            java.util.Map<java.lang.String, java.lang.String> r2 = d     // Catch:{ Exception -> 0x0046 }
            if (r2 != 0) goto L_0x0129
            java.util.HashMap r2 = new java.util.HashMap     // Catch:{ Exception -> 0x0046 }
            r2.<init>()     // Catch:{ Exception -> 0x0046 }
            d = r2     // Catch:{ Exception -> 0x0046 }
        L_0x0129:
            java.util.Map<java.lang.String, java.lang.String> r2 = d     // Catch:{ Exception -> 0x0046 }
            r2.put(r9, r1)     // Catch:{ Exception -> 0x0046 }
        L_0x012e:
            monitor-exit(r0)
            return r1
        L_0x0130:
            java.lang.String r9 = ""
            monitor-exit(r0)
            return r9
        L_0x0134:
            java.lang.String r9 = ""
            monitor-exit(r0)
            return r9
        L_0x0138:
            java.lang.String r9 = r9.getMessage()     // Catch:{ all -> 0x0043 }
            java.lang.String r1 = "SameTools"
            com.mbridge.msdk.foundation.tools.o0.b(r1, r9)     // Catch:{ all -> 0x0043 }
        L_0x0141:
            java.lang.String r9 = ""
            monitor-exit(r0)
            return r9
        L_0x0145:
            monitor-exit(r0)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.foundation.tools.t0.e(java.lang.String):java.lang.String");
    }

    public static <T extends String> boolean k(T t) {
        return t == null || t.length() == 0;
    }

    public static void f() {
        try {
            HandlerThread handlerThread = new HandlerThread("mb_db_thread");
            handlerThread.start();
            Handler handler = new Handler(handlerThread.getLooper());
            MBDownloadConfig.Builder builder = new MBDownloadConfig.Builder();
            builder.setDatabaseHandler(handler);
            builder.setDatabaseOpenHelper(new b());
            builder.setLogger(new c());
            MBDownloadManager.getInstance().initialize(com.mbridge.msdk.foundation.controller.c.m().d(), builder.build(), new ResourceConfig.Builder().setMaxStorageSpace(100).setMaxStorageTime(259200000).build());
        } catch (Throwable th) {
            o0.b("SameTools", th.getMessage());
        }
    }

    public static boolean h() {
        return Looper.getMainLooper().getThread() == Thread.currentThread();
    }

    public static synchronized int d(Context context, String str) {
        int i;
        synchronized (t0.class) {
            if (context != null) {
                if (!TextUtils.isEmpty(str)) {
                    try {
                        i = a(str, context);
                    } catch (Exception unused) {
                        i = 3;
                    }
                }
            }
            i = context == null ? 5 : TextUtils.isEmpty(str) ? 2 : 4;
        }
        return i;
    }

    public static boolean g() {
        if (TextUtils.isEmpty(com.mbridge.msdk.foundation.controller.c.m().i())) {
            return false;
        }
        try {
            Class.forName("com.tencent.mm.opensdk.openapi.WXAPIFactory");
            Class.forName("com.tencent.mm.opensdk.modelbiz.WXLaunchMiniProgram");
            return true;
        } catch (ClassNotFoundException e2) {
            o0.b("SameTools", e2.getMessage());
            return false;
        }
    }

    public static boolean i() {
        try {
            ConnectivityManager a2 = f0.a();
            if (a2 == null) {
                return false;
            }
            NetworkInfo networkInfo = a2.getNetworkInfo(17);
            if (networkInfo == null) {
                return false;
            }
            return networkInfo.isConnected();
        } catch (Exception e2) {
            o0.b("SameTools", e2.getMessage());
            return false;
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:19:0x0041 A[Catch:{ Exception -> 0x001b }, LOOP:0: B:18:0x003f->B:19:0x0041, LOOP_END] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.lang.String b(int r4) {
        /*
            com.mbridge.msdk.setting.h r0 = com.mbridge.msdk.setting.h.b()     // Catch:{ Exception -> 0x001b }
            com.mbridge.msdk.foundation.controller.c r1 = com.mbridge.msdk.foundation.controller.c.m()     // Catch:{ Exception -> 0x001b }
            java.lang.String r1 = r1.b()     // Catch:{ Exception -> 0x001b }
            com.mbridge.msdk.setting.g r0 = r0.d(r1)     // Catch:{ Exception -> 0x001b }
            if (r0 != 0) goto L_0x001d
            com.mbridge.msdk.setting.h r0 = com.mbridge.msdk.setting.h.b()     // Catch:{ Exception -> 0x001b }
            com.mbridge.msdk.setting.g r0 = r0.a()     // Catch:{ Exception -> 0x001b }
            goto L_0x001d
        L_0x001b:
            r4 = move-exception
            goto L_0x0054
        L_0x001d:
            org.json.JSONArray r1 = new org.json.JSONArray     // Catch:{ Exception -> 0x001b }
            r1.<init>()     // Catch:{ Exception -> 0x001b }
            if (r0 == 0) goto L_0x0049
            int r0 = r0.m()     // Catch:{ Exception -> 0x001b }
            r2 = 1
            if (r0 != r2) goto L_0x0049
            com.mbridge.msdk.foundation.db.middle.a r0 = com.mbridge.msdk.foundation.db.middle.a.b()     // Catch:{ Exception -> 0x001b }
            java.lang.String[] r0 = r0.a()     // Catch:{ Exception -> 0x001b }
            if (r0 == 0) goto L_0x0049
            int r2 = r0.length     // Catch:{ Exception -> 0x001b }
            if (r2 <= r4) goto L_0x003e
            if (r4 != 0) goto L_0x003b
            goto L_0x003e
        L_0x003b:
            int r4 = r2 - r4
            goto L_0x003f
        L_0x003e:
            r4 = 0
        L_0x003f:
            if (r4 >= r2) goto L_0x0049
            r3 = r0[r4]     // Catch:{ Exception -> 0x001b }
            r1.put(r3)     // Catch:{ Exception -> 0x001b }
            int r4 = r4 + 1
            goto L_0x003f
        L_0x0049:
            int r4 = r1.length()     // Catch:{ Exception -> 0x001b }
            if (r4 <= 0) goto L_0x0057
            java.lang.String r4 = a((org.json.JSONArray) r1)     // Catch:{ Exception -> 0x001b }
            goto L_0x0059
        L_0x0054:
            r4.printStackTrace()
        L_0x0057:
            java.lang.String r4 = ""
        L_0x0059:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.foundation.tools.t0.b(int):java.lang.String");
    }

    public static String a(String str) {
        try {
            if (y0.b(str)) {
                return URLEncoder.encode(str, dc.N);
            }
            return "";
        } catch (Throwable th) {
            o0.b("SameTools", th.getMessage(), th);
            return "";
        }
    }

    public static final String c() {
        return MIMManager.b().d();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0015, code lost:
        return false;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static synchronized boolean c(android.content.Context r2, java.lang.String r3) {
        /*
            java.lang.Class<com.mbridge.msdk.foundation.tools.t0> r0 = com.mbridge.msdk.foundation.tools.t0.class
            monitor-enter(r0)
            if (r2 == 0) goto L_0x0014
            boolean r1 = android.text.TextUtils.isEmpty(r3)     // Catch:{ all -> 0x0011 }
            if (r1 != 0) goto L_0x0014
            boolean r2 = a((java.lang.String) r3, (android.content.Context) r2)     // Catch:{ all -> 0x0011 }
            monitor-exit(r0)
            return r2
        L_0x0011:
            r2 = move-exception
            monitor-exit(r0)
            throw r2
        L_0x0014:
            monitor-exit(r0)
            r2 = 0
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.foundation.tools.t0.c(android.content.Context, java.lang.String):boolean");
    }

    public static void a(ImageView imageView) {
        if (imageView != null) {
            try {
                imageView.setImageResource(0);
                imageView.setImageDrawable((Drawable) null);
                imageView.setImageURI((Uri) null);
                imageView.setImageBitmap((Bitmap) null);
            } catch (Throwable th) {
                if (MBridgeConstans.DEBUG) {
                    th.printStackTrace();
                }
            }
        }
    }

    public static JSONArray b(Context context, String str) {
        JSONArray jSONArray = new JSONArray();
        try {
            com.mbridge.msdk.setting.g d2 = h.b().d(com.mbridge.msdk.foundation.controller.c.m().b());
            if (d2 == null) {
                d2 = h.b().a();
            }
            if (d2 != null && d2.m() == 1) {
                o0.c("SameTools", "fqci cfc:" + d2.m());
                String[] a2 = com.mbridge.msdk.foundation.db.middle.a.b().a();
                if (a2 != null) {
                    for (String put : a2) {
                        o0.c("SameTools", "cfc campaignIds:" + a2);
                        jSONArray.put(put);
                    }
                }
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        return jSONArray;
    }

    public static boolean c(CampaignEx campaignEx) {
        if (campaignEx != null) {
            try {
                return campaignEx.getRetarget_offer() == 1;
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
        return false;
    }

    public static int c(String str, String str2) {
        return a(str, str2, 0);
    }

    public static final void a(int i, ImageView imageView, CampaignEx campaignEx, Context context, boolean z, com.mbridge.msdk.foundation.feedback.a aVar) {
        if (imageView != null && campaignEx != null) {
            o0.a("configPrivacyButton", "configPrivacyButton");
            boolean z2 = campaignEx.getPrivacyButtonTemplateVisibility() == 0;
            o0.a("configPrivacyButton", "privacyButtonVisibilityGone: " + z2 + " isIgnoreCampaignPrivacyConfig: " + z);
            if (!z && z2) {
                try {
                    imageView.setVisibility(8);
                } catch (Exception e2) {
                    o0.b("SameTools", e2.getMessage());
                }
            } else if (TextUtils.isEmpty(a(campaignEx))) {
                try {
                    imageView.setVisibility(8);
                } catch (Exception e3) {
                    o0.b("SameTools", e3.getMessage());
                }
            } else {
                try {
                    imageView.setVisibility(0);
                } catch (Exception e4) {
                    o0.b("SameTools", e4.getMessage());
                }
                imageView.setOnClickListener(new a(imageView, campaignEx, aVar, i));
            }
        }
    }

    public static int b() {
        int i = a;
        a = i + 1;
        return i;
    }

    public static boolean b(CampaignEx campaignEx) {
        if (campaignEx != null) {
            return !TextUtils.isEmpty(campaignEx.getDeepLinkURL());
        }
        return false;
    }

    public static boolean b(String str, Context context) {
        try {
            if (context.getPackageManager().checkPermission(str, context.getPackageName()) == 0) {
                return true;
            }
            return false;
        } catch (Exception unused) {
            return false;
        }
    }

    public static List<String> b(JSONArray jSONArray) {
        if (jSONArray == null) {
            return null;
        }
        try {
            if (jSONArray.length() <= 0) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < jSONArray.length(); i++) {
                String optString = jSONArray.optString(i);
                if (y0.b(optString)) {
                    arrayList.add(optString);
                }
            }
            return arrayList;
        } catch (Throwable th) {
            o0.b("SameTools", th.getMessage(), th);
            return null;
        }
    }

    public static String a(CampaignEx campaignEx) {
        com.mbridge.msdk.setting.g d2;
        CampaignEx.a adchoice;
        String str = "";
        if (campaignEx != null) {
            try {
                str = campaignEx.getPrivacyUrl();
            } catch (Exception e2) {
                o0.b("SameTools", e2.getMessage());
                return str;
            }
        }
        if (!(!TextUtils.isEmpty(str) || campaignEx == null || (adchoice = campaignEx.getAdchoice()) == null)) {
            str = adchoice.c();
        }
        if (TextUtils.isEmpty(str) && (d2 = h.b().d(com.mbridge.msdk.foundation.controller.c.m().b())) != null) {
            str = d2.c();
        }
        if (TextUtils.isEmpty(str)) {
            return d.h().g;
        }
        return str;
    }

    public static int e() {
        try {
            return ((Integer) Class.forName("com.tencent.mm.opensdk.constants.Build").getField("SDK_INT").get((Object) null)).intValue();
        } catch (Throwable th) {
            o0.b("SameTools", th.getMessage());
            return 0;
        }
    }

    public static synchronized void b(String str, String str2) {
        synchronized (t0.class) {
            try {
                if (e == null) {
                    e = new HashMap();
                }
                e.put(com.mbridge.msdk.foundation.controller.c.m().b() + "_" + str, str2);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static int b(Context context, float f) {
        float f2 = 2.5f;
        if (context != null) {
            try {
                float f3 = context.getResources().getDisplayMetrics().density;
                if (f3 != 0.0f) {
                    f2 = f3;
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
        return (int) ((f / f2) + 0.5f);
    }

    public static void a(CampaignEx campaignEx, com.mbridge.msdk.foundation.feedback.a aVar, int i, String str) {
        if (campaignEx != null) {
            try {
                String str2 = campaignEx.getCampaignUnitId() + "_" + i;
                com.mbridge.msdk.foundation.feedback.b.b().d(str2);
                com.mbridge.msdk.foundation.feedback.b.b().a(str2, campaignEx);
                com.mbridge.msdk.foundation.feedback.b.b().a(str2, aVar);
                com.mbridge.msdk.foundation.feedback.b.b().a(str2, i);
                com.mbridge.msdk.foundation.feedback.b.b().a(str2, str);
                com.mbridge.msdk.foundation.feedback.b.b().b(str2).p();
            } catch (Throwable th) {
                o0.b("SameTools", "feedback error", th);
            }
        }
    }

    public static String b(String str, String str2, String str3) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                JSONObject jSONObject2 = jSONObject.getJSONObject("device");
                if (jSONObject2 == null) {
                    return str;
                }
                if (jSONObject2.has(str2)) {
                    if (str3.equals("0")) {
                        jSONObject2.remove(str2);
                    } else {
                        jSONObject2.put(str2, str3);
                    }
                } else if (str3.equals("0")) {
                    return str;
                } else {
                    jSONObject2.put(str2, str3);
                }
                return jSONObject.toString();
            } catch (Exception e2) {
                o0.b("SameTools", e2.getMessage());
            }
        }
        return str;
    }

    public static int a(Context context, float f) {
        Resources resources;
        if (context == null || (resources = context.getResources()) == null) {
            return 0;
        }
        return (int) ((f * resources.getDisplayMetrics().density) + 0.5f);
    }

    public static double a(Double d2) {
        try {
            String format = new DecimalFormat("0.00", DecimalFormatSymbols.getInstance(Locale.US)).format(d2);
            if (y0.b(format)) {
                return Double.parseDouble(format);
            }
            return 0.0d;
        } catch (Exception e2) {
            e2.printStackTrace();
            return 0.0d;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:15:0x001f, code lost:
        if (r2 != null) goto L_0x002a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x0028, code lost:
        if (r2 != null) goto L_0x002a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:?, code lost:
        r2.close();
     */
    /* JADX WARNING: Removed duplicated region for block: B:17:0x0024 A[SYNTHETIC, Splitter:B:17:0x0024] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static long a(java.io.File r4) throws java.lang.Exception {
        /*
            r0 = 0
            r2 = 0
            boolean r3 = r4.exists()     // Catch:{ Exception -> 0x0028, all -> 0x001a }
            if (r3 == 0) goto L_0x001c
            java.io.FileInputStream r3 = new java.io.FileInputStream     // Catch:{ Exception -> 0x0028, all -> 0x001a }
            r3.<init>(r4)     // Catch:{ Exception -> 0x0028, all -> 0x001a }
            int r4 = r3.available()     // Catch:{ Exception -> 0x0018, all -> 0x0015 }
            long r0 = (long) r4
            r2 = r3
            goto L_0x001f
        L_0x0015:
            r4 = move-exception
            r2 = r3
            goto L_0x0022
        L_0x0018:
            r2 = r3
            goto L_0x0028
        L_0x001a:
            r4 = move-exception
            goto L_0x0022
        L_0x001c:
            r4.createNewFile()     // Catch:{ Exception -> 0x0028, all -> 0x001a }
        L_0x001f:
            if (r2 == 0) goto L_0x002d
            goto L_0x002a
        L_0x0022:
            if (r2 == 0) goto L_0x0027
            r2.close()     // Catch:{ Exception -> 0x0027 }
        L_0x0027:
            throw r4
        L_0x0028:
            if (r2 == 0) goto L_0x002d
        L_0x002a:
            r2.close()     // Catch:{ Exception -> 0x002d }
        L_0x002d:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.foundation.tools.t0.a(java.io.File):long");
    }

    public static String a(JSONArray jSONArray) {
        if (jSONArray == null) {
            return "";
        }
        com.mbridge.msdk.setting.g d2 = h.b().d(com.mbridge.msdk.foundation.controller.c.m().b());
        if (d2 == null) {
            d2 = h.b().a();
        }
        int W = d2.W();
        if (jSONArray.length() <= W) {
            return jSONArray.toString();
        }
        JSONArray jSONArray2 = new JSONArray();
        for (int i = 0; i < W; i++) {
            try {
                jSONArray2.put(jSONArray.get(i));
            } catch (JSONException e2) {
                e2.printStackTrace();
            }
        }
        return jSONArray2.toString();
    }

    public static String a(Context context, String str) {
        String str2 = "";
        try {
            JSONArray b2 = b(context, str);
            if (b2.length() > 0) {
                str2 = a(b2);
            }
            o0.c("SameTools", "get excludes:" + str2);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        return str2;
    }

    private static boolean a(long j, long j2) {
        long currentTimeMillis = System.currentTimeMillis();
        if (j > 0) {
            return (j * 1000) + j2 >= currentTimeMillis;
        }
        com.mbridge.msdk.setting.g DxDJysLV5r = C5436HISPj7KHQ7.DxDJysLV5r(h.b());
        if (DxDJysLV5r == null) {
            DxDJysLV5r = h.b().a();
        }
        if ((DxDJysLV5r.a0() * 1000) + j2 >= currentTimeMillis) {
            return true;
        }
        return false;
    }

    public static final int a() {
        if (f5648b == null) {
            try {
                f5648b = MIMManager.b().e();
            } catch (Exception e2) {
                o0.b("SameTools", e2.getMessage());
            }
        }
        if (f5648b != null) {
            return f5648b.booleanValue() ? 1 : 0;
        }
        return -1;
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(7:2|3|4|5|7|8|9) */
    /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0012 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static synchronized java.lang.String a(android.content.Context r2, java.lang.String r3, java.lang.String r4) {
        /*
            java.lang.Class<com.mbridge.msdk.foundation.tools.t0> r0 = com.mbridge.msdk.foundation.tools.t0.class
            monitor-enter(r0)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch:{ all -> 0x0010 }
            r1.<init>(r4)     // Catch:{ all -> 0x0010 }
            java.lang.String r2 = a((java.lang.String) r4, (android.content.Context) r2, (java.lang.String) r3)     // Catch:{ Exception -> 0x0012 }
            r1.append(r2)     // Catch:{ Exception -> 0x0012 }
            goto L_0x0012
        L_0x0010:
            r2 = move-exception
            goto L_0x0018
        L_0x0012:
            java.lang.String r2 = r1.toString()     // Catch:{ all -> 0x0010 }
            monitor-exit(r0)
            return r2
        L_0x0018:
            monitor-exit(r0)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.foundation.tools.t0.a(android.content.Context, java.lang.String, java.lang.String):java.lang.String");
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(2:11|12) */
    /* JADX WARNING: Code restructure failed: missing block: B:12:?, code lost:
        r2 = new java.lang.StringBuilder("&rtins_type=");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:?, code lost:
        r2.append(0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x0047, code lost:
        throw r2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:8:0x001b, code lost:
        r2 = move-exception;
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:11:0x0025 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static synchronized java.lang.String a(java.lang.String r2, android.content.Context r3, java.lang.String r4) {
        /*
            java.lang.Class<com.mbridge.msdk.foundation.tools.t0> r0 = com.mbridge.msdk.foundation.tools.t0.class
            monitor-enter(r0)
            android.net.Uri r2 = android.net.Uri.parse(r2)     // Catch:{ Exception -> 0x0025 }
            java.util.Set r2 = r2.getQueryParameterNames()     // Catch:{ Exception -> 0x0025 }
            if (r2 == 0) goto L_0x001d
            int r2 = r2.size()     // Catch:{ Exception -> 0x0025 }
            if (r2 <= 0) goto L_0x001d
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x0025 }
            java.lang.String r1 = "&rtins_type="
            r2.<init>(r1)     // Catch:{ Exception -> 0x0025 }
            goto L_0x002c
        L_0x001b:
            r2 = move-exception
            goto L_0x0046
        L_0x001d:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x0025 }
            java.lang.String r1 = "?rtins_type="
            r2.<init>(r1)     // Catch:{ Exception -> 0x0025 }
            goto L_0x002c
        L_0x0025:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ all -> 0x001b }
            java.lang.String r1 = "&rtins_type="
            r2.<init>(r1)     // Catch:{ all -> 0x001b }
        L_0x002c:
            boolean r3 = a((java.lang.String) r4, (android.content.Context) r3)     // Catch:{ Exception -> 0x003c }
            if (r3 == 0) goto L_0x0037
            r3 = 1
            r2.append(r3)     // Catch:{ Exception -> 0x003c }
            goto L_0x0040
        L_0x0037:
            r3 = 2
            r2.append(r3)     // Catch:{ Exception -> 0x003c }
            goto L_0x0040
        L_0x003c:
            r3 = 0
            r2.append(r3)     // Catch:{ all -> 0x001b }
        L_0x0040:
            java.lang.String r2 = r2.toString()     // Catch:{ all -> 0x001b }
            monitor-exit(r0)
            return r2
        L_0x0046:
            monitor-exit(r0)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.foundation.tools.t0.a(java.lang.String, android.content.Context, java.lang.String):java.lang.String");
    }

    public static boolean a(String str, Context context) {
        if (context != null && !TextUtils.isEmpty(str)) {
            try {
                PackageManager packageManager = context.getPackageManager();
                if (!(packageManager == null || packageManager.getPackageInfo(str, 1) == null)) {
                    return true;
                }
            } catch (Throwable th) {
                if (MBridgeConstans.DEBUG) {
                    o0.a("SameTools", th.getMessage());
                }
            }
        }
        return false;
    }

    public static List<String> a(StackTraceElement[] stackTraceElementArr) {
        ArrayList arrayList = new ArrayList();
        if (stackTraceElementArr != null && stackTraceElementArr.length > 0) {
            for (StackTraceElement className : stackTraceElementArr) {
                arrayList.add(className.getClassName());
            }
        }
        return arrayList;
    }

    public static ImageView a(ImageView imageView, BitmapDrawable bitmapDrawable, DisplayMetrics displayMetrics) {
        try {
            bitmapDrawable.setTargetDensity(displayMetrics);
            imageView.setBackground(bitmapDrawable);
            imageView.setClickable(false);
            imageView.setFocusable(false);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        return imageView;
    }

    public static void a(View view) {
        if (view != null) {
            try {
                view.setSystemUiVisibility(4102);
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    public static void a(String str, CampaignEx campaignEx, int i) {
        try {
            if (!TextUtils.isEmpty(str) && campaignEx != null && com.mbridge.msdk.foundation.controller.c.m().d() != null) {
                i a2 = i.a((f) g.a(com.mbridge.msdk.foundation.controller.c.m().d()));
                com.mbridge.msdk.foundation.entity.f fVar = new com.mbridge.msdk.foundation.entity.f();
                fVar.a(System.currentTimeMillis());
                fVar.b(str);
                fVar.a(campaignEx.getId());
                fVar.a(i);
                a2.a(fVar);
            }
        } catch (Exception e2) {
            if (MBridgeConstans.DEBUG) {
                o0.b("SameTools", e2.getMessage());
            }
        }
    }

    public static boolean a(JSONObject jSONObject) {
        if (jSONObject == null || jSONObject.length() == 0 || jSONObject.optInt("v", -1) != -1) {
            return false;
        }
        return true;
    }

    public static boolean a(String str, String str2) {
        if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str)) {
            try {
                Uri parse = Uri.parse(str2);
                if (parse == null || TextUtils.isEmpty(parse.getQueryParameter(str))) {
                    return false;
                }
                return true;
            } catch (Exception e2) {
                o0.b("SameTools", e2.getMessage());
            } catch (Throwable unused) {
            }
        }
        return false;
    }

    public static int a(Object obj) {
        if (obj != null) {
            try {
                if (obj instanceof String) {
                    return Integer.parseInt((String) obj);
                }
            } catch (Throwable th) {
                o0.b("SameTools", th.getMessage(), th);
            }
        }
        return 0;
    }

    public static int a(String str, String str2, int i) {
        if (TextUtils.isEmpty(str)) {
            return i;
        }
        try {
            Uri parse = Uri.parse(str);
            if (parse != null) {
                String queryParameter = parse.getQueryParameter(str2);
                if (TextUtils.isEmpty(queryParameter)) {
                    return i;
                }
                return (int) Math.round(Double.valueOf(String.valueOf(queryParameter)).doubleValue());
            }
        } catch (Exception e2) {
            o0.b("SameTools", e2.getMessage());
        }
        return i;
    }
}
