package com.ironsource.adqualitysdk.sdk.i;

import com.ironsource.adqualitysdk.sdk.i.hm;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import java.util.ArrayList;
import java.util.List;

public class hv extends hm {
    /* access modifiers changed from: private */

    /* renamed from: ﮐ  reason: contains not printable characters */
    public List<Class> f2317 = new ArrayList();
    /* access modifiers changed from: private */

    /* renamed from: ﱟ  reason: contains not printable characters */
    public List<Class> f2318;
    /* access modifiers changed from: private */

    /* renamed from: ﱡ  reason: contains not printable characters */
    public Class f2319;
    /* access modifiers changed from: private */

    /* renamed from: ﺙ  reason: contains not printable characters */
    public boolean f2320;
    /* access modifiers changed from: private */

    /* renamed from: ﻏ  reason: contains not printable characters */
    public int f2321;
    /* access modifiers changed from: private */

    /* renamed from: ｋ  reason: contains not printable characters */
    public int f2322;

    public hv() {
        m3286();
    }

    /* renamed from: ﭖ  reason: contains not printable characters */
    public final int m3280() {
        return this.f2321;
    }

    /* renamed from: ﮐ  reason: contains not printable characters */
    public final List<Class> m3281() {
        return this.f2318;
    }

    /* renamed from: ﱟ  reason: contains not printable characters */
    public final int m3282() {
        return this.f2322;
    }

    /* renamed from: ﱡ  reason: contains not printable characters */
    public final List<Class> m3283() {
        return this.f2317;
    }

    /* renamed from: ﺙ  reason: contains not printable characters */
    public final boolean m3284() {
        return this.f2320;
    }

    /* renamed from: ﻏ  reason: contains not printable characters */
    public final Class m3285() {
        return this.f2319;
    }

    public static class a extends hm.c implements ck {

        /* renamed from: ﻐ  reason: contains not printable characters */
        private static long f2323 = 1609200948675792367L;

        /* renamed from: ﻛ  reason: contains not printable characters */
        private static int f2324 = 0;

        /* renamed from: ﾇ  reason: contains not printable characters */
        private static int[] f2325 = {-129357110, 347140254, -552350281, 1622005726, 2062429550, 1505933401, 262872982, -1663125662, 1549923047, -1381309151, -607586045, -1276496287, 1959461654, 134699940, -1118718795, 629247644, -516180928, -1060319385};

        /* renamed from: ﾒ  reason: contains not printable characters */
        private static int f2326 = 1;

        /* renamed from: ｋ  reason: contains not printable characters */
        private hv f2327 = new hv();

        /* renamed from: ﻐ  reason: contains not printable characters */
        private a m3287(int i) {
            hv hvVar;
            int i2;
            int i3 = f2324 + 113;
            f2326 = i3 % 128;
            if (i3 % 2 == 0) {
                hvVar = this.f2327;
                i2 = i ^ hvVar.f2274;
            } else {
                hvVar = this.f2327;
                i2 = i | hvVar.f2274;
            }
            hvVar.f2274 = i2;
            return this;
        }

        /* renamed from: ﻛ  reason: contains not printable characters */
        private a m3291(Class cls) {
            f2326 = (f2324 + 61) % 128;
            Class unused = this.f2327.f2319 = cls;
            f2324 = (f2326 + 17) % 128;
            return this;
        }

        /* renamed from: ｋ  reason: contains not printable characters */
        private a m3294(boolean z) {
            int i = f2324 + 5;
            f2326 = i % 128;
            if (i % 2 != 0) {
                boolean unused = this.f2327.f2320 = z;
                f2326 = (f2324 + 21) % 128;
                return this;
            }
            boolean unused2 = this.f2327.f2320 = z;
            throw null;
        }

        /* renamed from: ﾇ  reason: contains not printable characters */
        private a m3295(int i) {
            int i2 = f2324 + 107;
            f2326 = i2 % 128;
            if (i2 % 2 == 0) {
                int unused = this.f2327.f2322 = i;
                int i3 = 54 / 0;
            } else {
                int unused2 = this.f2327.f2322 = i;
            }
            f2324 = (f2326 + Sdk$SDKError.Reason.INVALID_RI_ENDPOINT_VALUE) % 128;
            return this;
        }

        /* renamed from: ﾒ  reason: contains not printable characters */
        private a m3298(int i) {
            f2324 = (f2326 + 5) % 128;
            int unused = this.f2327.f2321 = i;
            int i2 = f2324 + 83;
            f2326 = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 17 / 0;
            }
            return this;
        }

        /* renamed from: ﻐ  reason: contains not printable characters */
        private a m3289(boolean z, int i) {
            int i2 = f2326 + 119;
            f2324 = i2 % 128;
            if (i2 % 2 == 0) {
                hv hvVar = this.f2327;
                hvVar.f2273 = z;
                hvVar.f2276 = i;
                return this;
            }
            hv hvVar2 = this.f2327;
            hvVar2.f2273 = z;
            hvVar2.f2276 = i;
            throw null;
        }

        /* renamed from: ﻛ  reason: contains not printable characters */
        private a m3290(int i) {
            int i2 = f2324;
            int i3 = i2 + 3;
            f2326 = i3 % 128;
            int i4 = i3 % 2;
            hv hvVar = this.f2327;
            hvVar.f2275 = i | hvVar.f2275;
            f2326 = (i2 + 47) % 128;
            return this;
        }

        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v1, resolved type: java.lang.String} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v5, resolved type: char[]} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v6, resolved type: java.lang.String} */
        /* JADX WARNING: Failed to insert additional move for type inference */
        /* JADX WARNING: Multi-variable type inference failed */
        /* renamed from: ﾒ  reason: contains not printable characters */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        private static java.lang.String m3299(java.lang.String r9, int r10) {
            /*
                if (r9 == 0) goto L_0x0006
                char[] r9 = r9.toCharArray()
            L_0x0006:
                char[] r9 = (char[]) r9
                java.lang.Object r0 = com.ironsource.adqualitysdk.sdk.i.f.f1977
                monitor-enter(r0)
                long r1 = f2323     // Catch:{ all -> 0x0034 }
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
                long r7 = f2323     // Catch:{ all -> 0x0034 }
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
            throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.hv.a.m3299(java.lang.String, int):java.lang.String");
        }

        /* renamed from: ｋ  reason: contains not printable characters */
        private a m3293() {
            f2324 = (f2326 + 107) % 128;
            this.f2327.m3286();
            f2324 = (f2326 + 67) % 128;
            return this;
        }

        /* renamed from: ﾇ  reason: contains not printable characters */
        private a m3296(Class cls) {
            int i = f2324 + 93;
            f2326 = i % 128;
            if (i % 2 != 0) {
                this.f2327.f2317.add(cls);
                return this;
            }
            this.f2327.f2317.add(cls);
            throw null;
        }

        /* renamed from: ﻛ  reason: contains not printable characters */
        private hv m3292() {
            int i = (f2326 + 3) % 128;
            f2324 = i;
            hv hvVar = this.f2327;
            int i2 = i + 81;
            f2326 = i2 % 128;
            if (i2 % 2 != 0) {
                return hvVar;
            }
            throw null;
        }

        /* renamed from: ﻐ  reason: contains not printable characters */
        private a m3288(List<Class> list) {
            int i = f2324 + 5;
            f2326 = i % 128;
            if (i % 2 == 0) {
                List unused = this.f2327.f2318 = list;
                int i2 = 20 / 0;
            } else {
                List unused2 = this.f2327.f2318 = list;
            }
            return this;
        }

        /* JADX WARNING: Can't fix incorrect switch cases order */
        /* JADX WARNING: Code restructure failed: missing block: B:34:0x0160, code lost:
            if (r10.equals(m3297(new int[]{-1451578824, 966871152, -1908013335, 2002338196, -1526967386, 1030072268, 372716852, 1488389742, -1237865570, -1203789624, 758150187, 560748912}, 21 - android.view.KeyEvent.keyCodeFromString("")).intern()) != false) goto L_0x0164;
         */
        /* JADX WARNING: Removed duplicated region for block: B:1:0x0005 A[LOOP_START] */
        /* renamed from: ﾇ  reason: contains not printable characters */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Object m3300(java.lang.String r10, java.util.List<java.lang.Object> r11, com.ironsource.adqualitysdk.sdk.i.ch r12) {
            /*
                r9 = this;
                r12 = 6
                r0 = 10
                r1 = 12
            L_0x0005:
                int r2 = r10.hashCode()
                r3 = -1
                r4 = 8
                java.lang.String r5 = ""
                r6 = 0
                r7 = 1
                r8 = 0
                switch(r2) {
                    case -2020212392: goto L_0x0149;
                    case -600792781: goto L_0x012c;
                    case 94094958: goto L_0x010b;
                    case 108404047: goto L_0x00f3;
                    case 132643084: goto L_0x00ce;
                    case 200590504: goto L_0x00b0;
                    case 387034026: goto L_0x008a;
                    case 391966482: goto L_0x0072;
                    case 393987200: goto L_0x0058;
                    case 1423210564: goto L_0x0034;
                    case 1773646829: goto L_0x0016;
                    default: goto L_0x0014;
                }
            L_0x0014:
                goto L_0x0163
            L_0x0016:
                int[] r2 = new int[r0]
                r2 = {1074844025, -1309268499, -1393226612, 42552615, 558646799, -423177542, 1683514304, -488126982, -1270631222, -1755738862} // fill-array
                r4 = 48
                int r4 = android.text.TextUtils.indexOf(r5, r4)
                int r4 = 17 - r4
                java.lang.String r2 = m3297(r2, r4)
                java.lang.String r2 = r2.intern()
                boolean r2 = r10.equals(r2)
                if (r2 == 0) goto L_0x0163
                r4 = r7
                goto L_0x0164
            L_0x0034:
                int[] r2 = new int[r1]
                r2 = {1991505032, -1832152035, 529951674, 1430736855, 1125841747, 2080763684, 361090099, -1358335423, -1946605511, -1291650922, 758150187, 560748912} // fill-array
                int r4 = android.graphics.Color.blue(r8)
                int r4 = 21 - r4
                java.lang.String r2 = m3297(r2, r4)
                java.lang.String r2 = r2.intern()
                boolean r2 = r10.equals(r2)
                if (r2 == 0) goto L_0x0163
                int r2 = f2324
                int r2 = r2 + 45
                int r2 = r2 % 128
                f2326 = r2
                r4 = r12
                goto L_0x0164
            L_0x0058:
                int r2 = android.view.ViewConfiguration.getScrollBarSize()
                int r2 = r2 >> r4
                int r2 = 1 - r2
                java.lang.String r4 = "딗즨爬㳡땤Т啾苎챷ꇃ鴚?礃ቆ볟ㅑⶦ殎攙ࢆ"
                java.lang.String r2 = m3299(r4, r2)
                java.lang.String r2 = r2.intern()
                boolean r2 = r10.equals(r2)
                if (r2 == 0) goto L_0x0163
                r4 = r8
                goto L_0x0164
            L_0x0072:
                int r2 = android.graphics.ImageFormat.getBitsPerPixel(r8)
                int r2 = -r2
                java.lang.String r4 = "?➯䷇߄?홽湄≠鸴ꘫ닺᪭䛣?窋勣ຜᚫ͸謜㝼伝쬢"
                java.lang.String r2 = m3299(r4, r2)
                java.lang.String r2 = r2.intern()
                boolean r2 = r10.equals(r2)
                if (r2 == 0) goto L_0x0163
                r4 = 5
                goto L_0x0164
            L_0x008a:
                int[] r2 = new int[r0]
                r2 = {120753781, 445970534, 33419841, -236657098, -1426984929, 164572628, -702783677, 316973691, -838442385, -756127829} // fill-array
                float r4 = android.util.TypedValue.complexToFraction(r8, r6, r6)
                int r4 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
                int r4 = r4 + 18
                java.lang.String r2 = m3297(r2, r4)
                java.lang.String r2 = r2.intern()
                boolean r2 = r10.equals(r2)
                if (r2 == 0) goto L_0x0163
                int r2 = f2324
                int r2 = r2 + 59
                int r2 = r2 % 128
                f2326 = r2
                r4 = 7
                goto L_0x0164
            L_0x00b0:
                int[] r2 = new int[r1]
                r2 = {120753781, 445970534, 1037869801, 319758581, 697141864, -1919094288, -199293547, 34417559, -644067998, 465709798, -1633682041, 347127522} // fill-array
                int r4 = android.view.ViewConfiguration.getMaximumDrawingCacheSize()
                int r4 = r4 >> 24
                int r4 = 24 - r4
                java.lang.String r2 = m3297(r2, r4)
                java.lang.String r2 = r2.intern()
                boolean r2 = r10.equals(r2)
                if (r2 == 0) goto L_0x0163
                r4 = 4
                goto L_0x0164
            L_0x00ce:
                int[] r2 = new int[r1]
                r2 = {383353315, -547878639, 971499826, -92307545, 333068520, -1163861904, -1393226612, 42552615, 558646799, -423177542, -1559586101, -1254452056} // fill-array
                float r4 = android.media.AudioTrack.getMinVolume()
                int r4 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
                int r4 = r4 + 21
                java.lang.String r2 = m3297(r2, r4)
                java.lang.String r2 = r2.intern()
                boolean r2 = r10.equals(r2)
                if (r2 == 0) goto L_0x0163
                int r2 = f2324
                int r2 = r2 + r7
                int r2 = r2 % 128
                f2326 = r2
                r4 = 2
                goto L_0x0164
            L_0x00f3:
                int r2 = android.text.TextUtils.getCapsMode(r5, r8, r8)
                int r2 = r2 + r7
                java.lang.String r4 = "㻭魌浴仓㺟囆❻थ"
                java.lang.String r2 = m3299(r4, r2)
                java.lang.String r2 = r2.intern()
                boolean r2 = r10.equals(r2)
                if (r2 == 0) goto L_0x0163
                r4 = 9
                goto L_0x0164
            L_0x010b:
                int r2 = android.view.ViewConfiguration.getTouchSlop()
                int r2 = r2 >> r4
                int r2 = 1 - r2
                java.lang.String r4 = "峮᡿ᇣꬥ岌헥詔슄欶"
                java.lang.String r2 = m3299(r4, r2)
                java.lang.String r2 = r2.intern()
                boolean r2 = r10.equals(r2)
                if (r2 == 0) goto L_0x0163
                int r2 = f2324
                int r2 = r2 + 65
                int r2 = r2 % 128
                f2326 = r2
                r4 = r0
                goto L_0x0164
            L_0x012c:
                int[] r2 = new int[r12]
                r2 = {1822176764, 1760473398, -112994487, -1056501122, -954130463, -2080666272} // fill-array
                int r4 = android.os.Process.myTid()
                int r4 = r4 >> 22
                int r4 = r4 + 11
                java.lang.String r2 = m3297(r2, r4)
                java.lang.String r2 = r2.intern()
                boolean r2 = r10.equals(r2)
                if (r2 == 0) goto L_0x0163
                r4 = 3
                goto L_0x0164
            L_0x0149:
                int[] r2 = new int[r1]
                r2 = {-1451578824, 966871152, -1908013335, 2002338196, -1526967386, 1030072268, 372716852, 1488389742, -1237865570, -1203789624, 758150187, 560748912} // fill-array
                int r5 = android.view.KeyEvent.keyCodeFromString(r5)
                int r5 = 21 - r5
                java.lang.String r2 = m3297(r2, r5)
                java.lang.String r2 = r2.intern()
                boolean r2 = r10.equals(r2)
                if (r2 == 0) goto L_0x0163
                goto L_0x0164
            L_0x0163:
                r4 = r3
            L_0x0164:
                java.lang.Class<java.lang.Boolean> r2 = java.lang.Boolean.class
                java.lang.Class<java.lang.Class> r5 = java.lang.Class.class
                java.lang.Class<java.lang.Integer> r6 = java.lang.Integer.class
                switch(r4) {
                    case 0: goto L_0x01fb;
                    case 1: goto L_0x01ee;
                    case 2: goto L_0x01df;
                    case 3: goto L_0x01d0;
                    case 4: goto L_0x01c1;
                    case 5: goto L_0x01b2;
                    case 6: goto L_0x01a3;
                    case 7: goto L_0x0184;
                    case 8: goto L_0x0179;
                    case 9: goto L_0x0174;
                    case 10: goto L_0x016f;
                    default: goto L_0x016d;
                }
            L_0x016d:
                goto L_0x0005
            L_0x016f:
                com.ironsource.adqualitysdk.sdk.i.hv r10 = r9.m3292()
                return r10
            L_0x0174:
                com.ironsource.adqualitysdk.sdk.i.hv$a r10 = r9.m3293()
                return r10
            L_0x0179:
                java.lang.Object r10 = com.ironsource.adqualitysdk.sdk.i.cz.m2562(r11, r8, r5)
                java.lang.Class r10 = (java.lang.Class) r10
                com.ironsource.adqualitysdk.sdk.i.hv$a r10 = r9.m3296((java.lang.Class) r10)
                return r10
            L_0x0184:
                java.lang.Object r10 = com.ironsource.adqualitysdk.sdk.i.cz.m2562(r11, r8, r2)
                java.lang.Boolean r10 = (java.lang.Boolean) r10
                boolean r10 = r10.booleanValue()
                int r12 = r11.size()
                if (r12 <= r7) goto L_0x019e
                java.lang.Object r11 = com.ironsource.adqualitysdk.sdk.i.cz.m2562(r11, r7, r6)
                java.lang.Integer r11 = (java.lang.Integer) r11
                int r3 = r11.intValue()
            L_0x019e:
                com.ironsource.adqualitysdk.sdk.i.hv$a r10 = r9.m3289(r10, r3)
                return r10
            L_0x01a3:
                java.lang.Object r10 = com.ironsource.adqualitysdk.sdk.i.cz.m2562(r11, r8, r6)
                java.lang.Integer r10 = (java.lang.Integer) r10
                int r10 = r10.intValue()
                com.ironsource.adqualitysdk.sdk.i.hv$a r10 = r9.m3287((int) r10)
                return r10
            L_0x01b2:
                java.lang.Object r10 = com.ironsource.adqualitysdk.sdk.i.cz.m2562(r11, r8, r6)
                java.lang.Integer r10 = (java.lang.Integer) r10
                int r10 = r10.intValue()
                com.ironsource.adqualitysdk.sdk.i.hv$a r10 = r9.m3290((int) r10)
                return r10
            L_0x01c1:
                java.lang.Object r10 = com.ironsource.adqualitysdk.sdk.i.cz.m2562(r11, r8, r2)
                java.lang.Boolean r10 = (java.lang.Boolean) r10
                boolean r10 = r10.booleanValue()
                com.ironsource.adqualitysdk.sdk.i.hv$a r10 = r9.m3294(r10)
                return r10
            L_0x01d0:
                java.lang.Object r10 = com.ironsource.adqualitysdk.sdk.i.cz.m2562(r11, r8, r6)
                java.lang.Integer r10 = (java.lang.Integer) r10
                int r10 = r10.intValue()
                com.ironsource.adqualitysdk.sdk.i.hv$a r10 = r9.m3295((int) r10)
                return r10
            L_0x01df:
                java.lang.Object r10 = com.ironsource.adqualitysdk.sdk.i.cz.m2562(r11, r8, r6)
                java.lang.Integer r10 = (java.lang.Integer) r10
                int r10 = r10.intValue()
                com.ironsource.adqualitysdk.sdk.i.hv$a r10 = r9.m3298(r10)
                return r10
            L_0x01ee:
                java.lang.Class<java.util.List> r10 = java.util.List.class
                java.lang.Object r10 = com.ironsource.adqualitysdk.sdk.i.cz.m2562(r11, r8, r10)
                java.util.List r10 = (java.util.List) r10
                com.ironsource.adqualitysdk.sdk.i.hv$a r10 = r9.m3288((java.util.List<java.lang.Class>) r10)
                return r10
            L_0x01fb:
                java.lang.Object r10 = com.ironsource.adqualitysdk.sdk.i.cz.m2562(r11, r8, r5)
                java.lang.Class r10 = (java.lang.Class) r10
                com.ironsource.adqualitysdk.sdk.i.hv$a r10 = r9.m3291((java.lang.Class) r10)
                return r10
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.hv.a.m3300(java.lang.String, java.util.List, com.ironsource.adqualitysdk.sdk.i.ch):java.lang.Object");
        }

        /* renamed from: ﾇ  reason: contains not printable characters */
        private static String m3297(int[] iArr, int i) {
            String str;
            synchronized (d.f1608) {
                try {
                    char[] cArr = new char[4];
                    char[] cArr2 = new char[(iArr.length << 1)];
                    int[] iArr2 = (int[]) f2325.clone();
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
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    public final void m3286() {
        super.m3205();
        this.f2319 = null;
        this.f2322 = 0;
        this.f2320 = true;
        this.f2317.clear();
        this.f2318 = null;
        this.f2321 = -1;
    }
}
