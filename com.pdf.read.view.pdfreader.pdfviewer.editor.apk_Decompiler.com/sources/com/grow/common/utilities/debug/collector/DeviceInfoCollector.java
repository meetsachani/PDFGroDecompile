package com.grow.common.utilities.debug.collector;

import android.app.ActivityManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.os.Build;
import android.provider.Settings;
import androidx.annotation.Keep;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.grow.common.utilities.debug.model.DeviceInfo;
import java.util.Locale;
import java.util.TimeZone;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

@Keep
public final class DeviceInfoCollector {
    @NotNull
    private final Context context;

    public DeviceInfoCollector(@NotNull Context context2) {
        C8255OooO0o0.OooOOO0(context2, "context");
        this.context = context2;
    }

    private final String getAppName() {
        PackageManager packageManager = this.context.getPackageManager();
        ApplicationInfo applicationInfo = packageManager.getApplicationInfo(this.context.getPackageName(), 0);
        C8255OooO0o0.OooOO0o(applicationInfo, "getApplicationInfo(...)");
        return packageManager.getApplicationLabel(applicationInfo).toString();
    }

    private final long getAvailableMemory() {
        Object systemService = this.context.getSystemService("activity");
        C8255OooO0o0.OooOO0O(systemService, "null cannot be cast to non-null type android.app.ActivityManager");
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        ((ActivityManager) systemService).getMemoryInfo(memoryInfo);
        return memoryInfo.availMem;
    }

    private final int getBatteryLevel() {
        Intent registerReceiver = this.context.registerReceiver((BroadcastReceiver) null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        int intExtra = registerReceiver != null ? registerReceiver.getIntExtra("level", -1) : -1;
        int intExtra2 = registerReceiver != null ? registerReceiver.getIntExtra("scale", -1) : -1;
        if (intExtra == -1 || intExtra2 == -1) {
            return -1;
        }
        return (int) ((((float) intExtra) / ((float) intExtra2)) * ((float) 100));
    }

    private final String getBuildType() {
        return DeviceInfo.BUILD_TYPE_DEBUG;
    }

    private final String getDeviceId() {
        String string = Settings.Secure.getString(this.context.getContentResolver(), "android_id");
        C8255OooO0o0.OooOO0o(string, "getString(...)");
        return string;
    }

    private final String getInstallSource() {
        return Build.VERSION.SDK_INT >= 30 ? this.context.getPackageManager().getInstallSourceInfo(this.context.getPackageName()).getInstallingPackageName() : this.context.getPackageManager().getInstallerPackageName(this.context.getPackageName());
    }

    private final String getNetworkType() {
        NetworkCapabilities networkCapabilities;
        Object systemService = this.context.getSystemService("connectivity");
        C8255OooO0o0.OooOO0O(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
        ConnectivityManager connectivityManager = (ConnectivityManager) systemService;
        Network activeNetwork = connectivityManager.getActiveNetwork();
        return (activeNetwork == null || (networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork)) == null) ? "None" : networkCapabilities.hasTransport(1) ? DeviceInfo.NETWORK_TYPE_WIFI : networkCapabilities.hasTransport(0) ? DeviceInfo.NETWORK_TYPE_MOBILE : "Unknown";
    }

    private final float getScreenDensity() {
        return this.context.getResources().getDisplayMetrics().density;
    }

    private final long getTotalMemory() {
        Object systemService = this.context.getSystemService("activity");
        C8255OooO0o0.OooOO0O(systemService, "null cannot be cast to non-null type android.app.ActivityManager");
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        ((ActivityManager) systemService).getMemoryInfo(memoryInfo);
        return memoryInfo.totalMem;
    }

    private final boolean isDebugBuild() {
        ApplicationInfo applicationInfo = this.context.getPackageManager().getApplicationInfo(this.context.getPackageName(), 0);
        C8255OooO0o0.OooOO0o(applicationInfo, "getApplicationInfo(...)");
        return (applicationInfo.flags & 2) != 0;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:15:0x005e, code lost:
        if (oOOO0O0O.oO0oOo00.C8337OooOOo0.o0ooOOo(r0, "generic", false) == false) goto L_0x0060;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final boolean isEmulator() {
        /*
            r5 = this;
            java.lang.String r0 = android.os.Build.FINGERPRINT
            java.lang.String r1 = "FINGERPRINT"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r0, r1)
            java.lang.String r1 = "generic"
            r2 = 0
            boolean r3 = oOOO0O0O.oO0oOo00.C8337OooOOo0.o0ooOOo(r0, r1, r2)
            if (r3 != 0) goto L_0x0068
            java.lang.String r3 = "unknown"
            boolean r0 = oOOO0O0O.oO0oOo00.C8337OooOOo0.o0ooOOo(r0, r3, r2)
            if (r0 != 0) goto L_0x0068
            java.lang.String r0 = android.os.Build.MODEL
            java.lang.String r3 = "MODEL"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r0, r3)
            java.lang.String r3 = "google_sdk"
            boolean r4 = oOOO0O0O.oO0oOo00.OooOO0.o0Oo0oo(r0, r3, r2)
            if (r4 != 0) goto L_0x0068
            java.lang.String r4 = "Emulator"
            boolean r4 = oOOO0O0O.oO0oOo00.OooOO0.o0Oo0oo(r0, r4, r2)
            if (r4 != 0) goto L_0x0068
            java.lang.String r4 = "Android SDK built for x86"
            boolean r0 = oOOO0O0O.oO0oOo00.OooOO0.o0Oo0oo(r0, r4, r2)
            if (r0 != 0) goto L_0x0068
            java.lang.String r0 = android.os.Build.MANUFACTURER
            java.lang.String r4 = "MANUFACTURER"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r0, r4)
            java.lang.String r4 = "Genymotion"
            boolean r0 = oOOO0O0O.oO0oOo00.OooOO0.o0Oo0oo(r0, r4, r2)
            if (r0 != 0) goto L_0x0068
            java.lang.String r0 = android.os.Build.BRAND
            java.lang.String r4 = "BRAND"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r0, r4)
            boolean r0 = oOOO0O0O.oO0oOo00.C8337OooOOo0.o0ooOOo(r0, r1, r2)
            if (r0 == 0) goto L_0x0060
            java.lang.String r0 = android.os.Build.DEVICE
            java.lang.String r4 = "DEVICE"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r0, r4)
            boolean r0 = oOOO0O0O.oO0oOo00.C8337OooOOo0.o0ooOOo(r0, r1, r2)
            if (r0 != 0) goto L_0x0068
        L_0x0060:
            java.lang.String r0 = android.os.Build.PRODUCT
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L_0x0069
        L_0x0068:
            r2 = 1
        L_0x0069:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.grow.common.utilities.debug.collector.DeviceInfoCollector.isEmulator():boolean");
    }

    @NotNull
    public final DeviceInfo collectDeviceInfo() {
        PackageInfo packageInfo = this.context.getPackageManager().getPackageInfo(this.context.getPackageName(), 0);
        String appName = getAppName();
        String str = packageInfo.versionName;
        if (str == null) {
            str = "Unknown";
        }
        String str2 = str;
        int i = Build.VERSION.SDK_INT;
        long longVersionCode = packageInfo.getLongVersionCode();
        String buildType = getBuildType();
        String packageName = this.context.getPackageName();
        String str3 = packageName;
        C8255OooO0o0.OooOO0o(packageName, "getPackageName(...)");
        String str4 = Build.MANUFACTURER;
        String str5 = str4;
        String OooO0oo = C0810OooO0o.OooO0oo(str4, MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR, Build.MODEL);
        String valueOf = String.valueOf(Build.VERSION.RELEASE);
        C8255OooO0o0.OooOO0o(str4, "MANUFACTURER");
        String str6 = Build.BRAND;
        String str7 = str6;
        C8255OooO0o0.OooOO0o(str6, "BRAND");
        float screenDensity = getScreenDensity();
        long availableMemory = getAvailableMemory();
        long totalMemory = getTotalMemory();
        int batteryLevel = getBatteryLevel();
        String networkType = getNetworkType();
        boolean isEmulator = isEmulator();
        String deviceId = getDeviceId();
        String locale = Locale.getDefault().toString();
        C8255OooO0o0.OooOO0o(locale, "toString(...)");
        String id = TimeZone.getDefault().getID();
        C8255OooO0o0.OooOO0o(id, "getID(...)");
        return new DeviceInfo(appName, str2, longVersionCode, buildType, str3, OooO0oo, valueOf, i, str5, str7, screenDensity, availableMemory, totalMemory, batteryLevel, networkType, isEmulator, deviceId, locale, id, getInstallSource(), packageInfo.firstInstallTime, packageInfo.lastUpdateTime);
    }
}
