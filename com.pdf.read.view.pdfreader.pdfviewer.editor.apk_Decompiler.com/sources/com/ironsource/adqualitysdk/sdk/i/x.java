package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.Color;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import org.json.JSONException;
import org.json.JSONObject;

public abstract class x<K, T> implements p<K, T> {

    /* renamed from: ﮐ  reason: contains not printable characters */
    private static int f3074 = 1;

    /* renamed from: ﱟ  reason: contains not printable characters */
    private static char f3075 = 65462;

    /* renamed from: ﱡ  reason: contains not printable characters */
    private static char f3076 = 53951;

    /* renamed from: ﺙ  reason: contains not printable characters */
    private static int f3077;

    /* renamed from: ﻐ  reason: contains not printable characters */
    private static char f3078 = 22242;

    /* renamed from: ﻛ  reason: contains not printable characters */
    private static int[] f3079 = {1821354989, 977792672, 161182965, -1197872108, 1119705411, -1907422789, -834813515, -81941397, -20049129, 585569748, 1201322586, -1317719078, -1235753251, -1242666424, -2063751310, -226774, -180009001, -804157015};

    /* renamed from: ｋ  reason: contains not printable characters */
    private static char f3080 = 29621;

    /* renamed from: ﾇ  reason: contains not printable characters */
    private p<K, T> f3081;

    /* renamed from: ﾒ  reason: contains not printable characters */
    private p<K, T> f3082 = new p<K, T>() {
        /* renamed from: ﻐ  reason: contains not printable characters */
        public final void m4224(JSONObject jSONObject, K k, T t) {
        }

        /* renamed from: ﻛ  reason: contains not printable characters */
        public final void m4225(JSONObject jSONObject, K k, T t) {
        }

        /* renamed from: ｋ  reason: contains not printable characters */
        public final void m4226(JSONObject jSONObject, K k, T t) {
        }

        /* renamed from: ﾇ  reason: contains not printable characters */
        public final void m4228(JSONObject jSONObject, K k, T t) {
        }

        /* renamed from: ﾒ  reason: contains not printable characters */
        public final void m4230(JSONObject jSONObject, K k, T t) {
        }

        /* renamed from: ｋ  reason: contains not printable characters */
        public final void m4227(JSONObject jSONObject, K k, Object obj, T t) {
        }

        /* renamed from: ﾇ  reason: contains not printable characters */
        public final void m4229(JSONObject jSONObject, K k, Object obj, T t) {
        }

        /* renamed from: ﾒ  reason: contains not printable characters */
        public final void m4231(JSONObject jSONObject, K k, Object obj, T t) {
        }
    };

    /* renamed from: ﻐ  reason: contains not printable characters */
    private p<K, T> m4209() {
        int i = f3074;
        int i2 = i + 1;
        f3077 = i2 % 128;
        if (i2 % 2 == 0) {
            p<K, T> pVar = this.f3081;
            if (pVar != null) {
                return pVar;
            }
            p<K, T> pVar2 = this.f3082;
            f3077 = (i + 65) % 128;
            return pVar2;
        }
        throw null;
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    public final void m4215(JSONObject jSONObject, K k, T t) {
        f3077 = (f3074 + 29) % 128;
        JSONObject r3 = m4213(jSONObject, t);
        m4210(m4212("王캃Э쐂ラ㘗咍낗?な", ((Process.getThreadPriority(0) + 20) >> 6) + 9).intern(), r3);
        m4209().m3975(r3, k, t);
        f3077 = (f3074 + 43) % 128;
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    public abstract String m4216(T t);

    /* renamed from: ｋ  reason: contains not printable characters */
    public void m4217(JSONObject jSONObject, K k, T t) {
        f3074 = (f3077 + 117) % 128;
        JSONObject r3 = m4213(jSONObject, t);
        m4210(m4211(new int[]{-355690244, 575201560, -1422199200, -54633889, -1326012990, -1938158944, 35782360, 123677469}, 13 - TextUtils.indexOf("", "")).intern(), r3);
        m4209().m3976(r3, k, t);
        f3077 = (f3074 + 31) % 128;
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    public final void m4219(p<K, T> pVar) {
        int i = (f3074 + 39) % 128;
        f3077 = i;
        this.f3081 = pVar;
        int i2 = i + 67;
        f3074 = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 30 / 0;
        }
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    public final void m4223(JSONObject jSONObject, K k, Object obj, T t) {
        JSONObject r6;
        String r0;
        int i = f3077 + 25;
        f3074 = i % 128;
        if (i % 2 == 0) {
            r6 = m4213(jSONObject, t);
            r0 = m4211(new int[]{795643482, 1828768691, -143041691, -1041858202, -957566315, 1074401623}, 7 / (SystemClock.elapsedRealtime() > 1 ? 1 : (SystemClock.elapsedRealtime() == 1 ? 0 : -1)));
        } else {
            r6 = m4213(jSONObject, t);
            r0 = m4211(new int[]{795643482, 1828768691, -143041691, -1041858202, -957566315, 1074401623}, (SystemClock.elapsedRealtime() > 0 ? 1 : (SystemClock.elapsedRealtime() == 0 ? 0 : -1)) + 10);
        }
        m4210(r0.intern(), r6);
        m4209().m3981(r6, k, obj, t);
        f3074 = (f3077 + 45) % 128;
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    public final void m4221(JSONObject jSONObject, K k, Object obj, T t) {
        f3077 = (f3074 + 93) % 128;
        JSONObject r3 = m4213(jSONObject, t);
        m4210(m4211(new int[]{-1812336080, -1653031124, -160148310, 1722438500, 703877969, 370300871}, 10 - (ViewConfiguration.getEdgeSlop() >> 16)).intern(), r3);
        m4209().m3979(r3, k, obj, t);
        int i = f3077 + 55;
        f3074 = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    public void m4214(JSONObject jSONObject, K k, T t) {
        JSONObject r4;
        String r0;
        int i = f3077 + 43;
        f3074 = i % 128;
        if (i % 2 == 0) {
            r4 = m4213(jSONObject, t);
            r0 = m4211(new int[]{-355690244, 575201560, -1422199200, -54633889, -1326012990, -1938158944, -306656774, 1912328032, -243173556, 114591898}, Drawable.resolveOpacity(1, 0) + 20);
        } else {
            r4 = m4213(jSONObject, t);
            r0 = m4211(new int[]{-355690244, 575201560, -1422199200, -54633889, -1326012990, -1938158944, -306656774, 1912328032, -243173556, 114591898}, 19 - Drawable.resolveOpacity(0, 0));
        }
        m4210(r0.intern(), r4);
        m4209().m3974(r4, k, t);
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    public final void m4218(JSONObject jSONObject, K k, Object obj, T t) {
        f3077 = (f3074 + 21) % 128;
        JSONObject r3 = m4213(jSONObject, t);
        m4210(m4212("王캃Э쐂ĺ隰튼浦듨ꗏ㺶碜皔躐刲?쳾繓", (KeyEvent.getMaxKeyCode() >> 16) + 19).intern(), r3);
        m4209().m3977(r3, k, obj, t);
        int i = f3074 + 81;
        f3077 = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    public final void m4220(JSONObject jSONObject, K k, T t) {
        JSONObject r5;
        int indexOf;
        int i = f3074 + Sdk$SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE;
        f3077 = i % 128;
        if (i % 2 != 0) {
            r5 = m4213(jSONObject, t);
            indexOf = 5 << TextUtils.indexOf("", 'C', 0);
        } else {
            r5 = m4213(jSONObject, t);
            indexOf = TextUtils.indexOf("", '0', 0) + 14;
        }
        m4210(m4212("Ꝅ览Ǆ輻㦑?跟ᰋჵ⋫툇ꏲ쳾繓", indexOf).intern(), r5);
        m4209().m3978(r5, k, t);
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    public final void m4222(JSONObject jSONObject, K k, T t) {
        JSONObject r3;
        int mode;
        int i = f3074 + 119;
        f3077 = i % 128;
        if (i % 2 != 0) {
            r3 = m4213(jSONObject, t);
            mode = View.MeasureSpec.getMode(1) * 119;
        } else {
            r3 = m4213(jSONObject, t);
            mode = 14 - View.MeasureSpec.getMode(0);
        }
        m4210(m4212("穪陿눦螔犠篼ツ輢嬪榢匳", mode).intern(), r3);
        m4209().m3980(r3, k, t);
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    private static String m4211(int[] iArr, int i) {
        String str;
        synchronized (d.f1608) {
            try {
                char[] cArr = new char[4];
                char[] cArr2 = new char[(iArr.length << 1)];
                int[] iArr2 = (int[]) f3079.clone();
                d.f1606 = 0;
                while (true) {
                    int i2 = d.f1606;
                    if (i2 < iArr.length) {
                        int i3 = iArr[i2];
                        char c = (char) (i3 >> 16);
                        cArr[0] = c;
                        char c2 = (char) i3;
                        cArr[1] = c2;
                        char c3 = (char) (iArr[i2 + 1] >> 16);
                        cArr[2] = c3;
                        char c4 = (char) iArr[i2 + 1];
                        cArr[3] = c4;
                        d.f1609 = (c << 16) + c2;
                        d.f1607 = (c3 << 16) + c4;
                        d.m2565(iArr2);
                        for (int i4 = 0; i4 < 16; i4++) {
                            int i5 = d.f1609 ^ iArr2[i4];
                            d.f1609 = i5;
                            int r7 = d.m2564(i5) ^ d.f1607;
                            int i6 = d.f1609;
                            d.f1609 = r7;
                            d.f1607 = i6;
                        }
                        int i7 = d.f1609;
                        int i8 = d.f1607;
                        d.f1609 = i8;
                        d.f1607 = i7;
                        int i9 = i7 ^ iArr2[16];
                        d.f1607 = i9;
                        int i10 = i8 ^ iArr2[17];
                        d.f1609 = i10;
                        cArr[0] = (char) (i10 >>> 16);
                        cArr[1] = (char) i10;
                        cArr[2] = (char) (i9 >>> 16);
                        cArr[3] = (char) i9;
                        d.m2565(iArr2);
                        int i11 = d.f1606;
                        cArr2[i11 << 1] = cArr[0];
                        cArr2[(i11 << 1) + 1] = cArr[1];
                        cArr2[(i11 << 1) + 2] = cArr[2];
                        cArr2[(i11 << 1) + 3] = cArr[3];
                        d.f1606 = i11 + 2;
                    } else {
                        str = new String(cArr2, 0, i);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return str;
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    private void m4210(String str, JSONObject jSONObject) {
        String intern = m4212("王캃᭱ᙸ?퉧庱莡战㉀皔躐怷Ⴔ", (ViewConfiguration.getLongPressTimeout() >> 16) + 14).intern();
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getName());
        sb.append(m4212("胈䥗ꁨ", KeyEvent.normalizeMetaState(0) + 3).intern());
        sb.append(str);
        n.m3967(intern, sb.toString(), jSONObject);
        f3077 = (f3074 + 35) % 128;
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    private JSONObject m4213(JSONObject jSONObject, T t) {
        try {
            if (!jSONObject.has(ik.f2491)) {
                jSONObject.put(ik.f2491, m4216(t));
            }
            if (!jSONObject.has(ik.f2487)) {
                jSONObject.put(ik.f2487, ju.m3768());
            }
            f3074 = (f3077 + 91) % 128;
        } catch (JSONException e) {
            n.m3958(m4212("王캃᭱ᙸ?퉧庱莡战㉀皔躐怷Ⴔ", 14 - Color.green(0)).intern(), m4212("?悆皔躐毆マ늕ԝⷛ?曎龈락跟ᰋჵ⋫툇ꏲϣ䠦栨᜿䖁", 25 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1))).intern(), e);
        }
        int i = f3074 + 107;
        f3077 = i % 128;
        if (i % 2 != 0) {
            int i2 = 37 / 0;
        }
        return jSONObject;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v1, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v5, resolved type: char[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v6, resolved type: java.lang.String} */
    /* JADX WARNING: Failed to insert additional move for type inference */
    /* JADX WARNING: Multi-variable type inference failed */
    /* renamed from: ﾒ  reason: contains not printable characters */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static java.lang.String m4212(java.lang.String r12, int r13) {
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
            char r11 = f3075     // Catch:{ all -> 0x005b }
            int r10 = r10 + r11
            r9 = r9 ^ r10
            int r10 = r8 >>> 5
            char r11 = f3076     // Catch:{ all -> 0x005b }
            int r10 = r10 + r11
            r9 = r9 ^ r10
            int r7 = r7 - r9
            char r7 = (char) r7     // Catch:{ all -> 0x005b }
            r3[r5] = r7     // Catch:{ all -> 0x005b }
            int r9 = r7 + r4
            int r10 = r7 << 4
            char r11 = f3080     // Catch:{ all -> 0x005b }
            int r10 = r10 + r11
            r9 = r9 ^ r10
            int r7 = r7 >>> 5
            char r10 = f3078     // Catch:{ all -> 0x005b }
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
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.x.m4212(java.lang.String, int):java.lang.String");
    }
}
