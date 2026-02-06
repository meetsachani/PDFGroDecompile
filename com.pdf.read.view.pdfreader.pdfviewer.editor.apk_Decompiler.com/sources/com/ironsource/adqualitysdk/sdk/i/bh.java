package com.ironsource.adqualitysdk.sdk.i;

import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import com.ironsource.adqualitysdk.sdk.i.bg;
import java.util.HashMap;
import java.util.Map;

public final class bh extends bg {

    /* renamed from: ﻛ  reason: contains not printable characters */
    private static int f783 = 1;

    /* renamed from: ﾇ  reason: contains not printable characters */
    private static int f784 = 0;

    /* renamed from: ﾒ  reason: contains not printable characters */
    private static int f785 = 124;

    public bh(String str) {
        super(str);
    }

    /* renamed from: ﱟ  reason: contains not printable characters */
    public final boolean m1029() {
        int i = (f783 + 51) % 128;
        f784 = i;
        f783 = (i + 51) % 128;
        return true;
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    public final Map<String, bg.b> m1030() {
        HashMap hashMap = new HashMap();
        int i = f783 + 15;
        f784 = i % 128;
        if (i % 2 != 0) {
            int i2 = 45 / 0;
        }
        return hashMap;
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    public final Class m1031(String str) {
        int i = (f784 + 55) % 128;
        f783 = i;
        int i2 = i + 13;
        f784 = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 78 / 0;
        }
        return null;
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    public final String m1032() {
        int i = f783 + 21;
        f784 = i % 128;
        return (i % 2 != 0 ? m1028(3 / View.resolveSizeAndState(0, 1, 1), 16 % (SystemClock.currentThreadTimeMillis() > -1 ? 1 : (SystemClock.currentThreadTimeMillis() == -1 ? 0 : -1)), 16345 << TextUtils.lastIndexOf("", 'N'), "￻\b￿￾￿\u0006￼", false) : m1028(View.resolveSizeAndState(0, 0, 0) + 3, (SystemClock.currentThreadTimeMillis() > -1 ? 1 : (SystemClock.currentThreadTimeMillis() == -1 ? 0 : -1)) + 6, TextUtils.lastIndexOf("", '0') + 195, "￻\b￿￾￿\u0006￼", true)).intern();
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v1, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v8, resolved type: char[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v9, resolved type: java.lang.String} */
    /* JADX WARNING: Failed to insert additional move for type inference */
    /* JADX WARNING: Multi-variable type inference failed */
    /* renamed from: ﾒ  reason: contains not printable characters */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static java.lang.String m1028(int r6, int r7, int r8, java.lang.String r9, boolean r10) {
        /*
            if (r9 == 0) goto L_0x0006
            char[] r9 = r9.toCharArray()
        L_0x0006:
            char[] r9 = (char[]) r9
            java.lang.Object r0 = com.ironsource.adqualitysdk.sdk.i.b.f694
            monitor-enter(r0)
            char[] r1 = new char[r7]     // Catch:{ all -> 0x002f }
            r2 = 0
            com.ironsource.adqualitysdk.sdk.i.b.f695 = r2     // Catch:{ all -> 0x002f }
        L_0x0010:
            int r3 = com.ironsource.adqualitysdk.sdk.i.b.f695     // Catch:{ all -> 0x002f }
            if (r3 >= r7) goto L_0x0031
            char r3 = r9[r3]     // Catch:{ all -> 0x002f }
            com.ironsource.adqualitysdk.sdk.i.b.f693 = r3     // Catch:{ all -> 0x002f }
            int r3 = com.ironsource.adqualitysdk.sdk.i.b.f695     // Catch:{ all -> 0x002f }
            int r4 = com.ironsource.adqualitysdk.sdk.i.b.f693     // Catch:{ all -> 0x002f }
            int r4 = r4 + r8
            char r4 = (char) r4     // Catch:{ all -> 0x002f }
            r1[r3] = r4     // Catch:{ all -> 0x002f }
            int r3 = com.ironsource.adqualitysdk.sdk.i.b.f695     // Catch:{ all -> 0x002f }
            char r4 = r1[r3]     // Catch:{ all -> 0x002f }
            int r5 = f785     // Catch:{ all -> 0x002f }
            int r4 = r4 - r5
            char r4 = (char) r4     // Catch:{ all -> 0x002f }
            r1[r3] = r4     // Catch:{ all -> 0x002f }
            int r3 = r3 + 1
            com.ironsource.adqualitysdk.sdk.i.b.f695 = r3     // Catch:{ all -> 0x002f }
            goto L_0x0010
        L_0x002f:
            r6 = move-exception
            goto L_0x0067
        L_0x0031:
            if (r6 <= 0) goto L_0x0048
            com.ironsource.adqualitysdk.sdk.i.b.f696 = r6     // Catch:{ all -> 0x002f }
            char[] r6 = new char[r7]     // Catch:{ all -> 0x002f }
            java.lang.System.arraycopy(r1, r2, r6, r2, r7)     // Catch:{ all -> 0x002f }
            int r8 = com.ironsource.adqualitysdk.sdk.i.b.f696     // Catch:{ all -> 0x002f }
            int r9 = r7 - r8
            java.lang.System.arraycopy(r6, r2, r1, r9, r8)     // Catch:{ all -> 0x002f }
            int r8 = com.ironsource.adqualitysdk.sdk.i.b.f696     // Catch:{ all -> 0x002f }
            int r9 = r7 - r8
            java.lang.System.arraycopy(r6, r8, r1, r2, r9)     // Catch:{ all -> 0x002f }
        L_0x0048:
            if (r10 == 0) goto L_0x0060
            char[] r6 = new char[r7]     // Catch:{ all -> 0x002f }
            com.ironsource.adqualitysdk.sdk.i.b.f695 = r2     // Catch:{ all -> 0x002f }
        L_0x004e:
            int r8 = com.ironsource.adqualitysdk.sdk.i.b.f695     // Catch:{ all -> 0x002f }
            if (r8 >= r7) goto L_0x005f
            int r9 = r7 - r8
            int r9 = r9 + -1
            char r9 = r1[r9]     // Catch:{ all -> 0x002f }
            r6[r8] = r9     // Catch:{ all -> 0x002f }
            int r8 = r8 + 1
            com.ironsource.adqualitysdk.sdk.i.b.f695 = r8     // Catch:{ all -> 0x002f }
            goto L_0x004e
        L_0x005f:
            r1 = r6
        L_0x0060:
            java.lang.String r6 = new java.lang.String     // Catch:{ all -> 0x002f }
            r6.<init>(r1)     // Catch:{ all -> 0x002f }
            monitor-exit(r0)     // Catch:{ all -> 0x002f }
            return r6
        L_0x0067:
            monitor-exit(r0)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.bh.m1028(int, int, int, java.lang.String, boolean):java.lang.String");
    }
}
