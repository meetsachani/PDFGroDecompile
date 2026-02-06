package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.PointF;
import android.view.KeyEvent;
import android.view.ViewConfiguration;
import com.fyber.inneractive.sdk.external.InneractiveAdManager;

public final class gl extends gi {

    /* renamed from: ﻐ  reason: contains not printable characters */
    private static char f2133 = '휃';

    /* renamed from: ﻛ  reason: contains not printable characters */
    private static long f2134 = 0;

    /* renamed from: ｋ  reason: contains not printable characters */
    private static int f2135 = 0;

    /* renamed from: ﾇ  reason: contains not printable characters */
    private static int f2136 = 1;

    /* renamed from: ﾒ  reason: contains not printable characters */
    private static int f2137;

    /* renamed from: ﻐ  reason: contains not printable characters */
    public final String m3076() {
        int i = f2136 + 33;
        f2135 = i % 128;
        return (i % 2 != 0 ? m3075(1310322979 - KeyEvent.keyCodeFromString(""), (char) (18939 << (KeyEvent.getMaxKeyCode() << 88)), "⍵᧱㩎", "溧₷⚟矹杷쌍뗁멋వ鋉몄ᰆ新ﲻ髽봪跜並?晨탪⯄勹峏⦬杜ꚥ⤈慘ꩮꢭ״䳫崠᫺置ﰴ?ဿ徳ྲྀ?䌎亶찑滥ⶭㅅ醙㜆즊", "\u0000\u0000\u0000\u0000") : m3075(KeyEvent.keyCodeFromString("") + 1310322979, (char) ((KeyEvent.getMaxKeyCode() >> 16) + 21306), "⍵᧱㩎", "溧₷⚟矹杷쌍뗁멋వ鋉몄ᰆ新ﲻ髽봪跜並?晨탪⯄勹峏⦬杜ꚥ⤈慘ꩮꢭ״䳫崠᫺置ﰴ?ဿ徳ྲྀ?䌎亶찑滥ⶭㅅ醙㜆즊", "\u0000\u0000\u0000\u0000")).intern();
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    public final String m3077() {
        int i = f2136 + 87;
        f2135 = i % 128;
        String intern = (i % 2 != 0 ? m3075(-1602387105 >>> (ViewConfiguration.getPressedStateDuration() << 53), (char) (PointF.length(1.0f, 2.0f) > 1.0f ? 1 : (PointF.length(1.0f, 2.0f) == 1.0f ? 0 : -1)), "彥綃婌", "䘯뽅녮烓颢?鄀铦꒠孉ꆳ", "\u0000\u0000\u0000\u0000") : m3075(-1602387105 - (ViewConfiguration.getPressedStateDuration() >> 16), (char) (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)), "彥綃婌", "䘯뽅녮烓颢?鄀铦꒠孉ꆳ", "\u0000\u0000\u0000\u0000")).intern();
        f2136 = (f2135 + 103) % 128;
        return intern;
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    public final Class m3078() {
        int i = (f2136 + 5) % 128;
        f2135 = i;
        Class<InneractiveAdManager> cls = InneractiveAdManager.class;
        int i2 = i + 57;
        f2136 = i2 % 128;
        if (i2 % 2 != 0) {
            return cls;
        }
        throw null;
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    public final bg m3079() {
        bu buVar = new bu(m3077());
        f2136 = (f2135 + 57) % 128;
        return buVar;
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
    /* renamed from: ﾇ  reason: contains not printable characters */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static java.lang.String m3075(int r7, char r8, java.lang.String r9, java.lang.String r10, java.lang.String r11) {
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
            long r5 = f2134     // Catch:{ all -> 0x007c }
            long r3 = r3 ^ r5
            int r1 = f2137     // Catch:{ all -> 0x007c }
            long r5 = (long) r1     // Catch:{ all -> 0x007c }
            long r3 = r3 ^ r5
            char r1 = f2133     // Catch:{ all -> 0x007c }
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
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.gl.m3075(int, char, java.lang.String, java.lang.String, java.lang.String):java.lang.String");
    }
}
