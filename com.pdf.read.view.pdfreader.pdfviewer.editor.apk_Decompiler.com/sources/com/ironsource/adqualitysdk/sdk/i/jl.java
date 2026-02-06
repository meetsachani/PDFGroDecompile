package com.ironsource.adqualitysdk.sdk.i;

import android.app.Activity;
import android.os.Handler;
import android.os.Looper;
import com.ironsource.adqualitysdk.sdk.i.kc;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

public final class jl {

    /* renamed from: ﻛ  reason: contains not printable characters */
    private static jl f2741;

    /* renamed from: ﻐ  reason: contains not printable characters */
    private Map<String, b> f2742;
    /* access modifiers changed from: private */

    /* renamed from: ｋ  reason: contains not printable characters */
    public Map<String, b> f2743 = new HashMap();

    /* renamed from: ﾒ  reason: contains not printable characters */
    private Handler f2744 = new Handler(Looper.getMainLooper());

    public enum b {
        f2753,
        f2756,
        f2755;
        

        /* renamed from: ﮐ  reason: contains not printable characters */
        private static int f2748 = 0;

        /* renamed from: ﱡ  reason: contains not printable characters */
        private static char f2749 = '\u0000';

        /* renamed from: ﺙ  reason: contains not printable characters */
        private static int f2750 = 1;

        /* renamed from: ﻏ  reason: contains not printable characters */
        private static int f2751;

        /* renamed from: ﻐ  reason: contains not printable characters */
        private static long f2752;

        static {
            int i = f2748 + 111;
            f2750 = i % 128;
            if (i % 2 == 0) {
                int i2 = 87 / 0;
            }
        }

        /* JADX WARNING: Code restructure failed: missing block: B:15:0x0067, code lost:
            if ((r8 % 2) == 0) goto L_0x0069;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:18:0x008e, code lost:
            if (r8.equals(m3714(1737404966 - (android.os.Process.myPid() >> 22), (char) ((android.view.ViewConfiguration.getFadingEdgeLength() >> 16) + 21012), "⛳躲ᑧꝒ", "㦑ዣ暗", "\u0000\u0000\u0000\u0000").intern()) != false) goto L_0x0069;
         */
        /* JADX WARNING: Removed duplicated region for block: B:24:0x00b9  */
        /* JADX WARNING: Removed duplicated region for block: B:30:0x00c4  */
        /* renamed from: ﻐ  reason: contains not printable characters */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public static com.ironsource.adqualitysdk.sdk.i.jl.b m3713(java.lang.String r8) {
            /*
                int r0 = f2748
                int r0 = r0 + 61
                int r1 = r0 % 128
                f2750 = r1
                r1 = 2
                int r0 = r0 % r1
                r2 = 0
                if (r0 != 0) goto L_0x0016
                boolean r0 = android.text.TextUtils.isEmpty(r8)
                r3 = 6
                int r3 = r3 / r2
                if (r0 != 0) goto L_0x00cf
                goto L_0x001c
            L_0x0016:
                boolean r0 = android.text.TextUtils.isEmpty(r8)
                if (r0 != 0) goto L_0x00cf
            L_0x001c:
                int r0 = f2748
                int r0 = r0 + 89
                int r0 = r0 % 128
                f2750 = r0
                int r0 = r8.hashCode()
                r3 = 3642(0xe3a, float:5.104E-42)
                r4 = 1
                java.lang.String r5 = "\u0000\u0000\u0000\u0000"
                if (r0 == r3) goto L_0x0091
                r3 = 96921(0x17a99, float:1.35815E-40)
                if (r0 == r3) goto L_0x006b
                r3 = 109261(0x1aacd, float:1.53107E-40)
                if (r0 == r3) goto L_0x003b
                goto L_0x00b6
            L_0x003b:
                java.lang.String r0 = ""
                int r0 = android.text.TextUtils.getOffsetBefore(r0, r2)
                r3 = 705611823(0x2a0ec82f, float:1.2681586E-13)
                int r3 = r3 - r0
                int r0 = android.view.View.MeasureSpec.makeMeasureSpec(r2, r2)
                int r0 = r0 + 22770
                char r0 = (char) r0
                java.lang.String r6 = "⾒່㭘"
                java.lang.String r7 = "ᷳ우"
                java.lang.String r0 = m3714(r3, r0, r6, r7, r5)
                java.lang.String r0 = r0.intern()
                boolean r8 = r8.equals(r0)
                if (r8 == 0) goto L_0x00b6
                int r8 = f2748
                int r8 = r8 + 101
                int r0 = r8 % 128
                f2750 = r0
                int r8 = r8 % r1
                if (r8 != 0) goto L_0x00b7
            L_0x0069:
                r2 = r4
                goto L_0x00b7
            L_0x006b:
                int r0 = android.os.Process.myPid()
                int r0 = r0 >> 22
                r2 = 1737404966(0x678eb226, float:1.3477246E24)
                int r2 = r2 - r0
                int r0 = android.view.ViewConfiguration.getFadingEdgeLength()
                int r0 = r0 >> 16
                int r0 = r0 + 21012
                char r0 = (char) r0
                java.lang.String r3 = "⛳躲ᑧꝒ"
                java.lang.String r6 = "㦑ዣ暗"
                java.lang.String r0 = m3714(r2, r0, r3, r6, r5)
                java.lang.String r0 = r0.intern()
                boolean r8 = r8.equals(r0)
                if (r8 == 0) goto L_0x00b6
                goto L_0x0069
            L_0x0091:
                int r0 = android.view.ViewConfiguration.getEdgeSlop()
                int r0 = r0 >> 16
                int r2 = android.view.ViewConfiguration.getKeyRepeatTimeout()
                int r2 = r2 >> 16
                r3 = 50547(0xc573, float:7.0831E-41)
                int r3 = r3 - r2
                char r2 = (char) r3
                java.lang.String r3 = "⥏턘獇Ⓟ"
                java.lang.String r6 = "ﳟ૷"
                java.lang.String r0 = m3714(r0, r2, r3, r6, r5)
                java.lang.String r0 = r0.intern()
                boolean r8 = r8.equals(r0)
                if (r8 == 0) goto L_0x00b6
                r2 = r1
                goto L_0x00b7
            L_0x00b6:
                r2 = -1
            L_0x00b7:
                if (r2 == 0) goto L_0x00c4
                if (r2 == r4) goto L_0x00c1
                if (r2 == r1) goto L_0x00be
                goto L_0x00cf
            L_0x00be:
                com.ironsource.adqualitysdk.sdk.i.jl$b r8 = f2755
                return r8
            L_0x00c1:
                com.ironsource.adqualitysdk.sdk.i.jl$b r8 = f2756
                return r8
            L_0x00c4:
                com.ironsource.adqualitysdk.sdk.i.jl$b r8 = f2753
                int r0 = f2750
                int r0 = r0 + 77
                int r0 = r0 % 128
                f2748 = r0
                return r8
            L_0x00cf:
                r8 = 0
                return r8
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.jl.b.m3713(java.lang.String):com.ironsource.adqualitysdk.sdk.i.jl$b");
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
        /* renamed from: ﻛ  reason: contains not printable characters */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        private static java.lang.String m3714(int r7, char r8, java.lang.String r9, java.lang.String r10, java.lang.String r11) {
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
                long r5 = f2752     // Catch:{ all -> 0x007c }
                long r3 = r3 ^ r5
                int r1 = f2751     // Catch:{ all -> 0x007c }
                long r5 = (long) r1     // Catch:{ all -> 0x007c }
                long r3 = r3 ^ r5
                char r1 = f2749     // Catch:{ all -> 0x007c }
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
            throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.jl.b.m3714(int, char, java.lang.String, java.lang.String, java.lang.String):java.lang.String");
        }

        /* renamed from: ﾒ  reason: contains not printable characters */
        public static void m3715() {
            f2752 = 0;
            f2751 = -539447659;
            f2749 = 0;
        }
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    private synchronized Map<String, b> m3706() {
        try {
            if (this.f2742 == null) {
                this.f2742 = new HashMap();
                JSONObject r0 = as.m541().m551();
                if (r0 != null) {
                    this.f2742 = kc.m3868(r0, new kc.c<b>() {
                        /* renamed from: ﻛ  reason: contains not printable characters */
                        public final /* synthetic */ Object m3712(JSONObject jSONObject, String str) {
                            return b.m3713(jSONObject.optString(str));
                        }
                    });
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f2742;
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    public static synchronized jl m3707() {
        jl jlVar;
        synchronized (jl.class) {
            try {
                if (f2741 == null) {
                    f2741 = new jl();
                }
                jlVar = f2741;
            } catch (Throwable th) {
                throw th;
            }
        }
        return jlVar;
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    public final synchronized boolean m3708(Activity activity) {
        return b.f2756 == m3703(activity);
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    private synchronized b m3703(Activity activity) {
        if (activity != null) {
            String name = activity.getClass().getName();
            if (m3705().containsKey(name)) {
                return m3705().get(name);
            } else if (m3706().containsKey(name)) {
                return m3706().get(name);
            }
        }
        return b.m3713(as.m541().m548());
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    private synchronized Map<String, b> m3705() {
        return new HashMap(this.f2743);
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    public final synchronized void m3709(final String str, final b bVar) {
        this.f2744.post(new it() {
            /* renamed from: ﾒ  reason: contains not printable characters */
            public final void m3711() {
                synchronized (jl.this) {
                    jl.this.f2743.put(str, bVar);
                }
            }
        });
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    public final synchronized boolean m3710(Activity activity) {
        return b.f2755 == m3703(activity);
    }
}
