package com.ironsource.adqualitysdk.sdk.i;

import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.bytedance.sdk.openadsdk.TTAdSdk;
import com.bytedance.sdk.openadsdk.api.init.PAGSdk;
import com.vungle.ads.internal.protos.Sdk$SDKError;

public abstract class ge extends gi {

    /* renamed from: ﻐ  reason: contains not printable characters */
    private static int f2097 = 1;

    /* renamed from: ﻛ  reason: contains not printable characters */
    private static int f2098 = 0;

    /* renamed from: ﾇ  reason: contains not printable characters */
    private static int f2099 = 77;

    public static class a extends ge {

        /* renamed from: ﮐ  reason: contains not printable characters */
        private static int f2100 = 1;

        /* renamed from: ﻐ  reason: contains not printable characters */
        private static char[] f2101 = {193, 205, 203, 140, 192, 215, 210, 195, 194, 191, 204, 209, 201, 206, 178, 159, 177};

        /* renamed from: ﻛ  reason: contains not printable characters */
        private static boolean f2102 = true;

        /* renamed from: ｋ  reason: contains not printable characters */
        private static int f2103 = 94;

        /* renamed from: ﾇ  reason: contains not printable characters */
        private static boolean f2104 = true;

        /* renamed from: ﾒ  reason: contains not printable characters */
        private static int f2105;

        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v1, resolved type: java.lang.String} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v1, resolved type: java.lang.String} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v9, resolved type: char[]} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v8, resolved type: byte[]} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v10, resolved type: java.lang.String} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v11, resolved type: java.lang.String} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v9, resolved type: java.lang.String} */
        /* JADX WARNING: Failed to insert additional move for type inference */
        /* JADX WARNING: Multi-variable type inference failed */
        /* renamed from: ﻛ  reason: contains not printable characters */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        private static java.lang.String m3038(java.lang.String r5, int[] r6, int r7, java.lang.String r8) {
            /*
                if (r8 == 0) goto L_0x0008
                java.lang.String r0 = "ISO-8859-1"
                byte[] r8 = r8.getBytes(r0)
            L_0x0008:
                byte[] r8 = (byte[]) r8
                if (r5 == 0) goto L_0x0010
                char[] r5 = r5.toCharArray()
            L_0x0010:
                char[] r5 = (char[]) r5
                java.lang.Object r0 = com.ironsource.adqualitysdk.sdk.i.o.f2899
                monitor-enter(r0)
                char[] r1 = f2101     // Catch:{ all -> 0x0042 }
                int r2 = f2103     // Catch:{ all -> 0x0042 }
                boolean r3 = f2102     // Catch:{ all -> 0x0042 }
                r4 = 0
                if (r3 == 0) goto L_0x004b
                int r5 = r8.length     // Catch:{ all -> 0x0042 }
                com.ironsource.adqualitysdk.sdk.i.o.f2900 = r5     // Catch:{ all -> 0x0042 }
                char[] r5 = new char[r5]     // Catch:{ all -> 0x0042 }
                com.ironsource.adqualitysdk.sdk.i.o.f2901 = r4     // Catch:{ all -> 0x0042 }
            L_0x0025:
                int r6 = com.ironsource.adqualitysdk.sdk.i.o.f2901     // Catch:{ all -> 0x0042 }
                int r3 = com.ironsource.adqualitysdk.sdk.i.o.f2900     // Catch:{ all -> 0x0042 }
                if (r6 >= r3) goto L_0x0044
                int r6 = com.ironsource.adqualitysdk.sdk.i.o.f2901     // Catch:{ all -> 0x0042 }
                int r3 = com.ironsource.adqualitysdk.sdk.i.o.f2900     // Catch:{ all -> 0x0042 }
                int r3 = r3 + -1
                int r4 = com.ironsource.adqualitysdk.sdk.i.o.f2901     // Catch:{ all -> 0x0042 }
                int r3 = r3 - r4
                byte r3 = r8[r3]     // Catch:{ all -> 0x0042 }
                int r3 = r3 + r7
                char r3 = r1[r3]     // Catch:{ all -> 0x0042 }
                int r3 = r3 - r2
                char r3 = (char) r3     // Catch:{ all -> 0x0042 }
                r5[r6] = r3     // Catch:{ all -> 0x0042 }
                int r4 = r4 + 1
                com.ironsource.adqualitysdk.sdk.i.o.f2901 = r4     // Catch:{ all -> 0x0042 }
                goto L_0x0025
            L_0x0042:
                r5 = move-exception
                goto L_0x00a5
            L_0x0044:
                java.lang.String r6 = new java.lang.String     // Catch:{ all -> 0x0042 }
                r6.<init>(r5)     // Catch:{ all -> 0x0042 }
                monitor-exit(r0)     // Catch:{ all -> 0x0042 }
                return r6
            L_0x004b:
                boolean r8 = f2104     // Catch:{ all -> 0x0042 }
                if (r8 == 0) goto L_0x007a
                int r6 = r5.length     // Catch:{ all -> 0x0042 }
                com.ironsource.adqualitysdk.sdk.i.o.f2900 = r6     // Catch:{ all -> 0x0042 }
                char[] r6 = new char[r6]     // Catch:{ all -> 0x0042 }
                com.ironsource.adqualitysdk.sdk.i.o.f2901 = r4     // Catch:{ all -> 0x0042 }
            L_0x0056:
                int r8 = com.ironsource.adqualitysdk.sdk.i.o.f2901     // Catch:{ all -> 0x0042 }
                int r3 = com.ironsource.adqualitysdk.sdk.i.o.f2900     // Catch:{ all -> 0x0042 }
                if (r8 >= r3) goto L_0x0073
                int r8 = com.ironsource.adqualitysdk.sdk.i.o.f2901     // Catch:{ all -> 0x0042 }
                int r3 = com.ironsource.adqualitysdk.sdk.i.o.f2900     // Catch:{ all -> 0x0042 }
                int r3 = r3 + -1
                int r4 = com.ironsource.adqualitysdk.sdk.i.o.f2901     // Catch:{ all -> 0x0042 }
                int r3 = r3 - r4
                char r3 = r5[r3]     // Catch:{ all -> 0x0042 }
                int r3 = r3 - r7
                char r3 = r1[r3]     // Catch:{ all -> 0x0042 }
                int r3 = r3 - r2
                char r3 = (char) r3     // Catch:{ all -> 0x0042 }
                r6[r8] = r3     // Catch:{ all -> 0x0042 }
                int r4 = r4 + 1
                com.ironsource.adqualitysdk.sdk.i.o.f2901 = r4     // Catch:{ all -> 0x0042 }
                goto L_0x0056
            L_0x0073:
                java.lang.String r5 = new java.lang.String     // Catch:{ all -> 0x0042 }
                r5.<init>(r6)     // Catch:{ all -> 0x0042 }
                monitor-exit(r0)     // Catch:{ all -> 0x0042 }
                return r5
            L_0x007a:
                int r5 = r6.length     // Catch:{ all -> 0x0042 }
                com.ironsource.adqualitysdk.sdk.i.o.f2900 = r5     // Catch:{ all -> 0x0042 }
                char[] r5 = new char[r5]     // Catch:{ all -> 0x0042 }
                com.ironsource.adqualitysdk.sdk.i.o.f2901 = r4     // Catch:{ all -> 0x0042 }
            L_0x0081:
                int r8 = com.ironsource.adqualitysdk.sdk.i.o.f2901     // Catch:{ all -> 0x0042 }
                int r3 = com.ironsource.adqualitysdk.sdk.i.o.f2900     // Catch:{ all -> 0x0042 }
                if (r8 >= r3) goto L_0x009e
                int r8 = com.ironsource.adqualitysdk.sdk.i.o.f2901     // Catch:{ all -> 0x0042 }
                int r3 = com.ironsource.adqualitysdk.sdk.i.o.f2900     // Catch:{ all -> 0x0042 }
                int r3 = r3 + -1
                int r4 = com.ironsource.adqualitysdk.sdk.i.o.f2901     // Catch:{ all -> 0x0042 }
                int r3 = r3 - r4
                r3 = r6[r3]     // Catch:{ all -> 0x0042 }
                int r3 = r3 - r7
                char r3 = r1[r3]     // Catch:{ all -> 0x0042 }
                int r3 = r3 - r2
                char r3 = (char) r3     // Catch:{ all -> 0x0042 }
                r5[r8] = r3     // Catch:{ all -> 0x0042 }
                int r4 = r4 + 1
                com.ironsource.adqualitysdk.sdk.i.o.f2901 = r4     // Catch:{ all -> 0x0042 }
                goto L_0x0081
            L_0x009e:
                java.lang.String r6 = new java.lang.String     // Catch:{ all -> 0x0042 }
                r6.<init>(r5)     // Catch:{ all -> 0x0042 }
                monitor-exit(r0)     // Catch:{ all -> 0x0042 }
                return r6
            L_0x00a5:
                monitor-exit(r0)
                throw r5
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.ge.a.m3038(java.lang.String, int[], int, java.lang.String):java.lang.String");
        }

        /* renamed from: ﻐ  reason: contains not printable characters */
        public final String m3039() {
            f2105 = (f2100 + 87) % 128;
            String intern = m3038((String) null, (int[]) null, 126 - MotionEvent.axisFromString(""), "").intern();
            f2100 = (f2105 + 65) % 128;
            return intern;
        }

        /* renamed from: ｋ  reason: contains not printable characters */
        public final Class m3040() {
            int i = f2100 + Sdk$SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE;
            f2105 = i % 128;
            if (i % 2 == 0) {
                return TTAdSdk.class;
            }
            Class<TTAdSdk> cls = TTAdSdk.class;
            throw null;
        }
    }

    public static class c extends ge {

        /* renamed from: ﻐ  reason: contains not printable characters */
        private static long f2106 = 4192567426532481436L;

        /* renamed from: ｋ  reason: contains not printable characters */
        private static int f2107 = 0;

        /* renamed from: ﾇ  reason: contains not printable characters */
        private static int f2108 = 1;

        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v1, resolved type: java.lang.String} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v5, resolved type: char[]} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v6, resolved type: java.lang.String} */
        /* JADX WARNING: Failed to insert additional move for type inference */
        /* JADX WARNING: Multi-variable type inference failed */
        /* renamed from: ﻛ  reason: contains not printable characters */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        private static java.lang.String m3041(java.lang.String r9, int r10) {
            /*
                if (r9 == 0) goto L_0x0006
                char[] r9 = r9.toCharArray()
            L_0x0006:
                char[] r9 = (char[]) r9
                java.lang.Object r0 = com.ironsource.adqualitysdk.sdk.i.f.f1977
                monitor-enter(r0)
                long r1 = f2106     // Catch:{ all -> 0x0034 }
                char[] r9 = com.ironsource.adqualitysdk.sdk.i.f.m2954(r1, r9, r10)     // Catch:{ all -> 0x0034 }
                r10 = 4
                com.ironsource.adqualitysdk.sdk.i.f.f1976 = r10     // Catch:{ all -> 0x0034 }
            L_0x0014:
                int r1 = com.ironsource.adqualitysdk.sdk.i.f.f1976     // Catch:{ all -> 0x0034 }
                int r2 = r9.length     // Catch:{ all -> 0x0034 }
                if (r1 >= r2) goto L_0x0036
                int r2 = r1 + -4
                com.ironsource.adqualitysdk.sdk.i.f.f1975 = r2     // Catch:{ all -> 0x0034 }
                char r3 = r9[r1]     // Catch:{ all -> 0x0034 }
                int r4 = r1 % 4
                char r4 = r9[r4]     // Catch:{ all -> 0x0034 }
                r3 = r3 ^ r4
                long r3 = (long) r3     // Catch:{ all -> 0x0034 }
                long r5 = (long) r2     // Catch:{ all -> 0x0034 }
                long r7 = f2106     // Catch:{ all -> 0x0034 }
                long r5 = r5 * r7
                long r2 = r3 ^ r5
                int r2 = (int) r2     // Catch:{ all -> 0x0034 }
                char r2 = (char) r2     // Catch:{ all -> 0x0034 }
                r9[r1] = r2     // Catch:{ all -> 0x0034 }
                int r1 = r1 + 1
                com.ironsource.adqualitysdk.sdk.i.f.f1976 = r1     // Catch:{ all -> 0x0034 }
                goto L_0x0014
            L_0x0034:
                r9 = move-exception
                goto L_0x003f
            L_0x0036:
                java.lang.String r1 = new java.lang.String     // Catch:{ all -> 0x0034 }
                int r2 = r9.length     // Catch:{ all -> 0x0034 }
                int r2 = r2 - r10
                r1.<init>(r9, r10, r2)     // Catch:{ all -> 0x0034 }
                monitor-exit(r0)     // Catch:{ all -> 0x0034 }
                return r1
            L_0x003f:
                monitor-exit(r0)
                throw r9
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.ge.c.m3041(java.lang.String, int):java.lang.String");
        }

        /* renamed from: ﻐ  reason: contains not printable characters */
        public final String m3042() {
            int i = f2107 + 81;
            f2108 = i % 128;
            return m3041("ᔄ죜ᕧ儯픊䷉脳猖좩羃绨?껁퐞☱О肤䶉貯ﮮ⫈⬭ᕑ兾핖肩珗좄翬纓?글퐃⛭֮肎䷩賚ﬀ⬶⭊ᔷ兄햬", i % 2 == 0 ? (ViewConfiguration.getScrollFriction() > 1.0f ? 1 : (ViewConfiguration.getScrollFriction() == 1.0f ? 0 : -1)) * -1 : (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) - 1).intern();
        }

        /* renamed from: ｋ  reason: contains not printable characters */
        public final Class m3043() {
            int i = (f2108 + 61) % 128;
            f2107 = i;
            f2108 = (i + 97) % 128;
            return PAGSdk.class;
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v1, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v8, resolved type: char[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v9, resolved type: java.lang.String} */
    /* JADX WARNING: Failed to insert additional move for type inference */
    /* JADX WARNING: Multi-variable type inference failed */
    /* renamed from: ｋ  reason: contains not printable characters */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static java.lang.String m3035(int r6, int r7, int r8, java.lang.String r9, boolean r10) {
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
            int r5 = f2099     // Catch:{ all -> 0x002f }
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
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.ge.m3035(int, int, int, java.lang.String, boolean):java.lang.String");
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    public final String m3036() {
        int i = f2098 + 103;
        f2097 = i % 128;
        String intern = (i % 2 == 0 ? m3035(34 << KeyEvent.keyCodeFromString(""), (ExpandableListView.getPackedPositionForChild(0, 0) > 1 ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 1 ? 0 : -1)) + 28, 23794 << (ViewConfiguration.getMinimumFlingVelocity() * 11), "\f�￼￹\u0006￻�￺\u0011", true) : m3035(7 - KeyEvent.keyCodeFromString(""), (ExpandableListView.getPackedPositionForChild(0, 0) > 0 ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0 ? 0 : -1)) + 10, 181 - (ViewConfiguration.getMinimumFlingVelocity() >> 16), "\f�￼￹\u0006￻�￺\u0011", false)).intern();
        int i2 = f2098 + 67;
        f2097 = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 29 / 0;
        }
        return intern;
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    public final bg m3037() {
        bm bmVar = new bm(m3036());
        int i = f2098 + 103;
        f2097 = i % 128;
        if (i % 2 != 0) {
            return bmVar;
        }
        throw null;
    }
}
