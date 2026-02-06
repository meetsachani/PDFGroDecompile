package com.ironsource;

import android.content.Context;
import android.text.TextUtils;
import com.ironsource.sdk.utils.Logger;
import org.json.JSONException;
import org.json.JSONObject;

public class aa {
    private static final String c = "aa";
    private static final String d = "setSharedSignal";
    private static final String e = "getSharedSignal";
    private static final String f = "functionName";
    private static final String g = "functionParams";
    private static final String h = "success";
    private static final String i = "fail";
    private final Context a;

    /* renamed from: b  reason: collision with root package name */
    z9 f4611b;

    public static class a {
        String a;

        /* renamed from: b  reason: collision with root package name */
        JSONObject f4612b;
        String c;
        String d;

        private a() {
        }

        public static a a(JSONObject jSONObject) {
            a aVar = new a();
            aVar.a = jSONObject.optString("functionName");
            aVar.f4612b = jSONObject.optJSONObject("functionParams");
            aVar.c = jSONObject.optString("success");
            aVar.d = jSONObject.optString("fail");
            return aVar;
        }
    }

    public aa(Context context, z9 z9Var) {
        this.a = context;
        this.f4611b = z9Var;
    }

    private a a(String str) throws JSONException {
        return a.a(new JSONObject(str));
    }

    private void b(Context context, a aVar, yk ykVar) {
        is isVar = new is();
        JSONObject jSONObject = aVar.f4612b;
        this.f4611b.a(context, y9.a(jSONObject.optString("source")), jSONObject.optString("key"), jSONObject.optString("data"));
        ykVar.a(true, aVar.c, isVar);
    }

    private void a(Context context, a aVar, yk ykVar) {
        is isVar = new is();
        JSONObject jSONObject = aVar.f4612b;
        isVar.b("data", this.f4611b.a(context, y9.a(jSONObject.optString("source")), jSONObject.optString("key")));
        ykVar.a(true, aVar.c, isVar);
    }

    private void a(a aVar, yk ykVar, Exception exc) {
        q9.d().a((Throwable) exc);
        String message = exc.getMessage();
        String str = c;
        Logger.i(str, aVar.a + " exception " + message);
        is isVar = new is();
        if (TextUtils.isEmpty(message)) {
            message = "Unknown error";
        }
        isVar.b("error", message);
        ykVar.a(false, aVar.d, isVar);
    }

    /* JADX WARNING: Removed duplicated region for block: B:17:0x0031 A[Catch:{ Exception -> 0x0022 }] */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x004b A[Catch:{ Exception -> 0x0022 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void a(java.lang.String r7, com.ironsource.yk r8) throws java.lang.Exception {
        /*
            r6 = this;
            java.lang.String r0 = "unsupported API: "
            com.ironsource.aa$a r1 = r6.a(r7)
            java.lang.String r2 = r1.a     // Catch:{ Exception -> 0x0022 }
            int r3 = r2.hashCode()     // Catch:{ Exception -> 0x0022 }
            r4 = 576059875(0x2255f9e3, float:2.8999172E-18)
            r5 = 1
            if (r3 == r4) goto L_0x0024
            r4 = 1486812399(0x589ef4ef, float:1.39819855E15)
            if (r3 == r4) goto L_0x0018
            goto L_0x002e
        L_0x0018:
            java.lang.String r3 = "setSharedSignal"
            boolean r2 = r2.equals(r3)     // Catch:{ Exception -> 0x0022 }
            if (r2 == 0) goto L_0x002e
            r2 = 0
            goto L_0x002f
        L_0x0022:
            r7 = move-exception
            goto L_0x0051
        L_0x0024:
            java.lang.String r3 = "getSharedSignal"
            boolean r2 = r2.equals(r3)     // Catch:{ Exception -> 0x0022 }
            if (r2 == 0) goto L_0x002e
            r2 = r5
            goto L_0x002f
        L_0x002e:
            r2 = -1
        L_0x002f:
            if (r2 == 0) goto L_0x004b
            if (r2 != r5) goto L_0x0039
            android.content.Context r7 = r6.a     // Catch:{ Exception -> 0x0022 }
            r6.a((android.content.Context) r7, (com.ironsource.aa.a) r1, (com.ironsource.yk) r8)     // Catch:{ Exception -> 0x0022 }
            goto L_0x0054
        L_0x0039:
            java.lang.UnsupportedOperationException r2 = new java.lang.UnsupportedOperationException     // Catch:{ Exception -> 0x0022 }
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x0022 }
            r3.<init>(r0)     // Catch:{ Exception -> 0x0022 }
            r3.append(r7)     // Catch:{ Exception -> 0x0022 }
            java.lang.String r7 = r3.toString()     // Catch:{ Exception -> 0x0022 }
            r2.<init>(r7)     // Catch:{ Exception -> 0x0022 }
            throw r2     // Catch:{ Exception -> 0x0022 }
        L_0x004b:
            android.content.Context r7 = r6.a     // Catch:{ Exception -> 0x0022 }
            r6.b(r7, r1, r8)     // Catch:{ Exception -> 0x0022 }
            goto L_0x0054
        L_0x0051:
            r6.a((com.ironsource.aa.a) r1, (com.ironsource.yk) r8, (java.lang.Exception) r7)
        L_0x0054:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.aa.a(java.lang.String, com.ironsource.yk):void");
    }
}
