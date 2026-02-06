package com.pgl.ssdk;

import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.sdk.AppLovinMediationProvider;
import java.io.File;
import java.io.FileFilter;
import java.util.HashMap;
import java.util.regex.Pattern;
import org.json.JSONObject;

public class c0 {
    private static final FileFilter a = new a();

    public static class a implements FileFilter {
        public boolean accept(File file) {
            return Pattern.matches("cpu[0-9]", file.getName());
        }
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(6:0|(8:1|2|3|4|5|6|7|8)|19|20|(1:23)(2:24|25)|(1:(0))) */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x001c, code lost:
        if (r1 != null) goto L_0x001f;
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:19:0x001f */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x0019 A[SYNTHETIC, Splitter:B:15:0x0019] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static java.lang.String a(java.lang.String r2) {
        /*
            r0 = 0
            java.io.FileReader r1 = new java.io.FileReader     // Catch:{ all -> 0x0015 }
            r1.<init>(r2)     // Catch:{ all -> 0x0015 }
            java.io.BufferedReader r2 = new java.io.BufferedReader     // Catch:{ all -> 0x0013 }
            r2.<init>(r1)     // Catch:{ all -> 0x0013 }
            java.lang.String r0 = r2.readLine()     // Catch:{ all -> 0x0017 }
            r2.close()     // Catch:{ all -> 0x001f }
            goto L_0x001f
        L_0x0013:
            r2 = r0
            goto L_0x0017
        L_0x0015:
            r2 = r0
            r1 = r2
        L_0x0017:
            if (r2 == 0) goto L_0x001c
            r2.close()     // Catch:{ all -> 0x001c }
        L_0x001c:
            if (r1 != 0) goto L_0x001f
            goto L_0x0022
        L_0x001f:
            r1.close()     // Catch:{ all -> 0x0022 }
        L_0x0022:
            if (r0 != 0) goto L_0x0027
            java.lang.String r2 = "0"
            return r2
        L_0x0027:
            java.lang.String r2 = r0.trim()
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pgl.ssdk.c0.a(java.lang.String):java.lang.String");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:25:0x0046, code lost:
        if (r2 != null) goto L_0x0049;
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:27:0x0049 */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x0043 A[SYNTHETIC, Splitter:B:23:0x0043] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static java.util.HashMap<java.lang.String, java.lang.String> b() {
        /*
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            r1 = 0
            java.io.FileReader r2 = new java.io.FileReader     // Catch:{ all -> 0x0040 }
            java.lang.String r3 = "/proc/cpuinfo"
            r2.<init>(r3)     // Catch:{ all -> 0x0040 }
            java.io.BufferedReader r3 = new java.io.BufferedReader     // Catch:{ all -> 0x0041 }
            r3.<init>(r2)     // Catch:{ all -> 0x0041 }
        L_0x0012:
            java.lang.String r1 = r3.readLine()     // Catch:{ all -> 0x003e }
            if (r1 != 0) goto L_0x001c
            r3.close()     // Catch:{ all -> 0x0049 }
            goto L_0x0049
        L_0x001c:
            java.lang.String r4 = ":"
            r5 = 2
            java.lang.String[] r1 = r1.split(r4, r5)     // Catch:{ all -> 0x003e }
            int r4 = r1.length     // Catch:{ all -> 0x003e }
            if (r4 < r5) goto L_0x0012
            r4 = 0
            r4 = r1[r4]     // Catch:{ all -> 0x003e }
            java.lang.String r4 = r4.trim()     // Catch:{ all -> 0x003e }
            r5 = 1
            r1 = r1[r5]     // Catch:{ all -> 0x003e }
            java.lang.String r1 = r1.trim()     // Catch:{ all -> 0x003e }
            java.lang.Object r5 = r0.get(r4)     // Catch:{ all -> 0x003e }
            if (r5 != 0) goto L_0x0012
            r0.put(r4, r1)     // Catch:{ all -> 0x003e }
            goto L_0x0012
        L_0x003e:
            r1 = r3
            goto L_0x0041
        L_0x0040:
            r2 = r1
        L_0x0041:
            if (r1 == 0) goto L_0x0046
            r1.close()     // Catch:{ all -> 0x0046 }
        L_0x0046:
            if (r2 != 0) goto L_0x0049
            goto L_0x004c
        L_0x0049:
            r2.close()     // Catch:{ all -> 0x004c }
        L_0x004c:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pgl.ssdk.c0.b():java.util.HashMap");
    }

    public static String c() {
        JSONObject jSONObject = new JSONObject();
        try {
            HashMap<String, String> b2 = b();
            jSONObject.put("core", a());
            jSONObject.put("hw", a(b2, "Hardware"));
            jSONObject.put(AppLovinMediationProvider.MAX, a("/sys/devices/system/cpu/cpu0/cpufreq/cpuinfo_max_freq"));
            jSONObject.put("min", a("/sys/devices/system/cpu/cpu0/cpufreq/cpuinfo_min_freq"));
            jSONObject.put("ft", a(b2, "Features"));
        } catch (Throwable unused) {
        }
        String jSONObject2 = jSONObject.toString();
        return jSONObject2 == null ? JsonUtils.EMPTY_JSON : jSONObject2.trim();
    }

    private static String a(HashMap<String, String> hashMap, String str) {
        String str2;
        try {
            str2 = hashMap.get(str);
        } catch (Throwable unused) {
            str2 = null;
        }
        if (str2 == null) {
            return "";
        }
        return str2.trim();
    }

    private static int a() {
        try {
            return new File("/sys/devices/system/cpu/").listFiles(a).length;
        } catch (Throwable unused) {
            return -1;
        }
    }
}
