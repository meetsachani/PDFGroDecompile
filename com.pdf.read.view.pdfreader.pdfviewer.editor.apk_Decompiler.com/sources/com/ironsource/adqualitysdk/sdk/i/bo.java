package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.ImageFormat;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.hyprmx.android.sdk.api.data.Ad;
import com.hyprmx.android.sdk.api.data.OfferCacheEntity;
import com.hyprmx.android.sdk.api.data.WebTrafficObject;
import com.hyprmx.android.sdk.core.DependencyHolder;
import com.hyprmx.android.sdk.core.HyprMXController;
import com.hyprmx.android.sdk.model.PreloadedVastData;
import com.hyprmx.android.sdk.placement.PlacementController;
import com.ironsource.adqualitysdk.sdk.i.bg;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

public final class bo extends bg {

    /* renamed from: ﻐ  reason: contains not printable characters */
    private static long f926 = -3586115473121089962L;

    /* renamed from: ﻛ  reason: contains not printable characters */
    private static int f927 = 0;

    /* renamed from: ﾇ  reason: contains not printable characters */
    private static char[] f928 = null;

    /* renamed from: ﾒ  reason: contains not printable characters */
    private static int f929 = 1;

    static {
        char[] cArr = new char[1080];
        ByteBuffer.wrap("ñ'\u0017b=B h`;½tÃè6\u000e`\u0014\u0000^æ\nÌÈ³Y\u0004Êf*L\u00072\u0019Zÿ8å\u0000Hæ/ÌÜ³p\u0015ö\u0000Hæ/ÌÜ³p\u0015öfGL52Þ\u0019rÿ.åÝÌd²2Ñx\u0000Pæ:ÌÍ³a=ÃfaL42Ä\u0019Rÿ%åÂÌm\u0000Aæ2e©Þ©1ÖüÛ\u001a'\u0003)ÙW>|ù0©××ý<\u001adr\u0010Xý'Z\r\u0003ëûòTØ\u000b¦àdk\tqõXH&.\fáëJñ5 `GJ´5\u0018\u001f}ùà<Ê@´·\u001eyQc¨J\u00144_\u001e¹ù\u0011NÈ¨¯\\ýð×1v(Ó\u0002¿|RWÐ±µ«WÿüÖ]1þ+\u0005u|àV°K«ïÿVÖõ0¨*]\u0005äªY_°æ|\u0007]°¥ÏHåT\u0003³\u001a\u00100LN¹e\u001a\u0016·°\u0002Î^ä¢\u0003\u0001\u0019m7¶NFdu¸\u0001·.Í¹ä\u0006\u0002c\u0018¨7\u001eMek¹\u0003 ¶ìÍ\u000bëx\u0001Ô\u001816RL÷k\u001bvô¶\u0011ÌsêÛ\u0001-\u001fy5ÚL,jQÄ)µoÓËê\"\u0000r\u001eÑ5\fSyiÀ\u000e{´Â\u0000Hæ/ÌÜ³p\u0015öfJL52ÿ\u0019`ÿ:å×Ìz²-õie\u0014Kß2z\u0018\u000bþÌåw\u0000cæ9ÌÁ³,0×ftL(2Ý\u0019~ÿråÓÌf²:Æee\tKÒ2\"\u0018\u0011þÜåeËJ±Ûs~\u0012dÕKd1\u0001\u0017ÊþmäDÊ±o\u001c}°dUJ60\u0017uý?ã Êz°\u0017º}mc5I©0T\u0016\u001füºãKÉ\f¯·\u0000Hæ/ÌÜ³p\u0015öfKL<2Ö\u0019cÿ.åäÌa²;Ãoe\u0012K÷2o\u0018\u0016þÑåxË\r±Îi;\u0015ÝO÷·Z¢FD¡]\u0002w^\t«\"\bÄ\u0004Þ¥÷\u0010L£°D\u0013^p¤\tT#gÅªÞ\u0013ð<­£\u0005Ed_£p\u0012\nw,¼Å\u001bß2ñþ\u0019¬jFÆ_#q@\u000bý,\nÆ`ØÕñ\u0018R­×F\rXurÙ\u000b$-AÇÙØ ògÎ­;GxYß\u0000Hæ/ÌÜ³p\u0015öfVL?2Á\u0019sÿ5åÀÌm²:ýde\u0006KÙ2~\u0018\u000fþÙåzË\r±Õ~~'dßKf1\u0001\u0017Èþ}ä\u001eÊ¹N¨Ö.ýÃ×ß18(\u0002Ç|2W±«<üÕÖ)1+æ\u0005=|ÍVþ°3«¥ÿ4Ö0ý*:\u0005îY%°ª«gÿÙó3_*º\u0004Ù~yY³î­\\þïØB3-Ò\u0007K~©Xö²Q­ öáUØ¢2ú,Q\u0007að[I²®¬çRá±Û\u0016\u0000Hæ/ÌÜ³p\u0015öfFL;2Ã\u0019cÿ\nåÛÌm²)÷ee\u000eKÂ2~\u0018\rþÔåbË\u0001±È*ÒÌµæFê³UlLÈf¡\u0018Y3èÕÏAæ÷³²mUÿOaX\u0018ä2ÔNÏøáR\u0000Hæ/ÌÜ³p\u0015öfSL?2Ò\u0019Rÿ.åÓÌn²8Ýie6Kß2i\u0018\u0015þûåaË\n±Îb~\tdÐK~1\r\u0017Ìëò\r'wXÚrPØ§ÙeòÞ\u0014¤\u000ea'ÁYs}Î\u0000Wæ3ÌÎ³V*ÏfbL<2Ù\u0019eÿ\u0013åÐÌb²;×~\tãïÅzºâv{oÖE;m\u0010Ñö½ìTÅð4EÒ\"øÑ}­\u0018KûREx2\u0006Ü-yË?Ñòøj!¬ÜKDQ\u0002Õ\u0006u,\u001dÊÚÑoÿ\u0005Ò¬o6AÐ&úÕy¯\u001cIÿP@z!\u0004Ø/fÉ1Óíúh2®ÊI@S\u0006}Ñ\u0004q.\u0019ÈÞÓký\u0001Ö®k\u0000Hæ/ÌÜ³p\u0015öfKL<2Ö\u0019cÿ.ååÌm²<âce\u0005KÁ2O\u0018\rþÖåzË\u0016±Õ|~\ndÙK`\u001b,ýK×¸¨\u0014qd}7W[)¶\u00024äQþ³×\u001b\u0000Hæ/ÌÜ³p\u0015öfSL?2Ò\u0019Pÿ5å×Ì²\u001dØce\u0005KØ2x\u0000Hæ/ÌÜ³p\u0015öfKL<2Ö\u0019cÿ.åäÌa²;Ãoe\u0012Kþ2m\u0018\fþÜåbË\u0001±ÈEÎ£±KöæÜ«:y#ì\t¾wF\\âº¯ {è÷±ÝQ:ç \u000eEwÁ]»J ûôUÝô;ø9\u001e^4­K\u0001ad&´@Ê¨á\u0007\u0007n\u001d¬4\u0017J[`·\u0014}³«Ê\u0018àaÊS,4\u0006ÇykS\u000eµí¬L*øÂÓm5\u0004/Æ\u0006}x1RÝµ~¯\u0017ÁørÒ\u000b4ï/|\u0001\f{ÕRn´\u0013®Â{\u0019\rÿjÕª5Pf³\u0003Um+\u00004æjüÕ?«Zf;|LR+ \u0001Sç\u0000cæ9ÌÁ³,0×ftL(2Ý\u0019~ÿråÓÌf²:Æee\tKÒ2\"\u0018\u0011þÜåeËJ±Õf~\u0003dÎK~1\t\u0017Çþ:ä\"Ê¹±f\u001e}d@J,0¶\u0017uý\u0007ãµÊy°\u0000}}c\u0000I£0V\u0016\u001fü¸ã[\u0000gæ3ÌØ³U=ÌfPL(2Ñ\u0019`ÿ:åÛÌk²\u0011Ö`e\u0005KÕ2x\u00187þÊåbË\u0017\u0000gæ3ÌØ³M>ÈfaL(2ó\u0019gÿ?åÚÌm²\u001dØce\u0003KÝ2X\u0018\nþÊåaË\u0011±Ýx~3dÎK~G¨¡ü\u0017ôÞó85!²\u000båu\u001a\u0000gæ3ÌØ³R4ÏfgL?2Ý\u0019cÿ2åÆÌ\\²'Äoe%KØ2y\u0018\u000f\u0000gæ3ÌØ³F=ÞfaL42Ô\u0019cÿ2åÑÌq²\u0016Ûfe\u0004KÓ2~\u0018+þÖå}Ë\u0010±Û~~\u0005dÙCh\u0017Bü=b\u0017\u0015ñùèTÂ\f¼ý@q\rkâBC<\b\u0016ÙñJ\u0000gæ3ÌØ³R4ÏfgL?2Ý\u0019cÿ2åÆÌK²1Ú~e\u0012KÙ2`\u0018\u000eþÝå|\u0000gæ3ÌØ³R*ËfhL52Ñ\u0019bÿ9åÖÌL²?Àk\u000e|è(ÂÃ½I\"qÇh~B,<Î\u0017iñ\"ëÛÂ`\u0000Ræ\u0013Ìû³C\nêfAL\u001e:øÜ©öIö£»EL\\áv¢\bU#þÅ¬ßO\u0000Iæ\u0018Ìú³C\u0014çf@týª¸KÇîí¢\u000bS\u0012þ8½FJmô£H¸áÆ¨ìC".getBytes("ISO-8859-1")).asCharBuffer().get(cArr, 0, 1080);
        f928 = cArr;
    }

    public bo(String str) {
        super(str);
    }

    /* renamed from: ﮐ  reason: contains not printable characters */
    private static DependencyHolder m1338() {
        f927 = (f929 + 19) % 128;
        DependencyHolder dependencyHolder = DependencyHolder.INSTANCE;
        f927 = (f929 + 47) % 128;
        return dependencyHolder;
    }

    /* renamed from: ﱡ  reason: contains not printable characters */
    public static /* synthetic */ DependencyHolder m1339() {
        int i = f927 + 5;
        f929 = i % 128;
        if (i % 2 != 0) {
            DependencyHolder r0 = m1338();
            int i2 = f927 + 1;
            f929 = i2 % 128;
            if (i2 % 2 != 0) {
                return r0;
            }
            throw null;
        }
        m1338();
        throw null;
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    public static /* synthetic */ PlacementController m1341(HyprMXController hyprMXController) {
        f929 = (f927 + 107) % 128;
        PlacementController r2 = m1346(hyprMXController);
        int i = f929 + 101;
        f927 = i % 128;
        if (i % 2 != 0) {
            int i2 = 0 / 0;
        }
        return r2;
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    public static /* synthetic */ PreloadedVastData m1344(DependencyHolder dependencyHolder) {
        f927 = (f929 + 75) % 128;
        PreloadedVastData r1 = m1345(dependencyHolder);
        f927 = (f929 + 109) % 128;
        return r1;
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    public static /* synthetic */ Object m1348(String str) {
        int i = f929 + 107;
        f927 = i % 128;
        if (i % 2 == 0) {
            return m1340(str);
        }
        m1340(str);
        throw null;
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    public static /* synthetic */ String m1353(Ad ad) {
        int i = f929 + Sdk$SDKError.Reason.INVALID_RI_ENDPOINT_VALUE;
        f927 = i % 128;
        if (i % 2 == 0) {
            return m1349(ad);
        }
        m1349(ad);
        throw null;
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:116:0x0570, code lost:
        switch(r2) {
            case 0: goto L_0x05c3;
            case 1: goto L_0x05c0;
            case 2: goto L_0x05bd;
            case 3: goto L_0x05ba;
            case 4: goto L_0x05b7;
            case 5: goto L_0x05b4;
            case 6: goto L_0x05b1;
            case 7: goto L_0x05ae;
            case 8: goto L_0x05ae;
            case 9: goto L_0x05ab;
            case 10: goto L_0x05ab;
            case 11: goto L_0x05a8;
            case 12: goto L_0x05a8;
            case 13: goto L_0x05a5;
            case 14: goto L_0x05a5;
            case 15: goto L_0x05a2;
            case 16: goto L_0x059f;
            case 17: goto L_0x059c;
            case 18: goto L_0x0599;
            case 19: goto L_0x0596;
            case 20: goto L_0x0593;
            case 21: goto L_0x0590;
            case 22: goto L_0x058d;
            case 23: goto L_0x058a;
            case 24: goto L_0x0587;
            case 25: goto L_0x0584;
            case 26: goto L_0x0581;
            case 27: goto L_0x057e;
            case 28: goto L_0x057b;
            case 29: goto L_0x0578;
            case 30: goto L_0x0575;
            case 31: goto L_0x0575;
            default: goto L_0x0573;
        };
     */
    /* JADX WARNING: Code restructure failed: missing block: B:117:0x0573, code lost:
        return null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:118:0x0575, code lost:
        return com.hyprmx.android.sdk.overlay.HyprMXBrowserActivity.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:119:0x0578, code lost:
        return com.hyprmx.android.sdk.graphics.HyprMXSkipController.Listener.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:120:0x057b, code lost:
        return com.hyprmx.android.sdk.graphics.HyprMXSkipController.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:121:0x057e, code lost:
        return com.hyprmx.android.sdk.activity.OfferViewerHandler.OfferViewerHandlerListener.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:122:0x0581, code lost:
        return com.hyprmx.android.sdk.activity.OfferViewerHandler.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:123:0x0584, code lost:
        return com.hyprmx.android.sdk.activity.HyprMXWebViewClient.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:124:0x0587, code lost:
        return com.hyprmx.android.sdk.activity.HyprMXWebView.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:125:0x058a, code lost:
        return com.hyprmx.android.sdk.activity.HyprMXOfferWebViewController.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:126:0x058d, code lost:
        return com.hyprmx.android.sdk.activity.HyprMXMraidViewController.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:127:0x0590, code lost:
        return com.hyprmx.android.sdk.graphics.HyprMXLearnMoreController.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:128:0x0593, code lost:
        return com.hyprmx.android.sdk.api.data.WebTrafficObject.WebTrafficURL.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:129:0x0596, code lost:
        return com.hyprmx.android.sdk.api.data.WebTrafficObject.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:130:0x0599, code lost:
        return com.hyprmx.android.sdk.api.data.OfferCacheEntity.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:131:0x059c, code lost:
        return com.hyprmx.android.sdk.activity.HyprMXWebTrafficViewController.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:132:0x059f, code lost:
        return com.hyprmx.android.sdk.activity.HyprMXVastViewController.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:133:0x05a2, code lost:
        return com.hyprmx.android.sdk.activity.HyprMXBaseViewController.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:134:0x05a5, code lost:
        return com.hyprmx.android.sdk.activity.HyprMXRequiredInformationActivity.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:135:0x05a8, code lost:
        return com.hyprmx.android.sdk.activity.HyprMXOfferViewerActivity.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:136:0x05ab, code lost:
        return com.hyprmx.android.sdk.activity.HyprMXNoOffersActivity.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:137:0x05ae, code lost:
        return com.hyprmx.android.sdk.graphics.HyprMXWebViewWithClosableNavBar.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:138:0x05b1, code lost:
        return com.hyprmx.android.sdk.utility.HyprMXProperties.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:139:0x05b4, code lost:
        return com.hyprmx.android.sdk.model.PreloadedVastData.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:140:0x05b7, code lost:
        return com.hyprmx.android.sdk.core.DependencyHolder.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:141:0x05ba, code lost:
        return com.hyprmx.android.sdk.api.data.Ad.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:142:0x05bd, code lost:
        return com.hyprmx.android.sdk.placement.PlacementType.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:143:0x05c0, code lost:
        return com.hyprmx.android.sdk.core.HyprMXController.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:144:0x05c3, code lost:
        return com.hyprmx.android.sdk.core.HyprMX.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:38:0x01c7, code lost:
        r2 = 2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:78:0x03bf, code lost:
        if (r0.equals(m1352(android.widget.ExpandableListView.getPackedPositionType(0) + 16, 554 - (android.os.Process.myPid() >> 22), (char) android.widget.ExpandableListView.getPackedPositionType(0)).intern()) != false) goto L_0x0570;
     */
    /* renamed from: ｋ  reason: contains not printable characters */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Class m1358(java.lang.String r22) {
        /*
            r21 = this;
            r0 = r22
            int r1 = r22.hashCode()
            r2 = 19
            r4 = 15
            r6 = -1
            r8 = 1
            r9 = 30
            r10 = 6
            r11 = 13
            r12 = 25
            r13 = 20
            r14 = 48
            r15 = 24
            r16 = 22
            r7 = 0
            r17 = 2
            r18 = 0
            java.lang.String r3 = ""
            r20 = 16
            r5 = 0
            switch(r1) {
                case -2118473762: goto L_0x0548;
                case -2115661176: goto L_0x0525;
                case -2082076211: goto L_0x04f4;
                case -2060981001: goto L_0x04ce;
                case -1783324338: goto L_0x04ab;
                case -1711062568: goto L_0x0470;
                case -1632261541: goto L_0x044b;
                case -1625751435: goto L_0x0424;
                case -1429076201: goto L_0x03fd;
                case -1345825871: goto L_0x03c3;
                case -1289932600: goto L_0x03a0;
                case -1102538544: goto L_0x0376;
                case -1056910325: goto L_0x034c;
                case -793729563: goto L_0x0327;
                case -684201479: goto L_0x0301;
                case -411143178: goto L_0x02da;
                case -352824194: goto L_0x02b4;
                case -58290677: goto L_0x0286;
                case -52302939: goto L_0x024e;
                case -48720897: goto L_0x0229;
                case 2115: goto L_0x01fa;
                case 5206681: goto L_0x01cb;
                case 99044255: goto L_0x019f;
                case 217655834: goto L_0x017c;
                case 748493318: goto L_0x0146;
                case 902272186: goto L_0x0111;
                case 1056638846: goto L_0x00eb;
                case 1527993897: goto L_0x00c2;
                case 1564846544: goto L_0x009f;
                case 1575934042: goto L_0x0077;
                case 1775126662: goto L_0x0052;
                case 1872662391: goto L_0x002a;
                default: goto L_0x0028;
            }
        L_0x0028:
            goto L_0x056f
        L_0x002a:
            int r1 = android.view.ViewConfiguration.getScrollBarFadeDuration()
            int r1 = r1 >> 16
            int r12 = r12 - r1
            int r1 = android.view.ViewConfiguration.getEdgeSlop()
            int r1 = r1 >> 16
            int r1 = 583 - r1
            int r2 = android.view.View.resolveSize(r5, r5)
            int r2 = r2 + 13325
            char r2 = (char) r2
            java.lang.String r1 = m1352(r12, r1, r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x056f
            r2 = 21
            goto L_0x0570
        L_0x0052:
            int r1 = android.view.KeyEvent.getMaxKeyCode()
            int r1 = r1 >> 16
            int r11 = r11 - r1
            int r1 = android.os.Process.getGidForName(r3)
            int r1 = r1 + 571
            int r2 = android.widget.ExpandableListView.getPackedPositionGroup(r18)
            int r2 = r2 + 2484
            char r2 = (char) r2
            java.lang.String r1 = m1352(r11, r1, r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x056f
            r2 = r13
            goto L_0x0570
        L_0x0077:
            float r1 = android.util.TypedValue.complexToFraction(r5, r7, r7)
            int r1 = (r1 > r7 ? 1 : (r1 == r7 ? 0 : -1))
            int r1 = r1 + r15
            float r2 = android.view.ViewConfiguration.getScrollFriction()
            int r2 = (r2 > r7 ? 1 : (r2 == r7 ? 0 : -1))
            int r2 = r2 + 692
            float r3 = android.media.AudioTrack.getMinVolume()
            int r3 = (r3 > r7 ? 1 : (r3 == r7 ? 0 : -1))
            char r3 = (char) r3
            java.lang.String r1 = m1352(r1, r2, r3)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x056f
            r2 = 26
            goto L_0x0570
        L_0x009f:
            int r1 = android.widget.ExpandableListView.getPackedPositionGroup(r18)
            int r1 = r1 + r15
            int r2 = android.widget.ExpandableListView.getPackedPositionChild(r18)
            int r2 = 459 - r2
            int r3 = android.os.Process.myPid()
            int r3 = r3 >> 22
            char r3 = (char) r3
            java.lang.String r1 = m1352(r1, r2, r3)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x056f
            r2 = r4
            goto L_0x0570
        L_0x00c2:
            int r1 = android.view.View.MeasureSpec.makeMeasureSpec(r5, r5)
            int r1 = 16 - r1
            int r2 = android.os.Process.getGidForName(r3)
            int r2 = 537 - r2
            int r3 = android.view.ViewConfiguration.getJumpTapTimeout()
            int r3 = r3 >> 16
            r4 = 60349(0xebbd, float:8.4567E-41)
            int r4 = r4 - r3
            char r3 = (char) r4
            java.lang.String r1 = m1352(r1, r2, r3)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x056f
            r2 = 18
            goto L_0x0570
        L_0x00eb:
            int r1 = android.text.TextUtils.indexOf(r3, r3, r5, r5)
            int r1 = r1 + 33
            int r2 = android.view.ViewConfiguration.getKeyRepeatDelay()
            int r2 = r2 >> 16
            int r2 = r2 + 362
            int r3 = android.os.Process.getThreadPriority(r5)
            int r3 = r3 + r13
            int r3 = r3 >> r10
            char r3 = (char) r3
            java.lang.String r1 = m1352(r1, r2, r3)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x056f
            r2 = r11
            goto L_0x0570
        L_0x0111:
            int r1 = android.view.MotionEvent.axisFromString(r3)
            int r15 = r15 - r1
            int r1 = android.text.TextUtils.lastIndexOf(r3, r14, r5, r5)
            int r1 = 607 - r1
            int r2 = android.view.ViewConfiguration.getScrollBarFadeDuration()
            int r2 = r2 >> 16
            int r2 = r2 + 13833
            char r2 = (char) r2
            java.lang.String r1 = m1352(r15, r1, r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x056f
            int r0 = f929
            int r0 = r0 + r4
            int r1 = r0 % 128
            f927 = r1
            int r0 = r0 % 2
            if (r0 == 0) goto L_0x0142
            r2 = 94
            goto L_0x0570
        L_0x0142:
            r2 = r16
            goto L_0x0570
        L_0x0146:
            int r1 = android.view.View.getDefaultSize(r5, r5)
            int r2 = r2 - r1
            float r1 = android.view.ViewConfiguration.getScrollFriction()
            int r1 = (r1 > r7 ? 1 : (r1 == r7 ? 0 : -1))
            int r1 = r1 + 673
            int r3 = android.view.KeyEvent.getModifierMetaStateMask()
            byte r3 = (byte) r3
            int r3 = -1 - r3
            char r3 = (char) r3
            java.lang.String r1 = m1352(r2, r1, r3)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x056f
            int r0 = f929
            int r0 = r0 + 37
            int r1 = r0 % 128
            f927 = r1
            int r0 = r0 % 2
            if (r0 == 0) goto L_0x0179
            r2 = 112(0x70, float:1.57E-43)
            goto L_0x0570
        L_0x0179:
            r2 = r12
            goto L_0x0570
        L_0x017c:
            int r1 = android.view.View.MeasureSpec.getSize(r5)
            int r1 = 16 - r1
            int r2 = android.graphics.Color.green(r5)
            int r9 = r9 - r2
            int r2 = android.view.ViewConfiguration.getScrollBarFadeDuration()
            int r2 = r2 >> 16
            char r2 = (char) r2
            java.lang.String r1 = m1352(r1, r9, r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x056f
            r2 = r8
            goto L_0x0570
        L_0x019f:
            int r1 = android.graphics.Color.blue(r5)
            int r11 = r11 - r1
            int r1 = android.graphics.Color.blue(r5)
            int r1 = r1 + 46
            int r2 = android.view.ViewConfiguration.getTapTimeout()
            int r2 = r2 >> 16
            char r2 = (char) r2
            java.lang.String r1 = m1352(r11, r1, r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x056f
            int r0 = f929
            int r0 = r0 + 109
            int r0 = r0 % 128
            f927 = r0
        L_0x01c7:
            r2 = r17
            goto L_0x0570
        L_0x01cb:
            int r1 = android.text.TextUtils.lastIndexOf(r3, r14)
            int r13 = r13 - r1
            int r1 = android.os.Process.myTid()
            int r1 = r1 >> 22
            int r1 = r1 + 791
            long r2 = android.os.SystemClock.elapsedRealtime()
            int r2 = (r2 > r18 ? 1 : (r2 == r18 ? 0 : -1))
            int r2 = 6470 - r2
            char r2 = (char) r2
            java.lang.String r1 = m1352(r13, r1, r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x056f
            int r0 = f927
            int r0 = r0 + 105
            int r0 = r0 % 128
            f929 = r0
            r2 = r9
            goto L_0x0570
        L_0x01fa:
            int r1 = android.view.View.MeasureSpec.makeMeasureSpec(r5, r5)
            int r1 = 2 - r1
            int r2 = android.text.TextUtils.lastIndexOf(r3, r14)
            int r2 = 58 - r2
            int r3 = android.text.TextUtils.getOffsetAfter(r3, r5)
            char r3 = (char) r3
            java.lang.String r1 = m1352(r1, r2, r3)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x056f
            int r0 = f929
            int r0 = r0 + 45
            int r1 = r0 % 128
            f927 = r1
            int r0 = r0 % 2
            if (r0 == 0) goto L_0x0226
            goto L_0x01c7
        L_0x0226:
            r2 = 3
            goto L_0x0570
        L_0x0229:
            int r1 = android.view.ViewConfiguration.getPressedStateDuration()
            int r1 = r1 >> 16
            int r1 = r1 + r12
            int r2 = android.view.ViewConfiguration.getMaximumDrawingCacheSize()
            int r2 = r2 >> r15
            int r2 = 280 - r2
            int r3 = android.graphics.Color.red(r5)
            char r3 = (char) r3
            java.lang.String r1 = m1352(r1, r2, r3)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x056f
            r2 = 11
            goto L_0x0570
        L_0x024e:
            r1 = 16777268(0x1000034, float:2.3510033E-38)
            int r2 = android.graphics.Color.rgb(r5, r5, r5)
            int r2 = r2 + r1
            int r1 = android.text.TextUtils.indexOf(r3, r14)
            int r1 = r1 + 813
            r3 = 16777216(0x1000000, float:2.3509887E-38)
            int r4 = android.graphics.Color.rgb(r5, r5, r5)
            int r4 = r4 + r3
            char r3 = (char) r4
            java.lang.String r1 = m1352(r2, r1, r3)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x056f
            int r0 = f927
            int r0 = r0 + 3
            int r1 = r0 % 128
            f929 = r1
            int r0 = r0 % 2
            if (r0 != 0) goto L_0x0282
            r2 = 38
            goto L_0x0570
        L_0x0282:
            r2 = 31
            goto L_0x0570
        L_0x0286:
            int r1 = android.view.KeyEvent.keyCodeFromString(r3)
            int r15 = r15 - r1
            int r1 = android.view.ViewConfiguration.getTouchSlop()
            int r1 = r1 >> 8
            int r1 = 484 - r1
            int r2 = android.graphics.Color.red(r5)
            int r2 = 10906 - r2
            char r2 = (char) r2
            java.lang.String r1 = m1352(r15, r1, r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x056f
            int r0 = f929
            int r0 = r0 + 71
            int r0 = r0 % 128
            f927 = r0
            r2 = r20
            goto L_0x0570
        L_0x02b4:
            int r1 = android.os.Process.getGidForName(r3)
            int r1 = 16 - r1
            int r2 = android.text.TextUtils.getOffsetBefore(r3, r5)
            int r2 = r2 + 77
            r4 = 37939(0x9433, float:5.3164E-41)
            int r3 = android.text.TextUtils.indexOf(r3, r14, r5, r5)
            int r4 = r4 - r3
            char r3 = (char) r4
            java.lang.String r1 = m1352(r1, r2, r3)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x056f
            r2 = 5
            goto L_0x0570
        L_0x02da:
            int r1 = android.graphics.Color.blue(r5)
            int r1 = 57 - r1
            int r2 = android.widget.ExpandableListView.getPackedPositionChild(r18)
            int r2 = 304 - r2
            int r3 = android.text.TextUtils.indexOf(r3, r3)
            int r3 = r3 + 15222
            char r3 = (char) r3
            java.lang.String r1 = m1352(r1, r2, r3)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == r8) goto L_0x02fd
            goto L_0x056f
        L_0x02fd:
            r2 = 12
            goto L_0x0570
        L_0x0301:
            int r1 = android.text.TextUtils.indexOf(r3, r3, r5, r5)
            int r13 = r13 - r1
            int r1 = android.view.KeyEvent.keyCodeFromString(r3)
            int r1 = r1 + 743
            r2 = 63601(0xf871, float:8.9124E-41)
            int r3 = android.widget.ExpandableListView.getPackedPositionType(r18)
            int r2 = r2 - r3
            char r2 = (char) r2
            java.lang.String r1 = m1352(r13, r1, r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x056f
            r2 = 28
            goto L_0x0570
        L_0x0327:
            int r1 = android.text.TextUtils.getCapsMode(r3, r5, r5)
            int r1 = r1 + 22
            int r2 = android.os.Process.getGidForName(r3)
            int r2 = 203 - r2
            int r3 = android.view.ViewConfiguration.getEdgeSlop()
            int r3 = r3 >> 16
            char r3 = (char) r3
            java.lang.String r1 = m1352(r1, r2, r3)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x056f
            r2 = 9
            goto L_0x0570
        L_0x034c:
            int r1 = android.view.ViewConfiguration.getFadingEdgeLength()
            int r1 = r1 >> 16
            int r1 = r1 + 63
            int r2 = android.view.ViewConfiguration.getTapTimeout()
            int r2 = r2 >> 16
            int r2 = 141 - r2
            int r3 = android.view.KeyEvent.getModifierMetaStateMask()
            byte r3 = (byte) r3
            int r3 = 31843 - r3
            char r3 = (char) r3
            java.lang.String r1 = m1352(r1, r2, r3)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x056f
            r2 = 8
            goto L_0x0570
        L_0x0376:
            int r1 = android.view.ViewConfiguration.getKeyRepeatTimeout()
            int r1 = r1 >> 16
            r2 = 26
            int r1 = r1 + r2
            int r2 = android.os.Process.getThreadPriority(r5)
            int r2 = r2 + r13
            int r2 = r2 >> r10
            int r2 = 717 - r2
            int r3 = android.graphics.Color.argb(r5, r5, r5, r5)
            int r3 = r3 + 17793
            char r3 = (char) r3
            java.lang.String r1 = m1352(r1, r2, r3)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x056f
            r2 = 27
            goto L_0x0570
        L_0x03a0:
            int r1 = android.widget.ExpandableListView.getPackedPositionType(r18)
            int r1 = r1 + 16
            int r3 = android.os.Process.myPid()
            int r3 = r3 >> 22
            int r3 = 554 - r3
            int r4 = android.widget.ExpandableListView.getPackedPositionType(r18)
            char r4 = (char) r4
            java.lang.String r1 = m1352(r1, r3, r4)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x056f
            goto L_0x0570
        L_0x03c3:
            int r1 = android.view.View.MeasureSpec.getSize(r5)
            int r1 = 16 - r1
            int r2 = android.view.ViewConfiguration.getFadingEdgeLength()
            int r2 = r2 >> 16
            r3 = 94
            int r3 = r3 - r2
            int r2 = android.os.Process.myTid()
            int r2 = r2 >> 22
            r4 = 34408(0x8668, float:4.8216E-41)
            int r2 = r2 + r4
            char r2 = (char) r2
            java.lang.String r1 = m1352(r1, r3, r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x056f
            int r0 = f929
            int r0 = r0 + r12
            int r1 = r0 % 128
            f927 = r1
            int r0 = r0 % 2
            if (r0 == 0) goto L_0x03fa
            r2 = 63
            goto L_0x0570
        L_0x03fa:
            r2 = r10
            goto L_0x0570
        L_0x03fd:
            int r1 = android.view.View.MeasureSpec.getMode(r5)
            r2 = 28
            int r7 = 28 - r1
            int r1 = android.text.TextUtils.getOffsetBefore(r3, r5)
            int r1 = 633 - r1
            int r2 = android.view.ViewConfiguration.getLongPressTimeout()
            int r2 = r2 >> 16
            char r2 = (char) r2
            java.lang.String r1 = m1352(r7, r1, r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x056f
            r2 = 23
            goto L_0x0570
        L_0x0424:
            int r1 = android.view.ViewConfiguration.getScrollBarFadeDuration()
            int r1 = r1 >> 16
            int r1 = r1 + 65
            int r2 = android.view.Gravity.getAbsoluteGravity(r5, r5)
            int r2 = 395 - r2
            int r3 = android.graphics.Color.green(r5)
            int r3 = r3 + 20207
            char r3 = (char) r3
            java.lang.String r1 = m1352(r1, r2, r3)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x056f
            r2 = 14
            goto L_0x0570
        L_0x044b:
            int r1 = android.view.ViewConfiguration.getMinimumFlingVelocity()
            int r1 = r1 >> 16
            int r1 = r1 + r11
            int r2 = android.widget.ExpandableListView.getPackedPositionType(r18)
            int r2 = r2 + 661
            int r3 = android.view.View.resolveSizeAndState(r5, r5, r5)
            int r3 = 7012 - r3
            char r3 = (char) r3
            java.lang.String r1 = m1352(r1, r2, r3)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x056f
            r2 = r15
            goto L_0x0570
        L_0x0470:
            int r1 = android.view.ViewConfiguration.getMinimumFlingVelocity()
            int r1 = r1 >> 16
            int r1 = 31 - r1
            int r2 = android.graphics.Color.alpha(r5)
            int r2 = 110 - r2
            long r3 = android.os.Process.getElapsedCpuTime()
            int r3 = (r3 > r18 ? 1 : (r3 == r18 ? 0 : -1))
            int r3 = r3 + 20095
            char r3 = (char) r3
            java.lang.String r1 = m1352(r1, r2, r3)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            r0 = r0 ^ r8
            if (r0 == 0) goto L_0x0498
            goto L_0x056f
        L_0x0498:
            int r0 = f927
            int r0 = r0 + 75
            int r1 = r0 % 128
            f929 = r1
            int r0 = r0 % 2
            if (r0 != 0) goto L_0x04a8
            r2 = 98
            goto L_0x0570
        L_0x04a8:
            r2 = 7
            goto L_0x0570
        L_0x04ab:
            int r1 = android.graphics.Color.green(r5)
            int r1 = r1 + 54
            int r2 = android.text.TextUtils.getOffsetAfter(r3, r5)
            int r2 = r2 + 226
            int r3 = android.view.KeyEvent.normalizeMetaState(r5)
            char r3 = (char) r3
            java.lang.String r1 = m1352(r1, r2, r3)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x056f
            r2 = 10
            goto L_0x0570
        L_0x04ce:
            int r1 = android.view.ViewConfiguration.getDoubleTapTimeout()
            int r1 = r1 >> 16
            int r1 = r1 + 16
            int r2 = android.widget.ExpandableListView.getPackedPositionChild(r18)
            int r2 = 60 - r2
            int r3 = android.graphics.Color.red(r5)
            int r3 = 26093 - r3
            char r3 = (char) r3
            java.lang.String r1 = m1352(r1, r2, r3)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x056f
            r2 = 4
            goto L_0x0570
        L_0x04f4:
            int r1 = android.view.View.resolveSizeAndState(r5, r5, r5)
            r2 = 28
            int r1 = r1 + r2
            int r2 = android.text.TextUtils.indexOf(r3, r14, r5)
            int r2 = r2 + 764
            int r3 = android.view.ViewConfiguration.getKeyRepeatTimeout()
            int r3 = r3 >> 16
            r4 = 51739(0xca1b, float:7.2502E-41)
            int r3 = r3 + r4
            char r3 = (char) r3
            java.lang.String r1 = m1352(r1, r2, r3)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x056f
            int r0 = f927
            int r0 = r0 + 61
            int r0 = r0 % 128
            f929 = r0
            r2 = 29
            goto L_0x0570
        L_0x0525:
            int r1 = android.graphics.Color.alpha(r5)
            int r9 = r9 - r1
            int r1 = android.view.KeyEvent.keyCodeFromString(r3)
            int r1 = r1 + 508
            int r2 = android.os.Process.myTid()
            int r2 = r2 >> 22
            char r2 = (char) r2
            java.lang.String r1 = m1352(r9, r1, r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x056f
            r2 = 17
            goto L_0x0570
        L_0x0548:
            float r1 = android.media.AudioTrack.getMaxVolume()
            int r1 = (r1 > r7 ? 1 : (r1 == r7 ? 0 : -1))
            int r1 = 7 - r1
            long r2 = android.os.SystemClock.currentThreadTimeMillis()
            r7 = -1
            int r2 = (r2 > r7 ? 1 : (r2 == r7 ? 0 : -1))
            int r2 = r2 + 23
            int r3 = android.view.View.resolveSizeAndState(r5, r5, r5)
            char r3 = (char) r3
            java.lang.String r1 = m1352(r1, r2, r3)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x056f
            r2 = r5
            goto L_0x0570
        L_0x056f:
            r2 = r6
        L_0x0570:
            switch(r2) {
                case 0: goto L_0x05c3;
                case 1: goto L_0x05c0;
                case 2: goto L_0x05bd;
                case 3: goto L_0x05ba;
                case 4: goto L_0x05b7;
                case 5: goto L_0x05b4;
                case 6: goto L_0x05b1;
                case 7: goto L_0x05ae;
                case 8: goto L_0x05ae;
                case 9: goto L_0x05ab;
                case 10: goto L_0x05ab;
                case 11: goto L_0x05a8;
                case 12: goto L_0x05a8;
                case 13: goto L_0x05a5;
                case 14: goto L_0x05a5;
                case 15: goto L_0x05a2;
                case 16: goto L_0x059f;
                case 17: goto L_0x059c;
                case 18: goto L_0x0599;
                case 19: goto L_0x0596;
                case 20: goto L_0x0593;
                case 21: goto L_0x0590;
                case 22: goto L_0x058d;
                case 23: goto L_0x058a;
                case 24: goto L_0x0587;
                case 25: goto L_0x0584;
                case 26: goto L_0x0581;
                case 27: goto L_0x057e;
                case 28: goto L_0x057b;
                case 29: goto L_0x0578;
                case 30: goto L_0x0575;
                case 31: goto L_0x0575;
                default: goto L_0x0573;
            }
        L_0x0573:
            r0 = 0
            return r0
        L_0x0575:
            java.lang.Class<com.hyprmx.android.sdk.overlay.HyprMXBrowserActivity> r0 = com.hyprmx.android.sdk.overlay.HyprMXBrowserActivity.class
            return r0
        L_0x0578:
            java.lang.Class<com.hyprmx.android.sdk.graphics.HyprMXSkipController$Listener> r0 = com.hyprmx.android.sdk.graphics.HyprMXSkipController.Listener.class
            return r0
        L_0x057b:
            java.lang.Class<com.hyprmx.android.sdk.graphics.HyprMXSkipController> r0 = com.hyprmx.android.sdk.graphics.HyprMXSkipController.class
            return r0
        L_0x057e:
            java.lang.Class<com.hyprmx.android.sdk.activity.OfferViewerHandler$OfferViewerHandlerListener> r0 = com.hyprmx.android.sdk.activity.OfferViewerHandler.OfferViewerHandlerListener.class
            return r0
        L_0x0581:
            java.lang.Class<com.hyprmx.android.sdk.activity.OfferViewerHandler> r0 = com.hyprmx.android.sdk.activity.OfferViewerHandler.class
            return r0
        L_0x0584:
            java.lang.Class<com.hyprmx.android.sdk.activity.HyprMXWebViewClient> r0 = com.hyprmx.android.sdk.activity.HyprMXWebViewClient.class
            return r0
        L_0x0587:
            java.lang.Class<com.hyprmx.android.sdk.activity.HyprMXWebView> r0 = com.hyprmx.android.sdk.activity.HyprMXWebView.class
            return r0
        L_0x058a:
            java.lang.Class<com.hyprmx.android.sdk.activity.HyprMXOfferWebViewController> r0 = com.hyprmx.android.sdk.activity.HyprMXOfferWebViewController.class
            return r0
        L_0x058d:
            java.lang.Class<com.hyprmx.android.sdk.activity.HyprMXMraidViewController> r0 = com.hyprmx.android.sdk.activity.HyprMXMraidViewController.class
            return r0
        L_0x0590:
            java.lang.Class<com.hyprmx.android.sdk.graphics.HyprMXLearnMoreController> r0 = com.hyprmx.android.sdk.graphics.HyprMXLearnMoreController.class
            return r0
        L_0x0593:
            java.lang.Class<com.hyprmx.android.sdk.api.data.WebTrafficObject$WebTrafficURL> r0 = com.hyprmx.android.sdk.api.data.WebTrafficObject.WebTrafficURL.class
            return r0
        L_0x0596:
            java.lang.Class<com.hyprmx.android.sdk.api.data.WebTrafficObject> r0 = com.hyprmx.android.sdk.api.data.WebTrafficObject.class
            return r0
        L_0x0599:
            java.lang.Class<com.hyprmx.android.sdk.api.data.OfferCacheEntity> r0 = com.hyprmx.android.sdk.api.data.OfferCacheEntity.class
            return r0
        L_0x059c:
            java.lang.Class<com.hyprmx.android.sdk.activity.HyprMXWebTrafficViewController> r0 = com.hyprmx.android.sdk.activity.HyprMXWebTrafficViewController.class
            return r0
        L_0x059f:
            java.lang.Class<com.hyprmx.android.sdk.activity.HyprMXVastViewController> r0 = com.hyprmx.android.sdk.activity.HyprMXVastViewController.class
            return r0
        L_0x05a2:
            java.lang.Class<com.hyprmx.android.sdk.activity.HyprMXBaseViewController> r0 = com.hyprmx.android.sdk.activity.HyprMXBaseViewController.class
            return r0
        L_0x05a5:
            java.lang.Class<com.hyprmx.android.sdk.activity.HyprMXRequiredInformationActivity> r0 = com.hyprmx.android.sdk.activity.HyprMXRequiredInformationActivity.class
            return r0
        L_0x05a8:
            java.lang.Class<com.hyprmx.android.sdk.activity.HyprMXOfferViewerActivity> r0 = com.hyprmx.android.sdk.activity.HyprMXOfferViewerActivity.class
            return r0
        L_0x05ab:
            java.lang.Class<com.hyprmx.android.sdk.activity.HyprMXNoOffersActivity> r0 = com.hyprmx.android.sdk.activity.HyprMXNoOffersActivity.class
            return r0
        L_0x05ae:
            java.lang.Class<com.hyprmx.android.sdk.graphics.HyprMXWebViewWithClosableNavBar> r0 = com.hyprmx.android.sdk.graphics.HyprMXWebViewWithClosableNavBar.class
            return r0
        L_0x05b1:
            java.lang.Class<com.hyprmx.android.sdk.utility.HyprMXProperties> r0 = com.hyprmx.android.sdk.utility.HyprMXProperties.class
            return r0
        L_0x05b4:
            java.lang.Class<com.hyprmx.android.sdk.model.PreloadedVastData> r0 = com.hyprmx.android.sdk.model.PreloadedVastData.class
            return r0
        L_0x05b7:
            java.lang.Class<com.hyprmx.android.sdk.core.DependencyHolder> r0 = com.hyprmx.android.sdk.core.DependencyHolder.class
            return r0
        L_0x05ba:
            java.lang.Class<com.hyprmx.android.sdk.api.data.Ad> r0 = com.hyprmx.android.sdk.api.data.Ad.class
            return r0
        L_0x05bd:
            java.lang.Class<com.hyprmx.android.sdk.placement.PlacementType> r0 = com.hyprmx.android.sdk.placement.PlacementType.class
            return r0
        L_0x05c0:
            java.lang.Class<com.hyprmx.android.sdk.core.HyprMXController> r0 = com.hyprmx.android.sdk.core.HyprMXController.class
            return r0
        L_0x05c3:
            java.lang.Class<com.hyprmx.android.sdk.core.HyprMX> r0 = com.hyprmx.android.sdk.core.HyprMX.class
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.bo.m1358(java.lang.String):java.lang.Class");
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:3:0x0030, code lost:
        if (r8.equals(m1352(8 - android.widget.ExpandableListView.getPackedPositionGroup(0), android.text.TextUtils.indexOf("", "") + com.ironsource.mediationsdk.logger.IronSourceError.ERROR_RV_SHOW_EXCEPTION, (char) (android.view.ViewConfiguration.getMaximumFlingVelocity() >> 16)).intern()) != false) goto L_0x00ad;
     */
    /* renamed from: ﱡ  reason: contains not printable characters */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static java.lang.Object m1340(java.lang.String r8) {
        /*
            int r0 = r8.hashCode()
            r1 = 2
            r2 = 3
            r3 = 0
            r5 = 1
            r6 = 0
            java.lang.String r7 = ""
            switch(r0) {
                case -1617199657: goto L_0x0089;
                case -1372958932: goto L_0x0061;
                case -65580248: goto L_0x0034;
                case 543046670: goto L_0x0011;
                default: goto L_0x000f;
            }
        L_0x000f:
            goto L_0x00ac
        L_0x0011:
            int r0 = android.widget.ExpandableListView.getPackedPositionGroup(r3)
            int r0 = 8 - r0
            int r3 = android.text.TextUtils.indexOf(r7, r7)
            int r3 = r3 + 1038
            int r4 = android.view.ViewConfiguration.getMaximumFlingVelocity()
            int r4 = r4 >> 16
            char r4 = (char) r4
            java.lang.String r0 = m1352(r0, r3, r4)
            java.lang.String r0 = r0.intern()
            boolean r8 = r8.equals(r0)
            if (r8 == 0) goto L_0x00ac
            goto L_0x00ad
        L_0x0034:
            int r0 = android.text.TextUtils.indexOf(r7, r7)
            int r0 = 15 - r0
            int r3 = android.text.TextUtils.indexOf(r7, r7)
            int r3 = r3 + 1065
            int r4 = android.view.ViewConfiguration.getMaximumDrawingCacheSize()
            int r4 = r4 >> 24
            int r4 = 29875 - r4
            char r4 = (char) r4
            java.lang.String r0 = m1352(r0, r3, r4)
            java.lang.String r0 = r0.intern()
            boolean r8 = r8.equals(r0)
            if (r8 == 0) goto L_0x00ac
            int r8 = f929
            int r8 = r8 + 109
            int r8 = r8 % 128
            f927 = r8
            r6 = r2
            goto L_0x00ad
        L_0x0061:
            r0 = 48
            int r3 = android.text.TextUtils.lastIndexOf(r7, r0)
            int r3 = 11 - r3
            int r4 = android.view.ViewConfiguration.getScrollBarSize()
            int r4 = r4 >> 8
            int r4 = 1046 - r4
            int r0 = android.text.TextUtils.indexOf(r7, r0, r6, r6)
            int r0 = r0 + 15026
            char r0 = (char) r0
            java.lang.String r0 = m1352(r3, r4, r0)
            java.lang.String r0 = r0.intern()
            boolean r8 = r8.equals(r0)
            if (r8 == r5) goto L_0x0087
            goto L_0x00ac
        L_0x0087:
            r6 = r5
            goto L_0x00ad
        L_0x0089:
            int r0 = android.view.ViewConfiguration.getScrollBarSize()
            int r0 = r0 >> 8
            int r0 = r0 + 7
            int r6 = android.text.TextUtils.indexOf(r7, r7, r6, r6)
            int r6 = 1058 - r6
            int r3 = android.widget.ExpandableListView.getPackedPositionGroup(r3)
            char r3 = (char) r3
            java.lang.String r0 = m1352(r0, r6, r3)
            java.lang.String r0 = r0.intern()
            boolean r8 = r8.equals(r0)
            if (r8 == 0) goto L_0x00ac
            r6 = r1
            goto L_0x00ad
        L_0x00ac:
            r6 = -1
        L_0x00ad:
            if (r6 == 0) goto L_0x00c8
            if (r6 == r5) goto L_0x00c5
            if (r6 == r1) goto L_0x00c2
            if (r6 == r2) goto L_0x00bf
            int r8 = f927
            int r8 = r8 + 111
            int r8 = r8 % 128
            f929 = r8
            r8 = 0
            return r8
        L_0x00bf:
            com.hyprmx.android.sdk.placement.PlacementType r8 = com.hyprmx.android.sdk.placement.PlacementType.NOT_INITIALIZED
            return r8
        L_0x00c2:
            com.hyprmx.android.sdk.placement.PlacementType r8 = com.hyprmx.android.sdk.placement.PlacementType.INVALID
            return r8
        L_0x00c5:
            com.hyprmx.android.sdk.placement.PlacementType r8 = com.hyprmx.android.sdk.placement.PlacementType.INTERSTITIAL
            return r8
        L_0x00c8:
            com.hyprmx.android.sdk.placement.PlacementType r8 = com.hyprmx.android.sdk.placement.PlacementType.REWARDED
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.bo.m1340(java.lang.String):java.lang.Object");
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    public static /* synthetic */ List m1343(WebTrafficObject webTrafficObject) {
        f927 = (f929 + 115) % 128;
        List<WebTrafficObject.WebTrafficURL> r1 = m1347(webTrafficObject);
        f927 = (f929 + 21) % 128;
        return r1;
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    private static JSONObject m1351(PreloadedVastData preloadedVastData) {
        f927 = (f929 + 71) % 128;
        JSONObject parameters = preloadedVastData.getParameters();
        int i = f927 + 67;
        f929 = i % 128;
        if (i % 2 == 0) {
            int i2 = 16 / 0;
        }
        return parameters;
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    public static /* synthetic */ String m1354(OfferCacheEntity offerCacheEntity) {
        int i = f927 + 95;
        f929 = i % 128;
        if (i % 2 != 0) {
            String r2 = m1342(offerCacheEntity);
            int i2 = f927 + 9;
            f929 = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 62 / 0;
            }
            return r2;
        }
        m1342(offerCacheEntity);
        throw null;
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    public final Map<String, bg.b> m1357() {
        HashMap hashMap = new HashMap();
        hashMap.put(m1352(23 - (ViewConfiguration.getPressedStateDuration() >> 16), 864 - TextUtils.getTrimmedLength(""), (char) KeyEvent.normalizeMetaState(0)).intern(), new bg.b() {
            /* renamed from: ﾒ  reason: contains not printable characters */
            public final Object m1360(List<Object> list, ch chVar) {
                return bo.m1343((WebTrafficObject) list.get(0));
            }
        });
        hashMap.put(m1352(ExpandableListView.getPackedPositionChild(0) + 29, (Process.myPid() >> 22) + 887, (char) (-1 - ImageFormat.getBitsPerPixel(0))).intern(), new bg.b() {
            /* renamed from: ﾒ  reason: contains not printable characters */
            public final Object m1364(List<Object> list, ch chVar) {
                return bo.m1354((OfferCacheEntity) list.get(0));
            }
        });
        hashMap.put(m1352(TextUtils.indexOf("", "", 0) + 9, 915 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)), (char) (TextUtils.getTrimmedLength("") + 18383)).intern(), new bg.b() {
            /* renamed from: ﾒ  reason: contains not printable characters */
            public final Object m1363(List<Object> list, ch chVar) {
                return bo.m1353((Ad) list.get(0));
            }
        });
        hashMap.put(m1352(20 - (ExpandableListView.getPackedPositionForGroup(0) > 0 ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0 ? 0 : -1)), (ViewConfiguration.getJumpTapTimeout() >> 16) + 924, (char) (Process.myPid() >> 22)).intern(), new bg.b() {
            /* renamed from: ﾒ  reason: contains not printable characters */
            public final Object m1362(List<Object> list, ch chVar) {
                return bo.m1348((String) list.get(0));
            }
        });
        hashMap.put(m1352(27 - (ViewConfiguration.getEdgeSlop() >> 16), 944 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)), (char) Drawable.resolveOpacity(0, 0)).intern(), new bg.b() {
            /* renamed from: ﾒ  reason: contains not printable characters */
            public final Object m1365(List<Object> list, ch chVar) {
                return bo.m1339();
            }
        });
        hashMap.put(m1352(16 - (ViewConfiguration.getLongPressTimeout() >> 16), 971 - (ViewConfiguration.getEdgeSlop() >> 16), (char) ((ViewConfiguration.getTouchSlop() >> 8) + 36388)).intern(), new bg.b() {
            /* renamed from: ﾒ  reason: contains not printable characters */
            public final Object m1367(List<Object> list, ch chVar) {
                return bo.m1355((DependencyHolder) list.get(0));
            }
        });
        hashMap.put(m1352((SystemClock.elapsedRealtime() > 0 ? 1 : (SystemClock.elapsedRealtime() == 0 ? 0 : -1)) + 21, 987 - TextUtils.getOffsetBefore("", 0), (char) (-1 - ImageFormat.getBitsPerPixel(0))).intern(), new bg.b() {
            /* renamed from: ﾒ  reason: contains not printable characters */
            public final Object m1366(List<Object> list, ch chVar) {
                return bo.m1341((HyprMXController) list.get(0));
            }
        });
        hashMap.put(m1352((ExpandableListView.getPackedPositionForChild(0, 0) > 0 ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0 ? 0 : -1)) + 17, 1009 - TextUtils.getOffsetBefore("", 0), (char) TextUtils.getOffsetAfter("", 0)).intern(), new bg.b() {
            /* renamed from: ﾒ  reason: contains not printable characters */
            public final Object m1368(List<Object> list, ch chVar) {
                return bo.m1344((DependencyHolder) list.get(0));
            }
        });
        hashMap.put(m1352(12 - ((byte) KeyEvent.getModifierMetaStateMask()), 1025 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)), (char) (TextUtils.indexOf("", '0') + 3612)).intern(), new bg.b() {
            /* renamed from: ﾒ  reason: contains not printable characters */
            public final Object m1361(List<Object> list, ch chVar) {
                return bo.m1356((PreloadedVastData) list.get(0));
            }
        });
        int i = f929 + 71;
        f927 = i % 128;
        if (i % 2 == 0) {
            return hashMap;
        }
        throw null;
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    private static String m1342(OfferCacheEntity offerCacheEntity) {
        int i = f927 + 65;
        f929 = i % 128;
        int i2 = i % 2;
        String str = offerCacheEntity.clickThroughUrl;
        if (i2 != 0) {
            return str;
        }
        throw null;
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    private static String m1349(Ad ad) {
        f927 = (f929 + 73) % 128;
        String str = ad.type;
        f927 = (f929 + 7) % 128;
        return str;
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    public static /* synthetic */ String m1355(DependencyHolder dependencyHolder) {
        int i = f929 + 97;
        f927 = i % 128;
        if (i % 2 == 0) {
            return m1350(dependencyHolder);
        }
        m1350(dependencyHolder);
        throw null;
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    private static String m1350(DependencyHolder dependencyHolder) {
        f929 = (f927 + 5) % 128;
        String distributorId = dependencyHolder.getDistributorId();
        f929 = (f927 + 3) % 128;
        return distributorId;
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    public static /* synthetic */ JSONObject m1356(PreloadedVastData preloadedVastData) {
        int i = f929 + 25;
        f927 = i % 128;
        if (i % 2 == 0) {
            return m1351(preloadedVastData);
        }
        m1351(preloadedVastData);
        throw null;
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(3:7|8|9) */
    /* JADX WARNING: Code restructure failed: missing block: B:10:0x006d, code lost:
        return null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x006c, code lost:
        return com.ironsource.adqualitysdk.sdk.i.hr.m3249().m3252().m3323(com.hyprmx.android.BuildConfig.class, m1352(android.text.TextUtils.getOffsetAfter("", 0) + 12, 12 - android.view.KeyEvent.keyCodeFromString(""), (char) (android.view.ViewConfiguration.getEdgeSlop() >> 16)).intern());
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0043 */
    /* renamed from: ﾒ  reason: contains not printable characters */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.String m1359() {
        /*
            r8 = this;
            java.lang.String r0 = ""
            int r1 = f929
            int r1 = r1 + 93
            int r1 = r1 % 128
            f927 = r1
            r1 = 0
            r2 = 0
            java.lang.Class<com.hyprmx.android.BuildConfig> r3 = com.hyprmx.android.BuildConfig.class
            int r4 = android.view.KeyEvent.normalizeMetaState(r2)     // Catch:{ Exception -> 0x0043 }
            int r4 = 12 - r4
            int r5 = android.text.TextUtils.indexOf(r0, r0, r2, r2)     // Catch:{ Exception -> 0x0043 }
            r6 = 48
            int r6 = android.text.TextUtils.indexOf(r0, r6)     // Catch:{ Exception -> 0x0043 }
            r7 = 61808(0xf170, float:8.6611E-41)
            int r7 = r7 - r6
            char r6 = (char) r7     // Catch:{ Exception -> 0x0043 }
            java.lang.String r4 = m1352(r4, r5, r6)     // Catch:{ Exception -> 0x0043 }
            java.lang.String r4 = r4.intern()     // Catch:{ Exception -> 0x0043 }
            java.lang.reflect.Field r3 = r3.getDeclaredField(r4)     // Catch:{ Exception -> 0x0043 }
            java.lang.Object r3 = r3.get(r1)     // Catch:{ Exception -> 0x0043 }
            java.lang.String r3 = (java.lang.String) r3     // Catch:{ Exception -> 0x0043 }
            int r0 = f929
            int r0 = r0 + 73
            int r2 = r0 % 128
            f927 = r2
            int r0 = r0 % 2
            if (r0 != 0) goto L_0x0042
            return r3
        L_0x0042:
            throw r1
        L_0x0043:
            com.ironsource.adqualitysdk.sdk.i.hr r3 = com.ironsource.adqualitysdk.sdk.i.hr.m3249()     // Catch:{ Exception -> 0x006d }
            com.ironsource.adqualitysdk.sdk.i.hw r3 = r3.m3252()     // Catch:{ Exception -> 0x006d }
            java.lang.Class<com.hyprmx.android.BuildConfig> r4 = com.hyprmx.android.BuildConfig.class
            int r2 = android.text.TextUtils.getOffsetAfter(r0, r2)     // Catch:{ Exception -> 0x006d }
            int r2 = r2 + 12
            int r0 = android.view.KeyEvent.keyCodeFromString(r0)     // Catch:{ Exception -> 0x006d }
            int r0 = 12 - r0
            int r5 = android.view.ViewConfiguration.getEdgeSlop()     // Catch:{ Exception -> 0x006d }
            int r5 = r5 >> 16
            char r5 = (char) r5     // Catch:{ Exception -> 0x006d }
            java.lang.String r0 = m1352(r2, r0, r5)     // Catch:{ Exception -> 0x006d }
            java.lang.String r0 = r0.intern()     // Catch:{ Exception -> 0x006d }
            java.lang.String r0 = r3.m3323(r4, r0)     // Catch:{ Exception -> 0x006d }
            return r0
        L_0x006d:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.bo.m1359():java.lang.String");
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    private static String m1352(int i, int i2, char c) {
        String str;
        synchronized (a.f90) {
            try {
                char[] cArr = new char[i];
                a.f91 = 0;
                while (true) {
                    int i3 = a.f91;
                    if (i3 < i) {
                        cArr[i3] = (char) ((int) ((((long) f928[i2 + i3]) ^ (((long) i3) * f926)) ^ ((long) c)));
                        a.f91 = i3 + 1;
                    } else {
                        str = new String(cArr);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return str;
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    private static List<WebTrafficObject.WebTrafficURL> m1347(WebTrafficObject webTrafficObject) {
        int i = f927 + 63;
        f929 = i % 128;
        int i2 = i % 2;
        List<WebTrafficObject.WebTrafficURL> list = webTrafficObject.urls;
        if (i2 == 0) {
            int i3 = 23 / 0;
        }
        return list;
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    private static PreloadedVastData m1345(DependencyHolder dependencyHolder) {
        f927 = (f929 + 89) % 128;
        PreloadedVastData preloadedData = dependencyHolder.getPreloadedData();
        f929 = (f927 + 85) % 128;
        return preloadedData;
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    private static PlacementController m1346(HyprMXController hyprMXController) {
        int i = f929 + Sdk$SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE;
        f927 = i % 128;
        int i2 = i % 2;
        PlacementController placementController = hyprMXController.getPlacementController();
        if (i2 != 0) {
            int i3 = 65 / 0;
        }
        return placementController;
    }
}
