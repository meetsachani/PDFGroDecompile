package com.inmobi.media;

import android.graphics.Bitmap;
import android.net.http.SslError;
import android.os.SystemClock;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.SslErrorHandler;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import java.util.Map;
import java.util.concurrent.ScheduledExecutorService;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOo00.C8337OooOOo0;

public final class Za extends W1 {
    public final C5816fb f;
    public final Oa g;
    public boolean h;
    public final String i = "redirect";

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public Za(C5816fb fbVar, C5810f5 f5Var, Oa oa) {
        super(f5Var);
        C8255OooO0o0.OooOOO0(oa, "onRenderViewProcessGone");
        this.f = fbVar;
        this.g = oa;
    }

    public final boolean a(WebView webView, String str) {
        boolean z;
        C5810f5 f5Var = this.a;
        if (f5Var != null) {
            ((C5825g5) f5Var).a("RenderViewClient", C5820g0.a("onShouldOverrideUrlLoading  - url - ", str));
        }
        if (webView instanceof Ya) {
            Ya ya = (Ya) webView;
            z = true;
            if (ya.s) {
                webView.loadUrl(str);
                return true;
            } else if (!ya.k()) {
                ya.a(this.i);
                return true;
            } else {
                C5810f5 f5Var2 = this.a;
                if (f5Var2 != null) {
                    ((C5825g5) f5Var2).a("RenderViewClient", "Placement type:  " + ya.getPlacementType() + "  url:" + str);
                }
                C5810f5 f5Var3 = this.a;
                if (f5Var3 != null) {
                    ((C5825g5) f5Var3).a("RenderViewClient", C5820g0.a("Override URL loading :", str));
                }
                ya.i();
                C5916m6 a = C5946o6.a(ya.getLandingPageHandler(), this.i, (String) null, str, (C6017t6) null, false, 24);
                C5810f5 f5Var4 = this.a;
                if (f5Var4 != null) {
                    ((C5825g5) f5Var4).a("RenderViewClient", "Current Index :" + ya.copyBackForwardList().getCurrentIndex() + " Original Url :" + ya.getOriginalUrl() + " URL: " + str);
                }
                C5810f5 f5Var5 = this.a;
                if (f5Var5 != null) {
                    ((C5825g5) f5Var5).c("RenderViewClient", "landingPage process result - " + a.a);
                }
            }
        } else {
            z = false;
        }
        C5810f5 f5Var6 = this.a;
        if (f5Var6 != null) {
            ((C5825g5) f5Var6).a("RenderViewClient", "Override URL loading :" + str + " returned " + z);
        }
        return z;
    }

    public final void onLoadResource(WebView webView, String str) {
        C5810f5 f5Var = this.a;
        if (f5Var != null) {
            ((C5825g5) f5Var).a("RenderViewClient", C5820g0.a("Resource loading:", str));
        }
        if (webView instanceof Ya) {
            Ya ya = (Ya) webView;
            String url = ya.getUrl();
            if (str != null && url != null && !C8337OooOOo0.o0ooOOo(url, "file:", false)) {
                a(ya);
            }
        }
    }

    public final void onPageFinished(WebView webView, String str) {
        C5816fb fbVar = this.f;
        if (fbVar != null) {
            Map a = fbVar.a();
            long j = fbVar.f4494b;
            ScheduledExecutorService scheduledExecutorService = Xc.a;
            a.put("latency", Long.valueOf(SystemClock.elapsedRealtime() - j));
            C5862ic icVar = C5862ic.a;
            C5862ic.b("WebViewLoadFinished", a, C5922mc.SDK);
        }
        C5810f5 f5Var = this.a;
        if (f5Var != null) {
            ((C5825g5) f5Var).a("RenderViewClient", C5820g0.a("Page load finished:", str));
        }
        if (webView instanceof Ya) {
            Ya ya = (Ya) webView;
            a(ya);
            if ("Loading".equals(ya.o)) {
                ya.b("window.imaiview.broadcastEvent('ready');");
                ya.b("window.mraidview.broadcastEvent('ready');");
                ya.y();
            }
        }
        C5810f5 f5Var2 = this.a;
        if (f5Var2 != null) {
            ((C5825g5) f5Var2).a("RenderViewClient", "==== CHECKPOINT REACHED - PAGE FINISHED ====");
        }
        C5810f5 f5Var3 = this.a;
        if (f5Var3 != null) {
            ((C5825g5) f5Var3).b();
        }
    }

    public final void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        C5816fb fbVar = this.f;
        if (fbVar != null) {
            Map a = fbVar.a();
            long j = fbVar.f4494b;
            ScheduledExecutorService scheduledExecutorService = Xc.a;
            a.put("latency", Long.valueOf(SystemClock.elapsedRealtime() - j));
            C5862ic icVar = C5862ic.a;
            C5862ic.b("PageStarted", a, C5922mc.SDK);
        }
        C5810f5 f5Var = this.a;
        if (f5Var != null) {
            ((C5825g5) f5Var).a("RenderViewClient", C5820g0.a("Page load started:", str));
        }
        if (webView instanceof Ya) {
            C5810f5 f5Var2 = this.a;
            if (f5Var2 != null) {
                ((C5825g5) f5Var2).a("RenderViewClient", "Page load started renderview: " + ((Ya) webView).getMarkupType());
            }
            Ya ya = (Ya) webView;
            a(ya);
            ya.setAndUpdateViewState("Loading");
        }
        C5810f5 f5Var3 = this.a;
        if (f5Var3 != null) {
            ((C5825g5) f5Var3).a("RenderViewClient", "==== CHECKPOINT REACHED - PAGE STARTED ====");
        }
        C5810f5 f5Var4 = this.a;
        if (f5Var4 != null) {
            ((C5825g5) f5Var4).b();
        }
    }

    public final void onReceivedError(WebView webView, int i2, String str, String str2) {
        C8255OooO0o0.OooOOO0(webView, "view");
        C8255OooO0o0.OooOOO0(str, "description");
        C8255OooO0o0.OooOOO0(str2, "failingUrl");
        C5810f5 f5Var = this.a;
        if (f5Var != null) {
            ((C5825g5) f5Var).b("RenderViewClient", "OnReceivedError - errorCode - " + i2 + ", description - " + str + ", url - " + str2);
        }
        super.onReceivedError(webView, i2, str, str2);
    }

    public final void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
        super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
        C5810f5 f5Var = this.a;
        if (f5Var != null) {
            StringBuilder sb = new StringBuilder("ReceivedHttpError - error - ");
            Boolean bool = null;
            sb.append(webResourceResponse != null ? webResourceResponse.getReasonPhrase() : null);
            sb.append(", statusCode - ");
            sb.append(webResourceResponse != null ? Integer.valueOf(webResourceResponse.getStatusCode()) : null);
            sb.append(" url - ");
            sb.append(webResourceRequest != null ? webResourceRequest.getUrl() : null);
            sb.append(" isMainFrame - ");
            if (webResourceRequest != null) {
                bool = Boolean.valueOf(webResourceRequest.isForMainFrame());
            }
            sb.append(bool);
            ((C5825g5) f5Var).b("RenderViewClient", sb.toString());
        }
    }

    public final void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
        super.onReceivedSslError(webView, sslErrorHandler, sslError);
        C5810f5 f5Var = this.a;
        if (f5Var != null) {
            StringBuilder sb = new StringBuilder("onReceivedSSLError - error - ");
            String str = null;
            sb.append(sslError != null ? Integer.valueOf(sslError.getPrimaryError()) : null);
            sb.append(" - url - ");
            if (sslError != null) {
                str = sslError.getUrl();
            }
            sb.append(str);
            ((C5825g5) f5Var).b("RenderViewClient", sb.toString());
        }
    }

    public final boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        C8255OooO0o0.OooOOO0(webView, "view");
        C8255OooO0o0.OooOOO0(renderProcessGoneDetail, "detail");
        C5810f5 f5Var = this.a;
        if (f5Var != null) {
            ((C5825g5) f5Var).c("RenderViewClient", "onRenderProcessGone detail did crash- " + renderProcessGoneDetail.didCrash() + " priority - " + renderProcessGoneDetail.rendererPriorityAtExit());
        }
        this.g.invoke(Boolean.valueOf(renderProcessGoneDetail.didCrash()));
        return super.onRenderProcessGone(webView, renderProcessGoneDetail);
    }

    public final boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
        C8255OooO0o0.OooOOO0(webView, "view");
        C8255OooO0o0.OooOOO0(webResourceRequest, "request");
        C5810f5 f5Var = this.a;
        if (f5Var != null) {
            ((C5825g5) f5Var).a("RenderViewClient", "shouldOverrideUrlLoading Called");
        }
        if (!E3.G()) {
            return false;
        }
        String uri = webResourceRequest.getUrl().toString();
        C8255OooO0o0.OooOO0o(uri, "toString(...)");
        return a(webView, uri);
    }

    public final void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        C8255OooO0o0.OooOOO0(webView, "view");
        C8255OooO0o0.OooOOO0(webResourceRequest, "request");
        C8255OooO0o0.OooOOO0(webResourceError, "error");
        super.onReceivedError(webView, webResourceRequest, webResourceError);
        C5810f5 f5Var = this.a;
        if (f5Var != null) {
            ((C5825g5) f5Var).b("RenderViewClient", "OnReceivedError - errorCode - " + webResourceError.getErrorCode() + ", description - " + webResourceError.getDescription() + ", url - " + webResourceRequest.getUrl() + ", method - " + webResourceRequest.getMethod() + ", isMainFrame - " + webResourceRequest.isForMainFrame());
        }
    }

    public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
        C8255OooO0o0.OooOOO0(webView, "view");
        C8255OooO0o0.OooOOO0(str, "url");
        C5810f5 f5Var = this.a;
        if (f5Var != null) {
            ((C5825g5) f5Var).a("RenderViewClient", C5820g0.a("shouldOverrideUrlLoading Called ", str));
        }
        return a(webView, str);
    }

    public final void a(Ya ya) {
        if (!this.h && !ya.e) {
            this.h = true;
            C5810f5 f5Var = this.a;
            if (f5Var != null) {
                ((C5825g5) f5Var).a("RenderViewClient", "Injecting MRAID javascript for two piece creatives.");
            }
            ya.b(ya.getMraidJsString());
        }
    }
}
