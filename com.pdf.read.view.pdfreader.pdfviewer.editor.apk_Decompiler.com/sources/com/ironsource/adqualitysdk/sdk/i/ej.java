package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.Color;
import android.text.TextUtils;
import android.view.ViewConfiguration;
import oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7;

public abstract class ej extends ee {

    /* renamed from: ﱟ  reason: contains not printable characters */
    private static int f1922 = 1;

    /* renamed from: ﻐ  reason: contains not printable characters */
    private static int f1923;

    /* renamed from: ﻛ  reason: contains not printable characters */
    private static char[] f1924 = {44050, 35978};

    /* renamed from: ｋ  reason: contains not printable characters */
    private static long f1925 = 2205675406622319337L;

    /* renamed from: ﾇ  reason: contains not printable characters */
    private ee f1926;

    /* renamed from: ﾒ  reason: contains not printable characters */
    private ee f1927;

    public ej(ee eeVar, ee eeVar2, dm dmVar) {
        super(dmVar);
        this.f1926 = eeVar;
        this.f1927 = eeVar2;
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    private static String m2903(int i, int i2, char c) {
        String str;
        synchronized (a.f90) {
            try {
                char[] cArr = new char[i];
                a.f91 = 0;
                while (true) {
                    int i3 = a.f91;
                    if (i3 < i) {
                        cArr[i3] = (char) ((int) ((((long) f1924[i2 + i3]) ^ (((long) i3) * f1925)) ^ ((long) c)));
                        a.f91 = i3 + 1;
                    } else {
                        str = new String(cArr);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return str;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:14:0x003d, code lost:
        if (r1.equals(r7.f1926) == false) goto L_0x004a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x0048, code lost:
        if (r7.f1926 != null) goto L_0x004a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x004b, code lost:
        r1 = r6.f1927;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x004d, code lost:
        if (r1 == null) goto L_0x0066;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x004f, code lost:
        r0 = f1923 + 15;
        f1922 = r0 % 128;
        r0 = r0 % 2;
        r7 = r7.f1927;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x005b, code lost:
        if (r0 == 0) goto L_0x0062;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x0061, code lost:
        return r1.equals(r7);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x0062, code lost:
        r1.equals(r7);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:0x0065, code lost:
        throw null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:29:0x0068, code lost:
        if (r7.f1927 != null) goto L_0x006b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:0x006a, code lost:
        return true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:31:0x006b, code lost:
        r7 = f1922 + 99;
        f1923 = r7 % 128;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:32:0x0075, code lost:
        if ((r7 % 2) != 0) goto L_0x0078;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:33:0x0077, code lost:
        return false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:34:0x0078, code lost:
        throw null;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean equals(java.lang.Object r7) {
        /*
            r6 = this;
            int r0 = f1923
            int r0 = r0 + 55
            int r1 = r0 % 128
            f1922 = r1
            int r0 = r0 % 2
            r2 = 0
            if (r0 == 0) goto L_0x007a
            r0 = 1
            if (r6 != r7) goto L_0x0011
            return r0
        L_0x0011:
            r3 = 0
            if (r7 == 0) goto L_0x0079
            int r1 = r1 + 53
            int r1 = r1 % 128
            f1923 = r1
            java.lang.Class r1 = r6.getClass()
            java.lang.Class r4 = r7.getClass()
            if (r1 == r4) goto L_0x0025
            goto L_0x0079
        L_0x0025:
            com.ironsource.adqualitysdk.sdk.i.ej r7 = (com.ironsource.adqualitysdk.sdk.i.ej) r7
            com.ironsource.adqualitysdk.sdk.i.ee r1 = r6.f1926
            if (r1 == 0) goto L_0x0046
            int r4 = f1922
            int r4 = r4 + 7
            int r5 = r4 % 128
            f1923 = r5
            int r4 = r4 % 2
            if (r4 != 0) goto L_0x0040
            com.ironsource.adqualitysdk.sdk.i.ee r4 = r7.f1926
            boolean r1 = r1.equals(r4)
            if (r1 != 0) goto L_0x004b
            goto L_0x004a
        L_0x0040:
            com.ironsource.adqualitysdk.sdk.i.ee r7 = r7.f1926
            r1.equals(r7)
            throw r2
        L_0x0046:
            com.ironsource.adqualitysdk.sdk.i.ee r1 = r7.f1926
            if (r1 == 0) goto L_0x004b
        L_0x004a:
            return r3
        L_0x004b:
            com.ironsource.adqualitysdk.sdk.i.ee r1 = r6.f1927
            if (r1 == 0) goto L_0x0066
            int r0 = f1923
            int r0 = r0 + 15
            int r3 = r0 % 128
            f1922 = r3
            int r0 = r0 % 2
            com.ironsource.adqualitysdk.sdk.i.ee r7 = r7.f1927
            if (r0 == 0) goto L_0x0062
            boolean r7 = r1.equals(r7)
            return r7
        L_0x0062:
            r1.equals(r7)
            throw r2
        L_0x0066:
            com.ironsource.adqualitysdk.sdk.i.ee r7 = r7.f1927
            if (r7 != 0) goto L_0x006b
            return r0
        L_0x006b:
            int r7 = f1922
            int r7 = r7 + 99
            int r0 = r7 % 128
            f1923 = r0
            int r7 = r7 % 2
            if (r7 != 0) goto L_0x0078
            return r3
        L_0x0078:
            throw r2
        L_0x0079:
            return r3
        L_0x007a:
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.ej.equals(java.lang.Object):boolean");
    }

    public int hashCode() {
        f1922 = (f1923 + 53) % 128;
        ee eeVar = this.f1926;
        int i = 0;
        int hashCode = (eeVar != null ? eeVar.hashCode() : 0) * 31;
        ee eeVar2 = this.f1927;
        if (eeVar2 != null) {
            i = eeVar2.hashCode();
        } else {
            f1923 = (f1922 + 67) % 128;
        }
        return hashCode + i;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(m2905().toString());
        sb.append(m2903(Color.alpha(0) + 1, 1 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0 ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0 ? 0 : -1)), (char) (44105 - (ViewConfiguration.getScrollDefaultDelay() >> 16))).intern());
        sb.append(m2904().toString());
        String OooOOOo = C5436HISPj7KHQ7.OooOOOo(sb, m2903(1 - TextUtils.indexOf("", "", 0, 0), TextUtils.getCapsMode("", 0, 0) + 1, (char) (Color.red(0) + 36055)));
        int i = f1922 + 3;
        f1923 = i % 128;
        if (i % 2 != 0) {
            int i2 = 45 / 0;
        }
        return OooOOOo;
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    public final ee m2904() {
        int i = f1922 + 63;
        f1923 = i % 128;
        if (i % 2 == 0) {
            return this.f1927;
        }
        throw null;
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    public final ee m2905() {
        int i = f1923 + 51;
        f1922 = i % 128;
        if (i % 2 != 0) {
            return this.f1926;
        }
        throw null;
    }
}
