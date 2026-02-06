package com.bytedance.sdk.openadsdk.utils;

import android.os.Build;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.core.VH;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO0OooOO.C8024DxDJysLV5r;

public class SSI {
    private static final CharSequence EM = "funtouch";
    private static final CharSequence Eq = "amigo";
    public static boolean Is = false;
    /* access modifiers changed from: private */
    public static final ConcurrentHashMap<String, String> bTR = new ConcurrentHashMap<>();
    private static String eV = null;
    private static int rJU = Integer.MAX_VALUE;
    public static boolean vDE = false;

    public static class Is implements Callable<String> {
        private final String Is;

        public Is(String str) {
            this.Is = str;
        }

        /* renamed from: Is */
        public String call() throws Exception {
            String str = (String) SSI.bTR.get(this.Is);
            if (str != null) {
                return str;
            }
            System.currentTimeMillis();
            String vDE = SSI.Eq(this.Is);
            System.currentTimeMillis();
            if (vDE != null) {
                SSI.bTR.put(this.Is, vDE);
            }
            return vDE;
        }
    }

    public static String Bm() {
        return EM("ro.build.version.emui");
    }

    public static boolean Da() {
        String str = Build.DISPLAY;
        return !TextUtils.isEmpty(str) && str.toLowerCase().contains(Eq);
    }

    public static String Dv() {
        if (!ID()) {
            return "";
        }
        String bTR2 = sp.bTR("ro.build.version.kllkrom");
        return "coloros_" + EM(bTR2) + "_" + Build.DISPLAY;
    }

    public static boolean EM() {
        String str = Build.MANUFACTURER + Build.BRAND;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        String lowerCase = str.toLowerCase();
        if (lowerCase.contains(C8024DxDJysLV5r.o000o0OO) || lowerCase.contains("qiku")) {
            return true;
        }
        return false;
    }

    public static String Eq() {
        return EM("ro.build.uiversion") + "_" + Build.DISPLAY;
    }

    private static String HO() {
        if (sWS()) {
            return YWK();
        }
        if (eV()) {
            return eAq();
        }
        if (vDE()) {
            return uQ();
        }
        if (ID()) {
            return Dv();
        }
        String vZ = vZ();
        if (!TextUtils.isEmpty(vZ)) {
            return vZ;
        }
        if (bTR()) {
            return rJU();
        }
        if (Da()) {
            return VH();
        }
        if (EM()) {
            return Eq();
        }
        String nO = nO();
        return !TextUtils.isEmpty(nO) ? nO : Build.DISPLAY;
    }

    public static boolean ID() {
        if (rJU == Integer.MAX_VALUE) {
            String str = Build.MANUFACTURER;
            String bTR2 = sp.bTR("kllk");
            if (TextUtils.isEmpty(str) || !str.toLowerCase().contains(bTR2)) {
                rJU = 0;
            } else {
                rJU = 1;
            }
        }
        return rJU == 1;
    }

    public static String Is() {
        if (!TextUtils.isEmpty(eV)) {
            return eV;
        }
        String Is2 = VH.Is("sdk_local_rom_info", 604800000);
        eV = Is2;
        if (TextUtils.isEmpty(Is2)) {
            String HO = HO();
            eV = HO;
            VH.Is("sdk_local_rom_info", HO);
        }
        return eV;
    }

    public static boolean PLq() {
        return !TextUtils.isEmpty(EM("ro.letv.release.version"));
    }

    public static String VH() {
        return Build.DISPLAY + "_" + EM("ro.gn.sv.version");
    }

    public static String YWK() {
        if (sWS()) {
            try {
                return "smartisan_".concat(String.valueOf(EM("ro.smartisan.version")));
            } catch (Throwable unused) {
            }
        }
        return Build.DISPLAY;
    }

    public static boolean bTR() {
        String EM2 = EM("ro.vivo.os.build.display.id");
        return !TextUtils.isEmpty(EM2) && EM2.toLowerCase().contains(EM);
    }

    public static String eAq() {
        if (!eV()) {
            return "";
        }
        return "miui_" + EM("ro.miui.ui.version.name") + "_" + Build.VERSION.INCREMENTAL;
    }

    public static boolean eV() {
        if (!vDE) {
            try {
                Class.forName("miui.os.Build");
                Is = true;
                vDE = true;
                return true;
            } catch (Exception unused) {
                vDE = true;
            }
        }
        return Is;
    }

    public static String nO() {
        if (!PLq()) {
            return "";
        }
        return "eui_" + EM("ro.letv.release.version") + "_" + Build.DISPLAY;
    }

    public static String rJU() {
        return EM("ro.vivo.os.build.display.id") + "_" + EM("ro.vivo.product.version");
    }

    public static boolean sWS() {
        return "smartisan".equalsIgnoreCase(Build.MANUFACTURER) || "smartisan".equalsIgnoreCase(Build.BRAND);
    }

    public static String uQ() {
        String str = Build.DISPLAY;
        return (str == null || !str.toLowerCase().contains("flyme")) ? "" : str;
    }

    public static String vZ() {
        String Bm = Bm();
        if (Bm == null || !Bm.toLowerCase().contains("emotionui")) {
            return "";
        }
        StringBuilder OooOO0o = C2371HISPj7KHQ7.OooOO0o(Bm, "_");
        OooOO0o.append(Build.DISPLAY);
        return OooOO0o.toString();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:7:0x0013, code lost:
        if (r1.toLowerCase().startsWith("huawei") == false) goto L_0x0015;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static boolean ySz() {
        /*
            r0 = 0
            java.lang.String r1 = android.os.Build.BRAND     // Catch:{ all -> 0x0028 }
            boolean r2 = android.text.TextUtils.isEmpty(r1)     // Catch:{ all -> 0x0028 }
            java.lang.String r3 = "huawei"
            if (r2 != 0) goto L_0x0015
            java.lang.String r1 = r1.toLowerCase()     // Catch:{ all -> 0x0028 }
            boolean r1 = r1.startsWith(r3)     // Catch:{ all -> 0x0028 }
            if (r1 != 0) goto L_0x0027
        L_0x0015:
            java.lang.String r1 = android.os.Build.MANUFACTURER     // Catch:{ all -> 0x0028 }
            boolean r2 = android.text.TextUtils.isEmpty(r1)     // Catch:{ all -> 0x0028 }
            if (r2 != 0) goto L_0x0028
            java.lang.String r1 = r1.toLowerCase()     // Catch:{ all -> 0x0028 }
            boolean r1 = r1.startsWith(r3)     // Catch:{ all -> 0x0028 }
            if (r1 == 0) goto L_0x0028
        L_0x0027:
            r0 = 1
        L_0x0028:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.utils.SSI.ySz():boolean");
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x003d, code lost:
        r4 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x003e, code lost:
        r5 = null;
        r3 = r4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0041, code lost:
        r5 = null;
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x003d A[ExcHandler: all (r4v1 'th' java.lang.Throwable A[CUSTOM_DECLARE]), Splitter:B:1:0x0007] */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x0052 A[SYNTHETIC, Splitter:B:22:0x0052] */
    /* JADX WARNING: Removed duplicated region for block: B:40:0x006d A[SYNTHETIC, Splitter:B:40:0x006d] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.lang.String Eq(java.lang.String r8) {
        /*
            java.lang.String r0 = "Exception while closing InputStream"
            java.lang.String r1 = "ToolUtils"
            java.lang.String r2 = ""
            r3 = 0
            java.lang.Runtime r4 = java.lang.Runtime.getRuntime()     // Catch:{ IllegalThreadStateException -> 0x0067, all -> 0x003d }
            java.lang.String r5 = "getprop "
            java.lang.String r6 = java.lang.String.valueOf(r8)     // Catch:{ IllegalThreadStateException -> 0x0067, all -> 0x003d }
            java.lang.String r5 = r5.concat(r6)     // Catch:{ IllegalThreadStateException -> 0x0067, all -> 0x003d }
            java.lang.Process r4 = r4.exec(r5)     // Catch:{ IllegalThreadStateException -> 0x0067, all -> 0x003d }
            java.io.BufferedReader r5 = new java.io.BufferedReader     // Catch:{ IllegalThreadStateException -> 0x0041, all -> 0x003d }
            java.io.InputStreamReader r6 = new java.io.InputStreamReader     // Catch:{ IllegalThreadStateException -> 0x0041, all -> 0x003d }
            java.io.InputStream r7 = r4.getInputStream()     // Catch:{ IllegalThreadStateException -> 0x0041, all -> 0x003d }
            r6.<init>(r7)     // Catch:{ IllegalThreadStateException -> 0x0041, all -> 0x003d }
            r7 = 1024(0x400, float:1.435E-42)
            r5.<init>(r6, r7)     // Catch:{ IllegalThreadStateException -> 0x0041, all -> 0x003d }
            java.lang.String r2 = r5.readLine()     // Catch:{ IllegalThreadStateException -> 0x003b, all -> 0x0039 }
            r4.exitValue()     // Catch:{ IllegalThreadStateException -> 0x003b, all -> 0x0039 }
            r5.close()     // Catch:{ IOException -> 0x0034 }
            goto L_0x0070
        L_0x0034:
            r8 = move-exception
            com.bytedance.sdk.component.utils.ySz.Is(r1, r0, r8)
            goto L_0x0070
        L_0x0039:
            r3 = move-exception
            goto L_0x0043
        L_0x003b:
            r3 = r4
            goto L_0x0068
        L_0x003d:
            r4 = move-exception
            r5 = r3
            r3 = r4
            goto L_0x0043
        L_0x0041:
            r5 = r3
            goto L_0x003b
        L_0x0043:
            java.lang.String r4 = "Unable to read sysprop "
            java.lang.String r8 = java.lang.String.valueOf(r8)     // Catch:{ all -> 0x005b }
            java.lang.String r8 = r4.concat(r8)     // Catch:{ all -> 0x005b }
            com.bytedance.sdk.component.utils.ySz.Is(r1, r8, r3)     // Catch:{ all -> 0x005b }
            if (r5 == 0) goto L_0x005a
            r5.close()     // Catch:{ IOException -> 0x0056 }
            goto L_0x005a
        L_0x0056:
            r8 = move-exception
            com.bytedance.sdk.component.utils.ySz.Is(r1, r0, r8)
        L_0x005a:
            return r2
        L_0x005b:
            r8 = move-exception
            if (r5 == 0) goto L_0x0066
            r5.close()     // Catch:{ IOException -> 0x0062 }
            goto L_0x0066
        L_0x0062:
            r2 = move-exception
            com.bytedance.sdk.component.utils.ySz.Is(r1, r0, r2)
        L_0x0066:
            throw r8
        L_0x0067:
            r5 = r3
        L_0x0068:
            r3.destroy()     // Catch:{ all -> 0x006b }
        L_0x006b:
            if (r5 == 0) goto L_0x0070
            r5.close()     // Catch:{ IOException -> 0x0034 }
        L_0x0070:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.utils.SSI.Eq(java.lang.String):java.lang.String");
    }

    public static boolean vDE() {
        return Build.DISPLAY.contains("Flyme") || Build.USER.equals("flyme");
    }

    /* JADX WARNING: Removed duplicated region for block: B:10:0x0038  */
    /* JADX WARNING: Removed duplicated region for block: B:12:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static java.lang.String EM(java.lang.String r4) {
        /*
            java.lang.String r0 = ""
            java.util.concurrent.ConcurrentHashMap<java.lang.String, java.lang.String> r1 = bTR
            java.lang.Object r1 = r1.get(r4)
            java.lang.String r1 = (java.lang.String) r1
            if (r1 == 0) goto L_0x000d
            return r1
        L_0x000d:
            boolean r1 = android.text.TextUtils.isEmpty(r0)     // Catch:{ all -> 0x0034 }
            if (r1 == 0) goto L_0x0034
            com.bytedance.sdk.openadsdk.utils.SSI$Is r1 = new com.bytedance.sdk.openadsdk.utils.SSI$Is     // Catch:{ all -> 0x0034 }
            r1.<init>(r4)     // Catch:{ all -> 0x0034 }
            com.bytedance.sdk.component.Da.bTR r4 = new com.bytedance.sdk.component.Da.bTR     // Catch:{ all -> 0x0034 }
            r2 = 5
            r3 = 2
            r4.<init>(r1, r2, r3)     // Catch:{ all -> 0x0034 }
            com.bytedance.sdk.openadsdk.utils.SSI$1 r1 = new com.bytedance.sdk.openadsdk.utils.SSI$1     // Catch:{ all -> 0x0034 }
            java.lang.String r2 = "_getSystemPropertyTask"
            r1.<init>(r2, r4)     // Catch:{ all -> 0x0034 }
            com.bytedance.sdk.openadsdk.utils.jT.vDE((com.bytedance.sdk.component.Da.Da) r1)     // Catch:{ all -> 0x0034 }
            java.util.concurrent.TimeUnit r1 = java.util.concurrent.TimeUnit.SECONDS     // Catch:{ all -> 0x0034 }
            r2 = 1
            java.lang.Object r4 = r4.get(r2, r1)     // Catch:{ all -> 0x0034 }
            java.lang.String r4 = (java.lang.String) r4     // Catch:{ all -> 0x0034 }
            goto L_0x0035
        L_0x0034:
            r4 = r0
        L_0x0035:
            if (r4 != 0) goto L_0x0038
            goto L_0x0039
        L_0x0038:
            r0 = r4
        L_0x0039:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.utils.SSI.EM(java.lang.String):java.lang.String");
    }

    public static boolean Is(String str) {
        if (TextUtils.isEmpty(str)) {
            str = Bm();
        }
        return (!TextUtils.isEmpty(str) && str.toLowerCase().startsWith("emotionui")) || ySz();
    }
}
