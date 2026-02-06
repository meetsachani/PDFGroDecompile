package com.ironsource.adqualitysdk.sdk.i;

import android.os.SystemClock;
import android.text.AndroidCharacter;
import android.util.Log;
import com.ironsource.adqualitysdk.sdk.ISAdQualityLogLevel;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7;

public final class n {

    /* renamed from: ﻏ  reason: contains not printable characters */
    private static int f2893 = 1;

    /* renamed from: ﻐ  reason: contains not printable characters */
    private static boolean f2894 = true;

    /* renamed from: ﻛ  reason: contains not printable characters */
    private static int f2895 = 254;

    /* renamed from: ｋ  reason: contains not printable characters */
    private static char[] f2896 = {264, 327, 368, 365, 364, 337, 371, 353, 355, 286, 319, 354, 335, 351, 362, 359, 370, 375, 312};

    /* renamed from: ﾇ  reason: contains not printable characters */
    private static boolean f2897 = true;

    /* renamed from: ﾒ  reason: contains not printable characters */
    private static int f2898;

    /* renamed from: ﱟ  reason: contains not printable characters */
    public static void m3951(String str, String str2) {
        f2898 = (f2893 + 37) % 128;
        m3962(str, str, str2);
        int i = f2893 + 77;
        f2898 = i % 128;
        if (i % 2 != 0) {
            int i2 = 67 / 0;
        }
    }

    /* renamed from: ﱡ  reason: contains not printable characters */
    public static void m3952(String str, String str2) {
        int i = f2898 + 51;
        f2893 = i % 128;
        int i2 = i % 2;
        m3967(str, str2, (Object) null);
        if (i2 != 0) {
            f2893 = (f2898 + 119) % 128;
            return;
        }
        throw null;
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    public static void m3954(String str, String str2) {
        f2898 = (f2893 + 21) % 128;
        m3973(str, str2, (Throwable) null);
        f2898 = (f2893 + 71) % 128;
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    private static boolean m3960() {
        f2898 = (f2893 + 43) % 128;
        boolean r0 = r.m4008().m4041();
        f2893 = (f2898 + 63) % 128;
        return r0;
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    public static void m3961(String str, String str2) {
        f2898 = (f2893 + 15) % 128;
        m3958(str, str2, (Throwable) null);
        f2893 = (f2898 + 109) % 128;
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    private static ISAdQualityLogLevel m3965() {
        int i = f2898 + 59;
        f2893 = i % 128;
        if (i % 2 != 0) {
            ISAdQualityLogLevel r0 = r.m4008().m4040();
            f2898 = (f2893 + 23) % 128;
            return r0;
        }
        r.m4008().m4040();
        throw null;
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    public static void m3973(String str, String str2, Throwable th) {
        int i = f2898 + 1;
        f2893 = i % 128;
        if (i % 2 == 0) {
            m3968(str, str, str2, th, false);
        } else {
            m3968(str, str, str2, th, true);
        }
        f2898 = (f2893 + 21) % 128;
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    public static void m3955(String str, String str2, boolean z) {
        f2898 = (f2893 + 25) % 128;
        m3964(str, str, str2, z);
        f2893 = (f2898 + 117) % 128;
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    public static void m3958(String str, String str2, Throwable th) {
        f2898 = (f2893 + 1) % 128;
        m3968(str, str, str2, th, false);
        f2893 = (f2898 + 3) % 128;
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    public static void m3964(String str, String str2, String str3, boolean z) {
        f2893 = (f2898 + Sdk$SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE) % 128;
        m3968(str, str2, str3, (Throwable) null, z);
        f2893 = (f2898 + 87) % 128;
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    private static void m3968(String str, String str2, String str3, Throwable th, boolean z) {
        if (m3960()) {
            int i = f2893 + 113;
            f2898 = i % 128;
            if (i % 2 != 0) {
                Log.e(m3953(str), str3, th);
                int i2 = 56 / 0;
                return;
            }
            Log.e(m3953(str), str3, th);
        } else if (z) {
            f2898 = (f2893 + 117) % 128;
            if (!(!m3965().shouldPrintLog(ISAdQualityLogLevel.ERROR))) {
                f2893 = (f2898 + 51) % 128;
                Log.e(m3953(str2), str3, th);
            }
        }
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    private static void m3972(String str, String str2, String str3, boolean z) {
        int i = f2893 + 13;
        f2898 = i % 128;
        if (i % 2 != 0) {
            m3960();
            throw null;
        } else if (m3960()) {
            Log.i(m3953(str), str3);
        } else {
            if (!(!z)) {
                f2898 = (f2893 + 101) % 128;
                if (!(!m3965().shouldPrintLog(ISAdQualityLogLevel.INFO))) {
                    Log.i(m3953(str2), str3);
                    f2898 = (f2893 + 77) % 128;
                }
            }
            int i2 = f2898 + 75;
            f2893 = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 62 / 0;
            }
        }
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    private static String m3953(String str) {
        String cWbN6pumKk = C5436HISPj7KHQ7.cWbN6pumKk(new StringBuilder(), m3969(128 - (SystemClock.currentThreadTimeMillis() > -1 ? 1 : (SystemClock.currentThreadTimeMillis() == -1 ? 0 : -1)), (String) null, (int[]) null, ""), str);
        f2898 = (f2893 + 73) % 128;
        return cWbN6pumKk;
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    public static void m3959(String str, String str2, Throwable th, boolean z) {
        int i = f2898 + 73;
        f2893 = i % 128;
        int i2 = i % 2;
        m3968(str, str, str2, th, z);
        if (i2 != 0) {
            int i3 = f2898 + 99;
            f2893 = i3 % 128;
            if (i3 % 2 == 0) {
                throw null;
            }
            return;
        }
        throw null;
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    private static void m3963(String str, String str2, String str3, Object obj) {
        int i = f2898 + 3;
        f2893 = i % 128;
        int i2 = i % 2;
        m3957(str, str2, str3, obj, true);
        f2898 = (f2893 + 99) % 128;
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    public static void m3956(String str, String str2) {
        int i = f2893 + 107;
        f2898 = i % 128;
        if (i % 2 != 0) {
            m3972(str, str, str2, false);
        } else {
            m3972(str, str, str2, true);
        }
        int i2 = f2893 + 95;
        f2898 = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 34 / 0;
        }
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    private static void m3962(String str, String str2, String str3) {
        int i = f2893 + 87;
        f2898 = i % 128;
        if (i % 2 != 0) {
            m3960();
            throw null;
        } else if (m3960()) {
            Log.v(m3953(str), str3);
        } else if (m3965().shouldPrintLog(ISAdQualityLogLevel.VERBOSE)) {
            Log.v(m3953(str2), str3);
            f2898 = (f2893 + 105) % 128;
        }
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    public static void m3957(String str, String str2, String str3, Object obj, boolean z) {
        f2893 = (f2898 + 7) % 128;
        if (obj != null) {
            StringBuilder OooOO0O = C2371HISPj7KHQ7.OooOO0O(str3);
            OooOO0O.append(m3969(175 - AndroidCharacter.getMirror('0'), (String) null, (int[]) null, "").intern());
            OooOO0O.append(obj.toString());
            str3 = OooOO0O.toString();
        }
        if (m3960()) {
            f2898 = (f2893 + 93) % 128;
            Log.d(m3953(str), str3);
        } else if (!(!z)) {
            f2893 = (f2898 + 77) % 128;
            if (m3965().shouldPrintLog(ISAdQualityLogLevel.DEBUG)) {
                Log.d(m3953(str2), str3);
            }
        }
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    public static void m3966(String str, String str2) {
        f2893 = (f2898 + 77) % 128;
        m3972(str, str, str2, false);
        int i = f2893 + 45;
        f2898 = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    public static void m3967(String str, String str2, Object obj) {
        int i = f2893 + 59;
        f2898 = i % 128;
        int i2 = i % 2;
        m3957(str, str, str2, obj, false);
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    public static void m3970(String str, String str2) {
        int i = f2893 + 13;
        f2898 = i % 128;
        int i2 = i % 2;
        m3963(str, str, str2, (Object) null);
        if (i2 != 0) {
            int i3 = 61 / 0;
        }
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    public static void m3971(String str, String str2, Object obj) {
        f2893 = (f2898 + 13) % 128;
        m3963(str, str, str2, obj);
        f2893 = (f2898 + 9) % 128;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v1, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v1, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v7, resolved type: char[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v8, resolved type: byte[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v8, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v9, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v9, resolved type: java.lang.String} */
    /* JADX WARNING: Failed to insert additional move for type inference */
    /* JADX WARNING: Multi-variable type inference failed */
    /* renamed from: ﾒ  reason: contains not printable characters */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static java.lang.String m3969(int r5, java.lang.String r6, int[] r7, java.lang.String r8) {
        /*
            if (r8 == 0) goto L_0x0008
            java.lang.String r0 = "ISO-8859-1"
            byte[] r8 = r8.getBytes(r0)
        L_0x0008:
            byte[] r8 = (byte[]) r8
            if (r6 == 0) goto L_0x0010
            char[] r6 = r6.toCharArray()
        L_0x0010:
            char[] r6 = (char[]) r6
            java.lang.Object r0 = com.ironsource.adqualitysdk.sdk.i.o.f2899
            monitor-enter(r0)
            char[] r1 = f2896     // Catch:{ all -> 0x0042 }
            int r2 = f2895     // Catch:{ all -> 0x0042 }
            boolean r3 = f2894     // Catch:{ all -> 0x0042 }
            r4 = 0
            if (r3 == 0) goto L_0x004b
            int r6 = r8.length     // Catch:{ all -> 0x0042 }
            com.ironsource.adqualitysdk.sdk.i.o.f2900 = r6     // Catch:{ all -> 0x0042 }
            char[] r6 = new char[r6]     // Catch:{ all -> 0x0042 }
            com.ironsource.adqualitysdk.sdk.i.o.f2901 = r4     // Catch:{ all -> 0x0042 }
        L_0x0025:
            int r7 = com.ironsource.adqualitysdk.sdk.i.o.f2901     // Catch:{ all -> 0x0042 }
            int r3 = com.ironsource.adqualitysdk.sdk.i.o.f2900     // Catch:{ all -> 0x0042 }
            if (r7 >= r3) goto L_0x0044
            int r7 = com.ironsource.adqualitysdk.sdk.i.o.f2901     // Catch:{ all -> 0x0042 }
            int r3 = com.ironsource.adqualitysdk.sdk.i.o.f2900     // Catch:{ all -> 0x0042 }
            int r3 = r3 + -1
            int r4 = com.ironsource.adqualitysdk.sdk.i.o.f2901     // Catch:{ all -> 0x0042 }
            int r3 = r3 - r4
            byte r3 = r8[r3]     // Catch:{ all -> 0x0042 }
            int r3 = r3 + r5
            char r3 = r1[r3]     // Catch:{ all -> 0x0042 }
            int r3 = r3 - r2
            char r3 = (char) r3     // Catch:{ all -> 0x0042 }
            r6[r7] = r3     // Catch:{ all -> 0x0042 }
            int r4 = r4 + 1
            com.ironsource.adqualitysdk.sdk.i.o.f2901 = r4     // Catch:{ all -> 0x0042 }
            goto L_0x0025
        L_0x0042:
            r5 = move-exception
            goto L_0x00a5
        L_0x0044:
            java.lang.String r5 = new java.lang.String     // Catch:{ all -> 0x0042 }
            r5.<init>(r6)     // Catch:{ all -> 0x0042 }
            monitor-exit(r0)     // Catch:{ all -> 0x0042 }
            return r5
        L_0x004b:
            boolean r8 = f2897     // Catch:{ all -> 0x0042 }
            if (r8 == 0) goto L_0x007a
            int r7 = r6.length     // Catch:{ all -> 0x0042 }
            com.ironsource.adqualitysdk.sdk.i.o.f2900 = r7     // Catch:{ all -> 0x0042 }
            char[] r7 = new char[r7]     // Catch:{ all -> 0x0042 }
            com.ironsource.adqualitysdk.sdk.i.o.f2901 = r4     // Catch:{ all -> 0x0042 }
        L_0x0056:
            int r8 = com.ironsource.adqualitysdk.sdk.i.o.f2901     // Catch:{ all -> 0x0042 }
            int r3 = com.ironsource.adqualitysdk.sdk.i.o.f2900     // Catch:{ all -> 0x0042 }
            if (r8 >= r3) goto L_0x0073
            int r8 = com.ironsource.adqualitysdk.sdk.i.o.f2901     // Catch:{ all -> 0x0042 }
            int r3 = com.ironsource.adqualitysdk.sdk.i.o.f2900     // Catch:{ all -> 0x0042 }
            int r3 = r3 + -1
            int r4 = com.ironsource.adqualitysdk.sdk.i.o.f2901     // Catch:{ all -> 0x0042 }
            int r3 = r3 - r4
            char r3 = r6[r3]     // Catch:{ all -> 0x0042 }
            int r3 = r3 - r5
            char r3 = r1[r3]     // Catch:{ all -> 0x0042 }
            int r3 = r3 - r2
            char r3 = (char) r3     // Catch:{ all -> 0x0042 }
            r7[r8] = r3     // Catch:{ all -> 0x0042 }
            int r4 = r4 + 1
            com.ironsource.adqualitysdk.sdk.i.o.f2901 = r4     // Catch:{ all -> 0x0042 }
            goto L_0x0056
        L_0x0073:
            java.lang.String r5 = new java.lang.String     // Catch:{ all -> 0x0042 }
            r5.<init>(r7)     // Catch:{ all -> 0x0042 }
            monitor-exit(r0)     // Catch:{ all -> 0x0042 }
            return r5
        L_0x007a:
            int r6 = r7.length     // Catch:{ all -> 0x0042 }
            com.ironsource.adqualitysdk.sdk.i.o.f2900 = r6     // Catch:{ all -> 0x0042 }
            char[] r6 = new char[r6]     // Catch:{ all -> 0x0042 }
            com.ironsource.adqualitysdk.sdk.i.o.f2901 = r4     // Catch:{ all -> 0x0042 }
        L_0x0081:
            int r8 = com.ironsource.adqualitysdk.sdk.i.o.f2901     // Catch:{ all -> 0x0042 }
            int r3 = com.ironsource.adqualitysdk.sdk.i.o.f2900     // Catch:{ all -> 0x0042 }
            if (r8 >= r3) goto L_0x009e
            int r8 = com.ironsource.adqualitysdk.sdk.i.o.f2901     // Catch:{ all -> 0x0042 }
            int r3 = com.ironsource.adqualitysdk.sdk.i.o.f2900     // Catch:{ all -> 0x0042 }
            int r3 = r3 + -1
            int r4 = com.ironsource.adqualitysdk.sdk.i.o.f2901     // Catch:{ all -> 0x0042 }
            int r3 = r3 - r4
            r3 = r7[r3]     // Catch:{ all -> 0x0042 }
            int r3 = r3 - r5
            char r3 = r1[r3]     // Catch:{ all -> 0x0042 }
            int r3 = r3 - r2
            char r3 = (char) r3     // Catch:{ all -> 0x0042 }
            r6[r8] = r3     // Catch:{ all -> 0x0042 }
            int r4 = r4 + 1
            com.ironsource.adqualitysdk.sdk.i.o.f2901 = r4     // Catch:{ all -> 0x0042 }
            goto L_0x0081
        L_0x009e:
            java.lang.String r5 = new java.lang.String     // Catch:{ all -> 0x0042 }
            r5.<init>(r6)     // Catch:{ all -> 0x0042 }
            monitor-exit(r0)     // Catch:{ all -> 0x0042 }
            return r5
        L_0x00a5:
            monitor-exit(r0)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.n.m3969(int, java.lang.String, int[], java.lang.String):java.lang.String");
    }
}
