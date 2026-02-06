package com.ironsource;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Environment;
import android.os.StatFs;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import com.ironsource.d9;
import com.ironsource.mediationsdk.config.ConfigFile;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceLogger;
import com.ironsource.mediationsdk.logger.IronSourceLoggerManager;
import com.ironsource.mediationsdk.p;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import com.unity3d.mediation.LevelPlay;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

public class le implements Runnable {
    public static final String M = "sdkVersion";
    public static final String N = "AdvIdOptOutReason";
    private static final int O = 15;
    private static final int P = 840;
    private static final int Q = -720;
    private final String A = "mcc";
    private final String B = "mnc";
    private final String C = "icc";
    private final String D = "tz";
    private final String E = ne.L0;
    private final String F = "userLat";
    private final String G = "publisherAPI";
    private final String H = "missingDependencies";
    private final String I = "missingManifest";
    private final String J = "other";
    private Context K;
    private final vf L = on.U().f();
    private final String a = getClass().getSimpleName();

    /* renamed from: b  reason: collision with root package name */
    private final String f4892b = "bundleId";
    private final String c = "advertisingId";
    private final String d = d9.i.M;
    private final String e = "appKey";
    private final String f = "deviceOS";
    private final String g = "osVersion";
    private final String h = d9.i.t;
    private final String i = d9.i.u;
    private final String j = "language";
    private final String k = d9.i.k;
    private final String l = d9.i.l;
    private final String m = d9.i.r;
    private final String n = "externalFreeMemory";
    private final String o = "internalFreeMemory";
    private final String p = "battery";
    private final String q = "gmtMinutesOffset";
    private final String r = "appVersion";
    private final String s = "sessionId";
    private final String t = "pluginType";
    private final String u = "pluginVersion";
    private final String v = "plugin_fw_v";
    private final String w = "jb";
    private final String x = "advertisingIdType";
    private final String y = ne.Y0;
    private final String z = "firstSession";

    private le() {
    }

    private String a(String str) {
        if (TextUtils.isEmpty(str)) {
            return "missingDependencies";
        }
        if (!xa.a.b()) {
            return "publisherAPI";
        }
        if (!this.L.v(this.K)) {
            return "missingManifest";
        }
        return Boolean.parseBoolean(str) ? "userLat" : "other";
    }

    private String b() {
        try {
            String str = Build.VERSION.RELEASE;
            int i2 = Build.VERSION.SDK_INT;
            return "" + i2 + "(" + str + ")";
        } catch (Exception e2) {
            q9.d().a((Throwable) e2);
            return "";
        }
    }

    private String c() {
        return p.j().k();
    }

    private int d() {
        try {
            Intent registerReceiver = this.K.registerReceiver((BroadcastReceiver) null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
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
            IronSourceLoggerManager.getLogger().logException(IronSourceLogger.IronSourceTag.NATIVE, C2371HISPj7KHQ7.OooO0oO(new StringBuilder(), this.a, ":getBatteryLevel()"), e2);
            return -1;
        }
    }

    private String e() {
        try {
            return this.K.getPackageName();
        } catch (Exception e2) {
            q9.d().a((Throwable) e2);
            return "";
        }
    }

    private String f() {
        try {
            return Build.MODEL;
        } catch (Exception e2) {
            q9.d().a((Throwable) e2);
            return "";
        }
    }

    private String g() {
        try {
            return Build.MANUFACTURER;
        } catch (Exception e2) {
            q9.d().a((Throwable) e2);
            return "";
        }
    }

    private String h() {
        return d9.d;
    }

    private long i() {
        if (!s()) {
            return -1;
        }
        StatFs statFs = new StatFs(Environment.getExternalStorageDirectory().getPath());
        return (((long) statFs.getAvailableBlocks()) * ((long) statFs.getBlockSize())) / 1048576;
    }

    private int j() {
        try {
            TimeZone timeZone = TimeZone.getDefault();
            return Math.round((float) (((timeZone.getOffset(Calendar.getInstance(timeZone).getTimeInMillis()) / 1000) / 60) / 15)) * 15;
        } catch (Exception e2) {
            q9.d().a((Throwable) e2);
            IronSourceLoggerManager.getLogger().logException(IronSourceLogger.IronSourceTag.NATIVE, C2371HISPj7KHQ7.OooO0oO(new StringBuilder(), this.a, ":getGmtMinutesOffset()"), e2);
            return 0;
        }
    }

    private long k() {
        try {
            StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
            return (((long) statFs.getAvailableBlocks()) * ((long) statFs.getBlockSize())) / 1048576;
        } catch (Exception e2) {
            q9.d().a((Throwable) e2);
            return -1;
        }
    }

    private String l() {
        try {
            return Locale.getDefault().getLanguage();
        } catch (Exception e2) {
            q9.d().a((Throwable) e2);
            return "";
        }
    }

    private String m() {
        return p.j().n();
    }

    private String n() {
        try {
            TelephonyManager telephonyManager = (TelephonyManager) this.K.getSystemService("phone");
            if (telephonyManager == null) {
                return "";
            }
            String networkOperatorName = telephonyManager.getNetworkOperatorName();
            return !networkOperatorName.equals("") ? networkOperatorName : "";
        } catch (Exception e2) {
            q9.d().a((Throwable) e2);
            IronSourceLoggerManager.getLogger().logException(IronSourceLogger.IronSourceTag.NATIVE, C2371HISPj7KHQ7.OooO0oO(new StringBuilder(), this.a, ":getMobileCarrier()"), e2);
            return "";
        }
    }

    private String o() {
        try {
            return ConfigFile.getConfigFile().getPluginFrameworkVersion();
        } catch (Exception e2) {
            q9.d().a((Throwable) e2);
            IronSourceLoggerManager.getLogger().logException(IronSourceLogger.IronSourceTag.NATIVE, "getPluginFrameworkVersion()", e2);
            return "";
        }
    }

    private String p() {
        try {
            return ConfigFile.getConfigFile().getPluginType();
        } catch (Exception e2) {
            q9.d().a((Throwable) e2);
            IronSourceLoggerManager.getLogger().logException(IronSourceLogger.IronSourceTag.NATIVE, "getPluginType()", e2);
            return "";
        }
    }

    private String q() {
        try {
            return ConfigFile.getConfigFile().getPluginVersion();
        } catch (Exception e2) {
            q9.d().a((Throwable) e2);
            IronSourceLoggerManager.getLogger().logException(IronSourceLogger.IronSourceTag.NATIVE, "getPluginVersion()", e2);
            return "";
        }
    }

    private String r() {
        return LevelPlay.getSdkVersion();
    }

    private boolean s() {
        try {
            return Environment.getExternalStorageState().equals("mounted");
        } catch (Exception e2) {
            q9.d().a((Throwable) e2);
            return false;
        }
    }

    public void run() {
        try {
            ke.a().a(a());
        } catch (Exception e2) {
            q9.d().a((Throwable) e2);
            IronSourceLoggerManager.getLogger().logException(IronSourceLogger.IronSourceTag.NATIVE, "Thread name = ".concat(getClass().getSimpleName()), e2);
        }
    }

    public le(Context context) {
        this.K = context.getApplicationContext();
    }

    private Map<String, Object> a() {
        boolean z2;
        String str;
        HashMap hashMap = new HashMap();
        hashMap.put("sessionId", IronSourceUtils.getSessionId());
        String e2 = e();
        if (!TextUtils.isEmpty(e2)) {
            hashMap.put("bundleId", e2);
            String b2 = b4.b(this.K, e2);
            if (!TextUtils.isEmpty(b2)) {
                hashMap.put("appVersion", b2);
            }
        }
        hashMap.put("appKey", c());
        String p2 = this.L.p(this.K);
        String a2 = this.L.a(this.K);
        boolean z3 = false;
        if (!TextUtils.isEmpty(p2)) {
            str = IronSourceConstants.TYPE_GAID;
            z2 = false;
        } else {
            p2 = this.L.M(this.K);
            z2 = true;
            str = !TextUtils.isEmpty(p2) ? IronSourceConstants.TYPE_UUID : "";
        }
        if (!TextUtils.isEmpty(p2)) {
            hashMap.put("advertisingId", p2);
            hashMap.put("advertisingIdType", str);
        }
        if (!TextUtils.isEmpty(a2)) {
            z3 = Boolean.parseBoolean(a2);
            hashMap.put(d9.i.M, Boolean.valueOf(z3));
        }
        if (z2 || z3) {
            hashMap.put(N, a(a2));
        }
        hashMap.put("deviceOS", h());
        if (!TextUtils.isEmpty(b())) {
            hashMap.put("osVersion", b());
        }
        String connectionType = IronSourceUtils.getConnectionType(this.K);
        if (!TextUtils.isEmpty(connectionType)) {
            hashMap.put(d9.i.t, connectionType);
        }
        String d2 = a9.d(this.K);
        if (!TextUtils.isEmpty(d2)) {
            hashMap.put(d9.i.u, d2);
        }
        hashMap.put("sdkVersion", r());
        String l2 = l();
        if (!TextUtils.isEmpty(l2)) {
            hashMap.put("language", l2);
        }
        String g2 = g();
        if (!TextUtils.isEmpty(g2)) {
            hashMap.put(d9.i.k, g2);
        }
        String f2 = f();
        if (!TextUtils.isEmpty(f2)) {
            hashMap.put(d9.i.l, f2);
        }
        String n2 = n();
        if (!TextUtils.isEmpty(n2)) {
            hashMap.put(d9.i.r, n2);
        }
        hashMap.put("internalFreeMemory", Long.valueOf(k()));
        hashMap.put("externalFreeMemory", Long.valueOf(i()));
        hashMap.put("battery", Integer.valueOf(d()));
        int j2 = j();
        if (a(j2)) {
            hashMap.put("gmtMinutesOffset", Integer.valueOf(j2));
        }
        String p3 = p();
        if (!TextUtils.isEmpty(p3)) {
            hashMap.put("pluginType", p3);
        }
        String q2 = q();
        if (!TextUtils.isEmpty(q2)) {
            hashMap.put("pluginVersion", q2);
        }
        String o2 = o();
        if (!TextUtils.isEmpty(o2)) {
            hashMap.put("plugin_fw_v", o2);
        }
        String valueOf = String.valueOf(this.L.f());
        if (!TextUtils.isEmpty(valueOf)) {
            hashMap.put("jb", valueOf);
        }
        String m2 = m();
        if (!TextUtils.isEmpty(m2)) {
            hashMap.put(ne.Y0, m2);
        }
        String valueOf2 = String.valueOf(IronSourceUtils.getFirstSession(this.K));
        if (!TextUtils.isEmpty(valueOf2)) {
            hashMap.put("firstSession", valueOf2);
        }
        String t2 = this.L.t(this.K);
        if (!TextUtils.isEmpty(t2)) {
            hashMap.put(ne.L0, t2);
        }
        hashMap.put("mcc", Integer.valueOf(z8.b(this.K)));
        hashMap.put("mnc", Integer.valueOf(z8.c(this.K)));
        String n3 = this.L.n(this.K);
        if (!TextUtils.isEmpty(n3)) {
            hashMap.put("icc", n3);
        }
        String b3 = this.L.b();
        if (!TextUtils.isEmpty(b3)) {
            hashMap.put("tz", b3);
        }
        IronLog.INTERNAL.verbose("collecting data for events: " + hashMap);
        return hashMap;
    }

    private boolean a(int i2) {
        return i2 <= P && i2 >= Q && i2 % 15 == 0;
    }
}
