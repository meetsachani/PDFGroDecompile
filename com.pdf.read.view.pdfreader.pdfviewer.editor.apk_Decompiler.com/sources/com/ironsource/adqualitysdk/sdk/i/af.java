package com.ironsource.adqualitysdk.sdk.i;

import com.facebook.internal.FacebookRequestErrorClassification;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import java.util.Arrays;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

public final class af implements Comparable<af> {

    /* renamed from: ﻐ  reason: contains not printable characters */
    private static char[] f174 = {'9', 's', 127, 249, 151, 300, 295, 296, '4', 'f', 'l'};

    /* renamed from: ｋ  reason: contains not printable characters */
    private static int f175 = 0;

    /* renamed from: ﾒ  reason: contains not printable characters */
    private static int f176 = 1;

    /* renamed from: ﾇ  reason: contains not printable characters */
    private jd f177;

    public af(jd jdVar) {
        this.f177 = jdVar;
    }

    /* renamed from: ﮐ  reason: contains not printable characters */
    private long m348() {
        JSONObject r0;
        String r2;
        int i = f175 + 109;
        f176 = i % 128;
        if (i % 2 == 0) {
            r0 = m355();
            r2 = m351(false, new int[]{0, 2, 0, 0}, "\u0001\u0001");
        } else {
            r0 = m355();
            r2 = m351(true, new int[]{0, 2, 0, 0}, "\u0001\u0001");
        }
        long optLong = r0.optLong(r2.intern());
        int i2 = f175 + Sdk$SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE;
        f176 = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 40 / 0;
        }
        return optLong;
    }

    /* renamed from: ﱟ  reason: contains not printable characters */
    private long m349() {
        JSONObject r0;
        String r1;
        int i = f175 + 41;
        f176 = i % 128;
        if (i % 2 == 0) {
            r0 = m355();
            r1 = m351(false, new int[]{2, 2, 144, 2}, "\u0000\u0001");
        } else {
            r0 = m355();
            r1 = m351(true, new int[]{2, 2, 144, 2}, "\u0000\u0001");
        }
        long optInt = (long) r0.optInt(r1.intern());
        f175 = (f176 + 71) % 128;
        return optInt;
    }

    /* renamed from: ﻏ  reason: contains not printable characters */
    private String m350() {
        int i = f175 + 31;
        f176 = i % 128;
        if (i % 2 != 0) {
            String r0 = this.f177.m3612();
            f176 = (f175 + 13) % 128;
            return r0;
        }
        this.f177.m3612();
        throw null;
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    private static List<String> m354() {
        f176 = (f175 + 75) % 128;
        List<String> asList = Arrays.asList(new String[]{ik.f2460});
        f176 = (f175 + 97) % 128;
        return asList;
    }

    public final /* synthetic */ int compareTo(Object obj) {
        int i = f176 + 63;
        f175 = i % 128;
        af afVar = (af) obj;
        if (i % 2 == 0) {
            return m353(afVar);
        }
        m353(afVar);
        throw null;
    }

    public final boolean equals(Object obj) {
        int i = (f176 + 57) % 128;
        f175 = i;
        if (this == obj) {
            f176 = (i + 7) % 128;
            return true;
        } else if (obj == null || af.class != obj.getClass()) {
            return false;
        } else {
            boolean equals = m350().equals(((af) obj).m350());
            int i2 = f176 + 51;
            f175 = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 38 / 0;
            }
            return equals;
        }
    }

    public final int hashCode() {
        if (m355() != null) {
            f175 = (f176 + 3) % 128;
            return m355().hashCode();
        }
        f176 = (f175 + 87) % 128;
        return 0;
    }

    public final String toString() {
        f175 = (f176 + 111) % 128;
        String jSONObject = m355().toString();
        int i = f176 + 35;
        f175 = i % 128;
        if (i % 2 == 0) {
            return jSONObject;
        }
        throw null;
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    public final synchronized JSONObject m355() {
        JSONObject jSONObject;
        try {
            int i = f176 + 97;
            f175 = i % 128;
            if (i % 2 != 0) {
                jSONObject = this.f177.m3613();
                int i2 = 31 / 0;
            } else {
                jSONObject = this.f177.m3613();
            }
            f176 = (f175 + 61) % 128;
        } catch (Throwable th) {
            throw th;
        }
        return jSONObject;
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    public final String m356() {
        f175 = (f176 + 65) % 128;
        String optString = m355().optString(m351(false, new int[]{4, 4, FacebookRequestErrorClassification.EC_INVALID_TOKEN, 0}, "\u0000\u0000\u0001\u0001").intern());
        int i = f175 + 55;
        f176 = i % 128;
        if (i % 2 != 0) {
            return optString;
        }
        throw null;
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    public final synchronized void m358(int i) {
        try {
            f175 = (f176 + 25) % 128;
            if (this.f177.m3613() != null) {
                int i2 = f176 + 73;
                f175 = i2 % 128;
                if (i2 % 2 == 0) {
                    kc.m3876(this.f177.m3613(), i, m354());
                } else {
                    kc.m3876(this.f177.m3613(), i, m354());
                    throw null;
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    public final String m360() {
        f175 = (f176 + 7) % 128;
        String optString = m355().optString(m351(false, new int[]{8, 3, 0, 2}, "\u0001\u0001\u0001").intern(), (String) null);
        int i = f176 + 49;
        f175 = i % 128;
        if (i % 2 != 0) {
            int i2 = 12 / 0;
        }
        return optString;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v1, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v9, resolved type: byte[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v10, resolved type: java.lang.String} */
    /* JADX WARNING: Failed to insert additional move for type inference */
    /* JADX WARNING: Incorrect type for immutable var: ssa=char, code=int, for r8v3, types: [char] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* renamed from: ﻐ  reason: contains not printable characters */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static java.lang.String m351(boolean r12, int[] r13, java.lang.String r14) {
        /*
            if (r14 == 0) goto L_0x0008
            java.lang.String r0 = "ISO-8859-1"
            byte[] r14 = r14.getBytes(r0)
        L_0x0008:
            byte[] r14 = (byte[]) r14
            java.lang.Object r0 = com.ironsource.adqualitysdk.sdk.i.h.f2208
            monitor-enter(r0)
            r1 = 0
            r2 = r13[r1]     // Catch:{ all -> 0x0038 }
            r3 = 1
            r4 = r13[r3]     // Catch:{ all -> 0x0038 }
            r5 = 2
            r6 = r13[r5]     // Catch:{ all -> 0x0038 }
            r7 = 3
            r7 = r13[r7]     // Catch:{ all -> 0x0038 }
            char[] r8 = f174     // Catch:{ all -> 0x0038 }
            char[] r9 = new char[r4]     // Catch:{ all -> 0x0038 }
            java.lang.System.arraycopy(r8, r2, r9, r1, r4)     // Catch:{ all -> 0x0038 }
            if (r14 == 0) goto L_0x0049
            char[] r2 = new char[r4]     // Catch:{ all -> 0x0038 }
            com.ironsource.adqualitysdk.sdk.i.h.f2207 = r1     // Catch:{ all -> 0x0038 }
            r8 = r1
        L_0x0027:
            int r10 = com.ironsource.adqualitysdk.sdk.i.h.f2207     // Catch:{ all -> 0x0038 }
            if (r10 >= r4) goto L_0x0048
            byte r11 = r14[r10]     // Catch:{ all -> 0x0038 }
            if (r11 != r3) goto L_0x003a
            char r11 = r9[r10]     // Catch:{ all -> 0x0038 }
            int r11 = r11 << r3
            int r11 = r11 + r3
            int r11 = r11 - r8
            char r8 = (char) r11     // Catch:{ all -> 0x0038 }
            r2[r10] = r8     // Catch:{ all -> 0x0038 }
            goto L_0x0041
        L_0x0038:
            r12 = move-exception
            goto L_0x008b
        L_0x003a:
            char r11 = r9[r10]     // Catch:{ all -> 0x0038 }
            int r11 = r11 << r3
            int r11 = r11 - r8
            char r8 = (char) r11     // Catch:{ all -> 0x0038 }
            r2[r10] = r8     // Catch:{ all -> 0x0038 }
        L_0x0041:
            char r8 = r2[r10]     // Catch:{ all -> 0x0038 }
            int r10 = r10 + 1
            com.ironsource.adqualitysdk.sdk.i.h.f2207 = r10     // Catch:{ all -> 0x0038 }
            goto L_0x0027
        L_0x0048:
            r9 = r2
        L_0x0049:
            if (r7 <= 0) goto L_0x0058
            char[] r14 = new char[r4]     // Catch:{ all -> 0x0038 }
            java.lang.System.arraycopy(r9, r1, r14, r1, r4)     // Catch:{ all -> 0x0038 }
            int r2 = r4 - r7
            java.lang.System.arraycopy(r14, r1, r9, r2, r7)     // Catch:{ all -> 0x0038 }
            java.lang.System.arraycopy(r14, r7, r9, r1, r2)     // Catch:{ all -> 0x0038 }
        L_0x0058:
            if (r12 == 0) goto L_0x006f
            char[] r12 = new char[r4]     // Catch:{ all -> 0x0038 }
            com.ironsource.adqualitysdk.sdk.i.h.f2207 = r1     // Catch:{ all -> 0x0038 }
        L_0x005e:
            int r14 = com.ironsource.adqualitysdk.sdk.i.h.f2207     // Catch:{ all -> 0x0038 }
            if (r14 >= r4) goto L_0x006e
            int r2 = r4 - r14
            int r2 = r2 - r3
            char r2 = r9[r2]     // Catch:{ all -> 0x0038 }
            r12[r14] = r2     // Catch:{ all -> 0x0038 }
            int r14 = r14 + 1
            com.ironsource.adqualitysdk.sdk.i.h.f2207 = r14     // Catch:{ all -> 0x0038 }
            goto L_0x005e
        L_0x006e:
            r9 = r12
        L_0x006f:
            if (r6 <= 0) goto L_0x0084
            com.ironsource.adqualitysdk.sdk.i.h.f2207 = r1     // Catch:{ all -> 0x0038 }
        L_0x0073:
            int r12 = com.ironsource.adqualitysdk.sdk.i.h.f2207     // Catch:{ all -> 0x0038 }
            if (r12 >= r4) goto L_0x0084
            char r14 = r9[r12]     // Catch:{ all -> 0x0038 }
            r1 = r13[r5]     // Catch:{ all -> 0x0038 }
            int r14 = r14 - r1
            char r14 = (char) r14     // Catch:{ all -> 0x0038 }
            r9[r12] = r14     // Catch:{ all -> 0x0038 }
            int r12 = r12 + 1
            com.ironsource.adqualitysdk.sdk.i.h.f2207 = r12     // Catch:{ all -> 0x0038 }
            goto L_0x0073
        L_0x0084:
            java.lang.String r12 = new java.lang.String     // Catch:{ all -> 0x0038 }
            r12.<init>(r9)     // Catch:{ all -> 0x0038 }
            monitor-exit(r0)     // Catch:{ all -> 0x0038 }
            return r12
        L_0x008b:
            monitor-exit(r0)
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.af.m351(boolean, int[], java.lang.String):java.lang.String");
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    private int m353(af afVar) {
        int i = (m348() > afVar.m348() ? 1 : (m348() == afVar.m348() ? 0 : -1));
        if (i < 0) {
            f175 = (f176 + 51) % 128;
            return -1;
        } else if (i == 0) {
            f175 = (f176 + 71) % 128;
            return m352(afVar);
        } else {
            f176 = (f175 + 31) % 128;
            return 1;
        }
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    public final jd m357() {
        int i = (f176 + 27) % 128;
        f175 = i;
        jd jdVar = this.f177;
        int i2 = i + 15;
        f176 = i2 % 128;
        if (i2 % 2 != 0) {
            return jdVar;
        }
        throw null;
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    public final void m359(String str) {
        JSONObject r0;
        String r1;
        int i = f175 + 39;
        f176 = i % 128;
        if (i % 2 == 0) {
            try {
                r0 = m355();
                r1 = m351(true, new int[]{8, 3, 0, 2}, "\u0001\u0001\u0001");
            } catch (JSONException unused) {
                return;
            }
        } else {
            r0 = m355();
            r1 = m351(false, new int[]{8, 3, 0, 2}, "\u0001\u0001\u0001");
        }
        r0.put(r1.intern(), str);
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    private int m352(af afVar) {
        f175 = (f176 + 47) % 128;
        int i = (m349() > afVar.m349() ? 1 : (m349() == afVar.m349() ? 0 : -1));
        if (i < 0) {
            f175 = (f176 + 45) % 128;
            return -1;
        } else if (i != 0) {
            return 1;
        } else {
            f176 = (f175 + 3) % 128;
            return 0;
        }
    }
}
