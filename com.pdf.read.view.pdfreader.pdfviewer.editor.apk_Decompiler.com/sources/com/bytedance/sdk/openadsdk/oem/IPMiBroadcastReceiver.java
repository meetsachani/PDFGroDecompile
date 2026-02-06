package com.bytedance.sdk.openadsdk.oem;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.text.TextUtils;
import android.util.LruCache;
import com.bytedance.sdk.component.Da.Da;
import com.bytedance.sdk.component.utils.ySz;
import com.bytedance.sdk.openadsdk.core.Bm;
import com.bytedance.sdk.openadsdk.core.model.DaZ;
import com.bytedance.sdk.openadsdk.core.model.feP;
import com.bytedance.sdk.openadsdk.core.uQ;
import com.bytedance.sdk.openadsdk.feP.Is;
import com.bytedance.sdk.openadsdk.utils.jT;
import com.bytedance.sdk.openadsdk.utils.sp;

public class IPMiBroadcastReceiver extends BroadcastReceiver {
    private static volatile IPMiBroadcastReceiver Is;
    /* access modifiers changed from: private */
    public int EM = 0;
    /* access modifiers changed from: private */
    public Is Eq;
    private final LruCache<String, feP> vDE;

    private IPMiBroadcastReceiver() {
        int i = 10;
        int Is2 = Is.Is("ip_data_config", "ip_ad_cache_count", 10);
        if (Is2 > 0 && Is2 <= 200) {
            i = Is2;
        }
        this.vDE = new LruCache<>(i);
    }

    public void onReceive(Context context, final Intent intent) {
        if ("com.xiaomi.market.DOWNLOAD_INSTALL_RESULT".equals(intent.getAction())) {
            jT.Eq(new Da("ip-mi") {
                /* JADX WARNING: Code restructure failed: missing block: B:20:?, code lost:
                    com.bytedance.sdk.openadsdk.oem.IPMiBroadcastReceiver.Is(r14.vDE, 1);
                 */
                /* JADX WARNING: Exception block dominator not found, dom blocks: [] */
                /* JADX WARNING: Missing exception handler attribute for start block: B:19:0x0036 */
                /* Code decompiled incorrectly, please refer to instructions dump. */
                public void run() {
                    /*
                        r14 = this;
                        android.content.Intent r0 = r3     // Catch:{ all -> 0x001c }
                        java.lang.String r1 = "errorCode"
                        r2 = 0
                        int r3 = r0.getIntExtra(r1, r2)     // Catch:{ all -> 0x001c }
                        if (r3 >= 0) goto L_0x001e
                        android.content.Intent r0 = r3     // Catch:{ all -> 0x001c }
                        java.lang.String r1 = "reason"
                        int r0 = r0.getIntExtra(r1, r2)     // Catch:{ all -> 0x001c }
                        r1 = -4
                        if (r3 != r1) goto L_0x001a
                        r1 = -1
                        if (r0 != r1) goto L_0x001a
                        return
                    L_0x001a:
                        r7 = r0
                        goto L_0x001f
                    L_0x001c:
                        r0 = move-exception
                        goto L_0x0079
                    L_0x001e:
                        r7 = r2
                    L_0x001f:
                        r0 = 5
                        if (r3 != r0) goto L_0x0044
                        android.content.Intent r0 = r3     // Catch:{ all -> 0x001c }
                        java.lang.String r1 = "status"
                        int r0 = r0.getIntExtra(r1, r2)     // Catch:{ all -> 0x001c }
                        r1 = -2
                        if (r0 != r1) goto L_0x0041
                        android.content.Intent r1 = r3     // Catch:{ all -> 0x0036 }
                        java.lang.String r4 = "progress"
                        int r2 = r1.getIntExtra(r4, r2)     // Catch:{ all -> 0x0036 }
                        goto L_0x003c
                    L_0x0036:
                        com.bytedance.sdk.openadsdk.oem.IPMiBroadcastReceiver r1 = com.bytedance.sdk.openadsdk.oem.IPMiBroadcastReceiver.this     // Catch:{ all -> 0x001c }
                        r4 = 1
                        int unused = r1.EM = r4     // Catch:{ all -> 0x001c }
                    L_0x003c:
                        r1 = 100
                        if (r2 >= r1) goto L_0x0041
                        return
                    L_0x0041:
                        r5 = r0
                        r6 = r2
                        goto L_0x0046
                    L_0x0044:
                        r5 = r2
                        r6 = r5
                    L_0x0046:
                        android.content.Intent r0 = r3     // Catch:{ all -> 0x001c }
                        java.lang.String r1 = "packageName"
                        java.lang.String r0 = r0.getStringExtra(r1)     // Catch:{ all -> 0x001c }
                        com.bytedance.sdk.openadsdk.oem.IPMiBroadcastReceiver r1 = com.bytedance.sdk.openadsdk.oem.IPMiBroadcastReceiver.this     // Catch:{ all -> 0x001c }
                        com.bytedance.sdk.openadsdk.oem.Is r1 = r1.Eq     // Catch:{ all -> 0x001c }
                        if (r3 <= 0) goto L_0x005b
                        if (r1 == 0) goto L_0x005b
                        r1.Is(r0, r3)     // Catch:{ all -> 0x001c }
                    L_0x005b:
                        com.bytedance.sdk.openadsdk.oem.IPMiBroadcastReceiver r1 = com.bytedance.sdk.openadsdk.oem.IPMiBroadcastReceiver.this     // Catch:{ all -> 0x001c }
                        com.bytedance.sdk.openadsdk.core.model.feP r10 = r1.Is((java.lang.String) r0)     // Catch:{ all -> 0x001c }
                        if (r10 == 0) goto L_0x0078
                        long r8 = java.lang.System.currentTimeMillis()     // Catch:{ all -> 0x001c }
                        java.lang.String r11 = com.bytedance.sdk.openadsdk.utils.sp.Is((com.bytedance.sdk.openadsdk.core.model.feP) r10)     // Catch:{ all -> 0x001c }
                        java.lang.String r12 = "ip_listener_log"
                        com.bytedance.sdk.openadsdk.oem.IPMiBroadcastReceiver$1$1 r13 = new com.bytedance.sdk.openadsdk.oem.IPMiBroadcastReceiver$1$1     // Catch:{ all -> 0x001c }
                        r1 = r13
                        r2 = r14
                        r4 = r10
                        r1.<init>(r3, r4, r5, r6, r7)     // Catch:{ all -> 0x001c }
                        com.bytedance.sdk.openadsdk.EM.Eq.Is((long) r8, (com.bytedance.sdk.openadsdk.core.model.feP) r10, (java.lang.String) r11, (java.lang.String) r12, (com.bytedance.sdk.openadsdk.sWS.Eq.Is) r13)     // Catch:{ all -> 0x001c }
                    L_0x0078:
                        return
                    L_0x0079:
                        java.lang.String r1 = "IPMiBroadcastReceiver"
                        java.lang.String r0 = r0.getMessage()
                        com.bytedance.sdk.component.utils.ySz.Eq((java.lang.String) r1, (java.lang.String) r0)
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.oem.IPMiBroadcastReceiver.AnonymousClass1.run():void");
                }
            });
        }
    }

    public void Is(String str, feP fep) {
        if (!TextUtils.isEmpty(str) && fep != null && this.vDE.get(str) == null) {
            this.vDE.put(str, fep);
        }
    }

    public feP Is(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return this.vDE.get(str);
    }

    public void Is(Is is) {
        this.Eq = is;
    }

    public void Is() {
        this.Eq = null;
    }

    public static IPMiBroadcastReceiver Is(Context context) {
        if (Is.Is("ip_data_config", "ip_link_listener", 0) == 0) {
            return null;
        }
        if (Is == null) {
            synchronized (IPMiBroadcastReceiver.class) {
                try {
                    if (Is == null) {
                        Is = new IPMiBroadcastReceiver();
                        IntentFilter intentFilter = new IntentFilter("com.xiaomi.market.DOWNLOAD_INSTALL_RESULT");
                        if (Build.VERSION.SDK_INT < 34 || sp.nO(context) < 34) {
                            context.registerReceiver(Is, intentFilter);
                        } else {
                            context.registerReceiver(Is, intentFilter, 2);
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return Is;
    }

    public static void Is(final Context context, feP fep) {
        DaZ nuj;
        if (Is == null && fep != null && (nuj = fep.nuj()) != null && nuj.bTR()) {
            Bm.vDE().post(new Runnable() {
                public void run() {
                    try {
                        IPMiBroadcastReceiver.Is(uQ.Is(context));
                    } catch (Throwable th) {
                        ySz.Eq("IPMiBroadcastReceiver", th.getMessage());
                    }
                }
            });
        }
    }
}
