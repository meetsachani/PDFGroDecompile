package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.media.AudioTrack;
import android.net.Uri;
import android.os.Message;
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
import android.webkit.ConsoleMessage;
import android.webkit.GeolocationPermissions;
import android.webkit.JsPromptResult;
import android.webkit.JsResult;
import android.webkit.PermissionRequest;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebStorage;
import android.webkit.WebView;
import android.widget.ExpandableListView;
import com.ironsource.adqualitysdk.sdk.i.bb;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import java.nio.ByteBuffer;

public class hl extends WebChromeClient implements bb.e, ck {

    /* renamed from: ﱟ  reason: contains not printable characters */
    private static int f2267 = 1;

    /* renamed from: ｋ  reason: contains not printable characters */
    private static int f2268;

    /* renamed from: ﾇ  reason: contains not printable characters */
    private static long f2269 = 8445136619319465996L;

    /* renamed from: ﾒ  reason: contains not printable characters */
    private static char[] f2270;

    /* renamed from: ﻐ  reason: contains not printable characters */
    private WebChromeClient f2271;

    /* renamed from: ﻛ  reason: contains not printable characters */
    private WebChromeClient f2272;

    static {
        char[] cArr = new char[1100];
        ByteBuffer.wrap("\u0006/\u001e\u00116\u0002N\u001ff ~6_®AÆ}ÞWöl\u000e&>V¤nÝ×¶ÏÎîæéþð\u0017\u001f/\u001ex`·H£0\u0018\u0000ÕèèÐó¸ Èåp/X\u0015@<(\u0012\u0010\tølàkÈt°_\u0019Zi¯Q9!\tñÿÙüÁæ©Òþy!a$I?1\n\u0019\u001c\u0001\u0011oîwÕ_Á'à\u000fé\u0017·ÿÇ¯ë·ªgMOwW^?p\u0007kï\u000e÷\tß\u0016§={8~ÍFí.î6ä\u001eöæÎÖ¾§nBvS^_&j\b\u0010¾8ª@hpÜá úÈÐÁøì\u0000&(\u001c05X\u001b`\u0000eb¸}ÀVè\u0010ðS\u0019¦!IQyí©æ±ùÙÌáý\t#\u0011#96ôKìpÄd¼EL\u0012d/\\44N,\u000f\u0004\"üèÔÒÌû¤ÕÎt«l¬D³<\u0014Þ\fåhÝHµK­AS}#U(M7%\u0002\u001d.õáí÷Åõ½Â÷Ñe©]´5»-\u0005\u0000E\u0018~0jHK`Bx\u001c!¨:À@Ø\u0001ð,\bæ Ü8õPÛhÀ¥¢°½ÈàÐø\u0011f)GAHYCqO\u0007¡%¹/Ñ\u001cé\u001b\u0001í\u0019Ú1ñIÁaÇr¸jB:¶\u0012¿\náâÜÚÇ²½ªüÑz\u001bR!J\b\"&\u001a=òXê_Â@ºk-nc[¡3´+µ\u0003 ûúÓØËÒ£áæs\u0010k'C\f;<\u0013:\u00159\r\u0002%\u0016]7u>m`]½FÕ<Í}åP\u001d5 -E§}¼ÙÞ¥ÁÝêõ¬íï\u0004\u001a<+T.L5d%L´I¬wÄ}üf\u0014\f$wcoXGL?m\u0017d\u000f:ç\u0007ß\u001c·f¯'\nÀWúOÓ'ý\u001fæ÷ïÇ¿°öµf@^`6c.{\u0006kþ\u0007Ö\u0005Î\u000e¦\b=vÅnßFÍmªu]%¤\r­\u0015óýÎÅÕ­¯µîÃe\tM3U\u001a=4\u0005/íJõMÝR¥y?||D¸,£4¬\u001c¤äÎÌèÔÚ¼éÿl\u0000t\u0014\u0000E\u0018~0jHK`Bx\u001c!¨:À@Ø\u0001ð,\bæ Ü8õPÛhÀ¥¢°½ÈàÐø\u0011f)^ASYmqT!¡\"¹(×\u0005Ï>ç*\u000b·\u0002¯\\Gaz\u0017\u0000\u000fA'lß¦÷ïµ¿WåOâgý\u001fÖ7/ÓÆ&þ\u001e\u0013/¦\u0017^jvvnu\u0006Z>Y\u0013´\u000b#[ºs³kíÐ»ËÓ±ËðãÝ\u001b\u00173-+\u0004C*{1TS£LÛgó!ëb\u0002:¯R¢Jb»Ú²ÌªÝÂí\u0000E\u0018~0jHK`Bx\u001c!¨:À@Ø\u0001ð,\bæ Ü8õPÛhÀ¥¢°½ÈàÐø\u0011f)^ASYnq]\"¡?¹.Ñ\ré!\u0001î\u0019à1÷IÅaÔ\u000b*\u0013\u0011;\u0005C$k-ssN£UË/ÓnûC\u0003+³3[´c¯ÊÍ»ÒÃùë¿óü\u001a\t\">J7R z2Nª[²VÚcâ_\n\u0012:B©j¾r Â¢êÊúÒìúã\u0001\n\u000e5¾!Æ\u0000î\töW\u001ej&qN\u000bVJ~g­®¶¾Þæ\u000eî\u0016é>öFÝnvØ-§\u0018Ï\u000e×\bÿ\u001f\u0007`/x7v_WgV¤©¿Çï÷\u001fê'ìOØWÎÜ!¬(´\u0004Ü\u000bä\u0010\f|\u0014W<aD@lVtG·\u0000E\u0018~0jHK`Bx\u001c!¨:À@Ø\u0001ð,\bæ Ü8õPÛhÀ¥¢°½ÈàÐø\u0011f)SAEYCqT+¡3¹=Ñ\u001cé\u001d\u0001ï\u0019â1ÈIÁaÂyÑ¡©§ÁÙñ\nj\"c:TRAjP%\u001c²*Ê\u000bâ\u001dú\f\u0012ü\u0000Z\u0018a0uHT`]x\u0003>¨%À_Ø\u001eð3\bù Ã8êPÄhßº½°¢ÈàÏø\u0011y)[AZYAqJ2¡<¹0Ñ\u001eé\u0004\u0001ñ\u0019Á1âIÊaÚyÆ¤©¿\u0000E\u0018~0jHK`Bx\u001c!¨:À@Ø\u000fð\u0019\bè ü8õPÆhÓà£°ªÈàø\u0011f)4AOYBqh!¡\"¹1Ñ\u0001é\u0007\u0001ó\u0019å1÷IÊaâyÙ¹©¡ÁÙñ\u0000E\u0018~0jHK`Bx\u001c!¨:À@Ø\u0001ð,\bæ Ü8õPÛhÀ¥¢°½ÈàÐø\u0011f)DAEY^qU-¡#¹/Ñ\u0001é\u001b\u0001î\u0019Þ1ýIÕaÅyÙ»© Á£Ùñ\ng\"u:pRMjP¨©Ñ¦ù¯áñ\tÌ1×Y­Aâiô\u0005¹\u0011¡\u0018É+ñ>\u0019\r\u0001N)GQ`yzax°ÙØ¢À¯è\u0010Ì8Ï ÜHìpê\u001e\b¨\u001aÐ'ø\u000fà4\bT0LXh@rhaª»£Ë¦ó¼\u001bÁ\u0003Ä+Ñ\u0006g\u001e\\6HNif`~>\u0003®\u0018ÆbÞ#ö\u000e\u000eÄ&þ>×Vùnâ¶Î´æòþ±\u0017D/|Gq_Zws\u000b§\u0017¿\u0011×?ï\"\u0000E\u0018~0jHK`Bx\u001c!¨:À@Ø\u0001ð,\bæ Ü8õPÛhÀ¥¢°½ÈàÐø\u0011f)WAOYBqK+¡<¹9Ñ%é\u0011\u0001ó\u0019ÿ1ùIÃaÕ\u0000E\u0018~0jHK`Bx\u001c!¨:À@Ø\u0001ð,\bæ Ü8õPÛhÀ¥¢°½ÈàÐø\u0011m)`AdYIq^%¡%¹0Ñ\u001cé\"\u0001é\u0019è1ýIËaàyÓ»© ÁÙ\u0000E\u0018~0jHK`Bx\u001c!¨:À@Ø\u0001ð,\bæ Ü8õPÛhÀ¥¢°½ÈàÐø\u0011m)`AvYEq\\!¡?¹\u0010Ñ\u0007é\u0015\u0001ä\u0019å1öIÃaàyÎ§©³ÁÙñ\nw\"F:uRMjC\u0000E\u0018~0jHK`Bx\u001c!¨:À@Ø\u0001ð,\bæ Ü8õPÛhÀ¥¢°½ÈàÐø\u0011m)`AvYEqK-¡$¹9Ñ\fé<\u0001é\u0019ÿ1ìIËaÂyÅ\u0000E\u0018~0jHK`Bx\u001c!¨:À@Ø\u0001ð,\bæ Ü8õPÛhÀ¥¢°½ÈàÐø\u0011f)GAHYCqO\u0002¡9¹0Ñ\ré7\u0001è\u0019ã1÷I×aÕyÎr1j?B::%\u0012\u0014\n\u000bânÚr²Sª^yz·R¤J\"\u001aòùê÷ÂëºñÊÃc;[,3\u0002\u0000g\u0018i0lHp`Rxk-¨6À#Ø\u0004ð\n\bë ý8ùPëhØ©©°¶È".getBytes("ISO-8859-1")).asCharBuffer().get(cArr, 0, 1100);
        f2270 = cArr;
    }

    public hl(WebChromeClient webChromeClient, WebChromeClient webChromeClient2) {
        this.f2271 = webChromeClient;
        this.f2272 = webChromeClient2;
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    private WebChromeClient m3201() {
        WebChromeClient webChromeClient;
        int i = f2267 + 89;
        int i2 = i % 128;
        f2268 = i2;
        if (i % 2 != 0) {
            webChromeClient = this.f2271;
            int i3 = 7 / 0;
        } else {
            webChromeClient = this.f2271;
        }
        int i4 = i2 + 103;
        f2267 = i4 % 128;
        if (i4 % 2 != 0) {
            return webChromeClient;
        }
        throw null;
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    private static String m3202(int i, int i2, char c) {
        String str;
        synchronized (a.f90) {
            try {
                char[] cArr = new char[i];
                a.f91 = 0;
                while (true) {
                    int i3 = a.f91;
                    if (i3 < i) {
                        cArr[i3] = (char) ((int) ((((long) f2270[i2 + i3]) ^ (((long) i3) * f2269)) ^ ((long) c)));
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

    /* renamed from: ﾒ  reason: contains not printable characters */
    private Object m3203() {
        int i = f2267;
        int i2 = i + 9;
        f2268 = i2 % 128;
        if (i2 % 2 == 0) {
            WebChromeClient webChromeClient = this.f2272;
            int i3 = i + 75;
            f2268 = i3 % 128;
            if (i3 % 2 == 0) {
                return webChromeClient;
            }
            throw null;
        }
        throw null;
    }

    public Bitmap getDefaultVideoPoster() {
        f2267 = (f2268 + 11) % 128;
        try {
            this.f2272.getDefaultVideoPoster();
            f2268 = (f2267 + 3) % 128;
        } catch (Throwable th) {
            kb.m3855(m3202(24 - TextUtils.indexOf("", "", 0, 0), ExpandableListView.getPackedPositionGroup(0), (char) (View.combineMeasuredStates(0, 0) + 1656)).intern(), m3202(43 - (Process.getElapsedCpuTime() > 0 ? 1 : (Process.getElapsedCpuTime() == 0 ? 0 : -1)), (ViewConfiguration.getJumpTapTimeout() >> 16) + 889, (char) (Process.myTid() >> 22)).intern(), th, false);
        }
        WebChromeClient webChromeClient = this.f2271;
        if (webChromeClient == null) {
            return super.getDefaultVideoPoster();
        }
        f2268 = (f2267 + 25) % 128;
        return webChromeClient.getDefaultVideoPoster();
    }

    public View getVideoLoadingProgressView() {
        try {
            this.f2272.getVideoLoadingProgressView();
        } catch (Throwable th) {
            kb.m3855(m3202((ViewConfiguration.getFadingEdgeLength() >> 16) + 24, ViewConfiguration.getLongPressTimeout() >> 16, (char) (1656 - (ViewConfiguration.getScrollDefaultDelay() >> 16))).intern(), m3202(48 - ExpandableListView.getPackedPositionGroup(0), TextUtils.getTrimmedLength("") + 931, (char) (TextUtils.indexOf("", '0') + 1)).intern(), th, false);
        }
        WebChromeClient webChromeClient = this.f2271;
        if (webChromeClient != null) {
            f2267 = (f2268 + 119) % 128;
            return webChromeClient.getVideoLoadingProgressView();
        }
        View videoLoadingProgressView = super.getVideoLoadingProgressView();
        f2267 = (f2268 + 63) % 128;
        return videoLoadingProgressView;
    }

    public void getVisitedHistory(ValueCallback<String[]> valueCallback) {
        try {
            this.f2272.getVisitedHistory(valueCallback);
        } catch (Throwable th) {
            kb.m3855(m3202((Process.getElapsedCpuTime() > 0 ? 1 : (Process.getElapsedCpuTime() == 0 ? 0 : -1)) + 23, 1 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)), (char) (Process.getGidForName("") + 1657)).intern(), m3202(38 - ExpandableListView.getPackedPositionType(0), (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 978, (char) (ViewConfiguration.getWindowTouchSlop() >> 8)).intern(), th, false);
        }
        WebChromeClient webChromeClient = this.f2271;
        if (webChromeClient != null) {
            int i = f2268 + 59;
            f2267 = i % 128;
            if (i % 2 != 0) {
                webChromeClient.getVisitedHistory(valueCallback);
            } else {
                webChromeClient.getVisitedHistory(valueCallback);
                throw null;
            }
        } else {
            super.getVisitedHistory(valueCallback);
            f2267 = (f2268 + 77) % 128;
        }
    }

    public void onCloseWindow(WebView webView) {
        try {
            this.f2272.onCloseWindow(webView);
            f2268 = (f2267 + 107) % 128;
        } catch (Throwable th) {
            kb.m3855(m3202(Color.argb(0, 0, 0, 0) + 24, -1 - ImageFormat.getBitsPerPixel(0), (char) (View.MeasureSpec.makeMeasureSpec(0, 0) + 1656)).intern(), m3202((ViewConfiguration.getWindowTouchSlop() >> 8) + 34, 321 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)), (char) (28142 - TextUtils.lastIndexOf("", '0', 0, 0))).intern(), th, false);
        }
        WebChromeClient webChromeClient = this.f2271;
        if (webChromeClient != null) {
            f2268 = (f2267 + 87) % 128;
            webChromeClient.onCloseWindow(webView);
            return;
        }
        super.onCloseWindow(webView);
    }

    @Deprecated
    public void onConsoleMessage(String str, int i, String str2) {
        f2268 = (f2267 + Sdk$SDKError.Reason.TPAT_ERROR_VALUE) % 128;
        try {
            this.f2272.onConsoleMessage(str, i, str2);
            f2268 = (f2267 + 55) % 128;
        } catch (Throwable th) {
            kb.m3855(m3202(23 - TextUtils.lastIndexOf("", '0'), KeyEvent.getDeadChar(0, 0), (char) (1656 - (ViewConfiguration.getMinimumFlingVelocity() >> 16))).intern(), m3202(((byte) KeyEvent.getModifierMetaStateMask()) + 38, 852 - KeyEvent.keyCodeFromString(""), (char) (Process.myTid() >> 22)).intern(), th, false);
        }
        WebChromeClient webChromeClient = this.f2271;
        if (webChromeClient != null) {
            int i2 = f2268 + 119;
            f2267 = i2 % 128;
            if (i2 % 2 == 0) {
                webChromeClient.onConsoleMessage(str, i, str2);
                int i3 = 11 / 0;
            } else {
                webChromeClient.onConsoleMessage(str, i, str2);
            }
            f2267 = (f2268 + 19) % 128;
            return;
        }
        super.onConsoleMessage(str, i, str2);
    }

    public boolean onCreateWindow(WebView webView, boolean z, boolean z2, Message message) {
        int i = f2268 + 93;
        f2267 = i % 128;
        if (i % 2 != 0) {
            try {
                this.f2272.onCreateWindow(webView, z, z2, message);
            } catch (Throwable th) {
                kb.m3855(m3202('H' - AndroidCharacter.getMirror('0'), (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) - 1, (char) (1656 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)))).intern(), m3202(36 - (SystemClock.elapsedRealtime() > 0 ? 1 : (SystemClock.elapsedRealtime() == 0 ? 0 : -1)), 250 - (ExpandableListView.getPackedPositionForGroup(0) > 0 ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0 ? 0 : -1)), (char) (5500 - ExpandableListView.getPackedPositionGroup(0))).intern(), th, false);
            }
            WebChromeClient webChromeClient = this.f2271;
            if (webChromeClient == null) {
                return super.onCreateWindow(webView, z, z2, message);
            }
            f2267 = (f2268 + 83) % 128;
            return webChromeClient.onCreateWindow(webView, z, z2, message);
        }
        this.f2272.onCreateWindow(webView, z, z2, message);
        throw null;
    }

    @Deprecated
    public void onExceededDatabaseQuota(String str, String str2, long j, long j2, long j3, WebStorage.QuotaUpdater quotaUpdater) {
        f2268 = (f2267 + 11) % 128;
        try {
            this.f2272.onExceededDatabaseQuota(str, str2, j, j2, j3, quotaUpdater);
            f2268 = (f2267 + 59) % 128;
        } catch (Throwable th) {
            kb.m3855(m3202((AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 23, -1 - MotionEvent.axisFromString(""), (char) (TextUtils.indexOf("", '0') + 1657)).intern(), m3202(44 - Color.blue(0), (Process.getElapsedCpuTime() > 0 ? 1 : (Process.getElapsedCpuTime() == 0 ? 0 : -1)) + 483, (char) (Color.rgb(0, 0, 0) + 16780143)).intern(), th, false);
        }
        WebChromeClient webChromeClient = this.f2271;
        if (webChromeClient != null) {
            webChromeClient.onExceededDatabaseQuota(str, str2, j, j2, j3, quotaUpdater);
        } else {
            super.onExceededDatabaseQuota(str, str2, j, j2, j3, quotaUpdater);
        }
    }

    public void onGeolocationPermissionsHidePrompt() {
        try {
            this.f2272.onGeolocationPermissionsHidePrompt();
        } catch (Throwable th) {
            kb.m3855(m3202(Gravity.getAbsoluteGravity(0, 0) + 24, ViewConfiguration.getKeyRepeatDelay() >> 16, (char) (1655 - TextUtils.indexOf("", '0', 0, 0))).intern(), m3202((ViewConfiguration.getLongPressTimeout() >> 16) + 55, 584 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)), (char) (ViewConfiguration.getJumpTapTimeout() >> 16)).intern(), th, false);
        }
        WebChromeClient webChromeClient = this.f2271;
        if (webChromeClient != null) {
            f2267 = (f2268 + 47) % 128;
            webChromeClient.onGeolocationPermissionsHidePrompt();
            f2268 = (f2267 + 85) % 128;
            return;
        }
        super.onGeolocationPermissionsHidePrompt();
    }

    public void onGeolocationPermissionsShowPrompt(String str, GeolocationPermissions.Callback callback) {
        int i = f2268 + 119;
        f2267 = i % 128;
        if (i % 2 != 0) {
            try {
                this.f2272.onGeolocationPermissionsShowPrompt(str, callback);
            } catch (Throwable th) {
                kb.m3855(m3202((ViewConfiguration.getTouchSlop() >> 8) + 24, (SystemClock.elapsedRealtime() > 0 ? 1 : (SystemClock.elapsedRealtime() == 0 ? 0 : -1)) - 1, (char) (1655 - TextUtils.indexOf("", '0', 0, 0))).intern(), m3202(TextUtils.getOffsetAfter("", 0) + 55, TextUtils.indexOf("", '0') + 529, (char) ((Process.getElapsedCpuTime() > 0 ? 1 : (Process.getElapsedCpuTime() == 0 ? 0 : -1)) + 36426)).intern(), th, false);
            }
            WebChromeClient webChromeClient = this.f2271;
            if (webChromeClient != null) {
                webChromeClient.onGeolocationPermissionsShowPrompt(str, callback);
                int i2 = f2268 + 67;
                f2267 = i2 % 128;
                if (i2 % 2 == 0) {
                    throw null;
                }
                return;
            }
            super.onGeolocationPermissionsShowPrompt(str, callback);
            int i3 = f2268 + 103;
            f2267 = i3 % 128;
            if (i3 % 2 == 0) {
                throw null;
            }
            return;
        }
        this.f2272.onGeolocationPermissionsShowPrompt(str, callback);
        throw null;
    }

    public void onHideCustomView() {
        int i = f2267 + 81;
        f2268 = i % 128;
        if (i % 2 == 0) {
            try {
                this.f2272.onHideCustomView();
            } catch (Throwable th) {
                kb.m3855(m3202(24 - (ViewConfiguration.getKeyRepeatTimeout() >> 16), ViewConfiguration.getScrollBarFadeDuration() >> 16, (char) (1656 - (ViewConfiguration.getWindowTouchSlop() >> 8))).intern(), m3202(View.resolveSizeAndState(0, 0, 0) + 37, (Process.myTid() >> 22) + Sdk$SDKError.Reason.INVALID_ADUNIT_BID_PAYLOAD_VALUE, (char) (29436 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0 ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0 ? 0 : -1)))).intern(), th, false);
            }
            WebChromeClient webChromeClient = this.f2271;
            if (webChromeClient != null) {
                int i2 = f2268 + 43;
                f2267 = i2 % 128;
                if (i2 % 2 != 0) {
                    webChromeClient.onHideCustomView();
                } else {
                    webChromeClient.onHideCustomView();
                    throw null;
                }
            } else {
                super.onHideCustomView();
            }
        } else {
            this.f2272.onHideCustomView();
            throw null;
        }
    }

    public boolean onJsAlert(WebView webView, String str, String str2, JsResult jsResult) {
        int i = f2267 + 81;
        f2268 = i % 128;
        if (i % 2 == 0) {
            try {
                this.f2272.onJsAlert(webView, str, str2, jsResult);
                f2267 = (f2268 + 25) % 128;
            } catch (Throwable th) {
                kb.m3855(m3202(ExpandableListView.getPackedPositionGroup(0) + 24, TextUtils.getOffsetAfter("", 0), (char) ((ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 1655)).intern(), m3202(TextUtils.indexOf("", "", 0) + 30, (SystemClock.elapsedRealtime() > 0 ? 1 : (SystemClock.elapsedRealtime() == 0 ? 0 : -1)) + 353, (char) ExpandableListView.getPackedPositionType(0)).intern(), th, false);
            }
        } else {
            this.f2272.onJsAlert(webView, str, str2, jsResult);
            throw null;
        }
        WebChromeClient webChromeClient = this.f2271;
        if (webChromeClient == null) {
            return super.onJsAlert(webView, str, str2, jsResult);
        }
        f2267 = (f2268 + 87) % 128;
        return webChromeClient.onJsAlert(webView, str, str2, jsResult);
    }

    public boolean onJsBeforeUnload(WebView webView, String str, String str2, JsResult jsResult) {
        int i = f2268 + 119;
        f2267 = i % 128;
        if (i % 2 == 0) {
            try {
                this.f2272.onJsBeforeUnload(webView, str, str2, jsResult);
                int i2 = 51 / 0;
            } catch (Throwable th) {
                kb.m3855(m3202(24 - TextUtils.getOffsetAfter("", 0), (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)), (char) (1655 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0 ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0 ? 0 : -1)))).intern(), m3202((TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 37, Color.blue(0) + 447, (char) (ViewConfiguration.getScrollBarSize() >> 8)).intern(), th, false);
            }
        } else {
            this.f2272.onJsBeforeUnload(webView, str, str2, jsResult);
        }
        WebChromeClient webChromeClient = this.f2271;
        if (webChromeClient != null) {
            return webChromeClient.onJsBeforeUnload(webView, str, str2, jsResult);
        }
        boolean onJsBeforeUnload = super.onJsBeforeUnload(webView, str, str2, jsResult);
        int i3 = f2268 + 71;
        f2267 = i3 % 128;
        if (i3 % 2 != 0) {
            return onJsBeforeUnload;
        }
        throw null;
    }

    public boolean onJsConfirm(WebView webView, String str, String str2, JsResult jsResult) {
        try {
            this.f2272.onJsConfirm(webView, str, str2, jsResult);
            f2268 = (f2267 + 75) % 128;
        } catch (Throwable th) {
            kb.m3855(m3202(((Process.getThreadPriority(0) + 20) >> 6) + 24, TextUtils.lastIndexOf("", '0') + 1, (char) (View.MeasureSpec.makeMeasureSpec(0, 0) + 1656)).intern(), m3202(31 - MotionEvent.axisFromString(""), 384 - View.MeasureSpec.makeMeasureSpec(0, 0), (char) (55105 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0 ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0 ? 0 : -1)))).intern(), th, false);
        }
        WebChromeClient webChromeClient = this.f2271;
        if (webChromeClient == null) {
            return super.onJsConfirm(webView, str, str2, jsResult);
        }
        int i = f2267 + 43;
        f2268 = i % 128;
        if (i % 2 == 0) {
            return webChromeClient.onJsConfirm(webView, str, str2, jsResult);
        }
        webChromeClient.onJsConfirm(webView, str, str2, jsResult);
        throw null;
    }

    public boolean onJsPrompt(WebView webView, String str, String str2, String str3, JsPromptResult jsPromptResult) {
        int i = f2268 + 87;
        f2267 = i % 128;
        if (i % 2 != 0) {
            try {
                this.f2272.onJsPrompt(webView, str, str2, str3, jsPromptResult);
            } catch (Throwable th) {
                kb.m3855(m3202(24 - (ViewConfiguration.getMinimumFlingVelocity() >> 16), ViewConfiguration.getDoubleTapTimeout() >> 16, (char) (((Process.getThreadPriority(0) + 20) >> 6) + 1656)).intern(), m3202(TextUtils.getTrimmedLength("") + 31, 416 - View.MeasureSpec.makeMeasureSpec(0, 0), (char) (5105 - TextUtils.getCapsMode("", 0, 0))).intern(), th, false);
            }
            WebChromeClient webChromeClient = this.f2271;
            if (webChromeClient == null) {
                return super.onJsPrompt(webView, str, str2, str3, jsPromptResult);
            }
            f2268 = (f2267 + 19) % 128;
            return webChromeClient.onJsPrompt(webView, str, str2, str3, jsPromptResult);
        }
        this.f2272.onJsPrompt(webView, str, str2, str3, jsPromptResult);
        throw null;
    }

    @Deprecated
    public boolean onJsTimeout() {
        f2267 = (f2268 + 97) % 128;
        try {
            this.f2272.onJsTimeout();
            f2268 = (f2267 + 75) % 128;
        } catch (Throwable th) {
            kb.m3855(m3202(24 - View.resolveSizeAndState(0, 0, 0), (Process.getThreadPriority(0) + 20) >> 6, (char) (1656 - ((Process.getThreadPriority(0) + 20) >> 6))).intern(), m3202(KeyEvent.normalizeMetaState(0) + 32, 820 - View.MeasureSpec.getSize(0), (char) (TextUtils.lastIndexOf("", '0') + 1571)).intern(), th, false);
        }
        WebChromeClient webChromeClient = this.f2271;
        return webChromeClient != null ? webChromeClient.onJsTimeout() : super.onJsTimeout();
    }

    public void onPermissionRequest(PermissionRequest permissionRequest) {
        f2268 = (f2267 + Sdk$SDKError.Reason.TPAT_ERROR_VALUE) % 128;
        try {
            this.f2272.onPermissionRequest(permissionRequest);
            f2268 = (f2267 + 21) % 128;
        } catch (Throwable th) {
            kb.m3855(m3202(25 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0 ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0 ? 0 : -1)), (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)), (char) (Color.green(0) + 1656)).intern(), m3202(39 - TextUtils.indexOf("", '0', 0, 0), 638 - (KeyEvent.getMaxKeyCode() >> 16), (char) (KeyEvent.keyCodeFromString("") + 31)).intern(), th, false);
        }
        try {
            WebChromeClient webChromeClient = this.f2271;
            if (webChromeClient != null) {
                f2267 = (f2268 + 87) % 128;
                webChromeClient.onPermissionRequest(permissionRequest);
                return;
            }
            super.onPermissionRequest(permissionRequest);
        } catch (Throwable th2) {
            kb.m3855(m3202(Gravity.getAbsoluteGravity(0, 0) + 24, (ViewConfiguration.getGlobalActionKeyTimeout() > 0 ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0 ? 0 : -1)) - 1, (char) ((ViewConfiguration.getMaximumFlingVelocity() >> 16) + 1656)).intern(), m3202((ViewConfiguration.getTapTimeout() >> 16) + 43, (ExpandableListView.getPackedPositionForGroup(0) > 0 ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0 ? 0 : -1)) + 678, (char) View.combineMeasuredStates(0, 0)).intern(), th2, false);
        }
    }

    public void onPermissionRequestCanceled(PermissionRequest permissionRequest) {
        f2267 = (f2268 + 1) % 128;
        try {
            this.f2272.onPermissionRequestCanceled(permissionRequest);
        } catch (Throwable th) {
            kb.m3855(m3202((AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 24, ExpandableListView.getPackedPositionGroup(0), (char) (1657 - (SystemClock.elapsedRealtime() > 0 ? 1 : (SystemClock.elapsedRealtime() == 0 ? 0 : -1)))).intern(), m3202(47 - TextUtils.lastIndexOf("", '0'), ((Process.getThreadPriority(0) + 20) >> 6) + 721, (char) (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1))).intern(), th, false);
        }
        try {
            WebChromeClient webChromeClient = this.f2271;
            if (webChromeClient != null) {
                f2268 = (f2267 + 71) % 128;
                webChromeClient.onPermissionRequestCanceled(permissionRequest);
                return;
            }
            super.onPermissionRequestCanceled(permissionRequest);
            f2268 = (f2267 + 45) % 128;
        } catch (Throwable th2) {
            kb.m3855(m3202((ViewConfiguration.getMinimumFlingVelocity() >> 16) + 24, ViewConfiguration.getTapTimeout() >> 16, (char) (1656 - TextUtils.indexOf("", "", 0, 0))).intern(), m3202(50 - MotionEvent.axisFromString(""), 769 - Color.green(0), (char) (39406 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0 ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0 ? 0 : -1)))).intern(), th2, false);
        }
    }

    public void onProgressChanged(WebView webView, int i) {
        int i2 = f2267 + 39;
        f2268 = i2 % 128;
        if (i2 % 2 == 0) {
            try {
                this.f2272.onProgressChanged(webView, i);
            } catch (Throwable th) {
                kb.m3855(m3202(23 - TextUtils.lastIndexOf("", '0'), ViewConfiguration.getScrollDefaultDelay() >> 16, (char) (1657 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0 ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0 ? 0 : -1)))).intern(), m3202((ViewConfiguration.getFadingEdgeLength() >> 16) + 38, 24 - TextUtils.indexOf("", "", 0), (char) ((ViewConfiguration.getTouchSlop() >> 8) + 30921)).intern(), th, false);
            }
            WebChromeClient webChromeClient = this.f2271;
            if (webChromeClient != null) {
                int i3 = f2267 + 89;
                f2268 = i3 % 128;
                if (i3 % 2 == 0) {
                    webChromeClient.onProgressChanged(webView, i);
                } else {
                    webChromeClient.onProgressChanged(webView, i);
                    throw null;
                }
            } else {
                super.onProgressChanged(webView, i);
            }
        } else {
            this.f2272.onProgressChanged(webView, i);
            throw null;
        }
    }

    public void onReceivedIcon(WebView webView, Bitmap bitmap) {
        int i = f2267 + 91;
        f2268 = i % 128;
        if (i % 2 == 0) {
            try {
                this.f2272.onReceivedIcon(webView, bitmap);
            } catch (Throwable th) {
                kb.m3855(m3202(23 - ((byte) KeyEvent.getModifierMetaStateMask()), (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)), (char) (KeyEvent.normalizeMetaState(0) + 1656)).intern(), m3202((ViewConfiguration.getGlobalActionKeyTimeout() > 0 ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0 ? 0 : -1)) + 34, ExpandableListView.getPackedPositionGroup(0) + 98, (char) (2239 - TextUtils.indexOf("", '0', 0, 0))).intern(), th, false);
            }
            WebChromeClient webChromeClient = this.f2271;
            if (webChromeClient != null) {
                int i2 = f2267 + 113;
                f2268 = i2 % 128;
                if (i2 % 2 == 0) {
                    webChromeClient.onReceivedIcon(webView, bitmap);
                } else {
                    webChromeClient.onReceivedIcon(webView, bitmap);
                    throw null;
                }
            } else {
                super.onReceivedIcon(webView, bitmap);
                int i3 = f2267 + 59;
                f2268 = i3 % 128;
                if (i3 % 2 != 0) {
                    throw null;
                }
            }
        } else {
            this.f2272.onReceivedIcon(webView, bitmap);
            throw null;
        }
    }

    public void onReceivedTitle(WebView webView, String str) {
        int i = f2268 + 51;
        f2267 = i % 128;
        if (i % 2 != 0) {
            try {
                this.f2272.onReceivedTitle(webView, str);
            } catch (Throwable th) {
                kb.m3855(m3202(24 - ExpandableListView.getPackedPositionType(0), View.MeasureSpec.makeMeasureSpec(0, 0), (char) (TextUtils.indexOf("", "", 0) + 1656)).intern(), m3202(36 - (ViewConfiguration.getScrollDefaultDelay() >> 16), 62 - (ViewConfiguration.getMaximumFlingVelocity() >> 16), (char) ((ViewConfiguration.getWindowTouchSlop() >> 8) + 28587)).intern(), th, false);
            }
            WebChromeClient webChromeClient = this.f2271;
            if (webChromeClient != null) {
                f2268 = (f2267 + 87) % 128;
                webChromeClient.onReceivedTitle(webView, str);
                return;
            }
            super.onReceivedTitle(webView, str);
            return;
        }
        this.f2272.onReceivedTitle(webView, str);
        throw null;
    }

    public void onReceivedTouchIconUrl(WebView webView, String str, boolean z) {
        f2268 = (f2267 + 53) % 128;
        try {
            this.f2272.onReceivedTouchIconUrl(webView, str, z);
        } catch (Throwable th) {
            kb.m3855(m3202(24 - KeyEvent.getDeadChar(0, 0), TextUtils.indexOf("", "", 0, 0), (char) ((ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 1656)).intern(), m3202(43 - (ViewConfiguration.getKeyRepeatDelay() >> 16), AndroidCharacter.getMirror('0') + 'U', (char) (62477 - MotionEvent.axisFromString(""))).intern(), th, false);
        }
        WebChromeClient webChromeClient = this.f2271;
        if (webChromeClient != null) {
            f2268 = (f2267 + 77) % 128;
            webChromeClient.onReceivedTouchIconUrl(webView, str, z);
            return;
        }
        super.onReceivedTouchIconUrl(webView, str, z);
        f2267 = (f2268 + 51) % 128;
    }

    public void onRequestFocus(WebView webView) {
        f2267 = (f2268 + 91) % 128;
        try {
            this.f2272.onRequestFocus(webView);
            f2267 = (f2268 + 53) % 128;
        } catch (Throwable th) {
            kb.m3855(m3202(TextUtils.indexOf("", "") + 24, TextUtils.getOffsetBefore("", 0), (char) (1657 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)))).intern(), m3202(35 - (ViewConfiguration.getScrollDefaultDelay() >> 16), (SystemClock.elapsedRealtime() > 0 ? 1 : (SystemClock.elapsedRealtime() == 0 ? 0 : -1)) + 284, (char) ((ViewConfiguration.getEdgeSlop() >> 16) + 30502)).intern(), th, false);
        }
        WebChromeClient webChromeClient = this.f2271;
        if (webChromeClient != null) {
            int i = f2268 + 57;
            f2267 = i % 128;
            if (i % 2 == 0) {
                webChromeClient.onRequestFocus(webView);
                int i2 = 60 / 0;
                return;
            }
            webChromeClient.onRequestFocus(webView);
            return;
        }
        super.onRequestFocus(webView);
    }

    public void onShowCustomView(View view, WebChromeClient.CustomViewCallback customViewCallback) {
        int i = f2267 + 81;
        f2268 = i % 128;
        if (i % 2 == 0) {
            try {
                this.f2272.onShowCustomView(view, customViewCallback);
            } catch (Throwable th) {
                kb.m3855(m3202(24 - Color.red(0), (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)), (char) (1656 - View.resolveSize(0, 0))).intern(), m3202(AndroidCharacter.getMirror('0') - 11, Color.blue(0) + 176, (char) Drawable.resolveOpacity(0, 0)).intern(), th, false);
            }
            WebChromeClient webChromeClient = this.f2271;
            if (webChromeClient != null) {
                int i2 = f2268 + 111;
                f2267 = i2 % 128;
                if (i2 % 2 == 0) {
                    webChromeClient.onShowCustomView(view, customViewCallback);
                    int i3 = 19 / 0;
                    return;
                }
                webChromeClient.onShowCustomView(view, customViewCallback);
                return;
            }
            super.onShowCustomView(view, customViewCallback);
            return;
        }
        this.f2272.onShowCustomView(view, customViewCallback);
        throw null;
    }

    public boolean onShowFileChooser(WebView webView, ValueCallback<Uri[]> valueCallback, WebChromeClient.FileChooserParams fileChooserParams) {
        f2268 = (f2267 + 101) % 128;
        try {
            this.f2272.onShowFileChooser(webView, valueCallback, fileChooserParams);
        } catch (Throwable th) {
            kb.m3855(m3202((ViewConfiguration.getZoomControlsTimeout() > 0 ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0 ? 0 : -1)) + 23, ViewConfiguration.getMaximumDrawingCacheSize() >> 24, (char) (1656 - (ExpandableListView.getPackedPositionForGroup(0) > 0 ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0 ? 0 : -1)))).intern(), m3202(38 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24), 1017 - TextUtils.getOffsetAfter("", 0), (char) TextUtils.getTrimmedLength("")).intern(), th, false);
        }
        WebChromeClient webChromeClient = this.f2271;
        if (webChromeClient == null) {
            return super.onShowFileChooser(webView, valueCallback, fileChooserParams);
        }
        f2268 = (f2267 + 113) % 128;
        int i = f2268 + 35;
        f2267 = i % 128;
        if (i % 2 != 0) {
            return webChromeClient.onShowFileChooser(webView, valueCallback, fileChooserParams);
        }
        webChromeClient.onShowFileChooser(webView, valueCallback, fileChooserParams);
        throw null;
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x006e  */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x0077  */
    /* renamed from: ﾇ  reason: contains not printable characters */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object m3204(java.lang.String r5, java.util.List<java.lang.Object> r6, com.ironsource.adqualitysdk.sdk.i.ch r7) {
        /*
            r4 = this;
            int r6 = r5.hashCode()
            r7 = 1395849045(0x5332f755, float:7.6865372E11)
            r0 = 1
            r1 = 0
            if (r6 == r7) goto L_0x0040
            r7 = 1442029578(0x55f3a00a, float:3.3483586E13)
            if (r6 == r7) goto L_0x0011
            goto L_0x006b
        L_0x0011:
            int r6 = android.view.Gravity.getAbsoluteGravity(r1, r1)
            int r6 = r6 + 25
            int r7 = android.view.ViewConfiguration.getMaximumFlingVelocity()
            int r7 = r7 >> 16
            int r7 = 1055 - r7
            float r2 = android.view.ViewConfiguration.getScrollFriction()
            r3 = 0
            int r2 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            int r2 = 29271 - r2
            char r2 = (char) r2
            java.lang.String r6 = m3202(r6, r7, r2)
            java.lang.String r6 = r6.intern()
            boolean r5 = r5.equals(r6)
            if (r5 == 0) goto L_0x006b
            int r5 = f2268
            int r5 = r5 + 117
            int r5 = r5 % 128
            f2267 = r5
            goto L_0x006c
        L_0x0040:
            int r6 = android.view.View.MeasureSpec.getSize(r1)
            int r6 = r6 + 20
            int r7 = android.view.View.combineMeasuredStates(r1, r1)
            int r7 = r7 + 1080
            int r1 = android.view.ViewConfiguration.getLongPressTimeout()
            int r1 = r1 >> 16
            char r1 = (char) r1
            java.lang.String r6 = m3202(r6, r7, r1)
            java.lang.String r6 = r6.intern()
            boolean r5 = r5.equals(r6)
            if (r5 == 0) goto L_0x006b
            int r5 = f2267
            int r5 = r5 + 93
            int r5 = r5 % 128
            f2268 = r5
            r1 = r0
            goto L_0x006c
        L_0x006b:
            r1 = -1
        L_0x006c:
            if (r1 == 0) goto L_0x0077
            if (r1 == r0) goto L_0x0072
            r5 = 0
            return r5
        L_0x0072:
            java.lang.Object r5 = r4.m3203()
            return r5
        L_0x0077:
            android.webkit.WebChromeClient r5 = r4.m3201()
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.hl.m3204(java.lang.String, java.util.List, com.ironsource.adqualitysdk.sdk.i.ch):java.lang.Object");
    }

    @Deprecated
    public void onShowCustomView(View view, int i, WebChromeClient.CustomViewCallback customViewCallback) {
        int i2 = f2267 + 35;
        f2268 = i2 % 128;
        if (i2 % 2 == 0) {
            try {
                this.f2272.onShowCustomView(view, i, customViewCallback);
            } catch (Throwable th) {
                kb.m3855(m3202(KeyEvent.keyCodeFromString("") + 24, ViewConfiguration.getMaximumDrawingCacheSize() >> 24, (char) ((ExpandableListView.getPackedPositionForChild(0, 0) > 0 ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0 ? 0 : -1)) + 1657)).intern(), m3202(36 - TextUtils.lastIndexOf("", '0'), 176 - TextUtils.getOffsetAfter("", 0), (char) (ViewConfiguration.getTapTimeout() >> 16)).intern(), th, false);
            }
            WebChromeClient webChromeClient = this.f2271;
            if (webChromeClient != null) {
                f2268 = (f2267 + 69) % 128;
                webChromeClient.onShowCustomView(view, i, customViewCallback);
                return;
            }
            super.onShowCustomView(view, i, customViewCallback);
            return;
        }
        this.f2272.onShowCustomView(view, i, customViewCallback);
        throw null;
    }

    public boolean onConsoleMessage(ConsoleMessage consoleMessage) {
        try {
            this.f2272.onConsoleMessage(consoleMessage);
        } catch (Throwable th) {
            kb.m3855(m3202((ViewConfiguration.getScrollDefaultDelay() >> 16) + 24, ViewConfiguration.getDoubleTapTimeout() >> 16, (char) (View.resolveSizeAndState(0, 0, 0) + 1656)).intern(), m3202((ViewConfiguration.getLongPressTimeout() >> 16) + 37, (ViewConfiguration.getTapTimeout() >> 16) + 852, (char) ((ExpandableListView.getPackedPositionForChild(0, 0) > 0 ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0 ? 0 : -1)) + 1)).intern(), th, false);
        }
        WebChromeClient webChromeClient = this.f2271;
        if (webChromeClient != null) {
            f2268 = (f2267 + 83) % 128;
            return webChromeClient.onConsoleMessage(consoleMessage);
        }
        boolean onConsoleMessage = super.onConsoleMessage(consoleMessage);
        int i = f2268 + 47;
        f2267 = i % 128;
        if (i % 2 == 0) {
            int i2 = 31 / 0;
        }
        return onConsoleMessage;
    }
}
