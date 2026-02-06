package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.Bitmap;
import android.webkit.JsPromptResult;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.ironsource.adqualitysdk.sdk.i.bb;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;

public class jq implements jk {

    /* renamed from: ﻐ  reason: contains not printable characters */
    private static Map<WebView, jq> f2774 = new WeakHashMap();
    /* access modifiers changed from: private */

    /* renamed from: ﻛ  reason: contains not printable characters */
    public String f2775;

    /* renamed from: ﾇ  reason: contains not printable characters */
    private Set<jk> f2776 = new HashSet();

    /* renamed from: ﾒ  reason: contains not printable characters */
    private js f2777;

    private jq(WebView webView, String str) {
        this.f2775 = str;
        js jsVar = new js(webView);
        this.f2777 = jsVar;
        jsVar.m3759(new WebViewClient() {

            /* renamed from: ﻛ  reason: contains not printable characters */
            private boolean f2779 = false;

            /* renamed from: ｋ  reason: contains not printable characters */
            private boolean f2780 = false;

            /* renamed from: ﾒ  reason: contains not printable characters */
            private String f2781 = null;

            /* renamed from: ﾇ  reason: contains not printable characters */
            private boolean m3749(WebView webView) {
                if (!this.f2779 || !this.f2780) {
                    return (webView.getOriginalUrl() == null || this.f2781 == null || webView.getOriginalUrl().equals(this.f2781)) ? false : true;
                }
                return true;
            }

            public final void onPageFinished(WebView webView, String str) {
                jq.this.m3743(webView);
                this.f2779 = false;
                this.f2780 = true;
                if (this.f2781 == null) {
                    this.f2781 = webView.getOriginalUrl();
                }
            }

            public final void onPageStarted(WebView webView, String str, Bitmap bitmap) {
                jq.this.m3743(webView);
                this.f2779 = true;
            }

            public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
                if (m3750(webView, str)) {
                    return true;
                }
                if (this.f2781 == null) {
                    this.f2781 = webView.getOriginalUrl();
                }
                jq.this.m3739(webView, str, m3749(webView));
                this.f2780 = true;
                this.f2779 = false;
                return false;
            }

            /* renamed from: ﾇ  reason: contains not printable characters */
            private boolean m3750(WebView webView, String str) {
                if (!str.startsWith(jq.this.f2775)) {
                    return false;
                }
                this.f2781 = webView.getOriginalUrl();
                String substring = str.substring(jq.this.f2775.length());
                jq jqVar = jq.this;
                jqVar.m3744(webView, jqVar.f2775, substring);
                return true;
            }

            public final boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
                return shouldOverrideUrlLoading(webView, webResourceRequest.getUrl().toString());
            }
        });
        this.f2777.m3762((WebChromeClient) new WebChromeClient() {

            /* renamed from: ﾇ  reason: contains not printable characters */
            private boolean f2783 = false;

            public final boolean onJsPrompt(WebView webView, String str, String str2, String str3, JsPromptResult jsPromptResult) {
                jq.this.m3748(webView, str2);
                return false;
            }

            public final void onProgressChanged(WebView webView, int i) {
                if (i == 100 && !this.f2783) {
                    this.f2783 = true;
                    jq.this.m3743(webView);
                }
            }
        });
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    public final void m3741() {
        this.f2777.m3759(new WebViewClient() {

            /* renamed from: ﻛ  reason: contains not printable characters */
            private boolean f2779 = false;

            /* renamed from: ｋ  reason: contains not printable characters */
            private boolean f2780 = false;

            /* renamed from: ﾒ  reason: contains not printable characters */
            private String f2781 = null;

            /* renamed from: ﾇ  reason: contains not printable characters */
            private boolean m3749(WebView webView) {
                if (!this.f2779 || !this.f2780) {
                    return (webView.getOriginalUrl() == null || this.f2781 == null || webView.getOriginalUrl().equals(this.f2781)) ? false : true;
                }
                return true;
            }

            public final void onPageFinished(WebView webView, String str) {
                jq.this.m3743(webView);
                this.f2779 = false;
                this.f2780 = true;
                if (this.f2781 == null) {
                    this.f2781 = webView.getOriginalUrl();
                }
            }

            public final void onPageStarted(WebView webView, String str, Bitmap bitmap) {
                jq.this.m3743(webView);
                this.f2779 = true;
            }

            public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
                if (m3750(webView, str)) {
                    return true;
                }
                if (this.f2781 == null) {
                    this.f2781 = webView.getOriginalUrl();
                }
                jq.this.m3739(webView, str, m3749(webView));
                this.f2780 = true;
                this.f2779 = false;
                return false;
            }

            /* renamed from: ﾇ  reason: contains not printable characters */
            private boolean m3750(WebView webView, String str) {
                if (!str.startsWith(jq.this.f2775)) {
                    return false;
                }
                this.f2781 = webView.getOriginalUrl();
                String substring = str.substring(jq.this.f2775.length());
                jq jqVar = jq.this;
                jqVar.m3744(webView, jqVar.f2775, substring);
                return true;
            }

            public final boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
                return shouldOverrideUrlLoading(webView, webResourceRequest.getUrl().toString());
            }
        });
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    public final WebView m3742() {
        return this.f2777.m3761();
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    public final void m3745(jk jkVar) {
        this.f2776.add(jkVar);
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    public final void m3747() {
        this.f2777.m3762((WebChromeClient) new WebChromeClient() {

            /* renamed from: ﾇ  reason: contains not printable characters */
            private boolean f2783 = false;

            public final boolean onJsPrompt(WebView webView, String str, String str2, String str3, JsPromptResult jsPromptResult) {
                jq.this.m3748(webView, str2);
                return false;
            }

            public final void onProgressChanged(WebView webView, int i) {
                if (i == 100 && !this.f2783) {
                    this.f2783 = true;
                    jq.this.m3743(webView);
                }
            }
        });
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    public static jq m3736(WebView webView, String str) {
        jq jqVar = f2774.get(webView);
        if (jqVar != null) {
            return jqVar;
        }
        jq jqVar2 = new jq(webView, str);
        f2774.put(webView, jqVar2);
        return jqVar2;
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    public final boolean m3746() {
        return this.f2777.m3760();
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    public final void m3743(WebView webView) {
        Iterator it2 = new HashSet(this.f2776).iterator();
        while (it2.hasNext()) {
            jk jkVar = (jk) it2.next();
            if (jkVar != null) {
                jkVar.m3700(webView);
            }
        }
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    public final void m3748(WebView webView, String str) {
        Iterator it2 = new HashSet(this.f2776).iterator();
        while (it2.hasNext()) {
            jk jkVar = (jk) it2.next();
            if (jkVar != null) {
                jkVar.m3702(webView, str);
            }
        }
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    public final void m3740(jk jkVar) {
        this.f2776.remove(jkVar);
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    public final bb.e m3738() {
        return this.f2777.m3758();
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    public final void m3744(WebView webView, String str, String str2) {
        Iterator it2 = new HashSet(this.f2776).iterator();
        while (it2.hasNext()) {
            jk jkVar = (jk) it2.next();
            if (jkVar != null) {
                jkVar.m3701(webView, str, str2);
            }
        }
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    public final void m3739(WebView webView, String str, boolean z) {
        Iterator it2 = new HashSet(this.f2776).iterator();
        while (it2.hasNext()) {
            jk jkVar = (jk) it2.next();
            if (jkVar != null) {
                jkVar.m3699(webView, str, z);
            }
        }
    }
}
