package com.ironsource.sdk.controller;

import android.content.Context;
import com.ironsource.jp;
import org.json.JSONException;
import org.json.JSONObject;

public class o {
    private static final String c = "o";
    private static final String d = "activate";
    private static final String e = "startSession";
    private static final String f = "finishSession";
    private static final String g = "impressionOccurred";
    private static final String h = "getOmidData";
    private static final String i = "omidFunction";
    private static final String j = "omidParams";
    private static final String k = "success";
    private static final String l = "fail";
    private static final String m = "%s | unsupported OMID API";
    private final Context a;

    /* renamed from: b  reason: collision with root package name */
    private final jp f5176b = new jp();

    public static class b {
        String a;

        /* renamed from: b  reason: collision with root package name */
        JSONObject f5177b;
        String c;
        String d;

        private b() {
        }
    }

    public o(Context context) {
        this.a = context;
    }

    private b a(String str) throws JSONException {
        JSONObject jSONObject = new JSONObject(str);
        b bVar = new b();
        bVar.a = jSONObject.optString(i);
        bVar.f5177b = jSONObject.optJSONObject(j);
        bVar.c = jSONObject.optString("success");
        bVar.d = jSONObject.optString("fail");
        return bVar;
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void a(java.lang.String r9, com.ironsource.yk r10) throws java.lang.Exception {
        /*
            r8 = this;
            com.ironsource.sdk.controller.o$b r9 = r8.a(r9)
            com.ironsource.is r0 = new com.ironsource.is
            r0.<init>()
            org.json.JSONObject r1 = r9.f5177b
            if (r1 == 0) goto L_0x001e
            java.lang.String r2 = ""
            java.lang.String r3 = "adViewId"
            java.lang.String r1 = r1.optString(r3, r2)
            boolean r2 = android.text.TextUtils.isEmpty(r1)
            if (r2 != 0) goto L_0x001e
            r0.b(r3, r1)
        L_0x001e:
            r1 = 0
            java.lang.String r2 = r9.a     // Catch:{ Exception -> 0x0037 }
            int r3 = r2.hashCode()     // Catch:{ Exception -> 0x0037 }
            r4 = 4
            r5 = 2
            r6 = 3
            r7 = 1
            switch(r3) {
                case -1655974669: goto L_0x0058;
                case -984459207: goto L_0x004e;
                case 70701699: goto L_0x0044;
                case 1208109646: goto L_0x003a;
                case 1850541012: goto L_0x002d;
                default: goto L_0x002c;
            }     // Catch:{ Exception -> 0x0037 }
        L_0x002c:
            goto L_0x0062
        L_0x002d:
            java.lang.String r3 = "startSession"
            boolean r2 = r2.equals(r3)     // Catch:{ Exception -> 0x0037 }
            if (r2 == 0) goto L_0x0062
            r2 = r7
            goto L_0x0063
        L_0x0037:
            r2 = move-exception
            goto L_0x00b3
        L_0x003a:
            java.lang.String r3 = "impressionOccurred"
            boolean r2 = r2.equals(r3)     // Catch:{ Exception -> 0x0037 }
            if (r2 == 0) goto L_0x0062
            r2 = r6
            goto L_0x0063
        L_0x0044:
            java.lang.String r3 = "finishSession"
            boolean r2 = r2.equals(r3)     // Catch:{ Exception -> 0x0037 }
            if (r2 == 0) goto L_0x0062
            r2 = r5
            goto L_0x0063
        L_0x004e:
            java.lang.String r3 = "getOmidData"
            boolean r2 = r2.equals(r3)     // Catch:{ Exception -> 0x0037 }
            if (r2 == 0) goto L_0x0062
            r2 = r4
            goto L_0x0063
        L_0x0058:
            java.lang.String r3 = "activate"
            boolean r2 = r2.equals(r3)     // Catch:{ Exception -> 0x0037 }
            if (r2 == 0) goto L_0x0062
            r2 = r1
            goto L_0x0063
        L_0x0062:
            r2 = -1
        L_0x0063:
            if (r2 == 0) goto L_0x00a1
            if (r2 == r7) goto L_0x0099
            if (r2 == r5) goto L_0x0091
            if (r2 == r6) goto L_0x0089
            if (r2 != r4) goto L_0x0070
        L_0x006d:
            com.ironsource.jp r2 = r8.f5176b     // Catch:{ Exception -> 0x0037 }
            goto L_0x00a9
        L_0x0070:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException     // Catch:{ Exception -> 0x0037 }
            java.lang.String r3 = r9.a     // Catch:{ Exception -> 0x0037 }
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x0037 }
            r4.<init>()     // Catch:{ Exception -> 0x0037 }
            r4.append(r3)     // Catch:{ Exception -> 0x0037 }
            java.lang.String r3 = " | unsupported OMID API"
            r4.append(r3)     // Catch:{ Exception -> 0x0037 }
            java.lang.String r3 = r4.toString()     // Catch:{ Exception -> 0x0037 }
            r2.<init>(r3)     // Catch:{ Exception -> 0x0037 }
            throw r2     // Catch:{ Exception -> 0x0037 }
        L_0x0089:
            com.ironsource.jp r2 = r8.f5176b     // Catch:{ Exception -> 0x0037 }
            org.json.JSONObject r3 = r9.f5177b     // Catch:{ Exception -> 0x0037 }
            r2.c(r3)     // Catch:{ Exception -> 0x0037 }
            goto L_0x00ad
        L_0x0091:
            com.ironsource.jp r2 = r8.f5176b     // Catch:{ Exception -> 0x0037 }
            org.json.JSONObject r3 = r9.f5177b     // Catch:{ Exception -> 0x0037 }
            r2.b(r3)     // Catch:{ Exception -> 0x0037 }
            goto L_0x00ad
        L_0x0099:
            com.ironsource.jp r2 = r8.f5176b     // Catch:{ Exception -> 0x0037 }
            org.json.JSONObject r3 = r9.f5177b     // Catch:{ Exception -> 0x0037 }
            r2.d(r3)     // Catch:{ Exception -> 0x0037 }
            goto L_0x00ad
        L_0x00a1:
            com.ironsource.jp r2 = r8.f5176b     // Catch:{ Exception -> 0x0037 }
            android.content.Context r3 = r8.a     // Catch:{ Exception -> 0x0037 }
            r2.a((android.content.Context) r3)     // Catch:{ Exception -> 0x0037 }
            goto L_0x006d
        L_0x00a9:
            com.ironsource.is r0 = r2.a()     // Catch:{ Exception -> 0x0037 }
        L_0x00ad:
            java.lang.String r2 = r9.c     // Catch:{ Exception -> 0x0037 }
            r10.a((boolean) r7, (java.lang.String) r2, (com.ironsource.is) r0)     // Catch:{ Exception -> 0x0037 }
            goto L_0x00e9
        L_0x00b3:
            com.ironsource.q9 r3 = com.ironsource.q9.d()
            r3.a((java.lang.Throwable) r2)
            java.lang.String r3 = r2.getMessage()
            java.lang.String r4 = "errMsg"
            r0.b(r4, r3)
            java.lang.String r3 = c
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "OMIDJSAdapter "
            r4.<init>(r5)
            java.lang.String r5 = r9.a
            r4.append(r5)
            java.lang.String r5 = " Exception: "
            r4.append(r5)
            java.lang.String r2 = r2.getMessage()
            r4.append(r2)
            java.lang.String r2 = r4.toString()
            com.ironsource.sdk.utils.Logger.i(r3, r2)
            java.lang.String r9 = r9.d
            r10.a((boolean) r1, (java.lang.String) r9, (com.ironsource.is) r0)
        L_0x00e9:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.sdk.controller.o.a(java.lang.String, com.ironsource.yk):void");
    }
}
