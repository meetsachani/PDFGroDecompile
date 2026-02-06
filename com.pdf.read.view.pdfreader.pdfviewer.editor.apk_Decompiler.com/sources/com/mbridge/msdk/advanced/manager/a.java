package com.mbridge.msdk.advanced.manager;

import android.content.Context;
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
import androidx.annotation.NonNull;
import com.iab.omid.library.mmadbridge.adsession.AdEvents;
import com.iab.omid.library.mmadbridge.adsession.AdSession;
import com.mbridge.msdk.advanced.view.MBNativeAdvancedView;
import com.mbridge.msdk.advanced.view.MBNativeAdvancedWebview;
import com.mbridge.msdk.foundation.db.g;
import com.mbridge.msdk.foundation.db.j;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.report.h;
import com.mbridge.msdk.foundation.tools.b1;
import com.mbridge.msdk.foundation.tools.o0;
import com.mbridge.msdk.foundation.tools.t0;
import com.mbridge.msdk.out.MBridgeIds;
import com.mbridge.msdk.widget.FeedBackButton;
import java.util.ArrayList;
import java.util.List;
import oOOO0O0O.o000ooo0.OooOOO0;
import org.json.JSONObject;

public class a {
    /* access modifiers changed from: private */
    public String a = "NativeAdvancedShowManager";

    /* renamed from: b  reason: collision with root package name */
    protected CampaignEx f5399b;
    protected MBNativeAdvancedView c;
    protected com.mbridge.msdk.advanced.middle.d d;
    protected com.mbridge.msdk.click.a e;
    private com.mbridge.msdk.advanced.middle.c f;
    /* access modifiers changed from: private */
    public boolean g;
    /* access modifiers changed from: private */
    public int h = -1;
    private ImageView i;
    protected String j;
    private String k;
    protected MBridgeIds l;
    /* access modifiers changed from: private */
    public boolean m;
    private View.OnClickListener n = new C0154a();
    public Handler o = new b(Looper.getMainLooper());
    private com.mbridge.msdk.advanced.middle.a p = new c();

    /* renamed from: com.mbridge.msdk.advanced.manager.a$a  reason: collision with other inner class name */
    public class C0154a implements View.OnClickListener {
        public C0154a() {
        }

        public void onClick(View view) {
            if (a.this.g) {
                a.this.a(1);
            }
        }
    }

    public class b extends Handler {
        public b(Looper looper) {
            super(looper);
        }

        public void handleMessage(@NonNull Message message) {
            CampaignEx campaignEx;
            MBNativeAdvancedView mBNativeAdvancedView;
            MBNativeAdvancedWebview advancedNativeWebview;
            super.handleMessage(message);
            if (message.what == 2 && (campaignEx = a.this.f5399b) != null && campaignEx.isActiveOm() && (mBNativeAdvancedView = a.this.c) != null && (advancedNativeWebview = mBNativeAdvancedView.getAdvancedNativeWebview()) != null) {
                try {
                    AdSession adSession = advancedNativeWebview.getAdSession();
                    if (adSession != null) {
                        AdEvents createAdEvents = AdEvents.createAdEvents(adSession);
                        createAdEvents.loaded();
                        createAdEvents.impressionOccurred();
                        o0.a("OMSDK", "adSession.impressionOccurred()");
                    }
                } catch (Throwable th) {
                    o0.a("OMSDK", th.getMessage());
                    CampaignEx campaignEx2 = a.this.f5399b;
                    if (campaignEx2 != null) {
                        new h(advancedNativeWebview.getContext()).a(campaignEx2.getRequestId(), a.this.f5399b.getRequestIdNotice(), a.this.f5399b.getId(), a.this.j, OooOOO0.OooO0o0(th, new StringBuilder("fetch OM failed, exception")));
                    }
                }
            }
        }
    }

    public class c implements com.mbridge.msdk.advanced.middle.a {
        public c() {
        }

        public void a(CampaignEx campaignEx) {
            a.this.a(campaignEx, false, "");
        }

        public void close() {
            a.this.a(1);
        }

        public void toggleCloseBtn(int i) {
            int unused = a.this.h = i;
            MBNativeAdvancedView mBNativeAdvancedView = a.this.c;
            if (mBNativeAdvancedView != null) {
                mBNativeAdvancedView.changeCloseBtnState(i);
            }
        }

        public void triggerCloseBtn(Object obj, String str) {
            MBNativeAdvancedView mBNativeAdvancedView = a.this.c;
            if (mBNativeAdvancedView != null) {
                mBNativeAdvancedView.setVisibility(8);
            }
            a.this.a(1);
        }

        public void a(int i) {
            String b2 = a.this.a;
            o0.b(b2, "resetCountdown" + i);
        }

        public void a(boolean z) {
            a aVar = a.this;
            if (aVar.d != null) {
                boolean unused = aVar.m = z;
                if (z) {
                    a aVar2 = a.this;
                    aVar2.d.f(aVar2.l);
                    return;
                }
                a aVar3 = a.this;
                aVar3.d.a(aVar3.l);
            }
        }

        public void a(boolean z, String str) {
            try {
                if (a.this.d == null) {
                    return;
                }
                if (TextUtils.isEmpty(str)) {
                    a aVar = a.this;
                    aVar.d.b(aVar.l);
                    a aVar2 = a.this;
                    aVar2.d.d(aVar2.l);
                    return;
                }
                CampaignEx parseCampaignWithBackData = CampaignEx.parseCampaignWithBackData(CampaignEx.campaignToJsonObject(a.this.f5399b));
                parseCampaignWithBackData.setClickTempSource(2);
                parseCampaignWithBackData.setClickType(2);
                parseCampaignWithBackData.setTriggerClickSource(2);
                parseCampaignWithBackData.setClickURL(str);
                a.this.a(parseCampaignWithBackData, z, str);
            } catch (Exception e) {
                o0.b(a.this.a, e.getMessage());
            }
        }
    }

    public class e implements Runnable {
        final /* synthetic */ CampaignEx a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ MBNativeAdvancedView f5401b;

        public e(CampaignEx campaignEx, MBNativeAdvancedView mBNativeAdvancedView) {
            this.a = campaignEx;
            this.f5401b = mBNativeAdvancedView;
        }

        public void run() {
            a.this.a(this.a, this.f5401b, false);
        }
    }

    public class f implements Runnable {
        final /* synthetic */ Context a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ CampaignEx f5402b;

        public f(Context context, CampaignEx campaignEx) {
            this.a = context;
            this.f5402b = campaignEx;
        }

        public void run() {
            try {
                j.a((com.mbridge.msdk.foundation.db.f) g.a(this.a)).b(this.f5402b.getId());
            } catch (Exception unused) {
                o0.b(a.this.a, "campain can't insert db");
            }
        }
    }

    public a(Context context, String str, String str2) {
        this.j = str2;
        this.k = str;
        this.l = new MBridgeIds(str, str2);
        if (this.i == null) {
            ImageView imageView = new ImageView(context);
            this.i = imageView;
            imageView.setPadding(t0.a(context, 2.0f), t0.a(context, 2.0f), t0.a(context, 2.0f), t0.a(context, 2.0f));
            d();
        }
    }

    private void d() {
        Context d2 = com.mbridge.msdk.foundation.controller.c.m().d();
        this.i.setScaleType(ImageView.ScaleType.FIT_XY);
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.i.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new RelativeLayout.LayoutParams(t0.a(d2, 29.0f), t0.a(d2, 16.0f));
        }
        this.i.setLayoutParams(layoutParams);
        this.i.setImageResource(d2.getResources().getIdentifier("mbridge_native_advanced_close_icon", "drawable", com.mbridge.msdk.foundation.controller.c.m().h()));
    }

    private void h() {
        if (!this.f5399b.isReport()) {
            a(this.f5399b);
            com.mbridge.msdk.advanced.report.a.a(com.mbridge.msdk.foundation.controller.c.m().d(), this.f5399b, this.j);
            com.mbridge.msdk.advanced.middle.d dVar = this.d;
            if (dVar != null) {
                dVar.e(this.l);
            }
        }
    }

    private void i() {
        CampaignEx campaignEx;
        MBNativeAdvancedView mBNativeAdvancedView = this.c;
        if (mBNativeAdvancedView != null && (campaignEx = this.f5399b) != null) {
            mBNativeAdvancedView.setAdChoiceCampaign(campaignEx);
        }
    }

    public void a(CampaignEx campaignEx, boolean z, String str) {
        throw null;
    }

    public String c() {
        CampaignEx campaignEx = this.f5399b;
        if (campaignEx == null || campaignEx.getRequestId() == null) {
            return "";
        }
        return this.f5399b.getRequestId();
    }

    public void e() {
        MBNativeAdvancedWebview advancedNativeWebview;
        MBNativeAdvancedView mBNativeAdvancedView = this.c;
        if (mBNativeAdvancedView != null && (advancedNativeWebview = mBNativeAdvancedView.getAdvancedNativeWebview()) != null && !advancedNativeWebview.isDestoryed()) {
            com.mbridge.msdk.mbsignalcommon.windvane.f.a().a((WebView) advancedNativeWebview, "onViewDisappeared", "");
        }
    }

    public void f() {
        MBNativeAdvancedWebview advancedNativeWebview;
        if (this.c != null && !com.mbridge.msdk.foundation.feedback.b.f && (advancedNativeWebview = this.c.getAdvancedNativeWebview()) != null && !advancedNativeWebview.isDestoryed()) {
            com.mbridge.msdk.advanced.signal.a.a(advancedNativeWebview, "onViewAppeared", "");
        }
    }

    public void g() {
        if (this.d != null) {
            this.d = null;
        }
        if (this.p != null) {
            this.p = null;
        }
        if (this.n != null) {
            this.n = null;
        }
        MBNativeAdvancedView mBNativeAdvancedView = this.c;
        if (mBNativeAdvancedView != null) {
            MBNativeAdvancedWebview advancedNativeWebview = mBNativeAdvancedView.getAdvancedNativeWebview();
            if (advancedNativeWebview != null) {
                advancedNativeWebview.finishAdSession();
            }
            this.c.destroy();
        }
        if (this.f != null) {
            this.f = null;
        }
        com.mbridge.msdk.foundation.feedback.b.b().d(this.j);
    }

    public com.mbridge.msdk.advanced.middle.a b() {
        return this.p;
    }

    private void b(CampaignEx campaignEx, Context context, String str) {
        if (campaignEx != null) {
            try {
                if (!TextUtils.isEmpty(campaignEx.getOnlyImpressionURL())) {
                    com.mbridge.msdk.click.a.a(context, campaignEx, str, campaignEx.getOnlyImpressionURL(), false, true, com.mbridge.msdk.click.retry.a.n);
                }
            } catch (Throwable th) {
                o0.b(this.a, th.getMessage());
            }
        }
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
                o0.b(this.a, th.getMessage());
            }
        }
    }

    public void a(com.mbridge.msdk.advanced.middle.c cVar) {
        this.f = cVar;
    }

    public void a(com.mbridge.msdk.advanced.middle.d dVar) {
        this.d = dVar;
    }

    public String a() {
        ArrayList arrayList = new ArrayList();
        CampaignEx campaignEx = this.f5399b;
        if (campaignEx != null) {
            arrayList.add(campaignEx);
        }
        return com.mbridge.msdk.foundation.same.c.b((List<CampaignEx>) arrayList);
    }

    public class d implements com.mbridge.msdk.foundation.feedback.a {
        final /* synthetic */ MBNativeAdvancedView a;

        public d(MBNativeAdvancedView mBNativeAdvancedView) {
            this.a = mBNativeAdvancedView;
        }

        public void a() {
            String str;
            a.this.e();
            try {
                JSONObject jSONObject = new JSONObject();
                if (com.mbridge.msdk.foundation.controller.c.m().d() != null) {
                    jSONObject.put("status", 1);
                }
                str = jSONObject.toString();
            } catch (Throwable th) {
                o0.b(a.this.a, th.getMessage(), th);
                str = "";
            }
            com.mbridge.msdk.mbsignalcommon.windvane.f.a().a((WebView) this.a.getAdvancedNativeWebview(), "onFeedbackAlertStatusNotify", Base64.encodeToString(str.getBytes(), 2));
        }

        public void close() {
            String str;
            a.this.f();
            try {
                JSONObject jSONObject = new JSONObject();
                if (com.mbridge.msdk.foundation.controller.c.m().d() != null) {
                    jSONObject.put("status", 2);
                }
                str = jSONObject.toString();
            } catch (Throwable th) {
                o0.b(a.this.a, th.getMessage(), th);
                str = "";
            }
            com.mbridge.msdk.mbsignalcommon.windvane.f.a().a((WebView) this.a.getAdvancedNativeWebview(), "onFeedbackAlertStatusNotify", Base64.encodeToString(str.getBytes(), 2));
        }

        public void a(String str) {
            String str2;
            a.this.f();
            try {
                JSONObject jSONObject = new JSONObject();
                if (com.mbridge.msdk.foundation.controller.c.m().d() != null) {
                    jSONObject.put("status", 2);
                }
                str2 = jSONObject.toString();
            } catch (Throwable th) {
                o0.b(a.this.a, th.getMessage(), th);
                str2 = "";
            }
            com.mbridge.msdk.mbsignalcommon.windvane.f.a().a((WebView) this.a.getAdvancedNativeWebview(), "onFeedbackAlertStatusNotify", Base64.encodeToString(str2.getBytes(), 2));
        }
    }

    public void a(CampaignEx campaignEx, MBNativeAdvancedView mBNativeAdvancedView, boolean z) {
        MBNativeAdvancedWebview advancedNativeWebview;
        FeedBackButton a2;
        RelativeLayout.LayoutParams layoutParams;
        if (mBNativeAdvancedView != null) {
            this.f5399b = campaignEx;
            this.c = mBNativeAdvancedView;
            com.mbridge.msdk.foundation.feedback.b.b().a(this.j, (com.mbridge.msdk.foundation.feedback.a) new d(mBNativeAdvancedView));
            if (campaignEx.isMraid() && com.mbridge.msdk.foundation.feedback.b.b().a() && (a2 = com.mbridge.msdk.foundation.feedback.b.b().a(this.j)) != null) {
                try {
                    layoutParams = (RelativeLayout.LayoutParams) a2.getLayoutParams();
                } catch (Exception e2) {
                    e2.printStackTrace();
                    layoutParams = null;
                }
                if (layoutParams == null) {
                    layoutParams = new RelativeLayout.LayoutParams(com.mbridge.msdk.foundation.feedback.b.e, com.mbridge.msdk.foundation.feedback.b.d);
                }
                layoutParams.addRule(12);
                ViewGroup viewGroup = (ViewGroup) a2.getParent();
                if (viewGroup != null) {
                    viewGroup.removeView(a2);
                }
                mBNativeAdvancedView.addView(a2, layoutParams);
            }
            a(this.g);
            com.mbridge.msdk.advanced.signal.b advancedNativeSignalCommunicationImpl = mBNativeAdvancedView.getAdvancedNativeSignalCommunicationImpl();
            if (advancedNativeSignalCommunicationImpl == null) {
                advancedNativeSignalCommunicationImpl = new com.mbridge.msdk.advanced.signal.b(mBNativeAdvancedView.getContext(), this.k, this.j);
                ArrayList arrayList = new ArrayList();
                arrayList.add(campaignEx);
                advancedNativeSignalCommunicationImpl.a((List<CampaignEx>) arrayList);
            }
            advancedNativeSignalCommunicationImpl.a(this.g ? 1 : 0);
            advancedNativeSignalCommunicationImpl.a(this.p);
            mBNativeAdvancedView.setAdvancedNativeSignalCommunicationImpl(advancedNativeSignalCommunicationImpl);
            if (campaignEx.isHasMBTplMark() || !this.g) {
                this.i.setVisibility(8);
            }
            a((View) this.i);
            mBNativeAdvancedView.setCloseView(this.i);
            if (mBNativeAdvancedView.getVisibility() != 0) {
                mBNativeAdvancedView.setVisibility(0);
            }
            boolean a3 = b1.a((View) mBNativeAdvancedView.getAdvancedNativeWebview(), 0);
            com.mbridge.msdk.advanced.middle.c cVar = this.f;
            if (cVar != null && !a3 && cVar.d() != null && this.f.d().getAlpha() >= 0.5f && this.f.d().getVisibility() == 0 && !this.m) {
                mBNativeAdvancedView.show();
                com.mbridge.msdk.foundation.controller.c.m().a(mBNativeAdvancedView.getContext());
                campaignEx.setCampaignUnitId(this.j);
                com.mbridge.msdk.foundation.feedback.b.b().a(this.j, campaignEx);
                CampaignEx campaignEx2 = this.f5399b;
                if (!(campaignEx2 == null || !campaignEx2.isActiveOm() || (advancedNativeWebview = mBNativeAdvancedView.getAdvancedNativeWebview()) == null)) {
                    try {
                        AdSession a4 = com.mbridge.msdk.omsdk.b.a(com.mbridge.msdk.foundation.controller.c.m().d(), (WebView) advancedNativeWebview, advancedNativeWebview.getUrl(), this.f5399b);
                        if (a4 != null) {
                            advancedNativeWebview.setAdSession(a4);
                            a4.registerAdView(advancedNativeWebview);
                            a4.start();
                            o0.a("OMSDK", "adSession.start()");
                        }
                    } catch (Throwable th) {
                        o0.a("OMSDK", th.getMessage());
                        CampaignEx campaignEx3 = this.f5399b;
                        if (campaignEx3 != null) {
                            new h(com.mbridge.msdk.foundation.controller.c.m().d()).a(campaignEx3.getRequestId(), this.f5399b.getRequestIdNotice(), this.f5399b.getId(), this.j, OooOOO0.OooO0o0(th, new StringBuilder("fetch OM failed, exception")));
                        }
                    }
                }
                h();
                if (campaignEx.isMraid()) {
                    i();
                }
                int i2 = this.h;
                if (i2 != -1) {
                    mBNativeAdvancedView.changeCloseBtnState(i2);
                }
                d.b(this.j);
                com.mbridge.msdk.advanced.common.c.b(this.k + this.j + campaignEx.getRequestId());
                this.o.sendEmptyMessageDelayed(2, 1000);
                com.mbridge.msdk.click.c.a(com.mbridge.msdk.foundation.controller.c.m().d(), this.f5399b.getMaitve(), this.f5399b.getMaitve_src());
            } else if (z) {
                mBNativeAdvancedView.postDelayed(new e(campaignEx, mBNativeAdvancedView), 200);
            }
        }
    }

    private void a(CampaignEx campaignEx) {
        if (!campaignEx.isHasMBTplMark()) {
            a(campaignEx, com.mbridge.msdk.foundation.controller.c.m().d(), this.j);
            campaignEx.setReport(true);
            com.mbridge.msdk.foundation.same.buffer.b.a(this.j, campaignEx, "h5_native");
            b(campaignEx, com.mbridge.msdk.foundation.controller.c.m().d(), this.j);
            c(campaignEx, com.mbridge.msdk.foundation.controller.c.m().d(), this.j);
        }
    }

    public void a(boolean z) {
        this.g = z;
    }

    private void a(View view) {
        if (view != null) {
            view.setOnClickListener(this.n);
        }
    }

    /* access modifiers changed from: private */
    public void a(int i2) {
        com.mbridge.msdk.advanced.middle.d dVar = this.d;
        if (dVar != null) {
            dVar.c(this.l);
            this.d = null;
            com.mbridge.msdk.advanced.report.a.a(this.j, this.f5399b);
        }
        com.mbridge.msdk.advanced.report.a.a(this.j, i2, this.f5399b);
        MBNativeAdvancedView mBNativeAdvancedView = this.c;
        if (mBNativeAdvancedView != null) {
            mBNativeAdvancedView.setVisibility(8);
            e();
            MBNativeAdvancedWebview advancedNativeWebview = this.c.getAdvancedNativeWebview();
            if (advancedNativeWebview != null) {
                advancedNativeWebview.finishAdSession();
            }
        }
        Handler handler = this.o;
        if (handler != null) {
            handler.removeCallbacksAndMessages((Object) null);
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
