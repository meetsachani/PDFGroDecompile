package com.ironsource.adqualitysdk.sdk.i;

import android.text.TextUtils;
import com.ironsource.adqualitysdk.sdk.i.as;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import java.util.List;
import org.json.JSONObject;

public final class av extends as.AnonymousClass3 {

    /* renamed from: ﺙ  reason: contains not printable characters */
    private static int f427 = 1;

    /* renamed from: ﻐ  reason: contains not printable characters */
    private static char f428 = '㸤';

    /* renamed from: ﻛ  reason: contains not printable characters */
    private static int f429 = 0;

    /* renamed from: ｋ  reason: contains not printable characters */
    private static char f430 = '끾';

    /* renamed from: ﾇ  reason: contains not printable characters */
    private static char f431 = '厄';

    /* renamed from: ﾒ  reason: contains not printable characters */
    private static char f432 = '奘';

    public av(au auVar) {
        m576(auVar);
    }

    /* renamed from: ﱟ  reason: contains not printable characters */
    public final boolean m668() {
        f427 = (f429 + 11) % 128;
        boolean optBoolean = m575().optBoolean(m667("翢椚♗綌", TextUtils.getOffsetAfter("", 0) + 4).intern(), true);
        f427 = (f429 + 9) % 128;
        return optBoolean;
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    public final int m669() {
        int i = f429 + 23;
        f427 = i % 128;
        if (i % 2 != 0) {
            int r0 = m574().m660();
            int i2 = f429 + 109;
            f427 = i2 % 128;
            if (i2 % 2 != 0) {
                return r0;
            }
            throw null;
        }
        m574().m660();
        throw null;
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    public final int m670() {
        f427 = (f429 + 109) % 128;
        int r0 = m574().m665();
        f429 = (f427 + 71) % 128;
        return r0;
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    public final List<String> m671() {
        int i = f429 + 91;
        f427 = i % 128;
        if (i % 2 != 0) {
            return m574().m663();
        }
        m574().m663();
        throw null;
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    public final List<String> m672() {
        List<String> list;
        int i = f427 + Sdk$SDKError.Reason.INVALID_RI_ENDPOINT_VALUE;
        f429 = i % 128;
        if (i % 2 != 0) {
            list = m574().m664();
            int i2 = 93 / 0;
        } else {
            list = m574().m664();
        }
        int i3 = f429 + 29;
        f427 = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 79 / 0;
        }
        return list;
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    public final boolean m673() {
        JSONObject r0;
        int indexOf;
        int i = f429 + 59;
        f427 = i % 128;
        if (i % 2 == 0) {
            r0 = m575();
            indexOf = TextUtils.indexOf("", 25, 0, 0) + 3;
        } else {
            r0 = m575();
            indexOf = TextUtils.indexOf("", '0', 0, 0) + 5;
        }
        return r0.optBoolean(m667("翢椚ሽ峨", indexOf).intern(), true);
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v1, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v5, resolved type: char[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v6, resolved type: java.lang.String} */
    /* JADX WARNING: Failed to insert additional move for type inference */
    /* JADX WARNING: Multi-variable type inference failed */
    /* renamed from: ﻐ  reason: contains not printable characters */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static java.lang.String m667(java.lang.String r12, int r13) {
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
            char r11 = f430     // Catch:{ all -> 0x005b }
            int r10 = r10 + r11
            r9 = r9 ^ r10
            int r10 = r8 >>> 5
            char r11 = f428     // Catch:{ all -> 0x005b }
            int r10 = r10 + r11
            r9 = r9 ^ r10
            int r7 = r7 - r9
            char r7 = (char) r7     // Catch:{ all -> 0x005b }
            r3[r5] = r7     // Catch:{ all -> 0x005b }
            int r9 = r7 + r4
            int r10 = r7 << 4
            char r11 = f432     // Catch:{ all -> 0x005b }
            int r10 = r10 + r11
            r9 = r9 ^ r10
            int r7 = r7 >>> 5
            char r10 = f431     // Catch:{ all -> 0x005b }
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
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.av.m667(java.lang.String, int):java.lang.String");
    }
}
