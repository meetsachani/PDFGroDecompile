package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.Color;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7;

public final class ei extends ee {

    /* renamed from: ﱟ  reason: contains not printable characters */
    private static int f1916 = 1;

    /* renamed from: ﻐ  reason: contains not printable characters */
    private static int f1917 = 0;

    /* renamed from: ｋ  reason: contains not printable characters */
    private static int f1918 = 0;

    /* renamed from: ﾇ  reason: contains not printable characters */
    private static char f1919 = '\u0000';

    /* renamed from: ﾒ  reason: contains not printable characters */
    private static long f1920 = -9076982150857276290L;

    /* renamed from: ﻛ  reason: contains not printable characters */
    private ee f1921;

    public ei(ee eeVar, dm dmVar) {
        super(dmVar);
        this.f1921 = eeVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            f1916 = (f1917 + 115) % 128;
            return true;
        }
        if (obj != null && ei.class == obj.getClass()) {
            ei eiVar = (ei) obj;
            ee eeVar = this.f1921;
            if (eeVar != null) {
                int i = f1916 + 5;
                f1917 = i % 128;
                int i2 = i % 2;
                boolean equals = eeVar.equals(eiVar.f1921);
                if (i2 != 0) {
                    int i3 = 50 / 0;
                }
                return equals;
            } else if (eiVar.f1921 == null) {
                f1916 = (f1917 + 29) % 128;
                return true;
            } else {
                f1916 = (f1917 + 69) % 128;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i = f1916;
        f1917 = (i + 51) % 128;
        ee eeVar = this.f1921;
        if (eeVar != null) {
            int i2 = i + 5;
            f1917 = i2 % 128;
            if (i2 % 2 == 0) {
                int hashCode = eeVar.hashCode();
                int i3 = f1916 + 27;
                f1917 = i3 % 128;
                if (i3 % 2 == 0) {
                    return hashCode;
                }
                throw null;
            }
            eeVar.hashCode();
            throw null;
        }
        int i4 = i + 11;
        f1917 = i4 % 128;
        if (i4 % 2 == 0) {
            return 0;
        }
        throw null;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(m2901(47264702 - MotionEvent.axisFromString(""), (char) ((ViewConfiguration.getKeyRepeatTimeout() >> 16) + 655), "뾕턳輂砂", "", "䑾憗ᓓ興").intern());
        sb.append(this.f1921);
        String OooOOOo = C5436HISPj7KHQ7.OooOOOo(sb, m2901(298434062 - Color.red(0), (char) (16179 - TextUtils.lastIndexOf("", '0', 0)), "ຉ즾㐑䰿", "", "䑾憗ᓓ興"));
        int i = f1917 + 35;
        f1916 = i % 128;
        if (i % 2 == 0) {
            int i2 = 2 / 0;
        }
        return OooOOOo;
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    public final du m2902(dr drVar, cp cpVar) {
        int i = f1916 + 45;
        f1917 = i % 128;
        if (i % 2 == 0) {
            return this.f1921.m2890(drVar, cpVar);
        }
        this.f1921.m2890(drVar, cpVar);
        throw null;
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
    private static java.lang.String m2901(int r7, char r8, java.lang.String r9, java.lang.String r10, java.lang.String r11) {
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
            long r5 = f1920     // Catch:{ all -> 0x007c }
            long r3 = r3 ^ r5
            int r1 = f1918     // Catch:{ all -> 0x007c }
            long r5 = (long) r1     // Catch:{ all -> 0x007c }
            long r3 = r3 ^ r5
            char r1 = f1919     // Catch:{ all -> 0x007c }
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
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.ei.m2901(int, char, java.lang.String, java.lang.String, java.lang.String):java.lang.String");
    }
}
