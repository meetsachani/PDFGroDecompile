package com.ironsource.adqualitysdk.sdk.i;

import android.app.Activity;
import android.graphics.Color;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import androidx.datastore.preferences.protobuf.DescriptorProtos$Edition;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.chartboost.sdk.Chartboost;
import com.chartboost.sdk.ChartboostDelegate;
import com.chartboost.sdk.InPlay.CBInPlay;
import com.chartboost.sdk.Model.CBError;
import com.chartboost.sdk.a;
import com.chartboost.sdk.g;
import com.ironsource.adqualitysdk.sdk.i.bg;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class bk extends bg {

    /* renamed from: ﻐ  reason: contains not printable characters */
    private static long f848 = 6250170775138319752L;

    /* renamed from: ﻛ  reason: contains not printable characters */
    private static int f849 = 0;

    /* renamed from: ｋ  reason: contains not printable characters */
    private static char[] f850 = null;

    /* renamed from: ﾇ  reason: contains not printable characters */
    private static int f851 = 1;

    /* renamed from: ﾒ  reason: contains not printable characters */
    private static long f852 = 4025454710350715304L;

    public class e extends ChartboostDelegate implements hg<ChartboostDelegate> {

        /* renamed from: ﺙ  reason: contains not printable characters */
        private static int f862 = 0;

        /* renamed from: ﻏ  reason: contains not printable characters */
        private static int f863 = 1;

        /* renamed from: ﻛ  reason: contains not printable characters */
        private static long f864 = 2331273901551709967L;

        /* renamed from: ﾇ  reason: contains not printable characters */
        private static char[] f865;

        /* renamed from: ｋ  reason: contains not printable characters */
        private ch f867;

        /* renamed from: ﾒ  reason: contains not printable characters */
        private ChartboostDelegate f868;

        static {
            char[] cArr = new char[1261];
            ByteBuffer.wrap("\u0012¸ýÌß¤®³¹ÒÎýjðu\bD)W;&#1]\u0000N\u0013{âÍaÝÛ¬¿¿¯ÄhÎ{÷JÞU\u0018$\u001f7*\u0006-\u0011Jà^óRÂz­q½£nµyÛH×[õ*ì5\u0012\u0000CïgÞÍ_¼H«)5\u0006x\u000bgóVÒEÀ4Ø#¦\u0012µ\u0001ðßÏ ¾n­DT?z5i\fX3Gï6æ%Ô\u0014ß\u0003£ò¨á©Ð¿¯hnX|Nk Z,I\u000e8\u0017'é`åÁ¾Ù­ùÜîËúé \u0018­\u0007U6t%fT~C\u0000r\u0013a&\"¿<¯ÞßÍãüùë¯\u001a\t­8¹'EVzEltac\u0001\u00055°=ß1ÏßþÓíì\u001cðø_\u0017{&c5CDTS5b)q\u001a\u0017ï®Î½ÜÌÄÛºê©ù\b'7<FeUYdCs\u0010$\u001d \u0007¿ÎÎæÝôìÀû¿\n©\u0019µ(GWtfruDR<¢0±\u0012À\u000bßõ\u0000CïgÞÍ_¼H«)5\u0006x\u000bgóVÒEÀ4Ø#¦\u0012µ\u0001ðßÏ ¾y­E_\u000ez0i\u001bX\u001aGï6æ%×\u0014ú\u0003¬ò¥áÐ¿¯yu_|Sk(Z4\u0000CïgÞÍ_¼H«)5\u0006x\u000bgóVÒEÀ4Ø#¦\u0012µ\u0001ðßÏ ¾y­E_\tz5i\u0007X\u0004Gã6Ü%Ê\u0014Ç\u0003§ò£áÐ¿¯yuJ|V\u0000CïgÞÍ_¼H«)5\u0006x\u000bgóVÒEÀ4Ø#¦\u0012µ\u0001ðßÏ ¾y­E_\tz5i\u0001X\u0014Gí6Ü%Ê\u0014Ç\u0003§ò£áÐ¿¯yuJ|VìC\u0003g2!_PHG)v5e\u0006\u000bóºÒ©ÀØØÏ¦þµí\u001c3# RyAEp_g\u000e0\u001b´\u0007«êÚôÉÝøúï¬\u001e¥\r<SCyrua_S(¶4`¾Q¦B3$ð\u0015ì\u0006ß÷Òè*Ù\u000bÊ\u0019»\u0001¬lY]PC@ù1 \"\u0013\u0004ÐõïæÜ×ÞÈ3¹)ª\t\u000fR}fnM_S0U §\u0011±\u0002óäùÕàÆÒ\u0000CïgÞÍ_¼H«)5\u0006x\u000bgóVÒEÀ4Ø#¦\u0012µ\u0001ðßÏ ¾n­DT?z5i\fX%Gã6ä%Ñ\u0014Ö\u0003±ò¥á­Ð¿¯h][|Jk:°À_änü}Ü\fË\u001bª*¶9È×pæQõC[%¢6±\u0003@\u0007o\u0019£\u000eú\u001dÆ,Ü;Ê»Ùè÷`[H¤B³$B\u0013Q\u0013`\u001c\u000f\u000e9Ö®ç¶ôà£ü°ÏAÂ^:o\u001b|\t\r\u0011\u001ao+|8IÉMæSöé§¥²öCüPÅaú~&\u000f/\u001c\u001d-\u0016:jËaØdéIE¡§´ERó\u0000CïgÞÍ_¼H«)5\u0006x\u000bgóVÒEÀ4Ø#¦\u0012µ\u0001ðßÏ ¾y­E_\fz8i\u0001X\u001bGÒ6ú%è\u0014Ü\u0003£òµá­Ð¿¯h][|Jk:àgÄVÜEü4ë#\u0012\u0001¥ð¨ïPÞqÍc¼{«\u0005\u0016#x'W9G6Ú%æ\u0014ü\u0003­òá¸Ð¹ÏL¾E­t]\u000ez\u0000i&X\r7-'Þ\u0016Ì\u0000CïgÞÍ_¼H«)5\u0006x\u000bgóVÒEÀ4Ø#¦\u0012µ\u0001ðßÏ ¾y­E_\tz5i\u0007X\u0004Gã6Ø%Ë\u0014Á\u0003§òáÐ¿\u0000CïgÞÍ_¼H«)5\u0006x\u000bgóVÒEÀ4Ø#¦\u0012µ\u0001ðßÏ ¾y­E_\tz5i\u0001X\u0014Gí6Ø%Ë\u0014Á\u0003§òáÐ¿\u0000CïgÞÍ_¼H«)5\u0006x\u000bgóVÒEÀ4Ø#¦\u0012µ\u0001ðßÏ ¾y­E_\u000ez0i\u001bX\u0007Gê6ô%Ý\u0014þ\u0003­ò£áÐ®¿¯}o§q@S»\"¬5Í\u0004Ñ\u0017âæïù\u0017È6Û$ª<½BQdn`A~QÄ 3¡\u0002»\u0015èäÜ÷åÆÿÙ6¨\u001e»\u00122ElZvNo!Y1\u0000\u0013¬âµ\u0000CïgÞÍ_¼H«)5\u0006x\u000bgóVÒEÀ4Ø#¦\u0012µ\u0001ðßÏ ¾y­E_\u001az8i\u001dX\u0004Gã6Ö%È\u0014Ú\u0003¡òºá¦Ð¿¯NsE|\\k Z*I\n8\u0017'ñ\u0016ý\u0005ÌôÜ\u0000dïfÞzÍ}¼]«>)\fx;gëVÿEÆ4ß#\u0012½\u0001ð³ßÏ`¾{­EI'z8i\u001cX\u001eGé6ûU]ºyaAéVþ7Ï+Ü\u0018-\u00152í\u0003Ì\u0010ÞaÆv¸G«T¥>ëpøZÉJÞ!/+<\u0012\r-\u0012ñcøpÊAÁV½§¶´¬êúrËpØQ)A>3\u000f\u0010\u001c\u0010m\frþCå\u0000CïgÞÍ_¼H«)5\u0006x\u000bgóVÒEÀ4Ø#¦\u0012µ\u0001ðßÏ ¾y­E_\tz8i\u000bX\u001fGã6Ç%Á\u0014Ä\u0003£ò£áÐ¿¯[uO|_k&\u0000CïgÞÍ_¼H«)5\u0006x\u000bgóVÒEÀ4Ø#¦\u0012µ\u0001ðßÏ ¾y­E_\fz8i\u0001X\u001bGÒ6ú%è\u0014Ü\u0003£òµá²Ð¿¯lnO|_k-Z\u000eI\u000e8\u0012'à\u0016û\u0000CïgÞÍ_¼H«)5\u0006x\u000bgóVÒEÀ4Ø#¦\u0012µ\u0001ðßÏ ¾y­E_\u000ez0i\u001bX\u001aGï6æ%×\u0014á\u0003§ò¦áÐ¿¯hx}|Sk-Z=I\bÒX=|\fd\u001fDnSy2H.[\u001dª\u0010µèÉÛæÃñ½À®Ó\"\r\u001d;lb^NDY\u0012¨.»\u001c\u001føäÜ÷ÚÆßÑ¸ ¸3\u0002m}@Ln_T®D¹=\u0000CïgÞÍ_¼H«)5\u0006x\u000bgóVÒEÀ4Ø#¦\u0012µ\u0001ðßÏ ¾y­E_\tz5i\u0001X\u0014Gí6Ç%Á\u0014Ä\u0003£ò£áÐ¿¯[uO|_k&\u0000CïgÞÍ_¼H«)5\u0006x\u000bgóVÒEÀ4Ø#¦\u0012µ\u0001ðßÏ ¾y­E_\tz6i\u0005X\u0007Gê6ð%Ð\u0014Ö\u0003ò´áÐ¿¯iyO|lk Z<I\u00028\u0019\u0000CïgÞÍ_¼H«)5\u0006x\u000bgóVÒEÀ4Ø#¦\u0012µ\u0001ðßÏ ¾y­E_\u000ez0i\u001bX\u0007Gê6ô%Ý\u0014á\u0003§ò¦áÐ¿¯hx}|Sk-Z=I\bìv\u0003R2J!jP}G\u001cv\u0000e3>Æºç©õØíÏþíµ\u001c±3¯#\u0015R_Appbg\u0013(4´1«ÃÚÌÉðøÿï¡\u001e\r±<¿S¤\u0000CïgÞÍ_¼H«)5\u0006x\u000bgóVÒEÀ4Ø#¦\u0012µ\u0001ðßÏ ¾y­E_\tz8i\u000bX\u001fGã6Ü%Ê\u0014ã\u0003®ò°á\u0000CïgÞÍ_¼H«)5\u0006x\u000bgóVÒEÀ4Ø#¦\u0012µ\u0001ðßÏ ¾y­E_\fz8i\u0001X\u001bGÒ6ú%è\u0014Ü\u0003£òµá©Ð¿®¯a}R\t\ræ)×1Ä\u0011µ\u0006¢g{HqEn½_L=*è\u001bû\bÎùÊÖÔÆn·7¤\u000b\u0011Msy`OQMN¡?º,\u001d\nöûú".getBytes("ISO-8859-1")).asCharBuffer().get(cArr, 0, 1261);
            f865 = cArr;
        }

        public e(ChartboostDelegate chartboostDelegate, ch chVar) {
            this.f868 = chartboostDelegate;
            this.f867 = chVar;
        }

        /* renamed from: ｋ  reason: contains not printable characters */
        private ChartboostDelegate m1210() {
            int i = f863 + Sdk$SDKError.Reason.INVALID_RI_ENDPOINT_VALUE;
            f862 = i % 128;
            if (i % 2 == 0) {
                return this.f868;
            }
            throw null;
        }

        /* renamed from: ﾇ  reason: contains not printable characters */
        private static String m1211(int i, int i2, char c) {
            String str;
            synchronized (a.f90) {
                try {
                    char[] cArr = new char[i];
                    a.f91 = 0;
                    while (true) {
                        int i3 = a.f91;
                        if (i3 < i) {
                            cArr[i3] = (char) ((int) ((((long) f865[i2 + i3]) ^ (((long) i3) * f864)) ^ ((long) c)));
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

        public void didCacheInPlay(String str) {
            f862 = (f863 + 103) % 128;
            bk.this.m1017(this, this.f867, m1211(TextUtils.indexOf("", '0', 0, 0) + 34, (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 1157, (char) (ViewConfiguration.getMaximumDrawingCacheSize() >> 24)).intern(), str);
            ChartboostDelegate chartboostDelegate = this.f868;
            if (chartboostDelegate != null) {
                int i = f862 + 91;
                f863 = i % 128;
                int i2 = i % 2;
                chartboostDelegate.didCacheInPlay(str);
                if (i2 == 0) {
                    throw null;
                }
            }
        }

        public void didCacheInterstitial(String str) {
            f863 = (f862 + 89) % 128;
            bk.this.m1017(this, this.f867, m1211(TextUtils.indexOf("", '0', 0) + 40, (ViewConfiguration.getKeyRepeatTimeout() >> 16) + 88, (char) ((Process.myTid() >> 22) + 24742)).intern(), str);
            ChartboostDelegate chartboostDelegate = this.f868;
            if (chartboostDelegate != null) {
                f863 = (f862 + 1) % 128;
                chartboostDelegate.didCacheInterstitial(str);
                f863 = (f862 + 95) % 128;
            }
        }

        public void didCacheMoreApps(String str) {
            f862 = (f863 + 91) % 128;
            bk.this.m1017(this, this.f867, m1211(Color.blue(0) + 35, KeyEvent.getDeadChar(0, 0) + TTAdConstant.VIDEO_INFO_CODE, (char) ((ViewConfiguration.getMaximumFlingVelocity() >> 16) + 45187)).intern(), str);
            ChartboostDelegate chartboostDelegate = this.f868;
            if (chartboostDelegate != null) {
                int i = f863 + 21;
                f862 = i % 128;
                int i2 = i % 2;
                chartboostDelegate.didCacheMoreApps(str);
                if (i2 != 0) {
                    int i3 = 36 / 0;
                }
                f862 = (f863 + 109) % 128;
            }
        }

        public void didCacheRewardedVideo(String str) {
            bk.this.m1017(this, this.f867, m1211(40 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)), 831 - Color.argb(0, 0, 0, 0), (char) (1 - (SystemClock.currentThreadTimeMillis() > -1 ? 1 : (SystemClock.currentThreadTimeMillis() == -1 ? 0 : -1)))).intern(), str);
            ChartboostDelegate chartboostDelegate = this.f868;
            if (chartboostDelegate != null) {
                f862 = (f863 + 117) % 128;
                chartboostDelegate.didCacheRewardedVideo(str);
                f863 = (f862 + 85) % 128;
            }
        }

        public void didClickInterstitial(String str) {
            f862 = (f863 + 33) % 128;
            bk.this.m1017(this, this.f867, m1211(TextUtils.indexOf("", '0', 0) + 40, TextUtils.getOffsetAfter("", 0) + 251, (char) (ViewConfiguration.getMaximumFlingVelocity() >> 16)).intern(), str);
            ChartboostDelegate chartboostDelegate = this.f868;
            if (chartboostDelegate != null) {
                int i = f863 + 101;
                f862 = i % 128;
                int i2 = i % 2;
                chartboostDelegate.didClickInterstitial(str);
                if (i2 != 0) {
                    throw null;
                }
            }
        }

        public void didClickMoreApps(String str) {
            f862 = (f863 + 31) % 128;
            bk.this.m1017(this, this.f867, m1211((ViewConfiguration.getPressedStateDuration() >> 16) + 35, 600 - KeyEvent.getDeadChar(0, 0), (char) TextUtils.getOffsetBefore("", 0)).intern(), str);
            ChartboostDelegate chartboostDelegate = this.f868;
            if (chartboostDelegate != null) {
                f863 = (f862 + 113) % 128;
                chartboostDelegate.didClickMoreApps(str);
            }
            f862 = (f863 + 71) % 128;
        }

        public void didClickRewardedVideo(String str) {
            f862 = (f863 + 75) % 128;
            bk.this.m1017(this, this.f867, m1211(40 - Gravity.getAbsoluteGravity(0, 0), ExpandableListView.getPackedPositionType(0) + DescriptorProtos$Edition.EDITION_PROTO2_VALUE, (char) Drawable.resolveOpacity(0, 0)).intern(), str);
            ChartboostDelegate chartboostDelegate = this.f868;
            if (chartboostDelegate != null) {
                int i = f862 + 3;
                f863 = i % 128;
                int i2 = i % 2;
                chartboostDelegate.didClickRewardedVideo(str);
                if (i2 == 0) {
                    throw null;
                }
            }
            int i3 = f862 + 7;
            f863 = i3 % 128;
            if (i3 % 2 == 0) {
                throw null;
            }
        }

        public void didCloseInterstitial(String str) {
            f862 = (f863 + 67) % 128;
            bk.this.m1017(this, this.f867, m1211(38 - ExpandableListView.getPackedPositionChild(0), MotionEvent.axisFromString("") + Sdk$SDKError.Reason.INVALID_ADUNIT_BID_PAYLOAD_VALUE, (char) (ViewConfiguration.getKeyRepeatDelay() >> 16)).intern(), str);
            ChartboostDelegate chartboostDelegate = this.f868;
            if (chartboostDelegate != null) {
                chartboostDelegate.didCloseInterstitial(str);
                f862 = (f863 + 19) % 128;
            }
        }

        public void didCloseMoreApps(String str) {
            f862 = (f863 + 53) % 128;
            bk.this.m1017(this, this.f867, m1211(35 - Drawable.resolveOpacity(0, 0), View.resolveSize(0, 0) + 565, (char) (-16777216 - Color.rgb(0, 0, 0))).intern(), str);
            ChartboostDelegate chartboostDelegate = this.f868;
            if (chartboostDelegate != null) {
                chartboostDelegate.didCloseMoreApps(str);
                f862 = (f863 + 77) % 128;
            }
        }

        public void didCloseRewardedVideo(String str) {
            f863 = (f862 + 3) % 128;
            bk.this.m1017(this, this.f867, m1211(AndroidCharacter.getMirror('0') - 8, 957 - MotionEvent.axisFromString(""), (char) ((ViewConfiguration.getLongPressTimeout() >> 16) + 53787)).intern(), str);
            ChartboostDelegate chartboostDelegate = this.f868;
            if (chartboostDelegate != null) {
                int i = f863 + 81;
                f862 = i % 128;
                int i2 = i % 2;
                chartboostDelegate.didCloseRewardedVideo(str);
                if (i2 != 0) {
                    throw null;
                }
            }
            f863 = (f862 + 91) % 128;
        }

        public void didCompleteInterstitial(String str) {
            f863 = (f862 + 63) % 128;
            bk.this.m1017(this, this.f867, m1211(42 - (ViewConfiguration.getScrollDefaultDelay() >> 16), 331 - View.combineMeasuredStates(0, 0), (char) ((KeyEvent.getMaxKeyCode() >> 16) + 36825)).intern(), str);
            ChartboostDelegate chartboostDelegate = this.f868;
            if (chartboostDelegate != null) {
                chartboostDelegate.didCompleteInterstitial(str);
                f863 = (f862 + 99) % 128;
            }
        }

        public void didCompleteRewardedVideo(String str, int i) {
            f863 = (f862 + 3) % 128;
            bk.this.m1017(this, this.f867, m1211(View.getDefaultSize(0, 0) + 43, TextUtils.indexOf("", "", 0) + IronSourceError.ERROR_RV_SHOW_EXCEPTION, (char) (-1 - TextUtils.indexOf("", '0', 0, 0))).intern(), str, Integer.valueOf(i));
            ChartboostDelegate chartboostDelegate = this.f868;
            if (chartboostDelegate != null) {
                chartboostDelegate.didCompleteRewardedVideo(str, i);
            }
            int i2 = f863 + 105;
            f862 = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 79 / 0;
            }
        }

        public void didDismissInterstitial(String str) {
            f862 = (f863 + 117) % 128;
            bk.this.m1017(this, this.f867, m1211((SystemClock.currentThreadTimeMillis() > -1 ? 1 : (SystemClock.currentThreadTimeMillis() == -1 ? 0 : -1)) + 40, (ViewConfiguration.getKeyRepeatTimeout() >> 16) + 171, (char) (Process.myPid() >> 22)).intern(), str);
            ChartboostDelegate chartboostDelegate = this.f868;
            if (chartboostDelegate != null) {
                int i = f862 + 11;
                f863 = i % 128;
                int i2 = i % 2;
                chartboostDelegate.didDismissInterstitial(str);
                if (i2 == 0) {
                    throw null;
                }
            }
        }

        public void didDismissMoreApps(String str) {
            f863 = (f862 + 105) % 128;
            bk.this.m1017(this, this.f867, m1211(37 - ExpandableListView.getPackedPositionGroup(0), ExpandableListView.getPackedPositionChild(0) + 529, (char) (34980 - (ViewConfiguration.getZoomControlsTimeout() > 0 ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0 ? 0 : -1)))).intern(), str);
            ChartboostDelegate chartboostDelegate = this.f868;
            if (chartboostDelegate != null) {
                int i = f863 + 19;
                f862 = i % 128;
                int i2 = i % 2;
                chartboostDelegate.didDismissMoreApps(str);
                if (i2 != 0) {
                    throw null;
                }
            }
        }

        public void didDismissRewardedVideo(String str) {
            f863 = (f862 + 79) % 128;
            bk.this.m1017(this, this.f867, m1211(42 - (ViewConfiguration.getScrollBarSize() >> 8), 916 - Color.alpha(0), (char) (Process.myPid() >> 22)).intern(), str);
            ChartboostDelegate chartboostDelegate = this.f868;
            if (chartboostDelegate != null) {
                int i = f863 + 5;
                f862 = i % 128;
                int i2 = i % 2;
                chartboostDelegate.didDismissRewardedVideo(str);
                if (i2 != 0) {
                    int i3 = 65 / 0;
                }
            }
        }

        public void didDisplayInterstitial(String str) {
            f862 = (f863 + 93) % 128;
            bk.this.m1017(this, this.f867, m1211(40 - TextUtils.indexOf("", '0', 0, 0), 291 - (SystemClock.currentThreadTimeMillis() > -1 ? 1 : (SystemClock.currentThreadTimeMillis() == -1 ? 0 : -1)), (char) ((ViewConfiguration.getJumpTapTimeout() >> 16) + 60416)).intern(), str);
            ChartboostDelegate chartboostDelegate = this.f868;
            if (chartboostDelegate != null) {
                f862 = (f863 + 113) % 128;
                chartboostDelegate.didDisplayInterstitial(str);
            }
        }

        public void didDisplayMoreApps(String str) {
            f863 = (f862 + 63) % 128;
            bk.this.m1017(this, this.f867, m1211((ViewConfiguration.getKeyRepeatDelay() >> 16) + 37, (ViewConfiguration.getScrollBarSize() >> 8) + 635, (char) (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1))).intern(), str);
            ChartboostDelegate chartboostDelegate = this.f868;
            if (chartboostDelegate != null) {
                f863 = (f862 + 73) % 128;
                chartboostDelegate.didDisplayMoreApps(str);
            }
        }

        public void didDisplayRewardedVideo(String str) {
            f863 = (f862 + 33) % 128;
            bk.this.m1017(this, this.f867, m1211(42 - (ViewConfiguration.getLongPressTimeout() >> 16), KeyEvent.normalizeMetaState(0) + 1081, (char) View.getDefaultSize(0, 0)).intern(), str);
            ChartboostDelegate chartboostDelegate = this.f868;
            if (chartboostDelegate != null) {
                chartboostDelegate.didDisplayRewardedVideo(str);
            }
            f863 = (f862 + 19) % 128;
        }

        public void didFailToLoadInPlay(String str, CBError.CBImpressionError cBImpressionError) {
            f862 = (f863 + 3) % 128;
            bk.this.m1017(this, this.f867, m1211(Color.red(0) + 38, View.getDefaultSize(0, 0) + 1191, (char) ExpandableListView.getPackedPositionType(0)).intern(), str, cBImpressionError);
            ChartboostDelegate chartboostDelegate = this.f868;
            if (chartboostDelegate != null) {
                chartboostDelegate.didFailToLoadInPlay(str, cBImpressionError);
                f862 = (f863 + 77) % 128;
            }
        }

        public void didFailToLoadInterstitial(String str, CBError.CBImpressionError cBImpressionError) {
            f862 = (f863 + Sdk$SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE) % 128;
            bk.this.m1017(this, this.f867, m1211(44 - KeyEvent.normalizeMetaState(0), TextUtils.indexOf("", "", 0) + 127, (char) ((ViewConfiguration.getMaximumFlingVelocity() >> 16) + 63516)).intern(), str, cBImpressionError);
            ChartboostDelegate chartboostDelegate = this.f868;
            if (chartboostDelegate != null) {
                int i = f862 + 47;
                f863 = i % 128;
                int i2 = i % 2;
                chartboostDelegate.didFailToLoadInterstitial(str, cBImpressionError);
                if (i2 == 0) {
                    int i3 = 18 / 0;
                }
            }
        }

        public void didFailToLoadMoreApps(String str, CBError.CBImpressionError cBImpressionError) {
            bk.this.m1017(this, this.f867, m1211((Process.getElapsedCpuTime() > 0 ? 1 : (Process.getElapsedCpuTime() == 0 ? 0 : -1)) + 39, 487 - TextUtils.indexOf("", '0'), (char) (ViewConfiguration.getKeyRepeatDelay() >> 16)).intern(), str, cBImpressionError);
            ChartboostDelegate chartboostDelegate = this.f868;
            if (chartboostDelegate != null) {
                int i = f862 + Sdk$SDKError.Reason.INVALID_RI_ENDPOINT_VALUE;
                f863 = i % 128;
                int i2 = i % 2;
                chartboostDelegate.didFailToLoadMoreApps(str, cBImpressionError);
                if (i2 == 0) {
                    throw null;
                }
            }
            f862 = (f863 + 95) % 128;
        }

        public void didFailToLoadRewardedVideo(String str, CBError.CBImpressionError cBImpressionError) {
            f862 = (f863 + 75) % 128;
            bk.this.m1017(this, this.f867, m1211((KeyEvent.getMaxKeyCode() >> 16) + 45, (ExpandableListView.getPackedPositionForChild(0, 0) > 0 ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0 ? 0 : -1)) + 872, (char) (TextUtils.indexOf("", '0', 0) + 1)).intern(), str, cBImpressionError);
            ChartboostDelegate chartboostDelegate = this.f868;
            if (chartboostDelegate != null) {
                f862 = (f863 + 9) % 128;
                chartboostDelegate.didFailToLoadRewardedVideo(str, cBImpressionError);
            }
            f862 = (f863 + 5) % 128;
        }

        public void didFailToRecordClick(String str, CBError.CBClickError cBClickError) {
            bk.this.m1017(this, this.f867, m1211(View.MeasureSpec.getSize(0) + 39, (ViewConfiguration.getTouchSlop() >> 8) + 672, (char) ((ViewConfiguration.getScrollBarFadeDuration() >> 16) + 40676)).intern(), str, cBClickError);
            ChartboostDelegate chartboostDelegate = this.f868;
            if (chartboostDelegate != null) {
                int i = f862 + 67;
                f863 = i % 128;
                int i2 = i % 2;
                chartboostDelegate.didFailToRecordClick(str, cBClickError);
                if (i2 == 0) {
                    int i3 = 24 / 0;
                }
            }
            f862 = (f863 + 67) % 128;
        }

        public void didInitialize() {
            f863 = (f862 + 27) % 128;
            bk.this.m1017(this, this.f867, m1211(((byte) KeyEvent.getModifierMetaStateMask()) + 33, Color.alpha(0) + 1229, (char) (View.resolveSizeAndState(0, 0, 0) + 2382)).intern(), new Object[0]);
            ChartboostDelegate chartboostDelegate = this.f868;
            if (chartboostDelegate != null) {
                chartboostDelegate.didInitialize();
                f863 = (f862 + 77) % 128;
            }
        }

        public void didPauseClickForConfirmation(Activity activity) {
            f862 = (f863 + 65) % 128;
            bk.this.m1017(this, this.f867, m1211(Color.green(0) + 47, View.MeasureSpec.getMode(0) + IronSourceError.ERROR_NT_INSTANCE_LOAD_EMPTY_ADAPTER, (char) View.combineMeasuredStates(0, 0)).intern(), activity);
            ChartboostDelegate chartboostDelegate = this.f868;
            if (chartboostDelegate != null) {
                f862 = (f863 + 65) % 128;
                try {
                    chartboostDelegate.getClass().getDeclaredMethod(m1211(MotionEvent.axisFromString("") + 29, 757 - TextUtils.indexOf("", '0'), (char) (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1))).intern(), new Class[]{Activity.class}).invoke(this.f868, new Object[]{activity});
                    return;
                } catch (Throwable unused) {
                }
            }
            int i = f862 + 3;
            f863 = i % 128;
            if (i % 2 == 0) {
                throw null;
            }
        }

        public boolean shouldDisplayInterstitial(String str) {
            f862 = (f863 + Sdk$SDKError.Reason.TPAT_ERROR_VALUE) % 128;
            bk.this.m1017(this, this.f867, m1211(43 - TextUtils.lastIndexOf("", '0', 0), 44 - TextUtils.indexOf("", "", 0), (char) TextUtils.indexOf("", "", 0)).intern(), str);
            ChartboostDelegate chartboostDelegate = this.f868;
            if (chartboostDelegate == null) {
                return false;
            }
            boolean shouldDisplayInterstitial = chartboostDelegate.shouldDisplayInterstitial(str);
            int i = f862 + 103;
            f863 = i % 128;
            if (i % 2 != 0) {
                return shouldDisplayInterstitial;
            }
            throw null;
        }

        public boolean shouldDisplayMoreApps(String str) {
            f862 = (f863 + 15) % 128;
            bk.this.m1017(this, this.f867, m1211((SystemClock.currentThreadTimeMillis() > -1 ? 1 : (SystemClock.currentThreadTimeMillis() == -1 ? 0 : -1)) + 39, 447 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0 ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0 ? 0 : -1)), (char) (14794 - (Process.getElapsedCpuTime() > 0 ? 1 : (Process.getElapsedCpuTime() == 0 ? 0 : -1)))).intern(), str);
            ChartboostDelegate chartboostDelegate = this.f868;
            if (chartboostDelegate == null) {
                return false;
            }
            f862 = (f863 + 111) % 128;
            return chartboostDelegate.shouldDisplayMoreApps(str);
        }

        public boolean shouldDisplayRewardedVideo(String str) {
            bk.this.m1017(this, this.f867, m1211(45 - View.MeasureSpec.getMode(0), Color.rgb(0, 0, 0) + 16778002, (char) (21790 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)))).intern(), str);
            ChartboostDelegate chartboostDelegate = this.f868;
            if (chartboostDelegate != null) {
                f862 = (f863 + 81) % 128;
                return chartboostDelegate.shouldDisplayRewardedVideo(str);
            }
            f863 = (f862 + 93) % 128;
            return false;
        }

        public boolean shouldRequestInterstitial(String str) {
            bk.this.m1017(this, this.f867, m1211(44 - (ViewConfiguration.getScrollDefaultDelay() >> 16), View.resolveSize(0, 0), (char) ((ViewConfiguration.getMinimumFlingVelocity() >> 16) + 4859)).intern(), str);
            ChartboostDelegate chartboostDelegate = this.f868;
            if (chartboostDelegate != null) {
                f862 = (f863 + 107) % 128;
                return chartboostDelegate.shouldRequestInterstitial(str);
            }
            int i = f863 + 79;
            f862 = i % 128;
            if (i % 2 == 0) {
                return false;
            }
            throw null;
        }

        public boolean shouldRequestMoreApps(String str) {
            f862 = (f863 + 63) % 128;
            bk.this.m1017(this, this.f867, m1211(41 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)), ExpandableListView.getPackedPositionType(0) + 373, (char) (-1 - ExpandableListView.getPackedPositionChild(0))).intern(), str);
            ChartboostDelegate chartboostDelegate = this.f868;
            if (chartboostDelegate == null) {
                return false;
            }
            int i = f862 + 61;
            f863 = i % 128;
            if (i % 2 != 0) {
                return chartboostDelegate.shouldRequestMoreApps(str);
            }
            chartboostDelegate.shouldRequestMoreApps(str);
            throw null;
        }

        public void willDisplayVideo(String str) {
            f863 = (f862 + 61) % 128;
            bk.this.m1017(this, this.f867, m1211((ViewConfiguration.getMinimumFlingVelocity() >> 16) + 35, 1124 - (Process.getElapsedCpuTime() > 0 ? 1 : (Process.getElapsedCpuTime() == 0 ? 0 : -1)), (char) (Drawable.resolveOpacity(0, 0) + 60469)).intern(), str);
            ChartboostDelegate chartboostDelegate = this.f868;
            if (chartboostDelegate != null) {
                chartboostDelegate.willDisplayVideo(str);
            }
            f862 = (f863 + 103) % 128;
        }

        /* renamed from: ﻛ  reason: contains not printable characters */
        public final /* synthetic */ Object m1212() {
            f862 = (f863 + 41) % 128;
            ChartboostDelegate r0 = m1210();
            int i = f863 + 19;
            f862 = i % 128;
            if (i % 2 == 0) {
                return r0;
            }
            throw null;
        }
    }

    static {
        char[] cArr = new char[Sdk$SDKError.Reason.WEBVIEW_ERROR_VALUE];
        // fill-array-data instruction
        cArr[0] = 67;
        cArr[1] = -16928;
        cArr[2] = 31601;
        cArr[3] = 14570;
        cArr[4] = -2476;
        cArr[5] = -19510;
        cArr[6] = 29023;
        cArr[7] = 11991;
        cArr[8] = -5069;
        cArr[9] = -22084;
        cArr[10] = 26385;
        cArr[11] = 9403;
        cArr[12] = -7660;
        cArr[13] = -24703;
        cArr[14] = 23814;
        cArr[15] = 6801;
        cArr[16] = -9996;
        cArr[17] = -27023;
        cArr[18] = -20166;
        cArr[19] = 3225;
        cArr[20] = -13816;
        cArr[21] = -30317;
        cArr[22] = 18221;
        cArr[23] = 691;
        cArr[24] = -16346;
        cArr[25] = -24658;
        cArr[26] = 23882;
        cArr[27] = 6341;
        cArr[28] = 9619;
        cArr[29] = -26598;
        cArr[30] = 24201;
        cArr[31] = 7462;
        cArr[32] = -11360;
        cArr[33] = -27116;
        cArr[34] = 21633;
        cArr[35] = 2833;
        cArr[36] = -26037;
        cArr[37] = 10178;
        cArr[38] = -7851;
        cArr[39] = -23819;
        cArr[40] = 27724;
        cArr[41] = 10697;
        cArr[42] = -5287;
        cArr[43] = -19260;
        cArr[44] = 30241;
        cArr[45] = 13231;
        cArr[46] = -714;
        cArr[47] = -2370;
        cArr[48] = 19230;
        cArr[49] = -29305;
        cArr[50] = -12798;
        cArr[51] = 178;
        cArr[52] = 17711;
        cArr[53] = -30806;
        cArr[54] = -10204;
        cArr[55] = 6877;
        cArr[56] = 24438;
        cArr[57] = -28212;
        cArr[58] = -11697;
        cArr[59] = 5366;
        cArr[60] = 26999;
        cArr[61] = 20652;
        cArr[62] = -4862;
        cArr[63] = 11145;
        cArr[64] = 26627;
        cArr[65] = -22851;
        cArr[66] = -7374;
        cArr[67] = 8617;
        cArr[68] = 32291;
        cArr[69] = -17197;
        cArr[70] = -1677;
        cArr[71] = 14272;
        cArr[72] = 29761;
        cArr[73] = -19734;
        cArr[74] = -12444;
        cArr[75] = 3562;
        cArr[76] = 19055;
        cArr[77] = -30697;
        cArr[78] = -14717;
        cArr[79] = 796;
        cArr[80] = 16804;
        cArr[81] = -25027;
        cArr[82] = -9028;
        cArr[83] = 6445;
        cArr[84] = 22439;
        cArr[85] = -27559;
        cArr[86] = -11580;
        cArr[87] = 28493;
        cArr[88] = 3317;
        cArr[89] = -20100;
        cArr[90] = 30703;
        cArr[91] = 13379;
        cArr[92] = -1306;
        cArr[93] = -16532;
        cArr[94] = 32227;
        cArr[95] = 8829;
        cArr[96] = -8059;
        cArr[97] = -23273;
        cArr[98] = 27529;
        cArr[99] = 10240;
        cArr[100] = -4454;
        cArr[101] = -27845;
        cArr[102] = 20897;
        cArr[103] = 5679;
        cArr[104] = -11179;
        cArr[105] = -25913;
        cArr[106] = 24423;
        cArr[107] = 7629;
        cArr[108] = -15774;
        cArr[109] = -32521;
        cArr[110] = 17776;
        cArr[111] = 3047;
        cArr[112] = -14334;
        cArr[113] = -29049;
        cArr[114] = 99;
        cArr[115] = -16921;
        cArr[116] = 31613;
        cArr[117] = 14518;
        cArr[118] = -2493;
        cArr[119] = -19520;
        cArr[120] = 29009;
        cArr[121] = 11978;
        cArr[122] = -5068;
        cArr[123] = -22102;
        cArr[124] = 26431;
        cArr[125] = 9399;
        cArr[126] = -7661;
        cArr[127] = -24676;
        cArr[128] = 23902;
        cArr[129] = 6795;
        cArr[130] = -10012;
        cArr[131] = -27037;
        cArr[132] = 21438;
        cArr[133] = 4468;
        cArr[134] = -12603;
        cArr[135] = -29617;
        cArr[136] = 18897;
        cArr[137] = 1883;
        cArr[138] = -15175;
        cArr[139] = -32154;
        cArr[140] = 16275;
        cArr[141] = -742;
        cArr[142] = -17751;
        cArr[143] = 30725;
        cArr[144] = 13696;
        cArr[145] = -3318;
        cArr[146] = -20123;
        cArr[147] = 28411;
        cArr[148] = 11363;
        cArr[149] = -5647;
        cArr[150] = -22705;
        cArr[151] = 25798;
        cArr[152] = 8817;
        cArr[153] = -8229;
        cArr[154] = -25292;
        cArr[155] = 23201;
        cArr[156] = 6182;
        cArr[157] = -10831;
        cArr[158] = -27884;
        cArr[159] = 20625;
        cArr[160] = -27052;
        cArr[161] = 11259;
        cArr[162] = -4743;
        cArr[163] = -20768;
        cArr[164] = 24655;
        cArr[165] = 9670;
        cArr[166] = -6311;
        cArr[167] = -18228;
        cArr[168] = 31273;
        cArr[169] = 16316;
        cArr[170] = -3796;
        cArr[171] = -19799;
        cArr[172] = 21516;
        cArr[173] = -5709;
        cArr[174] = 12089;
        cArr[175] = 27815;
        cArr[176] = -24052;
        cArr[177] = -6254;
        cArr[178] = 9483;
        cArr[179] = 31362;
        cArr[180] = 10622;
        cArr[181] = -27455;
        cArr[182] = 21067;
        cArr[183] = 4565;
        cArr[184] = -8322;
        cArr[185] = -25888;
        cArr[186] = 22649;
        cArr[187] = 2032;
        cArr[188] = -15057;
        cArr[189] = -32635;
        cArr[190] = 19984;
        cArr[191] = 3480;
        cArr[192] = -13522;
        cArr[193] = -18779;
        cArr[194] = 29759;
        cArr[195] = 13247;
        cArr[196] = -30514;
        cArr[197] = 13639;
        cArr[198] = -3116;
        cArr[199] = -20360;
        cArr[200] = 32477;
        cArr[201] = 15191;
        cArr[202] = -1576;
        cArr[203] = -22970;
        cArr[204] = 25790;
        cArr[205] = 8492;
        cArr[206] = -4174;
        cArr[207] = -21445;
        cArr[208] = 27323;
        cArr[209] = 5900;
        cArr[210] = -10856;
        cArr[211] = -28158;
        cArr[212] = 20556;
        cArr[213] = 7910;
        cArr[214] = -9367;
        cArr[215] = -26116;
        cArr[216] = 18011;
        cArr[217] = 1228;
        cArr[218] = -16055;
        cArr[219] = -28724;
        cArr[220] = 1652;
        cArr[221] = -17410;
        cArr[222] = 32119;
        cArr[223] = 16072;
        cArr[224] = -4005;
        cArr[225] = -18982;
        cArr[226] = 30545;
        cArr[227] = 10463;
        cArr[228] = -5583;
        cArr[229] = -20556;
        cArr[230] = 24876;
        cArr[231] = 8888;
        cArr[232] = -7161;
        cArr[233] = -26177;
        cArr[234] = 23302;
        cArr[235] = 7303;
        cArr[236] = -8458;
        cArr[237] = -28548;
        cArr[238] = 21986;
        cArr[239] = 6015;
        cArr[240] = -14122;
        cArr[241] = 103;
        cArr[242] = -16915;
        cArr[243] = 31588;
        cArr[244] = 14555;
        cArr[245] = -2488;
        cArr[246] = -19511;
        cArr[247] = 28994;
        cArr[248] = 11980;
        cArr[249] = -5086;
        cArr[250] = -22105;
        cArr[251] = 26431;
        cArr[252] = 9387;
        cArr[253] = -7660;
        cArr[254] = -24642;
        cArr[255] = 23880;
        cArr[256] = 6823;
        cArr[257] = -10060;
        cArr[258] = -27049;
        cArr[259] = 21408;
        cArr[260] = 4444;
        cArr[261] = -12603;
        cArr[262] = -29628;
        cArr[263] = 18901;
        cArr[264] = 1887;
        cArr[265] = -15199;
        cArr[266] = -32196;
        cArr[267] = 16309;
        cArr[268] = 99;
        cArr[269] = -16902;
        cArr[270] = 31605;
        cArr[271] = 14585;
        cArr[272] = -2476;
        cArr[273] = -19507;
        cArr[274] = 29028;
        cArr[275] = 12026;
        cArr[276] = -5117;
        cArr[277] = -22112;
        cArr[278] = 26417;
        cArr[279] = 9386;
        cArr[280] = -7660;
        cArr[281] = -24694;
        cArr[282] = 23839;
        cArr[283] = 6807;
        cArr[284] = -9997;
        cArr[285] = -27012;
        cArr[286] = 21460;
        cArr[287] = 4477;
        cArr[288] = -12596;
        cArr[289] = -29619;
        cArr[290] = 18903;
        cArr[291] = 1881;
        cArr[292] = -15180;
        cArr[293] = -32211;
        cArr[294] = 105;
        cArr[295] = -16901;
        cArr[296] = 31559;
        cArr[297] = 14589;
        cArr[298] = -2494;
        cArr[299] = -19458;
        cArr[300] = 29017;
        cArr[301] = 11997;
        cArr[302] = -5065;
        cArr[303] = -22131;
        cArr[304] = 26430;
        cArr[305] = 9401;
        cArr[306] = -7678;
        cArr[307] = -24700;
        cArr[308] = 23829;
        cArr[309] = 6812;
        cArr[310] = 23829;
        cArr[311] = -8033;
        cArr[312] = 9750;
        cArr[313] = 26027;
        cArr[314] = -21726;
        cArr[315] = -4438;
        cArr[316] = 11276;
        cArr[317] = 29611;
        cArr[318] = -20129;
        cArr[319] = -2849;
        f850 = cArr;
    }

    public bk(String str) {
        super(str);
    }

    /* renamed from: ﭖ  reason: contains not printable characters */
    private static boolean m1178() {
        int i = f849 + 13;
        f851 = i % 128;
        if (i % 2 != 0) {
            return m1180() instanceof e;
        }
        int i2 = 81 / 0;
        return m1180() instanceof e;
    }

    /* renamed from: ﭴ  reason: contains not printable characters */
    private static boolean m1179() {
        f849 = (f851 + 59) % 128;
        boolean isWebViewEnabled = Chartboost.isWebViewEnabled();
        int i = f851 + 45;
        f849 = i % 128;
        if (i % 2 != 0) {
            int i2 = 2 / 0;
        }
        return isWebViewEnabled;
    }

    /* renamed from: ﭸ  reason: contains not printable characters */
    private static Object m1180() {
        int i = f851 + Sdk$SDKError.Reason.TPAT_ERROR_VALUE;
        f849 = i % 128;
        if (i % 2 == 0) {
            a delegate = Chartboost.getDelegate();
            int i2 = f851 + 47;
            f849 = i2 % 128;
            if (i2 % 2 == 0) {
                return delegate;
            }
            throw null;
        }
        Chartboost.getDelegate();
        throw null;
    }

    /* renamed from: ﮉ  reason: contains not printable characters */
    private static Object m1181() {
        f851 = (f849 + 25) % 128;
        com.chartboost.sdk.impl.a aVar = g.d;
        f849 = (f851 + Sdk$SDKError.Reason.INVALID_RI_ENDPOINT_VALUE) % 128;
        return aVar;
    }

    /* renamed from: ﮌ  reason: contains not printable characters */
    public static /* synthetic */ boolean m1182() {
        f851 = (f849 + 41) % 128;
        boolean r0 = m1179();
        f849 = (f851 + 77) % 128;
        return r0;
    }

    /* renamed from: ﮐ  reason: contains not printable characters */
    public static /* synthetic */ Object m1183() {
        f849 = (f851 + 87) % 128;
        Object r0 = m1180();
        f849 = (f851 + 19) % 128;
        return r0;
    }

    /* renamed from: ﱡ  reason: contains not printable characters */
    public static /* synthetic */ Object m1184() {
        int i = f849 + Sdk$SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE;
        f851 = i % 128;
        if (i % 2 != 0) {
            return m1181();
        }
        m1181();
        throw null;
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    public static /* synthetic */ String m1185(CBInPlay cBInPlay) {
        f851 = (f849 + 67) % 128;
        String r2 = m1189(cBInPlay);
        int i = f849 + 13;
        f851 = i % 128;
        if (i % 2 == 0) {
            int i2 = 97 / 0;
        }
        return r2;
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    public static /* synthetic */ void m1190(ChartboostDelegate chartboostDelegate) {
        f851 = (f849 + Sdk$SDKError.Reason.INVALID_RI_ENDPOINT_VALUE) % 128;
        m1193(chartboostDelegate);
        int i = f851 + 57;
        f849 = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    public static /* synthetic */ e m1191(bk bkVar, ChartboostDelegate chartboostDelegate, ch chVar) {
        f849 = (f851 + 45) % 128;
        e r1 = bkVar.m1188(chartboostDelegate, chVar);
        int i = f851 + 59;
        f849 = i % 128;
        if (i % 2 != 0) {
            int i2 = 83 / 0;
        }
        return r1;
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    public static /* synthetic */ String m1195(CBInPlay cBInPlay) {
        int i = f849 + 33;
        f851 = i % 128;
        if (i % 2 != 0) {
            return m1197(cBInPlay);
        }
        m1197(cBInPlay);
        throw null;
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    public final String m1200() {
        int i = f851 + 49;
        f849 = i % 128;
        if (i % 2 == 0) {
            try {
                return Chartboost.getSDKVersion();
            } catch (Error unused) {
                return m1196("馞鸛隣轑蟬", 1997 - AndroidCharacter.getMirror('0')).intern();
            }
        } else {
            Chartboost.getSDKVersion();
            throw null;
        }
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    public static /* synthetic */ boolean m1187(bk bkVar) {
        f849 = (f851 + 111) % 128;
        boolean r1 = m1178();
        f851 = (f849 + 99) % 128;
        return r1;
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    public static /* synthetic */ void m1194(bk bkVar, ch chVar) {
        int i = f849 + 65;
        f851 = i % 128;
        int i2 = i % 2;
        bkVar.m1186(chVar);
        if (i2 == 0) {
            int i3 = 17 / 0;
        }
        int i4 = f849 + 81;
        f851 = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 83 / 0;
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v1, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v5, resolved type: char[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v6, resolved type: java.lang.String} */
    /* JADX WARNING: Failed to insert additional move for type inference */
    /* JADX WARNING: Multi-variable type inference failed */
    /* renamed from: ﾇ  reason: contains not printable characters */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static java.lang.String m1196(java.lang.String r6, int r7) {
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
            long r4 = f852     // Catch:{ all -> 0x002d }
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
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.bk.m1196(java.lang.String, int):java.lang.String");
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    public final Map<String, bg.b> m1198() {
        HashMap hashMap = new HashMap();
        hashMap.put(m1196("駛쑘⋶腃䨅ꢳᛗ略폲㸛鲻בּ", (ViewConfiguration.getTouchSlop() >> 8) + 23957).intern(), new bg.b() {
            /* renamed from: ﾒ  reason: contains not printable characters */
            public final Object m1203(List<Object> list, ch chVar) {
                bk.m1194(bk.this, chVar);
                return null;
            }
        });
        hashMap.put(m1192(Color.rgb(0, 0, 0) + 16777237, TextUtils.indexOf("", "", 0, 0) + Sdk$SDKError.Reason.AD_RESPONSE_RETRY_AFTER_VALUE, (char) ((ViewConfiguration.getZoomControlsTimeout() > 0 ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0 ? 0 : -1)) + 1554)).intern(), new bg.b() {
            /* renamed from: ﾒ  reason: contains not printable characters */
            public final Object m1205(List<Object> list, ch chVar) {
                return bk.m1183();
            }
        });
        hashMap.put(m1192((ViewConfiguration.getTouchSlop() >> 8) + 27, Color.argb(0, 0, 0, 0) + 241, (char) KeyEvent.getDeadChar(0, 0)).intern(), new bg.b() {
            /* renamed from: ﾒ  reason: contains not printable characters */
            public final Object m1206(List<Object> list, ch chVar) {
                return bk.m1184();
            }
        });
        hashMap.put(m1192(ExpandableListView.getPackedPositionType(0) + 26, (ViewConfiguration.getMaximumFlingVelocity() >> 16) + 268, (char) View.resolveSize(0, 0)).intern(), new bg.b() {
            /* renamed from: ﾒ  reason: contains not printable characters */
            public final Object m1204(List<Object> list, ch chVar) {
                return bk.m1191(bk.this, (ChartboostDelegate) list.get(0), chVar);
            }
        });
        hashMap.put(m1196("駛Ṭ隞༈蝄㿬된ⲻ꓂嵮햍䨰쉐竁殫顾ႛ褯ř", (ViewConfiguration.getKeyRepeatDelay() >> 16) + 34721).intern(), new bg.b() {
            /* renamed from: ﾒ  reason: contains not printable characters */
            public final Object m1201(List<Object> list, ch chVar) {
                bk.m1190((ChartboostDelegate) list.get(0));
                return null;
            }
        });
        hashMap.put(m1192(16 - ExpandableListView.getPackedPositionType(0), 294 - Color.green(0), (char) Gravity.getAbsoluteGravity(0, 0)).intern(), new bg.b() {
            /* renamed from: ﾒ  reason: contains not printable characters */
            public final Object m1207(List<Object> list, ch chVar) {
                return Boolean.valueOf(bk.m1182());
            }
        });
        hashMap.put(m1196("駏췺ㆲ敁줛㳘悃푝㡹氨폠", 21559 - ExpandableListView.getPackedPositionType(0)).intern(), new bg.b() {
            /* renamed from: ﾒ  reason: contains not printable characters */
            public final Object m1202(List<Object> list, ch chVar) {
                return bk.m1185((CBInPlay) list.get(0));
            }
        });
        hashMap.put(m1192(10 - (ViewConfiguration.getMaximumFlingVelocity() >> 16), 310 - Color.green(0), (char) ((ViewConfiguration.getMaximumFlingVelocity() >> 16) + 23922)).intern(), new bg.b() {
            /* renamed from: ﾒ  reason: contains not printable characters */
            public final Object m1209(List<Object> list, ch chVar) {
                return bk.m1195((CBInPlay) list.get(0));
            }
        });
        hashMap.put(m1196("駁碪쯋孀ꪚ㷆赠Თ濊ｲ五", (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 28843).intern(), new bg.b() {
            /* renamed from: ﾒ  reason: contains not printable characters */
            public final Object m1208(List<Object> list, ch chVar) {
                return Boolean.valueOf(bk.m1187(bk.this));
            }
        });
        f849 = (f851 + 61) % 128;
        return hashMap;
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    private void m1186(ch chVar) {
        f849 = (f851 + 63) % 128;
        m1193((ChartboostDelegate) m1188((ChartboostDelegate) m1180(), chVar));
        int i = f851 + 27;
        f849 = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:36:0x0183, code lost:
        if (r0.equals(m1192(android.view.Gravity.getAbsoluteGravity(0, 0) + 8, 172 - android.text.TextUtils.indexOf("", "", 0, 0), (char) (android.view.View.MeasureSpec.getMode(0) + 21598)).intern()) != false) goto L_0x0326;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:41:0x01ce, code lost:
        if (r0.equals(m1192(15 - android.os.Process.getGidForName(""), 180 - (android.view.ViewConfiguration.getKeyRepeatDelay() >> 16), (char) (10540 - (android.view.ViewConfiguration.getKeyRepeatDelay() >> 16))).intern()) != false) goto L_0x0326;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:58:0x027c, code lost:
        if (r0.equals(m1192(android.view.Gravity.getAbsoluteGravity(0, 0) + 10, android.text.TextUtils.getOffsetBefore("", 0) + 18, (char) (45432 - android.text.TextUtils.indexOf("", '0'))).intern()) != false) goto L_0x004e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:6:0x004e, code lost:
        r2 = 2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:72:0x0326, code lost:
        switch(r2) {
            case 0: goto L_0x035b;
            case 1: goto L_0x0358;
            case 2: goto L_0x0355;
            case 3: goto L_0x0352;
            case 4: goto L_0x034f;
            case 5: goto L_0x034c;
            case 6: goto L_0x0349;
            case 7: goto L_0x0346;
            case 8: goto L_0x0346;
            case 9: goto L_0x0343;
            case 10: goto L_0x0340;
            case 11: goto L_0x033d;
            case 12: goto L_0x033a;
            case 13: goto L_0x0337;
            case 14: goto L_0x0334;
            case 15: goto L_0x0331;
            case 16: goto L_0x032e;
            case 17: goto L_0x032b;
            case 18: goto L_0x032b;
            default: goto L_0x0329;
        };
     */
    /* JADX WARNING: Code restructure failed: missing block: B:73:0x0329, code lost:
        return null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:74:0x032b, code lost:
        return com.chartboost.sdk.view.CBImpressionActivity.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:75:0x032e, code lost:
        return com.chartboost.sdk.callbacks.StartCallback.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:76:0x0331, code lost:
        return com.chartboost.sdk.callbacks.RewardedCallback.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:77:0x0334, code lost:
        return com.chartboost.sdk.callbacks.InterstitialCallback.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:78:0x0337, code lost:
        return com.chartboost.sdk.callbacks.DismissibleAdCallback.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:79:0x033a, code lost:
        return com.chartboost.sdk.callbacks.AdCallback.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:80:0x033d, code lost:
        return com.chartboost.sdk.ads.Rewarded.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:81:0x0340, code lost:
        return com.chartboost.sdk.ads.Interstitial.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:82:0x0343, code lost:
        return com.chartboost.sdk.ads.Ad.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:83:0x0346, code lost:
        return com.chartboost.sdk.legacy.CBImpressionActivity.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:84:0x0349, code lost:
        return com.ironsource.adqualitysdk.sdk.i.bk.e.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:85:0x034c, code lost:
        return com.chartboost.sdk.Networking.requests.models.MediationModel.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:86:0x034f, code lost:
        return com.chartboost.sdk.Chartboost.CBMediation.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:87:0x0352, code lost:
        return com.chartboost.sdk.InPlay.CBInPlay.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:88:0x0355, code lost:
        return com.chartboost.sdk.Chartboost.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:89:0x0358, code lost:
        return com.chartboost.sdk.CBImpressionActivity.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:90:0x035b, code lost:
        return com.chartboost.sdk.ChartboostActivity.class;
     */
    /* renamed from: ｋ  reason: contains not printable characters */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Class m1199(java.lang.String r19) {
        /*
            r18 = this;
            r0 = r19
            int r1 = r19.hashCode()
            r2 = 11
            r3 = 9
            r4 = 10
            r5 = 12
            r6 = 27
            r8 = 0
            r9 = 45
            r10 = 1
            r11 = 8
            r12 = 48
            r13 = 16
            r14 = 2
            java.lang.String r15 = ""
            r16 = 0
            r7 = 0
            switch(r1) {
                case -1602236458: goto L_0x02f6;
                case -1251618628: goto L_0x02c4;
                case -921117961: goto L_0x02a9;
                case -869710636: goto L_0x0280;
                case -513187163: goto L_0x025b;
                case -416101408: goto L_0x0223;
                case -371244199: goto L_0x01fb;
                case -352872024: goto L_0x01d2;
                case -305846637: goto L_0x01ab;
                case -221039695: goto L_0x0187;
                case -174936018: goto L_0x0165;
                case 2115: goto L_0x0149;
                case 296803428: goto L_0x012d;
                case 544981520: goto L_0x010a;
                case 604162924: goto L_0x00d8;
                case 650412337: goto L_0x00a6;
                case 753858215: goto L_0x0089;
                case 769047372: goto L_0x0054;
                case 1443881784: goto L_0x0025;
                default: goto L_0x0023;
            }
        L_0x0023:
            goto L_0x0325
        L_0x0025:
            int r1 = android.view.KeyEvent.getDeadChar(r7, r7)
            int r11 = r11 - r1
            int r1 = android.widget.ExpandableListView.getPackedPositionChild(r16)
            int r6 = r6 - r1
            int r1 = android.view.View.getDefaultSize(r7, r7)
            int r1 = 9680 - r1
            char r1 = (char) r1
            java.lang.String r1 = m1192((int) r11, (int) r6, (char) r1)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0325
            int r0 = f851
            int r0 = r0 + r9
            int r1 = r0 % 128
            f849 = r1
            int r0 = r0 % r14
            if (r0 == 0) goto L_0x0051
        L_0x004e:
            r2 = r14
            goto L_0x0326
        L_0x0051:
            r2 = 3
            goto L_0x0326
        L_0x0054:
            int r1 = android.os.Process.myPid()
            int r1 = r1 >> 22
            int r5 = r5 - r1
            int r1 = android.text.TextUtils.indexOf(r15, r12, r7, r7)
            int r1 = 159 - r1
            r2 = 38430(0x961e, float:5.3852E-41)
            int r3 = android.graphics.ImageFormat.getBitsPerPixel(r7)
            int r3 = r3 + r2
            char r2 = (char) r3
            java.lang.String r1 = m1192((int) r5, (int) r1, (char) r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0325
            int r0 = f851
            int r0 = r0 + 79
            int r1 = r0 % 128
            f849 = r1
            int r0 = r0 % r14
            if (r0 == 0) goto L_0x0086
            r2 = r9
            goto L_0x0326
        L_0x0086:
            r2 = r4
            goto L_0x0326
        L_0x0089:
            long r1 = android.widget.ExpandableListView.getPackedPositionForChild(r7, r7)
            int r1 = (r1 > r16 ? 1 : (r1 == r16 ? 0 : -1))
            r2 = 56952(0xde78, float:7.9807E-41)
            int r1 = r1 + r2
            java.lang.String r2 = "駻䞫┧ʿ솸꼃貅橼䯥⥯ᛖ"
            java.lang.String r1 = m1196(r2, r1)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0325
            r2 = r13
            goto L_0x0326
        L_0x00a6:
            char r1 = android.text.AndroidCharacter.getMirror(r12)
            int r1 = r1 + -34
            long r2 = android.os.SystemClock.elapsedRealtime()
            int r2 = (r2 > r16 ? 1 : (r2 == r16 ? 0 : -1))
            int r2 = r2 + 46
            float r3 = android.media.AudioTrack.getMaxVolume()
            int r3 = (r3 > r8 ? 1 : (r3 == r8 ? 0 : -1))
            r4 = 63218(0xf6f2, float:8.8587E-41)
            int r3 = r3 + r4
            char r3 = (char) r3
            java.lang.String r1 = m1192((int) r1, (int) r2, (char) r3)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0325
            int r0 = f849
            int r0 = r0 + 57
            int r0 = r0 % 128
            f851 = r0
            r2 = 5
            goto L_0x0326
        L_0x00d8:
            int r1 = android.text.TextUtils.indexOf(r15, r12, r7, r7)
            int r9 = r9 - r1
            int r1 = android.os.Process.myTid()
            int r1 = r1 >> 22
            int r1 = 114 - r1
            int r2 = android.text.TextUtils.getTrimmedLength(r15)
            char r2 = (char) r2
            java.lang.String r1 = m1192((int) r9, (int) r1, (char) r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0325
            int r0 = f849
            int r0 = r0 + 29
            int r1 = r0 % 128
            f851 = r1
            int r0 = r0 % r14
            if (r0 != 0) goto L_0x0107
            r2 = 30
            goto L_0x0326
        L_0x0107:
            r2 = r11
            goto L_0x0326
        L_0x010a:
            int r1 = android.view.ViewConfiguration.getFadingEdgeLength()
            int r1 = r1 >> r13
            int r1 = r1 + 22613
            java.lang.String r2 = "駋솒⥯酹⁩蠷孴茷剠먧䴠딠Ნ䑦걼ទ罥Ꜵຑ瘥?㦧慃줲ゔ须쀻⮐鍻הּ⊍詙嶂蕂咖뱜侖"
            java.lang.String r1 = m1196(r2, r1)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0325
            int r0 = f849
            int r0 = r0 + 57
            int r0 = r0 % 128
            f851 = r0
            r2 = 18
            goto L_0x0326
        L_0x012d:
            r1 = 16806033(0x1007091, float:2.359065E-38)
            int r2 = android.graphics.Color.rgb(r7, r7, r7)
            int r2 = r2 + r1
            java.lang.String r1 = "駬磹졶宅ꬎ㪽訶ᵂ泝ﱧ俒?⺶븧ƻ郔珻쌈劗"
            java.lang.String r1 = m1196(r1, r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0325
            r2 = 13
            goto L_0x0326
        L_0x0149:
            int r1 = android.view.ViewConfiguration.getMaximumFlingVelocity()
            int r1 = r1 >> r13
            r2 = 64693(0xfcb5, float:9.0654E-41)
            int r1 = r1 + r2
            java.lang.String r2 = "駩敹"
            java.lang.String r1 = m1196(r2, r1)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0325
            r2 = r3
            goto L_0x0326
        L_0x0165:
            int r1 = android.view.Gravity.getAbsoluteGravity(r7, r7)
            int r1 = r1 + r11
            int r3 = android.text.TextUtils.indexOf(r15, r15, r7, r7)
            int r3 = 172 - r3
            int r4 = android.view.View.MeasureSpec.getMode(r7)
            int r4 = r4 + 21598
            char r4 = (char) r4
            java.lang.String r1 = m1192((int) r1, (int) r3, (char) r4)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0325
            goto L_0x0326
        L_0x0187:
            int r1 = android.view.ViewConfiguration.getScrollDefaultDelay()
            int r1 = r1 >> r13
            r2 = 51949(0xcaed, float:7.2796E-41)
            int r2 = r2 - r1
            java.lang.String r1 = "駡匫ఆ金뉮潺塒ᖺ캴뮔璋⇫᫷ퟀ脲稧㜚?陔"
            java.lang.String r1 = m1196(r1, r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0325
            int r0 = f851
            int r0 = r0 + r3
            int r0 = r0 % 128
            f849 = r0
            r2 = 14
            goto L_0x0326
        L_0x01ab:
            int r1 = android.os.Process.getGidForName(r15)
            r2 = 15
            int r1 = 15 - r1
            int r3 = android.view.ViewConfiguration.getKeyRepeatDelay()
            int r3 = r3 >> r13
            int r3 = 180 - r3
            int r4 = android.view.ViewConfiguration.getKeyRepeatDelay()
            int r4 = r4 >> r13
            int r4 = 10540 - r4
            char r4 = (char) r4
            java.lang.String r1 = m1192((int) r1, (int) r3, (char) r4)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0325
            goto L_0x0326
        L_0x01d2:
            int r1 = android.graphics.Color.green(r7)
            int r1 = r1 + 15493
            java.lang.String r2 = "駩ꕉⱆ毐띝㹪緣륮"
            java.lang.String r1 = m1196(r2, r1)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0325
            int r0 = f849
            int r0 = r0 + 65
            int r1 = r0 % 128
            f851 = r1
            int r0 = r0 % r14
            if (r0 != 0) goto L_0x01f8
            r0 = 70
            r2 = r0
            goto L_0x0326
        L_0x01f8:
            r2 = r5
            goto L_0x0326
        L_0x01fb:
            int r1 = android.graphics.drawable.Drawable.resolveOpacity(r7, r7)
            int r2 = r2 - r1
            r1 = 16777252(0x1000024, float:2.3509988E-38)
            int r3 = android.graphics.Color.rgb(r7, r7, r7)
            int r3 = r3 + r1
            int r1 = android.view.ViewConfiguration.getWindowTouchSlop()
            int r1 = r1 >> r11
            r4 = 39432(0x9a08, float:5.5256E-41)
            int r1 = r1 + r4
            char r1 = (char) r1
            java.lang.String r1 = m1192((int) r2, (int) r3, (char) r1)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0325
            r2 = 4
            goto L_0x0326
        L_0x0223:
            long r1 = android.os.SystemClock.uptimeMillis()
            int r1 = (r1 > r16 ? 1 : (r1 == r16 ? 0 : -1))
            int r1 = r1 + 25
            long r2 = android.widget.ExpandableListView.getPackedPositionForGroup(r7)
            int r2 = (r2 > r16 ? 1 : (r2 == r16 ? 0 : -1))
            int r2 = r2 + 88
            int r3 = android.view.View.getDefaultSize(r7, r7)
            int r3 = r3 + 3254
            char r3 = (char) r3
            java.lang.String r1 = m1192((int) r1, (int) r2, (char) r3)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == r10) goto L_0x024a
            goto L_0x0325
        L_0x024a:
            int r0 = f851
            int r0 = r0 + 107
            int r1 = r0 % 128
            f849 = r1
            int r0 = r0 % r14
            if (r0 == 0) goto L_0x0258
            r2 = r6
            goto L_0x0326
        L_0x0258:
            r2 = 7
            goto L_0x0326
        L_0x025b:
            int r1 = android.view.Gravity.getAbsoluteGravity(r7, r7)
            int r1 = r1 + r4
            int r2 = android.text.TextUtils.getOffsetBefore(r15, r7)
            r3 = 18
            int r2 = r2 + r3
            r3 = 45432(0xb178, float:6.3664E-41)
            int r4 = android.text.TextUtils.indexOf(r15, r12)
            int r3 = r3 - r4
            char r3 = (char) r3
            java.lang.String r1 = m1192((int) r1, (int) r2, (char) r3)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0325
            goto L_0x004e
        L_0x0280:
            int r1 = android.widget.ExpandableListView.getPackedPositionType(r16)
            r2 = 18
            int r1 = 18 - r1
            long r2 = android.view.ViewConfiguration.getZoomControlsTimeout()
            int r2 = (r2 > r16 ? 1 : (r2 == r16 ? 0 : -1))
            int r2 = 1 - r2
            long r3 = android.os.Process.getElapsedCpuTime()
            int r3 = (r3 > r16 ? 1 : (r3 == r16 ? 0 : -1))
            int r10 = r10 - r3
            char r3 = (char) r10
            java.lang.String r1 = m1192((int) r1, (int) r2, (char) r3)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0325
            r2 = r7
            goto L_0x0326
        L_0x02a9:
            int r1 = android.view.ViewConfiguration.getDoubleTapTimeout()
            int r1 = r1 >> r13
            r2 = 44417(0xad81, float:6.2241E-41)
            int r1 = r1 + r2
            java.lang.String r2 = "駫㑫싣酆⿜著裋❜聈廍믥噆덎䇎᱐꫎祂"
            java.lang.String r1 = m1196(r2, r1)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0325
            r2 = r10
            goto L_0x0326
        L_0x02c4:
            int r1 = android.os.Process.getGidForName(r15)
            int r1 = 23 - r1
            float r2 = android.media.AudioTrack.getMinVolume()
            int r2 = (r2 > r8 ? 1 : (r2 == r8 ? 0 : -1))
            int r2 = 196 - r2
            float r3 = android.util.TypedValue.complexToFloat(r7)
            int r3 = (r3 > r8 ? 1 : (r3 == r8 ? 0 : -1))
            r4 = 34957(0x888d, float:4.8985E-41)
            int r4 = r4 - r3
            char r3 = (char) r4
            java.lang.String r1 = m1192((int) r1, (int) r2, (char) r3)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0325
            int r0 = f849
            int r0 = r0 + 113
            int r0 = r0 % 128
            f851 = r0
            r2 = 17
            goto L_0x0326
        L_0x02f6:
            char r1 = android.text.AndroidCharacter.getMirror(r12)
            int r1 = r1 + -21
            long r2 = android.widget.ExpandableListView.getPackedPositionForChild(r7, r7)
            int r2 = (r2 > r16 ? 1 : (r2 == r16 ? 0 : -1))
            int r2 = 60 - r2
            int r3 = android.os.Process.myPid()
            int r3 = r3 >> 22
            int r3 = 20728 - r3
            char r3 = (char) r3
            java.lang.String r1 = m1192((int) r1, (int) r2, (char) r3)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0325
            int r0 = f851
            int r0 = r0 + 33
            int r0 = r0 % 128
            f849 = r0
            r2 = 6
            goto L_0x0326
        L_0x0325:
            r2 = -1
        L_0x0326:
            switch(r2) {
                case 0: goto L_0x035b;
                case 1: goto L_0x0358;
                case 2: goto L_0x0355;
                case 3: goto L_0x0352;
                case 4: goto L_0x034f;
                case 5: goto L_0x034c;
                case 6: goto L_0x0349;
                case 7: goto L_0x0346;
                case 8: goto L_0x0346;
                case 9: goto L_0x0343;
                case 10: goto L_0x0340;
                case 11: goto L_0x033d;
                case 12: goto L_0x033a;
                case 13: goto L_0x0337;
                case 14: goto L_0x0334;
                case 15: goto L_0x0331;
                case 16: goto L_0x032e;
                case 17: goto L_0x032b;
                case 18: goto L_0x032b;
                default: goto L_0x0329;
            }
        L_0x0329:
            r0 = 0
            return r0
        L_0x032b:
            java.lang.Class<com.chartboost.sdk.view.CBImpressionActivity> r0 = com.chartboost.sdk.view.CBImpressionActivity.class
            return r0
        L_0x032e:
            java.lang.Class<com.chartboost.sdk.callbacks.StartCallback> r0 = com.chartboost.sdk.callbacks.StartCallback.class
            return r0
        L_0x0331:
            java.lang.Class<com.chartboost.sdk.callbacks.RewardedCallback> r0 = com.chartboost.sdk.callbacks.RewardedCallback.class
            return r0
        L_0x0334:
            java.lang.Class<com.chartboost.sdk.callbacks.InterstitialCallback> r0 = com.chartboost.sdk.callbacks.InterstitialCallback.class
            return r0
        L_0x0337:
            java.lang.Class<com.chartboost.sdk.callbacks.DismissibleAdCallback> r0 = com.chartboost.sdk.callbacks.DismissibleAdCallback.class
            return r0
        L_0x033a:
            java.lang.Class<com.chartboost.sdk.callbacks.AdCallback> r0 = com.chartboost.sdk.callbacks.AdCallback.class
            return r0
        L_0x033d:
            java.lang.Class<com.chartboost.sdk.ads.Rewarded> r0 = com.chartboost.sdk.ads.Rewarded.class
            return r0
        L_0x0340:
            java.lang.Class<com.chartboost.sdk.ads.Interstitial> r0 = com.chartboost.sdk.ads.Interstitial.class
            return r0
        L_0x0343:
            java.lang.Class<com.chartboost.sdk.ads.Ad> r0 = com.chartboost.sdk.ads.Ad.class
            return r0
        L_0x0346:
            java.lang.Class<com.chartboost.sdk.legacy.CBImpressionActivity> r0 = com.chartboost.sdk.legacy.CBImpressionActivity.class
            return r0
        L_0x0349:
            java.lang.Class<com.ironsource.adqualitysdk.sdk.i.bk$e> r0 = com.ironsource.adqualitysdk.sdk.i.bk.e.class
            return r0
        L_0x034c:
            java.lang.Class<com.chartboost.sdk.Networking.requests.models.MediationModel> r0 = com.chartboost.sdk.Networking.requests.models.MediationModel.class
            return r0
        L_0x034f:
            java.lang.Class<com.chartboost.sdk.Chartboost$CBMediation> r0 = com.chartboost.sdk.Chartboost.CBMediation.class
            return r0
        L_0x0352:
            java.lang.Class<com.chartboost.sdk.InPlay.CBInPlay> r0 = com.chartboost.sdk.InPlay.CBInPlay.class
            return r0
        L_0x0355:
            java.lang.Class<com.chartboost.sdk.Chartboost> r0 = com.chartboost.sdk.Chartboost.class
            return r0
        L_0x0358:
            java.lang.Class<com.chartboost.sdk.CBImpressionActivity> r0 = com.chartboost.sdk.CBImpressionActivity.class
            return r0
        L_0x035b:
            java.lang.Class<com.chartboost.sdk.ChartboostActivity> r0 = com.chartboost.sdk.ChartboostActivity.class
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.bk.m1199(java.lang.String):java.lang.Class");
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    private static String m1197(CBInPlay cBInPlay) {
        f849 = (f851 + 45) % 128;
        String appName = cBInPlay.getAppName();
        int i = f851 + 93;
        f849 = i % 128;
        if (i % 2 == 0) {
            return appName;
        }
        throw null;
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    private e m1188(ChartboostDelegate chartboostDelegate, ch chVar) {
        e eVar = new e(chartboostDelegate, chVar);
        int i = f851 + 59;
        f849 = i % 128;
        if (i % 2 == 0) {
            return eVar;
        }
        throw null;
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    private static String m1189(CBInPlay cBInPlay) {
        f851 = (f849 + 115) % 128;
        String location = cBInPlay.getLocation();
        f851 = (f849 + 117) % 128;
        return location;
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    private static void m1193(ChartboostDelegate chartboostDelegate) {
        f849 = (f851 + 47) % 128;
        Chartboost.setDelegate(chartboostDelegate);
        f849 = (f851 + 53) % 128;
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    private static String m1192(int i, int i2, char c) {
        String str;
        synchronized (a.f90) {
            try {
                char[] cArr = new char[i];
                a.f91 = 0;
                while (true) {
                    int i3 = a.f91;
                    if (i3 < i) {
                        cArr[i3] = (char) ((int) ((((long) f850[i2 + i3]) ^ (((long) i3) * f848)) ^ ((long) c)));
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
