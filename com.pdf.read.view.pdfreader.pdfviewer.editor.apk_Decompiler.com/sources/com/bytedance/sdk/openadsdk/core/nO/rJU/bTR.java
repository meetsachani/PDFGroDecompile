package com.bytedance.sdk.openadsdk.core.nO.rJU;

public class bTR {
    /* JADX WARNING: Removed duplicated region for block: B:24:0x007d A[Catch:{ all -> 0x00d7 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void Is(java.lang.String r15, com.bytedance.sdk.openadsdk.core.model.feP r16, java.lang.String r17, java.util.Map<java.lang.String, java.lang.String> r18) {
        /*
            r14 = this;
            r0 = r15
            r1 = r18
            java.lang.String r2 = "label"
            if (r1 == 0) goto L_0x00d7
            boolean r3 = r18.isEmpty()     // Catch:{ all -> 0x00d7 }
            if (r3 != 0) goto L_0x00d7
            java.lang.Object r3 = r1.get(r2)     // Catch:{ all -> 0x00d7 }
            r7 = r3
            java.lang.String r7 = (java.lang.String) r7     // Catch:{ all -> 0x00d7 }
            boolean r3 = android.text.TextUtils.isEmpty(r7)     // Catch:{ all -> 0x00d7 }
            if (r3 == 0) goto L_0x001b
            return
        L_0x001b:
            org.json.JSONObject r12 = new org.json.JSONObject     // Catch:{ all -> 0x00d7 }
            r12.<init>()     // Catch:{ all -> 0x00d7 }
            java.lang.String r3 = r16.TO()     // Catch:{ all -> 0x00d7 }
            java.lang.String r4 = "sendLogExtra"
            boolean r4 = r4.equals(r15)     // Catch:{ all -> 0x00d7 }
            java.lang.String r5 = "log_extra"
            if (r4 == 0) goto L_0x006d
            boolean r4 = android.text.TextUtils.isEmpty(r3)     // Catch:{ all -> 0x00d7 }
            if (r4 != 0) goto L_0x006d
            org.json.JSONObject r4 = new org.json.JSONObject     // Catch:{ all -> 0x00d7 }
            r4.<init>(r3)     // Catch:{ all -> 0x00d7 }
            java.util.Set r3 = r18.entrySet()     // Catch:{ all -> 0x00d7 }
            java.util.Iterator r3 = r3.iterator()     // Catch:{ all -> 0x00d7 }
        L_0x0041:
            boolean r6 = r3.hasNext()     // Catch:{ all -> 0x00d7 }
            if (r6 == 0) goto L_0x0065
            java.lang.Object r6 = r3.next()     // Catch:{ all -> 0x00d7 }
            java.util.Map$Entry r6 = (java.util.Map.Entry) r6     // Catch:{ all -> 0x00d7 }
            java.lang.Object r8 = r6.getKey()     // Catch:{ all -> 0x00d7 }
            boolean r8 = r2.equals(r8)     // Catch:{ all -> 0x00d7 }
            if (r8 != 0) goto L_0x0041
            java.lang.Object r8 = r6.getKey()     // Catch:{ all -> 0x00d7 }
            java.lang.String r8 = (java.lang.String) r8     // Catch:{ all -> 0x00d7 }
            java.lang.Object r6 = r6.getValue()     // Catch:{ all -> 0x00d7 }
            r4.put(r8, r6)     // Catch:{ all -> 0x00d7 }
            goto L_0x0041
        L_0x0065:
            java.lang.String r3 = r4.toString()     // Catch:{ all -> 0x00d7 }
            r12.put(r5, r3)     // Catch:{ all -> 0x00d7 }
            goto L_0x0070
        L_0x006d:
            r12.put(r5, r3)     // Catch:{ all -> 0x00d7 }
        L_0x0070:
            org.json.JSONObject r3 = new org.json.JSONObject     // Catch:{ all -> 0x00d7 }
            r3.<init>()     // Catch:{ all -> 0x00d7 }
            java.lang.String r4 = "sendAdExtra"
            boolean r0 = r4.equals(r15)     // Catch:{ all -> 0x00d7 }
            if (r0 == 0) goto L_0x00a9
            java.util.Set r0 = r18.entrySet()     // Catch:{ all -> 0x00d7 }
            java.util.Iterator r0 = r0.iterator()     // Catch:{ all -> 0x00d7 }
        L_0x0085:
            boolean r1 = r0.hasNext()     // Catch:{ all -> 0x00d7 }
            if (r1 == 0) goto L_0x00a9
            java.lang.Object r1 = r0.next()     // Catch:{ all -> 0x00d7 }
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1     // Catch:{ all -> 0x00d7 }
            java.lang.Object r4 = r1.getKey()     // Catch:{ all -> 0x00d7 }
            boolean r4 = r2.equals(r4)     // Catch:{ all -> 0x00d7 }
            if (r4 != 0) goto L_0x0085
            java.lang.Object r4 = r1.getKey()     // Catch:{ all -> 0x00d7 }
            java.lang.String r4 = (java.lang.String) r4     // Catch:{ all -> 0x00d7 }
            java.lang.Object r1 = r1.getValue()     // Catch:{ all -> 0x00d7 }
            r3.put(r4, r1)     // Catch:{ all -> 0x00d7 }
            goto L_0x0085
        L_0x00a9:
            java.lang.String r0 = "ad_extra_data"
            java.lang.String r1 = r3.toString()     // Catch:{ all -> 0x00d7 }
            r12.put(r0, r1)     // Catch:{ all -> 0x00d7 }
            java.lang.String r0 = "ua_policy"
            int r1 = r16.CM()     // Catch:{ all -> 0x00d7 }
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)     // Catch:{ all -> 0x00d7 }
            r12.putOpt(r0, r1)     // Catch:{ all -> 0x00d7 }
            java.lang.String r5 = "app_union"
            java.lang.String r0 = r16.GVh()     // Catch:{ all -> 0x00d7 }
            long r8 = java.lang.Long.parseLong(r0)     // Catch:{ all -> 0x00d7 }
            boolean r13 = com.bytedance.sdk.openadsdk.core.model.ID.eV((com.bytedance.sdk.openadsdk.core.model.feP) r16)     // Catch:{ all -> 0x00d7 }
            r10 = 0
            r4 = r16
            r6 = r17
            com.bytedance.sdk.openadsdk.EM.Eq.Is((com.bytedance.sdk.openadsdk.core.model.feP) r4, (java.lang.String) r5, (java.lang.String) r6, (java.lang.String) r7, (long) r8, (long) r10, (org.json.JSONObject) r12, (boolean) r13)     // Catch:{ all -> 0x00d7 }
        L_0x00d7:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.nO.rJU.bTR.Is(java.lang.String, com.bytedance.sdk.openadsdk.core.model.feP, java.lang.String, java.util.Map):void");
    }
}
