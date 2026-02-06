package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.Color;
import android.media.AudioTrack;
import android.os.Process;
import android.util.TypedValue;
import android.view.KeyEvent;
import jp.maio.sdk.android.MaioAds;

public final class go extends gi {

    /* renamed from: ﻐ  reason: contains not printable characters */
    private static int f2147 = 0;

    /* renamed from: ｋ  reason: contains not printable characters */
    private static int f2148 = 54;

    /* renamed from: ﾒ  reason: contains not printable characters */
    private static int f2149 = 1;

    /* renamed from: ﻐ  reason: contains not printable characters */
    public final String m3091() {
        f2149 = (f2147 + 39) % 128;
        String intern = m3090(13 - (Process.myTid() >> 22), 27 - KeyEvent.getDeadChar(0, 0), 148 - Color.alpha(0), "\u0006\u0014\u0011\u000b\u0006￐￯\u0003\u000b\u0011￣\u0006\u0015\f\u0012￐\u000f\u0003\u000b\u0011￐\u0015\u0006\r￐\u0003\u0010", false).intern();
        int i = f2149 + 11;
        f2147 = i % 128;
        if (i % 2 == 0) {
            return intern;
        }
        throw null;
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    public final String m3092() {
        int i = f2149 + 81;
        f2147 = i % 128;
        String intern = (i % 2 != 0 ? m3090(5 / (TypedValue.complexToFraction(1, 1.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(1, 1.0f, 0.0f) == 0.0f ? 0 : -1)), KeyEvent.normalizeMetaState(0) + 2, 27548 >> (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)), "\u0000\u0006\u0004￸", false) : m3090(2 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)), KeyEvent.normalizeMetaState(0) + 4, (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 159, "\u0000\u0006\u0004￸", false)).intern();
        f2147 = (f2149 + 21) % 128;
        return intern;
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    public final Class m3093() {
        Class<MaioAds> cls;
        int i = f2149;
        int i2 = i + 89;
        f2147 = i2 % 128;
        if (i2 % 2 != 0) {
            cls = MaioAds.class;
            int i3 = 33 / 0;
        } else {
            cls = MaioAds.class;
        }
        int i4 = i + 19;
        f2147 = i4 % 128;
        if (i4 % 2 == 0) {
            return cls;
        }
        throw null;
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    public final bg m3094() {
        bw bwVar = new bw(m3092());
        f2149 = (f2147 + 45) % 128;
        return bwVar;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v1, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v8, resolved type: char[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v9, resolved type: java.lang.String} */
    /* JADX WARNING: Failed to insert additional move for type inference */
    /* JADX WARNING: Multi-variable type inference failed */
    /* renamed from: ﻛ  reason: contains not printable characters */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static java.lang.String m3090(int r6, int r7, int r8, java.lang.String r9, boolean r10) {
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
            int r5 = f2148     // Catch:{ all -> 0x002f }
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
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.go.m3090(int, int, int, java.lang.String, boolean):java.lang.String");
    }
}
