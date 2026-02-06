package com.ironsource;

import android.app.Activity;
import android.app.ActivityManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ApplicationInfo;
import android.content.pm.ResolveInfo;
import android.content.res.Resources;
import android.media.AudioManager;
import android.os.Build;
import android.os.Environment;
import android.os.PowerManager;
import android.os.StatFs;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.WindowManager;
import android.webkit.WebSettings;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import com.google.android.gms.appset.AppSet;
import com.google.android.gms.tasks.OnSuccessListener;
import com.ironsource.d9;
import com.ironsource.environment.ContextProvider;
import com.ironsource.environment.IronSourceSharedPreferencesUtilities;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.s9;
import com.ironsource.vf;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.io.File;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.Calendar;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import java.util.UUID;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class ab implements vf, vf.a {
    private static final String A = "browser_user_agent";
    private static final String B = "browser_user_agent_time";
    private static final String C = "IABTCF_gdprApplies";
    private static final String D = "IABTCF_TCString";
    private static final String E = "IABTCF_AddtlConsent";
    private static final String j = "android";
    private static final String k = "com.google.android.gms.permission.AD_ID";
    private static final String l = "com.google.android.gms.ads.identifier.AdvertisingIdClient";
    private static final String m = "com.google.android.gms.appset.AppSet";
    private static final String n = "com.google.android.gms.tasks.OnSuccessListener";
    private static final String o = "getAdvertisingIdInfo";
    private static final String p = "getClient";
    private static final String q = "getAppSetIdInfo";
    private static final String r = "addOnSuccessListener";
    private static final String s = "getId";
    private static final String t = "isLimitAdTrackingEnabled";
    private static final String u = "Mediation_Shared_Preferences";
    private static final String v = "supersonic_shared_preferen";
    private static final String w = "cachedUUID";
    private static final String x = "auid";
    private static final String y = "unityads-installinfo";
    private static final String z = "unityads-idfi";

    /* renamed from: b  reason: collision with root package name */
    private String f4613b = null;
    private String c = null;
    private String d = null;
    private String e = "";
    private boolean f = false;
    /* access modifiers changed from: private */
    public String g = "";
    private volatile String h;
    private volatile String i;

    public class a implements InvocationHandler {
        public a() {
        }

        public Object invoke(Object obj, Method method, Object[] objArr) {
            Object obj2;
            if (objArr != null) {
                try {
                    if (objArr.length > 0 && (obj2 = objArr[0]) != null) {
                        String obj3 = obj2.getClass().getMethod(ab.s, (Class[]) null).invoke(objArr[0], (Object[]) null).toString();
                        if (!TextUtils.isEmpty(obj3)) {
                            String unused = ab.this.g = obj3;
                        }
                    }
                } catch (Exception e) {
                    q9.d().a((Throwable) e);
                }
            }
            return null;
        }
    }

    private String O(Context context) throws ClassNotFoundException, NoSuchMethodException, InvocationTargetException, IllegalAccessException {
        Object Q = Q(context);
        return Q.getClass().getMethod(s, (Class[]) null).invoke(Q, (Object[]) null).toString();
    }

    private void P(Context context) throws ClassNotFoundException, NoSuchMethodException, InvocationTargetException, IllegalAccessException {
        Class<AppSet> cls = AppSet.class;
        Object invoke = cls.getMethod(p, new Class[]{Context.class}).invoke(cls, new Object[]{context});
        Object invoke2 = invoke.getClass().getMethod(q, (Class[]) null).invoke(invoke, (Object[]) null);
        Class<OnSuccessListener> cls2 = OnSuccessListener.class;
        invoke2.getClass().getMethod(r, new Class[]{cls2}).invoke(invoke2, new Object[]{Proxy.newProxyInstance(Thread.currentThread().getContextClassLoader(), new Class[]{cls2}, new a())});
    }

    private Object Q(Context context) throws ClassNotFoundException, NoSuchMethodException, InvocationTargetException, IllegalAccessException {
        Class<AdvertisingIdClient> cls = AdvertisingIdClient.class;
        return cls.getMethod(o, new Class[]{Context.class}).invoke(cls, new Object[]{context});
    }

    private String R(Context context) throws ClassNotFoundException, NoSuchMethodException, InvocationTargetException, IllegalAccessException {
        Object Q = Q(context);
        return String.valueOf(((Boolean) Q.getClass().getMethod("isLimitAdTrackingEnabled", (Class[]) null).invoke(Q, (Object[]) null)).booleanValue());
    }

    @NotNull
    private String S(Context context) {
        try {
            return IronSourceSharedPreferencesUtilities.getStringFromSharedPrefs(context, u, A, "");
        } catch (Exception e2) {
            q9.d().a((Throwable) e2);
            IronLog.INTERNAL.error(e2.toString());
            return "";
        }
    }

    private long T(Context context) {
        try {
            return Long.parseLong(IronSourceSharedPreferencesUtilities.getStringFromSharedPrefs(context, u, B, String.valueOf(-1)));
        } catch (Exception e2) {
            q9.d().a((Throwable) e2);
            IronLog.INTERNAL.error(e2.toString());
            return -1;
        }
    }

    public int A(Context context) {
        int L = L(context);
        int H = H(context);
        return (((L == 0 || L == 2) && H == 2) || ((L == 1 || L == 3) && H == 1)) ? 2 : 1;
    }

    public int B(Context context) {
        try {
            return IronSourceSharedPreferencesUtilities.getIntFromDefaultSharedPrefs(context, C, -1);
        } catch (Exception e2) {
            q9.d().a((Throwable) e2);
            return -1;
        }
    }

    public int C(Context context) {
        if (context != null) {
            return Settings.System.getInt(context.getContentResolver(), "screen_brightness", -1);
        }
        return -1;
    }

    public String D(Context context) {
        try {
            return IronSourceSharedPreferencesUtilities.getStringFromDefaultSharedPrefs(context, D, (String) null);
        } catch (Exception e2) {
            q9.d().a((Throwable) e2);
            return null;
        }
    }

    public boolean E(Context context) {
        return Settings.System.getInt(context.getContentResolver(), "accelerometer_rotation", 0) != 1;
    }

    public String F(Context context) {
        return Locale.getDefault().toString();
    }

    public String G(Context context) {
        if (xa.a.c()) {
            try {
                P(context);
                if (!TextUtils.isEmpty(this.g)) {
                    return this.g;
                }
            } catch (Exception e2) {
                q9.d().a((Throwable) e2);
            }
        }
        return "";
    }

    public int H(Context context) {
        return context.getResources().getConfiguration().orientation;
    }

    public String I(Context context) {
        return context.getResources().getConfiguration().locale.getCountry();
    }

    public boolean J(Context context) {
        Intent registerReceiver = context.registerReceiver((BroadcastReceiver) null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        int i2 = -1;
        if (registerReceiver != null) {
            i2 = registerReceiver.getIntExtra("status", -1);
        }
        return i2 == 2 || i2 == 5;
    }

    public String K(Context context) {
        try {
            return IronSourceSharedPreferencesUtilities.getStringFromDefaultSharedPrefs(context, E, (String) null);
        } catch (Exception e2) {
            q9.d().a((Throwable) e2);
            return null;
        }
    }

    public int L(Context context) {
        return ((WindowManager) context.getSystemService("window")).getDefaultDisplay().getRotation();
    }

    public synchronized String M(Context context) {
        if (!TextUtils.isEmpty(this.f4613b)) {
            return this.f4613b;
        }
        if (IronSourceSharedPreferencesUtilities.getBooleanFromSharedPrefs(context, u, vf.a, true)) {
            String stringFromSharedPrefs = IronSourceSharedPreferencesUtilities.getStringFromSharedPrefs(context, u, w, "");
            if (TextUtils.isEmpty(stringFromSharedPrefs)) {
                String uuid = UUID.randomUUID().toString();
                this.f4613b = uuid;
                IronSourceSharedPreferencesUtilities.saveStringToSharedPrefs(context, u, w, uuid);
            } else {
                this.f4613b = stringFromSharedPrefs;
            }
        }
        return this.f4613b;
    }

    public int N(Context context) {
        if (context instanceof Activity) {
            return ((Activity) context).getRequestedOrientation();
        }
        return -1;
    }

    public int a() {
        return k();
    }

    @Nullable
    public Boolean b(ActivityManager.MemoryInfo memoryInfo) {
        if (memoryInfo == null) {
            return null;
        }
        return Boolean.valueOf(memoryInfo.lowMemory);
    }

    @Nullable
    public Long c(ActivityManager.MemoryInfo memoryInfo) {
        if (memoryInfo == null) {
            return null;
        }
        return Long.valueOf(memoryInfo.availMem);
    }

    public int d() {
        return Resources.getSystem().getDisplayMetrics().widthPixels;
    }

    public File e(Context context) {
        return context.getExternalCacheDir();
    }

    public String f(Context context) {
        if (context == null) {
            return "";
        }
        int N = N(context);
        if (N != 0) {
            if (N != 1) {
                if (N != 11) {
                    if (N != 12) {
                        switch (N) {
                            case 6:
                            case 8:
                                break;
                            case 7:
                            case 9:
                                break;
                            default:
                                return "none";
                        }
                    }
                }
            }
            return d9.h.D;
        }
        return d9.h.C;
    }

    public String g() {
        return Build.MANUFACTURER;
    }

    public float h() {
        return Resources.getSystem().getDisplayMetrics().density;
    }

    @Nullable
    public String i() {
        try {
            return System.getProperty("os.arch");
        } catch (SecurityException e2) {
            IronLog.INTERNAL.error(e2.getMessage());
            return null;
        }
    }

    public long j() {
        return Calendar.getInstance(TimeZone.getDefault()).getTime().getTime();
    }

    public int k() {
        return Resources.getSystem().getDisplayMetrics().heightPixels;
    }

    public int l() {
        return Build.VERSION.SDK_INT;
    }

    public float m(Context context) {
        AudioManager audioManager = (AudioManager) context.getSystemService(MimeTypes.BASE_TYPE_AUDIO);
        try {
            return ((float) audioManager.getStreamVolume(3)) / ((float) audioManager.getStreamMaxVolume(3));
        } catch (Exception e2) {
            q9.d().a((Throwable) e2);
            IronLog.INTERNAL.error(e2.toString());
            return -1.0f;
        }
    }

    public long n() {
        if (c()) {
            return a(Environment.getExternalStorageDirectory());
        }
        return 0;
    }

    public long o() {
        return a(Environment.getDataDirectory());
    }

    public String p() {
        return Build.VERSION.RELEASE;
    }

    public int q() {
        return -(TimeZone.getDefault().getOffset(j()) / 60000);
    }

    @Nullable
    public String r(Context context) {
        try {
            ResolveInfo resolveActivity = context.getPackageManager().resolveActivity(new Intent("android.intent.action.MAIN").addCategory("android.intent.category.HOME"), 65536);
            if (resolveActivity != null) {
                return resolveActivity.activityInfo.packageName;
            }
            return null;
        } catch (Throwable th) {
            q9.d().a(th);
            return null;
        }
    }

    public int s() {
        return d();
    }

    public String t() {
        try {
            return this.e.isEmpty() ? S(ContextProvider.getInstance().getApplicationContext()) : this.e;
        } catch (Exception e2) {
            q9.d().a((Throwable) e2);
            return "";
        }
    }

    public File u(Context context) {
        return context.getExternalFilesDir((String) null);
    }

    public boolean v(Context context) {
        try {
            for (String equalsIgnoreCase : context.getPackageManager().getPackageInfo(context.getPackageName(), 4096).requestedPermissions) {
                if (equalsIgnoreCase.equalsIgnoreCase(k)) {
                    return true;
                }
            }
            return false;
        } catch (Exception e2) {
            q9.d().a((Throwable) e2);
            return false;
        }
    }

    @Nullable
    public String w(Context context) {
        if (!TextUtils.isEmpty(this.d)) {
            return this.d;
        }
        if (context == null) {
            return null;
        }
        String stringFromSharedPrefs = IronSourceSharedPreferencesUtilities.getStringFromSharedPrefs(context, "unityads-installinfo", z, (String) null);
        this.d = stringFromSharedPrefs;
        return stringFromSharedPrefs;
    }

    public File x(Context context) {
        return context.getFilesDir();
    }

    public int y(Context context) {
        try {
            Intent registerReceiver = context.registerReceiver((BroadcastReceiver) null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
            int i2 = 0;
            int intExtra = registerReceiver != null ? registerReceiver.getIntExtra("level", -1) : 0;
            if (registerReceiver != null) {
                i2 = registerReceiver.getIntExtra("scale", -1);
            }
            if (intExtra == -1 || i2 == -1) {
                return -1;
            }
            return (int) ((((float) intExtra) / ((float) i2)) * 100.0f);
        } catch (Exception e2) {
            q9.d().a((Throwable) e2);
            IronLog.INTERNAL.error(e2.toString());
            return -1;
        }
    }

    @Nullable
    public ActivityManager.MemoryInfo z(Context context) {
        if (context == null || !on.U().d().a()) {
            return null;
        }
        ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        if (activityManager == null) {
            return null;
        }
        activityManager.getMemoryInfo(memoryInfo);
        return memoryInfo;
    }

    private long a(File file) {
        StatFs statFs = new StatFs(file.getPath());
        return (statFs.getBlockSizeLong() * statFs.getAvailableBlocksLong()) / 1048576;
    }

    public String b() {
        String id = TimeZone.getDefault().getID();
        return id != null ? id : "";
    }

    public boolean c() {
        try {
            return "mounted".equals(Environment.getExternalStorageState()) && Environment.isExternalStorageRemovable();
        } catch (Exception e2) {
            q9.d().a((Throwable) e2);
            return false;
        }
    }

    public boolean d(Context context) {
        try {
            return Settings.Global.getInt(context.getContentResolver(), "stay_on_while_plugged_in", 0) != 0;
        } catch (Exception e2) {
            q9.d().a((Throwable) e2);
            IronLog.INTERNAL.error(e2.toString());
            return false;
        }
    }

    public String e() {
        return Build.MODEL;
    }

    public boolean f() {
        return b(DownloadCommon.DOWNLOAD_REPORT_SUCCESS);
    }

    public boolean g(Context context) {
        return context.getResources().getConfiguration().getLayoutDirection() == 1;
    }

    public long h(Context context) {
        ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        if (activityManager == null) {
            return -1;
        }
        activityManager.getMemoryInfo(memoryInfo);
        return memoryInfo.totalMem;
    }

    public String i(Context context) {
        return s(context) ? "Tablet" : "Phone";
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0004, code lost:
        r3 = (android.telephony.TelephonyManager) r3.getSystemService("phone");
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.String j(android.content.Context r3) {
        /*
            r2 = this;
            java.lang.String r0 = ""
            if (r3 == 0) goto L_0x0012
            java.lang.String r1 = "phone"
            java.lang.Object r3 = r3.getSystemService(r1)
            android.telephony.TelephonyManager r3 = (android.telephony.TelephonyManager) r3
            if (r3 == 0) goto L_0x0012
            java.lang.String r0 = r3.getNetworkOperatorName()
        L_0x0012:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.ab.j(android.content.Context):java.lang.String");
    }

    public File k(Context context) {
        return context.getCacheDir();
    }

    public int l(Context context) {
        Intent registerReceiver = context.registerReceiver((BroadcastReceiver) null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        if (registerReceiver != null) {
            return registerReceiver.getIntExtra("plugged", -1);
        }
        return -1;
    }

    public String m() {
        return "android";
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0004, code lost:
        r3 = (android.telephony.TelephonyManager) r3.getSystemService("phone");
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.String n(android.content.Context r3) {
        /*
            r2 = this;
            java.lang.String r0 = ""
            if (r3 == 0) goto L_0x0012
            java.lang.String r1 = "phone"
            java.lang.Object r3 = r3.getSystemService(r1)
            android.telephony.TelephonyManager r3 = (android.telephony.TelephonyManager) r3
            if (r3 == 0) goto L_0x0012
            java.lang.String r0 = r3.getNetworkCountryIso()
        L_0x0012:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.ab.n(android.content.Context):java.lang.String");
    }

    public List<ApplicationInfo> o(Context context) {
        return context.getPackageManager().getInstalledApplications(0);
    }

    @Nullable
    public String p(Context context) {
        String O;
        xa xaVar = xa.a;
        if (!xaVar.b()) {
            return null;
        }
        try {
            if (!xaVar.a()) {
                O = O(context);
            } else if (this.i == null) {
                String O2 = O(context);
                if (TextUtils.isEmpty(O2)) {
                    return O2;
                }
                this.i = O2;
                return O2;
            } else {
                O = this.i;
            }
            return O;
        } catch (Exception e2) {
            q9.d().a((Throwable) e2);
            return null;
        }
    }

    public boolean q(Context context) {
        try {
            return ((PowerManager) context.getSystemService("power")).isPowerSaveMode();
        } catch (Exception e2) {
            q9.d().a((Throwable) e2);
            IronLog.INTERNAL.error(e2.toString());
            return false;
        }
    }

    public boolean r() {
        return this.f;
    }

    public boolean s(Context context) {
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        if (windowManager == null) {
            return false;
        }
        DisplayMetrics displayMetrics = new DisplayMetrics();
        windowManager.getDefaultDisplay().getMetrics(displayMetrics);
        return ((float) displayMetrics.widthPixels) / displayMetrics.density >= 600.0f;
    }

    public synchronized String t(Context context) {
        if (!TextUtils.isEmpty(this.c)) {
            return this.c;
        } else if (context == null) {
            return "";
        } else {
            String stringFromSharedPrefs = IronSourceSharedPreferencesUtilities.getStringFromSharedPrefs(context, "supersonic_shared_preferen", "auid", "");
            this.c = stringFromSharedPrefs;
            if (TextUtils.isEmpty(stringFromSharedPrefs)) {
                String uuid = UUID.randomUUID().toString();
                this.c = uuid;
                IronSourceSharedPreferencesUtilities.saveStringToSharedPrefs(context, "supersonic_shared_preferen", "auid", uuid);
            }
            return this.c;
        }
    }

    public long a(String str) {
        return a(new File(str));
    }

    public String b(Context context) {
        return context.getResources().getConfiguration().locale.getLanguage();
    }

    public boolean c(Context context) {
        try {
            return Settings.Global.getInt(context.getContentResolver(), "airplane_mode_on", 0) != 0;
        } catch (Exception e2) {
            q9.d().a((Throwable) e2);
            IronLog.INTERNAL.error(e2.toString());
            return false;
        }
    }

    private void b(Context context, long j2) {
        try {
            IronSourceSharedPreferencesUtilities.saveStringToSharedPrefs(context, u, B, String.valueOf(j2));
        } catch (Exception e2) {
            q9.d().a((Throwable) e2);
            IronLog.INTERNAL.error(e2.toString());
        }
    }

    @Nullable
    public Long a(ActivityManager.MemoryInfo memoryInfo) {
        if (memoryInfo == null) {
            return null;
        }
        return Long.valueOf(memoryInfo.threshold);
    }

    private boolean b(String str) {
        try {
            String[] strArr = {"/sbin/", "/system/bin/", "/system/xbin/", "/data/local/xbin/", "/data/local/bin/", "/system/sd/xbin/", "/system/bin/failsafe/", "/data/local/"};
            for (int i2 = 0; i2 < 8; i2++) {
                if (new File(strArr[i2] + str).exists()) {
                    return true;
                }
            }
            return false;
        } catch (Exception e2) {
            q9.d().a((Throwable) e2);
            return false;
        }
    }

    @Nullable
    public String a(Context context) {
        String R;
        try {
            if (!xa.a.a()) {
                R = R(context);
            } else if (this.h == null) {
                String R2 = R(context);
                if (TextUtils.isEmpty(R2)) {
                    return R2;
                }
                this.h = R2;
                return R2;
            } else {
                R = this.h;
            }
            return R;
        } catch (Exception e2) {
            q9.d().a((Throwable) e2);
            return null;
        }
    }

    public void a(Context context, long j2) {
        if (context != null) {
            if (!new qw(new s9.a()).a(T(context), j2)) {
                String S = S(context);
                this.e = S;
                this.f = !S.isEmpty();
            }
            if (this.e.isEmpty()) {
                try {
                    String defaultUserAgent = WebSettings.getDefaultUserAgent(context);
                    this.e = defaultUserAgent;
                    a(context, defaultUserAgent);
                    if (j2 > 0) {
                        b(context, System.currentTimeMillis());
                    }
                } catch (Exception e2) {
                    q9.d().a((Throwable) e2);
                    IronLog.INTERNAL.error(e2.toString());
                }
            }
        }
    }

    private void a(Context context, String str) {
        try {
            IronSourceSharedPreferencesUtilities.saveStringToSharedPrefs(context, u, A, str);
        } catch (Exception e2) {
            q9.d().a((Throwable) e2);
            IronLog.INTERNAL.error(e2.toString());
        }
    }

    public boolean a(Activity activity) {
        int systemUiVisibility = activity.getWindow().getDecorView().getSystemUiVisibility();
        return (systemUiVisibility | 4096) == systemUiVisibility || (systemUiVisibility | 2048) == systemUiVisibility;
    }
}
