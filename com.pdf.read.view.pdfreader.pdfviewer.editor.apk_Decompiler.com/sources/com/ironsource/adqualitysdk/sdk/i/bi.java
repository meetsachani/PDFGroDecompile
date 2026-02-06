package com.ironsource.adqualitysdk.sdk.i;

import android.content.Context;
import android.content.IntentFilter;
import android.graphics.Color;
import android.media.AudioTrack;
import android.net.Uri;
import android.os.Bundle;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.applovin.adview.AdViewController;
import com.applovin.adview.AppLovinAdView;
import com.applovin.adview.AppLovinInterstitialAdDialog;
import com.applovin.communicator.AppLovinCommunicator;
import com.applovin.communicator.AppLovinCommunicatorMessage;
import com.applovin.communicator.AppLovinCommunicatorSubscriber;
import com.applovin.impl.communicator.CommunicatorMessageImpl;
import com.applovin.impl.sdk.AppLovinBroadcastManager;
import com.applovin.impl.sdk.nativeAd.AppLovinNativeAdEventListener;
import com.applovin.impl.sdk.nativeAd.AppLovinNativeAdImpl;
import com.applovin.mediation.MaxAd;
import com.applovin.sdk.AppLovinAd;
import com.applovin.sdk.AppLovinAdClickListener;
import com.applovin.sdk.AppLovinAdDisplayListener;
import com.applovin.sdk.AppLovinAdSize;
import com.applovin.sdk.AppLovinAdType;
import com.applovin.sdk.AppLovinAdVideoPlaybackListener;
import com.ironsource.adqualitysdk.sdk.i.bg;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import com.vungle.ads.internal.protos.Sdk$SDKMetric;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class bi extends bg {

    /* renamed from: ﻐ  reason: contains not printable characters */
    private static int f786 = 1;

    /* renamed from: ﻛ  reason: contains not printable characters */
    private static long f787 = 3143407519750077312L;

    /* renamed from: ﾇ  reason: contains not printable characters */
    private static char[] f788;

    /* renamed from: ﾒ  reason: contains not printable characters */
    private static int f789;

    static {
        char[] cArr = new char[2053];
        ByteBuffer.wrap("8\u0000±O1\nÖ.·](\u0018¯ä\u0012¯¥k*\u0000A»ðwp2Ìîo©öei îÜAä\u0000A»ðwp2Ìîo©öei îÜAäSV\u000eéÊe÷\u0000c»ïwm2®îa©ðep ìÜoöSi\u000eîÊ.áAdüö¸iså/wê®¦Aað\u001dpØÌoOö\u000biÆîA=äùV´épe+÷\u0000A»äwV2éîe©÷eC ïÜnôSr\u000eïÊlìAeüò\u0000A»ðwp2Ìîo©öei îÜIîSt\u000eåÊróAtüé¸tsé/aêì¦Aaã\u001dtØévOé\u000btÆù0xÉGI\u0002õÞVÏUP\u0010×ìp§×cM>ÜúKµÊqMÌÐMCÐ\u001fXÚÕxQÝ-}èÐ¤XÕ;VöÞ\u0000A»ðwp2Ìîo©öei îÜAäSC\u000eìÊiãAküÌ¸isó/têå¦naå\u001dr%ÎRÿ\u0017CËày@æ\u0005aùÎ²kvË+fïü dãÙnöVC\næÏ|ûDj8áýj±ý\u0000A»ðwp2Ìîo©öei îÜAäSR\u000eåÊwáArüä¸Lsé/sêô¦eaî\u001deØòn\u000bÕº\u0019:\\%Ç¼\u000b#N¤²\u000bù®=\u001c`£¤.ë¯/%Ö&\u001d«A3¨È+\u000f©s!¶ú#!¹e>¨¯ì$S¯8\u0000A»ðwp2Ìîo©öei îÜAäSS\u000eéÊzå\u0000A»ðwp2Ìîo©öei îÜAäST\u000eùÊpå\u0000A»ðwp2Ìîo©öei îÜIîSc\u000eåÊnôAiüö¸isú/eêä¦Iaî\u001dtØårOó\u000btÆét=éùa´ì¤@\u001fñÓqÍJn\r÷ÁhïxH3ï÷uªäns!òåuXè\u001cu×è`Ní\u0002@Åå\u0000A»ðwp2Ìîo©öei îÜWåSb\u000eÖÊiåAwüÁ¸csô/iêö¦iaô\u001dy¹ÿ\u0002NÎÎrWÑ\u0010HÜ×Peÿ.Zêí·[sÌ<Hø×E]\u0001ÛÊwÓSN\u001fÒÚ2kþë»Wgô mìò©uUÚ\u001eÚÍrCþ\flÈÞum1þúu¦ïcW/òèhïQ~\u001dõÆ~é\u0000A»ðwp2Ìîo©öei îÜVéSd\u000eåÊoÖAiüå¸w4îKCù\u0006FÚÊXQì\u0014@èÁ£[gÝ:@þÃ±CuÊÈ]æGB\u001bßÞCó'BëÂ®~rÝ5DùÛ¼\\@ó\u000bVÏðSVÁ\u0019W|8ÐôI±ðmU*çæX£Ô_F\u0000M»áwx2Éîn©ôee òÜsôSi\u000eôÊiáAlüÁ¸d\u0000M»áwx2Òîe©÷ea òÜdåSd\u000eÁÊd\u0000M»áwx2Áîd©Öei åÜwÉSm\u000eðÊlã.X\u001bÑ¥\r\u0016J\u000fÃ?\u0000t°\u0006í)\rf¢¢\u0007\u001fª[\u000eÌ\u000f\u0000M»áwx2Áîd©áep ôÜeòSP\u000eáÊráAmüå¸tså/rêó¦Iaí\u001dpØì\u0000M»åwd2éîa©ôei ïÜnÓSe\u000eòÊvéAcüå¸Isí/pêìÐékE§Üâe>ÀyEµÔðP\fÁGV\u0000M»áwx2Áîd> I\u0015\f¬Ð\t«[\u0002\u001eâ\u0000©m\u0019\u0000M»áwx2Áîd©Ìei óÜtåSn\u000eåÊr\u0000M»áwx2Áîd©Öei åÜwÁSd\u000eÌÊióAtüå¸nså/r\u0000M»áwx2Òîe©÷ea òÜd\u0000M»áwx2Òîe©÷ea òÜdåSd\u000eÁÊdÌAiüó¸tså/nêå¦r\u0000M»åwd2éîa©ôei ïÜnÁSd\u000eáÊpôAeüò¸Bsá/sêå\u0000A»ðwp2Ìîo©öei îÜMåSd\u000eéÊaôAiüï¸nsÁ/dêá¦paô\u001deØòUdîÌ\"MgÀ»HüÝ0@uÆGÂè\u0006M[ÈYÐÝ\u0014L©Ûí{&Æz\\¿ÝóL4Û\u0000M»áwx2Áîd©Öei åÜwÁSd\u000eáÊpôAeüòÚða\\­Åèt4ÓsI¿ØúO\u0006ÎMIÔÔI\u0010Ô_\\Ñ&|bÙ©\\õÍ0I|Ø»O&0ü\u0013¹¹e\u000e\"î\n«W\u000f\u001cØ\u000fªA\u000f\u000eÊ\u001bw3\u000eø\u0000M»áwx2Óîi©çen áÜlÐSr\u000eïÊvéAdüå¸r6:A\u000f\u0004¶Ø\u0013S\u0007\u0016ê\u0012¡e'8ü\u0005³w\u001aÊ\u0003E\u0019\u0005ÜeÄÉ\bPMéLÖÉ\u001aX_Ü£MèÚ,zqÍµ[úØ>GÆÇ[\fÍPxÉÙZ\u001eÉbE§Íë\\0ÍtZ¹Û\u0000M»áwx2Áîd©áep ôÜeòSS\u000eéÊgîAaüì¸Csï/lêì¦eaã\u001dtØéoOî\u000bPÆár=áùm´åpt+åçr¢óÝ<qðèµQiô.qâà§d[õ\u0010bÔÙ~Mù\u0002dÆù{q?üôy¨êmq!äæyÿ_~\u0013ÀÈqâAq\u0005ýºu~ä3u÷â¬c\u0000M»áwx2Áîd©áep ôÜeòSL\u000eéÊsôAeüî¸esò\u001bp ÜlE)üõY²ë~T;ØÇJüHY\u0015ÜÑMÉZXçÏ£qhÔ4NñÉ½XzÓ\u0006XÃÏ\u0000M»áwx2Éîn©ôee òÜsôSi\u000eôÊiáAlüÁ¸dsá/pêô¦eaò\u001dLØésOô\u000beÆîe=òèÑS}äÚN\u0006ùAkýÈn4øy»øæ]\"øm}©ì\u0014hPùnÇÐ\u0002uNïhõù0r|ù§n\u0000M»áwx2Óîi©çen áÜlÃSo\u000eìÊlåAcüô¸isï/nêÌ¦iaó\u001dtØånOå\u000brRnéÂ%[`æ¼QûÑ7LrÑUùîH\"Ègt»×üN0ÑuVúÂJ\u0006×[YÜÐ[\u0014Ù©KíÌ&uzÙ¿VóÙ4_HÝJL´÷\u0005;~9¢å\u0003)l\u001b·Û\u0007\u001fB\u0014É\u0016\r°\u0006ô?8c¦\u001bê-\u0012Q\u0007Ø§\u0003\u0010G\u0010Îq\u0003µø\u0007\u0000A»ðwp2Ìîo©öei îÜCïSm\u000eíÊuîAiüã¸asô/oêò¦Maå\u001dsØóaOç\u000beÍv>º¼ÿ<#¤d?¨¸í2\u0011°Z%¾Ã#\u0007H4¢1\"u°¾6â´'\u0018k¼¬!Ð½\u0000A»ðwp2Ìîo©öei îÜCïSm\u000eíÊuîAiüã¸asô/oêò§¶\u001c\u0007Ð;I\u000e\u0001Â\u0019{´0\u0018ô©\u001am\"\u0019æ[\u0014\u001fÔ\u0003M\u0005\u0001¤Æ\u0002º\u00043è\u0005¬a\u0015%\u0005\u0000A»ðwp2Ìîo©öei îÜCïSm\u000eíÊuîAiüã¸asô/oêò¦Paõ\u001dbØìiOó\u000bhÆår\u0000A»ðwp2Ìîo©öei îÜCïSm\u000eíÊuîAiüã¸asô/oêò¦Maå\u001dsØóaOç\u000biÆîg=Óùe´òpv+éçc¢å[à?,¿i\u0003µ ò9>¦{!Ì \b¢U\"ºÞ!\u001a¦§,ã®(;t ±=ý:!F»&Ï»\u00146/úKXË\u001dwÁÔMJÒ\u000fUóý¸N|×!WåÈªXnÉÓ^Þ\\U\u0000ïÅSÞNV2Þ÷_»ú`X$ÏéR­Í\u0012RÖÏB\u0000c»ïwm2®îa©ðep ìÜoöSi\u000eîÊ.áAdüö¸iså/wê®¦Aað\u001dpØÌoOö\u000biÆîF=õùl´ìps+ãçr¢å^e\u0019îÕTèLe\u0007íÃe~ä:Aõã±tlé(vãétZù¿3\u0004È\u0006°Q\u001f\u0016Ú\u0017c\u001b(¿ì\u001a\u0000M»áwx2Îîa©ôei öÜeÁSd\u000eÌÊióAtüå¸nså/rl6ÀúY¿ïc@$ÕèH­×QD\u001aàÞEíGN\bÀÌEqÄ5SòàILÕÀc\u001cÌ[YÄÒ[.Èel¡Éüd8Àw]³Á\u0000M»áwx2Îîa©ôei öÜeÁSd\u000eÖÊiåAw\u0000c»ïwm2®îa©ðep ìÜoöSi\u000eîÊ.íAeüä¸isá/têé¦oaî\u001d.ØîaOô\u000biÆöe=Áùd´óp.+Íça¢ø^N\u0019áÕtéLv\u0007åÃA~ä:Võé±el÷þÆEjóÌE\u0010êWâÞ}\"îiJ­ïð]4â{n¿ü\u0002IFâeÑï\u0014nXù\u0000A»ðwp2Ìîo©öei îÜNáSt\u000eéÊvåAAüäÚ¶a\u0007­è;4s\u0001¿ú\u0019\u0006¹M\u0016Ô\u001e\u0010_\u0012¶&\u0013b²©\u0001õ0\u0019|»;Ç\u0002\u0004N\u0012Ñ\u001c\u0012X\u0000A»ðwp2Ìîo©öei îÜNáSt\u000eéÊvåAAüä¸Sså/rêö¦iaã\u001de\u0000A»ðwp2Ìîo©öei îÜMåSd\u000eéÊaÖAiüå¸wV½í\f!d0¸ÿ\n3v\u0012ªÁ\u001d\u0005X\b±Ó\u0019\u0017ª\u0015î%*y¼\u0019ð\u0000A»ðwp2Ìîo©öei îÜNáSt\u000eéÊvåAAüä¸Isí/pêìnÔÕG\u0019Ð\\QËÇM\u000bÌ:\u001eö¦³\u0019o(&äì¡\u001f]é\u0016\u001eÒ¦f}§Æ1\n O\u0015°Ô\u0017\u0018¸]=¡·ê?.s=·§ø <±:Å±\u000e&·º\f,À½\bY­\u001e\u001fÒ -k¬ &ä¹%}¨20ö«K(\u000fªÄ\"] \u0011ºÖ=ª¬o'#¬ø;\u0000s»åwt2Áîd©Äei óÜpìSa\u000eùÊLéAsüô¸esî/eêò\u0000g»åwt2Áîd©Öei åÜwÃSo\u000eîÊtòAoüì¸lså/rs\u0011È\u0004\u0002A·\u0012Ú¿\u0016\u0012S¸¯\u0003ä \u0014}¹\u0004\u0000g»åwt2Óîi©úee}ëÆi\nøOXõÔ|\u0018éüG\u000fÎ0\u0012U\u0004Ü# \u0000g»åwt2Ãîr©åea ôÜiöSe\u000eÉÊd\u0000i»ówV2éîd©åeo ÁÜdÄÁ[³êöI*ÆmF¡ÍäZ\u0002¹\u0019u£0\u0004ì«\u000fg\"\u001eÞ\u001cQ\f\u0010È\u000eC«þ\u000eÃ,AàÐ¥eyÔ>Tòè·KKÒ\u0000MÄÊf]Ö\u0012KÖÅk@/ÇäE¸×}P1éöEÊOE\u0003ÃØAÖ0\u0002G\u0017\u0002Þ\u0003U\u0015\u0010ì1§c\u0000>¼ú\u001fµq\u0019Ì2C\u001f\u001fÚ\u0014Q-\u0011è¤\u0004¢;\u0015ö²\u0015\rÉ\u0006@\u0002\u00189õ\u001f°l\n+ç\u001e¢^\b\u0015Ñ,H\u001d\u0007¡Ã\u0002~:\u0004ñ­/h$\u0002ã\tZ\u0016\fÍ\u0019D¿\u0000\b¿{\b6ò\u001b©e\u001f\u0000g»åwt2Áîp©ðeL ïÜvéSn\u000eÃÊoíAmüõ¸nsé/cêá¦taï\u001drØÍeOó\u000bsÆág=åùD´ápt+á¬>*ò½·,k¼,-à¶¥=Yº\u0012\u000bÖ°\u001eO¯\u0000/Äy0=©ö6ª±o\u001c#°ä2²]*\u0011±Ê6¼C>\u0007«¸0|­6ðrAã\u0004YØöcSþ\u0016aêò¡Veó8Züö³~wùÊ^úEv\u0019ðÜrÂWe+þ\u00179õ\u0010°ªl\u0005+ç\r¢^\u0001\u0015¥Ñ\u0000¡H\u0012\u0007Ã\n~:(ñ­\u0017h$\u0001ã\u0001Z\u0000g»åwt2Îîa©ôei öÜeÁSd\u000eÉÊcïAnüÕ¸rsé".getBytes("ISO-8859-1")).asCharBuffer().get(cArr, 0, 2053);
        f788 = cArr;
    }

    public bi(String str) {
        super(str);
    }

    /* renamed from: ﭖ  reason: contains not printable characters */
    private static boolean m1033(AppLovinAd appLovinAd) {
        if (appLovinAd != null) {
            int i = f789 + 33;
            f786 = i % 128;
            if (i % 2 == 0) {
                int i2 = 67 / 0;
                if (m1040(appLovinAd) == AppLovinAdSize.BANNER) {
                    return true;
                }
            } else if (m1040(appLovinAd) == AppLovinAdSize.BANNER) {
                return true;
            }
            f786 = (f789 + 65) % 128;
            if (m1040(appLovinAd) == AppLovinAdSize.LEADER) {
                return true;
            }
            int i3 = f786 + 29;
            f789 = i3 % 128;
            if (i3 % 2 != 0) {
                m1040(appLovinAd);
                int i4 = AppLovinAdSize.SPAN;
                throw null;
            } else if (m1040(appLovinAd) == AppLovinAdSize.MREC) {
                return true;
            }
        }
        f786 = (f789 + 17) % 128;
        return false;
    }

    /* renamed from: ﭴ  reason: contains not printable characters */
    private static boolean m1034(AppLovinAd appLovinAd) {
        if (appLovinAd == null || !appLovinAd.getType().equals(AppLovinAdType.INCENTIVIZED)) {
            f789 = (f786 + 43) % 128;
            return false;
        }
        int i = f786 + 45;
        f789 = i % 128;
        return i % 2 == 0;
    }

    /* renamed from: ﮌ  reason: contains not printable characters */
    private static boolean m1035(AppLovinAd appLovinAd) {
        int i = f789 + 89;
        f786 = i % 128;
        int i2 = i % 2;
        boolean isVideoAd = appLovinAd.isVideoAd();
        if (i2 == 0) {
            int i3 = 79 / 0;
        }
        int i4 = f789 + 119;
        f786 = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 36 / 0;
        }
        return isVideoAd;
    }

    /* renamed from: ﮐ  reason: contains not printable characters */
    private static AppLovinAdType m1036(AppLovinAd appLovinAd) {
        int i = f786 + 37;
        f789 = i % 128;
        if (i % 2 == 0) {
            return appLovinAd.getType();
        }
        appLovinAd.getType();
        throw null;
    }

    /* renamed from: ﱟ  reason: contains not printable characters */
    private static String m1037(AppLovinAd appLovinAd) {
        f789 = (f786 + 55) % 128;
        String zoneId = appLovinAd.getZoneId();
        f789 = (f786 + 83) % 128;
        return zoneId;
    }

    /* renamed from: ﱡ  reason: contains not printable characters */
    private static long m1038(AppLovinAd appLovinAd) {
        int i = f786 + 1;
        f789 = i % 128;
        if (i % 2 == 0) {
            return appLovinAd.getAdIdNumber();
        }
        appLovinAd.getAdIdNumber();
        throw null;
    }

    /* renamed from: ﺙ  reason: contains not printable characters */
    public static /* synthetic */ boolean m1039(AppLovinAd appLovinAd) {
        int i = f789 + 63;
        f786 = i % 128;
        int i2 = i % 2;
        boolean r2 = m1034(appLovinAd);
        if (i2 == 0) {
            int i3 = 62 / 0;
        }
        return r2;
    }

    /* renamed from: ﻏ  reason: contains not printable characters */
    private static AppLovinAdSize m1040(AppLovinAd appLovinAd) {
        f786 = (f789 + 11) % 128;
        AppLovinAdSize size = appLovinAd.getSize();
        int i = f786 + 9;
        f789 = i % 128;
        if (i % 2 == 0) {
            return size;
        }
        throw null;
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    public static /* synthetic */ Uri m1041(AppLovinNativeAdImpl appLovinNativeAdImpl) {
        f789 = (f786 + 115) % 128;
        Uri r2 = m1049(appLovinNativeAdImpl);
        int i = f786 + 15;
        f789 = i % 128;
        if (i % 2 == 0) {
            return r2;
        }
        throw null;
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    public static /* synthetic */ AppLovinBroadcastManager m1050(Context context) {
        f789 = (f786 + 89) % 128;
        AppLovinBroadcastManager r2 = m1042(context);
        int i = f786 + 31;
        f789 = i % 128;
        if (i % 2 != 0) {
            int i2 = 43 / 0;
        }
        return r2;
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    public static /* synthetic */ String m1056(AppLovinAd appLovinAd) {
        int i = f786 + Sdk$SDKError.Reason.TPAT_ERROR_VALUE;
        f789 = i % 128;
        if (i % 2 == 0) {
            String r3 = m1037(appLovinAd);
            int i2 = f789 + 19;
            f786 = i2 % 128;
            if (i2 % 2 != 0) {
                return r3;
            }
            throw null;
        }
        m1037(appLovinAd);
        throw null;
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    public static /* synthetic */ long m1059(AppLovinAd appLovinAd) {
        int i = f786 + 45;
        f789 = i % 128;
        if (i % 2 == 0) {
            long r0 = m1038(appLovinAd);
            f789 = (f786 + 77) % 128;
            return r0;
        }
        m1038(appLovinAd);
        throw null;
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    public static /* synthetic */ Uri m1066(AppLovinNativeAdImpl appLovinNativeAdImpl) {
        int i = f789 + 91;
        f786 = i % 128;
        if (i % 2 != 0) {
            return m1060(appLovinNativeAdImpl);
        }
        m1060(appLovinNativeAdImpl);
        throw null;
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    public static /* synthetic */ String m1043(MaxAd maxAd) {
        int i = f789 + 71;
        f786 = i % 128;
        if (i % 2 != 0) {
            return m1070(maxAd);
        }
        m1070(maxAd);
        throw null;
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    public static /* synthetic */ AppLovinAdSize m1051(AppLovinAd appLovinAd) {
        f786 = (f789 + 5) % 128;
        AppLovinAdSize r2 = m1040(appLovinAd);
        int i = f789 + 83;
        f786 = i % 128;
        if (i % 2 != 0) {
            return r2;
        }
        throw null;
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    public static /* synthetic */ void m1057(AppLovinBroadcastManager appLovinBroadcastManager, AppLovinBroadcastManager.Receiver receiver) {
        int i = f786 + 115;
        f789 = i % 128;
        int i2 = i % 2;
        m1054(appLovinBroadcastManager, receiver);
        if (i2 == 0) {
            f786 = (f789 + 39) % 128;
            return;
        }
        throw null;
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    public static /* synthetic */ Bundle m1061(CommunicatorMessageImpl communicatorMessageImpl) {
        int i = f789 + 67;
        f786 = i % 128;
        if (i % 2 != 0) {
            return m1067(communicatorMessageImpl);
        }
        m1067(communicatorMessageImpl);
        throw null;
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    public static /* synthetic */ AppLovinAdType m1069(AppLovinAd appLovinAd) {
        int i = f786 + 83;
        f789 = i % 128;
        int i2 = i % 2;
        AppLovinAdType r2 = m1036(appLovinAd);
        if (i2 != 0) {
            int i3 = 60 / 0;
        }
        int i4 = f786 + 101;
        f789 = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 19 / 0;
        }
        return r2;
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    public static /* synthetic */ void m1045(AppLovinInterstitialAdDialog appLovinInterstitialAdDialog, AppLovinAdVideoPlaybackListener appLovinAdVideoPlaybackListener) {
        int i = f789 + 87;
        f786 = i % 128;
        int i2 = i % 2;
        m1053(appLovinInterstitialAdDialog, appLovinAdVideoPlaybackListener);
        if (i2 == 0) {
            throw null;
        }
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    public static /* synthetic */ void m1052(AdViewController adViewController, AppLovinAdDisplayListener appLovinAdDisplayListener) {
        f789 = (f786 + 83) % 128;
        m1044(adViewController, appLovinAdDisplayListener);
        int i = f789 + 77;
        f786 = i % 128;
        if (i % 2 == 0) {
            int i2 = 52 / 0;
        }
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    public static /* synthetic */ void m1058(AppLovinBroadcastManager appLovinBroadcastManager, AppLovinBroadcastManager.Receiver receiver, IntentFilter intentFilter) {
        int i = f789 + 69;
        f786 = i % 128;
        int i2 = i % 2;
        m1055(appLovinBroadcastManager, receiver, intentFilter);
        if (i2 == 0) {
            int i3 = 8 / 0;
        }
        int i4 = f786 + 83;
        f789 = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    public static /* synthetic */ AdViewController m1062(AppLovinAdView appLovinAdView) {
        int i = f789 + 43;
        f786 = i % 128;
        int i2 = i % 2;
        AdViewController r2 = m1068(appLovinAdView);
        if (i2 == 0) {
            int i3 = 5 / 0;
        }
        f789 = (f786 + 7) % 128;
        return r2;
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    public static /* synthetic */ void m1071(AppLovinInterstitialAdDialog appLovinInterstitialAdDialog, AppLovinAdClickListener appLovinAdClickListener) {
        int i = f789 + 63;
        f786 = i % 128;
        int i2 = i % 2;
        m1065(appLovinInterstitialAdDialog, appLovinAdClickListener);
        if (i2 == 0) {
            int i3 = 20 / 0;
        }
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    public static /* synthetic */ void m1046(AppLovinNativeAdImpl appLovinNativeAdImpl, AppLovinNativeAdEventListener appLovinNativeAdEventListener) {
        int i = f789 + 47;
        f786 = i % 128;
        int i2 = i % 2;
        m1072(appLovinNativeAdImpl, appLovinNativeAdEventListener);
        if (i2 == 0) {
            throw null;
        }
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    private static void m1065(AppLovinInterstitialAdDialog appLovinInterstitialAdDialog, AppLovinAdClickListener appLovinAdClickListener) {
        f789 = (f786 + 63) % 128;
        appLovinInterstitialAdDialog.setAdClickListener(appLovinAdClickListener);
        f789 = (f786 + 117) % 128;
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    public static /* synthetic */ boolean m1073(bi biVar, AppLovinAd appLovinAd) {
        int i = f789 + 81;
        f786 = i % 128;
        if (i % 2 != 0) {
            boolean r2 = m1033(appLovinAd);
            int i2 = f789 + 21;
            f786 = i2 % 128;
            if (i2 % 2 != 0) {
                return r2;
            }
            throw null;
        }
        m1033(appLovinAd);
        throw null;
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    public final Map<String, bg.b> m1074() {
        HashMap hashMap = new HashMap();
        hashMap.put(m1063(View.getDefaultSize(0, 0) + 18, 1663 - ExpandableListView.getPackedPositionType(0), (char) ((SystemClock.elapsedRealtime() > 0 ? 1 : (SystemClock.elapsedRealtime() == 0 ? 0 : -1)) + 32211)).intern(), new bg.b() {
            /* renamed from: ﾒ  reason: contains not printable characters */
            public final Object m1092(List<Object> list, ch chVar) {
                bi.m1071((AppLovinInterstitialAdDialog) list.get(0), (AppLovinAdClickListener) list.get(1));
                return null;
            }
        });
        hashMap.put(m1063(26 - KeyEvent.normalizeMetaState(0), 1681 - (ViewConfiguration.getMaximumFlingVelocity() >> 16), (char) (47049 - Color.green(0))).intern(), new bg.b() {
            /* renamed from: ﾒ  reason: contains not printable characters */
            public final Object m1079(List<Object> list, ch chVar) {
                bi.m1045((AppLovinInterstitialAdDialog) list.get(0), (AppLovinAdVideoPlaybackListener) list.get(1));
                return null;
            }
        });
        hashMap.put(m1063(20 - (ViewConfiguration.getFadingEdgeLength() >> 16), (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 1707, (char) (ViewConfiguration.getScrollDefaultDelay() >> 16)).intern(), new bg.b() {
            /* renamed from: ﾒ  reason: contains not printable characters */
            public final Object m1081(List<Object> list, ch chVar) {
                bi.m1052((AdViewController) list.get(0), (AppLovinAdDisplayListener) list.get(1));
                return null;
            }
        });
        hashMap.put(m1063((ViewConfiguration.getMaximumFlingVelocity() >> 16) + 19, 1728 - (SystemClock.uptimeMillis() > 0 ? 1 : (SystemClock.uptimeMillis() == 0 ? 0 : -1)), (char) (ViewConfiguration.getTouchSlop() >> 8)).intern(), new bg.b() {
            /* renamed from: ﾒ  reason: contains not printable characters */
            public final Object m1083(List<Object> list, ch chVar) {
                return bi.m1062((AppLovinAdView) list.get(0));
            }
        });
        hashMap.put(m1063((ViewConfiguration.getPressedStateDuration() >> 16) + 13, 1745 - TextUtils.indexOf("", '0', 0), (char) (Color.blue(0) + 29558)).intern(), new bg.b() {
            /* renamed from: ﾒ  reason: contains not printable characters */
            public final Object m1084(List<Object> list, ch chVar) {
                return Long.valueOf(bi.m1059((AppLovinAd) list.get(0)));
            }
        });
        hashMap.put(m1063(TextUtils.lastIndexOf("", '0', 0, 0) + 8, 1759 - TextUtils.getOffsetBefore("", 0), (char) (Color.rgb(0, 0, 0) + 16777216)).intern(), new bg.b() {
            /* renamed from: ﾒ  reason: contains not printable characters */
            public final Object m1085(List<Object> list, ch chVar) {
                return bi.m1051((AppLovinAd) list.get(0));
            }
        });
        hashMap.put(m1063(7 - (ViewConfiguration.getScrollBarFadeDuration() >> 16), (Process.myPid() >> 22) + 1766, (char) (32141 - (Process.getElapsedCpuTime() > 0 ? 1 : (Process.getElapsedCpuTime() == 0 ? 0 : -1)))).intern(), new bg.b() {
            /* renamed from: ﾒ  reason: contains not printable characters */
            public final Object m1088(List<Object> list, ch chVar) {
                return bi.m1069((AppLovinAd) list.get(0));
            }
        });
        hashMap.put(m1063((ViewConfiguration.getMaximumFlingVelocity() >> 16) + 9, View.getDefaultSize(0, 0) + 1773, (char) (KeyEvent.keyCodeFromString("") + 64746)).intern(), new bg.b() {
            /* renamed from: ﾒ  reason: contains not printable characters */
            public final Object m1086(List<Object> list, ch chVar) {
                return bi.m1056((AppLovinAd) list.get(0));
            }
        });
        hashMap.put(m1063(13 - (ViewConfiguration.getTapTimeout() >> 16), (ViewConfiguration.getLongPressTimeout() >> 16) + 1782, (char) (-1 - ExpandableListView.getPackedPositionChild(0))).intern(), new bg.b() {
            /* renamed from: ﾒ  reason: contains not printable characters */
            public final Object m1089(List<Object> list, ch chVar) {
                return bi.m1043((MaxAd) list.get(0));
            }
        });
        hashMap.put(m1063(TextUtils.indexOf("", "", 0, 0) + 9, 1795 - View.MeasureSpec.getSize(0), (char) (1 - (SystemClock.currentThreadTimeMillis() > -1 ? 1 : (SystemClock.currentThreadTimeMillis() == -1 ? 0 : -1)))).intern(), new bg.b() {
            /* renamed from: ﾒ  reason: contains not printable characters */
            public final Object m1077(List<Object> list, ch chVar) {
                return Boolean.valueOf(bi.m1048((AppLovinAd) list.get(0)));
            }
        });
        hashMap.put(m1063((ViewConfiguration.getDoubleTapTimeout() >> 16) + 8, (ViewConfiguration.getFadingEdgeLength() >> 16) + 1804, (char) (TextUtils.indexOf("", '0', 0) + 50345)).intern(), new bg.b() {
            /* renamed from: ﾒ  reason: contains not printable characters */
            public final Object m1091(List<Object> list, ch chVar) {
                return Boolean.valueOf(bi.m1073(bi.this, (AppLovinAd) list.get(0)));
            }
        });
        hashMap.put(m1063(Color.rgb(0, 0, 0) + 16777232, 1812 - TextUtils.getOffsetBefore("", 0), (char) ((AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 745)).intern(), new bg.b() {
            /* renamed from: ﾒ  reason: contains not printable characters */
            public final Object m1087(List<Object> list, ch chVar) {
                return Boolean.valueOf(bi.m1039((AppLovinAd) list.get(0)));
            }
        });
        hashMap.put(m1063(TextUtils.indexOf("", "") + 27, (ViewConfiguration.getScrollBarSize() >> 8) + 1828, (char) (ExpandableListView.getPackedPositionGroup(0) + 38820)).intern(), new bg.b() {
            /* renamed from: ﾒ  reason: contains not printable characters */
            public final Object m1090(List<Object> list, ch chVar) {
                return bi.m1050((Context) list.get(0));
            }
        });
        hashMap.put(m1063((ExpandableListView.getPackedPositionForGroup(0) > 0 ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0 ? 0 : -1)) + 33, 1855 - TextUtils.getOffsetAfter("", 0), (char) (TextUtils.indexOf("", '0') + 12401)).intern(), new bg.b() {
            /* renamed from: ﾒ  reason: contains not printable characters */
            public final Object m1096(List<Object> list, ch chVar) {
                bi.m1058((AppLovinBroadcastManager) list.get(0), (AppLovinBroadcastManager.Receiver) list.get(1), (IntentFilter) list.get(2));
                return null;
            }
        });
        hashMap.put(m1063(35 - (ViewConfiguration.getDoubleTapTimeout() >> 16), 1887 - TextUtils.indexOf("", '0'), (char) (TextUtils.lastIndexOf("", '0', 0, 0) + 33390)).intern(), new bg.b() {
            /* renamed from: ﾒ  reason: contains not printable characters */
            public final Object m1094(List<Object> list, ch chVar) {
                bi.m1057((AppLovinBroadcastManager) list.get(0), (AppLovinBroadcastManager.Receiver) list.get(1));
                return null;
            }
        });
        hashMap.put(m1063((ViewConfiguration.getScrollBarSize() >> 8) + 34, 1923 - (Process.myTid() >> 22), (char) Color.blue(0)).intern(), new bg.b() {
            /* renamed from: ﾒ  reason: contains not printable characters */
            public final Object m1078(List<Object> list, ch chVar) {
                return bi.m1061((CommunicatorMessageImpl) (AppLovinCommunicatorMessage) list.get(0));
            }
        });
        hashMap.put(m1063(((Process.getThreadPriority(0) + 20) >> 6) + 31, (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 1956, (char) ((ViewConfiguration.getZoomControlsTimeout() > 0 ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0 ? 0 : -1)) + 34270)).intern(), new bg.b() {
            /* renamed from: ﾒ  reason: contains not printable characters */
            public final Object m1093(List<Object> list, ch chVar) {
                bi.m1047(bi.this, (Context) list.get(0), (String) list.get(1), (String) list.get(2));
                return null;
            }
        });
        hashMap.put(m1063(MotionEvent.axisFromString("") + 24, (ExpandableListView.getPackedPositionForChild(0, 0) > 0 ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0 ? 0 : -1)) + 1989, (char) (TextUtils.lastIndexOf("", '0') + 13976)).intern(), new bg.b() {
            /* renamed from: ﾒ  reason: contains not printable characters */
            public final Object m1095(List<Object> list, ch chVar) {
                return bi.m1041((AppLovinNativeAdImpl) list.get(0));
            }
        });
        hashMap.put(m1063(23 - TextUtils.indexOf("", '0'), ExpandableListView.getPackedPositionGroup(0) + Sdk$SDKMetric.SDKMetricType.APP_TERM_DURING_AD_BEFORE_IMPRESSION_VALUE, (char) ((Process.getElapsedCpuTime() > 0 ? 1 : (Process.getElapsedCpuTime() == 0 ? 0 : -1)) + 33379)).intern(), new bg.b() {
            /* renamed from: ﾒ  reason: contains not printable characters */
            public final Object m1082(List<Object> list, ch chVar) {
                bi.m1046((AppLovinNativeAdImpl) list.get(0), (AppLovinNativeAdEventListener) list.get(1));
                return null;
            }
        });
        hashMap.put(m1063((ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 18, 2035 - Gravity.getAbsoluteGravity(0, 0), (char) View.combineMeasuredStates(0, 0)).intern(), new bg.b() {
            /* renamed from: ﾒ  reason: contains not printable characters */
            public final Object m1080(List<Object> list, ch chVar) {
                return bi.m1066((AppLovinNativeAdImpl) list.get(0));
            }
        });
        int i = f789 + 111;
        f786 = i % 128;
        if (i % 2 != 0) {
            return hashMap;
        }
        throw null;
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:103:0x0564, code lost:
        if (r0.equals(m1063(11 - (android.view.ViewConfiguration.getJumpTapTimeout() >> 16), android.view.ViewConfiguration.getKeyRepeatDelay() >> 16, (char) (14401 - (android.view.ViewConfiguration.getKeyRepeatDelay() >> 16))).intern()) != false) goto L_0x0c3f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:241:0x0c3f, code lost:
        switch(r2) {
            case 0: goto L_0x0d1c;
            case 1: goto L_0x0d19;
            case 2: goto L_0x0d16;
            case 3: goto L_0x0d16;
            case 4: goto L_0x0d13;
            case 5: goto L_0x0d10;
            case 6: goto L_0x0d0d;
            case 7: goto L_0x0d0a;
            case 8: goto L_0x0d07;
            case 9: goto L_0x0d04;
            case 10: goto L_0x0d01;
            case 11: goto L_0x0cfe;
            case 12: goto L_0x0cfb;
            case 13: goto L_0x0cf8;
            case 14: goto L_0x0cf5;
            case 15: goto L_0x0cf2;
            case 16: goto L_0x0cef;
            case 17: goto L_0x0cec;
            case 18: goto L_0x0ce9;
            case 19: goto L_0x0ce6;
            case 20: goto L_0x0ce3;
            case 21: goto L_0x0ce0;
            case 22: goto L_0x0cdd;
            case 23: goto L_0x0cda;
            case 24: goto L_0x0cd7;
            case 25: goto L_0x0cd4;
            case 26: goto L_0x0cd1;
            case 27: goto L_0x0cce;
            case 28: goto L_0x0ccb;
            case 29: goto L_0x0cc8;
            case 30: goto L_0x0cc5;
            case 31: goto L_0x0cc2;
            case 32: goto L_0x0cbf;
            case 33: goto L_0x0cbc;
            case 34: goto L_0x0cb9;
            case 35: goto L_0x0cb6;
            case 36: goto L_0x0cb3;
            case 37: goto L_0x0cb0;
            case 38: goto L_0x0cad;
            case 39: goto L_0x0caa;
            case 40: goto L_0x0ca7;
            case 41: goto L_0x0ca4;
            case 42: goto L_0x0ca1;
            case 43: goto L_0x0c9e;
            case 44: goto L_0x0c9b;
            case 45: goto L_0x0c98;
            case 46: goto L_0x0c95;
            case 47: goto L_0x0c92;
            case 48: goto L_0x0c8f;
            case 49: goto L_0x0c8c;
            case 50: goto L_0x0c89;
            case 51: goto L_0x0c86;
            case 52: goto L_0x0c83;
            case 53: goto L_0x0c80;
            case 54: goto L_0x0c7d;
            case 55: goto L_0x0c7a;
            case 56: goto L_0x0c77;
            case 57: goto L_0x0c74;
            case 58: goto L_0x0c71;
            case com.artifex.sonui.editor.R.styleable.AppCompatTheme_dialogCornerRadius :int: goto L_0x0c6e;
            case 60: goto L_0x0c6b;
            case com.artifex.sonui.editor.R.styleable.AppCompatTheme_dialogTheme :int: goto L_0x0c68;
            case 62: goto L_0x0c68;
            case com.artifex.sonui.editor.R.styleable.AppCompatTheme_dividerVertical :int: goto L_0x0c65;
            case 64: goto L_0x0c62;
            case com.artifex.sonui.editor.R.styleable.AppCompatTheme_dropdownListPreferredItemHeight :int: goto L_0x0c5f;
            case com.artifex.sonui.editor.R.styleable.AppCompatTheme_editTextBackground :int: goto L_0x0c5c;
            case com.artifex.sonui.editor.R.styleable.AppCompatTheme_editTextColor :int: goto L_0x0c59;
            case com.artifex.sonui.editor.R.styleable.AppCompatTheme_editTextStyle :int: goto L_0x0c59;
            case com.artifex.sonui.editor.R.styleable.AppCompatTheme_homeAsUpIndicator :int: goto L_0x0c56;
            case com.artifex.sonui.editor.R.styleable.AppCompatTheme_imageButtonStyle :int: goto L_0x0c53;
            case com.artifex.sonui.editor.R.styleable.AppCompatTheme_listChoiceBackgroundIndicator :int: goto L_0x0c50;
            case com.artifex.sonui.editor.R.styleable.AppCompatTheme_listDividerAlertDialog :int: goto L_0x0c4d;
            case com.artifex.sonui.editor.R.styleable.AppCompatTheme_listMenuViewStyle :int: goto L_0x0c4a;
            case com.artifex.sonui.editor.R.styleable.AppCompatTheme_listPopupWindowStyle :int: goto L_0x0c47;
            case com.artifex.sonui.editor.R.styleable.AppCompatTheme_listPreferredItemHeight :int: goto L_0x0c44;
            default: goto L_0x0c42;
        };
     */
    /* JADX WARNING: Code restructure failed: missing block: B:242:0x0c42, code lost:
        return null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:243:0x0c44, code lost:
        return com.applovin.impl.sdk.nativeAd.AppLovinNativeAdImpl.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:244:0x0c47, code lost:
        return com.applovin.impl.sdk.nativeAd.AppLovinVastMediaView.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:245:0x0c4a, code lost:
        return com.applovin.impl.sdk.nativeAd.AppLovinMediaView.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:246:0x0c4d, code lost:
        return com.applovin.impl.sdk.nativeAd.AppLovinNativeAdService.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:247:0x0c50, code lost:
        return com.applovin.impl.sdk.nativeAd.AppLovinNativeAdEventListener.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:248:0x0c53, code lost:
        return com.applovin.impl.sdk.nativeAd.AppLovinNativeAd.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:249:0x0c56, code lost:
        return com.applovin.mediation.nativeAds.MaxNativeAdViewBinder.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:250:0x0c59, code lost:
        return com.applovin.mediation.nativeAds.MaxNativeAdView.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:251:0x0c5c, code lost:
        return com.applovin.impl.mediation.nativeAds.MaxNativeAdImpl.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:252:0x0c5f, code lost:
        return com.applovin.mediation.nativeAds.MaxNativeAdLoader.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:253:0x0c62, code lost:
        return com.applovin.mediation.nativeAds.MaxNativeAdListener.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:254:0x0c65, code lost:
        return com.applovin.mediation.nativeAds.MaxNativeAd.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:255:0x0c68, code lost:
        return com.applovin.adview.AppLovinFullscreenThemedActivity.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:256:0x0c6b, code lost:
        return com.applovin.communicator.AppLovinCommunicatorEntity.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:257:0x0c6e, code lost:
        return com.applovin.communicator.AppLovinCommunicatorMessagingService.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:258:0x0c71, code lost:
        return com.applovin.communicator.AppLovinCommunicatorPublisher.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:259:0x0c74, code lost:
        return com.applovin.communicator.AppLovinCommunicatorSubscriber.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:260:0x0c77, code lost:
        return com.applovin.communicator.AppLovinCommunicator.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:261:0x0c7a, code lost:
        return com.applovin.impl.communicator.CommunicatorMessageImpl.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:262:0x0c7d, code lost:
        return com.applovin.communicator.AppLovinCommunicatorMessage.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:263:0x0c80, code lost:
        return com.applovin.impl.sdk.AppLovinBroadcastManager.Receiver.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:264:0x0c83, code lost:
        return com.applovin.impl.sdk.AppLovinBroadcastManager.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:265:0x0c86, code lost:
        return com.applovin.mediation.MaxError.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:266:0x0c89, code lost:
        return com.applovin.mediation.adapter.listeners.MaxSignalCollectionListener.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:267:0x0c8c, code lost:
        return com.applovin.mediation.adapter.listeners.MaxRewardedAdapterListener.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:268:0x0c8f, code lost:
        return com.applovin.mediation.adapter.listeners.MaxInterstitialAdapterListener.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:269:0x0c92, code lost:
        return com.applovin.mediation.adapter.listeners.MaxAdViewAdapterListener.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:270:0x0c95, code lost:
        return com.applovin.mediation.adapter.listeners.MaxAdapterListener.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:271:0x0c98, code lost:
        return com.applovin.mediation.adapter.parameters.MaxAdapterInitializationParameters.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:272:0x0c9b, code lost:
        return com.applovin.mediation.adapter.parameters.MaxAdapterSignalCollectionParameters.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:273:0x0c9e, code lost:
        return com.applovin.mediation.adapter.parameters.MaxAdapterResponseParameters.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:274:0x0ca1, code lost:
        return com.applovin.mediation.adapter.parameters.MaxAdapterParameters.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:275:0x0ca4, code lost:
        return com.applovin.mediation.adapter.MaxSignalProvider.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:276:0x0ca7, code lost:
        return com.applovin.mediation.adapter.MaxRewardedAdapter.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:277:0x0caa, code lost:
        return com.applovin.mediation.adapter.MaxInterstitialAdapter.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:278:0x0cad, code lost:
        return com.applovin.mediation.adapter.MaxAdViewAdapter.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:279:0x0cb0, code lost:
        return com.applovin.mediation.adapters.MediationAdapterRouter.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:280:0x0cb3, code lost:
        return com.applovin.mediation.adapters.AppLovinMediationAdapter.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:281:0x0cb6, code lost:
        return com.applovin.mediation.adapters.MediationAdapterBase.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:282:0x0cb9, code lost:
        return com.applovin.mediation.MaxRewardedAdListener.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:283:0x0cbc, code lost:
        return com.applovin.mediation.MaxReward.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:284:0x0cbf, code lost:
        return com.applovin.mediation.MaxAdViewAdListener.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:285:0x0cc2, code lost:
        return com.applovin.mediation.MaxAdListener.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:286:0x0cc5, code lost:
        return com.applovin.mediation.MaxAdFormat.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:287:0x0cc8, code lost:
        return com.applovin.mediation.MaxAd.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:288:0x0ccb, code lost:
        return com.applovin.mediation.adapter.MaxAdapter.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:289:0x0cce, code lost:
        return com.applovin.impl.mediation.MediationServiceImpl.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:290:0x0cd1, code lost:
        return com.applovin.impl.mediation.MaxAdapterParametersImpl.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:291:0x0cd4, code lost:
        return com.applovin.impl.mediation.ads.MaxFullscreenAdImpl.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:292:0x0cd7, code lost:
        return com.applovin.impl.mediation.ads.MaxAdViewImpl.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:293:0x0cda, code lost:
        return com.applovin.mediation.ads.MaxRewardedAd.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:294:0x0cdd, code lost:
        return com.applovin.mediation.ads.MaxInterstitialAd.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:295:0x0ce0, code lost:
        return com.applovin.mediation.ads.MaxAdView.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:296:0x0ce3, code lost:
        return com.applovin.impl.sdk.AppLovinAdBase.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:297:0x0ce6, code lost:
        return com.applovin.impl.adview.AdViewControllerImpl.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:298:0x0ce9, code lost:
        return com.applovin.impl.adview.AppLovinVideoView.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:299:0x0cec, code lost:
        return com.applovin.adview.AppLovinAdViewEventListener.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:300:0x0cef, code lost:
        return com.applovin.impl.sdk.AppLovinAdServiceImpl.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:301:0x0cf2, code lost:
        return com.applovin.sdk.AppLovinWebViewActivity.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:302:0x0cf5, code lost:
        return com.applovin.adview.AppLovinInterstitialAd.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:303:0x0cf8, code lost:
        return com.applovin.adview.AppLovinIncentivizedInterstitial.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:304:0x0cfb, code lost:
        return com.applovin.sdk.AppLovinAdType.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:305:0x0cfe, code lost:
        return com.applovin.sdk.AppLovinAdSize.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:306:0x0d01, code lost:
        return com.applovin.sdk.AppLovinAdVideoPlaybackListener.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:307:0x0d04, code lost:
        return com.applovin.sdk.AppLovinAdRewardListener.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:308:0x0d07, code lost:
        return com.applovin.sdk.AppLovinAdDisplayListener.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:309:0x0d0a, code lost:
        return com.applovin.sdk.AppLovinAdClickListener.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:310:0x0d0d, code lost:
        return com.applovin.adview.AppLovinInterstitialAdDialog.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:311:0x0d10, code lost:
        return com.applovin.adview.AppLovinInterstitialActivity.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:312:0x0d13, code lost:
        return com.applovin.adview.AdViewController.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:313:0x0d16, code lost:
        return com.applovin.adview.AppLovinAdView.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:314:0x0d19, code lost:
        return com.applovin.sdk.AppLovinAd.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:315:0x0d1c, code lost:
        return com.applovin.sdk.AppLovinSdk.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:37:0x01f9, code lost:
        if (r0.equals(m1063(14 - (android.view.ViewConfiguration.getMaximumDrawingCacheSize() >> 24), (android.view.ViewConfiguration.getJumpTapTimeout() >> 16) + 21, (char) android.graphics.Color.argb(0, 0, 0, 0)).intern()) != false) goto L_0x01fb;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:38:0x01fb, code lost:
        r2 = 2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:5:0x0051, code lost:
        r2 = 'I';
     */
    /* renamed from: ｋ  reason: contains not printable characters */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Class m1075(java.lang.String r21) {
        /*
            r20 = this;
            r0 = r21
            int r1 = r21.hashCode()
            r3 = 14
            r4 = 11
            r5 = 32
            r7 = 17
            r9 = 21
            r10 = 1
            r11 = 23
            r12 = 24
            r13 = -1
            r15 = 22
            r16 = 8
            r6 = 0
            r8 = 48
            r17 = 0
            r19 = 16
            java.lang.String r14 = ""
            r2 = 0
            switch(r1) {
                case -2080431557: goto L_0x0c1c;
                case -2043340463: goto L_0x0bf3;
                case -2004957298: goto L_0x0bcc;
                case -1881559119: goto L_0x0ba5;
                case -1833485839: goto L_0x0b80;
                case -1467734148: goto L_0x0b55;
                case -1450375470: goto L_0x0b25;
                case -1375681914: goto L_0x0afe;
                case -1352001524: goto L_0x0ad9;
                case -1287385676: goto L_0x0aa0;
                case -1229948432: goto L_0x0a74;
                case -1201363365: goto L_0x0a43;
                case -1179967667: goto L_0x0a1a;
                case -1153520596: goto L_0x09f5;
                case -1109694355: goto L_0x09d1;
                case -1073613085: goto L_0x09aa;
                case -1046364472: goto L_0x0983;
                case -998829219: goto L_0x095e;
                case -922738309: goto L_0x0937;
                case -859912744: goto L_0x0914;
                case -812800838: goto L_0x08f3;
                case -781635730: goto L_0x08cd;
                case -702340466: goto L_0x089a;
                case -558305015: goto L_0x0872;
                case -529676547: goto L_0x0845;
                case -515103971: goto L_0x0821;
                case -499617006: goto L_0x07fb;
                case -490511554: goto L_0x07d0;
                case -490128445: goto L_0x07aa;
                case -388222861: goto L_0x0783;
                case -313801005: goto L_0x075e;
                case -294317262: goto L_0x0727;
                case -292897006: goto L_0x06fc;
                case -265039036: goto L_0x06d8;
                case -155576673: goto L_0x06b2;
                case -62837376: goto L_0x068c;
                case 9498927: goto L_0x0664;
                case 74118279: goto L_0x0639;
                case 113294717: goto L_0x060e;
                case 113748919: goto L_0x05e8;
                case 148784004: goto L_0x05c2;
                case 404925231: goto L_0x0599;
                case 448683812: goto L_0x0568;
                case 572995203: goto L_0x0542;
                case 605983675: goto L_0x0519;
                case 729244021: goto L_0x04f0;
                case 735058557: goto L_0x04ca;
                case 752486192: goto L_0x049f;
                case 794586549: goto L_0x0474;
                case 896010188: goto L_0x044a;
                case 983006005: goto L_0x041d;
                case 1003087195: goto L_0x03e5;
                case 1072916356: goto L_0x03b9;
                case 1152082353: goto L_0x038f;
                case 1234617814: goto L_0x0364;
                case 1265496546: goto L_0x0339;
                case 1278030609: goto L_0x0310;
                case 1318309173: goto L_0x02e8;
                case 1337781577: goto L_0x02c6;
                case 1342402498: goto L_0x029c;
                case 1342953158: goto L_0x0274;
                case 1383609003: goto L_0x024c;
                case 1384123355: goto L_0x0224;
                case 1384168212: goto L_0x01fe;
                case 1384212095: goto L_0x01db;
                case 1384605075: goto L_0x01b3;
                case 1450884094: goto L_0x018c;
                case 1620186974: goto L_0x0164;
                case 1724415069: goto L_0x013d;
                case 1753212735: goto L_0x0118;
                case 1880938499: goto L_0x00f2;
                case 1944524259: goto L_0x00c8;
                case 1991372702: goto L_0x00a1;
                case 2016893291: goto L_0x007a;
                case 2063749596: goto L_0x0055;
                case 2145283122: goto L_0x0029;
                default: goto L_0x0027;
            }
        L_0x0027:
            goto L_0x0c3e
        L_0x0029:
            int r1 = android.text.TextUtils.lastIndexOf(r14, r8, r2, r2)
            int r1 = 16 - r1
            int r3 = android.os.Process.myTid()
            int r3 = r3 >> r15
            int r3 = r3 + 1586
            int r2 = android.text.TextUtils.getOffsetBefore(r14, r2)
            char r2 = (char) r2
            java.lang.String r1 = m1063((int) r1, (int) r3, (char) r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0c3e
            int r0 = f789
            int r0 = r0 + 69
            int r0 = r0 % 128
            f786 = r0
        L_0x0051:
            r2 = 73
            goto L_0x0c3f
        L_0x0055:
            int r1 = android.os.Process.myPid()
            int r1 = r1 >> r15
            int r5 = r5 - r1
            int r1 = android.view.View.resolveSizeAndState(r2, r2, r2)
            int r1 = 1288 - r1
            int r2 = android.text.TextUtils.getOffsetAfter(r14, r2)
            int r2 = r2 + 12219
            char r2 = (char) r2
            java.lang.String r1 = m1063((int) r5, (int) r1, (char) r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0c3e
            r2 = 61
            goto L_0x0c3f
        L_0x007a:
            int r1 = android.view.MotionEvent.axisFromString(r14)
            int r1 = 9 - r1
            int r2 = android.graphics.Color.alpha(r2)
            int r2 = 563 - r2
            r3 = 53412(0xd0a4, float:7.4846E-41)
            int r4 = android.view.KeyEvent.keyCodeFromString(r14)
            int r4 = r4 + r3
            char r3 = (char) r4
            java.lang.String r1 = m1063((int) r1, (int) r2, (char) r3)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0c3e
            r2 = 28
            goto L_0x0c3f
        L_0x00a1:
            r1 = -16777189(0xffffffffff00001b, float:-1.7014173E38)
            int r2 = android.graphics.Color.rgb(r2, r2, r2)
            int r1 = r1 - r2
            int r2 = android.view.ViewConfiguration.getMaximumFlingVelocity()
            int r2 = r2 >> 16
            int r2 = 1006 - r2
            int r3 = android.text.TextUtils.indexOf(r14, r14)
            char r3 = (char) r3
            java.lang.String r1 = m1063((int) r1, (int) r2, (char) r3)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0c3e
            r2 = 50
            goto L_0x0c3f
        L_0x00c8:
            int r1 = android.view.ViewConfiguration.getEdgeSlop()
            int r1 = r1 >> 16
            int r1 = 16 - r1
            int r2 = android.view.ViewConfiguration.getWindowTouchSlop()
            int r2 = r2 >> 8
            int r2 = r2 + 717
            long r3 = android.os.Process.getElapsedCpuTime()
            int r3 = (r3 > r17 ? 1 : (r3 == r17 ? 0 : -1))
            int r10 = r10 - r3
            char r3 = (char) r10
            java.lang.String r1 = m1063((int) r1, (int) r2, (char) r3)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0c3e
            r2 = 38
            goto L_0x0c3f
        L_0x00f2:
            int r1 = android.view.ViewConfiguration.getKeyRepeatTimeout()
            int r1 = r1 >> 16
            int r12 = r12 - r1
            int r1 = android.widget.ExpandableListView.getPackedPositionChild(r17)
            int r1 = 1040 - r1
            int r2 = android.view.KeyEvent.getDeadChar(r2, r2)
            int r2 = r2 + 21944
            char r2 = (char) r2
            java.lang.String r1 = m1063((int) r12, (int) r1, (char) r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0c3e
            r2 = 52
            goto L_0x0c3f
        L_0x0118:
            int r1 = android.view.ViewConfiguration.getEdgeSlop()
            int r1 = r1 >> 16
            int r1 = 18 - r1
            int r3 = android.graphics.Color.green(r2)
            int r3 = 908 - r3
            int r2 = android.text.TextUtils.getCapsMode(r14, r2, r2)
            char r2 = (char) r2
            java.lang.String r1 = m1063((int) r1, (int) r3, (char) r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0c3e
            r2 = 46
            goto L_0x0c3f
        L_0x013d:
            int r1 = android.text.TextUtils.lastIndexOf(r14, r8)
            int r1 = r1 + 25
            int r3 = android.view.ViewConfiguration.getScrollBarFadeDuration()
            int r3 = r3 >> 16
            int r3 = r3 + 189
            float r2 = android.util.TypedValue.complexToFraction(r2, r6, r6)
            int r2 = (r2 > r6 ? 1 : (r2 == r6 ? 0 : -1))
            char r2 = (char) r2
            java.lang.String r1 = m1063((int) r1, (int) r3, (char) r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0c3e
            r2 = 9
            goto L_0x0c3f
        L_0x0164:
            int r1 = android.view.View.combineMeasuredStates(r2, r2)
            int r4 = r4 - r1
            long r1 = android.widget.ExpandableListView.getPackedPositionForGroup(r2)
            int r1 = (r1 > r17 ? 1 : (r1 == r17 ? 0 : -1))
            int r1 = 578 - r1
            int r2 = android.view.ViewConfiguration.getMinimumFlingVelocity()
            int r2 = r2 >> 16
            int r2 = 15981 - r2
            char r2 = (char) r2
            java.lang.String r1 = m1063((int) r4, (int) r1, (char) r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0c3e
            r2 = 30
            goto L_0x0c3f
        L_0x018c:
            int r1 = android.text.TextUtils.indexOf(r14, r8, r2, r2)
            int r1 = 10 - r1
            int r3 = android.text.TextUtils.getOffsetAfter(r14, r2)
            int r3 = 1372 - r3
            r4 = 49022(0xbf7e, float:6.8694E-41)
            int r2 = android.view.KeyEvent.getDeadChar(r2, r2)
            int r2 = r2 + r4
            char r2 = (char) r2
            java.lang.String r1 = m1063((int) r1, (int) r3, (char) r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0c3e
            r2 = 63
            goto L_0x0c3f
        L_0x01b3:
            r1 = -16777207(0xffffffffff000009, float:-1.7014137E38)
            int r3 = android.graphics.Color.rgb(r2, r2, r2)
            int r1 = r1 - r3
            int r2 = android.text.TextUtils.indexOf(r14, r8, r2)
            int r2 = 620 - r2
            float r3 = android.view.ViewConfiguration.getScrollFriction()
            int r3 = (r3 > r6 ? 1 : (r3 == r6 ? 0 : -1))
            int r3 = r3 + r13
            char r3 = (char) r3
            java.lang.String r1 = m1063((int) r1, (int) r2, (char) r3)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0c3e
            r2 = 33
            goto L_0x0c3f
        L_0x01db:
            int r1 = android.view.ViewConfiguration.getMaximumDrawingCacheSize()
            int r1 = r1 >> r12
            int r3 = r3 - r1
            int r1 = android.view.ViewConfiguration.getJumpTapTimeout()
            int r1 = r1 >> 16
            int r1 = r1 + r9
            int r2 = android.graphics.Color.argb(r2, r2, r2, r2)
            char r2 = (char) r2
            java.lang.String r1 = m1063((int) r3, (int) r1, (char) r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0c3e
        L_0x01fb:
            r2 = 2
            goto L_0x0c3f
        L_0x01fe:
            float r1 = android.media.AudioTrack.getMinVolume()
            int r1 = (r1 > r6 ? 1 : (r1 == r6 ? 0 : -1))
            int r3 = r3 - r1
            int r1 = android.view.ViewConfiguration.getMinimumFlingVelocity()
            int r1 = r1 >> 16
            int r1 = r1 + 258
            int r2 = android.graphics.Color.blue(r2)
            char r2 = (char) r2
            java.lang.String r1 = m1063((int) r3, (int) r1, (char) r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0c3e
            r2 = 12
            goto L_0x0c3f
        L_0x0224:
            long r1 = android.os.SystemClock.elapsedRealtime()
            int r1 = (r1 > r17 ? 1 : (r1 == r17 ? 0 : -1))
            int r1 = 15 - r1
            long r2 = android.os.SystemClock.elapsedRealtime()
            int r2 = (r2 > r17 ? 1 : (r2 == r17 ? 0 : -1))
            int r2 = r2 + 243
            int r3 = android.text.TextUtils.indexOf(r14, r8)
            int r3 = -1 - r3
            char r3 = (char) r3
            java.lang.String r1 = m1063((int) r1, (int) r2, (char) r3)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0c3e
            r2 = r4
            goto L_0x0c3f
        L_0x024c:
            float r1 = android.util.TypedValue.complexToFloat(r2)
            int r1 = (r1 > r6 ? 1 : (r1 == r6 ? 0 : -1))
            int r3 = r3 - r1
            int r1 = android.view.KeyEvent.normalizeMetaState(r2)
            int r1 = r1 + 434
            r4 = 40114(0x9cb2, float:5.6212E-41)
            int r2 = android.graphics.drawable.Drawable.resolveOpacity(r2, r2)
            int r2 = r2 + r4
            char r2 = (char) r2
            java.lang.String r1 = m1063((int) r3, (int) r1, (char) r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0c3e
            r2 = 20
            goto L_0x0c3f
        L_0x0274:
            int r1 = android.view.ViewConfiguration.getScrollBarFadeDuration()
            int r1 = r1 >> 16
            int r1 = r1 + r9
            int r2 = android.view.View.MeasureSpec.getMode(r2)
            int r2 = r2 + 1603
            int r3 = android.view.ViewConfiguration.getWindowTouchSlop()
            int r3 = r3 >> 8
            int r3 = 22268 - r3
            char r3 = (char) r3
            java.lang.String r1 = m1063((int) r1, (int) r2, (char) r3)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0c3e
            r2 = 74
            goto L_0x0c3f
        L_0x029c:
            int r1 = android.text.TextUtils.indexOf(r14, r14)
            int r1 = 23 - r1
            int r2 = android.text.TextUtils.lastIndexOf(r14, r8, r2)
            int r2 = 140 - r2
            int r3 = android.os.Process.myTid()
            int r3 = r3 >> r15
            char r3 = (char) r3
            java.lang.String r1 = m1063((int) r1, (int) r2, (char) r3)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0c3e
            int r0 = f786
            int r0 = r0 + r11
            int r0 = r0 % 128
            f789 = r0
            r2 = 7
            goto L_0x0c3f
        L_0x02c6:
            int r1 = android.text.TextUtils.indexOf(r14, r14, r2)
            int r1 = r1 + r7
            int r3 = android.widget.ExpandableListView.getPackedPositionGroup(r17)
            int r3 = 397 - r3
            int r2 = android.text.TextUtils.getCapsMode(r14, r2, r2)
            char r2 = (char) r2
            java.lang.String r1 = m1063((int) r1, (int) r3, (char) r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0c3e
            r2 = 18
            goto L_0x0c3f
        L_0x02e8:
            int r1 = android.view.View.MeasureSpec.getSize(r2)
            r3 = 13
            int r1 = r1 + r3
            int r2 = android.text.TextUtils.getOffsetBefore(r14, r2)
            int r2 = r2 + 474
            long r3 = android.os.SystemClock.currentThreadTimeMillis()
            r5 = -1
            int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            int r3 = r3 + r13
            char r3 = (char) r3
            java.lang.String r1 = m1063((int) r1, (int) r2, (char) r3)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0c3e
            r2 = r11
            goto L_0x0c3f
        L_0x0310:
            int r1 = android.os.Process.getThreadPriority(r2)
            r3 = 20
            int r1 = r1 + r3
            int r1 = r1 >> 6
            int r1 = r1 + r11
            long r3 = android.widget.ExpandableListView.getPackedPositionForGroup(r2)
            int r3 = (r3 > r17 ? 1 : (r3 == r17 ? 0 : -1))
            int r3 = r3 + 326
            int r2 = android.view.View.combineMeasuredStates(r2, r2)
            char r2 = (char) r2
            java.lang.String r1 = m1063((int) r1, (int) r3, (char) r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0c3e
            r2 = 15
            goto L_0x0c3f
        L_0x0339:
            int r1 = android.view.ViewConfiguration.getLongPressTimeout()
            int r1 = r1 >> 16
            int r1 = 19 - r1
            int r3 = android.view.ViewConfiguration.getLongPressTimeout()
            int r3 = r3 >> 16
            int r3 = 500 - r3
            r4 = 58211(0xe363, float:8.1571E-41)
            int r2 = android.text.TextUtils.getCapsMode(r14, r2, r2)
            int r4 = r4 - r2
            char r2 = (char) r4
            java.lang.String r1 = m1063((int) r1, (int) r3, (char) r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0c3e
            r2 = 25
            goto L_0x0c3f
        L_0x0364:
            int r1 = android.view.ViewConfiguration.getDoubleTapTimeout()
            int r1 = r1 >> 16
            int r1 = r1 + 28
            long r3 = android.os.Process.getElapsedCpuTime()
            int r3 = (r3 > r17 ? 1 : (r3 == r17 ? 0 : -1))
            int r3 = r3 + 809
            long r4 = android.widget.ExpandableListView.getPackedPositionForChild(r2, r2)
            int r2 = (r4 > r17 ? 1 : (r4 == r17 ? 0 : -1))
            int r2 = 32551 - r2
            char r2 = (char) r2
            java.lang.String r1 = m1063((int) r1, (int) r3, (char) r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0c3e
            r2 = 43
            goto L_0x0c3f
        L_0x038f:
            int r1 = android.view.ViewConfiguration.getTouchSlop()
            int r1 = r1 >> 8
            int r7 = r7 - r1
            int r1 = android.graphics.Color.red(r2)
            int r1 = 1402 - r1
            int r2 = android.view.ViewConfiguration.getMaximumFlingVelocity()
            int r2 = r2 >> 16
            r3 = 36129(0x8d21, float:5.0628E-41)
            int r2 = r2 + r3
            char r2 = (char) r2
            java.lang.String r1 = m1063((int) r7, (int) r1, (char) r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0c3e
            r2 = 65
            goto L_0x0c3f
        L_0x03b9:
            float r1 = android.graphics.PointF.length(r6, r6)
            int r1 = (r1 > r6 ? 1 : (r1 == r6 ? 0 : -1))
            r2 = 20
            int r14 = 20 - r1
            int r1 = android.view.ViewConfiguration.getKeyRepeatDelay()
            int r1 = r1 >> 16
            int r1 = r1 + 414
            int r2 = android.os.Process.myTid()
            int r2 = r2 >> r15
            int r2 = 13487 - r2
            char r2 = (char) r2
            java.lang.String r1 = m1063((int) r14, (int) r1, (char) r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0c3e
            r2 = 19
            goto L_0x0c3f
        L_0x03e5:
            int r1 = android.view.View.combineMeasuredStates(r2, r2)
            int r9 = r9 - r1
            int r1 = android.view.ViewConfiguration.getMaximumFlingVelocity()
            int r1 = r1 >> 16
            int r1 = 349 - r1
            r2 = 47502(0xb98e, float:6.6564E-41)
            char r3 = android.text.AndroidCharacter.getMirror(r8)
            int r3 = r3 + r2
            char r2 = (char) r3
            java.lang.String r1 = m1063((int) r9, (int) r1, (char) r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0c3e
            int r0 = f789
            int r0 = r0 + 15
            int r1 = r0 % 128
            f786 = r1
            r1 = 2
            int r0 = r0 % r1
            if (r0 != 0) goto L_0x0419
            r2 = 86
            goto L_0x0c3f
        L_0x0419:
            r2 = r19
            goto L_0x0c3f
        L_0x041d:
            int r1 = android.view.ViewConfiguration.getEdgeSlop()
            int r1 = r1 >> 16
            int r1 = r1 + 34
            int r2 = android.view.KeyEvent.getMaxKeyCode()
            int r2 = r2 >> 16
            int r2 = 874 - r2
            long r3 = android.view.ViewConfiguration.getZoomControlsTimeout()
            int r3 = (r3 > r17 ? 1 : (r3 == r17 ? 0 : -1))
            r4 = 34705(0x8791, float:4.8632E-41)
            int r4 = r4 - r3
            char r3 = (char) r4
            java.lang.String r1 = m1063((int) r1, (int) r2, (char) r3)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0c3e
            r2 = 45
            goto L_0x0c3f
        L_0x044a:
            long r3 = android.os.Process.getElapsedCpuTime()
            int r1 = (r3 > r17 ? 1 : (r3 == r17 ? 0 : -1))
            int r1 = r1 + 8
            float r3 = android.media.AudioTrack.getMinVolume()
            int r3 = (r3 > r6 ? 1 : (r3 == r6 ? 0 : -1))
            int r3 = r3 + 448
            r4 = 33585(0x8331, float:4.7063E-41)
            int r2 = android.view.View.MeasureSpec.getMode(r2)
            int r2 = r2 + r4
            char r2 = (char) r2
            java.lang.String r1 = m1063((int) r1, (int) r3, (char) r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0c3e
            r2 = r9
            goto L_0x0c3f
        L_0x0474:
            int r1 = android.view.ViewConfiguration.getMinimumFlingVelocity()
            int r1 = r1 >> 16
            r3 = 20
            int r14 = 20 - r1
            int r1 = android.graphics.drawable.Drawable.resolveOpacity(r2, r2)
            int r1 = 790 - r1
            int r2 = android.view.ViewConfiguration.getScrollBarFadeDuration()
            int r2 = r2 >> 16
            int r2 = r2 + 13943
            char r2 = (char) r2
            java.lang.String r1 = m1063((int) r14, (int) r1, (char) r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0c3e
            r2 = 42
            goto L_0x0c3f
        L_0x049f:
            int r1 = android.view.ViewConfiguration.getFadingEdgeLength()
            int r1 = r1 >> 16
            r3 = 29
            int r1 = r1 + r3
            int r3 = android.view.ViewConfiguration.getTouchSlop()
            int r3 = r3 >> 8
            int r3 = r3 + 1197
            int r2 = android.text.TextUtils.indexOf(r14, r8, r2, r2)
            int r2 = r2 + r10
            char r2 = (char) r2
            java.lang.String r1 = m1063((int) r1, (int) r3, (char) r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == r10) goto L_0x04c6
            goto L_0x0c3e
        L_0x04c6:
            r2 = 58
            goto L_0x0c3f
        L_0x04ca:
            int r1 = android.view.KeyEvent.keyCodeFromString(r14)
            r2 = 20
            int r1 = r1 + r2
            int r2 = android.view.ViewConfiguration.getScrollDefaultDelay()
            int r2 = r2 >> 16
            int r2 = 543 - r2
            int r3 = android.text.TextUtils.getTrimmedLength(r14)
            char r3 = (char) r3
            java.lang.String r1 = m1063((int) r1, (int) r2, (char) r3)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0c3e
            r2 = 27
            goto L_0x0c3f
        L_0x04f0:
            int r1 = android.text.TextUtils.getCapsMode(r14, r2, r2)
            int r1 = r1 + r12
            int r3 = android.view.KeyEvent.getMaxKeyCode()
            int r3 = r3 >> 16
            int r3 = 519 - r3
            int r2 = android.os.Process.getThreadPriority(r2)
            r4 = 20
            int r2 = r2 + r4
            int r2 = r2 >> 6
            char r2 = (char) r2
            java.lang.String r1 = m1063((int) r1, (int) r3, (char) r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0c3e
            r2 = 26
            goto L_0x0c3f
        L_0x0519:
            int r1 = android.view.ViewConfiguration.getKeyRepeatDelay()
            int r1 = r1 >> 16
            int r1 = 36 - r1
            int r2 = android.view.ViewConfiguration.getMaximumDrawingCacheSize()
            int r2 = r2 >> r12
            int r2 = r2 + 838
            long r3 = android.os.Process.getElapsedCpuTime()
            int r3 = (r3 > r17 ? 1 : (r3 == r17 ? 0 : -1))
            int r3 = r3 + r13
            char r3 = (char) r3
            java.lang.String r1 = m1063((int) r1, (int) r2, (char) r3)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0c3e
            r2 = 44
            goto L_0x0c3f
        L_0x0542:
            int r1 = android.view.ViewConfiguration.getJumpTapTimeout()
            int r1 = r1 >> 16
            int r4 = r4 - r1
            int r1 = android.view.ViewConfiguration.getKeyRepeatDelay()
            int r1 = r1 >> 16
            int r3 = android.view.ViewConfiguration.getKeyRepeatDelay()
            int r3 = r3 >> 16
            int r3 = 14401 - r3
            char r3 = (char) r3
            java.lang.String r1 = m1063((int) r4, (int) r1, (char) r3)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0c3e
            goto L_0x0c3f
        L_0x0568:
            int r1 = android.view.ViewConfiguration.getTouchSlop()
            int r1 = r1 >> 8
            int r1 = r1 + 8
            int r3 = android.view.ViewConfiguration.getScrollBarFadeDuration()
            int r3 = r3 >> 16
            int r3 = 1033 - r3
            int r2 = android.view.View.getDefaultSize(r2, r2)
            int r2 = r2 + 21027
            char r2 = (char) r2
            java.lang.String r1 = m1063((int) r1, (int) r3, (char) r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0c3e
            int r0 = f789
            int r0 = r0 + 109
            int r0 = r0 % 128
            f786 = r0
            r2 = 51
            goto L_0x0c3f
        L_0x0599:
            int r1 = android.view.KeyEvent.getMaxKeyCode()
            int r1 = r1 >> 16
            int r1 = 26 - r1
            int r3 = android.graphics.ImageFormat.getBitsPerPixel(r2)
            int r3 = r3 + 1263
            r4 = -16753713(0xffffffffff005bcf, float:-1.7061788E38)
            int r2 = android.graphics.Color.rgb(r2, r2, r2)
            int r4 = r4 - r2
            char r2 = (char) r4
            java.lang.String r1 = m1063((int) r1, (int) r3, (char) r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0c3e
            r2 = 60
            goto L_0x0c3f
        L_0x05c2:
            int r1 = android.view.ViewConfiguration.getMaximumFlingVelocity()
            int r1 = r1 >> 16
            int r11 = r11 - r1
            int r1 = android.view.Gravity.getAbsoluteGravity(r2, r2)
            int r1 = r1 + 1563
            int r2 = android.text.TextUtils.indexOf(r14, r8)
            int r2 = -1 - r2
            char r2 = (char) r2
            java.lang.String r1 = m1063((int) r11, (int) r1, (char) r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0c3e
            r2 = 72
            goto L_0x0c3f
        L_0x05e8:
            int r1 = android.view.ViewConfiguration.getMinimumFlingVelocity()
            int r1 = r1 >> 16
            int r1 = r1 + r12
            int r3 = android.text.TextUtils.indexOf(r14, r14)
            int r3 = 926 - r3
            int r2 = android.view.View.MeasureSpec.getMode(r2)
            int r2 = 6973 - r2
            char r2 = (char) r2
            java.lang.String r1 = m1063((int) r1, (int) r3, (char) r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0c3e
            r2 = 47
            goto L_0x0c3f
        L_0x060e:
            int r1 = android.graphics.Color.blue(r2)
            int r1 = 18 - r1
            int r2 = android.view.ViewConfiguration.getScrollBarFadeDuration()
            int r2 = r2 >> 16
            int r2 = r2 + 755
            float r3 = android.view.ViewConfiguration.getScrollFriction()
            int r3 = (r3 > r6 ? 1 : (r3 == r6 ? 0 : -1))
            r4 = 35692(0x8b6c, float:5.0015E-41)
            int r4 = r4 - r3
            char r3 = (char) r4
            java.lang.String r1 = m1063((int) r1, (int) r2, (char) r3)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0c3e
            r2 = 40
            goto L_0x0c3f
        L_0x0639:
            int r1 = android.text.TextUtils.indexOf(r14, r14)
            int r1 = 5 - r1
            int r3 = android.widget.ExpandableListView.getPackedPositionType(r17)
            int r3 = 573 - r3
            int r2 = android.graphics.Color.red(r2)
            char r2 = (char) r2
            java.lang.String r1 = m1063((int) r1, (int) r3, (char) r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0c3e
            int r0 = f786
            int r0 = r0 + 91
            int r0 = r0 % 128
            f789 = r0
            r2 = 29
            goto L_0x0c3f
        L_0x0664:
            int r1 = android.widget.ExpandableListView.getPackedPositionChild(r17)
            int r1 = 26 - r1
            long r3 = android.view.ViewConfiguration.getZoomControlsTimeout()
            int r3 = (r3 > r17 ? 1 : (r3 == r17 ? 0 : -1))
            int r3 = r3 + 369
            r4 = 35227(0x899b, float:4.9364E-41)
            int r2 = android.graphics.Color.red(r2)
            int r2 = r2 + r4
            char r2 = (char) r2
            java.lang.String r1 = m1063((int) r1, (int) r3, (char) r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0c3e
            r2 = r7
            goto L_0x0c3f
        L_0x068c:
            int r1 = android.text.TextUtils.indexOf(r14, r8)
            int r1 = r1 + r11
            int r2 = android.view.KeyEvent.getDeadChar(r2, r2)
            int r2 = 695 - r2
            int r3 = android.view.ViewConfiguration.getWindowTouchSlop()
            int r3 = r3 >> 8
            int r3 = r3 + 21801
            char r3 = (char) r3
            java.lang.String r1 = m1063((int) r1, (int) r2, (char) r3)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0c3e
            r2 = 37
            goto L_0x0c3f
        L_0x06b2:
            int r1 = android.graphics.drawable.Drawable.resolveOpacity(r2, r2)
            int r15 = r15 - r1
            int r1 = android.view.View.resolveSizeAndState(r2, r2, r2)
            int r1 = 733 - r1
            r2 = 55998(0xdabe, float:7.847E-41)
            int r3 = android.widget.ExpandableListView.getPackedPositionChild(r17)
            int r3 = r3 + r2
            char r2 = (char) r3
            java.lang.String r1 = m1063((int) r15, (int) r1, (char) r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0c3e
            r2 = 39
            goto L_0x0c3f
        L_0x06d8:
            int r1 = android.view.View.combineMeasuredStates(r2, r2)
            int r1 = 16 - r1
            int r2 = android.view.Gravity.getAbsoluteGravity(r2, r2)
            int r2 = r2 + 69
            int r3 = android.view.ViewConfiguration.getDoubleTapTimeout()
            int r3 = r3 >> 16
            char r3 = (char) r3
            java.lang.String r1 = m1063((int) r1, (int) r2, (char) r3)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0c3e
            r2 = 4
            goto L_0x0c3f
        L_0x06fc:
            int r1 = android.view.ViewConfiguration.getPressedStateDuration()
            int r1 = r1 >> 16
            int r11 = r11 - r1
            int r1 = android.view.ViewConfiguration.getWindowTouchSlop()
            int r1 = r1 >> 8
            int r1 = 1124 - r1
            int r2 = android.view.ViewConfiguration.getMaximumDrawingCacheSize()
            int r2 = r2 >> r12
            r3 = 52689(0xcdd1, float:7.3833E-41)
            int r3 = r3 - r2
            char r2 = (char) r3
            java.lang.String r1 = m1063((int) r11, (int) r1, (char) r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0c3e
            r2 = 55
            goto L_0x0c3f
        L_0x0727:
            long r3 = android.os.SystemClock.currentThreadTimeMillis()
            r5 = -1
            int r1 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            r3 = 29
            int r6 = 29 - r1
            int r1 = android.graphics.Color.alpha(r2)
            int r1 = r1 + 85
            int r2 = android.os.Process.myPid()
            int r2 = r2 >> r15
            char r2 = (char) r2
            java.lang.String r1 = m1063((int) r6, (int) r1, (char) r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0c3e
            int r0 = f789
            int r0 = r0 + 67
            int r1 = r0 % 128
            f786 = r1
            r1 = 2
            int r0 = r0 % r1
            if (r0 != 0) goto L_0x075b
            goto L_0x01fb
        L_0x075b:
            r2 = 5
            goto L_0x0c3f
        L_0x075e:
            int r1 = android.graphics.Color.red(r2)
            int r7 = r7 - r1
            long r3 = android.view.ViewConfiguration.getGlobalActionKeyTimeout()
            int r1 = (r3 > r17 ? 1 : (r3 == r17 ? 0 : -1))
            int r1 = r1 + 456
            long r2 = android.widget.ExpandableListView.getPackedPositionForGroup(r2)
            int r2 = (r2 > r17 ? 1 : (r2 == r17 ? 0 : -1))
            char r2 = (char) r2
            java.lang.String r1 = m1063((int) r7, (int) r1, (char) r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0c3e
            r2 = r15
            goto L_0x0c3f
        L_0x0783:
            long r3 = android.view.ViewConfiguration.getZoomControlsTimeout()
            int r1 = (r3 > r17 ? 1 : (r3 == r17 ? 0 : -1))
            r3 = 29
            int r1 = r1 + r3
            r3 = -16776266(0xffffffffff0003b6, float:-1.7016045E38)
            int r2 = android.graphics.Color.rgb(r2, r2, r2)
            int r3 = r3 - r2
            int r2 = android.text.TextUtils.getTrimmedLength(r14)
            char r2 = (char) r2
            java.lang.String r1 = m1063((int) r1, (int) r3, (char) r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0c3e
            r2 = r8
            goto L_0x0c3f
        L_0x07aa:
            char r1 = android.text.AndroidCharacter.getMirror(r8)
            int r1 = r1 + -33
            int r2 = android.text.TextUtils.indexOf(r14, r14, r2)
            int r2 = 1434 - r2
            long r3 = android.os.Process.getElapsedCpuTime()
            int r3 = (r3 > r17 ? 1 : (r3 == r17 ? 0 : -1))
            int r3 = r3 + r13
            char r3 = (char) r3
            java.lang.String r1 = m1063((int) r1, (int) r2, (char) r3)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0c3e
            r2 = 67
            goto L_0x0c3f
        L_0x07d0:
            char r1 = android.text.AndroidCharacter.getMirror(r8)
            int r1 = 63 - r1
            int r3 = android.view.KeyEvent.getMaxKeyCode()
            int r3 = r3 >> 16
            int r3 = 1419 - r3
            long r4 = android.widget.ExpandableListView.getPackedPositionForGroup(r2)
            int r2 = (r4 > r17 ? 1 : (r4 == r17 ? 0 : -1))
            r4 = 62125(0xf2ad, float:8.7056E-41)
            int r2 = r2 + r4
            char r2 = (char) r2
            java.lang.String r1 = m1063((int) r1, (int) r3, (char) r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0c3e
            r2 = 66
            goto L_0x0c3f
        L_0x07fb:
            int r1 = android.text.TextUtils.getTrimmedLength(r14)
            int r1 = r1 + r5
            int r3 = android.view.ViewConfiguration.getLongPressTimeout()
            int r3 = r3 >> 16
            int r3 = r3 + 1065
            int r2 = android.view.Gravity.getAbsoluteGravity(r2, r2)
            int r2 = r2 + 19701
            char r2 = (char) r2
            java.lang.String r1 = m1063((int) r1, (int) r3, (char) r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0c3e
            r2 = 53
            goto L_0x0c3f
        L_0x0821:
            int r1 = android.view.ViewConfiguration.getTapTimeout()
            int r1 = r1 >> 16
            int r7 = r7 - r1
            int r1 = android.graphics.Color.argb(r2, r2, r2, r2)
            int r1 = 773 - r1
            int r2 = android.text.TextUtils.indexOf(r14, r14, r2)
            char r2 = (char) r2
            java.lang.String r1 = m1063((int) r7, (int) r1, (char) r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0c3e
            r2 = 41
            goto L_0x0c3f
        L_0x0845:
            float r1 = android.util.TypedValue.complexToFloat(r2)
            int r1 = (r1 > r6 ? 1 : (r1 == r6 ? 0 : -1))
            r3 = 29
            int r6 = 29 - r1
            int r1 = android.view.ViewConfiguration.getScrollBarSize()
            int r1 = r1 >> 8
            int r1 = 1534 - r1
            r3 = 56056(0xdaf8, float:7.8551E-41)
            int r2 = android.text.TextUtils.lastIndexOf(r14, r8, r2, r2)
            int r2 = r2 + r3
            char r2 = (char) r2
            java.lang.String r1 = m1063((int) r6, (int) r1, (char) r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0c3e
            r2 = 71
            goto L_0x0c3f
        L_0x0872:
            int r1 = android.view.ViewConfiguration.getScrollBarFadeDuration()
            int r1 = r1 >> 16
            int r1 = r1 + r9
            long r3 = android.os.SystemClock.currentThreadTimeMillis()
            r5 = -1
            int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            int r3 = 631 - r3
            int r2 = android.view.View.resolveSizeAndState(r2, r2, r2)
            char r2 = (char) r2
            java.lang.String r1 = m1063((int) r1, (int) r3, (char) r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0c3e
            r2 = 34
            goto L_0x0c3f
        L_0x089a:
            int r1 = android.os.Process.myPid()
            int r1 = r1 >> r15
            int r8 = r8 - r1
            int r1 = android.widget.ExpandableListView.getPackedPositionType(r17)
            int r1 = r1 + 1449
            int r2 = android.text.TextUtils.getOffsetAfter(r14, r2)
            char r2 = (char) r2
            java.lang.String r1 = m1063((int) r8, (int) r1, (char) r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0c3e
            int r0 = f786
            int r0 = r0 + 109
            int r1 = r0 % 128
            f789 = r1
            r1 = 2
            int r0 = r0 % r1
            if (r0 == 0) goto L_0x08c9
            r2 = 85
            goto L_0x0c3f
        L_0x08c9:
            r2 = 68
            goto L_0x0c3f
        L_0x08cd:
            int r1 = android.text.TextUtils.getCapsMode(r14, r2, r2)
            int r1 = 28 - r1
            int r3 = android.view.ViewConfiguration.getJumpTapTimeout()
            int r3 = r3 >> 16
            int r3 = r3 + 113
            int r2 = android.text.TextUtils.lastIndexOf(r14, r8, r2)
            int r2 = 12344 - r2
            char r2 = (char) r2
            java.lang.String r1 = m1063((int) r1, (int) r3, (char) r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0c3e
            r2 = 6
            goto L_0x0c3f
        L_0x08f3:
            int r1 = android.view.View.getDefaultSize(r2, r2)
            int r1 = r1 + 10
            int r3 = android.text.TextUtils.getTrimmedLength(r14)
            int r4 = r4 - r3
            int r2 = android.graphics.Color.alpha(r2)
            char r2 = (char) r2
            java.lang.String r1 = m1063((int) r1, (int) r4, (char) r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0c3e
            r2 = r10
            goto L_0x0c3f
        L_0x0914:
            int r1 = android.view.View.MeasureSpec.getSize(r2)
            int r1 = r1 + 52
            int r2 = android.text.TextUtils.indexOf(r14, r8, r2, r2)
            int r2 = 1319 - r2
            int r3 = android.text.TextUtils.indexOf(r14, r14)
            char r3 = (char) r3
            java.lang.String r1 = m1063((int) r1, (int) r2, (char) r3)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0c3e
            r2 = 62
            goto L_0x0c3f
        L_0x0937:
            int r1 = android.os.Process.myPid()
            int r1 = r1 >> r15
            int r1 = r1 + 34
            long r2 = android.widget.ExpandableListView.getPackedPositionForChild(r2, r2)
            int r2 = (r2 > r17 ? 1 : (r2 == r17 ? 0 : -1))
            int r2 = r2 + 36
            int r3 = android.view.KeyEvent.getModifierMetaStateMask()
            byte r3 = (byte) r3
            int r3 = r3 + r10
            char r3 = (char) r3
            java.lang.String r1 = m1063((int) r1, (int) r2, (char) r3)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0c3e
            r2 = 3
            goto L_0x0c3f
        L_0x095e:
            int r1 = android.text.TextUtils.getOffsetAfter(r14, r2)
            int r1 = 36 - r1
            int r3 = android.view.KeyEvent.getMaxKeyCode()
            int r3 = r3 >> 16
            int r3 = r3 + 1226
            int r2 = android.graphics.Color.red(r2)
            char r2 = (char) r2
            java.lang.String r1 = m1063((int) r1, (int) r3, (char) r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0c3e
            r2 = 59
            goto L_0x0c3f
        L_0x0983:
            int r1 = android.view.Gravity.getAbsoluteGravity(r2, r2)
            r2 = 20
            int r1 = r1 + r2
            int r2 = android.view.ViewConfiguration.getMaximumFlingVelocity()
            int r2 = r2 >> 16
            int r2 = r2 + 651
            int r3 = android.os.Process.myPid()
            int r3 = r3 >> r15
            char r3 = (char) r3
            java.lang.String r1 = m1063((int) r1, (int) r2, (char) r3)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0c3e
            r2 = 35
            goto L_0x0c3f
        L_0x09aa:
            float r1 = android.util.TypedValue.complexToFloat(r2)
            int r1 = (r1 > r6 ? 1 : (r1 == r6 ? 0 : -1))
            int r1 = r1 + 19
            int r2 = android.text.TextUtils.getTrimmedLength(r14)
            int r2 = 602 - r2
            long r3 = android.view.ViewConfiguration.getZoomControlsTimeout()
            int r3 = (r3 > r17 ? 1 : (r3 == r17 ? 0 : -1))
            int r3 = r3 + r13
            char r3 = (char) r3
            java.lang.String r1 = m1063((int) r1, (int) r2, (char) r3)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0c3e
            r2 = r5
            goto L_0x0c3f
        L_0x09d1:
            int r1 = android.view.View.MeasureSpec.getMode(r2)
            int r5 = r5 - r1
            int r1 = android.graphics.Color.blue(r2)
            int r1 = r1 + 272
            int r2 = android.text.TextUtils.lastIndexOf(r14, r8, r2, r2)
            int r2 = -1 - r2
            char r2 = (char) r2
            java.lang.String r1 = m1063((int) r5, (int) r1, (char) r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0c3e
            r2 = 13
            goto L_0x0c3f
        L_0x09f5:
            int r1 = android.os.Process.getGidForName(r14)
            int r1 = 19 - r1
            float r3 = android.graphics.PointF.length(r6, r6)
            int r3 = (r3 > r6 ? 1 : (r3 == r6 ? 0 : -1))
            int r3 = 1147 - r3
            int r2 = android.view.View.combineMeasuredStates(r2, r2)
            char r2 = (char) r2
            java.lang.String r1 = m1063((int) r1, (int) r3, (char) r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0c3e
            r2 = 56
            goto L_0x0c3f
        L_0x0a1a:
            float r1 = android.graphics.PointF.length(r6, r6)
            int r1 = (r1 > r6 ? 1 : (r1 == r6 ? 0 : -1))
            int r9 = r9 - r1
            int r1 = android.graphics.Color.blue(r2)
            int r1 = 1497 - r1
            int r2 = android.view.ViewConfiguration.getMaximumDrawingCacheSize()
            int r2 = r2 >> r12
            r3 = 65163(0xfe8b, float:9.1313E-41)
            int r3 = r3 - r2
            char r2 = (char) r3
            java.lang.String r1 = m1063((int) r9, (int) r1, (char) r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0c3e
            r2 = 69
            goto L_0x0c3f
        L_0x0a43:
            int r1 = android.view.Gravity.getAbsoluteGravity(r2, r2)
            r3 = 13
            int r1 = 13 - r1
            long r2 = android.widget.ExpandableListView.getPackedPositionForGroup(r2)
            int r2 = (r2 > r17 ? 1 : (r2 == r17 ? 0 : -1))
            int r2 = 589 - r2
            int r3 = android.view.ViewConfiguration.getMaximumFlingVelocity()
            int r3 = r3 >> 16
            char r3 = (char) r3
            java.lang.String r1 = m1063((int) r1, (int) r2, (char) r3)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0c3e
            int r0 = f786
            int r0 = r0 + 73
            int r0 = r0 % 128
            f789 = r0
            r2 = 31
            goto L_0x0c3f
        L_0x0a74:
            int r1 = android.text.TextUtils.indexOf(r14, r14, r2, r2)
            int r1 = 31 - r1
            int r3 = android.os.Process.getThreadPriority(r2)
            r4 = 20
            int r3 = r3 + r4
            int r3 = r3 >> 6
            int r3 = r3 + 213
            int r2 = android.text.TextUtils.indexOf(r14, r8, r2, r2)
            int r2 = r2 + 28235
            char r2 = (char) r2
            java.lang.String r1 = m1063((int) r1, (int) r3, (char) r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == r10) goto L_0x0a9c
            goto L_0x0c3e
        L_0x0a9c:
            r2 = 10
            goto L_0x0c3f
        L_0x0aa0:
            int r1 = android.view.ViewConfiguration.getFadingEdgeLength()
            int r1 = r1 >> 16
            int r1 = r1 + 30
            int r3 = android.view.ViewConfiguration.getTouchSlop()
            int r3 = r3 >> 8
            int r3 = 1167 - r3
            r4 = 42999(0xa7f7, float:6.0254E-41)
            int r2 = android.view.KeyEvent.getDeadChar(r2, r2)
            int r4 = r4 - r2
            char r2 = (char) r4
            java.lang.String r1 = m1063((int) r1, (int) r3, (char) r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0c3e
            int r0 = f786
            int r0 = r0 + 107
            int r1 = r0 % 128
            f789 = r1
            r1 = 2
            int r0 = r0 % r1
            if (r0 == 0) goto L_0x0ad5
            goto L_0x0051
        L_0x0ad5:
            r2 = 57
            goto L_0x0c3f
        L_0x0ad9:
            int r1 = android.graphics.Color.blue(r2)
            r3 = 13
            int r1 = r1 + r3
            long r2 = android.widget.ExpandableListView.getPackedPositionForGroup(r2)
            int r2 = (r2 > r17 ? 1 : (r2 == r17 ? 0 : -1))
            int r2 = r2 + 487
            int r3 = android.view.KeyEvent.keyCodeFromString(r14)
            char r3 = (char) r3
            java.lang.String r1 = m1063((int) r1, (int) r2, (char) r3)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0c3e
            r2 = r12
            goto L_0x0c3f
        L_0x0afe:
            int r1 = android.text.TextUtils.lastIndexOf(r14, r8)
            int r1 = r1 + r11
            float r2 = android.graphics.PointF.length(r6, r6)
            int r2 = (r2 > r6 ? 1 : (r2 == r6 ? 0 : -1))
            int r2 = r2 + 304
            r4 = 41937(0xa3d1, float:5.8766E-41)
            char r5 = android.text.AndroidCharacter.getMirror(r8)
            int r5 = r5 + r4
            char r4 = (char) r5
            java.lang.String r1 = m1063((int) r1, (int) r2, (char) r4)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0c3e
            r2 = r3
            goto L_0x0c3f
        L_0x0b25:
            int r1 = android.os.Process.getGidForName(r14)
            r2 = 20
            int r1 = r1 + r2
            int r2 = android.view.ViewConfiguration.getFadingEdgeLength()
            int r2 = r2 >> 16
            int r2 = 1383 - r2
            int r3 = android.view.ViewConfiguration.getMinimumFlingVelocity()
            int r3 = r3 >> 16
            char r3 = (char) r3
            java.lang.String r1 = m1063((int) r1, (int) r2, (char) r3)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0c3e
            int r0 = f789
            int r0 = r0 + 55
            int r0 = r0 % 128
            f786 = r0
            r2 = 64
            goto L_0x0c3f
        L_0x0b55:
            int r1 = android.view.ViewConfiguration.getKeyRepeatTimeout()
            int r1 = r1 >> 16
            int r1 = 25 - r1
            int r2 = android.view.ViewConfiguration.getDoubleTapTimeout()
            int r2 = r2 >> 16
            int r2 = r2 + 164
            int r3 = android.view.ViewConfiguration.getJumpTapTimeout()
            int r3 = r3 >> 16
            int r3 = 9615 - r3
            char r3 = (char) r3
            java.lang.String r1 = m1063((int) r1, (int) r2, (char) r3)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0c3e
            r2 = r16
            goto L_0x0c3f
        L_0x0b80:
            int r1 = android.view.Gravity.getAbsoluteGravity(r2, r2)
            int r1 = r1 + 16
            int r3 = android.view.ViewConfiguration.getDoubleTapTimeout()
            int r3 = r3 >> 16
            int r3 = r3 + 1518
            int r2 = android.view.View.getDefaultSize(r2, r2)
            char r2 = (char) r2
            java.lang.String r1 = m1063((int) r1, (int) r3, (char) r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0c3e
            r2 = 70
            goto L_0x0c3f
        L_0x0ba5:
            int r1 = android.view.KeyEvent.getMaxKeyCode()
            int r1 = r1 >> 16
            r3 = 20
            int r14 = 20 - r1
            int r1 = android.view.View.combineMeasuredStates(r2, r2)
            int r1 = r1 + 1624
            int r2 = android.graphics.drawable.Drawable.resolveOpacity(r2, r2)
            char r2 = (char) r2
            java.lang.String r1 = m1063((int) r14, (int) r1, (char) r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0c3e
            r2 = 75
            goto L_0x0c3f
        L_0x0bcc:
            int r1 = android.view.ViewConfiguration.getScrollBarSize()
            int r1 = r1 >> 8
            int r1 = r1 + r12
            int r2 = android.view.ViewConfiguration.getScrollBarFadeDuration()
            int r2 = r2 >> 16
            int r2 = r2 + 671
            float r3 = android.media.AudioTrack.getMinVolume()
            int r3 = (r3 > r6 ? 1 : (r3 == r6 ? 0 : -1))
            char r3 = (char) r3
            java.lang.String r1 = m1063((int) r1, (int) r2, (char) r3)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0c3e
            r2 = 36
            goto L_0x0c3f
        L_0x0bf3:
            int r1 = android.os.Process.myTid()
            int r1 = r1 >> r15
            int r1 = 26 - r1
            int r2 = android.text.TextUtils.indexOf(r14, r8, r2, r2)
            int r2 = r2 + 981
            int r3 = android.view.ViewConfiguration.getScrollDefaultDelay()
            int r3 = r3 >> 16
            r4 = 59548(0xe89c, float:8.3445E-41)
            int r4 = r4 - r3
            char r3 = (char) r4
            java.lang.String r1 = m1063((int) r1, (int) r2, (char) r3)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0c3e
            r2 = 49
            goto L_0x0c3f
        L_0x0c1c:
            char r1 = android.text.AndroidCharacter.getMirror(r8)
            int r1 = 75 - r1
            int r3 = android.text.TextUtils.indexOf(r14, r8, r2, r2)
            int r3 = 1096 - r3
            int r2 = android.view.View.MeasureSpec.getMode(r2)
            char r2 = (char) r2
            java.lang.String r1 = m1063((int) r1, (int) r3, (char) r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0c3e
            r2 = 54
            goto L_0x0c3f
        L_0x0c3e:
            r2 = r13
        L_0x0c3f:
            switch(r2) {
                case 0: goto L_0x0d1c;
                case 1: goto L_0x0d19;
                case 2: goto L_0x0d16;
                case 3: goto L_0x0d16;
                case 4: goto L_0x0d13;
                case 5: goto L_0x0d10;
                case 6: goto L_0x0d0d;
                case 7: goto L_0x0d0a;
                case 8: goto L_0x0d07;
                case 9: goto L_0x0d04;
                case 10: goto L_0x0d01;
                case 11: goto L_0x0cfe;
                case 12: goto L_0x0cfb;
                case 13: goto L_0x0cf8;
                case 14: goto L_0x0cf5;
                case 15: goto L_0x0cf2;
                case 16: goto L_0x0cef;
                case 17: goto L_0x0cec;
                case 18: goto L_0x0ce9;
                case 19: goto L_0x0ce6;
                case 20: goto L_0x0ce3;
                case 21: goto L_0x0ce0;
                case 22: goto L_0x0cdd;
                case 23: goto L_0x0cda;
                case 24: goto L_0x0cd7;
                case 25: goto L_0x0cd4;
                case 26: goto L_0x0cd1;
                case 27: goto L_0x0cce;
                case 28: goto L_0x0ccb;
                case 29: goto L_0x0cc8;
                case 30: goto L_0x0cc5;
                case 31: goto L_0x0cc2;
                case 32: goto L_0x0cbf;
                case 33: goto L_0x0cbc;
                case 34: goto L_0x0cb9;
                case 35: goto L_0x0cb6;
                case 36: goto L_0x0cb3;
                case 37: goto L_0x0cb0;
                case 38: goto L_0x0cad;
                case 39: goto L_0x0caa;
                case 40: goto L_0x0ca7;
                case 41: goto L_0x0ca4;
                case 42: goto L_0x0ca1;
                case 43: goto L_0x0c9e;
                case 44: goto L_0x0c9b;
                case 45: goto L_0x0c98;
                case 46: goto L_0x0c95;
                case 47: goto L_0x0c92;
                case 48: goto L_0x0c8f;
                case 49: goto L_0x0c8c;
                case 50: goto L_0x0c89;
                case 51: goto L_0x0c86;
                case 52: goto L_0x0c83;
                case 53: goto L_0x0c80;
                case 54: goto L_0x0c7d;
                case 55: goto L_0x0c7a;
                case 56: goto L_0x0c77;
                case 57: goto L_0x0c74;
                case 58: goto L_0x0c71;
                case 59: goto L_0x0c6e;
                case 60: goto L_0x0c6b;
                case 61: goto L_0x0c68;
                case 62: goto L_0x0c68;
                case 63: goto L_0x0c65;
                case 64: goto L_0x0c62;
                case 65: goto L_0x0c5f;
                case 66: goto L_0x0c5c;
                case 67: goto L_0x0c59;
                case 68: goto L_0x0c59;
                case 69: goto L_0x0c56;
                case 70: goto L_0x0c53;
                case 71: goto L_0x0c50;
                case 72: goto L_0x0c4d;
                case 73: goto L_0x0c4a;
                case 74: goto L_0x0c47;
                case 75: goto L_0x0c44;
                default: goto L_0x0c42;
            }
        L_0x0c42:
            r0 = 0
            return r0
        L_0x0c44:
            java.lang.Class<com.applovin.impl.sdk.nativeAd.AppLovinNativeAdImpl> r0 = com.applovin.impl.sdk.nativeAd.AppLovinNativeAdImpl.class
            return r0
        L_0x0c47:
            java.lang.Class<com.applovin.impl.sdk.nativeAd.AppLovinVastMediaView> r0 = com.applovin.impl.sdk.nativeAd.AppLovinVastMediaView.class
            return r0
        L_0x0c4a:
            java.lang.Class<com.applovin.impl.sdk.nativeAd.AppLovinMediaView> r0 = com.applovin.impl.sdk.nativeAd.AppLovinMediaView.class
            return r0
        L_0x0c4d:
            java.lang.Class<com.applovin.impl.sdk.nativeAd.AppLovinNativeAdService> r0 = com.applovin.impl.sdk.nativeAd.AppLovinNativeAdService.class
            return r0
        L_0x0c50:
            java.lang.Class<com.applovin.impl.sdk.nativeAd.AppLovinNativeAdEventListener> r0 = com.applovin.impl.sdk.nativeAd.AppLovinNativeAdEventListener.class
            return r0
        L_0x0c53:
            java.lang.Class<com.applovin.impl.sdk.nativeAd.AppLovinNativeAd> r0 = com.applovin.impl.sdk.nativeAd.AppLovinNativeAd.class
            return r0
        L_0x0c56:
            java.lang.Class<com.applovin.mediation.nativeAds.MaxNativeAdViewBinder> r0 = com.applovin.mediation.nativeAds.MaxNativeAdViewBinder.class
            return r0
        L_0x0c59:
            java.lang.Class<com.applovin.mediation.nativeAds.MaxNativeAdView> r0 = com.applovin.mediation.nativeAds.MaxNativeAdView.class
            return r0
        L_0x0c5c:
            java.lang.Class<com.applovin.impl.mediation.nativeAds.MaxNativeAdImpl> r0 = com.applovin.impl.mediation.nativeAds.MaxNativeAdImpl.class
            return r0
        L_0x0c5f:
            java.lang.Class<com.applovin.mediation.nativeAds.MaxNativeAdLoader> r0 = com.applovin.mediation.nativeAds.MaxNativeAdLoader.class
            return r0
        L_0x0c62:
            java.lang.Class<com.applovin.mediation.nativeAds.MaxNativeAdListener> r0 = com.applovin.mediation.nativeAds.MaxNativeAdListener.class
            return r0
        L_0x0c65:
            java.lang.Class<com.applovin.mediation.nativeAds.MaxNativeAd> r0 = com.applovin.mediation.nativeAds.MaxNativeAd.class
            return r0
        L_0x0c68:
            java.lang.Class<com.applovin.adview.AppLovinFullscreenThemedActivity> r0 = com.applovin.adview.AppLovinFullscreenThemedActivity.class
            return r0
        L_0x0c6b:
            java.lang.Class<com.applovin.communicator.AppLovinCommunicatorEntity> r0 = com.applovin.communicator.AppLovinCommunicatorEntity.class
            return r0
        L_0x0c6e:
            java.lang.Class<com.applovin.communicator.AppLovinCommunicatorMessagingService> r0 = com.applovin.communicator.AppLovinCommunicatorMessagingService.class
            return r0
        L_0x0c71:
            java.lang.Class<com.applovin.communicator.AppLovinCommunicatorPublisher> r0 = com.applovin.communicator.AppLovinCommunicatorPublisher.class
            return r0
        L_0x0c74:
            java.lang.Class<com.applovin.communicator.AppLovinCommunicatorSubscriber> r0 = com.applovin.communicator.AppLovinCommunicatorSubscriber.class
            return r0
        L_0x0c77:
            java.lang.Class<com.applovin.communicator.AppLovinCommunicator> r0 = com.applovin.communicator.AppLovinCommunicator.class
            return r0
        L_0x0c7a:
            java.lang.Class<com.applovin.impl.communicator.CommunicatorMessageImpl> r0 = com.applovin.impl.communicator.CommunicatorMessageImpl.class
            return r0
        L_0x0c7d:
            java.lang.Class<com.applovin.communicator.AppLovinCommunicatorMessage> r0 = com.applovin.communicator.AppLovinCommunicatorMessage.class
            return r0
        L_0x0c80:
            java.lang.Class<com.applovin.impl.sdk.AppLovinBroadcastManager$Receiver> r0 = com.applovin.impl.sdk.AppLovinBroadcastManager.Receiver.class
            return r0
        L_0x0c83:
            java.lang.Class<com.applovin.impl.sdk.AppLovinBroadcastManager> r0 = com.applovin.impl.sdk.AppLovinBroadcastManager.class
            return r0
        L_0x0c86:
            java.lang.Class<com.applovin.mediation.MaxError> r0 = com.applovin.mediation.MaxError.class
            return r0
        L_0x0c89:
            java.lang.Class<com.applovin.mediation.adapter.listeners.MaxSignalCollectionListener> r0 = com.applovin.mediation.adapter.listeners.MaxSignalCollectionListener.class
            return r0
        L_0x0c8c:
            java.lang.Class<com.applovin.mediation.adapter.listeners.MaxRewardedAdapterListener> r0 = com.applovin.mediation.adapter.listeners.MaxRewardedAdapterListener.class
            return r0
        L_0x0c8f:
            java.lang.Class<com.applovin.mediation.adapter.listeners.MaxInterstitialAdapterListener> r0 = com.applovin.mediation.adapter.listeners.MaxInterstitialAdapterListener.class
            return r0
        L_0x0c92:
            java.lang.Class<com.applovin.mediation.adapter.listeners.MaxAdViewAdapterListener> r0 = com.applovin.mediation.adapter.listeners.MaxAdViewAdapterListener.class
            return r0
        L_0x0c95:
            java.lang.Class<com.applovin.mediation.adapter.listeners.MaxAdapterListener> r0 = com.applovin.mediation.adapter.listeners.MaxAdapterListener.class
            return r0
        L_0x0c98:
            java.lang.Class<com.applovin.mediation.adapter.parameters.MaxAdapterInitializationParameters> r0 = com.applovin.mediation.adapter.parameters.MaxAdapterInitializationParameters.class
            return r0
        L_0x0c9b:
            java.lang.Class<com.applovin.mediation.adapter.parameters.MaxAdapterSignalCollectionParameters> r0 = com.applovin.mediation.adapter.parameters.MaxAdapterSignalCollectionParameters.class
            return r0
        L_0x0c9e:
            java.lang.Class<com.applovin.mediation.adapter.parameters.MaxAdapterResponseParameters> r0 = com.applovin.mediation.adapter.parameters.MaxAdapterResponseParameters.class
            return r0
        L_0x0ca1:
            java.lang.Class<com.applovin.mediation.adapter.parameters.MaxAdapterParameters> r0 = com.applovin.mediation.adapter.parameters.MaxAdapterParameters.class
            return r0
        L_0x0ca4:
            java.lang.Class<com.applovin.mediation.adapter.MaxSignalProvider> r0 = com.applovin.mediation.adapter.MaxSignalProvider.class
            return r0
        L_0x0ca7:
            java.lang.Class<com.applovin.mediation.adapter.MaxRewardedAdapter> r0 = com.applovin.mediation.adapter.MaxRewardedAdapter.class
            return r0
        L_0x0caa:
            java.lang.Class<com.applovin.mediation.adapter.MaxInterstitialAdapter> r0 = com.applovin.mediation.adapter.MaxInterstitialAdapter.class
            return r0
        L_0x0cad:
            java.lang.Class<com.applovin.mediation.adapter.MaxAdViewAdapter> r0 = com.applovin.mediation.adapter.MaxAdViewAdapter.class
            return r0
        L_0x0cb0:
            java.lang.Class<com.applovin.mediation.adapters.MediationAdapterRouter> r0 = com.applovin.mediation.adapters.MediationAdapterRouter.class
            return r0
        L_0x0cb3:
            java.lang.Class<com.applovin.mediation.adapters.AppLovinMediationAdapter> r0 = com.applovin.mediation.adapters.AppLovinMediationAdapter.class
            return r0
        L_0x0cb6:
            java.lang.Class<com.applovin.mediation.adapters.MediationAdapterBase> r0 = com.applovin.mediation.adapters.MediationAdapterBase.class
            return r0
        L_0x0cb9:
            java.lang.Class<com.applovin.mediation.MaxRewardedAdListener> r0 = com.applovin.mediation.MaxRewardedAdListener.class
            return r0
        L_0x0cbc:
            java.lang.Class<com.applovin.mediation.MaxReward> r0 = com.applovin.mediation.MaxReward.class
            return r0
        L_0x0cbf:
            java.lang.Class<com.applovin.mediation.MaxAdViewAdListener> r0 = com.applovin.mediation.MaxAdViewAdListener.class
            return r0
        L_0x0cc2:
            java.lang.Class<com.applovin.mediation.MaxAdListener> r0 = com.applovin.mediation.MaxAdListener.class
            return r0
        L_0x0cc5:
            java.lang.Class<com.applovin.mediation.MaxAdFormat> r0 = com.applovin.mediation.MaxAdFormat.class
            return r0
        L_0x0cc8:
            java.lang.Class<com.applovin.mediation.MaxAd> r0 = com.applovin.mediation.MaxAd.class
            return r0
        L_0x0ccb:
            java.lang.Class<com.applovin.mediation.adapter.MaxAdapter> r0 = com.applovin.mediation.adapter.MaxAdapter.class
            return r0
        L_0x0cce:
            java.lang.Class<com.applovin.impl.mediation.MediationServiceImpl> r0 = com.applovin.impl.mediation.MediationServiceImpl.class
            return r0
        L_0x0cd1:
            java.lang.Class<com.applovin.impl.mediation.MaxAdapterParametersImpl> r0 = com.applovin.impl.mediation.MaxAdapterParametersImpl.class
            return r0
        L_0x0cd4:
            java.lang.Class<com.applovin.impl.mediation.ads.MaxFullscreenAdImpl> r0 = com.applovin.impl.mediation.ads.MaxFullscreenAdImpl.class
            return r0
        L_0x0cd7:
            java.lang.Class<com.applovin.impl.mediation.ads.MaxAdViewImpl> r0 = com.applovin.impl.mediation.ads.MaxAdViewImpl.class
            return r0
        L_0x0cda:
            java.lang.Class<com.applovin.mediation.ads.MaxRewardedAd> r0 = com.applovin.mediation.ads.MaxRewardedAd.class
            return r0
        L_0x0cdd:
            java.lang.Class<com.applovin.mediation.ads.MaxInterstitialAd> r0 = com.applovin.mediation.ads.MaxInterstitialAd.class
            return r0
        L_0x0ce0:
            java.lang.Class<com.applovin.mediation.ads.MaxAdView> r0 = com.applovin.mediation.ads.MaxAdView.class
            return r0
        L_0x0ce3:
            java.lang.Class<com.applovin.impl.sdk.AppLovinAdBase> r0 = com.applovin.impl.sdk.AppLovinAdBase.class
            return r0
        L_0x0ce6:
            java.lang.Class<com.applovin.impl.adview.AdViewControllerImpl> r0 = com.applovin.impl.adview.AdViewControllerImpl.class
            return r0
        L_0x0ce9:
            java.lang.Class<com.applovin.impl.adview.AppLovinVideoView> r0 = com.applovin.impl.adview.AppLovinVideoView.class
            return r0
        L_0x0cec:
            java.lang.Class<com.applovin.adview.AppLovinAdViewEventListener> r0 = com.applovin.adview.AppLovinAdViewEventListener.class
            return r0
        L_0x0cef:
            java.lang.Class<com.applovin.impl.sdk.AppLovinAdServiceImpl> r0 = com.applovin.impl.sdk.AppLovinAdServiceImpl.class
            return r0
        L_0x0cf2:
            java.lang.Class<com.applovin.sdk.AppLovinWebViewActivity> r0 = com.applovin.sdk.AppLovinWebViewActivity.class
            return r0
        L_0x0cf5:
            java.lang.Class<com.applovin.adview.AppLovinInterstitialAd> r0 = com.applovin.adview.AppLovinInterstitialAd.class
            return r0
        L_0x0cf8:
            java.lang.Class<com.applovin.adview.AppLovinIncentivizedInterstitial> r0 = com.applovin.adview.AppLovinIncentivizedInterstitial.class
            return r0
        L_0x0cfb:
            java.lang.Class<com.applovin.sdk.AppLovinAdType> r0 = com.applovin.sdk.AppLovinAdType.class
            return r0
        L_0x0cfe:
            java.lang.Class<com.applovin.sdk.AppLovinAdSize> r0 = com.applovin.sdk.AppLovinAdSize.class
            return r0
        L_0x0d01:
            java.lang.Class<com.applovin.sdk.AppLovinAdVideoPlaybackListener> r0 = com.applovin.sdk.AppLovinAdVideoPlaybackListener.class
            return r0
        L_0x0d04:
            java.lang.Class<com.applovin.sdk.AppLovinAdRewardListener> r0 = com.applovin.sdk.AppLovinAdRewardListener.class
            return r0
        L_0x0d07:
            java.lang.Class<com.applovin.sdk.AppLovinAdDisplayListener> r0 = com.applovin.sdk.AppLovinAdDisplayListener.class
            return r0
        L_0x0d0a:
            java.lang.Class<com.applovin.sdk.AppLovinAdClickListener> r0 = com.applovin.sdk.AppLovinAdClickListener.class
            return r0
        L_0x0d0d:
            java.lang.Class<com.applovin.adview.AppLovinInterstitialAdDialog> r0 = com.applovin.adview.AppLovinInterstitialAdDialog.class
            return r0
        L_0x0d10:
            java.lang.Class<com.applovin.adview.AppLovinInterstitialActivity> r0 = com.applovin.adview.AppLovinInterstitialActivity.class
            return r0
        L_0x0d13:
            java.lang.Class<com.applovin.adview.AdViewController> r0 = com.applovin.adview.AdViewController.class
            return r0
        L_0x0d16:
            java.lang.Class<com.applovin.adview.AppLovinAdView> r0 = com.applovin.adview.AppLovinAdView.class
            return r0
        L_0x0d19:
            java.lang.Class<com.applovin.sdk.AppLovinAd> r0 = com.applovin.sdk.AppLovinAd.class
            return r0
        L_0x0d1c:
            java.lang.Class<com.applovin.sdk.AppLovinSdk> r0 = com.applovin.sdk.AppLovinSdk.class
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.bi.m1075(java.lang.String):java.lang.Class");
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    public static /* synthetic */ void m1047(bi biVar, Context context, String str, String str2) {
        f789 = (f786 + 63) % 128;
        biVar.m1064(context, str, str2);
        f786 = (f789 + 49) % 128;
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    private void m1064(Context context, final String str, String str2) {
        AppLovinCommunicator.getInstance(context).subscribe((AppLovinCommunicatorSubscriber) new AppLovinCommunicatorSubscriber() {
            public final String getCommunicatorId() {
                return str;
            }

            public final void onMessageReceived(AppLovinCommunicatorMessage appLovinCommunicatorMessage) {
            }
        }, str2);
        int i = f786 + 67;
        f789 = i % 128;
        if (i % 2 != 0) {
            int i2 = 71 / 0;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:7:0x0069, code lost:
        return com.ironsource.adqualitysdk.sdk.i.hr.m3249().m3252().m3323(r1, m1063(android.graphics.ImageFormat.getBitsPerPixel(0) + 13, android.graphics.Color.red(0) + 1651, (char) (33218 - android.graphics.drawable.Drawable.resolveOpacity(0, 0))).intern());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:8:0x006a, code lost:
        return null;
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x0040 */
    /* renamed from: ﾒ  reason: contains not printable characters */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.String m1076() {
        /*
            r7 = this;
            java.lang.String r0 = ""
            java.lang.Class<com.applovin.sdk.AppLovinSdk> r1 = com.applovin.sdk.AppLovinSdk.class
            int r2 = f789
            int r2 = r2 + 79
            int r2 = r2 % 128
            f786 = r2
            r2 = 0
            r3 = 0
            int r4 = android.os.Process.myPid()     // Catch:{ Exception -> 0x0040 }
            int r4 = r4 >> 22
            int r4 = 7 - r4
            r5 = 48
            int r6 = android.text.TextUtils.lastIndexOf(r0, r5, r3, r3)     // Catch:{ Exception -> 0x0040 }
            int r6 = 1643 - r6
            int r0 = android.text.TextUtils.lastIndexOf(r0, r5, r3, r3)     // Catch:{ Exception -> 0x0040 }
            int r0 = r0 + 28291
            char r0 = (char) r0     // Catch:{ Exception -> 0x0040 }
            java.lang.String r0 = m1063((int) r4, (int) r6, (char) r0)     // Catch:{ Exception -> 0x0040 }
            java.lang.String r0 = r0.intern()     // Catch:{ Exception -> 0x0040 }
            java.lang.reflect.Field r0 = r1.getDeclaredField(r0)     // Catch:{ Exception -> 0x0040 }
            java.lang.Object r0 = r0.get(r2)     // Catch:{ Exception -> 0x0040 }
            java.lang.String r0 = (java.lang.String) r0     // Catch:{ Exception -> 0x0040 }
            int r1 = f789
            int r1 = r1 + 47
            int r1 = r1 % 128
            f786 = r1
            return r0
        L_0x0040:
            com.ironsource.adqualitysdk.sdk.i.hr r0 = com.ironsource.adqualitysdk.sdk.i.hr.m3249()     // Catch:{ Exception -> 0x006a }
            com.ironsource.adqualitysdk.sdk.i.hw r0 = r0.m3252()     // Catch:{ Exception -> 0x006a }
            int r4 = android.graphics.ImageFormat.getBitsPerPixel(r3)     // Catch:{ Exception -> 0x006a }
            int r4 = r4 + 13
            int r5 = android.graphics.Color.red(r3)     // Catch:{ Exception -> 0x006a }
            int r5 = r5 + 1651
            int r3 = android.graphics.drawable.Drawable.resolveOpacity(r3, r3)     // Catch:{ Exception -> 0x006a }
            r6 = 33218(0x81c2, float:4.6548E-41)
            int r6 = r6 - r3
            char r3 = (char) r6     // Catch:{ Exception -> 0x006a }
            java.lang.String r3 = m1063((int) r4, (int) r5, (char) r3)     // Catch:{ Exception -> 0x006a }
            java.lang.String r3 = r3.intern()     // Catch:{ Exception -> 0x006a }
            java.lang.String r0 = r0.m3323(r1, r3)     // Catch:{ Exception -> 0x006a }
            return r0
        L_0x006a:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.bi.m1076():java.lang.String");
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    public static /* synthetic */ boolean m1048(AppLovinAd appLovinAd) {
        f789 = (f786 + 69) % 128;
        boolean r2 = m1035(appLovinAd);
        int i = f786 + 3;
        f789 = i % 128;
        if (i % 2 != 0) {
            int i2 = 21 / 0;
        }
        return r2;
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    private static Uri m1060(AppLovinNativeAdImpl appLovinNativeAdImpl) {
        int i = f786 + 75;
        f789 = i % 128;
        if (i % 2 == 0) {
            Uri iconUri = appLovinNativeAdImpl.getIconUri();
            f786 = (f789 + 7) % 128;
            return iconUri;
        }
        appLovinNativeAdImpl.getIconUri();
        throw null;
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    private static void m1044(AdViewController adViewController, AppLovinAdDisplayListener appLovinAdDisplayListener) {
        f789 = (f786 + 49) % 128;
        adViewController.setAdDisplayListener(appLovinAdDisplayListener);
        int i = f789 + 53;
        f786 = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    private static String m1063(int i, int i2, char c) {
        String str;
        synchronized (a.f90) {
            try {
                char[] cArr = new char[i];
                a.f91 = 0;
                while (true) {
                    int i3 = a.f91;
                    if (i3 < i) {
                        cArr[i3] = (char) ((int) ((((long) f788[i2 + i3]) ^ (((long) i3) * f787)) ^ ((long) c)));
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

    /* renamed from: ﻐ  reason: contains not printable characters */
    private static AppLovinBroadcastManager m1042(Context context) {
        int i = f786 + 43;
        f789 = i % 128;
        if (i % 2 == 0) {
            AppLovinBroadcastManager instance = AppLovinBroadcastManager.getInstance(context);
            f789 = (f786 + Sdk$SDKError.Reason.INVALID_RI_ENDPOINT_VALUE) % 128;
            return instance;
        }
        AppLovinBroadcastManager.getInstance(context);
        throw null;
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    private static AdViewController m1068(AppLovinAdView appLovinAdView) {
        f786 = (f789 + 105) % 128;
        AdViewController adViewController = appLovinAdView.getAdViewController();
        f789 = (f786 + 85) % 128;
        return adViewController;
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    private static String m1070(MaxAd maxAd) {
        int i = f786 + 35;
        f789 = i % 128;
        if (i % 2 == 0) {
            return maxAd.getCreativeId();
        }
        maxAd.getCreativeId();
        throw null;
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    private static Bundle m1067(CommunicatorMessageImpl communicatorMessageImpl) {
        int i = f786 + 111;
        f789 = i % 128;
        if (i % 2 == 0) {
            return communicatorMessageImpl.getMessageData();
        }
        communicatorMessageImpl.getMessageData();
        throw null;
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    private static void m1072(AppLovinNativeAdImpl appLovinNativeAdImpl, AppLovinNativeAdEventListener appLovinNativeAdEventListener) {
        int i = f789 + 97;
        f786 = i % 128;
        int i2 = i % 2;
        appLovinNativeAdImpl.setEventListener(appLovinNativeAdEventListener);
        if (i2 != 0) {
            f786 = (f789 + 19) % 128;
            return;
        }
        throw null;
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    private static void m1053(AppLovinInterstitialAdDialog appLovinInterstitialAdDialog, AppLovinAdVideoPlaybackListener appLovinAdVideoPlaybackListener) {
        int i = f786 + 103;
        f789 = i % 128;
        int i2 = i % 2;
        appLovinInterstitialAdDialog.setAdVideoPlaybackListener(appLovinAdVideoPlaybackListener);
        if (i2 != 0) {
            int i3 = 11 / 0;
        }
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    private static void m1055(AppLovinBroadcastManager appLovinBroadcastManager, AppLovinBroadcastManager.Receiver receiver, IntentFilter intentFilter) {
        int i = f786 + 105;
        f789 = i % 128;
        if (i % 2 != 0) {
            throw new IncompatibleClassChangeError();
        }
        throw new IncompatibleClassChangeError();
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    private static void m1054(AppLovinBroadcastManager appLovinBroadcastManager, AppLovinBroadcastManager.Receiver receiver) {
        f786 = (f789 + Sdk$SDKError.Reason.INVALID_RI_ENDPOINT_VALUE) % 128;
        throw new IncompatibleClassChangeError();
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    private static Uri m1049(AppLovinNativeAdImpl appLovinNativeAdImpl) {
        int i = f789 + 57;
        f786 = i % 128;
        if (i % 2 != 0) {
            return appLovinNativeAdImpl.getMainImageUri();
        }
        appLovinNativeAdImpl.getMainImageUri();
        throw null;
    }
}
