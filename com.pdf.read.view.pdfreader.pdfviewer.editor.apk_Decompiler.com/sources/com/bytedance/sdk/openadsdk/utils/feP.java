package com.bytedance.sdk.openadsdk.utils;

import com.bytedance.sdk.component.VH.rJU;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.bytedance.sdk.openadsdk.core.VH;
import java.util.HashMap;
import java.util.Map;

public class feP {
    public static final String[] Eq = {"api16-access-ttp.tiktokpangle.us", "api16-access-ttp-b.tiktokpangle.us", "api16-access-ttp.tiktokpangle-b.us", "api16-access-ttp-b.tiktokpangle-b.us"};
    public static int Is = Integer.MIN_VALUE;
    public static int vDE = Integer.MIN_VALUE;

    public static String Is() {
        if (Is == Integer.MIN_VALUE) {
            Is = VH.eV();
        }
        if (Is < 0) {
            Is = 0;
        }
        String[] strArr = Eq;
        try {
            return strArr[Is % strArr.length];
        } catch (Throwable unused) {
            return strArr[0];
        }
    }

    public static synchronized void vDE() {
        synchronized (feP.class) {
            if (vDE != 0) {
                vDE = 0;
                VH.vDE(0);
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:31:0x0076, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static synchronized void Is(java.lang.String r5) {
        /*
            java.lang.Class<com.bytedance.sdk.openadsdk.utils.feP> r0 = com.bytedance.sdk.openadsdk.utils.feP.class
            monitor-enter(r0)
            if (r5 != 0) goto L_0x0007
            monitor-exit(r0)
            return
        L_0x0007:
            r1 = 0
            r2 = r1
        L_0x0009:
            java.lang.String[] r3 = Eq     // Catch:{ all -> 0x0020 }
            int r4 = r3.length     // Catch:{ all -> 0x0020 }
            if (r2 >= r4) goto L_0x0028
            r3 = r3[r2]     // Catch:{ all -> 0x0020 }
            boolean r3 = r5.contains(r3)     // Catch:{ all -> 0x0020 }
            if (r3 == 0) goto L_0x0022
            int r2 = Is     // Catch:{ all -> 0x0020 }
            int r2 = r2 + 1
            Is = r2     // Catch:{ all -> 0x0020 }
            com.bytedance.sdk.openadsdk.core.VH.Is((int) r2)     // Catch:{ all -> 0x0020 }
            goto L_0x0028
        L_0x0020:
            r2 = move-exception
            goto L_0x0025
        L_0x0022:
            int r2 = r2 + 1
            goto L_0x0009
        L_0x0025:
            r2.getMessage()     // Catch:{ all -> 0x0039 }
        L_0x0028:
            java.lang.String r2 = "/api/ad/union/sdk/settings/"
            boolean r2 = r5.contains(r2)     // Catch:{ all -> 0x0039 }
            if (r2 != 0) goto L_0x003b
            java.lang.String r2 = "/api/ad/union/sdk/strategies/adn"
            boolean r5 = r5.contains(r2)     // Catch:{ all -> 0x0039 }
            if (r5 == 0) goto L_0x0075
            goto L_0x003b
        L_0x0039:
            r5 = move-exception
            goto L_0x0077
        L_0x003b:
            int r5 = vDE     // Catch:{ all -> 0x0039 }
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r5 != r2) goto L_0x0047
            int r5 = com.bytedance.sdk.openadsdk.core.VH.rJU()     // Catch:{ all -> 0x0039 }
            vDE = r5     // Catch:{ all -> 0x0039 }
        L_0x0047:
            int r5 = vDE     // Catch:{ all -> 0x0039 }
            int r5 = r5 + 1
            vDE = r5     // Catch:{ all -> 0x0039 }
            r2 = 3
            if (r5 < r2) goto L_0x0070
            com.bytedance.sdk.openadsdk.core.settings.rJU r5 = com.bytedance.sdk.openadsdk.core.settings.vZ.eC()     // Catch:{ all -> 0x0039 }
            java.lang.String r5 = r5.vW()     // Catch:{ all -> 0x0039 }
            int r2 = vDE     // Catch:{ all -> 0x0039 }
            com.bytedance.sdk.openadsdk.core.settings.rJU r3 = com.bytedance.sdk.openadsdk.core.settings.vZ.eC()     // Catch:{ all -> 0x0039 }
            r3.oS()     // Catch:{ all -> 0x0039 }
            vDE = r1     // Catch:{ all -> 0x0039 }
            com.bytedance.sdk.openadsdk.sWS.Eq.Is()     // Catch:{ all -> 0x0039 }
            java.lang.String r3 = "clear_domain"
            com.bytedance.sdk.openadsdk.utils.feP$1 r4 = new com.bytedance.sdk.openadsdk.utils.feP$1     // Catch:{ all -> 0x0039 }
            r4.<init>(r5, r2)     // Catch:{ all -> 0x0039 }
            com.bytedance.sdk.openadsdk.sWS.Eq.Is((java.lang.String) r3, (boolean) r1, (com.bytedance.sdk.openadsdk.sWS.vDE) r4)     // Catch:{ all -> 0x0039 }
        L_0x0070:
            int r5 = vDE     // Catch:{ all -> 0x0039 }
            com.bytedance.sdk.openadsdk.core.VH.vDE((int) r5)     // Catch:{ all -> 0x0039 }
        L_0x0075:
            monitor-exit(r0)
            return
        L_0x0077:
            monitor-exit(r0)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.utils.feP.Is(java.lang.String):void");
    }

    public static void Is(rJU rju, String str) {
        HashMap hashMap = new HashMap();
        hashMap.put("Referer", TTAdConstant.REQUEST_HEAD_REFERER);
        rju.Is(str, (Map<String, String>) hashMap);
    }
}
