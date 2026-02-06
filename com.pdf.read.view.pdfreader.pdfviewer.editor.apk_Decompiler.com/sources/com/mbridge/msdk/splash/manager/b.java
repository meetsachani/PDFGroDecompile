package com.mbridge.msdk.splash.manager;

import android.content.Context;
import android.graphics.drawable.BitmapDrawable;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.Base64;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.iab.omid.library.mmadbridge.adsession.AdEvents;
import com.iab.omid.library.mmadbridge.adsession.AdSession;
import com.iab.omid.library.mmadbridge.adsession.FriendlyObstructionPurpose;
import com.mbridge.msdk.click.j;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.g0;
import com.mbridge.msdk.foundation.tools.o0;
import com.mbridge.msdk.foundation.tools.s0;
import com.mbridge.msdk.foundation.tools.t0;
import com.mbridge.msdk.out.Campaign;
import com.mbridge.msdk.out.MBridgeIds;
import com.mbridge.msdk.splash.view.MBSplashView;
import com.mbridge.msdk.splash.view.MBSplashWebview;
import com.mbridge.msdk.widget.FeedBackButton;
import java.util.ArrayList;
import java.util.List;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7;
import org.json.JSONObject;

public class b {
    protected final String a = "SplashShowManager";
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public CampaignEx f5857b;
    protected MBSplashView c;
    protected com.mbridge.msdk.splash.middle.d d;
    protected com.mbridge.msdk.click.a e;
    /* access modifiers changed from: private */
    public boolean f;
    private TextView g;
    private View h;
    protected String i;
    private String j;
    protected MBridgeIds k;
    protected int l = 5;
    protected String m = "点击跳过|";
    protected String n = "点击跳过|";
    protected String o = "秒";
    protected String p = "秒后自动关闭";
    protected boolean q;
    /* access modifiers changed from: private */
    public boolean r;
    protected Context s;
    protected boolean t = true;
    private ImageView u;
    private h v;
    /* access modifiers changed from: private */
    public AdSession w;
    private View.OnClickListener x = new a();
    public Handler y = new C0227b(Looper.getMainLooper());
    protected j z = new d();

    public class a implements View.OnClickListener {
        public a() {
        }

        public void onClick(View view) {
            if (b.this.f) {
                b.this.b(1);
                b.this.d(-1);
            }
        }
    }

    /* renamed from: com.mbridge.msdk.splash.manager.b$b  reason: collision with other inner class name */
    public class C0227b extends Handler {
        public C0227b(Looper looper) {
            super(looper);
        }

        public void handleMessage(@NonNull Message message) {
            MBSplashView mBSplashView;
            MBSplashWebview splashWebview;
            super.handleMessage(message);
            int i = message.what;
            if (i == 1) {
                if (!b.this.r) {
                    b.this.i();
                }
                b bVar = b.this;
                if (bVar.l > 0) {
                    if (!com.mbridge.msdk.foundation.feedback.b.f) {
                        b bVar2 = b.this;
                        if (!bVar2.q) {
                            int i2 = bVar2.l - 1;
                            bVar2.l = i2;
                            bVar2.d(i2);
                            b bVar3 = b.this;
                            if (!bVar3.t) {
                                bVar3.g();
                            }
                            b.this.y.removeMessages(1);
                            sendEmptyMessageDelayed(1, 1000);
                            return;
                        }
                    }
                    b.this.f();
                    b.this.y.removeMessages(1);
                    sendEmptyMessageDelayed(1, 1000);
                    return;
                }
                bVar.b(2);
            } else if (i == 2 && b.this.f5857b != null && b.this.f5857b.isActiveOm() && (mBSplashView = b.this.c) != null && (splashWebview = mBSplashView.getSplashWebview()) != null) {
                try {
                    AdSession unused = b.this.w = splashWebview.getAdSession();
                    if (b.this.w != null) {
                        AdEvents createAdEvents = AdEvents.createAdEvents(b.this.w);
                        createAdEvents.loaded();
                        createAdEvents.impressionOccurred();
                    }
                    o0.a("OMSDK", "adSession.impressionOccurred()");
                } catch (Throwable th) {
                    o0.a("OMSDK", th.getMessage());
                    if (b.this.f5857b != null) {
                        new com.mbridge.msdk.foundation.same.report.h(splashWebview.getContext()).a(b.this.f5857b.getRequestId(), b.this.f5857b.getRequestIdNotice(), b.this.f5857b.getId(), b.this.i, OooOOO0.OooO0o0(th, new StringBuilder("fetch OM failed, exception")));
                    }
                }
            }
        }
    }

    public class d implements j {
        public d() {
        }

        public void onFinishRedirection(Campaign campaign, String str) {
            if (campaign != null) {
                s0.a(campaign, b.this.c);
            }
        }

        public void onRedirectionFailed(Campaign campaign, String str) {
            if (campaign != null) {
                s0.a(campaign, b.this.c);
            }
        }

        public void onStartRedirection(Campaign campaign, String str) {
            s0.b(campaign, b.this.c);
        }
    }

    public class e implements Runnable {
        final /* synthetic */ int a;

        public e(int i) {
            this.a = i;
        }

        public void run() {
            b.this.a(this.a);
        }
    }

    public class f implements Runnable {
        final /* synthetic */ Context a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ CampaignEx f5859b;

        public f(Context context, CampaignEx campaignEx) {
            this.a = context;
            this.f5859b = campaignEx;
        }

        public void run() {
            try {
                com.mbridge.msdk.foundation.db.j.a((com.mbridge.msdk.foundation.db.f) com.mbridge.msdk.foundation.db.g.a(this.a)).b(this.f5859b.getId());
            } catch (Exception unused) {
                o0.b("SplashShowManager", "campain can't insert db");
            }
        }
    }

    public class g implements com.mbridge.msdk.foundation.feedback.a {
        public g() {
        }

        public void a() {
            b.this.f();
        }

        public void close() {
            b.this.g();
        }

        public void a(String str) {
            b.this.g();
        }
    }

    public class h implements com.mbridge.msdk.splash.middle.a {
        private h() {
        }

        public void a(CampaignEx campaignEx) {
            b.this.b(campaignEx, false, "");
        }

        public void close() {
            b.this.b(1);
        }

        public void toggleCloseBtn(int i) {
            MBSplashView mBSplashView = b.this.c;
            if (mBSplashView != null) {
                mBSplashView.changeCloseBtnState(i);
            }
        }

        public void triggerCloseBtn(Object obj, String str) {
            b.this.b(1);
        }

        public /* synthetic */ h(b bVar, a aVar) {
            this();
        }

        public void a(int i) {
            o0.b("SplashShowManager", "resetCountdown" + i);
            b bVar = b.this;
            bVar.l = i;
            bVar.y.removeMessages(1);
            b.this.y.sendEmptyMessageDelayed(1, 1000);
        }

        public void a(boolean z) {
            if (z) {
                b.this.y.removeMessages(1);
            }
        }

        public void a(boolean z, String str) {
            try {
                if (b.this.d == null) {
                    return;
                }
                if (TextUtils.isEmpty(str)) {
                    b bVar = b.this;
                    bVar.d.a(bVar.k);
                    return;
                }
                CampaignEx parseCampaignWithBackData = CampaignEx.parseCampaignWithBackData(CampaignEx.campaignToJsonObject(b.this.f5857b));
                parseCampaignWithBackData.setClickTempSource(2);
                parseCampaignWithBackData.setClickType(2);
                parseCampaignWithBackData.setTriggerClickSource(2);
                parseCampaignWithBackData.setClickURL(str);
                b.this.b(parseCampaignWithBackData, true, str);
            } catch (Exception e) {
                o0.b("SplashShowManager", e.getMessage());
            }
        }

        public void a(int i, int i2) {
            if (i == 1) {
                b.this.y.removeMessages(1);
            }
            if (i == 2) {
                b bVar = b.this;
                bVar.l = i2;
                bVar.y.removeMessages(1);
                b.this.y.sendEmptyMessageDelayed(1, 1000);
            }
        }
    }

    public b(Context context, String str, String str2) {
        this.i = str2;
        this.j = str;
        this.k = new MBridgeIds(str, str2);
        this.s = context;
        if (this.g == null) {
            TextView textView = new TextView(context);
            this.g = textView;
            textView.setGravity(1);
            this.g.setTextIsSelectable(false);
            this.g.setPadding(t0.a(context, 5.0f), t0.a(context, 5.0f), t0.a(context, 5.0f), t0.a(context, 5.0f));
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.g.getLayoutParams();
            this.g.setLayoutParams(layoutParams == null ? new RelativeLayout.LayoutParams(t0.a(context, 100.0f), t0.a(context, 50.0f)) : layoutParams);
            e();
        }
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:35:0x0080, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public synchronized void i() {
        /*
            r3 = this;
            monitor-enter(r3)
            com.mbridge.msdk.foundation.entity.CampaignEx r0 = r3.f5857b     // Catch:{ all -> 0x0038 }
            if (r0 != 0) goto L_0x0007
            monitor-exit(r3)
            return
        L_0x0007:
            r0 = 1
            r3.r = r0     // Catch:{ all -> 0x0038 }
            com.mbridge.msdk.splash.middle.d r0 = r3.d     // Catch:{ all -> 0x0038 }
            if (r0 == 0) goto L_0x0053
            com.mbridge.msdk.splash.view.MBSplashView r0 = r3.c     // Catch:{ all -> 0x0038 }
            if (r0 == 0) goto L_0x0053
            android.content.Context r0 = r0.getContext()     // Catch:{ all -> 0x0038 }
            if (r0 == 0) goto L_0x003a
            com.mbridge.msdk.splash.view.MBSplashView r0 = r3.c     // Catch:{ all -> 0x0038 }
            android.content.Context r0 = r0.getContext()     // Catch:{ all -> 0x0038 }
            boolean r0 = r0 instanceof android.app.Activity     // Catch:{ all -> 0x0038 }
            if (r0 == 0) goto L_0x003a
            com.mbridge.msdk.splash.view.MBSplashView r0 = r3.c     // Catch:{ all -> 0x0038 }
            android.content.Context r0 = r0.getContext()     // Catch:{ all -> 0x0038 }
            android.app.Activity r0 = (android.app.Activity) r0     // Catch:{ all -> 0x0038 }
            boolean r0 = r0.isFinishing()     // Catch:{ all -> 0x0038 }
            if (r0 == 0) goto L_0x003a
            java.lang.String r0 = "SplashShowManager"
            java.lang.String r1 = "Activity is finishing"
            com.mbridge.msdk.foundation.tools.o0.a((java.lang.String) r0, (java.lang.String) r1)     // Catch:{ all -> 0x0038 }
            goto L_0x003a
        L_0x0038:
            r0 = move-exception
            goto L_0x0081
        L_0x003a:
            com.mbridge.msdk.splash.view.MBSplashView r0 = r3.c     // Catch:{ all -> 0x0038 }
            boolean r0 = r0.isShown()     // Catch:{ all -> 0x0038 }
            if (r0 == 0) goto L_0x004a
            com.mbridge.msdk.splash.middle.d r0 = r3.d     // Catch:{ all -> 0x0038 }
            com.mbridge.msdk.out.MBridgeIds r1 = r3.k     // Catch:{ all -> 0x0038 }
            r0.b(r1)     // Catch:{ all -> 0x0038 }
            goto L_0x0053
        L_0x004a:
            com.mbridge.msdk.splash.middle.d r0 = r3.d     // Catch:{ all -> 0x0038 }
            com.mbridge.msdk.out.MBridgeIds r1 = r3.k     // Catch:{ all -> 0x0038 }
            java.lang.String r2 = "SplashView or container is not visibility"
            r0.a((com.mbridge.msdk.out.MBridgeIds) r1, (java.lang.String) r2)     // Catch:{ all -> 0x0038 }
        L_0x0053:
            com.mbridge.msdk.foundation.entity.CampaignEx r0 = r3.f5857b     // Catch:{ all -> 0x0038 }
            boolean r0 = r0.isReport()     // Catch:{ all -> 0x0038 }
            if (r0 != 0) goto L_0x007f
            com.mbridge.msdk.splash.view.MBSplashView r0 = r3.c     // Catch:{ all -> 0x0038 }
            if (r0 == 0) goto L_0x006b
            boolean r0 = r0.isDynamicView()     // Catch:{ all -> 0x0038 }
            if (r0 != 0) goto L_0x006b
            com.mbridge.msdk.foundation.entity.CampaignEx r0 = r3.f5857b     // Catch:{ all -> 0x0038 }
            r3.b((com.mbridge.msdk.foundation.entity.CampaignEx) r0)     // Catch:{ all -> 0x0038 }
            goto L_0x0070
        L_0x006b:
            com.mbridge.msdk.foundation.entity.CampaignEx r0 = r3.f5857b     // Catch:{ all -> 0x0038 }
            r3.a((com.mbridge.msdk.foundation.entity.CampaignEx) r0)     // Catch:{ all -> 0x0038 }
        L_0x0070:
            com.mbridge.msdk.foundation.controller.c r0 = com.mbridge.msdk.foundation.controller.c.m()     // Catch:{ all -> 0x0038 }
            android.content.Context r0 = r0.d()     // Catch:{ all -> 0x0038 }
            com.mbridge.msdk.foundation.entity.CampaignEx r1 = r3.f5857b     // Catch:{ all -> 0x0038 }
            java.lang.String r2 = r3.i     // Catch:{ all -> 0x0038 }
            com.mbridge.msdk.splash.report.a.a((android.content.Context) r0, (com.mbridge.msdk.foundation.entity.CampaignEx) r1, (java.lang.String) r2)     // Catch:{ all -> 0x0038 }
        L_0x007f:
            monitor-exit(r3)
            return
        L_0x0081:
            monitor-exit(r3)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.splash.manager.b.i():void");
    }

    private void j() {
        String str;
        if (this.f) {
            str = this.n + this.l + this.o;
        } else {
            str = this.l + this.p;
        }
        this.g.setText(str);
    }

    public void b(CampaignEx campaignEx, boolean z2, String str) {
        throw null;
    }

    public void f() {
        Handler handler;
        this.t = false;
        if (!(this.c == null || this.l <= 0 || (handler = this.y) == null)) {
            handler.removeMessages(1);
        }
        MBSplashView mBSplashView = this.c;
        if (mBSplashView != null) {
            mBSplashView.onPause();
            MBSplashWebview splashWebview = this.c.getSplashWebview();
            if (splashWebview != null && !splashWebview.isDestoryed()) {
                com.mbridge.msdk.splash.signal.c.a(splashWebview, "onSystemPause", "");
            }
        }
    }

    public void g() {
        MBSplashView mBSplashView;
        Handler handler;
        this.t = true;
        if (!(this.c == null || this.l <= 0 || (handler = this.y) == null)) {
            handler.removeMessages(1);
            this.y.sendEmptyMessageDelayed(1, 1000);
        }
        if (!com.mbridge.msdk.foundation.feedback.b.f && (mBSplashView = this.c) != null) {
            mBSplashView.onResume();
            MBSplashWebview splashWebview = this.c.getSplashWebview();
            if (splashWebview != null && !splashWebview.isDestoryed()) {
                com.mbridge.msdk.splash.signal.c.a(splashWebview, "onSystemPause", "");
            }
        }
    }

    public void h() {
        if (this.d != null) {
            this.d = null;
        }
        if (this.v != null) {
            this.v = null;
        }
        if (this.x != null) {
            this.x = null;
        }
        MBSplashView mBSplashView = this.c;
        if (mBSplashView != null) {
            mBSplashView.destroy();
        }
        com.mbridge.msdk.foundation.feedback.b.b().d(this.i);
    }

    private void e() {
        Context d2 = com.mbridge.msdk.foundation.controller.c.m().d();
        if (d2 != null) {
            String h2 = com.mbridge.msdk.foundation.controller.c.m().h();
            int identifier = d2.getResources().getIdentifier("mbridge_splash_count_time_can_skip", "string", h2);
            int identifier2 = d2.getResources().getIdentifier("mbridge_splash_count_time_can_skip_not", "string", h2);
            int identifier3 = d2.getResources().getIdentifier("mbridge_splash_count_time_can_skip_s", "string", h2);
            this.n = d2.getResources().getString(identifier);
            String string = d2.getResources().getString(identifier2);
            this.p = string;
            this.m = string;
            this.o = d2.getResources().getString(identifier3);
            this.g.setBackgroundResource(d2.getResources().getIdentifier("mbridge_splash_close_bg", "drawable", com.mbridge.msdk.foundation.controller.c.m().h()));
            this.g.setTextColor(d2.getResources().getColor(d2.getResources().getIdentifier("mbridge_splash_count_time_skip_text_color", "color", h2)));
        }
    }

    public void c(int i2) {
        this.l = i2;
    }

    public String d() {
        CampaignEx campaignEx = this.f5857b;
        if (campaignEx == null || campaignEx.getRequestId() == null) {
            return "";
        }
        return this.f5857b.getRequestId();
    }

    public String c() {
        ArrayList arrayList = new ArrayList();
        CampaignEx campaignEx = this.f5857b;
        if (campaignEx != null) {
            arrayList.add(campaignEx);
        }
        return com.mbridge.msdk.foundation.same.c.b((List<CampaignEx>) arrayList);
    }

    private void b(CampaignEx campaignEx) {
        if (!campaignEx.isHasMBTplMark()) {
            a(campaignEx, com.mbridge.msdk.foundation.controller.c.m().d(), this.i);
            campaignEx.setReport(true);
            com.mbridge.msdk.foundation.same.buffer.b.a(this.i, campaignEx, "splash");
            b(campaignEx, com.mbridge.msdk.foundation.controller.c.m().d(), this.i);
            c(campaignEx, com.mbridge.msdk.foundation.controller.c.m().d(), this.i);
        }
    }

    public void a(com.mbridge.msdk.splash.middle.d dVar) {
        this.d = dVar;
    }

    /* access modifiers changed from: private */
    public void d(int i2) {
        MBSplashView mBSplashView = this.c;
        if (mBSplashView != null) {
            mBSplashView.updateCountdown(i2);
            if (this.c.getSplashSignalCommunicationImpl() != null) {
                this.c.getSplashSignalCommunicationImpl().c(i2);
            }
        }
        if (i2 < 0) {
            this.l = i2;
            return;
        }
        com.mbridge.msdk.splash.middle.d dVar = this.d;
        if (dVar != null) {
            dVar.a(this.k, (long) (i2 * 1000));
        }
        if (this.h == null) {
            j();
        }
    }

    public void a(ViewGroup viewGroup) {
        if (viewGroup != null) {
            viewGroup.setOnClickListener(this.x);
        }
        this.h = viewGroup;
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
                o0.b("SplashShowManager", th.getMessage());
            }
        }
    }

    public void a(CampaignEx campaignEx, MBSplashView mBSplashView) {
        MBSplashWebview splashWebview;
        a(this.f);
        this.f5857b = campaignEx;
        this.c = mBSplashView;
        com.mbridge.msdk.splash.signal.b splashSignalCommunicationImpl = mBSplashView.getSplashSignalCommunicationImpl();
        if (splashSignalCommunicationImpl == null) {
            splashSignalCommunicationImpl = new com.mbridge.msdk.splash.signal.b(mBSplashView.getContext(), this.j, this.i);
            ArrayList arrayList = new ArrayList();
            arrayList.add(campaignEx);
            splashSignalCommunicationImpl.a((List<CampaignEx>) arrayList);
        }
        splashSignalCommunicationImpl.b(this.l);
        splashSignalCommunicationImpl.a(this.f ? 1 : 0);
        if (this.v == null) {
            this.v = new h(this, (a) null);
        }
        splashSignalCommunicationImpl.a((com.mbridge.msdk.splash.middle.a) this.v);
        mBSplashView.setSplashSignalCommunicationImpl(splashSignalCommunicationImpl);
        boolean isHasMBTplMark = campaignEx.isHasMBTplMark();
        View view = this.h;
        if (view == null) {
            if (isHasMBTplMark) {
                this.g.setVisibility(8);
            }
            j();
            a((View) this.g);
            mBSplashView.setCloseView(this.g);
        } else {
            if (isHasMBTplMark) {
                view.setVisibility(8);
            }
            a(this.h);
            mBSplashView.setCloseView(this.h);
        }
        mBSplashView.show();
        CampaignEx campaignEx2 = this.f5857b;
        if (!(campaignEx2 == null || !campaignEx2.isActiveOm() || (splashWebview = mBSplashView.getSplashWebview()) == null)) {
            try {
                AdSession a2 = com.mbridge.msdk.omsdk.b.a(com.mbridge.msdk.foundation.controller.c.m().d(), (WebView) splashWebview, splashWebview.getUrl(), this.f5857b);
                this.w = a2;
                if (a2 != null) {
                    splashWebview.setAdSession(a2);
                    this.w.registerAdView(splashWebview);
                    this.w.start();
                }
                o0.a("OMSDK", "adSession.start()");
            } catch (Throwable th) {
                o0.a("OMSDK", th.getMessage());
                CampaignEx campaignEx3 = this.f5857b;
                if (campaignEx3 != null) {
                    new com.mbridge.msdk.foundation.same.report.h(splashWebview.getContext()).a(campaignEx3.getRequestId(), this.f5857b.getRequestIdNotice(), this.f5857b.getId(), this.i, OooOOO0.OooO0o0(th, new StringBuilder("fetch OM failed, exception")));
                }
            }
        }
        d.b(this.i);
        this.y.removeMessages(1);
        this.y.sendEmptyMessageDelayed(1, 1000);
        this.y.sendEmptyMessageDelayed(2, 1000);
        b();
        if (!this.f5857b.isMraid()) {
            a();
        }
        com.mbridge.msdk.click.c.a(com.mbridge.msdk.foundation.controller.c.m().d(), this.f5857b.getMaitve(), this.f5857b.getMaitve_src());
        try {
            BitmapDrawable a3 = com.mbridge.msdk.foundation.controller.c.m().a(this.i, this.f5857b.getAdType());
            if (a3 != null) {
                if (this.u == null) {
                    this.u = new ImageView(com.mbridge.msdk.foundation.controller.c.m().d());
                }
                if (this.u.getVisibility() != 0) {
                    this.u.setVisibility(0);
                }
                t0.a(this.u, a3, mBSplashView.getResources().getDisplayMetrics());
                if (this.u.getParent() == null) {
                    mBSplashView.addView(this.u, new ViewGroup.LayoutParams(-1, -1));
                }
                AdSession adSession = this.w;
                if (adSession != null) {
                    adSession.addFriendlyObstruction(this.u, FriendlyObstructionPurpose.OTHER, (String) null);
                }
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public class c implements com.mbridge.msdk.foundation.feedback.a {
        public c() {
        }

        public void a() {
            String str;
            b.this.f();
            try {
                JSONObject jSONObject = new JSONObject();
                if (com.mbridge.msdk.foundation.controller.c.m().d() != null) {
                    jSONObject.put("status", 1);
                }
                str = jSONObject.toString();
            } catch (Throwable th) {
                o0.b("SplashShowManager", th.getMessage(), th);
                str = "";
            }
            com.mbridge.msdk.mbsignalcommon.windvane.f.a().a((WebView) b.this.c.getSplashWebview(), "onFeedbackAlertStatusNotify", Base64.encodeToString(str.getBytes(), 2));
        }

        public void close() {
            String str;
            b.this.g();
            try {
                JSONObject jSONObject = new JSONObject();
                if (com.mbridge.msdk.foundation.controller.c.m().d() != null) {
                    jSONObject.put("status", 2);
                }
                str = jSONObject.toString();
            } catch (Throwable th) {
                o0.b("SplashShowManager", th.getMessage(), th);
                str = "";
            }
            com.mbridge.msdk.mbsignalcommon.windvane.f.a().a((WebView) b.this.c.getSplashWebview(), "onFeedbackAlertStatusNotify", Base64.encodeToString(str.getBytes(), 2));
        }

        public void a(String str) {
            String str2;
            b.this.g();
            try {
                JSONObject jSONObject = new JSONObject();
                if (com.mbridge.msdk.foundation.controller.c.m().d() != null) {
                    jSONObject.put("status", 2);
                }
                str2 = jSONObject.toString();
            } catch (Throwable th) {
                o0.b("SplashShowManager", th.getMessage(), th);
                str2 = "";
            }
            com.mbridge.msdk.mbsignalcommon.windvane.f.a().a((WebView) b.this.c.getSplashWebview(), "onFeedbackAlertStatusNotify", Base64.encodeToString(str2.getBytes(), 2));
        }
    }

    public void b(int i2) {
        CampaignEx campaignEx;
        MBSplashWebview splashWebview;
        MBSplashView mBSplashView = this.c;
        if (!(mBSplashView == null || (splashWebview = mBSplashView.getSplashWebview()) == null)) {
            splashWebview.finishAdSession();
        }
        if (this.y == null || (campaignEx = this.f5857b) == null || !campaignEx.isActiveOm()) {
            a(i2);
        } else {
            this.y.postDelayed(new e(i2), 1500);
        }
    }

    private void b(CampaignEx campaignEx, Context context, String str) {
        if (campaignEx != null) {
            try {
                if (!TextUtils.isEmpty(campaignEx.getOnlyImpressionURL())) {
                    com.mbridge.msdk.click.a.a(context, campaignEx, str, campaignEx.getOnlyImpressionURL(), false, true, com.mbridge.msdk.click.retry.a.n);
                }
            } catch (Throwable th) {
                o0.b("SplashShowManager", th.getMessage());
            }
        }
    }

    public void b() {
        MBSplashView mBSplashView;
        Context context;
        CampaignEx campaignEx = this.f5857b;
        if (campaignEx != null && campaignEx.getPrivacyButtonTemplateVisibility() == 1 && (mBSplashView = this.c) != null && mBSplashView.getSplashWebview() != null && !this.c.isDynamicView() && this.f5857b.isMraid() && (context = this.c.getContext()) != null) {
            try {
                int a2 = g0.a(context, "mbridge_splash_notice", "drawable");
                int a3 = t0.a(context, 35.0f);
                int a4 = t0.a(context, 9.0f);
                ImageView imageView = new ImageView(context);
                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(a3, a3);
                layoutParams.addRule(9);
                layoutParams.addRule(10);
                layoutParams.setMargins(a4, a4, a4, a4);
                imageView.setScaleType(ImageView.ScaleType.CENTER);
                imageView.setBackgroundResource(a2);
                t0.a(3, imageView, this.f5857b, context, true, new g());
                this.c.addView(imageView);
            } catch (Throwable th) {
                o0.b("SplashShowManager", th.getMessage());
            }
        }
    }

    private void a() {
        RelativeLayout.LayoutParams layoutParams;
        CampaignEx campaignEx = this.f5857b;
        if (campaignEx != null) {
            campaignEx.setCampaignUnitId(this.i);
            com.mbridge.msdk.foundation.feedback.b.b().a(this.i, 3);
            com.mbridge.msdk.foundation.feedback.b.b().a(this.i, this.f5857b);
        }
        if (com.mbridge.msdk.foundation.feedback.b.b().a()) {
            MBSplashView mBSplashView = this.c;
            if (mBSplashView == null || !mBSplashView.isDynamicView()) {
                com.mbridge.msdk.foundation.feedback.b.b().a(this.i, (com.mbridge.msdk.foundation.feedback.a) new c());
                FeedBackButton a2 = com.mbridge.msdk.foundation.feedback.b.b().a(this.i);
                if (a2 != null) {
                    try {
                        layoutParams = (RelativeLayout.LayoutParams) a2.getLayoutParams();
                    } catch (Exception e2) {
                        e2.printStackTrace();
                        layoutParams = null;
                    }
                    if (layoutParams == null) {
                        layoutParams = new RelativeLayout.LayoutParams(com.mbridge.msdk.foundation.feedback.b.e, com.mbridge.msdk.foundation.feedback.b.d);
                    }
                    layoutParams.topMargin = C5436HISPj7KHQ7.HISPj7KHQ7(10.0f);
                    layoutParams.leftMargin = C5436HISPj7KHQ7.HISPj7KHQ7(10.0f);
                    ViewGroup viewGroup = (ViewGroup) a2.getParent();
                    if (viewGroup != null) {
                        viewGroup.removeView(a2);
                    }
                    MBSplashView mBSplashView2 = this.c;
                    if (mBSplashView2 != null) {
                        mBSplashView2.addView(a2, layoutParams);
                    }
                }
            }
        }
    }

    private void a(CampaignEx campaignEx) {
        b(campaignEx, com.mbridge.msdk.foundation.controller.c.m().d(), this.i);
        a(campaignEx, com.mbridge.msdk.foundation.controller.c.m().d(), this.i);
        c(campaignEx, com.mbridge.msdk.foundation.controller.c.m().d(), this.i);
        campaignEx.setReport(true);
        com.mbridge.msdk.foundation.same.buffer.b.a(this.i, campaignEx, "splash");
    }

    public void a(boolean z2) {
        this.f = z2;
        if (z2) {
            this.m = this.n;
        } else {
            this.m = this.p;
        }
    }

    public void a(CampaignEx campaignEx, boolean z2, String str) {
        if (this.e == null) {
            com.mbridge.msdk.click.a aVar = new com.mbridge.msdk.click.a(com.mbridge.msdk.foundation.controller.c.m().d(), this.i);
            this.e = aVar;
            aVar.a(this.z);
        }
        campaignEx.setCampaignUnitId(this.i);
        this.e.a(campaignEx);
        if (!this.f5857b.isReportClick()) {
            this.f5857b.setReportClick(true);
            com.mbridge.msdk.splash.report.a.a(com.mbridge.msdk.foundation.controller.c.m().d(), campaignEx);
        }
        com.mbridge.msdk.splash.middle.d dVar = this.d;
        if (dVar != null) {
            dVar.a(this.k);
            b(3);
        }
        if (z2 && !TextUtils.isEmpty(str)) {
            com.mbridge.msdk.splash.report.a.a(campaignEx, this.i, str);
        }
    }

    private void a(View view) {
        if (view != null) {
            view.setOnClickListener(this.x);
        }
    }

    /* access modifiers changed from: private */
    public void a(int i2) {
        MBSplashView mBSplashView;
        try {
            com.mbridge.msdk.splash.middle.d dVar = this.d;
            if (dVar != null) {
                dVar.a(this.k, i2);
                this.d = null;
                com.mbridge.msdk.splash.report.a.a(this.i, this.f5857b);
            }
            ImageView imageView = this.u;
            if (!(imageView == null || imageView.getParent() == null || (mBSplashView = this.c) == null)) {
                mBSplashView.removeView(this.u);
                this.u.setVisibility(8);
            }
            this.r = false;
            com.mbridge.msdk.splash.report.a.a(this.i, i2, this.f5857b);
            Handler handler = this.y;
            if (handler != null) {
                handler.removeCallbacksAndMessages((Object) null);
            }
        } catch (Exception e2) {
            o0.b("SplashShowManager", e2.getMessage());
        }
    }

    private void a(CampaignEx campaignEx, Context context, String str) {
        com.mbridge.msdk.foundation.controller.c.m().a(context);
        if (!TextUtils.isEmpty(campaignEx.getImpressionURL())) {
            new Thread(new f(context, campaignEx)).start();
            com.mbridge.msdk.click.a.a(context, campaignEx, str, campaignEx.getImpressionURL(), false, true, com.mbridge.msdk.click.retry.a.m);
        }
        if (!TextUtils.isEmpty(str) && campaignEx.getNativeVideoTracking() != null && campaignEx.getNativeVideoTracking().k() != null) {
            com.mbridge.msdk.click.a.a(context, campaignEx, str, campaignEx.getNativeVideoTracking().k(), false, false);
        }
    }
}
