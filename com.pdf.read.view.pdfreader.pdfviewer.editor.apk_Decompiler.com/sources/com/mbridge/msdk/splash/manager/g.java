package com.mbridge.msdk.splash.manager;

import android.content.Context;
import android.net.http.SslError;
import android.text.TextUtils;
import android.webkit.SslErrorHandler;
import android.webkit.WebView;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.o0;
import com.mbridge.msdk.splash.view.MBSplashView;
import com.mbridge.msdk.splash.view.MBSplashWebview;
import java.util.ArrayList;
import java.util.List;
import oOOO0O0O.o000ooo0.OooOOO0;

public class g {
    /* access modifiers changed from: private */
    public boolean a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public boolean f5873b;

    public static class b {
        /* access modifiers changed from: private */
        public static final g a = new g((a) null);
    }

    public interface c {
        void a();

        void a(int i);

        void onError(String str);
    }

    public static class d {
        private String a;

        /* renamed from: b  reason: collision with root package name */
        private String f5875b;
        private CampaignEx c;
        private String d;
        private boolean e;
        private int f;

        public void a(String str) {
            this.d = str;
        }

        public void b(String str) {
            this.a = str;
        }

        public String c() {
            return this.d;
        }

        public String d() {
            return this.a;
        }

        public String e() {
            return this.f5875b;
        }

        public boolean f() {
            return this.e;
        }

        public CampaignEx a() {
            return this.c;
        }

        public int b() {
            return this.f;
        }

        public void c(String str) {
            this.f5875b = str;
        }

        public void a(CampaignEx campaignEx) {
            this.c = campaignEx;
        }

        public void a(boolean z) {
            this.e = z;
        }

        public void a(int i) {
            this.f = i;
        }
    }

    public /* synthetic */ g(a aVar) {
        this();
    }

    private g() {
        this.a = false;
        this.f5873b = false;
    }

    public static g a() {
        return b.a;
    }

    public void b() {
        this.a = false;
        this.f5873b = false;
    }

    public void a(MBSplashView mBSplashView, d dVar, c cVar) {
        String str;
        MBSplashView mBSplashView2 = mBSplashView;
        c cVar2 = cVar;
        if (mBSplashView2 != null && dVar != null) {
            String e = dVar.e();
            String d2 = dVar.d();
            CampaignEx a2 = dVar.a();
            String c2 = dVar.c();
            boolean f = dVar.f();
            int b2 = dVar.b();
            MBSplashWebview splashWebview = mBSplashView.getSplashWebview();
            if (splashWebview != null) {
                com.mbridge.msdk.splash.signal.b bVar = new com.mbridge.msdk.splash.signal.b(mBSplashView.getContext(), d2, e);
                ArrayList arrayList = new ArrayList();
                arrayList.add(a2);
                bVar.a((List<CampaignEx>) arrayList);
                bVar.a(f ? 1 : 0);
                bVar.b(b2);
                mBSplashView2.setSplashSignalCommunicationImpl(bVar);
                if (TextUtils.isEmpty(a2.getRequestId())) {
                    str = a2.getRequestIdNotice();
                } else {
                    str = a2.getRequestId();
                }
                String requestId = splashWebview.getRequestId();
                o0.b("WebViewRenderManager", "CampaignEx RequestId = " + str + " WebView RequestId = " + requestId);
                if (TextUtils.isEmpty(requestId) || !requestId.equals(str) || (!this.a && !this.f5873b)) {
                    b();
                    splashWebview.setRequestId(str);
                    com.mbridge.msdk.splash.report.a.b(e, a2);
                    long currentTimeMillis = System.currentTimeMillis();
                    a aVar = r0;
                    a aVar2 = new a(cVar, mBSplashView, a2, e, currentTimeMillis);
                    splashWebview.setWebViewListener(aVar);
                    if (!splashWebview.isDestoryed()) {
                        splashWebview.loadUrl(c2);
                        return;
                    }
                    mBSplashView2.setH5Ready(false);
                    com.mbridge.msdk.splash.report.a.a(com.mbridge.msdk.foundation.controller.c.m().d(), a2, e, "webview had destory", currentTimeMillis, 3);
                    return;
                }
                mBSplashView2.setH5Ready(true);
                if (cVar2 != null) {
                    cVar2.a(1);
                }
            }
        }
    }

    public class a extends com.mbridge.msdk.mbsignalcommon.listener.b {
        final /* synthetic */ c a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ MBSplashView f5874b;
        final /* synthetic */ CampaignEx c;
        final /* synthetic */ String d;
        final /* synthetic */ long e;

        public a(c cVar, MBSplashView mBSplashView, CampaignEx campaignEx, String str, long j) {
            this.a = cVar;
            this.f5874b = mBSplashView;
            this.c = campaignEx;
            this.d = str;
            this.e = j;
        }

        public void a(WebView webView, int i) {
            super.a(webView, i);
            c cVar = this.a;
            if (cVar != null) {
                cVar.a(i);
            }
            if (i == 1) {
                boolean unused = g.this.a = true;
                this.f5874b.setH5Ready(true);
                com.mbridge.msdk.splash.report.a.a(com.mbridge.msdk.foundation.controller.c.m().d(), this.c, this.d, "", this.e, 1);
                com.mbridge.msdk.splash.report.a.a(1, "", this.d, this.c);
                return;
            }
            boolean unused2 = g.this.a = false;
            this.f5874b.setH5Ready(false);
            com.mbridge.msdk.splash.report.a.a(2, "readyState 2", this.d, this.c);
            com.mbridge.msdk.splash.report.a.a(com.mbridge.msdk.foundation.controller.c.m().d(), this.c, this.d, "readyState 2", this.e, 3);
        }

        public void a(WebView webView, int i, String str, String str2) {
            super.a(webView, i, str, str2);
            c cVar = this.a;
            if (cVar != null) {
                cVar.onError(str);
            }
            g.this.b();
            this.f5874b.setH5Ready(false);
            com.mbridge.msdk.splash.report.a.a(2, "error code:" + i + str, this.d, this.c);
            com.mbridge.msdk.splash.report.a.a(com.mbridge.msdk.foundation.controller.c.m().d(), this.c, this.d, OooOOO0.SJowARcXwM("error code:", i, str), this.e, 3);
        }

        public void a(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
            super.a(webView, sslErrorHandler, sslError);
            c cVar = this.a;
            if (cVar != null) {
                cVar.onError(sslError.toString());
            }
            g.this.b();
            this.f5874b.setH5Ready(false);
            com.mbridge.msdk.splash.report.a.a(2, "error url:" + sslError.getUrl(), this.d, this.c);
            Context d2 = com.mbridge.msdk.foundation.controller.c.m().d();
            CampaignEx campaignEx = this.c;
            String str = this.d;
            com.mbridge.msdk.splash.report.a.a(d2, campaignEx, str, "error url:" + sslError.getUrl(), this.e, 3);
        }

        public void a(WebView webView, String str) {
            super.a(webView, str);
            c cVar = this.a;
            if (cVar != null) {
                cVar.a();
            }
            boolean unused = g.this.f5873b = true;
            if (!this.c.isHasMBTplMark()) {
                this.f5874b.setH5Ready(true);
                com.mbridge.msdk.splash.report.a.a(1, "", this.d, this.c);
                com.mbridge.msdk.splash.report.a.a(com.mbridge.msdk.foundation.controller.c.m().d(), this.c, this.d, "", this.e, 1);
            }
            com.mbridge.msdk.splash.signal.c.a(webView);
        }
    }
}
