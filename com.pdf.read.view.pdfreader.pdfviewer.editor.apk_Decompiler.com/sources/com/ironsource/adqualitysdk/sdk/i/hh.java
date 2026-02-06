package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.PointF;
import android.media.AudioTrack;
import android.net.http.SslError;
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
import android.webkit.ClientCertRequest;
import android.webkit.HttpAuthHandler;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.SslErrorHandler;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.ExpandableListView;
import com.ironsource.adqualitysdk.sdk.i.bb;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import java.nio.ByteBuffer;

public class hh extends WebViewClient implements bb.e, ck {

    /* renamed from: ﮐ  reason: contains not printable characters */
    private static int f2239 = 1;

    /* renamed from: ﻐ  reason: contains not printable characters */
    private static int f2240;

    /* renamed from: ﻛ  reason: contains not printable characters */
    private static long f2241 = -3310082484054891463L;

    /* renamed from: ﾒ  reason: contains not printable characters */
    private static char[] f2242;

    /* renamed from: ｋ  reason: contains not printable characters */
    private WebViewClient f2243;

    /* renamed from: ﾇ  reason: contains not printable characters */
    private WebViewClient f2244;

    static {
        char[] cArr = new char[IronSourceError.ERROR_RV_LOAD_FAIL_WRONG_AUCTION_ID];
        ByteBuffer.wrap("\u0000Wd\\È\u0010,ýõxY!½Ì!¤hê_N\u001d²Ø\u0016¡{{ß4Cÿ§»\fcpOÔ\u001b8ß\u0000EdKÈ\u0000,Äõ=Y?½á!èlênN\u0011²à\u0016{mß#Cõ§§\fgpIÔT8Þ\u0001pe-Éý-®LöJZ\u0010¾Ü\"Ië=O÷³\u0018v|Qà:DÀ¨\rEq3Õý9«-\u0002Kf\u0005ÊÜ.À\u0000EdKÈ\u0000,Äõ=Y?½á!èlêuN\u0001²Å\u0016{wß9CÓ§¥\fkp^Ô\u001a8ÙÆ\u0001le0Éþ-¿oöXZ:¾Ø\"Rë+Oû³¯\u0018a|hà\u0004DÃ¨¤\rNq;Õ÷9¥k\u0002Yf_ÊÅ.N÷r.©J§æì\u0002(¾zÛÑwÓ\r\u000f\u0004¨Ä`ý\f8`UñÏm\u0019K\"^¥ú¸\u00162²b/KÁç\u0011\u0003B¼ Ø¦tü0\fy©¥ÅÑa\u001br6R½ÎÖj,e#©_ßû\u0011\u0017G°Á, Hþä-\u0000p½«ÙÄu\f\b\u0000EdKÈ\u0000,Äõ=Y?½á!èlêuN\u0001²Å\u0016{wß9CÓ§¥\fkp^Ô\u001a8ÙÆ\u0001le0Éþ-¿oöXZ:¾Ø\"Rë+Oû³¯\u0018a|hà\u0004DÃ¨¤\rNq;Õ÷9¥k\u0002Yf_ÊÂ.S÷.[ñ¿¾$r\u0016H,Çd\u0003ØQ½ú\u0011øõ&i/Î«¢©\u0006Öú'^K3ªä\u000b2ï`D 8p\u0005ÔOI-þ1ehÚ¾\u0012Óö\u001bjTÏ£ú\u001aó\u0014__»\u0007ÉbbÎ`*¾¶·\u00113}1ÙN%¿Óì2H|Ôª0ø8ç\u0016C\u000b¯\u000b×\u0010òf^©ºð\u0005\u001aa\nÍD)µË\u0010\u0017|cØ©\u0000EdKÈ\u0000,Äõ=Y?½á!èlênN\u0011²à\u0016{mß#Cõ§§\fgpIÔT8Â\u0001Se7Éð-®QöYZ\u0006¾Á\"Rë:O÷\u0000EdKÈ\u0000,Äõ=Y?½á!èlênN\u0011²à\u0016{mß#Cõ§§\fgpIÔT8Þ\u0001pe-Éý-®JöRZ\u0001¾Ë\"Cë<Oâ³¿\u0018V|Xà\u0007DÚ¨\rRq.A\u0012%\u001cWmÑÁ´j\u0018hü¶`¿Ç;«9\u000fFó·WÛ::t\u0002¢æðM01\u001e\u0003yÝß@\u001c$`©lÐÓ5·\u0005\u001b[ÿ«cÕÆ\u0013ªg\u000e·òùY0=\u001e¡Rl¸\b¶¤ý@9ükÀ5ÂÑ\u001cM\u0015ê\"ìÞ\u001dzq\u0017³Þ/\bËZ`\u001c´¸©T?ðum°\tÀ¥\u000fARþ·6íÒ7N_ë¯Ö#\u0000ßDO¼+²ùc=ßoºÄ\u0016Æò\u0018n\u0011É¥\u0001èý\u0019Yu4Ú\f\fè^C?°­w;ÓqN *Î\u001ab^Ý¨¹ \u0015ÿñ\"m|È´¤É\u0000\u0018üAW3«¯á\u0000EdKÈ\u0000,Äõ=Y?½á!ènêTN5²Ã\u0016{sß\u0005Cõ§º\fwpYÔ\u00198Ä\u0001le1Éþ-¤N\"*,gb£Þñ»Z\u0017XóoÈ\u000b¤\t\u0000vüXë5\nD\réÀB\u0000>.3v®ÒîO-+OcÌÜ\u0010¸>\u0014Dð lóÉ.¥J\u0001ýÈV+23®b\n¼æàC4?D\u000fÁkÏÇ#@\u0012ú¹V»²e.lèåêA½d\u0019\btéÐ§Lq¨#\u0003ãÍÛÐ7F\f\u000eÉj¹Æv\"+îùÎU±N-0×ä±@S¼=\u0017òsÖï0§T©øâ\u001c& tÅßiÝ\u0003\u0011\n¶Ú~ó\u0002&nKïÁs\u0017E<@«ä¶\b ¬j1¯Ußù\u0010\u001dM¢Æ¨jò(\u0012F·®ÛÒ\u0015G(LÐñt?~=AÝå\u0000\t[®2¯Vá|\u0018´ÏP\u000bìYò%ðÁ.]'ú­2ÐÎ\u000fjC\u0007¿£ÿ?Ûip¿\f¨ÜD\u000bàG}ð\u0019øµ0QWî©&ßÂ\b^^ûò3\u001eÏhd¢\u0000×8\u0014Ôdq\rç©(EQâ¯~\u001aÍ¶\u001aRUï)²M¼á÷\u00053¹aÜÊpÈ\u0016\b\u001f¯Ãgæ\u0017?{RöÔj\u0002P%Y¾ý£\u00115µ(ºLÊà\u0005\u0004X»ß½sç=\u000bX®£ÂÚf\u0015}1U¾Éém\nz$§XØü\u0001\u0010H·õãí=¦Ùbe0\u0000¬HGÔNsÊ\u001fÈ»·GFã*Ë*¶SR\u0001ùÁï!òÍxi(ôÖ<[Ø\bgê\u0003ì¯¶Kz×3rï\u001eºQF&íÇâ\u0015±]+øéÇU£[\u000f\u0010ëÔW2-/zñæøA|-~\u0001uðÑ¼}\u00183å`·Ëw·Y\u0013DÿÒ[ÆZ¢&\u000eéê»U}1H\tyÛå@{,,ûtßb»H'\bË\u0000EdKÈ\u0000,Äõ=Y?½á!èlênN\u0011²à\u0016{mß#Cõ§§\fgpIÔT8Â\u0001Le;Éð-¦föZ\u001d¾Ï\"Gë<Oö\u0000EdKÈ\u0000,Äõ=Y?½á!èlênN\u0011²à\u0016{mß#Cõ§§\fgpIÔT8Â\u0001Me=Éò-¯jöJZ\u0010¾Ê\"«Oë>Oû³¥\u0018V|Xà\u0007DÚ¨\rRq.6©R§þì\u001a(¦zÃÑoÓ\r\u0017\u0004°Üxý\f `MéÏu\u0019K:F¥â¸\u000e.ªd7¡SÑÿ\u001e\u001bC¤À¦lü&\u0014C±¸ÝÁy\u000eb.J£Öõr1ûcm3&×âk°\u000e\u001b¢\u0019FÇÚÎ}J\u0011Hµ7IÆíªK$\u0005¸Ó\\÷Ao/rÃäg®úk\u001b2ÙÖi@\rh¡\u0003EúÙ®|e\u0010\u001a´ÇHãet\u001b>¿ì¿¿ÛwÞ$/NJ¤æþ\u0002'u9½UµñÎ\r\u0016©kÄ¯`êü?\u0018R³¶ÏkÉ\u001b#J\u0000gd\\È\u0006,ÿõJY3½í!hê_N\u0004²ï\u0016{wß2Cþ§½".getBytes("ISO-8859-1")).asCharBuffer().get(cArr, 0, IronSourceError.ERROR_RV_LOAD_FAIL_WRONG_AUCTION_ID);
        f2242 = cArr;
    }

    public hh(WebViewClient webViewClient, WebViewClient webViewClient2) {
        this.f2243 = webViewClient;
        this.f2244 = webViewClient2;
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    private boolean m3187() {
        int i = f2239 + 21;
        f2240 = i % 128;
        if (i % 2 == 0) {
            WebViewClient webViewClient = this.f2243;
            boolean z = false;
            if (webViewClient == null || webViewClient.getClass().equals(WebViewClient.class)) {
                int i2 = f2240 + 43;
                f2239 = i2 % 128;
                if (i2 % 2 == 0) {
                    int i3 = 68 / 0;
                }
                return false;
            }
            int i4 = f2240 + 5;
            f2239 = i4 % 128;
            if (i4 % 2 == 0) {
                z = true;
            }
            return !z;
        }
        throw null;
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    private WebViewClient m3189() {
        int i = (f2239 + 41) % 128;
        f2240 = i;
        WebViewClient webViewClient = this.f2243;
        int i2 = i + 101;
        f2239 = i2 % 128;
        if (i2 % 2 != 0) {
            return webViewClient;
        }
        throw null;
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    private Object m3191() {
        int i = f2239;
        WebViewClient webViewClient = this.f2244;
        f2240 = (i + 69) % 128;
        return webViewClient;
    }

    public void doUpdateVisitedHistory(WebView webView, String str, boolean z) {
        int i = f2240 + 3;
        f2239 = i % 128;
        if (i % 2 != 0) {
            try {
                this.f2244.doUpdateVisitedHistory(webView, str, z);
            } catch (Throwable th) {
                kb.m3855(m3186(22 - View.MeasureSpec.makeMeasureSpec(0, 0), KeyEvent.keyCodeFromString(""), (char) (AndroidCharacter.getMirror('0') - '0')).intern(), m3186(ExpandableListView.getPackedPositionGroup(0) + 43, (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 522, (char) (TextUtils.lastIndexOf("", '0') + 20072)).intern(), th, false);
            }
            WebViewClient webViewClient = this.f2243;
            if (webViewClient != null) {
                f2240 = (f2239 + 85) % 128;
                webViewClient.doUpdateVisitedHistory(webView, str, z);
                return;
            }
            super.doUpdateVisitedHistory(webView, str, z);
            f2239 = (f2240 + 41) % 128;
            return;
        }
        this.f2244.doUpdateVisitedHistory(webView, str, z);
        throw null;
    }

    public void onFormResubmission(WebView webView, Message message, Message message2) {
        int i = f2239 + 87;
        f2240 = i % 128;
        if (i % 2 == 0) {
            try {
                this.f2244.onFormResubmission(webView, message, message2);
            } catch (Throwable th) {
                kb.m3855(m3186(KeyEvent.normalizeMetaState(0) + 22, TextUtils.lastIndexOf("", '0', 0, 0) + 1, (char) (ExpandableListView.getPackedPositionChild(0) + 1)).intern(), m3186((ViewConfiguration.getWindowTouchSlop() >> 8) + 39, TextUtils.indexOf("", "") + 456, (char) (ExpandableListView.getPackedPositionGroup(0) + 20473)).intern(), th, false);
            }
            try {
                WebViewClient webViewClient = this.f2243;
                if (webViewClient != null) {
                    f2240 = (f2239 + 107) % 128;
                    webViewClient.onFormResubmission(webView, message, message2);
                    return;
                }
                super.onFormResubmission(webView, message, message2);
            } catch (Error e) {
                kb.m3855(m3186((TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 22, ViewConfiguration.getDoubleTapTimeout() >> 16, (char) (TextUtils.indexOf("", '0') + 1)).intern(), m3186(27 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)), Color.red(0) + 495, (char) (1 - (Process.getElapsedCpuTime() > 0 ? 1 : (Process.getElapsedCpuTime() == 0 ? 0 : -1)))).intern(), (Throwable) e, false);
            }
        } else {
            this.f2244.onFormResubmission(webView, message, message2);
            throw null;
        }
    }

    public void onLoadResource(WebView webView, String str) {
        f2240 = (f2239 + 9) % 128;
        try {
            this.f2244.onLoadResource(webView, str);
        } catch (Throwable th) {
            kb.m3855(m3186(21 - MotionEvent.axisFromString(""), View.combineMeasuredStates(0, 0), (char) TextUtils.getTrimmedLength("")).intern(), m3186(34 - MotionEvent.axisFromString(""), 303 - (ViewConfiguration.getTapTimeout() >> 16), (char) View.resolveSizeAndState(0, 0, 0)).intern(), th, false);
        }
        WebViewClient webViewClient = this.f2243;
        if (webViewClient != null) {
            f2240 = (f2239 + 87) % 128;
            webViewClient.onLoadResource(webView, str);
            return;
        }
        super.onLoadResource(webView, str);
        int i = f2240 + 85;
        f2239 = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }

    public void onPageCommitVisible(WebView webView, String str) {
        int i = f2239 + 71;
        f2240 = i % 128;
        if (i % 2 == 0) {
            try {
                this.f2244.onPageCommitVisible(webView, str);
            } catch (Throwable th) {
                kb.m3855(m3186((SystemClock.currentThreadTimeMillis() > -1 ? 1 : (SystemClock.currentThreadTimeMillis() == -1 ? 0 : -1)) + 21, (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)), (char) (((byte) KeyEvent.getModifierMetaStateMask()) + 1)).intern(), m3186(TextUtils.lastIndexOf("", '0', 0, 0) + 35, 234 - TextUtils.indexOf("", "", 0), (char) (Color.blue(0) + 18631)).intern(), th, false);
            }
            WebViewClient webViewClient = this.f2243;
            if (webViewClient != null) {
                int i2 = f2239 + 71;
                f2240 = i2 % 128;
                if (i2 % 2 == 0) {
                    webViewClient.onPageCommitVisible(webView, str);
                } else {
                    webViewClient.onPageCommitVisible(webView, str);
                    throw null;
                }
            } else {
                super.onPageCommitVisible(webView, str);
            }
        } else {
            this.f2244.onPageCommitVisible(webView, str);
            throw null;
        }
    }

    public void onPageFinished(WebView webView, String str) {
        int i = f2240 + 63;
        f2239 = i % 128;
        if (i % 2 != 0) {
            try {
                this.f2244.onPageFinished(webView, str);
            } catch (Throwable th) {
                kb.m3855(m3186(22 - TextUtils.getCapsMode("", 0, 0), -1 - TextUtils.lastIndexOf("", '0'), (char) Color.blue(0)).intern(), m3186(35 - View.MeasureSpec.getSize(0), 268 - (Process.myTid() >> 22), (char) (38751 - TextUtils.getCapsMode("", 0, 0))).intern(), th, false);
            }
            WebViewClient webViewClient = this.f2243;
            if (webViewClient != null) {
                f2240 = (f2239 + 5) % 128;
                webViewClient.onPageFinished(webView, str);
                return;
            }
            super.onPageFinished(webView, str);
            return;
        }
        this.f2244.onPageFinished(webView, str);
        throw null;
    }

    public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        int i = f2240 + 117;
        f2239 = i % 128;
        if (i % 2 != 0) {
            try {
                this.f2244.onPageStarted(webView, str, bitmap);
            } catch (Throwable th) {
                kb.m3855(m3186(Process.getGidForName("") + 23, ViewConfiguration.getMaximumDrawingCacheSize() >> 24, (char) (-1 - TextUtils.lastIndexOf("", '0', 0))).intern(), m3186(34 - (ViewConfiguration.getFadingEdgeLength() >> 16), 235 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)), (char) (18631 - Color.blue(0))).intern(), th, false);
            }
            WebViewClient webViewClient = this.f2243;
            if (webViewClient != null) {
                int i2 = f2240 + 113;
                f2239 = i2 % 128;
                if (i2 % 2 == 0) {
                    webViewClient.onPageStarted(webView, str, bitmap);
                    int i3 = 40 / 0;
                    return;
                }
                webViewClient.onPageStarted(webView, str, bitmap);
                return;
            }
            super.onPageStarted(webView, str, bitmap);
            return;
        }
        this.f2244.onPageStarted(webView, str, bitmap);
        throw null;
    }

    public void onReceivedClientCertRequest(WebView webView, ClientCertRequest clientCertRequest) {
        int i = f2239 + 67;
        f2240 = i % 128;
        if (i % 2 == 0) {
            try {
                this.f2244.onReceivedClientCertRequest(webView, clientCertRequest);
            } catch (Throwable th) {
                kb.m3855(m3186(MotionEvent.axisFromString("") + 23, -1 - TextUtils.indexOf("", '0'), (char) TextUtils.indexOf("", "", 0, 0)).intern(), m3186((ExpandableListView.getPackedPositionForChild(0, 0) > 0 ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0 ? 0 : -1)) + 49, Process.getGidForName("") + IronSourceError.ERROR_BN_LOAD_EXCEPTION, (char) (12514 - (ExpandableListView.getPackedPositionForGroup(0) > 0 ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0 ? 0 : -1)))).intern(), th, false);
            }
            try {
                WebViewClient webViewClient = this.f2243;
                if (webViewClient != null) {
                    webViewClient.onReceivedClientCertRequest(webView, clientCertRequest);
                    return;
                }
                super.onReceivedClientCertRequest(webView, clientCertRequest);
                f2239 = (f2240 + 75) % 128;
            } catch (Throwable th2) {
                kb.m3855(m3186(21 - Process.getGidForName(""), ((byte) KeyEvent.getModifierMetaStateMask()) + 1, (char) (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1))).intern(), m3186((ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 50, TextUtils.getOffsetBefore("", 0) + 652, (char) (Gravity.getAbsoluteGravity(0, 0) + 31951)).intern(), th2, false);
            }
        } else {
            this.f2244.onReceivedClientCertRequest(webView, clientCertRequest);
            throw null;
        }
    }

    public void onReceivedError(WebView webView, int i, String str, String str2) {
        int i2 = f2239 + 9;
        f2240 = i2 % 128;
        if (i2 % 2 == 0) {
            try {
                this.f2244.onReceivedError(webView, i, str, str2);
            } catch (Throwable th) {
                kb.m3855(m3186(22 - View.MeasureSpec.makeMeasureSpec(0, 0), (SystemClock.elapsedRealtime() > 0 ? 1 : (SystemClock.elapsedRealtime() == 0 ? 0 : -1)) - 1, (char) (ViewConfiguration.getFadingEdgeLength() >> 16)).intern(), m3186(36 - (ViewConfiguration.getWindowTouchSlop() >> 8), 420 - ExpandableListView.getPackedPositionGroup(0), (char) (27901 - Color.argb(0, 0, 0, 0))).intern(), th, false);
            }
            WebViewClient webViewClient = this.f2243;
            if (webViewClient != null) {
                int i3 = f2240 + 1;
                f2239 = i3 % 128;
                if (i3 % 2 == 0) {
                    webViewClient.onReceivedError(webView, i, str, str2);
                    int i4 = 38 / 0;
                } else {
                    webViewClient.onReceivedError(webView, i, str, str2);
                }
                int i5 = f2239 + 79;
                f2240 = i5 % 128;
                if (i5 % 2 != 0) {
                    int i6 = 27 / 0;
                    return;
                }
                return;
            }
            super.onReceivedError(webView, i, str, str2);
            return;
        }
        this.f2244.onReceivedError(webView, i, str, str2);
        throw null;
    }

    public void onReceivedHttpAuthRequest(WebView webView, HttpAuthHandler httpAuthHandler, String str, String str2) {
        int i = f2239 + 75;
        f2240 = i % 128;
        if (i % 2 == 0) {
            try {
                this.f2244.onReceivedHttpAuthRequest(webView, httpAuthHandler, str, str2);
            } catch (Throwable th) {
                kb.m3855(m3186(23 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)), View.MeasureSpec.makeMeasureSpec(0, 0), (char) (ViewConfiguration.getLongPressTimeout() >> 16)).intern(), m3186((ViewConfiguration.getMaximumFlingVelocity() >> 16) + 46, 703 - (ViewConfiguration.getJumpTapTimeout() >> 16), (char) ((KeyEvent.getMaxKeyCode() >> 16) + 10743)).intern(), th, false);
            }
            WebViewClient webViewClient = this.f2243;
            if (webViewClient != null) {
                int i2 = f2239 + 119;
                f2240 = i2 % 128;
                if (i2 % 2 == 0) {
                    webViewClient.onReceivedHttpAuthRequest(webView, httpAuthHandler, str, str2);
                } else {
                    webViewClient.onReceivedHttpAuthRequest(webView, httpAuthHandler, str, str2);
                    throw null;
                }
            } else {
                super.onReceivedHttpAuthRequest(webView, httpAuthHandler, str, str2);
            }
        } else {
            this.f2244.onReceivedHttpAuthRequest(webView, httpAuthHandler, str, str2);
            throw null;
        }
    }

    public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
        try {
            this.f2244.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
            f2240 = (f2239 + 81) % 128;
        } catch (Throwable th) {
            kb.m3855(m3186(23 - (ViewConfiguration.getZoomControlsTimeout() > 0 ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0 ? 0 : -1)), ViewConfiguration.getScrollDefaultDelay() >> 16, (char) (ImageFormat.getBitsPerPixel(0) + 1)).intern(), m3186(ImageFormat.getBitsPerPixel(0) + 41, (ViewConfiguration.getFadingEdgeLength() >> 16) + 910, (char) ((ViewConfiguration.getFadingEdgeLength() >> 16) + 14060)).intern(), th, false);
        }
        WebViewClient webViewClient = this.f2243;
        if (webViewClient != null) {
            int i = f2240 + 73;
            f2239 = i % 128;
            if (i % 2 != 0) {
                webViewClient.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
            } else {
                webViewClient.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
                throw null;
            }
        } else {
            super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
            int i2 = f2239 + Sdk$SDKError.Reason.INVALID_RI_ENDPOINT_VALUE;
            f2240 = i2 % 128;
            if (i2 % 2 != 0) {
                throw null;
            }
        }
    }

    public void onReceivedLoginRequest(WebView webView, String str, String str2, String str3) {
        f2239 = (f2240 + 79) % 128;
        try {
            this.f2244.onReceivedLoginRequest(webView, str, str2, str3);
        } catch (Throwable th) {
            kb.m3855(m3186((ViewConfiguration.getKeyRepeatDelay() >> 16) + 22, 1 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)), (char) (-1 - TextUtils.indexOf("", '0', 0, 0))).intern(), m3186(43 - (ViewConfiguration.getScrollBarFadeDuration() >> 16), (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 867, (char) View.resolveSize(0, 0)).intern(), th, false);
        }
        WebViewClient webViewClient = this.f2243;
        if (webViewClient != null) {
            f2240 = (f2239 + 25) % 128;
            webViewClient.onReceivedLoginRequest(webView, str, str2, str3);
            return;
        }
        super.onReceivedLoginRequest(webView, str, str2, str3);
    }

    public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
        int i = f2239 + 105;
        f2240 = i % 128;
        if (i % 2 != 0) {
            try {
                this.f2244.onReceivedSslError(webView, sslErrorHandler, sslError);
                int i2 = 15 / 0;
            } catch (Throwable th) {
                kb.m3855(m3186(21 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0 ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0 ? 0 : -1)), -1 - ImageFormat.getBitsPerPixel(0), (char) (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1))).intern(), m3186(39 - View.getDefaultSize(0, 0), 565 - KeyEvent.keyCodeFromString(""), (char) (AndroidCharacter.getMirror('0') + 3924)).intern(), th, false);
            }
        } else {
            this.f2244.onReceivedSslError(webView, sslErrorHandler, sslError);
        }
        WebViewClient webViewClient = this.f2243;
        if (webViewClient != null) {
            int i3 = f2240 + Sdk$SDKError.Reason.INVALID_RI_ENDPOINT_VALUE;
            f2239 = i3 % 128;
            if (i3 % 2 != 0) {
                webViewClient.onReceivedSslError(webView, sslErrorHandler, sslError);
            } else {
                webViewClient.onReceivedSslError(webView, sslErrorHandler, sslError);
                throw null;
            }
        } else {
            super.onReceivedSslError(webView, sslErrorHandler, sslError);
        }
    }

    public boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        f2240 = (f2239 + 53) % 128;
        try {
            this.f2244.onRenderProcessGone(webView, renderProcessGoneDetail);
            f2240 = (f2239 + 71) % 128;
        } catch (Throwable th) {
            kb.m3855(m3186(Color.blue(0) + 22, ExpandableListView.getPackedPositionType(0), (char) Color.blue(0)).intern(), m3186(40 - View.MeasureSpec.makeMeasureSpec(0, 0), 950 - (ViewConfiguration.getMaximumFlingVelocity() >> 16), (char) (TextUtils.lastIndexOf("", '0', 0) + 64295)).intern(), th, false);
        }
        WebViewClient webViewClient = this.f2243;
        if (webViewClient == null) {
            return true;
        }
        f2239 = (f2240 + 35) % 128;
        return webViewClient.onRenderProcessGone(webView, renderProcessGoneDetail);
    }

    public void onScaleChanged(WebView webView, float f, float f2) {
        int i = f2240 + 47;
        f2239 = i % 128;
        if (i % 2 == 0) {
            try {
                this.f2244.onScaleChanged(webView, f, f2);
                int i2 = 43 / 0;
            } catch (Throwable th) {
                kb.m3855(m3186(23 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0 ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0 ? 0 : -1)), TextUtils.indexOf("", "", 0), (char) (1 - (Process.getElapsedCpuTime() > 0 ? 1 : (Process.getElapsedCpuTime() == 0 ? 0 : -1)))).intern(), m3186(35 - (ViewConfiguration.getPressedStateDuration() >> 16), 832 - ((Process.getThreadPriority(0) + 20) >> 6), (char) (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1))).intern(), th, false);
            }
        } else {
            this.f2244.onScaleChanged(webView, f, f2);
        }
        WebViewClient webViewClient = this.f2243;
        if (webViewClient != null) {
            f2240 = (f2239 + 3) % 128;
            webViewClient.onScaleChanged(webView, f, f2);
            return;
        }
        super.onScaleChanged(webView, f, f2);
    }

    public void onTooManyRedirects(WebView webView, Message message, Message message2) {
        f2239 = (f2240 + 63) % 128;
        try {
            this.f2244.onTooManyRedirects(webView, message, message2);
        } catch (Throwable th) {
            kb.m3855(m3186(22 - (ViewConfiguration.getScrollBarFadeDuration() >> 16), ViewConfiguration.getMaximumFlingVelocity() >> 16, (char) Gravity.getAbsoluteGravity(0, 0)).intern(), m3186((KeyEvent.getMaxKeyCode() >> 16) + 39, 381 - (ViewConfiguration.getWindowTouchSlop() >> 8), (char) (16727 - View.resolveSize(0, 0))).intern(), th, false);
        }
        WebViewClient webViewClient = this.f2243;
        if (webViewClient != null) {
            webViewClient.onTooManyRedirects(webView, message, message2);
            return;
        }
        super.onTooManyRedirects(webView, message, message2);
        f2240 = (f2239 + 39) % 128;
    }

    public void onUnhandledKeyEvent(WebView webView, KeyEvent keyEvent) {
        int i = f2240 + 105;
        f2239 = i % 128;
        if (i % 2 != 0) {
            try {
                this.f2244.onUnhandledKeyEvent(webView, keyEvent);
            } catch (Throwable th) {
                kb.m3855(m3186(Color.red(0) + 22, (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)), (char) KeyEvent.normalizeMetaState(0)).intern(), m3186(40 - (ViewConfiguration.getScrollDefaultDelay() >> 16), 792 - TextUtils.indexOf("", "", 0, 0), (char) (Color.rgb(0, 0, 0) + 16828176)).intern(), th, false);
            }
            WebViewClient webViewClient = this.f2243;
            if (webViewClient != null) {
                webViewClient.onUnhandledKeyEvent(webView, keyEvent);
                int i2 = f2239 + 107;
                f2240 = i2 % 128;
                if (i2 % 2 != 0) {
                    int i3 = 35 / 0;
                    return;
                }
                return;
            }
            super.onUnhandledKeyEvent(webView, keyEvent);
            return;
        }
        this.f2244.onUnhandledKeyEvent(webView, keyEvent);
        throw null;
    }

    public WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
        int i = f2239 + 95;
        f2240 = i % 128;
        if (i % 2 != 0) {
            try {
                this.f2244.shouldInterceptRequest(webView, str);
                int i2 = 97 / 0;
            } catch (Throwable th) {
                kb.m3855(m3186(ExpandableListView.getPackedPositionGroup(0) + 22, ViewConfiguration.getScrollBarFadeDuration() >> 16, (char) Color.alpha(0)).intern(), m3186(43 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)), 338 - (ExpandableListView.getPackedPositionForGroup(0) > 0 ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0 ? 0 : -1)), (char) Color.green(0)).intern(), th, false);
            }
        } else {
            this.f2244.shouldInterceptRequest(webView, str);
        }
        f2240 = (f2239 + 49) % 128;
        WebViewClient webViewClient = this.f2243;
        if (webViewClient == null) {
            return super.shouldInterceptRequest(webView, str);
        }
        f2240 = (f2239 + 85) % 128;
        return webViewClient.shouldInterceptRequest(webView, str);
    }

    public boolean shouldOverrideKeyEvent(WebView webView, KeyEvent keyEvent) {
        try {
            this.f2244.shouldOverrideKeyEvent(webView, keyEvent);
            f2240 = (f2239 + 53) % 128;
        } catch (Throwable th) {
            kb.m3855(m3186((ViewConfiguration.getPressedStateDuration() >> 16) + 22, (SystemClock.elapsedRealtime() > 0 ? 1 : (SystemClock.elapsedRealtime() == 0 ? 0 : -1)) - 1, (char) (TextUtils.lastIndexOf("", '0') + 1)).intern(), m3186(43 - (ExpandableListView.getPackedPositionForGroup(0) > 0 ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0 ? 0 : -1)), 750 - (Process.getElapsedCpuTime() > 0 ? 1 : (Process.getElapsedCpuTime() == 0 ? 0 : -1)), (char) (62886 - (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)))).intern(), th, false);
        }
        WebViewClient webViewClient = this.f2243;
        if (webViewClient == null) {
            return super.shouldOverrideKeyEvent(webView, keyEvent);
        }
        f2239 = (f2240 + 31) % 128;
        return webViewClient.shouldOverrideKeyEvent(webView, keyEvent);
    }

    public boolean shouldOverrideUrlLoading(WebView webView, String str) {
        f2239 = (f2240 + 3) % 128;
        boolean r2 = m3188(webView, str, false);
        f2239 = (f2240 + 5) % 128;
        return r2;
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0074  */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x007d  */
    /* renamed from: ﾇ  reason: contains not printable characters */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object m3192(java.lang.String r5, java.util.List<java.lang.Object> r6, com.ironsource.adqualitysdk.sdk.i.ch r7) {
        /*
            r4 = this;
            int r6 = r5.hashCode()
            r7 = 368095040(0x15f0af40, float:9.7211724E-26)
            r0 = 0
            r1 = 1
            r2 = 0
            if (r6 == r7) goto L_0x0043
            r7 = 381550901(0x16be0135, float:3.0696917E-25)
            if (r6 == r7) goto L_0x0012
            goto L_0x0071
        L_0x0012:
            int r6 = android.view.View.combineMeasuredStates(r2, r2)
            int r6 = 23 - r6
            int r7 = android.view.ViewConfiguration.getTapTimeout()
            int r7 = r7 >> 16
            int r7 = r7 + 990
            float r3 = android.util.TypedValue.complexToFloat(r2)
            int r0 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            r3 = 49112(0xbfd8, float:6.882E-41)
            int r3 = r3 - r0
            char r0 = (char) r3
            java.lang.String r6 = m3186((int) r6, (int) r7, (char) r0)
            java.lang.String r6 = r6.intern()
            boolean r5 = r5.equals(r6)
            if (r5 == r1) goto L_0x003a
            goto L_0x0071
        L_0x003a:
            int r5 = f2240
            int r5 = r5 + 75
            int r5 = r5 % 128
            f2239 = r5
            goto L_0x0072
        L_0x0043:
            float r6 = android.util.TypedValue.complexToFloat(r2)
            int r6 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
            int r6 = r6 + 18
            int r7 = android.view.KeyEvent.getModifierMetaStateMask()
            byte r7 = (byte) r7
            int r7 = r7 + 1014
            int r0 = android.view.ViewConfiguration.getScrollDefaultDelay()
            int r0 = r0 >> 16
            char r0 = (char) r0
            java.lang.String r6 = m3186((int) r6, (int) r7, (char) r0)
            java.lang.String r6 = r6.intern()
            boolean r5 = r5.equals(r6)
            if (r5 == 0) goto L_0x0071
            int r5 = f2239
            int r5 = r5 + 93
            int r5 = r5 % 128
            f2240 = r5
            r2 = r1
            goto L_0x0072
        L_0x0071:
            r2 = -1
        L_0x0072:
            if (r2 == 0) goto L_0x007d
            if (r2 == r1) goto L_0x0078
            r5 = 0
            return r5
        L_0x0078:
            java.lang.Object r5 = r4.m3191()
            return r5
        L_0x007d:
            android.webkit.WebViewClient r5 = r4.m3189()
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.hh.m3192(java.lang.String, java.util.List, com.ironsource.adqualitysdk.sdk.i.ch):java.lang.Object");
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    private boolean m3188(WebView webView, String str, boolean z) {
        try {
            if (this.f2244.shouldOverrideUrlLoading(webView, str) || z) {
                WebViewClient webViewClient = this.f2243;
                if (webViewClient instanceof hh) {
                    f2239 = (f2240 + Sdk$SDKError.Reason.TPAT_ERROR_VALUE) % 128;
                    ((hh) webViewClient).m3188(webView, str, true);
                }
                return true;
            }
        } catch (Throwable th) {
            kb.m3855(m3186((PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 22, (SystemClock.currentThreadTimeMillis() > -1 ? 1 : (SystemClock.currentThreadTimeMillis() == -1 ? 0 : -1)) - 1, (char) View.MeasureSpec.getSize(0)).intern(), m3186((ViewConfiguration.getScrollDefaultDelay() >> 16) + 50, (ExpandableListView.getPackedPositionForChild(0, 0) > 0 ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0 ? 0 : -1)) + 23, (char) (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1))).intern(), th, false);
        }
        if (m3187()) {
            int i = f2240 + 115;
            f2239 = i % 128;
            if (i % 2 != 0) {
                try {
                    return this.f2243.shouldOverrideUrlLoading(webView, str);
                } catch (Throwable th2) {
                    kb.m3855(m3186((TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 22, View.getDefaultSize(0, 0), (char) (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1))).intern(), m3186((AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 52, (ViewConfiguration.getScrollDefaultDelay() >> 16) + 72, (char) KeyEvent.keyCodeFromString("")).intern(), th2, false);
                }
            } else {
                this.f2243.shouldOverrideUrlLoading(webView, str);
                throw null;
            }
        }
        return super.shouldOverrideUrlLoading(webView, str);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x0027, code lost:
        if (r11 != false) goto L_0x0029;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0025, code lost:
        if (r8.f2244.shouldOverrideUrlLoading(r9, r10) == false) goto L_0x0027;
     */
    /* renamed from: ｋ  reason: contains not printable characters */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private boolean m3190(android.webkit.WebView r9, android.webkit.WebResourceRequest r10, boolean r11) {
        /*
            r8 = this;
            int r0 = f2240
            int r0 = r0 + 73
            int r1 = r0 % 128
            f2239 = r1
            int r0 = r0 % 2
            java.lang.String r1 = ""
            r2 = 1
            r3 = 0
            if (r0 != 0) goto L_0x001f
            android.webkit.WebViewClient r0 = r8.f2244     // Catch:{ all -> 0x001d }
            boolean r0 = r0.shouldOverrideUrlLoading(r9, r10)     // Catch:{ all -> 0x001d }
            r4 = 23
            int r4 = r4 / r3
            r0 = r0 ^ r2
            if (r0 == r2) goto L_0x0027
            goto L_0x0029
        L_0x001d:
            r11 = move-exception
            goto L_0x003d
        L_0x001f:
            android.webkit.WebViewClient r0 = r8.f2244     // Catch:{ all -> 0x001d }
            boolean r0 = r0.shouldOverrideUrlLoading(r9, r10)     // Catch:{ all -> 0x001d }
            if (r0 != 0) goto L_0x0029
        L_0x0027:
            if (r11 == 0) goto L_0x007a
        L_0x0029:
            android.webkit.WebViewClient r11 = r8.f2243     // Catch:{ all -> 0x001d }
            boolean r0 = r11 instanceof com.ironsource.adqualitysdk.sdk.i.hh     // Catch:{ all -> 0x001d }
            if (r0 == 0) goto L_0x003c
            int r0 = f2239
            int r0 = r0 + 69
            int r0 = r0 % 128
            f2240 = r0
            com.ironsource.adqualitysdk.sdk.i.hh r11 = (com.ironsource.adqualitysdk.sdk.i.hh) r11     // Catch:{ all -> 0x001d }
            r11.m3190(r9, r10, r2)     // Catch:{ all -> 0x001d }
        L_0x003c:
            return r2
        L_0x003d:
            int r0 = android.view.View.MeasureSpec.getSize(r3)
            int r0 = r0 + 22
            int r2 = android.view.KeyEvent.keyCodeFromString(r1)
            int r4 = android.os.Process.myPid()
            int r4 = r4 >> 22
            char r4 = (char) r4
            java.lang.String r0 = m3186((int) r0, (int) r2, (char) r4)
            java.lang.String r0 = r0.intern()
            long r4 = android.os.SystemClock.uptimeMillis()
            r6 = 0
            int r2 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            int r2 = r2 + 53
            int r4 = android.view.Gravity.getAbsoluteGravity(r3, r3)
            int r4 = 124 - r4
            r5 = 48
            int r5 = android.text.TextUtils.lastIndexOf(r1, r5)
            int r5 = 12011 - r5
            char r5 = (char) r5
            java.lang.String r2 = m3186((int) r2, (int) r4, (char) r5)
            java.lang.String r2 = r2.intern()
            com.ironsource.adqualitysdk.sdk.i.kb.m3855((java.lang.String) r0, (java.lang.String) r2, (java.lang.Throwable) r11, (boolean) r3)
        L_0x007a:
            android.webkit.WebViewClient r11 = r8.f2243
            if (r11 == 0) goto L_0x00c7
            int r0 = f2239
            int r0 = r0 + 7
            int r0 = r0 % 128
            f2240 = r0
            boolean r9 = r11.shouldOverrideUrlLoading(r9, r10)     // Catch:{ all -> 0x008b }
            return r9
        L_0x008b:
            r11 = move-exception
            int r0 = android.text.TextUtils.indexOf(r1, r1, r3)
            int r0 = r0 + 22
            int r1 = android.view.View.resolveSize(r3, r3)
            int r2 = android.view.KeyEvent.getDeadChar(r3, r3)
            char r2 = (char) r2
            java.lang.String r0 = m3186((int) r0, (int) r1, (char) r2)
            java.lang.String r0 = r0.intern()
            int r1 = android.view.ViewConfiguration.getLongPressTimeout()
            int r1 = r1 >> 16
            int r1 = 56 - r1
            long r4 = android.os.SystemClock.currentThreadTimeMillis()
            r6 = -1
            int r2 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            int r2 = 179 - r2
            int r4 = android.graphics.ImageFormat.getBitsPerPixel(r3)
            int r4 = -1 - r4
            char r4 = (char) r4
            java.lang.String r1 = m3186((int) r1, (int) r2, (char) r4)
            java.lang.String r1 = r1.intern()
            com.ironsource.adqualitysdk.sdk.i.kb.m3855((java.lang.String) r0, (java.lang.String) r1, (java.lang.Throwable) r11, (boolean) r3)
        L_0x00c7:
            boolean r9 = super.shouldOverrideUrlLoading(r9, r10)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.hh.m3190(android.webkit.WebView, android.webkit.WebResourceRequest, boolean):boolean");
    }

    public boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
        f2240 = (f2239 + 35) % 128;
        boolean r2 = m3190(webView, webResourceRequest, false);
        int i = f2239 + 37;
        f2240 = i % 128;
        if (i % 2 == 0) {
            return r2;
        }
        throw null;
    }

    public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        int i = f2239 + 69;
        f2240 = i % 128;
        if (i % 2 == 0) {
            try {
                this.f2244.onReceivedError(webView, webResourceRequest, webResourceError);
            } catch (Throwable th) {
                kb.m3855(m3186(-16777194 - Color.rgb(0, 0, 0), TextUtils.lastIndexOf("", '0', 0, 0) + 1, (char) KeyEvent.keyCodeFromString("")).intern(), m3186(36 - (ViewConfiguration.getTouchSlop() >> 8), 420 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)), (char) (27901 - (ViewConfiguration.getPressedStateDuration() >> 16))).intern(), th, false);
            }
            WebViewClient webViewClient = this.f2243;
            if (webViewClient != null) {
                f2239 = (f2240 + 79) % 128;
                webViewClient.onReceivedError(webView, webResourceRequest, webResourceError);
                return;
            }
            super.onReceivedError(webView, webResourceRequest, webResourceError);
            return;
        }
        this.f2244.onReceivedError(webView, webResourceRequest, webResourceError);
        throw null;
    }

    public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
        try {
            this.f2244.shouldInterceptRequest(webView, webResourceRequest);
        } catch (Throwable th) {
            kb.m3855(m3186(TextUtils.lastIndexOf("", '0') + 23, TextUtils.getOffsetBefore("", 0), (char) (ViewConfiguration.getScrollBarSize() >> 8)).intern(), m3186(43 - (Process.myTid() >> 22), 338 - ExpandableListView.getPackedPositionGroup(0), (char) (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1))).intern(), th, false);
        }
        WebViewClient webViewClient = this.f2243;
        if (webViewClient == null) {
            return super.shouldInterceptRequest(webView, webResourceRequest);
        }
        f2239 = (f2240 + 93) % 128;
        WebResourceResponse shouldInterceptRequest = webViewClient.shouldInterceptRequest(webView, webResourceRequest);
        int i = f2239 + 91;
        f2240 = i % 128;
        if (i % 2 == 0) {
            return shouldInterceptRequest;
        }
        throw null;
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    private static String m3186(int i, int i2, char c) {
        String str;
        synchronized (a.f90) {
            try {
                char[] cArr = new char[i];
                a.f91 = 0;
                while (true) {
                    int i3 = a.f91;
                    if (i3 < i) {
                        cArr[i3] = (char) ((int) ((((long) f2242[i2 + i3]) ^ (((long) i3) * f2241)) ^ ((long) c)));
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
