package com.apm.insight.l;

import android.os.Build;
import android.text.TextUtils;
import com.apm.insight.a;
import com.apm.insight.k.e;
import java.io.BufferedReader;
import java.io.Closeable;
import java.io.File;
import java.io.FilenameFilter;
import java.io.InputStreamReader;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class d {
    private static boolean a = false;

    /* renamed from: b  reason: collision with root package name */
    private static int f3212b = -1;
    private static final Pattern c = Pattern.compile("^0-([\\d]+)$");

    public static boolean a(String str) {
        if (TextUtils.isEmpty(str)) {
            str = b("ro.build.version.emui");
        }
        if (TextUtils.isEmpty(str) || !str.toLowerCase(Locale.getDefault()).startsWith("emotionui")) {
            return e();
        }
        return true;
    }

    private static String b(String str) {
        BufferedReader bufferedReader;
        String str2 = null;
        try {
            bufferedReader = new BufferedReader(new InputStreamReader(Runtime.getRuntime().exec("getprop ".concat(String.valueOf(str))).getInputStream()), 1024);
            try {
                str2 = bufferedReader.readLine();
                bufferedReader.close();
                a.a((Closeable) bufferedReader);
                return str2;
            } catch (Throwable unused) {
                a.a((Closeable) bufferedReader);
                return str2;
            }
        } catch (Throwable unused2) {
            bufferedReader = null;
            a.a((Closeable) bufferedReader);
            return str2;
        }
    }

    public static boolean c() {
        return Build.DISPLAY.contains("Flyme") || Build.USER.equals("flyme");
    }

    public static int d() {
        int i = f3212b;
        if (i > 0) {
            return i;
        }
        int c2 = c("/sys/devices/system/cpu/possible");
        if (c2 <= 0) {
            c2 = c("/sys/devices/system/cpu/present");
        }
        if (c2 <= 0) {
            c2 = e("/sys/devices/system/cpu/");
        }
        if (c2 <= 0) {
            c2 = Runtime.getRuntime().availableProcessors();
        }
        if (c2 <= 0) {
            c2 = 1;
        }
        f3212b = c2;
        return c2;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:7:0x0017, code lost:
        if (r1.toLowerCase(java.util.Locale.getDefault()).startsWith("huawei") == false) goto L_0x0019;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static boolean e() {
        /*
            r0 = 0
            java.lang.String r1 = android.os.Build.BRAND     // Catch:{ all -> 0x0030 }
            boolean r2 = android.text.TextUtils.isEmpty(r1)     // Catch:{ all -> 0x0030 }
            java.lang.String r3 = "huawei"
            if (r2 != 0) goto L_0x0019
            java.util.Locale r2 = java.util.Locale.getDefault()     // Catch:{ all -> 0x0030 }
            java.lang.String r1 = r1.toLowerCase(r2)     // Catch:{ all -> 0x0030 }
            boolean r1 = r1.startsWith(r3)     // Catch:{ all -> 0x0030 }
            if (r1 != 0) goto L_0x002f
        L_0x0019:
            java.lang.String r1 = android.os.Build.MANUFACTURER     // Catch:{ all -> 0x0030 }
            boolean r2 = android.text.TextUtils.isEmpty(r1)     // Catch:{ all -> 0x0030 }
            if (r2 != 0) goto L_0x0030
            java.util.Locale r2 = java.util.Locale.getDefault()     // Catch:{ all -> 0x0030 }
            java.lang.String r1 = r1.toLowerCase(r2)     // Catch:{ all -> 0x0030 }
            boolean r1 = r1.startsWith(r3)     // Catch:{ all -> 0x0030 }
            if (r1 == 0) goto L_0x0030
        L_0x002f:
            r0 = 1
        L_0x0030:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.apm.insight.l.d.e():boolean");
    }

    /* JADX WARNING: Removed duplicated region for block: B:18:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static int c(java.lang.String r2) {
        /*
            java.io.FileInputStream r0 = new java.io.FileInputStream     // Catch:{ all -> 0x0021 }
            r0.<init>(r2)     // Catch:{ all -> 0x0021 }
            java.io.BufferedReader r2 = new java.io.BufferedReader     // Catch:{ all -> 0x0021 }
            java.io.InputStreamReader r1 = new java.io.InputStreamReader     // Catch:{ all -> 0x0021 }
            r1.<init>(r0)     // Catch:{ all -> 0x0021 }
            r2.<init>(r1)     // Catch:{ all -> 0x0021 }
            java.lang.String r0 = r2.readLine()     // Catch:{ all -> 0x0022 }
            if (r0 == 0) goto L_0x001d
            int r0 = d(r0)     // Catch:{ all -> 0x0022 }
            r2.close()     // Catch:{ IOException -> 0x001c }
        L_0x001c:
            return r0
        L_0x001d:
            r2.close()     // Catch:{ IOException -> 0x0025 }
            goto L_0x0025
        L_0x0021:
            r2 = 0
        L_0x0022:
            if (r2 == 0) goto L_0x0025
            goto L_0x001d
        L_0x0025:
            r2 = -1
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.apm.insight.l.d.c(java.lang.String):int");
    }

    private static int e(String str) {
        try {
            File[] listFiles = new File(str).listFiles(new FilenameFilter() {
                private final Pattern a = Pattern.compile("^cpu[\\d]+$");

                public final boolean accept(File file, String str) {
                    return this.a.matcher(str).matches();
                }
            });
            if (listFiles == null || listFiles.length <= 0) {
                return -1;
            }
            return listFiles.length;
        } catch (Throwable unused) {
            return -1;
        }
    }

    public static String a() {
        return b("ro.build.version.emui");
    }

    public static boolean b() {
        if (!a) {
            try {
                Class.forName("miui.os.Build");
                e.a = true;
                a = true;
                return true;
            } catch (Exception unused) {
                a = true;
            }
        }
        return e.a;
    }

    private static int d(String str) {
        Matcher matcher = c.matcher(str);
        if (matcher.matches()) {
            try {
                return Integer.parseInt(matcher.group(1)) + 1;
            } catch (NumberFormatException unused) {
            }
        }
        return -1;
    }
}
