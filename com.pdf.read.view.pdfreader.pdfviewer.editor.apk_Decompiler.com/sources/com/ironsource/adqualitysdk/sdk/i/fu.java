package com.ironsource.adqualitysdk.sdk.i;

import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.ViewConfiguration;

public final class fu extends fq {

    /* renamed from: ｋ  reason: contains not printable characters */
    private static int f2053 = 1;

    /* renamed from: ﾇ  reason: contains not printable characters */
    private static int f2054 = 0;

    /* renamed from: ﾒ  reason: contains not printable characters */
    private static int f2055 = 175;

    /* renamed from: ﻐ  reason: contains not printable characters */
    private fq f2056;

    /* renamed from: ﻛ  reason: contains not printable characters */
    private ee f2057;

    public fu(ee eeVar, fq fqVar) {
        this.f2057 = eeVar;
        this.f2056 = fqVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            f2054 = (f2053 + 51) % 128;
            return true;
        }
        if (obj != null) {
            f2054 = (f2053 + 27) % 128;
            if (fu.class == obj.getClass()) {
                fu fuVar = (fu) obj;
                ee eeVar = this.f2057;
                if (eeVar == null ? fuVar.f2057 != null : !eeVar.equals(fuVar.f2057)) {
                    return false;
                }
                fq fqVar = this.f2056;
                if (fqVar != null) {
                    int i = f2054 + 15;
                    f2053 = i % 128;
                    int i2 = i % 2;
                    fq fqVar2 = fuVar.f2056;
                    if (i2 != 0) {
                        return fqVar.equals(fqVar2);
                    }
                    fqVar.equals(fqVar2);
                    throw null;
                } else if (fuVar.f2056 == null) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int i;
        ee eeVar = this.f2057;
        int i2 = 0;
        if (eeVar != null) {
            f2054 = (f2053 + 61) % 128;
            i = eeVar.hashCode();
            f2054 = (f2053 + 119) % 128;
        } else {
            i = 0;
        }
        int i3 = i * 31;
        fq fqVar = this.f2056;
        if (fqVar != null) {
            i2 = fqVar.hashCode();
        }
        return i3 + i2;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(m2991((ViewConfiguration.getMinimumFlingVelocity() >> 16) + 3, TextUtils.indexOf("", '0', 0, 0) + 8, (ViewConfiguration.getScrollBarFadeDuration() >> 16) + 262, "\u0012\u0011 ￑￉\u000e\u0015", true).intern());
        sb.append(this.f2057);
        sb.append(m2991((TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 1, 2 - TextUtils.indexOf("", "", 0), KeyEvent.getDeadChar(0, 0) + 211, "\u0005￼", true).intern());
        sb.append(this.f2056);
        String obj = sb.toString();
        int i = f2053 + 83;
        f2054 = i % 128;
        if (i % 2 == 0) {
            return obj;
        }
        throw null;
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    public final du m2992(dr drVar, cp cpVar) {
        while (this.f2057.m2890(drVar, cpVar).m2843()) {
            f2053 = (f2054 + 85) % 128;
            du r0 = this.f2056.m2982(drVar, cpVar);
            if (!(!r0.m2840())) {
                break;
            }
            f2053 = (f2054 + 111) % 128;
            if (r0.m2842()) {
                return r0;
            }
        }
        return new du((Object) null);
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v1, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v8, resolved type: char[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v9, resolved type: java.lang.String} */
    /* JADX WARNING: Failed to insert additional move for type inference */
    /* JADX WARNING: Multi-variable type inference failed */
    /* renamed from: ｋ  reason: contains not printable characters */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static java.lang.String m2991(int r6, int r7, int r8, java.lang.String r9, boolean r10) {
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
            int r5 = f2055     // Catch:{ all -> 0x002f }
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
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.fu.m2991(int, int, int, java.lang.String, boolean):java.lang.String");
    }
}
