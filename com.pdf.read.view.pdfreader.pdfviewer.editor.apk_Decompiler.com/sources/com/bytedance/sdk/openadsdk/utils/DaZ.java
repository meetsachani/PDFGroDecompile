package com.bytedance.sdk.openadsdk.utils;

import android.content.SharedPreferences;
import com.bytedance.sdk.component.utils.ySz;
import com.bytedance.sdk.openadsdk.core.uQ;

public class DaZ {
    public static boolean Is = Is();

    /* JADX WARNING: Code restructure failed: missing block: B:4:0x0008, code lost:
        r2 = com.bytedance.sdk.openadsdk.core.uQ.Is().getSharedPreferences("pag_sp_prop_switch", 0);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static boolean Is() {
        /*
            r0 = 0
            r1 = 1
            android.content.Context r2 = com.bytedance.sdk.openadsdk.core.uQ.Is()     // Catch:{ all -> 0x001e }
            if (r2 == 0) goto L_0x0028
            android.content.Context r2 = com.bytedance.sdk.openadsdk.core.uQ.Is()     // Catch:{ all -> 0x001e }
            java.lang.String r3 = "pag_sp_prop_switch"
            android.content.SharedPreferences r2 = r2.getSharedPreferences(r3, r0)     // Catch:{ all -> 0x001e }
            if (r2 == 0) goto L_0x0028
            java.lang.String r3 = "perf_con_use_prop"
            int r2 = r2.getInt(r3, r1)     // Catch:{ all -> 0x001e }
            if (r2 != r1) goto L_0x001d
            return r1
        L_0x001d:
            return r0
        L_0x001e:
            r2 = move-exception
            java.lang.String r2 = r2.getMessage()
            java.lang.Object[] r0 = new java.lang.Object[r0]
            com.bytedance.sdk.component.utils.ySz.Eq((java.lang.String) r2, (java.lang.Object[]) r0)
        L_0x0028:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.utils.DaZ.Is():boolean");
    }

    public static void Is(int i) {
        try {
            SharedPreferences.Editor edit = uQ.Is().getSharedPreferences("pag_sp_prop_switch", 0).edit();
            edit.putInt("perf_con_use_prop", i);
            edit.apply();
        } catch (Throwable th) {
            ySz.Eq(th.getMessage(), new Object[0]);
        }
    }
}
