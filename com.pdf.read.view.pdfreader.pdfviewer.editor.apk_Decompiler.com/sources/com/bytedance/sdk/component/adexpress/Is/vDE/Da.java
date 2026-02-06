package com.bytedance.sdk.component.adexpress.Is.vDE;

import com.bytedance.sdk.component.adexpress.Is.Eq.Is;

public class Da {
    private static Is Is;

    public static void EM() {
        Eq.vDE(eV.Da(), vDE(), "temp_pkg_info.json");
        Is = null;
    }

    public static void Eq() {
        Eq.Is(eV.Da(), vDE(), "temp_pkg_info.json");
    }

    /* JADX WARNING: Removed duplicated region for block: B:22:0x0057 A[SYNTHETIC, Splitter:B:22:0x0057] */
    /* JADX WARNING: Removed duplicated region for block: B:30:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void Is() {
        /*
            r0 = 0
            java.io.File r1 = com.bytedance.sdk.component.adexpress.Is.vDE.eV.Da()     // Catch:{ all -> 0x0055 }
            java.io.File r2 = new java.io.File     // Catch:{ all -> 0x0055 }
            java.lang.String r3 = "temp_pkg_info.json"
            r2.<init>(r1, r3)     // Catch:{ all -> 0x0055 }
            long r3 = r2.length()     // Catch:{ all -> 0x0055 }
            java.lang.Long r1 = java.lang.Long.valueOf(r3)     // Catch:{ all -> 0x0055 }
            r5 = 0
            int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r3 <= 0) goto L_0x004f
            boolean r3 = r2.exists()     // Catch:{ all -> 0x0055 }
            if (r3 == 0) goto L_0x004f
            boolean r3 = r2.isFile()     // Catch:{ all -> 0x0055 }
            if (r3 == 0) goto L_0x004f
            int r1 = r1.intValue()     // Catch:{ all -> 0x0055 }
            byte[] r1 = new byte[r1]     // Catch:{ all -> 0x0055 }
            java.io.FileInputStream r3 = new java.io.FileInputStream     // Catch:{ all -> 0x0055 }
            r3.<init>(r2)     // Catch:{ all -> 0x0055 }
            r3.read(r1)     // Catch:{ all -> 0x004d }
            java.lang.String r0 = new java.lang.String     // Catch:{ all -> 0x004d }
            java.lang.String r2 = "utf-8"
            r0.<init>(r1, r2)     // Catch:{ all -> 0x004d }
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch:{ all -> 0x004d }
            r1.<init>(r0)     // Catch:{ all -> 0x004d }
            com.bytedance.sdk.component.adexpress.Is.Eq.Is r0 = com.bytedance.sdk.component.adexpress.Is.Eq.Is.Is((org.json.JSONObject) r1)     // Catch:{ all -> 0x004d }
            if (r0 == 0) goto L_0x004b
            Is = r0     // Catch:{ all -> 0x004d }
            r0.Eq()     // Catch:{ all -> 0x004d }
        L_0x004b:
            r0 = r3
            goto L_0x004f
        L_0x004d:
            r0 = r3
            goto L_0x0055
        L_0x004f:
            if (r0 == 0) goto L_0x005a
            r0.close()     // Catch:{ IOException -> 0x0054 }
        L_0x0054:
            return
        L_0x0055:
            if (r0 == 0) goto L_0x005a
            r0.close()     // Catch:{ IOException -> 0x005a }
        L_0x005a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.adexpress.Is.vDE.Da.Is():void");
    }

    public static synchronized Is vDE() {
        Is is;
        synchronized (Da.class) {
            is = Is;
        }
        return is;
    }

    public static boolean vDE(Is is) {
        return Eq.Eq(vDE(), is);
    }

    public static synchronized void Is(Is is) {
        synchronized (Da.class) {
            if (is != null) {
                if (is.Da()) {
                    Is = is;
                }
            }
        }
    }

    public static boolean Is(String str) {
        return Eq.Is(vDE(), str);
    }
}
