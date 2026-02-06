package com.inmobi.media;

import android.app.NotificationManager;
import android.app.usage.StorageStatsManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Resources;
import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.os.Build;
import android.os.Environment;
import android.os.PowerManager;
import android.os.StatFs;
import android.os.storage.StorageManager;
import android.os.storage.StorageVolume;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.view.inputmethod.InputMethodInfo;
import android.view.inputmethod.InputMethodManager;
import android.view.inputmethod.InputMethodSubtype;
import com.facebook.appevents.Wja3o2vx62;
import com.ironsource.d9;
import com.ironsource.jp;
import com.ironsource.ne;
import com.ironsource.z8;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.reflect.KProperty;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8256OooO0oO;
import oOOO0O0O.oO0oOo00.C8337OooOOo0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;

public final class E3 {
    public static final E3 a = new E3();

    /* renamed from: b  reason: collision with root package name */
    public static final /* synthetic */ KProperty[] f4345b;
    public static long c = -1;
    public static String d;
    public static final C6040v1 e = new C6040v1((Integer) 15, (Function0) D3.a, false, 12);
    public static final C6040v1 f = new C6040v1((Integer) 15, (Function0) C3.a, true, 8);
    public static final String g;
    public static final Pair h = new Pair("d-api-lev", "" + Build.VERSION.SDK_INT);
    public static final String i;
    public static final String j;

    static {
        Class<E3> cls = E3.class;
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(cls, "maxDeviceVolume", "getMaxDeviceVolume()I", 0);
        C8256OooO0oO.OyIbF7L6XB(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(cls, "curDeviceVolume", "getCurDeviceVolume()I", 0);
        C8256OooO0oO.OyIbF7L6XB(propertyReference1Impl2);
        f4345b = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
        String str = Build.VERSION.RELEASE;
        C8255OooO0o0.OooOO0o(str, "RELEASE");
        g = str;
        String str2 = Build.MANUFACTURER;
        C8255OooO0o0.OooOO0o(str2, "MANUFACTURER");
        i = str2;
        String str3 = Build.MODEL;
        C8255OooO0o0.OooOO0o(str3, "MODEL");
        j = str3;
    }

    public static final boolean G() {
        return true;
    }

    public static final boolean I() {
        return true;
    }

    public static void K() {
        Kb.a((Runnable) new Wja3o2vx62(22));
    }

    public static final void L() {
        try {
            StatFs statFs = new StatFs(Environment.getDataDirectory().getAbsolutePath());
            StatFs statFs2 = new StatFs(Environment.getExternalStorageDirectory().getAbsolutePath());
            long availableBytes = statFs.getAvailableBytes();
            long availableBytes2 = statFs2.getAvailableBytes() + availableBytes;
            if (Environment.getExternalStorageState().equals("mounted")) {
                availableBytes = availableBytes2;
            }
            c = availableBytes / ((long) 1048576);
        } catch (Exception e2) {
            C6058w5.d.a(new C5777d2(e2));
        }
    }

    public static void M() {
        Kb.a((Runnable) new Wja3o2vx62(23));
    }

    public static final void N() {
        UUID uuid;
        Context d2 = Kb.d();
        if (d2 != null) {
            Object systemService = d2.getSystemService("storagestats");
            C8255OooO0o0.OooOO0O(systemService, "null cannot be cast to non-null type android.app.usage.StorageStatsManager");
            StorageStatsManager storageStatsManager = (StorageStatsManager) systemService;
            Object systemService2 = d2.getSystemService(d9.a.k);
            C8255OooO0o0.OooOO0O(systemService2, "null cannot be cast to non-null type android.os.storage.StorageManager");
            List<StorageVolume> storageVolumes = ((StorageManager) systemService2).getStorageVolumes();
            C8255OooO0o0.OooOO0o(storageVolumes, "getStorageVolumes(...)");
            long j2 = 0;
            for (StorageVolume next : storageVolumes) {
                String uuid2 = next.getUuid();
                if (uuid2 == null) {
                    uuid = StorageManager.UUID_DEFAULT;
                    C8255OooO0o0.OooOO0(uuid);
                } else {
                    try {
                        uuid = UUID.fromString(uuid2);
                        C8255OooO0o0.OooOO0(uuid);
                    } catch (Exception unused) {
                    }
                }
                if (next.getState().equals("mounted")) {
                    try {
                        j2 += storageStatsManager.getFreeBytes(uuid);
                    } catch (Exception e2) {
                        C5777d2 d2Var = new C5777d2(e2);
                        C6058w5 w5Var = C6058w5.a;
                        C6058w5.d.a(d2Var);
                    }
                }
            }
            c = j2 / ((long) 1048576);
        }
    }

    public static void O() {
        Kb.a((Runnable) new Wja3o2vx62(25));
    }

    public static final void P() {
        try {
            StatFs statFs = new StatFs(Environment.getDataDirectory().getAbsolutePath());
            StatFs statFs2 = new StatFs(Environment.getExternalStorageDirectory().getAbsolutePath());
            float blockCountLong = ((float) statFs.getBlockCountLong()) * ((float) statFs.getBlockSizeLong());
            float blockCountLong2 = (((float) statFs2.getBlockCountLong()) * ((float) statFs2.getBlockSizeLong())) + blockCountLong;
            if (Environment.getExternalStorageState().equals("mounted")) {
                blockCountLong = blockCountLong2;
            }
            d = "" + (blockCountLong / ((float) 1048576));
        } catch (Exception e2) {
            C6058w5.d.a(new C5777d2(e2));
        }
    }

    public static void Q() {
        Kb.a((Runnable) new Wja3o2vx62(24));
    }

    public static final void R() {
        UUID uuid;
        Context d2 = Kb.d();
        if (d2 != null) {
            Object systemService = d2.getSystemService("storagestats");
            C8255OooO0o0.OooOO0O(systemService, "null cannot be cast to non-null type android.app.usage.StorageStatsManager");
            StorageStatsManager storageStatsManager = (StorageStatsManager) systemService;
            Object systemService2 = d2.getSystemService(d9.a.k);
            C8255OooO0o0.OooOO0O(systemService2, "null cannot be cast to non-null type android.os.storage.StorageManager");
            List<StorageVolume> storageVolumes = ((StorageManager) systemService2).getStorageVolumes();
            C8255OooO0o0.OooOO0o(storageVolumes, "getStorageVolumes(...)");
            long j2 = 0;
            for (StorageVolume next : storageVolumes) {
                String uuid2 = next.getUuid();
                if (uuid2 == null) {
                    uuid = StorageManager.UUID_DEFAULT;
                    C8255OooO0o0.OooOO0(uuid);
                } else {
                    try {
                        uuid = UUID.fromString(uuid2);
                        C8255OooO0o0.OooOO0(uuid);
                    } catch (Exception unused) {
                    }
                }
                if (next.getState().equals("mounted")) {
                    try {
                        j2 += storageStatsManager.getTotalBytes(uuid);
                    } catch (Exception e2) {
                        C5777d2 d2Var = new C5777d2(e2);
                        C6058w5 w5Var = C6058w5.a;
                        C6058w5.d.a(d2Var);
                    }
                }
            }
            d = "" + (j2 / ((long) 1048576));
        }
    }

    public static String o() {
        NetworkCapabilities networkCapabilities;
        String str;
        Context d2 = Kb.d();
        if (d2 == null || !P9.a(d2, "android.permission.ACCESS_NETWORK_STATE")) {
            return "";
        }
        Object systemService = d2.getSystemService("connectivity");
        NetworkInfo networkInfo = null;
        ConnectivityManager connectivityManager = systemService instanceof ConnectivityManager ? (ConnectivityManager) systemService : null;
        if (connectivityManager == null) {
            return "";
        }
        try {
            networkInfo = connectivityManager.getActiveNetworkInfo();
        } catch (Exception e2) {
            e2.toString();
        }
        if (networkInfo == null || (networkCapabilities = connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork())) == null) {
            return "";
        }
        if (networkCapabilities.hasTransport(0)) {
            str = "0|" + networkInfo.getSubtype();
        } else {
            str = networkCapabilities.hasTransport(1) ? "1" : networkCapabilities.hasTransport(2) ? jp.e : networkCapabilities.hasTransport(3) ? "9" : networkCapabilities.hasTransport(4) ? "17" : networkCapabilities.hasTransport(5) ? "10" : networkCapabilities.hasTransport(6) ? "11" : "8";
        }
        return str;
    }

    @NotNull
    public static final String q() {
        int p = a.p();
        return p != 0 ? p != 1 ? "NIL" : z8.f5374b : ne.O0;
    }

    public static /* synthetic */ void r() {
    }

    public final boolean A() {
        return Build.VERSION.SDK_INT >= 31;
    }

    public final boolean B() {
        return Build.VERSION.SDK_INT >= 33;
    }

    public final boolean C() {
        return Build.VERSION.SDK_INT >= 34;
    }

    public final boolean D() {
        return Build.VERSION.SDK_INT >= 35;
    }

    public final boolean E() {
        return true;
    }

    public final boolean F() {
        return true;
    }

    public final boolean H() {
        return true;
    }

    public final boolean J() {
        return true;
    }

    public final int a(@Nullable Context context, boolean z) {
        if (context == null || z) {
            return 0;
        }
        int intValue = ((Number) f.getValue(this, f4345b[1])).intValue();
        int m = m();
        if (m <= 0) {
            return 0;
        }
        return (intValue * 100) / m;
    }

    @Nullable
    public final Pair<String, String> b() {
        Context d2 = Kb.d();
        if (d2 == null) {
            return null;
        }
        return Settings.Global.getInt(d2.getContentResolver(), "airplane_mode_on", 0) != 0 ? new Pair<>("d-airplane-m", "1") : new Pair<>("d-airplane-m", "0");
    }

    @NotNull
    public final Pair<String, String> c() {
        return h;
    }

    @Nullable
    public final Pair<String, String> d() {
        M();
        long j2 = c;
        if (j2 != -1) {
            return new Pair<>("d-av-disk", String.valueOf(j2));
        }
        return null;
    }

    public final long e() {
        return c;
    }

    @Nullable
    public final Pair<String, String> f() {
        Context d2 = Kb.d();
        if (d2 == null) {
            return null;
        }
        Intent a2 = C6083y2.a(d2, (BroadcastReceiver) null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        int i2 = -1;
        if (a2 != null) {
            i2 = a2.getIntExtra("status", -1);
        }
        return new Pair<>("d-bat-chrg", i2 == 2 ? "1" : "0");
    }

    @Nullable
    public final Pair<String, String> g() {
        Context d2 = Kb.d();
        Integer num = null;
        if (d2 == null) {
            return null;
        }
        Intent a2 = C6083y2.a(d2, (BroadcastReceiver) null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        if (a2 != null) {
            num = Integer.valueOf((int) (((float) (a2.getIntExtra("level", -1) * 100)) / ((float) a2.getIntExtra("scale", -1))));
        }
        return new Pair<>("d-bat-lev", "" + num);
    }

    @Nullable
    public final Pair<String, String> h() {
        Context d2 = Kb.d();
        if (d2 == null) {
            return null;
        }
        Object systemService = d2.getSystemService("power");
        C8255OooO0o0.OooOO0O(systemService, "null cannot be cast to non-null type android.os.PowerManager");
        return ((PowerManager) systemService).isPowerSaveMode() ? new Pair<>("d-bat-sav", "1") : new Pair<>("d-bat-sav", "0");
    }

    @Nullable
    public final Pair<String, String> i() {
        String str;
        int i2 = Resources.getSystem().getConfiguration().uiMode & 48;
        if (i2 == 16) {
            str = "0";
        } else if (i2 != 32) {
            return null;
        } else {
            str = "1";
        }
        return new Pair<>("d-drk-m", str);
    }

    @Nullable
    public final Pair<String, String> j() {
        Context d2 = Kb.d();
        if (d2 == null) {
            return null;
        }
        Object systemService = d2.getSystemService("notification");
        C8255OooO0o0.OooOO0O(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
        try {
            int currentInterruptionFilter = ((NotificationManager) systemService).getCurrentInterruptionFilter();
            return new Pair<>("d-dnd", (currentInterruptionFilter == 2 || currentInterruptionFilter == 3 || currentInterruptionFilter == 4) ? "1" : "0");
        } catch (Exception unused) {
            return null;
        }
    }

    @Nullable
    public final Pair<String, String> k() {
        ArrayList arrayList = new ArrayList();
        Context d2 = Kb.d();
        if (d2 == null) {
            return null;
        }
        Object systemService = d2.getSystemService("input_method");
        C8255OooO0o0.OooOO0O(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        InputMethodManager inputMethodManager = (InputMethodManager) systemService;
        List<InputMethodInfo> enabledInputMethodList = inputMethodManager.getEnabledInputMethodList();
        C8255OooO0o0.OooOO0o(enabledInputMethodList, "getEnabledInputMethodList(...)");
        for (InputMethodInfo enabledInputMethodSubtypeList : enabledInputMethodList) {
            List<InputMethodSubtype> enabledInputMethodSubtypeList2 = inputMethodManager.getEnabledInputMethodSubtypeList(enabledInputMethodSubtypeList, true);
            C8255OooO0o0.OooOO0o(enabledInputMethodSubtypeList2, "getEnabledInputMethodSubtypeList(...)");
            for (InputMethodSubtype next : enabledInputMethodSubtypeList2) {
                if (C8255OooO0o0.OooO0o(next.getMode(), "keyboard")) {
                    String languageTag = next.getLanguageTag();
                    C8255OooO0o0.OooOO0o(languageTag, "getLanguageTag(...)");
                    String language = languageTag.length() > 0 ? Locale.forLanguageTag(next.getLanguageTag()).getLanguage() : new Locale(next.getLocale()).getLanguage();
                    C8255OooO0o0.OooOO0(language);
                    if (language.length() > 0) {
                        arrayList.add(language);
                    }
                }
            }
        }
        String jSONArray = new JSONArray(arrayList).toString();
        C8255OooO0o0.OooOO0o(jSONArray, "toString(...)");
        return new Pair<>("d-key-lang", jSONArray);
    }

    @NotNull
    public final String l() {
        return i;
    }

    public final int m() {
        return ((Number) e.getValue(this, f4345b[0])).intValue();
    }

    @NotNull
    public final String n() {
        return j;
    }

    public final int p() {
        String o = o();
        if (C8337OooOOo0.o0ooOOo(o, "0", false)) {
            return 0;
        }
        return C8337OooOOo0.o0ooOOo(o, "1", false) ? 1 : 2;
    }

    @NotNull
    public final String s() {
        return g;
    }

    @Nullable
    public final Pair<String, String> t() {
        Q();
        String str = d;
        if (str != null) {
            return new Pair<>("d-tot-disk", str);
        }
        return null;
    }

    @Nullable
    public final Pair<String, String> u() {
        Context d2 = Kb.d();
        if (d2 == null) {
            return null;
        }
        Intent a2 = C6083y2.a(d2, (BroadcastReceiver) null, new IntentFilter("android.intent.action.HEADSET_PLUG"));
        return (a2 == null || a2.getIntExtra("state", 0) != 1) ? new Pair<>("d-w-h", "0") : new Pair<>("d-w-h", "1");
    }

    public final void v() {
        d();
        t();
        m();
    }

    public final boolean w() {
        return true;
    }

    public final boolean x() {
        return true;
    }

    public final boolean y() {
        return Build.VERSION.SDK_INT >= 29;
    }

    public final boolean z() {
        return Build.VERSION.SDK_INT >= 30;
    }

    @NotNull
    public final String a(@NotNull Context context) {
        C8255OooO0o0.OooOOO0(context, "context");
        Object systemService = context.getSystemService("phone");
        String str = null;
        TelephonyManager telephonyManager = systemService instanceof TelephonyManager ? (TelephonyManager) systemService : null;
        if (telephonyManager != null) {
            str = telephonyManager.getNetworkOperatorName();
        }
        return str == null ? "" : str;
    }

    @NotNull
    public final Map<String, String> a(boolean z) {
        HashMap hashMap = new HashMap();
        try {
            hashMap.put("os-v", g);
            String str = Build.BRAND;
            C8255OooO0o0.OooOO0o(str, "BRAND");
            hashMap.put("d-brand-name", str);
            hashMap.put("d-manufacturer-name", i);
            hashMap.put("d-model-name", j);
            hashMap.put("d-nettype-raw", o());
            String locale = Locale.getDefault().toString();
            C8255OooO0o0.OooOO0o(locale, "toString(...)");
            hashMap.put("d-localization", locale);
            String language = Locale.getDefault().getLanguage();
            C8255OooO0o0.OooOO0o(language, "getLanguage(...)");
            hashMap.put("d-language", language);
            hashMap.put("d-media-volume", String.valueOf(a(Kb.d(), z)));
        } catch (Exception unused) {
        }
        return hashMap;
    }

    @NotNull
    public final B3 a() {
        Runtime runtime = Runtime.getRuntime();
        long maxMemory = runtime.maxMemory();
        long freeMemory = runtime.freeMemory();
        return new B3(maxMemory, freeMemory, maxMemory - freeMemory);
    }
}
