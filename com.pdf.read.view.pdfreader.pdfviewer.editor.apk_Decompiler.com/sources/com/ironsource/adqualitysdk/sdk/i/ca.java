package com.ironsource.adqualitysdk.sdk.i;

import com.ironsource.adqualitysdk.sdk.i.bg;
import com.my.target.ads.Reward;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ca extends bg {

    /* renamed from: ﻐ  reason: contains not printable characters */
    private static int f1190 = 0;

    /* renamed from: ﻛ  reason: contains not printable characters */
    private static int f1191 = 1;

    /* renamed from: ｋ  reason: contains not printable characters */
    private static char[] f1192 = {'T', 172, 171, 167, 172, 149, 145, 144, 143, 172, 144, 141, 's', 223, 218, 216, 219, 219, 203, 212, 224, 218, 224, 221, 206, 218, 215, '2', ']', 'e', 'l', 'f', 'l', 'i', 'Z', 'f', 'c', ']', 'n', 'l', 'n', 'r', '?', 130, 132, 129, 131, 'r', 'x', 143, 135, 136, 136, 135, 132, 'k', 'Q', 172, 172, 148, 155, 172, 166, 168, 161, 'R', 147, 151, 167, 166, 175, 175, 175, 180, 179, 172, 173, 178, 156, 152, 173, 171, 146, 152, 283, 279, 283, 288, 310, 305, 304, 311, 312, 307, 307, 307, 298, 'v', 229, 227, 227, 230, 237, 232, 212, 210, 204, 208, 224, 223, 232, 232, 232, 237, 236, 229, 230, 235, 213, 'u', 217, 217, 226, 226, 245, 243, 240, 242, 235, 'J', 160, 162, 143, 150, 159, 157, 157, 160, 167, 162, 142, 140, 134, 134, 152, 152, 159, 134, 261, 259, 259, 262, 269, 264, 244, 251, 264, 257, 249, 255, 262, 256, 262, 259, 244, 256, 253, 135, 263, 273, 287, 277, 273, 273, 279, 270, 262, 281, 279, 276};

    /* renamed from: ﾒ  reason: contains not printable characters */
    private static long f1193 = -9112507224635534966L;

    public ca(String str) {
        super(str);
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    private static String m1963(Reward reward) {
        f1190 = (f1191 + 87) % 128;
        String str = reward.type;
        f1191 = (f1190 + Sdk$SDKError.Reason.INVALID_RI_ENDPOINT_VALUE) % 128;
        return str;
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    public static /* synthetic */ String m1965(Reward reward) {
        f1191 = (f1190 + 95) % 128;
        String r1 = m1963(reward);
        f1190 = (f1191 + Sdk$SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE) % 128;
        return r1;
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    public final Map<String, bg.b> m1967() {
        HashMap hashMap = new HashMap();
        hashMap.put(m1966(false, new int[]{167, 13, 171, 5}, "\u0001\u0000\u0001\u0001\u0001\u0000\u0000\u0001\u0000\u0001\u0000\u0000\u0001").intern(), new bg.b() {
            /* renamed from: ﾒ  reason: contains not printable characters */
            public final Object m1970(List<Object> list, ch chVar) {
                return ca.m1965((Reward) list.get(0));
            }
        });
        f1190 = (f1191 + Sdk$SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE) % 128;
        return hashMap;
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x00bb, code lost:
        r2 = 12;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:51:0x01d4, code lost:
        if (r0.equals(m1966(true, new int[]{97, 22, com.vungle.ads.internal.protos.Sdk$SDKError.Reason.INVALID_ADS_ENDPOINT_VALUE, 0}, "\u0000\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0001").intern()) != false) goto L_0x00bb;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:71:0x0285, code lost:
        switch(r2) {
            case 0: goto L_0x02c8;
            case 1: goto L_0x02c5;
            case 2: goto L_0x02c2;
            case 3: goto L_0x02bf;
            case 4: goto L_0x02bf;
            case 5: goto L_0x02bc;
            case 6: goto L_0x02b9;
            case 7: goto L_0x02b6;
            case 8: goto L_0x02b3;
            case 9: goto L_0x02b0;
            case 10: goto L_0x02ad;
            case 11: goto L_0x02aa;
            case 12: goto L_0x02a7;
            case 13: goto L_0x02a4;
            case 14: goto L_0x02a1;
            case 15: goto L_0x029e;
            case 16: goto L_0x029b;
            case 17: goto L_0x0298;
            case 18: goto L_0x028d;
            case 19: goto L_0x028a;
            default: goto L_0x0288;
        };
     */
    /* JADX WARNING: Code restructure failed: missing block: B:72:0x0288, code lost:
        return null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:73:0x028a, code lost:
        return com.my.target.ads.MyTargetView.MyTargetViewListener.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:74:0x028d, code lost:
        r0 = com.my.target.ads.MyTargetView.AdSize.class;
        f1190 = (f1191 + 117) % 128;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:75:0x0297, code lost:
        return r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:76:0x0298, code lost:
        return com.my.target.ads.MyTargetView.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:77:0x029b, code lost:
        return com.my.target.common.CustomParams.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:78:0x029e, code lost:
        return com.my.target.ads.RewardedAd.RewardedAdListener.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:79:0x02a1, code lost:
        return com.my.target.ads.RewardedAd.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:80:0x02a4, code lost:
        return com.my.target.ads.Reward.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:81:0x02a7, code lost:
        return com.my.target.ads.InterstitialAd.InterstitialAdListener.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:82:0x02aa, code lost:
        return com.my.target.ads.InterstitialAd.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:83:0x02ad, code lost:
        return com.my.target.ads.BaseInterstitialAd.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:84:0x02b0, code lost:
        return com.my.target.common.models.AudioData.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:85:0x02b3, code lost:
        return com.my.target.common.models.ImageData.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:86:0x02b6, code lost:
        return com.my.target.common.models.VideoData.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:87:0x02b9, code lost:
        return com.my.target.common.BaseAd.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:88:0x02bc, code lost:
        return com.my.target.common.MyTargetActivity.ActivityEngine.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:89:0x02bf, code lost:
        return com.my.target.common.MyTargetActivity.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:90:0x02c2, code lost:
        return com.my.target.common.MyTargetVersion.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:91:0x02c5, code lost:
        return com.my.target.common.MyTargetManager.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:92:0x02c8, code lost:
        return com.my.target.common.MyTargetConfig.class;
     */
    /* renamed from: ｋ  reason: contains not printable characters */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Class m1968(java.lang.String r17) {
        /*
            r16 = this;
            r0 = r17
            int r1 = f1190
            int r1 = r1 + 63
            int r1 = r1 % 128
            f1191 = r1
            int r1 = r17.hashCode()
            r2 = 9
            r3 = 4
            r4 = 22
            java.lang.String r5 = ""
            r7 = 10
            r8 = 65
            r9 = 14
            r10 = 12
            r11 = 3
            r12 = 18
            r13 = 2
            r14 = 16
            r15 = 1
            r6 = 0
            switch(r1) {
                case -2103294848: goto L_0x0264;
                case -1850459313: goto L_0x0242;
                case -1766129765: goto L_0x0228;
                case -1282477456: goto L_0x020e;
                case -958537051: goto L_0x01f3;
                case -609786639: goto L_0x01d8;
                case -498709917: goto L_0x01be;
                case -393802555: goto L_0x019a;
                case 65555862: goto L_0x0175;
                case 320151695: goto L_0x0159;
                case 421929408: goto L_0x013a;
                case 448638071: goto L_0x0112;
                case 487251537: goto L_0x00f7;
                case 544598087: goto L_0x00df;
                case 1125320581: goto L_0x00c2;
                case 1146816194: goto L_0x0097;
                case 1413638316: goto L_0x0080;
                case 1955824356: goto L_0x0068;
                case 1982630644: goto L_0x0042;
                case 2040577055: goto L_0x002a;
                default: goto L_0x0028;
            }
        L_0x0028:
            goto L_0x0284
        L_0x002a:
            int r1 = android.view.ViewConfiguration.getKeyRepeatTimeout()
            int r1 = r1 >> r14
            java.lang.String r2 = "奀复椳磀㗴勌ᚴ昳Ἒ㻦岭⡾핓髾鉄譑赖"
            java.lang.String r1 = m1964(r2, r1)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0284
            r2 = r6
            goto L_0x0285
        L_0x0042:
            java.lang.String r1 = "㗌㖎㑕▾?㞒旅ͩ玥掃"
            int r2 = android.graphics.Color.green(r6)
            java.lang.String r1 = m1964(r1, r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0284
            int r0 = f1191
            int r0 = r0 + 85
            int r1 = r0 % 128
            f1190 = r1
            int r0 = r0 % r13
            if (r0 == 0) goto L_0x0065
            r2 = 102(0x66, float:1.43E-43)
            goto L_0x0285
        L_0x0065:
            r2 = 6
            goto L_0x0285
        L_0x0068:
            int r1 = android.view.ViewConfiguration.getTapTimeout()
            int r1 = r1 >> r14
            java.lang.String r2 = "ἆ὇뾄깪홓혯奔"
            java.lang.String r1 = m1964(r2, r1)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0284
            r2 = r12
            goto L_0x0285
        L_0x0080:
            java.lang.String r1 = "᲻ᳶؤៗ?ㆾՁ嫡凱눨䬌邪鮝瑡캵⺉㛑"
            int r2 = android.text.TextUtils.getCapsMode(r5, r6, r6)
            java.lang.String r1 = m1964(r1, r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0284
            r2 = r11
            goto L_0x0285
        L_0x0097:
            long r1 = android.os.SystemClock.elapsedRealtime()
            r3 = 0
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            int r15 = r15 - r1
            java.lang.String r1 = "ӏ҂콵?齈負밈롟䊕颠裉勆ぉ䰹"
            java.lang.String r1 = m1964(r1, r15)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0284
            int r0 = f1191
            int r0 = r0 + 89
            int r1 = r0 % 128
            f1190 = r1
            int r0 = r0 % r13
            if (r0 == 0) goto L_0x00be
        L_0x00bb:
            r2 = r10
            goto L_0x0285
        L_0x00be:
            r2 = 17
            goto L_0x0285
        L_0x00c2:
            long r1 = android.os.SystemClock.currentThreadTimeMillis()
            r3 = -1
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            int r15 = r15 - r1
            java.lang.String r1 = "ᰥᱬꪞ뭹孡斬研兕婨ﵨ㈼἞途"
            java.lang.String r1 = m1964(r1, r15)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0284
            r2 = 8
            goto L_0x0285
        L_0x00df:
            int r1 = android.os.Process.myPid()
            int r1 = r1 >> r4
            java.lang.String r2 = "ቕሶ﷌봶棠鹏屐吐믢퐤ቒ鹤熁ስꡫ쁙ࠅ䣙澙ઘ왮蛭▰䲳鰶㲓﯒뛄娡畕넋魯჊덹眢⍼꺕ൊ敄"
            java.lang.String r1 = m1964(r2, r1)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0284
            r2 = r3
            goto L_0x0285
        L_0x00f7:
            r1 = 42
            r2 = 25
            int[] r1 = new int[]{r1, r9, r2, r6}
            java.lang.String r2 = "\u0000\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0000"
            java.lang.String r1 = m1966(r15, r1, r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0284
            r2 = 5
            goto L_0x0285
        L_0x0112:
            int r1 = android.view.KeyEvent.getMaxKeyCode()
            int r1 = r1 >> r14
            java.lang.String r2 = "؞ٝ淮簑∆疭š䅇䁙㨱䭪༊証贏따"
            java.lang.String r1 = m1964(r2, r1)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0284
            int r0 = f1191
            int r0 = r0 + 103
            int r1 = r0 % 128
            f1190 = r1
            int r0 = r0 % r13
            if (r0 == 0) goto L_0x0137
            r0 = 21
            r2 = r0
            goto L_0x0285
        L_0x0137:
            r2 = r14
            goto L_0x0285
        L_0x013a:
            int[] r1 = new int[]{r8, r12, r8, r6}
            java.lang.String r2 = "\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0000\u0000\u0000\u0001"
            java.lang.String r1 = m1966(r15, r1, r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0284
            int r0 = f1190
            int r0 = r0 + 95
            int r0 = r0 % 128
            f1191 = r0
            r2 = r7
            goto L_0x0285
        L_0x0159:
            r1 = 83
            r2 = 197(0xc5, float:2.76E-43)
            int[] r1 = new int[]{r1, r9, r2, r11}
            java.lang.String r2 = "\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0000"
            java.lang.String r1 = m1966(r6, r1, r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0284
            r2 = 11
            goto L_0x0285
        L_0x0175:
            r1 = 20
            r2 = 154(0x9a, float:2.16E-43)
            r3 = 147(0x93, float:2.06E-43)
            int[] r1 = new int[]{r3, r1, r2, r6}
            java.lang.String r2 = "\u0000\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0000\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0000"
            java.lang.String r1 = m1966(r15, r1, r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0284
            int r0 = f1190
            int r0 = r0 + r8
            int r0 = r0 % 128
            f1191 = r0
            r2 = 19
            goto L_0x0285
        L_0x019a:
            r1 = 129(0x81, float:1.81E-43)
            r2 = 52
            int[] r1 = new int[]{r1, r12, r2, r3}
            java.lang.String r2 = "\u0001\u0000\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0000"
            java.lang.String r1 = m1966(r15, r1, r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0284
            int r0 = f1191
            int r0 = r0 + 79
            int r0 = r0 % 128
            f1190 = r0
            r2 = 15
            goto L_0x0285
        L_0x01be:
            r1 = 97
            r2 = 122(0x7a, float:1.71E-43)
            int[] r1 = new int[]{r1, r4, r2, r6}
            java.lang.String r2 = "\u0000\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0001"
            java.lang.String r1 = m1966(r15, r1, r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0284
            goto L_0x00bb
        L_0x01d8:
            r1 = 119(0x77, float:1.67E-43)
            r2 = 135(0x87, float:1.89E-43)
            int[] r1 = new int[]{r1, r7, r2, r11}
            java.lang.String r2 = "\u0001\u0001\u0001\u0000\u0001\u0000\u0000\u0001\u0000\u0001"
            java.lang.String r1 = m1966(r6, r1, r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0284
            r2 = r9
            goto L_0x0285
        L_0x01f3:
            r1 = 56
            r3 = 66
            int[] r1 = new int[]{r1, r2, r3, r6}
            java.lang.String r2 = "\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0001"
            java.lang.String r1 = m1966(r15, r1, r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0284
            r2 = 7
            goto L_0x0285
        L_0x020e:
            r1 = 116(0x74, float:1.63E-43)
            r2 = 15
            int[] r1 = new int[]{r10, r2, r1, r6}
            java.lang.String r2 = "\u0000\u0001\u0000\u0000\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000"
            java.lang.String r1 = m1966(r15, r1, r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0284
            r2 = r15
            goto L_0x0285
        L_0x0228:
            r2 = 15
            r1 = 27
            int[] r1 = new int[]{r1, r2, r6, r7}
            java.lang.String r2 = "\u0001\u0001\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0000\u0000\u0001"
            java.lang.String r1 = m1966(r15, r1, r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0284
            r2 = r13
            goto L_0x0285
        L_0x0242:
            r1 = 0
            float r2 = android.graphics.PointF.length(r1, r1)
            int r1 = (r2 > r1 ? 1 : (r2 == r1 ? 0 : -1))
            java.lang.String r2 = "菕莇趎棫껭尔얏늹"
            java.lang.String r1 = m1964(r2, r1)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0284
            int r0 = f1190
            int r0 = r0 + 75
            int r0 = r0 % 128
            f1191 = r0
            r2 = 13
            goto L_0x0285
        L_0x0264:
            r1 = 48
            int r1 = android.text.TextUtils.lastIndexOf(r5, r1, r6)
            int r1 = r1 + r15
            java.lang.String r3 = "튅썺炌叼?ꈊ蕳᧑邯桼"
            java.lang.String r1 = m1964(r3, r1)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0284
            int r0 = f1190
            int r0 = r0 + 109
            int r0 = r0 % 128
            f1191 = r0
            goto L_0x0285
        L_0x0284:
            r2 = -1
        L_0x0285:
            switch(r2) {
                case 0: goto L_0x02c8;
                case 1: goto L_0x02c5;
                case 2: goto L_0x02c2;
                case 3: goto L_0x02bf;
                case 4: goto L_0x02bf;
                case 5: goto L_0x02bc;
                case 6: goto L_0x02b9;
                case 7: goto L_0x02b6;
                case 8: goto L_0x02b3;
                case 9: goto L_0x02b0;
                case 10: goto L_0x02ad;
                case 11: goto L_0x02aa;
                case 12: goto L_0x02a7;
                case 13: goto L_0x02a4;
                case 14: goto L_0x02a1;
                case 15: goto L_0x029e;
                case 16: goto L_0x029b;
                case 17: goto L_0x0298;
                case 18: goto L_0x028d;
                case 19: goto L_0x028a;
                default: goto L_0x0288;
            }
        L_0x0288:
            r0 = 0
            return r0
        L_0x028a:
            java.lang.Class<com.my.target.ads.MyTargetView$MyTargetViewListener> r0 = com.my.target.ads.MyTargetView.MyTargetViewListener.class
            return r0
        L_0x028d:
            java.lang.Class<com.my.target.ads.MyTargetView$AdSize> r0 = com.my.target.ads.MyTargetView.AdSize.class
            int r1 = f1191
            int r1 = r1 + 117
            int r1 = r1 % 128
            f1190 = r1
            return r0
        L_0x0298:
            java.lang.Class<com.my.target.ads.MyTargetView> r0 = com.my.target.ads.MyTargetView.class
            return r0
        L_0x029b:
            java.lang.Class<com.my.target.common.CustomParams> r0 = com.my.target.common.CustomParams.class
            return r0
        L_0x029e:
            java.lang.Class<com.my.target.ads.RewardedAd$RewardedAdListener> r0 = com.my.target.ads.RewardedAd.RewardedAdListener.class
            return r0
        L_0x02a1:
            java.lang.Class<com.my.target.ads.RewardedAd> r0 = com.my.target.ads.RewardedAd.class
            return r0
        L_0x02a4:
            java.lang.Class<com.my.target.ads.Reward> r0 = com.my.target.ads.Reward.class
            return r0
        L_0x02a7:
            java.lang.Class<com.my.target.ads.InterstitialAd$InterstitialAdListener> r0 = com.my.target.ads.InterstitialAd.InterstitialAdListener.class
            return r0
        L_0x02aa:
            java.lang.Class<com.my.target.ads.InterstitialAd> r0 = com.my.target.ads.InterstitialAd.class
            return r0
        L_0x02ad:
            java.lang.Class<com.my.target.ads.BaseInterstitialAd> r0 = com.my.target.ads.BaseInterstitialAd.class
            return r0
        L_0x02b0:
            java.lang.Class<com.my.target.common.models.AudioData> r0 = com.my.target.common.models.AudioData.class
            return r0
        L_0x02b3:
            java.lang.Class<com.my.target.common.models.ImageData> r0 = com.my.target.common.models.ImageData.class
            return r0
        L_0x02b6:
            java.lang.Class<com.my.target.common.models.VideoData> r0 = com.my.target.common.models.VideoData.class
            return r0
        L_0x02b9:
            java.lang.Class<com.my.target.common.BaseAd> r0 = com.my.target.common.BaseAd.class
            return r0
        L_0x02bc:
            java.lang.Class<com.my.target.common.MyTargetActivity$ActivityEngine> r0 = com.my.target.common.MyTargetActivity.ActivityEngine.class
            return r0
        L_0x02bf:
            java.lang.Class<com.my.target.common.MyTargetActivity> r0 = com.my.target.common.MyTargetActivity.class
            return r0
        L_0x02c2:
            java.lang.Class<com.my.target.common.MyTargetVersion> r0 = com.my.target.common.MyTargetVersion.class
            return r0
        L_0x02c5:
            java.lang.Class<com.my.target.common.MyTargetManager> r0 = com.my.target.common.MyTargetManager.class
            return r0
        L_0x02c8:
            java.lang.Class<com.my.target.common.MyTargetConfig> r0 = com.my.target.common.MyTargetConfig.class
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.ca.m1968(java.lang.String):java.lang.Class");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:?, code lost:
        return com.ironsource.adqualitysdk.sdk.i.hr.m3249().m3252().m3323(com.my.target.common.MyTargetVersion.class, m1966(false, new int[]{0, 12, 76, 11}, "\u0000\u0000\u0001\u0001\u0000\u0000\u0001\u0000\u0001\u0000\u0000\u0000").intern());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:11:?, code lost:
        return null;
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0032 */
    /* renamed from: ﾒ  reason: contains not printable characters */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.String m1969() {
        /*
            r7 = this;
            int r0 = f1190
            int r0 = r0 + 87
            int r0 = r0 % 128
            f1191 = r0
            r0 = 0
            r1 = 0
            java.lang.Class<com.my.target.common.MyTargetVersion> r2 = com.my.target.common.MyTargetVersion.class
            java.lang.String r3 = "눾뉨愆烉ࢱ嶛⯷楖㛻懃"
            int r4 = android.view.View.MeasureSpec.makeMeasureSpec(r1, r1)     // Catch:{ Exception -> 0x0032 }
            java.lang.String r3 = m1964(r3, r4)     // Catch:{ Exception -> 0x0032 }
            java.lang.String r3 = r3.intern()     // Catch:{ Exception -> 0x0032 }
            java.lang.reflect.Field r2 = r2.getDeclaredField(r3)     // Catch:{ Exception -> 0x0032 }
            java.lang.Object r2 = r2.get(r0)     // Catch:{ Exception -> 0x0032 }
            java.lang.String r2 = (java.lang.String) r2     // Catch:{ Exception -> 0x0032 }
            int r1 = f1190
            int r1 = r1 + 19
            int r3 = r1 % 128
            f1191 = r3
            int r1 = r1 % 2
            if (r1 == 0) goto L_0x0031
            return r2
        L_0x0031:
            throw r0
        L_0x0032:
            com.ironsource.adqualitysdk.sdk.i.hr r2 = com.ironsource.adqualitysdk.sdk.i.hr.m3249()     // Catch:{ Exception -> 0x0054 }
            com.ironsource.adqualitysdk.sdk.i.hw r2 = r2.m3252()     // Catch:{ Exception -> 0x0054 }
            java.lang.Class<com.my.target.common.MyTargetVersion> r3 = com.my.target.common.MyTargetVersion.class
            r4 = 11
            r5 = 12
            r6 = 76
            int[] r4 = new int[]{r1, r5, r6, r4}     // Catch:{ Exception -> 0x0054 }
            java.lang.String r5 = "\u0000\u0000\u0001\u0001\u0000\u0000\u0001\u0000\u0001\u0000\u0000\u0000"
            java.lang.String r1 = m1966(r1, r4, r5)     // Catch:{ Exception -> 0x0054 }
            java.lang.String r1 = r1.intern()     // Catch:{ Exception -> 0x0054 }
            java.lang.String r0 = r2.m3323(r3, r1)     // Catch:{ Exception -> 0x0054 }
        L_0x0054:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.ca.m1969():java.lang.String");
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v1, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v9, resolved type: byte[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v10, resolved type: java.lang.String} */
    /* JADX WARNING: Failed to insert additional move for type inference */
    /* JADX WARNING: Incorrect type for immutable var: ssa=char, code=int, for r8v3, types: [char] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* renamed from: ﾒ  reason: contains not printable characters */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static java.lang.String m1966(boolean r12, int[] r13, java.lang.String r14) {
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
            char[] r8 = f1192     // Catch:{ all -> 0x0038 }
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
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.ca.m1966(boolean, int[], java.lang.String):java.lang.String");
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v1, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v5, resolved type: char[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v6, resolved type: java.lang.String} */
    /* JADX WARNING: Failed to insert additional move for type inference */
    /* JADX WARNING: Multi-variable type inference failed */
    /* renamed from: ｋ  reason: contains not printable characters */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static java.lang.String m1964(java.lang.String r9, int r10) {
        /*
            if (r9 == 0) goto L_0x0006
            char[] r9 = r9.toCharArray()
        L_0x0006:
            char[] r9 = (char[]) r9
            java.lang.Object r0 = com.ironsource.adqualitysdk.sdk.i.f.f1977
            monitor-enter(r0)
            long r1 = f1193     // Catch:{ all -> 0x0034 }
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
            long r7 = f1193     // Catch:{ all -> 0x0034 }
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
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.ca.m1964(java.lang.String, int):java.lang.String");
    }
}
