package com.mbridge.msdk.mbbanner.common.manager;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.Base64;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.ValueCallback;
import android.webkit.WebView;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.iab.omid.library.mmadbridge.adsession.AdEvents;
import com.iab.omid.library.mmadbridge.adsession.AdSession;
import com.iab.omid.library.mmadbridge.adsession.FriendlyObstructionPurpose;
import com.itextpdf.text.pdf.PdfBoolean;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.entity.CampaignUnit;
import com.mbridge.msdk.foundation.tools.b1;
import com.mbridge.msdk.foundation.tools.g0;
import com.mbridge.msdk.foundation.tools.o0;
import com.mbridge.msdk.foundation.tools.t0;
import com.mbridge.msdk.interstitial.view.MBInterstitialActivity;
import com.mbridge.msdk.mbbanner.common.util.BannerUtils;
import com.mbridge.msdk.mbbanner.view.MBBannerWebView;
import com.mbridge.msdk.out.MBBannerView;
import com.mbridge.msdk.widget.FeedBackButton;
import com.mbridge.msdk.widget.MBAdChoice;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import oOOO0O0O.o00oO0o.C3038OoooO;
import oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7;
import org.json.JSONObject;

public class d {
    /* access modifiers changed from: private */
    public AdSession A;
    /* access modifiers changed from: private */
    public AdEvents B;
    private final Handler C = new e(Looper.getMainLooper());
    private final com.mbridge.msdk.foundation.same.task.a D = new f();
    /* access modifiers changed from: private */
    public float E;
    /* access modifiers changed from: private */
    public float F;
    private final View.OnClickListener G = new g();
    private com.mbridge.msdk.mbbanner.common.listener.a H = new h();
    private com.mbridge.msdk.mbsignalcommon.listener.b I = new c();
    protected com.mbridge.msdk.mbbanner.common.listener.c a;

    /* renamed from: b  reason: collision with root package name */
    private boolean f5686b;
    protected CampaignEx c;
    protected final MBBannerView d;
    /* access modifiers changed from: private */
    public ImageView e;
    /* access modifiers changed from: private */
    public MBBannerWebView f;
    private ImageView g;
    private ImageView h;
    private boolean i;
    private boolean j;
    /* access modifiers changed from: private */
    public boolean k;
    private boolean l;
    /* access modifiers changed from: private */
    public boolean m;
    /* access modifiers changed from: private */
    public boolean n;
    protected boolean o;
    protected final String p;
    private final String q;
    /* access modifiers changed from: private */
    public String r;
    /* access modifiers changed from: private */
    public int s = -1;
    com.mbridge.msdk.click.a t;
    private List<CampaignEx> u;
    /* access modifiers changed from: private */
    public int v = 1;
    private int w = 1;
    private int x;
    private final long y = MBInterstitialActivity.WEB_LOAD_TIME;
    private com.mbridge.msdk.mbbanner.common.communication.b z;

    public class b implements Runnable {
        final /* synthetic */ Context a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ CampaignEx f5687b;

        public b(Context context, CampaignEx campaignEx) {
            this.a = context;
            this.f5687b = campaignEx;
        }

        public void run() {
            try {
                com.mbridge.msdk.foundation.db.j.a((com.mbridge.msdk.foundation.db.f) com.mbridge.msdk.foundation.db.g.a(this.a)).b(this.f5687b.getId());
            } catch (Exception e) {
                o0.b("BannerShowManager", e.getMessage());
            }
        }
    }

    public class e extends Handler {
        public e(Looper looper) {
            super(looper);
        }

        public void handleMessage(Message message) {
            super.handleMessage(message);
            if (message.what == 1) {
                try {
                    if (d.this.A != null) {
                        d dVar = d.this;
                        AdEvents unused = dVar.B = AdEvents.createAdEvents(dVar.A);
                        if (d.this.B != null) {
                            d.this.B.loaded();
                            d.this.B.impressionOccurred();
                        }
                    }
                } catch (Throwable th) {
                    o0.a("BannerShowManager", th.getMessage());
                }
            }
        }
    }

    public class f extends com.mbridge.msdk.foundation.same.task.a {
        public f() {
        }

        public void cancelTask() {
        }

        public void pauseTask(boolean z) {
        }

        public void runTask() {
            com.mbridge.msdk.foundation.error.b bVar = new com.mbridge.msdk.foundation.error.b(880045);
            bVar.b(d.this.c.getLocalRequestId());
            d.this.a(bVar);
        }
    }

    public class g implements View.OnClickListener {
        public g() {
        }

        public void onClick(View view) {
            d dVar = d.this;
            if (dVar.o) {
                int unused = dVar.s = 1;
                d.this.b();
            }
        }
    }

    public class h implements com.mbridge.msdk.mbbanner.common.listener.a {
        public h() {
        }

        public void a(CampaignEx campaignEx) {
            d.this.a(campaignEx, false, "");
        }

        public void close() {
            int unused = d.this.s = 2;
            d.this.b();
        }

        public void readyStatus(int i) {
            if (i == 1) {
                d.this.p();
                d.this.a("", 1);
                return;
            }
            d.this.g();
        }

        public void toggleCloseBtn(int i) {
            if (i == 2) {
                d.this.e();
            } else {
                d.this.n();
            }
        }

        public void triggerCloseBtn(String str) {
            int unused = d.this.s = 2;
            d.this.b();
        }

        public void a(boolean z) {
            d dVar = d.this;
            if (dVar.a != null) {
                boolean unused = dVar.n = z;
                if (z) {
                    d.this.a.a();
                } else {
                    d.this.a.d();
                }
            }
        }

        public void a(boolean z, String str) {
            try {
                if (d.this.a == null) {
                    return;
                }
                if (TextUtils.isEmpty(str)) {
                    d.this.a.c();
                    d.this.a.onLeaveApp();
                    return;
                }
                CampaignEx parseCampaignWithBackData = CampaignEx.parseCampaignWithBackData(CampaignEx.campaignToJsonObject(d.this.c));
                parseCampaignWithBackData.setClickTempSource(2);
                parseCampaignWithBackData.setClickType(2);
                parseCampaignWithBackData.setTriggerClickSource(2);
                parseCampaignWithBackData.setClickURL(str);
                d.this.a(parseCampaignWithBackData, z, str);
            } catch (Exception e) {
                o0.b("BannerShowManager", e.getMessage());
            }
        }
    }

    public class i implements Runnable {
        public i() {
        }

        public void run() {
            try {
                if (d.this.f != null) {
                    String str = d.this.v == 2 ? PdfBoolean.FALSE : "true";
                    MBBannerWebView c = d.this.f;
                    c.evaluateJavascript("(function() {\n    var videos = document.getElementsByTagName('video');\n    for (var i = 0; i < videos.length; i++) {\n    videos[i].muted = " + str + ";\n    }\n    var audios = document.getElementsByTagName('audio');\n    for (var i = 0; i < audios.length; i++) {\n    audios[i].muted = " + str + ";\n    }\n    })()", (ValueCallback) null);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public class j implements View.OnTouchListener {
        public j() {
        }

        public boolean onTouch(View view, MotionEvent motionEvent) {
            float unused = d.this.E = motionEvent.getRawX();
            float unused2 = d.this.F = motionEvent.getRawY();
            o0.b("BannerShowManager", d.this.E + "  " + d.this.F);
            return false;
        }
    }

    public class k implements View.OnClickListener {
        public k() {
        }

        public void onClick(View view) {
            d.this.a(BannerUtils.managerCampaignEX(com.mbridge.msdk.mbsignalcommon.communication.d.a(d.this.E, d.this.F), d.this.c), false, "");
        }
    }

    public class l implements com.mbridge.msdk.foundation.same.image.c {
        public l() {
        }

        public void onFailedLoad(String str, String str2) {
            com.mbridge.msdk.foundation.error.b bVar = new com.mbridge.msdk.foundation.error.b(880039);
            bVar.b(d.this.r);
            d.this.a(bVar);
        }

        public void onSuccessLoad(Bitmap bitmap, String str) {
            if (d.this.e != null) {
                d.this.e.setImageBitmap(bitmap);
            }
            boolean unused = d.this.k = true;
            d.this.o();
            d.this.n();
            d.this.m();
            d dVar = d.this;
            if (!dVar.o) {
                dVar.p();
            }
        }
    }

    public class m implements Runnable {
        public m() {
        }

        public void run() {
            d.this.p();
        }
    }

    public d(MBBannerView mBBannerView, com.mbridge.msdk.mbbanner.common.listener.c cVar, String str, String str2, boolean z2, com.mbridge.msdk.setting.l lVar) {
        this.f5686b = z2;
        this.d = mBBannerView;
        this.p = str2;
        this.q = str;
        this.a = new com.mbridge.msdk.mbbanner.common.listener.e(cVar, lVar);
    }

    /* access modifiers changed from: private */
    public void p() {
        MBBannerView mBBannerView;
        if (this.k && !this.l && this.a != null) {
            this.l = true;
            this.C.removeCallbacks(this.D);
            CampaignEx campaignEx = this.c;
            if (campaignEx != null && !campaignEx.isCallbacked()) {
                this.c.setCallbacked(true);
                this.a.a(this.u);
                com.mbridge.msdk.click.c.a(com.mbridge.msdk.foundation.controller.c.m().d(), this.c.getMaitve(), this.c.getMaitve_src());
            }
        }
        if (this.k && this.i && this.j && this.l && this.c != null && !d()) {
            boolean a2 = a();
            if (!a2 && (mBBannerView = this.d) != null) {
                mBBannerView.postDelayed(new m(), 1000);
            }
            if (this.m && a2) {
                o0.b("BannerShowManager", "onBannerWebViewShow && transInfoToMraid");
                int[] iArr = new int[2];
                this.d.getLocationInWindow(iArr);
                com.mbridge.msdk.mbbanner.common.communication.a.a((WebView) this.f, (float) iArr[0], (float) iArr[1]);
                com.mbridge.msdk.mbbanner.common.communication.a.a(this.f, iArr[0], iArr[1], this.d.getWidth(), this.d.getHeight());
                this.m = false;
                this.w = 1;
                if (!TextUtils.isEmpty(this.c.getImageUrl())) {
                    com.mbridge.msdk.foundation.same.image.b.a(com.mbridge.msdk.foundation.controller.c.m().d()).a(this.c.getImageUrl());
                }
                l();
            }
            o0.b("BannerShowManager", "showSuccessed:" + this.c.getId());
            if (a2) {
                ImageView imageView = this.e;
                if (imageView == null || imageView.getVisibility() != 0) {
                    List<CampaignEx> list = this.u;
                    if (list != null && list.size() > 0) {
                        boolean z2 = false;
                        int i2 = 0;
                        for (int i3 = 0; i3 < this.u.size(); i3++) {
                            if (!this.u.get(i3).isHasMBTplMark() && (i3 == 0 || !this.u.get(i3).isReport())) {
                                a(this.u.get(i3), com.mbridge.msdk.foundation.controller.c.m().d(), this.p);
                                this.u.get(i3).setReport(true);
                                com.mbridge.msdk.foundation.same.buffer.b.a(this.p, this.u.get(i3), "banner");
                                i2 = i3;
                                z2 = true;
                            }
                        }
                        if (z2) {
                            b(this.u.get(i2), com.mbridge.msdk.foundation.controller.c.m().d(), this.p);
                            c(this.u.get(i2), com.mbridge.msdk.foundation.controller.c.m().d(), this.p);
                        }
                    }
                } else {
                    CampaignEx campaignEx2 = this.c;
                    if (campaignEx2 != null) {
                        b(campaignEx2);
                        this.c.setReport(true);
                        this.w = 2;
                        com.mbridge.msdk.foundation.same.buffer.b.a(this.p, this.c, "banner");
                    }
                }
                this.o = true;
                com.mbridge.msdk.mbbanner.common.listener.c cVar = this.a;
                if (cVar != null) {
                    cVar.a(this.c);
                }
                try {
                    CampaignEx campaignEx3 = this.c;
                    if (campaignEx3 != null && campaignEx3.isActiveOm()) {
                        Context d2 = com.mbridge.msdk.foundation.controller.c.m().d();
                        MBBannerWebView mBBannerWebView = this.f;
                        AdSession a3 = com.mbridge.msdk.omsdk.b.a(d2, (WebView) mBBannerWebView, mBBannerWebView.getUrl(), this.c);
                        this.A = a3;
                        if (a3 != null) {
                            try {
                                a3.registerAdView(this.f);
                                ImageView imageView2 = this.g;
                                if (imageView2 != null) {
                                    this.A.addFriendlyObstruction(imageView2, FriendlyObstructionPurpose.CLOSE_AD, (String) null);
                                }
                                ImageView imageView3 = this.e;
                                if (imageView3 != null) {
                                    this.A.addFriendlyObstruction(imageView3, FriendlyObstructionPurpose.OTHER, (String) null);
                                }
                                this.A.start();
                            } catch (Exception e2) {
                                o0.a("OMSDK", e2.getMessage());
                            }
                        } else {
                            CampaignEx campaignEx4 = this.c;
                            if (campaignEx4 != null) {
                                new com.mbridge.msdk.foundation.same.report.h(com.mbridge.msdk.foundation.controller.c.m().d()).a(campaignEx4.getRequestId(), this.c.getRequestIdNotice(), this.c.getId(), this.p, "fetch OM failed, context null");
                            }
                        }
                    }
                } catch (Exception unused) {
                    CampaignEx campaignEx5 = this.c;
                    if (campaignEx5 != null) {
                        new com.mbridge.msdk.foundation.same.report.h(com.mbridge.msdk.foundation.controller.c.m().d()).a(campaignEx5.getRequestId(), this.c.getRequestIdNotice(), this.c.getId(), this.p, "fetch OM failed, context null");
                    }
                }
                this.C.sendEmptyMessageDelayed(1, 1000);
                BitmapDrawable a4 = com.mbridge.msdk.foundation.controller.c.m().a(this.p, this.c.getAdType());
                if (a4 != null) {
                    if (this.h == null) {
                        this.h = new ImageView(com.mbridge.msdk.foundation.controller.c.m().d());
                    }
                    if (this.h.getVisibility() != 0) {
                        this.h.setVisibility(0);
                    }
                    t0.a(this.h, a4, this.d.getResources().getDisplayMetrics());
                    if (this.h.getParent() == null) {
                        this.d.addView(this.h, new ViewGroup.LayoutParams(-1, -1));
                    }
                    AdSession adSession = this.A;
                    if (adSession != null) {
                        adSession.addFriendlyObstruction(this.h, FriendlyObstructionPurpose.OTHER, (String) null);
                        return;
                    }
                    return;
                }
                return;
            }
            this.c.setReport(false);
        }
    }

    private boolean q() {
        String a2 = a(this.c);
        if (TextUtils.isEmpty(a2)) {
            return false;
        }
        if (this.d != null) {
            if (this.f == null) {
                try {
                    MBBannerWebView mBBannerWebView = new MBBannerWebView(com.mbridge.msdk.foundation.controller.c.m().d());
                    this.f = mBBannerWebView;
                    mBBannerWebView.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
                    this.f.setWebViewClient(new com.mbridge.msdk.mbbanner.view.a(this.p, this.u, this.H));
                } catch (Throwable unused) {
                    a(com.mbridge.msdk.foundation.error.a.a(880029), 1);
                    return false;
                }
            }
            ImageView imageView = this.e;
            if (imageView != null) {
                imageView.setVisibility(8);
            }
            if (this.f.getVisibility() != 0) {
                this.f.setVisibility(0);
            }
            if (this.f.getParent() == null) {
                this.d.addView(this.f);
                a(this.c.isMraid());
            }
            if (this.c.isMraid()) {
                m();
            }
            n();
            com.mbridge.msdk.mbbanner.common.communication.b bVar = new com.mbridge.msdk.mbbanner.common.communication.b(this.d.getContext(), this.q, this.p);
            this.z = bVar;
            bVar.a(this.u);
            this.z.a(this.H);
            this.z.a(this.x);
            this.f.setWebViewListener(this.I);
            this.f.setObject(this.z);
            this.f.loadUrl(a2);
            MBBannerWebView mBBannerWebView2 = this.f;
            if (mBBannerWebView2 != null) {
                mBBannerWebView2.postDelayed(new i(), 1000);
            }
        } else {
            a(com.mbridge.msdk.foundation.error.a.a(880046), 2);
            com.mbridge.msdk.foundation.error.b bVar2 = new com.mbridge.msdk.foundation.error.b(880046);
            bVar2.b(this.r);
            a(bVar2);
        }
        return true;
    }

    public void a(CampaignEx campaignEx, boolean z2, String str) {
        throw null;
    }

    private synchronized boolean d() {
        boolean isReport;
        isReport = this.c.isReport();
        if (!isReport) {
            this.c.setReport(true);
        }
        return isReport;
    }

    /* access modifiers changed from: private */
    public void e() {
        ImageView imageView;
        if (this.f5686b && (imageView = this.g) != null && imageView.getVisibility() == 0) {
            this.g.setVisibility(8);
            this.g.setOnClickListener((View.OnClickListener) null);
            if (this.d != null && this.g.getParent() != null) {
                this.d.removeView(this.g);
            }
        }
    }

    private void f() {
        if (this.f5686b && this.g == null) {
            ImageView imageView = new ImageView(com.mbridge.msdk.foundation.controller.c.m().d());
            this.g = imageView;
            imageView.setBackgroundResource(g0.a(com.mbridge.msdk.foundation.controller.c.m().d(), "mbridge_banner_close", "drawable"));
            this.g.setVisibility(8);
            this.g.setContentDescription("closeButton");
        }
    }

    /* access modifiers changed from: private */
    public void g() {
        if (this.d != null) {
            MBBannerWebView mBBannerWebView = this.f;
            if (!(mBBannerWebView == null || mBBannerWebView.getParent() == null)) {
                this.d.removeView(this.f);
            }
            if (this.e == null) {
                ImageView imageView = new ImageView(com.mbridge.msdk.foundation.controller.c.m().d());
                this.e = imageView;
                imageView.setOnTouchListener(new j());
                this.e.setOnClickListener(new k());
            }
            String imageUrl = this.c.getImageUrl();
            if (!TextUtils.isEmpty(imageUrl)) {
                com.mbridge.msdk.foundation.same.image.b.a(com.mbridge.msdk.foundation.controller.c.m().d()).a(imageUrl, new l());
                return;
            }
            com.mbridge.msdk.foundation.error.b bVar = new com.mbridge.msdk.foundation.error.b(880047);
            bVar.b(this.r);
            a(bVar);
            return;
        }
        com.mbridge.msdk.foundation.error.b bVar2 = new com.mbridge.msdk.foundation.error.b(880046);
        bVar2.b(this.r);
        a(bVar2);
    }

    private void i() {
        AdSession adSession = this.A;
        if (adSession != null) {
            adSession.finish();
            this.A = null;
            o0.a("omsdk", " adSession.finish() ");
        }
    }

    private void j() {
        try {
            CampaignEx campaignEx = this.c;
            if (campaignEx != null) {
                com.mbridge.msdk.foundation.same.report.metrics.c a2 = com.mbridge.msdk.mbbanner.common.report.a.a(this.p, campaignEx.getLocalRequestId());
                a2.g(this.w);
                a2.b(true);
                com.mbridge.msdk.mbbanner.common.report.a.a("2000152", a2, (com.mbridge.msdk.foundation.same.report.metrics.e) null);
            }
        } catch (Throwable th) {
            o0.b("BannerShowManager", th.getMessage());
        }
    }

    private void k() {
        try {
            CampaignEx campaignEx = this.c;
            if (campaignEx != null) {
                com.mbridge.msdk.foundation.same.report.metrics.c a2 = com.mbridge.msdk.mbbanner.common.report.a.a(this.p, campaignEx.getLocalRequestId());
                a2.g(this.w);
                com.mbridge.msdk.foundation.same.report.metrics.e eVar = new com.mbridge.msdk.foundation.same.report.metrics.e();
                eVar.a("close_click_type", Integer.valueOf(this.s));
                eVar.a(CampaignEx.JSON_KEY_CREATIVE_ID, Long.valueOf(this.c.getCreativeId()));
                com.mbridge.msdk.mbbanner.common.report.a.a("2000069", a2, eVar);
            }
        } catch (Throwable th) {
            o0.b("BannerShowManager", th.getMessage());
        }
    }

    private void l() {
        try {
            CampaignEx campaignEx = this.c;
            if (campaignEx != null) {
                com.mbridge.msdk.foundation.same.report.metrics.c a2 = com.mbridge.msdk.mbbanner.common.report.a.a(this.p, campaignEx.getLocalRequestId());
                a2.g(this.w);
                com.mbridge.msdk.mbbanner.common.report.a.a("2000133", a2, (com.mbridge.msdk.foundation.same.report.metrics.e) null);
            }
        } catch (Throwable th) {
            o0.b("BannerShowManager", th.getMessage());
        }
    }

    /* access modifiers changed from: private */
    public void m() {
        if (this.d != null) {
            CampaignEx campaignEx = this.c;
            if (campaignEx == null || campaignEx.getPrivacyButtonTemplateVisibility() == 1) {
                MBAdChoice mBAdChoice = new MBAdChoice(com.mbridge.msdk.foundation.controller.c.m().d());
                mBAdChoice.setCampaign(this.c);
                mBAdChoice.setFeedbackDialogEventListener(new a());
                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(C5436HISPj7KHQ7.HISPj7KHQ7(6.0f), C5436HISPj7KHQ7.HISPj7KHQ7(6.0f));
                layoutParams.addRule(11);
                layoutParams.addRule(12);
                this.d.addView(mBAdChoice, layoutParams);
            }
        }
    }

    /* access modifiers changed from: private */
    public void n() {
        ImageView imageView;
        if (this.f5686b && (imageView = this.g) != null) {
            if (imageView.getVisibility() != 0) {
                this.g.setVisibility(0);
                this.g.setOnClickListener(this.G);
            }
            if (this.g.getParent() == null && this.d != null) {
                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(C5436HISPj7KHQ7.HISPj7KHQ7(12.0f), C5436HISPj7KHQ7.HISPj7KHQ7(12.0f));
                layoutParams.addRule(11);
                layoutParams.addRule(10);
                this.d.addView(this.g, layoutParams);
            }
        }
    }

    /* access modifiers changed from: private */
    public void o() {
        if (this.e != null) {
            MBBannerWebView mBBannerWebView = this.f;
            if (mBBannerWebView != null) {
                mBBannerWebView.setVisibility(8);
            }
            if (this.e.getVisibility() != 0) {
                this.e.setVisibility(0);
            }
            this.w = 2;
            if (this.d != null) {
                RelativeLayout.LayoutParams BsUTWEAMAI = C3038OoooO.BsUTWEAMAI(-1, -1, 10);
                this.e.setScaleType(ImageView.ScaleType.FIT_XY);
                if (this.e.getParent() == null) {
                    this.d.addView(this.e, BsUTWEAMAI);
                }
                a(true);
            }
        }
    }

    public void h() {
        i();
        com.mbridge.msdk.mbbanner.common.report.a.a(this.c, this.p);
        if (this.a != null) {
            this.a = null;
        }
        MBBannerWebView mBBannerWebView = this.f;
        if (mBBannerWebView != null) {
            mBBannerWebView.setWebViewListener((com.mbridge.msdk.mbsignalcommon.windvane.c) null);
        }
        if (this.I != null) {
            this.I = null;
        }
        ImageView imageView = this.g;
        if (imageView != null) {
            imageView.setOnClickListener((View.OnClickListener) null);
        }
        ImageView imageView2 = this.e;
        if (imageView2 != null) {
            imageView2.setOnClickListener((View.OnClickListener) null);
        }
        MBBannerView mBBannerView = this.d;
        if (mBBannerView != null) {
            mBBannerView.removeAllViews();
        }
        MBBannerWebView mBBannerWebView2 = this.f;
        if (mBBannerWebView2 != null) {
            mBBannerWebView2.release();
        }
        com.mbridge.msdk.mbbanner.common.communication.b bVar = this.z;
        if (bVar != null) {
            bVar.a();
        }
        if (this.H != null) {
            this.H = null;
        }
        com.mbridge.msdk.foundation.feedback.b.b().d(this.p);
        com.mbridge.msdk.mbbanner.common.report.a.a(this.p);
    }

    public void c(boolean z2) {
        this.f5686b = z2;
    }

    private void c(CampaignEx campaignEx, Context context, String str) {
        if (campaignEx != null) {
            try {
                List<String> pv_urls = campaignEx.getPv_urls();
                if (pv_urls != null && pv_urls.size() > 0) {
                    for (String a2 : pv_urls) {
                        com.mbridge.msdk.click.a.a(context, campaignEx, str, a2, false, true);
                    }
                }
            } catch (Throwable th) {
                o0.b("BannerShowManager", th.getMessage());
            }
        }
    }

    public void b(CampaignUnit campaignUnit) {
        CampaignEx a2 = a(campaignUnit);
        this.c = a2;
        if (a2 == null) {
            com.mbridge.msdk.foundation.error.b bVar = new com.mbridge.msdk.foundation.error.b(880043);
            bVar.b(this.r);
            a(bVar);
            return;
        }
        this.C.removeCallbacks(this.D);
        f();
        this.k = false;
        this.l = false;
        this.o = false;
        if (!TextUtils.isEmpty(this.c.getBannerHtml()) || !TextUtils.isEmpty(this.c.getBannerUrl())) {
            com.mbridge.msdk.mbbanner.common.report.a.a(this.p, this.c);
        }
        this.C.postDelayed(this.D, MBInterstitialActivity.WEB_LOAD_TIME);
        if (!q()) {
            if (!TextUtils.isEmpty(this.c.getBannerHtml()) || !TextUtils.isEmpty(this.c.getBannerUrl())) {
                a(com.mbridge.msdk.foundation.error.a.a(880048), 2);
            }
            g();
        }
    }

    public void d(boolean z2) {
        this.j = z2;
        p();
    }

    public class c extends com.mbridge.msdk.mbsignalcommon.listener.b {
        public c() {
        }

        public void a(WebView webView, String str) {
            boolean unused = d.this.k = true;
            com.mbridge.msdk.mbbanner.common.communication.a.a(webView);
            boolean unused2 = d.this.m = true;
            CampaignEx campaignEx = d.this.c;
            if (campaignEx != null && !campaignEx.isHasMBTplMark()) {
                d.this.p();
                d.this.a("", 1);
            }
        }

        public void a(WebView webView, int i, String str, String str2) {
            com.mbridge.msdk.foundation.error.b bVar = new com.mbridge.msdk.foundation.error.b(880000);
            bVar.c(i + " WebView receive error: " + i + "  message : " + str);
            bVar.b(d.this.r);
            d.this.a(bVar);
            d.this.a(str, 2);
        }

        public void a(WebView webView) {
            d.this.g();
        }
    }

    public class a implements com.mbridge.msdk.foundation.feedback.a {
        public a() {
        }

        public void a() {
            String str;
            try {
                JSONObject jSONObject = new JSONObject();
                if (com.mbridge.msdk.foundation.controller.c.m().d() != null) {
                    jSONObject.put("status", 1);
                }
                str = jSONObject.toString();
            } catch (Throwable th) {
                o0.b("BannerShowManager", th.getMessage(), th);
                str = "";
            }
            com.mbridge.msdk.mbsignalcommon.windvane.f.a().a((WebView) d.this.f, "onFeedbackAlertStatusNotify", Base64.encodeToString(str.getBytes(), 2));
        }

        public void close() {
            String str;
            try {
                JSONObject jSONObject = new JSONObject();
                if (com.mbridge.msdk.foundation.controller.c.m().d() != null) {
                    jSONObject.put("status", 2);
                }
                str = jSONObject.toString();
            } catch (Throwable th) {
                o0.b("BannerShowManager", th.getMessage(), th);
                str = "";
            }
            com.mbridge.msdk.mbsignalcommon.windvane.f.a().a((WebView) d.this.f, "onFeedbackAlertStatusNotify", Base64.encodeToString(str.getBytes(), 2));
        }

        public void a(String str) {
            String str2;
            try {
                JSONObject jSONObject = new JSONObject();
                if (com.mbridge.msdk.foundation.controller.c.m().d() != null) {
                    jSONObject.put("status", 1);
                }
                str2 = jSONObject.toString();
            } catch (Throwable th) {
                o0.b("BannerShowManager", th.getMessage(), th);
                str2 = "";
            }
            com.mbridge.msdk.mbsignalcommon.windvane.f.a().a((WebView) d.this.f, "onFeedbackAlertStatusNotify", Base64.encodeToString(str2.getBytes(), 2));
        }
    }

    /* renamed from: com.mbridge.msdk.mbbanner.common.manager.d$d  reason: collision with other inner class name */
    public class C0188d implements com.mbridge.msdk.foundation.feedback.a {
        public C0188d() {
        }

        public void a() {
            String str;
            d.this.d.onPause();
            try {
                JSONObject jSONObject = new JSONObject();
                if (com.mbridge.msdk.foundation.controller.c.m().d() != null) {
                    jSONObject.put("status", 1);
                }
                str = jSONObject.toString();
            } catch (Throwable th) {
                o0.b("BannerShowManager", th.getMessage(), th);
                str = "";
            }
            com.mbridge.msdk.mbsignalcommon.windvane.f.a().a((WebView) d.this.f, "onFeedbackAlertStatusNotify", Base64.encodeToString(str.getBytes(), 2));
        }

        public void close() {
            String str;
            d.this.d.onResume();
            try {
                JSONObject jSONObject = new JSONObject();
                if (com.mbridge.msdk.foundation.controller.c.m().d() != null) {
                    jSONObject.put("status", 2);
                }
                str = jSONObject.toString();
            } catch (Throwable th) {
                o0.b("BannerShowManager", th.getMessage(), th);
                str = "";
            }
            com.mbridge.msdk.mbsignalcommon.windvane.f.a().a((WebView) d.this.f, "onFeedbackAlertStatusNotify", Base64.encodeToString(str.getBytes(), 2));
        }

        public void a(String str) {
            String str2;
            d.this.d.onResume();
            try {
                JSONObject jSONObject = new JSONObject();
                if (com.mbridge.msdk.foundation.controller.c.m().d() != null) {
                    jSONObject.put("status", 2);
                }
                str2 = jSONObject.toString();
            } catch (Throwable th) {
                o0.b("BannerShowManager", th.getMessage(), th);
                str2 = "";
            }
            com.mbridge.msdk.mbsignalcommon.windvane.f.a().a((WebView) d.this.f, "onFeedbackAlertStatusNotify", Base64.encodeToString(str2.getBytes(), 2));
        }
    }

    public void a(boolean z2, int i2) {
        this.x = i2;
        if (i2 != 0) {
            this.f5686b = z2;
            return;
        }
        com.mbridge.msdk.setting.l e2 = com.mbridge.msdk.setting.h.b().e(com.mbridge.msdk.foundation.controller.c.m().b(), this.p);
        if (e2 != null) {
            boolean z3 = true;
            if (e2.g() != 1) {
                z3 = false;
            }
            this.f5686b = z3;
        }
    }

    public int c() {
        return this.w;
    }

    private CampaignEx a(CampaignUnit campaignUnit) {
        if (campaignUnit != null) {
            ArrayList<CampaignEx> ads = campaignUnit.getAds();
            this.u = ads;
            if (ads != null && ads.size() > 0) {
                return this.u.get(0);
            }
        }
        return null;
    }

    private String a(CampaignEx campaignEx) {
        if (campaignEx == null) {
            return "";
        }
        try {
            String bannerUrl = campaignEx.getBannerUrl();
            if (!TextUtils.isEmpty(bannerUrl)) {
                return bannerUrl;
            }
            String bannerHtml = campaignEx.getBannerHtml();
            File file = new File(bannerHtml);
            if (!file.exists() || !file.isFile() || !file.canRead()) {
                return bannerHtml;
            }
            return "file:////" + bannerHtml;
        } catch (Throwable th) {
            o0.b("BannerShowManager", th.getMessage());
            return "";
        }
    }

    /* access modifiers changed from: private */
    public void b() {
        k();
        MBBannerWebView mBBannerWebView = this.f;
        if (!(mBBannerWebView == null || mBBannerWebView.getParent() == null)) {
            this.d.removeView(this.f);
        }
        ImageView imageView = this.e;
        if (!(imageView == null || imageView.getParent() == null)) {
            this.e.setVisibility(8);
            this.d.removeView(this.e);
        }
        ImageView imageView2 = this.g;
        if (!(imageView2 == null || imageView2.getParent() == null)) {
            this.d.removeView(this.g);
            this.g.setVisibility(8);
        }
        com.mbridge.msdk.foundation.feedback.b.b().d(this.p);
        ImageView imageView3 = this.h;
        if (!(imageView3 == null || imageView3.getParent() == null)) {
            this.d.removeView(this.h);
            this.h.setVisibility(8);
        }
        BannerUtils.inserCloseId(this.p, this.u);
        j();
        com.mbridge.msdk.mbbanner.common.listener.c cVar = this.a;
        if (cVar != null) {
            cVar.b();
        }
        i();
    }

    /* access modifiers changed from: private */
    public void a(com.mbridge.msdk.foundation.error.b bVar) {
        if (this.c != null && !d()) {
            this.C.removeCallbacks(this.D);
            com.mbridge.msdk.mbbanner.common.listener.c cVar = this.a;
            if (cVar != null) {
                cVar.a(bVar);
            }
        }
    }

    private boolean a() {
        if (this.d == null) {
            return false;
        }
        CampaignEx campaignEx = this.c;
        if (b1.a((View) this.d, campaignEx != null ? campaignEx.getImpReportType() : 0) || this.n) {
            return false;
        }
        return true;
    }

    private void a(CampaignEx campaignEx, Context context, String str) {
        if (!TextUtils.isEmpty(campaignEx.getImpressionURL())) {
            new Thread(new b(context, campaignEx)).start();
            com.mbridge.msdk.click.a.a(context, campaignEx, str, campaignEx.getImpressionURL(), false, true, com.mbridge.msdk.click.retry.a.m);
        }
        if (!TextUtils.isEmpty(str) && campaignEx.getNativeVideoTracking() != null && campaignEx.getNativeVideoTracking().k() != null) {
            com.mbridge.msdk.click.a.a(context, campaignEx, str, campaignEx.getNativeVideoTracking().k(), false, false);
        }
    }

    public void b(boolean z2) {
        this.i = z2;
        p();
    }

    public void a(int i2, int i3, int i4, int i5) {
        if (i2 != i4 || i3 != i5) {
            com.mbridge.msdk.mbbanner.common.communication.a.a((WebView) this.f, i2, i3);
        }
    }

    private void a(boolean z2) {
        if (this.d != null) {
            FeedBackButton a2 = com.mbridge.msdk.foundation.feedback.b.b().a(this.p);
            if (com.mbridge.msdk.foundation.feedback.b.b().a() && z2 && a2 != null) {
                ViewGroup viewGroup = (ViewGroup) a2.getParent();
                if (viewGroup != null) {
                    viewGroup.removeView(a2);
                }
                a2.setVisibility(0);
                RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) a2.getLayoutParams();
                if (layoutParams == null) {
                    layoutParams = new RelativeLayout.LayoutParams(com.mbridge.msdk.foundation.feedback.b.e, com.mbridge.msdk.foundation.feedback.b.d);
                }
                layoutParams.addRule(12);
                a2.setLayoutParams(layoutParams);
                this.d.addView(a2);
            }
            com.mbridge.msdk.foundation.feedback.b.b().a(this.p, (com.mbridge.msdk.foundation.feedback.a) new C0188d());
            this.c.setCampaignUnitId(this.p);
            com.mbridge.msdk.foundation.feedback.b.b().a(this.p, this.c);
        }
    }

    private void b(CampaignEx campaignEx) {
        if (campaignEx != null) {
            a(campaignEx, com.mbridge.msdk.foundation.controller.c.m().d(), this.p);
            b(campaignEx, com.mbridge.msdk.foundation.controller.c.m().d(), this.p);
            c(campaignEx, com.mbridge.msdk.foundation.controller.c.m().d(), this.p);
        }
    }

    private void b(CampaignEx campaignEx, Context context, String str) {
        if (campaignEx != null) {
            try {
                if (!TextUtils.isEmpty(campaignEx.getOnlyImpressionURL())) {
                    com.mbridge.msdk.click.a.a(context, campaignEx, str, campaignEx.getOnlyImpressionURL(), false, true, com.mbridge.msdk.click.retry.a.n);
                }
            } catch (Throwable th) {
                o0.b("BannerShowManager", th.getMessage());
            }
        }
    }

    public void a(String str) {
        this.r = str;
    }

    /* access modifiers changed from: private */
    public void a(String str, int i2) {
        try {
            CampaignEx campaignEx = this.c;
            if (campaignEx != null) {
                com.mbridge.msdk.foundation.same.report.metrics.c a2 = com.mbridge.msdk.mbbanner.common.report.a.a(this.p, campaignEx.getLocalRequestId());
                a2.g(this.w);
                com.mbridge.msdk.foundation.same.report.metrics.e eVar = new com.mbridge.msdk.foundation.same.report.metrics.e();
                eVar.a("result", Integer.valueOf(i2));
                if (TextUtils.isEmpty(str)) {
                    str = "";
                }
                eVar.a("reason", str);
                a2.d(TextUtils.isEmpty(this.c.getBannerUrl()) ? 2 : 1);
                com.mbridge.msdk.mbbanner.common.report.a.a("2000068", a2, eVar);
            }
        } catch (Throwable th) {
            o0.b("BannerShowManager", th.getMessage());
        }
    }
}
