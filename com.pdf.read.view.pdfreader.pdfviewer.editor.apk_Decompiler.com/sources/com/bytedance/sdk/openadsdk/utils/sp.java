package com.bytedance.sdk.openadsdk.utils;

import android.app.Activity;
import android.app.ActivityManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Environment;
import android.os.Looper;
import android.os.StatFs;
import android.text.TextUtils;
import android.util.Log;
import android.util.Pair;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import android.webkit.WebBackForwardList;
import android.webkit.WebHistoryItem;
import android.webkit.WebSettings;
import android.webkit.WebView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.C0372OooOO0o;
import com.bytedance.sdk.component.VH.rJU;
import com.bytedance.sdk.component.utils.ID;
import com.bytedance.sdk.component.utils.SSI;
import com.bytedance.sdk.component.utils.vDE;
import com.bytedance.sdk.component.utils.ySz;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.core.Bm;
import com.bytedance.sdk.openadsdk.core.Tf;
import com.bytedance.sdk.openadsdk.core.VH;
import com.bytedance.sdk.openadsdk.core.model.feP;
import com.bytedance.sdk.openadsdk.core.sWS;
import com.bytedance.sdk.openadsdk.core.uQ;
import com.bytedance.sdk.openadsdk.sWS.Is.EM;
import com.google.firebase.sessions.settings.RemoteSettings;
import com.ironsource.fl;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.vungle.ads.internal.signals.SignalManager;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Random;
import java.util.TimeZone;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.ReentrantLock;
import java.util.regex.Pattern;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o0O0OOO0.eyd3OXAZgV;
import oOOO0O0O.o0O0OOOo.Wja3o2vx62;
import okhttp3.internal.ws.RealWebSocket;
import org.json.JSONException;
import org.json.JSONObject;

public class sp {
    private static String Bm;
    private static String Da = null;
    private static final AtomicInteger EM = new AtomicInteger(0);
    /* access modifiers changed from: private */
    public static volatile boolean Eq = false;
    public static Integer Is = null;
    private static final HashSet<String> PLq;
    private static String VH = null;
    private static String bTR = null;
    private static final byte[] eAq = {108, 111, 97, 100, 105, 110, 103};
    /* access modifiers changed from: private */
    public static volatile String eV = "";
    private static final HashSet<String> nO = new HashSet<>(Arrays.asList(new String[]{"Asia/Shanghai", "Asia/Urumqi", "Asia/Chongqing", "Asia/Harbin", "Asia/Kashgar"}));
    private static final ReentrantLock rJU = new ReentrantLock();
    private static String sWS;
    private static final ExecutorService vDE = Executors.newSingleThreadExecutor();
    private static final byte[] vZ = {97, 114, 98, 105, 116, 114, 97, 103, 101};

    public static class Eq {
        /* access modifiers changed from: private */
        public static final int Is;

        static {
            ySz.Is("TTAD.ToolUtils", "init hasBindingAdapterPositionMethod start status = 0");
            int i = 2;
            Class<C0372OooOO0o> cls = C0372OooOO0o.class;
            try {
                int i2 = C0372OooOO0o.HISPj7KHQ7;
                if (cls.getDeclaredMethod("getBindingAdapterPosition", (Class[]) null) != null) {
                    i = 0;
                }
            } catch (ClassNotFoundException unused) {
                i = 1;
            } catch (NoSuchMethodException unused2) {
            }
            Is = i;
            ySz.Is("TTAD.ToolUtils", "init hasBindingAdapterPositionMethod end status = ".concat(String.valueOf(i)));
        }
    }

    public static class Is implements Callable<String> {
        private final int Is;

        public Is(int i) {
            this.Is = i;
        }

        private synchronized String Eq() {
            final String[] strArr;
            strArr = new String[]{"unKnow"};
            final CountDownLatch countDownLatch = new CountDownLatch(1);
            jT.Is((Runnable) new Runnable() {
                public void run() {
                    strArr[0] = sp.vW();
                    String str = strArr[0];
                    countDownLatch.countDown();
                }
            });
            try {
                countDownLatch.await(2, TimeUnit.SECONDS);
            } catch (InterruptedException e) {
                ySz.Eq("TTAD.ToolUtils", e.getMessage());
            }
            return strArr[0];
        }

        private String vDE() {
            String str;
            Throwable th;
            try {
                str = System.getProperty("http.agent");
                if (str != null) {
                    try {
                        if (!"unKnow".equals(str)) {
                            if (com.bytedance.sdk.openadsdk.multipro.vDE.Eq()) {
                                com.bytedance.sdk.openadsdk.multipro.EM.Is.Is("sp_multi_ua_data", "android_system_ua", str);
                            } else {
                                com.bytedance.sdk.openadsdk.core.Eq.Is(uQ.Is()).Is("android_system_ua", str);
                            }
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        ySz.Eq("getUA", "e:" + th.getMessage());
                        return str;
                    }
                }
            } catch (Throwable th3) {
                Throwable th4 = th3;
                str = "unKnow";
                th = th4;
                ySz.Eq("getUA", "e:" + th.getMessage());
                return str;
            }
            return str;
        }

        /* renamed from: Is */
        public synchronized String call() throws Exception {
            String str;
            str = "unKnow";
            try {
                int i = this.Is;
                if (i == 1) {
                    str = Eq();
                } else if (i == 2) {
                    str = vDE();
                }
            } catch (Throwable th) {
                throw th;
            }
            return str;
        }
    }

    public static class vDE {
        public final ComponentName Is;
        public final int vDE;

        public vDE(ComponentName componentName, int i) {
            this.Is = componentName;
            this.vDE = i;
        }
    }

    static {
        HashSet<String> hashSet = new HashSet<>();
        PLq = hashSet;
        hashSet.addAll(Arrays.asList(new String[]{"America/Eirunepe", "America/Rio_Branco", "America/Boa_Vista", "America/Campo_Grande", "America/Cuiaba", "America/Manaus", "America/Porto_Velho", "America/Araguaina", "America/Bahia", "America/Belem", "America/Fortaleza", "America/Maceio", "America/Recife", "America/Santarem", "America/Sao_Paulo", "America/Noronha"}));
    }

    public static String Bm() {
        String aW = uQ.EM().aW();
        return TextUtils.isEmpty(aW) ? feP.Is() : aW;
    }

    public static boolean Da(Context context) {
        return false;
    }

    public static String DaZ() {
        String str = sWS;
        if (!TextUtils.isEmpty(str)) {
            return str;
        }
        String str2 = new String(vZ);
        sWS = str2;
        return str2;
    }

    public static String Dv() {
        try {
            return TimeZone.getDefault().getID();
        } catch (Exception e) {
            ySz.Eq("TTAD.ToolUtils", e.toString());
            return "";
        }
    }

    public static boolean EM(int i) {
        return i == 4;
    }

    public static String Eq(int i) {
        if (i == 1) {
            return "banner_ad";
        }
        if (i == 2) {
            return "interaction";
        }
        if (i == 3 || i == 4) {
            return "open_ad";
        }
        if (i == 7) {
            return "rewarded_video";
        }
        if (i != 8) {
            return "embeded_ad";
        }
        return "fullscreen_interstitial_ad";
    }

    public static String HO() {
        int i = -feP();
        return i >= 0 ? "Etc/GMT+".concat(String.valueOf(i)) : "Etc/GMT".concat(String.valueOf(i));
    }

    public static String ID() {
        return "https://lf-static.tiktokpangle-cdn-us.com/obj/ad-pattern-tx/renderer/package_tx.json";
    }

    public static void Is(@NonNull feP fep, @NonNull View view) {
    }

    public static int SSI() {
        return Eq.Is;
    }

    public static String VH() {
        try {
            ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
            ((ActivityManager) uQ.Is().getSystemService("activity")).getMemoryInfo(memoryInfo);
            long j = memoryInfo.totalMem;
            if (j > 0) {
                return String.valueOf(j / RealWebSocket.DEFAULT_MINIMUM_DEFLATE_SIZE);
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    public static String Xfp() {
        String str = Bm;
        if (!TextUtils.isEmpty(str)) {
            return str;
        }
        String str2 = new String(eAq);
        Bm = str2;
        return str2;
    }

    public static String YWK() {
        String vW = uQ.EM().vW();
        return TextUtils.isEmpty(vW) ? feP.Is() : vW;
    }

    public static int bTR(int i) {
        if (i == 1) {
            return 0;
        }
        if (i == 4) {
            return 1;
        }
        if (i == 5) {
            return 4;
        }
        if (i != 6) {
            return i;
        }
        return 5;
    }

    private static boolean by() {
        try {
            return "mounted".equals(Environment.getExternalStorageState());
        } catch (Throwable unused) {
            return false;
        }
    }

    public static long eAq() {
        try {
            if (!by()) {
                return 0;
            }
            StatFs statFs = new StatFs(Environment.getExternalStorageDirectory().getPath());
            return ((long) statFs.getBlockCount()) * ((long) statFs.getBlockSize());
        } catch (Throwable th) {
            ySz.Eq("TTAD.ToolUtils", th.getMessage());
            return 0;
        }
    }

    public static boolean eV(int i) {
        return i == 5;
    }

    public static int feP() {
        int rawOffset = TimeZone.getDefault().getRawOffset() / 3600000;
        if (rawOffset < -12) {
            rawOffset = -12;
        }
        if (rawOffset > 12) {
            return 12;
        }
        return rawOffset;
    }

    public static boolean iEF() {
        return EM.get() == 1;
    }

    public static String nO() {
        return Eq("MemTotal");
    }

    public static boolean rJU(int i) {
        return i == 6;
    }

    public static String sWS() {
        String Jx = uQ.EM().Jx();
        if (!TextUtils.isEmpty(Jx)) {
            return Jx;
        }
        String Is2 = feP.Is();
        return !TextUtils.isEmpty(Is2) ? OooOOO0.OooO00o("https://", Is2, "/service/2/dual_events/") : Jx;
    }

    public static String uQ() {
        return "https://log.byteoversea.com/service/2/app_log_test/";
    }

    public static boolean vDE(Context context, String str) {
        if (context != null && !TextUtils.isEmpty(str)) {
            try {
                Intent intent = new Intent("android.intent.action.DIAL", Uri.parse("tel:" + Uri.encode(str)));
                if (!(context instanceof Activity)) {
                    intent.setFlags(268435456);
                }
                com.bytedance.sdk.component.utils.vDE.Is(context, intent, (vDE.C0060vDE) null);
                return true;
            } catch (Exception unused) {
            }
        }
        return false;
    }

    /* access modifiers changed from: private */
    public static String vW() {
        try {
            WebView webView = new WebView(uQ.Is());
            webView.setWebViewClient(new rJU.Is());
            String userAgentString = webView.getSettings().getUserAgentString();
            if (userAgentString != null && !"unKnow".equals(userAgentString)) {
                if (com.bytedance.sdk.openadsdk.multipro.vDE.Eq()) {
                    com.bytedance.sdk.openadsdk.multipro.EM.Is.Is("sp_multi_ua_data", "webview_ua", userAgentString);
                } else {
                    com.bytedance.sdk.openadsdk.core.Eq.Is(uQ.Is()).Is("webview_ua", userAgentString);
                }
            }
            return userAgentString;
        } catch (Throwable th) {
            ySz.Eq("getUA", "e:" + th.getMessage());
            return "unKnow";
        }
    }

    public static boolean vZ() {
        try {
            return new File("/system/bin/su").exists() || new File("/system/xbin/su").exists();
        } catch (Throwable unused) {
            return false;
        }
    }

    public static int ySz() {
        try {
            String id = TimeZone.getDefault().getID();
            if (nO.contains(id)) {
                return 2;
            }
            if (id != null && id.startsWith("Asia/")) {
                return 2;
            }
            if (id == null || !id.startsWith("Europe/")) {
                return (id == null || !id.startsWith("America/") || PLq.contains(id)) ? 3 : 5;
            }
            return 4;
        } catch (Throwable th) {
            ySz.Eq("TTAD.ToolUtils", th.toString());
            return 0;
        }
    }

    public static synchronized String Da() {
        String str;
        synchronized (sp.class) {
            try {
                if (TextUtils.isEmpty(VH) && uQ.Is() != null) {
                    PackageInfo packageInfo = uQ.Is().getPackageManager().getPackageInfo(rJU(), 0);
                    Da = String.valueOf(packageInfo.versionCode);
                    VH = packageInfo.versionName;
                }
            } catch (Throwable th) {
                throw th;
            }
            str = VH;
        }
        return str;
    }

    public static String EM() {
        if (!TextUtils.isEmpty(eV)) {
            return eV;
        }
        com.bytedance.sdk.openadsdk.multipro.Eq.Is(uQ.Is());
        String Is2 = VH.Is("sdk_local_web_ua", (long) SignalManager.TWENTY_FOUR_HOURS_MILLIS);
        eV = Is2;
        if (TextUtils.isEmpty(Is2)) {
            ReentrantLock reentrantLock = rJU;
            if (reentrantLock.tryLock()) {
                try {
                    if (TextUtils.isEmpty(eV)) {
                        eV = WebSettings.getDefaultUserAgent(uQ.Is());
                    }
                    VH.Is("sdk_local_web_ua", eV);
                    reentrantLock.unlock();
                } catch (Exception e) {
                    ySz.Is("TTAD.ToolUtils", "", e);
                    rJU.unlock();
                    return eV;
                } catch (NoClassDefFoundError e2) {
                    ySz.Is("TTAD.ToolUtils", "", e2);
                    rJU.unlock();
                    return eV;
                } catch (Throwable th) {
                    rJU.unlock();
                    throw th;
                }
            }
        }
        return eV;
    }

    public static long PLq() {
        try {
            StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
            return statFs.getBlockCountLong() * statFs.getBlockSizeLong();
        } catch (Throwable unused) {
            return 0;
        }
    }

    public static synchronized String bTR() {
        String str;
        synchronized (sp.class) {
            try {
                if (TextUtils.isEmpty(Da) && uQ.Is() != null) {
                    PackageInfo packageInfo = uQ.Is().getPackageManager().getPackageInfo(rJU(), 0);
                    Da = String.valueOf(packageInfo.versionCode);
                    VH = packageInfo.versionName;
                }
            } catch (Throwable th) {
                throw th;
            }
            str = Da;
        }
        return str;
    }

    public static String eV() {
        return Xfp.Is();
    }

    public static int nO(Context context) {
        try {
            return context.getApplicationInfo().targetSdkVersion;
        } catch (Throwable th) {
            ySz.Eq("TTAD.ToolUtils", th.getMessage());
            return -1;
        }
    }

    public static synchronized String rJU() {
        String str;
        Context Is2;
        synchronized (sp.class) {
            try {
                if (TextUtils.isEmpty(bTR) && (Is2 = uQ.Is()) != null) {
                    bTR = Is2.getPackageName();
                }
            } catch (Throwable th) {
                throw th;
            }
            str = bTR;
        }
        return str;
    }

    public static void vZ(Context context) {
        try {
            AtomicInteger atomicInteger = EM;
            if (atomicInteger.get() == 0) {
                AccessibilityManager accessibilityManager = (AccessibilityManager) context.getSystemService("accessibility");
                boolean isEnabled = accessibilityManager.isEnabled();
                boolean isTouchExplorationEnabled = accessibilityManager.isTouchExplorationEnabled();
                if (!isEnabled || !isTouchExplorationEnabled) {
                    atomicInteger.set(2);
                    return;
                }
                atomicInteger.set(1);
                com.bytedance.sdk.openadsdk.sWS.Eq.Is().Eq();
            }
        } catch (Exception unused) {
            EM.set(2);
        }
    }

    public static Intent Is(Context context, String str) {
        Intent launchIntentForPackage = context.getPackageManager().getLaunchIntentForPackage(str);
        if (launchIntentForPackage == null) {
            return null;
        }
        if (!launchIntentForPackage.hasCategory("android.intent.category.LAUNCHER")) {
            launchIntentForPackage.addCategory("android.intent.category.LAUNCHER");
        }
        launchIntentForPackage.setPackage((String) null);
        launchIntentForPackage.addFlags(2097152);
        launchIntentForPackage.addFlags(268435456);
        return launchIntentForPackage;
    }

    public static long eV(Context context) {
        return com.bytedance.sdk.openadsdk.core.Eq.Is(context).vDE("total_sdcard_storage", 0).longValue();
    }

    public static int Bm(Context context) {
        List<ResolveInfo> queryIntentActivities;
        Integer num = Is;
        if (num != null) {
            return num.intValue();
        }
        if (context == null || (queryIntentActivities = context.getPackageManager().queryIntentActivities(new Intent("android.intent.action.VIEW", Uri.parse("https://www.example.com")), 0)) == null) {
            return 0;
        }
        int size = queryIntentActivities.size();
        Is = Integer.valueOf(size);
        return size;
    }

    public static String eV(String str) {
        if (TextUtils.isEmpty(str)) {
            str = uQ.EM().by();
        }
        if (TextUtils.isEmpty(str)) {
            return "https://api16-access-ttp.tiktokpangle.us/service/2/app_log/";
        }
        return !str.startsWith("http") ? "https://".concat(str) : str;
    }

    public static void nO(String str) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            ySz.Eq(OooOOO0.OooO00o("You should use method '", str, "' on the asynchronous thread,it may cause anr, please check."), new Object[0]);
        }
    }

    public static long PLq(Context context) {
        int i;
        try {
            i = context.getApplicationInfo().minSdkVersion;
        } catch (Throwable th) {
            ySz.Eq("TTAD.ToolUtils", th.getMessage());
            i = -1;
        }
        return (long) i;
    }

    public static void Eq() {
        com.bytedance.sdk.openadsdk.sWS.Eq.Is("recycle_version_not_valid", false, (com.bytedance.sdk.openadsdk.sWS.vDE) new com.bytedance.sdk.openadsdk.sWS.vDE() {
            public com.bytedance.sdk.openadsdk.sWS.Is.Eq getLogStats() throws Exception {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("method_exist", sp.SSI());
                return EM.vDE().Is("recycle_version_not_valid").vDE(jSONObject.toString());
            }
        });
    }

    public static boolean VH(Context context) {
        if (context == null) {
            return false;
        }
        try {
            if ((context.getApplicationInfo().flags & 2) != 0) {
                return true;
            }
            return false;
        } catch (Exception unused) {
        }
    }

    private static String eAq(String str) {
        try {
            return Uri.parse(str).buildUpon().appendQueryParameter(fl.f4760b, "1371").appendQueryParameter("device_platform", "android").appendQueryParameter("version_code", bTR()).toString();
        } catch (Exception e) {
            ySz.Eq("TTAD.ToolUtils", e.getMessage());
            return str;
        }
    }

    public static int rJU(Context context) {
        return com.bytedance.sdk.openadsdk.core.Eq.Is(context).vDE("is_root", -1);
    }

    public static String vDE(int i) {
        if (i == 1) {
            return "embeded_ad_landingpage";
        }
        if (i == 2) {
            return "banner_ad_landingpage";
        }
        if (i == 3) {
            return "interaction_landingpage";
        }
        if (i == 4) {
            return "splash_ad_landingpage";
        }
        if (i == 5) {
            return "fullscreen_interstitial_ad";
        }
        if (i != 7) {
            return "unknow";
        }
        return "rewarded_video_landingpage";
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(5:12|13|14|15|16) */
    /* JADX WARNING: Can't wrap try/catch for region: R(8:18|19|20|21|22|23|24|25) */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:14:0x0023 */
    /* JADX WARNING: Missing exception handler attribute for start block: B:23:0x0033 */
    /* JADX WARNING: Removed duplicated region for block: B:12:0x0020 A[SYNTHETIC, Splitter:B:12:0x0020] */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x0027  */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x0048 A[SYNTHETIC, Splitter:B:35:0x0048] */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x004d A[SYNTHETIC, Splitter:B:39:0x004d] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.lang.String Eq(java.lang.String r5) {
        /*
            r0 = 0
            java.io.FileReader r1 = new java.io.FileReader     // Catch:{ all -> 0x003a }
            java.lang.String r2 = "/proc/meminfo"
            r1.<init>(r2)     // Catch:{ all -> 0x003a }
            java.io.BufferedReader r2 = new java.io.BufferedReader     // Catch:{ all -> 0x0037 }
            r3 = 4096(0x1000, float:5.74E-42)
            r2.<init>(r1, r3)     // Catch:{ all -> 0x0037 }
        L_0x000f:
            java.lang.String r3 = r2.readLine()     // Catch:{ all -> 0x001c }
            if (r3 == 0) goto L_0x001e
            boolean r4 = r3.contains(r5)     // Catch:{ all -> 0x001c }
            if (r4 == 0) goto L_0x000f
            goto L_0x001e
        L_0x001c:
            r5 = move-exception
            goto L_0x003d
        L_0x001e:
            if (r3 != 0) goto L_0x0027
            r2.close()     // Catch:{ Exception -> 0x0023 }
        L_0x0023:
            r1.close()     // Catch:{ Exception -> 0x0026 }
        L_0x0026:
            return r0
        L_0x0027:
            java.lang.String r5 = "\\s+"
            java.lang.String[] r5 = r3.split(r5)     // Catch:{ all -> 0x001c }
            r3 = 1
            r5 = r5[r3]     // Catch:{ all -> 0x001c }
            r2.close()     // Catch:{ Exception -> 0x0033 }
        L_0x0033:
            r1.close()     // Catch:{ Exception -> 0x0036 }
        L_0x0036:
            return r5
        L_0x0037:
            r5 = move-exception
            r2 = r0
            goto L_0x003d
        L_0x003a:
            r5 = move-exception
            r1 = r0
            r2 = r1
        L_0x003d:
            java.lang.String r3 = "TTAD.ToolUtils"
            java.lang.String r5 = r5.getMessage()     // Catch:{ all -> 0x0051 }
            com.bytedance.sdk.component.utils.ySz.Eq((java.lang.String) r3, (java.lang.String) r5)     // Catch:{ all -> 0x0051 }
            if (r2 == 0) goto L_0x004b
            r2.close()     // Catch:{ Exception -> 0x004b }
        L_0x004b:
            if (r1 == 0) goto L_0x0050
            r1.close()     // Catch:{ Exception -> 0x0050 }
        L_0x0050:
            return r0
        L_0x0051:
            r5 = move-exception
            if (r2 == 0) goto L_0x0057
            r2.close()     // Catch:{ Exception -> 0x0057 }
        L_0x0057:
            if (r1 == 0) goto L_0x005c
            r1.close()     // Catch:{ Exception -> 0x005c }
        L_0x005c:
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.utils.sp.Eq(java.lang.String):java.lang.String");
    }

    public static boolean rJU(String str) {
        try {
            return Pattern.compile("[一-龥]").matcher(str).find();
        } catch (Throwable unused) {
            return false;
        }
    }

    @NonNull
    public static vDE Is(Context context, Intent intent) {
        return new vDE((ComponentName) null, 0);
    }

    public static boolean VH(String str) {
        if (Bm.eV()) {
            return true;
        }
        ySz.Eq(OooOOO0.OooO00o("You must use method '", str, "' after initialization, please check."), new Object[0]);
        return false;
    }

    public static boolean Is() {
        return sWS.Is() != null && !sWS.Is().EM();
    }

    public static void Da(final String str) {
        com.bytedance.sdk.openadsdk.sWS.Eq.Is();
        com.bytedance.sdk.openadsdk.sWS.Eq.Is("reportMultiLog", false, (com.bytedance.sdk.openadsdk.sWS.vDE) new com.bytedance.sdk.openadsdk.sWS.vDE() {
            public com.bytedance.sdk.openadsdk.sWS.Is.Eq getLogStats() throws Exception {
                if (sp.Eq || !uQ.EM().vNj()) {
                    return null;
                }
                boolean unused = sp.Eq = true;
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("error", str);
                return EM.vDE().Is("reportMultiLog").vDE(jSONObject.toString());
            }
        });
    }

    public static String Is(int i) {
        if (i == 1) {
            return "embeded_ad";
        }
        if (i == 2) {
            return "banner_ad";
        }
        if (i == 3) {
            return "interaction";
        }
        if (i == 4) {
            return "open_ad";
        }
        if (i == 5) {
            return "fullscreen_interstitial_ad";
        }
        if (i != 7) {
            return null;
        }
        return "rewarded_video";
    }

    public static String bTR(@NonNull Context context) {
        try {
            return context.getResources().getConfiguration().getLocales().get(0).getLanguage();
        } catch (Exception e) {
            ySz.Eq("TTAD.ToolUtils", e.toString());
            return "";
        }
    }

    public static boolean Da(int i) {
        if (i <= 0) {
            return false;
        }
        return i >= 100 || new Random(System.currentTimeMillis()).nextInt(100) + 1 <= i;
    }

    public static int eAq(Context context) {
        return bTR(SSI.Is(context, 0));
    }

    public static String bTR(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        if (str.contains("KLLK")) {
            return str.replace("KLLK", "OPPO");
        }
        if (str.contains("kllk")) {
            return str.replace("kllk", "oppo");
        }
        return "";
    }

    public static int vDE(feP fep) {
        if (fep == null) {
            return -1;
        }
        int WE = fep.WE();
        int i = 1;
        if (WE == 1) {
            return 2;
        }
        if (WE == 3) {
            return 4;
        }
        if (WE != 5) {
            i = 7;
            if (WE != 7) {
                return WE != 8 ? -1 : 5;
            }
        }
        return i;
    }

    public static String vDE() {
        String str;
        String str2 = "unKnow";
        com.bytedance.sdk.openadsdk.multipro.Eq.Is(uQ.Is());
        try {
            if (com.bytedance.sdk.openadsdk.multipro.vDE.Eq()) {
                str = com.bytedance.sdk.openadsdk.multipro.EM.Is.vDE("sp_multi_ua_data", "android_system_ua", str2);
            } else {
                str = com.bytedance.sdk.openadsdk.core.Eq.Is(uQ.Is()).vDE("android_system_ua", str2);
            }
            if (str != null && !str2.equals(str)) {
                return str;
            }
            FutureTask futureTask = new FutureTask(new Is(2));
            vDE.execute(futureTask);
            str2 = (String) futureTask.get(500, TimeUnit.MILLISECONDS);
            ySz.Eq("getUA", " getAndroidSystemUA userAgent".concat(String.valueOf(str2)));
            return str2;
        } catch (Exception unused) {
        }
    }

    public static long EM(Context context) {
        return com.bytedance.sdk.openadsdk.core.Eq.Is(context).vDE("free_internal_storage", 0).longValue();
    }

    public static String Is(feP fep) {
        if (fep == null) {
            return null;
        }
        try {
            return Eq(fep.WE());
        } catch (Throwable unused) {
            return null;
        }
    }

    public static String EM(String str) {
        return Is(str, false, false);
    }

    public static boolean EM(feP fep) {
        if (fep != null && fep.tm() == 3 && fep.rmy() && (fep.zA() == 4 || fep.zA() == 5)) {
            return true;
        }
        return false;
    }

    public static int Is(String str) {
        str.getClass();
        char c = 65535;
        switch (str.hashCode()) {
            case -1695837674:
                if (str.equals("banner_ad")) {
                    c = 0;
                    break;
                }
                break;
            case -1364000502:
                if (str.equals("rewarded_video")) {
                    c = 1;
                    break;
                }
                break;
            case -1263194568:
                if (str.equals("open_ad")) {
                    c = 2;
                    break;
                }
                break;
            case -764631662:
                if (str.equals("fullscreen_interstitial_ad")) {
                    c = 3;
                    break;
                }
                break;
            case 564365438:
                if (str.equals("cache_splash_ad")) {
                    c = 4;
                    break;
                }
                break;
            case 1844104722:
                if (str.equals("interaction")) {
                    c = 5;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                return 2;
            case 1:
                return 7;
            case 2:
            case 4:
                return 4;
            case 3:
                return 5;
            case 5:
                return 3;
            default:
                return 1;
        }
    }

    public static String Is(Context context) {
        String vDE2 = com.bytedance.sdk.openadsdk.core.Eq.Is(context).vDE("total_memory", (String) null);
        if (vDE2 == null || vDE(vDE2) <= 0) {
            vDE2 = Eq("MemTotal");
            if (vDE(vDE2) <= 0) {
                vDE2 = VH();
            }
            com.bytedance.sdk.openadsdk.core.Eq.Is(context).Is("total_memory", vDE2);
        }
        return vDE2;
    }

    public static long Eq(Context context) {
        return com.bytedance.sdk.openadsdk.core.Eq.Is(context).vDE("total_internal_storage", 0).longValue();
    }

    public static boolean Eq(feP fep) {
        if (fep == null) {
            return true;
        }
        int vDE2 = uQ.EM().vDE(fep.aqf());
        int Eq2 = ID.Eq(uQ.Is());
        if (vDE2 == 1) {
            return EM(Eq2);
        }
        if (vDE2 != 2) {
            if (vDE2 == 3) {
                return false;
            }
            if (vDE2 == 5 && !EM(Eq2) && !rJU(Eq2)) {
                return false;
            }
            return true;
        } else if (eV(Eq2) || EM(Eq2) || rJU(Eq2)) {
            return true;
        } else {
            return false;
        }
    }

    public static long vDE(String str) {
        try {
            return Long.parseLong(str);
        } catch (Throwable unused) {
            return 0;
        }
    }

    public static String Is(@NonNull String str, boolean z, boolean z2) {
        String str2;
        if (str != null && !str.startsWith(RemoteSettings.FORWARD_SLASH_STRING)) {
            str = RemoteSettings.FORWARD_SLASH_STRING.concat(str);
        }
        if (z2) {
            str2 = YWK();
        } else {
            str2 = Bm();
        }
        if (TextUtils.isEmpty(str2)) {
            str2 = "api16-access-ttp.tiktokpangle.us";
        }
        String OooO00o = OooOOO0.OooO00o("https://", str2, str);
        if (JB.Is() && !z) {
            OooO00o = JB.Is(OooO00o);
        }
        return z ? eAq(OooO00o) : OooO00o;
    }

    public static String vDE(Context context) {
        return com.bytedance.sdk.openadsdk.core.Eq.Is(context).vDE("total_memory", "0");
    }

    public static JSONObject Is(feP fep, long j, eyd3OXAZgV eyd3oxazgv) {
        if (fep == null) {
            return new JSONObject();
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(CampaignEx.JSON_KEY_CREATIVE_ID, fep.GVh());
            jSONObject.put("buffers_time", j);
            Wja3o2vx62 Zs = fep.Zs();
            if (Zs != null) {
                jSONObject.put(CampaignEx.JSON_KEY_VIDEO_SIZE, Zs.OooOOO());
                jSONObject.put(CampaignEx.JSON_KEY_VIDEO_RESOLUTION, Zs.OooOO0());
            }
            Is(jSONObject, eyd3oxazgv);
        } catch (JSONException e) {
            ySz.Is("TTAD.ToolUtils", "getVideoAction json error", e);
        }
        return jSONObject;
    }

    private static void Is(JSONObject jSONObject, eyd3OXAZgV eyd3oxazgv) {
        if (!jSONObject.has(CampaignEx.JSON_KEY_VIDEO_RESOLUTION) && eyd3oxazgv != null) {
            try {
                jSONObject.put(CampaignEx.JSON_KEY_VIDEO_RESOLUTION, String.format(Locale.getDefault(), "%d×%d", new Object[]{Integer.valueOf(eyd3oxazgv.EM()), Integer.valueOf(eyd3oxazgv.eV())}));
            } catch (Throwable unused) {
            }
        }
    }

    public static void Is(feP fep, String str) {
        if (fep != null) {
            try {
                String iM = fep.iM();
                if (TextUtils.isEmpty(iM) && fep.iek() != null && fep.iek().Eq() == 1 && !TextUtils.isEmpty(fep.iek().vDE())) {
                    iM = fep.iek().vDE();
                }
                String str2 = iM;
                if (!TextUtils.isEmpty(str2)) {
                    Tf.Is(uQ.Is(), str2, fep, Is(str), str, false);
                }
            } catch (Throwable unused) {
            }
        }
    }

    public static void Is(String str, String str2, Context context) {
        int i;
        if (!TextUtils.isEmpty(str2) && VH(context)) {
            int length = str2.length();
            int i2 = 1;
            if (length % 3572 == 0) {
                i = length / 3572;
            } else {
                i = (length / 3572) + 1;
            }
            int i3 = 3572;
            int i4 = 0;
            while (i2 <= i) {
                if (i3 < length) {
                    Log.d(str, i + "-" + i2 + ":" + str2.substring(i4, i3));
                    i2++;
                    i4 = i3;
                    i3 += 3572;
                } else {
                    Log.d(str, i + "-" + i2 + ":" + str2.substring(i4));
                    return;
                }
            }
        }
    }

    public static void Is(StringBuilder sb, String str, String str2) {
        int indexOf;
        if (sb != null && !TextUtils.isEmpty(str) && (indexOf = sb.indexOf(str)) > 0) {
            sb.replace(indexOf, str.length() + indexOf, str2);
        }
    }

    public static com.bytedance.sdk.openadsdk.common.EM Is(feP fep, rJU rju, Context context, String str) {
        int zA = fep.zA();
        if (!fep.rmy() || (zA != 1 && zA != 3)) {
            return null;
        }
        rju.Is(true, (View) new com.bytedance.sdk.openadsdk.common.Eq(context));
        return new com.bytedance.sdk.openadsdk.common.EM(fep, rju, str, false);
    }

    public static void Is(JSONObject jSONObject) {
        try {
            Pair<String, Long> EM2 = VH.EM("oem_store");
            int i = -1;
            if (EM2 != null) {
                int intValue = Integer.valueOf((String) EM2.first).intValue();
                if (intValue != -2 || System.currentTimeMillis() - ((Long) EM2.second).longValue() < ((long) com.bytedance.sdk.openadsdk.feP.Is.Is("oem_store_state_time", 259200000))) {
                    i = intValue;
                }
            }
            jSONObject.put("oem_store", i);
        } catch (Throwable th) {
            ySz.Eq("TTAD.ToolUtils", th.getMessage());
        }
    }

    public static void Is(feP fep, rJU rju) {
        Is(fep, rju, false);
    }

    public static void Is(feP fep, rJU rju, boolean z) {
        com.bytedance.sdk.openadsdk.core.model.rJU Dv;
        ArrayList arrayList;
        if (fep != null && rju != null) {
            int zA = fep.zA();
            if (fep.rmy() && ((zA == 2 || zA == 3 || zA == 5) && (Dv = fep.Dv()) != null)) {
                List<Integer> eV2 = Dv.eV();
                ArrayList arrayList2 = new ArrayList();
                if (z) {
                    for (int i = 0; i < eV2.size(); i++) {
                        arrayList2.add(Integer.valueOf(eV2.get(i).intValue() - 1));
                    }
                    arrayList = arrayList2;
                } else {
                    arrayList = eV2;
                }
                rju.Is(true, Dv.Eq(), Dv.EM(), arrayList, Dv.rJU(), Dv.vDE());
            }
            int mz = fep.mz();
            long wJ = fep.wJ();
            if ((mz == 1 || mz == 2) && wJ > 0) {
                rju.Is(mz, wJ);
            }
        }
    }

    public static int Is(WebView webView) {
        if (webView == null) {
            return -1;
        }
        try {
            WebBackForwardList copyBackForwardList = webView.copyBackForwardList();
            int size = copyBackForwardList.getSize();
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < size; i++) {
                WebHistoryItem itemAtIndex = copyBackForwardList.getItemAtIndex(i);
                if (itemAtIndex != null) {
                    String url = itemAtIndex.getUrl();
                    if (!arrayList.contains(url)) {
                        arrayList.add(url);
                    }
                }
            }
            return arrayList.indexOf(webView.getUrl()) + 1;
        } catch (Throwable th) {
            ySz.Eq("TTAD.ToolUtils", th.toString());
            return -1;
        }
    }

    public static JSONObject Is(AdSlot adSlot) {
        JSONObject jSONObject = new JSONObject();
        if (adSlot != null) {
            try {
                jSONObject.put("is_sb", !TextUtils.isEmpty(adSlot.getBidAdm()));
            } catch (Throwable unused) {
            }
        }
        return jSONObject;
    }
}
