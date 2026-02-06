package com.ironsource.adqualitysdk.sdk.i;

import android.os.Process;
import android.text.TextUtils;
import android.view.MotionEvent;

public abstract class ee {

    /* renamed from: ﱡ  reason: contains not printable characters */
    private static int f1893 = 1;

    /* renamed from: ﻏ  reason: contains not printable characters */
    private static int f1894 = 0;

    /* renamed from: ﻛ  reason: contains not printable characters */
    private static char f1895 = '㺁';

    /* renamed from: ｋ  reason: contains not printable characters */
    private static char f1896 = '⩓';

    /* renamed from: ﾇ  reason: contains not printable characters */
    private static char f1897 = '侪';

    /* renamed from: ﾒ  reason: contains not printable characters */
    private static char f1898 = '蝐';

    /* renamed from: ﻐ  reason: contains not printable characters */
    private dm f1899;

    public ee(dm dmVar) {
        this.f1899 = dmVar;
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    public static String m2887(Object[] objArr) {
        StringBuilder sb = new StringBuilder();
        int length = objArr.length;
        f1893 = (f1894 + 23) % 128;
        int i = 0;
        boolean z = true;
        while (i < length) {
            f1894 = (f1893 + 59) % 128;
            Object obj = objArr[i];
            if (!z) {
                sb.append(m2886("޹", 2 - TextUtils.indexOf("", "")).intern());
            }
            if (obj instanceof String) {
                sb.append(m2886("歘", -MotionEvent.axisFromString("")).intern());
                sb.append(obj);
                sb.append(m2886("歘", -Process.getGidForName("")).intern());
            } else {
                sb.append(obj);
                f1893 = (f1894 + 25) % 128;
            }
            i++;
            z = false;
        }
        return sb.toString();
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    public abstract du m2888(dr drVar, cp cpVar);

    /* renamed from: ｋ  reason: contains not printable characters */
    public final String m2889() {
        f1893 = (f1894 + 95) % 128;
        if (this.f1899 == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        sb.append(m2886("肕愹᱅䀷䘩짖Ḥ뚔矦ꢕ頜都", 10 - TextUtils.indexOf("", '0', 0, 0)).intern());
        sb.append(this.f1899);
        String obj = sb.toString();
        f1894 = (f1893 + 63) % 128;
        return obj;
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    public final du m2890(dr drVar, cp cpVar) {
        du r0;
        ee eeVar = this;
        while (true) {
            r0 = eeVar.m2888(drVar, cpVar);
            if (r0 == null) {
                break;
            }
            int i = f1893 + 9;
            f1894 = i % 128;
            if (i % 2 == 0) {
                if (!(r0.m2839() instanceof ee)) {
                    break;
                }
                eeVar = (ee) r0.m2839();
            } else {
                boolean z = r0.m2839() instanceof ee;
                throw null;
            }
        }
        f1894 = (f1893 + 7) % 128;
        return r0;
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    public final int m2891() {
        int i = f1893 + 99;
        f1894 = i % 128;
        if (i % 2 == 0) {
            dm dmVar = this.f1899;
            if (dmVar == null) {
                return -1;
            }
            int r0 = dmVar.m2738();
            int i2 = f1894 + 107;
            f1893 = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 37 / 0;
            }
            return r0;
        }
        throw null;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v1, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v5, resolved type: char[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v6, resolved type: java.lang.String} */
    /* JADX WARNING: Failed to insert additional move for type inference */
    /* JADX WARNING: Multi-variable type inference failed */
    /* renamed from: ﻐ  reason: contains not printable characters */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static java.lang.String m2886(java.lang.String r12, int r13) {
        /*
            if (r12 == 0) goto L_0x0006
            char[] r12 = r12.toCharArray()
        L_0x0006:
            char[] r12 = (char[]) r12
            java.lang.Object r0 = com.ironsource.adqualitysdk.sdk.i.m.f2892
            monitor-enter(r0)
            int r1 = r12.length     // Catch:{ all -> 0x005b }
            char[] r1 = new char[r1]     // Catch:{ all -> 0x005b }
            r2 = 0
            com.ironsource.adqualitysdk.sdk.i.m.f2891 = r2     // Catch:{ all -> 0x005b }
            r3 = 2
            char[] r3 = new char[r3]     // Catch:{ all -> 0x005b }
        L_0x0014:
            int r4 = com.ironsource.adqualitysdk.sdk.i.m.f2891     // Catch:{ all -> 0x005b }
            int r5 = r12.length     // Catch:{ all -> 0x005b }
            if (r4 >= r5) goto L_0x006e
            char r5 = r12[r4]     // Catch:{ all -> 0x005b }
            r3[r2] = r5     // Catch:{ all -> 0x005b }
            int r4 = r4 + 1
            char r4 = r12[r4]     // Catch:{ all -> 0x005b }
            r5 = 1
            r3[r5] = r4     // Catch:{ all -> 0x005b }
            r4 = 58224(0xe370, float:8.1589E-41)
            r6 = r2
        L_0x0028:
            r7 = 16
            if (r6 >= r7) goto L_0x005d
            char r7 = r3[r5]     // Catch:{ all -> 0x005b }
            char r8 = r3[r2]     // Catch:{ all -> 0x005b }
            int r9 = r8 + r4
            int r10 = r8 << 4
            char r11 = f1897     // Catch:{ all -> 0x005b }
            int r10 = r10 + r11
            r9 = r9 ^ r10
            int r10 = r8 >>> 5
            char r11 = f1896     // Catch:{ all -> 0x005b }
            int r10 = r10 + r11
            r9 = r9 ^ r10
            int r7 = r7 - r9
            char r7 = (char) r7     // Catch:{ all -> 0x005b }
            r3[r5] = r7     // Catch:{ all -> 0x005b }
            int r9 = r7 + r4
            int r10 = r7 << 4
            char r11 = f1895     // Catch:{ all -> 0x005b }
            int r10 = r10 + r11
            r9 = r9 ^ r10
            int r7 = r7 >>> 5
            char r10 = f1898     // Catch:{ all -> 0x005b }
            int r7 = r7 + r10
            r7 = r7 ^ r9
            int r8 = r8 - r7
            char r7 = (char) r8     // Catch:{ all -> 0x005b }
            r3[r2] = r7     // Catch:{ all -> 0x005b }
            r7 = 40503(0x9e37, float:5.6757E-41)
            int r4 = r4 - r7
            int r6 = r6 + 1
            goto L_0x0028
        L_0x005b:
            r12 = move-exception
            goto L_0x0075
        L_0x005d:
            int r4 = com.ironsource.adqualitysdk.sdk.i.m.f2891     // Catch:{ all -> 0x005b }
            char r6 = r3[r2]     // Catch:{ all -> 0x005b }
            r1[r4] = r6     // Catch:{ all -> 0x005b }
            int r6 = r4 + 1
            char r5 = r3[r5]     // Catch:{ all -> 0x005b }
            r1[r6] = r5     // Catch:{ all -> 0x005b }
            int r4 = r4 + 2
            com.ironsource.adqualitysdk.sdk.i.m.f2891 = r4     // Catch:{ all -> 0x005b }
            goto L_0x0014
        L_0x006e:
            java.lang.String r12 = new java.lang.String     // Catch:{ all -> 0x005b }
            r12.<init>(r1, r2, r13)     // Catch:{ all -> 0x005b }
            monitor-exit(r0)     // Catch:{ all -> 0x005b }
            return r12
        L_0x0075:
            monitor-exit(r0)
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.ee.m2886(java.lang.String, int):java.lang.String");
    }
}
