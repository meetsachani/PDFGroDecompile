package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.Color;
import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.ExpandableListView;
import com.fyber.inneractive.sdk.R;
import com.fyber.inneractive.sdk.activities.InneractiveFullscreenAdActivity;
import com.fyber.inneractive.sdk.c.f;
import com.fyber.inneractive.sdk.external.ImpressionData;
import com.fyber.inneractive.sdk.external.InneractiveAdManager;
import com.fyber.inneractive.sdk.external.InneractiveAdRequest;
import com.fyber.inneractive.sdk.external.InneractiveAdSpot;
import com.fyber.inneractive.sdk.external.InneractiveAdViewUnitController;
import com.fyber.inneractive.sdk.external.InneractiveContentController;
import com.fyber.inneractive.sdk.external.InneractiveFullscreenVideoContentController;
import com.fyber.inneractive.sdk.external.InneractiveUnitController;
import com.fyber.inneractive.sdk.external.VideoContentListener;
import com.ironsource.adqualitysdk.sdk.i.bg;
import com.ironsource.cs;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class bu extends bg {

    /* renamed from: ﻐ  reason: contains not printable characters */
    private static char[] f1055 = null;

    /* renamed from: ﻛ  reason: contains not printable characters */
    private static long f1056 = -5382659218389394383L;

    /* renamed from: ﾇ  reason: contains not printable characters */
    private static int f1057 = 0;

    /* renamed from: ﾒ  reason: contains not printable characters */
    private static int f1058 = 1;

    static {
        char[] cArr = new char[1352];
        ByteBuffer.wrap("\u0000I\u001c_8\fTöp¶©EÅ#ááýÏ\u00196RR\"n\tË¦­Ã~ß û\u001e\u0017á3¦PjlA\u0014¤ýÀ»Ü»ùH\u0015(1äMÈiT¢(\u0000c\u001c^8\u000fT½p¢©DÅ2áúý\u00196uR\"n\u0018Ü¦¾Ãsß5û\u001b\u0017Õ3±P+lE\u0003¤óÀçÜùH\u0015(1äMÈiT¢8¾çÚÀöÊ\u0013\\/(K\u0019gÍ« k¼XØ\u0018ôô\u0010¸,Iye\u000fæ¦¹ÖKò7\u000eë*úFcu<\u000f·ÈÓ¬ðN\f#(\u0005DË`¥}mAµ\u001fM[ \bÌòè²\u00141A]'yåeË®YÊ=ö\u0015\u0012Æ>¨[wG7c\u0013Â«¾È@ôV\u0010\"<ÿX¹DaY1©ýÕÃ\u0000c\u001c^8\u000fT½p¢©DÅ2áúý\u00196uR\"n\u0018Ü¦¾Ãsß5û\u001b\u0017Õ3±P+lE\u0003¤óÀçÜùH\u0015(1äMÈiT¢8¾çÚÀöÊ\u0013\\/(K\u0019gÍ« k¼XØ\u0018ôô\u0010¸,Ive\u0014þ¯¹ÖFò$\u000eâ*ÝFc[/=·ÎÓªðf\f6(\u0018DÖ`ª¬º¡éÍ\u0013éS\u0015q0 \\Æx\u0004d*j¯¬ËÀ÷û\u0013#?wZFÀbþ'ªgÉõ·\u0011ç=\u0012Y|Es`¯À¨\rÔ)ðK\u001f¦;À'\u000eC oh¶ÚÒÑþ\"\u001aN9\u0000c\u001c^8\u000fT½p¢©DÅ2áúý\u00196uR\"n\u0018Ü¦¾Ãsß5û\u001b\u0017Õ3±P+lE\u0003¤óÀçÜùH\u0015(1äMÈiT¢8¾çÚÀöÊ\u0013\\/(K\u0019gÍ« k¼XØ\u0018ôô\u0010¸,Ibe\bñ«¹¹Ö@ò2\u000eî*ÙF¿cs/\u0019·ÂÓðc\f!(\bDÇ`¡}EVµ\u0012Ñþí¾\t&^B\"^ÏzÒ³zìú²©ÞSú\u0013\u00061#àOkDwj*¼ÿØä\u0000{,\u0015IÁ\u0000I\u001c_8\fTöp¶©EÅ#ááýÏ\u00196ZR(n/Ë¦®Ãeß$û\u0001\u0017×\u0000I\u001c_8\fTöp¶©EÅ#ááýÏ\u00196ZR(n/Ë¦±Ãtß$û\u0000\u0017Æ3¦\u0000I\u001c_8\fTöp¶©EÅ#ááýÏ\u00196VR)n\u0019Ç¦¾Ãdß(û\u001d\u0017Í3Pdl[\u0002ÅüÙÅýIµ\u001fI&lú\u0000$p8mÜ1óÏ«­OiííñûÕ¨¹R\u0012a0Dá(\fE\u0010kô+Ûü¿·g~K\u001e.Ú2\u0016úhÞ\u001e½Õàe¬IP-\u00011;\u0014ýVPJFn\u0015\u0002ï&¯Úÿ\\:·ø«ÖO`W\u0004;8\rÜÃðf6­\u001fAÈe¢\u0006p:CÞ\u001bòóÃÀßÖû³?O\u001djÌ\u0006ª\"h>FÚ\u0006õÓ¡­¢INe3\u0000î\u001c8ÔCð)Ï¯ÐKge\u00032\u001f\u001c:ÎÖ¹òaE\u0004\u0004\u0018\u000e<ZP¶tÑÍ­\u0004Ávåµù\u001dÂ2\u001eVdj\\ÐÒ·Ûhÿ%\u0003\u0013&ÿJ«nnrX\u001a¹àÝ¼á[ÈX#D5`f\f(ÜÔþñ/I¹¥¥Aån7\nS6{Ò¨þÆ\u0019Y£}O¬kÐ\b945ÐiüÌÓ¡.MXi\u0015±1ëÞ>úxæ·®úK\rwC\u0013q?®ÛÖø\u0012üõàãÄ°¨J\np(Uù9\u001d]\u0001så3Êá®­v~Z\u0010?Ï#\u0007«ëzÏ\u0006¬øîtXR<\u0010 (\u0005ãéÍ}±k zè^BP&j\n*V/J!n\u0002&ÒÚÏÿ0@·«¥Oý`\u0016\u0004y8mÜ¤ðÒ\fV­nA¨\u0000I\u001c_8\u0016Töp¶©GÅ;áÊýË\u00196lR?n\u0018Ü¦Ãyß2û\u0006\u0017Æ3ºP`lD\u0000T\u001cP8\u0012}&a0Ec)\rÙñûÔ*¸L dàK2/V\u0013~÷­ÛÃ¾\u001c¢\\xj©NÕ-+\u0011=õMÙ½Ã¡û0h@L®0¸\u0014óû;ß[Ã§¹ùn;RM6y\u001a·þÂÝ\u0000Á&\u0000I\u001c_8\fTöp¶©EÅ#ááýÏ\u00196]R9n\u0011Â¦¬Ãsß3û\u0017\u0017Æ3ºPPlX\u000e¤ìÀÜùE\u0015(1ÿMÑiL¢4¾ð\u0000I\u001c_8\fTöp¶©EÅ#ááýÏ\u00196ZR(n+Ç¦ºÃgß\u0017û\u001b\u0017Ç3±Pjlu\b¤öÀ½ÜùE\u0015(1ÎMÑiT¢#¾íÚßö\u0013p/4\u0000E\u001cG8\u0007Týp°©jÅ>áûýÍ\u00196uR)n\u000fï¦»Ãqß1û\u0006\u0017Æ3¦\u0000V\u001cX8\u0006Töp«¶©IÅ9áüýÜ\u00196oR\u0000n\u0014Ý¦«Ãuß/û\u0017\u0017Ñ3PalW\u0017¤ìÀ¬Ü\u0000I\u001cp8/Táp¥©BÅ\u001cááýÍ\u0000I\u001cp8\u000fTáp¥©BÅ\u0000áíýÛ\u0019¼6rR)n\ní¦°Ã~ß5û\u0000\u0017Ì3¸PilS\u0015\u0000I\u001cp84Túp ©IÅ\u001cááýÍ\u0000I\u001c\\8\u0012Táp¡©UÅ>áçý×\u0019®6zR8n\u001c\u0000I\u001cp8\u0010Túp§©kÅ2áìýÐ\u00196MR%n\u0019Ë¦°ÃFß(û\u0017\u0017Ô\u0000B\u001cP8\u0011Töp©BÅ2áçýï\u00196~R;n1Ç¦¬Ãdß$û\u001c\u0017Æ3¦\u0000I\u001c_8\fTöp¶©EÅ#ááýÏ\u00196]R9n\u0011Â¦¬Ãsß3û\u0017\u0017Æ3ºPDlR\"¤îÀ¬Üù_\u0015/1ÁM×iT¢4¾ìÚÖö\u0013B//K\u0003gÀ g¼KØ\u001eôø\u0010½,IYe\u000eü¹ÖQò7(Ä4Ò\u0010|{X;¤\u0019Èí®ÉlÕB1\u0002\u001e×z¥F¦¢J7ëê÷Ó?K\u001b7xüDÈ ¦|è7ô\u0003ÑÃ=¿\u0019eeAA5®Ä¨gòwÞ\u0004;è\u0007¹cOV«'îÙðÜT8\"\u0004\u0006aÜ\u0000g\u001cT8\u0016TÐp±©TÅ2áæýÍ\u0019º6iR#n\u001eË¦¬Ãcß$û\u0016\u0017ñ3±PtlC\u0002¤ëÀ½®¿ìÓ:÷N\u000b`.¨Bäf\u0016\u0000g\u001cT8\u0016TÒp ¶©IÅ9áüýÜ\u00196o\u0000i\u001cB8$Tæp¨©UÅ4áúýÜ\u00196uR\rn\u0019\u0000i\u001cB84Túp ©IÅ\u0016áì:]&n\u0002,nêJ¶¦ÿ\u0006ÛæÇë#¢\fNh\u0003T °ü°ùXå\u0017\u0000g\u001cT8\u0016Tßp¥©IÅ\"áü\u0000g\u001cT8\u0016TÀp¡©CÅ4áüýÜ\u00196NR\"n\u0014Ú¦Ãß/û\u0006\u0017Ñ3»PilZ\u0002¤ê\u0000g\u001cT8\u0016TÀp¡©CÅ4áüýÜ\u00196XR#n\u0013Ú¦ºÃ~ß5û1\u0017Ì3ºPqlD\b¤ôÀ¥ÜùY\u0000g\u001cT8\u0016TÖp²©HÅ#áûýõ\u00196hR8n\u0018À¦ºÃb©sµT\u0016ýÖÙ²%\u0000Hl#HûTõ°hû8Ç\u0018#À\u000fºjb\u0000g\u001cT8\u0016TÒp ¦©VÅ8áü\u0000g\u001cT8\u0016TÆpª©RÅ\u0013ááýÊ\u00196wR-n\u0004ú¦¦Ã`ß$û7\u0017Í3¡Ph\u0000g\u001cT8\u0016TÞp¶©OÅ3áÊýØ\u00196uR)n\u000fø¦¶Ãuß6û;\u0017Ç\u0000g\u001cT8\u0016TÚp©©TÅ2áûýÊ\u00196tR\"n9Ï¦«Ãqß\u0005û\u001d\u0017Î3µPllX\u0000I\u001c86TÖp¦©rÅ\u001eáÜýð\u0019«6W\u0000L\u001cp8,T×p¶©gÅ\u0007áÍIg§#ËÔï\u0000B\u001cp8,TÝp§ÉöÕÐñv¹2E\u0015`Ç\f·\u0000S\u001c`87TÒp°\u0000V\u001ct80TÇp¶©gÅ\u001b\u0000D\u001ct8$TÒp¹©r".getBytes("ISO-8859-1")).asCharBuffer().get(cArr, 0, 1352);
        f1055 = cArr;
    }

    public bu(String str) {
        super(str);
    }

    /* renamed from: ﭸ  reason: contains not printable characters */
    private static InneractiveUnitController m1630(InneractiveAdSpot inneractiveAdSpot) {
        f1057 = (f1058 + 81) % 128;
        InneractiveUnitController selectedUnitController = inneractiveAdSpot.getSelectedUnitController();
        int i = f1057 + 53;
        f1058 = i % 128;
        if (i % 2 == 0) {
            int i2 = 11 / 0;
        }
        return selectedUnitController;
    }

    /* renamed from: ﮉ  reason: contains not printable characters */
    private static String m1631(InneractiveAdSpot inneractiveAdSpot) {
        f1058 = (f1057 + 23) % 128;
        String clickThroughUrl = inneractiveAdSpot.getAdContent().getClickThroughUrl();
        int i = f1058 + 65;
        f1057 = i % 128;
        if (i % 2 == 0) {
            return clickThroughUrl;
        }
        throw null;
    }

    /* renamed from: ﮐ  reason: contains not printable characters */
    private static boolean m1633(InneractiveAdSpot inneractiveAdSpot) {
        f1058 = (f1057 + 5) % 128;
        boolean isVideoAd = inneractiveAdSpot.getAdContent().isVideoAd();
        int i = f1057 + 15;
        f1058 = i % 128;
        if (i % 2 == 0) {
            int i2 = 43 / 0;
        }
        return isVideoAd;
    }

    /* renamed from: ﱟ  reason: contains not printable characters */
    public static /* synthetic */ InneractiveUnitController m1634(InneractiveAdSpot inneractiveAdSpot) {
        int i = f1058 + 61;
        f1057 = i % 128;
        if (i % 2 == 0) {
            InneractiveUnitController r2 = m1630(inneractiveAdSpot);
            f1058 = (f1057 + Sdk$SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE) % 128;
            return r2;
        }
        m1630(inneractiveAdSpot);
        throw null;
    }

    /* renamed from: ﱡ  reason: contains not printable characters */
    public static /* synthetic */ int m1635() {
        int i = f1057 + 63;
        f1058 = i % 128;
        if (i % 2 != 0) {
            return m1632();
        }
        m1632();
        throw null;
    }

    /* renamed from: ﺙ  reason: contains not printable characters */
    private static Object m1637(InneractiveAdSpot inneractiveAdSpot) {
        f1057 = (f1058 + 63) % 128;
        f adContent = inneractiveAdSpot.getAdContent();
        int i = f1057 + 51;
        f1058 = i % 128;
        if (i % 2 != 0) {
            return adContent;
        }
        throw null;
    }

    /* renamed from: ﻏ  reason: contains not printable characters */
    private static InneractiveAdRequest m1638(InneractiveAdSpot inneractiveAdSpot) {
        f1058 = (f1057 + 31) % 128;
        InneractiveAdRequest currentProcessedRequest = inneractiveAdSpot.getCurrentProcessedRequest();
        f1058 = (f1057 + 29) % 128;
        return currentProcessedRequest;
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    public static /* synthetic */ InneractiveAdSpot m1640(InneractiveAdViewUnitController inneractiveAdViewUnitController) {
        int i = f1058 + 105;
        f1057 = i % 128;
        if (i % 2 == 0) {
            return m1648(inneractiveAdViewUnitController);
        }
        m1648(inneractiveAdViewUnitController);
        throw null;
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    public static /* synthetic */ boolean m1646(InneractiveAdSpot inneractiveAdSpot) {
        f1057 = (f1058 + 69) % 128;
        boolean r1 = m1636(inneractiveAdSpot);
        f1058 = (f1057 + 95) % 128;
        return r1;
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    public static /* synthetic */ InneractiveAdRequest m1647(InneractiveAdSpot inneractiveAdSpot) {
        int i = f1058 + 73;
        f1057 = i % 128;
        if (i % 2 == 0) {
            return m1638(inneractiveAdSpot);
        }
        m1638(inneractiveAdSpot);
        throw null;
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    public static /* synthetic */ InneractiveContentController.EventsListener m1650(InneractiveFullscreenVideoContentController inneractiveFullscreenVideoContentController) {
        f1057 = (f1058 + 39) % 128;
        InneractiveContentController.EventsListener r1 = m1655(inneractiveFullscreenVideoContentController);
        f1057 = (f1058 + 29) % 128;
        return r1;
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    public static /* synthetic */ Object m1656(InneractiveAdSpot inneractiveAdSpot) {
        int i = f1057 + 51;
        f1058 = i % 128;
        if (i % 2 != 0) {
            Object r3 = m1637(inneractiveAdSpot);
            int i2 = f1057 + 61;
            f1058 = i2 % 128;
            if (i2 % 2 != 0) {
                return r3;
            }
            throw null;
        }
        m1637(inneractiveAdSpot);
        throw null;
    }

    /* renamed from: ﮐ  reason: contains not printable characters */
    private static int m1632() {
        f1058 = (f1057 + 53) % 128;
        int i = R.id.inneractive_webview_mraid;
        int i2 = f1058 + 61;
        f1057 = i2 % 128;
        if (i2 % 2 == 0) {
            return i;
        }
        throw null;
    }

    /* renamed from: ﱡ  reason: contains not printable characters */
    private static boolean m1636(InneractiveAdSpot inneractiveAdSpot) {
        f1057 = (f1058 + 23) % 128;
        boolean isFullscreenAd = inneractiveAdSpot.getAdContent().isFullscreenAd();
        f1058 = (f1057 + 65) % 128;
        return isFullscreenAd;
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:11:0x0095, code lost:
        r1 = 2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:32:0x017b, code lost:
        switch(r1) {
            case 0: goto L_0x0195;
            case 1: goto L_0x0192;
            case 2: goto L_0x018f;
            case 3: goto L_0x018c;
            case 4: goto L_0x0189;
            case 5: goto L_0x0186;
            case 6: goto L_0x0183;
            case 7: goto L_0x0180;
            default: goto L_0x017e;
        };
     */
    /* JADX WARNING: Code restructure failed: missing block: B:33:0x017e, code lost:
        return null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:35:0x0182, code lost:
        return com.fyber.inneractive.sdk.config.enums.UnitDisplayType.DEFAULT;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:37:0x0185, code lost:
        return com.fyber.inneractive.sdk.config.enums.UnitDisplayType.VERTICAL;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:39:0x0188, code lost:
        return com.fyber.inneractive.sdk.config.enums.UnitDisplayType.SQUARE;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:41:0x018b, code lost:
        return com.fyber.inneractive.sdk.config.enums.UnitDisplayType.REWARDED;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:43:0x018e, code lost:
        return com.fyber.inneractive.sdk.config.enums.UnitDisplayType.BANNER;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:45:0x0191, code lost:
        return com.fyber.inneractive.sdk.config.enums.UnitDisplayType.MRECT;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:47:0x0194, code lost:
        return com.fyber.inneractive.sdk.config.enums.UnitDisplayType.LANDSCAPE;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:49:0x0197, code lost:
        return com.fyber.inneractive.sdk.config.enums.UnitDisplayType.INTERSTITIAL;
     */
    /* renamed from: ﻏ  reason: contains not printable characters */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static java.lang.Enum m1639(java.lang.String r14) {
        /*
            int r0 = r14.hashCode()
            r1 = 7
            r2 = 5
            r3 = -1
            r4 = -1
            java.lang.String r6 = ""
            r7 = 6
            r8 = 0
            r10 = 2
            r11 = 1
            r12 = 0
            r13 = 0
            switch(r0) {
                case -2032180703: goto L_0x0148;
                case -1841345251: goto L_0x0119;
                case -1372958932: goto L_0x00f1;
                case -1201514634: goto L_0x00c7;
                case -77725029: goto L_0x0098;
                case 73622449: goto L_0x0062;
                case 543046670: goto L_0x003a;
                case 1951953708: goto L_0x0017;
                default: goto L_0x0015;
            }
        L_0x0015:
            goto L_0x017a
        L_0x0017:
            int r0 = android.view.ViewConfiguration.getKeyRepeatTimeout()
            int r0 = r0 >> 16
            int r7 = r7 - r0
            int r0 = android.graphics.Color.alpha(r13)
            int r0 = 1317 - r0
            int r1 = android.graphics.Color.alpha(r13)
            char r1 = (char) r1
            java.lang.String r0 = m1658(r7, r0, r1)
            java.lang.String r0 = r0.intern()
            boolean r14 = r14.equals(r0)
            if (r14 == 0) goto L_0x017a
            r1 = 3
            goto L_0x017b
        L_0x003a:
            int r0 = android.graphics.Color.green(r13)
            int r0 = r0 + 8
            float r1 = android.util.TypedValue.complexToFraction(r13, r12, r12)
            int r1 = (r1 > r12 ? 1 : (r1 == r12 ? 0 : -1))
            int r1 = 1323 - r1
            r2 = 51620(0xc9a4, float:7.2335E-41)
            int r4 = android.text.TextUtils.indexOf(r6, r6, r13, r13)
            int r2 = r2 - r4
            char r2 = (char) r2
            java.lang.String r0 = m1658(r0, r1, r2)
            java.lang.String r0 = r0.intern()
            boolean r14 = r14.equals(r0)
            if (r14 == 0) goto L_0x017a
            r1 = 4
            goto L_0x017b
        L_0x0062:
            int r0 = android.graphics.Color.blue(r13)
            int r2 = r2 - r0
            float r0 = android.view.ViewConfiguration.getScrollFriction()
            int r0 = (r0 > r12 ? 1 : (r0 == r12 ? 0 : -1))
            int r0 = 1313 - r0
            long r6 = android.os.SystemClock.currentThreadTimeMillis()
            int r4 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            r5 = 40709(0x9f05, float:5.7045E-41)
            int r5 = r5 - r4
            char r4 = (char) r5
            java.lang.String r0 = m1658(r2, r0, r4)
            java.lang.String r0 = r0.intern()
            boolean r14 = r14.equals(r0)
            if (r14 == 0) goto L_0x017a
            int r14 = f1058
            int r0 = r14 + 21
            int r0 = r0 % 128
            f1057 = r0
            int r14 = r14 + r1
            int r14 = r14 % 128
            f1057 = r14
        L_0x0095:
            r1 = r10
            goto L_0x017b
        L_0x0098:
            int r0 = android.view.ViewConfiguration.getScrollBarFadeDuration()
            int r0 = r0 >> 16
            int r0 = 9 - r0
            float r1 = android.util.TypedValue.complexToFraction(r13, r12, r12)
            int r1 = (r1 > r12 ? 1 : (r1 == r12 ? 0 : -1))
            int r1 = 1303 - r1
            int r2 = android.view.View.getDefaultSize(r13, r13)
            char r2 = (char) r2
            java.lang.String r0 = m1658(r0, r1, r2)
            java.lang.String r0 = r0.intern()
            boolean r14 = r14.equals(r0)
            r14 = r14 ^ r11
            if (r14 == r11) goto L_0x017a
            int r14 = f1058
            int r14 = r14 + 37
            int r14 = r14 % 128
            f1057 = r14
            r1 = r11
            goto L_0x017b
        L_0x00c7:
            long r0 = android.os.SystemClock.currentThreadTimeMillis()
            int r0 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            int r0 = 9 - r0
            long r1 = android.os.SystemClock.elapsedRealtime()
            int r1 = (r1 > r8 ? 1 : (r1 == r8 ? 0 : -1))
            int r1 = r1 + 1336
            float r2 = android.media.AudioTrack.getMinVolume()
            int r2 = (r2 > r12 ? 1 : (r2 == r12 ? 0 : -1))
            char r2 = (char) r2
            java.lang.String r0 = m1658(r0, r1, r2)
            java.lang.String r0 = r0.intern()
            boolean r14 = r14.equals(r0)
            if (r14 == r11) goto L_0x00ee
            goto L_0x017a
        L_0x00ee:
            r1 = r7
            goto L_0x017b
        L_0x00f1:
            int r0 = android.view.ViewConfiguration.getMaximumFlingVelocity()
            int r0 = r0 >> 16
            int r0 = 12 - r0
            r1 = 48
            int r1 = android.text.TextUtils.indexOf(r6, r1, r13, r13)
            int r1 = r1 + 1292
            int r2 = android.view.KeyEvent.getModifierMetaStateMask()
            byte r2 = (byte) r2
            int r2 = -1 - r2
            char r2 = (char) r2
            java.lang.String r0 = m1658(r0, r1, r2)
            java.lang.String r0 = r0.intern()
            boolean r14 = r14.equals(r0)
            if (r14 == 0) goto L_0x017a
            r1 = r13
            goto L_0x017b
        L_0x0119:
            int r0 = android.widget.ExpandableListView.getPackedPositionGroup(r8)
            int r0 = r0 + r7
            int r1 = android.widget.ExpandableListView.getPackedPositionGroup(r8)
            int r1 = 1331 - r1
            int r4 = android.view.ViewConfiguration.getPressedStateDuration()
            int r4 = r4 >> 16
            char r4 = (char) r4
            java.lang.String r0 = m1658(r0, r1, r4)
            java.lang.String r0 = r0.intern()
            boolean r14 = r14.equals(r0)
            if (r14 == 0) goto L_0x017a
            int r14 = f1057
            int r14 = r14 + 83
            int r0 = r14 % 128
            f1058 = r0
            int r14 = r14 % r10
            if (r14 != 0) goto L_0x0146
            goto L_0x0095
        L_0x0146:
            r1 = r2
            goto L_0x017b
        L_0x0148:
            long r6 = android.widget.ExpandableListView.getPackedPositionForChild(r13, r13)
            int r0 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            int r0 = r0 + 8
            int r2 = android.view.View.resolveSizeAndState(r13, r13, r13)
            int r2 = 1345 - r2
            long r6 = android.os.SystemClock.currentThreadTimeMillis()
            int r4 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            int r11 = r11 - r4
            char r4 = (char) r11
            java.lang.String r0 = m1658(r0, r2, r4)
            java.lang.String r0 = r0.intern()
            boolean r14 = r14.equals(r0)
            if (r14 == 0) goto L_0x017a
            int r14 = f1058
            int r14 = r14 + 75
            int r0 = r14 % 128
            f1057 = r0
            int r14 = r14 % r10
            if (r14 == 0) goto L_0x017b
            r1 = 102(0x66, float:1.43E-43)
            goto L_0x017b
        L_0x017a:
            r1 = r3
        L_0x017b:
            switch(r1) {
                case 0: goto L_0x0195;
                case 1: goto L_0x0192;
                case 2: goto L_0x018f;
                case 3: goto L_0x018c;
                case 4: goto L_0x0189;
                case 5: goto L_0x0186;
                case 6: goto L_0x0183;
                case 7: goto L_0x0180;
                default: goto L_0x017e;
            }
        L_0x017e:
            r14 = 0
            return r14
        L_0x0180:
            com.fyber.inneractive.sdk.config.enums.UnitDisplayType r14 = com.fyber.inneractive.sdk.config.enums.UnitDisplayType.DEFAULT
            return r14
        L_0x0183:
            com.fyber.inneractive.sdk.config.enums.UnitDisplayType r14 = com.fyber.inneractive.sdk.config.enums.UnitDisplayType.VERTICAL
            return r14
        L_0x0186:
            com.fyber.inneractive.sdk.config.enums.UnitDisplayType r14 = com.fyber.inneractive.sdk.config.enums.UnitDisplayType.SQUARE
            return r14
        L_0x0189:
            com.fyber.inneractive.sdk.config.enums.UnitDisplayType r14 = com.fyber.inneractive.sdk.config.enums.UnitDisplayType.REWARDED
            return r14
        L_0x018c:
            com.fyber.inneractive.sdk.config.enums.UnitDisplayType r14 = com.fyber.inneractive.sdk.config.enums.UnitDisplayType.BANNER
            return r14
        L_0x018f:
            com.fyber.inneractive.sdk.config.enums.UnitDisplayType r14 = com.fyber.inneractive.sdk.config.enums.UnitDisplayType.MRECT
            return r14
        L_0x0192:
            com.fyber.inneractive.sdk.config.enums.UnitDisplayType r14 = com.fyber.inneractive.sdk.config.enums.UnitDisplayType.LANDSCAPE
            return r14
        L_0x0195:
            com.fyber.inneractive.sdk.config.enums.UnitDisplayType r14 = com.fyber.inneractive.sdk.config.enums.UnitDisplayType.INTERSTITIAL
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.bu.m1639(java.lang.String):java.lang.Enum");
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    public static /* synthetic */ Object m1641(InneractiveFullscreenAdActivity inneractiveFullscreenAdActivity) {
        int i = f1058 + 39;
        f1057 = i % 128;
        if (i % 2 == 0) {
            return m1645(inneractiveFullscreenAdActivity);
        }
        m1645(inneractiveFullscreenAdActivity);
        throw null;
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    public static /* synthetic */ String m1649(ImpressionData impressionData) {
        int i = f1058 + 87;
        f1057 = i % 128;
        if (i % 2 == 0) {
            String r2 = m1642(impressionData);
            f1058 = (f1057 + 101) % 128;
            return r2;
        }
        m1642(impressionData);
        throw null;
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    public static /* synthetic */ Enum m1651(String str) {
        f1058 = (f1057 + 11) % 128;
        Enum r2 = m1639(str);
        int i = f1057 + Sdk$SDKError.Reason.INVALID_RI_ENDPOINT_VALUE;
        f1058 = i % 128;
        if (i % 2 == 0) {
            int i2 = 20 / 0;
        }
        return r2;
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    public static /* synthetic */ String m1659(InneractiveAdRequest inneractiveAdRequest) {
        int i = f1058 + 55;
        f1057 = i % 128;
        int i2 = i % 2;
        String r2 = m1653(inneractiveAdRequest);
        if (i2 != 0) {
            int i3 = 4 / 0;
        }
        int i4 = f1058 + 9;
        f1057 = i4 % 128;
        if (i4 % 2 == 0) {
            return r2;
        }
        throw null;
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    public final Map<String, bg.b> m1661() {
        HashMap hashMap = new HashMap();
        hashMap.put(m1658(26 - (ViewConfiguration.getEdgeSlop() >> 16), 1033 - (ViewConfiguration.getTapTimeout() >> 16), (char) (ViewConfiguration.getTapTimeout() >> 16)).intern(), new bg.b() {
            /* renamed from: ﾒ  reason: contains not printable characters */
            public final Object m1671(List<Object> list, ch chVar) {
                return bu.m1647((InneractiveAdSpot) list.get(0));
            }
        });
        hashMap.put(m1658(ExpandableListView.getPackedPositionChild(0) + 10, 1059 - TextUtils.indexOf("", "", 0, 0), (char) ((ViewConfiguration.getMinimumFlingVelocity() >> 16) + 34810)).intern(), new bg.b() {
            /* renamed from: ﾒ  reason: contains not printable characters */
            public final Object m1676(List<Object> list, ch chVar) {
                return bu.m1659((InneractiveAdRequest) list.get(0));
            }
        });
        hashMap.put(m1658((ViewConfiguration.getMinimumFlingVelocity() >> 16) + 12, 1068 - (ViewConfiguration.getPressedStateDuration() >> 16), (char) (-1 - TextUtils.lastIndexOf("", '0'))).intern(), new bg.b() {
            /* renamed from: ﾒ  reason: contains not printable characters */
            public final Object m1665(List<Object> list, ch chVar) {
                return bu.m1656((InneractiveAdSpot) list.get(0));
            }
        });
        hashMap.put(m1658(13 - TextUtils.lastIndexOf("", '0', 0, 0), TextUtils.lastIndexOf("", '0', 0, 0) + 1081, (char) Color.green(0)).intern(), new bg.b() {
            /* renamed from: ﾒ  reason: contains not printable characters */
            public final Object m1677(List<Object> list, ch chVar) {
                return Boolean.valueOf(bu.m1646((InneractiveAdSpot) list.get(0)));
            }
        });
        hashMap.put(m1658(View.combineMeasuredStates(0, 0) + 9, TextUtils.indexOf("", '0', 0, 0) + 1095, (char) KeyEvent.normalizeMetaState(0)).intern(), new bg.b() {
            /* renamed from: ﾒ  reason: contains not printable characters */
            public final Object m1668(List<Object> list, ch chVar) {
                return Boolean.valueOf(bu.m1644((InneractiveAdSpot) list.get(0)));
            }
        });
        hashMap.put(m1658(TextUtils.indexOf("", "") + 18, 1104 - (SystemClock.currentThreadTimeMillis() > -1 ? 1 : (SystemClock.currentThreadTimeMillis() == -1 ? 0 : -1)), (char) (14905 - TextUtils.lastIndexOf("", '0', 0, 0))).intern(), new bg.b() {
            /* renamed from: ﾒ  reason: contains not printable characters */
            public final Object m1669(List<Object> list, ch chVar) {
                return bu.m1654((InneractiveAdSpot) list.get(0));
            }
        });
        hashMap.put(m1658(AndroidCharacter.getMirror('0') - '\'', 1121 - (ViewConfiguration.getTapTimeout() >> 16), (char) (ViewConfiguration.getMaximumFlingVelocity() >> 16)).intern(), new bg.b() {
            /* renamed from: ﾒ  reason: contains not printable characters */
            public final Object m1667(List<Object> list, ch chVar) {
                return bu.m1641((InneractiveFullscreenAdActivity) list.get(0));
            }
        });
        hashMap.put(m1658(25 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)), Gravity.getAbsoluteGravity(0, 0) + 1130, (char) Color.blue(0)).intern(), new bg.b() {
            /* renamed from: ﾒ  reason: contains not printable characters */
            public final Object m1666(List<Object> list, ch chVar) {
                return bu.m1634((InneractiveAdSpot) list.get(0));
            }
        });
        hashMap.put(m1658(28 - (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)), TextUtils.indexOf("", '0', 0, 0) + 1156, (char) (1 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)))).intern(), new bg.b() {
            /* renamed from: ﾒ  reason: contains not printable characters */
            public final Object m1670(List<Object> list, ch chVar) {
                return bu.m1652((InneractiveUnitController) list.get(0));
            }
        });
        hashMap.put(m1658((ViewConfiguration.getFadingEdgeLength() >> 16) + 17, 1182 - Process.getGidForName(""), (char) (Process.myTid() >> 22)).intern(), new bg.b() {
            /* renamed from: ﾒ  reason: contains not printable characters */
            public final Object m1672(List<Object> list, ch chVar) {
                return bu.m1650((InneractiveFullscreenVideoContentController) list.get(0));
            }
        });
        hashMap.put(m1658(TextUtils.indexOf("", "", 0) + 17, TextUtils.indexOf("", "", 0, 0) + cs.c.d, (char) (43264 - TextUtils.indexOf("", ""))).intern(), new bg.b() {
            /* renamed from: ﾒ  reason: contains not printable characters */
            public final Object m1674(List<Object> list, ch chVar) {
                bu.m1643((InneractiveContentController) list.get(0), (VideoContentListener) list.get(1));
                return null;
            }
        });
        hashMap.put(m1658(9 - TextUtils.indexOf("", "", 0), (ViewConfiguration.getLongPressTimeout() >> 16) + 1217, (char) (1 - (Process.getElapsedCpuTime() > 0 ? 1 : (Process.getElapsedCpuTime() == 0 ? 0 : -1)))).intern(), new bg.b() {
            /* renamed from: ﾒ  reason: contains not printable characters */
            public final Object m1673(List<Object> list, ch chVar) {
                return bu.m1640((InneractiveAdViewUnitController) list.get(0));
            }
        });
        hashMap.put(m1658(22 - (ViewConfiguration.getKeyRepeatTimeout() >> 16), 1225 - Process.getGidForName(""), (char) (TextUtils.lastIndexOf("", '0', 0) + 1)).intern(), new bg.b() {
            /* renamed from: ﾒ  reason: contains not printable characters */
            public final Object m1664(List<Object> list, ch chVar) {
                return bu.m1651((String) list.get(0));
            }
        });
        hashMap.put(m1658(20 - (KeyEvent.getMaxKeyCode() >> 16), 1248 - (ViewConfiguration.getScrollBarFadeDuration() >> 16), (char) (-1 - TextUtils.lastIndexOf("", '0', 0, 0))).intern(), new bg.b() {
            /* renamed from: ﾒ  reason: contains not printable characters */
            public final Object m1675(List<Object> list, ch chVar) {
                return Integer.valueOf(bu.m1635());
            }
        });
        hashMap.put(m1658(22 - ExpandableListView.getPackedPositionChild(0), AndroidCharacter.getMirror('0') + 1220, (char) (TextUtils.lastIndexOf("", '0', 0, 0) + 1)).intern(), new bg.b() {
            /* renamed from: ﾒ  reason: contains not printable characters */
            public final Object m1678(List<Object> list, ch chVar) {
                return bu.m1649((ImpressionData) list.get(0));
            }
        });
        int i = f1058 + 59;
        f1057 = i % 128;
        if (i % 2 == 0) {
            return hashMap;
        }
        throw null;
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    public static /* synthetic */ void m1643(InneractiveContentController inneractiveContentController, InneractiveContentController.EventsListener eventsListener) {
        int i = f1057 + 43;
        f1058 = i % 128;
        int i2 = i % 2;
        m1660(inneractiveContentController, eventsListener);
        if (i2 == 0) {
            int i3 = 61 / 0;
        }
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    public static /* synthetic */ Object m1652(InneractiveUnitController inneractiveUnitController) {
        int i = f1058 + 13;
        f1057 = i % 128;
        if (i % 2 == 0) {
            return m1657(inneractiveUnitController);
        }
        m1657(inneractiveUnitController);
        throw null;
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:118:0x05c2, code lost:
        switch(r2) {
            case 0: goto L_0x0624;
            case 1: goto L_0x0624;
            case 2: goto L_0x0621;
            case 3: goto L_0x0621;
            case 4: goto L_0x061e;
            case 5: goto L_0x061e;
            case 6: goto L_0x061b;
            case 7: goto L_0x0618;
            case 8: goto L_0x0615;
            case 9: goto L_0x0612;
            case 10: goto L_0x060f;
            case 11: goto L_0x060c;
            case 12: goto L_0x0609;
            case 13: goto L_0x0606;
            case 14: goto L_0x0603;
            case 15: goto L_0x0600;
            case 16: goto L_0x05fd;
            case 17: goto L_0x05fa;
            case 18: goto L_0x05f7;
            case 19: goto L_0x05f4;
            case 20: goto L_0x05f1;
            case 21: goto L_0x05ee;
            case 22: goto L_0x05eb;
            case 23: goto L_0x05e8;
            case 24: goto L_0x05e5;
            case 25: goto L_0x05e2;
            case 26: goto L_0x05df;
            case 27: goto L_0x05dc;
            case 28: goto L_0x05d9;
            case 29: goto L_0x05d6;
            case 30: goto L_0x05d3;
            case 31: goto L_0x05d0;
            case 32: goto L_0x05cd;
            case 33: goto L_0x05ca;
            case 34: goto L_0x05c7;
            default: goto L_0x05c5;
        };
     */
    /* JADX WARNING: Code restructure failed: missing block: B:119:0x05c5, code lost:
        return null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:120:0x05c7, code lost:
        return com.fyber.inneractive.sdk.external.InneractiveAdViewEventsListenerWithImpressionData.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:121:0x05ca, code lost:
        return com.fyber.inneractive.sdk.external.InneractiveFullscreenAdEventsListenerWithImpressionData.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:122:0x05cd, code lost:
        return com.fyber.inneractive.sdk.ui.IArichMediaVideoView.BaseVideoViewListener.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:123:0x05d0, code lost:
        return com.fyber.inneractive.sdk.ui.IArichMediaVideoView.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:124:0x05d3, code lost:
        return com.fyber.inneractive.sdk.external.ImpressionData.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:125:0x05d6, code lost:
        return com.fyber.inneractive.sdk.video.IAVideoKit.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:126:0x05d9, code lost:
        return com.fyber.inneractive.sdk.ui.IAmraidWebViewController.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:127:0x05dc, code lost:
        return com.fyber.inneractive.sdk.mraid.IAMraidKit.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:128:0x05df, code lost:
        return com.fyber.inneractive.sdk.external.VideoContentListenerAdapter.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:129:0x05e2, code lost:
        return com.fyber.inneractive.sdk.external.InneractiveUnitController.EventsListenerAdapter.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:130:0x05e5, code lost:
        return com.fyber.inneractive.sdk.external.InneractiveAdViewVideoContentController.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:131:0x05e8, code lost:
        return com.fyber.inneractive.sdk.external.InneractiveFullscreenUnitController.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:132:0x05eb, code lost:
        return com.fyber.inneractive.sdk.external.InneractiveFullscreenAdEventsListenerAdapter.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:133:0x05ee, code lost:
        return com.fyber.inneractive.sdk.config.enums.Tap.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:134:0x05f1, code lost:
        return com.fyber.inneractive.sdk.activities.InneractiveInternalBrowserActivity.InternalBrowserListener.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:135:0x05f4, code lost:
        return com.fyber.inneractive.sdk.external.VideoContentListener.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:136:0x05f7, code lost:
        return com.fyber.inneractive.sdk.external.InneractiveFullscreenAdEventsListener.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:137:0x05fa, code lost:
        return com.fyber.inneractive.sdk.external.InneractiveFullscreenVideoContentController.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:138:0x05fd, code lost:
        return com.fyber.inneractive.sdk.R.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:139:0x0600, code lost:
        return com.fyber.inneractive.sdk.external.InneractiveUnitController.EventsListener.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:140:0x0603, code lost:
        return com.fyber.inneractive.sdk.config.enums.UnitDisplayType.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:141:0x0606, code lost:
        return com.fyber.inneractive.sdk.external.InneractiveAdViewUnitController.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:142:0x0609, code lost:
        return com.fyber.inneractive.sdk.external.InneractiveUnitController.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:143:0x060c, code lost:
        return com.fyber.inneractive.sdk.external.InneractiveContentController.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:144:0x060f, code lost:
        return com.fyber.inneractive.sdk.config.IAConfigManager.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:145:0x0612, code lost:
        return com.fyber.inneractive.sdk.external.InneractiveMediationName.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:146:0x0615, code lost:
        return com.fyber.inneractive.sdk.external.InneractiveAdRenderer.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:147:0x0618, code lost:
        return com.fyber.inneractive.sdk.external.InneractiveAdRequest.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:148:0x061b, code lost:
        return com.fyber.inneractive.sdk.external.InneractiveAdSpot.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:149:0x061e, code lost:
        return com.fyber.inneractive.sdk.activities.InneractiveRichMediaVideoPlayerActivityCore.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:150:0x0621, code lost:
        return com.fyber.inneractive.sdk.activities.InneractiveFullscreenAdActivity.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:151:0x0624, code lost:
        return com.fyber.inneractive.sdk.activities.InneractiveInternalBrowserActivity.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x00db, code lost:
        if (r0.equals(m1658((android.view.ViewConfiguration.getFadingEdgeLength() >> 16) + 43, android.text.TextUtils.lastIndexOf("", '0', 0, 0) + 205, (char) ((android.view.ViewConfiguration.getEdgeSlop() >> 16) + 39397)).intern()) != false) goto L_0x00dd;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x00dd, code lost:
        r2 = 4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:72:0x03c0, code lost:
        if (r0.equals(m1658(39 - (android.view.ViewConfiguration.getScrollBarFadeDuration() >> 16), 743 - android.view.Gravity.getAbsoluteGravity(0, 0), (char) android.graphics.drawable.Drawable.resolveOpacity(0, 0)).intern()) != false) goto L_0x05c2;
     */
    /* renamed from: ｋ  reason: contains not printable characters */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Class m1662(java.lang.String r20) {
        /*
            r19 = this;
            r0 = r20
            int r1 = r20.hashCode()
            r2 = 24
            r3 = 34
            r6 = 25
            r7 = 23
            r10 = 6
            r11 = 15
            r12 = -1
            r13 = 21
            r15 = 20
            r4 = 1
            r5 = 0
            r8 = 48
            r16 = 0
            r18 = 16
            java.lang.String r14 = ""
            r9 = 0
            switch(r1) {
                case -1764994669: goto L_0x059a;
                case -1757761411: goto L_0x0566;
                case -1751837367: goto L_0x053c;
                case -1661930846: goto L_0x0507;
                case -1611796569: goto L_0x04cb;
                case -1452673136: goto L_0x04a4;
                case -1264220508: goto L_0x0475;
                case -1205203919: goto L_0x044a;
                case -1190251081: goto L_0x0426;
                case -1115843213: goto L_0x03fe;
                case -955341033: goto L_0x03c4;
                case -758374370: goto L_0x03a1;
                case -587023626: goto L_0x037d;
                case -312786562: goto L_0x035d;
                case -233888832: goto L_0x0334;
                case -50587944: goto L_0x0307;
                case 82: goto L_0x02e1;
                case 83843: goto L_0x02bb;
                case 114221977: goto L_0x0290;
                case 218220615: goto L_0x026a;
                case 294386593: goto L_0x0242;
                case 305774826: goto L_0x021a;
                case 334157136: goto L_0x01f3;
                case 598324252: goto L_0x01cb;
                case 652259752: goto L_0x01a2;
                case 778319234: goto L_0x017e;
                case 809010015: goto L_0x015d;
                case 986039922: goto L_0x0135;
                case 996606931: goto L_0x010b;
                case 1840053850: goto L_0x00e0;
                case 1945237502: goto L_0x00b6;
                case 1956883725: goto L_0x008c;
                case 2019288557: goto L_0x006a;
                case 2082429859: goto L_0x0048;
                case 2110184418: goto L_0x0026;
                default: goto L_0x0024;
            }
        L_0x0024:
            goto L_0x05c1
        L_0x0026:
            int r1 = android.text.TextUtils.getOffsetBefore(r14, r9)
            int r13 = r13 - r1
            int r1 = android.view.Gravity.getAbsoluteGravity(r9, r9)
            int r1 = 364 - r1
            int r2 = android.view.Gravity.getAbsoluteGravity(r9, r9)
            char r2 = (char) r2
            java.lang.String r1 = m1658(r13, r1, r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x05c1
            r2 = 8
            goto L_0x05c2
        L_0x0048:
            int r1 = android.view.View.resolveSizeAndState(r9, r9, r9)
            int r1 = r1 + r13
            int r2 = android.text.TextUtils.indexOf(r14, r8, r9)
            int r2 = 907 - r2
            int r3 = android.text.TextUtils.getOffsetAfter(r14, r9)
            char r3 = (char) r3
            java.lang.String r1 = m1658(r1, r2, r3)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x05c1
            r2 = 32
            goto L_0x05c2
        L_0x006a:
            int r1 = android.widget.ExpandableListView.getPackedPositionChild(r16)
            int r1 = 67 - r1
            int r2 = android.view.Gravity.getAbsoluteGravity(r9, r9)
            int r2 = r2 + 136
            int r3 = android.graphics.Color.green(r9)
            char r3 = (char) r3
            java.lang.String r1 = m1658(r1, r2, r3)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x05c1
            r2 = 3
            goto L_0x05c2
        L_0x008c:
            long r1 = android.view.ViewConfiguration.getZoomControlsTimeout()
            int r1 = (r1 > r16 ? 1 : (r1 == r16 ? 0 : -1))
            int r1 = 15 - r1
            int r2 = android.text.TextUtils.indexOf(r14, r14)
            int r2 = 523 - r2
            long r3 = android.view.ViewConfiguration.getZoomControlsTimeout()
            int r3 = (r3 > r16 ? 1 : (r3 == r16 ? 0 : -1))
            r4 = 36758(0x8f96, float:5.1509E-41)
            int r4 = r4 - r3
            char r3 = (char) r4
            java.lang.String r1 = m1658(r1, r2, r3)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x05c1
            r2 = r11
            goto L_0x05c2
        L_0x00b6:
            int r1 = android.view.ViewConfiguration.getFadingEdgeLength()
            int r1 = r1 >> 16
            int r1 = r1 + 43
            int r2 = android.text.TextUtils.lastIndexOf(r14, r8, r9, r9)
            int r2 = r2 + 205
            int r3 = android.view.ViewConfiguration.getEdgeSlop()
            int r3 = r3 >> 16
            r4 = 39397(0x99e5, float:5.5207E-41)
            int r3 = r3 + r4
            char r3 = (char) r3
            java.lang.String r1 = m1658(r1, r2, r3)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x05c1
        L_0x00dd:
            r2 = 4
            goto L_0x05c2
        L_0x00e0:
            int r1 = android.view.ViewConfiguration.getDoubleTapTimeout()
            int r1 = r1 >> 16
            int r1 = r1 + 71
            int r2 = android.view.View.combineMeasuredStates(r9, r9)
            int r3 = r3 - r2
            int r2 = android.graphics.drawable.Drawable.resolveOpacity(r9, r9)
            char r2 = (char) r2
            java.lang.String r1 = m1658(r1, r3, r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x05c1
            int r0 = f1057
            int r0 = r0 + 97
            int r0 = r0 % 128
            f1058 = r0
            r2 = r4
            goto L_0x05c2
        L_0x010b:
            int r1 = android.os.Process.getThreadPriority(r9)
            int r1 = r1 + r15
            int r1 = r1 >> r10
            int r1 = r1 + r11
            int r3 = android.view.ViewConfiguration.getMaximumDrawingCacheSize()
            int r2 = r3 >> 24
            int r2 = r2 + 409
            r3 = 50613(0xc5b5, float:7.0924E-41)
            int r4 = android.text.TextUtils.getTrimmedLength(r14)
            int r4 = r4 + r3
            char r3 = (char) r4
            java.lang.String r1 = m1658(r1, r2, r3)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x05c1
            r2 = 10
            goto L_0x05c2
        L_0x0135:
            int r1 = android.view.MotionEvent.axisFromString(r14)
            int r1 = r1 + r13
            int r2 = android.graphics.Color.green(r9)
            int r2 = 618 - r2
            long r5 = android.os.Process.getElapsedCpuTime()
            int r3 = (r5 > r16 ? 1 : (r5 == r16 ? 0 : -1))
            int r3 = r3 + 22136
            char r3 = (char) r3
            java.lang.String r1 = m1658(r1, r2, r3)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == r4) goto L_0x0159
            goto L_0x05c1
        L_0x0159:
            r2 = 19
            goto L_0x05c2
        L_0x015d:
            int r1 = android.view.View.MeasureSpec.getSize(r9)
            int r1 = r1 + r7
            int r2 = android.graphics.Color.argb(r9, r9, r9, r9)
            int r2 = r2 + 638
            int r3 = android.view.KeyEvent.getDeadChar(r9, r9)
            char r3 = (char) r3
            java.lang.String r1 = m1658(r1, r2, r3)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x05c1
            r2 = r15
            goto L_0x05c2
        L_0x017e:
            int r1 = android.text.TextUtils.getOffsetBefore(r14, r9)
            int r13 = r13 - r1
            int r1 = android.graphics.Color.blue(r9)
            int r1 = 782 - r1
            long r2 = android.view.ViewConfiguration.getGlobalActionKeyTimeout()
            int r2 = (r2 > r16 ? 1 : (r2 == r16 ? 0 : -1))
            int r2 = r2 + r12
            char r2 = (char) r2
            java.lang.String r1 = m1658(r13, r1, r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x05c1
            r2 = r6
            goto L_0x05c2
        L_0x01a2:
            int r1 = android.os.Process.getThreadPriority(r9)
            int r1 = r1 + r15
            int r1 = r1 >> r10
            int r1 = 44 - r1
            long r2 = android.widget.ExpandableListView.getPackedPositionForChild(r9, r9)
            int r2 = (r2 > r16 ? 1 : (r2 == r16 ? 0 : -1))
            int r2 = 663 - r2
            int r3 = android.graphics.drawable.Drawable.resolveOpacity(r9, r9)
            int r3 = 32111 - r3
            char r3 = (char) r3
            java.lang.String r1 = m1658(r1, r2, r3)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x05c1
            r2 = 22
            goto L_0x05c2
        L_0x01cb:
            int r1 = android.view.ViewConfiguration.getFadingEdgeLength()
            int r1 = r1 >> 16
            int r1 = r1 + r6
            int r2 = android.view.View.getDefaultSize(r9, r9)
            int r2 = 452 - r2
            long r3 = android.view.ViewConfiguration.getZoomControlsTimeout()
            int r3 = (r3 > r16 ? 1 : (r3 == r16 ? 0 : -1))
            int r3 = r3 + 22040
            char r3 = (char) r3
            java.lang.String r1 = m1658(r1, r2, r3)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x05c1
            r2 = 12
            goto L_0x05c2
        L_0x01f3:
            int r1 = android.view.ViewConfiguration.getScrollBarFadeDuration()
            int r1 = r1 >> 16
            int r1 = r1 + r15
            int r2 = android.text.TextUtils.getOffsetAfter(r14, r9)
            int r2 = r2 + 888
            long r3 = android.os.Process.getElapsedCpuTime()
            int r3 = (r3 > r16 ? 1 : (r3 == r16 ? 0 : -1))
            int r3 = r3 + r12
            char r3 = (char) r3
            java.lang.String r1 = m1658(r1, r2, r3)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x05c1
            r2 = 31
            goto L_0x05c2
        L_0x021a:
            int r1 = android.os.Process.getGidForName(r14)
            int r1 = r1 + 50
            long r4 = android.view.ViewConfiguration.getGlobalActionKeyTimeout()
            int r2 = (r4 > r16 ? 1 : (r4 == r16 ? 0 : -1))
            int r2 = 985 - r2
            int r4 = android.view.ViewConfiguration.getScrollBarFadeDuration()
            int r4 = r4 >> 16
            int r4 = r4 + 10381
            char r4 = (char) r4
            java.lang.String r1 = m1658(r1, r2, r4)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x05c1
            r2 = r3
            goto L_0x05c2
        L_0x0242:
            int r1 = android.text.TextUtils.indexOf(r14, r8, r9)
            int r1 = 16 - r1
            int r2 = android.view.ViewConfiguration.getFadingEdgeLength()
            int r2 = r2 >> 16
            int r2 = r2 + 327
            r3 = 35493(0x8aa5, float:4.9736E-41)
            int r4 = android.graphics.Color.green(r9)
            int r3 = r3 - r4
            char r3 = (char) r3
            java.lang.String r1 = m1658(r1, r2, r3)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x05c1
            r2 = r10
            goto L_0x05c2
        L_0x026a:
            long r1 = android.view.ViewConfiguration.getZoomControlsTimeout()
            int r1 = (r1 > r16 ? 1 : (r1 == r16 ? 0 : -1))
            int r1 = r1 + r7
            int r2 = android.view.View.getDefaultSize(r9, r9)
            int r2 = 385 - r2
            float r3 = android.graphics.PointF.length(r5, r5)
            int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            char r3 = (char) r3
            java.lang.String r1 = m1658(r1, r2, r3)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x05c1
            r2 = 9
            goto L_0x05c2
        L_0x0290:
            float r1 = android.view.ViewConfiguration.getScrollFriction()
            int r1 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
            r2 = 27
            int r1 = r1 + r2
            int r2 = android.text.TextUtils.getTrimmedLength(r14)
            int r2 = r2 + 424
            r3 = 60836(0xeda4, float:8.525E-41)
            int r5 = android.view.View.MeasureSpec.makeMeasureSpec(r9, r9)
            int r3 = r3 - r5
            char r3 = (char) r3
            java.lang.String r1 = m1658(r1, r2, r3)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            r0 = r0 ^ r4
            if (r0 == r4) goto L_0x05c1
            r2 = 11
            goto L_0x05c2
        L_0x02bb:
            float r1 = android.view.ViewConfiguration.getScrollFriction()
            int r1 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
            r2 = 2
            int r1 = r1 + r2
            int r2 = android.view.View.getDefaultSize(r9, r9)
            int r2 = 661 - r2
            int r3 = android.view.ViewConfiguration.getMaximumFlingVelocity()
            int r3 = r3 >> 16
            char r3 = (char) r3
            java.lang.String r1 = m1658(r1, r2, r3)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x05c1
            r2 = r13
            goto L_0x05c2
        L_0x02e1:
            int r1 = android.graphics.Color.blue(r9)
            int r4 = r4 - r1
            int r1 = android.view.ViewConfiguration.getFadingEdgeLength()
            int r1 = r1 >> 16
            int r1 = 537 - r1
            char r2 = android.text.AndroidCharacter.getMirror(r8)
            int r2 = r2 + 23402
            char r2 = (char) r2
            java.lang.String r1 = m1658(r4, r1, r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x05c1
            r2 = r18
            goto L_0x05c2
        L_0x0307:
            int r1 = android.os.Process.getThreadPriority(r9)
            int r1 = r1 + r15
            int r1 = r1 >> r10
            int r11 = r11 - r1
            int r1 = android.view.ViewConfiguration.getTouchSlop()
            r2 = 8
            int r1 = r1 >> r2
            int r1 = r1 + 508
            int r3 = android.view.ViewConfiguration.getWindowTouchSlop()
            int r2 = r3 >> 8
            int r2 = 1105 - r2
            char r2 = (char) r2
            java.lang.String r1 = m1658(r11, r1, r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == r4) goto L_0x0330
            goto L_0x05c1
        L_0x0330:
            r2 = 14
            goto L_0x05c2
        L_0x0334:
            int r1 = android.view.ViewConfiguration.getDoubleTapTimeout()
            int r1 = r1 >> 16
            int r1 = r1 + 55
            int r2 = android.view.ViewConfiguration.getEdgeSlop()
            int r2 = r2 >> 16
            int r2 = 929 - r2
            int r3 = android.view.ViewConfiguration.getMinimumFlingVelocity()
            int r3 = r3 >> 16
            char r3 = (char) r3
            java.lang.String r1 = m1658(r1, r2, r3)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x05c1
            r2 = 33
            goto L_0x05c2
        L_0x035d:
            int r1 = android.graphics.ImageFormat.getBitsPerPixel(r9)
            int r1 = r1 + 35
            int r2 = android.view.View.MeasureSpec.getMode(r9)
            int r3 = android.view.KeyEvent.keyCodeFromString(r14)
            char r3 = (char) r3
            java.lang.String r1 = m1658(r1, r2, r3)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x05c1
            r2 = r9
            goto L_0x05c2
        L_0x037d:
            int r1 = android.text.TextUtils.indexOf(r14, r8, r9, r9)
            int r1 = r1 + r6
            int r2 = android.text.TextUtils.lastIndexOf(r14, r8, r9, r9)
            int r2 = r2 + 841
            int r3 = android.text.TextUtils.lastIndexOf(r14, r8)
            int r3 = -1 - r3
            char r3 = (char) r3
            java.lang.String r1 = m1658(r1, r2, r3)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x05c1
            r2 = 28
            goto L_0x05c2
        L_0x03a1:
            int r1 = android.view.ViewConfiguration.getScrollBarFadeDuration()
            int r1 = r1 >> 16
            int r1 = 39 - r1
            int r3 = android.view.Gravity.getAbsoluteGravity(r9, r9)
            int r3 = 743 - r3
            int r4 = android.graphics.drawable.Drawable.resolveOpacity(r9, r9)
            char r4 = (char) r4
            java.lang.String r1 = m1658(r1, r3, r4)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x05c1
            goto L_0x05c2
        L_0x03c4:
            long r1 = android.os.Process.getElapsedCpuTime()
            int r1 = (r1 > r16 ? 1 : (r1 == r16 ? 0 : -1))
            int r1 = r1 + 9
            long r2 = android.widget.ExpandableListView.getPackedPositionForGroup(r9)
            int r2 = (r2 > r16 ? 1 : (r2 == r16 ? 0 : -1))
            int r2 = 830 - r2
            r3 = -16777216(0xffffffffff000000, float:-1.7014118E38)
            int r4 = android.graphics.Color.rgb(r9, r9, r9)
            int r3 = r3 - r4
            char r3 = (char) r3
            java.lang.String r1 = m1658(r1, r2, r3)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x05c1
            int r0 = f1057
            int r0 = r0 + 81
            int r1 = r0 % 128
            f1058 = r1
            r1 = 2
            int r0 = r0 % r1
            if (r0 != 0) goto L_0x03fa
            r2 = 104(0x68, float:1.46E-43)
            goto L_0x05c2
        L_0x03fa:
            r2 = 27
            goto L_0x05c2
        L_0x03fe:
            float r1 = android.util.TypedValue.complexToFloat(r9)
            int r1 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
            int r1 = 14 - r1
            int r2 = android.text.TextUtils.indexOf(r14, r8, r9)
            int r2 = 873 - r2
            float r3 = android.util.TypedValue.complexToFloat(r9)
            int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            char r3 = (char) r3
            java.lang.String r1 = m1658(r1, r2, r3)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            r0 = r0 ^ r4
            if (r0 == r4) goto L_0x05c1
            r2 = 30
            goto L_0x05c2
        L_0x0426:
            int r1 = android.text.TextUtils.lastIndexOf(r14, r8, r9)
            int r1 = r1 + 36
            int r2 = android.text.TextUtils.lastIndexOf(r14, r8, r9)
            int r2 = 707 - r2
            int r3 = android.view.ViewConfiguration.getFadingEdgeLength()
            int r3 = r3 >> 16
            char r3 = (char) r3
            java.lang.String r1 = m1658(r1, r2, r3)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x05c1
            r2 = r7
            goto L_0x05c2
        L_0x044a:
            int r1 = android.text.TextUtils.indexOf(r14, r8, r9)
            int r1 = 42 - r1
            long r2 = android.os.SystemClock.uptimeMillis()
            int r2 = (r2 > r16 ? 1 : (r2 == r16 ? 0 : -1))
            int r2 = r2 + 537
            float r3 = android.media.AudioTrack.getMaxVolume()
            int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            int r3 = r3 + 22633
            char r3 = (char) r3
            java.lang.String r1 = m1658(r1, r2, r3)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == r4) goto L_0x0471
            goto L_0x05c1
        L_0x0471:
            r2 = 17
            goto L_0x05c2
        L_0x0475:
            int r1 = android.os.Process.getGidForName(r14)
            int r1 = 30 - r1
            int r2 = android.view.View.getDefaultSize(r9, r9)
            int r2 = r2 + 477
            r3 = 50057(0xc389, float:7.0145E-41)
            int r4 = android.view.View.resolveSizeAndState(r9, r9, r9)
            int r3 = r3 - r4
            char r3 = (char) r3
            java.lang.String r1 = m1658(r1, r2, r3)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x05c1
            int r0 = f1058
            int r0 = r0 + 107
            int r0 = r0 % 128
            f1057 = r0
            r2 = 13
            goto L_0x05c2
        L_0x04a4:
            int r1 = android.graphics.Color.green(r9)
            int r15 = r15 - r1
            long r1 = android.os.SystemClock.currentThreadTimeMillis()
            r3 = -1
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            int r1 = 345 - r1
            int r2 = android.view.ViewConfiguration.getEdgeSlop()
            int r2 = r2 >> 16
            char r2 = (char) r2
            java.lang.String r1 = m1658(r15, r1, r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x05c1
            r2 = 7
            goto L_0x05c2
        L_0x04cb:
            int r1 = android.view.KeyEvent.getModifierMetaStateMask()
            byte r1 = (byte) r1
            int r1 = 36 - r1
            int r2 = android.view.ViewConfiguration.getMaximumFlingVelocity()
            int r2 = r2 >> 16
            int r2 = 581 - r2
            int r3 = android.view.ViewConfiguration.getKeyRepeatDelay()
            int r3 = r3 >> 16
            r4 = 64700(0xfcbc, float:9.0664E-41)
            int r3 = r3 + r4
            char r3 = (char) r3
            java.lang.String r1 = m1658(r1, r2, r3)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x05c1
            int r0 = f1058
            int r0 = r0 + 11
            int r1 = r0 % 128
            f1057 = r1
            r1 = 2
            int r0 = r0 % r1
            if (r0 == 0) goto L_0x0503
            r2 = 65
            goto L_0x05c2
        L_0x0503:
            r2 = 18
            goto L_0x05c2
        L_0x0507:
            float r1 = android.view.ViewConfiguration.getScrollFriction()
            int r1 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
            int r1 = r1 + 79
            int r2 = android.view.Gravity.getAbsoluteGravity(r9, r9)
            int r2 = 247 - r2
            int r3 = android.view.ViewConfiguration.getKeyRepeatDelay()
            int r3 = r3 >> 16
            char r3 = (char) r3
            java.lang.String r1 = m1658(r1, r2, r3)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x05c1
            int r0 = f1058
            r1 = 27
            int r0 = r0 + r1
            int r1 = r0 % 128
            f1057 = r1
            r1 = 2
            int r0 = r0 % r1
            if (r0 == 0) goto L_0x0539
            goto L_0x00dd
        L_0x0539:
            r2 = 5
            goto L_0x05c2
        L_0x053c:
            float r1 = android.util.TypedValue.complexToFloat(r9)
            int r1 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
            int r1 = r1 + 31
            int r2 = android.widget.ExpandableListView.getPackedPositionChild(r16)
            int r2 = 104 - r2
            int r3 = android.os.Process.myPid()
            r4 = 22
            int r3 = r3 >> r4
            r4 = 38916(0x9804, float:5.4533E-41)
            int r4 = r4 - r3
            char r3 = (char) r4
            java.lang.String r1 = m1658(r1, r2, r3)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x05c1
            r2 = 2
            goto L_0x05c2
        L_0x0566:
            int r1 = android.view.View.resolveSize(r9, r9)
            r2 = 27
            int r1 = r1 + r2
            int r2 = android.text.TextUtils.lastIndexOf(r14, r8)
            int r2 = 802 - r2
            int r3 = android.view.ViewConfiguration.getScrollBarFadeDuration()
            int r3 = r3 >> 16
            char r3 = (char) r3
            java.lang.String r1 = m1658(r1, r2, r3)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x05c1
            int r0 = f1057
            int r0 = r0 + 117
            int r1 = r0 % 128
            f1058 = r1
            r1 = 2
            int r0 = r0 % r1
            if (r0 != 0) goto L_0x0597
            r2 = 108(0x6c, float:1.51E-43)
            goto L_0x05c2
        L_0x0597:
            r2 = 26
            goto L_0x05c2
        L_0x059a:
            float r1 = android.media.AudioTrack.getMinVolume()
            int r1 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
            int r1 = 10 - r1
            int r2 = android.os.Process.myPid()
            r3 = 22
            int r2 = r2 >> r3
            int r2 = r2 + 864
            int r3 = android.text.TextUtils.getOffsetBefore(r14, r9)
            char r3 = (char) r3
            java.lang.String r1 = m1658(r1, r2, r3)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x05c1
            r2 = 29
            goto L_0x05c2
        L_0x05c1:
            r2 = r12
        L_0x05c2:
            switch(r2) {
                case 0: goto L_0x0624;
                case 1: goto L_0x0624;
                case 2: goto L_0x0621;
                case 3: goto L_0x0621;
                case 4: goto L_0x061e;
                case 5: goto L_0x061e;
                case 6: goto L_0x061b;
                case 7: goto L_0x0618;
                case 8: goto L_0x0615;
                case 9: goto L_0x0612;
                case 10: goto L_0x060f;
                case 11: goto L_0x060c;
                case 12: goto L_0x0609;
                case 13: goto L_0x0606;
                case 14: goto L_0x0603;
                case 15: goto L_0x0600;
                case 16: goto L_0x05fd;
                case 17: goto L_0x05fa;
                case 18: goto L_0x05f7;
                case 19: goto L_0x05f4;
                case 20: goto L_0x05f1;
                case 21: goto L_0x05ee;
                case 22: goto L_0x05eb;
                case 23: goto L_0x05e8;
                case 24: goto L_0x05e5;
                case 25: goto L_0x05e2;
                case 26: goto L_0x05df;
                case 27: goto L_0x05dc;
                case 28: goto L_0x05d9;
                case 29: goto L_0x05d6;
                case 30: goto L_0x05d3;
                case 31: goto L_0x05d0;
                case 32: goto L_0x05cd;
                case 33: goto L_0x05ca;
                case 34: goto L_0x05c7;
                default: goto L_0x05c5;
            }
        L_0x05c5:
            r0 = 0
            return r0
        L_0x05c7:
            java.lang.Class<com.fyber.inneractive.sdk.external.InneractiveAdViewEventsListenerWithImpressionData> r0 = com.fyber.inneractive.sdk.external.InneractiveAdViewEventsListenerWithImpressionData.class
            return r0
        L_0x05ca:
            java.lang.Class<com.fyber.inneractive.sdk.external.InneractiveFullscreenAdEventsListenerWithImpressionData> r0 = com.fyber.inneractive.sdk.external.InneractiveFullscreenAdEventsListenerWithImpressionData.class
            return r0
        L_0x05cd:
            java.lang.Class<com.fyber.inneractive.sdk.ui.IArichMediaVideoView$BaseVideoViewListener> r0 = com.fyber.inneractive.sdk.ui.IArichMediaVideoView.BaseVideoViewListener.class
            return r0
        L_0x05d0:
            java.lang.Class<com.fyber.inneractive.sdk.ui.IArichMediaVideoView> r0 = com.fyber.inneractive.sdk.ui.IArichMediaVideoView.class
            return r0
        L_0x05d3:
            java.lang.Class<com.fyber.inneractive.sdk.external.ImpressionData> r0 = com.fyber.inneractive.sdk.external.ImpressionData.class
            return r0
        L_0x05d6:
            java.lang.Class<com.fyber.inneractive.sdk.video.IAVideoKit> r0 = com.fyber.inneractive.sdk.video.IAVideoKit.class
            return r0
        L_0x05d9:
            java.lang.Class<com.fyber.inneractive.sdk.ui.IAmraidWebViewController> r0 = com.fyber.inneractive.sdk.ui.IAmraidWebViewController.class
            return r0
        L_0x05dc:
            java.lang.Class<com.fyber.inneractive.sdk.mraid.IAMraidKit> r0 = com.fyber.inneractive.sdk.mraid.IAMraidKit.class
            return r0
        L_0x05df:
            java.lang.Class<com.fyber.inneractive.sdk.external.VideoContentListenerAdapter> r0 = com.fyber.inneractive.sdk.external.VideoContentListenerAdapter.class
            return r0
        L_0x05e2:
            java.lang.Class<com.fyber.inneractive.sdk.external.InneractiveUnitController$EventsListenerAdapter> r0 = com.fyber.inneractive.sdk.external.InneractiveUnitController.EventsListenerAdapter.class
            return r0
        L_0x05e5:
            java.lang.Class<com.fyber.inneractive.sdk.external.InneractiveAdViewVideoContentController> r0 = com.fyber.inneractive.sdk.external.InneractiveAdViewVideoContentController.class
            return r0
        L_0x05e8:
            java.lang.Class<com.fyber.inneractive.sdk.external.InneractiveFullscreenUnitController> r0 = com.fyber.inneractive.sdk.external.InneractiveFullscreenUnitController.class
            return r0
        L_0x05eb:
            java.lang.Class<com.fyber.inneractive.sdk.external.InneractiveFullscreenAdEventsListenerAdapter> r0 = com.fyber.inneractive.sdk.external.InneractiveFullscreenAdEventsListenerAdapter.class
            return r0
        L_0x05ee:
            java.lang.Class<com.fyber.inneractive.sdk.config.enums.Tap> r0 = com.fyber.inneractive.sdk.config.enums.Tap.class
            return r0
        L_0x05f1:
            java.lang.Class<com.fyber.inneractive.sdk.activities.InneractiveInternalBrowserActivity$InternalBrowserListener> r0 = com.fyber.inneractive.sdk.activities.InneractiveInternalBrowserActivity.InternalBrowserListener.class
            return r0
        L_0x05f4:
            java.lang.Class<com.fyber.inneractive.sdk.external.VideoContentListener> r0 = com.fyber.inneractive.sdk.external.VideoContentListener.class
            return r0
        L_0x05f7:
            java.lang.Class<com.fyber.inneractive.sdk.external.InneractiveFullscreenAdEventsListener> r0 = com.fyber.inneractive.sdk.external.InneractiveFullscreenAdEventsListener.class
            return r0
        L_0x05fa:
            java.lang.Class<com.fyber.inneractive.sdk.external.InneractiveFullscreenVideoContentController> r0 = com.fyber.inneractive.sdk.external.InneractiveFullscreenVideoContentController.class
            return r0
        L_0x05fd:
            java.lang.Class<com.fyber.inneractive.sdk.R> r0 = com.fyber.inneractive.sdk.R.class
            return r0
        L_0x0600:
            java.lang.Class<com.fyber.inneractive.sdk.external.InneractiveUnitController$EventsListener> r0 = com.fyber.inneractive.sdk.external.InneractiveUnitController.EventsListener.class
            return r0
        L_0x0603:
            java.lang.Class<com.fyber.inneractive.sdk.config.enums.UnitDisplayType> r0 = com.fyber.inneractive.sdk.config.enums.UnitDisplayType.class
            return r0
        L_0x0606:
            java.lang.Class<com.fyber.inneractive.sdk.external.InneractiveAdViewUnitController> r0 = com.fyber.inneractive.sdk.external.InneractiveAdViewUnitController.class
            return r0
        L_0x0609:
            java.lang.Class<com.fyber.inneractive.sdk.external.InneractiveUnitController> r0 = com.fyber.inneractive.sdk.external.InneractiveUnitController.class
            return r0
        L_0x060c:
            java.lang.Class<com.fyber.inneractive.sdk.external.InneractiveContentController> r0 = com.fyber.inneractive.sdk.external.InneractiveContentController.class
            return r0
        L_0x060f:
            java.lang.Class<com.fyber.inneractive.sdk.config.IAConfigManager> r0 = com.fyber.inneractive.sdk.config.IAConfigManager.class
            return r0
        L_0x0612:
            java.lang.Class<com.fyber.inneractive.sdk.external.InneractiveMediationName> r0 = com.fyber.inneractive.sdk.external.InneractiveMediationName.class
            return r0
        L_0x0615:
            java.lang.Class<com.fyber.inneractive.sdk.external.InneractiveAdRenderer> r0 = com.fyber.inneractive.sdk.external.InneractiveAdRenderer.class
            return r0
        L_0x0618:
            java.lang.Class<com.fyber.inneractive.sdk.external.InneractiveAdRequest> r0 = com.fyber.inneractive.sdk.external.InneractiveAdRequest.class
            return r0
        L_0x061b:
            java.lang.Class<com.fyber.inneractive.sdk.external.InneractiveAdSpot> r0 = com.fyber.inneractive.sdk.external.InneractiveAdSpot.class
            return r0
        L_0x061e:
            java.lang.Class<com.fyber.inneractive.sdk.activities.InneractiveRichMediaVideoPlayerActivityCore> r0 = com.fyber.inneractive.sdk.activities.InneractiveRichMediaVideoPlayerActivityCore.class
            return r0
        L_0x0621:
            java.lang.Class<com.fyber.inneractive.sdk.activities.InneractiveFullscreenAdActivity> r0 = com.fyber.inneractive.sdk.activities.InneractiveFullscreenAdActivity.class
            return r0
        L_0x0624:
            java.lang.Class<com.fyber.inneractive.sdk.activities.InneractiveInternalBrowserActivity> r0 = com.fyber.inneractive.sdk.activities.InneractiveInternalBrowserActivity.class
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.bu.m1662(java.lang.String):java.lang.Class");
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    public final String m1663() {
        int i = f1058 + 69;
        f1057 = i % 128;
        if (i % 2 == 0) {
            String version = InneractiveAdManager.getVersion();
            int i2 = f1058 + 89;
            f1057 = i2 % 128;
            if (i2 % 2 == 0) {
                return version;
            }
            throw null;
        }
        InneractiveAdManager.getVersion();
        throw null;
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    public static /* synthetic */ boolean m1644(InneractiveAdSpot inneractiveAdSpot) {
        f1058 = (f1057 + 79) % 128;
        boolean r2 = m1633(inneractiveAdSpot);
        int i = f1057 + 71;
        f1058 = i % 128;
        if (i % 2 != 0) {
            return r2;
        }
        throw null;
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    public static /* synthetic */ String m1654(InneractiveAdSpot inneractiveAdSpot) {
        f1057 = (f1058 + 85) % 128;
        String r1 = m1631(inneractiveAdSpot);
        f1058 = (f1057 + 27) % 128;
        return r1;
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    private static Object m1657(InneractiveUnitController inneractiveUnitController) {
        f1058 = (f1057 + 103) % 128;
        InneractiveContentController selectedContentController = inneractiveUnitController.getSelectedContentController();
        f1058 = (f1057 + 61) % 128;
        return selectedContentController;
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    private static String m1642(ImpressionData impressionData) {
        f1058 = (f1057 + Sdk$SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE) % 128;
        String advertiserDomain = impressionData.getAdvertiserDomain();
        int i = f1058 + 81;
        f1057 = i % 128;
        if (i % 2 == 0) {
            return advertiserDomain;
        }
        throw null;
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    private static String m1653(InneractiveAdRequest inneractiveAdRequest) {
        int i = f1057 + 47;
        f1058 = i % 128;
        int i2 = i % 2;
        String spotId = inneractiveAdRequest.getSpotId();
        if (i2 == 0) {
            int i3 = 46 / 0;
        }
        int i4 = f1057 + 45;
        f1058 = i4 % 128;
        if (i4 % 2 != 0) {
            return spotId;
        }
        throw null;
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    private static InneractiveContentController.EventsListener m1655(InneractiveFullscreenVideoContentController inneractiveFullscreenVideoContentController) {
        f1057 = (f1058 + 101) % 128;
        InneractiveContentController.EventsListener eventsListener = inneractiveFullscreenVideoContentController.getEventsListener();
        int i = f1057 + 67;
        f1058 = i % 128;
        if (i % 2 == 0) {
            int i2 = 9 / 0;
        }
        return eventsListener;
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    private static void m1660(InneractiveContentController inneractiveContentController, InneractiveContentController.EventsListener eventsListener) {
        f1058 = (f1057 + 5) % 128;
        inneractiveContentController.setEventsListener(eventsListener);
        f1057 = (f1058 + 31) % 128;
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    private static String m1658(int i, int i2, char c) {
        String str;
        synchronized (a.f90) {
            try {
                char[] cArr = new char[i];
                a.f91 = 0;
                while (true) {
                    int i3 = a.f91;
                    if (i3 < i) {
                        cArr[i3] = (char) ((int) ((((long) f1055[i2 + i3]) ^ (((long) i3) * f1056)) ^ ((long) c)));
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

    /* renamed from: ﻛ  reason: contains not printable characters */
    private static Object m1645(InneractiveFullscreenAdActivity inneractiveFullscreenAdActivity) {
        int i = f1057 + 11;
        f1058 = i % 128;
        int i2 = i % 2;
        ViewGroup layout = inneractiveFullscreenAdActivity.getLayout();
        if (i2 == 0) {
            int i3 = 25 / 0;
        }
        f1057 = (f1058 + 43) % 128;
        return layout;
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    private static InneractiveAdSpot m1648(InneractiveAdViewUnitController inneractiveAdViewUnitController) {
        int i = f1058 + 7;
        f1057 = i % 128;
        int i2 = i % 2;
        InneractiveAdSpot adSpot = inneractiveAdViewUnitController.getAdSpot();
        if (i2 != 0) {
            int i3 = 45 / 0;
        }
        int i4 = f1058 + 87;
        f1057 = i4 % 128;
        if (i4 % 2 == 0) {
            return adSpot;
        }
        throw null;
    }
}
