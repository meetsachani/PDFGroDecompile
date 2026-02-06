package com.ironsource.sdk.controller;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.net.Uri;
import android.os.CountDownTimer;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.webkit.ConsoleMessage;
import android.webkit.DownloadListener;
import android.webkit.JavascriptInterface;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceResponse;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.ironsource.a9;
import com.ironsource.aa;
import com.ironsource.b4;
import com.ironsource.bf;
import com.ironsource.cl;
import com.ironsource.d9;
import com.ironsource.dc;
import com.ironsource.dh;
import com.ironsource.di;
import com.ironsource.f9;
import com.ironsource.fq;
import com.ironsource.g9;
import com.ironsource.gb;
import com.ironsource.gq;
import com.ironsource.hs;
import com.ironsource.i1;
import com.ironsource.is;
import com.ironsource.j9;
import com.ironsource.jh;
import com.ironsource.k9;
import com.ironsource.l0;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mh;
import com.ironsource.mt;
import com.ironsource.n9;
import com.ironsource.ne;
import com.ironsource.nh;
import com.ironsource.oh;
import com.ironsource.on;
import com.ironsource.pg;
import com.ironsource.pk;
import com.ironsource.pw;
import com.ironsource.q3;
import com.ironsource.q9;
import com.ironsource.qn;
import com.ironsource.rh;
import com.ironsource.rk;
import com.ironsource.rp;
import com.ironsource.s3;
import com.ironsource.s9;
import com.ironsource.sdk.controller.OpenUrlActivity;
import com.ironsource.sdk.controller.f;
import com.ironsource.sdk.controller.k;
import com.ironsource.sdk.controller.l;
import com.ironsource.sdk.controller.m;
import com.ironsource.sdk.controller.p;
import com.ironsource.sdk.utils.IronSourceStorageUtils;
import com.ironsource.sdk.utils.Logger;
import com.ironsource.sdk.utils.SDKUtils;
import com.ironsource.th;
import com.ironsource.tx;
import com.ironsource.u9;
import com.ironsource.up;
import com.ironsource.ux;
import com.ironsource.v9;
import com.ironsource.va;
import com.ironsource.vf;
import com.ironsource.vh;
import com.ironsource.vp;
import com.ironsource.w9;
import com.ironsource.wa;
import com.ironsource.wp;
import com.ironsource.ww;
import com.ironsource.x2;
import com.ironsource.x4;
import com.ironsource.x8;
import com.ironsource.x9;
import com.ironsource.y2;
import com.ironsource.ye;
import com.ironsource.yk;
import com.ironsource.z8;
import com.ironsource.za;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.moloco.sdk.acm.db.eyd3OXAZgV;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o000ooo0.C1827HISPj7KHQ7;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o00o0Oo.C2815SJowARcXwM;
import oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7;
import oOOO0O0O.o0oo0OoO.C6585OooO0o0;
import oOOO0O0O.o0oo0oo0.C6632Wja3o2vx62;
import oOOO0O0O.oO00oO0.C7449OooOo0;
import oOOO0O0O.oO0OOO0O.C7804OooO0Oo;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class v implements l, rp, DownloadListener {
    private static final String b0 = "about:blank";
    public static int c0 = 0;
    public static String d0 = "is_store";
    public static String e0 = "external_url";
    public static String f0 = "secondary_web_view";
    /* access modifiers changed from: private */
    public static String g0 = "success";
    /* access modifiers changed from: private */
    public static String h0 = "fail";
    /* access modifiers changed from: private */
    public String A;
    /* access modifiers changed from: private */
    public d B;
    /* access modifiers changed from: private */
    public ww C;
    /* access modifiers changed from: private */
    public y2 D;
    private Object E = new Object();
    /* access modifiers changed from: private */
    public boolean F = false;
    /* access modifiers changed from: private */
    public wa G;
    /* access modifiers changed from: private */
    public o H;
    /* access modifiers changed from: private */
    public q I;
    /* access modifiers changed from: private */
    public u J;
    /* access modifiers changed from: private */
    public i K;
    /* access modifiers changed from: private */
    public a L;
    /* access modifiers changed from: private */
    public j M;
    /* access modifiers changed from: private */
    public q3 N;
    /* access modifiers changed from: private */
    public aa O;
    private tx P;
    /* access modifiers changed from: private */
    public c Q;
    /* access modifiers changed from: private */
    public x8 R;
    /* access modifiers changed from: private */
    public JSONObject S;
    /* access modifiers changed from: private */
    public l.a T;
    /* access modifiers changed from: private */
    public l.b U;
    private n9 V;
    /* access modifiers changed from: private */
    public boolean W;
    /* access modifiers changed from: private */
    public final vf X = on.U().f();
    g9 Y;
    final rk Z;
    private final pg a;
    /* access modifiers changed from: private */
    public up a0;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public j9 f5187b;
    /* access modifiers changed from: private */
    public String c = "v";
    /* access modifiers changed from: private */
    public String d = "IronSource";
    private final String e = "We're sorry, some error occurred. we will investigate it";
    private String f;
    private String g;
    /* access modifiers changed from: private */
    public final gb h;
    /* access modifiers changed from: private */
    public boolean i;
    /* access modifiers changed from: private */
    public p j;
    /* access modifiers changed from: private */
    public boolean k;
    /* access modifiers changed from: private */
    public CountDownTimer l;
    public CountDownTimer m;
    /* access modifiers changed from: private */
    public int n = 50;
    /* access modifiers changed from: private */
    public int o = 50;
    /* access modifiers changed from: private */
    public String p = d9.e.f4692b;
    private final o q;
    /* access modifiers changed from: private */
    public View r;
    /* access modifiers changed from: private */
    public FrameLayout s;
    /* access modifiers changed from: private */
    public WebChromeClient.CustomViewCallback t;
    /* access modifiers changed from: private */
    public FrameLayout u;
    /* access modifiers changed from: private */
    public u v;
    private String w;
    /* access modifiers changed from: private */
    public x9 x;
    /* access modifiers changed from: private */
    public w9 y;
    /* access modifiers changed from: private */
    public v9 z;

    public class a implements Runnable {
        public a() {
        }

        public void run() {
            v.this.a(1);
        }
    }

    public class b implements Runnable {
        final /* synthetic */ nh a;

        public b(nh nhVar) {
            this.a = nhVar;
        }

        public void run() {
            c I = v.this.Q;
            I.b("controller html - failed to download - " + this.a.b());
        }
    }

    public class c implements Runnable {
        final /* synthetic */ Context a;

        public c(Context context) {
            this.a = context;
        }

        public void run() {
            v.this.e(this.a);
        }
    }

    public class d implements Runnable {
        final /* synthetic */ Context a;

        public d(Context context) {
            this.a = context;
        }

        public void run() {
            v.this.f(this.a);
        }
    }

    public class e implements Runnable {
        final /* synthetic */ mh.e a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f5191b;

        public e(mh.e eVar, String str) {
            this.a = eVar;
            this.f5191b = str;
        }

        public void run() {
            u9 a2;
            mh.e eVar = this.a;
            if ((eVar == mh.e.RewardedVideo || eVar == mh.e.Interstitial) && (a2 = v.this.a(eVar)) != null) {
                a2.a(this.a, this.f5191b);
            }
        }
    }

    public class f extends x8 {
        public f(JSONObject jSONObject, Context context) {
            super(jSONObject, context);
        }

        public void a() {
            if (v.this.i) {
                v.this.m("none");
            }
        }

        public void b(String str, JSONObject jSONObject) {
            if (jSONObject != null && v.this.i) {
                try {
                    jSONObject.put(d9.i.t, str);
                    v.this.e(jSONObject);
                } catch (JSONException e) {
                    q9.d().a((Throwable) e);
                    IronLog.INTERNAL.error(e.toString());
                }
            }
        }

        public void a(String str, JSONObject jSONObject) {
            if (v.this.i) {
                v.this.m(str);
            }
        }
    }

    public class g implements tx {
        public g() {
        }

        public void a(String str, JSONObject jSONObject) {
            v.this.i(v.this.e(str, jSONObject.toString()));
        }
    }

    public class h implements Runnable {
        final /* synthetic */ JSONObject a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ WebView f5193b;
        final /* synthetic */ String c;

        public h(JSONObject jSONObject, WebView webView, String str) {
            this.a = jSONObject;
            this.f5193b = webView;
            this.c = str;
        }

        public void run() {
            v.this.a(this.a, this.f5193b);
            v.this.l(v.b0);
            v.this.l(this.c);
        }
    }

    public class i extends CountDownTimer {
        final /* synthetic */ int a;

        public class a implements Runnable {
            public a() {
            }

            public void run() {
                v.this.Q.b(d9.c.j);
            }
        }

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public i(long j, long j2, int i) {
            super(j, j2);
            this.a = i;
        }

        public void onFinish() {
            Logger.i(v.this.c, "Loading Controller Timer Finish");
            int i = this.a;
            if (i == 3) {
                v.this.b((Runnable) new a());
            } else {
                v.this.a(i + 1);
            }
        }

        public void onTick(long j) {
            String A = v.this.c;
            Logger.i(A, "Loading Controller Timer Tick " + j);
        }
    }

    public class j implements s {
        public j() {
        }

        public void a(String str, mh.e eVar, va vaVar) {
            v.this.a(str, eVar, vaVar);
        }
    }

    public class k implements s {
        public k() {
        }

        public void a(String str, mh.e eVar, va vaVar) {
            v.this.a(str, eVar, vaVar);
        }
    }

    public class l implements s {
        public l() {
        }

        public void a(String str, mh.e eVar, va vaVar) {
            v.this.a(str, eVar, vaVar);
        }
    }

    public class m implements Runnable {
        final /* synthetic */ mh.e a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ va f5195b;
        final /* synthetic */ String c;

        public m(mh.e eVar, va vaVar, String str) {
            this.a = eVar;
            this.f5195b = vaVar;
            this.c = str;
        }

        public void run() {
            va vaVar;
            mh.e eVar = mh.e.RewardedVideo;
            mh.e eVar2 = this.a;
            if ((eVar == eVar2 || mh.e.Interstitial == eVar2 || mh.e.Banner == eVar2) && (vaVar = this.f5195b) != null && !TextUtils.isEmpty(vaVar.h())) {
                u9 a2 = v.this.a(this.a);
                String A = v.this.c;
                Log.d(A, "onAdProductInitFailed (message:" + this.c + ")(" + this.a + ")");
                if (a2 != null) {
                    a2.a(this.a, this.f5195b.h(), this.c);
                }
            }
        }
    }

    public class n implements Runnable {
        public n() {
        }

        public void run() {
            v.this.a(1);
        }
    }

    public class o extends WebChromeClient {
        private o() {
        }

        public View getVideoLoadingProgressView() {
            FrameLayout frameLayout = new FrameLayout(v.this.Z.getContext());
            frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
            return frameLayout;
        }

        public boolean onConsoleMessage(ConsoleMessage consoleMessage) {
            Logger.i("MyApplication", consoleMessage.message() + " -- From line " + consoleMessage.lineNumber() + " of " + consoleMessage.sourceId());
            return true;
        }

        public boolean onCreateWindow(WebView webView, boolean z, boolean z2, Message message) {
            WebView webView2 = new WebView(webView.getContext());
            webView2.setWebChromeClient(this);
            webView2.setWebViewClient(new q(v.this, (f) null));
            ((WebView.WebViewTransport) message.obj).setWebView(webView2);
            message.sendToTarget();
            Logger.i("onCreateWindow", "onCreateWindow");
            return true;
        }

        public void onHideCustomView() {
            Logger.i("Test", "onHideCustomView");
            if (v.this.r != null) {
                v.this.r.setVisibility(8);
                v.this.s.removeView(v.this.r);
                View unused = v.this.r = null;
                v.this.s.setVisibility(8);
                v.this.t.onCustomViewHidden();
                v.this.Z.setVisibility(0);
            }
        }

        public void onShowCustomView(View view, WebChromeClient.CustomViewCallback customViewCallback) {
            Logger.i("Test", "onShowCustomView");
            v.this.Z.setVisibility(8);
            if (v.this.r != null) {
                Logger.i("Test", "mCustomView != null");
                customViewCallback.onCustomViewHidden();
                return;
            }
            Logger.i("Test", "mCustomView == null");
            v.this.s.addView(view);
            View unused = v.this.r = view;
            WebChromeClient.CustomViewCallback unused2 = v.this.t = customViewCallback;
            v.this.s.setVisibility(0);
        }

        public /* synthetic */ o(v vVar, f fVar) {
            this();
        }
    }

    public static class p {
        mh.e a;

        /* renamed from: b  reason: collision with root package name */
        String f5196b;

        public p(mh.e eVar, String str) {
            this.a = eVar;
            this.f5196b = str;
        }

        public String a() {
            return this.f5196b;
        }

        public mh.e b() {
            return this.a;
        }
    }

    public class q extends WebViewClient {
        private q() {
        }

        public boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
            String A = v.this.c;
            Logger.e(A, "Chromium process crashed - detail.didCrash(): " + renderProcessGoneDetail.didCrash());
            return true;
        }

        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            Context q = v.this.q();
            q.startActivity(new OpenUrlActivity.e(new k.b()).a(str).b(false).a(q));
            return true;
        }

        public /* synthetic */ q(v vVar, f fVar) {
            this();
        }
    }

    public class r {

        public class a implements Runnable {
            final /* synthetic */ String a;

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ String f5197b;

            public a(String str, String str2) {
                this.a = str;
                this.f5197b = str2;
            }

            public void run() {
                String str = this.a;
                if (str == null) {
                    str = "We're sorry, some error occurred. we will investigate it";
                }
                String A = v.this.c;
                Log.d(A, "onRVShowFail(message:" + this.a + ")");
                v.this.x.d(this.f5197b, str);
            }
        }

        public class b implements Runnable {
            final /* synthetic */ String a;

            public b(String str) {
                this.a = str;
            }

            public void run() {
                Log.d(v.this.c, "onInterstitialInitSuccess()");
                v.this.y.a(mh.e.Interstitial, this.a, (x2) null);
            }
        }

        public class c implements Runnable {
            final /* synthetic */ String a;

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ String f5199b;

            public c(String str, String str2) {
                this.a = str;
                this.f5199b = str2;
            }

            public void run() {
                String str = this.a;
                if (str == null) {
                    str = "We're sorry, some error occurred. we will investigate it";
                }
                String A = v.this.c;
                Log.d(A, "onInterstitialInitFail(message:" + str + ")");
                v.this.y.a(mh.e.Interstitial, this.f5199b, str);
            }
        }

        public class d implements Runnable {
            final /* synthetic */ u9 a;

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ mh.e f5200b;
            final /* synthetic */ String c;

            public d(u9 u9Var, mh.e eVar, String str) {
                this.a = u9Var;
                this.f5200b = eVar;
                this.c = str;
            }

            public void run() {
                this.a.c(this.f5200b, this.c);
            }
        }

        public class e implements Runnable {
            final /* synthetic */ String a;

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ JSONObject f5201b;

            public e(String str, JSONObject jSONObject) {
                this.a = str;
                this.f5201b = jSONObject;
            }

            public void run() {
                v.this.y.a(this.a, this.f5201b);
            }
        }

        public class f implements Runnable {
            final /* synthetic */ String a;

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ String f5202b;

            public f(String str, String str2) {
                this.a = str;
                this.f5202b = str2;
            }

            public void run() {
                String str = this.a;
                if (str == null) {
                    str = "We're sorry, some error occurred. we will investigate it";
                }
                v.this.y.c(this.f5202b, str);
            }
        }

        public class g implements Runnable {
            final /* synthetic */ String a;

            public g(String str) {
                this.a = str;
            }

            public void run() {
                Log.d(v.this.c, "onBannerInitSuccess()");
                v.this.z.a(mh.e.Banner, this.a, (x2) null);
            }
        }

        public class h implements Runnable {
            final /* synthetic */ String a;

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ String f5204b;

            public h(String str, String str2) {
                this.a = str;
                this.f5204b = str2;
            }

            public void run() {
                String str = this.a;
                if (str == null) {
                    str = "We're sorry, some error occurred. we will investigate it";
                }
                String A = v.this.c;
                Log.d(A, "onBannerInitFail(message:" + str + ")");
                v.this.z.a(mh.e.Banner, this.f5204b, str);
            }
        }

        public class i implements Runnable {
            final /* synthetic */ String a;

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ dh f5205b;

            public i(String str, dh dhVar) {
                this.a = str;
                this.f5205b = dhVar;
            }

            public void run() {
                Log.d(v.this.c, "onBannerLoadSuccess()");
                v.this.z.a(this.a, this.f5205b);
            }
        }

        public class j implements Runnable {
            final /* synthetic */ String a;

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ String f5206b;

            public j(String str, String str2) {
                this.a = str;
                this.f5206b = str2;
            }

            public void run() {
                Log.d(v.this.c, "onLoadBannerFail()");
                String str = this.a;
                if (str == null) {
                    str = "We're sorry, some error occurred. we will investigate it";
                }
                v.this.z.a(this.f5206b, str);
            }
        }

        public class k implements Runnable {
            public k() {
            }

            public void run() {
                v.this.F();
            }
        }

        public class l implements Runnable {
            final /* synthetic */ String a;

            public l(String str) {
                this.a = str;
            }

            public void run() {
                try {
                    if (new JSONObject(this.a).has(f.b.f5155b)) {
                        v.this.T.a(f.a.a(this.a));
                        return;
                    }
                    v.this.U.a(qn.a(this.a));
                } catch (JSONException e) {
                    q9.d().a((Throwable) e);
                    Logger.e(v.this.c, "failed to parse received message");
                    IronLog.INTERNAL.error(e.toString());
                }
            }
        }

        public class m implements Runnable {
            final /* synthetic */ mh.e a;

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ String f5208b;
            final /* synthetic */ String c;
            final /* synthetic */ JSONObject d;

            public m(mh.e eVar, String str, String str2, JSONObject jSONObject) {
                this.a = eVar;
                this.f5208b = str;
                this.c = str2;
                this.d = jSONObject;
            }

            public void run() {
                u9 a2;
                mh.e eVar = this.a;
                if ((eVar == mh.e.Interstitial || eVar == mh.e.RewardedVideo || eVar == mh.e.Banner) && (a2 = v.this.a(eVar)) != null) {
                    a2.a(this.a, this.f5208b, this.c, this.d);
                }
            }
        }

        public class n implements Runnable {
            final /* synthetic */ String a;

            public n(String str) {
                this.a = str;
            }

            public void run() {
                try {
                    String A = v.this.c;
                    Logger.i(A, "omidAPI(" + this.a + ")");
                    v.this.H.a(new is(this.a).toString(), new w());
                } catch (Exception e) {
                    q9.d().a((Throwable) e);
                    IronLog.INTERNAL.error(e.toString());
                    String A2 = v.this.c;
                    Logger.i(A2, "omidAPI failed with exception " + e.getMessage());
                }
            }
        }

        public class o implements Runnable {
            public o() {
            }

            public void run() {
                v.this.B();
            }
        }

        public class p implements Runnable {
            public p() {
            }

            public void run() {
                v.this.Z.removeJavascriptInterface(d9.e);
            }
        }

        public class q implements Runnable {
            public q() {
            }

            public void run() {
                v.this.Z.getSettings().setMixedContentMode(0);
            }
        }

        /* renamed from: com.ironsource.sdk.controller.v$r$r  reason: collision with other inner class name */
        public class C0147r implements Runnable {
            final /* synthetic */ int a;

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ String f5210b;
            final /* synthetic */ x2 c;

            public C0147r(int i, String str, x2 x2Var) {
                this.a = i;
                this.f5210b = str;
                this.c = x2Var;
            }

            public void run() {
                if (this.a > 0) {
                    Log.d(v.this.c, "onRVInitSuccess()");
                    v.this.x.a(mh.e.RewardedVideo, this.f5210b, this.c);
                    return;
                }
                v.this.x.c(this.f5210b);
            }
        }

        public class s implements Runnable {
            final /* synthetic */ String a;

            public s(String str) {
                this.a = str;
            }

            public void run() {
                try {
                    v.this.M.a(new JSONObject(this.a), (yk) new w());
                } catch (Exception e) {
                    q9.d().a((Throwable) e);
                    IronLog.INTERNAL.error(e.toString());
                    String A = v.this.c;
                    Logger.i(A, "fileSystemAPI failed with exception " + e.getMessage());
                }
            }
        }

        public class t implements Runnable {
            final /* synthetic */ String a;

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ String f5212b;
            final /* synthetic */ int c;

            public t(String str, String str2, int i) {
                this.a = str;
                this.f5212b = str2;
                this.c = i;
            }

            public void run() {
                if (this.a.equalsIgnoreCase(mh.e.RewardedVideo.toString())) {
                    v.this.x.a(this.f5212b, this.c);
                }
            }
        }

        public class u implements Runnable {
            final /* synthetic */ String a;

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ int f5213b;

            public u(String str, int i) {
                this.a = str;
                this.f5213b = i;
            }

            public void run() {
                v.this.y.onInterstitialAdRewarded(this.a, this.f5213b);
            }
        }

        /* renamed from: com.ironsource.sdk.controller.v$r$v  reason: collision with other inner class name */
        public class C0148v implements Runnable {
            final /* synthetic */ String a;

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ String f5214b;

            public C0148v(String str, String str2) {
                this.a = str;
                this.f5214b = str2;
            }

            public void run() {
                String str = this.a;
                if (str == null) {
                    str = "We're sorry, some error occurred. we will investigate it";
                }
                String A = v.this.c;
                Log.d(A, "onRVInitFail(message:" + str + ")");
                v.this.x.a(mh.e.RewardedVideo, this.f5214b, str);
            }
        }

        public class w implements yk {
            public w() {
            }

            public void a(boolean z, @NotNull String str, is isVar) {
                isVar.b(z ? v.g0 : v.h0, str);
                v.this.a(isVar.toString(), z, (String) null, (String) null);
            }

            public void a(boolean z, @NotNull String str, @NotNull String str2) {
                is isVar = new is();
                isVar.b(z ? v.g0 : v.h0, str);
                isVar.b("data", str2);
                v.this.a(isVar.toString(), z, (String) null, (String) null);
            }

            public void a(boolean z, @NotNull String str, JSONObject jSONObject) {
                String str2;
                if (z) {
                    try {
                        str2 = v.g0;
                    } catch (JSONException e) {
                        q9.d().a((Throwable) e);
                        IronLog.INTERNAL.error(e.toString());
                        return;
                    }
                } else {
                    str2 = v.h0;
                }
                jSONObject.put(str2, str);
                v.this.a(jSONObject.toString(), z, (String) null, (String) null);
            }
        }

        public r() {
        }

        private void a(String str, int i2) {
            va a2;
            v vVar = v.this;
            mh.e eVar = mh.e.Interstitial;
            if (vVar.q(eVar.toString()) && (a2 = v.this.G.a(eVar, str)) != null && a2.k()) {
                v.this.b((Runnable) new u(str, i2));
            }
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void b(String str) {
            try {
                q3.a a2 = v.this.N.a(v.this.Z.getContext(), s3.a(str));
                v.this.i(v.this.e(a2.f(), a2.i().toString()));
            } catch (Exception e2) {
                q9.d().a((Throwable) e2);
                IronLog.INTERNAL.error(e2.toString());
            }
        }

        @JavascriptInterface
        public void adClicked(String str) {
            String A = v.this.c;
            Logger.i(A, "adClicked(" + str + ")");
            is isVar = new is(str);
            String d2 = isVar.d(d9.h.m);
            String fetchDemandSourceId = SDKUtils.fetchDemandSourceId(isVar);
            if (!TextUtils.isEmpty(fetchDemandSourceId)) {
                mh.e d3 = v.this.g(d2);
                u9 a2 = v.this.a(d3);
                if (d3 != null && a2 != null) {
                    v.this.b((Runnable) new d(a2, d3, fetchDemandSourceId));
                }
            }
        }

        @JavascriptInterface
        public void adCredited(String str) {
            String u2 = v.this.d;
            Log.d(u2, "adCredited(" + str + ")");
            is isVar = new is(str);
            String d2 = isVar.d(d9.h.k);
            int parseInt = d2 != null ? Integer.parseInt(d2) : 0;
            String fetchDemandSourceId = SDKUtils.fetchDemandSourceId(isVar);
            String d3 = isVar.d(d9.h.m);
            if (TextUtils.isEmpty(d3)) {
                Log.d(v.this.d, "adCredited | product type is missing");
            }
            if (mh.e.Interstitial.toString().equalsIgnoreCase(d3)) {
                a(fetchDemandSourceId, parseInt);
            } else if (v.this.q(d3)) {
                v.this.b((Runnable) new t(d3, fetchDemandSourceId, parseInt));
            }
        }

        @JavascriptInterface
        public void adUnitsReady(String str) {
            String A = v.this.c;
            Logger.i(A, "adUnitsReady(" + str + ")");
            String fetchDemandSourceId = SDKUtils.fetchDemandSourceId(new is(str));
            x2 x2Var = new x2(str);
            if (!x2Var.g()) {
                v.this.a(str, false, d9.c.r, (String) null);
                return;
            }
            v.this.a(str, true, (String) null, (String) null);
            String d2 = x2Var.d();
            if (mh.e.RewardedVideo.toString().equalsIgnoreCase(d2) && v.this.q(d2)) {
                v.this.b((Runnable) new C0147r(Integer.parseInt(x2Var.c()), fetchDemandSourceId, x2Var));
            }
        }

        @JavascriptInterface
        public void adViewAPI(String str) {
            try {
                String A = v.this.c;
                Logger.i(A, "adViewAPI(" + str + ")");
                v.this.L.a(new is(str).toString(), (yk) new w());
            } catch (Exception e2) {
                q9.d().a((Throwable) e2);
                IronLog.INTERNAL.error(e2.toString());
                String A2 = v.this.c;
                Logger.i(A2, "adViewAPI failed with exception " + e2.getMessage());
            }
        }

        @JavascriptInterface
        public void androidSandboxApi(String str) {
            pg.a.b(new C6585OooO0o0(26, this, str));
        }

        @JavascriptInterface
        public void bannerViewAPI(String str) {
            Logger.i(v.this.c, "bannerViewAPI is not supported in this native version, only adview API");
        }

        public void c(String str) {
            v.this.i(v.this.a(d9.g.d, str, (String) null, (String) null));
        }

        @JavascriptInterface
        public void cleanAdInstance(String str) {
            mh.e d2;
            try {
                String A = v.this.c;
                Logger.i(A, "cleanAdInstance(" + str + ")");
                is isVar = new is(str);
                String d3 = isVar.d(d9.h.m);
                String fetchDemandSourceId = SDKUtils.fetchDemandSourceId(isVar);
                if (!TextUtils.isEmpty(fetchDemandSourceId) && (d2 = v.this.g(d3)) != null) {
                    v.this.G.b(d2, fetchDemandSourceId);
                }
            } catch (Exception e2) {
                q9.d().a((Throwable) e2);
                v.this.a(str, false, e2.getMessage(), (String) null);
                IronLog.INTERNAL.error(e2.toString());
            }
        }

        @JavascriptInterface
        public void clearLastUpdateTimeData(String str) {
            try {
                ArrayList<String> a2 = pk.e().a();
                is isVar = new is(str);
                if (!a2.isEmpty()) {
                    isVar.b(d9.h.x0, a2.toString());
                }
                v.this.a(isVar.toString(), true, (String) null, (String) null);
            } catch (Exception e2) {
                q9.d().a((Throwable) e2);
                v.this.a(str, false, e2.getMessage(), (String) null);
                IronLog.INTERNAL.error(e2.toString());
            }
        }

        public void d(String str) {
            v.this.i(v.this.a(d9.g.e, str, (String) null, (String) null));
        }

        @JavascriptInterface
        public void deleteFile(String str) {
            try {
                String A = v.this.c;
                Logger.i(A, "deleteFile(" + str + ")");
                is isVar = new is(str);
                String d2 = isVar.d("file");
                String d3 = isVar.d("path");
                if (d3 != null) {
                    if (!TextUtils.isEmpty(d2)) {
                        vh vhVar = new vh(IronSourceStorageUtils.buildAbsolutePathToDirInCache(v.this.A, d3), d2);
                        IronSourceStorageUtils.ensurePathSafety(vhVar, v.this.A);
                        if (!vhVar.exists()) {
                            v.this.a(str, false, d9.c.f, "1");
                            return;
                        }
                        v.this.a(str, IronSourceStorageUtils.deleteFile(vhVar), (String) null, (String) null);
                        return;
                    }
                }
                v.this.a(str, false, d9.c.g, "1");
            } catch (Exception e2) {
                q9.d().a((Throwable) e2);
                v.this.a(str, false, e2.getMessage(), (String) null);
                IronLog.INTERNAL.error(e2.toString());
            }
        }

        @JavascriptInterface
        public void deleteFolder(String str) {
            try {
                String A = v.this.c;
                Logger.i(A, "deleteFolder(" + str + ")");
                String d2 = new is(str).d("path");
                if (d2 == null) {
                    v.this.a(str, false, d9.c.g, "1");
                    return;
                }
                vh vhVar = new vh(IronSourceStorageUtils.buildAbsolutePathToDirInCache(v.this.A, d2));
                IronSourceStorageUtils.ensurePathSafety(vhVar, v.this.A);
                if (!vhVar.exists()) {
                    v.this.a(str, false, d9.c.e, "1");
                    return;
                }
                v.this.a(str, IronSourceStorageUtils.deleteFolder(vhVar.getPath()), (String) null, (String) null);
            } catch (Exception e2) {
                q9.d().a((Throwable) e2);
                v.this.a(str, false, e2.getMessage(), (String) null);
                IronLog.INTERNAL.error(e2.toString());
            }
        }

        @JavascriptInterface
        public void deviceDataAPI(String str) {
            try {
                String A = v.this.c;
                Logger.i(A, "deviceDataAPI(" + str + ")");
                v.this.K.a(new is(str).toString(), new w());
            } catch (Exception e2) {
                q9.d().a((Throwable) e2);
                IronLog.INTERNAL.error(e2.toString());
                String A2 = v.this.c;
                Logger.i(A2, "deviceDataAPI failed with exception " + e2.getMessage());
            }
        }

        @JavascriptInterface
        public void displayWebView(String str) {
            C5436HISPj7KHQ7.OooOO0("displayWebView(", str, ")", v.this.c);
            v.this.a(str, true, (String) null, (String) null);
            is isVar = new is(str);
            boolean booleanValue = ((Boolean) isVar.b("display")).booleanValue();
            String d2 = isVar.d(d9.h.m);
            boolean c2 = isVar.c(d9.h.u);
            String d3 = isVar.d("adViewId");
            String fetchDemandSourceId = SDKUtils.fetchDemandSourceId(isVar);
            boolean c3 = isVar.c(d9.h.z0);
            if (booleanValue) {
                boolean unused = v.this.F = isVar.c(d9.h.v);
                boolean c4 = isVar.c(d9.h.y);
                u v = v.this.v();
                u uVar = u.Display;
                if (v != uVar) {
                    v.this.a(uVar);
                    String A = v.this.c;
                    Logger.i(A, "State: " + v.this.v);
                    Context q2 = v.this.q();
                    String t2 = v.this.t();
                    int L = v.this.X.L(q2);
                    if (c2) {
                        h hVar = new h(q2);
                        hVar.addView(v.this.u);
                        hVar.a(v.this);
                        return;
                    }
                    Intent intent = c4 ? new Intent(q2, InterstitialActivity.class) : new Intent(q2, ControllerActivity.class);
                    mh.e eVar = mh.e.RewardedVideo;
                    if (eVar.toString().equalsIgnoreCase(d2)) {
                        if ("application".equals(t2)) {
                            t2 = SDKUtils.translateRequestedOrientation(v.this.X.N(q2));
                        }
                        intent.putExtra(d9.h.m, eVar.toString());
                        v.this.D.a(eVar.ordinal());
                        v.this.D.f(fetchDemandSourceId);
                        if (v.this.q(eVar.toString())) {
                            v.this.x.b(eVar, fetchDemandSourceId);
                        }
                    } else {
                        mh.e eVar2 = mh.e.Interstitial;
                        if (eVar2.toString().equalsIgnoreCase(d2)) {
                            if ("application".equals(t2)) {
                                t2 = SDKUtils.translateRequestedOrientation(v.this.X.N(q2));
                            }
                            intent.putExtra(d9.h.m, eVar2.toString());
                        }
                    }
                    if (d3 != null) {
                        intent.putExtra("adViewId", d3);
                    }
                    intent.putExtra(d9.h.z0, c3);
                    intent.setFlags(536870912);
                    intent.putExtra(d9.h.v, v.this.F);
                    intent.putExtra(d9.h.A, t2);
                    intent.putExtra(d9.h.B, L);
                    v vVar = v.this;
                    p unused2 = vVar.j = new p(vVar.g(d2), fetchDemandSourceId);
                    q2.startActivity(intent);
                    return;
                }
                String A2 = v.this.c;
                Logger.i(A2, "State: " + v.this.v);
                return;
            }
            v.this.a(u.Gone);
            v.this.o();
        }

        @JavascriptInterface
        public void dsSharedSignalsAPI(String str) {
            try {
                String A = v.this.c;
                Logger.i(A, "dsSharedSignalsAPI(" + str + ")");
                v.this.O.a(new is(str).toString(), new w());
            } catch (Exception e2) {
                q9.d().a((Throwable) e2);
                IronLog.INTERNAL.error(e2.toString());
                String A2 = v.this.c;
                Logger.i(A2, "dsSharedSignalsAPI failed with exception " + e2.getMessage());
            }
        }

        @JavascriptInterface
        public void fileSystemAPI(String str) {
            C5436HISPj7KHQ7.OooOO0("fileSystemAPI(", str, ")", v.this.c);
            v.this.a((Runnable) new s(str));
        }

        /* JADX WARNING: Code restructure failed: missing block: B:6:0x004a, code lost:
            if (android.text.TextUtils.isEmpty(r0) == false) goto L_0x004e;
         */
        /* JADX WARNING: Removed duplicated region for block: B:10:0x0054  */
        /* JADX WARNING: Removed duplicated region for block: B:12:? A[RETURN, SYNTHETIC] */
        @android.webkit.JavascriptInterface
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public void getApplicationInfo(java.lang.String r5) {
            /*
                r4 = this;
                com.ironsource.sdk.controller.v r0 = com.ironsource.sdk.controller.v.this
                java.lang.String r0 = r0.c
                java.lang.String r1 = "getApplicationInfo("
                java.lang.String r2 = ")"
                oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7.OooOO0(r1, r5, r2, r0)
                com.ironsource.sdk.controller.v r0 = com.ironsource.sdk.controller.v.this
                java.lang.String r0 = r0.e((java.lang.String) r5)
                com.ironsource.sdk.controller.v r1 = com.ironsource.sdk.controller.v.this
                java.lang.String r1 = r1.d((java.lang.String) r5)
                com.ironsource.is r2 = new com.ironsource.is
                r2.<init>(r5)
                java.lang.String r5 = "productType"
                java.lang.String r5 = r2.d(r5)
                java.lang.String r2 = com.ironsource.sdk.utils.SDKUtils.fetchDemandSourceId((com.ironsource.is) r2)
                com.ironsource.sdk.controller.v r3 = com.ironsource.sdk.controller.v.this
                java.lang.Object[] r5 = r3.f((java.lang.String) r5, (java.lang.String) r2)
                r2 = 0
                r2 = r5[r2]
                java.lang.String r2 = (java.lang.String) r2
                r3 = 1
                r5 = r5[r3]
                java.lang.Boolean r5 = (java.lang.Boolean) r5
                boolean r5 = r5.booleanValue()
                if (r5 == 0) goto L_0x0046
                boolean r5 = android.text.TextUtils.isEmpty(r1)
                if (r5 != 0) goto L_0x004d
                r0 = r1
                goto L_0x004e
            L_0x0046:
                boolean r5 = android.text.TextUtils.isEmpty(r0)
                if (r5 != 0) goto L_0x004d
                goto L_0x004e
            L_0x004d:
                r0 = 0
            L_0x004e:
                boolean r5 = android.text.TextUtils.isEmpty(r0)
                if (r5 != 0) goto L_0x0063
                com.ironsource.sdk.controller.v r5 = com.ironsource.sdk.controller.v.this
                java.lang.String r1 = "onGetApplicationInfoSuccess"
                java.lang.String r3 = "onGetApplicationInfoFail"
                java.lang.String r5 = r5.a((java.lang.String) r0, (java.lang.String) r2, (java.lang.String) r1, (java.lang.String) r3)
                com.ironsource.sdk.controller.v r0 = com.ironsource.sdk.controller.v.this
                r0.i((java.lang.String) r5)
            L_0x0063:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ironsource.sdk.controller.v.r.getApplicationInfo(java.lang.String):void");
        }

        @JavascriptInterface
        public void getCachedFilesMap(String str) {
            v vVar;
            String str2;
            C5436HISPj7KHQ7.OooOO0("getCachedFilesMap(", str, ")", v.this.c);
            String a2 = v.this.e(str);
            if (!TextUtils.isEmpty(a2)) {
                is isVar = new is(str);
                if (!isVar.a("path")) {
                    vVar = v.this;
                    str2 = d9.c.s;
                } else {
                    String str3 = (String) isVar.b("path");
                    if (!IronSourceStorageUtils.isPathExist(v.this.A, str3)) {
                        vVar = v.this;
                        str2 = d9.c.t;
                    } else {
                        v.this.i(v.this.a(a2, IronSourceStorageUtils.getCachedFilesMap(v.this.A, str3), d9.g.s, d9.g.r));
                        return;
                    }
                }
                vVar.a(str, false, str2, (String) null);
            }
        }

        @JavascriptInterface
        public void getConnectivityInfo(String str) {
            String str2;
            String A = v.this.c;
            Logger.i(A, "getConnectivityInfo(" + str + ")");
            is isVar = new is(str);
            String d2 = isVar.d(v.g0);
            String d3 = isVar.d(v.h0);
            JSONObject jSONObject = new JSONObject();
            if (v.this.R != null) {
                jSONObject = v.this.R.a(v.this.Z.getContext());
            }
            if (jSONObject.length() > 0) {
                str2 = v.this.e(d2, jSONObject.toString());
            } else {
                str2 = v.this.e(d3, v.this.a("errMsg", d9.c.A, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, false));
            }
            v.this.i(str2);
        }

        @JavascriptInterface
        public void getControllerConfig(String str) {
            String A = v.this.c;
            Logger.i(A, "getControllerConfig(" + str + ")");
            String d2 = new is(str).d(v.g0);
            if (!TextUtils.isEmpty(d2)) {
                JSONObject controllerConfigAsJSONObject = SDKUtils.getControllerConfigAsJSONObject();
                c(controllerConfigAsJSONObject);
                v.this.i(v.this.e(d2, controllerConfigAsJSONObject.toString()));
            }
        }

        @JavascriptInterface
        public void getDemandSourceState(String str) {
            String str2;
            String A = v.this.c;
            Logger.i(A, "getMediationState(" + str + ")");
            is isVar = new is(str);
            String d2 = isVar.d("demandSourceName");
            String fetchDemandSourceId = SDKUtils.fetchDemandSourceId(isVar);
            String d3 = isVar.d(d9.h.m);
            if (d3 != null && d2 != null) {
                try {
                    mh.e productType = SDKUtils.getProductType(d3);
                    if (productType != null) {
                        va a2 = v.this.G.a(productType, fetchDemandSourceId);
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put(d9.h.m, d3);
                        jSONObject.put("demandSourceName", d2);
                        jSONObject.put("demandSourceId", fetchDemandSourceId);
                        if (a2 == null || a2.a(-1)) {
                            str2 = v.this.d(str);
                        } else {
                            str2 = v.this.e(str);
                            jSONObject.put("state", a2.j());
                        }
                        a(str2, jSONObject.toString());
                    }
                } catch (Exception e2) {
                    q9.d().a((Throwable) e2);
                    v.this.a(str, false, e2.getMessage(), (String) null);
                    IronLog.INTERNAL.error(e2.toString());
                }
            }
        }

        /* JADX WARNING: Code restructure failed: missing block: B:6:0x0041, code lost:
            if (android.text.TextUtils.isEmpty(r0) == false) goto L_0x0045;
         */
        /* JADX WARNING: Removed duplicated region for block: B:10:0x004b  */
        /* JADX WARNING: Removed duplicated region for block: B:12:? A[RETURN, SYNTHETIC] */
        @android.webkit.JavascriptInterface
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public void getDeviceStatus(java.lang.String r5) {
            /*
                r4 = this;
                com.ironsource.sdk.controller.v r0 = com.ironsource.sdk.controller.v.this
                java.lang.String r0 = r0.c
                java.lang.String r1 = "getDeviceStatus("
                java.lang.String r2 = ")"
                oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7.OooOO0(r1, r5, r2, r0)
                com.ironsource.sdk.controller.v r0 = com.ironsource.sdk.controller.v.this
                java.lang.String r0 = r0.e((java.lang.String) r5)
                com.ironsource.sdk.controller.v r1 = com.ironsource.sdk.controller.v.this
                java.lang.String r5 = r1.d((java.lang.String) r5)
                com.ironsource.sdk.controller.v r1 = com.ironsource.sdk.controller.v.this
                com.ironsource.rk r2 = r1.Z
                android.content.Context r2 = r2.getContext()
                java.lang.Object[] r1 = r1.d((android.content.Context) r2)
                r2 = 0
                r2 = r1[r2]
                java.lang.String r2 = (java.lang.String) r2
                r3 = 1
                r1 = r1[r3]
                java.lang.Boolean r1 = (java.lang.Boolean) r1
                boolean r1 = r1.booleanValue()
                if (r1 == 0) goto L_0x003d
                boolean r0 = android.text.TextUtils.isEmpty(r5)
                if (r0 != 0) goto L_0x0044
                r0 = r5
                goto L_0x0045
            L_0x003d:
                boolean r5 = android.text.TextUtils.isEmpty(r0)
                if (r5 != 0) goto L_0x0044
                goto L_0x0045
            L_0x0044:
                r0 = 0
            L_0x0045:
                boolean r5 = android.text.TextUtils.isEmpty(r0)
                if (r5 != 0) goto L_0x005a
                com.ironsource.sdk.controller.v r5 = com.ironsource.sdk.controller.v.this
                java.lang.String r1 = "onGetDeviceStatusSuccess"
                java.lang.String r3 = "onGetDeviceStatusFail"
                java.lang.String r5 = r5.a((java.lang.String) r0, (java.lang.String) r2, (java.lang.String) r1, (java.lang.String) r3)
                com.ironsource.sdk.controller.v r0 = com.ironsource.sdk.controller.v.this
                r0.i((java.lang.String) r5)
            L_0x005a:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ironsource.sdk.controller.v.r.getDeviceStatus(java.lang.String):void");
        }

        @JavascriptInterface
        public void getDeviceVolume(String str) {
            C5436HISPj7KHQ7.OooOO0("getDeviceVolume(", str, ")", v.this.c);
            try {
                Context context = v.this.Z.getContext();
                float a2 = za.b(context).a(context);
                is isVar = new is(str);
                isVar.b(d9.i.P, String.valueOf(a2));
                v.this.a(isVar.toString(), true, (String) null, (String) null);
            } catch (Exception e2) {
                q9.d().a((Throwable) e2);
                IronLog.INTERNAL.error(e2.toString());
            }
        }

        @JavascriptInterface
        public void getInitSummery(String str) {
            String A = v.this.c;
            Logger.i(A, "getInitSummery(" + str + ")");
            is isVar = new is(str);
            isVar.a(d9.i.r0, v.this.S);
            v.this.a(isVar.toString(), true, (String) null, (String) null);
        }

        @JavascriptInterface
        public void getOrientation(String str) {
            th.a(hs.z, (Map<String, Object>) new oh().a(dc.y, str).a());
            String a2 = v.this.e(str);
            String jSONObject = SDKUtils.getOrientation(v.this.Z.getContext()).toString();
            if (!TextUtils.isEmpty(a2)) {
                v.this.i(v.this.a(a2, jSONObject, d9.g.X, d9.g.Y));
            }
        }

        @JavascriptInterface
        public void getUserData(String str) {
            String A = v.this.c;
            Logger.i(A, "getUserData(" + str + ")");
            is isVar = new is(str);
            if (!isVar.a("key")) {
                v.this.a(str, false, d9.c.F, (String) null);
                return;
            }
            String a2 = v.this.e(str);
            String d2 = isVar.d("key");
            v.this.i(v.this.e(a2, v.this.a(d2, pk.e().a(d2), (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, false)));
        }

        @JavascriptInterface
        public void iabTokenAPI(String str) {
            try {
                String A = v.this.c;
                Logger.i(A, "iabTokenAPI(" + str + ")");
                v.this.J.a(new is(str).toString(), (yk) new w());
            } catch (Exception e2) {
                q9.d().a((Throwable) e2);
                IronLog.INTERNAL.error(e2.toString());
                String A2 = v.this.c;
                Logger.i(A2, "iabTokenAPI failed with exception " + e2.getMessage());
            }
        }

        @JavascriptInterface
        public void initController(String str) {
            String A = v.this.c;
            Logger.i(A, "initController(" + str + ")");
            is isVar = new is(str);
            CountDownTimer countDownTimer = v.this.m;
            if (countDownTimer != null) {
                countDownTimer.cancel();
                v.this.m = null;
            }
            if (isVar.a(d9.h.q)) {
                String d2 = isVar.d(d9.h.q);
                if (d9.h.s.equalsIgnoreCase(d2)) {
                    boolean unused = v.this.i = true;
                    v.this.Q.c();
                } else if (d9.h.r.equalsIgnoreCase(d2)) {
                    v.this.Q.b();
                } else if (d9.h.t.equalsIgnoreCase(d2)) {
                    v.this.Q.b(C0810OooO0o.OooO0o("controller js failed to initialize : ", isVar.d("errMsg")));
                } else {
                    Logger.i(v.this.c, "No STAGE mentioned! should not get here!");
                }
            }
        }

        @JavascriptInterface
        public void omidAPI(String str) {
            v.this.c((Runnable) new n(str));
        }

        @JavascriptInterface
        public void onAdWindowsClosed(String str) {
            C5436HISPj7KHQ7.OooOO0("onAdWindowsClosed(", str, ")", v.this.c);
            v.this.D.a();
            v.this.D.f((String) null);
            p unused = v.this.j = null;
            is isVar = new is(str);
            String d2 = isVar.d(d9.h.m);
            String fetchDemandSourceId = SDKUtils.fetchDemandSourceId(isVar);
            mh.e d3 = v.this.g(d2);
            String u2 = v.this.d;
            Log.d(u2, "onAdClosed() with type " + d3);
            if (v.this.q(d2)) {
                v.this.a(d3, fetchDemandSourceId);
            }
        }

        @JavascriptInterface
        public void onCleanUpNonDisplayBannersSuccess(String str) {
            String A = v.this.c;
            Logger.i(A, "onCleanUpNonDisplayBannersSuccess() value=" + str);
        }

        @JavascriptInterface
        public void onGetApplicationInfoFail(String str) {
            C5436HISPj7KHQ7.OooOO0("onGetApplicationInfoFail(", str, ")", v.this.c);
            v.this.a(str, true, (String) null, (String) null);
        }

        @JavascriptInterface
        public void onGetApplicationInfoSuccess(String str) {
            C5436HISPj7KHQ7.OooOO0("onGetApplicationInfoSuccess(", str, ")", v.this.c);
            v.this.a(str, true, (String) null, (String) null);
        }

        @JavascriptInterface
        public void onGetCachedFilesMapFail(String str) {
            C5436HISPj7KHQ7.OooOO0("onGetCachedFilesMapFail(", str, ")", v.this.c);
            v.this.a(str, true, (String) null, (String) null);
        }

        @JavascriptInterface
        public void onGetCachedFilesMapSuccess(String str) {
            C5436HISPj7KHQ7.OooOO0("onGetCachedFilesMapSuccess(", str, ")", v.this.c);
            v.this.a(str, true, (String) null, (String) null);
        }

        @JavascriptInterface
        public void onGetDeviceStatusFail(String str) {
            C5436HISPj7KHQ7.OooOO0("onGetDeviceStatusFail(", str, ")", v.this.c);
            v.this.a(str, true, (String) null, (String) null);
        }

        @JavascriptInterface
        public void onGetDeviceStatusSuccess(String str) {
            C5436HISPj7KHQ7.OooOO0("onGetDeviceStatusSuccess(", str, ")", v.this.c);
            v.this.a(str, true, (String) null, (String) null);
        }

        @JavascriptInterface
        public void onInitBannerFail(String str) {
            String A = v.this.c;
            Logger.i(A, "onInitBannerFail(" + str + ")");
            is isVar = new is(str);
            String d2 = isVar.d("errMsg");
            String fetchDemandSourceId = SDKUtils.fetchDemandSourceId(isVar);
            if (TextUtils.isEmpty(fetchDemandSourceId)) {
                Logger.i(v.this.c, "onInitBannerFail failed with no demand source");
                return;
            }
            wa t2 = v.this.G;
            mh.e eVar = mh.e.Banner;
            va a2 = t2.a(eVar, fetchDemandSourceId);
            if (a2 != null) {
                a2.b(3);
            }
            if (v.this.q(eVar.toString())) {
                v.this.b((Runnable) new h(d2, fetchDemandSourceId));
            }
            v.this.a(str, true, (String) null, (String) null);
        }

        @JavascriptInterface
        public void onInitBannerSuccess(String str) {
            Logger.i(v.this.c, "onInitBannerSuccess()");
            String fetchDemandSourceId = SDKUtils.fetchDemandSourceId(new is(str));
            if (TextUtils.isEmpty(fetchDemandSourceId)) {
                Logger.i(v.this.c, "onInitBannerSuccess failed with no demand source");
            } else if (v.this.q(mh.e.Banner.toString())) {
                v.this.b((Runnable) new g(fetchDemandSourceId));
            }
        }

        @JavascriptInterface
        public void onInitInterstitialFail(String str) {
            String A = v.this.c;
            Logger.i(A, "onInitInterstitialFail(" + str + ")");
            is isVar = new is(str);
            String d2 = isVar.d("errMsg");
            String fetchDemandSourceId = SDKUtils.fetchDemandSourceId(isVar);
            if (TextUtils.isEmpty(fetchDemandSourceId)) {
                Logger.i(v.this.c, "onInitInterstitialSuccess failed with no demand source");
                return;
            }
            wa t2 = v.this.G;
            mh.e eVar = mh.e.Interstitial;
            va a2 = t2.a(eVar, fetchDemandSourceId);
            if (a2 != null) {
                a2.b(3);
            }
            if (v.this.q(eVar.toString())) {
                v.this.b((Runnable) new c(d2, fetchDemandSourceId));
            }
            v.this.a(str, true, (String) null, (String) null);
        }

        @JavascriptInterface
        public void onInitInterstitialSuccess(String str) {
            Logger.i(v.this.c, "onInitInterstitialSuccess()");
            String fetchDemandSourceId = SDKUtils.fetchDemandSourceId(new is(str));
            if (TextUtils.isEmpty(fetchDemandSourceId)) {
                Logger.i(v.this.c, "onInitInterstitialSuccess failed with no demand source");
            } else if (v.this.q(mh.e.Interstitial.toString())) {
                v.this.b((Runnable) new b(fetchDemandSourceId));
            }
        }

        @JavascriptInterface
        public void onInitRewardedVideoFail(String str) {
            String A = v.this.c;
            Logger.i(A, "onInitRewardedVideoFail(" + str + ")");
            is isVar = new is(str);
            String d2 = isVar.d("errMsg");
            String fetchDemandSourceId = SDKUtils.fetchDemandSourceId(isVar);
            wa t2 = v.this.G;
            mh.e eVar = mh.e.RewardedVideo;
            va a2 = t2.a(eVar, fetchDemandSourceId);
            if (a2 != null) {
                a2.b(3);
            }
            if (v.this.q(eVar.toString())) {
                v.this.b((Runnable) new C0148v(d2, fetchDemandSourceId));
            }
            v.this.a(str, true, (String) null, (String) null);
        }

        @JavascriptInterface
        public void onLoadBannerFail(String str) {
            Logger.i(v.this.c, "onLoadBannerFail()");
            is isVar = new is(str);
            String d2 = isVar.d("errMsg");
            String fetchDemandSourceId = SDKUtils.fetchDemandSourceId(isVar);
            v.this.a(str, true, (String) null, (String) null);
            if (!TextUtils.isEmpty(fetchDemandSourceId) && v.this.q(mh.e.Banner.toString())) {
                v.this.b((Runnable) new j(d2, fetchDemandSourceId));
            }
        }

        @JavascriptInterface
        public void onLoadBannerSuccess(String str) {
            Logger.i(v.this.c, "onLoadBannerSuccess()");
            is isVar = new is(str);
            String fetchDemandSourceId = SDKUtils.fetchDemandSourceId(isVar);
            String d2 = isVar.d("adViewId");
            v.this.a(str, true, (String) null, (String) null);
            di a2 = jh.a().a(d2);
            if (a2 == null) {
                v9 x = v.this.z;
                x.a(fetchDemandSourceId, "not found view for the current adViewId= " + d2);
            } else if (a2 instanceof dh) {
                dh dhVar = (dh) a2;
                if (v.this.q(mh.e.Banner.toString())) {
                    v.this.b((Runnable) new i(fetchDemandSourceId, dhVar));
                }
            }
        }

        @JavascriptInterface
        public void onLoadInterstitialFail(String str) {
            String A = v.this.c;
            Logger.i(A, "onLoadInterstitialFail(" + str + ")");
            is isVar = new is(str);
            String d2 = isVar.d("errMsg");
            String fetchDemandSourceId = SDKUtils.fetchDemandSourceId(isVar);
            v.this.a(str, true, (String) null, (String) null);
            if (!TextUtils.isEmpty(fetchDemandSourceId)) {
                a(fetchDemandSourceId, false);
                if (v.this.q(mh.e.Interstitial.toString())) {
                    v.this.b((Runnable) new f(d2, fetchDemandSourceId));
                }
            }
        }

        @JavascriptInterface
        public void onLoadInterstitialSuccess(String str) {
            String A = v.this.c;
            Logger.i(A, "onLoadInterstitialSuccess(" + str + ")");
            is isVar = new is(str);
            String fetchDemandSourceId = SDKUtils.fetchDemandSourceId(isVar);
            JSONObject a2 = isVar.a();
            a(fetchDemandSourceId, true);
            v.this.a(str, true, (String) null, (String) null);
            if (v.this.q(mh.e.Interstitial.toString())) {
                v.this.b((Runnable) new e(fetchDemandSourceId, a2));
            }
        }

        @JavascriptInterface
        public void onReceivedMessage(String str) {
            C5436HISPj7KHQ7.OooOO0("onReceivedMessage(", str, ")", v.this.c);
            pg.a.b(new l(str));
        }

        @JavascriptInterface
        public void onShowInterstitialFail(String str) {
            String A = v.this.c;
            Logger.i(A, "onShowInterstitialFail(" + str + ")");
            is isVar = new is(str);
            String d2 = isVar.d("errMsg");
            String fetchDemandSourceId = SDKUtils.fetchDemandSourceId(isVar);
            v.this.a(str, true, (String) null, (String) null);
            if (!TextUtils.isEmpty(fetchDemandSourceId)) {
                v.this.b((Runnable) new C1827HISPj7KHQ7((Object) this, v.this.q(mh.e.Interstitial.toString()), (Object) d2, (Object) fetchDemandSourceId, 10));
            }
        }

        @JavascriptInterface
        public void onShowInterstitialSuccess(String str) {
            C5436HISPj7KHQ7.OooOO0("onShowInterstitialSuccess(", str, ")", v.this.c);
            v.this.a(str, true, (String) null, (String) null);
            String fetchDemandSourceId = SDKUtils.fetchDemandSourceId(new is(str));
            if (TextUtils.isEmpty(fetchDemandSourceId)) {
                Logger.i(v.this.c, "onShowInterstitialSuccess called with no demand");
                return;
            }
            y2 p2 = v.this.D;
            mh.e eVar = mh.e.Interstitial;
            p2.a(eVar.ordinal());
            v.this.D.f(fetchDemandSourceId);
            v.this.b((Runnable) new C2815SJowARcXwM((Object) this, v.this.q(eVar.toString()), (Object) fetchDemandSourceId, 7));
        }

        @JavascriptInterface
        public void onShowRewardedVideoFail(String str) {
            String A = v.this.c;
            Logger.i(A, "onShowRewardedVideoFail(" + str + ")");
            is isVar = new is(str);
            String d2 = isVar.d("errMsg");
            String fetchDemandSourceId = SDKUtils.fetchDemandSourceId(isVar);
            if (v.this.q(mh.e.RewardedVideo.toString())) {
                v.this.b((Runnable) new a(d2, fetchDemandSourceId));
            }
            v.this.a(str, true, (String) null, (String) null);
        }

        @JavascriptInterface
        public void onShowRewardedVideoSuccess(String str) {
            C5436HISPj7KHQ7.OooOO0("onShowRewardedVideoSuccess(", str, ")", v.this.c);
            v.this.a(str, true, (String) null, (String) null);
        }

        @JavascriptInterface
        public void onVideoStatusChanged(String str) {
            String A = v.this.c;
            Log.d(A, "onVideoStatusChanged(" + str + ")");
            is isVar = new is(str);
            String d2 = isVar.d(d9.h.m);
            if (v.this.C != null && !TextUtils.isEmpty(d2)) {
                String d3 = isVar.d("status");
                if (d9.h.d0.equalsIgnoreCase(d3)) {
                    v.this.C.onVideoStarted();
                } else if (d9.h.e0.equalsIgnoreCase(d3)) {
                    v.this.C.onVideoPaused();
                } else if (d9.h.f0.equalsIgnoreCase(d3)) {
                    v.this.C.onVideoResumed();
                } else if (d9.h.g0.equalsIgnoreCase(d3)) {
                    v.this.C.onVideoEnded();
                } else if (d9.h.h0.equalsIgnoreCase(d3)) {
                    v.this.C.onVideoStopped();
                } else {
                    String A2 = v.this.c;
                    Logger.i(A2, "onVideoStatusChanged: unknown status: " + d3);
                }
            }
        }

        @JavascriptInterface
        public void openUrl(String str) {
            try {
                String A = v.this.c;
                Logger.i(A, "openUrl(" + str + ")");
                is isVar = new is(str);
                String d2 = isVar.d("url");
                p.c a2 = new p.a(isVar.d("method"), new wp(v.this.F, 805306368)).a(isVar.c(d9.h.L0) ? v.this.Z.getContext() : v.this.q(), new vp(d2, isVar.d("package_name")));
                if (a2 instanceof p.c.a) {
                    v.this.a(str, false, ((p.c.a) a2).b(), (String) null);
                } else {
                    v.this.a(str, true, (String) null, (String) null);
                }
            } catch (Exception e2) {
                v.this.a(str, false, e2.getLocalizedMessage(), (String) null);
            }
        }

        @JavascriptInterface
        public void pauseControllerWebview() {
            v.this.c((Runnable) new o());
        }

        @JavascriptInterface
        public void permissionsAPI(String str) {
            try {
                String A = v.this.c;
                Logger.i(A, "permissionsAPI(" + str + ")");
                v.this.I.a(new is(str).toString(), new w());
            } catch (Exception e2) {
                q9.d().a((Throwable) e2);
                IronLog.INTERNAL.error(e2.toString());
                String A2 = v.this.c;
                Logger.i(A2, "permissionsAPI failed with exception " + e2.getMessage());
            }
        }

        @JavascriptInterface
        public void postAdEventNotification(String str) {
            String str2 = str;
            try {
                String A = v.this.c;
                Logger.i(A, "postAdEventNotification(" + str2 + ")");
                is isVar = new is(str2);
                String d2 = isVar.d(d9.h.j0);
                if (TextUtils.isEmpty(d2)) {
                    v.this.a(str2, false, d9.c.w, (String) null);
                    return;
                }
                String d3 = isVar.d(d9.h.k0);
                String fetchDemandSourceId = SDKUtils.fetchDemandSourceId(isVar);
                String str3 = !TextUtils.isEmpty(fetchDemandSourceId) ? fetchDemandSourceId : d3;
                JSONObject jSONObject = (JSONObject) isVar.b(d9.h.l0);
                String d4 = isVar.d(d9.h.m);
                mh.e d5 = v.this.g(d4);
                if (v.this.q(d4)) {
                    String a2 = v.this.e(str2);
                    if (!TextUtils.isEmpty(a2)) {
                        v.this.i(v.this.a(a2, v.this.a(d9.h.m, d4, d9.h.j0, d2, "demandSourceName", d3, "demandSourceId", str3, (String) null, false), d9.g.c0, d9.g.d0));
                    }
                    v.this.b((Runnable) new m(d5, str3, d2, jSONObject));
                    return;
                }
                v.this.a(str2, false, d9.c.v, (String) null);
            } catch (Exception e2) {
                q9.d().a((Throwable) e2);
                IronLog.INTERNAL.error(e2.toString());
            }
        }

        @JavascriptInterface
        public void removeCloseEventHandler(String str) {
            C5436HISPj7KHQ7.OooOO0("removeCloseEventHandler(", str, ")", v.this.c);
            if (v.this.l != null) {
                v.this.l.cancel();
            }
            boolean unused = v.this.k = true;
        }

        @JavascriptInterface
        public void removeMessagingInterface(String str) {
            v.this.c((Runnable) new p());
        }

        @JavascriptInterface
        public void requestToDestroyBanner(String str) {
            String A = v.this.c;
            Logger.i(A, "onCleanUpNonDisplayBannersFail() value=" + str);
        }

        @JavascriptInterface
        public void resumeControllerWebview() {
            v.this.c((Runnable) new k());
        }

        @JavascriptInterface
        public void saveFile(String str) {
            try {
                String A = v.this.c;
                Logger.i(A, "saveFile(" + str + ")");
                is isVar = new is(str);
                String d2 = isVar.d("path");
                String d3 = isVar.d("file");
                if (TextUtils.isEmpty(d3)) {
                    v.this.a(str, false, d9.c.g, "1");
                    return;
                }
                vh vhVar = new vh(IronSourceStorageUtils.buildAbsolutePathToDirInCache(v.this.A, d2), SDKUtils.getFileName(d3));
                IronSourceStorageUtils.ensurePathSafety(vhVar, v.this.A);
                if (v.this.X.a(v.this.A) <= 0) {
                    v.this.a(str, false, f9.A, (String) null);
                } else if (vhVar.exists()) {
                    v.this.a(str, false, f9.z, (String) null);
                } else if (!z8.h(v.this.Z.getContext())) {
                    v.this.a(str, false, f9.C, (String) null);
                } else {
                    v.this.a(str, true, (String) null, (String) null);
                    v.this.h.a(vhVar, d3, isVar.a("connectionTimeout", 0), isVar.a("readTimeout", 0));
                }
            } catch (Exception e2) {
                q9.d().a((Throwable) e2);
                v.this.a(str, false, e2.getMessage(), (String) null);
                IronLog.INTERNAL.error(e2.toString());
            }
        }

        @JavascriptInterface
        public void setBackButtonState(String str) {
            String A = v.this.c;
            Logger.i(A, "setBackButtonState(" + str + ")");
            pk.e().c(new is(str).d("state"));
        }

        @JavascriptInterface
        public void setForceClose(String str) {
            String A = v.this.c;
            Logger.i(A, "setForceClose(" + str + ")");
            is isVar = new is(str);
            String d2 = isVar.d("width");
            String d3 = isVar.d("height");
            int unused = v.this.n = Integer.parseInt(d2);
            int unused2 = v.this.o = Integer.parseInt(d3);
            String unused3 = v.this.p = isVar.d(d9.h.L);
        }

        @JavascriptInterface
        public void setMixedContentAlwaysAllow(String str) {
            C5436HISPj7KHQ7.OooOO0("setMixedContentAlwaysAllow(", str, ")", v.this.c);
            v.this.c((Runnable) new q());
        }

        @JavascriptInterface
        public void setOrientation(String str) {
            try {
                String A = v.this.c;
                Logger.i(A, "setOrientation(" + str + ")");
                String d2 = new is(str).d(d9.h.n);
                v.this.n(d2);
                if (v.this.a0 != null) {
                    v.this.a0.onOrientationChanged(d2, v.this.X.L(v.this.Z.getContext()));
                }
            } catch (Exception e2) {
                q9.d().a((Throwable) e2);
                IronLog.INTERNAL.error(e2.toString());
            }
        }

        @JavascriptInterface
        public void setStoreSearchKeys(String str) {
            String A = v.this.c;
            Logger.i(A, "setStoreSearchKeys(" + str + ")");
            pk.e().e(str);
        }

        @JavascriptInterface
        public void setUserData(String str) {
            String str2 = str;
            String A = v.this.c;
            Logger.i(A, "setUserData(" + str2 + ")");
            is isVar = new is(str2);
            if (!isVar.a("key")) {
                v.this.a(str2, false, d9.c.F, (String) null);
            } else if (!isVar.a("value")) {
                v.this.a(str2, false, d9.c.G, (String) null);
            } else {
                String d2 = isVar.d("key");
                String d3 = isVar.d("value");
                pk.e().a(d2, d3);
                v.this.i(v.this.e(v.this.e(str2), v.this.a(d2, d3, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, false)));
            }
        }

        @JavascriptInterface
        public void setWebviewBackgroundColor(String str) {
            C5436HISPj7KHQ7.OooOO0("setWebviewBackgroundColor(", str, ")", v.this.c);
            v.this.p(str);
        }

        @JavascriptInterface
        public void stillAlive(String str) {
            C5436HISPj7KHQ7.OooOO0("stillAlive(", str, ")", v.this.c);
            v.this.f5187b.a();
        }

        private void a(String str, String str2) {
            if (!TextUtils.isEmpty(str)) {
                v.this.i(v.this.e(str, str2));
            }
        }

        private void b(JSONObject jSONObject) {
            try {
                FeaturesManager instance = FeaturesManager.getInstance();
                if (!instance.a().isEmpty()) {
                    jSONObject.put(d9.a.h, new JSONArray(instance.a()));
                }
            } catch (Exception e2) {
                q9.d().a((Throwable) e2);
                th.a(hs.p, (Map<String, Object>) new oh().a(dc.A, e2.getMessage()).a());
                Logger.d(v.this.c, "getControllerConfig Error while adding supported features data from FeaturesManager");
            }
        }

        private void c(JSONObject jSONObject) {
            b(jSONObject);
            a(jSONObject, SDKUtils.getTesterParameters());
            if (!v.this.W) {
                a(jSONObject);
            }
        }

        private void a(String str, boolean z) {
            va a2 = v.this.G.a(mh.e.Interstitial, str);
            if (a2 != null) {
                a2.a(z);
            }
        }

        private void a(JSONObject jSONObject) {
            try {
                jSONObject.put("controllerSourceData", v.this.B.f());
            } catch (Exception e2) {
                q9.d().a((Throwable) e2);
                Logger.d(v.this.c, "Unable to add controller source data into controllerConfig");
            }
        }

        private void a(JSONObject jSONObject, String str) {
            if (a(str)) {
                try {
                    JSONObject jSONObject2 = new JSONObject(str);
                    jSONObject.putOpt("testerABGroup", jSONObject2.get("testerABGroup"));
                    jSONObject.putOpt("testFriendlyName", jSONObject2.get("testFriendlyName"));
                } catch (JSONException e2) {
                    q9.d().a((Throwable) e2);
                    Logger.d(v.this.c, "getControllerConfig Error while parsing Tester AB Group parameters");
                }
            }
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void a(boolean z, String str) {
            if (z) {
                v.this.y.b(mh.e.Interstitial, str);
                v.this.y.b(str);
            }
            a(str, false);
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void a(boolean z, String str, String str2) {
            if (z) {
                if (str == null) {
                    str = "We're sorry, some error occurred. we will investigate it";
                }
                v.this.y.b(str2, str);
            }
            a(str2, false);
        }

        public boolean a(String str) {
            if (TextUtils.isEmpty(str) || str.contains(x4.f)) {
                return false;
            }
            try {
                JSONObject jSONObject = new JSONObject(str);
                return !jSONObject.getString("testerABGroup").isEmpty() && !jSONObject.getString("testFriendlyName").isEmpty();
            } catch (JSONException e2) {
                q9.d().a((Throwable) e2);
                IronLog.INTERNAL.error(e2.toString());
                return false;
            }
        }
    }

    public interface s {
        void a(String str, mh.e eVar, va vaVar);
    }

    public static class t {
        String a;

        /* renamed from: b  reason: collision with root package name */
        String f5215b;
    }

    public enum u {
        Display,
        Gone
    }

    /* renamed from: com.ironsource.sdk.controller.v$v  reason: collision with other inner class name */
    public class C0149v extends WebViewClient {
        private C0149v() {
        }

        public void onPageFinished(WebView webView, String str) {
            Logger.i("onPageFinished", str);
            if (str.contains("adUnit") || str.contains(C7804OooO0Oo.AD_INDEX_FILE_NAME)) {
                v.this.A();
            }
            super.onPageFinished(webView, str);
        }

        public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
            Logger.i("onPageStarted", str);
            super.onPageStarted(webView, str, bitmap);
        }

        public void onReceivedError(WebView webView, int i, String str, String str2) {
            Logger.i("onReceivedError", str2 + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + str);
            if (str2.contains(d9.f) && v.this.Q != null) {
                c I = v.this.Q;
                I.b("controller html - web-view receivedError on loading - " + str + " (errorCode: " + i + ")");
            }
            super.onReceivedError(webView, i, str, str2);
        }

        public boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
            String A = v.this.c;
            Log.e(A, "Chromium process crashed - detail.didCrash(): " + renderProcessGoneDetail.didCrash());
            String str = renderProcessGoneDetail.didCrash() ? "Render process was observed to crash" : "Render process was killed by the system";
            if (v.this.Q != null) {
                v.this.Q.c(str);
            }
            v.this.w();
            return true;
        }

        public WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
            boolean z;
            Logger.i("shouldInterceptRequest", str);
            try {
                z = new URL(str).getFile().contains(C7804OooO0Oo.AD_MRAID_JS_FILE_NAME);
            } catch (MalformedURLException e) {
                q9.d().a((Throwable) e);
                z = false;
            }
            if (z) {
                StringBuilder sb = new StringBuilder(C7449OooOo0.FILE_SCHEME);
                sb.append(v.this.A);
                String OooO0oO = C2371HISPj7KHQ7.OooO0oO(sb, File.separator, C7804OooO0Oo.AD_MRAID_JS_FILE_NAME);
                try {
                    new FileInputStream(new File(OooO0oO));
                    return new WebResourceResponse("text/javascript", C.UTF8_NAME, getClass().getResourceAsStream(OooO0oO));
                } catch (FileNotFoundException e2) {
                    q9.d().a((Throwable) e2);
                }
            }
            return super.shouldInterceptRequest(webView, str);
        }

        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            Logger.i("shouldOverrideUrlLoading", str);
            try {
                if (v.this.h(str)) {
                    v.this.z();
                    return true;
                }
            } catch (Exception e) {
                q9.d().a((Throwable) e);
                IronLog.INTERNAL.error(e.toString());
            }
            return super.shouldOverrideUrlLoading(webView, str);
        }

        public /* synthetic */ C0149v(v vVar, f fVar) {
            this();
        }
    }

    public v(Context context, wa waVar, g9 g9Var, c cVar, pg pgVar, int i2, gb gbVar, String str, l.a aVar, l.b bVar, String str2, String str3) throws Throwable {
        Context context2 = context;
        gb gbVar2 = gbVar;
        rk rkVar = new rk(context, (cl) new cl.a());
        this.Z = rkVar;
        Logger.i(this.c, "C'tor");
        this.Y = g9Var;
        this.Q = cVar;
        this.a = pgVar;
        this.G = waVar;
        a(context, (WebView) rkVar);
        this.A = str;
        this.D = new y2();
        this.S = new JSONObject();
        this.h = gbVar2;
        this.T = aVar;
        this.U = bVar;
        boolean optBoolean = SDKUtils.getNetworkConfiguration().optBoolean(d9.a.i, false);
        this.W = optBoolean;
        if (optBoolean) {
            this.V = new n9(new k9(SDKUtils.getControllerUrl(), this.A, SDKUtils.getNetworkConfiguration().optBoolean("useWebViewUserAgent", false), new gq(SDKUtils.getControllerUrl())), new eyd3OXAZgV(this, 13), gbVar2, new s9.a());
        } else {
            gbVar2.a(this);
            this.B = new d(SDKUtils.getNetworkConfiguration(), this.A, SDKUtils.getControllerUrl(), gbVar2);
        }
        o oVar = new o(this, (f) null);
        this.q = oVar;
        rkVar.setWebViewClient(new C0149v(this, (f) null));
        rkVar.setWebChromeClient(oVar);
        ux.a((WebView) rkVar);
        a((WebView) rkVar);
        rkVar.setDownloadListener(this);
        this.R = c(context);
        b(context);
        b(i2);
        this.f = str2;
        this.g = str3;
        this.f5187b = j9.a(FeaturesManager.getInstance().getFeatureFlagHealthCheck());
    }

    private x8 c(Context context) {
        return new f(SDKUtils.getControllerConfigAsJSONObject(), context);
    }

    /* access modifiers changed from: private */
    public String e(String str) {
        return new is(str).d(g0);
    }

    public void destroy() {
        this.Z.destroy();
        gb gbVar = this.h;
        if (gbVar != null) {
            gbVar.d();
        }
        x8 x8Var = this.R;
        if (x8Var != null) {
            x8Var.b();
        }
        CountDownTimer countDownTimer = this.m;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
    }

    public mh.c g() {
        return mh.c.Web;
    }

    public void onDownloadStart(String str, String str2, String str3, String str4, long j2) {
        String str5 = this.c;
        Logger.i(str5, str + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + str4);
    }

    public tx p() {
        if (this.P == null) {
            this.P = new g();
        }
        return this.P;
    }

    public Context q() {
        return this.Y.a();
    }

    public int r() {
        return c0;
    }

    public FrameLayout s() {
        return this.u;
    }

    public y2 u() {
        return this.D;
    }

    public u v() {
        return this.v;
    }

    private void G() {
    }

    /* access modifiers changed from: private */
    public String d(String str) {
        return new is(str).d(h0);
    }

    /* access modifiers changed from: private */
    public String e(String str, String str2) {
        return new m.a(str, str2).a();
    }

    /* access modifiers changed from: private */
    public mh.e g(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        mh.e eVar = mh.e.Interstitial;
        if (str.equalsIgnoreCase(eVar.toString())) {
            return eVar;
        }
        mh.e eVar2 = mh.e.RewardedVideo;
        if (str.equalsIgnoreCase(eVar2.toString())) {
            return eVar2;
        }
        mh.e eVar3 = mh.e.Banner;
        if (str.equalsIgnoreCase(eVar3.toString())) {
            return eVar3;
        }
        return null;
    }

    /* access modifiers changed from: private */
    public void i(String str) {
        if (!TextUtils.isEmpty(str)) {
            c((Runnable) new C6585OooO0o0(25, this, str));
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void j(String str) {
        this.Z.a(new m.b(str, r()).a());
    }

    /* access modifiers changed from: private */
    public void l(String str) {
        try {
            String str2 = this.c;
            Logger.i(str2, "load(): " + str);
            this.Z.loadUrl(str);
        } catch (Throwable th) {
            q9.d().a(th);
            String str3 = this.c;
            Logger.e(str3, "WebViewController::load: " + th);
        }
    }

    /* access modifiers changed from: private */
    public void o() {
        up upVar = this.a0;
        if (upVar != null) {
            upVar.onCloseRequested();
        }
    }

    public void A() {
        i(f(d9.g.A));
    }

    public void B() {
        try {
            this.Z.onPause();
        } catch (Throwable th) {
            q9.d().a(th);
            String str = this.c;
            Logger.i(str, "WebViewController: onPause() - " + th);
        }
    }

    public void C() {
        this.C = null;
    }

    public void D() {
        this.Z.a();
        this.a0 = null;
    }

    public void E() {
        this.Z.requestFocus();
    }

    public void F() {
        try {
            this.Z.onResume();
        } catch (Throwable th) {
            q9.d().a(th);
            String str = this.c;
            Logger.i(str, "WebViewController: onResume() - " + th);
        }
    }

    public void k(String str) {
        i(e(d9.g.w, a("action", str, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, false)));
    }

    public void m(String str) {
        try {
            String d2 = a9.d(this.Z.getContext());
            String str2 = this.c;
            Logger.i(str2, "device status changed, connection type " + str);
            rh.a(str);
            rh.b(d2);
            i(e(d9.g.x, a(d9.i.t, str, d9.i.u, d2, (String) null, (String) null, (String) null, (String) null, (String) null, false)));
        } catch (Exception e2) {
            q9.d().a((Throwable) e2);
            IronLog ironLog = IronLog.INTERNAL;
            ironLog.error("Exception: " + Log.getStackTraceString(e2));
        }
    }

    public String t() {
        return this.w;
    }

    public void w() {
        if (this.j != null) {
            o();
            mh.e b2 = this.j.b();
            String a2 = this.j.a();
            if (q(b2.toString())) {
                a(b2, a2);
            }
        }
    }

    public void x() {
        this.q.onHideCustomView();
    }

    public boolean y() {
        return this.r != null;
    }

    public void z() {
        i(f(d9.g.Z));
    }

    /* access modifiers changed from: private */
    public Object c(vh vhVar) {
        this.h.a(this);
        if (vhVar == null || !vhVar.exists()) {
            a(new vh(d9.f), new nh(1, "Unable to download Html file"));
            return null;
        }
        a(vhVar);
        return null;
    }

    private String d(JSONObject jSONObject) {
        za b2 = za.b(this.Z.getContext());
        StringBuilder sb = new StringBuilder();
        String sDKVersion = SDKUtils.getSDKVersion();
        if (!TextUtils.isEmpty(sDKVersion)) {
            C0810OooO0o.OooOOoo(sb, "SDKVersion=", sDKVersion, d9.i.c);
        }
        String e2 = b2.e();
        if (!TextUtils.isEmpty(e2)) {
            sb.append("deviceOs=");
            sb.append(e2);
        }
        Uri parse = Uri.parse(SDKUtils.getControllerUrl());
        if (parse != null) {
            String str = parse.getScheme() + ":";
            String host = parse.getHost();
            int port = parse.getPort();
            if (port != -1) {
                host = OooOOO0.OyIbF7L6XB(host, ":", port);
            }
            C0810OooO0o.OooOo00(sb, "&protocol=", str, "&domain=", host);
            if (jSONObject.keys().hasNext()) {
                try {
                    String jSONObject2 = new JSONObject(jSONObject, new String[]{d9.i.Z, d9.i.g}).toString();
                    if (!TextUtils.isEmpty(jSONObject2)) {
                        sb.append(d9.i.c);
                        sb.append("controllerConfig");
                        sb.append(d9.i.f4696b);
                        sb.append(jSONObject2);
                    }
                } catch (JSONException e3) {
                    q9.d().a((Throwable) e3);
                    IronLog.INTERNAL.error(e3.toString());
                }
            }
            sb.append("&debug=");
            sb.append(r());
        }
        return sb.toString();
    }

    private String f(String str) {
        return new m.a(str).a();
    }

    private void o(String str) {
        WebSettings settings;
        int i2;
        if (str.equalsIgnoreCase("0")) {
            settings = this.Z.getSettings();
            i2 = 2;
        } else {
            settings = this.Z.getSettings();
            i2 = -1;
        }
        settings.setCacheMode(i2);
    }

    /* access modifiers changed from: private */
    public void p(String str) {
        View view;
        is isVar = new is(str);
        String d2 = isVar.d("color");
        String d3 = isVar.d("adViewId");
        int parseColor = !d9.h.T.equalsIgnoreCase(d2) ? Color.parseColor(d2) : 0;
        if (d3 != null) {
            view = jh.a().a(d3).getPresentingView();
            if (view == null) {
                return;
            }
        } else {
            view = this.Z;
        }
        view.setBackgroundColor(parseColor);
    }

    /* access modifiers changed from: private */
    public boolean q(String str) {
        boolean z2 = false;
        if (TextUtils.isEmpty(str)) {
            Logger.d(this.c, "Trying to trigger a listener - no product was found");
            return false;
        }
        if (!str.equalsIgnoreCase(mh.e.Interstitial.toString()) ? !(!str.equalsIgnoreCase(mh.e.RewardedVideo.toString()) ? !str.equalsIgnoreCase(mh.e.Banner.toString()) || this.z == null : this.x == null) : this.y != null) {
            z2 = true;
        }
        if (!z2) {
            Logger.d(this.c, "Trying to trigger a listener - no listener was found for product ".concat(str));
        }
        return z2;
    }

    public r b(s sVar) {
        return new r(sVar);
    }

    public void e() {
        a(this.D);
    }

    public boolean h(String str) {
        try {
            if (!new mt(str, pk.e().d(), FeaturesManager.getInstance().getFeatureFlagClickCheck().c()).a()) {
                return false;
            }
            pw.a(q(), str);
            return true;
        } catch (Exception e2) {
            q9.d().a((Throwable) e2);
            IronLog.INTERNAL.error(e2.toString());
            return false;
        }
    }

    public void n(String str) {
        this.w = str;
    }

    private String c(String str, String str2, String str3) {
        return new m.a(str, (String) null, str2, str3).a();
    }

    /* access modifiers changed from: private */
    public void e(Context context) {
        try {
            x8 x8Var = this.R;
            if (x8Var != null) {
                x8Var.b(context);
            }
        } catch (Throwable th) {
            q9.d().a(th);
            IronLog.INTERNAL.error(th.toString());
        }
    }

    public void f() {
        i(f(d9.g.u));
    }

    /* access modifiers changed from: private */
    public void f(Context context) {
        try {
            x8 x8Var = this.R;
            if (x8Var != null) {
                x8Var.c(context);
            }
        } catch (Throwable th) {
            q9.d().a(th);
            IronLog.INTERNAL.error(th.toString());
        }
    }

    public g a(s sVar) {
        return new g(new b(new r()), sVar);
    }

    public void g(String str, String str2) {
        i(e(d9.g.W, a(d9.h.p, str2, d9.h.m, str, (String) null, (String) null, (String) null, (String) null, (String) null, false)));
    }

    private String b(String str) {
        String str2 = this.A + File.separator;
        return str.contains(str2) ? str.substring(str2.length()) : str;
    }

    /* access modifiers changed from: private */
    public Object[] f(String str, String str2) {
        boolean z2;
        JSONObject jSONObject = new JSONObject();
        boolean z3 = true;
        Map<String, String> map = null;
        if (!TextUtils.isEmpty(str)) {
            va a2 = this.G.a(g(str), str2);
            if (a2 != null) {
                map = a2.g();
                map.put("demandSourceName", a2.f());
                map.put("demandSourceId", a2.h());
            }
            try {
                jSONObject.put(d9.h.m, str);
            } catch (JSONException e2) {
                q9.d().a((Throwable) e2);
                IronLog.INTERNAL.error(e2.toString());
            }
            z2 = false;
            try {
                Map<String, String> initSDKParams = SDKUtils.getInitSDKParams();
                if (initSDKParams != null) {
                    jSONObject = SDKUtils.mergeJSONObjects(jSONObject, new JSONObject(initSDKParams));
                }
            } catch (Exception e3) {
                q9.d().a((Throwable) e3);
                IronLog.INTERNAL.error(e3.toString());
            }
        } else {
            z2 = true;
        }
        if (!TextUtils.isEmpty(this.g)) {
            try {
                jSONObject.put(SDKUtils.encodeString(d9.i.f), SDKUtils.encodeString(this.g));
            } catch (JSONException e4) {
                q9.d().a((Throwable) e4);
                IronLog.INTERNAL.error(e4.toString());
            }
        }
        if (!TextUtils.isEmpty(this.f)) {
            try {
                jSONObject.put(SDKUtils.encodeString(d9.i.g), SDKUtils.encodeString(this.f));
            } catch (JSONException e5) {
                q9.d().a((Throwable) e5);
                IronLog.INTERNAL.error(e5.toString());
            }
            z3 = z2;
        }
        if (map != null && !map.isEmpty()) {
            for (Map.Entry next : map.entrySet()) {
                if (((String) next.getKey()).equalsIgnoreCase("sdkWebViewCache")) {
                    o((String) next.getValue());
                }
                try {
                    jSONObject.put(SDKUtils.encodeString((String) next.getKey()), SDKUtils.encodeString((String) next.getValue()));
                } catch (JSONException e6) {
                    q9.d().a((Throwable) e6);
                    IronLog.INTERNAL.error(e6.toString());
                }
            }
        }
        return new Object[]{jSONObject.toString(), Boolean.valueOf(z3)};
    }

    public void c(Runnable runnable) {
        pg pgVar = this.a;
        if (pgVar != null) {
            pgVar.d(runnable);
        }
    }

    public void e(JSONObject jSONObject) {
        String str = this.c;
        Logger.i(str, "device connection info changed: " + jSONObject.toString());
        i(e(d9.g.y, a(d9.i.h0, jSONObject.toString(), (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, false)));
    }

    private t a(mh.e eVar, va vaVar) {
        t tVar = new t();
        if (eVar == mh.e.RewardedVideo || eVar == mh.e.Interstitial || eVar == mh.e.Banner) {
            HashMap hashMap = new HashMap();
            hashMap.put(d9.i.g, this.f);
            if (!TextUtils.isEmpty(this.g)) {
                hashMap.put(d9.i.f, this.g);
            }
            if (vaVar != null) {
                if (vaVar.g() != null) {
                    hashMap.putAll(vaVar.g());
                    hashMap.put(d9.h.y0, String.valueOf(l0.a.c(vaVar.h())));
                }
                hashMap.put("demandSourceName", vaVar.f());
                hashMap.put("demandSourceId", vaVar.h());
            }
            String flatMapToJsonAsString = SDKUtils.flatMapToJsonAsString(hashMap);
            d9.g a2 = d9.g.a(eVar);
            String a3 = a(a2.a, flatMapToJsonAsString, a2.f4694b, a2.c);
            tVar.a = a2.a;
            tVar.f5215b = a3;
        }
        return tVar;
    }

    private String b(String str, String str2) {
        return a(str, str2, "errMsg");
    }

    public void c(String str) {
        if (str.equals(d9.h.i)) {
            o();
        }
        i(e(d9.g.z, a("action", str, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, false)));
    }

    /* access modifiers changed from: private */
    public u9 a(mh.e eVar) {
        if (eVar == mh.e.Interstitial) {
            return this.y;
        }
        if (eVar == mh.e.RewardedVideo) {
            return this.x;
        }
        if (eVar == mh.e.Banner) {
            return this.z;
        }
        return null;
    }

    public void b(int i2) {
        c0 = i2;
    }

    public void c(String str, String str2) {
        try {
            i(e(d9.g.p, a("file", str, "path", b(str2), (String) null, (String) null, (String) null, (String) null, (String) null, false)));
        } catch (Exception e2) {
            q9.d().a((Throwable) e2);
            b(str, str2, e2.getMessage());
        }
    }

    private void c(JSONObject jSONObject) throws JSONException {
        jSONObject.put(SDKUtils.encodeString("gpi"), fq.d(this.Z.getContext()));
    }

    public void b(Context context) {
        a((Runnable) new c(context));
    }

    private String a(mh.e eVar, JSONObject jSONObject) {
        HashMap hashMap = new HashMap();
        hashMap.put("sessionDepth", Integer.toString(jSONObject.optInt("sessionDepth")));
        String optString = jSONObject.optString("demandSourceName");
        String fetchDemandSourceId = SDKUtils.fetchDemandSourceId(jSONObject);
        va a2 = this.G.a(eVar, fetchDemandSourceId);
        if (a2 != null) {
            if (a2.g() != null) {
                hashMap.putAll(a2.g());
            }
            if (!TextUtils.isEmpty(optString)) {
                hashMap.put("demandSourceName", optString);
            }
            if (!TextUtils.isEmpty(fetchDemandSourceId)) {
                hashMap.put("demandSourceId", fetchDemandSourceId);
            }
        }
        String flatMapToJsonAsString = SDKUtils.flatMapToJsonAsString(hashMap);
        d9.g b2 = d9.g.b(eVar);
        return a(b2.a, flatMapToJsonAsString, b2.f4694b, b2.c);
    }

    public void b(va vaVar) {
        Map<String, String> b2 = vaVar.b();
        if (b2 != null) {
            i(e(d9.g.T, SDKUtils.flatMapToJsonAsString(b2)));
        }
        this.G.b(mh.e.Interstitial, vaVar.h());
    }

    public void b(va vaVar, Map<String, String> map, w9 w9Var) {
        a(vaVar, map);
    }

    public void b(Runnable runnable) {
        pg pgVar = this.a;
        if (pgVar != null) {
            pgVar.c(runnable);
        }
    }

    private String a(String str, String str2) {
        return a(str, str2, d9.h.g);
    }

    public void b(String str, String str2, String str3) {
        try {
            i(e(d9.g.q, a("file", str, "path", b(str2), "errMsg", str3, (String) null, (String) null, (String) null, false)));
        } catch (Exception e2) {
            q9.d().a((Throwable) e2);
        }
    }

    private String a(String str, String str2, String str3) {
        if (TextUtils.isEmpty(str2)) {
            return str;
        }
        try {
            return new JSONObject(str).put(str3, str2).toString();
        } catch (JSONException e2) {
            q9.d().a((Throwable) e2);
            return str;
        }
    }

    public void b(JSONObject jSONObject) {
        i(e(d9.g.e0, jSONObject != null ? jSONObject.toString() : null));
    }

    /* access modifiers changed from: private */
    public String a(String str, String str2, String str3, String str4) {
        return new m.a(str, str2, str3, str4).a();
    }

    /* access modifiers changed from: private */
    public String a(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, boolean z2) {
        JSONObject jSONObject = new JSONObject();
        try {
            if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
                jSONObject.put(str, SDKUtils.encodeString(str2));
            }
            if (!TextUtils.isEmpty(str3) && !TextUtils.isEmpty(str4)) {
                jSONObject.put(str3, SDKUtils.encodeString(str4));
            }
            if (!TextUtils.isEmpty(str5) && !TextUtils.isEmpty(str6)) {
                jSONObject.put(str5, SDKUtils.encodeString(str6));
            }
            if (!TextUtils.isEmpty(str7) && !TextUtils.isEmpty(str8)) {
                jSONObject.put(str7, SDKUtils.encodeString(str8));
            }
            if (!TextUtils.isEmpty(str9)) {
                jSONObject.put(str9, z2);
            }
        } catch (JSONException e2) {
            q9.d().a((Throwable) e2);
            IronLog.INTERNAL.error(e2.toString());
        }
        return jSONObject.toString();
    }

    public void a() {
        if (this.W) {
            this.V.a();
            return;
        }
        this.B.a(new oh());
        if (this.B.k()) {
            a(1);
        }
    }

    public void a(int i2) {
        if (this.W || this.B.m()) {
            JSONObject controllerConfigAsJSONObject = SDKUtils.getControllerConfigAsJSONObject();
            String d2 = d(controllerConfigAsJSONObject);
            Map<String, String> initSDKParams = SDKUtils.getInitSDKParams();
            if (initSDKParams != null && initSDKParams.containsKey("sessionid")) {
                d2 = String.format("%s&sessionid=%s", new Object[]{d2, initSDKParams.get("sessionid")});
            }
            this.a.d(new h(controllerConfigAsJSONObject, this.Z, C0810OooO0o.OooO0oo((this.W ? this.V.b() : this.B.g()).toURI().toString(), "?", d2)));
            this.m = new i(50000, 1000, i2).start();
            return;
        }
        Logger.i(this.c, "load(): Mobile Controller HTML Does not exist");
    }

    public void d() {
        i(f(d9.g.t));
    }

    public void d(String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            str2 = d9.c.z;
        }
        i(e(d9.g.a0, a("errMsg", str, "url", str2, (String) null, (String) null, (String) null, (String) null, (String) null, false)));
    }

    /* access modifiers changed from: private */
    public Object[] d(Context context) {
        za b2 = za.b(context);
        JSONObject jSONObject = new JSONObject();
        boolean z2 = false;
        try {
            jSONObject.put(d9.i.z, "none");
            jSONObject.put(d9.i.A, SDKUtils.translateDeviceOrientation(this.X.H(context)));
            String d2 = b2.d();
            if (d2 != null) {
                jSONObject.put(SDKUtils.encodeString(d9.i.k), SDKUtils.encodeString(d2));
            }
            String c2 = b2.c();
            if (c2 != null) {
                jSONObject.put(SDKUtils.encodeString(d9.i.l), SDKUtils.encodeString(c2));
            } else {
                z2 = true;
            }
            SDKUtils.loadGoogleAdvertiserInfo(context);
            String advertiserId = SDKUtils.getAdvertiserId();
            if (!TextUtils.isEmpty(advertiserId)) {
                Logger.i(this.c, "add AID");
                jSONObject.put("deviceIds[AID]", SDKUtils.encodeString(advertiserId));
            }
            String limitAdTracking = SDKUtils.getLimitAdTracking();
            if (!TextUtils.isEmpty(limitAdTracking)) {
                Logger.i(this.c, "add LAT");
                jSONObject.put(d9.i.M, Boolean.parseBoolean(limitAdTracking));
            }
            String e2 = b2.e();
            if (e2 != null) {
                jSONObject.put(SDKUtils.encodeString(d9.i.m), SDKUtils.encodeString(e2));
            } else {
                z2 = true;
            }
            String f2 = b2.f();
            if (f2 != null) {
                jSONObject.put(SDKUtils.encodeString(d9.i.n), f2.replaceAll("[^0-9/.]", ""));
            } else {
                z2 = true;
            }
            String f3 = b2.f();
            if (f3 != null) {
                jSONObject.put(SDKUtils.encodeString(d9.i.o), SDKUtils.encodeString(f3));
            }
            String valueOf = String.valueOf(b2.a());
            if (valueOf != null) {
                jSONObject.put(SDKUtils.encodeString(d9.i.p), valueOf);
            } else {
                z2 = true;
            }
            jSONObject.put(ne.h0, String.valueOf(i1.a()));
            String sDKVersion = SDKUtils.getSDKVersion();
            if (sDKVersion != null) {
                jSONObject.put(SDKUtils.encodeString(d9.i.q), SDKUtils.encodeString(sDKVersion));
            }
            if (b2.b() != null && b2.b().length() > 0) {
                jSONObject.put(SDKUtils.encodeString(d9.i.r), SDKUtils.encodeString(b2.b()));
            }
            String b3 = a9.b(context);
            if (!b3.equals("none")) {
                jSONObject.put(SDKUtils.encodeString(d9.i.t), SDKUtils.encodeString(b3));
            } else {
                z2 = true;
            }
            String d3 = a9.d(context);
            if (d3 != null) {
                jSONObject.put(SDKUtils.encodeString(d9.i.u), SDKUtils.encodeString(d3));
            } else {
                z2 = true;
            }
            jSONObject.put(SDKUtils.encodeString(d9.i.v), a9.e(context));
            jSONObject.put("uxt", IronSourceStorageUtils.isUxt());
            String language = context.getResources().getConfiguration().locale.getLanguage();
            if (!TextUtils.isEmpty(language)) {
                jSONObject.put(SDKUtils.encodeString(d9.i.x), SDKUtils.encodeString(language.toUpperCase(Locale.getDefault())));
            }
            jSONObject.put(d9.i.y, SDKUtils.encodeString(String.valueOf(this.X.a(this.A))));
            String valueOf2 = String.valueOf(this.X.s());
            if (!TextUtils.isEmpty(valueOf2)) {
                jSONObject.put(SDKUtils.encodeString(d9.i.G) + d9.i.d + SDKUtils.encodeString("width") + d9.i.e, SDKUtils.encodeString(valueOf2));
            } else {
                z2 = true;
            }
            jSONObject.put(SDKUtils.encodeString(d9.i.G) + d9.i.d + SDKUtils.encodeString("height") + d9.i.e, SDKUtils.encodeString(String.valueOf(this.X.a())));
            String g2 = b4.g(this.Z.getContext());
            if (!TextUtils.isEmpty(g2)) {
                jSONObject.put(SDKUtils.encodeString("bundleId"), SDKUtils.encodeString(g2));
            }
            String valueOf3 = String.valueOf(this.X.h());
            if (!TextUtils.isEmpty(valueOf3)) {
                jSONObject.put(SDKUtils.encodeString(d9.i.K), SDKUtils.encodeString(valueOf3));
            }
            String valueOf4 = String.valueOf(this.X.f());
            if (!TextUtils.isEmpty(valueOf4)) {
                jSONObject.put(SDKUtils.encodeString(d9.i.O), SDKUtils.encodeString(valueOf4));
            }
            jSONObject.put(SDKUtils.encodeString(d9.i.P), (double) za.b(context).a(context));
            jSONObject.put(SDKUtils.encodeString(d9.i.Y), this.X.y(context));
            jSONObject.put(SDKUtils.encodeString("mcc"), z8.b(context));
            jSONObject.put(SDKUtils.encodeString("mnc"), z8.c(context));
            jSONObject.put(SDKUtils.encodeString(d9.i.S), z8.f(context));
            jSONObject.put(SDKUtils.encodeString(d9.i.R), SDKUtils.encodeString(z8.g(context)));
            jSONObject.put(SDKUtils.encodeString(d9.i.V), b4.f(context));
            jSONObject.put(SDKUtils.encodeString(d9.i.X), b4.d(context));
            jSONObject.put(SDKUtils.encodeString("appVersion"), SDKUtils.encodeString(b4.b(context)));
            String e3 = b4.e(context);
            if (!TextUtils.isEmpty(e3)) {
                jSONObject.put(SDKUtils.encodeString(d9.i.c0), SDKUtils.encodeString(e3));
            }
            c(jSONObject);
            jSONObject.put(SDKUtils.encodeString(d9.i.p0), this.X.C(context));
        } catch (JSONException e4) {
            q9.d().a((Throwable) e4);
            IronLog.INTERNAL.error(e4.toString());
        }
        return new Object[]{jSONObject.toString(), Boolean.valueOf(z2)};
    }

    public void a(Activity activity) {
        this.Y.a(activity);
    }

    public void a(Context context) {
        a((Runnable) new d(context));
    }

    private void a(Context context, WebView webView) {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        this.u = new FrameLayout(context);
        this.s = new FrameLayout(context);
        this.s.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        this.s.setVisibility(8);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        frameLayout.addView(webView);
        this.u.addView(this.s, layoutParams);
        this.u.addView(frameLayout);
    }

    private void a(WebSettings webSettings) {
        webSettings.setMediaPlaybackRequiresUserGesture(false);
    }

    private void a(WebView webView) {
        s sVar = new s(s.a());
        webView.addJavascriptInterface(a(sVar), d9.d);
        webView.addJavascriptInterface(b(sVar), d9.e);
    }

    public void a(aa aaVar) {
        this.O = aaVar;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a(bf bfVar) {
        bfVar.a(new C6632Wja3o2vx62(this));
    }

    public void a(mh.e eVar, String str) {
        b((Runnable) new e(eVar, str));
    }

    public void a(q3 q3Var) {
        this.N = q3Var;
    }

    public void a(a aVar) {
        this.L = aVar;
        aVar.a(p());
    }

    public void a(f.c cVar, l.a aVar) {
        i(a(cVar.e(), cVar.h(), d9.g.U, d9.g.U));
    }

    public void a(i iVar) {
        this.K = iVar;
    }

    public void a(j jVar) {
        this.M = jVar;
    }

    public void a(o oVar) {
        this.H = oVar;
    }

    public void a(q qVar) {
        this.I = qVar;
    }

    public void a(u uVar) {
        this.J = uVar;
    }

    public void a(u uVar) {
        this.v = uVar;
    }

    public void a(up upVar) {
        this.a0 = upVar;
        this.Z.a(upVar);
    }

    public void a(va vaVar) {
        Map<String, String> b2 = vaVar.b();
        if (b2 != null) {
            i(a(d9.g.S, SDKUtils.flatMapToJsonAsString(b2), d9.g.P, d9.g.Q));
        }
        this.G.b(mh.e.Banner, vaVar.h());
    }

    private void a(va vaVar, Map<String, String> map) {
        Map<String, String> mergeHashMaps = SDKUtils.mergeHashMaps(new Map[]{map, vaVar.b()});
        if (map.containsKey("adm")) {
            this.f5187b.a((j9.d) new C6632Wja3o2vx62(this));
        }
        this.D.d(vaVar.h(), true);
        i(a(d9.g.E, SDKUtils.flatMapToJsonAsString(mergeHashMaps), d9.g.F, d9.g.G));
    }

    public void a(va vaVar, Map<String, String> map, v9 v9Var) {
        Map<String, String> mergeHashMaps = SDKUtils.mergeHashMaps(new Map[]{map, vaVar.b()});
        if (map != null) {
            i(a(d9.g.N, SDKUtils.flatMapToJsonAsString(mergeHashMaps), d9.g.O, d9.g.R));
        }
    }

    public void a(va vaVar, Map<String, String> map, w9 w9Var) {
        i(a(mh.e.Interstitial, new JSONObject(SDKUtils.mergeHashMaps(new Map[]{map, vaVar.b()}))));
    }

    public void a(vh vhVar) {
        if (this.W && this.V.a(vhVar)) {
            a(1);
        } else if (vhVar.getName().contains(d9.f)) {
            this.B.a((Runnable) new n());
        } else {
            c(vhVar.getName(), vhVar.getParent());
        }
    }

    public void a(vh vhVar, nh nhVar) {
        if (this.W && this.V.a(vhVar)) {
            c cVar = this.Q;
            cVar.b("controller html - failed to download - " + nhVar.b());
        } else if (vhVar.getName().contains(d9.f)) {
            this.B.a(new a(), new b(nhVar));
        } else {
            b(vhVar.getName(), vhVar.getParent(), nhVar.b());
        }
    }

    public void a(ww wwVar) {
        this.C = wwVar;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0049, code lost:
        if (android.text.TextUtils.isEmpty(r0) == false) goto L_0x004b;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void a(com.ironsource.y2 r11) {
        /*
            r10 = this;
            java.lang.String r0 = "restoreState(state:"
            java.lang.Object r1 = r10.E
            monitor-enter(r1)
            boolean r2 = r11.j()     // Catch:{ all -> 0x004f }
            if (r2 == 0) goto L_0x0148
            boolean r2 = r10.i     // Catch:{ all -> 0x004f }
            if (r2 == 0) goto L_0x0148
            java.lang.String r2 = r10.c     // Catch:{ all -> 0x004f }
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ all -> 0x004f }
            r3.<init>(r0)     // Catch:{ all -> 0x004f }
            r3.append(r11)     // Catch:{ all -> 0x004f }
            java.lang.String r0 = ")"
            r3.append(r0)     // Catch:{ all -> 0x004f }
            java.lang.String r0 = r3.toString()     // Catch:{ all -> 0x004f }
            android.util.Log.d(r2, r0)     // Catch:{ all -> 0x004f }
            int r0 = r11.c()     // Catch:{ all -> 0x004f }
            r2 = -1
            if (r0 == r2) goto L_0x007a
            com.ironsource.mh$e r3 = com.ironsource.mh.e.RewardedVideo     // Catch:{ all -> 0x004f }
            int r4 = r3.ordinal()     // Catch:{ all -> 0x004f }
            if (r0 != r4) goto L_0x0052
            java.lang.String r0 = r10.c     // Catch:{ all -> 0x004f }
            java.lang.String r4 = "onRVAdClosed()"
            android.util.Log.d(r0, r4)     // Catch:{ all -> 0x004f }
            java.lang.String r0 = r11.b()     // Catch:{ all -> 0x004f }
            com.ironsource.u9 r4 = r10.a((com.ironsource.mh.e) r3)     // Catch:{ all -> 0x004f }
            if (r4 == 0) goto L_0x0072
            boolean r5 = android.text.TextUtils.isEmpty(r0)     // Catch:{ all -> 0x004f }
            if (r5 != 0) goto L_0x0072
        L_0x004b:
            r4.a(r3, r0)     // Catch:{ all -> 0x004f }
            goto L_0x0072
        L_0x004f:
            r11 = move-exception
            goto L_0x014c
        L_0x0052:
            com.ironsource.mh$e r3 = com.ironsource.mh.e.Interstitial     // Catch:{ all -> 0x004f }
            int r4 = r3.ordinal()     // Catch:{ all -> 0x004f }
            if (r0 != r4) goto L_0x0072
            java.lang.String r0 = r10.c     // Catch:{ all -> 0x004f }
            java.lang.String r4 = "onInterstitialAdClosed()"
            android.util.Log.d(r0, r4)     // Catch:{ all -> 0x004f }
            java.lang.String r0 = r11.b()     // Catch:{ all -> 0x004f }
            com.ironsource.u9 r4 = r10.a((com.ironsource.mh.e) r3)     // Catch:{ all -> 0x004f }
            if (r4 == 0) goto L_0x0072
            boolean r5 = android.text.TextUtils.isEmpty(r0)     // Catch:{ all -> 0x004f }
            if (r5 != 0) goto L_0x0072
            goto L_0x004b
        L_0x0072:
            r11.a((int) r2)     // Catch:{ all -> 0x004f }
            r0 = 0
            r11.f(r0)     // Catch:{ all -> 0x004f }
            goto L_0x0081
        L_0x007a:
            java.lang.String r0 = r10.c     // Catch:{ all -> 0x004f }
            java.lang.String r2 = "No ad was opened"
            android.util.Log.d(r0, r2)     // Catch:{ all -> 0x004f }
        L_0x0081:
            java.lang.String r0 = r11.d()     // Catch:{ all -> 0x004f }
            java.lang.String r2 = r11.f()     // Catch:{ all -> 0x004f }
            com.ironsource.wa r3 = r10.G     // Catch:{ all -> 0x004f }
            com.ironsource.mh$e r4 = com.ironsource.mh.e.Interstitial     // Catch:{ all -> 0x004f }
            java.util.Collection r3 = r3.a(r4)     // Catch:{ all -> 0x004f }
            java.util.Iterator r3 = r3.iterator()     // Catch:{ all -> 0x004f }
        L_0x0095:
            boolean r4 = r3.hasNext()     // Catch:{ all -> 0x004f }
            r5 = 2
            if (r4 == 0) goto L_0x00dd
            java.lang.Object r4 = r3.next()     // Catch:{ all -> 0x004f }
            com.ironsource.va r4 = (com.ironsource.va) r4     // Catch:{ all -> 0x004f }
            int r6 = r4.e()     // Catch:{ all -> 0x004f }
            if (r6 != r5) goto L_0x0095
            java.lang.String r5 = r10.c     // Catch:{ all -> 0x004f }
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch:{ all -> 0x004f }
            r6.<init>()     // Catch:{ all -> 0x004f }
            java.lang.String r7 = "initInterstitial(appKey:"
            r6.append(r7)     // Catch:{ all -> 0x004f }
            r6.append(r0)     // Catch:{ all -> 0x004f }
            java.lang.String r7 = ", userId:"
            r6.append(r7)     // Catch:{ all -> 0x004f }
            r6.append(r2)     // Catch:{ all -> 0x004f }
            java.lang.String r7 = ", demandSource:"
            r6.append(r7)     // Catch:{ all -> 0x004f }
            java.lang.String r7 = r4.f()     // Catch:{ all -> 0x004f }
            r6.append(r7)     // Catch:{ all -> 0x004f }
            java.lang.String r7 = ")"
            r6.append(r7)     // Catch:{ all -> 0x004f }
            java.lang.String r6 = r6.toString()     // Catch:{ all -> 0x004f }
            android.util.Log.d(r5, r6)     // Catch:{ all -> 0x004f }
            com.ironsource.w9 r5 = r10.y     // Catch:{ all -> 0x004f }
            r10.a((java.lang.String) r0, (java.lang.String) r2, (com.ironsource.va) r4, (com.ironsource.w9) r5)     // Catch:{ all -> 0x004f }
            goto L_0x0095
        L_0x00dd:
            java.lang.String r0 = r11.g()     // Catch:{ all -> 0x004f }
            java.lang.String r2 = r11.h()     // Catch:{ all -> 0x004f }
            com.ironsource.wa r3 = r10.G     // Catch:{ all -> 0x004f }
            com.ironsource.mh$e r4 = com.ironsource.mh.e.RewardedVideo     // Catch:{ all -> 0x004f }
            java.util.Collection r3 = r3.a(r4)     // Catch:{ all -> 0x004f }
            java.util.Iterator r3 = r3.iterator()     // Catch:{ all -> 0x004f }
        L_0x00f1:
            boolean r4 = r3.hasNext()     // Catch:{ all -> 0x004f }
            if (r4 == 0) goto L_0x0144
            java.lang.Object r4 = r3.next()     // Catch:{ all -> 0x004f }
            com.ironsource.va r4 = (com.ironsource.va) r4     // Catch:{ all -> 0x004f }
            int r6 = r4.e()     // Catch:{ all -> 0x004f }
            if (r6 != r5) goto L_0x00f1
            java.lang.String r6 = r4.f()     // Catch:{ all -> 0x004f }
            java.lang.String r7 = r10.c     // Catch:{ all -> 0x004f }
            java.lang.String r8 = "onRVNoMoreOffers()"
            android.util.Log.d(r7, r8)     // Catch:{ all -> 0x004f }
            com.ironsource.x9 r7 = r10.x     // Catch:{ all -> 0x004f }
            r7.c(r6)     // Catch:{ all -> 0x004f }
            java.lang.String r7 = r10.c     // Catch:{ all -> 0x004f }
            java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch:{ all -> 0x004f }
            r8.<init>()     // Catch:{ all -> 0x004f }
            java.lang.String r9 = "initRewardedVideo(appKey:"
            r8.append(r9)     // Catch:{ all -> 0x004f }
            r8.append(r0)     // Catch:{ all -> 0x004f }
            java.lang.String r9 = ", userId:"
            r8.append(r9)     // Catch:{ all -> 0x004f }
            r8.append(r2)     // Catch:{ all -> 0x004f }
            java.lang.String r9 = ", demandSource:"
            r8.append(r9)     // Catch:{ all -> 0x004f }
            r8.append(r6)     // Catch:{ all -> 0x004f }
            java.lang.String r6 = ")"
            r8.append(r6)     // Catch:{ all -> 0x004f }
            java.lang.String r6 = r8.toString()     // Catch:{ all -> 0x004f }
            android.util.Log.d(r7, r6)     // Catch:{ all -> 0x004f }
            com.ironsource.x9 r6 = r10.x     // Catch:{ all -> 0x004f }
            r10.a((java.lang.String) r0, (java.lang.String) r2, (com.ironsource.va) r4, (com.ironsource.x9) r6)     // Catch:{ all -> 0x004f }
            goto L_0x00f1
        L_0x0144:
            r0 = 0
            r11.a((boolean) r0)     // Catch:{ all -> 0x004f }
        L_0x0148:
            r10.D = r11     // Catch:{ all -> 0x004f }
            monitor-exit(r1)     // Catch:{ all -> 0x004f }
            return
        L_0x014c:
            monitor-exit(r1)     // Catch:{ all -> 0x004f }
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.sdk.controller.v.a(com.ironsource.y2):void");
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a(ye yeVar) {
        try {
            this.Q.a(yeVar);
        } catch (Exception e2) {
            q9.d().a((Throwable) e2);
            String str = this.c;
            Logger.e(str, "handleLoadAd: " + e2);
        }
    }

    public void a(Runnable runnable) {
        pg pgVar = this.a;
        if (pgVar != null) {
            pgVar.b(runnable);
        }
    }

    /* access modifiers changed from: private */
    public void a(String str, mh.e eVar, va vaVar) {
        if (q(eVar.toString())) {
            b((Runnable) new m(eVar, vaVar, str));
        }
    }

    private void a(String str, mh.e eVar, va vaVar, s sVar) {
        if (TextUtils.isEmpty(str)) {
            sVar.a("Application key are missing", eVar, vaVar);
        } else {
            i(a(eVar, vaVar).f5215b);
        }
    }

    public void a(String str, w9 w9Var) {
        HashMap hashMap = new HashMap();
        hashMap.put("demandSourceName", str);
        String flatMapToJsonAsString = SDKUtils.flatMapToJsonAsString(hashMap);
        this.D.d(str, true);
        i(a(d9.g.E, flatMapToJsonAsString, d9.g.F, d9.g.G));
    }

    public void a(String str, String str2, va vaVar, v9 v9Var) {
        this.f = str;
        this.g = str2;
        this.z = v9Var;
        a(str, mh.e.Banner, vaVar, (s) new l());
    }

    public void a(String str, String str2, va vaVar, w9 w9Var) {
        this.f = str;
        this.g = str2;
        this.y = w9Var;
        this.D.g(str);
        this.D.h(this.g);
        a(this.f, mh.e.Interstitial, vaVar, (s) new k());
    }

    public void a(String str, String str2, va vaVar, x9 x9Var) {
        this.f = str;
        this.g = str2;
        this.x = x9Var;
        this.D.i(str);
        this.D.j(str2);
        a(str, mh.e.RewardedVideo, vaVar, (s) new j());
    }

    /* access modifiers changed from: private */
    public void a(String str, boolean z2, String str2, String str3) {
        String d2 = new is(str).d(z2 ? g0 : h0);
        if (!TextUtils.isEmpty(d2)) {
            i(e(d2, a(b(str, str2), str3)));
        }
    }

    public void a(JSONObject jSONObject) {
        if (jSONObject != null) {
            this.S = jSONObject;
        }
    }

    /* access modifiers changed from: private */
    public void a(JSONObject jSONObject, WebView webView) {
        boolean optBoolean = jSONObject.optBoolean("inspectWebview");
        if (optBoolean) {
            WebView.setWebContentsDebuggingEnabled(optBoolean);
        }
    }

    public void a(JSONObject jSONObject, v9 v9Var) {
        i(a(d9.g.N, jSONObject.toString(), d9.g.O, d9.g.R));
    }

    public void a(JSONObject jSONObject, w9 w9Var) {
        i(a(mh.e.Interstitial, jSONObject));
    }

    public void a(JSONObject jSONObject, x9 x9Var) {
        i(a(mh.e.RewardedVideo, jSONObject));
    }

    public void a(boolean z2, String str) {
        i(e(d9.g.V, a(d9.h.K, str, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, d9.h.o, z2)));
    }

    public boolean a(String str) {
        va a2 = this.G.a(mh.e.Interstitial, str);
        return a2 != null && a2.d();
    }
}
