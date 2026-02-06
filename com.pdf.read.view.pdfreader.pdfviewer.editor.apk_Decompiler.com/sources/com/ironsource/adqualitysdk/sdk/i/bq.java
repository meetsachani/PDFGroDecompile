package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.os.Process;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.fyber.FairBid;
import com.fyber.fairbid.ads.ImpressionData;
import com.fyber.fairbid.ads.Interstitial;
import com.fyber.fairbid.ads.PlacementType;
import com.fyber.fairbid.ads.Rewarded;
import com.fyber.fairbid.ads.interstitial.InterstitialListener;
import com.fyber.fairbid.ads.rewarded.RewardedListener;
import com.fyber.fairbid.internal.Constants;
import com.fyber.fairbid.mediation.MediationManager;
import com.fyber.fairbid.mediation.adapter.AdapterConfiguration;
import com.fyber.fairbid.mediation.config.MediationConfig;
import com.fyber.fairbid.sdk.placements.Placement;
import com.fyber.fairbid.sdk.placements.PlacementsHandler;
import com.ironsource.adqualitysdk.sdk.i.bg;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class bq extends bg {

    /* renamed from: ﮐ  reason: contains not printable characters */
    private static int f955 = 1;

    /* renamed from: ﺙ  reason: contains not printable characters */
    private static int f956 = 0;

    /* renamed from: ﻏ  reason: contains not printable characters */
    private static char f957 = '\u0007';

    /* renamed from: ﻐ  reason: contains not printable characters */
    private static char[] f958 = {'M', 'e', 'd', 'i', 'a', 't', 'o', 'n', 'g', 'r', 'A', 's', 'C', 'f', 'P', 'l', 'c', 'm', 'H', 'T', 'y', 'p', 'S', 'h', 'w', 'O', '^', '[', '\\', ']', '+', '.', '$', 'I', 'D', 'R', 'k', 'V', 'u', 'v', 'E', 'L', 'N', 'Q', 'U', 'W', 'X', 'Y', 'Z'};

    /* renamed from: ﻛ  reason: contains not printable characters */
    private static char f959 = '⇋';

    /* renamed from: ｋ  reason: contains not printable characters */
    private static char f960 = '≸';

    /* renamed from: ﾇ  reason: contains not printable characters */
    private static char f961 = 'Ｊ';

    /* renamed from: ﾒ  reason: contains not printable characters */
    private static char f962 = '劉';

    public bq(String str) {
        super(str);
    }

    /* renamed from: 爫  reason: contains not printable characters */
    private static String m1407(ImpressionData impressionData) {
        int i = f956 + 3;
        f955 = i % 128;
        if (i % 2 != 0) {
            String creativeId = impressionData.getCreativeId();
            f955 = (f956 + 61) % 128;
            return creativeId;
        }
        impressionData.getCreativeId();
        throw null;
    }

    /* renamed from: ﬤ  reason: contains not printable characters */
    private static String m1408(ImpressionData impressionData) {
        int i = f955 + 117;
        f956 = i % 128;
        if (i % 2 == 0) {
            String advertiserDomain = impressionData.getAdvertiserDomain();
            int i2 = f956 + 95;
            f955 = i2 % 128;
            if (i2 % 2 != 0) {
                return advertiserDomain;
            }
            throw null;
        }
        impressionData.getAdvertiserDomain();
        throw null;
    }

    /* renamed from: טּ  reason: contains not printable characters */
    private static String m1409(ImpressionData impressionData) {
        f955 = (f956 + Sdk$SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE) % 128;
        String campaignId = impressionData.getCampaignId();
        int i = f956 + 39;
        f955 = i % 128;
        if (i % 2 != 0) {
            return campaignId;
        }
        throw null;
    }

    /* renamed from: ﭖ  reason: contains not printable characters */
    private static String m1410(ImpressionData impressionData) {
        int i = f956 + 63;
        f955 = i % 128;
        if (i % 2 != 0) {
            String renderingSdkVersion = impressionData.getRenderingSdkVersion();
            f955 = (f956 + 93) % 128;
            return renderingSdkVersion;
        }
        impressionData.getRenderingSdkVersion();
        throw null;
    }

    /* renamed from: ﭴ  reason: contains not printable characters */
    private static String m1411(ImpressionData impressionData) {
        int i = f955 + 7;
        f956 = i % 128;
        int i2 = i % 2;
        String renderingSdk = impressionData.getRenderingSdk();
        if (i2 != 0) {
            int i3 = 80 / 0;
        }
        return renderingSdk;
    }

    /* renamed from: ﭸ  reason: contains not printable characters */
    private static String m1412(ImpressionData impressionData) {
        f956 = (f955 + 19) % 128;
        String demandSource = impressionData.getDemandSource();
        f955 = (f956 + 81) % 128;
        return demandSource;
    }

    /* renamed from: ﮉ  reason: contains not printable characters */
    private static String m1413(ImpressionData impressionData) {
        f955 = (f956 + 59) % 128;
        String variantId = impressionData.getVariantId();
        int i = f956 + 103;
        f955 = i % 128;
        if (i % 2 == 0) {
            int i2 = 91 / 0;
        }
        return variantId;
    }

    /* renamed from: ﮌ  reason: contains not printable characters */
    private static MediationManager m1416() {
        f955 = (f956 + 31) % 128;
        MediationManager instance = MediationManager.Companion.getInstance();
        int i = f956 + 75;
        f955 = i % 128;
        if (i % 2 != 0) {
            return instance;
        }
        throw null;
    }

    /* renamed from: ﮐ  reason: contains not printable characters */
    public static /* synthetic */ MediationManager m1417() {
        int i = f956 + 55;
        f955 = i % 128;
        if (i % 2 != 0) {
            MediationManager r0 = m1416();
            int i2 = f956 + 47;
            f955 = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 41 / 0;
            }
            return r0;
        }
        m1416();
        throw null;
    }

    /* renamed from: ﱟ  reason: contains not printable characters */
    public static /* synthetic */ String m1419(ImpressionData impressionData) {
        f955 = (f956 + 63) % 128;
        String r2 = m1409(impressionData);
        int i = f955 + 83;
        f956 = i % 128;
        if (i % 2 == 0) {
            return r2;
        }
        throw null;
    }

    /* renamed from: ﱡ  reason: contains not printable characters */
    public static /* synthetic */ String m1421(ImpressionData impressionData) {
        f955 = (f956 + 17) % 128;
        String r1 = m1408(impressionData);
        f956 = (f955 + 63) % 128;
        return r1;
    }

    /* renamed from: ﺙ  reason: contains not printable characters */
    public static /* synthetic */ double m1423(ImpressionData impressionData) {
        int i = f956 + 113;
        f955 = i % 128;
        if (i % 2 != 0) {
            return m1415(impressionData);
        }
        m1415(impressionData);
        throw null;
    }

    /* renamed from: ﻏ  reason: contains not printable characters */
    private static PlacementType m1424(ImpressionData impressionData) {
        f956 = (f955 + 71) % 128;
        PlacementType placementType = impressionData.getPlacementType();
        f956 = (f955 + 27) % 128;
        return placementType;
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    public static /* synthetic */ PlacementType m1425(ImpressionData impressionData) {
        f956 = (f955 + Sdk$SDKError.Reason.INVALID_RI_ENDPOINT_VALUE) % 128;
        PlacementType r2 = m1424(impressionData);
        int i = f955 + 7;
        f956 = i % 128;
        if (i % 2 == 0) {
            return r2;
        }
        throw null;
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    public static /* synthetic */ Constants.AdType m1430(Placement placement) {
        int i = f955 + 103;
        f956 = i % 128;
        if (i % 2 == 0) {
            Constants.AdType r2 = m1448(placement);
            f956 = (f955 + 29) % 128;
            return r2;
        }
        m1448(placement);
        throw null;
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    public static /* synthetic */ String m1438(ImpressionData impressionData) {
        f956 = (f955 + 37) % 128;
        String r1 = m1411(impressionData);
        f956 = (f955 + 113) % 128;
        return r1;
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    public static /* synthetic */ PlacementType m1442(Constants.AdType adType) {
        f955 = (f956 + 43) % 128;
        PlacementType r2 = m1436(adType);
        int i = f955 + 33;
        f956 = i % 128;
        if (i % 2 == 0) {
            return r2;
        }
        throw null;
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    public static /* synthetic */ PlacementsHandler m1449(MediationManager mediationManager) {
        int i = f956 + Sdk$SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE;
        f955 = i % 128;
        int i2 = i % 2;
        PlacementsHandler r2 = m1426(mediationManager);
        if (i2 == 0) {
            int i3 = 94 / 0;
        }
        return r2;
    }

    /* renamed from: ﮉ  reason: contains not printable characters */
    private static boolean m1414() {
        int i = f956 + 21;
        f955 = i % 128;
        if (i % 2 != 0) {
            return FairBid.assertStarted();
        }
        int i2 = 99 / 0;
        return FairBid.assertStarted();
    }

    /* renamed from: ﮌ  reason: contains not printable characters */
    private static double m1415(ImpressionData impressionData) {
        f955 = (f956 + 101) % 128;
        double netPayout = impressionData.getNetPayout();
        int i = f956 + 93;
        f955 = i % 128;
        if (i % 2 == 0) {
            int i2 = 12 / 0;
        }
        return netPayout;
    }

    /* renamed from: ﮐ  reason: contains not printable characters */
    public static /* synthetic */ String m1418(ImpressionData impressionData) {
        f956 = (f955 + 27) % 128;
        String r2 = m1407(impressionData);
        int i = f955 + 71;
        f956 = i % 128;
        if (i % 2 == 0) {
            return r2;
        }
        throw null;
    }

    /* renamed from: ﱡ  reason: contains not printable characters */
    public static /* synthetic */ boolean m1422() {
        f956 = (f955 + 95) % 128;
        boolean r0 = m1414();
        f956 = (f955 + 109) % 128;
        return r0;
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    public static /* synthetic */ String m1428(FairBid.AdsConfig adsConfig) {
        int i = f955 + 85;
        f956 = i % 128;
        int i2 = i % 2;
        String r2 = m1444(adsConfig);
        if (i2 != 0) {
            int i3 = 19 / 0;
        }
        f955 = (f956 + 97) % 128;
        return r2;
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    public static /* synthetic */ String m1431(FairBid.AdsConfig adsConfig) {
        int i = f955 + 113;
        f956 = i % 128;
        if (i % 2 == 0) {
            return m1437(adsConfig);
        }
        m1437(adsConfig);
        throw null;
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    public static /* synthetic */ void m1440(InterstitialListener interstitialListener) {
        int i = f955 + 101;
        f956 = i % 128;
        int i2 = i % 2;
        m1429(interstitialListener);
        if (i2 == 0) {
            f955 = (f956 + 49) % 128;
            return;
        }
        throw null;
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    public static /* synthetic */ Constants.AdType m1443(String str) {
        f956 = (f955 + 87) % 128;
        Constants.AdType r1 = m1420(str);
        f956 = (f955 + 13) % 128;
        return r1;
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    public static /* synthetic */ String m1450(ImpressionData impressionData) {
        int i = f955 + 31;
        f956 = i % 128;
        if (i % 2 == 0) {
            String r2 = m1410(impressionData);
            f955 = (f956 + 17) % 128;
            return r2;
        }
        m1410(impressionData);
        throw null;
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0058, code lost:
        if (r6.equals(m1433("™爫욇砲摋羦햆", (android.view.ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (android.view.ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 6).intern()) != false) goto L_0x0083;
     */
    /* renamed from: ﱡ  reason: contains not printable characters */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static com.fyber.fairbid.internal.Constants.AdType m1420(java.lang.String r6) {
        /*
            int r0 = r6.hashCode()
            r1 = 3
            r2 = 1
            r3 = 2
            r4 = 0
            switch(r0) {
                case -1372958932: goto L_0x005b;
                case 433141802: goto L_0x0041;
                case 543046670: goto L_0x0027;
                case 1951953708: goto L_0x000d;
                default: goto L_0x000b;
            }
        L_0x000b:
            goto L_0x0082
        L_0x000d:
            int r0 = android.os.Process.myTid()
            int r0 = r0 >> 22
            int r0 = 6 - r0
            java.lang.String r4 = "캎‧≣⸶玏"
            java.lang.String r0 = m1433(r4, r0)
            java.lang.String r0 = r0.intern()
            boolean r6 = r6.equals(r0)
            if (r6 == 0) goto L_0x0082
            r4 = r2
            goto L_0x0083
        L_0x0027:
            r0 = 16777224(0x1000008, float:2.350991E-38)
            int r4 = android.graphics.Color.rgb(r4, r4, r4)
            int r4 = r4 + r0
            java.lang.String r0 = "轀툍뙮赾뾕륐햻츬"
            java.lang.String r0 = m1433(r0, r4)
            java.lang.String r0 = r0.intern()
            boolean r6 = r6.equals(r0)
            if (r6 == 0) goto L_0x0082
            r4 = r1
            goto L_0x0083
        L_0x0041:
            float r0 = android.view.ViewConfiguration.getScrollFriction()
            r5 = 0
            int r0 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            int r0 = r0 + 6
            java.lang.String r5 = "™爫욇砲摋羦햆"
            java.lang.String r0 = m1433(r5, r0)
            java.lang.String r0 = r0.intern()
            boolean r6 = r6.equals(r0)
            if (r6 == 0) goto L_0x0082
            goto L_0x0083
        L_0x005b:
            java.lang.String r0 = ""
            int r0 = android.text.TextUtils.getTrimmedLength(r0)
            int r0 = r0 + 12
            java.lang.String r4 = "?䗭䨊망綮䠳Ꝥ⯆"
            java.lang.String r0 = m1433(r4, r0)
            java.lang.String r0 = r0.intern()
            boolean r6 = r6.equals(r0)
            if (r6 == 0) goto L_0x0082
            int r6 = f956
            int r6 = r6 + 33
            int r0 = r6 % 128
            f955 = r0
            int r6 = r6 % r3
            if (r6 != 0) goto L_0x0080
            r4 = 5
            goto L_0x0083
        L_0x0080:
            r4 = r3
            goto L_0x0083
        L_0x0082:
            r4 = -1
        L_0x0083:
            if (r4 == 0) goto L_0x009e
            if (r4 == r2) goto L_0x009b
            if (r4 == r3) goto L_0x0098
            if (r4 == r1) goto L_0x0095
            int r6 = f956
            int r6 = r6 + 109
            int r6 = r6 % 128
            f955 = r6
            r6 = 0
            return r6
        L_0x0095:
            com.fyber.fairbid.internal.Constants$AdType r6 = com.fyber.fairbid.internal.Constants.AdType.REWARDED
            return r6
        L_0x0098:
            com.fyber.fairbid.internal.Constants$AdType r6 = com.fyber.fairbid.internal.Constants.AdType.INTERSTITIAL
            return r6
        L_0x009b:
            com.fyber.fairbid.internal.Constants$AdType r6 = com.fyber.fairbid.internal.Constants.AdType.BANNER
            return r6
        L_0x009e:
            com.fyber.fairbid.internal.Constants$AdType r6 = com.fyber.fairbid.internal.Constants.AdType.UNKNOWN
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.bq.m1420(java.lang.String):com.fyber.fairbid.internal.Constants$AdType");
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    private static PlacementsHandler m1426(MediationManager mediationManager) {
        int i = f956 + 85;
        f955 = i % 128;
        int i2 = i % 2;
        PlacementsHandler placementsHandler = mediationManager.getPlacementsHandler();
        if (i2 == 0) {
            int i3 = 83 / 0;
        }
        return placementsHandler;
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    public static /* synthetic */ String m1432(ImpressionData impressionData) {
        f956 = (f955 + 101) % 128;
        String r1 = m1412(impressionData);
        f955 = (f956 + 99) % 128;
        return r1;
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    public static /* synthetic */ String m1445(ImpressionData impressionData) {
        f955 = (f956 + 23) % 128;
        String r2 = m1413(impressionData);
        int i = f955 + 23;
        f956 = i % 128;
        if (i % 2 == 0) {
            return r2;
        }
        throw null;
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0073, code lost:
        if (r0.equals(m1433("Ȍᨾ깼ꭶ", (android.view.ViewConfiguration.getGlobalActionKeyTimeout() > 0 ? 1 : (android.view.ViewConfiguration.getGlobalActionKeyTimeout() == 0 ? 0 : -1)) + 5).intern()) != false) goto L_0x02c9;
     */
    /* renamed from: ｋ  reason: contains not printable characters */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Class m1452(java.lang.String r21) {
        /*
            r20 = this;
            r0 = r21
            int r1 = f955
            int r1 = r1 + 31
            int r2 = r1 % 128
            f956 = r2
            r2 = 2
            int r1 = r1 % r2
            if (r1 != 0) goto L_0x0307
            int r1 = r21.hashCode()
            r4 = 18
            r5 = 48
            r6 = 5
            r7 = 14
            r8 = 11
            r9 = 10
            r10 = 15
            r11 = 1
            r12 = 7
            r13 = 0
            r14 = 8
            java.lang.String r15 = ""
            r16 = 0
            r18 = 16
            r3 = 0
            r19 = -1
            switch(r1) {
                case -2041833493: goto L_0x029b;
                case -1598046662: goto L_0x027d;
                case -1115843213: goto L_0x0263;
                case -847426041: goto L_0x0239;
                case -498060603: goto L_0x0206;
                case -368841467: goto L_0x01e5;
                case -174936018: goto L_0x01c2;
                case 99044255: goto L_0x0193;
                case 438795617: goto L_0x0179;
                case 578208537: goto L_0x0161;
                case 769047372: goto L_0x0140;
                case 806552769: goto L_0x011b;
                case 1062384924: goto L_0x00fa;
                case 1212533506: goto L_0x00d9;
                case 1297340448: goto L_0x00af;
                case 1775008410: goto L_0x0097;
                case 1884304309: goto L_0x0077;
                case 1955869213: goto L_0x005e;
                case 1969669106: goto L_0x0034;
                default: goto L_0x0030;
            }
        L_0x0030:
            r2 = r19
            goto L_0x02c9
        L_0x0034:
            float r1 = android.util.TypedValue.complexToFloat(r3)
            int r1 = (r1 > r13 ? 1 : (r1 == r13 ? 0 : -1))
            r2 = 3
            int r1 = r1 + r2
            byte r1 = (byte) r1
            long r3 = android.view.ViewConfiguration.getGlobalActionKeyTimeout()
            int r3 = (r3 > r16 ? 1 : (r3 == r16 ? 0 : -1))
            int r3 = r3 + r14
            java.lang.String r4 = "\t\u0003\f\r\u0000\r\n\u0006j"
            java.lang.String r1 = m1427(r1, r4, r3)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0030
            int r0 = f955
            int r0 = r0 + 119
            int r0 = r0 % 128
            f956 = r0
            goto L_0x02c9
        L_0x005e:
            long r3 = android.view.ViewConfiguration.getGlobalActionKeyTimeout()
            int r1 = (r3 > r16 ? 1 : (r3 == r16 ? 0 : -1))
            int r1 = r1 + r6
            java.lang.String r3 = "Ȍᨾ깼ꭶ"
            java.lang.String r1 = m1433(r3, r1)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0030
            goto L_0x02c9
        L_0x0077:
            long r1 = android.os.SystemClock.uptimeMillis()
            int r1 = (r1 > r16 ? 1 : (r1 == r16 ? 0 : -1))
            int r12 = r12 - r1
            byte r1 = (byte) r12
            int r2 = android.text.TextUtils.indexOf(r15, r5, r3)
            int r10 = r10 - r2
            java.lang.String r2 = "\u0001\u0002\u0003\u0004\u0005\u0006\u0004\u0000\u000e\u0007\u0000\u000b\u0001\u000b\u0002\b"
            java.lang.String r1 = m1427(r1, r2, r10)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0030
            r2 = r11
            goto L_0x02c9
        L_0x0097:
            int r1 = android.widget.ExpandableListView.getPackedPositionChild(r16)
            int r9 = r9 - r1
            java.lang.String r1 = "迂齈䤐頲睡₈㌵❏矆퉈虢鐿"
            java.lang.String r1 = m1433(r1, r9)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0030
            r2 = r4
            goto L_0x02c9
        L_0x00af:
            int r1 = android.view.ViewConfiguration.getEdgeSlop()
            int r1 = r1 >> 16
            int r1 = 20 - r1
            java.lang.String r3 = "ꎘ清?㺧찿鎟鎟䭓㖫䁯䋘ി⢆䤐頲嘲럲"
            java.lang.String r1 = m1433(r3, r1)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0030
            int r0 = f956
            int r0 = r0 + 51
            int r1 = r0 % 128
            f955 = r1
            int r0 = r0 % r2
            if (r0 != 0) goto L_0x00d6
            r2 = 63
            goto L_0x02c9
        L_0x00d6:
            r2 = r12
            goto L_0x02c9
        L_0x00d9:
            int r1 = android.view.MotionEvent.axisFromString(r15)
            int r1 = r1 + 17
            java.lang.String r2 = "乼䁳ꏯ蛍뎎닰ⷲ䁯䋘ി⢆䤐頲嘲럲"
            java.lang.String r1 = m1433(r2, r1)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0030
            int r0 = f956
            int r0 = r0 + 41
            int r0 = r0 % 128
            f955 = r0
            r2 = r14
            goto L_0x02c9
        L_0x00fa:
            int r1 = android.graphics.Color.red(r3)
            int r1 = r1 + 107
            byte r1 = (byte) r1
            long r2 = android.os.Process.getElapsedCpuTime()
            int r2 = (r2 > r16 ? 1 : (r2 == r16 ? 0 : -1))
            int r4 = r4 - r2
            java.lang.String r2 = "\u000f\u0010\u0002\u0012\u0003\u000f\u0000\b\u0004\f\u0019\u000b\t\u0000\u0016\bÝ"
            java.lang.String r1 = m1427(r1, r2, r4)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0030
            r2 = r6
            goto L_0x02c9
        L_0x011b:
            int r1 = android.view.ViewConfiguration.getEdgeSlop()
            int r1 = r1 >> 16
            int r1 = 53 - r1
            byte r1 = (byte) r1
            int r2 = android.view.KeyEvent.getModifierMetaStateMask()
            byte r2 = (byte) r2
            int r9 = r9 - r2
            java.lang.String r2 = "\u0017\u0018\u0003\u001b\u001a\u0016\u0006\u0004\u0000\r¨"
            java.lang.String r1 = m1427(r1, r2, r9)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == r11) goto L_0x013c
            goto L_0x0030
        L_0x013c:
            r2 = 13
            goto L_0x02c9
        L_0x0140:
            int r1 = android.view.ViewConfiguration.getScrollBarSize()
            int r1 = r1 >> r14
            int r1 = r1 + 12
            java.lang.String r2 = "ꎘ清?㺧찿鎟鎟䭓㖫"
            java.lang.String r1 = m1433(r2, r1)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0030
            int r0 = f955
            int r0 = r0 + r8
            int r0 = r0 % 128
            f956 = r0
            r2 = r9
            goto L_0x02c9
        L_0x0161:
            int r1 = android.text.TextUtils.getOffsetAfter(r15, r3)
            int r12 = r12 - r1
            java.lang.String r1 = "ꗫ캚Ʝє냿뙒"
            java.lang.String r1 = m1433(r1, r12)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0030
            r2 = r3
            goto L_0x02c9
        L_0x0179:
            int r1 = android.os.Process.myPid()
            int r1 = r1 >> 22
            int r7 = r7 - r1
            java.lang.String r1 = "邍靽ꃝ㹹୨䳂瘤Ꞥ攽寂?嘲럲"
            java.lang.String r1 = m1433(r1, r7)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0030
            r2 = r10
            goto L_0x02c9
        L_0x0193:
            int r1 = android.text.TextUtils.indexOf(r15, r15, r3)
            byte r1 = (byte) r1
            int r3 = android.view.KeyEvent.getMaxKeyCode()
            int r3 = r3 >> 16
            int r3 = 13 - r3
            java.lang.String r4 = "\u000f\u0010\u0002\u0012\u0003\u000f\u0000\b\f\u001a\u000e\u001be"
            java.lang.String r1 = m1427(r1, r4, r3)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0030
            int r0 = f955
            int r0 = r0 + 117
            int r1 = r0 % 128
            f956 = r1
            int r0 = r0 % r2
            if (r0 == 0) goto L_0x01bf
            r2 = 58
            goto L_0x02c9
        L_0x01bf:
            r2 = r8
            goto L_0x02c9
        L_0x01c2:
            int r1 = android.view.ViewConfiguration.getKeyRepeatDelay()
            int r1 = r1 >> 16
            int r14 = r14 - r1
            java.lang.String r1 = "乼䁳ꏯ蛍뎎닰ⷲ"
            java.lang.String r1 = m1433(r1, r14)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0030
            int r0 = f956
            int r0 = r0 + 119
            int r0 = r0 % 128
            f955 = r0
            r2 = 12
            goto L_0x02c9
        L_0x01e5:
            int r1 = android.widget.ExpandableListView.getPackedPositionGroup(r16)
            int r1 = r1 + 46
            byte r1 = (byte) r1
            int r2 = android.view.ViewConfiguration.getMinimumFlingVelocity()
            int r2 = r2 >> 16
            int r2 = r2 + r14
            java.lang.String r3 = "\u000b\u0005\u0017\u001e\u0002\u0003\t\u0003"
            java.lang.String r1 = m1427(r1, r3, r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0030
            r2 = r7
            goto L_0x02c9
        L_0x0206:
            int r1 = android.view.View.getDefaultSize(r3, r3)
            int r1 = 59 - r1
            byte r1 = (byte) r1
            int r3 = android.view.ViewConfiguration.getMaximumDrawingCacheSize()
            int r3 = r3 >> 24
            int r3 = r3 + 9
            java.lang.String r4 = "\u000f\u0010\u0002\u0012\u0003\u000f\u0000\b¯"
            java.lang.String r1 = m1427(r1, r4, r3)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            r0 = r0 ^ r11
            if (r0 == 0) goto L_0x0228
            goto L_0x0030
        L_0x0228:
            int r0 = f955
            int r0 = r0 + r12
            int r1 = r0 % 128
            f956 = r1
            int r0 = r0 % r2
            if (r0 == 0) goto L_0x0236
            r2 = 111(0x6f, float:1.56E-43)
            goto L_0x02c9
        L_0x0236:
            r2 = 6
            goto L_0x02c9
        L_0x0239:
            int r1 = android.graphics.Color.blue(r3)
            int r1 = r1 + 20
            java.lang.String r3 = "Ȍ橫덷?杨⚹?ꙴ퇤뷰ﳃ虉왠봀鎟?ꙴ"
            java.lang.String r1 = m1433(r3, r1)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            r0 = r0 ^ r11
            if (r0 == 0) goto L_0x0252
            goto L_0x0030
        L_0x0252:
            int r0 = f956
            int r0 = r0 + 117
            int r1 = r0 % 128
            f955 = r1
            int r0 = r0 % r2
            if (r0 != 0) goto L_0x0260
            r2 = 41
            goto L_0x02c9
        L_0x0260:
            r2 = 17
            goto L_0x02c9
        L_0x0263:
            int r1 = android.view.ViewConfiguration.getTapTimeout()
            int r1 = r1 >> 16
            int r7 = r7 - r1
            java.lang.String r1 = "澏羷븵⁷≨즏ᶳ束?ꙴ鎂₷從ࡡ"
            java.lang.String r1 = m1433(r1, r7)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0030
            r2 = 9
            goto L_0x02c9
        L_0x027d:
            int r1 = android.text.TextUtils.lastIndexOf(r15, r5, r3)
            int r1 = 83 - r1
            byte r1 = (byte) r1
            int r2 = android.view.View.MeasureSpec.getSize(r3)
            int r10 = r10 - r2
            java.lang.String r2 = "\u0001\u0002\u0003\u0004\u0005\u0006\u0004\u0000\b\r\u0000\r\n\u0006»"
            java.lang.String r1 = m1427(r1, r2, r10)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0030
            r2 = 4
            goto L_0x02c9
        L_0x029b:
            float r1 = android.graphics.PointF.length(r13, r13)
            int r1 = (r1 > r13 ? 1 : (r1 == r13 ? 0 : -1))
            int r1 = r1 + 73
            byte r1 = (byte) r1
            int r3 = android.graphics.Color.blue(r3)
            int r8 = r8 - r3
            java.lang.String r3 = "\t\u0003\u0000\u0019\u0006\u0002\u0007\u0010¸¸µ"
            java.lang.String r1 = m1427(r1, r3, r8)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0030
            int r0 = f956
            int r0 = r0 + 49
            int r1 = r0 % 128
            f955 = r1
            int r0 = r0 % r2
            if (r0 != 0) goto L_0x02c7
            r2 = 67
            goto L_0x02c9
        L_0x02c7:
            r2 = r18
        L_0x02c9:
            switch(r2) {
                case 0: goto L_0x0304;
                case 1: goto L_0x0301;
                case 2: goto L_0x02fe;
                case 3: goto L_0x02fb;
                case 4: goto L_0x02f8;
                case 5: goto L_0x02f5;
                case 6: goto L_0x02f2;
                case 7: goto L_0x02ef;
                case 8: goto L_0x02ec;
                case 9: goto L_0x02e9;
                case 10: goto L_0x02e6;
                case 11: goto L_0x02e3;
                case 12: goto L_0x02e0;
                case 13: goto L_0x02dd;
                case 14: goto L_0x02da;
                case 15: goto L_0x02d7;
                case 16: goto L_0x02d4;
                case 17: goto L_0x02d1;
                case 18: goto L_0x02ce;
                default: goto L_0x02cc;
            }
        L_0x02cc:
            r0 = 0
            return r0
        L_0x02ce:
            java.lang.Class<com.fyber.fairbid.common.lifecycle.EventStream> r0 = com.fyber.fairbid.common.lifecycle.EventStream.class
            return r0
        L_0x02d1:
            java.lang.Class<com.fyber.fairbid.mediation.adapter.AdapterConfiguration> r0 = com.fyber.fairbid.mediation.adapter.AdapterConfiguration.class
            return r0
        L_0x02d4:
            java.lang.Class<com.fyber.fairbid.mediation.adapter.AdapterPool> r0 = com.fyber.fairbid.mediation.adapter.AdapterPool.class
            return r0
        L_0x02d7:
            java.lang.Class<com.fyber.fairbid.mediation.abstr.NetworkAdapter> r0 = com.fyber.fairbid.mediation.abstr.NetworkAdapter.class
            return r0
        L_0x02da:
            java.lang.Class<com.fyber.fairbid.mediation.abstr.CachedAd> r0 = com.fyber.fairbid.mediation.abstr.CachedAd.class
            return r0
        L_0x02dd:
            java.lang.Class<com.fyber.fairbid.ads.ShowOptions> r0 = com.fyber.fairbid.ads.ShowOptions.class
            return r0
        L_0x02e0:
            java.lang.Class<com.fyber.fairbid.ads.Rewarded> r0 = com.fyber.fairbid.ads.Rewarded.class
            return r0
        L_0x02e3:
            java.lang.Class<com.fyber.fairbid.ads.PlacementType> r0 = com.fyber.fairbid.ads.PlacementType.class
            return r0
        L_0x02e6:
            java.lang.Class<com.fyber.fairbid.ads.Interstitial> r0 = com.fyber.fairbid.ads.Interstitial.class
            return r0
        L_0x02e9:
            java.lang.Class<com.fyber.fairbid.ads.ImpressionData> r0 = com.fyber.fairbid.ads.ImpressionData.class
            return r0
        L_0x02ec:
            java.lang.Class<com.fyber.fairbid.ads.rewarded.RewardedListener> r0 = com.fyber.fairbid.ads.rewarded.RewardedListener.class
            return r0
        L_0x02ef:
            java.lang.Class<com.fyber.fairbid.ads.interstitial.InterstitialListener> r0 = com.fyber.fairbid.ads.interstitial.InterstitialListener.class
            return r0
        L_0x02f2:
            java.lang.Class<com.fyber.fairbid.sdk.placements.Placement> r0 = com.fyber.fairbid.sdk.placements.Placement.class
            return r0
        L_0x02f5:
            java.lang.Class<com.fyber.fairbid.sdk.placements.PlacementsHandler> r0 = com.fyber.fairbid.sdk.placements.PlacementsHandler.class
            return r0
        L_0x02f8:
            java.lang.Class<com.fyber.fairbid.mediation.config.MediationConfig> r0 = com.fyber.fairbid.mediation.config.MediationConfig.class
            return r0
        L_0x02fb:
            java.lang.Class<com.fyber.FairBid$AdsConfig> r0 = com.fyber.FairBid.AdsConfig.class
            return r0
        L_0x02fe:
            java.lang.Class<com.fyber.fairbid.internal.Constants$AdType> r0 = com.fyber.fairbid.internal.Constants.AdType.class
            return r0
        L_0x0301:
            java.lang.Class<com.fyber.fairbid.mediation.MediationManager> r0 = com.fyber.fairbid.mediation.MediationManager.class
            return r0
        L_0x0304:
            java.lang.Class<com.fyber.FairBid> r0 = com.fyber.FairBid.class
            return r0
        L_0x0307:
            r21.hashCode()
            r0 = 0
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.bq.m1452(java.lang.String):java.lang.Class");
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(3:8|9|10) */
    /* JADX WARNING: Code restructure failed: missing block: B:10:0x006a, code lost:
        return com.ironsource.adqualitysdk.sdk.i.hr.m3249().m3252().m3323(com.fyber.FairBid.class, m1427((byte) (android.view.KeyEvent.keyCodeFromString("") + 116), "\u001b\u0015\u001e\u0000\u001e\u001f\u0018\"\"\u0016\u001e\u0000\u001e\u001f\u0018\"\"\u0016\u001e\u0000\u001e\u001f", 23 - android.view.View.MeasureSpec.getSize(0)).intern());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:11:0x006b, code lost:
        return null;
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:8:0x0043 */
    /* renamed from: ﾒ  reason: contains not printable characters */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.String m1453() {
        /*
            r6 = this;
            int r0 = f956
            int r0 = r0 + 93
            int r1 = r0 % 128
            f955 = r1
            int r0 = r0 % 2
            r1 = -16777205(0xffffffffff00000b, float:-1.701414E38)
            java.lang.String r2 = "嚽骺涴븈塎㛧綮䠳₺媯羦햆"
            r3 = 0
            r4 = 0
            if (r0 != 0) goto L_0x002e
            java.lang.Class<com.fyber.FairBid> r0 = com.fyber.FairBid.class
            r5 = 1
            int r5 = android.graphics.Color.rgb(r4, r5, r5)     // Catch:{ Exception -> 0x0043 }
            int r1 = r1 >> r5
            java.lang.String r1 = m1433(r2, r1)     // Catch:{ Exception -> 0x0043 }
            java.lang.String r1 = r1.intern()     // Catch:{ Exception -> 0x0043 }
            java.lang.reflect.Field r0 = r0.getDeclaredField(r1)     // Catch:{ Exception -> 0x0043 }
        L_0x0027:
            java.lang.Object r0 = r0.get(r3)     // Catch:{ Exception -> 0x0043 }
            java.lang.String r0 = (java.lang.String) r0     // Catch:{ Exception -> 0x0043 }
            goto L_0x0042
        L_0x002e:
            java.lang.Class<com.fyber.FairBid> r0 = com.fyber.FairBid.class
            int r5 = android.graphics.Color.rgb(r4, r4, r4)     // Catch:{ Exception -> 0x0043 }
            int r1 = r1 - r5
            java.lang.String r1 = m1433(r2, r1)     // Catch:{ Exception -> 0x0043 }
            java.lang.String r1 = r1.intern()     // Catch:{ Exception -> 0x0043 }
            java.lang.reflect.Field r0 = r0.getDeclaredField(r1)     // Catch:{ Exception -> 0x0043 }
            goto L_0x0027
        L_0x0042:
            return r0
        L_0x0043:
            com.ironsource.adqualitysdk.sdk.i.hr r0 = com.ironsource.adqualitysdk.sdk.i.hr.m3249()     // Catch:{ Exception -> 0x006b }
            com.ironsource.adqualitysdk.sdk.i.hw r0 = r0.m3252()     // Catch:{ Exception -> 0x006b }
            java.lang.Class<com.fyber.FairBid> r1 = com.fyber.FairBid.class
            java.lang.String r2 = ""
            int r2 = android.view.KeyEvent.keyCodeFromString(r2)     // Catch:{ Exception -> 0x006b }
            int r2 = r2 + 116
            byte r2 = (byte) r2     // Catch:{ Exception -> 0x006b }
            java.lang.String r5 = "\u001b\u0015\u001e\u0000\u001e\u001f\u0018\"\"\u0016\u001e\u0000\u001e\u001f\u0018\"\"\u0016\u001e\u0000\u001e\u001f"
            int r4 = android.view.View.MeasureSpec.getSize(r4)     // Catch:{ Exception -> 0x006b }
            int r4 = 23 - r4
            java.lang.String r2 = m1427(r2, r5, r4)     // Catch:{ Exception -> 0x006b }
            java.lang.String r2 = r2.intern()     // Catch:{ Exception -> 0x006b }
            java.lang.String r0 = r0.m3323(r1, r2)     // Catch:{ Exception -> 0x006b }
            return r0
        L_0x006b:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.bq.m1453():java.lang.String");
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    private static void m1429(InterstitialListener interstitialListener) {
        int i = f955 + 99;
        f956 = i % 128;
        int i2 = i % 2;
        Interstitial.setInterstitialListener(interstitialListener);
        if (i2 != 0) {
            int i3 = 77 / 0;
        }
        int i4 = f956 + 109;
        f955 = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    public static /* synthetic */ void m1435(RewardedListener rewardedListener) {
        int i = f955 + 81;
        f956 = i % 128;
        int i2 = i % 2;
        m1441(rewardedListener);
        if (i2 == 0) {
            int i3 = f956 + 23;
            f955 = i3 % 128;
            if (i3 % 2 == 0) {
                throw null;
            }
            return;
        }
        throw null;
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    public static /* synthetic */ String m1446(Placement placement) {
        int i = f956 + 45;
        f955 = i % 128;
        if (i % 2 != 0) {
            String r2 = m1439(placement);
            int i2 = f956 + 71;
            f955 = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 44 / 0;
            }
            return r2;
        }
        m1439(placement);
        throw null;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v1, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v3, resolved type: char[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v4, resolved type: java.lang.String} */
    /* JADX WARNING: Failed to insert additional move for type inference */
    /* JADX WARNING: Multi-variable type inference failed */
    /* renamed from: ﻐ  reason: contains not printable characters */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static java.lang.String m1427(byte r8, java.lang.String r9, int r10) {
        /*
            if (r9 == 0) goto L_0x0006
            char[] r9 = r9.toCharArray()
        L_0x0006:
            char[] r9 = (char[]) r9
            java.lang.Object r0 = com.ironsource.adqualitysdk.sdk.i.i.f2365
            monitor-enter(r0)
            char[] r1 = f958     // Catch:{ all -> 0x001e }
            char r2 = f957     // Catch:{ all -> 0x001e }
            char[] r3 = new char[r10]     // Catch:{ all -> 0x001e }
            int r4 = r10 % 2
            if (r4 == 0) goto L_0x0021
            int r10 = r10 + -1
            char r4 = r9[r10]     // Catch:{ all -> 0x001e }
            int r4 = r4 - r8
            char r4 = (char) r4     // Catch:{ all -> 0x001e }
            r3[r10] = r4     // Catch:{ all -> 0x001e }
            goto L_0x0021
        L_0x001e:
            r8 = move-exception
            goto L_0x00e8
        L_0x0021:
            r4 = 1
            if (r10 <= r4) goto L_0x00e1
            r5 = 0
            com.ironsource.adqualitysdk.sdk.i.i.f2370 = r5     // Catch:{ all -> 0x001e }
        L_0x0027:
            int r5 = com.ironsource.adqualitysdk.sdk.i.i.f2370     // Catch:{ all -> 0x001e }
            if (r5 >= r10) goto L_0x00e1
            char r5 = r9[r5]     // Catch:{ all -> 0x001e }
            com.ironsource.adqualitysdk.sdk.i.i.f2369 = r5     // Catch:{ all -> 0x001e }
            int r5 = com.ironsource.adqualitysdk.sdk.i.i.f2370     // Catch:{ all -> 0x001e }
            int r5 = r5 + r4
            char r5 = r9[r5]     // Catch:{ all -> 0x001e }
            com.ironsource.adqualitysdk.sdk.i.i.f2367 = r5     // Catch:{ all -> 0x001e }
            char r5 = com.ironsource.adqualitysdk.sdk.i.i.f2369     // Catch:{ all -> 0x001e }
            char r6 = com.ironsource.adqualitysdk.sdk.i.i.f2367     // Catch:{ all -> 0x001e }
            if (r5 != r6) goto L_0x004f
            int r5 = com.ironsource.adqualitysdk.sdk.i.i.f2370     // Catch:{ all -> 0x001e }
            char r6 = com.ironsource.adqualitysdk.sdk.i.i.f2369     // Catch:{ all -> 0x001e }
            int r6 = r6 - r8
            char r6 = (char) r6     // Catch:{ all -> 0x001e }
            r3[r5] = r6     // Catch:{ all -> 0x001e }
            int r5 = com.ironsource.adqualitysdk.sdk.i.i.f2370     // Catch:{ all -> 0x001e }
            int r5 = r5 + r4
            char r6 = com.ironsource.adqualitysdk.sdk.i.i.f2367     // Catch:{ all -> 0x001e }
            int r6 = r6 - r8
            char r6 = (char) r6     // Catch:{ all -> 0x001e }
            r3[r5] = r6     // Catch:{ all -> 0x001e }
            goto L_0x00d9
        L_0x004f:
            char r5 = com.ironsource.adqualitysdk.sdk.i.i.f2369     // Catch:{ all -> 0x001e }
            int r5 = r5 / r2
            com.ironsource.adqualitysdk.sdk.i.i.f2368 = r5     // Catch:{ all -> 0x001e }
            char r5 = com.ironsource.adqualitysdk.sdk.i.i.f2369     // Catch:{ all -> 0x001e }
            int r5 = r5 % r2
            com.ironsource.adqualitysdk.sdk.i.i.f2364 = r5     // Catch:{ all -> 0x001e }
            char r5 = com.ironsource.adqualitysdk.sdk.i.i.f2367     // Catch:{ all -> 0x001e }
            int r5 = r5 / r2
            com.ironsource.adqualitysdk.sdk.i.i.f2366 = r5     // Catch:{ all -> 0x001e }
            char r5 = com.ironsource.adqualitysdk.sdk.i.i.f2367     // Catch:{ all -> 0x001e }
            int r5 = r5 % r2
            com.ironsource.adqualitysdk.sdk.i.i.f2363 = r5     // Catch:{ all -> 0x001e }
            int r5 = com.ironsource.adqualitysdk.sdk.i.i.f2364     // Catch:{ all -> 0x001e }
            int r6 = com.ironsource.adqualitysdk.sdk.i.i.f2363     // Catch:{ all -> 0x001e }
            if (r5 != r6) goto L_0x0092
            int r5 = com.ironsource.adqualitysdk.sdk.i.i.f2368     // Catch:{ all -> 0x001e }
            int r5 = oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7.Wja3o2vx62(r5, r2, r4, r2)     // Catch:{ all -> 0x001e }
            com.ironsource.adqualitysdk.sdk.i.i.f2368 = r5     // Catch:{ all -> 0x001e }
            int r5 = com.ironsource.adqualitysdk.sdk.i.i.f2366     // Catch:{ all -> 0x001e }
            int r5 = oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7.Wja3o2vx62(r5, r2, r4, r2)     // Catch:{ all -> 0x001e }
            com.ironsource.adqualitysdk.sdk.i.i.f2366 = r5     // Catch:{ all -> 0x001e }
            int r5 = com.ironsource.adqualitysdk.sdk.i.i.f2368     // Catch:{ all -> 0x001e }
            int r5 = r5 * r2
            int r6 = com.ironsource.adqualitysdk.sdk.i.i.f2364     // Catch:{ all -> 0x001e }
            int r5 = r5 + r6
            int r6 = com.ironsource.adqualitysdk.sdk.i.i.f2366     // Catch:{ all -> 0x001e }
            int r6 = r6 * r2
            int r7 = com.ironsource.adqualitysdk.sdk.i.i.f2363     // Catch:{ all -> 0x001e }
            int r6 = r6 + r7
            int r7 = com.ironsource.adqualitysdk.sdk.i.i.f2370     // Catch:{ all -> 0x001e }
            char r5 = r1[r5]     // Catch:{ all -> 0x001e }
            r3[r7] = r5     // Catch:{ all -> 0x001e }
            int r7 = r7 + 1
            char r5 = r1[r6]     // Catch:{ all -> 0x001e }
            r3[r7] = r5     // Catch:{ all -> 0x001e }
            goto L_0x00d9
        L_0x0092:
            int r5 = com.ironsource.adqualitysdk.sdk.i.i.f2368     // Catch:{ all -> 0x001e }
            int r6 = com.ironsource.adqualitysdk.sdk.i.i.f2366     // Catch:{ all -> 0x001e }
            if (r5 != r6) goto L_0x00c1
            int r5 = com.ironsource.adqualitysdk.sdk.i.i.f2364     // Catch:{ all -> 0x001e }
            int r5 = oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7.Wja3o2vx62(r5, r2, r4, r2)     // Catch:{ all -> 0x001e }
            com.ironsource.adqualitysdk.sdk.i.i.f2364 = r5     // Catch:{ all -> 0x001e }
            int r5 = com.ironsource.adqualitysdk.sdk.i.i.f2363     // Catch:{ all -> 0x001e }
            int r5 = oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7.Wja3o2vx62(r5, r2, r4, r2)     // Catch:{ all -> 0x001e }
            com.ironsource.adqualitysdk.sdk.i.i.f2363 = r5     // Catch:{ all -> 0x001e }
            int r5 = com.ironsource.adqualitysdk.sdk.i.i.f2368     // Catch:{ all -> 0x001e }
            int r5 = r5 * r2
            int r6 = com.ironsource.adqualitysdk.sdk.i.i.f2364     // Catch:{ all -> 0x001e }
            int r5 = r5 + r6
            int r6 = com.ironsource.adqualitysdk.sdk.i.i.f2366     // Catch:{ all -> 0x001e }
            int r6 = r6 * r2
            int r7 = com.ironsource.adqualitysdk.sdk.i.i.f2363     // Catch:{ all -> 0x001e }
            int r6 = r6 + r7
            int r7 = com.ironsource.adqualitysdk.sdk.i.i.f2370     // Catch:{ all -> 0x001e }
            char r5 = r1[r5]     // Catch:{ all -> 0x001e }
            r3[r7] = r5     // Catch:{ all -> 0x001e }
            int r7 = r7 + 1
            char r5 = r1[r6]     // Catch:{ all -> 0x001e }
            r3[r7] = r5     // Catch:{ all -> 0x001e }
            goto L_0x00d9
        L_0x00c1:
            int r5 = com.ironsource.adqualitysdk.sdk.i.i.f2368     // Catch:{ all -> 0x001e }
            int r5 = r5 * r2
            int r6 = com.ironsource.adqualitysdk.sdk.i.i.f2363     // Catch:{ all -> 0x001e }
            int r5 = r5 + r6
            int r6 = com.ironsource.adqualitysdk.sdk.i.i.f2366     // Catch:{ all -> 0x001e }
            int r6 = r6 * r2
            int r7 = com.ironsource.adqualitysdk.sdk.i.i.f2364     // Catch:{ all -> 0x001e }
            int r6 = r6 + r7
            int r7 = com.ironsource.adqualitysdk.sdk.i.i.f2370     // Catch:{ all -> 0x001e }
            char r5 = r1[r5]     // Catch:{ all -> 0x001e }
            r3[r7] = r5     // Catch:{ all -> 0x001e }
            int r7 = r7 + 1
            char r5 = r1[r6]     // Catch:{ all -> 0x001e }
            r3[r7] = r5     // Catch:{ all -> 0x001e }
        L_0x00d9:
            int r5 = com.ironsource.adqualitysdk.sdk.i.i.f2370     // Catch:{ all -> 0x001e }
            int r5 = r5 + 2
            com.ironsource.adqualitysdk.sdk.i.i.f2370 = r5     // Catch:{ all -> 0x001e }
            goto L_0x0027
        L_0x00e1:
            java.lang.String r8 = new java.lang.String     // Catch:{ all -> 0x001e }
            r8.<init>(r3)     // Catch:{ all -> 0x001e }
            monitor-exit(r0)     // Catch:{ all -> 0x001e }
            return r8
        L_0x00e8:
            monitor-exit(r0)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.bq.m1427(byte, java.lang.String, int):java.lang.String");
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    public static /* synthetic */ List m1447(MediationConfig mediationConfig) {
        int i = f956 + 19;
        f955 = i % 128;
        if (i % 2 != 0) {
            return m1434(mediationConfig);
        }
        m1434(mediationConfig);
        throw null;
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    public final Map<String, bg.b> m1451() {
        HashMap hashMap = new HashMap();
        hashMap.put(m1433("౺⁖짧ⷲ喣鎟?ꙴ졩ꖥ㘄ᵀ౺⁖橇艹꿮獗從ࡡຟ鲋꺓", 27 - (ViewConfiguration.getPressedStateDuration() >> 16)).intern(), new bg.b() {
            /* renamed from: ﾒ  reason: contains not printable characters */
            public final Object m1470(List<Object> list, ch chVar) {
                return bq.m1417();
            }
        });
        hashMap.put(m1433("౺⁖ꆄ࠘嬸枙齡먞䷫硊᭭ᄣ⬝ꝫᨾ깼ꭶ", Color.alpha(0) + 22).intern(), new bg.b() {
            /* renamed from: ﾒ  reason: contains not printable characters */
            public final Object m1460(List<Object> list, ch chVar) {
                return bq.m1442((Constants.AdType) list.get(0));
            }
        });
        hashMap.put(m1427((byte) ((TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 27), "\u000f\b\f(\u000e\u0018\b\u0002\u0004\u0000\r\u001c\u0005\u0006\u0000\u0012\u0012\u0001\u000f\u0002\u000f\u0003\f\u0000\u0014\u000e\u0016\u0000", (ViewConfiguration.getScrollBarFadeDuration() >> 16) + 30).intern(), new bg.b() {
            /* renamed from: ﾒ  reason: contains not printable characters */
            public final Object m1456(List<Object> list, ch chVar) {
                return bq.m1425((ImpressionData) list.get(0));
            }
        });
        hashMap.put(m1433("౺⁖弒懠㣼ﴎ㞒惋ゎᵬﬅ薶⌷?잤컡壥֐䤐頲ཱ喽朁䶼ʕ丏ꀣ䢆?", (ViewConfiguration.getEdgeSlop() >> 16) + 29).intern(), new bg.b() {
            /* renamed from: ﾒ  reason: contains not printable characters */
            public final Object m1464(List<Object> list, ch chVar) {
                return bq.m1438((ImpressionData) list.get(0));
            }
        });
        hashMap.put(m1427((byte) (9 - Color.alpha(0)), "\u000f\b\f(\u000e\u0018\b\u0002||\u0004\u0000\r\u001c\u0005\u0006\u0000'\u0000\b\u0003\u0002\n\u0002\b\t\u0017\u0001%&\u0002\b\n\u0004\u0000\r", 36 - Color.alpha(0)).intern(), new bg.b() {
            /* renamed from: ﾒ  reason: contains not printable characters */
            public final Object m1462(List<Object> list, ch chVar) {
                return bq.m1450((ImpressionData) list.get(0));
            }
        });
        hashMap.put(m1427((byte) (View.resolveSize(0, 0) + 62), "\u000f\b\f(\u000e\u0018\b\u0002±±\u0004\u0000\r\u001c\u0005\u0006\u0006 \u0003\u000f\u0000\u000b\u0001\u0017\u0003)\u0010\u0017£", (ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 29).intern(), new bg.b() {
            /* renamed from: ﾒ  reason: contains not printable characters */
            public final Object m1463(List<Object> list, ch chVar) {
                return bq.m1432((ImpressionData) list.get(0));
            }
        });
        hashMap.put(m1427((byte) (ExpandableListView.getPackedPositionChild(0) + 36), "\u000f\b\f(\u000e\u0018\b\u0002\u0004\u0000\r\u001c\u0005\u0006\u0002'\u0002\u000b\u0004\u0005\f\u0000\u001e\u0005", 26 - KeyEvent.getDeadChar(0, 0)).intern(), new bg.b() {
            /* renamed from: ﾒ  reason: contains not printable characters */
            public final Object m1466(List<Object> list, ch chVar) {
                return bq.m1445((ImpressionData) list.get(0));
            }
        });
        hashMap.put(m1433("౺⁖弒懠㣼ﴎ㞒惋ゎᵬﬅ薶⌷?잤컡㦲ꩬ阃ꤥ泮楀졭㗾", (ExpandableListView.getPackedPositionForChild(0, 0) > 0 ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0 ? 0 : -1)) + 27).intern(), new bg.b() {
            /* renamed from: ﾒ  reason: contains not printable characters */
            public final Object m1461(List<Object> list, ch chVar) {
                return Double.valueOf(bq.m1423((ImpressionData) list.get(0)));
            }
        });
        hashMap.put(m1427((byte) (6 - (ViewConfiguration.getTapTimeout() >> 16)), "\u000f\b\f(\u000e\u0018\b\u0002yy\u0004\u0000\r\u001c\u0005\u0006\u0005\u000b\b\u0002\u0005\u0006\u0004&\u0005\u001dj", 27 - (ViewConfiguration.getMaximumFlingVelocity() >> 16)).intern(), new bg.b() {
            /* renamed from: ﾒ  reason: contains not printable characters */
            public final Object m1467(List<Object> list, ch chVar) {
                return bq.m1418((ImpressionData) list.get(0));
            }
        });
        hashMap.put(m1433("౺⁖弒懠㣼ﴎ㞒惋ゎᵬﬅ薶⌷?잤컡䖦卧蟫嘲럲鎟옥喪霑ࠐ懵쩧?기㥿侵", Drawable.resolveOpacity(0, 0) + 33).intern(), new bg.b() {
            /* renamed from: ﾒ  reason: contains not printable characters */
            public final Object m1465(List<Object> list, ch chVar) {
                return bq.m1421((ImpressionData) list.get(0));
            }
        });
        hashMap.put(m1427((byte) (5 - View.resolveSize(0, 0)), "\u000f\b\f(\u000e\u0018\b\u0002xx\u0004\u0000\r\u001c\u0005\u0006\u0005\u000b\u0003\u0012\u0019\u0000\u0001\n\f\u001ci", ((byte) KeyEvent.getModifierMetaStateMask()) + 28).intern(), new bg.b() {
            /* renamed from: ﾒ  reason: contains not printable characters */
            public final Object m1469(List<Object> list, ch chVar) {
                return bq.m1419((ImpressionData) list.get(0));
            }
        });
        hashMap.put(m1433("౺⁖ꆄ࠘ぇ≭ɾ묬", (ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 8).intern(), new bg.b() {
            /* renamed from: ﾒ  reason: contains not printable characters */
            public final Object m1454(List<Object> list, ch chVar) {
                return bq.m1431((FairBid.AdsConfig) list.get(0));
            }
        });
        hashMap.put(m1433("౺⁖睡₈컄൚㞒惋", TextUtils.indexOf("", "", 0, 0) + 8).intern(), new bg.b() {
            /* renamed from: ﾒ  reason: contains not printable characters */
            public final Object m1468(List<Object> list, ch chVar) {
                return bq.m1428((FairBid.AdsConfig) list.get(0));
            }
        });
        hashMap.put(m1427((byte) ((Process.myPid() >> 22) + 25), "\u000f\b\u0003\f\u0003\u0005\u001a\u0000\u0002\b\r\u0005\b\u0007\u0001\n%\n\u0005\u0006\u0004\u0000\b\f", (ViewConfiguration.getPressedStateDuration() >> 16) + 24).intern(), new bg.b() {
            /* renamed from: ﾒ  reason: contains not printable characters */
            public final Object m1472(List<Object> list, ch chVar) {
                return bq.m1447((MediationConfig) list.get(0));
            }
        });
        hashMap.put(m1433("౺⁖䇶岐硊᭭ᄣ⬝ꝫȌᨾ깼ꭶ", ((byte) KeyEvent.getModifierMetaStateMask()) + 19).intern(), new bg.b() {
            /* renamed from: ﾒ  reason: contains not printable characters */
            public final Object m1473(List<Object> list, ch chVar) {
                return bq.m1430((Placement) list.get(0));
            }
        });
        hashMap.put(m1433("౺⁖䇶岐硊᭭ᄣ⬝ꝫ땙Ⓥꝫ", 15 - TextUtils.lastIndexOf("", '0', 0, 0)).intern(), new bg.b() {
            /* renamed from: ﾒ  reason: contains not printable characters */
            public final Object m1455(List<Object> list, ch chVar) {
                return bq.m1446((Placement) list.get(0));
            }
        });
        hashMap.put(m1433("౺⁖䇶岐硊᭭ᄣ⬝ꝫ팚⣞銥識᝽嘲럲", (ViewConfiguration.getScrollBarFadeDuration() >> 16) + 20).intern(), new bg.b() {
            /* renamed from: ﾒ  reason: contains not printable characters */
            public final Object m1471(List<Object> list, ch chVar) {
                return bq.m1449((MediationManager) list.get(0));
            }
        });
        hashMap.put(m1427((byte) (Color.red(0) + Sdk$SDKError.Reason.INVALID_LOG_ERROR_ENDPOINT_VALUE), "\u000f\b\u0003\f\u0005\u0010\u000e\u001b\u0005$\n#é", 12 - TextUtils.lastIndexOf("", '0', 0)).intern(), new bg.b() {
            /* renamed from: ﾒ  reason: contains not printable characters */
            public final Object m1474(List<Object> list, ch chVar) {
                return bq.m1443((String) list.get(0));
            }
        });
        hashMap.put(m1433("옥喪弒懠嘲럲ി⢆䓐⼑喣訔퀏ꪰ?邅뾠䃲ꦬ", Gravity.getAbsoluteGravity(0, 0) + 23).intern(), new bg.b() {
            /* renamed from: ﾒ  reason: contains not printable characters */
            public final Object m1458(List<Object> list, ch chVar) {
                bq.m1440((InterstitialListener) list.get(0));
                return null;
            }
        });
        hashMap.put(m1427((byte) (64 - (ViewConfiguration.getTapTimeout() >> 16)), "\b\u0004\u0000(\u0003\u0016\u0002\u000b\u0003\u0002\u0006%\u0004\n\u0006\u0002\b\u0000²", (ViewConfiguration.getTouchSlop() >> 8) + 19).intern(), new bg.b() {
            /* renamed from: ﾒ  reason: contains not printable characters */
            public final Object m1457(List<Object> list, ch chVar) {
                bq.m1435((RewardedListener) list.get(0));
                return null;
            }
        });
        hashMap.put(m1427((byte) (TextUtils.indexOf("", '0', 0, 0) + 119), "\u000b\u0012\b\u0004\f\u0002\u001a\u0001\u0002\u000b\u0006\u0002Ú", (ViewConfiguration.getKeyRepeatDelay() >> 16) + 13).intern(), new bg.b() {
            /* renamed from: ﾒ  reason: contains not printable characters */
            public final Object m1459(List<Object> list, ch chVar) {
                return Boolean.valueOf(bq.m1422());
            }
        });
        int i = f955 + 79;
        f956 = i % 128;
        if (i % 2 == 0) {
            return hashMap;
        }
        throw null;
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    private static String m1444(FairBid.AdsConfig adsConfig) {
        int i = f955 + 67;
        f956 = i % 128;
        int i2 = i % 2;
        String str = adsConfig.store;
        if (i2 == 0) {
            return str;
        }
        throw null;
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    private static Constants.AdType m1448(Placement placement) {
        int i = f956 + 91;
        f955 = i % 128;
        if (i % 2 != 0) {
            Constants.AdType adType = placement.getAdType();
            f955 = (f956 + Sdk$SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE) % 128;
            return adType;
        }
        placement.getAdType();
        throw null;
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    private static List<AdapterConfiguration> m1434(MediationConfig mediationConfig) {
        int i = f956 + 71;
        f955 = i % 128;
        if (i % 2 != 0) {
            return mediationConfig.getAdapterConfigurations();
        }
        mediationConfig.getAdapterConfigurations();
        throw null;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v1, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v5, resolved type: char[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v6, resolved type: java.lang.String} */
    /* JADX WARNING: Failed to insert additional move for type inference */
    /* JADX WARNING: Multi-variable type inference failed */
    /* renamed from: ﻛ  reason: contains not printable characters */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static java.lang.String m1433(java.lang.String r12, int r13) {
        /*
            if (r12 == 0) goto L_0x0006
            char[] r12 = r12.toCharArray()
        L_0x0006:
            char[] r12 = (char[]) r12
            java.lang.Object r0 = com.ironsource.adqualitysdk.sdk.i.m.f2892
            monitor-enter(r0)
            int r1 = r12.length     // Catch:{ all -> 0x005b }
            char[] r1 = new char[r1]     // Catch:{ all -> 0x005b }
            r2 = 0
            com.ironsource.adqualitysdk.sdk.i.m.f2891 = r2     // Catch:{ all -> 0x005b }
            r3 = 2
            char[] r3 = new char[r3]     // Catch:{ all -> 0x005b }
        L_0x0014:
            int r4 = com.ironsource.adqualitysdk.sdk.i.m.f2891     // Catch:{ all -> 0x005b }
            int r5 = r12.length     // Catch:{ all -> 0x005b }
            if (r4 >= r5) goto L_0x006e
            char r5 = r12[r4]     // Catch:{ all -> 0x005b }
            r3[r2] = r5     // Catch:{ all -> 0x005b }
            int r4 = r4 + 1
            char r4 = r12[r4]     // Catch:{ all -> 0x005b }
            r5 = 1
            r3[r5] = r4     // Catch:{ all -> 0x005b }
            r4 = 58224(0xe370, float:8.1589E-41)
            r6 = r2
        L_0x0028:
            r7 = 16
            if (r6 >= r7) goto L_0x005d
            char r7 = r3[r5]     // Catch:{ all -> 0x005b }
            char r8 = r3[r2]     // Catch:{ all -> 0x005b }
            int r9 = r8 + r4
            int r10 = r8 << 4
            char r11 = f960     // Catch:{ all -> 0x005b }
            int r10 = r10 + r11
            r9 = r9 ^ r10
            int r10 = r8 >>> 5
            char r11 = f959     // Catch:{ all -> 0x005b }
            int r10 = r10 + r11
            r9 = r9 ^ r10
            int r7 = r7 - r9
            char r7 = (char) r7     // Catch:{ all -> 0x005b }
            r3[r5] = r7     // Catch:{ all -> 0x005b }
            int r9 = r7 + r4
            int r10 = r7 << 4
            char r11 = f962     // Catch:{ all -> 0x005b }
            int r10 = r10 + r11
            r9 = r9 ^ r10
            int r7 = r7 >>> 5
            char r10 = f961     // Catch:{ all -> 0x005b }
            int r7 = r7 + r10
            r7 = r7 ^ r9
            int r8 = r8 - r7
            char r7 = (char) r8     // Catch:{ all -> 0x005b }
            r3[r2] = r7     // Catch:{ all -> 0x005b }
            r7 = 40503(0x9e37, float:5.6757E-41)
            int r4 = r4 - r7
            int r6 = r6 + 1
            goto L_0x0028
        L_0x005b:
            r12 = move-exception
            goto L_0x0075
        L_0x005d:
            int r4 = com.ironsource.adqualitysdk.sdk.i.m.f2891     // Catch:{ all -> 0x005b }
            char r6 = r3[r2]     // Catch:{ all -> 0x005b }
            r1[r4] = r6     // Catch:{ all -> 0x005b }
            int r6 = r4 + 1
            char r5 = r3[r5]     // Catch:{ all -> 0x005b }
            r1[r6] = r5     // Catch:{ all -> 0x005b }
            int r4 = r4 + 2
            com.ironsource.adqualitysdk.sdk.i.m.f2891 = r4     // Catch:{ all -> 0x005b }
            goto L_0x0014
        L_0x006e:
            java.lang.String r12 = new java.lang.String     // Catch:{ all -> 0x005b }
            r12.<init>(r1, r2, r13)     // Catch:{ all -> 0x005b }
            monitor-exit(r0)     // Catch:{ all -> 0x005b }
            return r12
        L_0x0075:
            monitor-exit(r0)
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.bq.m1433(java.lang.String, int):java.lang.String");
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    private static PlacementType m1436(Constants.AdType adType) {
        int i = f956 + 53;
        f955 = i % 128;
        int i2 = i % 2;
        PlacementType placementType = adType.getPlacementType();
        if (i2 == 0) {
            int i3 = 86 / 0;
        }
        return placementType;
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    private static String m1437(FairBid.AdsConfig adsConfig) {
        f956 = (f955 + 7) % 128;
        String str = adsConfig.appId;
        f955 = (f956 + 95) % 128;
        return str;
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    private static String m1439(Placement placement) {
        int i = f956 + 65;
        f955 = i % 128;
        if (i % 2 != 0) {
            String name = placement.getName();
            f955 = (f956 + 103) % 128;
            return name;
        }
        placement.getName();
        throw null;
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    private static void m1441(RewardedListener rewardedListener) {
        f956 = (f955 + 5) % 128;
        Rewarded.setRewardedListener(rewardedListener);
        f955 = (f956 + 61) % 128;
    }
}
