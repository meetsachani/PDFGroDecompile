package com.ironsource.adqualitysdk.sdk.i;

import android.text.TextUtils;
import android.view.ViewConfiguration;

public final class ez extends ek {

    /* renamed from: ﻐ  reason: contains not printable characters */
    private static long f1970 = 0;

    /* renamed from: ﻛ  reason: contains not printable characters */
    private static int f1971 = 0;

    /* renamed from: ｋ  reason: contains not printable characters */
    private static char f1972 = '럑';

    /* renamed from: ﾇ  reason: contains not printable characters */
    private static int f1973 = 1;

    /* renamed from: ﾒ  reason: contains not printable characters */
    private static int f1974;

    public ez(ee eeVar, ee eeVar2, dm dmVar) {
        super(eeVar, eeVar2, dmVar);
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v1, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v1, resolved type: char[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v1, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v5, resolved type: char[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v5, resolved type: char[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v6, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v4, resolved type: char[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v7, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v5, resolved type: char[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v6, resolved type: java.lang.String} */
    /* JADX WARNING: Failed to insert additional move for type inference */
    /* JADX WARNING: Multi-variable type inference failed */
    /* renamed from: ｋ  reason: contains not printable characters */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static java.lang.String m2949(int r7, char r8, java.lang.String r9, java.lang.String r10, java.lang.String r11) {
        /*
            if (r11 == 0) goto L_0x0006
            char[] r11 = r11.toCharArray()
        L_0x0006:
            char[] r11 = (char[]) r11
            if (r10 == 0) goto L_0x000e
            char[] r10 = r10.toCharArray()
        L_0x000e:
            char[] r10 = (char[]) r10
            if (r9 == 0) goto L_0x0016
            char[] r9 = r9.toCharArray()
        L_0x0016:
            char[] r9 = (char[]) r9
            java.lang.Object r0 = com.ironsource.adqualitysdk.sdk.i.j.f2591
            monitor-enter(r0)
            java.lang.Object r9 = r9.clone()     // Catch:{ all -> 0x007c }
            char[] r9 = (char[]) r9     // Catch:{ all -> 0x007c }
            java.lang.Object r11 = r11.clone()     // Catch:{ all -> 0x007c }
            char[] r11 = (char[]) r11     // Catch:{ all -> 0x007c }
            r1 = 0
            char r2 = r9[r1]     // Catch:{ all -> 0x007c }
            r8 = r8 ^ r2
            char r8 = (char) r8     // Catch:{ all -> 0x007c }
            r9[r1] = r8     // Catch:{ all -> 0x007c }
            r8 = 2
            char r2 = r11[r8]     // Catch:{ all -> 0x007c }
            char r7 = (char) r7     // Catch:{ all -> 0x007c }
            int r2 = r2 + r7
            char r7 = (char) r2     // Catch:{ all -> 0x007c }
            r11[r8] = r7     // Catch:{ all -> 0x007c }
            int r7 = r10.length     // Catch:{ all -> 0x007c }
            char[] r8 = new char[r7]     // Catch:{ all -> 0x007c }
            com.ironsource.adqualitysdk.sdk.i.j.f2589 = r1     // Catch:{ all -> 0x007c }
        L_0x003b:
            int r1 = com.ironsource.adqualitysdk.sdk.i.j.f2589     // Catch:{ all -> 0x007c }
            if (r1 >= r7) goto L_0x007e
            int r2 = r1 + 2
            int r2 = r2 % 4
            int r3 = r1 + 3
            int r3 = r3 % 4
            int r1 = r1 % 4
            char r1 = r9[r1]     // Catch:{ all -> 0x007c }
            int r1 = r1 * 32718
            char r2 = r11[r2]     // Catch:{ all -> 0x007c }
            int r1 = r1 + r2
            r4 = 65535(0xffff, float:9.1834E-41)
            int r1 = r1 % r4
            char r1 = (char) r1     // Catch:{ all -> 0x007c }
            com.ironsource.adqualitysdk.sdk.i.j.f2590 = r1     // Catch:{ all -> 0x007c }
            char r5 = r9[r3]     // Catch:{ all -> 0x007c }
            int r5 = r5 * 32718
            int r5 = r5 + r2
            int r5 = r5 / r4
            char r2 = (char) r5     // Catch:{ all -> 0x007c }
            r11[r3] = r2     // Catch:{ all -> 0x007c }
            r9[r3] = r1     // Catch:{ all -> 0x007c }
            int r2 = com.ironsource.adqualitysdk.sdk.i.j.f2589     // Catch:{ all -> 0x007c }
            char r3 = r10[r2]     // Catch:{ all -> 0x007c }
            r1 = r1 ^ r3
            long r3 = (long) r1     // Catch:{ all -> 0x007c }
            long r5 = f1970     // Catch:{ all -> 0x007c }
            long r3 = r3 ^ r5
            int r1 = f1971     // Catch:{ all -> 0x007c }
            long r5 = (long) r1     // Catch:{ all -> 0x007c }
            long r3 = r3 ^ r5
            char r1 = f1972     // Catch:{ all -> 0x007c }
            long r5 = (long) r1     // Catch:{ all -> 0x007c }
            long r3 = r3 ^ r5
            int r1 = (int) r3     // Catch:{ all -> 0x007c }
            char r1 = (char) r1     // Catch:{ all -> 0x007c }
            r8[r2] = r1     // Catch:{ all -> 0x007c }
            int r2 = r2 + 1
            com.ironsource.adqualitysdk.sdk.i.j.f2589 = r2     // Catch:{ all -> 0x007c }
            goto L_0x003b
        L_0x007c:
            r7 = move-exception
            goto L_0x0085
        L_0x007e:
            java.lang.String r7 = new java.lang.String     // Catch:{ all -> 0x007c }
            r7.<init>(r8)     // Catch:{ all -> 0x007c }
            monitor-exit(r0)     // Catch:{ all -> 0x007c }
            return r7
        L_0x0085:
            monitor-exit(r0)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.ez.m2949(int, char, java.lang.String, java.lang.String, java.lang.String):java.lang.String");
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    public final String m2950() {
        f1974 = (f1973 + 33) % 128;
        String intern = m2949(TextUtils.getOffsetBefore("", 0), (char) ((ViewConfiguration.getScrollBarFadeDuration() >> 16) + 25534), "䈿ꕒ뺞鹣", "뉸", "\u0000\u0000\u0000\u0000").intern();
        int i = f1973 + 27;
        f1974 = i % 128;
        if (i % 2 != 0) {
            int i2 = 47 / 0;
        }
        return intern;
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    public final boolean m2951(int i) {
        int i2 = (f1974 + 97) % 128;
        f1973 = i2;
        if (i == 0) {
            return false;
        }
        int i3 = i2 + 17;
        f1974 = i3 % 128;
        if (i3 % 2 == 0) {
            return true;
        }
        throw null;
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    public final boolean m2953(String str, String str2) {
        if (!str.equals(str2)) {
            int i = f1974 + 29;
            f1973 = i % 128;
            return i % 2 != 0;
        }
        int i2 = f1973 + 9;
        f1974 = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 98 / 0;
        }
        return false;
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    public final boolean m2952(Object obj, Object obj2) {
        int i = f1973 + 15;
        int i2 = i % 128;
        f1974 = i2;
        if (i % 2 != 0) {
            throw null;
        } else if (obj != obj2) {
            return true;
        } else {
            f1973 = (i2 + 65) % 128;
            return false;
        }
    }
}
