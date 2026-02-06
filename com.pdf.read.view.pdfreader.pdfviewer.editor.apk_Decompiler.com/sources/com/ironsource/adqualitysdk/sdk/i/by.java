package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.ImageFormat;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.ViewConfiguration;
import com.ironsource.adqualitysdk.sdk.i.bg;
import com.ogury.ad.OguryInterstitialAd;
import com.ogury.ad.OguryInterstitialAdListener;
import com.ogury.ad.OguryRewardedAd;
import com.ogury.ad.OguryRewardedAdListener;
import com.ogury.sdk.Ogury;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class by extends bg {

    /* renamed from: ﻛ  reason: contains not printable characters */
    private static int f1131 = 110;

    /* renamed from: ｋ  reason: contains not printable characters */
    private static int f1132 = 1;

    /* renamed from: ﾇ  reason: contains not printable characters */
    private static long f1133 = -477283186974895620L;

    /* renamed from: ﾒ  reason: contains not printable characters */
    private static int f1134;

    public by(String str) {
        super(str);
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v1, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v5, resolved type: char[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v6, resolved type: java.lang.String} */
    /* JADX WARNING: Failed to insert additional move for type inference */
    /* JADX WARNING: Multi-variable type inference failed */
    /* renamed from: ﻐ  reason: contains not printable characters */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static java.lang.String m1829(java.lang.String r9, int r10) {
        /*
            if (r9 == 0) goto L_0x0006
            char[] r9 = r9.toCharArray()
        L_0x0006:
            char[] r9 = (char[]) r9
            java.lang.Object r0 = com.ironsource.adqualitysdk.sdk.i.f.f1977
            monitor-enter(r0)
            long r1 = f1133     // Catch:{ all -> 0x0034 }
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
            long r7 = f1133     // Catch:{ all -> 0x0034 }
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
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.by.m1829(java.lang.String, int):java.lang.String");
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    public static /* synthetic */ void m1832(OguryRewardedAd oguryRewardedAd, OguryRewardedAdListener oguryRewardedAdListener) {
        int i = f1132 + 67;
        f1134 = i % 128;
        int i2 = i % 2;
        m1834(oguryRewardedAd, oguryRewardedAdListener);
        if (i2 != 0) {
            int i3 = 76 / 0;
        }
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    public static /* synthetic */ void m1833(OguryInterstitialAd oguryInterstitialAd, OguryInterstitialAdListener oguryInterstitialAdListener) {
        int i = f1134 + 119;
        f1132 = i % 128;
        int i2 = i % 2;
        m1830(oguryInterstitialAd, oguryInterstitialAdListener);
        if (i2 == 0) {
            int i3 = 78 / 0;
        }
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    public final Map<String, bg.b> m1835() {
        HashMap hashMap = new HashMap();
        hashMap.put(m1831(11 - TextUtils.lastIndexOf("", '0', 0), (ViewConfiguration.getWindowTouchSlop() >> 8) + 25, ImageFormat.getBitsPerPixel(0) + Sdk$SDKError.Reason.AD_RESPONSE_EMPTY_VALUE, "￹\u0004￙￼￤\u0001\u000b\f�\u0006�\n\u000b�\f￡\u0006\f�\n\u000b\f\u0001\f\u0001", false).intern(), new bg.b() {
            /* renamed from: ﾒ  reason: contains not printable characters */
            public final Object m1839(List<Object> list, ch chVar) {
                by.m1833((OguryInterstitialAd) list.get(0), (OguryInterstitialAdListener) list.get(1));
                return null;
            }
        });
        hashMap.put(m1829("滎醌溽쀕⬚徑⥛ࠗ挟袖꨷鞡瀵묪⾢륺렌枀煺䭀뿦ऌ", (SystemClock.elapsedRealtime() > 0 ? 1 : (SystemClock.elapsedRealtime() == 0 ? 0 : -1)) - 1).intern(), new bg.b() {
            /* renamed from: ﾒ  reason: contains not printable characters */
            public final Object m1838(List<Object> list, ch chVar) {
                by.m1832((OguryRewardedAd) list.get(0), (OguryRewardedAdListener) list.get(1));
                return null;
            }
        });
        f1134 = (f1132 + 49) % 128;
        return hashMap;
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    public final String m1837() {
        f1134 = (f1132 + 21) % 128;
        try {
            String sdkVersion = Ogury.getSdkVersion();
            f1134 = (f1132 + 61) % 128;
            return sdkVersion;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    private static void m1834(OguryRewardedAd oguryRewardedAd, OguryRewardedAdListener oguryRewardedAdListener) {
        int i = f1132 + 37;
        f1134 = i % 128;
        int i2 = i % 2;
        oguryRewardedAd.setListener(oguryRewardedAdListener);
        if (i2 != 0) {
            int i3 = 46 / 0;
        }
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x00f6, code lost:
        if (r11.equals(m1831((android.view.ViewConfiguration.getWindowTouchSlop() >> 8) + 3, 5 - (android.os.Process.myPid() >> 22), (android.widget.ExpandableListView.getPackedPositionForGroup(0) > 0 ? 1 : (android.widget.ExpandableListView.getPackedPositionForGroup(0) == 0 ? 0 : -1)) + com.vungle.ads.internal.protos.Sdk$SDKError.Reason.AD_RESPONSE_INVALID_TEMPLATE_TYPE_VALUE, "\u000b�￥\u000f\b", true).intern()) != false) goto L_0x0153;
     */
    /* renamed from: ｋ  reason: contains not printable characters */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Class m1836(java.lang.String r11) {
        /*
            r10 = this;
            int r0 = r11.hashCode()
            r1 = 2
            r2 = 3
            r3 = 5
            r4 = 48
            r5 = 1
            java.lang.String r6 = ""
            r7 = 0
            switch(r0) {
                case -1704786309: goto L_0x0125;
                case -734879533: goto L_0x00f9;
                case 76142724: goto L_0x00d0;
                case 82913255: goto L_0x00af;
                case 186993737: goto L_0x008e;
                case 1169123445: goto L_0x006a;
                case 1789379091: goto L_0x0039;
                case 1866202823: goto L_0x0012;
                default: goto L_0x0010;
            }
        L_0x0010:
            goto L_0x0152
        L_0x0012:
            int r0 = android.view.ViewConfiguration.getScrollBarSize()
            int r0 = r0 >> 8
            int r0 = r0 + 11
            int r1 = android.text.TextUtils.lastIndexOf(r6, r4, r7)
            int r1 = r1 + 50
            int r2 = android.text.TextUtils.indexOf(r6, r4, r7, r7)
            int r2 = 210 - r2
            java.lang.String r3 = "\u0004￼\u0007ￜ￾\u000f\u0004\u0011\u0004\u000f\u0014￾\n\b￉\n\u0002\u0010\r\u0014￉￼￿￉\u0004\t\u000f\u0000\r\u000e\u000f\u0004\u000f\u0004￼\u0007￉\u0010\u0004￉￤\t\u000f\u0000\r\u000e\u000f\u0004\u000f"
            java.lang.String r0 = m1831(r0, r1, r2, r3, r7)
            java.lang.String r0 = r0.intern()
            boolean r11 = r11.equals(r0)
            if (r11 == 0) goto L_0x0152
            r1 = r7
            goto L_0x0153
        L_0x0039:
            int r0 = android.graphics.Color.argb(r7, r7, r7, r7)
            int r0 = 16 - r0
            int r1 = android.view.ViewConfiguration.getScrollBarSize()
            int r1 = r1 >> 8
            int r1 = r1 + 19
            int r3 = android.view.ViewConfiguration.getEdgeSlop()
            int r3 = r3 >> 16
            int r3 = r3 + 213
            java.lang.String r4 = "￺\u0002\r\u0002\r\f\u000b￾\r\u0007￢\u0012\u000b\u000e\u0000￨�ￚ\u0005"
            java.lang.String r0 = m1831(r0, r1, r3, r4, r5)
            java.lang.String r0 = r0.intern()
            boolean r11 = r11.equals(r0)
            if (r11 == 0) goto L_0x0152
            int r11 = f1132
            int r11 = r11 + 67
            int r11 = r11 % 128
            f1134 = r11
            r1 = r2
            goto L_0x0153
        L_0x006a:
            int r0 = android.graphics.Color.alpha(r7)
            int r0 = r0 + r3
            int r1 = android.view.MotionEvent.axisFromString(r6)
            int r1 = r1 + 16
            int r2 = android.graphics.Color.green(r7)
            int r2 = r2 + 210
            java.lang.String r4 = "\u0000\u0001\u0000￝\u0000￫\u0003\u0011\u000e\u0015￮\u0001\u0013�\u000e"
            java.lang.String r0 = m1831(r0, r1, r2, r4, r7)
            java.lang.String r0 = r0.intern()
            boolean r11 = r11.equals(r0)
            if (r11 == 0) goto L_0x0152
            r1 = r3
            goto L_0x0153
        L_0x008e:
            int r0 = android.view.ViewConfiguration.getFadingEdgeLength()
            int r0 = r0 >> 16
            java.lang.String r1 = "㟰縢㞿⾹븄챂灹ᶉ㧄ї롱龌⸵뱵垯春⡙࿭?Ⱅ倮쟫ᙓ"
            java.lang.String r0 = m1829(r1, r0)
            java.lang.String r0 = r0.intern()
            boolean r11 = r11.equals(r0)
            if (r11 == 0) goto L_0x0152
            int r11 = f1132
            int r11 = r11 + 99
            int r11 = r11 % 128
            f1134 = r11
            r1 = 6
            goto L_0x0153
        L_0x00af:
            int r0 = android.view.ViewConfiguration.getMaximumFlingVelocity()
            int r0 = r0 >> 16
            java.lang.String r1 = "쿤閱쾫쐪公Ԗ衭ఔᥧ촀䁡琟셊田ᡝ밉襀㴵큈ㄽ꠽Ɱ綠굑怪鑈ꄋ"
            java.lang.String r0 = m1829(r1, r0)
            java.lang.String r0 = r0.intern()
            boolean r11 = r11.equals(r0)
            if (r11 == 0) goto L_0x0152
            int r11 = f1134
            int r11 = r11 + 83
            int r11 = r11 % 128
            f1132 = r11
            r1 = 4
            goto L_0x0153
        L_0x00d0:
            int r0 = android.view.ViewConfiguration.getWindowTouchSlop()
            int r0 = r0 >> 8
            int r0 = r0 + r2
            int r2 = android.os.Process.myPid()
            int r2 = r2 >> 22
            int r3 = r3 - r2
            long r6 = android.widget.ExpandableListView.getPackedPositionForGroup(r7)
            r8 = 0
            int r2 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            int r2 = r2 + 216
            java.lang.String r4 = "\u000b�￥\u000f\b"
            java.lang.String r0 = m1831(r0, r3, r2, r4, r5)
            java.lang.String r0 = r0.intern()
            boolean r11 = r11.equals(r0)
            if (r11 == 0) goto L_0x0152
            goto L_0x0153
        L_0x00f9:
            int r0 = android.text.TextUtils.indexOf(r6, r6, r7)
            int r0 = 11 - r0
            int r1 = android.view.Gravity.getAbsoluteGravity(r7, r7)
            int r1 = 11 - r1
            int r2 = android.graphics.drawable.Drawable.resolveOpacity(r7, r7)
            int r2 = r2 + 214
            java.lang.String r3 = "￧￿\r\n\u0011￪�\u000f￹\n￼"
            java.lang.String r0 = m1831(r0, r1, r2, r3, r7)
            java.lang.String r0 = r0.intern()
            boolean r11 = r11.equals(r0)
            if (r11 == 0) goto L_0x0152
            int r11 = f1134
            int r11 = r11 + 55
            int r11 = r11 % 128
            f1132 = r11
            r1 = 7
            goto L_0x0153
        L_0x0125:
            int r0 = android.view.ViewConfiguration.getScrollBarSize()
            int r0 = r0 >> 8
            int r3 = r3 - r0
            int r0 = android.text.TextUtils.lastIndexOf(r6, r4)
            int r0 = 19 - r0
            int r1 = android.text.TextUtils.lastIndexOf(r6, r4, r7, r7)
            int r1 = r1 + 217
            java.lang.String r2 = "\b￻\n\u0004￟\u000f\n￿\f￿\n￹ￗ\u0002￷￿\n￿\n\t"
            java.lang.String r0 = m1831(r3, r0, r1, r2, r5)
            java.lang.String r0 = r0.intern()
            boolean r11 = r11.equals(r0)
            if (r11 == 0) goto L_0x0152
            int r11 = f1132
            int r11 = r11 + 41
            int r11 = r11 % 128
            f1134 = r11
            r1 = r5
            goto L_0x0153
        L_0x0152:
            r1 = -1
        L_0x0153:
            switch(r1) {
                case 0: goto L_0x016a;
                case 1: goto L_0x016a;
                case 2: goto L_0x0167;
                case 3: goto L_0x0164;
                case 4: goto L_0x0161;
                case 5: goto L_0x015e;
                case 6: goto L_0x015b;
                case 7: goto L_0x0158;
                default: goto L_0x0156;
            }
        L_0x0156:
            r11 = 0
            return r11
        L_0x0158:
            java.lang.Class<com.ogury.ad.OguryReward> r11 = com.ogury.ad.OguryReward.class
            return r11
        L_0x015b:
            java.lang.Class<com.ogury.ad.OguryRewardedAdListener> r11 = com.ogury.ad.OguryRewardedAdListener.class
            return r11
        L_0x015e:
            java.lang.Class<com.ogury.ad.OguryRewardedAd> r11 = com.ogury.ad.OguryRewardedAd.class
            return r11
        L_0x0161:
            java.lang.Class<com.ogury.ad.OguryInterstitialAdListener> r11 = com.ogury.ad.OguryInterstitialAdListener.class
            return r11
        L_0x0164:
            java.lang.Class<com.ogury.ad.OguryInterstitialAd> r11 = com.ogury.ad.OguryInterstitialAd.class
            return r11
        L_0x0167:
            java.lang.Class<com.ogury.sdk.Ogury> r11 = com.ogury.sdk.Ogury.class
            return r11
        L_0x016a:
            java.lang.Class<com.ogury.ad.interstitial.ui.InterstitialActivity> r11 = com.ogury.ad.interstitial.ui.InterstitialActivity.class
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.by.m1836(java.lang.String):java.lang.Class");
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    private static void m1830(OguryInterstitialAd oguryInterstitialAd, OguryInterstitialAdListener oguryInterstitialAdListener) {
        int i = f1134 + 53;
        f1132 = i % 128;
        int i2 = i % 2;
        oguryInterstitialAd.setListener(oguryInterstitialAdListener);
        if (i2 == 0) {
            throw null;
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v1, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v8, resolved type: char[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v9, resolved type: java.lang.String} */
    /* JADX WARNING: Failed to insert additional move for type inference */
    /* JADX WARNING: Multi-variable type inference failed */
    /* renamed from: ｋ  reason: contains not printable characters */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static java.lang.String m1831(int r6, int r7, int r8, java.lang.String r9, boolean r10) {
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
            int r5 = f1131     // Catch:{ all -> 0x002f }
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
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.by.m1831(int, int, int, java.lang.String, boolean):java.lang.String");
    }
}
