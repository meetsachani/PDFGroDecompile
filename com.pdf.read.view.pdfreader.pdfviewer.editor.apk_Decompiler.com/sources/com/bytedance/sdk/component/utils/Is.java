package com.bytedance.sdk.component.utils;

import android.text.TextUtils;
import java.security.SecureRandom;
import java.util.Random;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.oO0OOO0O.C7804OooO0Oo;
import org.json.JSONObject;

public class Is {

    /* renamed from: com.bytedance.sdk.component.utils.Is$Is  reason: collision with other inner class name */
    public static class C0059Is {
        static final Random Is = Is.Eq();
    }

    public static String Eq(String str) {
        if (TextUtils.isEmpty(str) || str.length() < 49) {
            return str;
        }
        String Is = Is(str.substring(1, 33), 32);
        String substring = str.substring(33, 49);
        return (substring == null || Is == null) ? str : com.bytedance.sdk.component.EM.Is.vDE(str.substring(49), substring, Is);
    }

    public static JSONObject Is(JSONObject jSONObject) {
        if (jSONObject == null) {
            return new JSONObject();
        }
        return Is(jSONObject.toString());
    }

    public static String vDE(String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        String Is = Is();
        String Is2 = Is(Is, 32);
        String vDE = vDE();
        return OooOOO0.OooO0O0(C7804OooO0Oo.AD_VISIBILITY_VISIBLE_LATER, Is, vDE, (Is2 == null || vDE == null) ? null : com.bytedance.sdk.component.EM.Is.Is(str, vDE, Is2));
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(2:9|10) */
    /* JADX WARNING: Code restructure failed: missing block: B:10:?, code lost:
        r2.put("message", r6);
        r2.put("cypher", 0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:11:0x0031, code lost:
        r6 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0032, code lost:
        r6.getMessage();
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x002a */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static org.json.JSONObject Is(java.lang.String r6) {
        /*
            java.lang.String r0 = "cypher"
            java.lang.String r1 = "message"
            org.json.JSONObject r2 = new org.json.JSONObject
            r2.<init>()
            boolean r3 = android.text.TextUtils.isEmpty(r6)
            if (r3 == 0) goto L_0x0010
            return r2
        L_0x0010:
            r3 = 0
            java.lang.String r4 = vDE(r6)     // Catch:{ all -> 0x002a }
            boolean r5 = android.text.TextUtils.isEmpty(r4)     // Catch:{ all -> 0x002a }
            if (r5 != 0) goto L_0x0023
            r2.put(r1, r4)     // Catch:{ all -> 0x002a }
            r4 = 3
            r2.put(r0, r4)     // Catch:{ all -> 0x002a }
            goto L_0x0035
        L_0x0023:
            r2.put(r1, r6)     // Catch:{ all -> 0x002a }
            r2.put(r0, r3)     // Catch:{ all -> 0x002a }
            goto L_0x0035
        L_0x002a:
            r2.put(r1, r6)     // Catch:{ all -> 0x0031 }
            r2.put(r0, r3)     // Catch:{ all -> 0x0031 }
            goto L_0x0035
        L_0x0031:
            r6 = move-exception
            r6.getMessage()
        L_0x0035:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.utils.Is.Is(java.lang.String):org.json.JSONObject");
    }

    public static Random Eq() {
        try {
            return SecureRandom.getInstanceStrong();
        } catch (Throwable unused) {
            return new SecureRandom();
        }
    }

    public static String Is() {
        String Is = Is(16);
        if (Is == null || Is.length() != 32) {
            return null;
        }
        return Is;
    }

    public static String vDE() {
        String Is = Is(8);
        if (Is == null || Is.length() != 16) {
            return null;
        }
        return Is;
    }

    public static String Is(String str, int i) {
        if (str == null || str.length() != i) {
            return null;
        }
        int i2 = i / 2;
        return str.substring(i2, i) + str.substring(0, i2);
    }

    public static String Is(int i) {
        try {
            byte[] bArr = new byte[i];
            C0059Is.Is.nextBytes(bArr);
            return eV.Is(bArr);
        } catch (Exception unused) {
            return null;
        }
    }
}
