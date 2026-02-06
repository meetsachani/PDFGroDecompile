package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.Color;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import com.ironsource.adqualitysdk.sdk.i.bg;
import com.qq.e.ads.LiteAbstractAD;
import com.qq.e.ads.interstitial2.UnifiedInterstitialAD;
import com.qq.e.ads.rewardvideo.RewardVideoAD;
import com.qq.e.comm.managers.GDTAdSdk;
import com.qq.e.comm.managers.IGDTAdManager;
import com.qq.e.comm.managers.status.APPStatus;
import com.qq.e.comm.managers.status.SDKStatus;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class cg extends bg {

    /* renamed from: ﱟ  reason: contains not printable characters */
    private static int f1275 = 1;

    /* renamed from: ﺙ  reason: contains not printable characters */
    private static int f1276 = 0;

    /* renamed from: ﻐ  reason: contains not printable characters */
    private static boolean f1277 = true;

    /* renamed from: ﻛ  reason: contains not printable characters */
    private static long f1278 = -1208578363341381770L;

    /* renamed from: ｋ  reason: contains not printable characters */
    private static boolean f1279 = true;

    /* renamed from: ﾇ  reason: contains not printable characters */
    private static char[] f1280 = {179, 176, 192, 173, 208, 191, 215, 207, 219, 217, 154, 221, 209, 205, 223, 224, 213, 226, 229, 184, 218, 220, 190, 227, 222, 188, 193, 210, 181, 216, 194, 174, 225, 211, 185, 177, 228};

    /* renamed from: ﾒ  reason: contains not printable characters */
    private static int f1281 = 108;

    public cg(String str) {
        super(str);
    }

    /* renamed from: ﮐ  reason: contains not printable characters */
    private static IGDTAdManager m2098() {
        int i = f1276 + 69;
        f1275 = i % 128;
        if (i % 2 != 0) {
            return GDTAdSdk.getGDTAdManger();
        }
        GDTAdSdk.getGDTAdManger();
        throw null;
    }

    /* renamed from: ﱡ  reason: contains not printable characters */
    public static /* synthetic */ IGDTAdManager m2099() {
        int i = f1276 + 107;
        f1275 = i % 128;
        if (i % 2 != 0) {
            IGDTAdManager r0 = m2098();
            int i2 = f1276 + 73;
            f1275 = i2 % 128;
            if (i2 % 2 != 0) {
                return r0;
            }
            throw null;
        }
        m2098();
        throw null;
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    public static /* synthetic */ Map m2100(LiteAbstractAD liteAbstractAD) {
        f1276 = (f1275 + 73) % 128;
        Map<String, Object> r2 = m2109(liteAbstractAD);
        int i = f1275 + 45;
        f1276 = i % 128;
        if (i % 2 == 0) {
            return r2;
        }
        throw null;
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    public static /* synthetic */ int m2102(RewardVideoAD rewardVideoAD) {
        f1275 = (f1276 + 23) % 128;
        int r2 = m2105(rewardVideoAD);
        int i = f1275 + 95;
        f1276 = i % 128;
        if (i % 2 == 0) {
            return r2;
        }
        throw null;
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    public static /* synthetic */ String m2108(APPStatus aPPStatus) {
        f1275 = (f1276 + 91) % 128;
        String r1 = m2106(aPPStatus);
        f1275 = (f1276 + 35) % 128;
        return r1;
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    public static /* synthetic */ Map m2110(UnifiedInterstitialAD unifiedInterstitialAD) {
        f1275 = (f1276 + 11) % 128;
        Map r2 = m2104(unifiedInterstitialAD);
        int i = f1275 + 87;
        f1276 = i % 128;
        if (i % 2 == 0) {
            return r2;
        }
        throw null;
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:100:0x0343, code lost:
        return com.qq.e.ads.interstitial2.UnifiedInterstitialADListener.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:101:0x0346, code lost:
        return com.qq.e.ads.interstitial2.UnifiedInterstitialAD.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:102:0x0349, code lost:
        return com.qq.e.ads.RewardvideoPortraitADActivity.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:103:0x034c, code lost:
        return com.qq.e.ads.RewardvideoLandscapeADActivity.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:104:0x034f, code lost:
        return com.qq.e.ads.PortraitADActivity.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:105:0x0352, code lost:
        return com.qq.e.ads.LandscapeADActivity.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:106:0x0355, code lost:
        return com.qq.e.ads.DialogActivity.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:107:0x0358, code lost:
        return com.qq.e.ads.ADActivity.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:108:0x035b, code lost:
        return com.qq.e.comm.managers.GDTAdSdk.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:6:0x0043, code lost:
        r2 = 2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:84:0x0312, code lost:
        switch(r2) {
            case 0: goto L_0x035b;
            case 1: goto L_0x0358;
            case 2: goto L_0x0358;
            case 3: goto L_0x0355;
            case 4: goto L_0x0355;
            case 5: goto L_0x0352;
            case 6: goto L_0x0352;
            case 7: goto L_0x034f;
            case 8: goto L_0x034f;
            case 9: goto L_0x034c;
            case 10: goto L_0x034c;
            case 11: goto L_0x0349;
            case 12: goto L_0x0349;
            case 13: goto L_0x0346;
            case 14: goto L_0x0343;
            case 15: goto L_0x0340;
            case 16: goto L_0x033d;
            case 17: goto L_0x033a;
            case 18: goto L_0x032b;
            case 19: goto L_0x0328;
            case 20: goto L_0x0325;
            case 21: goto L_0x0322;
            case 22: goto L_0x031f;
            case 23: goto L_0x031c;
            case 24: goto L_0x0319;
            case 25: goto L_0x0316;
            default: goto L_0x0315;
        };
     */
    /* JADX WARNING: Code restructure failed: missing block: B:85:0x0315, code lost:
        return null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:86:0x0316, code lost:
        return com.qq.e.comm.adevent.ADListener.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:87:0x0319, code lost:
        return com.qq.e.ads.LiteAbstractAD.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:88:0x031c, code lost:
        return com.qq.e.comm.pi.ACTD.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:89:0x031f, code lost:
        return com.qq.e.ads.rewardvideo.RewardVideoAD.ADListenerAdapter.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:90:0x0322, code lost:
        return com.qq.e.comm.managers.status.APPStatus.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:91:0x0325, code lost:
        return com.qq.e.comm.adevent.ADEvent.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:92:0x0328, code lost:
        return com.qq.e.ads.banner2.UnifiedBannerADListener.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:93:0x032b, code lost:
        r0 = com.qq.e.ads.banner2.UnifiedBannerView.class;
        r1 = f1276 + 103;
        f1275 = r1 % 128;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:94:0x0336, code lost:
        if ((r1 % 2) == 0) goto L_0x0339;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:95:0x0338, code lost:
        return r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:96:0x0339, code lost:
        throw null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:97:0x033a, code lost:
        return com.qq.e.comm.constants.LoadAdParams.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:98:0x033d, code lost:
        return com.qq.e.ads.rewardvideo.RewardVideoADListener.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:99:0x0340, code lost:
        return com.qq.e.ads.rewardvideo.RewardVideoAD.class;
     */
    /* renamed from: ｋ  reason: contains not printable characters */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Class m2113(java.lang.String r17) {
        /*
            r16 = this;
            r0 = r17
            int r1 = r17.hashCode()
            r2 = 22
            r3 = 24
            r4 = 48
            r5 = 7
            r6 = 8
            java.lang.String r7 = ""
            r8 = 1
            r9 = 0
            r10 = 2
            r11 = 0
            r13 = 16
            r14 = 0
            r15 = 0
            switch(r1) {
                case -1950656211: goto L_0x02f7;
                case -1537668511: goto L_0x02dc;
                case -1192770783: goto L_0x02c2;
                case -1125491209: goto L_0x02a9;
                case -1040623465: goto L_0x028e;
                case -839956733: goto L_0x0271;
                case -570955421: goto L_0x0255;
                case -427681737: goto L_0x0237;
                case -358530385: goto L_0x021b;
                case -311779863: goto L_0x0201;
                case -301299368: goto L_0x01e0;
                case -287046183: goto L_0x01c5;
                case -207731435: goto L_0x01aa;
                case 2003474: goto L_0x018d;
                case 167349330: goto L_0x016b;
                case 555831221: goto L_0x0151;
                case 796884557: goto L_0x012d;
                case 814717722: goto L_0x010d;
                case 937653587: goto L_0x00f1;
                case 1265986405: goto L_0x00d8;
                case 1305853839: goto L_0x00be;
                case 1336889139: goto L_0x00a5;
                case 1773421109: goto L_0x0083;
                case 1874129984: goto L_0x0067;
                case 1958130193: goto L_0x0049;
                case 2111488863: goto L_0x001f;
                default: goto L_0x001d;
            }
        L_0x001d:
            goto L_0x030f
        L_0x001f:
            long r1 = android.os.Process.getElapsedCpuTime()
            int r1 = (r1 > r11 ? 1 : (r1 == r11 ? 0 : -1))
            r2 = 41802(0xa34a, float:5.8577E-41)
            int r2 = r2 - r1
            java.lang.String r1 = "引ﱐᦉ뚃툣潪賮⧬䔐㿈嬦ᖇ닡칐殊裀␳䅜麡㯿坙ᇇ괣쩥"
            java.lang.String r1 = m2103(r1, r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x030f
            int r0 = f1276
            int r0 = r0 + r5
            int r1 = r0 % 128
            f1275 = r1
            int r0 = r0 % r10
            if (r0 != 0) goto L_0x0046
        L_0x0043:
            r2 = r10
            goto L_0x0312
        L_0x0046:
            r2 = 4
            goto L_0x0312
        L_0x0049:
            long r1 = android.widget.ExpandableListView.getPackedPositionForGroup(r14)
            int r1 = (r1 > r11 ? 1 : (r1 == r11 ? 0 : -1))
            r2 = 51517(0xc93d, float:7.219E-41)
            int r2 = r2 - r1
            java.lang.String r1 = "引阤쵡ӯ篳넶?ᚰ䰲荰漢ㆄ朽幅閒쳇ȉ祘낇?ᐭ䭢芞溺⼶晭嶨链쨹š碗꿯?᎖䫎耎⺊旊"
            java.lang.String r1 = m2103(r1, r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x030f
            r2 = 12
            goto L_0x0312
        L_0x0067:
            int r1 = android.widget.ExpandableListView.getPackedPositionType(r11)
            int r1 = r1 + 127
            java.lang.String r2 = ""
            java.lang.String r1 = m2107(r15, r15, r1, r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            r0 = r0 ^ r8
            if (r0 == 0) goto L_0x0080
            goto L_0x030f
        L_0x0080:
            r2 = r14
            goto L_0x0312
        L_0x0083:
            int r1 = android.text.TextUtils.indexOf(r7, r4, r14)
            int r1 = 126 - r1
            java.lang.String r2 = ""
            java.lang.String r1 = m2107(r15, r15, r1, r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x030f
            int r0 = f1275
            int r0 = r0 + 101
            int r0 = r0 % 128
            f1276 = r0
            r2 = 14
            goto L_0x0312
        L_0x00a5:
            int r1 = android.graphics.drawable.Drawable.resolveOpacity(r14, r14)
            int r1 = 17159 - r1
            java.lang.String r2 = "强ᰘ?阆匫့촯訳䜼Ш셓빏筣㡩"
            java.lang.String r1 = m2103(r2, r1)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x030f
            r2 = r3
            goto L_0x0312
        L_0x00be:
            int r1 = android.text.TextUtils.indexOf(r7, r4, r14, r14)
            int r1 = r1 + 128
            java.lang.String r2 = ""
            java.lang.String r1 = m2107(r15, r15, r1, r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x030f
            r2 = 15
            goto L_0x0312
        L_0x00d8:
            int r1 = android.view.MotionEvent.axisFromString(r7)
            int r1 = r1 + 128
            java.lang.String r2 = ""
            java.lang.String r1 = m2107(r15, r15, r1, r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x030f
            r2 = 6
            goto L_0x0312
        L_0x00f1:
            float r1 = android.util.TypedValue.complexToFloat(r14)
            int r1 = (r1 > r9 ? 1 : (r1 == r9 ? 0 : -1))
            int r1 = 127 - r1
            java.lang.String r2 = "¡"
            java.lang.String r1 = m2107(r15, r15, r1, r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x030f
            r2 = 21
            goto L_0x0312
        L_0x010d:
            int r1 = android.view.View.MeasureSpec.getMode(r14)
            int r1 = r1 + 127
            java.lang.String r2 = ""
            java.lang.String r1 = m2107(r15, r15, r1, r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x030f
            int r0 = f1275
            int r0 = r0 + 49
            int r0 = r0 % 128
            f1276 = r0
            goto L_0x0043
        L_0x012d:
            int r1 = android.view.ViewConfiguration.getKeyRepeatTimeout()
            int r1 = r1 >> r13
            r2 = 57493(0xe095, float:8.0565E-41)
            int r1 = r1 + r2
            java.lang.String r2 = "弦뾌鸮ﺽ?㷾ᱡ笑実먏髥沈?㢎ᜦ瞤噒뛪"
            java.lang.String r1 = m2103(r2, r1)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x030f
            int r0 = f1276
            int r0 = r0 + 121
            int r0 = r0 % 128
            f1275 = r0
            r2 = r5
            goto L_0x0312
        L_0x0151:
            int r1 = android.graphics.Color.red(r14)
            int r1 = r1 + 127
            java.lang.String r2 = " "
            java.lang.String r1 = m2107(r15, r15, r1, r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x030f
            r2 = 19
            goto L_0x0312
        L_0x016b:
            int r1 = android.view.ViewConfiguration.getTouchSlop()
            int r1 = r1 >> r6
            int r1 = 14281 - r1
            java.lang.String r2 = "強棻ゥ耦䧲ᆶ?ꤞ"
            java.lang.String r1 = m2103(r2, r1)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x030f
            int r0 = f1275
            int r0 = r0 + 57
            int r0 = r0 % 128
            f1276 = r0
            r2 = r8
            goto L_0x0312
        L_0x018d:
            int r1 = android.os.Process.myPid()
            int r1 = r1 >> r2
            r2 = 55871(0xda3f, float:7.8292E-41)
            int r2 = r2 - r1
            java.lang.String r1 = "強蔊톏"
            java.lang.String r1 = m2103(r1, r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x030f
            r2 = 23
            goto L_0x0312
        L_0x01aa:
            r1 = 16837725(0x100ec5d, float:2.367947E-38)
            int r2 = android.graphics.Color.rgb(r14, r14, r14)
            int r2 = r2 + r1
            java.lang.String r1 = "引덄螡驏싖핶⦘㶰ၒ撰磺䬄徟눏虷髒솝헸⡆㲖჌捬瞭䨗幭닏蔳馋"
            java.lang.String r1 = m2103(r1, r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x030f
            r2 = r6
            goto L_0x0312
        L_0x01c5:
            int r1 = android.view.ViewConfiguration.getPressedStateDuration()
            int r1 = r1 >> r13
            int r1 = 127 - r1
            java.lang.String r2 = ""
            java.lang.String r1 = m2107(r15, r15, r1, r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x030f
            r2 = 11
            goto L_0x0312
        L_0x01e0:
            int r1 = android.view.ViewConfiguration.getTapTimeout()
            int r1 = r1 >> r13
            int r1 = r1 + 20593
            java.lang.String r3 = "強གྷ￘까ề촷붵氏?賽筝⯉驛䪻㤬堔"
            java.lang.String r1 = m2103(r3, r1)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x030f
            int r0 = f1275
            int r0 = r0 + 93
            int r0 = r0 % 128
            f1276 = r0
            goto L_0x0312
        L_0x0201:
            int r1 = android.widget.ExpandableListView.getPackedPositionType(r11)
            int r1 = r1 + 127
            java.lang.String r2 = ""
            java.lang.String r1 = m2107(r15, r15, r1, r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x030f
            r2 = 10
            goto L_0x0312
        L_0x021b:
            r1 = 38218(0x954a, float:5.3555E-41)
            int r2 = android.graphics.ImageFormat.getBitsPerPixel(r14)
            int r1 = r1 - r2
            java.lang.String r2 = "强쩒疁ਛ땥⃤䨚悴诵㔼"
            java.lang.String r1 = m2103(r2, r1)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x030f
            r2 = 17
            goto L_0x0312
        L_0x0237:
            float r1 = android.util.TypedValue.complexToFraction(r14, r9, r9)
            int r1 = (r1 > r9 ? 1 : (r1 == r9 ? 0 : -1))
            r2 = 64591(0xfc4f, float:9.0511E-41)
            int r1 = r1 + r2
            java.lang.String r2 = "強ꍽꞭ꯭긯늓뛘"
            java.lang.String r1 = m2103(r2, r1)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x030f
            r2 = 20
            goto L_0x0312
        L_0x0255:
            int r1 = android.view.ViewConfiguration.getMaximumDrawingCacheSize()
            int r1 = r1 >> r3
            r2 = 49117(0xbfdd, float:6.8828E-41)
            int r1 = r1 + r2
            java.lang.String r2 = "弤₻悀ꁰ‎怔ꇺ↻慈ꅮ℉拶ꋒ⊒扴ꉀ"
            java.lang.String r1 = m2103(r2, r1)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x030f
            r2 = r13
            goto L_0x0312
        L_0x0271:
            int r1 = android.view.ViewConfiguration.getPressedStateDuration()
            int r1 = r1 >> r13
            r2 = 49261(0xc06d, float:6.903E-41)
            int r2 = r2 - r1
            java.lang.String r1 = "弣齵?ṗ庫鴲?᷏屿鳍?ᮼ娘骩?ᥰ姑"
            java.lang.String r1 = m2103(r1, r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x030f
            r2 = 18
            goto L_0x0312
        L_0x028e:
            int r1 = android.view.ViewConfiguration.getTouchSlop()
            int r1 = r1 >> r6
            r2 = 59617(0xe8e1, float:8.3541E-41)
            int r1 = r1 + r2
            java.lang.String r2 = "弲럾軕ﲝ퍴⩱Ĳ᠊烶䟊庴떎豢"
            java.lang.String r1 = m2103(r2, r1)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x030f
            r2 = 3
            goto L_0x0312
        L_0x02a9:
            int r1 = android.graphics.Color.alpha(r14)
            int r1 = 127 - r1
            java.lang.String r2 = ""
            java.lang.String r1 = m2107(r15, r15, r1, r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x030f
            r2 = 25
            goto L_0x0312
        L_0x02c2:
            int r1 = android.view.KeyEvent.getMaxKeyCode()
            int r1 = r1 >> r13
            int r1 = r1 + 127
            java.lang.String r2 = ""
            java.lang.String r1 = m2107(r15, r15, r1, r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x030f
            r2 = 9
            goto L_0x0312
        L_0x02dc:
            long r1 = android.widget.ExpandableListView.getPackedPositionForChild(r14, r14)
            int r1 = (r1 > r11 ? 1 : (r1 == r11 ? 0 : -1))
            int r1 = 26668 - r1
            java.lang.String r2 = "弣㜵轅林ﾫ埲⸜蘄Ṱ仑⛫봙ᕋ䖡?뗪ర粶"
            java.lang.String r1 = m2103(r2, r1)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x030f
            r2 = 13
            goto L_0x0312
        L_0x02f7:
            int r1 = android.view.ViewConfiguration.getMinimumFlingVelocity()
            int r1 = r1 >> r13
            int r1 = 127 - r1
            java.lang.String r2 = ""
            java.lang.String r1 = m2107(r15, r15, r1, r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            r0 = r0 ^ r8
            if (r0 == 0) goto L_0x0311
        L_0x030f:
            r2 = -1
            goto L_0x0312
        L_0x0311:
            r2 = 5
        L_0x0312:
            switch(r2) {
                case 0: goto L_0x035b;
                case 1: goto L_0x0358;
                case 2: goto L_0x0358;
                case 3: goto L_0x0355;
                case 4: goto L_0x0355;
                case 5: goto L_0x0352;
                case 6: goto L_0x0352;
                case 7: goto L_0x034f;
                case 8: goto L_0x034f;
                case 9: goto L_0x034c;
                case 10: goto L_0x034c;
                case 11: goto L_0x0349;
                case 12: goto L_0x0349;
                case 13: goto L_0x0346;
                case 14: goto L_0x0343;
                case 15: goto L_0x0340;
                case 16: goto L_0x033d;
                case 17: goto L_0x033a;
                case 18: goto L_0x032b;
                case 19: goto L_0x0328;
                case 20: goto L_0x0325;
                case 21: goto L_0x0322;
                case 22: goto L_0x031f;
                case 23: goto L_0x031c;
                case 24: goto L_0x0319;
                case 25: goto L_0x0316;
                default: goto L_0x0315;
            }
        L_0x0315:
            return r15
        L_0x0316:
            java.lang.Class<com.qq.e.comm.adevent.ADListener> r0 = com.qq.e.comm.adevent.ADListener.class
            return r0
        L_0x0319:
            java.lang.Class<com.qq.e.ads.LiteAbstractAD> r0 = com.qq.e.ads.LiteAbstractAD.class
            return r0
        L_0x031c:
            java.lang.Class<com.qq.e.comm.pi.ACTD> r0 = com.qq.e.comm.pi.ACTD.class
            return r0
        L_0x031f:
            java.lang.Class<com.qq.e.ads.rewardvideo.RewardVideoAD$ADListenerAdapter> r0 = com.qq.e.ads.rewardvideo.RewardVideoAD.ADListenerAdapter.class
            return r0
        L_0x0322:
            java.lang.Class<com.qq.e.comm.managers.status.APPStatus> r0 = com.qq.e.comm.managers.status.APPStatus.class
            return r0
        L_0x0325:
            java.lang.Class<com.qq.e.comm.adevent.ADEvent> r0 = com.qq.e.comm.adevent.ADEvent.class
            return r0
        L_0x0328:
            java.lang.Class<com.qq.e.ads.banner2.UnifiedBannerADListener> r0 = com.qq.e.ads.banner2.UnifiedBannerADListener.class
            return r0
        L_0x032b:
            java.lang.Class<com.qq.e.ads.banner2.UnifiedBannerView> r0 = com.qq.e.ads.banner2.UnifiedBannerView.class
            int r1 = f1276
            int r1 = r1 + 103
            int r2 = r1 % 128
            f1275 = r2
            int r1 = r1 % r10
            if (r1 == 0) goto L_0x0339
            return r0
        L_0x0339:
            throw r15
        L_0x033a:
            java.lang.Class<com.qq.e.comm.constants.LoadAdParams> r0 = com.qq.e.comm.constants.LoadAdParams.class
            return r0
        L_0x033d:
            java.lang.Class<com.qq.e.ads.rewardvideo.RewardVideoADListener> r0 = com.qq.e.ads.rewardvideo.RewardVideoADListener.class
            return r0
        L_0x0340:
            java.lang.Class<com.qq.e.ads.rewardvideo.RewardVideoAD> r0 = com.qq.e.ads.rewardvideo.RewardVideoAD.class
            return r0
        L_0x0343:
            java.lang.Class<com.qq.e.ads.interstitial2.UnifiedInterstitialADListener> r0 = com.qq.e.ads.interstitial2.UnifiedInterstitialADListener.class
            return r0
        L_0x0346:
            java.lang.Class<com.qq.e.ads.interstitial2.UnifiedInterstitialAD> r0 = com.qq.e.ads.interstitial2.UnifiedInterstitialAD.class
            return r0
        L_0x0349:
            java.lang.Class<com.qq.e.ads.RewardvideoPortraitADActivity> r0 = com.qq.e.ads.RewardvideoPortraitADActivity.class
            return r0
        L_0x034c:
            java.lang.Class<com.qq.e.ads.RewardvideoLandscapeADActivity> r0 = com.qq.e.ads.RewardvideoLandscapeADActivity.class
            return r0
        L_0x034f:
            java.lang.Class<com.qq.e.ads.PortraitADActivity> r0 = com.qq.e.ads.PortraitADActivity.class
            return r0
        L_0x0352:
            java.lang.Class<com.qq.e.ads.LandscapeADActivity> r0 = com.qq.e.ads.LandscapeADActivity.class
            return r0
        L_0x0355:
            java.lang.Class<com.qq.e.ads.DialogActivity> r0 = com.qq.e.ads.DialogActivity.class
            return r0
        L_0x0358:
            java.lang.Class<com.qq.e.ads.ADActivity> r0 = com.qq.e.ads.ADActivity.class
            return r0
        L_0x035b:
            java.lang.Class<com.qq.e.comm.managers.GDTAdSdk> r0 = com.qq.e.comm.managers.GDTAdSdk.class
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.cg.m2113(java.lang.String):java.lang.Class");
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    public static /* synthetic */ Map m2101(RewardVideoAD rewardVideoAD) {
        f1276 = (f1275 + 65) % 128;
        Map<String, String> r2 = m2111(rewardVideoAD);
        int i = f1275 + 11;
        f1276 = i % 128;
        if (i % 2 != 0) {
            int i2 = 39 / 0;
        }
        return r2;
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    public final Map<String, bg.b> m2112() {
        HashMap hashMap = new HashMap();
        hashMap.put(m2107((String) null, (int[]) null, TextUtils.getCapsMode("", 0, 0) + 127, "¢£¢").intern(), new bg.b() {
            /* renamed from: ﾒ  reason: contains not printable characters */
            public final Object m2119(List<Object> list, ch chVar) {
                return cg.m2099();
            }
        });
        hashMap.put(m2103("弑䜦潨ឨ㿒☏츁", TextUtils.lastIndexOf("", '0') + 6198).intern(), new bg.b() {
            /* renamed from: ﾒ  reason: contains not printable characters */
            public final Object m2116(List<Object> list, ch chVar) {
                return cg.m2108((APPStatus) list.get(0));
            }
        });
        hashMap.put(m2107((String) null, (int[]) null, 127 - Color.blue(0), "¥¤¢").intern(), new bg.b() {
            /* renamed from: ﾒ  reason: contains not printable characters */
            public final Object m2115(List<Object> list, ch chVar) {
                return cg.m2100((LiteAbstractAD) list.get(0));
            }
        });
        hashMap.put(m2103("弑潪㿰칏黷굜緁ో?뮨䨑᪣⤣轢", 12409 - KeyEvent.normalizeMetaState(0)).intern(), new bg.b() {
            /* renamed from: ﾒ  reason: contains not printable characters */
            public final Object m2117(List<Object> list, ch chVar) {
                return Integer.valueOf(cg.m2102((RewardVideoAD) list.get(0)));
            }
        });
        hashMap.put(m2107((String) null, (int[]) null, View.MeasureSpec.getMode(0) + 127, "¥¤¢").intern(), new bg.b() {
            /* renamed from: ﾒ  reason: contains not printable characters */
            public final Object m2118(List<Object> list, ch chVar) {
                return cg.m2101((RewardVideoAD) list.get(0));
            }
        });
        hashMap.put(m2103("弑䋦擨۠⣌쫋躷낭功璍ᚅ㡣?ﱼ鹨聞ꉇ", 7669 - View.resolveSizeAndState(0, 0, 0)).intern(), new bg.b() {
            /* renamed from: ﾒ  reason: contains not printable characters */
            public final Object m2120(List<Object> list, ch chVar) {
                return cg.m2110((UnifiedInterstitialAD) list.get(0));
            }
        });
        f1276 = (f1275 + 119) % 128;
        return hashMap;
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    public final String m2114() {
        f1276 = (f1275 + 113) % 128;
        String integrationSDKVersion = SDKStatus.getIntegrationSDKVersion();
        int i = f1275 + 23;
        f1276 = i % 128;
        if (i % 2 == 0) {
            return integrationSDKVersion;
        }
        throw null;
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    private static Map<String, Object> m2109(LiteAbstractAD liteAbstractAD) {
        int i = f1275 + Sdk$SDKError.Reason.INVALID_RI_ENDPOINT_VALUE;
        f1276 = i % 128;
        int i2 = i % 2;
        Map<String, Object> extraInfo = liteAbstractAD.getExtraInfo();
        if (i2 != 0) {
            int i3 = 97 / 0;
        }
        f1276 = (f1275 + 23) % 128;
        return extraInfo;
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    private static Map<String, String> m2111(RewardVideoAD rewardVideoAD) {
        int i = f1276 + 39;
        f1275 = i % 128;
        if (i % 2 != 0) {
            return rewardVideoAD.getExts();
        }
        rewardVideoAD.getExts();
        throw null;
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    private static Map m2104(UnifiedInterstitialAD unifiedInterstitialAD) {
        f1276 = (f1275 + 13) % 128;
        Map ext = unifiedInterstitialAD.getExt();
        f1276 = (f1275 + 17) % 128;
        return ext;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v1, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v5, resolved type: char[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v6, resolved type: java.lang.String} */
    /* JADX WARNING: Failed to insert additional move for type inference */
    /* JADX WARNING: Multi-variable type inference failed */
    /* renamed from: ﻛ  reason: contains not printable characters */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static java.lang.String m2103(java.lang.String r6, int r7) {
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
            long r4 = f1278     // Catch:{ all -> 0x002d }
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
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.cg.m2103(java.lang.String, int):java.lang.String");
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    private static String m2106(APPStatus aPPStatus) {
        f1276 = (f1275 + 1) % 128;
        String appid = aPPStatus.getAPPID();
        int i = f1275 + 93;
        f1276 = i % 128;
        if (i % 2 != 0) {
            int i2 = 26 / 0;
        }
        return appid;
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    private static int m2105(RewardVideoAD rewardVideoAD) {
        f1276 = (f1275 + 45) % 128;
        int rewardAdType = rewardVideoAD.getRewardAdType();
        f1275 = (f1276 + 35) % 128;
        return rewardAdType;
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
    private static java.lang.String m2107(java.lang.String r5, int[] r6, int r7, java.lang.String r8) {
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
            char[] r1 = f1280     // Catch:{ all -> 0x0042 }
            int r2 = f1281     // Catch:{ all -> 0x0042 }
            boolean r3 = f1279     // Catch:{ all -> 0x0042 }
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
            boolean r8 = f1277     // Catch:{ all -> 0x0042 }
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
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.cg.m2107(java.lang.String, int[], int, java.lang.String):java.lang.String");
    }
}
