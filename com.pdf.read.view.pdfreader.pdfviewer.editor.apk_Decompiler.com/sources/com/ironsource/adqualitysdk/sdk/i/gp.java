package com.ironsource.adqualitysdk.sdk.i;

import android.content.Context;
import android.view.View;
import android.view.ViewConfiguration;
import com.ironsource.adqualitysdk.sdk.i.bt;
import com.ironsource.dc;
import com.mbridge.msdk.MBridgeSDK;
import com.mintegral.msdk.MIntegralSDK;

public final class gp {

    public static class b extends gi {

        /* renamed from: ﻐ  reason: contains not printable characters */
        private static char[] f2150 = {'7', 'k', 'k', 'M', 'M', 'n', 'i', 'W', 'G', 'K', '_', 'f', 'i', 'l', 'f', 'l', 'q', '[', 'K', dc.T, 'L', 'g', 'k', 'p', 'M', 'M', 'f', 'i', 'l', 'f', 'l', '@', '~', '~', 132, 127, 'y', 127, '|', 'y'};

        /* renamed from: ｋ  reason: contains not printable characters */
        private static int f2151 = 1;

        /* renamed from: ﾒ  reason: contains not printable characters */
        private static int f2152;

        /* renamed from: ﻐ  reason: contains not printable characters */
        public final String m3096() {
            f2152 = (f2151 + 83) % 128;
            String intern = m3095(true, new int[]{0, 31, 0, 7}, "\u0000\u0001\u0000\u0001\u0001\u0000\u0000\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u0001\u0001\u0000\u0001").intern();
            int i = f2152 + 71;
            f2151 = i % 128;
            if (i % 2 != 0) {
                return intern;
            }
            throw null;
        }

        /* renamed from: ﻛ  reason: contains not printable characters */
        public final String m3097() {
            f2152 = (f2151 + 11) % 128;
            String intern = m3095(false, new int[]{31, 9, 19, 0}, "\u0000\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0001").intern();
            f2151 = (f2152 + 103) % 128;
            return intern;
        }

        /* renamed from: ｋ  reason: contains not printable characters */
        public final Class m3098() {
            int i = f2152;
            f2151 = (i + 41) % 128;
            Class<MIntegralSDK> cls = MIntegralSDK.class;
            int i2 = i + 11;
            f2151 = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 39 / 0;
            }
            return cls;
        }

        /* renamed from: ﾇ  reason: contains not printable characters */
        public final bg m3099() {
            bt.d dVar = new bt.d(m3097());
            f2152 = (f2151 + 81) % 128;
            return dVar;
        }

        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v1, resolved type: java.lang.String} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v9, resolved type: byte[]} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v10, resolved type: java.lang.String} */
        /* JADX WARNING: Failed to insert additional move for type inference */
        /* JADX WARNING: Incorrect type for immutable var: ssa=char, code=int, for r8v3, types: [char] */
        /* JADX WARNING: Multi-variable type inference failed */
        /* renamed from: ｋ  reason: contains not printable characters */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        private static java.lang.String m3095(boolean r12, int[] r13, java.lang.String r14) {
            /*
                if (r14 == 0) goto L_0x0008
                java.lang.String r0 = "ISO-8859-1"
                byte[] r14 = r14.getBytes(r0)
            L_0x0008:
                byte[] r14 = (byte[]) r14
                java.lang.Object r0 = com.ironsource.adqualitysdk.sdk.i.h.f2208
                monitor-enter(r0)
                r1 = 0
                r2 = r13[r1]     // Catch:{ all -> 0x0038 }
                r3 = 1
                r4 = r13[r3]     // Catch:{ all -> 0x0038 }
                r5 = 2
                r6 = r13[r5]     // Catch:{ all -> 0x0038 }
                r7 = 3
                r7 = r13[r7]     // Catch:{ all -> 0x0038 }
                char[] r8 = f2150     // Catch:{ all -> 0x0038 }
                char[] r9 = new char[r4]     // Catch:{ all -> 0x0038 }
                java.lang.System.arraycopy(r8, r2, r9, r1, r4)     // Catch:{ all -> 0x0038 }
                if (r14 == 0) goto L_0x0049
                char[] r2 = new char[r4]     // Catch:{ all -> 0x0038 }
                com.ironsource.adqualitysdk.sdk.i.h.f2207 = r1     // Catch:{ all -> 0x0038 }
                r8 = r1
            L_0x0027:
                int r10 = com.ironsource.adqualitysdk.sdk.i.h.f2207     // Catch:{ all -> 0x0038 }
                if (r10 >= r4) goto L_0x0048
                byte r11 = r14[r10]     // Catch:{ all -> 0x0038 }
                if (r11 != r3) goto L_0x003a
                char r11 = r9[r10]     // Catch:{ all -> 0x0038 }
                int r11 = r11 << r3
                int r11 = r11 + r3
                int r11 = r11 - r8
                char r8 = (char) r11     // Catch:{ all -> 0x0038 }
                r2[r10] = r8     // Catch:{ all -> 0x0038 }
                goto L_0x0041
            L_0x0038:
                r12 = move-exception
                goto L_0x008b
            L_0x003a:
                char r11 = r9[r10]     // Catch:{ all -> 0x0038 }
                int r11 = r11 << r3
                int r11 = r11 - r8
                char r8 = (char) r11     // Catch:{ all -> 0x0038 }
                r2[r10] = r8     // Catch:{ all -> 0x0038 }
            L_0x0041:
                char r8 = r2[r10]     // Catch:{ all -> 0x0038 }
                int r10 = r10 + 1
                com.ironsource.adqualitysdk.sdk.i.h.f2207 = r10     // Catch:{ all -> 0x0038 }
                goto L_0x0027
            L_0x0048:
                r9 = r2
            L_0x0049:
                if (r7 <= 0) goto L_0x0058
                char[] r14 = new char[r4]     // Catch:{ all -> 0x0038 }
                java.lang.System.arraycopy(r9, r1, r14, r1, r4)     // Catch:{ all -> 0x0038 }
                int r2 = r4 - r7
                java.lang.System.arraycopy(r14, r1, r9, r2, r7)     // Catch:{ all -> 0x0038 }
                java.lang.System.arraycopy(r14, r7, r9, r1, r2)     // Catch:{ all -> 0x0038 }
            L_0x0058:
                if (r12 == 0) goto L_0x006f
                char[] r12 = new char[r4]     // Catch:{ all -> 0x0038 }
                com.ironsource.adqualitysdk.sdk.i.h.f2207 = r1     // Catch:{ all -> 0x0038 }
            L_0x005e:
                int r14 = com.ironsource.adqualitysdk.sdk.i.h.f2207     // Catch:{ all -> 0x0038 }
                if (r14 >= r4) goto L_0x006e
                int r2 = r4 - r14
                int r2 = r2 - r3
                char r2 = r9[r2]     // Catch:{ all -> 0x0038 }
                r12[r14] = r2     // Catch:{ all -> 0x0038 }
                int r14 = r14 + 1
                com.ironsource.adqualitysdk.sdk.i.h.f2207 = r14     // Catch:{ all -> 0x0038 }
                goto L_0x005e
            L_0x006e:
                r9 = r12
            L_0x006f:
                if (r6 <= 0) goto L_0x0084
                com.ironsource.adqualitysdk.sdk.i.h.f2207 = r1     // Catch:{ all -> 0x0038 }
            L_0x0073:
                int r12 = com.ironsource.adqualitysdk.sdk.i.h.f2207     // Catch:{ all -> 0x0038 }
                if (r12 >= r4) goto L_0x0084
                char r14 = r9[r12]     // Catch:{ all -> 0x0038 }
                r1 = r13[r5]     // Catch:{ all -> 0x0038 }
                int r14 = r14 - r1
                char r14 = (char) r14     // Catch:{ all -> 0x0038 }
                r9[r12] = r14     // Catch:{ all -> 0x0038 }
                int r12 = r12 + 1
                com.ironsource.adqualitysdk.sdk.i.h.f2207 = r12     // Catch:{ all -> 0x0038 }
                goto L_0x0073
            L_0x0084:
                java.lang.String r12 = new java.lang.String     // Catch:{ all -> 0x0038 }
                r12.<init>(r9)     // Catch:{ all -> 0x0038 }
                monitor-exit(r0)     // Catch:{ all -> 0x0038 }
                return r12
            L_0x008b:
                monitor-exit(r0)
                throw r12
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.gp.b.m3095(boolean, int[], java.lang.String):java.lang.String");
        }
    }

    public static class d extends gi {

        /* renamed from: ﻐ  reason: contains not printable characters */
        private static int[] f2153 = {-2079118221, 1212876267, -1227102910, -1517201004, 385957965, -2057761635, -1580260878, 1356142049, 1899406728, -1203592119, -1883079362, -2003866453, 1906955476, 1336559771, 1306254280, -172234682, -1043469899, -897218289};

        /* renamed from: ﾇ  reason: contains not printable characters */
        private static int f2154 = 0;

        /* renamed from: ﾒ  reason: contains not printable characters */
        private static int f2155 = 1;

        /* renamed from: ﾒ  reason: contains not printable characters */
        private static String m3100(int[] iArr, int i) {
            String str;
            synchronized (d.f1608) {
                try {
                    char[] cArr = new char[4];
                    char[] cArr2 = new char[(iArr.length << 1)];
                    int[] iArr2 = (int[]) f2153.clone();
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
        public final String m3101() {
            f2155 = (f2154 + 61) % 128;
            String intern = m3100(new int[]{1867023693, 1101525955, 1175830377, 1983488376, 1504169384, 1648314324, 1455978300, 261464830, -1740147301, -685179090, -593626943, 1980029667, 1150756543, 222017236}, (ViewConfiguration.getDoubleTapTimeout() >> 16) + 27).intern();
            f2154 = (f2155 + 83) % 128;
            return intern;
        }

        /* renamed from: ﻛ  reason: contains not printable characters */
        public final String m3102() {
            f2154 = (f2155 + 95) % 128;
            String intern = m3100(new int[]{-1865750967, -1480672260, 2144942115, 1779962929, 329920381, -714258382}, 9 - View.resolveSize(0, 0)).intern();
            int i = f2154 + 7;
            f2155 = i % 128;
            if (i % 2 != 0) {
                return intern;
            }
            throw null;
        }

        /* renamed from: ｋ  reason: contains not printable characters */
        public final Class m3103() {
            int i = (f2154 + 93) % 128;
            f2155 = i;
            f2154 = (i + 19) % 128;
            return MBridgeSDK.class;
        }

        /* renamed from: ﾇ  reason: contains not printable characters */
        public final bg m3104() {
            bt.e eVar = new bt.e(m3102());
            int i = f2155 + 31;
            f2154 = i % 128;
            if (i % 2 == 0) {
                return eVar;
            }
            throw null;
        }
    }

    public gp() {
    }

    public gp(Context context) {
        context.getApplicationContext();
    }
}
