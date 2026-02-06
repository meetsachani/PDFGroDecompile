package com.ironsource.sdk.controller;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import com.ironsource.d9;
import com.ironsource.dk;
import com.ironsource.h;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mt;
import com.ironsource.pk;
import com.ironsource.pw;
import com.ironsource.q8;
import com.ironsource.q9;
import com.ironsource.sdk.utils.Logger;
import com.ironsource.sdk.utils.SDKUtils;
import oOOO0O0O.o00oO0o.C3038OoooO;
import oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7;
import org.jetbrains.annotations.NotNull;

public class OpenUrlActivity extends Activity {
    private static final String j = "OpenUrlActivity";
    private static final int k = SDKUtils.generateViewId();
    private static final int l = SDKUtils.generateViewId();
    private WebView a = null;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public v f5129b;
    /* access modifiers changed from: private */
    public ProgressBar c;
    boolean d;
    private RelativeLayout e;
    private String f;
    /* access modifiers changed from: private */
    public final Handler g = new Handler(Looper.getMainLooper());
    /* access modifiers changed from: private */
    public boolean h = false;
    /* access modifiers changed from: private */
    public final Runnable i = new b();

    public class a implements View.OnSystemUiVisibilityChangeListener {
        public a() {
        }

        public void onSystemUiVisibilityChange(int i) {
            if ((i & 4098) == 0) {
                OpenUrlActivity.this.g.removeCallbacks(OpenUrlActivity.this.i);
                OpenUrlActivity.this.g.postDelayed(OpenUrlActivity.this.i, 500);
            }
        }
    }

    public class b implements Runnable {
        public b() {
        }

        public void run() {
            OpenUrlActivity.this.getWindow().getDecorView().setSystemUiVisibility(SDKUtils.getActivityUIFlags(OpenUrlActivity.this.h));
        }
    }

    public class c extends WebViewClient {
        private c() {
        }

        public void onPageFinished(WebView webView, String str) {
            super.onPageFinished(webView, str);
            OpenUrlActivity.this.c.setVisibility(4);
        }

        public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
            super.onPageStarted(webView, str, bitmap);
            OpenUrlActivity.this.c.setVisibility(0);
        }

        public void onReceivedError(WebView webView, int i, String str, String str2) {
            super.onReceivedError(webView, i, str, str2);
            try {
                q8 featureFlagCatchUrlError = FeaturesManager.getInstance().getFeatureFlagCatchUrlError();
                if (featureFlagCatchUrlError.c()) {
                    if (featureFlagCatchUrlError.e() && OpenUrlActivity.this.f5129b != null) {
                        OpenUrlActivity.this.f5129b.d(str, str2);
                    }
                    if (featureFlagCatchUrlError.d()) {
                        OpenUrlActivity.this.finish();
                    }
                }
            } catch (Throwable th) {
                q9.d().a(th);
            }
        }

        public boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
            Logger.e(OpenUrlActivity.j, "Chromium process crashed - detail.didCrash():" + renderProcessGoneDetail.didCrash());
            OpenUrlActivity.this.finish();
            return true;
        }

        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            if (!new mt(str, pk.e().d(), FeaturesManager.getInstance().getFeatureFlagClickCheck().c()).a()) {
                return super.shouldOverrideUrlLoading(webView, str);
            }
            try {
                pw.a(OpenUrlActivity.this, str);
                OpenUrlActivity.this.f5129b.z();
            } catch (Exception e) {
                q9.d().a((Throwable) e);
                StringBuilder sb = new StringBuilder();
                sb.append(e instanceof ActivityNotFoundException ? d9.c.x : d9.c.y);
                if (OpenUrlActivity.this.f5129b != null) {
                    OpenUrlActivity.this.f5129b.d(sb.toString(), str);
                }
            }
            OpenUrlActivity.this.finish();
            return true;
        }

        public /* synthetic */ c(OpenUrlActivity openUrlActivity, a aVar) {
            this();
        }
    }

    public static class d {
        static final String a = "is_store";

        /* renamed from: b  reason: collision with root package name */
        static final String f5130b = "external_url";
        static final String c = "secondary_web_view";
        static final String d = "immersive";
        static final String e = "no activity to handle url";
        static final String f = "activity failed to open with unspecified reason";

        private d() {
        }
    }

    public static class e {
        private final h a;

        /* renamed from: b  reason: collision with root package name */
        private int f5131b;
        private String c;
        private boolean d = false;
        private boolean e = false;
        private boolean f = false;

        public e(h hVar) {
            this.a = hVar;
        }

        public Intent a(Context context) {
            Intent a2 = this.a.a(context);
            a2.putExtra("external_url", this.c);
            a2.putExtra("secondary_web_view", this.d);
            a2.putExtra("is_store", this.e);
            a2.putExtra(d9.h.v, this.f);
            if (!(context instanceof Activity)) {
                a2.setFlags(this.f5131b);
            }
            return a2;
        }

        @NotNull
        public e b(boolean z) {
            this.d = z;
            return this;
        }

        @NotNull
        public e c(boolean z) {
            this.e = z;
            return this;
        }

        @NotNull
        public e a(int i) {
            this.f5131b = i;
            return this;
        }

        @NotNull
        public e a(String str) {
            this.c = str;
            return this;
        }

        @NotNull
        public e a(boolean z) {
            this.f = z;
            return this;
        }
    }

    private void e() {
        requestWindowFeature(1);
    }

    private void f() {
        getWindow().setFlags(1024, 1024);
    }

    private void g() {
        ViewGroup viewGroup;
        v vVar = this.f5129b;
        if (vVar != null) {
            vVar.a(false, d9.h.Y);
            if (this.e != null && (viewGroup = (ViewGroup) this.a.getParent()) != null) {
                if (viewGroup.findViewById(k) != null) {
                    viewGroup.removeView(this.a);
                }
                if (viewGroup.findViewById(l) != null) {
                    viewGroup.removeView(this.c);
                }
            }
        }
    }

    public void finish() {
        v vVar;
        if (this.d && (vVar = this.f5129b) != null) {
            vVar.c(d9.h.j);
        }
        super.finish();
    }

    public void loadUrl(String str) {
        this.a.stopLoading();
        this.a.clearHistory();
        try {
            this.a.loadUrl(str);
        } catch (Throwable th) {
            StringBuilder OyIbF7L6XB = C5436HISPj7KHQ7.OyIbF7L6XB("OpenUrlActivity:: loadUrl: ", th);
            OyIbF7L6XB.append(th.toString());
            Logger.e(j, OyIbF7L6XB.toString());
        }
    }

    public void onBackPressed() {
        if (this.a.canGoBack()) {
            this.a.goBack();
        } else {
            super.onBackPressed();
        }
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Logger.i(j, "onCreate()");
        try {
            this.f5129b = (v) dk.b((Context) this).a().j();
            e();
            f();
            Bundle extras = getIntent().getExtras();
            this.f = extras.getString("external_url");
            this.d = extras.getBoolean("secondary_web_view");
            boolean booleanExtra = getIntent().getBooleanExtra(d9.h.v, false);
            this.h = booleanExtra;
            if (booleanExtra) {
                getWindow().getDecorView().setOnSystemUiVisibilityChangeListener(new a());
                runOnUiThread(this.i);
            }
            RelativeLayout relativeLayout = new RelativeLayout(this);
            this.e = relativeLayout;
            setContentView(relativeLayout, new ViewGroup.LayoutParams(-1, -1));
        } catch (Exception e2) {
            q9.d().a((Throwable) e2);
            IronLog.INTERNAL.error(e2.toString());
            finish();
        }
    }

    public void onDestroy() {
        super.onDestroy();
        c();
    }

    public boolean onKeyDown(int i2, KeyEvent keyEvent) {
        if (this.h && (i2 == 25 || i2 == 24)) {
            this.g.postDelayed(this.i, 500);
        }
        return super.onKeyDown(i2, keyEvent);
    }

    public void onPause() {
        super.onPause();
        g();
    }

    public void onResume() {
        super.onResume();
        b();
    }

    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        if (this.h && z) {
            runOnUiThread(this.i);
        }
    }

    private void a() {
        if (this.c == null) {
            ProgressBar progressBar = new ProgressBar(new ContextThemeWrapper(this, 16973939));
            this.c = progressBar;
            progressBar.setId(l);
        }
        if (findViewById(l) == null) {
            this.c.setLayoutParams(C3038OoooO.BsUTWEAMAI(-2, -2, 13));
            this.c.setVisibility(4);
            this.e.addView(this.c);
        }
    }

    private void b() {
        if (this.a == null) {
            WebView webView = new WebView(getApplicationContext());
            this.a = webView;
            webView.setId(k);
            this.a.getSettings().setJavaScriptEnabled(true);
            this.a.setWebViewClient(new c(this, (a) null));
            loadUrl(this.f);
        }
        if (findViewById(k) == null) {
            this.e.addView(this.a, new RelativeLayout.LayoutParams(-1, -1));
        }
        a();
        v vVar = this.f5129b;
        if (vVar != null) {
            vVar.a(true, d9.h.Y);
        }
    }

    private void c() {
        WebView webView = this.a;
        if (webView != null) {
            webView.destroy();
        }
    }

    private void d() {
        getWindow().addFlags(16);
    }
}
