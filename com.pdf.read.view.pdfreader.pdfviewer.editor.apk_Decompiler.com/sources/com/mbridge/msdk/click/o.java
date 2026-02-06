package com.mbridge.msdk.click;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.http.SslError;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.webkit.JsPromptResult;
import android.webkit.JsResult;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.SslErrorHandler;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.ironsource.dc;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.same.report.h;
import com.mbridge.msdk.foundation.tools.o0;
import com.mbridge.msdk.setting.g;
import java.util.HashMap;
import oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7;

public class o {
    /* access modifiers changed from: private */
    public static final String r = "o";
    private int a = 15000;

    /* renamed from: b  reason: collision with root package name */
    private int f5443b = IronSourceError.ERROR_CAPPING_VALIDATION_FAILED;
    private Handler c = new Handler(Looper.getMainLooper());
    private g d;
    /* access modifiers changed from: private */
    public f e;
    /* access modifiers changed from: private */
    public String f;
    private String g;
    /* access modifiers changed from: private */
    public WebView h;
    /* access modifiers changed from: private */
    public boolean i;
    /* access modifiers changed from: private */
    public String j;
    /* access modifiers changed from: private */
    public int k;
    /* access modifiers changed from: private */
    public boolean l = false;
    /* access modifiers changed from: private */
    public boolean m;
    boolean n;
    boolean o;
    private final Runnable p = new d();
    private final Runnable q = new e();

    public class a implements Runnable {
        final /* synthetic */ String a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f5444b;
        final /* synthetic */ Context c;

        public a(String str, String str2, Context context) {
            this.a = str;
            this.f5444b = str2;
            this.c = context;
        }

        public void run() {
            o oVar = o.this;
            oVar.a(this.a, this.f5444b, this.c, oVar.f);
        }
    }

    public class b extends WebViewClient {
        final /* synthetic */ String a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f5445b;
        final /* synthetic */ Context c;

        public b(String str, String str2, Context context) {
            this.a = str;
            this.f5445b = str2;
            this.c = context;
        }

        public void onPageFinished(WebView webView, String str) {
            super.onPageFinished(webView, str);
            try {
                webView.loadUrl("javascript:window.navigator.vibrate([]);");
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
            try {
                webView.loadUrl("javascript:window.navigator.vibrate([]);");
                if (o.this.m) {
                    int unused = o.this.k = 0;
                    o.this.f();
                    return;
                }
                o.this.o = false;
                if (webView.getTag() == null) {
                    webView.setTag("has_first_started");
                } else {
                    o.this.n = true;
                }
                synchronized (o.r) {
                    String unused2 = o.this.f = str;
                    if (o.this.e == null || !o.this.e.a(str)) {
                        o.this.h();
                    } else {
                        boolean unused3 = o.this.m = true;
                        o.this.f();
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            } catch (Throwable th) {
                throw th;
            }
        }

        public void onReceivedError(WebView webView, int i, String str, String str2) {
            synchronized (o.r) {
                boolean unused = o.this.m = true;
                o.this.b();
                o.this.f();
            }
            if (o.this.e != null) {
                o.this.e.a(i, webView.getUrl(), str, o.this.j);
            }
        }

        public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
            try {
                if (MBridgeConstans.IS_SP_CBT_CF && sslErrorHandler != null) {
                    sslErrorHandler.cancel();
                }
                if (!TextUtils.isEmpty(this.a) && !TextUtils.isEmpty(this.f5445b)) {
                    new h(this.c).a(this.f5445b, this.a, webView.getUrl());
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        public boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
            try {
                synchronized (o.r) {
                    boolean unused = o.this.m = true;
                    o.this.b();
                    o.this.f();
                }
                if (o.this.e != null) {
                    o.this.e.a(-1, webView.getUrl(), "WebView render process crash.", o.this.j);
                }
                if (webView != null) {
                    webView.destroy();
                }
                return true;
            } catch (Throwable th) {
                o0.b(o.r, th.getMessage());
                return true;
            }
        }

        /* JADX WARNING: Code restructure failed: missing block: B:19:0x0054, code lost:
            if (com.mbridge.msdk.click.o.b(r3.d) == false) goto L_0x0080;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:20:0x0056, code lost:
            r4 = new java.util.HashMap();
         */
        /* JADX WARNING: Code restructure failed: missing block: B:21:0x0065, code lost:
            if (com.mbridge.msdk.click.o.c(r3.d).getUrl() == null) goto L_0x0076;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:22:0x0067, code lost:
            r4.put("Referer", com.mbridge.msdk.click.o.c(r3.d).getUrl());
         */
        /* JADX WARNING: Code restructure failed: missing block: B:23:0x0076, code lost:
            com.mbridge.msdk.click.o.c(r3.d).loadUrl(r5, r4);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:24:0x0080, code lost:
            com.mbridge.msdk.click.o.c(r3.d).loadUrl(r5);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:25:0x0089, code lost:
            return true;
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public boolean shouldOverrideUrlLoading(android.webkit.WebView r4, java.lang.String r5) {
            /*
                r3 = this;
                java.lang.String r4 = com.mbridge.msdk.click.o.r
                monitor-enter(r4)
                com.mbridge.msdk.click.o r0 = com.mbridge.msdk.click.o.this     // Catch:{ all -> 0x0021 }
                r1 = 1
                r0.o = r1     // Catch:{ all -> 0x0021 }
                r0.c()     // Catch:{ all -> 0x0021 }
                com.mbridge.msdk.click.o r0 = com.mbridge.msdk.click.o.this     // Catch:{ all -> 0x0021 }
                boolean r0 = r0.m     // Catch:{ all -> 0x0021 }
                if (r0 == 0) goto L_0x0023
                com.mbridge.msdk.click.o r5 = com.mbridge.msdk.click.o.this     // Catch:{ all -> 0x0021 }
                r5.d()     // Catch:{ all -> 0x0021 }
                com.mbridge.msdk.click.o r5 = com.mbridge.msdk.click.o.this     // Catch:{ all -> 0x0021 }
                r5.f()     // Catch:{ all -> 0x0021 }
                monitor-exit(r4)     // Catch:{ all -> 0x0021 }
                return r1
            L_0x0021:
                r5 = move-exception
                goto L_0x008a
            L_0x0023:
                com.mbridge.msdk.click.o r0 = com.mbridge.msdk.click.o.this     // Catch:{ all -> 0x0021 }
                java.lang.String unused = r0.f = r5     // Catch:{ all -> 0x0021 }
                com.mbridge.msdk.click.o r0 = com.mbridge.msdk.click.o.this     // Catch:{ all -> 0x0021 }
                com.mbridge.msdk.click.o$f r0 = r0.e     // Catch:{ all -> 0x0021 }
                if (r0 == 0) goto L_0x004d
                com.mbridge.msdk.click.o r0 = com.mbridge.msdk.click.o.this     // Catch:{ all -> 0x0021 }
                com.mbridge.msdk.click.o$f r0 = r0.e     // Catch:{ all -> 0x0021 }
                boolean r0 = r0.c(r5)     // Catch:{ all -> 0x0021 }
                if (r0 == 0) goto L_0x004d
                com.mbridge.msdk.click.o r5 = com.mbridge.msdk.click.o.this     // Catch:{ all -> 0x0021 }
                boolean unused = r5.m = r1     // Catch:{ all -> 0x0021 }
                com.mbridge.msdk.click.o r5 = com.mbridge.msdk.click.o.this     // Catch:{ all -> 0x0021 }
                r5.d()     // Catch:{ all -> 0x0021 }
                com.mbridge.msdk.click.o r5 = com.mbridge.msdk.click.o.this     // Catch:{ all -> 0x0021 }
                r5.f()     // Catch:{ all -> 0x0021 }
                monitor-exit(r4)     // Catch:{ all -> 0x0021 }
                return r1
            L_0x004d:
                monitor-exit(r4)     // Catch:{ all -> 0x0021 }
                com.mbridge.msdk.click.o r4 = com.mbridge.msdk.click.o.this
                boolean r4 = r4.i
                if (r4 == 0) goto L_0x0080
                java.util.HashMap r4 = new java.util.HashMap
                r4.<init>()
                com.mbridge.msdk.click.o r0 = com.mbridge.msdk.click.o.this
                android.webkit.WebView r0 = r0.h
                java.lang.String r0 = r0.getUrl()
                if (r0 == 0) goto L_0x0076
                com.mbridge.msdk.click.o r0 = com.mbridge.msdk.click.o.this
                android.webkit.WebView r0 = r0.h
                java.lang.String r0 = r0.getUrl()
                java.lang.String r2 = "Referer"
                r4.put(r2, r0)
            L_0x0076:
                com.mbridge.msdk.click.o r0 = com.mbridge.msdk.click.o.this
                android.webkit.WebView r0 = r0.h
                r0.loadUrl(r5, r4)
                goto L_0x0089
            L_0x0080:
                com.mbridge.msdk.click.o r4 = com.mbridge.msdk.click.o.this
                android.webkit.WebView r4 = r4.h
                r4.loadUrl(r5)
            L_0x0089:
                return r1
            L_0x008a:
                monitor-exit(r4)     // Catch:{ all -> 0x0021 }
                throw r5
            */
            throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.click.o.b.shouldOverrideUrlLoading(android.webkit.WebView, java.lang.String):boolean");
        }
    }

    public class c extends WebChromeClient {
        public c() {
        }

        public boolean onJsAlert(WebView webView, String str, String str2, JsResult jsResult) {
            return true;
        }

        public boolean onJsConfirm(WebView webView, String str, String str2, JsResult jsResult) {
            return true;
        }

        public boolean onJsPrompt(WebView webView, String str, String str2, String str3, JsPromptResult jsPromptResult) {
            return true;
        }

        public void onProgressChanged(WebView webView, int i) {
            if (i == 100) {
                try {
                    webView.loadUrl("javascript:window.navigator.vibrate([]);");
                    if (!o.this.m) {
                        o oVar = o.this;
                        if (!oVar.o) {
                            oVar.g();
                        }
                    }
                    if (o.this.e != null) {
                        o.this.e.b(webView.getUrl());
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
    }

    public class d implements Runnable {
        public d() {
        }

        public void run() {
            boolean unused = o.this.l = true;
            int unused2 = o.this.k = 1;
            o.this.e();
        }
    }

    public class e implements Runnable {
        public e() {
        }

        public void run() {
            boolean unused = o.this.l = true;
            int unused2 = o.this.k = 2;
            o.this.e();
        }
    }

    public interface f {
        void a(int i, String str, String str2, String str3);

        void a(String str, boolean z, String str2);

        boolean a(String str);

        boolean b(String str);

        boolean c(String str);
    }

    public o() {
        g DxDJysLV5r = C5436HISPj7KHQ7.DxDJysLV5r(com.mbridge.msdk.setting.h.b());
        this.d = DxDJysLV5r;
        if (DxDJysLV5r == null) {
            this.d = com.mbridge.msdk.setting.h.b().a();
        }
        this.i = this.d.I0();
        this.a = (int) this.d.o0();
        this.f5443b = (int) this.d.o0();
    }

    /* access modifiers changed from: private */
    public void c() {
        this.c.removeCallbacks(this.p);
    }

    /* access modifiers changed from: private */
    public void d() {
        this.c.removeCallbacks(this.q);
    }

    /* access modifiers changed from: private */
    public void e() {
        synchronized (r) {
            try {
                b();
                this.h.destroy();
                f fVar = this.e;
                if (fVar != null) {
                    fVar.a(this.f, this.l, this.j);
                }
            } catch (Exception e2) {
                o0.b(r, e2.getMessage());
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* access modifiers changed from: private */
    public void f() {
        synchronized (r) {
            try {
                b();
                f fVar = this.e;
                if (fVar != null) {
                    fVar.a(this.f, this.l, this.j);
                }
            } catch (Exception e2) {
                o0.b(r, e2.getMessage());
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* access modifiers changed from: private */
    public void g() {
        c();
        i();
    }

    /* access modifiers changed from: private */
    public void h() {
        d();
        j();
    }

    private void i() {
        this.c.postDelayed(this.p, (long) this.f5443b);
    }

    private void j() {
        this.c.postDelayed(this.q, (long) this.a);
    }

    /* access modifiers changed from: private */
    public void b() {
        c();
        d();
    }

    public void a(String str, String str2, Context context, String str3, String str4, f fVar) {
        if (fVar != null) {
            this.g = str4;
            this.f = str3;
            this.e = fVar;
            a(str, str2, context);
            return;
        }
        throw new NullPointerException("OverrideUrlLoadingListener can not be null");
    }

    public void a(String str, String str2, Context context, String str3, f fVar) {
        if (fVar != null) {
            this.f = str3;
            this.e = fVar;
            a(str, str2, context);
            return;
        }
        throw new NullPointerException("OverrideUrlLoadingListener can not be null");
    }

    private void a(String str, String str2, Context context) {
        if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
            a(str, str2, context, this.f);
        } else {
            this.c.post(new a(str, str2, context));
        }
    }

    /* access modifiers changed from: private */
    public void a(String str, String str2, Context context, String str3) {
        try {
            a(context, str, str2);
            if (!TextUtils.isEmpty(this.g)) {
                this.h.getSettings().setDefaultTextEncodingName(dc.N);
                this.f5443b = 2000;
                this.a = 2000;
                o0.c(r, this.g);
                this.h.loadDataWithBaseURL(str3, this.g, "*/*", dc.N, str3);
            } else if (this.i) {
                HashMap hashMap = new HashMap();
                if (this.h.getUrl() != null) {
                    hashMap.put("Referer", this.h.getUrl());
                }
                this.h.loadUrl(str3, hashMap);
            } else {
                this.h.loadUrl(str3);
            }
        } catch (Throwable th) {
            try {
                f fVar = this.e;
                if (fVar != null) {
                    fVar.a(0, this.f, th.getMessage(), this.j);
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    private void a(Context context, String str, String str2) {
        WebView webView = new WebView(context);
        this.h = webView;
        webView.getSettings().setJavaScriptEnabled(true);
        this.h.getSettings().setCacheMode(2);
        this.h.getSettings().setLoadsImagesAutomatically(false);
        this.h.setWebViewClient(new b(str2, str, context));
        this.h.setWebChromeClient(new c());
    }
}
