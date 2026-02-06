package com.bytedance.sdk.openadsdk.core.VH;

import android.text.TextUtils;
import android.view.MotionEvent;
import com.bytedance.sdk.component.utils.ySz;
import com.bytedance.sdk.openadsdk.core.Bm;
import com.bytedance.sdk.openadsdk.core.uQ;
import com.bytedance.sdk.openadsdk.sWS.Is.EM;
import com.bytedance.sdk.openadsdk.sWS.Is.Eq;
import com.bytedance.sdk.openadsdk.sWS.vDE;
import com.pgl.ssdk.ces.out.PglSSConfig;
import com.pgl.ssdk.ces.out.PglSSManager;
import java.util.HashMap;
import java.util.Map;

class Is {
    private volatile boolean EM = false;
    private volatile boolean Eq = true;
    /* access modifiers changed from: private */
    public PglSSManager Is;
    private volatile boolean vDE;

    public Is() {
        Is();
    }

    private boolean Da() {
        if (!this.vDE && this.Eq) {
            Is();
        }
        return this.vDE;
    }

    private void VH() {
        if (this.Is == null) {
            this.Is = PglSSManager.getInstance();
        }
    }

    private Class nO() {
        Class<PglSSManager> cls = PglSSManager.class;
        try {
            this.Eq = true;
        } catch (Throwable unused) {
            this.Eq = false;
        }
        return cls;
    }

    public String EM() {
        if (!Da()) {
            return "";
        }
        VH();
        PglSSManager pglSSManager = this.Is;
        return pglSSManager != null ? pglSSManager.getToken() : "";
    }

    public void Eq() {
        if (Da()) {
            VH();
            if (this.Is != null) {
                Bm.vDE().post(new Runnable() {
                    public void run() {
                        try {
                            HashMap hashMap = new HashMap();
                            hashMap.put(PglSSConfig.CUSTOMINFO_KEY_CHECKCLAZZ, uQ.EM().Zz());
                            Is.this.Is.setCustomInfo(hashMap);
                        } catch (Throwable th) {
                            ySz.Eq("MSSdkImpl", "setCustomInfo", th.getMessage());
                        }
                    }
                });
            }
        }
    }

    public int bTR() {
        if (this.Eq) {
            return PglSSManager.getInitStatus();
        }
        return 5;
    }

    public String eV() {
        if (!Da()) {
            return "";
        }
        VH();
        PglSSManager pglSSManager = this.Is;
        return pglSSManager != null ? pglSSManager.getSofChara() : "";
    }

    public long rJU() {
        if (!Da()) {
            return 0;
        }
        VH();
        PglSSManager pglSSManager = this.Is;
        if (pglSSManager != null) {
            return pglSSManager.getECForBidding();
        }
        return 0;
    }

    public boolean vDE() {
        return this.vDE;
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(2:28|29) */
    /* JADX WARNING: Code restructure failed: missing block: B:29:?, code lost:
        nO();
        r7.vDE = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:36:0x00d7, code lost:
        return;
     */
    /* JADX WARNING: Missing exception handler attribute for start block: B:28:0x00c2 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public synchronized void Is() {
        /*
            r7 = this;
            monitor-enter(r7)
            boolean r0 = r7.vDE     // Catch:{ all -> 0x00e2 }
            if (r0 != 0) goto L_0x00e4
            android.content.Context r1 = com.bytedance.sdk.openadsdk.core.uQ.Is()     // Catch:{ all -> 0x00c2 }
            com.bytedance.sdk.openadsdk.core.VH r0 = com.bytedance.sdk.openadsdk.core.VH.vDE()     // Catch:{ all -> 0x00c2 }
            java.lang.String r0 = r0.EM()     // Catch:{ all -> 0x00c2 }
            boolean r2 = android.text.TextUtils.isEmpty(r0)     // Catch:{ all -> 0x00c2 }
            if (r2 == 0) goto L_0x0022
            java.lang.String r0 = "app_id"
            r2 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            java.lang.String r0 = com.bytedance.sdk.openadsdk.core.VH.Is((java.lang.String) r0, (long) r2)     // Catch:{ all -> 0x00c2 }
        L_0x0022:
            boolean r2 = android.text.TextUtils.isEmpty(r0)     // Catch:{ all -> 0x00c2 }
            if (r2 == 0) goto L_0x002a
            monitor-exit(r7)
            return
        L_0x002a:
            java.lang.String r5 = com.bytedance.sdk.openadsdk.core.eAq.Is(r1)     // Catch:{ all -> 0x00c2 }
            com.bytedance.sdk.openadsdk.Dv.Is.vDE.Is r2 = com.bytedance.sdk.openadsdk.Dv.Is.vDE.Is.Is()     // Catch:{ all -> 0x00c2 }
            java.lang.String r6 = r2.vDE()     // Catch:{ all -> 0x00c2 }
            com.pgl.ssdk.ces.out.PglSSConfig$Builder r2 = com.pgl.ssdk.ces.out.PglSSConfig.builder()     // Catch:{ all -> 0x00c2 }
            com.pgl.ssdk.ces.out.PglSSConfig$Builder r0 = r2.setAppId(r0)     // Catch:{ all -> 0x00c2 }
            r2 = 2
            com.pgl.ssdk.ces.out.PglSSConfig$Builder r0 = r0.setOVRegionType(r2)     // Catch:{ all -> 0x00c2 }
            java.lang.String r2 = "7.3.0.4"
            com.pgl.ssdk.ces.out.PglSSConfig$Builder r0 = r0.setAdsdkVersion(r2)     // Catch:{ all -> 0x00c2 }
            com.pgl.ssdk.ces.out.PglSSConfig r2 = r0.build()     // Catch:{ all -> 0x00c2 }
            java.lang.String r0 = "ttopenadsdk"
            java.lang.String r3 = "key_ipv6"
            java.lang.String r4 = ""
            java.lang.String r0 = com.bytedance.sdk.openadsdk.multipro.EM.EM.vDE(r0, r3, r4)     // Catch:{ all -> 0x00c2 }
            java.util.HashMap r3 = new java.util.HashMap     // Catch:{ all -> 0x00c2 }
            r3.<init>()     // Catch:{ all -> 0x00c2 }
            boolean r4 = android.text.TextUtils.isEmpty(r0)     // Catch:{ all -> 0x00c2 }
            if (r4 != 0) goto L_0x0067
            java.lang.String r4 = "key_ipv6"
            r3.put(r4, r0)     // Catch:{ all -> 0x00c2 }
        L_0x0067:
            com.bytedance.sdk.openadsdk.core.settings.rJU r0 = com.bytedance.sdk.openadsdk.core.settings.vZ.eC()     // Catch:{ all -> 0x00c2 }
            java.util.Set r0 = r0.YOp()     // Catch:{ all -> 0x00c2 }
            if (r0 == 0) goto L_0x007c
            boolean r4 = r0.isEmpty()     // Catch:{ all -> 0x00c2 }
            if (r4 != 0) goto L_0x007c
            java.lang.String r4 = "fields_allowed"
            r3.put(r4, r0)     // Catch:{ all -> 0x00c2 }
        L_0x007c:
            java.lang.String r0 = com.bytedance.sdk.openadsdk.utils.sp.Bm()     // Catch:{ all -> 0x00c2 }
            boolean r4 = android.text.TextUtils.isEmpty(r0)     // Catch:{ all -> 0x00c2 }
            if (r4 != 0) goto L_0x008b
            java.lang.String r4 = "key_transfer_host"
            r3.put(r4, r0)     // Catch:{ all -> 0x00c2 }
        L_0x008b:
            java.lang.String r0 = "target-idc"
            com.bytedance.sdk.openadsdk.core.settings.rJU r4 = com.bytedance.sdk.openadsdk.core.settings.vZ.eC()     // Catch:{ all -> 0x00c2 }
            java.lang.String r4 = r4.Zs()     // Catch:{ all -> 0x00c2 }
            r3.put(r0, r4)     // Catch:{ all -> 0x00c2 }
            java.lang.String r0 = "sec_config"
            java.lang.String r4 = ""
            java.lang.String r0 = com.bytedance.sdk.openadsdk.feP.Is.Is((java.lang.String) r0, (java.lang.String) r4)     // Catch:{ all -> 0x00c2 }
            boolean r4 = android.text.TextUtils.isEmpty(r0)     // Catch:{ all -> 0x00c2 }
            if (r4 != 0) goto L_0x00ab
            java.lang.String r4 = "sec_config"
            r3.put(r4, r0)     // Catch:{ all -> 0x00c2 }
        L_0x00ab:
            r2.setCustomInfo(r3)     // Catch:{ all -> 0x00c2 }
            com.bytedance.sdk.openadsdk.core.VH.Is$1 r0 = new com.bytedance.sdk.openadsdk.core.VH.Is$1     // Catch:{ all -> 0x00c2 }
            r0.<init>()     // Catch:{ all -> 0x00c2 }
            r2.setCallBack(r0)     // Catch:{ all -> 0x00c2 }
            r3 = 0
            r4 = 0
            com.pgl.ssdk.ces.out.PglSSManager.init(r1, r2, r3, r4, r5, r6)     // Catch:{ all -> 0x00c2 }
            r7.VH()     // Catch:{ all -> 0x00c2 }
            r0 = 1
            r7.vDE = r0     // Catch:{ all -> 0x00c2 }
            goto L_0x00c8
        L_0x00c2:
            r7.nO()     // Catch:{ all -> 0x00e2 }
            r0 = 0
            r7.vDE = r0     // Catch:{ all -> 0x00e2 }
        L_0x00c8:
            boolean r0 = r7.Eq     // Catch:{ all -> 0x00d4 }
            if (r0 == 0) goto L_0x00d6
            java.lang.String r0 = com.pgl.ssdk.ces.out.PglSSManager.getLoadError()     // Catch:{ all -> 0x00d4 }
            r7.Eq(r0)     // Catch:{ all -> 0x00d4 }
            goto L_0x00d6
        L_0x00d4:
            r0 = move-exception
            goto L_0x00d8
        L_0x00d6:
            monitor-exit(r7)
            return
        L_0x00d8:
            java.lang.String r1 = "mssdk"
            java.lang.String r0 = r0.getMessage()     // Catch:{ all -> 0x00e2 }
            com.bytedance.sdk.component.utils.ySz.Eq((java.lang.String) r1, (java.lang.String) r0)     // Catch:{ all -> 0x00e2 }
            goto L_0x00e4
        L_0x00e2:
            r0 = move-exception
            goto L_0x00e6
        L_0x00e4:
            monitor-exit(r7)
            return
        L_0x00e6:
            monitor-exit(r7)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.VH.Is.Is():void");
    }

    public void vDE(String str) {
        if (Da()) {
            VH();
            PglSSManager pglSSManager = this.Is;
            if (pglSSManager != null) {
                pglSSManager.setDeviceId(str);
            }
        }
    }

    private void Eq(final String str) {
        if (!this.EM && !TextUtils.isEmpty(str)) {
            uQ.eV().Is(new vDE() {
                public Eq getLogStats() throws Exception {
                    return EM.vDE().Is("secsdk_init_error").vDE(str);
                }
            }, false);
            this.EM = true;
        }
    }

    public void Is(String str) {
        if (Da()) {
            VH();
            PglSSManager pglSSManager = this.Is;
            if (pglSSManager != null) {
                pglSSManager.setGaid(str);
            }
        }
    }

    public void Is(final Map<String, Object> map) {
        if (Da()) {
            VH();
            if (this.Is != null) {
                Bm.vDE().post(new Runnable() {
                    public void run() {
                        try {
                            Is.this.Is.setCustomInfo(map);
                        } catch (Throwable th) {
                            ySz.Eq("MSSdkImpl", "setCustomInfo", th.getMessage());
                        }
                    }
                });
            }
        }
    }

    public void Is(String str, Map<String, Object> map) {
        if (Da()) {
            VH();
            PglSSManager pglSSManager = this.Is;
            if (pglSSManager != null) {
                pglSSManager.reportNow(str, map);
            }
        }
    }

    public void Is(MotionEvent motionEvent) {
        if (vDE()) {
            VH();
            PglSSManager pglSSManager = this.Is;
            if (pglSSManager != null) {
                pglSSManager.checkEventVirtual(motionEvent);
            }
        }
    }

    public Map<String, String> Is(String str, byte[] bArr) {
        Map<String, String> featureHash;
        if (!Da() || (featureHash = this.Is.getFeatureHash(str, bArr)) == null) {
            return new HashMap();
        }
        return featureHash;
    }
}
