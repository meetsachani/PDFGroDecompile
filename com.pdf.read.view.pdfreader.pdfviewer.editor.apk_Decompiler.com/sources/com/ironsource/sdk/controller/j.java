package com.ironsource.sdk.controller;

import com.ironsource.al;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.nh;
import com.ironsource.q9;
import com.ironsource.rp;
import com.ironsource.sdk.utils.IronSourceStorageUtils;
import com.ironsource.vc;
import com.ironsource.vh;
import com.ironsource.xc;
import com.ironsource.zk;
import org.json.JSONObject;

class j {
    private final String a;

    /* renamed from: b  reason: collision with root package name */
    private final xc f5161b;

    public class a implements rp {
        final /* synthetic */ al a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ zk f5162b;

        public a(al alVar, zk zkVar) {
            this.a = alVar;
            this.f5162b = zkVar;
        }

        public void a(vh vhVar) {
            try {
                al alVar = this.a;
                zk zkVar = this.f5162b;
                alVar.b(zkVar, j.this.a(zkVar, vhVar.a()));
            } catch (Exception e) {
                q9.d().a((Throwable) e);
                IronLog.INTERNAL.error(e.toString());
            }
        }

        public void a(vh vhVar, nh nhVar) {
            try {
                al alVar = this.a;
                zk zkVar = this.f5162b;
                alVar.a(zkVar, j.this.a(zkVar, nhVar.b()));
            } catch (Exception e) {
                q9.d().a((Throwable) e);
                IronLog.INTERNAL.error(e.toString());
            }
        }
    }

    public j(String str, xc xcVar) {
        this.a = str;
        this.f5161b = xcVar;
    }

    private rp a(zk zkVar, al alVar) {
        return new a(alVar, zkVar);
    }

    private vh b(JSONObject jSONObject, String str) throws Exception {
        if (!jSONObject.has(vc.c.c) || !jSONObject.has(vc.c.f5292b)) {
            throw new Exception(vc.a.a);
        }
        String string = jSONObject.getString(vc.c.c);
        return new vh(IronSourceStorageUtils.buildAbsolutePathToDirInCache(str, string), jSONObject.getString(vc.c.f5292b));
    }

    private vh a(JSONObject jSONObject, String str) throws Exception {
        if (jSONObject.has(vc.c.d)) {
            return new vh(IronSourceStorageUtils.buildAbsolutePathToDirInCache(str, jSONObject.getString(vc.c.d)));
        }
        throw new Exception(vc.a.f5290b);
    }

    private JSONObject a(zk zkVar, long j) {
        try {
            return zkVar.e().put("result", j);
        } catch (Exception e) {
            q9.d().a((Throwable) e);
            IronLog.INTERNAL.error(e.toString());
            return new JSONObject();
        }
    }

    /* access modifiers changed from: private */
    public JSONObject a(zk zkVar, String str) {
        try {
            return zkVar.e().put("errMsg", str);
        } catch (Exception e) {
            q9.d().a((Throwable) e);
            IronLog.INTERNAL.error(e.toString());
            return new JSONObject();
        }
    }

    /* access modifiers changed from: private */
    public JSONObject a(zk zkVar, JSONObject jSONObject) {
        try {
            return zkVar.e().put("result", jSONObject);
        } catch (Exception e) {
            q9.d().a((Throwable) e);
            IronLog.INTERNAL.error(e.toString());
            return new JSONObject();
        }
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void a(org.json.JSONObject r10, com.ironsource.yk r11) {
        /*
            r9 = this;
            com.ironsource.zk r0 = new com.ironsource.zk
            r0.<init>(r10)
            com.ironsource.al r10 = new com.ironsource.al
            r10.<init>(r11)
            java.lang.String r11 = r0.b()     // Catch:{ Exception -> 0x0034 }
            org.json.JSONObject r1 = r0.c()     // Catch:{ Exception -> 0x0034 }
            java.lang.String r2 = r9.a     // Catch:{ Exception -> 0x0034 }
            com.ironsource.vh r4 = r9.b(r1, r2)     // Catch:{ Exception -> 0x0034 }
            java.lang.String r2 = r9.a     // Catch:{ Exception -> 0x0034 }
            com.ironsource.sdk.utils.IronSourceStorageUtils.ensurePathSafety(r4, r2)     // Catch:{ Exception -> 0x0034 }
            int r2 = r11.hashCode()     // Catch:{ Exception -> 0x0034 }
            r3 = 2
            r5 = 4
            r6 = 5
            r7 = 1
            r8 = 3
            switch(r2) {
                case -2073025383: goto L_0x005f;
                case -1137024519: goto L_0x0055;
                case -318115535: goto L_0x004b;
                case 537556755: goto L_0x0041;
                case 1764172231: goto L_0x0037;
                case 1953259713: goto L_0x002a;
                default: goto L_0x0029;
            }     // Catch:{ Exception -> 0x0034 }
        L_0x0029:
            goto L_0x0069
        L_0x002a:
            java.lang.String r2 = "getFiles"
            boolean r11 = r11.equals(r2)     // Catch:{ Exception -> 0x0034 }
            if (r11 == 0) goto L_0x0069
            r11 = r8
            goto L_0x006a
        L_0x0034:
            r11 = move-exception
            goto L_0x00d1
        L_0x0037:
            java.lang.String r2 = "deleteFile"
            boolean r11 = r11.equals(r2)     // Catch:{ Exception -> 0x0034 }
            if (r11 == 0) goto L_0x0069
            r11 = r7
            goto L_0x006a
        L_0x0041:
            java.lang.String r2 = "updateAttributesOfFile"
            boolean r11 = r11.equals(r2)     // Catch:{ Exception -> 0x0034 }
            if (r11 == 0) goto L_0x0069
            r11 = r6
            goto L_0x006a
        L_0x004b:
            java.lang.String r2 = "getTotalSizeOfFiles"
            boolean r11 = r11.equals(r2)     // Catch:{ Exception -> 0x0034 }
            if (r11 == 0) goto L_0x0069
            r11 = r5
            goto L_0x006a
        L_0x0055:
            java.lang.String r2 = "deleteFolder"
            boolean r11 = r11.equals(r2)     // Catch:{ Exception -> 0x0034 }
            if (r11 == 0) goto L_0x0069
            r11 = r3
            goto L_0x006a
        L_0x005f:
            java.lang.String r2 = "saveFile"
            boolean r11 = r11.equals(r2)     // Catch:{ Exception -> 0x0034 }
            if (r11 == 0) goto L_0x0069
            r11 = 0
            goto L_0x006a
        L_0x0069:
            r11 = -1
        L_0x006a:
            if (r11 == 0) goto L_0x00b5
            if (r11 == r7) goto L_0x00a7
            if (r11 == r3) goto L_0x009d
            if (r11 == r8) goto L_0x0096
            if (r11 == r5) goto L_0x008b
            if (r11 == r6) goto L_0x0077
            goto L_0x00e3
        L_0x0077:
            java.lang.String r11 = "attributesToUpdate"
            org.json.JSONObject r11 = r1.optJSONObject(r11)     // Catch:{ Exception -> 0x0034 }
            com.ironsource.xc r1 = r9.f5161b     // Catch:{ Exception -> 0x0034 }
            r1.a(r4, r11)     // Catch:{ Exception -> 0x0034 }
            org.json.JSONObject r11 = r4.a()     // Catch:{ Exception -> 0x0034 }
        L_0x0086:
            org.json.JSONObject r11 = r9.a((com.ironsource.zk) r0, (org.json.JSONObject) r11)     // Catch:{ Exception -> 0x0034 }
            goto L_0x00b1
        L_0x008b:
            com.ironsource.xc r11 = r9.f5161b     // Catch:{ Exception -> 0x0034 }
            long r1 = r11.d(r4)     // Catch:{ Exception -> 0x0034 }
            org.json.JSONObject r11 = r9.a((com.ironsource.zk) r0, (long) r1)     // Catch:{ Exception -> 0x0034 }
            goto L_0x00b1
        L_0x0096:
            com.ironsource.xc r11 = r9.f5161b     // Catch:{ Exception -> 0x0034 }
            org.json.JSONObject r11 = r11.c(r4)     // Catch:{ Exception -> 0x0034 }
            goto L_0x0086
        L_0x009d:
            com.ironsource.xc r11 = r9.f5161b     // Catch:{ Exception -> 0x0034 }
            r11.b(r4)     // Catch:{ Exception -> 0x0034 }
            org.json.JSONObject r11 = r4.a()     // Catch:{ Exception -> 0x0034 }
            goto L_0x0086
        L_0x00a7:
            com.ironsource.xc r11 = r9.f5161b     // Catch:{ Exception -> 0x0034 }
            r11.a((com.ironsource.vh) r4)     // Catch:{ Exception -> 0x0034 }
            org.json.JSONObject r11 = r4.a()     // Catch:{ Exception -> 0x0034 }
            goto L_0x0086
        L_0x00b1:
            r10.b(r0, r11)     // Catch:{ Exception -> 0x0034 }
            goto L_0x00e3
        L_0x00b5:
            java.lang.String r11 = "fileUrl"
            java.lang.String r5 = r1.optString(r11)     // Catch:{ Exception -> 0x0034 }
            java.lang.String r11 = "connectionTimeout"
            int r6 = r1.optInt(r11)     // Catch:{ Exception -> 0x0034 }
            java.lang.String r11 = "readTimeout"
            int r7 = r1.optInt(r11)     // Catch:{ Exception -> 0x0034 }
            com.ironsource.rp r8 = r9.a((com.ironsource.zk) r0, (com.ironsource.al) r10)     // Catch:{ Exception -> 0x0034 }
            com.ironsource.xc r3 = r9.f5161b     // Catch:{ Exception -> 0x0034 }
            r3.a(r4, r5, r6, r7, r8)     // Catch:{ Exception -> 0x0034 }
            goto L_0x00e3
        L_0x00d1:
            com.ironsource.q9 r1 = com.ironsource.q9.d()
            r1.a((java.lang.Throwable) r11)
            java.lang.String r11 = r11.getMessage()
            org.json.JSONObject r11 = r9.a((com.ironsource.zk) r0, (java.lang.String) r11)
            r10.a(r0, r11)
        L_0x00e3:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.sdk.controller.j.a(org.json.JSONObject, com.ironsource.yk):void");
    }
}
