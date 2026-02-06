package com.ironsource.adqualitysdk.sdk.i;

import android.os.SystemClock;
import android.view.KeyEvent;
import android.view.ViewConfiguration;
import oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7;

public class fs extends fq {

    /* renamed from: ﱡ  reason: contains not printable characters */
    private static int f2040 = 1;

    /* renamed from: ﻐ  reason: contains not printable characters */
    private static int f2041 = 0;

    /* renamed from: ﻛ  reason: contains not printable characters */
    private static char f2042 = '\u0000';

    /* renamed from: ｋ  reason: contains not printable characters */
    private static int f2043 = 0;

    /* renamed from: ﾇ  reason: contains not printable characters */
    private static long f2044 = -6269926821851505975L;

    /* renamed from: ﾒ  reason: contains not printable characters */
    private ee f2045;

    public fs(ee eeVar) {
        this.f2045 = eeVar;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            int i = f2041 + 35;
            f2040 = i % 128;
            return i % 2 != 0;
        }
        if (obj != null) {
            f2041 = (f2040 + 113) % 128;
            if (getClass() == obj.getClass()) {
                ee eeVar = this.f2045;
                ee eeVar2 = ((fs) obj).f2045;
                if (eeVar != null) {
                    return eeVar.equals(eeVar2);
                }
                if (eeVar2 == null) {
                    return true;
                }
            }
        }
        return false;
    }

    public int hashCode() {
        int i = f2040 + 63;
        int i2 = i % 128;
        f2041 = i2;
        if (i % 2 == 0) {
            ee eeVar = this.f2045;
            if (eeVar == null) {
                return 0;
            }
            int i3 = i2 + 23;
            f2040 = i3 % 128;
            int i4 = i3 % 2;
            int hashCode = eeVar.hashCode();
            if (i4 == 0) {
                int i5 = 77 / 0;
            }
            return hashCode;
        }
        throw null;
    }

    public String toString() {
        int i = f2041 + 61;
        f2040 = i % 128;
        if (i % 2 == 0) {
            throw null;
        } else if (this.f2045 == null) {
            return m2986((ViewConfiguration.getJumpTapTimeout() >> 16) - 868038611, (char) ((ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 64749), "ⵅ䋈㋼", "ꛈ", "?柘뻆꣼").intern();
        } else {
            StringBuilder sb = new StringBuilder();
            sb.append(this.f2045);
            String OooOOOo = C5436HISPj7KHQ7.OooOOOo(sb, m2986((SystemClock.elapsedRealtime() > 0 ? 1 : (SystemClock.elapsedRealtime() == 0 ? 0 : -1)) - 868038612, (char) ((KeyEvent.getMaxKeyCode() >> 16) + 64750), "ⵅ䋈㋼", "ꛈ", "?柘뻆꣼"));
            int i2 = f2041 + 91;
            f2040 = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 48 / 0;
            }
            return OooOOOo;
        }
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    public du m2987(dr drVar, cp cpVar) {
        int i = f2041 + 83;
        f2040 = i % 128;
        if (i % 2 != 0) {
            ee eeVar = this.f2045;
            if (eeVar == null) {
                return new du((Object) null);
            }
            du r3 = eeVar.m2890(drVar, cpVar);
            f2040 = (f2041 + 25) % 128;
            return r3;
        }
        throw null;
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    public final ee m2988() {
        int i = (f2041 + 69) % 128;
        f2040 = i;
        ee eeVar = this.f2045;
        f2041 = (i + 57) % 128;
        return eeVar;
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
    private static java.lang.String m2986(int r7, char r8, java.lang.String r9, java.lang.String r10, java.lang.String r11) {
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
            long r5 = f2044     // Catch:{ all -> 0x007c }
            long r3 = r3 ^ r5
            int r1 = f2043     // Catch:{ all -> 0x007c }
            long r5 = (long) r1     // Catch:{ all -> 0x007c }
            long r3 = r3 ^ r5
            char r1 = f2042     // Catch:{ all -> 0x007c }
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
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.fs.m2986(int, char, java.lang.String, java.lang.String, java.lang.String):java.lang.String");
    }
}
