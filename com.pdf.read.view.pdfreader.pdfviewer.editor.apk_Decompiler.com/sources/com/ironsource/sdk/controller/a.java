package com.ironsource.sdk.controller;

import android.content.Context;
import android.text.TextUtils;
import com.ironsource.eh;
import com.ironsource.ex;
import com.ironsource.jh;
import com.ironsource.tx;
import org.json.JSONException;
import org.json.JSONObject;

public class a implements eh {
    private static final String d = "loadWithUrl";
    private static final String e = "sendMessage";
    public static final String f = "removeAdView";
    public static final String g = "webviewAction";
    public static final String h = "handleGetViewVisibility";
    private static final String i = "functionName";
    private static final String j = "functionParams";
    private static final String k = "success";
    private static final String l = "fail";
    public static final String m = "errMsg";
    private static final String n = "%s | unsupported AdViews API";
    private tx a;

    /* renamed from: b  reason: collision with root package name */
    private jh f5132b = jh.a();
    private Context c;

    public static class b {
        String a;

        /* renamed from: b  reason: collision with root package name */
        JSONObject f5133b;
        String c;
        String d;

        private b() {
        }
    }

    public a(Context context) {
        this.c = context;
    }

    private b a(String str) throws JSONException {
        JSONObject jSONObject = new JSONObject(str);
        b bVar = new b();
        bVar.a = jSONObject.optString("functionName");
        bVar.f5133b = jSONObject.optJSONObject("functionParams");
        bVar.c = jSONObject.optString("success");
        bVar.d = jSONObject.optString("fail");
        return bVar;
    }

    public void a(tx txVar) {
        this.a = txVar;
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void a(java.lang.String r10, com.ironsource.yk r11) throws java.lang.Exception {
        /*
            r9 = this;
            com.ironsource.sdk.controller.a$b r10 = r9.a((java.lang.String) r10)
            com.ironsource.is r0 = new com.ironsource.is
            r0.<init>()
            r1 = 0
            java.lang.String r2 = r10.a     // Catch:{ Exception -> 0x0022 }
            int r3 = r2.hashCode()     // Catch:{ Exception -> 0x0022 }
            r4 = 2
            r5 = 1
            r6 = 3
            r7 = 4
            switch(r3) {
                case -1384357108: goto L_0x0043;
                case 691453791: goto L_0x0039;
                case 842351363: goto L_0x002f;
                case 1182065477: goto L_0x0025;
                case 1491535759: goto L_0x0018;
                default: goto L_0x0017;
            }     // Catch:{ Exception -> 0x0022 }
        L_0x0017:
            goto L_0x004d
        L_0x0018:
            java.lang.String r3 = "webviewAction"
            boolean r2 = r2.equals(r3)     // Catch:{ Exception -> 0x0022 }
            if (r2 == 0) goto L_0x004d
            r2 = r7
            goto L_0x004e
        L_0x0022:
            r2 = move-exception
            goto L_0x00b1
        L_0x0025:
            java.lang.String r3 = "handleGetViewVisibility"
            boolean r2 = r2.equals(r3)     // Catch:{ Exception -> 0x0022 }
            if (r2 == 0) goto L_0x004d
            r2 = r6
            goto L_0x004e
        L_0x002f:
            java.lang.String r3 = "loadWithUrl"
            boolean r2 = r2.equals(r3)     // Catch:{ Exception -> 0x0022 }
            if (r2 == 0) goto L_0x004d
            r2 = r1
            goto L_0x004e
        L_0x0039:
            java.lang.String r3 = "sendMessage"
            boolean r2 = r2.equals(r3)     // Catch:{ Exception -> 0x0022 }
            if (r2 == 0) goto L_0x004d
            r2 = r5
            goto L_0x004e
        L_0x0043:
            java.lang.String r3 = "removeAdView"
            boolean r2 = r2.equals(r3)     // Catch:{ Exception -> 0x0022 }
            if (r2 == 0) goto L_0x004d
            r2 = r4
            goto L_0x004e
        L_0x004d:
            r2 = -1
        L_0x004e:
            if (r2 == 0) goto L_0x00a2
            if (r2 == r5) goto L_0x0096
            if (r2 == r4) goto L_0x008a
            if (r2 == r6) goto L_0x007e
            if (r2 != r7) goto L_0x0065
            com.ironsource.jh r2 = r9.f5132b     // Catch:{ Exception -> 0x0022 }
            org.json.JSONObject r3 = r10.f5133b     // Catch:{ Exception -> 0x0022 }
            java.lang.String r4 = r10.c     // Catch:{ Exception -> 0x0022 }
            java.lang.String r5 = r10.d     // Catch:{ Exception -> 0x0022 }
            r2.b(r3, r4, r5)     // Catch:{ Exception -> 0x0022 }
            goto L_0x00d9
        L_0x0065:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException     // Catch:{ Exception -> 0x0022 }
            java.lang.String r3 = r10.a     // Catch:{ Exception -> 0x0022 }
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x0022 }
            r4.<init>()     // Catch:{ Exception -> 0x0022 }
            r4.append(r3)     // Catch:{ Exception -> 0x0022 }
            java.lang.String r3 = " | unsupported AdViews API"
            r4.append(r3)     // Catch:{ Exception -> 0x0022 }
            java.lang.String r3 = r4.toString()     // Catch:{ Exception -> 0x0022 }
            r2.<init>(r3)     // Catch:{ Exception -> 0x0022 }
            throw r2     // Catch:{ Exception -> 0x0022 }
        L_0x007e:
            com.ironsource.jh r2 = r9.f5132b     // Catch:{ Exception -> 0x0022 }
            org.json.JSONObject r3 = r10.f5133b     // Catch:{ Exception -> 0x0022 }
            java.lang.String r4 = r10.c     // Catch:{ Exception -> 0x0022 }
            java.lang.String r5 = r10.d     // Catch:{ Exception -> 0x0022 }
            r2.a(r3, r4, r5)     // Catch:{ Exception -> 0x0022 }
            goto L_0x00d9
        L_0x008a:
            com.ironsource.jh r2 = r9.f5132b     // Catch:{ Exception -> 0x0022 }
            org.json.JSONObject r3 = r10.f5133b     // Catch:{ Exception -> 0x0022 }
            java.lang.String r4 = r10.c     // Catch:{ Exception -> 0x0022 }
            java.lang.String r5 = r10.d     // Catch:{ Exception -> 0x0022 }
            r2.c(r3, r4, r5)     // Catch:{ Exception -> 0x0022 }
            goto L_0x00d9
        L_0x0096:
            com.ironsource.jh r2 = r9.f5132b     // Catch:{ Exception -> 0x0022 }
            org.json.JSONObject r3 = r10.f5133b     // Catch:{ Exception -> 0x0022 }
            java.lang.String r4 = r10.c     // Catch:{ Exception -> 0x0022 }
            java.lang.String r5 = r10.d     // Catch:{ Exception -> 0x0022 }
            r2.d(r3, r4, r5)     // Catch:{ Exception -> 0x0022 }
            goto L_0x00d9
        L_0x00a2:
            com.ironsource.jh r3 = r9.f5132b     // Catch:{ Exception -> 0x0022 }
            org.json.JSONObject r5 = r10.f5133b     // Catch:{ Exception -> 0x0022 }
            android.content.Context r6 = r9.c     // Catch:{ Exception -> 0x0022 }
            java.lang.String r7 = r10.c     // Catch:{ Exception -> 0x0022 }
            java.lang.String r8 = r10.d     // Catch:{ Exception -> 0x0022 }
            r4 = r9
            r3.a(r4, r5, r6, r7, r8)     // Catch:{ Exception -> 0x0022 }
            goto L_0x00d9
        L_0x00b1:
            com.ironsource.q9 r3 = com.ironsource.q9.d()
            r3.a((java.lang.Throwable) r2)
            java.lang.String r2 = r2.getMessage()
            java.lang.String r3 = "errMsg"
            r0.b(r3, r2)
            com.ironsource.jh r2 = r9.f5132b
            org.json.JSONObject r3 = r10.f5133b
            java.lang.String r2 = r2.c(r3)
            boolean r3 = android.text.TextUtils.isEmpty(r2)
            if (r3 != 0) goto L_0x00d4
            java.lang.String r3 = "adViewId"
            r0.b(r3, r2)
        L_0x00d4:
            java.lang.String r10 = r10.d
            r11.a((boolean) r1, (java.lang.String) r10, (com.ironsource.is) r0)
        L_0x00d9:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.sdk.controller.a.a(java.lang.String, com.ironsource.yk):void");
    }

    public void a(String str, String str2, String str3) {
        a(str, ex.a(str2, str3));
    }

    public void a(String str, JSONObject jSONObject) {
        if (this.a != null && !TextUtils.isEmpty(str)) {
            this.a.a(str, jSONObject);
        }
    }
}
