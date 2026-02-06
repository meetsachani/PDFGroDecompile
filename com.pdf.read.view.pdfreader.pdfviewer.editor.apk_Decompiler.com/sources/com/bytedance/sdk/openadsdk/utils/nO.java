package com.bytedance.sdk.openadsdk.utils;

import android.content.Context;
import com.bytedance.sdk.openadsdk.core.Eq;

public class nO {
    public static int Eq(Context context) {
        return Eq.Is(context).vDE("cpu_min_frequency", 0);
    }

    public static int Is() {
        return Math.max(Runtime.getRuntime().availableProcessors(), 0);
    }

    public static int vDE(Context context) {
        return Eq.Is(context).vDE("cpu_max_frequency", 0);
    }

    public static int Is(Context context) {
        return Eq.Is(context).vDE("cpu_count", 0);
    }

    /* JADX WARNING: Removed duplicated region for block: B:28:0x005c A[SYNTHETIC, Splitter:B:28:0x005c] */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x0061 A[Catch:{ Exception -> 0x0064 }, DONT_GENERATE] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static int vDE(int r7) {
        /*
            r0 = 0
            r1 = 0
            r2 = r1
        L_0x0003:
            int r7 = r7 + -1
            if (r7 < 0) goto L_0x0072
            java.io.FileReader r3 = new java.io.FileReader     // Catch:{ all -> 0x004d }
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch:{ all -> 0x004d }
            java.lang.String r5 = "/sys/devices/system/cpu/cpu"
            r4.<init>(r5)     // Catch:{ all -> 0x004d }
            r4.append(r7)     // Catch:{ all -> 0x004d }
            java.lang.String r5 = "/cpufreq/cpuinfo_min_freq"
            r4.append(r5)     // Catch:{ all -> 0x004d }
            java.lang.String r4 = r4.toString()     // Catch:{ all -> 0x004d }
            r3.<init>(r4)     // Catch:{ all -> 0x004d }
            java.io.BufferedReader r1 = new java.io.BufferedReader     // Catch:{ all -> 0x0047 }
            r1.<init>(r3)     // Catch:{ all -> 0x0047 }
            java.lang.String r2 = r1.readLine()     // Catch:{ all -> 0x0039 }
            boolean r4 = android.text.TextUtils.isEmpty(r2)     // Catch:{ all -> 0x0039 }
            if (r4 != 0) goto L_0x003e
            int r2 = java.lang.Integer.parseInt(r2)     // Catch:{ all -> 0x0039 }
            if (r2 >= r0) goto L_0x0035
            goto L_0x0037
        L_0x0035:
            if (r0 != 0) goto L_0x003e
        L_0x0037:
            r0 = r2
            goto L_0x003e
        L_0x0039:
            r2 = move-exception
            r6 = r3
            r3 = r1
            r1 = r6
            goto L_0x0051
        L_0x003e:
            r1.close()     // Catch:{ Exception -> 0x0044 }
            r3.close()     // Catch:{ Exception -> 0x0044 }
        L_0x0044:
            r2 = r1
            r1 = r3
            goto L_0x0003
        L_0x0047:
            r1 = move-exception
            r6 = r2
            r2 = r1
            r1 = r3
            r3 = r6
            goto L_0x0051
        L_0x004d:
            r3 = move-exception
            r6 = r3
            r3 = r2
            r2 = r6
        L_0x0051:
            java.lang.String r4 = "CpuUtils"
            java.lang.String r2 = r2.getMessage()     // Catch:{ all -> 0x0066 }
            com.bytedance.sdk.component.utils.ySz.Eq((java.lang.String) r4, (java.lang.String) r2)     // Catch:{ all -> 0x0066 }
            if (r3 == 0) goto L_0x005f
            r3.close()     // Catch:{ Exception -> 0x0064 }
        L_0x005f:
            if (r1 == 0) goto L_0x0064
            r1.close()     // Catch:{ Exception -> 0x0064 }
        L_0x0064:
            r2 = r3
            goto L_0x0003
        L_0x0066:
            r7 = move-exception
            if (r3 == 0) goto L_0x006c
            r3.close()     // Catch:{ Exception -> 0x0071 }
        L_0x006c:
            if (r1 == 0) goto L_0x0071
            r1.close()     // Catch:{ Exception -> 0x0071 }
        L_0x0071:
            throw r7
        L_0x0072:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.utils.nO.vDE(int):int");
    }

    /* JADX WARNING: Removed duplicated region for block: B:27:0x0059 A[SYNTHETIC, Splitter:B:27:0x0059] */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x005e A[Catch:{ Exception -> 0x0061 }, DONT_GENERATE] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static int Is(int r7) {
        /*
            r0 = 0
            r1 = 0
            r2 = r1
        L_0x0003:
            int r7 = r7 + -1
            if (r7 < 0) goto L_0x006f
            java.io.FileReader r3 = new java.io.FileReader     // Catch:{ all -> 0x004a }
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch:{ all -> 0x004a }
            java.lang.String r5 = "/sys/devices/system/cpu/cpu"
            r4.<init>(r5)     // Catch:{ all -> 0x004a }
            r4.append(r7)     // Catch:{ all -> 0x004a }
            java.lang.String r5 = "/cpufreq/cpuinfo_max_freq"
            r4.append(r5)     // Catch:{ all -> 0x004a }
            java.lang.String r4 = r4.toString()     // Catch:{ all -> 0x004a }
            r3.<init>(r4)     // Catch:{ all -> 0x004a }
            java.io.BufferedReader r1 = new java.io.BufferedReader     // Catch:{ all -> 0x0044 }
            r1.<init>(r3)     // Catch:{ all -> 0x0044 }
            java.lang.String r2 = r1.readLine()     // Catch:{ all -> 0x0036 }
            boolean r4 = android.text.TextUtils.isEmpty(r2)     // Catch:{ all -> 0x0036 }
            if (r4 != 0) goto L_0x003b
            int r2 = java.lang.Integer.parseInt(r2)     // Catch:{ all -> 0x0036 }
            if (r2 <= r0) goto L_0x003b
            r0 = r2
            goto L_0x003b
        L_0x0036:
            r2 = move-exception
            r6 = r3
            r3 = r1
            r1 = r6
            goto L_0x004e
        L_0x003b:
            r1.close()     // Catch:{ Exception -> 0x0041 }
            r3.close()     // Catch:{ Exception -> 0x0041 }
        L_0x0041:
            r2 = r1
            r1 = r3
            goto L_0x0003
        L_0x0044:
            r1 = move-exception
            r6 = r2
            r2 = r1
            r1 = r3
            r3 = r6
            goto L_0x004e
        L_0x004a:
            r3 = move-exception
            r6 = r3
            r3 = r2
            r2 = r6
        L_0x004e:
            java.lang.String r4 = "CpuUtils"
            java.lang.String r2 = r2.getMessage()     // Catch:{ all -> 0x0063 }
            com.bytedance.sdk.component.utils.ySz.Eq((java.lang.String) r4, (java.lang.String) r2)     // Catch:{ all -> 0x0063 }
            if (r3 == 0) goto L_0x005c
            r3.close()     // Catch:{ Exception -> 0x0061 }
        L_0x005c:
            if (r1 == 0) goto L_0x0061
            r1.close()     // Catch:{ Exception -> 0x0061 }
        L_0x0061:
            r2 = r3
            goto L_0x0003
        L_0x0063:
            r7 = move-exception
            if (r3 == 0) goto L_0x0069
            r3.close()     // Catch:{ Exception -> 0x006e }
        L_0x0069:
            if (r1 == 0) goto L_0x006e
            r1.close()     // Catch:{ Exception -> 0x006e }
        L_0x006e:
            throw r7
        L_0x006f:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.utils.nO.Is(int):int");
    }
}
