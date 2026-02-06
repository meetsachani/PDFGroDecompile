package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.Color;
import com.ironsource.adqualitysdk.sdk.i.bg;
import io.presage.Presage;
import io.presage.interstitial.PresageInterstitial;
import io.presage.interstitial.PresageInterstitialCallback;
import io.presage.interstitial.optinvideo.PresageOptinVideo;
import io.presage.interstitial.optinvideo.PresageOptinVideoCallback;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class cb extends bg {

    /* renamed from: ﱡ  reason: contains not printable characters */
    private static int f1195 = 1;

    /* renamed from: ﺙ  reason: contains not printable characters */
    private static int f1196;

    /* renamed from: ﻐ  reason: contains not printable characters */
    private static boolean f1197 = true;

    /* renamed from: ﻛ  reason: contains not printable characters */
    private static char[] f1198 = {202, 208, 143, 209, 211, 198, 212, 194, 200, 207, 213, 205, 214, 170, 162, 196, 215, 218, 176, 177, 164, 195, 204, 183, 197, 179, 216, 206, 142, 199, 201, 165, 174};

    /* renamed from: ｋ  reason: contains not printable characters */
    private static boolean f1199 = true;

    /* renamed from: ﾇ  reason: contains not printable characters */
    private static int f1200 = 97;

    /* renamed from: ﾒ  reason: contains not printable characters */
    private static char[] f1201 = {':', 'n', 'e', 'f', 'V', 'R', 'k', 'n', 'o', 'o', 'n', 'v', 'q', 'l', 'N', 'O', 'q', 'k', 'l', 'j', 'd', 'f', 'I', 'K', 'k', 'q', 'l', 'k', 'r', 's', 'n', 'n', 'n', 'e', 'f', 'M', ';', '[', 'q', 'l', 'k', 'r', 's', 'n', '<', 'v', 'n', 'o', 'o', 'n', 'k', 'R', 'V', 'f', 'e', 'n', 'n', 'n', 's', 'r', 'k', 'l', 'q', '[', '<', 'v', 'n', 'o', 'o', 'n', 'k', 'R', 'V', 'f', 'e', 'n', 'n', 'n', 's', 'r', 'k', 'l', 'q', '[', 'Y', '_', '0', 'j', 'l', 'k', 'a', 'Z', 'f', ')', '\\', 'f', 'd', 'j', 'l', 'k', 'a', ']', 'g', '7', 'Y', 'S', 'R', 'T', 'h', 'g', 'j', '9', 's', 'j', 'g', 'h', 'd', 'f', 'f', 'l', 'b', 'a', 'k', 'l', 'j', 'd', 'f', 'W', '[', '5', 'o', 'l', 'l', '^', '[', 'q', 'l', 'k', 'r', 's', 'n', 'n', 'n', 'e', 'f', 'W', 'R', 'f', 'l', 'g', 'a', 'b', '9', 'l', 'l', 'a', '_', 'r', 'n', 'k', 'b', '_', 'f', 'd', 'j', 'Y', 'R', 'f', 'l', 'g', 'a', 'b', 'g', '0'};

    public cb(String str) {
        super(str);
    }

    /* renamed from: ﮐ  reason: contains not printable characters */
    public static /* synthetic */ Presage m1971() {
        int i = f1196 + 65;
        f1195 = i % 128;
        if (i % 2 != 0) {
            return m1972();
        }
        m1972();
        throw null;
    }

    /* renamed from: ﱡ  reason: contains not printable characters */
    private static Presage m1972() {
        int i = f1196 + 51;
        f1195 = i % 128;
        if (i % 2 != 0) {
            Presage instance = Presage.getInstance();
            f1196 = (f1195 + 117) % 128;
            return instance;
        }
        Presage.getInstance();
        throw null;
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    private static void m1974(PresageInterstitial presageInterstitial, PresageInterstitialCallback presageInterstitialCallback) {
        f1196 = (f1195 + 95) % 128;
        presageInterstitial.setInterstitialCallback(presageInterstitialCallback);
        f1195 = (f1196 + 61) % 128;
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    public static /* synthetic */ void m1976(PresageInterstitial presageInterstitial, PresageInterstitialCallback presageInterstitialCallback) {
        f1195 = (f1196 + 99) % 128;
        m1974(presageInterstitial, presageInterstitialCallback);
        f1195 = (f1196 + 83) % 128;
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    public static /* synthetic */ void m1978(PresageOptinVideo presageOptinVideo, PresageOptinVideoCallback presageOptinVideoCallback) {
        int i = f1195 + 9;
        f1196 = i % 128;
        int i2 = i % 2;
        m1977(presageOptinVideo, presageOptinVideoCallback);
        if (i2 == 0) {
            int i3 = f1195 + 27;
            f1196 = i3 % 128;
            if (i3 % 2 != 0) {
                int i4 = 46 / 0;
                return;
            }
            return;
        }
        throw null;
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    public final Map<String, bg.b> m1979() {
        HashMap hashMap = new HashMap();
        hashMap.put(m1973(false, new int[]{111, 18, 0, 6}, "\u0001\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u0000\u0000\u0001\u0000\u0000\u0000\u0000\u0000\u0001").intern(), new bg.b() {
            /* renamed from: ﾒ  reason: contains not printable characters */
            public final Object m1983(List<Object> list, ch chVar) {
                return cb.m1971();
            }
        });
        hashMap.put(m1973(false, new int[]{129, 23, 0, 1}, "\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0000\u0000\u0001\u0000").intern(), new bg.b() {
            /* renamed from: ﾒ  reason: contains not printable characters */
            public final Object m1984(List<Object> list, ch chVar) {
                cb.m1976((PresageInterstitial) list.get(0), (PresageInterstitialCallback) list.get(1));
                return null;
            }
        });
        hashMap.put(m1973(false, new int[]{152, 21, 0, 0}, "\u0001\u0000\u0001\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u0000\u0000\u0001\u0000\u0000").intern(), new bg.b() {
            /* renamed from: ﾒ  reason: contains not printable characters */
            public final Object m1985(List<Object> list, ch chVar) {
                cb.m1978((PresageOptinVideo) list.get(0), (PresageOptinVideoCallback) list.get(1));
                return null;
            }
        });
        int i = f1196 + 117;
        f1195 = i % 128;
        if (i % 2 != 0) {
            return hashMap;
        }
        throw null;
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:12:0x006e, code lost:
        r3 = 3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x00af, code lost:
        if ((!r15.equals(m1973(true, new int[]{86, 7, 0, 5}, "\u0001\u0000\u0000\u0001\u0000\u0001\u0000").intern())) != true) goto L_0x01b8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:31:0x011d, code lost:
        r3 = 0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:47:0x01b6, code lost:
        if (r15.equals(m1973(true, new int[]{103, 8, 0, 4}, "\u0001\u0000\u0001\u0001\u0000\u0000\u0001\u0000").intern()) != false) goto L_0x01b8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:48:0x01b8, code lost:
        switch(r3) {
            case 0: goto L_0x01e6;
            case 1: goto L_0x01e6;
            case 2: goto L_0x01e3;
            case 3: goto L_0x01e3;
            case 4: goto L_0x01e0;
            case 5: goto L_0x01d1;
            case 6: goto L_0x01ce;
            case 7: goto L_0x01cb;
            case 8: goto L_0x01c8;
            case 9: goto L_0x01c5;
            case 10: goto L_0x01c2;
            case 11: goto L_0x01bf;
            case 12: goto L_0x01bc;
            default: goto L_0x01bb;
        };
     */
    /* JADX WARNING: Code restructure failed: missing block: B:49:0x01bb, code lost:
        return null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:50:0x01bc, code lost:
        return io.presage.common.AdConfig.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:51:0x01bf, code lost:
        return io.presage.common.network.models.RewardItem.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:52:0x01c2, code lost:
        return io.presage.interstitial.optinvideo.PresageOptinVideoCallback.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:53:0x01c5, code lost:
        return io.presage.interstitial.optinvideo.PresageOptinVideo.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:54:0x01c8, code lost:
        return io.presage.interstitial.PresageInterstitialCallback.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:55:0x01cb, code lost:
        return io.presage.interstitial.PresageInterstitial.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:56:0x01ce, code lost:
        return io.presage.common.PresageSdk.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:57:0x01d1, code lost:
        r15 = io.presage.Presage.class;
        r0 = f1196 + 49;
        f1195 = r0 % 128;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:58:0x01dc, code lost:
        if ((r0 % 2) == 0) goto L_0x01df;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:59:0x01de, code lost:
        return r15;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:60:0x01df, code lost:
        throw null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:61:0x01e0, code lost:
        return com.ogury.sdk.Ogury.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:62:0x01e3, code lost:
        return io.presage.interstitial.ui.InterstitialActivity.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:63:0x01e6, code lost:
        return io.presage.interstitial.InterstitialActivity.class;
     */
    /* renamed from: ｋ  reason: contains not printable characters */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Class m1980(java.lang.String r15) {
        /*
            r14 = this;
            int r0 = f1196
            int r0 = r0 + 105
            int r1 = r0 % 128
            f1195 = r1
            r1 = 2
            int r0 = r0 % r1
            r2 = 0
            if (r0 == 0) goto L_0x01e9
            int r0 = r15.hashCode()
            r3 = 12
            r4 = 44
            r5 = 4
            r6 = 7
            r7 = 22
            r8 = 3
            r9 = 10
            r10 = 8
            r11 = 1
            r12 = 0
            r13 = -1
            switch(r0) {
                case -2101347995: goto L_0x01a2;
                case -1907784110: goto L_0x017f;
                case -1704786309: goto L_0x015b;
                case -938422005: goto L_0x013b;
                case -610604286: goto L_0x0120;
                case -126768170: goto L_0x0101;
                case 76142724: goto L_0x00e7;
                case 698887547: goto L_0x00cd;
                case 1067648736: goto L_0x00b3;
                case 1346371759: goto L_0x0099;
                case 1871097647: goto L_0x0074;
                case 2109755994: goto L_0x004b;
                case 2128976055: goto L_0x0027;
                default: goto L_0x0024;
            }
        L_0x0024:
            r3 = r13
            goto L_0x01b8
        L_0x0027:
            float r0 = android.media.AudioTrack.getMinVolume()
            r3 = 0
            int r0 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            int r0 = 127 - r0
            java.lang.String r3 = ""
            java.lang.String r0 = m1975(r2, r2, r0, r3)
            java.lang.String r0 = r0.intern()
            boolean r15 = r15.equals(r0)
            if (r15 == 0) goto L_0x0024
            int r15 = f1196
            int r15 = r15 + 43
            int r15 = r15 % 128
            f1195 = r15
            r3 = r9
            goto L_0x01b8
        L_0x004b:
            int r0 = android.view.ViewConfiguration.getTapTimeout()
            int r0 = r0 >> 16
            int r0 = 127 - r0
            java.lang.String r3 = ""
            java.lang.String r0 = m1975(r2, r2, r0, r3)
            java.lang.String r0 = r0.intern()
            boolean r15 = r15.equals(r0)
            if (r15 == 0) goto L_0x0024
            int r15 = f1195
            int r15 = r15 + 43
            int r0 = r15 % 128
            f1196 = r0
            int r15 = r15 % r1
            if (r15 == 0) goto L_0x0071
        L_0x006e:
            r3 = r8
            goto L_0x01b8
        L_0x0071:
            r3 = r1
            goto L_0x01b8
        L_0x0074:
            r0 = 64
            int[] r0 = new int[]{r0, r7, r12, r12}
            java.lang.String r3 = "\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0000\u0000"
            java.lang.String r0 = m1973(r11, r0, r3)
            java.lang.String r0 = r0.intern()
            boolean r15 = r15.equals(r0)
            if (r15 == 0) goto L_0x0024
            int r15 = f1196
            int r15 = r15 + 77
            int r15 = r15 % 128
            f1195 = r15
            int r15 = r15 + 113
            int r15 = r15 % 128
            f1196 = r15
            goto L_0x006e
        L_0x0099:
            r0 = 86
            r3 = 5
            int[] r0 = new int[]{r0, r6, r12, r3}
            java.lang.String r4 = "\u0001\u0000\u0000\u0001\u0000\u0001\u0000"
            java.lang.String r0 = m1973(r11, r0, r4)
            java.lang.String r0 = r0.intern()
            boolean r15 = r15.equals(r0)
            r15 = r15 ^ r11
            if (r15 == r11) goto L_0x0024
            goto L_0x01b8
        L_0x00b3:
            int r0 = android.view.ViewConfiguration.getWindowTouchSlop()
            int r0 = r0 >> r10
            int r0 = r0 + 127
            java.lang.String r3 = ""
            java.lang.String r0 = m1975(r2, r2, r0, r3)
            java.lang.String r0 = r0.intern()
            boolean r15 = r15.equals(r0)
            if (r15 == 0) goto L_0x0024
            r3 = r10
            goto L_0x01b8
        L_0x00cd:
            int r0 = android.view.ViewConfiguration.getWindowTouchSlop()
            int r0 = r0 >> r10
            int r0 = 127 - r0
            java.lang.String r3 = ""
            java.lang.String r0 = m1975(r2, r2, r0, r3)
            java.lang.String r0 = r0.intern()
            boolean r15 = r15.equals(r0)
            if (r15 == 0) goto L_0x0024
            r3 = r6
            goto L_0x01b8
        L_0x00e7:
            int r0 = android.graphics.drawable.Drawable.resolveOpacity(r12, r12)
            int r0 = r0 + 127
            java.lang.String r3 = ""
            java.lang.String r0 = m1975(r2, r2, r0, r3)
            java.lang.String r0 = r0.intern()
            boolean r15 = r15.equals(r0)
            r15 = r15 ^ r11
            if (r15 == r11) goto L_0x0024
            r3 = r5
            goto L_0x01b8
        L_0x0101:
            int[] r0 = new int[]{r12, r4, r12, r3}
            java.lang.String r3 = "\u0000\u0001\u0000\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0000\u0001\u0000\u0000\u0001\u0000\u0000\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0001"
            java.lang.String r0 = m1973(r12, r0, r3)
            java.lang.String r0 = r0.intern()
            boolean r15 = r15.equals(r0)
            if (r15 == 0) goto L_0x0024
            int r15 = f1195
            int r15 = r15 + 95
            int r15 = r15 % 128
            f1196 = r15
        L_0x011d:
            r3 = r12
            goto L_0x01b8
        L_0x0120:
            int r0 = android.os.Process.myPid()
            int r0 = r0 >> r7
            int r0 = r0 + 127
            java.lang.String r3 = ""
            java.lang.String r0 = m1975(r2, r2, r0, r3)
            java.lang.String r0 = r0.intern()
            boolean r15 = r15.equals(r0)
            if (r15 == 0) goto L_0x0024
            r3 = 11
            goto L_0x01b8
        L_0x013b:
            r0 = 93
            int[] r0 = new int[]{r0, r9, r12, r10}
            java.lang.String r3 = "\u0001\u0000\u0000\u0000\u0000\u0000\u0001\u0000\u0001\u0001"
            java.lang.String r0 = m1973(r11, r0, r3)
            java.lang.String r0 = r0.intern()
            boolean r15 = r15.equals(r0)
            if (r15 == 0) goto L_0x0024
            int r15 = f1196
            int r15 = r15 + 83
            int r15 = r15 % 128
            f1195 = r15
            r3 = 6
            goto L_0x01b8
        L_0x015b:
            r0 = 20
            int[] r0 = new int[]{r4, r0, r12, r0}
            java.lang.String r3 = "\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0001"
            java.lang.String r0 = m1973(r11, r0, r3)
            java.lang.String r0 = r0.intern()
            boolean r15 = r15.equals(r0)
            if (r15 == 0) goto L_0x0024
            int r15 = f1195
            int r15 = r15 + 87
            int r0 = r15 % 128
            f1196 = r0
            int r15 = r15 % r1
            if (r15 == 0) goto L_0x017d
            goto L_0x011d
        L_0x017d:
            r3 = r11
            goto L_0x01b8
        L_0x017f:
            int r0 = android.view.ViewConfiguration.getMaximumFlingVelocity()
            int r0 = r0 >> 16
            int r0 = 127 - r0
            java.lang.String r3 = ""
            java.lang.String r0 = m1975(r2, r2, r0, r3)
            java.lang.String r0 = r0.intern()
            boolean r15 = r15.equals(r0)
            if (r15 == 0) goto L_0x0024
            int r15 = f1195
            int r15 = r15 + 33
            int r15 = r15 % 128
            f1196 = r15
            r3 = 9
            goto L_0x01b8
        L_0x01a2:
            r0 = 103(0x67, float:1.44E-43)
            int[] r0 = new int[]{r0, r10, r12, r5}
            java.lang.String r4 = "\u0001\u0000\u0001\u0001\u0000\u0000\u0001\u0000"
            java.lang.String r0 = m1973(r11, r0, r4)
            java.lang.String r0 = r0.intern()
            boolean r15 = r15.equals(r0)
            if (r15 == 0) goto L_0x0024
        L_0x01b8:
            switch(r3) {
                case 0: goto L_0x01e6;
                case 1: goto L_0x01e6;
                case 2: goto L_0x01e3;
                case 3: goto L_0x01e3;
                case 4: goto L_0x01e0;
                case 5: goto L_0x01d1;
                case 6: goto L_0x01ce;
                case 7: goto L_0x01cb;
                case 8: goto L_0x01c8;
                case 9: goto L_0x01c5;
                case 10: goto L_0x01c2;
                case 11: goto L_0x01bf;
                case 12: goto L_0x01bc;
                default: goto L_0x01bb;
            }
        L_0x01bb:
            return r2
        L_0x01bc:
            java.lang.Class<io.presage.common.AdConfig> r15 = io.presage.common.AdConfig.class
            return r15
        L_0x01bf:
            java.lang.Class<io.presage.common.network.models.RewardItem> r15 = io.presage.common.network.models.RewardItem.class
            return r15
        L_0x01c2:
            java.lang.Class<io.presage.interstitial.optinvideo.PresageOptinVideoCallback> r15 = io.presage.interstitial.optinvideo.PresageOptinVideoCallback.class
            return r15
        L_0x01c5:
            java.lang.Class<io.presage.interstitial.optinvideo.PresageOptinVideo> r15 = io.presage.interstitial.optinvideo.PresageOptinVideo.class
            return r15
        L_0x01c8:
            java.lang.Class<io.presage.interstitial.PresageInterstitialCallback> r15 = io.presage.interstitial.PresageInterstitialCallback.class
            return r15
        L_0x01cb:
            java.lang.Class<io.presage.interstitial.PresageInterstitial> r15 = io.presage.interstitial.PresageInterstitial.class
            return r15
        L_0x01ce:
            java.lang.Class<io.presage.common.PresageSdk> r15 = io.presage.common.PresageSdk.class
            return r15
        L_0x01d1:
            java.lang.Class<io.presage.Presage> r15 = io.presage.Presage.class
            int r0 = f1196
            int r0 = r0 + 49
            int r3 = r0 % 128
            f1195 = r3
            int r0 = r0 % r1
            if (r0 == 0) goto L_0x01df
            return r15
        L_0x01df:
            throw r2
        L_0x01e0:
            java.lang.Class<com.ogury.sdk.Ogury> r15 = com.ogury.sdk.Ogury.class
            return r15
        L_0x01e3:
            java.lang.Class<io.presage.interstitial.ui.InterstitialActivity> r15 = io.presage.interstitial.ui.InterstitialActivity.class
            return r15
        L_0x01e6:
            java.lang.Class<io.presage.interstitial.InterstitialActivity> r15 = io.presage.interstitial.InterstitialActivity.class
            return r15
        L_0x01e9:
            r15.hashCode()
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.cb.m1980(java.lang.String):java.lang.Class");
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v1, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v9, resolved type: byte[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v10, resolved type: java.lang.String} */
    /* JADX WARNING: Failed to insert additional move for type inference */
    /* JADX WARNING: Incorrect type for immutable var: ssa=char, code=int, for r8v3, types: [char] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* renamed from: ﻐ  reason: contains not printable characters */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static java.lang.String m1973(boolean r12, int[] r13, java.lang.String r14) {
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
            char[] r8 = f1201     // Catch:{ all -> 0x0038 }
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
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.cb.m1973(boolean, int[], java.lang.String):java.lang.String");
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(3:5|6|8) */
    /* JADX WARNING: Code restructure failed: missing block: B:8:?, code lost:
        return io.presage.common.PresageSdk.getAdsSdkVersion();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:?, code lost:
        return null;
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x0046 */
    /* renamed from: ﾇ  reason: contains not printable characters */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.String m1981() {
        /*
            r5 = this;
            int r0 = f1196
            int r0 = r0 + 7
            int r0 = r0 % 128
            f1195 = r0
            r0 = 0
            long r1 = android.os.Process.getElapsedCpuTime()     // Catch:{ Exception -> 0x0046 }
            r3 = 0
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            int r1 = r1 + 126
            java.lang.String r2 = "¡ "
            java.lang.String r1 = m1975(r0, r0, r1, r2)     // Catch:{ Exception -> 0x0046 }
            java.lang.String r1 = r1.intern()     // Catch:{ Exception -> 0x0046 }
            java.lang.Class r1 = java.lang.Class.forName(r1)     // Catch:{ Exception -> 0x0046 }
            r2 = 1
            r3 = 0
            r4 = 173(0xad, float:2.42E-43)
            int[] r2 = new int[]{r4, r2, r3, r2}     // Catch:{ Exception -> 0x0046 }
            java.lang.String r4 = "\u0001"
            java.lang.String r2 = m1973(r3, r2, r4)     // Catch:{ Exception -> 0x0046 }
            java.lang.String r2 = r2.intern()     // Catch:{ Exception -> 0x0046 }
            java.lang.reflect.Method r1 = r1.getMethod(r2, r0)     // Catch:{ Exception -> 0x0046 }
            java.lang.Object r1 = r1.invoke(r0, r0)     // Catch:{ Exception -> 0x0046 }
            java.lang.String r1 = (java.lang.String) r1     // Catch:{ Exception -> 0x0046 }
            int r0 = f1196
            int r0 = r0 + 51
            int r0 = r0 % 128
            f1195 = r0
            return r1
        L_0x0046:
            java.lang.String r0 = io.presage.common.PresageSdk.getAdsSdkVersion()     // Catch:{ all -> 0x004a }
        L_0x004a:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.cb.m1981():java.lang.String");
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    public final String m1982() {
        f1196 = (f1195 + 77) % 128;
        String r0 = m1981();
        if (r0 == null) {
            return null;
        }
        int i = f1196 + 39;
        f1195 = i % 128;
        return i % 2 == 0 ? r0.split(m1975((String) null, (int[]) null, -16777089 >> Color.rgb(0, 1, 1), "").intern())[0] : r0.split(m1975((String) null, (int[]) null, -16777089 - Color.rgb(0, 0, 0), "").intern())[0];
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    private static void m1977(PresageOptinVideo presageOptinVideo, PresageOptinVideoCallback presageOptinVideoCallback) {
        int i = f1195 + 99;
        f1196 = i % 128;
        int i2 = i % 2;
        presageOptinVideo.setOptinVideoCallback(presageOptinVideoCallback);
        if (i2 == 0) {
            f1196 = (f1195 + 61) % 128;
            return;
        }
        throw null;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v1, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v1, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v9, resolved type: char[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v8, resolved type: byte[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v10, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v11, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v9, resolved type: java.lang.String} */
    /* JADX WARNING: Failed to insert additional move for type inference */
    /* JADX WARNING: Multi-variable type inference failed */
    /* renamed from: ｋ  reason: contains not printable characters */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static java.lang.String m1975(java.lang.String r5, int[] r6, int r7, java.lang.String r8) {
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
            char[] r1 = f1198     // Catch:{ all -> 0x0042 }
            int r2 = f1200     // Catch:{ all -> 0x0042 }
            boolean r3 = f1199     // Catch:{ all -> 0x0042 }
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
            boolean r8 = f1197     // Catch:{ all -> 0x0042 }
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
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.cb.m1975(java.lang.String, int[], int, java.lang.String):java.lang.String");
    }
}
