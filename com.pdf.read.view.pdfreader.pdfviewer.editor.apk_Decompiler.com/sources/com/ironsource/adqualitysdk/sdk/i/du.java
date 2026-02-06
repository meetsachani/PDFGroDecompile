package com.ironsource.adqualitysdk.sdk.i;

import android.os.Process;
import android.text.TextUtils;
import android.view.KeyEvent;
import oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7;

public final class du {

    /* renamed from: ﮐ  reason: contains not printable characters */
    private static int f1826 = 1;

    /* renamed from: ﺙ  reason: contains not printable characters */
    private static int f1827 = 0;

    /* renamed from: ﾒ  reason: contains not printable characters */
    private static long f1828 = 3675794903966310633L;

    /* renamed from: ﻐ  reason: contains not printable characters */
    private boolean f1829;

    /* renamed from: ﻛ  reason: contains not printable characters */
    private boolean f1830;

    /* renamed from: ｋ  reason: contains not printable characters */
    private boolean f1831;

    /* renamed from: ﾇ  reason: contains not printable characters */
    private Object f1832;

    public du(Object obj) {
        this.f1832 = obj;
    }

    public final String toString() {
        f1826 = (f1827 + 73) % 128;
        if (this.f1832 instanceof String) {
            StringBuilder sb = new StringBuilder();
            sb.append(m2835("惋", (Process.myPid() >> 22) + 55201).intern());
            sb.append(this.f1832);
            String OooOOOo = C5436HISPj7KHQ7.OooOOOo(sb, m2835("惋", 55200 - ((byte) KeyEvent.getModifierMetaStateMask())));
            int i = f1827 + 109;
            f1826 = i % 128;
            if (i % 2 != 0) {
                return OooOOOo;
            }
            throw null;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f1832);
        return sb2.toString();
    }

    /* renamed from: ﮐ  reason: contains not printable characters */
    public final boolean m2836() {
        int i = f1827;
        boolean z = this.f1831;
        f1826 = (i + 79) % 128;
        return z;
    }

    /* renamed from: ﱡ  reason: contains not printable characters */
    public final du m2837() {
        int i = f1827;
        int i2 = i + 29;
        f1826 = i2 % 128;
        int i3 = i2 % 2;
        this.f1830 = true;
        int i4 = i + 7;
        f1826 = i4 % 128;
        if (i4 % 2 != 0) {
            return this;
        }
        throw null;
    }

    /* renamed from: ﺙ  reason: contains not printable characters */
    public final du m2838() {
        int i = (f1826 + 85) % 128;
        f1827 = i;
        this.f1831 = true;
        int i2 = i + 111;
        f1826 = i2 % 128;
        if (i2 % 2 != 0) {
            return this;
        }
        throw null;
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    public final Object m2839() {
        int i = f1827 + 89;
        f1826 = i % 128;
        if (i % 2 != 0) {
            return this.f1832;
        }
        int i2 = 61 / 0;
        return this.f1832;
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    public final boolean m2840() {
        int i = (f1826 + 45) % 128;
        f1827 = i;
        boolean z = this.f1830;
        f1826 = (i + 9) % 128;
        return z;
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    public final boolean m2842() {
        int i = (f1826 + 35) % 128;
        f1827 = i;
        boolean z = this.f1829;
        f1826 = (i + 97) % 128;
        return z;
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    public final boolean m2843() {
        Object obj = this.f1832;
        if (obj == null) {
            int i = f1827 + 51;
            f1826 = i % 128;
            if (i % 2 != 0) {
                return false;
            }
            throw null;
        } else if (obj instanceof Boolean) {
            return ((Boolean) obj).booleanValue();
        } else {
            if (obj instanceof Integer) {
                if (((Integer) obj).intValue() == 0) {
                    return false;
                }
                f1826 = (f1827 + 79) % 128;
                return true;
            } else if (obj instanceof Long) {
                if (((Long) obj).longValue() == 0) {
                    return false;
                }
                int i2 = f1826 + 111;
                f1827 = i2 % 128;
                return i2 % 2 == 0;
            } else if (obj instanceof Double) {
                int i3 = f1826 + 111;
                f1827 = i3 % 128;
                if (i3 % 2 == 0 ? ((Double) obj).doubleValue() == 0.0d : ((Double) obj).doubleValue() == 1.0d) {
                    return false;
                }
                f1827 = (f1826 + 13) % 128;
                return true;
            } else if (!(obj instanceof String)) {
                return true;
            } else {
                f1827 = (f1826 + 11) % 128;
                return !TextUtils.isEmpty((String) obj);
            }
        }
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    public final Number m2844() {
        int i = f1827;
        int i2 = (i + 105) % 128;
        f1826 = i2;
        Object obj = this.f1832;
        if (obj instanceof Integer) {
            return (Integer) obj;
        }
        if (obj instanceof Long) {
            f1827 = (i2 + 97) % 128;
            return (Long) obj;
        } else if (!(obj instanceof Double)) {
            return null;
        } else {
            int i3 = i + 67;
            f1826 = i3 % 128;
            if (i3 % 2 != 0) {
                return (Double) obj;
            }
            int i4 = 58 / 0;
            return (Double) obj;
        }
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    public final du m2841(boolean z) {
        int i = (f1827 + 107) % 128;
        f1826 = i;
        this.f1829 = z;
        f1827 = (i + 119) % 128;
        return this;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v1, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v5, resolved type: char[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v6, resolved type: java.lang.String} */
    /* JADX WARNING: Failed to insert additional move for type inference */
    /* JADX WARNING: Multi-variable type inference failed */
    /* renamed from: ﾒ  reason: contains not printable characters */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static java.lang.String m2835(java.lang.String r6, int r7) {
        /*
            if (r6 == 0) goto L_0x0006
            char[] r6 = r6.toCharArray()
        L_0x0006:
            char[] r6 = (char[]) r6
            java.lang.Object r0 = com.ironsource.adqualitysdk.sdk.i.g.f2077
            monitor-enter(r0)
            com.ironsource.adqualitysdk.sdk.i.g.f2078 = r7     // Catch:{ all -> 0x002d }
            int r7 = r6.length     // Catch:{ all -> 0x002d }
            char[] r7 = new char[r7]     // Catch:{ all -> 0x002d }
            r1 = 0
            com.ironsource.adqualitysdk.sdk.i.g.f2076 = r1     // Catch:{ all -> 0x002d }
        L_0x0013:
            int r1 = com.ironsource.adqualitysdk.sdk.i.g.f2076     // Catch:{ all -> 0x002d }
            int r2 = r6.length     // Catch:{ all -> 0x002d }
            if (r1 >= r2) goto L_0x002f
            char r2 = r6[r1]     // Catch:{ all -> 0x002d }
            int r3 = com.ironsource.adqualitysdk.sdk.i.g.f2078     // Catch:{ all -> 0x002d }
            int r3 = r3 * r1
            r2 = r2 ^ r3
            long r2 = (long) r2     // Catch:{ all -> 0x002d }
            long r4 = f1828     // Catch:{ all -> 0x002d }
            long r2 = r2 ^ r4
            int r2 = (int) r2     // Catch:{ all -> 0x002d }
            char r2 = (char) r2     // Catch:{ all -> 0x002d }
            r7[r1] = r2     // Catch:{ all -> 0x002d }
            int r1 = com.ironsource.adqualitysdk.sdk.i.g.f2076     // Catch:{ all -> 0x002d }
            int r1 = r1 + 1
            com.ironsource.adqualitysdk.sdk.i.g.f2076 = r1     // Catch:{ all -> 0x002d }
            goto L_0x0013
        L_0x002d:
            r6 = move-exception
            goto L_0x0036
        L_0x002f:
            java.lang.String r6 = new java.lang.String     // Catch:{ all -> 0x002d }
            r6.<init>(r7)     // Catch:{ all -> 0x002d }
            monitor-exit(r0)     // Catch:{ all -> 0x002d }
            return r6
        L_0x0036:
            monitor-exit(r0)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.du.m2835(java.lang.String, int):java.lang.String");
    }
}
