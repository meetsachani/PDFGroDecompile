package com.inmobi.media;

import android.graphics.Bitmap;
import android.net.Uri;
import android.view.ViewParent;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.collections.HISPj7KHQ7;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class U3 extends W1 {
    public final String f;
    public final Lambda g;
    public final Lambda h;
    public C6017t6 i;
    public C5976q6 j;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public U3(String str, Function0 function0, Function2 function2, C5810f5 f5Var) {
        super(f5Var);
        C8255OooO0o0.OooOOO0(str, "api");
        C8255OooO0o0.OooOOO0(function0, "onUserLandingCompleted");
        C8255OooO0o0.OooOOO0(function2, "fireLandingPageTracker");
        this.f = str;
        this.g = (Lambda) function0;
        this.h = (Lambda) function2;
    }

    public final boolean a(WebView webView, String str) {
        Integer num;
        int i2;
        T3 t3;
        Vc userLeftApplicationListener;
        if (this.e.get()) {
            return true;
        }
        C5810f5 f5Var = this.a;
        if (f5Var != null) {
            ((C5825g5) f5Var).a("EmbeddedBrowserViewClient", C5820g0.a("onShouldOverrideUrlLoading: ", str));
        }
        if (webView instanceof V1) {
            C5916m6 a = C5946o6.a(((V1) webView).getLandingPageHandler(), this.f, (String) null, str, this.i, false, 16);
            num = a.f4533b;
            i2 = a.a;
        } else {
            num = null;
            i2 = 0;
        }
        if (i2 == 1) {
            if (webView instanceof Y3) {
                ViewParent parent = ((Y3) webView).getParent();
                if ((parent instanceof Q3) && (userLeftApplicationListener = ((Q3) parent).getUserLeftApplicationListener()) != null) {
                    userLeftApplicationListener.a();
                }
            }
            a(webView);
            if (!C6055w2.a(str)) {
                if (webView.canGoBack()) {
                    webView.goBack();
                } else if (webView instanceof Y3) {
                    ViewParent parent2 = ((Y3) webView).getParent();
                    if ((parent2 instanceof Q3) && (t3 = ((Q3) parent2).d) != null) {
                        P4.a(((O4) t3).a);
                    }
                }
            }
            a(this, 2, false, str, 8);
            return true;
        } else if (i2 != 2 && i2 != 3) {
            return false;
        } else {
            a(3, false, str, Integer.valueOf(num != null ? num.intValue() : 10));
            return true;
        }
    }

    public final void onPageCommitVisible(WebView webView, String str) {
        C5810f5 f5Var = this.a;
        if (f5Var != null) {
            ((C5825g5) f5Var).a("EmbeddedBrowserViewClient", C5820g0.a("onPageCommitVisible: ", str));
        }
        a(this, 4, true, str, 8);
    }

    public final void onPageFinished(WebView webView, String str) {
        super.onPageFinished(webView, str);
        C5810f5 f5Var = this.a;
        if (f5Var != null) {
            ((C5825g5) f5Var).a("EmbeddedBrowserViewClient", C5820g0.a("onPageFinished: ", str));
        }
        a(this, 2, true, str, 8);
    }

    public final void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        super.onPageStarted(webView, str, bitmap);
        C5810f5 f5Var = this.a;
        if (f5Var != null) {
            ((C5825g5) f5Var).a("EmbeddedBrowserViewClient", C5820g0.a("onPageStarted: ", str));
        }
        a(this, 1, true, str, 8);
    }

    public final void onReceivedError(WebView webView, int i2, String str, String str2) {
        C8255OooO0o0.OooOOO0(webView, "view");
        C8255OooO0o0.OooOOO0(str, "description");
        C8255OooO0o0.OooOOO0(str2, "failingUrl");
        a(3, false, str2, Integer.valueOf(i2));
        C5810f5 f5Var = this.a;
        if (f5Var != null) {
            ((C5825g5) f5Var).a("EmbeddedBrowserViewClient", C5820g0.a("onReceivedError: ", str2));
        }
    }

    public final boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        C8255OooO0o0.OooOOO0(webView, "view");
        C8255OooO0o0.OooOOO0(renderProcessGoneDetail, "detail");
        boolean onRenderProcessGone = super.onRenderProcessGone(webView, renderProcessGoneDetail);
        a(3, true, (String) null, 8007);
        LinkedHashMap OyIbF7L6XB = HISPj7KHQ7.OyIbF7L6XB(new Pair("source", "embedded_browser"), new Pair("isCrashed", Boolean.valueOf(renderProcessGoneDetail.didCrash())));
        C5862ic icVar = C5862ic.a;
        C5862ic.b("WebViewRenderProcessGoneEvent", OyIbF7L6XB, C5922mc.SDK);
        return onRenderProcessGone;
    }

    public final boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
        String str;
        Uri url;
        C5810f5 f5Var = this.a;
        if (f5Var != null) {
            ((C5825g5) f5Var).a("EmbeddedBrowserViewClient", "shouldOverrideUrlLoading Called");
        }
        if (!E3.G()) {
            return false;
        }
        if (webResourceRequest == null || (url = webResourceRequest.getUrl()) == null || (str = url.toString()) == null) {
            str = "";
        }
        if (webView == null || str.length() <= 0) {
            return false;
        }
        return a(webView, str);
    }

    public final void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        C8255OooO0o0.OooOOO0(webView, "view");
        C8255OooO0o0.OooOOO0(webResourceRequest, "request");
        C8255OooO0o0.OooOOO0(webResourceError, "error");
        C5810f5 f5Var = this.a;
        if (f5Var != null) {
            ((C5825g5) f5Var).a("EmbeddedBrowserViewClient", "onReceivedError: " + webResourceRequest.getUrl());
        }
        if (webResourceRequest.isForMainFrame()) {
            a(3, true, webResourceRequest.getUrl().toString(), Integer.valueOf(webResourceError.getErrorCode()));
        }
    }

    public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
        C5810f5 f5Var = this.a;
        if (f5Var != null) {
            ((C5825g5) f5Var).a("EmbeddedBrowserViewClient", "shouldOverrideUrlLoading Called");
        }
        if (webView == null || str == null) {
            return false;
        }
        return a(webView, str);
    }

    public static /* synthetic */ void a(U3 u3, int i2, boolean z, String str, int i3) {
        if ((i3 & 4) != 0) {
            str = null;
        }
        u3.a(i2, z, str, (Integer) null);
    }

    /* JADX WARNING: type inference failed for: r9v3, types: [kotlin.jvm.functions.Function2, kotlin.jvm.internal.Lambda] */
    /* JADX WARNING: type inference failed for: r9v7, types: [kotlin.jvm.functions.Function0, kotlin.jvm.internal.Lambda] */
    /* JADX WARNING: type inference failed for: r9v9, types: [kotlin.jvm.functions.Function2, kotlin.jvm.internal.Lambda] */
    /* JADX WARNING: type inference failed for: r9v11, types: [kotlin.jvm.functions.Function2, kotlin.jvm.internal.Lambda] */
    /* JADX WARNING: type inference failed for: r9v15, types: [kotlin.jvm.functions.Function2, kotlin.jvm.internal.Lambda] */
    /* JADX WARNING: type inference failed for: r9v17, types: [kotlin.jvm.functions.Function2, kotlin.jvm.internal.Lambda] */
    /* JADX WARNING: type inference failed for: r9v23, types: [kotlin.jvm.functions.Function2, kotlin.jvm.internal.Lambda] */
    public final void a(int i2, boolean z, String str, Integer num) {
        C5976q6 q6Var = this.j;
        if (q6Var != null) {
            try {
                if (!q6Var.e) {
                    C6017t6 t6Var = q6Var.a;
                    if (t6Var != null) {
                        t6Var.g = "IN_CUSTOM";
                    }
                    int i3 = 8100;
                    switch (i2) {
                        case 1:
                            if (z) {
                                q6Var.d = str;
                                U3 u3 = q6Var.f4557b;
                                C5841h6 h6Var = C5841h6.LPPageStart;
                                u3.getClass();
                                C8255OooO0o0.OooOOO0(h6Var, "funnelState");
                                C5901l6.a(h6Var, t6Var, (Integer) null, (Function2) u3.h);
                                break;
                            }
                            break;
                        case 2:
                            if (z) {
                                q6Var.d = str;
                                q6Var.e = true;
                                if (!q6Var.c.contains(1)) {
                                    U3 u32 = q6Var.f4557b;
                                    C5841h6 h6Var2 = C5841h6.LPPageStart;
                                    C6017t6 t6Var2 = q6Var.a;
                                    u32.getClass();
                                    C8255OooO0o0.OooOOO0(h6Var2, "funnelState");
                                    C5901l6.a(h6Var2, t6Var2, (Integer) 8006, (Function2) u32.h);
                                }
                                q6Var.f4557b.g.invoke();
                                U3 u33 = q6Var.f4557b;
                                C5841h6 h6Var3 = C5841h6.LPCompleteSuccess;
                                C6017t6 t6Var3 = q6Var.a;
                                u33.getClass();
                                C8255OooO0o0.OooOOO0(h6Var3, "funnelState");
                                C5901l6.a(h6Var3, t6Var3, (Integer) null, (Function2) u33.h);
                                break;
                            }
                            break;
                        case 3:
                            if (z || (str != null && str.equals(q6Var.d))) {
                                q6Var.e = true;
                                if (!q6Var.c.contains(1)) {
                                    U3 u34 = q6Var.f4557b;
                                    C5841h6 h6Var4 = C5841h6.LPPageStart;
                                    C6017t6 t6Var4 = q6Var.a;
                                    u34.getClass();
                                    C8255OooO0o0.OooOOO0(h6Var4, "funnelState");
                                    C5901l6.a(h6Var4, t6Var4, (Integer) 8006, (Function2) u34.h);
                                }
                                U3 u35 = q6Var.f4557b;
                                C5841h6 h6Var5 = C5841h6.LPCompleteFailed;
                                C6017t6 t6Var5 = q6Var.a;
                                if (num != null) {
                                    i3 = num.intValue();
                                }
                                Integer valueOf = Integer.valueOf(i3);
                                u35.getClass();
                                C8255OooO0o0.OooOOO0(h6Var5, "funnelState");
                                C5901l6.a(h6Var5, t6Var5, valueOf, (Function2) u35.h);
                                break;
                            }
                        case 4:
                            if (z) {
                                q6Var.d = str;
                                break;
                            }
                            break;
                        case 5:
                        case 6:
                        case 7:
                        case 8:
                        case 9:
                            q6Var.e = true;
                            switch (i2) {
                                case 5:
                                    i3 = 8200;
                                    break;
                                case 6:
                                    i3 = 8300;
                                    break;
                                case 7:
                                    i3 = 8400;
                                    break;
                                case 8:
                                    i3 = 8600;
                                    break;
                                case 9:
                                    i3 = 8500;
                                    break;
                            }
                            int i4 = 4;
                            if (!q6Var.c.contains(4)) {
                                i4 = 0;
                            }
                            int i5 = i3 + i4;
                            U3 u36 = q6Var.f4557b;
                            C5841h6 h6Var6 = C5841h6.LPCompleteFailed;
                            C6017t6 t6Var6 = q6Var.a;
                            Integer valueOf2 = Integer.valueOf(i5);
                            u36.getClass();
                            C8255OooO0o0.OooOOO0(h6Var6, "funnelState");
                            C5901l6.a(h6Var6, t6Var6, valueOf2, (Function2) u36.h);
                            break;
                    }
                    q6Var.c.add(Integer.valueOf(i2));
                }
            } catch (Exception e) {
                e.toString();
            }
        }
    }
}
