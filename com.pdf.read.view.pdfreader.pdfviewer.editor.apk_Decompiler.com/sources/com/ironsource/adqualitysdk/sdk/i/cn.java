package com.ironsource.adqualitysdk.sdk.i;

import android.content.Context;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.view.ViewConfiguration;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public final class cn {

    /* renamed from: ﭖ  reason: contains not printable characters */
    private static char f1328 = 'ㄑ';

    /* renamed from: ﭴ  reason: contains not printable characters */
    private static int f1329 = 0;

    /* renamed from: ﮉ  reason: contains not printable characters */
    private static int f1330 = 1;

    /* renamed from: ﮐ  reason: contains not printable characters */
    private static char f1331 = '痧';

    /* renamed from: ﱟ  reason: contains not printable characters */
    private static char f1332 = '';

    /* renamed from: ﺙ  reason: contains not printable characters */
    private static char f1333 = 'Ę';

    /* renamed from: ﱡ  reason: contains not printable characters */
    private dl f1334;

    /* renamed from: ﻏ  reason: contains not printable characters */
    private List<cp> f1335 = new ArrayList();

    /* renamed from: ﻐ  reason: contains not printable characters */
    private de f1336;

    /* renamed from: ﻛ  reason: contains not printable characters */
    private bg f1337;

    /* renamed from: ｋ  reason: contains not printable characters */
    private dj f1338;

    /* renamed from: ﾇ  reason: contains not printable characters */
    private Context f1339;

    /* renamed from: ﾒ  reason: contains not printable characters */
    private az f1340;

    public cn(Context context, dj djVar, az azVar, de deVar, bg bgVar) {
        this.f1338 = djVar;
        this.f1340 = azVar;
        this.f1336 = deVar;
        this.f1337 = bgVar;
        this.f1339 = context.getApplicationContext();
    }

    /* renamed from: ﭖ  reason: contains not printable characters */
    private synchronized List<cp> m2206() {
        f1329 = (f1330 + 99) % 128;
        if (this.f1335 != null) {
            ArrayList arrayList = new ArrayList(this.f1335);
            f1329 = (f1330 + 35) % 128;
            return arrayList;
        }
        return new ArrayList();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0018, code lost:
        if (r3 != null) goto L_0x001a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:7:0x0011, code lost:
        if (r3 != null) goto L_0x001a;
     */
    /* renamed from: ﻐ  reason: contains not printable characters */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private synchronized void m2208(com.ironsource.adqualitysdk.sdk.i.dl r3) {
        /*
            r2 = this;
            monitor-enter(r2)
            int r0 = f1329     // Catch:{ all -> 0x0016 }
            int r0 = r0 + 19
            int r1 = r0 % 128
            f1330 = r1     // Catch:{ all -> 0x0016 }
            int r0 = r0 % 2
            if (r0 != 0) goto L_0x0018
            r0 = 49
            int r0 = r0 / 0
            if (r3 == 0) goto L_0x0022
            goto L_0x001a
        L_0x0014:
            r3 = move-exception
            throw r3     // Catch:{ all -> 0x0016 }
        L_0x0016:
            r3 = move-exception
            goto L_0x0024
        L_0x0018:
            if (r3 == 0) goto L_0x0022
        L_0x001a:
            int r1 = r1 + 93
            int r1 = r1 % 128
            f1329 = r1     // Catch:{ all -> 0x0016 }
            r2.f1334 = r3     // Catch:{ all -> 0x0016 }
        L_0x0022:
            monitor-exit(r2)
            return
        L_0x0024:
            monitor-exit(r2)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.cn.m2208(com.ironsource.adqualitysdk.sdk.i.dl):void");
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    public static /* synthetic */ List m2213(cn cnVar) {
        int i = f1329 + 23;
        int i2 = i % 128;
        f1330 = i2;
        int i3 = i % 2;
        List<cp> list = cnVar.f1335;
        if (i3 != 0) {
            f1329 = (i2 + 25) % 128;
            return list;
        }
        throw null;
    }

    /* renamed from: ﭴ  reason: contains not printable characters */
    public final Context m2214() {
        int i = (f1329 + 49) % 128;
        f1330 = i;
        Context context = this.f1339;
        f1329 = (i + 31) % 128;
        return context;
    }

    /* renamed from: ﭸ  reason: contains not printable characters */
    public final synchronized dl m2215() {
        dl dlVar;
        int i = f1329;
        dlVar = this.f1334;
        int i2 = i + 23;
        f1330 = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
        return dlVar;
    }

    /* renamed from: ﮉ  reason: contains not printable characters */
    public final synchronized boolean m2216() {
        boolean r0;
        f1330 = (f1329 + 9) % 128;
        r0 = this.f1337.m1010();
        f1329 = (f1330 + 89) % 128;
        return r0;
    }

    /* renamed from: ﮌ  reason: contains not printable characters */
    public final az m2217() {
        int i = f1329 + 49;
        int i2 = i % 128;
        f1330 = i2;
        if (i % 2 != 0) {
            az azVar = this.f1340;
            int i3 = i2 + Sdk$SDKError.Reason.TPAT_ERROR_VALUE;
            f1329 = i3 % 128;
            if (i3 % 2 != 0) {
                int i4 = 94 / 0;
            }
            return azVar;
        }
        throw null;
    }

    /* renamed from: ﮐ  reason: contains not printable characters */
    public final String m2218() {
        int i = f1329 + 43;
        f1330 = i % 128;
        if (i % 2 != 0) {
            return this.f1337.m1013();
        }
        this.f1337.m1013();
        throw null;
    }

    /* renamed from: ﱟ  reason: contains not printable characters */
    public final String m2219() {
        int i = f1330 + 91;
        f1329 = i % 128;
        if (i % 2 == 0) {
            return this.f1338.m2703();
        }
        this.f1338.m2703();
        throw null;
    }

    /* renamed from: ﱡ  reason: contains not printable characters */
    public final String m2220() {
        int i = f1329 + 95;
        f1330 = i % 128;
        if (i % 2 != 0) {
            return this.f1338.m2707();
        }
        this.f1338.m2707();
        throw null;
    }

    /* renamed from: ﺙ  reason: contains not printable characters */
    public final String m2221() {
        int i = f1329 + 79;
        f1330 = i % 128;
        if (i % 2 != 0) {
            String r0 = this.f1337.m1021();
            int i2 = f1329 + 7;
            f1330 = i2 % 128;
            if (i2 % 2 != 0) {
                return r0;
            }
            throw null;
        }
        this.f1337.m1021();
        throw null;
    }

    /* renamed from: ﻏ  reason: contains not printable characters */
    public final String m2222() {
        String r0 = m2218();
        if (TextUtils.isEmpty(r0)) {
            return null;
        }
        f1330 = (f1329 + 61) % 128;
        if (m2209("Ⴎ胓誶垓䴑씱陘奆", '7' - AndroidCharacter.getMirror('0')).intern().equals(r0)) {
            return null;
        }
        int i = f1329 + 101;
        f1330 = i % 128;
        if (i % 2 == 0) {
            if (m2209("ᦹ磏?⯛궺눯籓̡", 107 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1))).intern().equals(r0)) {
                return null;
            }
        } else if (m2209("ᦹ磏?⯛궺눯籓̡", 9 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1))).intern().equals(r0)) {
            return null;
        }
        return this.f1338.m2706(m2218());
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    public final String m2224() {
        String str;
        int i = f1329 + 101;
        f1330 = i % 128;
        if (i % 2 == 0) {
            str = this.f1338.m2704();
            int i2 = 57 / 0;
        } else {
            str = this.f1338.m2704();
        }
        int i3 = f1330 + 67;
        f1329 = i3 % 128;
        if (i3 % 2 == 0) {
            return str;
        }
        throw null;
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    public final void m2226() {
        int i = f1330 + 109;
        f1329 = i % 128;
        if (i % 2 == 0) {
            f1329 = (f1330 + 31) % 128;
            for (cp r1 : this.f1335) {
                r1.m2287();
            }
            s.m4070(new it() {
                /* renamed from: ﾒ  reason: contains not printable characters */
                public final void m2229() {
                    cn.m2213(cn.this).clear();
                }
            });
            return;
        }
        this.f1335.iterator();
        throw null;
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    public final void m2227() {
        int i = f1330 + 93;
        f1329 = i % 128;
        if (i % 2 == 0) {
            dl r0 = this.f1338.m2701();
            if (r0 != null) {
                m2211(r0);
                if (this.f1337.m1012()) {
                    jp.m3729(r0);
                }
            }
            this.f1338.m2702().m2772(m2209("⬖╾貮࠲쭚䧷饊ꊡ㝟⡦혆", 13 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1))).intern(), this.f1337);
            Iterator<String> it2 = this.f1338.m2700().keySet().iterator();
            f1329 = (f1330 + 93) % 128;
            while (it2.hasNext()) {
                int i2 = f1330 + Sdk$SDKError.Reason.TPAT_ERROR_VALUE;
                f1329 = i2 % 128;
                if (i2 % 2 == 0) {
                    dp dpVar = this.f1338.m2700().get(it2.next());
                    if (!dpVar.m2759()) {
                        m2207(new cp(this, this.f1336, this.f1337, m2212(dpVar), this.f1338.m2702()));
                    }
                } else {
                    this.f1338.m2700().get(it2.next()).m2759();
                    throw null;
                }
            }
            m2210(this.f1338, this.f1337);
            return;
        }
        this.f1338.m2701();
        throw null;
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    private hs m2212(dp dpVar) {
        int i = (f1329 + 95) % 128;
        f1330 = i;
        if (dpVar != null) {
            return new hs(dpVar, m2212(this.f1338.m2700().get(dpVar.m2756())));
        }
        int i2 = i + 83;
        f1329 = i2 % 128;
        if (i2 % 2 == 0) {
            return null;
        }
        throw null;
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    public final void m2225(String str, List<Object> list) {
        int i = f1330 + 97;
        f1329 = i % 128;
        if (i % 2 == 0) {
            Iterator<cp> it2 = m2206().iterator();
            f1330 = (f1329 + 3) % 128;
            while (it2.hasNext()) {
                int i2 = f1330 + 23;
                f1329 = i2 % 128;
                if (i2 % 2 == 0) {
                    it2.next().m2296(str, list);
                    f1330 = (f1329 + 95) % 128;
                } else {
                    it2.next().m2296(str, list);
                    throw null;
                }
            }
            return;
        }
        m2206().iterator();
        throw null;
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    public final String m2223() {
        int i = f1329 + 63;
        f1330 = i % 128;
        if (i % 2 != 0) {
            String r0 = this.f1338.m2705();
            int i2 = f1330 + 111;
            f1329 = i2 % 128;
            if (i2 % 2 == 0) {
                return r0;
            }
            throw null;
        }
        this.f1338.m2705();
        throw null;
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    private void m2207(cp cpVar) {
        f1329 = (f1330 + 39) % 128;
        this.f1335.add(cpVar);
        int i = f1329 + 93;
        f1330 = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    public final String m2228() {
        f1329 = (f1330 + 11) % 128;
        String r0 = this.f1338.m2708();
        f1330 = (f1329 + Sdk$SDKError.Reason.INVALID_RI_ENDPOINT_VALUE) % 128;
        return r0;
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    private void m2211(dl dlVar) {
        f1330 = (f1329 + 59) % 128;
        m2208(dlVar);
        f1329 = (f1330 + 45) % 128;
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    private synchronized void m2210(dj djVar, bg bgVar) {
        try {
            int i = f1330 + 89;
            f1329 = i % 128;
            if (i % 2 != 0) {
                bgVar.m1010();
                throw null;
            } else if (bgVar.m1010()) {
                Iterator<cp> it2 = m2206().iterator();
                while (it2.hasNext()) {
                    int i2 = f1330 + 51;
                    f1329 = i2 % 128;
                    if (i2 % 2 != 0) {
                        cp next = it2.next();
                        djVar.m2702().m2776().m2772(next.m2301().m3263(), next);
                        int i3 = 79 / 0;
                    } else {
                        cp next2 = it2.next();
                        djVar.m2702().m2776().m2772(next2.m2301().m3263(), next2);
                    }
                    f1330 = (f1329 + 15) % 128;
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v1, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v5, resolved type: char[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v6, resolved type: java.lang.String} */
    /* JADX WARNING: Failed to insert additional move for type inference */
    /* JADX WARNING: Multi-variable type inference failed */
    /* renamed from: ﻛ  reason: contains not printable characters */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static java.lang.String m2209(java.lang.String r12, int r13) {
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
            char r11 = f1332     // Catch:{ all -> 0x005b }
            int r10 = r10 + r11
            r9 = r9 ^ r10
            int r10 = r8 >>> 5
            char r11 = f1328     // Catch:{ all -> 0x005b }
            int r10 = r10 + r11
            r9 = r9 ^ r10
            int r7 = r7 - r9
            char r7 = (char) r7     // Catch:{ all -> 0x005b }
            r3[r5] = r7     // Catch:{ all -> 0x005b }
            int r9 = r7 + r4
            int r10 = r7 << 4
            char r11 = f1333     // Catch:{ all -> 0x005b }
            int r10 = r10 + r11
            r9 = r9 ^ r10
            int r7 = r7 >>> 5
            char r10 = f1331     // Catch:{ all -> 0x005b }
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
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.cn.m2209(java.lang.String, int):java.lang.String");
    }
}
