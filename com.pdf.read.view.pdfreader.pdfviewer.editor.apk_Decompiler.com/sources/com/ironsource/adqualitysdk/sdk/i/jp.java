package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.Color;
import android.graphics.ImageFormat;
import android.os.Process;
import android.text.TextUtils;
import android.view.ViewConfiguration;
import android.webkit.WebView;

public final class jp {

    /* renamed from: ﻏ  reason: contains not printable characters */
    private static int f2764 = 1;

    /* renamed from: ﻐ  reason: contains not printable characters */
    private static int[] f2765 = {481618742, -1992493149, -1543981164, 2137764664, 909590099, -159416780, -1952219431, -892850102, 511220144, -1578360094, -666249927, 1908781044, -1479897535, -1760740347, 466408711, -2043762378, -1458578909, 2141109333};

    /* renamed from: ｋ  reason: contains not printable characters */
    private static int f2766;

    /* renamed from: ﾇ  reason: contains not printable characters */
    private static dl f2767;

    /* renamed from: ﻛ  reason: contains not printable characters */
    private final boolean f2768;

    /* renamed from: ﾒ  reason: contains not printable characters */
    private final String f2769;

    public jp(String str, boolean z) {
        this.f2769 = str;
        this.f2768 = z;
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    private String m3727() {
        String replace;
        String intern;
        String r8;
        f2766 = (f2764 + 69) % 128;
        String r5 = f2767.m2731();
        try {
            r5 = r5.replace(m3731(new int[]{-1391708161, 1543160593, 1542168729, 1469155789, 414217413, 370187654, -424331145, 1391160371, 459907415, 1858228775}, 20 - (ViewConfiguration.getZoomControlsTimeout() > 0 ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0 ? 0 : -1))).intern(), m3732()).replace(m3731(new int[]{-1703012173, 437792301, 1353744754, -827507533, -532477314, 396514407, 575067373, 1871828301}, 13 - (ViewConfiguration.getDoubleTapTimeout() >> 16)).intern(), f2767.m2733());
            if (this.f2768) {
                int i = f2766 + 21;
                f2764 = i % 128;
                if (i % 2 == 0) {
                    intern = m3731(new int[]{-459371356, 1131659677, -1044885616, 879201657, -1351254707, 560875220}, 103 >> TextUtils.indexOf("", 'G')).intern();
                    r8 = f2767.m2732();
                } else {
                    intern = m3731(new int[]{-459371356, 1131659677, -1044885616, 879201657, -1351254707, 560875220}, TextUtils.indexOf("", '0') + 13).intern();
                    r8 = f2767.m2732();
                }
                replace = r5.replace(intern, r8);
            } else {
                replace = r5.replace(m3731(new int[]{-459371356, 1131659677, -1044885616, 879201657, -1351254707, 560875220}, 12 - (ViewConfiguration.getPressedStateDuration() >> 16)).intern(), "");
            }
            String replace2 = replace.replace(m3731(new int[]{-1703012173, 437792301, 1618068520, 83758290, -122614866, -2006595252, -1351254707, 560875220}, 15 - ImageFormat.getBitsPerPixel(0)).intern(), this.f2769);
            f2766 = (f2764 + 15) % 128;
            return replace2;
        } catch (Throwable th) {
            String intern2 = m3731(new int[]{1730225077, -1054717173, 166300695, -948343902, 716255996, 470723579, -1553951824, 1374230367, 1920944411, -1717524408}, 18 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0 ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0 ? 0 : -1))).intern();
            StringBuilder sb = new StringBuilder();
            sb.append(m3731(new int[]{2106615906, -1664464282, -56817269, 1493860791, -1946981590, 634445952, -1479632753, -259144010, 1208914898, 2008353439, -1868778903, -612075272}, Process.getGidForName("") + 25).intern());
            sb.append(th.getLocalizedMessage());
            n.m3961(intern2, sb.toString());
            return r5;
        }
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    public static /* synthetic */ String m3728(jp jpVar) {
        f2766 = (f2764 + 119) % 128;
        String r2 = jpVar.m3730();
        int i = f2764 + 93;
        f2766 = i % 128;
        if (i % 2 != 0) {
            int i2 = 21 / 0;
        }
        return r2;
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    private String m3730() {
        f2766 = (f2764 + 49) % 128;
        String r0 = ic.m3411(m3727().getBytes());
        int i = f2766 + 23;
        f2764 = i % 128;
        if (i % 2 == 0) {
            int i2 = 79 / 0;
        }
        return r0;
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    public final void m3733(final WebView webView) {
        try {
            s.m4065(new it() {
                /* renamed from: ﾒ  reason: contains not printable characters */
                public final void m3734() {
                    final String r0 = jp.m3728(jp.this);
                    s.m4070(new it() {
                        /* renamed from: ﾒ  reason: contains not printable characters */
                        public final void m3735() {
                            kh.m3918(webView, r0);
                        }
                    });
                }
            });
            f2764 = (f2766 + 31) % 128;
        } catch (Exception e) {
            String intern = m3731(new int[]{1730225077, -1054717173, 166300695, -948343902, 716255996, 470723579, -1553951824, 1374230367, 1920944411, -1717524408}, 17 - (ViewConfiguration.getEdgeSlop() >> 16)).intern();
            StringBuilder sb = new StringBuilder();
            sb.append(m3731(new int[]{2106615906, -1664464282, -56817269, 1493860791, 1191023041, 1135828305, -1975227241, -1923634356, 20172812, 1460068266, -148649119, 1014286643, 1228306089, 2132832352, 923780387, 342093958}, 31 - Color.red(0)).intern());
            sb.append(e.getLocalizedMessage());
            n.m3961(intern, sb.toString());
        }
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    public static void m3729(dl dlVar) {
        int i = (f2764 + 47) % 128;
        f2766 = i;
        f2767 = dlVar;
        f2764 = (i + 43) % 128;
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    private static String m3732() {
        int i = f2766 + 25;
        f2764 = i % 128;
        if (i % 2 != 0) {
            return as.m541().m552().m528();
        }
        as.m541().m552().m528();
        throw null;
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    private static String m3731(int[] iArr, int i) {
        String str;
        synchronized (d.f1608) {
            try {
                char[] cArr = new char[4];
                char[] cArr2 = new char[(iArr.length << 1)];
                int[] iArr2 = (int[]) f2765.clone();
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
