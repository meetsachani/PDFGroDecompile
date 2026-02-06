package com.ironsource.adqualitysdk.sdk.i;

import android.text.TextUtils;
import android.view.ViewConfiguration;
import com.ironsource.adqualitysdk.sdk.i.bg;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;
import tv.superawesome.lib.samodelspace.saad.SAAd;
import tv.superawesome.sdk.publisher.SABannerAd;
import tv.superawesome.sdk.publisher.SAInterface;
import tv.superawesome.sdk.publisher.SAVersion;
import tv.superawesome.sdk.publisher.SAVideoAd;

public final class cf extends bg {

    /* renamed from: ﮐ  reason: contains not printable characters */
    private static int f1265 = 0;

    /* renamed from: ﻏ  reason: contains not printable characters */
    private static int f1266 = 1;

    /* renamed from: ﻐ  reason: contains not printable characters */
    private static long f1267 = 5209044412513079143L;

    /* renamed from: ﻛ  reason: contains not printable characters */
    private static char f1268 = 'ꓤ';

    /* renamed from: ｋ  reason: contains not printable characters */
    private static char f1269 = '㻕';

    /* renamed from: ﾇ  reason: contains not printable characters */
    private static char f1270 = '?';

    /* renamed from: ﾒ  reason: contains not printable characters */
    private static char f1271 = '舿';

    public cf(String str) {
        super(str);
    }

    /* renamed from: ﮐ  reason: contains not printable characters */
    public static /* synthetic */ SAInterface m2084() {
        f1266 = (f1265 + 35) % 128;
        SAInterface r0 = m2085();
        f1265 = (f1266 + 57) % 128;
        return r0;
    }

    /* renamed from: ﱡ  reason: contains not printable characters */
    private static SAInterface m2085() {
        f1266 = (f1265 + 91) % 128;
        SAInterface listener = SAVideoAd.getListener();
        f1265 = (f1266 + 35) % 128;
        return listener;
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    public static /* synthetic */ JSONObject m2086(SAAd sAAd) {
        f1265 = (f1266 + 1) % 128;
        JSONObject r1 = m2089(sAAd);
        f1266 = (f1265 + 23) % 128;
        return r1;
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    public static /* synthetic */ void m2088(SABannerAd sABannerAd, SAInterface sAInterface) {
        f1265 = (f1266 + 9) % 128;
        m2090(sABannerAd, sAInterface);
        f1265 = (f1266 + 17) % 128;
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    private static JSONObject m2089(SAAd sAAd) {
        int i = f1266 + 73;
        f1265 = i % 128;
        if (i % 2 == 0) {
            return sAAd.writeToJson();
        }
        sAAd.writeToJson();
        throw null;
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    public final Map<String, bg.b> m2092() {
        HashMap hashMap = new HashMap();
        hashMap.put(m2087("ꍁ᮫㜖㷻凖ꤢ瘰ᏸ渵沟酗ྸ?舶", 13 - (ViewConfiguration.getDoubleTapTimeout() >> 16)).intern(), new bg.b() {
            /* renamed from: ﾒ  reason: contains not printable characters */
            public final Object m2095(List<Object> list, ch chVar) {
                return cf.m2086((SAAd) list.get(0));
            }
        });
        hashMap.put(m2091("伀풳硱鰢⇊䕶ໟ銮㘺寁ﾕ꣮͘첬偖᧔", TextUtils.getCapsMode("", 0, 0) + 39857).intern(), new bg.b() {
            /* renamed from: ﾒ  reason: contains not printable characters */
            public final Object m2097(List<Object> list, ch chVar) {
                return cf.m2084();
            }
        });
        hashMap.put(m2087("䓩䕖?҅⑚㈾侟狪깣⭇逍鱱湄匭侟狪⌧텫", (ViewConfiguration.getLongPressTimeout() >> 16) + 17).intern(), new bg.b() {
            /* renamed from: ﾒ  reason: contains not printable characters */
            public final Object m2096(List<Object> list, ch chVar) {
                cf.m2088((SABannerAd) list.get(0), (SAInterface) list.get(1));
                return null;
            }
        });
        f1265 = (f1266 + 25) % 128;
        return hashMap;
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    public final String m2094() {
        f1266 = (f1265 + 115) % 128;
        try {
            String sDKVersionNumber = SAVersion.getSDKVersionNumber();
            f1265 = (f1266 + 23) % 128;
            return sDKVersionNumber;
        } catch (Throwable unused) {
            return hr.m3249().m3252().m3323(SAVersion.class, m2087("ッ螳䧗櫖㚃伣瘣῜庡ퟧ琨穤", (ViewConfiguration.getKeyRepeatDelay() >> 16) + 12).intern());
        }
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    private static void m2090(SABannerAd sABannerAd, SAInterface sAInterface) {
        int i = f1265 + 89;
        f1266 = i % 128;
        int i2 = i % 2;
        sABannerAd.setListener(sAInterface);
        if (i2 != 0) {
            int i3 = f1266 + 1;
            f1265 = i3 % 128;
            if (i3 % 2 != 0) {
                throw null;
            }
            return;
        }
        throw null;
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:105:0x03d0, code lost:
        if (r0.equals(m2087("谱齂襨滚퐟덦鋬㺟䑠㯟䝕㘽⽗⵫熂썸ഐནဎ◷霷逍鱱晽쇔బ欅䧋ꚺ䎎罖警旔줽❮䟁猆熖ꚺ䎎罖警⌊⌊뀵嵙汍ൕ凖ꤢ쏟뒠", 58 - (android.os.SystemClock.currentThreadTimeMillis() > -1 ? 1 : (android.os.SystemClock.currentThreadTimeMillis() == -1 ? 0 : -1))).intern()) != false) goto L_0x0467;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:122:0x0467, code lost:
        switch(r2) {
            case 0: goto L_0x04c9;
            case 1: goto L_0x04c6;
            case 2: goto L_0x04c3;
            case 3: goto L_0x04c0;
            case 4: goto L_0x04bd;
            case 5: goto L_0x04bd;
            case 6: goto L_0x04ba;
            case 7: goto L_0x04ba;
            case 8: goto L_0x04b7;
            case 9: goto L_0x04b4;
            case 10: goto L_0x04b1;
            case 11: goto L_0x04ae;
            case 12: goto L_0x04ab;
            case 13: goto L_0x04a8;
            case 14: goto L_0x04a8;
            case 15: goto L_0x04a5;
            case 16: goto L_0x04a2;
            case 17: goto L_0x049f;
            case 18: goto L_0x049c;
            case 19: goto L_0x049c;
            case 20: goto L_0x0499;
            case 21: goto L_0x0496;
            case 22: goto L_0x0493;
            case 23: goto L_0x0490;
            case 24: goto L_0x048d;
            case 25: goto L_0x048a;
            case 26: goto L_0x0487;
            case 27: goto L_0x0484;
            case 28: goto L_0x0481;
            case 29: goto L_0x047e;
            case 30: goto L_0x047b;
            case 31: goto L_0x0478;
            case 32: goto L_0x0475;
            case 33: goto L_0x0472;
            case 34: goto L_0x046f;
            case 35: goto L_0x046c;
            default: goto L_0x046a;
        };
     */
    /* JADX WARNING: Code restructure failed: missing block: B:123:0x046a, code lost:
        return null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:124:0x046c, code lost:
        return tv.superawesome.sdk.publisher.SAEvent.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:125:0x046f, code lost:
        return tv.superawesome.sdk.publisher.SABannerAd.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:126:0x0472, code lost:
        return tv.superawesome.sdk.publisher.SAInterface.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:127:0x0475, code lost:
        return tv.superawesome.lib.samodelspace.saad.SAResponse.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:128:0x0478, code lost:
        return tv.superawesome.lib.samodelspace.saad.SAMedia.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:129:0x047b, code lost:
        return tv.superawesome.lib.samodelspace.saad.SADetails.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:130:0x047e, code lost:
        return tv.superawesome.lib.samodelspace.saad.SACreativeFormat.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:131:0x0481, code lost:
        return tv.superawesome.lib.samodelspace.saad.SACreative.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:132:0x0484, code lost:
        return tv.superawesome.lib.samodelspace.saad.SAAd.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:133:0x0487, code lost:
        return tv.superawesome.lib.samodelspace.vastad.SAVASTMedia.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:134:0x048a, code lost:
        return tv.superawesome.lib.samodelspace.vastad.SAVASTAd.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:135:0x048d, code lost:
        return tv.superawesome.lib.sawebplayer.SAWebPlayer.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:136:0x0490, code lost:
        return tv.superawesome.lib.sawebplayer.SAWebView.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:137:0x0493, code lost:
        return tv.superawesome.sdk.publisher.managed.AdViewJavaScriptBridge.Listener.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:138:0x0496, code lost:
        return tv.superawesome.sdk.publisher.managed.AdViewJavaScriptBridge.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:139:0x0499, code lost:
        return tv.superawesome.sdk.publisher.managed.SACustomWebView.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:140:0x049c, code lost:
        return tv.superawesome.sdk.publisher.managed.SAManagedAdActivity.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:141:0x049f, code lost:
        return tv.superawesome.sdk.publisher.managed.SAManagedAdView.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:142:0x04a2, code lost:
        return tv.superawesome.sdk.publisher.video.AdVideoPlayerControllerView.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:143:0x04a5, code lost:
        return tv.superawesome.sdk.publisher.videoPlayer.VideoPlayerController.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:144:0x04a8, code lost:
        return tv.superawesome.sdk.publisher.videoPlayer.VideoPlayerActivity.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:145:0x04ab, code lost:
        return tv.superawesome.sdk.publisher.videoPlayer.IVideoPlayerController.Listener.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:146:0x04ae, code lost:
        return tv.superawesome.sdk.publisher.videoPlayer.IVideoPlayerController.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:147:0x04b1, code lost:
        return tv.superawesome.sdk.publisher.videoPlayer.IVideoPlayerControllerView.Listener.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:148:0x04b4, code lost:
        return tv.superawesome.sdk.publisher.videoPlayer.IVideoPlayerControllerView.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:149:0x04b7, code lost:
        return tv.superawesome.sdk.publisher.videoPlayer.IVideoPlayer.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:150:0x04ba, code lost:
        return tv.superawesome.sdk.publisher.SAVideoActivity.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:151:0x04bd, code lost:
        return tv.superawesome.sdk.publisher.SAInterstitialAd.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:152:0x04c0, code lost:
        return tv.superawesome.sdk.publisher.SAVideoAd.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:153:0x04c3, code lost:
        return tv.superawesome.sdk.publisher.SAVideoClick.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:154:0x04c6, code lost:
        return tv.superawesome.sdk.publisher.videoPlayer.IVideoPlayer.Listener.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:155:0x04c9, code lost:
        return tv.superawesome.sdk.publisher.AwesomeAds.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:0x0114, code lost:
        r2 = 3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:79:0x02ca, code lost:
        if (r0.equals(m2091("伴궝詇엯⊥Ὢ簻嫛", android.text.TextUtils.lastIndexOf("", '0', 0) + 58044).intern()) != false) goto L_0x0114;
     */
    /* renamed from: ｋ  reason: contains not printable characters */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Class m2093(java.lang.String r22) {
        /*
            r21 = this;
            r0 = r22
            int r1 = r22.hashCode()
            r2 = 19
            r3 = 22
            r7 = 29
            r8 = 11
            r9 = -1
            r11 = 15
            r12 = 7
            r13 = 0
            r15 = 1
            r16 = 3
            r5 = 48
            r17 = 8
            r18 = 10
            r19 = 2
            r20 = 16
            java.lang.String r6 = ""
            r4 = 0
            switch(r1) {
                case -1959951430: goto L_0x044b;
                case -1855458488: goto L_0x0430;
                case -1788589794: goto L_0x0417;
                case -1718372116: goto L_0x03ef;
                case -1711491530: goto L_0x03d4;
                case -1305374924: goto L_0x03ba;
                case -1292741795: goto L_0x0396;
                case -1246480821: goto L_0x037d;
                case -983382056: goto L_0x035c;
                case -926853969: goto L_0x0340;
                case -877887884: goto L_0x0324;
                case -844831949: goto L_0x0306;
                case -499959157: goto L_0x02ea;
                case -279114759: goto L_0x02ce;
                case -258874416: goto L_0x02b4;
                case 2537233: goto L_0x0298;
                case 102107741: goto L_0x0270;
                case 347965699: goto L_0x0257;
                case 511814123: goto L_0x023d;
                case 562364207: goto L_0x0211;
                case 690451442: goto L_0x01f6;
                case 816054202: goto L_0x01dd;
                case 846064660: goto L_0x01b3;
                case 912139882: goto L_0x0187;
                case 947295484: goto L_0x016d;
                case 1067523235: goto L_0x0151;
                case 1179812605: goto L_0x0138;
                case 1233891357: goto L_0x011c;
                case 1635726011: goto L_0x00f2;
                case 1852615901: goto L_0x00d0;
                case 1864912441: goto L_0x00b7;
                case 1888267954: goto L_0x009c;
                case 1968274797: goto L_0x0079;
                case 1976248583: goto L_0x005e;
                case 2044807796: goto L_0x0045;
                case 2057982119: goto L_0x002a;
                default: goto L_0x0028;
            }
        L_0x0028:
            goto L_0x0466
        L_0x002a:
            int r1 = android.view.KeyEvent.getMaxKeyCode()
            int r1 = r1 >> 16
            int r1 = r1 + r8
            java.lang.String r2 = "❮䟁뛼묰ͼㅫ횤兠멊⌧텫"
            java.lang.String r1 = m2087(r2, r1)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0466
            r2 = 24
            goto L_0x0467
        L_0x0045:
            int r1 = android.text.TextUtils.lastIndexOf(r6, r5, r4, r4)
            int r1 = r1 + 24612
            java.lang.String r2 = "伴⼅轢潼쾎꾩࿁三⸹蹿溉캱껍໬"
            java.lang.String r1 = m2091(r2, r1)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0466
            r2 = r7
            goto L_0x0467
        L_0x005e:
            r1 = 53161(0xcfa9, float:7.4494E-41)
            int r2 = android.text.TextUtils.indexOf(r6, r6, r4, r4)
            int r1 = r1 - r2
            java.lang.String r2 = "伮肘큜⇸熦䅅鋁㉎ϯ厘ꍖ쒛ᐪ旴떒蔰훠⚞"
            java.lang.String r1 = m2091(r2, r1)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0466
            r2 = r15
            goto L_0x0467
        L_0x0079:
            long r1 = android.os.SystemClock.uptimeMillis()
            int r1 = (r1 > r13 ? 1 : (r1 == r13 ? 0 : -1))
            int r1 = 16478 - r1
            java.lang.String r2 = "伦ཌྷ쾸踃乼໛촬趭䷫౑"
            java.lang.String r1 = m2091(r2, r1)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0466
            int r0 = f1266
            int r0 = r0 + 57
            int r0 = r0 % 128
            f1265 = r0
            r2 = r4
            goto L_0x0467
        L_0x009c:
            long r1 = android.os.Process.getElapsedCpuTime()
            int r1 = (r1 > r13 ? 1 : (r1 == r13 ? 0 : -1))
            int r1 = r1 + 12940
            java.lang.String r2 = "伓綜⩓?蔦돖恌⻎?觥뚀挛ᆔ?貴뤊柄ᑞ싦輾밓檃᜛얠ꃑ浝ᯝ젥ꎠ倢Ắ쬮隸ꙏ哲ť쿽ﱵꤙ垛б㊱"
            java.lang.String r1 = m2091(r2, r1)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0466
            r2 = r12
            goto L_0x0467
        L_0x00b7:
            int r1 = android.graphics.Color.blue(r4)
            int r11 = r11 - r1
            java.lang.String r1 = "❮䟁猆熖ꚺ䎎罖警⌊㇃쯇⣷ؕꝝ"
            java.lang.String r1 = m2087(r1, r11)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0466
            r2 = 17
            goto L_0x0467
        L_0x00d0:
            int r1 = android.view.KeyEvent.keyCodeFromString(r6)
            int r1 = 10 - r1
            java.lang.String r2 = "❮䟁偶揍죽雂鋬㺟钹ṫ"
            java.lang.String r1 = m2087(r2, r1)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0466
            int r0 = f1265
            int r0 = r0 + 3
            int r0 = r0 % 128
            f1266 = r0
            r2 = 34
            goto L_0x0467
        L_0x00f2:
            int r1 = android.text.TextUtils.getOffsetAfter(r6, r4)
            int r1 = 3499 - r1
            java.lang.String r2 = "伴䊍呧昏禯୕ᴊႉ≓㐍잪?"
            java.lang.String r1 = m2091(r2, r1)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0466
            int r0 = f1265
            int r0 = r0 + 115
            int r1 = r0 % 128
            f1266 = r1
            int r0 = r0 % 2
            if (r0 != 0) goto L_0x0118
        L_0x0114:
            r2 = r16
            goto L_0x0467
        L_0x0118:
            r2 = r19
            goto L_0x0467
        L_0x011c:
            int r1 = android.graphics.Color.blue(r4)
            int r1 = r1 + 30089
            java.lang.String r2 = "伴㪯ꐶ⾎餦ҫ踥禱滓"
            java.lang.String r1 = m2091(r2, r1)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == r15) goto L_0x0134
            goto L_0x0466
        L_0x0134:
            r2 = 28
            goto L_0x0467
        L_0x0138:
            int r1 = android.view.KeyEvent.normalizeMetaState(r4)
            int r1 = 46 - r1
            java.lang.String r2 = "谱齂襨滚퐟덦鋬㺟䑠㯟䝕㘽⽗⵫熂썸ഐནဎ◷霷逍鱱晽쇔బ欅❮䟁ᰠ꿖湄匭怒黦甩盄甩盄㾺猪钹ṫ"
            java.lang.String r1 = m2087(r2, r1)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0466
            r2 = 5
            goto L_0x0467
        L_0x0151:
            int r1 = android.view.ViewConfiguration.getScrollBarSize()
            int r1 = r1 >> 8
            int r1 = r1 + 6007
            java.lang.String r2 = "伴塑懄ॣዕ㩕쏊鰉ꖥ䴻嚐縘ތშ㡾쇴"
            java.lang.String r1 = m2091(r2, r1)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0466
            r2 = 18
            goto L_0x0467
        L_0x016d:
            int r1 = android.view.KeyEvent.getModifierMetaStateMask()
            byte r1 = (byte) r1
            int r1 = r1 + 16
            java.lang.String r2 = "❮䟁࢒鲢ḯ揹ꞤY뀵嵙汍ൕ凖ꤢ쏟뒠"
            java.lang.String r1 = m2087(r2, r1)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0466
            r2 = 6
            goto L_0x0467
        L_0x0187:
            long r1 = android.os.Process.getElapsedCpuTime()
            int r1 = (r1 > r13 ? 1 : (r1 == r13 ? 0 : -1))
            int r1 = r1 + 10
            java.lang.String r2 = "❮䟁怶댽ﺟ헽ᶿ쭬?굸"
            java.lang.String r1 = m2087(r2, r1)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0466
            int r0 = f1266
            int r0 = r0 + 111
            int r1 = r0 % 128
            f1265 = r1
            int r0 = r0 % 2
            if (r0 == 0) goto L_0x01af
            r2 = 81
            goto L_0x0467
        L_0x01af:
            r2 = 26
            goto L_0x0467
        L_0x01b3:
            int r1 = android.text.TextUtils.indexOf(r6, r5, r4, r4)
            int r1 = r1 + 10
            java.lang.String r2 = "❮䟁ⱬ斑䠗쑓ꁸ홭?"
            java.lang.String r1 = m2087(r2, r1)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0466
            int r0 = f1266
            int r0 = r0 + 55
            int r1 = r0 % 128
            f1265 = r1
            int r0 = r0 % 2
            if (r0 == 0) goto L_0x01d9
            r2 = 94
            goto L_0x0467
        L_0x01d9:
            r2 = 30
            goto L_0x0467
        L_0x01dd:
            int r1 = android.view.View.getDefaultSize(r4, r4)
            int r1 = r1 + r11
            java.lang.String r2 = "❮䟁봕䇙뽬⥍㘽뛼묰ʼ㰕쯇⣷ؕꝝ"
            java.lang.String r1 = m2087(r2, r1)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0466
            r2 = 20
            goto L_0x0467
        L_0x01f6:
            int r1 = android.view.ViewConfiguration.getScrollBarSize()
            int r1 = r1 >> 8
            int r1 = 31337 - r1
            java.lang.String r2 = "伦㕪믣‵ꚦ⬝酛៙鱙ʷ蜮ඇ硛ﺩ挴濬푬嫈?䖟쨭끡㛌뭒↨ꘚⱾ鋰"
            java.lang.String r1 = m2091(r2, r1)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0466
            r2 = r3
            goto L_0x0467
        L_0x0211:
            int r1 = android.view.ViewConfiguration.getDoubleTapTimeout()
            int r1 = r1 >> 16
            r2 = 58013(0xe29d, float:8.1294E-41)
            int r2 = r2 - r1
            java.lang.String r1 = "伮궬訴앶∙絀寮뢛锠큸컱⮟ࠠ曅䍥ꀁ麬צּ?"
            java.lang.String r1 = m2091(r1, r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0466
            int r0 = f1265
            r2 = 119(0x77, float:1.67E-43)
            int r0 = r0 + r2
            int r1 = r0 % 128
            f1266 = r1
            int r0 = r0 % 2
            if (r0 != 0) goto L_0x023a
            goto L_0x0467
        L_0x023a:
            r2 = r8
            goto L_0x0467
        L_0x023d:
            int r1 = android.text.TextUtils.lastIndexOf(r6, r5, r4, r4)
            int r1 = 8 - r1
            java.lang.String r2 = "❮䟁뛼묰ʼ㰕쯇⣷ؕꝝ"
            java.lang.String r1 = m2087(r2, r1)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0466
            r2 = 23
            goto L_0x0467
        L_0x0257:
            int r1 = android.os.Process.getGidForName(r6)
            int r7 = r7 - r1
            java.lang.String r1 = "祔몆ꄒ먩疴冦ꋥ叱郛鋬㺟鱍띷쪫榼Ḁ頖鋬㺟欳㧹뽬⥍祻ꄞ鋬㺟"
            java.lang.String r1 = m2087(r1, r7)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0466
            r2 = 12
            goto L_0x0467
        L_0x0270:
            int r1 = android.view.View.combineMeasuredStates(r4, r4)
            int r1 = 16 - r1
            java.lang.String r2 = "❮䟁ᰠ꿖湄匭怒黦甩盄甩盄㾺猪钹ṫ"
            java.lang.String r1 = m2087(r2, r1)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            r0 = r0 ^ r15
            if (r0 == r15) goto L_0x0466
            int r0 = f1265
            int r0 = r0 + 3
            int r1 = r0 % 128
            f1266 = r1
            int r0 = r0 % 2
            if (r0 != 0) goto L_0x0295
            goto L_0x0114
        L_0x0295:
            r2 = 4
            goto L_0x0467
        L_0x0298:
            r1 = 52937(0xcec9, float:7.418E-41)
            int r2 = android.view.KeyEvent.keyCodeFromString(r6)
            int r1 = r1 - r2
            java.lang.String r2 = "伴臯튴⍘"
            java.lang.String r1 = m2091(r2, r1)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0466
            r2 = 27
            goto L_0x0467
        L_0x02b4:
            r1 = 58044(0xe2bc, float:8.1337E-41)
            int r2 = android.text.TextUtils.lastIndexOf(r6, r5, r4)
            int r2 = r2 + r1
            java.lang.String r1 = "伴궝詇엯⊥Ὢ簻嫛"
            java.lang.String r1 = m2091(r1, r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0466
            goto L_0x0114
        L_0x02ce:
            int r1 = android.view.ViewConfiguration.getScrollBarFadeDuration()
            int r1 = r1 >> 16
            int r1 = r1 + 61
            java.lang.String r2 = "谱齂襨滚퐟덦鋬㺟䑠㯟䝕㘽⽗⵫熂썸ഐནဎ◷霷逍鱱晽쇔బ欅祚ꍹḯ揹㎂ᛈㅫ횤兠멊బ欅࢒鲢ḯ揹㎂ᛈㅫ횤兠멊ũઞ뀵嵙汍ൕ凖ꤢ쏟뒠"
            java.lang.String r1 = m2087(r2, r1)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0466
            r2 = 14
            goto L_0x0467
        L_0x02ea:
            long r1 = android.os.SystemClock.currentThreadTimeMillis()
            int r1 = (r1 > r9 ? 1 : (r1 == r9 ? 0 : -1))
            int r1 = r1 + 10
            java.lang.String r2 = "❮䟁ᰠ꿖湄匭倬ﳟ䅏ༀঅ"
            java.lang.String r1 = m2087(r2, r1)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0466
            r2 = 33
            goto L_0x0467
        L_0x0306:
            int r1 = android.view.ViewConfiguration.getScrollBarFadeDuration()
            int r1 = r1 >> 16
            r2 = 46957(0xb76d, float:6.5801E-41)
            int r2 = r2 - r1
            java.lang.String r1 = "伮⇔楄銶?ι䳰㷋敀꺺"
            java.lang.String r1 = m2091(r1, r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0466
            r2 = r17
            goto L_0x0467
        L_0x0324:
            r1 = 43067(0xa83b, float:6.035E-41)
            int r2 = android.view.View.MeasureSpec.getMode(r4)
            int r2 = r2 + r1
            java.lang.String r1 = "伮ὸ랲د빕횖ໞꔍ?疜균엷簳鑦첥擣鬭㍪殞菂㨣剃誊⋓"
            java.lang.String r1 = m2091(r1, r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0466
            r2 = 9
            goto L_0x0467
        L_0x0340:
            int r1 = android.view.ViewConfiguration.getLongPressTimeout()
            int r1 = r1 >> 16
            int r1 = 10 - r1
            java.lang.String r2 = "❮䟁딃벹峘䰈遀厤䓩䕖"
            java.lang.String r1 = m2087(r2, r1)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0466
            r2 = 32
            goto L_0x0467
        L_0x035c:
            long r1 = android.os.SystemClock.currentThreadTimeMillis()
            int r1 = (r1 > r9 ? 1 : (r1 == r9 ? 0 : -1))
            int r3 = r3 - r1
            java.lang.String r1 = "࢒鲢ḯ揹㎂ᛈㅫ횤兠멊ᔲ犭遀厤蘝佇륐梙毼⌧텫"
            java.lang.String r1 = m2087(r1, r3)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0466
            int r0 = f1266
            int r0 = r0 + r12
            int r0 = r0 % 128
            f1265 = r0
            r2 = r11
            goto L_0x0467
        L_0x037d:
            int r1 = android.graphics.drawable.Drawable.resolveOpacity(r4, r4)
            int r1 = r1 + r2
            java.lang.String r2 = "࢒鲢ḯ揹㎂ᛈㅫ횤兠멊ũઞ뀵嵙汍ൕ凖ꤢ쏟뒠"
            java.lang.String r1 = m2087(r2, r1)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0466
            r2 = 13
            goto L_0x0467
        L_0x0396:
            r1 = 50273(0xc461, float:7.0447E-41)
            int r2 = android.widget.ExpandableListView.getPackedPositionGroup(r13)
            int r1 = r1 - r2
            java.lang.String r2 = "伴譇쟳ȅ庰髖할ᆤ"
            java.lang.String r1 = m2091(r2, r1)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0466
            int r0 = f1266
            int r0 = r0 + 69
            int r0 = r0 % 128
            f1265 = r0
            r2 = 25
            goto L_0x0467
        L_0x03ba:
            long r3 = android.os.SystemClock.currentThreadTimeMillis()
            int r1 = (r3 > r9 ? 1 : (r3 == r9 ? 0 : -1))
            int r1 = 58 - r1
            java.lang.String r3 = "谱齂襨滚퐟덦鋬㺟䑠㯟䝕㘽⽗⵫熂썸ഐནဎ◷霷逍鱱晽쇔బ欅䧋ꚺ䎎罖警旔줽❮䟁猆熖ꚺ䎎罖警⌊⌊뀵嵙汍ൕ凖ꤢ쏟뒠"
            java.lang.String r1 = m2087(r3, r1)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0466
            goto L_0x0467
        L_0x03d4:
            int r1 = android.view.ViewConfiguration.getTouchSlop()
            int r1 = r1 >> 8
            int r12 = r12 - r1
            java.lang.String r1 = "❮䟁헽ᶿ쭬?굸"
            java.lang.String r1 = m2087(r1, r12)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0466
            r2 = 31
            goto L_0x0467
        L_0x03ef:
            int r1 = android.os.Process.getThreadPriority(r4)
            r2 = 20
            int r1 = r1 + r2
            r2 = 6
            int r1 = r1 >> r2
            r2 = 41399(0xa1b7, float:5.8012E-41)
            int r2 = r2 - r1
            java.lang.String r1 = "伴ౌꨴ짞枚蕙"
            java.lang.String r1 = m2091(r1, r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0466
            int r0 = f1266
            int r0 = r0 + 65
            int r0 = r0 % 128
            f1265 = r0
            r2 = 35
            goto L_0x0467
        L_0x0417:
            int r1 = android.text.TextUtils.getCapsMode(r6, r4, r4)
            int r1 = r1 + 28703
            java.lang.String r2 = "伦㼜꼏ὓ轾羋忟쿩븑⸂鹑๡ﺝ溥?仕㴚괠ᵎ赬綉"
            java.lang.String r1 = m2091(r2, r1)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0466
            r2 = 21
            goto L_0x0467
        L_0x0430:
            int r1 = android.view.ViewConfiguration.getTouchSlop()
            int r1 = r1 >> 8
            int r1 = r1 + 20509
            java.lang.String r2 = "伮Ἤ뽔ྲྀ?꾙翀쿮鸛渠㸪蹸幱⺟ﺠ仅ụ봬െ?굏綕춺鷅淙㰁谸屚Ɽﲊ䲢Შ"
            java.lang.String r1 = m2091(r2, r1)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0466
            r2 = r18
            goto L_0x0467
        L_0x044b:
            int r1 = android.text.TextUtils.lastIndexOf(r6, r5)
            r2 = 26
            int r5 = 26 - r1
            java.lang.String r1 = "钹ṫ࢒鲢ḯ揹㎂ᛈㅫ횤兠멊ᔲ犭遀厤蘝佇륐梙毼篕﷟쯇⣷ؕꝝ"
            java.lang.String r1 = m2087(r1, r5)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0466
            r2 = r20
            goto L_0x0467
        L_0x0466:
            r2 = -1
        L_0x0467:
            switch(r2) {
                case 0: goto L_0x04c9;
                case 1: goto L_0x04c6;
                case 2: goto L_0x04c3;
                case 3: goto L_0x04c0;
                case 4: goto L_0x04bd;
                case 5: goto L_0x04bd;
                case 6: goto L_0x04ba;
                case 7: goto L_0x04ba;
                case 8: goto L_0x04b7;
                case 9: goto L_0x04b4;
                case 10: goto L_0x04b1;
                case 11: goto L_0x04ae;
                case 12: goto L_0x04ab;
                case 13: goto L_0x04a8;
                case 14: goto L_0x04a8;
                case 15: goto L_0x04a5;
                case 16: goto L_0x04a2;
                case 17: goto L_0x049f;
                case 18: goto L_0x049c;
                case 19: goto L_0x049c;
                case 20: goto L_0x0499;
                case 21: goto L_0x0496;
                case 22: goto L_0x0493;
                case 23: goto L_0x0490;
                case 24: goto L_0x048d;
                case 25: goto L_0x048a;
                case 26: goto L_0x0487;
                case 27: goto L_0x0484;
                case 28: goto L_0x0481;
                case 29: goto L_0x047e;
                case 30: goto L_0x047b;
                case 31: goto L_0x0478;
                case 32: goto L_0x0475;
                case 33: goto L_0x0472;
                case 34: goto L_0x046f;
                case 35: goto L_0x046c;
                default: goto L_0x046a;
            }
        L_0x046a:
            r0 = 0
            return r0
        L_0x046c:
            java.lang.Class<tv.superawesome.sdk.publisher.SAEvent> r0 = tv.superawesome.sdk.publisher.SAEvent.class
            return r0
        L_0x046f:
            java.lang.Class<tv.superawesome.sdk.publisher.SABannerAd> r0 = tv.superawesome.sdk.publisher.SABannerAd.class
            return r0
        L_0x0472:
            java.lang.Class<tv.superawesome.sdk.publisher.SAInterface> r0 = tv.superawesome.sdk.publisher.SAInterface.class
            return r0
        L_0x0475:
            java.lang.Class<tv.superawesome.lib.samodelspace.saad.SAResponse> r0 = tv.superawesome.lib.samodelspace.saad.SAResponse.class
            return r0
        L_0x0478:
            java.lang.Class<tv.superawesome.lib.samodelspace.saad.SAMedia> r0 = tv.superawesome.lib.samodelspace.saad.SAMedia.class
            return r0
        L_0x047b:
            java.lang.Class<tv.superawesome.lib.samodelspace.saad.SADetails> r0 = tv.superawesome.lib.samodelspace.saad.SADetails.class
            return r0
        L_0x047e:
            java.lang.Class<tv.superawesome.lib.samodelspace.saad.SACreativeFormat> r0 = tv.superawesome.lib.samodelspace.saad.SACreativeFormat.class
            return r0
        L_0x0481:
            java.lang.Class<tv.superawesome.lib.samodelspace.saad.SACreative> r0 = tv.superawesome.lib.samodelspace.saad.SACreative.class
            return r0
        L_0x0484:
            java.lang.Class<tv.superawesome.lib.samodelspace.saad.SAAd> r0 = tv.superawesome.lib.samodelspace.saad.SAAd.class
            return r0
        L_0x0487:
            java.lang.Class<tv.superawesome.lib.samodelspace.vastad.SAVASTMedia> r0 = tv.superawesome.lib.samodelspace.vastad.SAVASTMedia.class
            return r0
        L_0x048a:
            java.lang.Class<tv.superawesome.lib.samodelspace.vastad.SAVASTAd> r0 = tv.superawesome.lib.samodelspace.vastad.SAVASTAd.class
            return r0
        L_0x048d:
            java.lang.Class<tv.superawesome.lib.sawebplayer.SAWebPlayer> r0 = tv.superawesome.lib.sawebplayer.SAWebPlayer.class
            return r0
        L_0x0490:
            java.lang.Class<tv.superawesome.lib.sawebplayer.SAWebView> r0 = tv.superawesome.lib.sawebplayer.SAWebView.class
            return r0
        L_0x0493:
            java.lang.Class<tv.superawesome.sdk.publisher.managed.AdViewJavaScriptBridge$Listener> r0 = tv.superawesome.sdk.publisher.managed.AdViewJavaScriptBridge.Listener.class
            return r0
        L_0x0496:
            java.lang.Class<tv.superawesome.sdk.publisher.managed.AdViewJavaScriptBridge> r0 = tv.superawesome.sdk.publisher.managed.AdViewJavaScriptBridge.class
            return r0
        L_0x0499:
            java.lang.Class<tv.superawesome.sdk.publisher.managed.SACustomWebView> r0 = tv.superawesome.sdk.publisher.managed.SACustomWebView.class
            return r0
        L_0x049c:
            java.lang.Class<tv.superawesome.sdk.publisher.managed.SAManagedAdActivity> r0 = tv.superawesome.sdk.publisher.managed.SAManagedAdActivity.class
            return r0
        L_0x049f:
            java.lang.Class<tv.superawesome.sdk.publisher.managed.SAManagedAdView> r0 = tv.superawesome.sdk.publisher.managed.SAManagedAdView.class
            return r0
        L_0x04a2:
            java.lang.Class<tv.superawesome.sdk.publisher.video.AdVideoPlayerControllerView> r0 = tv.superawesome.sdk.publisher.video.AdVideoPlayerControllerView.class
            return r0
        L_0x04a5:
            java.lang.Class<tv.superawesome.sdk.publisher.videoPlayer.VideoPlayerController> r0 = tv.superawesome.sdk.publisher.videoPlayer.VideoPlayerController.class
            return r0
        L_0x04a8:
            java.lang.Class<tv.superawesome.sdk.publisher.videoPlayer.VideoPlayerActivity> r0 = tv.superawesome.sdk.publisher.videoPlayer.VideoPlayerActivity.class
            return r0
        L_0x04ab:
            java.lang.Class<tv.superawesome.sdk.publisher.videoPlayer.IVideoPlayerController$Listener> r0 = tv.superawesome.sdk.publisher.videoPlayer.IVideoPlayerController.Listener.class
            return r0
        L_0x04ae:
            java.lang.Class<tv.superawesome.sdk.publisher.videoPlayer.IVideoPlayerController> r0 = tv.superawesome.sdk.publisher.videoPlayer.IVideoPlayerController.class
            return r0
        L_0x04b1:
            java.lang.Class<tv.superawesome.sdk.publisher.videoPlayer.IVideoPlayerControllerView$Listener> r0 = tv.superawesome.sdk.publisher.videoPlayer.IVideoPlayerControllerView.Listener.class
            return r0
        L_0x04b4:
            java.lang.Class<tv.superawesome.sdk.publisher.videoPlayer.IVideoPlayerControllerView> r0 = tv.superawesome.sdk.publisher.videoPlayer.IVideoPlayerControllerView.class
            return r0
        L_0x04b7:
            java.lang.Class<tv.superawesome.sdk.publisher.videoPlayer.IVideoPlayer> r0 = tv.superawesome.sdk.publisher.videoPlayer.IVideoPlayer.class
            return r0
        L_0x04ba:
            java.lang.Class<tv.superawesome.sdk.publisher.SAVideoActivity> r0 = tv.superawesome.sdk.publisher.SAVideoActivity.class
            return r0
        L_0x04bd:
            java.lang.Class<tv.superawesome.sdk.publisher.SAInterstitialAd> r0 = tv.superawesome.sdk.publisher.SAInterstitialAd.class
            return r0
        L_0x04c0:
            java.lang.Class<tv.superawesome.sdk.publisher.SAVideoAd> r0 = tv.superawesome.sdk.publisher.SAVideoAd.class
            return r0
        L_0x04c3:
            java.lang.Class<tv.superawesome.sdk.publisher.SAVideoClick> r0 = tv.superawesome.sdk.publisher.SAVideoClick.class
            return r0
        L_0x04c6:
            java.lang.Class<tv.superawesome.sdk.publisher.videoPlayer.IVideoPlayer$Listener> r0 = tv.superawesome.sdk.publisher.videoPlayer.IVideoPlayer.Listener.class
            return r0
        L_0x04c9:
            java.lang.Class<tv.superawesome.sdk.publisher.AwesomeAds> r0 = tv.superawesome.sdk.publisher.AwesomeAds.class
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.cf.m2093(java.lang.String):java.lang.Class");
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v1, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v5, resolved type: char[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v6, resolved type: java.lang.String} */
    /* JADX WARNING: Failed to insert additional move for type inference */
    /* JADX WARNING: Multi-variable type inference failed */
    /* renamed from: ﾒ  reason: contains not printable characters */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static java.lang.String m2091(java.lang.String r6, int r7) {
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
            long r4 = f1267     // Catch:{ all -> 0x002d }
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
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.cf.m2091(java.lang.String, int):java.lang.String");
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v1, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v5, resolved type: char[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v6, resolved type: java.lang.String} */
    /* JADX WARNING: Failed to insert additional move for type inference */
    /* JADX WARNING: Multi-variable type inference failed */
    /* renamed from: ﻛ  reason: contains not printable characters */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static java.lang.String m2087(java.lang.String r12, int r13) {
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
            char r11 = f1271     // Catch:{ all -> 0x005b }
            int r10 = r10 + r11
            r9 = r9 ^ r10
            int r10 = r8 >>> 5
            char r11 = f1270     // Catch:{ all -> 0x005b }
            int r10 = r10 + r11
            r9 = r9 ^ r10
            int r7 = r7 - r9
            char r7 = (char) r7     // Catch:{ all -> 0x005b }
            r3[r5] = r7     // Catch:{ all -> 0x005b }
            int r9 = r7 + r4
            int r10 = r7 << 4
            char r11 = f1269     // Catch:{ all -> 0x005b }
            int r10 = r10 + r11
            r9 = r9 ^ r10
            int r7 = r7 >>> 5
            char r10 = f1268     // Catch:{ all -> 0x005b }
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
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.cf.m2087(java.lang.String, int):java.lang.String");
    }
}
