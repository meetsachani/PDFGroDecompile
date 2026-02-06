package com.ironsource.adqualitysdk.sdk.i;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.IntentFilter;
import android.graphics.Color;
import android.graphics.PointF;
import android.view.ViewConfiguration;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;

public final class am {

    /* renamed from: ﱡ  reason: contains not printable characters */
    private static int f327 = 1;

    /* renamed from: ﻐ  reason: contains not printable characters */
    private static char f328 = '潄';

    /* renamed from: ﻛ  reason: contains not printable characters */
    private static char f329 = '慡';

    /* renamed from: ｋ  reason: contains not printable characters */
    private static int f330 = 0;

    /* renamed from: ﾇ  reason: contains not printable characters */
    private static char f331 = '桹';

    /* renamed from: ﾒ  reason: contains not printable characters */
    private static char f332 = '⭮';

    /* renamed from: ﻐ  reason: contains not printable characters */
    public static Class m496() {
        boolean z;
        int green;
        int i = f327 + 105;
        f330 = i % 128;
        if (i % 2 != 0) {
            z = true;
            green = 68 - Color.green(1);
        } else {
            z = false;
            green = Color.green(0) + 60;
        }
        Class r0 = jz.m3826(m499("ᘝ夣朽昆ᑺ?ཬ䗠횡㝨ﰯ鴦腌ؽᕤⱔ퓉❧〴誏頒▎봤ᘝ夣䰣?￾鰢⏕㌔먄⦠捗㾯⊗?㡑ﰯ鴦腌趘ᆒⱔ퓉❧〴誏頒?⧏ᘝ夣䰣?￾鰢", green).intern(), z);
        int i2 = f327 + 51;
        f330 = i2 % 128;
        if (i2 % 2 == 0) {
            return r0;
        }
        throw null;
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    public static void m497(Object obj, BroadcastReceiver broadcastReceiver, IntentFilter intentFilter) {
        f327 = (f330 + 35) % 128;
        try {
            jz.m3828(obj, m499("ഉ쯘醢醁辮臀￾鰢㹃쐊ֿ毘ᮾ┃￾鰢", 16 - (ViewConfiguration.getMaximumFlingVelocity() >> 16)).intern(), Arrays.asList(new Object[]{broadcastReceiver, intentFilter})).invoke(obj, new Object[]{broadcastReceiver, intentFilter});
            f327 = (f330 + 31) % 128;
        } catch (IllegalAccessException | InvocationTargetException unused) {
        }
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    public static Object m498(Context context) {
        f330 = (f327 + 97) % 128;
        try {
            Object invoke = jz.m3828(m496(), m499("䞵줯暞隷ᰋ䉶麟䉻蓊⊱펷", 11 - (ViewConfiguration.getScrollBarSize() >> 8)).intern(), Arrays.asList(new Object[]{context})).invoke((Object) null, new Object[]{context});
            int i = f330 + 49;
            f327 = i % 128;
            if (i % 2 == 0) {
                int i2 = 34 / 0;
            }
            return invoke;
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return null;
        }
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    public static void m500(Object obj, BroadcastReceiver broadcastReceiver) {
        f327 = (f330 + 119) % 128;
        try {
            jz.m3828(obj, m499("꧕涽ഉ쯘醢醁辮臀￾鰢㹃쐊ֿ毘ᮾ┃￾鰢", (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 18).intern(), Arrays.asList(new Object[]{broadcastReceiver})).invoke(obj, new Object[]{broadcastReceiver});
            int i = f330 + 3;
            f327 = i % 128;
            if (i % 2 == 0) {
                int i2 = 77 / 0;
            }
        } catch (IllegalAccessException | InvocationTargetException unused) {
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v1, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v5, resolved type: char[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v6, resolved type: java.lang.String} */
    /* JADX WARNING: Failed to insert additional move for type inference */
    /* JADX WARNING: Multi-variable type inference failed */
    /* renamed from: ﾒ  reason: contains not printable characters */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static java.lang.String m499(java.lang.String r12, int r13) {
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
            char r11 = f328     // Catch:{ all -> 0x005b }
            int r10 = r10 + r11
            r9 = r9 ^ r10
            int r10 = r8 >>> 5
            char r11 = f332     // Catch:{ all -> 0x005b }
            int r10 = r10 + r11
            r9 = r9 ^ r10
            int r7 = r7 - r9
            char r7 = (char) r7     // Catch:{ all -> 0x005b }
            r3[r5] = r7     // Catch:{ all -> 0x005b }
            int r9 = r7 + r4
            int r10 = r7 << 4
            char r11 = f331     // Catch:{ all -> 0x005b }
            int r10 = r10 + r11
            r9 = r9 ^ r10
            int r7 = r7 >>> 5
            char r10 = f329     // Catch:{ all -> 0x005b }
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
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.am.m499(java.lang.String, int):java.lang.String");
    }
}
