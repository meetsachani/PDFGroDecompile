package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.Color;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.ViewConfiguration;
import com.artifex.sonui.editor.R;
import com.ironsource.adqualitysdk.sdk.i.bg;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import com.yandex.mobile.ads.banner.BannerAdEventListener;
import com.yandex.mobile.ads.banner.BannerAdView;
import com.yandex.mobile.ads.common.AdInfo;
import com.yandex.mobile.ads.common.ImpressionData;
import com.yandex.mobile.ads.common.MobileAds;
import com.yandex.mobile.ads.common.VideoController;
import com.yandex.mobile.ads.common.VideoEventListener;
import com.yandex.mobile.ads.interstitial.InterstitialAd;
import com.yandex.mobile.ads.interstitial.InterstitialAdEventListener;
import com.yandex.mobile.ads.rewarded.Reward;
import com.yandex.mobile.ads.rewarded.RewardedAd;
import com.yandex.mobile.ads.rewarded.RewardedAdEventListener;
import com.yandex.mobile.ads.video.playback.model.MediaFile;
import com.yandex.mobile.ads.video.playback.model.VideoAd;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class cj extends bg {

    /* renamed from: ﻐ  reason: contains not printable characters */
    private static long f1300 = 3618221875976612993L;

    /* renamed from: ｋ  reason: contains not printable characters */
    private static char[] f1301 = {'4', 'o', 'o', 'n', 'k', 'R', 'R', 'R', ']', 'v', 168, 175, 172, 165, 178, 144, 182, 167, 132, '!', 'Q', 'g', 'n', 'i', 'k', 'Y', 'R', ']', '_', 'g', 'n', '2', 'k', 'd', '_', 'f', 'd', 'j', 'Y', 'Y', 'n', 'q', 's', 'p', 'm', 'l', 145, 281, 277, 285, 268, 262, 282, 287, 280, 277, 277, 279, 272, 267, 274, 272, 278, 262, 'o', 203, 197, 217, 222, 215, 212, 212, 214, 205, 198, 217, 215, 212, 214, 207, 207, 189, 189, 191, 200, 216, 212, 'm', 227, 234, 232, 238, 220, 214, 222, 226, 234, 241, 241, 229, 230, 235, 223, 222, 242, 247, 240, 237, 237, 239, '2', 'k', 'i', 'l', 'n', '[', 'Y', 'j', 'j', 'R', 'x', 225, 236, 251, 232, 242, 251, 245, 243, 249, ':', 'l', 'i', 'i', 'k', 'r', 'l', 'l', 'c', '[', 'n', 'l', 'i', 'k', 'd', 'd', 'R', 'R', 'T', ']', 'm', 'i', 'q', '`', 'Z', 'n', '4', 'e', 'S', 'W', 'j', 'h', ']', 'c', 'o', 'i', 'f', 'l', '`', 'Y', 'd', 184, 169, 171, 179, 170, 178, 141, 168, 133, 179, 169, 168, 173, 154};

    /* renamed from: ﾇ  reason: contains not printable characters */
    private static int f1302 = 0;

    /* renamed from: ﾒ  reason: contains not printable characters */
    private static int f1303 = 1;

    public cj(String str) {
        super(str);
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    public static /* synthetic */ AdInfo m2150(RewardedAd rewardedAd) {
        f1302 = (f1303 + 49) % 128;
        AdInfo r2 = m2160(rewardedAd);
        int i = f1303 + 19;
        f1302 = i % 128;
        if (i % 2 == 0) {
            return r2;
        }
        throw null;
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    public static /* synthetic */ String m2154(ImpressionData impressionData) {
        f1302 = (f1303 + 105) % 128;
        String r2 = m2174(impressionData);
        int i = f1302 + 77;
        f1303 = i % 128;
        if (i % 2 == 0) {
            int i2 = 78 / 0;
        }
        return r2;
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    public static /* synthetic */ String m2161(AdInfo adInfo) {
        f1303 = (f1302 + 81) % 128;
        String r2 = m2173(adInfo);
        int i = f1302 + 43;
        f1303 = i % 128;
        if (i % 2 == 0) {
            int i2 = 67 / 0;
        }
        return r2;
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    public static /* synthetic */ int m2167(Reward reward) {
        int i = f1302 + 15;
        f1303 = i % 128;
        int i2 = i % 2;
        int r2 = m2149(reward);
        if (i2 == 0) {
            int i3 = 73 / 0;
        }
        int i4 = f1302 + Sdk$SDKError.Reason.INVALID_RI_ENDPOINT_VALUE;
        f1303 = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 95 / 0;
        }
        return r2;
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    public static /* synthetic */ AdInfo m2171(InterstitialAd interstitialAd) {
        f1303 = (f1302 + 33) % 128;
        AdInfo r2 = m2153(interstitialAd);
        int i = f1302 + 41;
        f1303 = i % 128;
        if (i % 2 == 0) {
            int i2 = 37 / 0;
        }
        return r2;
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    public static /* synthetic */ MediaFile m2151(VideoAd videoAd) {
        int i = f1302 + 119;
        f1303 = i % 128;
        if (i % 2 != 0) {
            MediaFile r2 = m2172(videoAd);
            int i2 = f1302 + 1;
            f1303 = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 88 / 0;
            }
            return r2;
        }
        m2172(videoAd);
        throw null;
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    public static /* synthetic */ void m2158(BannerAdView bannerAdView, BannerAdEventListener bannerAdEventListener) {
        int i = f1302 + 73;
        f1303 = i % 128;
        int i2 = i % 2;
        m2175(bannerAdView, bannerAdEventListener);
        if (i2 == 0) {
            int i3 = 91 / 0;
        }
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    public static /* synthetic */ String m2162(Reward reward) {
        f1303 = (f1302 + 33) % 128;
        String r1 = m2155(reward);
        f1303 = (f1302 + 49) % 128;
        return r1;
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    public static /* synthetic */ String m2168(VideoAd videoAd) {
        f1303 = (f1302 + 95) % 128;
        String r2 = m2164(videoAd);
        int i = f1302 + 111;
        f1303 = i % 128;
        if (i % 2 != 0) {
            return r2;
        }
        throw null;
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    public static /* synthetic */ void m2176(InterstitialAd interstitialAd, InterstitialAdEventListener interstitialAdEventListener) {
        f1302 = (f1303 + 13) % 128;
        m2166(interstitialAd, interstitialAdEventListener);
        f1303 = (f1302 + 119) % 128;
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    public static /* synthetic */ String m2152(MediaFile mediaFile) {
        f1302 = (f1303 + 47) % 128;
        String r1 = m2163(mediaFile);
        f1303 = (f1302 + 9) % 128;
        return r1;
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    public static /* synthetic */ void m2165(VideoController videoController, VideoEventListener videoEventListener) {
        f1303 = (f1302 + 67) % 128;
        m2169(videoController, videoEventListener);
        int i = f1303 + 69;
        f1302 = i % 128;
        if (i % 2 != 0) {
            int i2 = 13 / 0;
        }
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    public static /* synthetic */ void m2170(RewardedAd rewardedAd, RewardedAdEventListener rewardedAdEventListener) {
        f1303 = (f1302 + 15) % 128;
        m2159(rewardedAd, rewardedAdEventListener);
        f1303 = (f1302 + 45) % 128;
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    public final Map<String, bg.b> m2177() {
        HashMap hashMap = new HashMap();
        hashMap.put(m2156("⳦峗첓籙ᰫ距㶍국?䴛", 28723 - Color.alpha(0)).intern(), new bg.b() {
            /* renamed from: ﾒ  reason: contains not printable characters */
            public final Object m2187(List<Object> list, ch chVar) {
                return cj.m2161((AdInfo) list.get(0));
            }
        });
        hashMap.put(m2157(true, new int[]{R.styleable.AppCompatTheme_windowNoTitle, 10, 143, 8}, "\u0000\u0001\u0001\u0000\u0001\u0000\u0001\u0000\u0000\u0001").intern(), new bg.b() {
            /* renamed from: ﾒ  reason: contains not printable characters */
            public final Object m2190(List<Object> list, ch chVar) {
                return cj.m2154((ImpressionData) list.get(0));
            }
        });
        hashMap.put(m2156("Ⳳ꿿⫃ꖆ₄ꍢ㹆륓㐜뜄㏪軆঱蒒ޒ艧ᵅ頯ᬉ韥ዯ", AndroidCharacter.getMirror('0') + 33515).intern(), new bg.b() {
            /* renamed from: ﾒ  reason: contains not printable characters */
            public final Object m2191(List<Object> list, ch chVar) {
                cj.m2165((VideoController) list.get(0), (VideoEventListener) list.get(1));
                return null;
            }
        });
        hashMap.put(m2156("⳦䤇ᵡ뭣톝侧ϫ렉혫䰩o뺊풠狸ԑꌷ", TextUtils.indexOf("", "", 0, 0) + 26083).intern(), new bg.b() {
            /* renamed from: ﾒ  reason: contains not printable characters */
            public final Object m2189(List<Object> list, ch chVar) {
                return cj.m2171((InterstitialAd) list.get(0));
            }
        });
        hashMap.put(m2156("⳦䥩ᱴ뫐휷䶮봵?燡ӆꅃ", (ViewConfiguration.getLongPressTimeout() >> 16) + 25997).intern(), new bg.b() {
            /* renamed from: ﾒ  reason: contains not printable characters */
            public final Object m2181(List<Object> list, ch chVar) {
                return Integer.valueOf(cj.m2167((Reward) list.get(0)));
            }
        });
        hashMap.put(m2156("⳦ꃃ㒻袦ᱸ逵搊梨䷝솊啾⥜봰", 35879 - KeyEvent.keyCodeFromString("")).intern(), new bg.b() {
            /* renamed from: ﾒ  reason: contains not printable characters */
            public final Object m2192(List<Object> list, ch chVar) {
                return cj.m2162((Reward) list.get(0));
            }
        });
        hashMap.put(m2156("⳦ᶛ下뢮?К皊ꜝ醓숓ವ紑꾻頝쪖㬞", TextUtils.indexOf("", "", 0, 0) + 12671).intern(), new bg.b() {
            /* renamed from: ﾒ  reason: contains not printable characters */
            public final Object m2183(List<Object> list, ch chVar) {
                return cj.m2150((RewardedAd) list.get(0));
            }
        });
        hashMap.put(m2157(false, new int[]{130, 26, 0, 5}, "\u0000\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u0000\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0000\u0001\u0000").intern(), new bg.b() {
            /* renamed from: ﾒ  reason: contains not printable characters */
            public final Object m2184(List<Object> list, ch chVar) {
                cj.m2170((RewardedAd) list.get(0), (RewardedAdEventListener) list.get(1));
                return null;
            }
        });
        hashMap.put(m2156("Ⳳ骗뵛䀫欀࿂튤題ꌂ䟮檤ඝ큃ײַ鿵ꊅ䖅桇㌻ퟰ﫻鶏ꁪ䬼渞㋄햸", (ViewConfiguration.getScrollDefaultDelay() >> 16) + 56113).intern(), new bg.b() {
            /* renamed from: ﾒ  reason: contains not printable characters */
            public final Object m2182(List<Object> list, ch chVar) {
                cj.m2176((InterstitialAd) list.get(0), (InterstitialAdEventListener) list.get(1));
                return null;
            }
        });
        hashMap.put(m2157(false, new int[]{156, 15, 0, 9}, "\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0000\u0001").intern(), new bg.b() {
            /* renamed from: ﾒ  reason: contains not printable characters */
            public final Object m2186(List<Object> list, ch chVar) {
                return cj.m2152((MediaFile) list.get(0));
            }
        });
        hashMap.put(m2156("⳦㍁Ꮏ爸剼닜鄺퇨〨Ⴞ烳坙랉韦횸㔘ᕾ", Color.argb(0, 0, 0, 0) + 8101).intern(), new bg.b() {
            /* renamed from: ﾒ  reason: contains not printable characters */
            public final Object m2185(List<Object> list, ch chVar) {
                return cj.m2151((VideoAd) list.get(0));
            }
        });
        hashMap.put(m2157(true, new int[]{171, 14, 68, 3}, (String) null).intern(), new bg.b() {
            /* renamed from: ﾒ  reason: contains not printable characters */
            public final Object m2180(List<Object> list, ch chVar) {
                return cj.m2168((VideoAd) list.get(0));
            }
        });
        hashMap.put(m2156("Ⳳٝ禇골蘄沈ⲹ߫礻걁蟟路ⱛށ竱갢蝝瑱ⷰݎ窐귂蜂𤋮", (ViewConfiguration.getKeyRepeatTimeout() >> 16) + 10937).intern(), new bg.b() {
            /* renamed from: ﾒ  reason: contains not printable characters */
            public final Object m2188(List<Object> list, ch chVar) {
                cj.m2158((BannerAdView) list.get(0), (BannerAdEventListener) list.get(1));
                return null;
            }
        });
        int i = f1303 + 19;
        f1302 = i % 128;
        if (i % 2 == 0) {
            return hashMap;
        }
        throw null;
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    public final String m2179() {
        String str;
        int i = f1303 + 11;
        f1302 = i % 128;
        if (i % 2 != 0) {
            str = MobileAds.getLibraryVersion();
            int i2 = 97 / 0;
        } else {
            str = MobileAds.getLibraryVersion();
        }
        f1303 = (f1302 + 119) % 128;
        return str;
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    private static int m2149(Reward reward) {
        int i = f1302 + 63;
        f1303 = i % 128;
        int i2 = i % 2;
        int amount = reward.getAmount();
        if (i2 == 0) {
            int i3 = 12 / 0;
        }
        return amount;
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    private static void m2169(VideoController videoController, VideoEventListener videoEventListener) {
        f1303 = (f1302 + 51) % 128;
        videoController.setVideoEventListener(videoEventListener);
        f1302 = (f1303 + 3) % 128;
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    private static String m2173(AdInfo adInfo) {
        f1302 = (f1303 + 67) % 128;
        String adUnitId = adInfo.getAdUnitId();
        int i = f1302 + Sdk$SDKError.Reason.TPAT_ERROR_VALUE;
        f1303 = i % 128;
        if (i % 2 == 0) {
            int i2 = 86 / 0;
        }
        return adUnitId;
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:100:0x02ff, code lost:
        return com.yandex.mobile.ads.common.AdRequest.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:101:0x0302, code lost:
        return com.yandex.mobile.ads.common.AdInfo.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:102:0x0305, code lost:
        return com.yandex.mobile.ads.common.AdActivity.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:35:0x0167, code lost:
        if (r0.equals(m2156("Ⳁ䋌暟鑔ਹ렒⿭嶽", 28200 - android.widget.ExpandableListView.getPackedPositionChild(0)).intern()) != false) goto L_0x0169;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:36:0x0169, code lost:
        r2 = 3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:6:0x0053, code lost:
        if (r0.equals(m2156("Ⳁ鞫뗅娍硟", android.os.Process.getGidForName("") + 56768).intern()) != false) goto L_0x0055;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:73:0x029c, code lost:
        if (r0.equals(m2157(true, new int[]{0, 10, 0, 8}, "\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0000\u0001").intern()) != false) goto L_0x02ca;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:7:0x0055, code lost:
        r2 = 4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:82:0x02ca, code lost:
        switch(r2) {
            case 0: goto L_0x0305;
            case 1: goto L_0x0305;
            case 2: goto L_0x0302;
            case 3: goto L_0x02ff;
            case 4: goto L_0x02fc;
            case 5: goto L_0x02f9;
            case 6: goto L_0x02f6;
            case 7: goto L_0x02f3;
            case 8: goto L_0x02f3;
            case 9: goto L_0x02f0;
            case 10: goto L_0x02ed;
            case 11: goto L_0x02ea;
            case 12: goto L_0x02e7;
            case 13: goto L_0x02e4;
            case 14: goto L_0x02e1;
            case 15: goto L_0x02de;
            case 16: goto L_0x02db;
            case 17: goto L_0x02d8;
            case 18: goto L_0x02d5;
            case 19: goto L_0x02d2;
            case 20: goto L_0x02cf;
            default: goto L_0x02cd;
        };
     */
    /* JADX WARNING: Code restructure failed: missing block: B:83:0x02cd, code lost:
        return null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:84:0x02cf, code lost:
        return com.monetization.ads.base.model.reward.RewardData.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:85:0x02d2, code lost:
        return com.yandex.mobile.ads.video.playback.model.VideoAd.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:86:0x02d5, code lost:
        return com.yandex.mobile.ads.video.playback.model.MediaFile.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:87:0x02d8, code lost:
        return com.yandex.mobile.ads.video.playback.VideoAdPlaybackListener.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:88:0x02db, code lost:
        return com.yandex.mobile.ads.rewarded.RewardedAdEventListener.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:89:0x02de, code lost:
        return com.yandex.mobile.ads.rewarded.RewardedAd.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:90:0x02e1, code lost:
        return com.yandex.mobile.ads.rewarded.Reward.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:91:0x02e4, code lost:
        return com.yandex.mobile.ads.interstitial.InterstitialAdEventListener.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:92:0x02e7, code lost:
        return com.yandex.mobile.ads.interstitial.InterstitialAd.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:93:0x02ea, code lost:
        return com.yandex.mobile.ads.banner.BannerAdEventListener.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:94:0x02ed, code lost:
        return com.yandex.mobile.ads.common.VideoEventListener.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:95:0x02f0, code lost:
        return com.yandex.mobile.ads.common.VideoController.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:96:0x02f3, code lost:
        return com.yandex.mobile.ads.banner.BannerAdView.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:97:0x02f6, code lost:
        return com.yandex.mobile.ads.common.MobileAds.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:98:0x02f9, code lost:
        return com.yandex.mobile.ads.common.ImpressionData.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:99:0x02fc, code lost:
        return com.yandex.mobile.ads.common.AdType.class;
     */
    /* renamed from: ｋ  reason: contains not printable characters */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Class m2178(java.lang.String r17) {
        /*
            r16 = this;
            r0 = r17
            int r1 = r17.hashCode()
            r3 = 107(0x6b, float:1.5E-43)
            r4 = 23
            r6 = 87
            r7 = 15
            r9 = 20
            r10 = 0
            r12 = 19
            r15 = 12
            r11 = 31
            java.lang.String r5 = ""
            r8 = 6
            r13 = 1
            r14 = 2
            r2 = 0
            switch(r1) {
                case -1850459313: goto L_0x029f;
                case -1836618638: goto L_0x0286;
                case -1666698098: goto L_0x0263;
                case -1401317165: goto L_0x0238;
                case -1338246468: goto L_0x020e;
                case -1139615429: goto L_0x01f5;
                case -1115843213: goto L_0x01c8;
                case -650052115: goto L_0x01a0;
                case -610771047: goto L_0x0185;
                case -609786639: goto L_0x016c;
                case -572702516: goto L_0x0151;
                case -564429827: goto L_0x012b;
                case -150968480: goto L_0x010a;
                case 308060116: goto L_0x00f3;
                case 320151695: goto L_0x00d6;
                case 871099991: goto L_0x00be;
                case 957243679: goto L_0x009c;
                case 1228411167: goto L_0x0080;
                case 1955530641: goto L_0x0058;
                case 1955869213: goto L_0x003d;
                case 2117435870: goto L_0x0022;
                default: goto L_0x0020;
            }
        L_0x0020:
            goto L_0x02c9
        L_0x0022:
            int r1 = android.view.ViewConfiguration.getMaximumDrawingCacheSize()
            int r1 = r1 >> 24
            int r1 = 21803 - r1
            java.lang.String r2 = "ⳗ秃蚳퍥硂蔗폧"
            java.lang.String r1 = m2156((java.lang.String) r2, (int) r1)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x02c9
            r2 = r12
            goto L_0x02ca
        L_0x003d:
            r1 = 56768(0xddc0, float:7.9549E-41)
            int r2 = android.os.Process.getGidForName(r5)
            int r2 = r2 + r1
            java.lang.String r1 = "Ⳁ鞫뗅娍硟"
            java.lang.String r1 = m2156((java.lang.String) r1, (int) r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x02c9
        L_0x0055:
            r2 = 4
            goto L_0x02ca
        L_0x0058:
            float r1 = android.media.AudioTrack.getMinVolume()
            int r1 = (r1 > r10 ? 1 : (r1 == r10 ? 0 : -1))
            int r1 = 13127 - r1
            java.lang.String r2 = "Ⳁᾢ䩆딺ⲍ"
            java.lang.String r1 = m2156((java.lang.String) r2, (int) r1)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            r0 = r0 ^ r13
            if (r0 == r13) goto L_0x02c9
            int r0 = f1302
            int r0 = r0 + 21
            int r1 = r0 % 128
            f1303 = r1
            int r0 = r0 % r14
            if (r0 != 0) goto L_0x007d
            goto L_0x0055
        L_0x007d:
            r2 = r14
            goto L_0x02ca
        L_0x0080:
            int r1 = android.os.Process.getThreadPriority(r2)
            int r1 = r1 + r9
            int r1 = r1 >> r8
            int r1 = r1 + 24733
            java.lang.String r2 = "Ⳉ䱲ള꺇쿣潛袣⠝䥭੒ꮜ쬜摒藄┴䚂ݪꂬ쀓憋苿≗䎱"
            java.lang.String r1 = m2156((java.lang.String) r2, (int) r1)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x02c9
            r2 = 13
            goto L_0x02ca
        L_0x009c:
            int r1 = android.view.View.MeasureSpec.makeMeasureSpec(r2, r2)
            int r1 = 24229 - r1
            java.lang.String r2 = "ⳃ牅醥㜀噰ᬞ멦?缺麖㷸䍉Ǯꝙ욥搑譵⫛䠗"
            java.lang.String r1 = m2156((java.lang.String) r2, (int) r1)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x02c9
            int r0 = f1302
            int r0 = r0 + 79
            int r0 = r0 % 128
            f1303 = r0
            r2 = 11
            goto L_0x02ca
        L_0x00be:
            int[] r1 = new int[]{r11, r7, r2, r14}
            java.lang.String r3 = "\u0001\u0001\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u0000\u0000\u0001\u0001\u0000"
            java.lang.String r1 = m2157(r2, r1, r3)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x02c9
            r2 = 9
            goto L_0x02ca
        L_0x00d6:
            float r1 = android.media.AudioTrack.getMaxVolume()
            int r1 = (r1 > r10 ? 1 : (r1 == r10 ? 0 : -1))
            r2 = 41842(0xa372, float:5.8633E-41)
            int r1 = r1 + r2
            java.lang.String r2 = "Ⳉ辜樓욽ꄿ᷍响㝭鏣亞⤜薤怲"
            java.lang.String r1 = m2156((java.lang.String) r2, (int) r1)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x02c9
            r2 = r15
            goto L_0x02ca
        L_0x00f3:
            int[] r1 = new int[]{r12, r15, r2, r2}
            java.lang.String r3 = "\u0000\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0001\u0000\u0000"
            java.lang.String r1 = m2157(r2, r1, r3)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x02c9
            r2 = 7
            goto L_0x02ca
        L_0x010a:
            int r1 = android.text.TextUtils.getOffsetAfter(r5, r2)
            int r1 = 1499 - r1
            java.lang.String r2 = "Ⳍ⤿❓㵹㮌ㆀ࿊Аȼ"
            java.lang.String r1 = m2156((java.lang.String) r2, (int) r1)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x02c9
            int r0 = f1302
            int r0 = r0 + r6
            int r0 = r0 % 128
            f1303 = r0
            r2 = 18
            goto L_0x02ca
        L_0x012b:
            r1 = 64
            r5 = 9
            int[] r1 = new int[]{r1, r4, r3, r5}
            java.lang.String r3 = "\u0001\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0000\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001"
            java.lang.String r1 = m2157(r2, r1, r3)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            r0 = r0 ^ r13
            if (r0 == 0) goto L_0x0146
            goto L_0x02c9
        L_0x0146:
            int r0 = f1303
            int r0 = r0 + r11
            int r0 = r0 % 128
            f1302 = r0
            r2 = 16
            goto L_0x02ca
        L_0x0151:
            r1 = 0
            int r1 = android.widget.ExpandableListView.getPackedPositionChild(r1)
            int r1 = 28200 - r1
            java.lang.String r2 = "Ⳁ䋌暟鑔ਹ렒⿭嶽"
            java.lang.String r1 = m2156((java.lang.String) r2, (int) r1)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x02c9
        L_0x0169:
            r2 = 3
            goto L_0x02ca
        L_0x016c:
            int r1 = android.view.View.resolveSize(r2, r2)
            int r1 = 9883 - r1
            java.lang.String r2 = "ⳓ੿懀弱뚟쭆⋘᠘瞖"
            java.lang.String r1 = m2156((java.lang.String) r2, (int) r1)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x02c9
            r2 = r7
            goto L_0x02ca
        L_0x0185:
            r1 = 110(0x6e, float:1.54E-43)
            r3 = 10
            int[] r1 = new int[]{r1, r3, r2, r8}
            java.lang.String r2 = "\u0000\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0001"
            java.lang.String r1 = m2157(r13, r1, r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x02c9
            r2 = r9
            goto L_0x02ca
        L_0x01a0:
            r1 = 132(0x84, float:1.85E-43)
            int[] r1 = new int[]{r6, r4, r1, r2}
            java.lang.String r4 = "\u0000\u0001\u0001\u0001\u0000\u0000\u0001\u0000\u0000\u0001\u0000\u0001\u0001\u0000\u0000\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0001"
            java.lang.String r1 = m2157(r2, r1, r4)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x02c9
            int r0 = f1303
            int r0 = r0 + r3
            int r1 = r0 % 128
            f1302 = r1
            int r0 = r0 % r14
            if (r0 == 0) goto L_0x01c4
            r2 = 55
            goto L_0x02ca
        L_0x01c4:
            r2 = 17
            goto L_0x02ca
        L_0x01c8:
            long r1 = android.os.SystemClock.uptimeMillis()
            r3 = 0
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            r2 = 46602(0xb60a, float:6.5303E-41)
            int r2 = r2 - r1
            java.lang.String r1 = "Ⳉ髥䃣໨ꋟ棄훗鲦䪾ゟﺃ꒙ን"
            java.lang.String r1 = m2156((java.lang.String) r1, (int) r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x02c9
            int r0 = f1302
            r1 = 13
            int r0 = r0 + r1
            int r1 = r0 % 128
            f1303 = r1
            int r0 = r0 % r14
            if (r0 != 0) goto L_0x01f2
            goto L_0x0169
        L_0x01f2:
            r2 = 5
            goto L_0x02ca
        L_0x01f5:
            int r1 = android.graphics.Color.argb(r2, r2, r2, r2)
            int r1 = 11789 - r1
            java.lang.String r2 = "Ⳣˣ烶Ꚉ铌쪡㢡溾岌늌홣Ѳ穊ꡞ鸮찴≲ည䘒뗶?࿅緔厩膼◃᮹䥣뽓썘ㅒ朰唼謔烙"
            java.lang.String r1 = m2156((java.lang.String) r2, (int) r1)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x02c9
            r2 = r13
            goto L_0x02ca
        L_0x020e:
            r1 = 48
            int r1 = android.text.TextUtils.indexOf(r5, r1, r2)
            int r1 = r1 + 4932
            java.lang.String r2 = "Ⳣ㾭੪ᕦ懴䲯彽ꨰ뛼膢－쯊횄⅂ఀᣔ毜癖䄜귎룐謡韥쵤?ⓢ㟻ɔ洺秲䒏均ꈕ軩馉쏑⺎"
            java.lang.String r1 = m2156((java.lang.String) r2, (int) r1)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x02c9
            int r0 = f1302
            int r0 = r0 + 29
            int r1 = r0 % 128
            f1303 = r1
            int r0 = r0 % r14
            if (r0 != 0) goto L_0x0234
            r2 = r11
            goto L_0x02ca
        L_0x0234:
            r2 = 8
            goto L_0x02ca
        L_0x0238:
            r1 = 46
            r3 = 172(0xac, float:2.41E-43)
            r4 = 18
            int[] r1 = new int[]{r1, r4, r3, r15}
            java.lang.String r3 = "\u0000\u0001\u0001\u0000\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0001\u0000\u0000"
            java.lang.String r1 = m2157(r2, r1, r3)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x02c9
            int r0 = f1302
            int r0 = r0 + 85
            int r1 = r0 % 128
            f1303 = r1
            int r0 = r0 % r14
            if (r0 != 0) goto L_0x0260
            r2 = 121(0x79, float:1.7E-43)
            goto L_0x02ca
        L_0x0260:
            r2 = 10
            goto L_0x02ca
        L_0x0263:
            r1 = 67
            r2 = 9
            r3 = 10
            int[] r1 = new int[]{r3, r2, r1, r8}
            r2 = 0
            java.lang.String r1 = m2157(r13, r1, r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x02c9
            int r0 = f1303
            int r0 = r0 + 39
            int r0 = r0 % 128
            f1302 = r0
            r2 = r8
            goto L_0x02ca
        L_0x0286:
            r1 = 8
            r3 = 10
            int[] r1 = new int[]{r2, r3, r2, r1}
            java.lang.String r3 = "\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0000\u0001"
            java.lang.String r1 = m2157(r13, r1, r3)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x02c9
            goto L_0x02ca
        L_0x029f:
            r1 = 0
            int r1 = android.widget.ExpandableListView.getPackedPositionChild(r1)
            int r1 = r1 + 26982
            java.lang.String r2 = "ⳓ䖁︼჏襧∜"
            java.lang.String r1 = m2156((java.lang.String) r2, (int) r1)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x02c9
            int r0 = f1302
            int r0 = r0 + 55
            int r1 = r0 % 128
            f1303 = r1
            int r0 = r0 % r14
            if (r0 != 0) goto L_0x02c6
            r0 = 51
        L_0x02c4:
            r2 = r0
            goto L_0x02ca
        L_0x02c6:
            r0 = 14
            goto L_0x02c4
        L_0x02c9:
            r2 = -1
        L_0x02ca:
            switch(r2) {
                case 0: goto L_0x0305;
                case 1: goto L_0x0305;
                case 2: goto L_0x0302;
                case 3: goto L_0x02ff;
                case 4: goto L_0x02fc;
                case 5: goto L_0x02f9;
                case 6: goto L_0x02f6;
                case 7: goto L_0x02f3;
                case 8: goto L_0x02f3;
                case 9: goto L_0x02f0;
                case 10: goto L_0x02ed;
                case 11: goto L_0x02ea;
                case 12: goto L_0x02e7;
                case 13: goto L_0x02e4;
                case 14: goto L_0x02e1;
                case 15: goto L_0x02de;
                case 16: goto L_0x02db;
                case 17: goto L_0x02d8;
                case 18: goto L_0x02d5;
                case 19: goto L_0x02d2;
                case 20: goto L_0x02cf;
                default: goto L_0x02cd;
            }
        L_0x02cd:
            r0 = 0
            return r0
        L_0x02cf:
            java.lang.Class<com.monetization.ads.base.model.reward.RewardData> r0 = com.monetization.ads.base.model.reward.RewardData.class
            return r0
        L_0x02d2:
            java.lang.Class<com.yandex.mobile.ads.video.playback.model.VideoAd> r0 = com.yandex.mobile.ads.video.playback.model.VideoAd.class
            return r0
        L_0x02d5:
            java.lang.Class<com.yandex.mobile.ads.video.playback.model.MediaFile> r0 = com.yandex.mobile.ads.video.playback.model.MediaFile.class
            return r0
        L_0x02d8:
            java.lang.Class<com.yandex.mobile.ads.video.playback.VideoAdPlaybackListener> r0 = com.yandex.mobile.ads.video.playback.VideoAdPlaybackListener.class
            return r0
        L_0x02db:
            java.lang.Class<com.yandex.mobile.ads.rewarded.RewardedAdEventListener> r0 = com.yandex.mobile.ads.rewarded.RewardedAdEventListener.class
            return r0
        L_0x02de:
            java.lang.Class<com.yandex.mobile.ads.rewarded.RewardedAd> r0 = com.yandex.mobile.ads.rewarded.RewardedAd.class
            return r0
        L_0x02e1:
            java.lang.Class<com.yandex.mobile.ads.rewarded.Reward> r0 = com.yandex.mobile.ads.rewarded.Reward.class
            return r0
        L_0x02e4:
            java.lang.Class<com.yandex.mobile.ads.interstitial.InterstitialAdEventListener> r0 = com.yandex.mobile.ads.interstitial.InterstitialAdEventListener.class
            return r0
        L_0x02e7:
            java.lang.Class<com.yandex.mobile.ads.interstitial.InterstitialAd> r0 = com.yandex.mobile.ads.interstitial.InterstitialAd.class
            return r0
        L_0x02ea:
            java.lang.Class<com.yandex.mobile.ads.banner.BannerAdEventListener> r0 = com.yandex.mobile.ads.banner.BannerAdEventListener.class
            return r0
        L_0x02ed:
            java.lang.Class<com.yandex.mobile.ads.common.VideoEventListener> r0 = com.yandex.mobile.ads.common.VideoEventListener.class
            return r0
        L_0x02f0:
            java.lang.Class<com.yandex.mobile.ads.common.VideoController> r0 = com.yandex.mobile.ads.common.VideoController.class
            return r0
        L_0x02f3:
            java.lang.Class<com.yandex.mobile.ads.banner.BannerAdView> r0 = com.yandex.mobile.ads.banner.BannerAdView.class
            return r0
        L_0x02f6:
            java.lang.Class<com.yandex.mobile.ads.common.MobileAds> r0 = com.yandex.mobile.ads.common.MobileAds.class
            return r0
        L_0x02f9:
            java.lang.Class<com.yandex.mobile.ads.common.ImpressionData> r0 = com.yandex.mobile.ads.common.ImpressionData.class
            return r0
        L_0x02fc:
            java.lang.Class<com.yandex.mobile.ads.common.AdType> r0 = com.yandex.mobile.ads.common.AdType.class
            return r0
        L_0x02ff:
            java.lang.Class<com.yandex.mobile.ads.common.AdRequest> r0 = com.yandex.mobile.ads.common.AdRequest.class
            return r0
        L_0x0302:
            java.lang.Class<com.yandex.mobile.ads.common.AdInfo> r0 = com.yandex.mobile.ads.common.AdInfo.class
            return r0
        L_0x0305:
            java.lang.Class<com.yandex.mobile.ads.common.AdActivity> r0 = com.yandex.mobile.ads.common.AdActivity.class
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.cj.m2178(java.lang.String):java.lang.Class");
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    private static String m2174(ImpressionData impressionData) {
        int i = f1302 + 59;
        f1303 = i % 128;
        int i2 = i % 2;
        String rawData = impressionData.getRawData();
        if (i2 == 0) {
            int i3 = 14 / 0;
        }
        return rawData;
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    private static MediaFile m2172(VideoAd videoAd) {
        int i = f1302 + 87;
        f1303 = i % 128;
        if (i % 2 != 0) {
            return videoAd.getMediaFile();
        }
        videoAd.getMediaFile();
        throw null;
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    private static void m2175(BannerAdView bannerAdView, BannerAdEventListener bannerAdEventListener) {
        int i = f1303 + 9;
        f1302 = i % 128;
        int i2 = i % 2;
        bannerAdView.setBannerAdEventListener(bannerAdEventListener);
        if (i2 != 0) {
            throw null;
        }
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    private static AdInfo m2153(InterstitialAd interstitialAd) {
        f1302 = (f1303 + 115) % 128;
        AdInfo info = interstitialAd.getInfo();
        int i = f1302 + 75;
        f1303 = i % 128;
        if (i % 2 == 0) {
            int i2 = 59 / 0;
        }
        return info;
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    private static String m2155(Reward reward) {
        int i = f1302 + 67;
        f1303 = i % 128;
        if (i % 2 != 0) {
            String type = reward.getType();
            f1302 = (f1303 + 65) % 128;
            return type;
        }
        reward.getType();
        throw null;
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    private static void m2159(RewardedAd rewardedAd, RewardedAdEventListener rewardedAdEventListener) {
        f1302 = (f1303 + 35) % 128;
        rewardedAd.setAdEventListener(rewardedAdEventListener);
        f1303 = (f1302 + 89) % 128;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v1, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v9, resolved type: byte[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v10, resolved type: java.lang.String} */
    /* JADX WARNING: Failed to insert additional move for type inference */
    /* JADX WARNING: Incorrect type for immutable var: ssa=char, code=int, for r8v3, types: [char] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* renamed from: ﻛ  reason: contains not printable characters */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static java.lang.String m2157(boolean r12, int[] r13, java.lang.String r14) {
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
            char[] r8 = f1301     // Catch:{ all -> 0x0038 }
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
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.cj.m2157(boolean, int[], java.lang.String):java.lang.String");
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    private static AdInfo m2160(RewardedAd rewardedAd) {
        f1303 = (f1302 + 15) % 128;
        AdInfo info = rewardedAd.getInfo();
        f1303 = (f1302 + 3) % 128;
        return info;
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    private static void m2166(InterstitialAd interstitialAd, InterstitialAdEventListener interstitialAdEventListener) {
        int i = f1303 + 99;
        f1302 = i % 128;
        int i2 = i % 2;
        interstitialAd.setAdEventListener(interstitialAdEventListener);
        if (i2 == 0) {
            int i3 = f1303 + 111;
            f1302 = i3 % 128;
            if (i3 % 2 != 0) {
                throw null;
            }
            return;
        }
        throw null;
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    private static String m2163(MediaFile mediaFile) {
        int i = f1302 + 19;
        f1303 = i % 128;
        if (i % 2 != 0) {
            String url = mediaFile.getUrl();
            f1303 = (f1302 + 23) % 128;
            return url;
        }
        mediaFile.getUrl();
        throw null;
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    private static String m2164(VideoAd videoAd) {
        f1302 = (f1303 + 67) % 128;
        String info = videoAd.getInfo();
        int i = f1303 + 111;
        f1302 = i % 128;
        if (i % 2 == 0) {
            return info;
        }
        throw null;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v1, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v5, resolved type: char[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v6, resolved type: java.lang.String} */
    /* JADX WARNING: Failed to insert additional move for type inference */
    /* JADX WARNING: Multi-variable type inference failed */
    /* renamed from: ﻛ  reason: contains not printable characters */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static java.lang.String m2156(java.lang.String r6, int r7) {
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
            long r4 = f1300     // Catch:{ all -> 0x002d }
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
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.cj.m2156(java.lang.String, int):java.lang.String");
    }
}
