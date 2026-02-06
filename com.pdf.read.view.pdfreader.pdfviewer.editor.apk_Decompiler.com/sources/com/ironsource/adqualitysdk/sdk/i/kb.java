package com.ironsource.adqualitysdk.sdk.i;

import android.text.TextUtils;
import android.util.Log;
import com.facebook.internal.FacebookRequestErrorClassification;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.PsExtractor;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import java.lang.ref.WeakReference;
import org.json.JSONObject;

public final class kb {

    /* renamed from: ﻐ  reason: contains not printable characters */
    private static int f2866 = 1;

    /* renamed from: ﻛ  reason: contains not printable characters */
    private static char[] f2867 = {29, 'V', 'o', 'j', 'e', 'j', 'l', 'T', 29, 'R', 'g', 'b', 'a', 'c', 'd', 'b', 'i', 'c', '{', '7', 'i', 'd', 'B', ' ', '$', 'E', 'b', 129, 281, 304, 302, 302, 263, 265, 302, 300, 300, 258, '7', 'q', 'l', 'f', 'l', 'i', 'j', 'n', 'l', 'n', 'N', '\'', 'D', 5};

    /* renamed from: ﾇ  reason: contains not printable characters */
    private static WeakReference<az> f2868;

    /* renamed from: ﾒ  reason: contains not printable characters */
    private static int f2869;

    /* renamed from: ﻐ  reason: contains not printable characters */
    public static void m3849(String str, String str2, Throwable th, boolean z, boolean z2) {
        int i = f2866 + 87;
        f2869 = i % 128;
        if (i % 2 != 0) {
            try {
                m3858(str, str2, th, z, z2, false);
            } catch (Throwable unused) {
                return;
            }
        } else {
            m3858(str, str2, th, z, z2, false);
        }
        int i2 = f2869 + 81;
        f2866 = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 15 / 0;
        }
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    public static void m3850(String str, String str2, String str3, Throwable th, JSONObject jSONObject, boolean z) {
        int i = f2869 + 109;
        f2866 = i % 128;
        if (i % 2 == 0) {
            try {
                m3848(str, str2, str3, th, jSONObject, false, true, z);
            } catch (Throwable unused) {
                return;
            }
        } else {
            m3848(str, str2, str3, th, jSONObject, true, false, z);
        }
        int i2 = f2869 + 41;
        f2866 = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    public static void m3851(String str, String str2, String str3, Throwable th) {
        f2869 = (f2866 + 83) % 128;
        try {
            m3857(str, str2, str3, th, false);
            f2869 = (f2866 + 7) % 128;
        } catch (Throwable unused) {
        }
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    public static void m3853(az azVar) {
        f2868 = new WeakReference<>(azVar);
        int i = f2866 + 69;
        f2869 = i % 128;
        if (i % 2 != 0) {
            int i2 = 59 / 0;
        }
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    public static Throwable m3856(Throwable th) {
        while (th.getCause() != null) {
            th = th.getCause();
            f2866 = (f2869 + 1) % 128;
        }
        f2866 = (f2869 + 105) % 128;
        return th;
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    private static void m3848(String str, String str2, String str3, Throwable th, JSONObject jSONObject, boolean z, boolean z2, boolean z3) {
        String str4;
        String str5 = str;
        int i = f2869 + 79;
        f2866 = i % 128;
        if (i % 2 != 0) {
            if (z) {
                try {
                    StringBuilder sb = new StringBuilder();
                    String str6 = str3;
                    sb.append(str3);
                    sb.append(m3852(true, new int[]{18, 1, PsExtractor.PRIVATE_STREAM_1, 1}, "\u0001").intern());
                    sb.append(str);
                    String obj = sb.toString();
                    StringBuilder sb2 = new StringBuilder();
                    String str7 = str2;
                    sb2.append(str2);
                    sb2.append(m3852(false, new int[]{19, 7, 0, 4}, "\u0001\u0001\u0001\u0001\u0000\u0000\u0001").intern());
                    sb2.append(obj);
                    sb2.append(m3852(false, new int[]{26, 1, 156, 0}, "\u0001").intern());
                    String obj2 = sb2.toString();
                    Throwable th2 = th;
                    n.m3959(str, obj2, th, z3);
                    str4 = obj;
                } catch (Throwable unused) {
                    return;
                }
            } else {
                String str8 = str2;
                str4 = str3;
                Throwable th3 = th;
            }
            az azVar = f2868.get();
            if (azVar != null) {
                int i2 = f2869 + 69;
                f2866 = i2 % 128;
                if (i2 % 2 != 0) {
                    azVar.m941(str, str2, str4, Log.getStackTraceString(th), jSONObject, z2);
                    return;
                }
                azVar.m941(str, str2, str4, Log.getStackTraceString(th), jSONObject, z2);
                throw null;
            }
            return;
        }
        throw null;
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    public static void m3855(String str, String str2, Throwable th, boolean z) {
        f2869 = (f2866 + 111) % 128;
        try {
            m3849(str, str2, th, z, false);
            int i = f2869 + 23;
            f2866 = i % 128;
            if (i % 2 == 0) {
                throw null;
            }
        } catch (Throwable unused) {
        }
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    private static void m3854(String str, String str2, String str3, String str4) {
        String str5;
        f2869 = (f2866 + 69) % 128;
        try {
            if (!TextUtils.isEmpty(str3)) {
                StringBuilder sb = new StringBuilder();
                sb.append(str3);
                sb.append(m3852(true, new int[]{18, 1, PsExtractor.PRIVATE_STREAM_1, 1}, "\u0001").intern());
                sb.append(str);
                String obj = sb.toString();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(m3852(false, new int[]{27, 11, FacebookRequestErrorClassification.EC_INVALID_TOKEN, 0}, "\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0000\u0001\u0000\u0000").intern());
                sb2.append(obj);
                sb2.append(m3852(false, new int[]{38, 13, 0, 11}, "\u0000\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0001\u0000\u0000\u0001").intern());
                n.m3955(str, sb2.toString(), false);
                StringBuilder sb3 = new StringBuilder();
                sb3.append(str2);
                if (str4 != null) {
                    StringBuilder sb4 = new StringBuilder();
                    sb4.append(m3852(true, new int[]{51, 1, 0, 0}, "\u0000").intern());
                    sb4.append(str4);
                    str5 = sb4.toString();
                } else {
                    str5 = "";
                }
                sb3.append(str5);
                n.m3955(str, sb3.toString(), false);
                az azVar = f2868.get();
                if (azVar != null) {
                    f2869 = (f2866 + 27) % 128;
                    azVar.m944(str, str2, obj, str4);
                }
                int i = f2866 + Sdk$SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE;
                f2869 = i % 128;
                if (i % 2 != 0) {
                    throw null;
                }
            }
        } catch (Throwable unused) {
        }
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    public static void m3858(String str, String str2, Throwable th, boolean z, boolean z2, boolean z3) {
        if (!z) {
            try {
                n.m3959(str, str2, th, z3);
                f2866 = (f2869 + 43) % 128;
            } catch (Throwable unused) {
                return;
            }
        } else {
            f2866 = (f2869 + 65) % 128;
            n.m3955(str, str2, z3);
            if (th != null) {
                n.m3959(str, m3852(true, new int[]{0, 8, 0, 0}, "\u0000\u0001\u0001\u0001\u0000\u0001\u0001\u0001").intern(), th, z3);
            }
        }
        StringBuilder sb = new StringBuilder();
        sb.append(m3852(true, new int[]{8, 10, 0, 0}, "\u0000\u0001\u0000\u0000\u0001\u0001\u0000\u0000\u0001\u0000").intern());
        sb.append(str);
        m3848(str, str2, sb.toString(), th, (JSONObject) null, false, z2, z3);
        f2869 = (f2866 + 109) % 128;
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    public static void m3847(String str, String str2, String str3, String str4) {
        int i = f2866 + 87;
        f2869 = i % 128;
        if (i % 2 == 0) {
            try {
                m3854(str, str2, str3, str4);
            } catch (Throwable unused) {
            }
        } else {
            m3854(str, str2, str3, str4);
            throw null;
        }
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    private static void m3857(String str, String str2, String str3, Throwable th, boolean z) {
        f2869 = (f2866 + 1) % 128;
        try {
            m3848(str, str2, str3, th, (JSONObject) null, false, false, false);
            f2866 = (f2869 + 33) % 128;
        } catch (Throwable unused) {
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v1, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v9, resolved type: byte[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v10, resolved type: java.lang.String} */
    /* JADX WARNING: Failed to insert additional move for type inference */
    /* JADX WARNING: Incorrect type for immutable var: ssa=char, code=int, for r8v3, types: [char] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* renamed from: ﾇ  reason: contains not printable characters */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static java.lang.String m3852(boolean r12, int[] r13, java.lang.String r14) {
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
            char[] r8 = f2867     // Catch:{ all -> 0x0038 }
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
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.kb.m3852(boolean, int[], java.lang.String):java.lang.String");
    }
}
