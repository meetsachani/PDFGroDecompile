package com.facebook.appevents.internal;

import android.app.Activity;
import android.content.Context;
import android.content.pm.PackageManager;
import android.view.View;
import android.view.Window;
import com.facebook.FacebookSdk;
import com.facebook.internal.Utility;
import com.facebook.internal.instrument.crashshield.CrashShieldHandler;
import java.text.NumberFormat;
import java.text.ParseException;
import java.util.Arrays;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class AppEventUtility {
    @NotNull
    public static final AppEventUtility INSTANCE = new Object();
    @NotNull
    private static final String PRICE_REGEX = "[-+]*\\d+([.,]\\d+)*([.,]\\d+)?";

    public static final void assertIsMainThread() {
    }

    public static final void assertIsNotMainThread() {
    }

    @NotNull
    public static final String bytesToHex(@NotNull byte[] bArr) {
        C8255OooO0o0.OooOOO0(bArr, "bytes");
        StringBuffer stringBuffer = new StringBuffer();
        for (byte valueOf : bArr) {
            stringBuffer.append(String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(valueOf)}, 1)));
        }
        String stringBuffer2 = stringBuffer.toString();
        C8255OooO0o0.OooOO0o(stringBuffer2, "sb.toString()");
        return stringBuffer2;
    }

    @NotNull
    public static final String getAppVersion() {
        Context applicationContext = FacebookSdk.getApplicationContext();
        try {
            String str = applicationContext.getPackageManager().getPackageInfo(applicationContext.getPackageName(), 0).versionName;
            C8255OooO0o0.OooOO0o(str, "{\n      val packageInfo …ageInfo.versionName\n    }");
            return str;
        } catch (PackageManager.NameNotFoundException unused) {
            return "";
        }
    }

    @Nullable
    public static final View getRootView(@Nullable Activity activity) {
        Class<AppEventUtility> cls = AppEventUtility.class;
        if (CrashShieldHandler.isObjectCrashing(cls) || activity == null) {
            return null;
        }
        try {
            Window window = activity.getWindow();
            if (window == null) {
                return null;
            }
            return window.getDecorView().getRootView();
        } catch (Exception unused) {
            return null;
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, cls);
            return null;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:15:0x005e, code lost:
        if (oOOO0O0O.oO0oOo00.C8337OooOOo0.o0ooOOo(r0, "generic", false) == false) goto L_0x0060;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final boolean isEmulator() {
        /*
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
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.appevents.internal.AppEventUtility.isEmulator():boolean");
    }

    public static final double normalizePrice(@Nullable String str) {
        try {
            Matcher matcher = Pattern.compile(PRICE_REGEX, 8).matcher(str);
            if (!matcher.find()) {
                return 0.0d;
            }
            return NumberFormat.getNumberInstance(Utility.getCurrentLocale()).parse(matcher.group(0)).doubleValue();
        } catch (ParseException unused) {
            return 0.0d;
        }
    }
}
