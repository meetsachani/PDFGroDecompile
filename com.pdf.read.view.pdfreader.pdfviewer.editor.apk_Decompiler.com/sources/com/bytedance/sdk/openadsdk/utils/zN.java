package com.bytedance.sdk.openadsdk.utils;

import android.content.res.Configuration;
import com.bytedance.sdk.component.Da.Da;
import com.bytedance.sdk.component.utils.ySz;
import com.bytedance.sdk.openadsdk.core.uQ;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;

public class zN {
    private static volatile boolean EM = true;
    private static String Eq;
    private static String Is;
    private static String vDE;

    public static class Is extends Da {
        public static AtomicBoolean Is = new AtomicBoolean(false);
        private static final AtomicLong vDE = new AtomicLong(0);

        public Is(String str, int i) {
            super(str, i);
        }

        public static void Is() {
            if (!Is.get()) {
                long currentTimeMillis = System.currentTimeMillis();
                AtomicLong atomicLong = vDE;
                if (currentTimeMillis - atomicLong.get() >= 600000) {
                    atomicLong.set(currentTimeMillis);
                    jT.vDE((Da) new Is("UpdateSimStatusTask", 5));
                }
            }
        }

        public void run() {
            Is.set(true);
            zN.eV();
            Is.set(false);
        }
    }

    public static String Eq() {
        Is.Is();
        return Eq;
    }

    public static String Is() {
        Is.Is();
        return Is;
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Can't wrap try/catch for region: R(17:3|(6:4|5|6|7|8|(1:(1:11)(1:12))(1:15))|19|(2:20|21)|(2:24|25)|(3:29|30|31)|33|34|35|36|(1:41)(1:40)|42|(1:44)|45|(1:47)|48|(2:50|52)(1:54)) */
    /* JADX WARNING: Code restructure failed: missing block: B:32:0x0045, code lost:
        if (r4.length() < 5) goto L_0x0047;
     */
    /* JADX WARNING: Missing exception handler attribute for start block: B:35:0x004b */
    /* JADX WARNING: Removed duplicated region for block: B:40:0x0058 A[Catch:{ all -> 0x0023, all -> 0x007e }] */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x0065 A[Catch:{ all -> 0x0023, all -> 0x007e }] */
    /* JADX WARNING: Removed duplicated region for block: B:44:0x006c A[Catch:{ all -> 0x0023, all -> 0x007e }] */
    /* JADX WARNING: Removed duplicated region for block: B:47:0x0074 A[Catch:{ all -> 0x0023, all -> 0x007e }] */
    /* JADX WARNING: Removed duplicated region for block: B:50:0x007c A[Catch:{ all -> 0x0023, all -> 0x007e }] */
    /* JADX WARNING: Removed duplicated region for block: B:54:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void eV() {
        /*
            android.content.Context r0 = com.bytedance.sdk.openadsdk.core.uQ.Is()
            if (r0 != 0) goto L_0x0007
            return
        L_0x0007:
            r0 = 1
            EM = r0
            android.content.Context r1 = com.bytedance.sdk.openadsdk.core.uQ.Is()     // Catch:{ all -> 0x007e }
            java.lang.String r2 = "phone"
            java.lang.Object r1 = r1.getSystemService(r2)     // Catch:{ all -> 0x007e }
            android.telephony.TelephonyManager r1 = (android.telephony.TelephonyManager) r1     // Catch:{ all -> 0x007e }
            r2 = 0
            int r3 = r1.getSimState()     // Catch:{ all -> 0x0023 }
            if (r3 == 0) goto L_0x0025
            if (r3 == r0) goto L_0x0020
            goto L_0x0031
        L_0x0020:
            EM = r2     // Catch:{ all -> 0x0023 }
            goto L_0x0031
        L_0x0023:
            r0 = move-exception
            goto L_0x0028
        L_0x0025:
            EM = r2     // Catch:{ all -> 0x0023 }
            goto L_0x0031
        L_0x0028:
            java.lang.String r3 = "SimUtils"
            java.lang.String r0 = r0.getMessage()     // Catch:{ all -> 0x007e }
            com.bytedance.sdk.component.utils.ySz.Eq((java.lang.String) r3, (java.lang.String) r0)     // Catch:{ all -> 0x007e }
        L_0x0031:
            r0 = 0
            java.lang.String r3 = r1.getSimOperatorName()     // Catch:{ all -> 0x0037 }
            goto L_0x0038
        L_0x0037:
            r3 = r0
        L_0x0038:
            java.lang.String r4 = r1.getNetworkOperator()     // Catch:{ all -> 0x003d }
            goto L_0x003e
        L_0x003d:
            r4 = r0
        L_0x003e:
            if (r4 == 0) goto L_0x0047
            int r5 = r4.length()     // Catch:{ all -> 0x007e }
            r6 = 5
            if (r5 >= r6) goto L_0x004b
        L_0x0047:
            java.lang.String r4 = r1.getSimOperator()     // Catch:{ all -> 0x004b }
        L_0x004b:
            boolean r1 = android.text.TextUtils.isEmpty(r4)     // Catch:{ all -> 0x007e }
            if (r1 != 0) goto L_0x0065
            int r1 = r4.length()     // Catch:{ all -> 0x007e }
            r5 = 4
            if (r1 <= r5) goto L_0x0065
            r0 = 3
            java.lang.String r1 = r4.substring(r2, r0)     // Catch:{ all -> 0x007e }
            java.lang.String r0 = r4.substring(r0)     // Catch:{ all -> 0x007e }
            r7 = r1
            r1 = r0
            r0 = r7
            goto L_0x0066
        L_0x0065:
            r1 = r0
        L_0x0066:
            boolean r2 = android.text.TextUtils.isEmpty(r3)     // Catch:{ all -> 0x007e }
            if (r2 != 0) goto L_0x006e
            Is = r3     // Catch:{ all -> 0x007e }
        L_0x006e:
            boolean r2 = android.text.TextUtils.isEmpty(r0)     // Catch:{ all -> 0x007e }
            if (r2 != 0) goto L_0x0076
            vDE = r0     // Catch:{ all -> 0x007e }
        L_0x0076:
            boolean r0 = android.text.TextUtils.isEmpty(r1)     // Catch:{ all -> 0x007e }
            if (r0 != 0) goto L_0x007e
            Eq = r1     // Catch:{ all -> 0x007e }
        L_0x007e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.utils.zN.eV():void");
    }

    public static String vDE() {
        try {
            Is.Is();
            if (!EM) {
                StringBuilder sb = new StringBuilder("getMCC");
                sb.append(EM ? "Have SIM card" : "No SIM card, MCC returns null");
                ySz.Eq("MCC", sb.toString());
                return null;
            }
            Configuration configuration = uQ.Is().getResources().getConfiguration();
            int i = configuration.mcc;
            String valueOf = i != 0 ? String.valueOf(i) : vDE;
            ySz.Eq("MCC", "config=" + configuration.mcc + ",sMCC=" + vDE);
            return valueOf;
        } catch (Throwable th) {
            ySz.Eq("SimUtils", th.getMessage());
            return null;
        }
    }
}
