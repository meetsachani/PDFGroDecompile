package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.Color;
import android.graphics.ImageFormat;
import android.os.Process;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import com.ironsource.adqualitysdk.sdk.i.bg;
import com.moloco.sdk.BuildConfig;
import com.moloco.sdk.publisher.Banner;
import com.moloco.sdk.publisher.BannerAdShowListener;
import com.moloco.sdk.publisher.Moloco;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class bs extends bg {

    /* renamed from: ﮐ  reason: contains not printable characters */
    private static int f995 = 0;

    /* renamed from: ﱡ  reason: contains not printable characters */
    private static long f996 = -4336831210449940258L;

    /* renamed from: ﻏ  reason: contains not printable characters */
    private static int f997 = 1;

    /* renamed from: ﻐ  reason: contains not printable characters */
    private static byte[] f998 = {-42, 6, 13, -40, 57, -44, 18, 11, 1, 18, 8, -37, 12, 18, -11, 23, 23, -30, 17, 1, 43, -32, 18, -6, 9, 3, 40, -47, 1, -23, -8, -14, 23, -45, 46, -35, 23, -1, 14, 8, 45, -41, -28, -26, 20, -49, 2, -29, -22, -14, 24, -47, 18, -39, 80, 58, 76, 52, 68, 77, 96, 24, 75, 74, 88, 50, 102, -22, -58, -80, -71, -58, -40, -51, 117, -58, -74, -82, -61, -74, -61, -90, -66, -5, 124, -64, -86, -2, 120, -59, -83, -68, -74, -69, -8, 122, -73, -59, -33, -58, -80, -62, -86, -70, -61, -42, -114, -63, -64, -50, -88, -36, -120, -58, -80, -71, -58, -40, -40, -30, -47, -2, -76, -40, -33, -50, -20, -47, -34, -40, -15, -31, -91, 87, -115, 122, 119, -115, 119, -125, -125, -113, 115, -120, -89, 103, -127, -125, 116, -109, 108, -108, -107, 26, -48, -42, -66, -40, -64, -36, -19, -88, -58, -45, -70, -16, -22, -107, -58, -45, -70, -48, 10, -115, -42, -66, -57, -40, -68, -47, -48, 6, -121, -40, -66, -40, -52, -63, -44, -66, -39, -50, -2, -107, -58, -59, -56, -39, -63, -40, -2, -123, -42, -55, -64, -36, -52, -60, -46, -68, 16, -122, -53, -49, -52, -44, -72, 21, -114, -46, -68, 16, -118, -41, -65, -50, -56, -51, 10, -116, -55, -41, -37, -1, 5, -19, 7, -17, 11, 28, -41, 29, -40, -12, -17, 13, -25, 27, 38, 41, 47, 23, 49, 25, 53, 70, 1, 71, 2, 30, 25, 55, 17, 69, 73, -32, 49, 23, 49, 37, 26, 45, 23, 51, 30, 25, 55, 17, 37, 105, -26, 47, 23, 32, 49, 21, 42, 41, 95, -32, 49, 23, 49, 37, 26, 45, 23, 50, 39, 87, -18, 31, 30, 33, 50, 26, 49, 87, -34, 47, 34, 25, 53, 37, 29, 43, 21, 105, -33, 36, 40, 37, 45, 17, 110, -25, 43, 21, 105, -29, 48, 24, 39, 33, 38, 99, -27, 34, 48, 24, -9, -3, -27, -1, -25, 3, 20, -65, -13, 4, -3, 26, -84, -13, 4, -35, 58, -76, -3, -27, -18, -1, -29, -8, -9, 45, -82, -1, -27, -1, -13, -24, -5, -27, 0, -11, 37, -68, -19, -20, -17, 0, -24, -1, 37, -84, -3, -16, -25, 3, -13, -21, -7, -29, 55, -83, -14, -10, -13, -5, -33, 60, -75, -7, -29, 55, -79, -2, -26, -11, -17, -12, 49, -77, -16, -2, -30, 36, 14, 32, 8, 24, 33, 52, -20, 31, 30, 44, 6, 58, -26, 36, 14, 23, 36, 54, -27, 38, 21, -30, -59, -81, -63, -87, -71, -62, -43, -115, -64, -65, -51, -89, -37, -121, -59, -81, -72, -59, -41, -122, -57, -86};

    /* renamed from: ﻛ  reason: contains not printable characters */
    private static int f999 = 53;

    /* renamed from: ｋ  reason: contains not printable characters */
    private static int f1000 = 22445185;

    /* renamed from: ﾇ  reason: contains not printable characters */
    private static int f1001 = 1237376607;

    /* renamed from: ﾒ  reason: contains not printable characters */
    private static short[] f1002;

    public bs(String str) {
        super(str);
    }

    /* renamed from: ﮐ  reason: contains not printable characters */
    private static Object m1492() {
        int i = f997 + 73;
        f995 = i % 128;
        if (i % 2 == 0) {
            return Moloco.INSTANCE;
        }
        int i2 = 14 / 0;
        return Moloco.INSTANCE;
    }

    /* renamed from: ﱡ  reason: contains not printable characters */
    public static /* synthetic */ Object m1493() {
        f995 = (f997 + 21) % 128;
        Object r0 = m1492();
        f997 = (f995 + 15) % 128;
        return r0;
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    private static void m1495(Banner banner, BannerAdShowListener bannerAdShowListener) {
        int i = f995 + 109;
        f997 = i % 128;
        int i2 = i % 2;
        banner.setAdShowListener(bannerAdShowListener);
        if (i2 == 0) {
            int i3 = 94 / 0;
        }
        f995 = (f997 + 109) % 128;
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    public static /* synthetic */ void m1497(Banner banner, BannerAdShowListener bannerAdShowListener) {
        int i = f995 + 19;
        f997 = i % 128;
        int i2 = i % 2;
        m1495(banner, bannerAdShowListener);
        if (i2 == 0) {
            throw null;
        }
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    public static /* synthetic */ BannerAdShowListener m1498(Banner banner) {
        int i = f995 + 27;
        f997 = i % 128;
        if (i % 2 != 0) {
            BannerAdShowListener r3 = m1499(banner);
            int i2 = f995 + 71;
            f997 = i2 % 128;
            if (i2 % 2 != 0) {
                return r3;
            }
            throw null;
        }
        m1499(banner);
        throw null;
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    private static BannerAdShowListener m1499(Banner banner) {
        f997 = (f995 + 63) % 128;
        BannerAdShowListener adShowListener = banner.getAdShowListener();
        int i = f995 + 35;
        f997 = i % 128;
        if (i % 2 == 0) {
            int i2 = 57 / 0;
        }
        return adShowListener;
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    public final String m1502() {
        f997 = (f995 + 47) % 128;
        try {
            String r0 = hr.m3249().m3252().m3323(BuildConfig.class, m1496((byte) (ViewConfiguration.getDoubleTapTimeout() >> 16), (short) ((ViewConfiguration.getKeyRepeatDelay() >> 16) - 10), -54 - TextUtils.indexOf("", "", 0, 0), View.MeasureSpec.getMode(0) - 22445185, Gravity.getAbsoluteGravity(0, 0) - 1237376513).intern());
            int i = f997 + Sdk$SDKError.Reason.INVALID_RI_ENDPOINT_VALUE;
            f995 = i % 128;
            if (i % 2 == 0) {
                return r0;
            }
            throw null;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v1, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v5, resolved type: char[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v6, resolved type: java.lang.String} */
    /* JADX WARNING: Failed to insert additional move for type inference */
    /* JADX WARNING: Multi-variable type inference failed */
    /* renamed from: ﻐ  reason: contains not printable characters */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static java.lang.String m1494(java.lang.String r6, int r7) {
        /*
            if (r6 == 0) goto L_0x0006
            char[] r6 = r6.toCharArray()
        L_0x0006:
            char[] r6 = (char[]) r6
            java.lang.Object r0 = com.ironsource.adqualitysdk.sdk.i.g.f2077
            monitor-enter(r0)
            com.ironsource.adqualitysdk.sdk.i.g.f2078 = r7     // Catch:{ all -> 0x002d }
            int r7 = r6.length     // Catch:{ all -> 0x002d }
            char[] r7 = new char[r7]     // Catch:{ all -> 0x002d }
            r1 = 0
            com.ironsource.adqualitysdk.sdk.i.g.f2076 = r1     // Catch:{ all -> 0x002d }
        L_0x0013:
            int r1 = com.ironsource.adqualitysdk.sdk.i.g.f2076     // Catch:{ all -> 0x002d }
            int r2 = r6.length     // Catch:{ all -> 0x002d }
            if (r1 >= r2) goto L_0x002f
            char r2 = r6[r1]     // Catch:{ all -> 0x002d }
            int r3 = com.ironsource.adqualitysdk.sdk.i.g.f2078     // Catch:{ all -> 0x002d }
            int r3 = r3 * r1
            r2 = r2 ^ r3
            long r2 = (long) r2     // Catch:{ all -> 0x002d }
            long r4 = f996     // Catch:{ all -> 0x002d }
            long r2 = r2 ^ r4
            int r2 = (int) r2     // Catch:{ all -> 0x002d }
            char r2 = (char) r2     // Catch:{ all -> 0x002d }
            r7[r1] = r2     // Catch:{ all -> 0x002d }
            int r1 = com.ironsource.adqualitysdk.sdk.i.g.f2076     // Catch:{ all -> 0x002d }
            int r1 = r1 + 1
            com.ironsource.adqualitysdk.sdk.i.g.f2076 = r1     // Catch:{ all -> 0x002d }
            goto L_0x0013
        L_0x002d:
            r6 = move-exception
            goto L_0x0036
        L_0x002f:
            java.lang.String r6 = new java.lang.String     // Catch:{ all -> 0x002d }
            r6.<init>(r7)     // Catch:{ all -> 0x002d }
            monitor-exit(r0)     // Catch:{ all -> 0x002d }
            return r6
        L_0x0036:
            monitor-exit(r0)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.bs.m1494(java.lang.String, int):java.lang.String");
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    public final Map<String, bg.b> m1500() {
        HashMap hashMap = new HashMap();
        hashMap.put(m1494("킹졆驤덅걃䕟繖᝙と⥘쉪וֹ鑩赻ꙹ彯硽ᅷ੼", Process.getGidForName("") + 6398).intern(), new bg.b() {
            /* renamed from: ﾒ  reason: contains not printable characters */
            public final Object m1504(List<Object> list, ch chVar) {
                return bs.m1493();
            }
        });
        hashMap.put(m1496((byte) (ViewConfiguration.getPressedStateDuration() >> 16), (short) (-23 - View.getDefaultSize(0, 0)), -53 - (ViewConfiguration.getZoomControlsTimeout() > 0 ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0 ? 0 : -1)), -22444769 - (ViewConfiguration.getTapTimeout() >> 16), KeyEvent.normalizeMetaState(0) - 1237376504).intern(), new bg.b() {
            /* renamed from: ﾒ  reason: contains not printable characters */
            public final Object m1503(List<Object> list, ch chVar) {
                return bs.m1498((Banner) list.get(0));
            }
        });
        hashMap.put(m1496((byte) (ImageFormat.getBitsPerPixel(0) + 1), (short) ((ViewConfiguration.getMaximumFlingVelocity() >> 16) + 72), Color.green(0) - 54, TextUtils.getCapsMode("", 0, 0) - 22444746, -1237376492 - (ViewConfiguration.getMaximumFlingVelocity() >> 16)).intern(), new bg.b() {
            /* renamed from: ﾒ  reason: contains not printable characters */
            public final Object m1505(List<Object> list, ch chVar) {
                bs.m1497((Banner) list.get(0), (BannerAdShowListener) list.get(1));
                return null;
            }
        });
        f995 = (f997 + 103) % 128;
        return hashMap;
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:12:0x00b3, code lost:
        if (r0.equals(m1494("킌⭈❏⍦㽠㬅㜉㌟༏଻ߔϊῈ᯺០ᎊ澚殔枩掻繣穕癯牣乹䨒䘼䈖帹娭囁勝껛꫿", android.graphics.Color.argb(0, 0, 0, 0) + 64499).intern()) != false) goto L_0x03e5;
     */
    /* renamed from: ｋ  reason: contains not printable characters */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Class m1501(java.lang.String r18) {
        /*
            r17 = this;
            r0 = r18
            int r1 = f995
            int r1 = r1 + 109
            int r1 = r1 % 128
            f997 = r1
            int r1 = r18.hashCode()
            r3 = 6
            r4 = 20
            r5 = 13
            r8 = -1237376530(0xffffffffb63f21ee, float:-2.8480968E-6)
            r9 = -1
            r10 = 0
            r12 = -1237376508(0xffffffffb63f2204, float:-2.8481018E-6)
            r13 = 8
            r14 = 1
            r15 = 0
            r7 = 48
            r16 = 16
            java.lang.String r2 = ""
            r6 = 0
            switch(r1) {
                case -1984684559: goto L_0x03a7;
                case -1940439161: goto L_0x0370;
                case -1921270373: goto L_0x034c;
                case -1483746188: goto L_0x0316;
                case -1473265726: goto L_0x02d5;
                case -1435839138: goto L_0x02b9;
                case -1413560652: goto L_0x0282;
                case -1323289850: goto L_0x024d;
                case -789262976: goto L_0x0216;
                case -671875674: goto L_0x01da;
                case -556413696: goto L_0x01be;
                case -543102915: goto L_0x0188;
                case -517600968: goto L_0x0149;
                case -316379660: goto L_0x010c;
                case 320151695: goto L_0x00ee;
                case 664452134: goto L_0x00b7;
                case 704479150: goto L_0x009d;
                case 1395486086: goto L_0x007f;
                case 1928690944: goto L_0x0045;
                case 1982491468: goto L_0x002c;
                default: goto L_0x002a;
            }
        L_0x002a:
            goto L_0x03e4
        L_0x002c:
            int r1 = android.text.TextUtils.getOffsetBefore(r2, r6)
            int r1 = r1 + 15527
            java.lang.String r2 = "킜ꧾ故∧￯"
            java.lang.String r1 = m1494((java.lang.String) r2, (int) r1)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x03e4
            r5 = 5
            goto L_0x03e5
        L_0x0045:
            int r1 = android.view.ViewConfiguration.getKeyRepeatDelay()
            int r1 = r1 >> 16
            byte r1 = (byte) r1
            int r3 = android.text.TextUtils.lastIndexOf(r2, r7, r6, r6)
            int r3 = 70 - r3
            short r3 = (short) r3
            int r4 = android.view.ViewConfiguration.getLongPressTimeout()
            int r4 = r4 >> 16
            int r4 = -54 - r4
            r5 = -22445088(0xfffffffffea983e0, float:-1.1266213E38)
            int r2 = android.text.TextUtils.lastIndexOf(r2, r7)
            int r5 = r5 - r2
            int r2 = android.view.ViewConfiguration.getWindowTouchSlop()
            int r2 = r2 >> r13
            r6 = -1237376541(0xffffffffb63f21e3, float:-2.8480943E-6)
            int r2 = r2 + r6
            java.lang.String r1 = m1496(r1, r3, r4, r5, r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == r14) goto L_0x007c
            goto L_0x03e4
        L_0x007c:
            r5 = 7
            goto L_0x03e5
        L_0x007f:
            int r1 = android.view.ViewConfiguration.getJumpTapTimeout()
            int r1 = r1 >> 16
            r2 = 52147(0xcbb3, float:7.3074E-41)
            int r1 = r1 + r2
            java.lang.String r2 = "킓ᬟ䟙뎮ﹶ⫠ᚏ䅏贯泥⑉ရ峃"
            java.lang.String r1 = m1494((java.lang.String) r2, (int) r1)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x03e4
            r5 = 14
            goto L_0x03e5
        L_0x009d:
            r1 = 64499(0xfbf3, float:9.0382E-41)
            int r2 = android.graphics.Color.argb(r6, r6, r6, r6)
            int r2 = r2 + r1
            java.lang.String r1 = "킌⭈❏⍦㽠㬅㜉㌟༏଻ߔϊῈ᯺០ᎊ澚殔枩掻繣穕癯牣乹䨒䘼䈖帹娭囁勝껛꫿"
            java.lang.String r1 = m1494((java.lang.String) r1, (int) r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x03e4
            goto L_0x03e5
        L_0x00b7:
            int r1 = android.text.TextUtils.lastIndexOf(r2, r7)
            int r1 = -1 - r1
            byte r1 = (byte) r1
            int r2 = android.os.Process.getGidForName(r2)
            int r5 = r5 - r2
            short r2 = (short) r5
            int r5 = android.view.ViewConfiguration.getKeyRepeatTimeout()
            int r5 = r5 >> 16
            int r5 = r5 + -54
            r7 = -22444846(0xfffffffffea984d2, float:-1.1266459E38)
            int r8 = android.view.KeyEvent.getDeadChar(r6, r6)
            int r7 = r7 - r8
            int r6 = android.os.Process.getThreadPriority(r6)
            int r6 = r6 + r4
            int r3 = r6 >> 6
            int r12 = r12 - r3
            java.lang.String r1 = m1496(r1, r2, r5, r7, r12)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x03e4
            r5 = 19
            goto L_0x03e5
        L_0x00ee:
            float r1 = android.util.TypedValue.complexToFraction(r6, r15, r15)
            int r1 = (r1 > r15 ? 1 : (r1 == r15 ? 0 : -1))
            r2 = 54541(0xd50d, float:7.6428E-41)
            int r2 = r2 - r1
            java.lang.String r1 = "킗ֽ窰꾜蒘溺⻤Ϭ磂귂舽Ⰳē"
            java.lang.String r1 = m1494((java.lang.String) r1, (int) r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x03e4
            r5 = 9
            goto L_0x03e5
        L_0x010c:
            int r1 = android.view.ViewConfiguration.getScrollBarSize()
            int r1 = r1 >> r13
            byte r1 = (byte) r1
            int r2 = android.graphics.Color.blue(r6)
            int r2 = -11 - r2
            short r2 = (short) r2
            int r3 = android.view.ViewConfiguration.getScrollDefaultDelay()
            int r3 = r3 >> 16
            int r3 = -54 - r3
            r4 = -22445152(0xfffffffffea983a0, float:-1.1266148E38)
            int r5 = android.graphics.drawable.Drawable.resolveOpacity(r6, r6)
            int r5 = r5 + r4
            int r4 = android.view.ViewConfiguration.getKeyRepeatDelay()
            int r4 = r4 >> 16
            int r8 = r8 - r4
            java.lang.String r1 = m1496(r1, r2, r3, r5, r8)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x03e4
            int r0 = f995
            int r0 = r0 + 101
            int r0 = r0 % 128
            f997 = r0
            r5 = 2
            goto L_0x03e5
        L_0x0149:
            int r1 = android.view.KeyEvent.keyCodeFromString(r2)
            byte r1 = (byte) r1
            float r2 = android.util.TypedValue.complexToFraction(r6, r15, r15)
            int r2 = (r2 > r15 ? 1 : (r2 == r15 ? 0 : -1))
            int r2 = r2 + 53
            short r2 = (short) r2
            int r3 = android.view.KeyEvent.getDeadChar(r6, r6)
            int r3 = -54 - r3
            int r4 = android.view.ViewConfiguration.getKeyRepeatTimeout()
            int r4 = r4 >> 16
            r5 = -22445032(0xfffffffffea98418, float:-1.126627E38)
            int r4 = r4 + r5
            long r5 = android.widget.ExpandableListView.getPackedPositionForGroup(r6)
            int r5 = (r5 > r10 ? 1 : (r5 == r10 ? 0 : -1))
            int r12 = r12 - r5
            java.lang.String r1 = m1496(r1, r2, r3, r4, r12)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x03e4
            int r0 = f995
            int r0 = r0 + 33
            int r0 = r0 % 128
            f997 = r0
            r5 = 15
            goto L_0x03e5
        L_0x0188:
            int r1 = android.graphics.drawable.Drawable.resolveOpacity(r6, r6)
            byte r1 = (byte) r1
            int r3 = android.view.ViewConfiguration.getScrollDefaultDelay()
            int r3 = r3 >> 16
            int r3 = r3 + 126
            short r3 = (short) r3
            int r4 = android.text.TextUtils.getOffsetAfter(r2, r6)
            int r4 = -54 - r4
            r5 = -22445055(0xfffffffffea98401, float:-1.1266247E38)
            int r8 = android.view.MotionEvent.axisFromString(r2)
            int r5 = r5 - r8
            r8 = -1237376524(0xffffffffb63f21f4, float:-2.8480981E-6)
            int r2 = android.text.TextUtils.lastIndexOf(r2, r7, r6)
            int r2 = r2 + r8
            java.lang.String r1 = m1496(r1, r3, r4, r5, r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x03e4
            r5 = 12
            goto L_0x03e5
        L_0x01be:
            float r1 = android.media.AudioTrack.getMaxVolume()
            int r1 = (r1 > r15 ? 1 : (r1 == r15 ? 0 : -1))
            int r1 = 2004 - r1
            java.lang.String r2 = "킗흣?쟂쿠﹘雜麁蚣赻딍봇ꗫ궁喪屄䐞䳑瓥粙捅歳ጷ"
            java.lang.String r1 = m1494((java.lang.String) r2, (int) r1)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x03e4
            r5 = 10
            goto L_0x03e5
        L_0x01da:
            int r1 = android.view.ViewConfiguration.getScrollBarFadeDuration()
            int r1 = r1 >> 16
            byte r1 = (byte) r1
            int r3 = android.view.ViewConfiguration.getMinimumFlingVelocity()
            int r3 = r3 >> 16
            int r3 = r3 + 39
            short r3 = (short) r3
            r4 = -16777270(0xfffffffffeffffca, float:-1.7014064E38)
            int r5 = android.graphics.Color.rgb(r6, r6, r6)
            int r4 = r4 - r5
            int r5 = android.view.ViewConfiguration.getTapTimeout()
            int r5 = r5 >> 16
            r7 = -22445067(0xfffffffffea983f5, float:-1.1266235E38)
            int r5 = r5 + r7
            int r2 = android.text.TextUtils.getOffsetAfter(r2, r6)
            int r2 = r2 + r8
            java.lang.String r1 = m1496(r1, r3, r4, r5, r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            r0 = r0 ^ r14
            if (r0 == 0) goto L_0x0212
            goto L_0x03e4
        L_0x0212:
            r5 = 11
            goto L_0x03e5
        L_0x0216:
            char r1 = android.text.AndroidCharacter.getMirror(r7)
            int r7 = r7 - r1
            byte r1 = (byte) r7
            long r3 = android.os.SystemClock.uptimeMillis()
            int r3 = (r3 > r10 ? 1 : (r3 == r10 ? 0 : -1))
            r4 = 5
            int r3 = r3 + r4
            short r3 = (short) r3
            int r2 = android.text.TextUtils.indexOf(r2, r2)
            int r2 = -54 - r2
            r4 = -22444953(0xfffffffffea98467, float:-1.126635E38)
            int r5 = android.graphics.Color.red(r6)
            int r4 = r4 - r5
            r5 = -1220599308(0xffffffffb73f21f4, float:-1.13923925E-5)
            int r6 = android.graphics.Color.rgb(r6, r6, r6)
            int r6 = r6 + r5
            java.lang.String r1 = m1496(r1, r3, r2, r4, r6)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x03e4
            r5 = r16
            goto L_0x03e5
        L_0x024d:
            int r1 = android.graphics.ImageFormat.getBitsPerPixel(r6)
            int r1 = -1 - r1
            byte r1 = (byte) r1
            int r3 = android.view.KeyEvent.getMaxKeyCode()
            int r3 = r3 >> 16
            int r3 = -36 - r3
            short r3 = (short) r3
            int r4 = android.graphics.Color.blue(r6)
            int r4 = -54 - r4
            r5 = -22444937(0xfffffffffea98477, float:-1.1266366E38)
            int r2 = android.text.TextUtils.indexOf(r2, r2)
            int r2 = r2 + r5
            int r5 = android.widget.ExpandableListView.getPackedPositionGroup(r10)
            int r5 = r5 + r12
            java.lang.String r1 = m1496(r1, r3, r4, r2, r5)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x03e4
            r5 = 17
            goto L_0x03e5
        L_0x0282:
            int r1 = android.view.View.MeasureSpec.getSize(r6)
            byte r1 = (byte) r1
            int r3 = android.view.KeyEvent.keyCodeFromString(r2)
            int r3 = -67 - r3
            short r3 = (short) r3
            int r2 = android.text.TextUtils.getTrimmedLength(r2)
            int r2 = -54 - r2
            int r4 = android.view.ViewConfiguration.getScrollBarFadeDuration()
            int r4 = r4 >> 16
            r5 = -22445132(0xfffffffffea983b4, float:-1.1266169E38)
            int r5 = r5 - r4
            long r6 = android.view.ViewConfiguration.getZoomControlsTimeout()
            int r4 = (r6 > r10 ? 1 : (r6 == r10 ? 0 : -1))
            r6 = -1237376543(0xffffffffb63f21e1, float:-2.8480938E-6)
            int r4 = r4 + r6
            java.lang.String r1 = m1496(r1, r3, r2, r5, r4)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x03e4
            r5 = 4
            goto L_0x03e5
        L_0x02b9:
            r1 = 46601(0xb609, float:6.5302E-41)
            int r2 = android.text.TextUtils.getCapsMode(r2, r6, r6)
            int r1 = r1 - r2
            java.lang.String r2 = "킘暢베ࢉ庐钚⪄想뛡쳅˙"
            java.lang.String r1 = m1494((java.lang.String) r2, (int) r1)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            r0 = r0 ^ r14
            if (r0 == r14) goto L_0x03e4
            r5 = r13
            goto L_0x03e5
        L_0x02d5:
            int r1 = android.view.ViewConfiguration.getScrollBarFadeDuration()
            int r1 = r1 >> 16
            byte r1 = (byte) r1
            int r5 = android.text.TextUtils.indexOf(r2, r2, r6, r6)
            int r5 = 71 - r5
            short r5 = (short) r5
            int r8 = android.view.ViewConfiguration.getTapTimeout()
            int r8 = r8 >> 16
            int r8 = r8 + -54
            r10 = -22445119(0xfffffffffea983c1, float:-1.1266182E38)
            int r7 = android.text.TextUtils.lastIndexOf(r2, r7)
            int r10 = r10 - r7
            int r2 = android.text.TextUtils.getOffsetAfter(r2, r6)
            int r12 = r12 - r2
            java.lang.String r1 = m1496(r1, r5, r8, r10, r12)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x03e4
            int r0 = f995
            int r0 = r0 + 23
            int r1 = r0 % 128
            f997 = r1
            r1 = 2
            int r0 = r0 % r1
            if (r0 != 0) goto L_0x0313
            r3 = r4
        L_0x0313:
            r5 = r3
            goto L_0x03e5
        L_0x0316:
            int r1 = android.graphics.drawable.Drawable.resolveOpacity(r6, r6)
            byte r1 = (byte) r1
            float r3 = android.media.AudioTrack.getMaxVolume()
            int r3 = (r3 > r15 ? 1 : (r3 == r15 ? 0 : -1))
            int r3 = r3 + 16
            short r3 = (short) r3
            int r4 = android.text.TextUtils.getOffsetAfter(r2, r6)
            int r4 = r4 + -54
            r5 = -22445096(0xfffffffffea983d8, float:-1.1266205E38)
            char r6 = android.text.AndroidCharacter.getMirror(r7)
            int r5 = r5 - r6
            int r2 = android.os.Process.getGidForName(r2)
            r6 = -1237376543(0xffffffffb63f21e1, float:-2.8480938E-6)
            int r2 = r6 - r2
            java.lang.String r1 = m1496(r1, r3, r4, r5, r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x03e4
            r5 = 3
            goto L_0x03e5
        L_0x034c:
            r1 = 33426(0x8292, float:4.684E-41)
            int r2 = android.text.TextUtils.lastIndexOf(r2, r7, r6)
            int r1 = r1 - r2
            java.lang.String r2 = "킈刬햋圓?屢?䊲쐰䞜줔䳶"
            java.lang.String r1 = m1494((java.lang.String) r2, (int) r1)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x03e4
            int r0 = f995
            int r0 = r0 + 53
            int r0 = r0 % 128
            f997 = r0
            r5 = 18
            goto L_0x03e5
        L_0x0370:
            int r1 = android.view.ViewConfiguration.getScrollBarSize()
            int r1 = r1 >> r13
            byte r1 = (byte) r1
            r3 = -16777222(0xfffffffffefffffa, float:-1.7014112E38)
            int r4 = android.graphics.Color.rgb(r6, r6, r6)
            int r3 = r3 - r4
            short r3 = (short) r3
            int r4 = android.text.TextUtils.indexOf(r2, r7)
            int r4 = -55 - r4
            int r5 = android.view.ViewConfiguration.getMaximumFlingVelocity()
            int r5 = r5 >> 16
            r8 = -22445174(0xfffffffffea9838a, float:-1.1266126E38)
            int r5 = r5 + r8
            r8 = -1237376531(0xffffffffb63f21ed, float:-2.8480965E-6)
            int r2 = android.text.TextUtils.lastIndexOf(r2, r7, r6)
            int r8 = r8 - r2
            java.lang.String r1 = m1496(r1, r3, r4, r5, r8)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x03e4
            r5 = r6
            goto L_0x03e5
        L_0x03a7:
            int r1 = android.os.Process.myTid()
            int r1 = r1 >> 22
            byte r1 = (byte) r1
            char r3 = android.text.AndroidCharacter.getMirror(r7)
            int r3 = 59 - r3
            short r3 = (short) r3
            float r4 = android.media.AudioTrack.getMaxVolume()
            int r4 = (r4 > r15 ? 1 : (r4 == r15 ? 0 : -1))
            int r4 = -53 - r4
            r5 = -22445159(0xfffffffffea98399, float:-1.1266141E38)
            int r2 = android.text.TextUtils.lastIndexOf(r2, r7, r6, r6)
            int r5 = r5 - r2
            int r2 = android.view.ViewConfiguration.getKeyRepeatDelay()
            int r2 = r2 >> 16
            int r2 = r2 + r8
            java.lang.String r1 = m1496(r1, r3, r4, r5, r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x03e4
            int r0 = f997
            int r0 = r0 + 49
            int r0 = r0 % 128
            f995 = r0
            r5 = r14
            goto L_0x03e5
        L_0x03e4:
            r5 = r9
        L_0x03e5:
            switch(r5) {
                case 0: goto L_0x0417;
                case 1: goto L_0x0414;
                case 2: goto L_0x0411;
                case 3: goto L_0x040e;
                case 4: goto L_0x040b;
                case 5: goto L_0x0408;
                case 6: goto L_0x0408;
                case 7: goto L_0x0405;
                case 8: goto L_0x0402;
                case 9: goto L_0x03ff;
                case 10: goto L_0x03fc;
                case 11: goto L_0x03f9;
                case 12: goto L_0x03f6;
                case 13: goto L_0x03f3;
                case 14: goto L_0x03f0;
                case 15: goto L_0x03f0;
                case 16: goto L_0x03ed;
                case 17: goto L_0x03ed;
                case 18: goto L_0x03ea;
                case 19: goto L_0x03ea;
                default: goto L_0x03e8;
            }
        L_0x03e8:
            r0 = 0
            return r0
        L_0x03ea:
            java.lang.Class<com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.VastActivity> r0 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.VastActivity.class
            return r0
        L_0x03ed:
            java.lang.Class<com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.staticrenderer.StaticAdActivity> r0 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.staticrenderer.StaticAdActivity.class
            return r0
        L_0x03f0:
            java.lang.Class<com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.MraidActivity> r0 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.MraidActivity.class
            return r0
        L_0x03f3:
            java.lang.Class<com.moloco.sdk.publisher.RewardedInterstitialAdShowListener> r0 = com.moloco.sdk.publisher.RewardedInterstitialAdShowListener.class
            return r0
        L_0x03f6:
            java.lang.Class<com.moloco.sdk.publisher.RewardedInterstitialAd> r0 = com.moloco.sdk.publisher.RewardedInterstitialAd.class
            return r0
        L_0x03f9:
            java.lang.Class<com.moloco.sdk.publisher.MediationInfo> r0 = com.moloco.sdk.publisher.MediationInfo.class
            return r0
        L_0x03fc:
            java.lang.Class<com.moloco.sdk.publisher.InterstitialAdShowListener> r0 = com.moloco.sdk.publisher.InterstitialAdShowListener.class
            return r0
        L_0x03ff:
            java.lang.Class<com.moloco.sdk.publisher.InterstitialAd> r0 = com.moloco.sdk.publisher.InterstitialAd.class
            return r0
        L_0x0402:
            java.lang.Class<com.moloco.sdk.publisher.FullscreenAd> r0 = com.moloco.sdk.publisher.FullscreenAd.class
            return r0
        L_0x0405:
            java.lang.Class<com.moloco.sdk.publisher.BannerAdShowListener> r0 = com.moloco.sdk.publisher.BannerAdShowListener.class
            return r0
        L_0x0408:
            java.lang.Class<com.moloco.sdk.publisher.Banner> r0 = com.moloco.sdk.publisher.Banner.class
            return r0
        L_0x040b:
            java.lang.Class<com.moloco.sdk.publisher.AdShowListener> r0 = com.moloco.sdk.publisher.AdShowListener.class
            return r0
        L_0x040e:
            java.lang.Class<com.moloco.sdk.publisher.AdFormatType> r0 = com.moloco.sdk.publisher.AdFormatType.class
            return r0
        L_0x0411:
            java.lang.Class<com.moloco.sdk.publisher.MolocoAd> r0 = com.moloco.sdk.publisher.MolocoAd.class
            return r0
        L_0x0414:
            java.lang.Class<com.moloco.sdk.publisher.Moloco> r0 = com.moloco.sdk.publisher.Moloco.class
            return r0
        L_0x0417:
            java.lang.Class<com.moloco.sdk.publisher.init.MolocoInitParams> r0 = com.moloco.sdk.publisher.init.MolocoInitParams.class
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.bs.m1501(java.lang.String):java.lang.Class");
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    private static String m1496(byte b2, short s, int i, int i2, int i3) {
        String obj;
        synchronized (k.f2855) {
            try {
                StringBuilder sb = new StringBuilder();
                int i4 = f999;
                int i5 = i + i4;
                int i6 = 0;
                if (i5 == -1) {
                    i6 = 1;
                }
                if (i6 != 0) {
                    byte[] bArr = f998;
                    if (bArr != null) {
                        i5 = (byte) (bArr[f1000 + i2] + i4);
                    } else {
                        i5 = (short) (f1002[f1000 + i2] + i4);
                    }
                }
                if (i5 > 0) {
                    k.f2858 = ((i2 + i5) - 2) + f1000 + i6;
                    k.f2856 = b2;
                    char c = (char) (i3 + f1001);
                    k.f2859 = c;
                    sb.append(c);
                    k.f2857 = k.f2859;
                    k.f2860 = 1;
                    while (k.f2860 < i5) {
                        byte[] bArr2 = f998;
                        if (bArr2 != null) {
                            int i7 = k.f2858;
                            k.f2858 = i7 - 1;
                            k.f2859 = (char) (k.f2857 + (((byte) (bArr2[i7] + s)) ^ k.f2856));
                        } else {
                            short[] sArr = f1002;
                            int i8 = k.f2858;
                            k.f2858 = i8 - 1;
                            k.f2859 = (char) (k.f2857 + (((short) (sArr[i8] + s)) ^ k.f2856));
                        }
                        sb.append(k.f2859);
                        k.f2857 = k.f2859;
                        k.f2860++;
                    }
                }
                obj = sb.toString();
            } finally {
            }
        }
        return obj;
    }
}
