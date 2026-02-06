package com.applovin.impl;

import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebView;
import com.applovin.impl.sdk.k;
import com.applovin.impl.sdk.network.e;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.sdk.AppLovinPostbackListener;
import com.applovin.sdk.AppLovinSdkUtils;
import com.facebook.bolts.SJowARcXwM;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o00ooOO.C3375BsUTWEAMAI;
import oOOO0O0O.o00ooOO.C3381OooO0Oo;
import oOOO0O0O.o00ooOO.C3406SJowARcXwM;

public class y7 {
    private final k a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public final o f3584b;
    /* access modifiers changed from: private */
    public WebView c;
    /* access modifiers changed from: private */
    public boolean d;
    private final Set e = Collections.synchronizedSet(new HashSet());

    public class a extends h4 {
        private final boolean a;

        public a(boolean z) {
            this.a = z;
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void b() {
            y7.this.c.destroy();
            WebView unused = y7.this.c = null;
        }

        public Map a() {
            return CollectionUtils.hashMap("name", "WebTrackerManagerWebViewClient");
        }

        public void onPageFinished(WebView webView, String str) {
            if (this.a) {
                o unused = y7.this.f3584b;
                if (o.a()) {
                    y7.this.f3584b.a("WebTrackerManager", "Successfully initialized web view for postbacks");
                }
                boolean unused2 = y7.this.d = true;
            }
        }

        public boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
            if (webView == y7.this.c) {
                AppLovinSdkUtils.runOnUiThread(new eyd3OXAZgV(this, 2));
            } else {
                y7.this.b(webView);
            }
            return super.onRenderProcessGone(webView, renderProcessGoneDetail);
        }
    }

    public y7(k kVar) {
        this.a = kVar;
        this.f3584b = kVar.O();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void c(String str) {
        WebView a2 = a(str);
        if (a2 != null) {
            this.e.add(a2);
            AppLovinSdkUtils.runOnUiThreadDelayed(new C3406SJowARcXwM(20, this, a2), (long) ((Integer) this.a.a(l4.E2)).intValue());
        } else if (o.a()) {
            this.f3584b.b("WebTrackerManager", "Failed to fire tracker since web view could not be created");
        }
    }

    public void b() {
        AppLovinSdkUtils.runOnUiThread(new C3381OooO0Oo(this, 7));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a() {
        WebView a2 = a("<script>window.al_firePostback = function(url) {\n    setTimeout(function() {\n        var img = new Image();\n        img.src = url;\n    }, 100);\n}\n</script>", true);
        this.c = a2;
        if (a2 == null && o.a()) {
            this.f3584b.b("WebTrackerManager", "Failed to preload postback web view");
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void b(e eVar, AppLovinPostbackListener appLovinPostbackListener) {
        String appendQueryParameters = StringUtils.appendQueryParameters(eVar.f(), eVar.i(), ((Boolean) this.a.a(l4.a3)).booleanValue());
        if (this.c == null) {
            WebView a2 = a("<script>window.al_firePostback = function(url) {\n    setTimeout(function() {\n        var img = new Image();\n        img.src = url;\n    }, 100);\n}\n</script>", true);
            this.c = a2;
            if (a2 == null) {
                if (o.a()) {
                    this.f3584b.b("WebTrackerManager", "Failed to fire postback since web view could not be created");
                }
                appLovinPostbackListener.onPostbackFailure(appendQueryParameters, -1);
                return;
            }
        }
        if (!c() || this.d) {
            b8.a(this.c, OooOOO0.OooO00o("al_firePostback('", appendQueryParameters, "')"));
            appLovinPostbackListener.onPostbackSuccess(appendQueryParameters);
            return;
        }
        if (o.a()) {
            this.f3584b.b("WebTrackerManager", "Failed to fire postback since web view was not initialized in time");
        }
        HashMap<String, String> hashMap = CollectionUtils.hashMap("top_main_method", "firePostback");
        hashMap.put("url", appendQueryParameters);
        this.a.E().d(y1.F0, (Map) hashMap);
        appLovinPostbackListener.onPostbackFailure(appendQueryParameters, -1);
    }

    public void a(e eVar, AppLovinPostbackListener appLovinPostbackListener) {
        AppLovinSdkUtils.runOnUiThread(new SJowARcXwM(this, 23, eVar, appLovinPostbackListener));
    }

    private WebView a(String str) {
        return a(str, false);
    }

    private boolean c() {
        return ((Boolean) this.a.a(l4.J2)).booleanValue();
    }

    private WebView a(String str, boolean z) {
        a7.b();
        WebView b2 = a7.b(k.o(), "web tracker");
        if (b2 == null) {
            return null;
        }
        boolean z2 = true;
        b2.getSettings().setJavaScriptEnabled(true);
        if (!z || !c()) {
            z2 = false;
        }
        b2.setWebViewClient(new a(z2));
        b2.loadData("<html><head><link rel=\"icon\" href=\"data:,\">" + str + "</head><body></body></html>", "text/html", C.UTF8_NAME);
        return b2;
    }

    /* access modifiers changed from: private */
    /* renamed from: a */
    public void b(WebView webView) {
        if (webView != null && this.e.remove(webView)) {
            AppLovinSdkUtils.runOnUiThread(new C3375BsUTWEAMAI(webView, 1));
        }
    }

    public void b(String str) {
        if (!AppLovinSdkUtils.isValidString(str)) {
            if (o.a()) {
                this.f3584b.b("WebTrackerManager", "Failed to fire tracker due to empty script string");
            }
        } else if (str.startsWith("<script")) {
            AppLovinSdkUtils.runOnUiThread(new C3406SJowARcXwM(19, this, str));
        } else if (o.a()) {
            this.f3584b.b("WebTrackerManager", "Failed to fire tracker due to improperly formatted script tag");
        }
    }
}
