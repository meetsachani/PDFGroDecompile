package com.ironsource.adqualitysdk.sdk.i;

import android.media.AudioTrack;
import android.os.SystemClock;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.ironsource.adqualitysdk.sdk.i.bg;
import com.ironsource.cs;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.IronSourceBannerLayout;
import com.ironsource.mediationsdk.ads.nativead.LevelPlayNativeAd;
import com.ironsource.mediationsdk.ads.nativead.LevelPlayNativeAdListener;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdData;
import com.ironsource.mediationsdk.impressionData.ImpressionData;
import com.ironsource.mediationsdk.impressionData.ImpressionDataListener;
import com.ironsource.mediationsdk.model.Placement;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

public final class bv extends bg {

    /* renamed from: ﻐ  reason: contains not printable characters */
    private static int f1074 = 0;

    /* renamed from: ﻛ  reason: contains not printable characters */
    private static int f1075 = 1;

    /* renamed from: ｋ  reason: contains not printable characters */
    private static long f1076 = 3792223598373692667L;

    /* renamed from: ﾇ  reason: contains not printable characters */
    private static char[] f1077;

    static {
        char[] cArr = new char[cs.a.h];
        ByteBuffer.wrap("\u0000AäÉ®x]B©'\f·ñ¯Ö¹»° ÚÈ\u0000PäÉ®x]B³'¬\u0000CäÉ®x]B±'½\f¡ñÖª»° ÖÌjÜOÄ4Ò\u0000cäÉ®ßx]B³'«\f¼ñ»Ö»»§ ÚjÆOÔ4À\u0019þÂãóÈù­æÿwç\\ïA\u0012&\u001c\u000b\u0006ðAÕ)º\n\u000e/i$N>3 \u0018+ý'âOÇy¬PZv@[R@v%n\nl8ÿÜ#ñ4\"«(@\"e z\u0002\u001f\u001a4\fÉ\u0019î\u00133j½xRjwp\ft!dÆn\u0000cäÉ®ßx]B³'«\f¼ñ»Ö»»§ ÚjÆOÔ4À\u0019þÂãóÈù­æÿwç\\ïA\u0012&\u001c\u000b\u0006ðAÕ#º\u000b\u0014>i$N\"38\u0018.ý6âTÇY¬_ovJ[P@v%l\n|ïdÔr\u0000OäÉ®¹x]B'»\f§ñ§Ö¿»­ ËÃ\u001e*úÝ×Ò°ÌfÜCÄ\\ú9â\u0012õïòÈò¥î¾ÝtQ*\u0007ÁàýºÖ°³¯¶i®B¦_[8U\u0015Oî\bËl¤\\L|wJPj-i\u0006Oãhü\u0000Ù\u0018²\f\u000eh\u0014E\u0014´ºPz}j\u001al'LÌ{édö\\H¸EEb[\u000fY\u0014\"1,Þ4û\u000f9­,J=W\u001a|\u0010$\u001eÀéíæ¢·ø\\èyðfÎ\u0003Ö(ÁÕÆòÆÚ§¡éN¥k¨\u0010²=²Ú½Çì¶Sxeh\u0002*/@Ô`ñxv»N IM^j^\u0017R<_Ù}Æ!ã+ µ6R&\u0015d\u0003\u0001\u001e.\u0007Ë\u0018ð\u0002\"ÌÆ-ë1\u0015±\u0007Z\f\u0002`*\u0005\u000e.?Ó1ô)F\u001b¢ÃÁèÆÕÐ>Ì\u001bè\u0004éaàJù·ÿÜýôæÃ,\tr_\u0000IäÉ®¿x]B¯'»\f¶ÈQ,\u0001f[°¬ï¯Ä¥9\u001e°s¨hÆ\u0000IäÉ®x]B´'·\f½ñÖ¨»° ÞöjÜOÃ4ß\u0019ÃþÏãùÈå^ìº\u0007\u001cð\u0018Í &\u0019\u0003#\u001c\u0010y\u0007Ó¿7H\u001aG}\u0003@Q«V_{ôkßa\"<\u0005qh}s\u0015V\u000f¹\n\tçYÊ\u001b-\u001903\u001be~\nA\u0005¤\u0016\u001eÆõóØÁ#Ö\u0006Á\u0000LäÉ®x·]B¼'¡\fñ¯Ö§»ª ÚÈjùOÙ4Ø\u0019ÒþÄãòÈò­à\u0000LäÉ®x·]B¼'¡\fñ Ö½»¡ ÍÉjÁOÙ4ß\u0019ÏþÀãðÈÛ­ûþwü\\æA\u0010&\u001c\u000b\u0006m\u0001Ó¤ÍÃÙþÍ\u0015ú0Ã/ñJìaÌæ»óÖèÍè\u0007\"Y°t´¥µÀÿµ\u001a±1¡,^KUfMK¸D×dòDée\u0004o#y^ouo}\u0006{ÔVÊ1Þ\fÊçýÂÄÝö¸ëËnáIô$ï?\u001aõÐ«·a|³W²2\r®è±Ã½ÞQ¹][oW\noØBÆ%Ò\u0018ÆóñÖÈÉú¬çÇzí]ø0ã+\u000eáÄ¿»uh¿C¾&\u0019ªü ×°ÊY­S~{@^_1W\u0014C\u000fsâuÅetÙ\u0007½'Ú\u0007ç\u0012\f\u0010P\u0012´ÀÞþÊÃÞ(é\rÐ\u0012âwÿ\\Ã¡ñãëóðÕ:ª\u001f\u0000NäÉ®x]£B¹'\f²ñ·Ö¦»± Ë\u0000LäÉ®x·]B¼'¡\fñ¯Ö½»­ ÉßjôOÔ4ç\u0019ÏþÒãèÈò­üèwúà\u0001\u0004Ó)ÍNÙsÍú½Ã¢ñÇììÓ\u0011æ6à[à@e¡¯Ô\u001cöø(Õ ²6/d5A'^$;\u000e\u0010\u0010í\u0010Ê\b§\u0016¼IivFSf(h\u0005p\u0000NäÉ®x]£B¹'\fºñ«Ö¾» ÐÖjÑOÕ4Ù\u0006\u0013âÏÏØ¨ÎÄ~Ó[ÙDë!Ì\nè÷àÐú½è¦¡lI¦2\u001føå£Î£«­¥\u0000NäÉ®x]£B¹'\f·ñ¯Ö¹»° ÚÈjüOÞ4ß\u0019ÃþÓãúÈö­ñè\u001a þôÓì´öôbìGÍX×=ò\u0016ÜëÔÌÆ¡ãº¿ p¾U¬.£\u0003©ä¬ù\u0000NäÉ®x]£B¹'\f½ñºÖ¬»¶ ÞÙjÁOÙ4Ä\u0019ÈþíãõÈä­æèwæ\\æA\flB¥ZÂ@ÿB\u0014Z1{.aKI`ebºt×nÌ\u0001é\u0003\u0006\u000e#\r§íC9n!\t;49ß!ú\u0000å\u001a7«\u001fV\fq\u000e\u001c+\u0007u\"jÍbèvf¾`Yp\u0000NäÉ®x]£B¹'\f¾ñ¯Öº»¬ óÓjÆOÄ4Î\u0019ÈþÄãî\u0000NäÉ®x]£B¹'\fºñ«Ö¾» ÖÔjÑOÕ4Ù\u0019ïþÏãèÈò­àëwé\\àA\u001b6nÒ°ÿ¿¥·N©\u0000LäÉ®x·]B¼'¡\fñªÖ»ª ÙÕÞf:´\u0017ªp¾Mª¦¤ùÒ»/\be~ð[â´Þþê×Çå î=Á\u0000cäÉ®ßx]B©'¡\fàñªÖç»© ÚÞjÜOÑ4ß\u0019ÏþÎãòÈ¹­ðìwæ\\íA\u001b&\u000b\u000bZð#Õ\u000fº\u0013\u00057i\u0006N=3-\u0018>ý\u0000â\\ÇV¬]Kv[[e@{%L\n|ïuÔ|\u0000LäÉ®x·]B¼'¡\fñ¯Ö§»ª ÚÈjôOÔ4ý\u0019ÏþÄãëÈÛ­ûþwü\\æA\u0010&\u001c\u000b\u0006\u0000IäÉ®¿x]B¯'»\f¶ñÖ­»· ùÕjÇOÝ4Ê\u0019Ò39×áúãä òKînØqÂ\u0014ê?ÆÂÓåÝ°éT1y3\u001e4#\"È>í\bò\u0012!¼\u001dA\u0014f\u0017\u000b\n\u0010g5e\u0000BäÉ®x]£B¹'\fºñ«Ö¾\u0000cäÉ®ßx]B©'¡\fàñªÖç»­ ÍÕjÛOÃ4Ä\u0019ÓþÓãÿÈò­óéwû\\­A\u001c&\u0018\u000b\u001að\u0001Õ\u000fº\u0017N\u0019i7N?3\"\u0018\"ý0â|Ç\\¬eGvL[S\u001a:þâÓà´çñbíGÛXÁ=ö\u0016ÂëÓÌÆ¡ðº®±p¹U­.½\u0003»ä«\u0000IäÉ®x]B´'¬\fºñ¯Ö¥» Û\u0000IäÉ®x]B´'¬\fºñ¯Ö¥» ÛójÛOÖ4Ä\u0000IäÉ®x]B´'¬\fºñ¯Ö¥» ÛöjÜOÃ4ß\u0019ÃþÏãùÈå\u0000IäÉ®x]B´'¬\fºñ¯Ö¥» ÛèjÐOÁ4Þ\u0019ÃþÒãè\u0000RäÉ®x]B¹'\f·\u0000RäÉ®x]B¹'\f·ñÖ§»¢ Ð\u0000RäÉ®x]B¹'\f·ñÖ »· ËßjÛOÕ4Ù\u0000RäÉ®x]B¹'\f·ñÖ¬»µ ÊßjÆOÄ±'Uõxë\u001fÿ\"ëÉÜìåó×Ê½ñ@ËgÖ\nÊ\u0011¦4¢Ûªþ²´¨¤O«Ry½\u001c\u0000LäÉ®x·]B¼'¡\fñ Ö½»¡ ÍÉjÁOÙ4ß\u0019ÏþÀãðÈÖ­öÁwá\\ðA\n&\u001c\u000b\u001að\nÕ\u0018\u0000LäÉ®x·]B¼'¡\fñ«Ö¾»¥ ÍÞjÐOÔ4ê\u0019Â\u0000LäÉ®x·]B¼'¡\fñ«Ö¾»¥ ÍÞjÐOÔ4ê\u0019ÂþíãõÈä­æèwæ\\æA\fÓ7D\u001aZ}N@Z«mTfô{ß[\"q\u0005dhs\u0017V\u0004mh¤tÃWþv\u0015p0w/NJCa@V»KÖ|Í(è!\u0007&\u0000gäÉ®³x]B¸'ª\fñ¯Ö°»« ÊÎjåOÜ4Ê\u0019ÅþÄãñÈò­üùwÆ\\âA\u0013&\u001c±7UÎxÒ\u001fè\"ÑÉÇìÀóèû½ð@÷gö\nú\u0011«4Ûþ±¨OR¢¾ÜZ\"w/\u0010\u0005-<Æ*ã-ü\u0005\u0016²\u001dO\u001ah\u001b\u0005\u0017\u001eF;fÔ|ñlZ§r@o]UvO\u0013A,UÉG\u0005Zá¶Ì³«¶²}ªXG\"\tôÓ¾¥þýoóJÜ1â\u001cúûèæøÍÖ¨ÉÑrÅYÅD3##gÚ7®+É\u0016ô$\u001f::\"%\u0002@\u0014k;\u0003±,Ü\u0004Çeâg\ry(wSg~}¢MF´k¨\f1£Ú¿ÿ¾à®½St\u0019".getBytes("ISO-8859-1")).asCharBuffer().get(cArr, 0, cs.a.h);
        f1077 = cArr;
    }

    public bv(String str) {
        super(str);
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    public static /* synthetic */ void m1679(ImpressionDataListener impressionDataListener) {
        f1075 = (f1074 + 75) % 128;
        m1693(impressionDataListener);
        f1075 = (f1074 + 27) % 128;
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    public static /* synthetic */ String m1680(AdData adData) {
        f1075 = (f1074 + 91) % 128;
        String r2 = m1687(adData);
        int i = f1075 + 77;
        f1074 = i % 128;
        if (i % 2 == 0) {
            return r2;
        }
        throw null;
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    public static /* synthetic */ String m1684(IronSourceBannerLayout ironSourceBannerLayout) {
        int i = f1074 + 115;
        f1075 = i % 128;
        if (i % 2 != 0) {
            return m1691(ironSourceBannerLayout);
        }
        m1691(ironSourceBannerLayout);
        throw null;
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    public static /* synthetic */ void m1690(ImpressionDataListener impressionDataListener) {
        f1074 = (f1075 + 45) % 128;
        m1686(impressionDataListener);
        f1075 = (f1074 + 119) % 128;
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    public static /* synthetic */ String m1692(Placement placement) {
        int i = f1075 + 75;
        f1074 = i % 128;
        int i2 = i % 2;
        String r2 = m1685(placement);
        if (i2 != 0) {
            int i3 = 90 / 0;
        }
        f1074 = (f1075 + 37) % 128;
        return r2;
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    public static /* synthetic */ JSONObject m1681(ImpressionData impressionData) {
        f1075 = (f1074 + 75) % 128;
        JSONObject r2 = m1688(impressionData);
        int i = f1074 + 3;
        f1075 = i % 128;
        if (i % 2 != 0) {
            return r2;
        }
        throw null;
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    private static JSONObject m1688(ImpressionData impressionData) {
        int i = f1075 + 105;
        f1074 = i % 128;
        if (i % 2 == 0) {
            JSONObject allData = impressionData.getAllData();
            int i2 = f1075 + 67;
            f1074 = i2 % 128;
            if (i2 % 2 == 0) {
                return allData;
            }
            throw null;
        }
        impressionData.getAllData();
        throw null;
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:123:0x064f, code lost:
        r2 = '4';
     */
    /* JADX WARNING: Code restructure failed: missing block: B:126:0x0674, code lost:
        if (r0.equals(m1683(android.graphics.ImageFormat.getBitsPerPixel(0) + 10, 14 - android.graphics.ImageFormat.getBitsPerPixel(0), (char) (android.widget.ExpandableListView.getPackedPositionChild(0) + 1)).intern()) != false) goto L_0x09d7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:134:0x06ea, code lost:
        if (r0.equals(m1683(9 - android.text.TextUtils.lastIndexOf("", '0', 0, 0), android.text.TextUtils.indexOf("", '0', 0) + 1184, (char) (android.util.TypedValue.complexToFloat(0) > 0.0f ? 1 : (android.util.TypedValue.complexToFloat(0) == 0.0f ? 0 : -1))).intern()) != false) goto L_0x064f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:190:0x09d7, code lost:
        switch(r2) {
            case 0: goto L_0x0a7b;
            case 1: goto L_0x0a78;
            case 2: goto L_0x0a75;
            case 3: goto L_0x0a75;
            case 4: goto L_0x0a72;
            case 5: goto L_0x0a72;
            case 6: goto L_0x0a6f;
            case 7: goto L_0x0a6f;
            case 8: goto L_0x0a6c;
            case 9: goto L_0x0a6c;
            case 10: goto L_0x0a69;
            case 11: goto L_0x0a66;
            case 12: goto L_0x0a63;
            case 13: goto L_0x0a60;
            case 14: goto L_0x0a5d;
            case 15: goto L_0x0a5a;
            case 16: goto L_0x0a5a;
            case 17: goto L_0x0a57;
            case 18: goto L_0x0a54;
            case 19: goto L_0x0a51;
            case 20: goto L_0x0a4e;
            case 21: goto L_0x0a4b;
            case 22: goto L_0x0a48;
            case 23: goto L_0x0a45;
            case 24: goto L_0x0a42;
            case 25: goto L_0x0a3f;
            case 26: goto L_0x0a3c;
            case 27: goto L_0x0a39;
            case 28: goto L_0x0a36;
            case 29: goto L_0x0a33;
            case 30: goto L_0x0a30;
            case 31: goto L_0x0a2d;
            case 32: goto L_0x0a2a;
            case 33: goto L_0x0a27;
            case 34: goto L_0x0a24;
            case 35: goto L_0x0a21;
            case 36: goto L_0x0a1e;
            case 37: goto L_0x0a1b;
            case 38: goto L_0x0a18;
            case 39: goto L_0x0a15;
            case 40: goto L_0x0a15;
            case 41: goto L_0x0a12;
            case 42: goto L_0x0a0f;
            case 43: goto L_0x0a0c;
            case 44: goto L_0x0a09;
            case 45: goto L_0x0a06;
            case 46: goto L_0x0a06;
            case 47: goto L_0x0a03;
            case 48: goto L_0x0a00;
            case 49: goto L_0x09fd;
            case 50: goto L_0x09fa;
            case 51: goto L_0x09f7;
            case 52: goto L_0x09f4;
            case 53: goto L_0x09f1;
            case 54: goto L_0x09ee;
            case 55: goto L_0x09eb;
            case 56: goto L_0x09e8;
            case 57: goto L_0x09e5;
            case 58: goto L_0x09e2;
            case com.artifex.sonui.editor.R.styleable.AppCompatTheme_dialogCornerRadius :int: goto L_0x09df;
            case 60: goto L_0x09dc;
            default: goto L_0x09da;
        };
     */
    /* JADX WARNING: Code restructure failed: missing block: B:191:0x09da, code lost:
        return null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:192:0x09dc, code lost:
        return com.unity3d.mediation.rewarded.LevelPlayReward.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:193:0x09df, code lost:
        return com.unity3d.mediation.rewarded.LevelPlayRewardedAdListener.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:194:0x09e2, code lost:
        return com.unity3d.mediation.rewarded.LevelPlayRewardedAd.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:195:0x09e5, code lost:
        return com.unity3d.mediation.interstitial.LevelPlayInterstitialAdListener.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:196:0x09e8, code lost:
        return com.unity3d.mediation.interstitial.LevelPlayInterstitialAd.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:197:0x09eb, code lost:
        return com.unity3d.ironsourceads.rewarded.RewardedAdRequest.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:198:0x09ee, code lost:
        return com.unity3d.ironsourceads.rewarded.RewardedAdListener.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:199:0x09f1, code lost:
        return com.unity3d.ironsourceads.rewarded.RewardedAdInfo.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:200:0x09f4, code lost:
        return com.unity3d.ironsourceads.rewarded.RewardedAd.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:201:0x09f7, code lost:
        return com.unity3d.ironsourceads.interstitial.InterstitialAdRequest.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:202:0x09fa, code lost:
        return com.unity3d.ironsourceads.interstitial.InterstitialAdListener.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:203:0x09fd, code lost:
        return com.unity3d.ironsourceads.interstitial.InterstitialAdInfo.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:204:0x0a00, code lost:
        return com.unity3d.ironsourceads.interstitial.InterstitialAd.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:205:0x0a03, code lost:
        return com.unity3d.ironsourceads.banner.BannerAdViewListener.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:206:0x0a06, code lost:
        return com.unity3d.ironsourceads.banner.BannerAdView.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:207:0x0a09, code lost:
        return com.unity3d.ironsourceads.banner.BannerAdRequest.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:208:0x0a0c, code lost:
        return com.unity3d.ironsourceads.banner.BannerAdInfo.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:209:0x0a0f, code lost:
        return com.unity3d.ironsourceads.IronSourceAds.AdFormat.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:210:0x0a12, code lost:
        return com.unity3d.mediation.banner.LevelPlayBannerAdViewListener.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:211:0x0a15, code lost:
        return com.unity3d.mediation.banner.LevelPlayBannerAdView.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:212:0x0a18, code lost:
        return com.unity3d.mediation.LevelPlayAdInfo.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:213:0x0a1b, code lost:
        return com.ironsource.mediationsdk.adunit.adapter.utility.AdData.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:214:0x0a1e, code lost:
        return com.ironsource.mediationsdk.ads.nativead.interfaces.NativeAdViewBinderInterface.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:215:0x0a21, code lost:
        return com.ironsource.mediationsdk.ads.nativead.interfaces.NativeAdSmashListener.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:216:0x0a24, code lost:
        return com.ironsource.mediationsdk.ads.nativead.interfaces.NativeAdLoadListener.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:217:0x0a27, code lost:
        return com.ironsource.mediationsdk.ads.nativead.interfaces.NativeAdInterface.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:218:0x0a2a, code lost:
        return com.ironsource.mediationsdk.ads.nativead.interfaces.NativeAdInteractionListener.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:219:0x0a2d, code lost:
        return com.ironsource.mediationsdk.ads.nativead.interfaces.NativeAdDataInterface.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:220:0x0a30, code lost:
        return com.ironsource.mediationsdk.ads.nativead.interfaces.NativeAdAdapterInterface.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:221:0x0a33, code lost:
        return com.ironsource.mediationsdk.ads.nativead.internal.InternalNativeAdListener.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:222:0x0a36, code lost:
        return com.ironsource.mediationsdk.ads.nativead.internal.NativeAdViewHolder.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:223:0x0a39, code lost:
        return com.ironsource.mediationsdk.ads.nativead.AdapterNativeAdData.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:224:0x0a3c, code lost:
        return com.ironsource.mediationsdk.ads.nativead.LevelPlayMediaView.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:225:0x0a3f, code lost:
        return com.ironsource.mediationsdk.ads.nativead.LevelPlayNativeAdListener.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:226:0x0a42, code lost:
        return com.ironsource.mediationsdk.ads.nativead.NativeAdLayout.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:227:0x0a45, code lost:
        return com.ironsource.mediationsdk.ads.nativead.LevelPlayNativeAd.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:228:0x0a48, code lost:
        return com.ironsource.mediationsdk.adunit.adapter.utility.AdInfo.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:229:0x0a4b, code lost:
        return com.ironsource.mediationsdk.sdk.LevelPlayRewardedVideoManualListener.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:230:0x0a4e, code lost:
        return com.ironsource.mediationsdk.sdk.LevelPlayRewardedVideoListener.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:231:0x0a51, code lost:
        return com.ironsource.mediationsdk.sdk.LevelPlayRewardedVideoAutomaticListener.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:232:0x0a54, code lost:
        return com.ironsource.mediationsdk.sdk.LevelPlayInterstitialListener.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:233:0x0a57, code lost:
        return com.ironsource.mediationsdk.sdk.LevelPlayBannerListener.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:234:0x0a5a, code lost:
        return com.amazon.device.ads.DTBAdView.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:235:0x0a5d, code lost:
        return com.ironsource.mediationsdk.impressionData.ImpressionDataListener.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:236:0x0a60, code lost:
        return com.ironsource.mediationsdk.impressionData.ImpressionData.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:237:0x0a63, code lost:
        return com.ironsource.mediationsdk.IronSource.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:238:0x0a66, code lost:
        return com.ironsource.mediationsdk.sdk.BannerSmashListener.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:239:0x0a69, code lost:
        return com.ironsource.mediationsdk.ISBannerSize.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:240:0x0a6c, code lost:
        return com.ironsource.mediationsdk.IronSourceBannerLayout.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:241:0x0a6f, code lost:
        return com.ironsource.sdk.controller.OpenUrlActivity.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:242:0x0a72, code lost:
        return com.ironsource.sdk.controller.InterstitialActivity.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:243:0x0a75, code lost:
        return com.ironsource.sdk.controller.ControllerActivity.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:244:0x0a78, code lost:
        return com.ironsource.mediationsdk.model.Placement.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:245:0x0a7b, code lost:
        return com.ironsource.mediationsdk.AbstractAdapter.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:78:0x0416, code lost:
        r2 = 14;
     */
    /* renamed from: ｋ  reason: contains not printable characters */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Class m1695(java.lang.String r20) {
        /*
            r19 = this;
            r0 = r20
            int r1 = r20.hashCode()
            r5 = 15
            r6 = 19
            r7 = 6
            r8 = 18
            r10 = 17
            r12 = 8
            r13 = 14
            r14 = -1
            r15 = 22
            r2 = 1
            r3 = 48
            r16 = 0
            r18 = 16
            r9 = 0
            java.lang.String r11 = ""
            r4 = 0
            switch(r1) {
                case -2063883567: goto L_0x09a7;
                case -2054763962: goto L_0x097b;
                case -2044561387: goto L_0x0952;
                case -2012752057: goto L_0x0921;
                case -1879025222: goto L_0x08f7;
                case -1810844504: goto L_0x08cf;
                case -1704786309: goto L_0x08a6;
                case -1678289205: goto L_0x0880;
                case -1555060867: goto L_0x0858;
                case -1406023077: goto L_0x0830;
                case -1323215337: goto L_0x0807;
                case -1282106699: goto L_0x07e0;
                case -1276273849: goto L_0x07b5;
                case -1115843213: goto L_0x078d;
                case -1088585376: goto L_0x0769;
                case -989825485: goto L_0x0741;
                case -838208757: goto L_0x071f;
                case -643050252: goto L_0x06ee;
                case -609786639: goto L_0x06cb;
                case -559540471: goto L_0x06a1;
                case -498709917: goto L_0x0678;
                case -498060603: goto L_0x0657;
                case -393802555: goto L_0x061f;
                case -284636416: goto L_0x05ef;
                case -154075626: goto L_0x05c5;
                case -153002112: goto L_0x059f;
                case 30304559: goto L_0x0574;
                case 85893348: goto L_0x054d;
                case 149942051: goto L_0x0527;
                case 204617641: goto L_0x0505;
                case 204897024: goto L_0x04e1;
                case 307677661: goto L_0x04b9;
                case 308060116: goto L_0x0493;
                case 320151695: goto L_0x046c;
                case 334118616: goto L_0x0444;
                case 663296747: goto L_0x041d;
                case 766880816: goto L_0x03e4;
                case 779287609: goto L_0x03bf;
                case 823061407: goto L_0x0399;
                case 894546539: goto L_0x0373;
                case 1052532031: goto L_0x034b;
                case 1069602180: goto L_0x0323;
                case 1081984916: goto L_0x02fa;
                case 1180349927: goto L_0x02d0;
                case 1226831433: goto L_0x02ab;
                case 1266525324: goto L_0x0283;
                case 1267145181: goto L_0x025f;
                case 1304950957: goto L_0x023b;
                case 1432059210: goto L_0x0211;
                case 1517126868: goto L_0x01f0;
                case 1628896204: goto L_0x01c7;
                case 1715808775: goto L_0x0198;
                case 1773831812: goto L_0x0170;
                case 1870849118: goto L_0x014c;
                case 1910059890: goto L_0x0124;
                case 1910219460: goto L_0x00fe;
                case 1955369613: goto L_0x00d0;
                case 1955530641: goto L_0x00a6;
                case 2019413793: goto L_0x0075;
                case 2019599576: goto L_0x004f;
                case 2102577435: goto L_0x0026;
                default: goto L_0x0024;
            }
        L_0x0024:
            goto L_0x09d6
        L_0x0026:
            int r1 = android.view.KeyEvent.getMaxKeyCode()
            int r1 = r1 >> 16
            int r1 = r1 + 31
            int r2 = android.os.Process.myPid()
            int r2 = r2 >> r15
            int r2 = r2 + 1265
            long r3 = android.os.SystemClock.uptimeMillis()
            int r3 = (r3 > r16 ? 1 : (r3 == r16 ? 0 : -1))
            int r3 = r3 + r14
            char r3 = (char) r3
            java.lang.String r1 = m1683(r1, r2, r3)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x09d6
            r2 = 57
            goto L_0x09d7
        L_0x004f:
            int r1 = android.text.TextUtils.indexOf(r11, r11)
            int r1 = r1 + 29
            int r3 = android.view.ViewConfiguration.getScrollBarFadeDuration()
            int r3 = r3 >> 16
            int r3 = 432 - r3
            int r4 = android.view.KeyEvent.getModifierMetaStateMask()
            byte r4 = (byte) r4
            int r4 = r4 + r2
            char r2 = (char) r4
            java.lang.String r1 = m1683(r1, r3, r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x09d6
            r2 = r8
            goto L_0x09d7
        L_0x0075:
            int r1 = android.view.ViewConfiguration.getScrollDefaultDelay()
            int r1 = r1 >> 16
            int r1 = r1 + 31
            int r2 = android.widget.ExpandableListView.getPackedPositionGroup(r16)
            int r2 = 378 - r2
            r3 = 54235(0xd3db, float:7.6E-41)
            int r4 = android.widget.ExpandableListView.getPackedPositionChild(r16)
            int r3 = r3 - r4
            char r3 = (char) r3
            java.lang.String r1 = m1683(r1, r2, r3)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x09d6
            int r0 = f1075
            int r0 = r0 + 7
            int r0 = r0 % 128
            f1074 = r0
            r2 = r18
            goto L_0x09d7
        L_0x00a6:
            long r1 = android.os.SystemClock.elapsedRealtime()
            int r1 = (r1 > r16 ? 1 : (r1 == r16 ? 0 : -1))
            int r1 = r1 + 5
            float r2 = android.util.TypedValue.complexToFraction(r4, r9, r9)
            int r2 = (r2 > r9 ? 1 : (r2 == r9 ? 0 : -1))
            int r2 = r2 + 566
            int r3 = android.view.ViewConfiguration.getFadingEdgeLength()
            int r3 = r3 >> 16
            int r3 = 29848 - r3
            char r3 = (char) r3
            java.lang.String r1 = m1683(r1, r2, r3)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x09d6
            r2 = r15
            goto L_0x09d7
        L_0x00d0:
            int r1 = android.text.TextUtils.getOffsetAfter(r11, r4)
            int r7 = r7 - r1
            int r1 = android.view.ViewConfiguration.getLongPressTimeout()
            int r1 = r1 >> 16
            int r1 = 864 - r1
            int r2 = android.view.Gravity.getAbsoluteGravity(r4, r4)
            int r2 = 13871 - r2
            char r2 = (char) r2
            java.lang.String r1 = m1683(r7, r1, r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x09d6
            int r0 = f1075
            int r0 = r0 + 121
            int r0 = r0 % 128
            f1074 = r0
            r2 = 37
            goto L_0x09d7
        L_0x00fe:
            int r1 = android.text.TextUtils.indexOf(r11, r11, r4, r4)
            int r6 = r6 - r1
            int r1 = android.view.KeyEvent.getDeadChar(r4, r4)
            int r1 = 304 - r1
            int r2 = android.view.ViewConfiguration.getKeyRepeatDelay()
            int r2 = r2 >> 16
            int r2 = 18009 - r2
            char r2 = (char) r2
            java.lang.String r1 = m1683(r6, r1, r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x09d6
            r2 = 11
            goto L_0x09d7
        L_0x0124:
            int r1 = android.view.ViewConfiguration.getScrollBarFadeDuration()
            int r1 = r1 >> 16
            int r10 = r10 - r1
            int r1 = android.view.View.getDefaultSize(r4, r4)
            int r1 = 572 - r1
            int r2 = android.view.ViewConfiguration.getLongPressTimeout()
            int r2 = r2 >> 16
            int r2 = r2 + 20574
            char r2 = (char) r2
            java.lang.String r1 = m1683(r10, r1, r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x09d6
            r2 = 23
            goto L_0x09d7
        L_0x014c:
            int r1 = android.view.View.resolveSize(r4, r4)
            int r1 = r1 + r10
            int r2 = android.text.TextUtils.lastIndexOf(r11, r3, r4)
            int r2 = 1224 - r2
            int r3 = android.text.TextUtils.indexOf(r11, r3, r4)
            int r3 = -1 - r3
            char r3 = (char) r3
            java.lang.String r1 = m1683(r1, r2, r3)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x09d6
            r2 = 55
            goto L_0x09d7
        L_0x0170:
            int r1 = android.view.ViewConfiguration.getLongPressTimeout()
            int r1 = r1 >> 16
            int r13 = r13 - r1
            int r1 = android.graphics.Color.argb(r4, r4, r4, r4)
            int r1 = 589 - r1
            int r3 = android.view.KeyEvent.getModifierMetaStateMask()
            byte r3 = (byte) r3
            int r3 = -1 - r3
            char r3 = (char) r3
            java.lang.String r1 = m1683(r13, r1, r3)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            r0 = r0 ^ r2
            if (r0 == r2) goto L_0x09d6
            r2 = 24
            goto L_0x09d7
        L_0x0198:
            int r1 = android.view.View.MeasureSpec.getSize(r4)
            int r5 = r5 - r1
            int r1 = android.view.ViewConfiguration.getTouchSlop()
            int r1 = r1 >> r12
            int r1 = 1342 - r1
            r2 = 54234(0xd3da, float:7.5998E-41)
            int r3 = android.view.KeyEvent.getDeadChar(r4, r4)
            int r3 = r3 + r2
            char r2 = (char) r3
            java.lang.String r1 = m1683(r5, r1, r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x09d6
            int r0 = f1075
            int r0 = r0 + 77
            int r0 = r0 % 128
            f1074 = r0
            r2 = 60
            goto L_0x09d7
        L_0x01c7:
            float r1 = android.util.TypedValue.complexToFraction(r4, r9, r9)
            int r1 = (r1 > r9 ? 1 : (r1 == r9 ? 0 : -1))
            int r1 = r1 + 27
            int r2 = android.view.ViewConfiguration.getTouchSlop()
            int r2 = r2 >> r12
            int r2 = 752 - r2
            long r3 = android.view.ViewConfiguration.getZoomControlsTimeout()
            int r3 = (r3 > r16 ? 1 : (r3 == r16 ? 0 : -1))
            int r3 = r3 + r14
            char r3 = (char) r3
            java.lang.String r1 = m1683(r1, r2, r3)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x09d6
            r2 = 32
            goto L_0x09d7
        L_0x01f0:
            int r1 = android.graphics.Color.argb(r4, r4, r4, r4)
            int r1 = r1 + r5
            int r2 = android.view.View.combineMeasuredStates(r4, r4)
            int r2 = r2 + 160
            int r3 = android.text.TextUtils.indexOf(r11, r11, r4, r4)
            char r3 = (char) r3
            java.lang.String r1 = m1683(r1, r2, r3)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x09d6
            r2 = r7
            goto L_0x09d7
        L_0x0211:
            int r1 = android.view.ViewConfiguration.getScrollBarFadeDuration()
            int r1 = r1 >> 16
            int r1 = r1 + 39
            float r2 = android.util.TypedValue.complexToFraction(r4, r9, r9)
            int r2 = (r2 > r9 ? 1 : (r2 == r9 ? 0 : -1))
            int r2 = 461 - r2
            long r3 = android.view.ViewConfiguration.getZoomControlsTimeout()
            int r3 = (r3 > r16 ? 1 : (r3 == r16 ? 0 : -1))
            int r3 = 27982 - r3
            char r3 = (char) r3
            java.lang.String r1 = m1683(r1, r2, r3)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x09d6
            r2 = r6
            goto L_0x09d7
        L_0x023b:
            float r1 = android.media.AudioTrack.getMinVolume()
            int r1 = (r1 > r9 ? 1 : (r1 == r9 ? 0 : -1))
            int r1 = r1 + r5
            int r3 = android.view.ViewConfiguration.getScrollDefaultDelay()
            int r3 = r3 >> 16
            int r5 = android.view.MotionEvent.axisFromString(r11)
            int r5 = r5 + r2
            char r2 = (char) r5
            java.lang.String r1 = m1683(r1, r3, r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x09d6
            r2 = r4
            goto L_0x09d7
        L_0x025f:
            int r1 = android.view.Gravity.getAbsoluteGravity(r4, r4)
            int r1 = r1 + r8
            int r2 = android.os.Process.getGidForName(r11)
            int r2 = 1121 - r2
            int r3 = android.view.KeyEvent.getMaxKeyCode()
            int r3 = r3 >> 16
            char r3 = (char) r3
            java.lang.String r1 = m1683(r1, r2, r3)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x09d6
            r2 = 49
            goto L_0x09d7
        L_0x0283:
            long r1 = android.view.ViewConfiguration.getGlobalActionKeyTimeout()
            int r1 = (r1 > r16 ? 1 : (r1 == r16 ? 0 : -1))
            int r15 = r15 - r1
            int r1 = android.view.View.resolveSizeAndState(r4, r4, r4)
            int r1 = r1 + 885
            r2 = 56873(0xde29, float:7.9696E-41)
            int r3 = android.text.TextUtils.indexOf(r11, r3, r4)
            int r2 = r2 - r3
            char r2 = (char) r2
            java.lang.String r1 = m1683(r15, r1, r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x09d6
            r2 = 39
            goto L_0x09d7
        L_0x02ab:
            int r1 = android.view.KeyEvent.normalizeMetaState(r4)
            int r1 = r1 + r5
            int r2 = android.text.TextUtils.getOffsetBefore(r11, r4)
            int r2 = r2 + 870
            int r3 = android.view.KeyEvent.getModifierMetaStateMask()
            byte r3 = (byte) r3
            int r3 = -1 - r3
            char r3 = (char) r3
            java.lang.String r1 = m1683(r1, r2, r3)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x09d6
            r2 = 38
            goto L_0x09d7
        L_0x02d0:
            int r1 = android.os.Process.myPid()
            int r1 = r1 >> r15
            r2 = 50
            int r1 = 50 - r1
            int r2 = android.text.TextUtils.lastIndexOf(r11, r3, r4)
            int r2 = 241 - r2
            long r3 = android.os.SystemClock.uptimeMillis()
            int r3 = (r3 > r16 ? 1 : (r3 == r16 ? 0 : -1))
            int r3 = 9342 - r3
            char r3 = (char) r3
            java.lang.String r1 = m1683(r1, r2, r3)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x09d6
            r2 = 9
            goto L_0x09d7
        L_0x02fa:
            int r1 = android.widget.ExpandableListView.getPackedPositionType(r16)
            r2 = 20
            int r1 = 20 - r1
            int r2 = android.view.View.getDefaultSize(r4, r4)
            int r2 = r2 + 796
            r5 = 42914(0xa7a2, float:6.0135E-41)
            int r3 = android.text.TextUtils.indexOf(r11, r3, r4, r4)
            int r5 = r5 - r3
            char r3 = (char) r5
            java.lang.String r1 = m1683(r1, r2, r3)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x09d6
            r2 = 34
            goto L_0x09d7
        L_0x0323:
            float r1 = android.media.AudioTrack.getMaxVolume()
            int r1 = (r1 > r9 ? 1 : (r1 == r9 ? 0 : -1))
            r2 = 23
            int r1 = r1 + r2
            int r2 = android.view.ViewConfiguration.getScrollBarFadeDuration()
            int r2 = r2 >> 16
            int r2 = r2 + 707
            int r3 = android.view.KeyEvent.normalizeMetaState(r4)
            char r3 = (char) r3
            java.lang.String r1 = m1683(r1, r2, r3)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x09d6
            r2 = 30
            goto L_0x09d7
        L_0x034b:
            int r1 = android.view.ViewConfiguration.getScrollDefaultDelay()
            int r1 = r1 >> 16
            int r13 = r13 - r1
            int r1 = android.view.ViewConfiguration.getKeyRepeatDelay()
            int r1 = r1 >> 16
            int r1 = 1193 - r1
            float r2 = android.media.AudioTrack.getMinVolume()
            int r2 = (r2 > r9 ? 1 : (r2 == r9 ? 0 : -1))
            char r2 = (char) r2
            java.lang.String r1 = m1683(r13, r1, r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x09d6
            r2 = 53
            goto L_0x09d7
        L_0x0373:
            int r1 = android.text.TextUtils.indexOf(r11, r11, r4, r4)
            int r1 = 24 - r1
            int r2 = android.widget.ExpandableListView.getPackedPositionChild(r16)
            int r2 = r2 + 684
            int r3 = android.view.ViewConfiguration.getScrollBarSize()
            int r3 = r3 >> r12
            int r3 = 1626 - r3
            char r3 = (char) r3
            java.lang.String r1 = m1683(r1, r2, r3)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x09d6
            r2 = 29
            goto L_0x09d7
        L_0x0399:
            int r1 = android.text.TextUtils.getTrimmedLength(r11)
            int r10 = r10 - r1
            long r1 = android.widget.ExpandableListView.getPackedPositionForChild(r4, r4)
            int r1 = (r1 > r16 ? 1 : (r1 == r16 ? 0 : -1))
            int r1 = 778 - r1
            int r2 = android.text.TextUtils.indexOf(r11, r3, r4, r4)
            int r2 = r2 + 27865
            char r2 = (char) r2
            java.lang.String r1 = m1683(r10, r1, r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x09d6
            r2 = 33
            goto L_0x09d7
        L_0x03bf:
            int r1 = android.graphics.Color.green(r4)
            int r1 = r1 + r15
            int r2 = android.text.TextUtils.indexOf(r11, r11, r4)
            int r2 = 220 - r2
            r3 = 46323(0xb4f3, float:6.4912E-41)
            int r4 = android.graphics.Color.blue(r4)
            int r4 = r4 + r3
            char r3 = (char) r4
            java.lang.String r1 = m1683(r1, r2, r3)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x09d6
            r2 = r12
            goto L_0x09d7
        L_0x03e4:
            long r1 = android.view.ViewConfiguration.getZoomControlsTimeout()
            int r1 = (r1 > r16 ? 1 : (r1 == r16 ? 0 : -1))
            int r1 = 28 - r1
            int r2 = android.view.ViewConfiguration.getMinimumFlingVelocity()
            int r2 = r2 >> 16
            int r2 = r2 + 837
            r3 = 16777216(0x1000000, float:2.3509887E-38)
            int r4 = android.graphics.Color.rgb(r4, r4, r4)
            int r4 = r4 + r3
            char r3 = (char) r4
            java.lang.String r1 = m1683(r1, r2, r3)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x09d6
            int r0 = f1074
            int r0 = r0 + 33
            int r1 = r0 % 128
            f1075 = r1
            int r0 = r0 % 2
            if (r0 != 0) goto L_0x0419
        L_0x0416:
            r2 = r13
            goto L_0x09d7
        L_0x0419:
            r2 = 36
            goto L_0x09d7
        L_0x041d:
            long r4 = android.view.ViewConfiguration.getZoomControlsTimeout()
            int r1 = (r4 > r16 ? 1 : (r4 == r16 ? 0 : -1))
            int r1 = r1 + r10
            int r4 = android.view.KeyEvent.getMaxKeyCode()
            int r4 = r4 >> 16
            int r4 = 24 - r4
            char r5 = android.text.AndroidCharacter.getMirror(r3)
            int r3 = r3 - r5
            char r3 = (char) r3
            java.lang.String r1 = m1683(r1, r4, r3)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            r0 = r0 ^ r2
            if (r0 == r2) goto L_0x09d6
            r2 = 2
            goto L_0x09d7
        L_0x0444:
            int r1 = android.widget.ExpandableListView.getPackedPositionGroup(r16)
            r2 = 23
            int r9 = 23 - r1
            int r1 = android.view.ViewConfiguration.getJumpTapTimeout()
            int r1 = r1 >> 16
            int r1 = r1 + 409
            int r2 = android.text.TextUtils.lastIndexOf(r11, r3, r4)
            int r2 = -1 - r2
            char r2 = (char) r2
            java.lang.String r1 = m1683(r9, r1, r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x09d6
            r2 = r10
            goto L_0x09d7
        L_0x046c:
            float r1 = android.util.TypedValue.complexToFraction(r4, r9, r9)
            int r1 = (r1 > r9 ? 1 : (r1 == r9 ? 0 : -1))
            int r13 = r13 - r1
            int r1 = android.view.ViewConfiguration.getMinimumFlingVelocity()
            int r1 = r1 >> 16
            int r1 = 1108 - r1
            char r2 = android.text.AndroidCharacter.getMirror(r3)
            int r2 = r2 + -48
            char r2 = (char) r2
            java.lang.String r1 = m1683(r13, r1, r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x09d6
            r2 = r3
            goto L_0x09d7
        L_0x0493:
            int r1 = android.text.TextUtils.indexOf(r11, r11, r4)
            r5 = 12
            int r1 = 12 - r1
            int r5 = android.os.Process.getGidForName(r11)
            int r5 = 1030 - r5
            int r3 = android.text.TextUtils.indexOf(r11, r3, r4, r4)
            int r3 = r3 + r2
            char r2 = (char) r3
            java.lang.String r1 = m1683(r1, r5, r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x09d6
            r2 = 45
            goto L_0x09d7
        L_0x04b9:
            int r1 = android.text.TextUtils.getCapsMode(r11, r4, r4)
            r3 = 12
            int r1 = r1 + r3
            int r3 = android.view.Gravity.getAbsoluteGravity(r4, r4)
            int r3 = r3 + 1004
            int r4 = android.os.Process.myPid()
            int r4 = r4 >> r15
            int r4 = 13179 - r4
            char r4 = (char) r4
            java.lang.String r1 = m1683(r1, r3, r4)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            r0 = r0 ^ r2
            if (r0 == r2) goto L_0x09d6
            r2 = 43
            goto L_0x09d7
        L_0x04e1:
            float r1 = android.view.ViewConfiguration.getScrollFriction()
            int r1 = (r1 > r9 ? 1 : (r1 == r9 ? 0 : -1))
            int r15 = r15 - r1
            int r1 = android.text.TextUtils.getTrimmedLength(r11)
            int r1 = r1 + 1162
            int r2 = android.text.TextUtils.getTrimmedLength(r11)
            char r2 = (char) r2
            java.lang.String r1 = m1683(r15, r1, r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x09d6
            r2 = 51
            goto L_0x09d7
        L_0x0505:
            int r1 = android.view.View.resolveSizeAndState(r4, r4, r4)
            int r1 = r1 + r6
            int r2 = android.widget.ExpandableListView.getPackedPositionType(r16)
            int r2 = 1296 - r2
            int r3 = android.graphics.drawable.Drawable.resolveOpacity(r4, r4)
            char r3 = (char) r3
            java.lang.String r1 = m1683(r1, r2, r3)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x09d6
            r2 = 58
            goto L_0x09d7
        L_0x0527:
            int r1 = android.view.ViewConfiguration.getScrollBarSize()
            int r1 = r1 >> r12
            int r1 = r1 + 10
            int r2 = android.text.TextUtils.indexOf(r11, r3)
            int r2 = r2 + 324
            int r3 = android.view.ViewConfiguration.getEdgeSlop()
            int r3 = r3 >> 16
            char r3 = (char) r3
            java.lang.String r1 = m1683(r1, r2, r3)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x09d6
            r2 = 12
            goto L_0x09d7
        L_0x054d:
            float r1 = android.media.AudioTrack.getMinVolume()
            int r1 = (r1 > r9 ? 1 : (r1 == r9 ? 0 : -1))
            int r6 = r6 - r1
            int r1 = android.view.View.MeasureSpec.makeMeasureSpec(r4, r4)
            int r1 = r1 + 985
            long r3 = android.view.ViewConfiguration.getZoomControlsTimeout()
            int r3 = (r3 > r16 ? 1 : (r3 == r16 ? 0 : -1))
            int r2 = r2 - r3
            char r2 = (char) r2
            java.lang.String r1 = m1683(r6, r1, r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x09d6
            r2 = 42
            goto L_0x09d7
        L_0x0574:
            int r1 = android.graphics.ImageFormat.getBitsPerPixel(r4)
            int r1 = 35 - r1
            long r2 = android.os.SystemClock.elapsedRealtime()
            int r2 = (r2 > r16 ? 1 : (r2 == r16 ? 0 : -1))
            int r2 = 531 - r2
            long r3 = android.os.SystemClock.elapsedRealtime()
            int r3 = (r3 > r16 ? 1 : (r3 == r16 ? 0 : -1))
            r4 = 35653(0x8b45, float:4.996E-41)
            int r3 = r3 + r4
            char r3 = (char) r3
            java.lang.String r1 = m1683(r1, r2, r3)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x09d6
            r2 = 21
            goto L_0x09d7
        L_0x059f:
            float r1 = android.media.AudioTrack.getMaxVolume()
            int r1 = (r1 > r9 ? 1 : (r1 == r9 ? 0 : -1))
            int r1 = r1 + 44
            int r4 = android.view.View.resolveSizeAndState(r4, r4, r4)
            int r4 = r4 + 1043
            int r3 = android.text.TextUtils.lastIndexOf(r11, r3)
            int r3 = r3 + r2
            char r2 = (char) r3
            java.lang.String r1 = m1683(r1, r4, r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x09d6
            r2 = 46
            goto L_0x09d7
        L_0x05c5:
            int r1 = android.view.ViewConfiguration.getTapTimeout()
            int r1 = r1 >> 16
            r2 = 21
            int r1 = r1 + r2
            int r2 = android.view.ViewConfiguration.getMinimumFlingVelocity()
            int r2 = r2 >> 16
            int r2 = r2 + 816
            float r3 = android.media.AudioTrack.getMinVolume()
            int r3 = (r3 > r9 ? 1 : (r3 == r9 ? 0 : -1))
            char r3 = (char) r3
            java.lang.String r1 = m1683(r1, r2, r3)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x09d6
            r2 = 35
            goto L_0x09d7
        L_0x05ef:
            int r1 = android.text.TextUtils.indexOf(r11, r3, r4)
            int r1 = r1 + 16
            float r2 = android.util.TypedValue.complexToFloat(r4)
            int r2 = (r2 > r9 ? 1 : (r2 == r9 ? 0 : -1))
            int r2 = r2 + 1016
            r5 = 45226(0xb0aa, float:6.3375E-41)
            int r3 = android.text.TextUtils.indexOf(r11, r3, r4, r4)
            int r5 = r5 - r3
            char r3 = (char) r5
            java.lang.String r1 = m1683(r1, r2, r3)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x09d6
            int r0 = f1074
            int r0 = r0 + r10
            int r0 = r0 % 128
            f1075 = r0
            r2 = 44
            goto L_0x09d7
        L_0x061f:
            int r1 = android.view.ViewConfiguration.getKeyRepeatDelay()
            int r1 = r1 >> 16
            int r1 = r1 + r8
            int r2 = android.text.TextUtils.indexOf(r11, r3, r4, r4)
            int r2 = 1206 - r2
            int r3 = android.os.Process.getThreadPriority(r4)
            r4 = 20
            int r3 = r3 + r4
            int r3 = r3 >> r7
            char r3 = (char) r3
            java.lang.String r1 = m1683(r1, r2, r3)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x09d6
            int r0 = f1075
            int r0 = r0 + 13
            int r1 = r0 % 128
            f1074 = r1
            int r0 = r0 % 2
            if (r0 == 0) goto L_0x0653
        L_0x064f:
            r2 = 52
            goto L_0x09d7
        L_0x0653:
            r2 = 54
            goto L_0x09d7
        L_0x0657:
            int r1 = android.graphics.ImageFormat.getBitsPerPixel(r4)
            int r1 = r1 + 10
            int r3 = android.graphics.ImageFormat.getBitsPerPixel(r4)
            int r13 = r13 - r3
            int r3 = android.widget.ExpandableListView.getPackedPositionChild(r16)
            int r3 = r3 + r2
            char r3 = (char) r3
            java.lang.String r1 = m1683(r1, r13, r3)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x09d6
            goto L_0x09d7
        L_0x0678:
            long r1 = android.view.ViewConfiguration.getZoomControlsTimeout()
            int r1 = (r1 > r16 ? 1 : (r1 == r16 ? 0 : -1))
            r2 = 23
            int r1 = 23 - r1
            int r2 = android.graphics.Color.argb(r4, r4, r4, r4)
            int r2 = 1140 - r2
            float r3 = android.util.TypedValue.complexToFloat(r4)
            int r3 = (r3 > r9 ? 1 : (r3 == r9 ? 0 : -1))
            char r3 = (char) r3
            java.lang.String r1 = m1683(r1, r2, r3)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x09d6
            r2 = 50
            goto L_0x09d7
        L_0x06a1:
            int r1 = android.view.View.combineMeasuredStates(r4, r4)
            int r1 = r1 + 30
            float r2 = android.graphics.PointF.length(r9, r9)
            int r2 = (r2 > r9 ? 1 : (r2 == r9 ? 0 : -1))
            int r2 = r2 + 500
            int r3 = android.os.Process.myTid()
            int r3 = r3 >> r15
            r4 = 40778(0x9f4a, float:5.7142E-41)
            int r3 = r3 + r4
            char r3 = (char) r3
            java.lang.String r1 = m1683(r1, r2, r3)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x09d6
            r2 = 20
            goto L_0x09d7
        L_0x06cb:
            int r1 = android.text.TextUtils.lastIndexOf(r11, r3, r4, r4)
            int r1 = 9 - r1
            int r2 = android.text.TextUtils.indexOf(r11, r3, r4)
            int r2 = r2 + 1184
            float r3 = android.util.TypedValue.complexToFloat(r4)
            int r3 = (r3 > r9 ? 1 : (r3 == r9 ? 0 : -1))
            char r3 = (char) r3
            java.lang.String r1 = m1683(r1, r2, r3)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x09d6
            goto L_0x064f
        L_0x06ee:
            float r1 = android.util.TypedValue.complexToFraction(r4, r9, r9)
            int r1 = (r1 > r9 ? 1 : (r1 == r9 ? 0 : -1))
            int r1 = 45 - r1
            long r2 = android.os.SystemClock.uptimeMillis()
            int r2 = (r2 > r16 ? 1 : (r2 == r16 ? 0 : -1))
            int r2 = r2 + 174
            int r3 = android.text.TextUtils.indexOf(r11, r11, r4, r4)
            int r3 = 7753 - r3
            char r3 = (char) r3
            java.lang.String r1 = m1683(r1, r2, r3)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x09d6
            int r0 = f1074
            r1 = 23
            int r0 = r0 + r1
            int r0 = r0 % 128
            f1075 = r0
            r2 = 7
            goto L_0x09d7
        L_0x071f:
            int r1 = android.text.TextUtils.indexOf(r11, r11, r4, r4)
            int r1 = r1 + r8
            int r2 = android.view.View.MeasureSpec.makeMeasureSpec(r4, r4)
            int r2 = r2 + 665
            int r3 = android.view.KeyEvent.getDeadChar(r4, r4)
            char r3 = (char) r3
            java.lang.String r1 = m1683(r1, r2, r3)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x09d6
            r2 = 28
            goto L_0x09d7
        L_0x0741:
            int r1 = android.graphics.Color.green(r4)
            int r6 = r6 - r1
            long r1 = android.os.SystemClock.uptimeMillis()
            int r1 = (r1 > r16 ? 1 : (r1 == r16 ? 0 : -1))
            int r1 = r1 + 645
            long r2 = android.widget.ExpandableListView.getPackedPositionForChild(r4, r4)
            int r2 = (r2 > r16 ? 1 : (r2 == r16 ? 0 : -1))
            int r2 = r2 + 7352
            char r2 = (char) r2
            java.lang.String r1 = m1683(r6, r1, r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x09d6
            r2 = 27
            goto L_0x09d7
        L_0x0769:
            int r1 = android.text.TextUtils.getTrimmedLength(r11)
            int r1 = 29 - r1
            int r2 = android.os.Process.getGidForName(r11)
            int r2 = r2 + 957
            char r4 = android.text.AndroidCharacter.getMirror(r3)
            int r3 = r3 - r4
            char r3 = (char) r3
            java.lang.String r1 = m1683(r1, r2, r3)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x09d6
            r2 = 41
            goto L_0x09d7
        L_0x078d:
            int r1 = android.view.View.getDefaultSize(r4, r4)
            int r1 = r1 + r13
            int r2 = android.graphics.Color.red(r4)
            int r2 = 333 - r2
            float r3 = android.view.ViewConfiguration.getScrollFriction()
            int r3 = (r3 > r9 ? 1 : (r3 == r9 ? 0 : -1))
            r4 = 51225(0xc819, float:7.1782E-41)
            int r4 = r4 - r3
            char r3 = (char) r4
            java.lang.String r1 = m1683(r1, r2, r3)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x09d6
            r2 = 13
            goto L_0x09d7
        L_0x07b5:
            int r1 = android.text.TextUtils.indexOf(r11, r3, r4)
            r2 = 21
            int r2 = r2 - r1
            int r1 = android.text.TextUtils.indexOf(r11, r3)
            int r1 = 346 - r1
            int r3 = android.view.ViewConfiguration.getTouchSlop()
            int r3 = r3 >> r12
            char r3 = (char) r3
            java.lang.String r1 = m1683(r2, r1, r3)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x09d6
            int r0 = f1074
            int r0 = r0 + 87
            int r0 = r0 % 128
            f1075 = r0
            goto L_0x0416
        L_0x07e0:
            long r5 = android.widget.ExpandableListView.getPackedPositionForGroup(r4)
            int r1 = (r5 > r16 ? 1 : (r5 == r16 ? 0 : -1))
            r5 = 50
            int r1 = r1 + r5
            int r5 = android.graphics.Color.red(r4)
            int r5 = 906 - r5
            int r3 = android.text.TextUtils.indexOf(r11, r3, r4)
            int r3 = r3 + r2
            char r2 = (char) r3
            java.lang.String r1 = m1683(r1, r5, r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x09d6
            r2 = 40
            goto L_0x09d7
        L_0x0807:
            int r1 = android.view.ViewConfiguration.getPressedStateDuration()
            int r1 = r1 >> 16
            r2 = 12
            int r3 = 12 - r1
            int r1 = android.view.Gravity.getAbsoluteGravity(r4, r4)
            int r1 = 292 - r1
            int r2 = android.graphics.Color.blue(r4)
            int r2 = r2 + 8837
            char r2 = (char) r2
            java.lang.String r1 = m1683(r3, r1, r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x09d6
            r2 = 10
            goto L_0x09d7
        L_0x0830:
            int r1 = android.graphics.drawable.Drawable.resolveOpacity(r4, r4)
            r2 = 50
            int r1 = r1 + r2
            int r2 = android.os.Process.myPid()
            int r2 = r2 >> r15
            int r2 = 110 - r2
            int r3 = android.os.Process.getThreadPriority(r4)
            r4 = 20
            int r3 = r3 + r4
            int r3 = r3 >> r7
            char r3 = (char) r3
            java.lang.String r1 = m1683(r1, r2, r3)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x09d6
            r2 = 5
            goto L_0x09d7
        L_0x0858:
            int r1 = android.view.ViewConfiguration.getKeyRepeatDelay()
            int r1 = r1 >> 16
            int r1 = 27 - r1
            int r2 = android.view.ViewConfiguration.getWindowTouchSlop()
            int r2 = r2 >> r12
            int r2 = 1315 - r2
            float r3 = android.graphics.PointF.length(r9, r9)
            int r3 = (r3 > r9 ? 1 : (r3 == r9 ? 0 : -1))
            char r3 = (char) r3
            java.lang.String r1 = m1683(r1, r2, r3)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x09d6
            r2 = 59
            goto L_0x09d7
        L_0x0880:
            int r1 = android.view.ViewConfiguration.getTapTimeout()
            int r1 = r1 >> 16
            int r1 = 48 - r1
            int r2 = android.text.TextUtils.indexOf(r11, r3, r4)
            int r2 = 41 - r2
            int r3 = android.view.KeyEvent.getMaxKeyCode()
            int r3 = r3 >> 16
            char r3 = (char) r3
            java.lang.String r1 = m1683(r1, r2, r3)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x09d6
            r2 = 3
            goto L_0x09d7
        L_0x08a6:
            int r1 = android.view.ViewConfiguration.getTapTimeout()
            int r1 = r1 >> 16
            r2 = 20
            int r11 = 20 - r1
            int r1 = android.view.KeyEvent.getModifierMetaStateMask()
            byte r1 = (byte) r1
            int r1 = r1 + 91
            int r2 = android.graphics.Color.argb(r4, r4, r4, r4)
            int r2 = r2 + 14518
            char r2 = (char) r2
            java.lang.String r1 = m1683(r11, r1, r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x09d6
            r2 = 4
            goto L_0x09d7
        L_0x08cf:
            int r1 = android.view.ViewConfiguration.getEdgeSlop()
            int r1 = r1 >> 16
            r2 = 20
            int r1 = r1 + r2
            int r2 = android.widget.ExpandableListView.getPackedPositionType(r16)
            int r2 = r2 + 1088
            int r3 = android.graphics.Color.red(r4)
            int r3 = r3 + 6776
            char r3 = (char) r3
            java.lang.String r1 = m1683(r1, r2, r3)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x09d6
            r2 = 47
            goto L_0x09d7
        L_0x08f7:
            float r1 = android.util.TypedValue.complexToFraction(r4, r9, r9)
            int r1 = (r1 > r9 ? 1 : (r1 == r9 ? 0 : -1))
            int r1 = 9 - r1
            int r2 = android.view.ViewConfiguration.getKeyRepeatDelay()
            int r2 = r2 >> 16
            int r2 = 369 - r2
            int r3 = android.view.ViewConfiguration.getKeyRepeatDelay()
            int r3 = r3 >> 16
            int r3 = r3 + 24232
            char r3 = (char) r3
            java.lang.String r1 = m1683(r1, r2, r3)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x09d6
            r2 = r5
            goto L_0x09d7
        L_0x0921:
            float r1 = android.media.AudioTrack.getMinVolume()
            int r1 = (r1 > r9 ? 1 : (r1 == r9 ? 0 : -1))
            r2 = 23
            int r9 = 23 - r1
            int r1 = android.os.Process.getThreadPriority(r4)
            r2 = 20
            int r1 = r1 + r2
            int r1 = r1 >> r7
            int r1 = 1242 - r1
            long r2 = android.view.ViewConfiguration.getGlobalActionKeyTimeout()
            int r2 = (r2 > r16 ? 1 : (r2 == r16 ? 0 : -1))
            r3 = 45418(0xb16a, float:6.3644E-41)
            int r2 = r2 + r3
            char r2 = (char) r2
            java.lang.String r1 = m1683(r9, r1, r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x09d6
            r2 = 56
            goto L_0x09d7
        L_0x0952:
            int r1 = android.text.TextUtils.getTrimmedLength(r11)
            r2 = 21
            int r2 = r2 - r1
            int r1 = android.view.ViewConfiguration.getDoubleTapTimeout()
            int r1 = r1 >> 16
            int r1 = r1 + 731
            float r3 = android.view.ViewConfiguration.getScrollFriction()
            int r3 = (r3 > r9 ? 1 : (r3 == r9 ? 0 : -1))
            int r3 = r3 + 6765
            char r3 = (char) r3
            java.lang.String r1 = m1683(r2, r1, r3)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x09d6
            r2 = 31
            goto L_0x09d7
        L_0x097b:
            int r1 = android.view.Gravity.getAbsoluteGravity(r4, r4)
            int r1 = 25 - r1
            int r2 = android.graphics.ImageFormat.getBitsPerPixel(r4)
            int r2 = 602 - r2
            int r3 = android.view.KeyEvent.getMaxKeyCode()
            int r3 = r3 >> 16
            char r3 = (char) r3
            java.lang.String r1 = m1683(r1, r2, r3)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x09d6
            int r0 = f1074
            int r0 = r0 + 109
            int r0 = r0 % 128
            f1075 = r0
            r2 = 25
            goto L_0x09d7
        L_0x09a7:
            int r1 = android.graphics.drawable.Drawable.resolveOpacity(r4, r4)
            int r8 = r8 - r1
            int r1 = android.view.ViewConfiguration.getMaximumFlingVelocity()
            int r1 = r1 >> 16
            int r1 = r1 + 628
            r2 = 16834637(0x100e04d, float:2.3670815E-38)
            int r3 = android.graphics.Color.rgb(r4, r4, r4)
            int r3 = r3 + r2
            char r2 = (char) r3
            java.lang.String r1 = m1683(r8, r1, r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x09d6
            int r0 = f1074
            int r0 = r0 + 93
            int r0 = r0 % 128
            f1075 = r0
            r2 = 26
            goto L_0x09d7
        L_0x09d6:
            r2 = r14
        L_0x09d7:
            switch(r2) {
                case 0: goto L_0x0a7b;
                case 1: goto L_0x0a78;
                case 2: goto L_0x0a75;
                case 3: goto L_0x0a75;
                case 4: goto L_0x0a72;
                case 5: goto L_0x0a72;
                case 6: goto L_0x0a6f;
                case 7: goto L_0x0a6f;
                case 8: goto L_0x0a6c;
                case 9: goto L_0x0a6c;
                case 10: goto L_0x0a69;
                case 11: goto L_0x0a66;
                case 12: goto L_0x0a63;
                case 13: goto L_0x0a60;
                case 14: goto L_0x0a5d;
                case 15: goto L_0x0a5a;
                case 16: goto L_0x0a5a;
                case 17: goto L_0x0a57;
                case 18: goto L_0x0a54;
                case 19: goto L_0x0a51;
                case 20: goto L_0x0a4e;
                case 21: goto L_0x0a4b;
                case 22: goto L_0x0a48;
                case 23: goto L_0x0a45;
                case 24: goto L_0x0a42;
                case 25: goto L_0x0a3f;
                case 26: goto L_0x0a3c;
                case 27: goto L_0x0a39;
                case 28: goto L_0x0a36;
                case 29: goto L_0x0a33;
                case 30: goto L_0x0a30;
                case 31: goto L_0x0a2d;
                case 32: goto L_0x0a2a;
                case 33: goto L_0x0a27;
                case 34: goto L_0x0a24;
                case 35: goto L_0x0a21;
                case 36: goto L_0x0a1e;
                case 37: goto L_0x0a1b;
                case 38: goto L_0x0a18;
                case 39: goto L_0x0a15;
                case 40: goto L_0x0a15;
                case 41: goto L_0x0a12;
                case 42: goto L_0x0a0f;
                case 43: goto L_0x0a0c;
                case 44: goto L_0x0a09;
                case 45: goto L_0x0a06;
                case 46: goto L_0x0a06;
                case 47: goto L_0x0a03;
                case 48: goto L_0x0a00;
                case 49: goto L_0x09fd;
                case 50: goto L_0x09fa;
                case 51: goto L_0x09f7;
                case 52: goto L_0x09f4;
                case 53: goto L_0x09f1;
                case 54: goto L_0x09ee;
                case 55: goto L_0x09eb;
                case 56: goto L_0x09e8;
                case 57: goto L_0x09e5;
                case 58: goto L_0x09e2;
                case 59: goto L_0x09df;
                case 60: goto L_0x09dc;
                default: goto L_0x09da;
            }
        L_0x09da:
            r0 = 0
            return r0
        L_0x09dc:
            java.lang.Class<com.unity3d.mediation.rewarded.LevelPlayReward> r0 = com.unity3d.mediation.rewarded.LevelPlayReward.class
            return r0
        L_0x09df:
            java.lang.Class<com.unity3d.mediation.rewarded.LevelPlayRewardedAdListener> r0 = com.unity3d.mediation.rewarded.LevelPlayRewardedAdListener.class
            return r0
        L_0x09e2:
            java.lang.Class<com.unity3d.mediation.rewarded.LevelPlayRewardedAd> r0 = com.unity3d.mediation.rewarded.LevelPlayRewardedAd.class
            return r0
        L_0x09e5:
            java.lang.Class<com.unity3d.mediation.interstitial.LevelPlayInterstitialAdListener> r0 = com.unity3d.mediation.interstitial.LevelPlayInterstitialAdListener.class
            return r0
        L_0x09e8:
            java.lang.Class<com.unity3d.mediation.interstitial.LevelPlayInterstitialAd> r0 = com.unity3d.mediation.interstitial.LevelPlayInterstitialAd.class
            return r0
        L_0x09eb:
            java.lang.Class<com.unity3d.ironsourceads.rewarded.RewardedAdRequest> r0 = com.unity3d.ironsourceads.rewarded.RewardedAdRequest.class
            return r0
        L_0x09ee:
            java.lang.Class<com.unity3d.ironsourceads.rewarded.RewardedAdListener> r0 = com.unity3d.ironsourceads.rewarded.RewardedAdListener.class
            return r0
        L_0x09f1:
            java.lang.Class<com.unity3d.ironsourceads.rewarded.RewardedAdInfo> r0 = com.unity3d.ironsourceads.rewarded.RewardedAdInfo.class
            return r0
        L_0x09f4:
            java.lang.Class<com.unity3d.ironsourceads.rewarded.RewardedAd> r0 = com.unity3d.ironsourceads.rewarded.RewardedAd.class
            return r0
        L_0x09f7:
            java.lang.Class<com.unity3d.ironsourceads.interstitial.InterstitialAdRequest> r0 = com.unity3d.ironsourceads.interstitial.InterstitialAdRequest.class
            return r0
        L_0x09fa:
            java.lang.Class<com.unity3d.ironsourceads.interstitial.InterstitialAdListener> r0 = com.unity3d.ironsourceads.interstitial.InterstitialAdListener.class
            return r0
        L_0x09fd:
            java.lang.Class<com.unity3d.ironsourceads.interstitial.InterstitialAdInfo> r0 = com.unity3d.ironsourceads.interstitial.InterstitialAdInfo.class
            return r0
        L_0x0a00:
            java.lang.Class<com.unity3d.ironsourceads.interstitial.InterstitialAd> r0 = com.unity3d.ironsourceads.interstitial.InterstitialAd.class
            return r0
        L_0x0a03:
            java.lang.Class<com.unity3d.ironsourceads.banner.BannerAdViewListener> r0 = com.unity3d.ironsourceads.banner.BannerAdViewListener.class
            return r0
        L_0x0a06:
            java.lang.Class<com.unity3d.ironsourceads.banner.BannerAdView> r0 = com.unity3d.ironsourceads.banner.BannerAdView.class
            return r0
        L_0x0a09:
            java.lang.Class<com.unity3d.ironsourceads.banner.BannerAdRequest> r0 = com.unity3d.ironsourceads.banner.BannerAdRequest.class
            return r0
        L_0x0a0c:
            java.lang.Class<com.unity3d.ironsourceads.banner.BannerAdInfo> r0 = com.unity3d.ironsourceads.banner.BannerAdInfo.class
            return r0
        L_0x0a0f:
            java.lang.Class<com.unity3d.ironsourceads.IronSourceAds$AdFormat> r0 = com.unity3d.ironsourceads.IronSourceAds.AdFormat.class
            return r0
        L_0x0a12:
            java.lang.Class<com.unity3d.mediation.banner.LevelPlayBannerAdViewListener> r0 = com.unity3d.mediation.banner.LevelPlayBannerAdViewListener.class
            return r0
        L_0x0a15:
            java.lang.Class<com.unity3d.mediation.banner.LevelPlayBannerAdView> r0 = com.unity3d.mediation.banner.LevelPlayBannerAdView.class
            return r0
        L_0x0a18:
            java.lang.Class<com.unity3d.mediation.LevelPlayAdInfo> r0 = com.unity3d.mediation.LevelPlayAdInfo.class
            return r0
        L_0x0a1b:
            java.lang.Class<com.ironsource.mediationsdk.adunit.adapter.utility.AdData> r0 = com.ironsource.mediationsdk.adunit.adapter.utility.AdData.class
            return r0
        L_0x0a1e:
            java.lang.Class<com.ironsource.mediationsdk.ads.nativead.interfaces.NativeAdViewBinderInterface> r0 = com.ironsource.mediationsdk.ads.nativead.interfaces.NativeAdViewBinderInterface.class
            return r0
        L_0x0a21:
            java.lang.Class<com.ironsource.mediationsdk.ads.nativead.interfaces.NativeAdSmashListener> r0 = com.ironsource.mediationsdk.ads.nativead.interfaces.NativeAdSmashListener.class
            return r0
        L_0x0a24:
            java.lang.Class<com.ironsource.mediationsdk.ads.nativead.interfaces.NativeAdLoadListener> r0 = com.ironsource.mediationsdk.ads.nativead.interfaces.NativeAdLoadListener.class
            return r0
        L_0x0a27:
            java.lang.Class<com.ironsource.mediationsdk.ads.nativead.interfaces.NativeAdInterface> r0 = com.ironsource.mediationsdk.ads.nativead.interfaces.NativeAdInterface.class
            return r0
        L_0x0a2a:
            java.lang.Class<com.ironsource.mediationsdk.ads.nativead.interfaces.NativeAdInteractionListener> r0 = com.ironsource.mediationsdk.ads.nativead.interfaces.NativeAdInteractionListener.class
            return r0
        L_0x0a2d:
            java.lang.Class<com.ironsource.mediationsdk.ads.nativead.interfaces.NativeAdDataInterface> r0 = com.ironsource.mediationsdk.ads.nativead.interfaces.NativeAdDataInterface.class
            return r0
        L_0x0a30:
            java.lang.Class<com.ironsource.mediationsdk.ads.nativead.interfaces.NativeAdAdapterInterface> r0 = com.ironsource.mediationsdk.ads.nativead.interfaces.NativeAdAdapterInterface.class
            return r0
        L_0x0a33:
            java.lang.Class<com.ironsource.mediationsdk.ads.nativead.internal.InternalNativeAdListener> r0 = com.ironsource.mediationsdk.ads.nativead.internal.InternalNativeAdListener.class
            return r0
        L_0x0a36:
            java.lang.Class<com.ironsource.mediationsdk.ads.nativead.internal.NativeAdViewHolder> r0 = com.ironsource.mediationsdk.ads.nativead.internal.NativeAdViewHolder.class
            return r0
        L_0x0a39:
            java.lang.Class<com.ironsource.mediationsdk.ads.nativead.AdapterNativeAdData> r0 = com.ironsource.mediationsdk.ads.nativead.AdapterNativeAdData.class
            return r0
        L_0x0a3c:
            java.lang.Class<com.ironsource.mediationsdk.ads.nativead.LevelPlayMediaView> r0 = com.ironsource.mediationsdk.ads.nativead.LevelPlayMediaView.class
            return r0
        L_0x0a3f:
            java.lang.Class<com.ironsource.mediationsdk.ads.nativead.LevelPlayNativeAdListener> r0 = com.ironsource.mediationsdk.ads.nativead.LevelPlayNativeAdListener.class
            return r0
        L_0x0a42:
            java.lang.Class<com.ironsource.mediationsdk.ads.nativead.NativeAdLayout> r0 = com.ironsource.mediationsdk.ads.nativead.NativeAdLayout.class
            return r0
        L_0x0a45:
            java.lang.Class<com.ironsource.mediationsdk.ads.nativead.LevelPlayNativeAd> r0 = com.ironsource.mediationsdk.ads.nativead.LevelPlayNativeAd.class
            return r0
        L_0x0a48:
            java.lang.Class<com.ironsource.mediationsdk.adunit.adapter.utility.AdInfo> r0 = com.ironsource.mediationsdk.adunit.adapter.utility.AdInfo.class
            return r0
        L_0x0a4b:
            java.lang.Class<com.ironsource.mediationsdk.sdk.LevelPlayRewardedVideoManualListener> r0 = com.ironsource.mediationsdk.sdk.LevelPlayRewardedVideoManualListener.class
            return r0
        L_0x0a4e:
            java.lang.Class<com.ironsource.mediationsdk.sdk.LevelPlayRewardedVideoListener> r0 = com.ironsource.mediationsdk.sdk.LevelPlayRewardedVideoListener.class
            return r0
        L_0x0a51:
            java.lang.Class<com.ironsource.mediationsdk.sdk.LevelPlayRewardedVideoAutomaticListener> r0 = com.ironsource.mediationsdk.sdk.LevelPlayRewardedVideoAutomaticListener.class
            return r0
        L_0x0a54:
            java.lang.Class<com.ironsource.mediationsdk.sdk.LevelPlayInterstitialListener> r0 = com.ironsource.mediationsdk.sdk.LevelPlayInterstitialListener.class
            return r0
        L_0x0a57:
            java.lang.Class<com.ironsource.mediationsdk.sdk.LevelPlayBannerListener> r0 = com.ironsource.mediationsdk.sdk.LevelPlayBannerListener.class
            return r0
        L_0x0a5a:
            java.lang.Class<com.amazon.device.ads.DTBAdView> r0 = com.amazon.device.ads.DTBAdView.class
            return r0
        L_0x0a5d:
            java.lang.Class<com.ironsource.mediationsdk.impressionData.ImpressionDataListener> r0 = com.ironsource.mediationsdk.impressionData.ImpressionDataListener.class
            return r0
        L_0x0a60:
            java.lang.Class<com.ironsource.mediationsdk.impressionData.ImpressionData> r0 = com.ironsource.mediationsdk.impressionData.ImpressionData.class
            return r0
        L_0x0a63:
            java.lang.Class<com.ironsource.mediationsdk.IronSource> r0 = com.ironsource.mediationsdk.IronSource.class
            return r0
        L_0x0a66:
            java.lang.Class<com.ironsource.mediationsdk.sdk.BannerSmashListener> r0 = com.ironsource.mediationsdk.sdk.BannerSmashListener.class
            return r0
        L_0x0a69:
            java.lang.Class<com.ironsource.mediationsdk.ISBannerSize> r0 = com.ironsource.mediationsdk.ISBannerSize.class
            return r0
        L_0x0a6c:
            java.lang.Class<com.ironsource.mediationsdk.IronSourceBannerLayout> r0 = com.ironsource.mediationsdk.IronSourceBannerLayout.class
            return r0
        L_0x0a6f:
            java.lang.Class<com.ironsource.sdk.controller.OpenUrlActivity> r0 = com.ironsource.sdk.controller.OpenUrlActivity.class
            return r0
        L_0x0a72:
            java.lang.Class<com.ironsource.sdk.controller.InterstitialActivity> r0 = com.ironsource.sdk.controller.InterstitialActivity.class
            return r0
        L_0x0a75:
            java.lang.Class<com.ironsource.sdk.controller.ControllerActivity> r0 = com.ironsource.sdk.controller.ControllerActivity.class
            return r0
        L_0x0a78:
            java.lang.Class<com.ironsource.mediationsdk.model.Placement> r0 = com.ironsource.mediationsdk.model.Placement.class
            return r0
        L_0x0a7b:
            java.lang.Class<com.ironsource.mediationsdk.AbstractAdapter> r0 = com.ironsource.mediationsdk.AbstractAdapter.class
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.bv.m1695(java.lang.String):java.lang.Class");
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    public final String m1696() {
        f1075 = (f1074 + 21) % 128;
        String sDKVersion = IronSourceUtils.getSDKVersion();
        f1074 = (f1075 + 111) % 128;
        return sDKVersion;
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    public static /* synthetic */ void m1682(LevelPlayNativeAd levelPlayNativeAd, LevelPlayNativeAdListener levelPlayNativeAdListener) {
        f1075 = (f1074 + 19) % 128;
        m1689(levelPlayNativeAd, levelPlayNativeAdListener);
        int i = f1074 + 29;
        f1075 = i % 128;
        if (i % 2 == 0) {
            int i2 = 48 / 0;
        }
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    private static void m1689(LevelPlayNativeAd levelPlayNativeAd, LevelPlayNativeAdListener levelPlayNativeAdListener) {
        f1075 = (f1074 + 17) % 128;
        levelPlayNativeAd.setListener(levelPlayNativeAdListener);
        int i = f1074 + 9;
        f1075 = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    private static String m1691(IronSourceBannerLayout ironSourceBannerLayout) {
        f1075 = (f1074 + 67) % 128;
        String placementName = ironSourceBannerLayout.getPlacementName();
        f1075 = (f1074 + 101) % 128;
        return placementName;
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    private static String m1687(AdData adData) {
        int i = f1075 + 35;
        f1074 = i % 128;
        if (i % 2 == 0) {
            String serverData = adData.getServerData();
            f1075 = (f1074 + 69) % 128;
            return serverData;
        }
        adData.getServerData();
        throw null;
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    private static void m1693(ImpressionDataListener impressionDataListener) {
        f1074 = (f1075 + 91) % 128;
        IronSource.removeImpressionDataListener(impressionDataListener);
        int i = f1075 + 45;
        f1074 = i % 128;
        if (i % 2 != 0) {
            int i2 = 56 / 0;
        }
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    public final Map<String, bg.b> m1694() {
        HashMap hashMap = new HashMap();
        hashMap.put(m1683(16 - Gravity.getAbsoluteGravity(0, 0), (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 1357, (char) (28150 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)))).intern(), new bg.b() {
            /* renamed from: ﾒ  reason: contains not printable characters */
            public final Object m1699(List<Object> list, ch chVar) {
                return bv.m1692((Placement) list.get(0));
            }
        });
        hashMap.put(m1683((ViewConfiguration.getMinimumFlingVelocity() >> 16) + 28, 1373 - (KeyEvent.getMaxKeyCode() >> 16), (char) (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1))).intern(), new bg.b() {
            /* renamed from: ﾒ  reason: contains not printable characters */
            public final Object m1697(List<Object> list, ch chVar) {
                return bv.m1684((IronSourceBannerLayout) list.get(0));
            }
        });
        hashMap.put(m1683(20 - TextUtils.lastIndexOf("", '0', 0, 0), 1402 - (SystemClock.currentThreadTimeMillis() > -1 ? 1 : (SystemClock.currentThreadTimeMillis() == -1 ? 0 : -1)), (char) (KeyEvent.normalizeMetaState(0) + 45392)).intern(), new bg.b() {
            /* renamed from: ﾒ  reason: contains not printable characters */
            public final Object m1700(List<Object> list, ch chVar) {
                return bv.m1681((ImpressionData) list.get(0));
            }
        });
        hashMap.put(m1683((ViewConfiguration.getKeyRepeatDelay() >> 16) + 25, 1470 - AndroidCharacter.getMirror('0'), (char) (48829 - TextUtils.getTrimmedLength(""))).intern(), new bg.b() {
            /* renamed from: ﾒ  reason: contains not printable characters */
            public final Object m1701(List<Object> list, ch chVar) {
                bv.m1690((ImpressionDataListener) list.get(0));
                return null;
            }
        });
        hashMap.put(m1683(TextUtils.getOffsetAfter("", 0) + 28, 1447 - (ViewConfiguration.getMinimumFlingVelocity() >> 16), (char) (1320 - TextUtils.getOffsetBefore("", 0))).intern(), new bg.b() {
            /* renamed from: ﾒ  reason: contains not printable characters */
            public final Object m1698(List<Object> list, ch chVar) {
                bv.m1679((ImpressionDataListener) list.get(0));
                return null;
            }
        });
        hashMap.put(m1683(18 - ExpandableListView.getPackedPositionChild(0), 1474 - TextUtils.indexOf("", '0'), (char) (26538 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0 ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0 ? 0 : -1)))).intern(), new bg.b() {
            /* renamed from: ﾒ  reason: contains not printable characters */
            public final Object m1702(List<Object> list, ch chVar) {
                bv.m1682((LevelPlayNativeAd) list.get(0), (LevelPlayNativeAdListener) list.get(1));
                return null;
            }
        });
        hashMap.put(m1683((ViewConfiguration.getKeyRepeatDelay() >> 16) + 13, 1494 - TextUtils.indexOf("", ""), (char) (41514 - TextUtils.getOffsetAfter("", 0))).intern(), new bg.b() {
            /* renamed from: ﾒ  reason: contains not printable characters */
            public final Object m1703(List<Object> list, ch chVar) {
                return bv.m1680((AdData) list.get(0));
            }
        });
        int i = f1075 + 1;
        f1074 = i % 128;
        if (i % 2 == 0) {
            return hashMap;
        }
        throw null;
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    private static String m1685(Placement placement) {
        int i = f1074 + 87;
        f1075 = i % 128;
        if (i % 2 == 0) {
            throw null;
        } else if (placement == null) {
            return null;
        } else {
            String placementName = placement.getPlacementName();
            f1075 = (f1074 + 105) % 128;
            return placementName;
        }
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    private static void m1686(ImpressionDataListener impressionDataListener) {
        f1074 = (f1075 + 55) % 128;
        IronSource.addImpressionDataListener(impressionDataListener);
        f1074 = (f1075 + Sdk$SDKError.Reason.TPAT_ERROR_VALUE) % 128;
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    private static String m1683(int i, int i2, char c) {
        String str;
        synchronized (a.f90) {
            try {
                char[] cArr = new char[i];
                a.f91 = 0;
                while (true) {
                    int i3 = a.f91;
                    if (i3 < i) {
                        cArr[i3] = (char) ((int) ((((long) f1077[i2 + i3]) ^ (((long) i3) * f1076)) ^ ((long) c)));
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
}
