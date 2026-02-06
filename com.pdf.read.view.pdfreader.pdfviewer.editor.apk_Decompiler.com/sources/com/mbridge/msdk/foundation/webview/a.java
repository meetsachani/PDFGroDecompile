package com.mbridge.msdk.foundation.webview;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.webkit.WebView;
import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import com.facebook.gamingservices.internal.TournamentShareDialogURIBuilder;
import com.mbridge.msdk.activity.MBCommonActivity;
import com.mbridge.msdk.click.entity.JumpLoaderResult;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.o0;
import com.mbridge.msdk.foundation.tools.s0;
import com.mbridge.msdk.foundation.webview.BrowserView;
import com.mbridge.msdk.out.BaseTrackingListener;
import com.mbridge.msdk.out.NativeListener;
import com.mbridge.msdk.setting.g;
import com.mbridge.msdk.setting.h;
import java.util.ArrayList;
import java.util.List;
import oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7;

public class a implements BrowserView.e {
    /* access modifiers changed from: private */
    public static String o = "a";
    /* access modifiers changed from: private */
    public int a = 10000;

    /* renamed from: b  reason: collision with root package name */
    private boolean f5655b = true;
    /* access modifiers changed from: private */
    public String c;
    private boolean d;
    /* access modifiers changed from: private */
    public BaseTrackingListener e;
    private BrowserView f;
    /* access modifiers changed from: private */
    public CampaignEx g;
    /* access modifiers changed from: private */
    public com.mbridge.msdk.click.a h;
    /* access modifiers changed from: private */
    public Context i;
    private Handler j;
    /* access modifiers changed from: private */
    public JumpLoaderResult k = null;
    /* access modifiers changed from: private */
    public boolean l = false;
    private final Runnable m = new C0183a();
    private long n;

    /* renamed from: com.mbridge.msdk.foundation.webview.a$a  reason: collision with other inner class name */
    public class C0183a implements Runnable {
        public C0183a() {
        }

        public void run() {
            String b2 = a.o;
            o0.b(b2, "webview js！超时上限：" + a.this.a + "ms");
            if (!(a.this.h == null || a.this.k == null)) {
                a.this.k.setSuccess(false);
                a.this.k.setUrl(a.this.c);
                a.this.k.setType(2);
                a.this.k.setExceptionMsg("linktype 8 time out");
                a.this.h.a(a.this.k, a.this.g, 1, false);
            }
            a aVar = a.this;
            if (aVar.d((WebView) null, aVar.c) && !a.this.l) {
                boolean unused = a.this.l = true;
                a aVar2 = a.this;
                aVar2.a(aVar2.i, a.this.c, a.this.g);
            }
            if (a.this.e != null) {
                a.this.e.onFinishRedirection(a.this.g, a.this.c);
            }
        }
    }

    public class b implements Runnable {
        final /* synthetic */ String a;

        public b(String str) {
            this.a = str;
        }

        public void run() {
            if (!(a.this.h == null || a.this.k == null)) {
                a.this.k.setSuccess(true);
                a.this.k.setUrl(this.a);
                a.this.k.setType(2);
                a.this.h.a(a.this.k, a.this.g, 1, true);
            }
            if (a.this.e != null) {
                a.this.e.onFinishRedirection(a.this.g, this.a);
            }
        }
    }

    public class c implements Runnable {
        final /* synthetic */ String a;

        public c(String str) {
            this.a = str;
        }

        public void run() {
            if (a.this.e != null) {
                a.this.e.onFinishRedirection(a.this.g, this.a);
            }
            if (a.this.h != null && a.this.k != null) {
                a.this.k.setSuccess(true);
                a.this.k.setUrl(this.a);
                a.this.k.setType(2);
                a.this.h.a(a.this.k, a.this.g, 1, true);
            }
        }
    }

    public class d implements Runnable {
        final /* synthetic */ String a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f5658b;

        public d(String str, String str2) {
            this.a = str;
            this.f5658b = str2;
        }

        public void run() {
            if (a.this.e != null) {
                a.this.e.onFinishRedirection(a.this.g, this.a);
            }
            if (a.this.h != null && a.this.k != null) {
                a.this.k.setSuccess(false);
                a.this.k.setUrl(this.a);
                a.this.k.setType(2);
                a.this.k.setExceptionMsg(this.f5658b);
                a.this.h.a(a.this.k, a.this.g, 1, true);
            }
        }
    }

    public a(Context context, CampaignEx campaignEx, com.mbridge.msdk.click.a aVar, BrowserView browserView, BaseTrackingListener baseTrackingListener) {
        this.i = context;
        this.g = campaignEx;
        this.f = browserView;
        this.e = baseTrackingListener;
        this.j = new Handler(Looper.getMainLooper());
        g DxDJysLV5r = C5436HISPj7KHQ7.DxDJysLV5r(h.b());
        DxDJysLV5r = DxDJysLV5r == null ? h.b().a() : DxDJysLV5r;
        this.h = aVar;
        this.k = new JumpLoaderResult();
        this.a = (int) DxDJysLV5r.o0();
    }

    public void a() {
    }

    /* access modifiers changed from: private */
    public boolean d(WebView webView, String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return true;
            }
            Uri parse = Uri.parse(str);
            if (!parse.getScheme().equals("http")) {
                if (!parse.getScheme().equals(TournamentShareDialogURIBuilder.scheme)) {
                    if (parse.getScheme().equals(SDKConstants.PARAM_INTENT)) {
                        Intent parseUri = Intent.parseUri(str, 1);
                        String str2 = parseUri.getPackage();
                        if (!TextUtils.isEmpty(str2) && this.i.getPackageManager().getLaunchIntentForPackage(str2) != null) {
                            return false;
                        }
                        try {
                            String stringExtra = parseUri.getStringExtra("browser_fallback_url");
                            if (!TextUtils.isEmpty(stringExtra)) {
                                Uri parse2 = Uri.parse(str);
                                if (parse2.getScheme().equals("http") || parse2.getScheme().equals(TournamentShareDialogURIBuilder.scheme)) {
                                    return true;
                                }
                                str = stringExtra;
                            }
                        } catch (Throwable th) {
                            o0.b(o, th.getMessage());
                        }
                    }
                    if (com.mbridge.msdk.click.c.d(this.i, str)) {
                        o0.b(o, "openDeepLink");
                        return false;
                    }
                }
            }
            return true;
        } catch (Throwable th2) {
            o0.b(o, th2.getMessage());
            return true;
        }
    }

    private boolean e(WebView webView, String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return false;
            }
            Uri parse = Uri.parse(str);
            if (!parse.getScheme().equals("http")) {
                if (!parse.getScheme().equals(TournamentShareDialogURIBuilder.scheme)) {
                    if (parse.getScheme().equals(SDKConstants.PARAM_INTENT)) {
                        Intent parseUri = Intent.parseUri(str, 1);
                        String str2 = parseUri.getPackage();
                        if (!TextUtils.isEmpty(str2) && this.i.getPackageManager().getLaunchIntentForPackage(str2) != null) {
                            parseUri.setFlags(268435456);
                            this.i.startActivity(parseUri);
                            this.l = true;
                            return true;
                        }
                        try {
                            String stringExtra = parseUri.getStringExtra("browser_fallback_url");
                            if (!TextUtils.isEmpty(stringExtra)) {
                                Uri parse2 = Uri.parse(str);
                                if (!parse2.getScheme().equals("http")) {
                                    if (!parse2.getScheme().equals(TournamentShareDialogURIBuilder.scheme)) {
                                        str = stringExtra;
                                    }
                                }
                                webView.loadUrl(stringExtra);
                                return false;
                            }
                        } catch (Throwable th) {
                            o0.b(o, th.getMessage());
                        }
                    }
                    if (com.mbridge.msdk.click.c.d(this.i, str)) {
                        o0.b(o, "openDeepLink");
                        this.l = true;
                        return true;
                    }
                }
            }
            return false;
        } catch (Throwable th2) {
            o0.b(o, th2.getMessage());
            return false;
        }
    }

    public void c(WebView webView, String str) {
        if (this.n == 0) {
            this.n = System.currentTimeMillis();
            if (!this.d) {
                this.d = true;
                d();
            }
        }
        this.c = str;
        this.f5655b = true;
    }

    public boolean b(WebView webView, String str) {
        C5436HISPj7KHQ7.OooOOo("shouldOverrideUrlLoading1  ", str, o);
        this.f5655b = false;
        if (s0.a.b(str) && s0.a.a(this.i, str, (NativeListener.NativeTrackingListener) null)) {
            this.l = true;
        }
        boolean e2 = e(webView, str);
        if (e2) {
            this.n = 0;
            this.f5655b = false;
            c();
            com.mbridge.msdk.foundation.same.threadpool.a.e().execute(new b(str));
        }
        return e2;
    }

    public void a(WebView webView, String str, Bitmap bitmap) {
        if (this.n == 0) {
            this.n = System.currentTimeMillis();
            if (!this.d) {
                this.d = true;
                d();
            }
            this.l = false;
        }
        this.c = str;
        this.f5655b = true;
    }

    private void c() {
        this.j.removeCallbacks(this.m);
    }

    public void a(WebView webView, String str) {
        C5436HISPj7KHQ7.OooOOo("onPageFinished1  ", str, o);
        if (this.f5655b) {
            this.n = 0;
            this.f5655b = false;
            com.mbridge.msdk.foundation.same.threadpool.a.e().execute(new c(str));
            if (!TextUtils.isEmpty(str)) {
                c();
                Uri parse = Uri.parse(str);
                if ((parse.getScheme().equals("http") || parse.getScheme().equals(TournamentShareDialogURIBuilder.scheme)) && !this.l) {
                    this.l = true;
                    a(this.i, str, this.g);
                }
            }
        }
    }

    private void d() {
        this.j.postDelayed(this.m, (long) this.a);
    }

    public void a(WebView webView, int i2, String str, String str2) {
        o0.d(o, str);
        c();
        com.mbridge.msdk.foundation.same.threadpool.a.e().execute(new d(str2, str));
        if (d(webView, str2) && !this.l) {
            this.l = true;
            a(this.i, str2, this.g);
        }
    }

    /* access modifiers changed from: private */
    public void a(Context context, String str, CampaignEx campaignEx) {
        if (context != null) {
            if (campaignEx != null) {
                campaignEx.getCurrentLocalRid();
            }
            try {
                int i2 = MBCommonActivity.e;
                Intent intent = new Intent(context, MBCommonActivity.class);
                if (!TextUtils.isEmpty(str)) {
                    b.a.put(str, this.f);
                    if (s0.a.d(str)) {
                        str = "https://play.google.com/store/apps/details?id=" + str.replace("market://details?id=", "");
                    }
                    intent.putExtra("url", str);
                    o0.c("url", "webview url = " + str);
                    intent.setFlags(805306368);
                    intent.putExtra("mvcommon", campaignEx);
                    context.startActivity(intent);
                }
            } catch (Exception unused) {
                s0.a(context, str, this.e, campaignEx, (List<String>) new ArrayList());
            }
        }
    }
}
