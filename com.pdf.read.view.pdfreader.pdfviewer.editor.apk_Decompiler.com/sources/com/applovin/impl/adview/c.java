package com.applovin.impl.adview;

import android.content.Intent;
import android.net.Uri;
import android.net.http.SslError;
import android.os.Bundle;
import android.view.MotionEvent;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.SslErrorHandler;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import com.applovin.adview.AppLovinAdView;
import com.applovin.impl.a2;
import com.applovin.impl.a7;
import com.applovin.impl.b7;
import com.applovin.impl.e7;
import com.applovin.impl.h4;
import com.applovin.impl.l4;
import com.applovin.impl.n7;
import com.applovin.impl.sdk.AppLovinBroadcastManager;
import com.applovin.impl.sdk.ad.AppLovinAdImpl;
import com.applovin.impl.sdk.ad.b;
import com.applovin.impl.sdk.k;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.x6;
import com.applovin.impl.y1;
import com.applovin.sdk.AppLovinAdSize;
import com.google.ads.mediation.applovin.AppLovinMediationAdapter;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import oOOO0O0O.OoooOoo.C0810OooO0o;

public class c extends h4 {
    private final k a;

    /* renamed from: b  reason: collision with root package name */
    private final o f3268b;
    private final a c;

    public c(a aVar, k kVar) {
        this.a = kVar;
        this.f3268b = kVar.O();
        this.c = aVar;
    }

    private void b() {
        this.c.z();
    }

    private void c() {
        this.c.a();
    }

    public Map a() {
        HashMap<String, String> hashMap = CollectionUtils.hashMap("name", "AdWebViewClient");
        hashMap.putAll(a2.a((AppLovinAdImpl) this.c.g()));
        return hashMap;
    }

    public a d() {
        return this.c;
    }

    public void onLoadResource(WebView webView, String str) {
        super.onLoadResource(webView, str);
        if (o.a()) {
            o oVar = this.f3268b;
            oVar.d("AdWebView", "Loaded resource: " + str);
        }
    }

    public void onPageFinished(WebView webView, String str) {
        super.onPageFinished(webView, str);
        if (o.a()) {
            o oVar = this.f3268b;
            oVar.d("AdWebView", "Loaded URL: " + str);
        }
        this.c.a(webView, str);
    }

    public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        super.onReceivedError(webView, webResourceRequest, webResourceError);
        onReceivedError(webView, webResourceError.getErrorCode(), webResourceError.getDescription().toString(), webResourceRequest.getUrl().toString());
    }

    public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
        super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
        b g = this.c.g();
        if (o.a()) {
            o oVar = this.f3268b;
            oVar.b("AdWebView", "Received HTTP error: " + webResourceResponse + "for url: " + webResourceRequest.getUrl() + " and ad: " + g);
        }
        if (a7.a(webResourceRequest.getUrl().toString(), this.a)) {
            this.a.E().a("adWebViewReceivedHttpError", webResourceRequest.getUrl().toString(), webResourceResponse.getStatusCode(), webResourceResponse.getReasonPhrase());
        }
    }

    public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
        super.onReceivedSslError(webView, sslErrorHandler, sslError);
        b g = this.c.g();
        String str = "Received SSL error: " + sslError;
        if (o.a()) {
            this.f3268b.b("AdWebView", str + " for ad: " + g);
        }
    }

    public boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        AppLovinBroadcastManager.sendBroadcast(new Intent("com.applovin.render_process_gone"), (Map<String, Object>) null);
        b g = this.c.g();
        o.h("AdWebView", "Render process gone for ad: " + g + ". Process did crash: " + renderProcessGoneDetail.didCrash());
        boolean onRenderProcessGone = super.onRenderProcessGone(webView, renderProcessGoneDetail);
        if (((Boolean) this.a.a(l4.q5)).booleanValue()) {
            a(webView, renderProcessGoneDetail, g);
        }
        return onRenderProcessGone;
    }

    public boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
        Uri url = webResourceRequest.getUrl();
        if (url != null) {
            return a(webView, url.toString());
        }
        if (!o.a()) {
            return false;
        }
        this.f3268b.b("AdWebView", "No url found for request");
        return false;
    }

    public void onReceivedError(WebView webView, int i, String str, String str2) {
        super.onReceivedError(webView, i, str, str2);
        b g = this.c.g();
        String str3 = "Received error with error code: " + i + " with description \\'" + str + "\\' for URL: " + str2;
        if (o.a()) {
            this.f3268b.b("AdWebView", str3 + " for ad: " + g);
        }
        if (a7.a(str2, this.a)) {
            this.a.E().a("adWebViewReceivedError", str2, i, str);
        }
    }

    public boolean a(WebView webView, String str) {
        boolean z;
        boolean z2;
        if (this.c == null) {
            return true;
        }
        if (o.a()) {
            this.f3268b.d("AdWebView", "Processing click on ad URL \"" + str + "\"");
        }
        if (str != null && (webView instanceof b)) {
            Uri parse = Uri.parse(str);
            b bVar = (b) webView;
            String scheme = parse.getScheme();
            String host = parse.getHost();
            String path = parse.getPath();
            b g = this.c.g();
            if (g == null) {
                if (o.a()) {
                    this.f3268b.b("AdWebView", "Unable to process click, ad not found!");
                }
                return true;
            }
            boolean a2 = bVar.a();
            if (!"applovin".equals(scheme) || !AppLovinMediationAdapter.APPLOVIN_SDK_ERROR_DOMAIN.equals(host)) {
                Iterator it2 = g.f0().iterator();
                while (true) {
                    z = false;
                    if (!it2.hasNext()) {
                        z2 = true;
                        break;
                    }
                    String str2 = (String) it2.next();
                    if (StringUtils.isValidString(path) && path.contains(str2)) {
                        z2 = false;
                        break;
                    }
                }
                if (!a2) {
                    boolean g1 = g.g1();
                    if (!g1) {
                        z = z2;
                    }
                    a(parse, g1, g, this.a);
                    z2 = z;
                }
                if (z2) {
                    List A0 = g.A0();
                    List z0 = g.z0();
                    if ((A0.isEmpty() || A0.contains(scheme)) && (z0.isEmpty() || z0.contains(host))) {
                        if (g instanceof b7) {
                            b7 b7Var = (b7) g;
                            if (b7Var.E1()) {
                                a(b7Var, bVar);
                            }
                        }
                        a(bVar, parse);
                    } else if (o.a()) {
                        this.f3268b.b("AdWebView", "URL is not whitelisted - bypassing click");
                    }
                }
            } else if ("/vibrate".equals(path)) {
                long parseLong = StringUtils.parseLong(parse.getQueryParameter("duration_ms"), 0);
                if (parseLong > 0) {
                    a7.a(StringUtils.parseFloat(parse.getQueryParameter("intensity"), 0.5f), parseLong, this.a.O());
                }
            } else if ("/adservice/close_ad".equals(path)) {
                b();
            } else if ("/adservice/expand_ad".equals(path)) {
                if (a(a2, g, parse)) {
                    if (o.a()) {
                        this.f3268b.b("AdWebView", "Skipping expand command without user interaction");
                    }
                    return true;
                }
                a(bVar.getLastClickEvent());
            } else if ("/adservice/contract_ad".equals(path)) {
                c();
            } else if ("/adservice/no_op".equals(path)) {
                return true;
            } else {
                if ("/adservice/load_url".equals(path)) {
                    if (a(a2, g, parse)) {
                        if (o.a()) {
                            this.f3268b.b("AdWebView", "Skipping URL load command without user interaction");
                        }
                        return true;
                    }
                    x6.a(parse, this.c, this.a);
                } else if ("/adservice/track_click_now".equals(path)) {
                    if (a(a2, g, parse)) {
                        if (o.a()) {
                            this.f3268b.b("AdWebView", "Skipping click tracking command without user interaction");
                        }
                        return true;
                    } else if (g instanceof b7) {
                        a((b7) g, bVar);
                    } else {
                        a(bVar, Uri.parse("/adservice/track_click_now"));
                    }
                } else if ("/adservice/deeplink".equals(path)) {
                    if (a(a2, g, parse)) {
                        if (o.a()) {
                            this.f3268b.b("AdWebView", "Skipping deep link plus command without user interaction");
                        }
                        return true;
                    }
                    if (g instanceof b7) {
                        b7 b7Var2 = (b7) g;
                        if (b7Var2.E1()) {
                            a(b7Var2, bVar);
                        }
                    }
                    a(bVar, parse);
                } else if ("/adservice/postback".equals(path)) {
                    x6.a(parse, g, this.a);
                } else if ("/ga_init".equals(path)) {
                    this.c.b(parse);
                } else if ("/ga_event".equals(path)) {
                    this.c.a(parse);
                } else if ("/playable_event".equals(path)) {
                    a(parse);
                } else if ("/adservice/direct_download".equals(path)) {
                    Bundle a3 = x6.a(parse);
                    if (g instanceof b7) {
                        b7 b7Var3 = (b7) g;
                        if (b7Var3.E1()) {
                            a(b7Var3, bVar, a3);
                        }
                    }
                    a(bVar, g.m(), a3);
                } else if ("/save_template_state".equals(path)) {
                    g.b(parse.getQueryParameter("state"));
                } else if ("/template_error".equals(path)) {
                    x6.c(parse, g, this.a);
                } else if ("/adservice/fully_watched".equals(path)) {
                    this.c.A();
                } else if ("/adservice/preload".equals(path)) {
                    x6.b(parse, g, this.a);
                } else if ("/adservice/custom_intent".equals(path)) {
                    x6.a(parse, g, this.c.i(), this.a);
                } else {
                    if (o.a()) {
                        this.f3268b.k("AdWebView", "Unknown URL: ".concat(str));
                    }
                    if (o.a()) {
                        this.f3268b.k("AdWebView", "Path: " + path);
                    }
                }
            }
        }
        return true;
    }

    public boolean shouldOverrideUrlLoading(WebView webView, String str) {
        return a(webView, str);
    }

    private void a(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail, b bVar) {
        if (renderProcessGoneDetail.didCrash() && ((Boolean) this.a.a(l4.w5)).booleanValue()) {
            throw new RuntimeException(C0810OooO0o.OooO0o("Render process crashed. This is likely caused by a crash in an AppLovin ad with ID: ", bVar != null ? String.valueOf(bVar.getAdIdNumber()) : "null"));
        } else if (webView != null && webView.equals(this.c.f())) {
            this.c.b();
            AppLovinAdSize k = this.c.k();
            if (a7.a(k)) {
                this.c.a(k);
                this.c.F();
            }
        }
    }

    private boolean a(boolean z, b bVar, Uri uri) {
        if (z) {
            return false;
        }
        boolean h1 = bVar.h1();
        a(uri, h1, bVar, this.a);
        return h1;
    }

    private static void a(Uri uri, boolean z, b bVar, k kVar) {
        if (!kVar.c(l4.n6).contains(uri.getScheme())) {
            kVar.E().d(y1.p0, a(bVar, uri, z));
        }
    }

    private static Map a(b bVar, Uri uri, boolean z) {
        Map a2 = a2.a((AppLovinAdImpl) bVar);
        CollectionUtils.putStringIfValid("url", uri.toString(), a2);
        CollectionUtils.putStringIfValid("is_blocked_auto_redirect", String.valueOf(z), a2);
        return a2;
    }

    private void a(MotionEvent motionEvent) {
        this.c.a(motionEvent);
    }

    private void a(b7 b7Var, b bVar) {
        a(b7Var, bVar, (Bundle) null);
    }

    private void a(b7 b7Var, b bVar, Bundle bundle) {
        e7 o1 = b7Var.o1();
        if (o1 != null) {
            n7.a(o1.b(), this.c.j());
            a(bVar, o1.c(), bundle);
        }
    }

    private void a(b bVar, Uri uri) {
        a(bVar, uri, (Bundle) null);
    }

    private void a(b bVar, Uri uri, Bundle bundle) {
        b currentAd = bVar.getCurrentAd();
        AppLovinAdView i = this.c.i();
        if (i != null && currentAd != null) {
            if (currentAd instanceof b7) {
                ((b7) currentAd).getAdEventTracker().v();
            }
            this.c.a(currentAd, i, uri, bVar.getAndClearLastClickEvent(), bundle);
        } else if (o.a()) {
            o oVar = this.f3268b;
            oVar.b("AdWebView", "Attempting to track click that is null or not an ApplovinAdView instance for clickedUri = " + uri);
        }
    }

    private void a(Uri uri) {
        String str;
        boolean booleanQueryParameter = uri.getBooleanQueryParameter("success", false);
        String queryParameter = uri.getQueryParameter("type");
        if (booleanQueryParameter) {
            str = C0810OooO0o.OooO0o("Tracked event: ", queryParameter);
        } else {
            str = C0810OooO0o.OooO0o("Failed to track event: ", queryParameter);
        }
        a7.a(str, k.o());
    }
}
