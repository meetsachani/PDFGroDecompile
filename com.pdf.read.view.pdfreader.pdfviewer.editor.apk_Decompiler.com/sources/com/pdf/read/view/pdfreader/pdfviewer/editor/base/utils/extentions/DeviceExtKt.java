package com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.extentions;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Build;
import androidx.annotation.Keep;
import com.google.gson.Gson;
import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.preferences.PreferenceHolder;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import kotlin.Pair;
import oOOO0O0O.o.eyd3OXAZgV;
import oOOO0O0O.o000OOo0.Wja3o2vx62;
import oOOO0O0O.o0ooooO0.C7139DxDJysLV5r;
import oOOO0O0O.oO0oO0.C8181OooOO0o;
import oOOO0O0O.oO0oO0.OooOO0O;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOo00.OooOO0;
import org.jetbrains.annotations.NotNull;

public final class DeviceExtKt {
    @NotNull
    private static final List<String> DEFAULT_OVERLAY_UNSUPPORTED_DEVICES = OooOO0O.o00Ooo("poco_2312bpc51h", "redmi_23129rn51h");
    public static final /* synthetic */ int HISPj7KHQ7 = 0;
    private static final boolean isAndroid10Plus;
    private static final boolean isAndroid11Plus;
    private static final boolean isAndroid12Plus;
    private static final boolean isAndroid12_v2Plus;
    private static final boolean isAndroid13Plus;
    private static final boolean isAndroid14Plus;
    private static final boolean isAndroid8Plus = true;
    private static final boolean isAndroid8_1Plus = true;
    private static final boolean isAndroid9Plus = true;

    static {
        int i = Build.VERSION.SDK_INT;
        boolean z = true;
        isAndroid10Plus = i >= 29;
        isAndroid11Plus = i >= 30;
        isAndroid12Plus = i >= 31;
        isAndroid12_v2Plus = i >= 32;
        isAndroid13Plus = i >= 33;
        if (i < 34) {
            z = false;
        }
        isAndroid14Plus = z;
    }

    public static final boolean BsUTWEAMAI() {
        return isAndroid11Plus;
    }

    public static final boolean DxDJysLV5r() {
        return isAndroid10Plus;
    }

    public static final String HISPj7KHQ7(long j) {
        long j2 = j / ((long) 1048576);
        long j3 = (long) 1024;
        long j4 = j2 / j3;
        long j5 = j2 % j3;
        int i = (j4 > 0 ? 1 : (j4 == 0 ? 0 : -1));
        if (i > 0 && j5 > 0) {
            return j4 + '.' + j5 + " GB";
        } else if (i > 0) {
            return j4 + " GB";
        } else {
            return j5 + " MB";
        }
    }

    public static final boolean OooO00o(Context context) {
        C8255OooO0o0.OooOOO0(context, "<this>");
        return (context.getResources().getConfiguration().uiMode & 48) == 32;
    }

    public static final boolean OooO0O0(int i, Context context) {
        if (context == null) {
            return false;
        }
        try {
            PreferenceHolder preferenceHolder = PreferenceHolder.INSTANCE;
            int deviceTotalRam = preferenceHolder.getDeviceTotalRam(context);
            if (deviceTotalRam <= 0) {
                ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
                ActivityManager activityManager = (ActivityManager) Wja3o2vx62.getSystemService(context, ActivityManager.class);
                if (activityManager == null) {
                    return false;
                }
                activityManager.getMemoryInfo(memoryInfo);
                long j = ((memoryInfo.totalMem / ((long) 1048576)) / ((long) 1024)) + 1;
                preferenceHolder.setDeviceTotalRam(context, (int) j);
                if (j <= ((long) i)) {
                    return false;
                }
            } else if (deviceTotalRam <= i) {
                return false;
            }
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    public static final boolean OooO0OO(Context context) {
        return OooO0O0(2, context) && isAndroid9Plus;
    }

    public static final boolean OooO0Oo() {
        List list;
        String lowerCase = (getDeviceBrand() + '_' + getDeviceModel()).toLowerCase(Locale.ROOT);
        C8255OooO0o0.OooOO0o(lowerCase, "toLowerCase(...)");
        String OooO0oo = eyd3OXAZgV.BsUTWEAMAI().OooO0oo("overlay_unsupported_devices");
        if (!OooOO0.o0000Ooo(OooO0oo)) {
            try {
                Iterable iterable = (List) new Gson().fromJson(OooO0oo, new DeviceExtKt$requireFullScreenIntent$devices$1().getType());
                if (iterable != null) {
                    Iterable<String> iterable2 = iterable;
                    list = new ArrayList(C8181OooOO0o.o0ooOO0(iterable2, 10));
                    for (String lowerCase2 : iterable2) {
                        String lowerCase3 = lowerCase2.toLowerCase(Locale.ROOT);
                        C8255OooO0o0.OooOO0o(lowerCase3, "toLowerCase(...)");
                        list.add(OooOO0.o0000ooO(lowerCase3).toString());
                    }
                } else {
                    list = DEFAULT_OVERLAY_UNSUPPORTED_DEVICES;
                }
            } catch (Exception unused) {
                Iterable<String> iterable3 = DEFAULT_OVERLAY_UNSUPPORTED_DEVICES;
                if (!(iterable3 instanceof Collection) || !((Collection) iterable3).isEmpty()) {
                    for (String OooO0o : iterable3) {
                        if (C8255OooO0o0.OooO0o(OooO0o, lowerCase)) {
                            return true;
                        }
                    }
                }
                return false;
            }
        } else {
            list = DEFAULT_OVERLAY_UNSUPPORTED_DEVICES;
        }
        Iterable<String> iterable4 = list;
        if (!(iterable4 instanceof Collection) || !((Collection) iterable4).isEmpty()) {
            for (String OooO0o2 : iterable4) {
                if (C8255OooO0o0.OooO0o(OooO0o2, lowerCase)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static final boolean OyIbF7L6XB(Context context) {
        return OooO0O0(3, context) && isAndroid9Plus && eyd3OXAZgV.Wja3o2vx62().getCallerSdk();
    }

    public static final boolean R7N8DF4OVS() {
        return isAndroid12Plus;
    }

    public static final boolean SJowARcXwM() {
        return isAndroid8Plus;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:20:0x0053, code lost:
        r6 = HISPj7KHQ7(((long) (r6 = (r6 = r6.getProcessMemoryInfo(new int[]{r2}))[0]).getTotalPss()) * okhttp3.internal.ws.RealWebSocket.DEFAULT_MINIMUM_DEFLATE_SIZE);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.lang.String Wja3o2vx62(android.content.Context r6) {
        /*
            java.lang.String r0 = ""
            if (r6 == 0) goto L_0x0064
            java.lang.Class<android.app.ActivityManager> r1 = android.app.ActivityManager.class
            java.lang.Object r2 = oOOO0O0O.o000OOo0.Wja3o2vx62.getSystemService(r6, r1)
            android.app.ActivityManager r2 = (android.app.ActivityManager) r2
            if (r2 == 0) goto L_0x0064
            java.util.List r2 = r2.getRunningAppProcesses()
            if (r2 == 0) goto L_0x0064
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            java.util.Iterator r2 = r2.iterator()
        L_0x001a:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L_0x0034
            java.lang.Object r3 = r2.next()
            r4 = r3
            android.app.ActivityManager$RunningAppProcessInfo r4 = (android.app.ActivityManager.RunningAppProcessInfo) r4
            java.lang.String r4 = r4.processName
            java.lang.String r5 = r6.getPackageName()
            boolean r4 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r4, r5)
            if (r4 == 0) goto L_0x001a
            goto L_0x0035
        L_0x0034:
            r3 = 0
        L_0x0035:
            android.app.ActivityManager$RunningAppProcessInfo r3 = (android.app.ActivityManager.RunningAppProcessInfo) r3
            if (r3 == 0) goto L_0x0064
            int r2 = r3.pid
            java.lang.Object r6 = oOOO0O0O.o000OOo0.Wja3o2vx62.getSystemService(r6, r1)
            android.app.ActivityManager r6 = (android.app.ActivityManager) r6
            if (r6 == 0) goto L_0x0064
            int[] r1 = new int[]{r2}
            android.os.Debug$MemoryInfo[] r6 = r6.getProcessMemoryInfo(r1)
            if (r6 == 0) goto L_0x0064
            r1 = 0
            r6 = r6[r1]
            if (r6 != 0) goto L_0x0053
            goto L_0x0064
        L_0x0053:
            int r6 = r6.getTotalPss()
            long r1 = (long) r6
            r3 = 1024(0x400, double:5.06E-321)
            long r1 = r1 * r3
            java.lang.String r6 = HISPj7KHQ7(r1)
            if (r6 != 0) goto L_0x0062
            goto L_0x0064
        L_0x0062:
            r0 = r6
        L_0x0064:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.extentions.DeviceExtKt.Wja3o2vx62(android.content.Context):java.lang.String");
    }

    public static final boolean cWbN6pumKk() {
        return isAndroid13Plus;
    }

    public static final Pair eyd3OXAZgV(Context context) {
        if (context == null) {
            return new Pair("", "");
        }
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        ActivityManager activityManager = (ActivityManager) Wja3o2vx62.getSystemService(context, ActivityManager.class);
        if (activityManager == null) {
            return new Pair("", "");
        }
        activityManager.getMemoryInfo(memoryInfo);
        return new Pair(HISPj7KHQ7(memoryInfo.totalMem), HISPj7KHQ7(memoryInfo.availMem));
    }

    @NotNull
    @Keep
    public static final String getDeviceBrand() {
        String lowerCase = C6887OooO0oo.Oooo0(Build.BRAND, new C7139DxDJysLV5r(22)).toLowerCase(Locale.ROOT);
        C8255OooO0o0.OooOO0o(lowerCase, "toLowerCase(...)");
        return lowerCase;
    }

    @NotNull
    @Keep
    public static final String getDeviceManufacture() {
        String lowerCase = C6887OooO0oo.Oooo0(Build.MANUFACTURER, new C7139DxDJysLV5r(22)).toLowerCase(Locale.ROOT);
        C8255OooO0o0.OooOO0o(lowerCase, "toLowerCase(...)");
        return lowerCase;
    }

    @NotNull
    @Keep
    public static final String getDeviceModel() {
        String lowerCase = C6887OooO0oo.Oooo0(Build.MODEL, new C7139DxDJysLV5r(22)).toLowerCase(Locale.ROOT);
        C8255OooO0o0.OooOO0o(lowerCase, "toLowerCase(...)");
        return lowerCase;
    }
}
