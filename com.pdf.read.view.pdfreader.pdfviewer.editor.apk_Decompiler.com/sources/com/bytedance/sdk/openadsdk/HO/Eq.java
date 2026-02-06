package com.bytedance.sdk.openadsdk.HO;

import android.text.TextUtils;
import android.util.Log;

public class Eq {
    /* access modifiers changed from: private */
    public Is EM;
    /* access modifiers changed from: private */
    public EM Eq;
    private final String Is = "StrategyCenter";
    /* access modifiers changed from: private */
    public int eV = 0;
    private Runnable rJU = new Runnable() {
        public void run() {
            Eq.this.vDE();
        }
    };
    /* access modifiers changed from: private */
    public vDE vDE = null;

    public Eq(EM em) {
        eV eVVar = new eV(em);
        this.Eq = eVVar;
        String Eq2 = eVVar.Eq();
        if (!TextUtils.isEmpty(Eq2) && !Eq2.startsWith("pag")) {
            Eq2 = "pag_".concat(Eq2);
        }
        this.vDE = new vDE(this.Eq.vDE(), Eq2);
    }

    /* access modifiers changed from: private */
    public void vDE() {
        EM em = this.Eq;
        if (em != null && em.eV() != null && this.Eq.rJU() != null) {
            this.Eq.Is().execute(new Runnable() {
                /* JADX WARNING: Removed duplicated region for block: B:38:0x0129 A[Catch:{ all -> 0x0123, all -> 0x001f }] */
                /* Code decompiled incorrectly, please refer to instructions dump. */
                public void run() {
                    /*
                        r5 = this;
                        java.lang.String r0 = "StrategyCenter"
                        com.bytedance.sdk.openadsdk.HO.Eq r1 = com.bytedance.sdk.openadsdk.HO.Eq.this
                        int r2 = r1.eV
                        int r2 = r2 + 1
                        int unused = r1.eV = r2
                        com.bytedance.sdk.openadsdk.HO.Eq r1 = com.bytedance.sdk.openadsdk.HO.Eq.this     // Catch:{ all -> 0x001f }
                        com.bytedance.sdk.openadsdk.HO.Is r1 = r1.EM     // Catch:{ all -> 0x001f }
                        if (r1 == 0) goto L_0x0022
                        com.bytedance.sdk.openadsdk.HO.Eq r1 = com.bytedance.sdk.openadsdk.HO.Eq.this     // Catch:{ all -> 0x001f }
                        com.bytedance.sdk.openadsdk.HO.Is r1 = r1.EM     // Catch:{ all -> 0x001f }
                        r1.Is()     // Catch:{ all -> 0x001f }
                        goto L_0x0022
                    L_0x001f:
                        r1 = move-exception
                        goto L_0x012d
                    L_0x0022:
                        java.net.URL r1 = new java.net.URL     // Catch:{ all -> 0x001f }
                        com.bytedance.sdk.openadsdk.HO.Eq r2 = com.bytedance.sdk.openadsdk.HO.Eq.this     // Catch:{ all -> 0x001f }
                        com.bytedance.sdk.openadsdk.HO.EM r2 = r2.Eq     // Catch:{ all -> 0x001f }
                        java.lang.String r2 = r2.eV()     // Catch:{ all -> 0x001f }
                        r1.<init>(r2)     // Catch:{ all -> 0x001f }
                        java.net.URLConnection r1 = r1.openConnection()     // Catch:{ all -> 0x001f }
                        java.net.HttpURLConnection r1 = (java.net.HttpURLConnection) r1     // Catch:{ all -> 0x001f }
                        com.bytedance.sdk.openadsdk.HO.Eq r2 = com.bytedance.sdk.openadsdk.HO.Eq.this     // Catch:{ all -> 0x001f }
                        com.bytedance.sdk.openadsdk.HO.EM r2 = r2.Eq     // Catch:{ all -> 0x001f }
                        java.util.Map r2 = r2.bTR()     // Catch:{ all -> 0x001f }
                        if (r2 == 0) goto L_0x0081
                        com.bytedance.sdk.openadsdk.HO.Eq r2 = com.bytedance.sdk.openadsdk.HO.Eq.this     // Catch:{ all -> 0x001f }
                        com.bytedance.sdk.openadsdk.HO.EM r2 = r2.Eq     // Catch:{ all -> 0x001f }
                        java.util.Map r2 = r2.bTR()     // Catch:{ all -> 0x001f }
                        int r2 = r2.size()     // Catch:{ all -> 0x001f }
                        if (r2 <= 0) goto L_0x0081
                        com.bytedance.sdk.openadsdk.HO.Eq r2 = com.bytedance.sdk.openadsdk.HO.Eq.this     // Catch:{ all -> 0x001f }
                        com.bytedance.sdk.openadsdk.HO.EM r2 = r2.Eq     // Catch:{ all -> 0x001f }
                        java.util.Map r2 = r2.bTR()     // Catch:{ all -> 0x001f }
                        java.util.Set r2 = r2.entrySet()     // Catch:{ all -> 0x001f }
                        java.util.Iterator r2 = r2.iterator()     // Catch:{ all -> 0x001f }
                    L_0x0065:
                        boolean r3 = r2.hasNext()     // Catch:{ all -> 0x001f }
                        if (r3 == 0) goto L_0x0081
                        java.lang.Object r3 = r2.next()     // Catch:{ all -> 0x001f }
                        java.util.Map$Entry r3 = (java.util.Map.Entry) r3     // Catch:{ all -> 0x001f }
                        java.lang.Object r4 = r3.getKey()     // Catch:{ all -> 0x001f }
                        java.lang.String r4 = (java.lang.String) r4     // Catch:{ all -> 0x001f }
                        java.lang.Object r3 = r3.getValue()     // Catch:{ all -> 0x001f }
                        java.lang.String r3 = (java.lang.String) r3     // Catch:{ all -> 0x001f }
                        r1.addRequestProperty(r4, r3)     // Catch:{ all -> 0x001f }
                        goto L_0x0065
                    L_0x0081:
                        java.lang.String r2 = "POST"
                        r1.setRequestMethod(r2)     // Catch:{ all -> 0x001f }
                        java.lang.String r2 = "Content-Type"
                        java.lang.String r3 = "application/json"
                        r1.setRequestProperty(r2, r3)     // Catch:{ all -> 0x001f }
                        java.io.OutputStream r2 = r1.getOutputStream()     // Catch:{ all -> 0x0125 }
                        com.bytedance.sdk.openadsdk.HO.Eq r3 = com.bytedance.sdk.openadsdk.HO.Eq.this     // Catch:{ all -> 0x0123 }
                        com.bytedance.sdk.openadsdk.HO.EM r3 = r3.Eq     // Catch:{ all -> 0x0123 }
                        org.json.JSONObject r3 = r3.rJU()     // Catch:{ all -> 0x0123 }
                        java.lang.String r3 = r3.toString()     // Catch:{ all -> 0x0123 }
                        byte[] r3 = r3.getBytes()     // Catch:{ all -> 0x0123 }
                        r2.write(r3)     // Catch:{ all -> 0x0123 }
                        r2.close()     // Catch:{ all -> 0x001f }
                        int r2 = r1.getResponseCode()     // Catch:{ all -> 0x001f }
                        java.lang.String r3 = "executing strategy fetch"
                        android.util.Log.i(r0, r3)     // Catch:{ all -> 0x001f }
                        r3 = 200(0xc8, float:2.8E-43)
                        if (r2 != r3) goto L_0x010d
                        java.io.BufferedReader r2 = new java.io.BufferedReader     // Catch:{ all -> 0x001f }
                        java.io.InputStreamReader r3 = new java.io.InputStreamReader     // Catch:{ all -> 0x001f }
                        java.io.InputStream r1 = r1.getInputStream()     // Catch:{ all -> 0x001f }
                        r3.<init>(r1)     // Catch:{ all -> 0x001f }
                        r2.<init>(r3)     // Catch:{ all -> 0x001f }
                        java.lang.StringBuffer r1 = new java.lang.StringBuffer     // Catch:{ all -> 0x001f }
                        r1.<init>()     // Catch:{ all -> 0x001f }
                    L_0x00c9:
                        java.lang.String r3 = r2.readLine()     // Catch:{ all -> 0x001f }
                        if (r3 == 0) goto L_0x00d3
                        r1.append(r3)     // Catch:{ all -> 0x001f }
                        goto L_0x00c9
                    L_0x00d3:
                        r2.close()     // Catch:{ all -> 0x001f }
                        java.lang.String r1 = r1.toString()     // Catch:{ all -> 0x001f }
                        com.bytedance.sdk.openadsdk.HO.Eq r2 = com.bytedance.sdk.openadsdk.HO.Eq.this     // Catch:{ all -> 0x001f }
                        com.bytedance.sdk.openadsdk.HO.EM r2 = r2.Eq     // Catch:{ all -> 0x001f }
                        org.json.JSONObject r3 = new org.json.JSONObject     // Catch:{ all -> 0x001f }
                        r3.<init>(r1)     // Catch:{ all -> 0x001f }
                        org.json.JSONObject r1 = r2.Is(r3)     // Catch:{ all -> 0x001f }
                        com.bytedance.sdk.openadsdk.HO.Eq r2 = com.bytedance.sdk.openadsdk.HO.Eq.this     // Catch:{ all -> 0x001f }
                        com.bytedance.sdk.openadsdk.HO.vDE r2 = r2.vDE     // Catch:{ all -> 0x001f }
                        r2.Is()     // Catch:{ all -> 0x001f }
                        com.bytedance.sdk.openadsdk.HO.Eq r2 = com.bytedance.sdk.openadsdk.HO.Eq.this     // Catch:{ all -> 0x001f }
                        com.bytedance.sdk.openadsdk.HO.vDE r2 = r2.vDE     // Catch:{ all -> 0x001f }
                        r2.Is(r1)     // Catch:{ all -> 0x001f }
                        com.bytedance.sdk.openadsdk.HO.Eq r1 = com.bytedance.sdk.openadsdk.HO.Eq.this     // Catch:{ all -> 0x001f }
                        com.bytedance.sdk.openadsdk.HO.Is r1 = r1.EM     // Catch:{ all -> 0x001f }
                        if (r1 == 0) goto L_0x0153
                        com.bytedance.sdk.openadsdk.HO.Eq r1 = com.bytedance.sdk.openadsdk.HO.Eq.this     // Catch:{ all -> 0x001f }
                        com.bytedance.sdk.openadsdk.HO.Is r1 = r1.EM     // Catch:{ all -> 0x001f }
                        r1.vDE()     // Catch:{ all -> 0x001f }
                        goto L_0x0153
                    L_0x010d:
                        com.bytedance.sdk.openadsdk.HO.Eq r3 = com.bytedance.sdk.openadsdk.HO.Eq.this     // Catch:{ all -> 0x001f }
                        com.bytedance.sdk.openadsdk.HO.Is r3 = r3.EM     // Catch:{ all -> 0x001f }
                        if (r3 == 0) goto L_0x0153
                        com.bytedance.sdk.openadsdk.HO.Eq r3 = com.bytedance.sdk.openadsdk.HO.Eq.this     // Catch:{ all -> 0x001f }
                        com.bytedance.sdk.openadsdk.HO.Is r3 = r3.EM     // Catch:{ all -> 0x001f }
                        java.lang.String r1 = r1.getResponseMessage()     // Catch:{ all -> 0x001f }
                        r3.Is(r2, r1)     // Catch:{ all -> 0x001f }
                        goto L_0x0153
                    L_0x0123:
                        r1 = move-exception
                        goto L_0x0127
                    L_0x0125:
                        r1 = move-exception
                        r2 = 0
                    L_0x0127:
                        if (r2 == 0) goto L_0x012c
                        r2.close()     // Catch:{ all -> 0x001f }
                    L_0x012c:
                        throw r1     // Catch:{ all -> 0x001f }
                    L_0x012d:
                        java.lang.String r2 = r1.getMessage()
                        if (r2 != 0) goto L_0x0136
                        java.lang.String r2 = "error "
                        goto L_0x013a
                    L_0x0136:
                        java.lang.String r2 = r1.getMessage()
                    L_0x013a:
                        android.util.Log.e(r0, r2)
                        com.bytedance.sdk.openadsdk.HO.Eq r0 = com.bytedance.sdk.openadsdk.HO.Eq.this
                        com.bytedance.sdk.openadsdk.HO.Is r0 = r0.EM
                        if (r0 == 0) goto L_0x0153
                        com.bytedance.sdk.openadsdk.HO.Eq r0 = com.bytedance.sdk.openadsdk.HO.Eq.this
                        com.bytedance.sdk.openadsdk.HO.Is r0 = r0.EM
                        r2 = -1
                        java.lang.String r1 = r1.getMessage()
                        r0.Is(r2, r1)
                    L_0x0153:
                        com.bytedance.sdk.openadsdk.HO.Eq r0 = com.bytedance.sdk.openadsdk.HO.Eq.this
                        com.bytedance.sdk.openadsdk.HO.vDE r0 = r0.vDE
                        java.lang.String r1 = "local_last_update_time"
                        long r2 = java.lang.System.currentTimeMillis()
                        r0.Is((java.lang.String) r1, (long) r2)
                        com.bytedance.sdk.openadsdk.HO.Eq r0 = com.bytedance.sdk.openadsdk.HO.Eq.this
                        r0.Is()
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.HO.Eq.AnonymousClass1.run():void");
                }
            });
        }
    }

    public void Is(Is is) {
        this.EM = is;
    }

    public void Is() {
        if (this.Eq != null) {
            int i = 3600000;
            int Is2 = this.vDE.Is("req_interval", 3600000);
            long j = 0;
            long vDE2 = this.vDE.vDE("local_last_update_time", 0);
            if (Is2 >= 600000 && Is2 <= 86400000) {
                i = Is2;
            }
            long currentTimeMillis = System.currentTimeMillis() - vDE2;
            Log.i("StrategyCenter", "before  realInterval=".concat(String.valueOf(currentTimeMillis)));
            if (currentTimeMillis >= 0) {
                long j2 = (long) i;
                if (currentTimeMillis <= j2) {
                    j = j2 - currentTimeMillis;
                }
            }
            Log.i("StrategyCenter", "after  realInterval=".concat(String.valueOf(j)));
            this.Eq.EM().removeCallbacks(this.rJU);
            if (this.eV <= 24) {
                this.Eq.EM().postDelayed(this.rJU, j);
            }
        }
    }

    public int Is(String str, int i) {
        vDE vde = this.vDE;
        if (vde == null) {
            return i;
        }
        return vde.Is(str, i);
    }

    public String Is(String str, String str2) {
        vDE vde = this.vDE;
        if (vde == null) {
            return str2;
        }
        return vde.Is(str, str2);
    }

    public boolean Is(String str, boolean z) {
        vDE vde = this.vDE;
        if (vde == null) {
            return z;
        }
        return vde.Is(str, z);
    }
}
