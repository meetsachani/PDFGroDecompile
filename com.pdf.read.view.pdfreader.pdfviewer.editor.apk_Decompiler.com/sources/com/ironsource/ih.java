package com.ironsource;

import android.content.Context;
import android.content.Intent;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;
import android.view.ViewGroup;
import android.webkit.JavascriptInterface;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.google.firebase.sessions.settings.RemoteSettings;
import com.ironsource.d9;
import com.ironsource.di;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.sdk.controller.OpenUrlActivity;
import com.ironsource.sdk.controller.k;
import com.ironsource.sdk.utils.Logger;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

public class ih implements di {
    private static final String g = "loadWithUrl | webView is not null";
    /* access modifiers changed from: private */
    public static final String h = "ih";
    private static final String i = "file://";
    /* access modifiers changed from: private */
    public final String a;

    /* renamed from: b  reason: collision with root package name */
    private String f4838b;
    /* access modifiers changed from: private */
    public WebView c;
    /* access modifiers changed from: private */
    public gh d;
    private bh e;
    /* access modifiers changed from: private */
    public Context f;

    public class a implements Runnable {
        final /* synthetic */ String a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ JSONObject f4839b;
        final /* synthetic */ String c;

        public a(String str, JSONObject jSONObject, String str2) {
            this.a = str;
            this.f4839b = jSONObject;
            this.c = str2;
        }

        public void run() {
            if (ih.this.c != null) {
                th.a(hs.q, (Map<String, Object>) new oh().a(dc.A, ih.g).a());
            }
            try {
                ih.this.b(this.a);
                ih.this.c.loadUrl(ih.this.a(this.f4839b.getString("urlForWebView")));
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("adViewId", ih.this.a);
                ih.this.d.a(this.c, jSONObject);
            } catch (Exception e) {
                q9.d().a((Throwable) e);
                ih.this.b(this.a, e.getMessage());
                th.a(hs.q, (Map<String, Object>) new oh().a(dc.A, e.getMessage()).a());
            }
        }
    }

    public class b implements Runnable {
        final /* synthetic */ String a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f4840b;

        public b(String str, String str2) {
            this.a = str;
            this.f4840b = str2;
        }

        public void run() {
            try {
                if (ih.this.c != null) {
                    ih.this.c.destroy();
                }
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("adViewId", ih.this.a);
                if (ih.this.d != null) {
                    ih.this.d.a(this.a, jSONObject);
                    ih.this.d.b();
                }
                gh unused = ih.this.d = null;
                Context unused2 = ih.this.f = null;
            } catch (Exception e) {
                q9.d().a((Throwable) e);
                String a2 = ih.h;
                Log.e(a2, "performCleanup | could not destroy ISNAdView webView ID: " + ih.this.a);
                th.a(hs.r, (Map<String, Object>) new oh().a(dc.A, e.getMessage()).a());
                ih.this.b(this.f4840b, e.getMessage());
            }
        }
    }

    public class c implements di.a {
        final /* synthetic */ String a;

        public c(String str) {
            this.a = str;
        }

        public void a(String str) {
            String a2 = ih.h;
            Logger.i(a2, "ISNAdViewWebPresenter | WebViewClient | reportOnError: " + str);
            ih.this.b(this.a, str);
        }

        public void b(String str) {
            String a2 = ih.h;
            Logger.i(a2, "ISNAdViewWebPresenter | WebViewClient | onRenderProcessGone: " + str);
            try {
                ((ViewGroup) ih.this.c.getParent()).removeView(ih.this.c);
            } catch (Exception e) {
                q9.d().a((Throwable) e);
                IronLog.INTERNAL.error(e.toString());
            }
            ih.this.e();
        }
    }

    public class d extends WebChromeClient {
        private d() {
        }

        public boolean onCreateWindow(WebView webView, boolean z, boolean z2, Message message) {
            WebView webView2 = new WebView(webView.getContext());
            webView2.setWebChromeClient(new d());
            webView2.setWebViewClient(new e(ih.this, (a) null));
            ((WebView.WebViewTransport) message.obj).setWebView(webView2);
            message.sendToTarget();
            Logger.i("onCreateWindow", "onCreateWindow");
            return true;
        }

        public /* synthetic */ d(ih ihVar, a aVar) {
            this();
        }
    }

    public class e extends WebViewClient {
        private e() {
        }

        public boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
            String a2 = ih.h;
            Logger.e(a2, "Chromium process crashed - detail.didCrash(): " + renderProcessGoneDetail.didCrash());
            return true;
        }

        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            Context context = webView.getContext();
            Intent a2 = new OpenUrlActivity.e(new k.b()).a(str).b(false).a(context);
            a2.addFlags(268435456);
            context.startActivity(a2);
            return true;
        }

        public /* synthetic */ e(ih ihVar, a aVar) {
            this();
        }
    }

    public ih(eh ehVar, Context context, String str, bh bhVar) {
        this.f = context;
        gh ghVar = new gh();
        this.d = ghVar;
        ghVar.g(str);
        this.a = str;
        this.d.a(ehVar);
        this.e = bhVar;
    }

    /* access modifiers changed from: private */
    public synchronized void e() {
        a("", "");
    }

    public String b() {
        return this.a;
    }

    public gh c() {
        return this.d;
    }

    public bh d() {
        return this.e;
    }

    public WebView getPresentingView() {
        return this.c;
    }

    @JavascriptInterface
    public void handleMessageFromAd(String str) {
        this.d.c(str);
    }

    private String d(String str) {
        String substring = str.substring(str.indexOf(RemoteSettings.FORWARD_SLASH_STRING) + 1);
        return substring.substring(substring.indexOf(RemoteSettings.FORWARD_SLASH_STRING));
    }

    public void e(String str) {
        this.f4838b = str;
    }

    public void c(JSONObject jSONObject, String str, String str2) throws JSONException {
        try {
            this.d.a(jSONObject.getString("params"), str, str2);
        } catch (Exception e2) {
            q9.d().a((Throwable) e2);
            String str3 = h;
            Logger.i(str3, "sendMessageToAd fail message: " + e2.getMessage());
            throw e2;
        }
    }

    /* access modifiers changed from: private */
    public void b(String str) {
        Logger.i(h, "ISNAdViewWebPresenter | createWebView");
        WebView webView = new WebView(this.f);
        this.c = webView;
        webView.addJavascriptInterface(new fh(this), ch.e);
        this.c.setWebViewClient(new hh(new c(str)));
        this.c.setWebChromeClient(new d(this, (a) null));
        ux.a(this.c);
        this.d.a(this.c);
    }

    private boolean c(String str) {
        return str.startsWith(".");
    }

    /* access modifiers changed from: private */
    public String a(String str) {
        if (!c(str)) {
            return str;
        }
        return "file://" + this.f4838b + d(str);
    }

    public void b(String str, String str2) {
        gh ghVar = this.d;
        if (ghVar != null) {
            ghVar.a(str, str2);
        }
    }

    public void b(JSONObject jSONObject, String str, String str2) {
        pg.a.d(new a(str2, jSONObject, str));
    }

    public synchronized void a(String str, String str2) {
        if (this.f != null) {
            Logger.i(h, "performCleanup");
            pg.a.d(new b(str, str2));
        }
    }

    public void a(String str, String str2, String str3) {
        if (TextUtils.isEmpty(str)) {
            b(str3, d9.c.D);
            return;
        }
        String str4 = h;
        Logger.i(str4, "trying to perform WebView Action: " + str);
        try {
            if (str.equals(d9.h.t0)) {
                this.c.onPause();
            } else if (str.equals(d9.h.u0)) {
                this.c.onResume();
            } else {
                b(str3, d9.c.C);
                return;
            }
            this.d.f(str2);
        } catch (Exception e2) {
            q9.d().a((Throwable) e2);
            b(str3, d9.c.E);
        }
    }

    public void a(JSONObject jSONObject, String str, String str2) {
        try {
            this.d.e(str);
        } catch (Exception e2) {
            q9.d().a((Throwable) e2);
            String str3 = h;
            Logger.i(str3, "sendHandleGetViewVisibility fail with reason: " + e2.getMessage());
        }
    }
}
