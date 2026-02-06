package com.mbridge.msdk.videocommon.entity;

import java.util.HashMap;
import java.util.Map;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import org.json.JSONArray;
import org.json.JSONObject;

public class c {
    private String a;

    /* renamed from: b  reason: collision with root package name */
    private int f6251b;

    public c(String str, int i) {
        this.a = str;
        this.f6251b = i;
    }

    public int a() {
        return this.f6251b;
    }

    public void b(String str) {
        this.a = str;
    }

    public String c() {
        return this.a;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("Reward{name='");
        sb.append(this.a);
        sb.append("', amount=");
        return C2371HISPj7KHQ7.OooO0Oo(sb, this.f6251b, '}');
    }

    public static c b() {
        return new c("Virtual Item", 1);
    }

    public void a(int i) {
        this.f6251b = i;
    }

    /* JADX WARNING: Removed duplicated region for block: B:13:0x002c A[Catch:{ Exception -> 0x0015 }] */
    /* JADX WARNING: Removed duplicated region for block: B:16:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static com.mbridge.msdk.videocommon.entity.c a(java.lang.String r3) {
        /*
            r0 = 0
            com.mbridge.msdk.videocommon.setting.b r1 = com.mbridge.msdk.videocommon.setting.b.b()     // Catch:{ Exception -> 0x0015 }
            com.mbridge.msdk.videocommon.setting.a r1 = r1.c()     // Catch:{ Exception -> 0x0015 }
            boolean r2 = android.text.TextUtils.isEmpty(r3)     // Catch:{ Exception -> 0x0015 }
            if (r2 == 0) goto L_0x0017
            com.mbridge.msdk.videocommon.entity.c r3 = b()     // Catch:{ Exception -> 0x0015 }
        L_0x0013:
            r0 = r3
            goto L_0x002a
        L_0x0015:
            r3 = move-exception
            goto L_0x0031
        L_0x0017:
            if (r1 == 0) goto L_0x002a
            java.util.Map r2 = r1.g()     // Catch:{ Exception -> 0x0015 }
            if (r2 == 0) goto L_0x002a
            java.util.Map r1 = r1.g()     // Catch:{ Exception -> 0x0015 }
            java.lang.Object r3 = r1.get(r3)     // Catch:{ Exception -> 0x0015 }
            com.mbridge.msdk.videocommon.entity.c r3 = (com.mbridge.msdk.videocommon.entity.c) r3     // Catch:{ Exception -> 0x0015 }
            goto L_0x0013
        L_0x002a:
            if (r0 != 0) goto L_0x0034
            com.mbridge.msdk.videocommon.entity.c r0 = b()     // Catch:{ Exception -> 0x0015 }
            goto L_0x0034
        L_0x0031:
            r3.printStackTrace()
        L_0x0034:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.videocommon.entity.c.a(java.lang.String):com.mbridge.msdk.videocommon.entity.c");
    }

    public static Map<String, c> a(JSONArray jSONArray) {
        if (jSONArray == null || jSONArray.length() <= 0) {
            return null;
        }
        try {
            HashMap hashMap = new HashMap();
            for (int i = 0; i < jSONArray.length(); i++) {
                JSONObject optJSONObject = jSONArray.optJSONObject(i);
                hashMap.put(optJSONObject.optString("id"), new c(optJSONObject.optString("name"), optJSONObject.optInt("amount")));
            }
            return hashMap;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public static c a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        try {
            String optString = jSONObject.optString("name");
            int optInt = jSONObject.optInt("amount");
            jSONObject.optString("id");
            return new c(optString, optInt);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
