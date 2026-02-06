package com.bytedance.sdk.openadsdk.utils;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageInfo;
import android.database.ContentObserver;
import android.media.AudioManager;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.PowerManager;
import android.os.SystemClock;
import android.provider.Settings;
import android.text.TextUtils;
import android.view.accessibility.AccessibilityManager;
import com.bytedance.sdk.component.Da.Da;
import com.bytedance.sdk.component.utils.iEF;
import com.bytedance.sdk.component.utils.ySz;
import com.bytedance.sdk.openadsdk.core.settings.EM;
import com.bytedance.sdk.openadsdk.core.settings.eAq;
import com.bytedance.sdk.openadsdk.core.settings.rJU;
import com.bytedance.sdk.openadsdk.core.settings.vZ;
import com.bytedance.sdk.openadsdk.core.uQ;
import com.bytedance.sdk.openadsdk.eAq.VH;
import com.bytedance.sdk.openadsdk.utils.bTR;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import com.ironsource.ne;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.pgl.ssdk.ces.out.PglSSConfig;
import java.io.IOException;
import java.util.Iterator;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import okhttp3.internal.ws.RealWebSocket;
import org.json.JSONException;
import org.json.JSONObject;

public class DeviceUtils {
    /* access modifiers changed from: private */
    public static int Bm = 0;
    private static int Da = 0;
    /* access modifiers changed from: private */
    public static volatile boolean EM = false;
    private static volatile boolean Eq = false;
    public static String Is = "";
    private static int PLq = 0;
    /* access modifiers changed from: private */
    public static int VH;
    /* access modifiers changed from: private */
    public static int YWK;
    private static long bTR = 0;
    private static final AtomicBoolean eAq = new AtomicBoolean(false);
    private static volatile boolean eV = false;
    private static String nO = "";
    /* access modifiers changed from: private */
    public static volatile boolean rJU = true;
    /* access modifiers changed from: private */
    public static int sWS;
    private static AtomicBoolean uQ = new AtomicBoolean(false);
    /* access modifiers changed from: private */
    public static volatile long vDE = System.currentTimeMillis();
    /* access modifiers changed from: private */
    public static int vZ;

    public static class AudioInfoReceiver extends BroadcastReceiver {
        static final CopyOnWriteArrayList<VH> Is = new CopyOnWriteArrayList<>();

        /* access modifiers changed from: private */
        public static void vDE(Context context) {
            if (!DeviceUtils.EM && context != null) {
                try {
                    IntentFilter intentFilter = new IntentFilter();
                    intentFilter.addAction("android.media.VOLUME_CHANGED_ACTION");
                    intentFilter.addAction("android.intent.action.HEADSET_PLUG");
                    context.registerReceiver(new AudioInfoReceiver(), intentFilter, (String) null, com.bytedance.sdk.component.utils.VH.Is());
                    boolean unused = DeviceUtils.EM = true;
                } catch (Throwable unused2) {
                }
            }
        }

        public void onReceive(Context context, Intent intent) {
            if (intent != null) {
                try {
                    if ("android.media.VOLUME_CHANGED_ACTION".equals(intent.getAction())) {
                        if (intent.getIntExtra("android.media.EXTRA_VOLUME_STREAM_TYPE", -1) == 3) {
                            int unused = DeviceUtils.vZ = intent.getIntExtra("android.media.EXTRA_VOLUME_STREAM_VALUE", 0);
                            if (!Is.isEmpty()) {
                                jT.Is((Runnable) new Runnable() {
                                    public void run() {
                                        Iterator<VH> it2 = AudioInfoReceiver.Is.iterator();
                                        while (it2.hasNext()) {
                                            it2.next().vDE(DeviceUtils.vZ);
                                        }
                                    }
                                });
                            }
                            if (DeviceUtils.VH != 0) {
                                int unused2 = DeviceUtils.Bm = (int) ((((double) DeviceUtils.vZ) / ((double) DeviceUtils.VH)) * 100.0d);
                            }
                        }
                    } else if ("android.intent.action.HEADSET_PLUG".equals(intent.getAction())) {
                        int unused3 = DeviceUtils.sWS = intent.getIntExtra("state", 0);
                    }
                } catch (Exception unused4) {
                }
            }
        }

        public static void Is(VH vh) {
            if (vh != null) {
                CopyOnWriteArrayList<VH> copyOnWriteArrayList = Is;
                if (!copyOnWriteArrayList.contains(vh)) {
                    copyOnWriteArrayList.add(vh);
                }
            }
        }

        public static void vDE(VH vh) {
            if (vh != null) {
                Is.remove(vh);
            }
        }
    }

    public static class Eq extends Da {
        public Eq() {
            super("gaid_task");
        }

        public void run() {
            boolean z;
            try {
                AdvertisingIdClient.Info advertisingIdInfo = AdvertisingIdClient.getAdvertisingIdInfo(uQ.Is());
                if (advertisingIdInfo != null) {
                    z = advertisingIdInfo.isLimitAdTrackingEnabled();
                    if (z) {
                        com.bytedance.sdk.openadsdk.Dv.Is.vDE.Is.Is().Is(1);
                    }
                    DeviceUtils.vDE(advertisingIdInfo, z);
                } else {
                    z = true;
                }
                if (!z) {
                    com.bytedance.sdk.openadsdk.core.Eq.Is(uQ.Is()).Is("limit_ad_track", z ? 1 : 0);
                }
            } catch (IOException e) {
                com.bytedance.sdk.openadsdk.Dv.Is.vDE.Is.Is().Is(2);
                ySz.Is("TTAD.DeviceUtils", "getLmtTask error : signaling connection to Google Play Services failed.", e);
            } catch (Throwable th) {
                com.bytedance.sdk.openadsdk.Dv.Is.vDE.Is.Is().Is(2);
                ySz.Eq("TTAD.DeviceUtils", th.getMessage());
            }
        }
    }

    public static class Is extends BroadcastReceiver {
        private Is() {
        }

        /* access modifiers changed from: private */
        public static void vDE(Context context) {
            int i = Build.VERSION.SDK_INT;
            if (context != null) {
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("android.os.action.POWER_SAVE_MODE_CHANGED");
                intentFilter.addAction("huawei.intent.action.POWER_MODE_CHANGED_ACTION");
                if (i >= 33) {
                    context.registerReceiver(new Is(), intentFilter, 2);
                } else {
                    context.registerReceiver(new Is(), intentFilter);
                }
            }
        }

        public void onReceive(Context context, Intent intent) {
            if (intent != null && context != null) {
                if ("android.os.action.POWER_SAVE_MODE_CHANGED".equals(intent.getAction())) {
                    DeviceUtils.HO(context);
                } else if ("huawei.intent.action.POWER_MODE_CHANGED_ACTION".equals(intent.getAction())) {
                    int i = 0;
                    if (intent.getIntExtra("state", 0) == 1) {
                        i = 1;
                    }
                    int unused = DeviceUtils.YWK = i;
                }
            }
        }
    }

    public static class vDE extends BroadcastReceiver {
        public void onReceive(Context context, Intent intent) {
            if ("android.intent.action.SCREEN_ON".equals(intent.getAction())) {
                boolean unused = DeviceUtils.rJU = true;
            } else if ("android.intent.action.SCREEN_OFF".equals(intent.getAction())) {
                boolean unused2 = DeviceUtils.rJU = false;
            } else if ("android.intent.action.USER_PRESENT".equals(intent.getAction())) {
                long unused3 = DeviceUtils.vDE = System.currentTimeMillis();
            }
        }
    }

    public static int Da(Context context) {
        if (context == null) {
            return -1;
        }
        try {
            return Settings.Secure.getInt(context.getContentResolver(), "adb_enabled", -1);
        } catch (Throwable th) {
            ySz.Eq("TTAD.DeviceUtils", th.getMessage());
            return -1;
        }
    }

    private static void DaZ(Context context) {
        final Context applicationContext = context.getApplicationContext();
        if (applicationContext != null) {
            context.getContentResolver().registerContentObserver(Uri.parse("content://settings/system/POWER_SAVE_MODE_OPEN"), false, new ContentObserver((Handler) null) {
                public void onChange(boolean z) {
                    super.onChange(z);
                    DeviceUtils.HO(applicationContext);
                }
            });
        }
    }

    private static float Dv(Context context) {
        return context.getResources().getDisplayMetrics().density;
    }

    /* access modifiers changed from: private */
    public static void HO(Context context) {
        if (context != null) {
            final Context applicationContext = context.getApplicationContext();
            jT.vDE((Da) new Da("DeviceUtils_get_low_power_mode") {
                public void run() {
                    int unused = DeviceUtils.YWK = DeviceUtils.iEF(applicationContext);
                }
            });
        }
    }

    private static int ID(Context context) {
        return sWS;
    }

    public static String PLq(Context context) {
        if (TextUtils.isEmpty(Is)) {
            Is = com.bytedance.sdk.openadsdk.core.Eq.Is(context).vDE("framework_name", "");
        }
        return Is;
    }

    public static int VH(Context context) {
        try {
            return Settings.Global.getInt(context.getContentResolver(), "airplane_mode_on", 0) != 0 ? 1 : 0;
        } catch (Throwable unused) {
            return -1;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:12:0x002f, code lost:
        if (android.provider.Settings.System.getInt(r4.getContentResolver(), "SmartModeStatus") == 4) goto L_0x001a;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static int Xfp(android.content.Context r4) {
        /*
            java.lang.String r0 = android.os.Build.MANUFACTURER     // Catch:{ all -> 0x0033 }
            java.lang.String r1 = "XIAOMI"
            boolean r1 = r0.equalsIgnoreCase(r1)     // Catch:{ all -> 0x0033 }
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L_0x001c
            android.content.ContentResolver r4 = r4.getContentResolver()     // Catch:{ all -> 0x0033 }
            java.lang.String r0 = "POWER_SAVE_MODE_OPEN"
            int r4 = android.provider.Settings.System.getInt(r4, r0)     // Catch:{ all -> 0x0033 }
            if (r4 != r2) goto L_0x0019
            goto L_0x001a
        L_0x0019:
            r2 = r3
        L_0x001a:
            r3 = r2
            goto L_0x0032
        L_0x001c:
            java.lang.String r1 = "HUAWEI"
            boolean r0 = r0.equalsIgnoreCase(r1)     // Catch:{ all -> 0x0033 }
            if (r0 == 0) goto L_0x0032
            android.content.ContentResolver r4 = r4.getContentResolver()     // Catch:{ all -> 0x0033 }
            java.lang.String r0 = "SmartModeStatus"
            int r4 = android.provider.Settings.System.getInt(r4, r0)     // Catch:{ all -> 0x0033 }
            r0 = 4
            if (r4 != r0) goto L_0x0019
            goto L_0x001a
        L_0x0032:
            return r3
        L_0x0033:
            r4 = -1
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.utils.DeviceUtils.Xfp(android.content.Context):int");
    }

    private static void YWK(Context context) {
        if (context != null && eAq.compareAndSet(false, true)) {
            try {
                if (com.bytedance.sdk.openadsdk.feP.Is.Is("gp_v_enable", 0) == 1) {
                    PackageInfo packageInfo = context.getPackageManager().getPackageInfo("com.android.vending", 0);
                    nO = packageInfo.versionName;
                    PLq = packageInfo.versionCode;
                }
            } catch (Throwable unused) {
            }
        }
    }

    public static JSONObject bTR(Context context) {
        return Is(context, false);
    }

    public static String eV(Context context) {
        if (!eAq.get()) {
            YWK(context);
        }
        return nO;
    }

    private static void feP(Context context) {
        try {
            AudioManager audioManager = (AudioManager) context.getSystemService(MimeTypes.BASE_TYPE_AUDIO);
            VH = audioManager.getStreamMaxVolume(3);
            int streamVolume = audioManager.getStreamVolume(3);
            vZ = streamVolume;
            Bm = (int) ((((double) streamVolume) / ((double) VH)) * 100.0d);
        } catch (Throwable unused) {
        }
    }

    /* access modifiers changed from: private */
    public static int iEF(Context context) {
        if (context == null) {
            return 0;
        }
        try {
            String str = Build.MANUFACTURER;
            if (!str.equalsIgnoreCase("XIAOMI")) {
                if (!str.equalsIgnoreCase("HUAWEI")) {
                    return ((PowerManager) context.getSystemService("power")).isPowerSaveMode() ? 1 : 0;
                }
            }
            return Xfp(context);
        } catch (Throwable unused) {
            return 0;
        }
    }

    public static int nO(Context context) {
        return Da;
    }

    public static int rJU(Context context) {
        if (!eAq.get()) {
            YWK(context);
        }
        return PLq;
    }

    private static int uQ(Context context) {
        try {
            int i = context.getApplicationContext().getResources().getConfiguration().uiMode & 48;
            if (i == 32) {
                return 1;
            }
            return i == 16 ? 0 : -1;
        } catch (Throwable unused) {
        }
    }

    private static int ySz(Context context) {
        return YWK;
    }

    public static int EM(Context context) {
        if (Eq(context)) {
            return 3;
        }
        return vDE(context) ? 2 : 1;
    }

    public static boolean Eq(Context context) {
        try {
            return (context.getResources().getConfiguration().uiMode & 15) == 4;
        } catch (Throwable unused) {
            return false;
        }
    }

    public static int VH() {
        return VH;
    }

    public static int bTR() {
        return vZ;
    }

    public static void eAq(Context context) {
        AudioInfoReceiver.vDE(context);
    }

    public static void nO() {
        vZ.Is((eAq.Is) new eAq.Is() {
            public void Is() {
                com.bytedance.sdk.openadsdk.Dv.Is.vDE.Is.Is().Is(true);
            }

            public void vDE() {
                com.bytedance.sdk.openadsdk.Dv.Is.vDE.Is.Is().Is(true);
            }
        });
        Context Is2 = uQ.Is();
        if (Is2 != null) {
            com.bytedance.sdk.openadsdk.core.Eq.Is(Is2).Is("cpu_count", nO.Is());
            com.bytedance.sdk.openadsdk.core.Eq.Is(Is2).Is("cpu_max_frequency", nO.Is(nO.Is()));
            com.bytedance.sdk.openadsdk.core.Eq.Is(Is2).Is("cpu_min_frequency", nO.vDE(nO.Is()));
            String nO2 = sp.nO();
            if (nO2 != null) {
                com.bytedance.sdk.openadsdk.core.Eq.Is(Is2).Is("total_memory", nO2);
            }
            com.bytedance.sdk.openadsdk.core.Eq.Is(Is2).Is("total_internal_storage", sp.PLq());
            com.bytedance.sdk.openadsdk.core.Eq.Is(Is2).Is("free_internal_storage", com.bytedance.sdk.component.utils.uQ.Is());
            com.bytedance.sdk.openadsdk.core.Eq.Is(Is2).Is("total_sdcard_storage", sp.eAq());
            com.bytedance.sdk.openadsdk.core.Eq.Is(Is2).Is("is_root", sp.vZ() ? 1 : 0);
            if (TextUtils.isEmpty(PLq(Is2))) {
                try {
                    Class.forName("com.unity3d.player.UnityPlayer");
                    Is = "unity";
                } catch (ClassNotFoundException unused) {
                    Is = "native";
                }
                com.bytedance.sdk.openadsdk.core.Eq.Is(Is2).Is("framework_name", Is);
            }
            PLq();
            feP(Is2);
            YWK = iEF(Is2);
            Da.Is(Is2);
        }
    }

    public static void vZ(Context context) {
        Context applicationContext;
        if (!eV && context != null && (applicationContext = context.getApplicationContext()) != null) {
            try {
                if (Build.MANUFACTURER.equalsIgnoreCase("XIAOMI")) {
                    DaZ(applicationContext);
                } else {
                    Is.vDE(applicationContext);
                }
                eV = true;
            } catch (Throwable unused) {
            }
        }
    }

    public static int Da() {
        return Bm;
    }

    public static int Eq() {
        return com.bytedance.sdk.openadsdk.core.Eq.Is(uQ.Is()).vDE("limit_ad_track", -1);
    }

    public static boolean vDE() {
        if (SystemClock.elapsedRealtime() - bTR >= 20000) {
            bTR = SystemClock.elapsedRealtime();
            try {
                PowerManager powerManager = (PowerManager) uQ.Is().getSystemService("power");
                if (powerManager != null) {
                    rJU = powerManager.isInteractive();
                }
            } catch (Throwable th) {
                ySz.Eq("TTAD.DeviceUtils", th.getMessage());
            }
        }
        return rJU;
    }

    public static String EM() {
        String languageTag = Locale.getDefault().toLanguageTag();
        if (!TextUtils.isEmpty(languageTag)) {
            return languageTag;
        }
        return "";
    }

    public static void PLq() {
        try {
            int ringerMode = ((AudioManager) uQ.Is().getSystemService(MimeTypes.BASE_TYPE_AUDIO)).getRingerMode();
            if (ringerMode == 2) {
                Da = 1;
            } else if (ringerMode == 1) {
                Da = 2;
            } else {
                Da = 0;
            }
        } catch (Throwable unused) {
        }
    }

    public static float eV() {
        int i = -1;
        try {
            Context Is2 = uQ.Is();
            if (Is2 != null) {
                i = Settings.System.getInt(Is2.getContentResolver(), "screen_brightness", -1);
            }
        } catch (Throwable th) {
            ySz.Eq("TTAD.DeviceUtils", th.getMessage());
        }
        if (i < 0) {
            return -1.0f;
        }
        return ((float) Math.round((((float) i) / 255.0f) * 10.0f)) / 10.0f;
    }

    public static int rJU() {
        AccessibilityManager accessibilityManager = (AccessibilityManager) uQ.Is().getSystemService("accessibility");
        if (accessibilityManager == null) {
            return -1;
        }
        return accessibilityManager.isEnabled() ? 1 : 0;
    }

    public static void Is(Context context) {
        if (!Eq) {
            try {
                vDE vde = new vDE();
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("android.intent.action.SCREEN_ON");
                intentFilter.addAction("android.intent.action.SCREEN_OFF");
                intentFilter.addAction("android.intent.action.USER_PRESENT");
                context.getApplicationContext().registerReceiver(vde, intentFilter);
                Eq = true;
            } catch (Throwable unused) {
            }
        }
    }

    public static boolean vDE(Context context) {
        try {
            return (context.getResources().getConfiguration().screenLayout & 15) >= 3;
        } catch (Throwable unused) {
            return false;
        }
    }

    private static void vDE(JSONObject jSONObject) throws JSONException {
        jSONObject.put("model", Build.MODEL);
        com.bytedance.sdk.openadsdk.Dv.Is.vDE.Is.Is().Is(jSONObject);
    }

    /* access modifiers changed from: private */
    public static void vDE(AdvertisingIdClient.Info info, boolean z) {
        if (!z && com.bytedance.sdk.openadsdk.Dv.Is.vDE.Is.Is().Eq()) {
            String id = info.getId();
            String vDE2 = com.bytedance.sdk.openadsdk.Dv.Is.vDE.Is.Is().vDE();
            if (!TextUtils.isEmpty(id)) {
                com.bytedance.sdk.openadsdk.Dv.Is.vDE.Is.Is().Is(id);
                com.bytedance.sdk.openadsdk.core.VH.Eq.Is(id);
            }
            if (!vDE2.equals(id)) {
                com.bytedance.sdk.openadsdk.core.eAq.Is();
            }
        }
    }

    public static long Is() {
        return vDE;
    }

    private static void Is(JSONObject jSONObject) throws JSONException {
        vDE(jSONObject);
    }

    public static JSONObject Is(Context context, boolean z) {
        String str;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("sys_adb_status", Da(context));
            Is(jSONObject);
            jSONObject.put("type", EM(context));
            jSONObject.put(ne.E, 1);
            jSONObject.put("os_version", Build.VERSION.RELEASE);
            jSONObject.put("vendor", Build.MANUFACTURER);
            jSONObject.put("conn_type", sp.eAq(context));
            jSONObject.put("app_set_id", EM.Eq());
            jSONObject.put("app_set_id_scope", EM.vDE());
            jSONObject.put("installed_source", EM.EM());
            jSONObject.put("screen_width", Ayh.Eq(context));
            jSONObject.put("screen_height", Ayh.eV(context));
            jSONObject.put("sec_did", com.bytedance.sdk.openadsdk.core.VH.Eq.rJU());
            rJU EM2 = uQ.EM();
            if (EM2.hi("boot")) {
                jSONObject.put("boot", String.valueOf(System.currentTimeMillis() - SystemClock.elapsedRealtime()));
                jSONObject.put("power_on_time", String.valueOf(SystemClock.elapsedRealtime()));
            }
            jSONObject.put("uuid", com.bytedance.sdk.openadsdk.core.eAq.Eq(context));
            jSONObject.put("rom_version", SSI.Is());
            jSONObject.put("sys_compiling_time", com.bytedance.sdk.openadsdk.core.eAq.vDE(context));
            jSONObject.put("timezone", sp.HO());
            jSONObject.put("language", com.bytedance.sdk.openadsdk.core.eAq.vDE());
            jSONObject.put("carrier_name", zN.Is());
            if (z) {
                str = sp.Is(context);
            } else {
                str = sp.vDE(context);
            }
            jSONObject.put("total_mem", String.valueOf(Long.parseLong(str) * RealWebSocket.DEFAULT_MINIMUM_DEFLATE_SIZE));
            jSONObject.put("locale_language", EM());
            jSONObject.put("screen_bright", Math.ceil((double) (eV() * 10.0f)) / 10.0d);
            jSONObject.put("is_screen_off", true ^ vDE() ? 1 : 0);
            jSONObject.put("cpu_num", nO.Is(context));
            jSONObject.put("cpu_max_freq", nO.vDE(context));
            jSONObject.put("cpu_min_freq", nO.Eq(context));
            bTR.Is Is2 = bTR.Is();
            jSONObject.put("battery_remaining_pct", (int) Is2.vDE);
            jSONObject.put("is_charging", Is2.Is);
            jSONObject.put("total_space", String.valueOf(sp.Eq(context)));
            jSONObject.put("free_space_in", String.valueOf(sp.EM(context)));
            jSONObject.put("sdcard_size", String.valueOf(sp.eV(context)));
            jSONObject.put("rooted", sp.rJU(context));
            jSONObject.put("enable_assisted_clicking", rJU());
            jSONObject.put("force_language", iEF.Is(context, "tt_choose_language"));
            jSONObject.put("airplane", VH(context));
            jSONObject.put("darkmode", uQ(context));
            jSONObject.put("headset", ID(context));
            jSONObject.put("ringmute", nO(context));
            jSONObject.put("screenscale", (double) Dv(context));
            jSONObject.put("volume", Da());
            jSONObject.put("low_power_mode", ySz(context));
            jSONObject.put("enable_draw_feed", sp.SSI());
            if (z) {
                Da.Is(jSONObject, context);
                jSONObject.put("gp_v_name", eV(context));
                jSONObject.put("gp_v_code", rJU(context));
            }
            if (EM2.hi("mnc")) {
                jSONObject.put("mnc", zN.Eq());
            }
            if (EM2.hi("mcc")) {
                jSONObject.put("mcc", zN.vDE());
            }
            jSONObject.put("act", com.bytedance.sdk.openadsdk.core.act.Is.vDE(context));
            jSONObject.put("act_event", com.bytedance.sdk.openadsdk.core.act.Is.Is());
            String Eq2 = com.bytedance.sdk.openadsdk.core.VH.Eq.Eq();
            com.bytedance.sdk.openadsdk.core.VH.Eq.EM();
            if (!TextUtils.isEmpty(Eq2)) {
                jSONObject.put("sof_chara", Eq2);
            }
            String vDE2 = com.bytedance.sdk.openadsdk.multipro.EM.EM.vDE("ttopenadsdk", PglSSConfig.CUSTOMINFO_KEY_IPV6, "");
            if (!vDE2.isEmpty()) {
                jSONObject.put("ipv6", vDE2);
            }
            jSONObject.put("is_multi", com.bytedance.sdk.openadsdk.multipro.vDE.Eq());
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
