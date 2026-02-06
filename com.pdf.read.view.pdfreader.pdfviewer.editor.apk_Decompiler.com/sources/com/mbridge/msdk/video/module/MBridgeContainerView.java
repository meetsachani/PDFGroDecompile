package com.mbridge.msdk.video.module;

import android.content.Context;
import android.content.res.Configuration;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Base64;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.RelativeLayout;
import com.ironsource.e4;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.entity.m;
import com.mbridge.msdk.foundation.same.report.g;
import com.mbridge.msdk.foundation.same.report.metrics.e;
import com.mbridge.msdk.foundation.tools.b0;
import com.mbridge.msdk.foundation.tools.o0;
import com.mbridge.msdk.foundation.tools.t0;
import com.mbridge.msdk.foundation.tools.z0;
import com.mbridge.msdk.video.dynview.widget.MBridgeOrderCampView;
import com.mbridge.msdk.video.module.listener.impl.i;
import com.mbridge.msdk.video.module.listener.impl.k;
import com.mbridge.msdk.video.module.listener.impl.l;
import com.mbridge.msdk.video.signal.f;
import com.mbridge.msdk.video.signal.h;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import java.util.ArrayList;
import java.util.List;

public class MBridgeContainerView extends MBridgeBaseView implements f, h {
    private int A = 1;
    private boolean B = false;
    private boolean C = false;
    private boolean D = false;
    private boolean E = true;
    private boolean F = false;
    private boolean G = false;
    private int H;
    private boolean I = false;
    private boolean J = false;
    private int K;
    private int L;
    private int M;
    private int N;
    private int O;
    private String P;
    private com.mbridge.msdk.video.signal.factory.b Q;
    private boolean R = false;
    private boolean S = false;
    private List<CampaignEx> T = new ArrayList();
    private MBridgePlayableView m;
    private MBridgeClickCTAView n;
    private MBridgeClickMiniCardView o;
    private MBridgeNativeEndCardView p;
    private MBridgeH5EndCardView q;
    private MBridgeVastEndCardView r;
    private MBridgeLandingPageView s;
    private MBridgeVideoEndCoverView t;
    private MBridgeAlertWebview u;
    private MBridgeOrderCampView v;
    /* access modifiers changed from: private */
    public String w;
    private int x;
    private int y = 1;
    private int z = 1;

    public class a implements Runnable {
        final /* synthetic */ com.mbridge.msdk.video.signal.factory.b a;

        public a(com.mbridge.msdk.video.signal.factory.b bVar) {
            this.a = bVar;
        }

        public void run() {
            MBridgeContainerView mBridgeContainerView = MBridgeContainerView.this;
            mBridgeContainerView.a(this.a, Integer.valueOf(mBridgeContainerView.f6106b.getVideo_end_type()));
        }
    }

    public class b implements Runnable {
        final /* synthetic */ com.mbridge.msdk.video.signal.factory.b a;

        public b(com.mbridge.msdk.video.signal.factory.b bVar) {
            this.a = bVar;
        }

        public void run() {
            MBridgeContainerView mBridgeContainerView = MBridgeContainerView.this;
            mBridgeContainerView.a(this.a, Integer.valueOf(mBridgeContainerView.f6106b.getVideo_end_type()));
        }
    }

    public class c implements com.mbridge.msdk.video.dynview.listener.b {
        public c() {
        }

        public void a() {
            com.mbridge.msdk.video.module.listener.a aVar = MBridgeContainerView.this.notifyListener;
            if (aVar != null) {
                aVar.a(117, "");
            }
        }

        public void b() {
            if (MBridgeContainerView.this.f6106b.getAdSpaceT() == 2) {
                MBridgeContainerView.this.showVideoEndCover();
                return;
            }
            MBridgeContainerView mBridgeContainerView = MBridgeContainerView.this;
            mBridgeContainerView.showEndcard(mBridgeContainerView.f6106b.getVideo_end_type());
        }
    }

    public class d extends i {
        public d(com.mbridge.msdk.video.module.listener.a aVar) {
            super(aVar);
        }

        public void a(int i, Object obj) {
            super.a(i, obj);
            if (i == 100) {
                MBridgeContainerView.this.webviewshow();
                MBridgeContainerView mBridgeContainerView = MBridgeContainerView.this;
                mBridgeContainerView.onConfigurationChanged(mBridgeContainerView.getResources().getConfiguration());
                m mVar = new m();
                mVar.n(MBridgeContainerView.this.f6106b.getRequestId());
                mVar.o(MBridgeContainerView.this.f6106b.getRequestIdNotice());
                mVar.b(MBridgeContainerView.this.f6106b.getId());
                mVar.b(MBridgeContainerView.this.f6106b.isMraid() ? m.N : m.O);
                MBridgeContainerView mBridgeContainerView2 = MBridgeContainerView.this;
                g.d(mVar, mBridgeContainerView2.a, mBridgeContainerView2.w);
            }
        }
    }

    public MBridgeContainerView(Context context) {
        super(context);
    }

    private void addCTAView() {
        if (this.n == null) {
            b(-1);
        }
        if (this.n != null) {
            CampaignEx campaignEx = this.f6106b;
            if (campaignEx == null || !campaignEx.isDynamicView()) {
                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
                layoutParams.addRule(12, -1);
                addView(this.n, 0, layoutParams);
            }
        }
    }

    private void b(com.mbridge.msdk.video.signal.factory.b bVar) {
        this.Q = bVar;
        if (this.t == null) {
            MBridgeVideoEndCoverView mBridgeVideoEndCoverView = new MBridgeVideoEndCoverView(this.a);
            this.t = mBridgeVideoEndCoverView;
            mBridgeVideoEndCoverView.setCampaign(this.f6106b);
            this.t.setNotifyListener(new i(this.notifyListener));
            this.t.preLoadData(bVar);
        }
    }

    private void e() {
        if (this.u == null) {
            q();
        }
        MBridgeAlertWebview mBridgeAlertWebview = this.u;
        if (!(mBridgeAlertWebview == null || mBridgeAlertWebview.getParent() == null)) {
            removeView(this.u);
        }
        addView(this.u);
    }

    private void f() {
        CampaignEx campaignEx = this.f6106b;
        if (campaignEx != null) {
            boolean isDynamicView = campaignEx.isDynamicView();
            boolean l = t0.l(this.f6106b.getendcard_url());
            if (isDynamicView && !l && !this.f6106b.isMraid()) {
                j();
                return;
            }
        }
        if (this.y != 2 || this.I) {
            j();
        } else {
            g();
        }
    }

    private void g() {
        if (this.q == null) {
            a(this.Q, (Integer) 2);
        }
        MBridgeH5EndCardView mBridgeH5EndCardView = this.q;
        if (mBridgeH5EndCardView == null || !mBridgeH5EndCardView.isLoadSuccess()) {
            j();
            MBridgeH5EndCardView mBridgeH5EndCardView2 = this.q;
            if (mBridgeH5EndCardView2 != null) {
                mBridgeH5EndCardView2.reportRenderResult(e4.f, 3);
                this.q.setError(true);
            }
        } else {
            this.I = true;
            addView(this.q);
            webviewshow();
            onConfigurationChanged(getResources().getConfiguration());
            this.q.excuteTask();
            this.q.setNotchValue(this.P, this.K, this.L, this.M, this.N);
            m mVar = new m();
            mVar.n(this.f6106b.getRequestId());
            mVar.o(this.f6106b.getRequestIdNotice());
            mVar.b(this.f6106b.getId());
            mVar.b(this.f6106b.isMraid() ? m.N : m.O);
            g.d(mVar, this.a, this.w);
        }
        MBridgeH5EndCardView mBridgeH5EndCardView3 = this.q;
        if (mBridgeH5EndCardView3 != null) {
            mBridgeH5EndCardView3.setUnitId(this.w);
        }
    }

    private void h() {
        if (this.s == null) {
            a(this.Q, (Integer) 4);
        }
        this.s.setUnitId(this.w);
        this.s.preLoadData(this.Q);
        addView(this.s);
    }

    private void i() {
        if (this.o == null) {
            b(-2);
        }
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams.addRule(13, -1);
        if (this.D && this.E) {
            this.E = false;
            layoutParams.width = 1;
            layoutParams.height = 1;
        }
        addView(this.o, layoutParams);
    }

    private void j() {
        this.y = 1;
        if (this.p == null) {
            a(this.Q, (Integer) 2);
        }
        addView(this.p);
        onConfigurationChanged(getResources().getConfiguration());
        this.p.notifyShowListener();
        this.S = true;
        bringToFront();
    }

    private void k() {
        if (this.m == null) {
            preLoadData(this.Q);
        }
        addView(this.m);
        MBridgePlayableView mBridgePlayableView = this.m;
        if (mBridgePlayableView != null) {
            mBridgePlayableView.setUnitId(this.w);
            CampaignEx campaignEx = this.f6106b;
            if (campaignEx != null && campaignEx.isMraid() && this.f6106b.getPlayable_ads_without_video() == 2) {
                this.m.setCloseVisible(0);
            }
            this.m.setNotchValue(this.P, this.K, this.L, this.M, this.N);
        }
    }

    private void l() {
        if (this.r == null) {
            a(this.Q, (Integer) 3);
        }
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams.addRule(13, -1);
        addView(this.r, layoutParams);
        this.r.notifyShowListener();
    }

    private void m() {
        if (this.t == null) {
            b(this.Q);
        }
        addView(this.t);
        onConfigurationChanged(getResources().getConfiguration());
        this.S = true;
        bringToFront();
    }

    private boolean n() {
        ViewGroup viewGroup = (ViewGroup) getParent();
        return viewGroup.indexOfChild(this) == viewGroup.getChildCount() - 1;
    }

    private void o() {
        this.C = false;
        this.S = false;
        ViewGroup viewGroup = (ViewGroup) getParent();
        if (viewGroup != null) {
            int i = 0;
            for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                View childAt = viewGroup.getChildAt(i);
                if (!(childAt instanceof MBridgeContainerView)) {
                    viewGroup.bringChildToFront(childAt);
                } else {
                    i++;
                }
            }
        }
    }

    private void p() {
        CampaignEx campaignEx = this.f6106b;
        if (campaignEx != null) {
            String str = campaignEx.getendcard_url();
            int i = 404;
            if (!TextUtils.isEmpty(str)) {
                try {
                    i = Integer.parseInt(z0.a(str, "ecid"));
                } catch (Throwable th) {
                    o0.b(MBridgeBaseView.TAG, th.getMessage());
                }
            }
            this.p = new MBridgeNativeEndCardView(this.a, (AttributeSet) null, true, i, this.f6106b.getAdSpaceT() == 2, this.k, this.f6106b.getMof_tplid());
            if (this.f6106b.getDynamicTempCode() == 5) {
                com.mbridge.msdk.video.module.listener.a aVar = this.notifyListener;
                if (aVar != null && (aVar instanceof k)) {
                    ((k) aVar).a(this.f6106b);
                }
                this.p.setCampaign(this.f6106b);
                return;
            }
            this.p.setCampaign(this.f6106b);
        }
    }

    private void q() {
        if (this.u == null) {
            MBridgeAlertWebview mBridgeAlertWebview = new MBridgeAlertWebview(this.a);
            this.u = mBridgeAlertWebview;
            mBridgeAlertWebview.setUnitId(this.w);
            this.u.setCampaign(this.f6106b);
        }
        this.u.preLoadData(this.Q);
    }

    private void r() {
        setWrapContent();
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams instanceof RelativeLayout.LayoutParams) {
            ((RelativeLayout.LayoutParams) layoutParams).addRule(12, -1);
        }
    }

    public void addOrderViewData(List<CampaignEx> list) {
        if (list != null) {
            this.T = list;
        }
    }

    public void addView(View view) {
        if (view != null) {
            a(view);
            super.addView(view);
            return;
        }
        o0.b(MBridgeBaseView.TAG, "view is null");
    }

    public boolean canBackPress() {
        if (this.p != null) {
            return false;
        }
        MBridgeH5EndCardView mBridgeH5EndCardView = this.q;
        if (mBridgeH5EndCardView != null) {
            return mBridgeH5EndCardView.canBackPress();
        }
        MBridgeLandingPageView mBridgeLandingPageView = this.s;
        if (mBridgeLandingPageView != null) {
            return mBridgeLandingPageView.canBackPress();
        }
        MBridgePlayableView mBridgePlayableView = this.m;
        if (mBridgePlayableView != null) {
            return mBridgePlayableView.canBackPress();
        }
        return false;
    }

    public void configurationChanged(int i, int i2, int i3) {
        MBridgeClickMiniCardView mBridgeClickMiniCardView = this.o;
        if (mBridgeClickMiniCardView != null && mBridgeClickMiniCardView.getVisibility() == 0) {
            this.o.resizeMiniCard(i, i2);
        }
    }

    public void defaultShow() {
        super.defaultShow();
    }

    public boolean endCardShowing() {
        return this.B;
    }

    public boolean endcardIsPlayable() {
        MBridgeH5EndCardView mBridgeH5EndCardView = this.q;
        return mBridgeH5EndCardView != null && mBridgeH5EndCardView.isPlayable();
    }

    public MBridgeH5EndCardView getH5EndCardView() {
        MBridgeH5EndCardView mBridgeH5EndCardView = this.q;
        return mBridgeH5EndCardView == null ? this.m : mBridgeH5EndCardView;
    }

    public CampaignEx getReSetCampaign() {
        if (!this.f6106b.isDynamicView() || !TextUtils.isEmpty(this.f6106b.getendcard_url())) {
            return null;
        }
        int size = this.T.size();
        int i = 0;
        int i2 = 0;
        while (true) {
            if (i2 < size) {
                if (this.T.get(i2) != null && this.T.get(i2).getId() == this.f6106b.getId()) {
                    i = i2 - 1;
                    break;
                }
                i2++;
            } else {
                break;
            }
        }
        if (i < 0 || i >= size || this.T.get(i) == null) {
            return null;
        }
        return this.T.get(i);
    }

    public boolean getShowingTransparent() {
        return this.D;
    }

    public String getUnitID() {
        return this.w;
    }

    public int getVideoInteractiveType() {
        return this.x;
    }

    public int getVideoSkipTime() {
        return this.H;
    }

    public void handlerPlayableException(String str) {
        MBridgeH5EndCardView mBridgeH5EndCardView = this.q;
        if (mBridgeH5EndCardView != null) {
            mBridgeH5EndCardView.handlerPlayableException(str);
            if (this.I) {
                f();
                return;
            }
            return;
        }
        f();
    }

    public void hideAlertWebview() {
        if (!isLast()) {
            if (this.R && !this.S) {
                o();
                this.R = false;
            }
            MBridgeAlertWebview mBridgeAlertWebview = this.u;
            if (mBridgeAlertWebview != null && mBridgeAlertWebview.getParent() != null) {
                removeView(this.u);
                MBridgeClickCTAView mBridgeClickCTAView = this.n;
                if (mBridgeClickCTAView != null && mBridgeClickCTAView.getParent() != null) {
                    r();
                }
            }
        }
    }

    public void init(Context context) {
        setVisibility(0);
    }

    public void install(CampaignEx campaignEx) {
        this.notifyListener.a(105, campaignEx);
    }

    public boolean isLast() {
        ViewGroup viewGroup = (ViewGroup) getParent();
        return viewGroup != null && viewGroup.indexOfChild(this) == 0;
    }

    public void ivRewardAdsWithoutVideo(String str) {
        this.notifyListener.a(103, str);
    }

    public boolean miniCardLoaded() {
        MBridgeClickMiniCardView mBridgeClickMiniCardView = this.o;
        return mBridgeClickMiniCardView != null && mBridgeClickMiniCardView.isLoadSuccess();
    }

    public boolean miniCardShowing() {
        return this.C;
    }

    public void notifyCloseBtn(int i) {
        MBridgePlayableView mBridgePlayableView = this.m;
        if (mBridgePlayableView != null) {
            mBridgePlayableView.notifyCloseBtn(i);
        }
        MBridgeH5EndCardView mBridgeH5EndCardView = this.q;
        if (mBridgeH5EndCardView != null) {
            mBridgeH5EndCardView.notifyCloseBtn(i);
        }
    }

    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        a(configuration, this.m, this.n, this.o, this.p, this.q, this.r, this.s, this.t);
    }

    public void onEndcardBackPress() {
        if (this.p != null || this.r != null) {
            this.notifyListener.a(104, "");
            try {
                com.mbridge.msdk.video.dynview.moffer.a.a().b();
            } catch (Exception e) {
                o0.b(MBridgeBaseView.TAG, e.getMessage());
            }
        } else if (this.s != null) {
            this.notifyListener.a(103, "");
        } else {
            MBridgeH5EndCardView mBridgeH5EndCardView = this.q;
            if (mBridgeH5EndCardView != null) {
                mBridgeH5EndCardView.onBackPress();
            }
        }
    }

    public void onMiniEndcardBackPress() {
        if (this.C) {
            this.notifyListener.a(107, "");
        }
    }

    public void onPlayableBackPress() {
        MBridgePlayableView mBridgePlayableView = this.m;
        if (mBridgePlayableView != null) {
            mBridgePlayableView.onBackPress();
        }
    }

    public void orientation(Configuration configuration) {
        a(this.m, this.o, this.q, this.u);
    }

    public void preLoadData(com.mbridge.msdk.video.signal.factory.b bVar) {
        this.Q = bVar;
        CampaignEx campaignEx = this.f6106b;
        if (campaignEx != null) {
            if (campaignEx.getPlayable_ads_without_video() == 2) {
                a(bVar);
            } else {
                b(this.x);
                if (this.f6106b.isDynamicView()) {
                    try {
                        a(bVar, Integer.valueOf(this.f6106b.getVideo_end_type()));
                    } catch (Throwable th) {
                        o0.b(MBridgeBaseView.TAG, th.getMessage());
                        new Handler(Looper.getMainLooper()).postAtFrontOfQueue(new a(bVar));
                    }
                    if (!t0.l(this.f6106b.getendcard_url())) {
                        try {
                            String a2 = z0.a(this.f6106b.getendcard_url(), "mof");
                            if (!TextUtils.isEmpty(a2) && Integer.parseInt(a2) == 1) {
                                com.mbridge.msdk.video.dynview.moffer.a.a().a(this.f6106b, 2);
                            }
                        } catch (Exception e) {
                            o0.b(MBridgeBaseView.TAG, e.getMessage());
                        }
                    }
                } else {
                    new Handler(Looper.getMainLooper()).postDelayed(new b(bVar), (long) getVideoSkipTime());
                }
            }
            q();
        }
    }

    public void readyStatus(int i) {
        MBridgeH5EndCardView mBridgeH5EndCardView = this.q;
        if (mBridgeH5EndCardView != null) {
            mBridgeH5EndCardView.readyStatus(i);
        }
    }

    public void release() {
        MBridgeH5EndCardView mBridgeH5EndCardView = this.q;
        if (mBridgeH5EndCardView != null) {
            mBridgeH5EndCardView.release();
            this.q = null;
        }
        MBridgePlayableView mBridgePlayableView = this.m;
        if (mBridgePlayableView != null) {
            mBridgePlayableView.release();
        }
        MBridgeLandingPageView mBridgeLandingPageView = this.s;
        if (mBridgeLandingPageView != null) {
            mBridgeLandingPageView.release();
        }
        MBridgeNativeEndCardView mBridgeNativeEndCardView = this.p;
        if (mBridgeNativeEndCardView != null) {
            mBridgeNativeEndCardView.clearMoreOfferBitmap();
            this.p.release();
        }
        if (this.notifyListener != null) {
            this.notifyListener = null;
        }
    }

    public void resizeMiniCard(int i, int i2, int i3) {
        MBridgeClickMiniCardView mBridgeClickMiniCardView = this.o;
        if (mBridgeClickMiniCardView != null) {
            mBridgeClickMiniCardView.resizeMiniCard(i, i2);
            this.o.setRadius(i3);
            removeAllViews();
            setMatchParent();
            this.S = true;
            bringToFront();
            i();
        }
    }

    public void setCloseDelayTime(int i) {
        this.z = i;
    }

    public void setEndscreenType(int i) {
        this.y = i;
    }

    public void setJSFactory(com.mbridge.msdk.video.signal.factory.b bVar) {
        this.Q = bVar;
    }

    public void setMBridgeClickMiniCardViewTransparent() {
        MBridgeClickMiniCardView mBridgeClickMiniCardView = this.o;
        if (mBridgeClickMiniCardView != null) {
            mBridgeClickMiniCardView.setMBridgeClickMiniCardViewTransparent();
            this.o.setMBridgeClickMiniCardViewClickable(false);
        }
    }

    public void setNotchPadding(int i, int i2, int i3, int i4, int i5) {
        int i6 = i3;
        int i7 = i4;
        int i8 = i5;
        o0.b(MBridgeBaseView.TAG, "NOTCH ContainerView ".concat(String.format("%1s-%2s-%3s-%4s-%5s", new Object[]{Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(i5), Integer.valueOf(i)})));
        this.O = i;
        this.K = i2;
        this.L = i6;
        this.M = i7;
        this.N = i8;
        this.P = b0.a(i, i2, i3, i4, i5);
        MBridgeNativeEndCardView mBridgeNativeEndCardView = this.p;
        if (mBridgeNativeEndCardView != null) {
            mBridgeNativeEndCardView.setNotchPadding(i2, i6, i7, i8);
        }
        MBridgeH5EndCardView mBridgeH5EndCardView = this.q;
        if (!(mBridgeH5EndCardView == null || mBridgeH5EndCardView.p == null)) {
            mBridgeH5EndCardView.setNotchValue(this.P, i2, i3, i4, i5);
            com.mbridge.msdk.mbsignalcommon.windvane.f.a().a((WebView) this.q.p, "oncutoutfetched", Base64.encodeToString(this.P.getBytes(), 0));
        }
        MBridgePlayableView mBridgePlayableView = this.m;
        if (!(mBridgePlayableView == null || mBridgePlayableView.p == null)) {
            mBridgePlayableView.setNotchValue(this.P, i2, i3, i4, i5);
            com.mbridge.msdk.mbsignalcommon.windvane.f.a().a((WebView) this.m.p, "oncutoutfetched", Base64.encodeToString(this.P.getBytes(), 0));
        }
        MBridgeOrderCampView mBridgeOrderCampView = this.v;
        if (mBridgeOrderCampView != null) {
            mBridgeOrderCampView.setNotchPadding(i2, i6, i7, i8);
        }
    }

    public void setNotifyListener(com.mbridge.msdk.video.module.listener.a aVar) {
        super.setNotifyListener(aVar);
        a(aVar, this.m, this.n, this.o, this.p, this.q, this.r, this.s, this.t);
    }

    public void setOnPause() {
        MBridgeNativeEndCardView mBridgeNativeEndCardView = this.p;
        if (mBridgeNativeEndCardView != null) {
            mBridgeNativeEndCardView.setOnPause();
        }
    }

    public void setOnResume() {
        MBridgeNativeEndCardView mBridgeNativeEndCardView = this.p;
        if (mBridgeNativeEndCardView != null) {
            mBridgeNativeEndCardView.setOnResume();
        }
    }

    public void setPlayCloseBtnTm(int i) {
        this.A = i;
    }

    public void setRewardStatus(boolean z2) {
        this.J = z2;
    }

    public void setShowingTransparent(boolean z2) {
        this.D = z2;
    }

    public void setUnitID(String str) {
        this.w = str;
    }

    public void setVideoInteractiveType(int i) {
        CampaignEx campaignEx = this.f6106b;
        if (campaignEx == null || !campaignEx.isDynamicView()) {
            this.x = i;
            return;
        }
        int b2 = com.mbridge.msdk.video.dynview.util.a.b(this.f6106b);
        if (b2 == 100) {
            this.x = i;
        } else {
            this.x = b2;
        }
    }

    public void setVideoSkipTime(int i) {
        this.H = i;
    }

    public boolean showAlertWebView() {
        MBridgeAlertWebview mBridgeAlertWebview = this.u;
        if (mBridgeAlertWebview == null || !mBridgeAlertWebview.isLoadSuccess()) {
            return false;
        }
        setMatchParent();
        if (!n() && !this.S) {
            removeAllViews();
            bringToFront();
            this.R = true;
        }
        MBridgeClickMiniCardView mBridgeClickMiniCardView = this.o;
        if (mBridgeClickMiniCardView != null && mBridgeClickMiniCardView.getParent() != null) {
            return false;
        }
        e();
        setBackgroundColor(0);
        this.u.webviewshow();
        return true;
    }

    public void showEndcard(int i) {
        CampaignEx campaignEx = this.f6106b;
        if (campaignEx != null) {
            if (i == 1) {
                this.notifyListener.a(104, "");
            } else if (i == 100) {
                if (campaignEx.getPlayable_ads_without_video() == 2) {
                    this.G = true;
                }
                a((View) this.m);
                setMatchParent();
                j();
            } else if (i == 3) {
                removeAllViews();
                setMatchParent();
                l();
                this.S = true;
                bringToFront();
            } else if (i == 4) {
                this.notifyListener.a(113, "");
                removeAllViews();
                setMatchParent();
                h();
                this.S = true;
                bringToFront();
            } else if (i != 5) {
                removeAllViews();
                setMatchParent();
                this.S = true;
                bringToFront();
                f();
                this.notifyListener.a(117, "");
            } else {
                this.notifyListener.a(106, "");
            }
        }
        this.B = true;
    }

    public void showMiniCard(int i, int i2, int i3, int i4, int i5) {
        MBridgeClickMiniCardView mBridgeClickMiniCardView = this.o;
        if (mBridgeClickMiniCardView != null) {
            mBridgeClickMiniCardView.setMiniCardLocation(i, i2, i3, i4);
            this.o.setRadius(i5);
            this.o.setCloseVisible(8);
            this.o.setClickable(false);
            removeAllViews();
            setMatchParent();
            this.S = true;
            bringToFront();
            i();
            if (!this.F) {
                this.F = true;
                this.notifyListener.a(109, "");
                this.notifyListener.a(117, "");
            }
        }
    }

    public void showOrderCampView() {
        MBridgeOrderCampView mBridgeOrderCampView = new MBridgeOrderCampView(this.a);
        this.v = mBridgeOrderCampView;
        mBridgeOrderCampView.setCampaignExes(this.T);
        com.mbridge.msdk.video.module.listener.a aVar = this.notifyListener;
        if (aVar != null && (aVar instanceof k)) {
            ((k) aVar).a(this.T);
        }
        this.v.setNotifyListener(new i(this.notifyListener));
        this.v.setRewarded(this.J);
        this.v.setNotchPadding(this.K, this.L, this.M, this.N);
        this.v.setCampOrderViewBuildCallback(new c());
        this.v.createView(this);
    }

    public void showPlayableView() {
        if (this.f6106b != null && !this.G) {
            removeAllViews();
            setMatchParent();
            k();
            this.S = true;
            bringToFront();
        }
    }

    public void showVideoClickView(int i) {
        if (this.f6106b == null) {
            return;
        }
        if (i != -1) {
            if (i != 1) {
                if (i == 2) {
                    MBridgeClickCTAView mBridgeClickCTAView = this.n;
                    if (!(mBridgeClickCTAView == null || mBridgeClickCTAView.getParent() == null)) {
                        removeView(this.n);
                    }
                    MBridgeAlertWebview mBridgeAlertWebview = this.u;
                    if (mBridgeAlertWebview == null || mBridgeAlertWebview.getParent() == null) {
                        MBridgeClickMiniCardView mBridgeClickMiniCardView = this.o;
                        if (mBridgeClickMiniCardView == null || mBridgeClickMiniCardView.getParent() == null) {
                            try {
                                CampaignEx campaignEx = this.f6106b;
                                if (campaignEx != null && campaignEx.getPlayable_ads_without_video() == 1) {
                                    setMatchParent();
                                    i();
                                }
                            } catch (Exception e) {
                                e.printStackTrace();
                            }
                        }
                        if (miniCardLoaded()) {
                            MBridgeH5EndCardView mBridgeH5EndCardView = this.q;
                            if (!(mBridgeH5EndCardView == null || mBridgeH5EndCardView.getParent() == null)) {
                                removeView(this.q);
                            }
                            this.notifyListener.a(112, "");
                            CampaignEx campaignEx2 = this.f6106b;
                            if (campaignEx2 != null && !campaignEx2.isHasReportAdTrackPause()) {
                                this.f6106b.setHasReportAdTrackPause(true);
                                com.mbridge.msdk.video.module.report.b.c(this.a, this.f6106b);
                            }
                            if (this.D) {
                                this.notifyListener.a(115, "");
                            } else {
                                this.S = true;
                                bringToFront();
                                webviewshow();
                                onConfigurationChanged(getResources().getConfiguration());
                            }
                            this.C = true;
                            return;
                        }
                        o();
                    }
                }
            } else if (!this.B) {
                MBridgeH5EndCardView mBridgeH5EndCardView2 = this.q;
                if (!(mBridgeH5EndCardView2 == null || mBridgeH5EndCardView2.getParent() == null)) {
                    removeView(this.q);
                }
                MBridgeClickMiniCardView mBridgeClickMiniCardView2 = this.o;
                if (!(mBridgeClickMiniCardView2 == null || mBridgeClickMiniCardView2.getParent() == null)) {
                    removeView(this.o);
                }
                MBridgeClickCTAView mBridgeClickCTAView2 = this.n;
                if (mBridgeClickCTAView2 == null || mBridgeClickCTAView2.getParent() == null) {
                    try {
                        CampaignEx campaignEx3 = this.f6106b;
                        if (campaignEx3 != null && campaignEx3.getPlayable_ads_without_video() == 1) {
                            this.S = true;
                            addCTAView();
                        }
                    } catch (Exception e2) {
                        e2.printStackTrace();
                    }
                }
                if (isLast()) {
                    bringToFront();
                }
            }
        } else if (!isLast() && !endCardShowing()) {
            o();
        }
    }

    public void showVideoEndCover() {
        removeAllViews();
        setMatchParent();
        m();
    }

    public void toggleCloseBtn(int i) {
        MBridgePlayableView mBridgePlayableView = this.m;
        if (mBridgePlayableView != null) {
            mBridgePlayableView.toggleCloseBtn(i);
        }
        MBridgeH5EndCardView mBridgeH5EndCardView = this.q;
        if (mBridgeH5EndCardView != null) {
            mBridgeH5EndCardView.toggleCloseBtn(i);
        }
    }

    public void triggerCloseBtn(String str) {
        try {
            e eVar = new e();
            eVar.a("type", 2);
            com.mbridge.msdk.foundation.same.report.metrics.d.b().a("2000152", eVar);
            com.mbridge.msdk.foundation.same.report.metrics.d.b().a("2000134", this.f6106b);
        } catch (Throwable th) {
            if (MBridgeConstans.DEBUG) {
                th.printStackTrace();
            }
        }
        if (this.f6106b != null) {
            this.notifyListener.a(Sdk$SDKError.Reason.INVALID_ADS_ENDPOINT_VALUE, "");
            this.notifyListener.a(104, "");
        }
    }

    public void webviewshow() {
        try {
            e eVar = new e();
            eVar.a("type", 3);
            com.mbridge.msdk.foundation.same.report.metrics.d.b().a("2000133", this.f6106b, eVar);
        } catch (Exception unused) {
        }
        b(this.m, this.o, this.q, this.u);
    }

    private void a(View view) {
        if (view != null) {
            try {
                ViewGroup viewGroup = (ViewGroup) view.getParent();
                if (viewGroup != null) {
                    viewGroup.removeView(view);
                }
            } catch (Throwable th) {
                o0.b(MBridgeBaseView.TAG, th.getMessage(), th);
            }
        }
    }

    public void addView(View view, ViewGroup.LayoutParams layoutParams) {
        if (view != null) {
            a(view);
            super.addView(view, layoutParams);
            return;
        }
        o0.b(MBridgeBaseView.TAG, "view is null");
    }

    private void a(com.mbridge.msdk.video.signal.factory.b bVar) {
        if (this.m == null) {
            this.m = new MBridgePlayableView(this.a);
        }
        this.m.setCloseDelayShowTime(this.z);
        this.m.setPlayCloseBtnTm(this.A);
        this.m.setCampaign(this.f6106b);
        this.m.setNotifyListener(new d(this.notifyListener));
        this.m.preLoadData(bVar);
    }

    private void b(int i) {
        if (i == -3) {
            return;
        }
        if (i != -2) {
            if (this.n == null) {
                this.n = new MBridgeClickCTAView(this.a);
            }
            this.n.setCampaign(this.f6106b);
            this.n.setUnitId(this.w);
            this.n.setNotifyListener(new i(this.notifyListener));
            this.n.preLoadData(this.Q);
            return;
        }
        CampaignEx campaignEx = this.f6106b;
        if (campaignEx != null && campaignEx.getVideo_end_type() == 2) {
            if (this.o == null) {
                this.o = new MBridgeClickMiniCardView(this.a);
            }
            this.o.setCampaign(this.f6106b);
            MBridgeClickMiniCardView mBridgeClickMiniCardView = this.o;
            mBridgeClickMiniCardView.setNotifyListener(new com.mbridge.msdk.video.module.listener.impl.g(mBridgeClickMiniCardView, this.notifyListener));
            this.o.preLoadData(this.Q);
            setMatchParent();
            i();
            o();
        }
    }

    /* access modifiers changed from: private */
    public void a(com.mbridge.msdk.video.signal.factory.b bVar, Integer num) {
        CampaignEx campaignEx;
        com.mbridge.msdk.video.module.listener.a aVar;
        CampaignEx campaignEx2;
        this.Q = bVar;
        CampaignEx campaignEx3 = this.f6106b;
        if (campaignEx3 != null) {
            if (num == null) {
                num = Integer.valueOf(campaignEx3.getVideo_end_type());
            }
            if (!isLast()) {
                o();
            }
            int intValue = num.intValue();
            if (intValue == 1) {
                return;
            }
            if (intValue == 3) {
                if (this.r == null) {
                    this.r = new MBridgeVastEndCardView(this.a);
                }
                this.r.setCampaign(this.f6106b);
                this.r.setNotifyListener(new l(this.notifyListener));
                this.r.preLoadData(bVar);
            } else if (intValue == 4) {
                if (this.s == null) {
                    this.s = new MBridgeLandingPageView(this.a);
                }
                this.s.setCampaign(this.f6106b);
                this.s.setNotifyListener(new i(this.notifyListener));
            } else if (intValue == 5) {
            } else {
                if (this.y == 2) {
                    boolean isDynamicView = this.f6106b.isDynamicView();
                    boolean l = t0.l(this.f6106b.getendcard_url());
                    if ((!isDynamicView || l || (campaignEx2 = this.f6106b) == null || campaignEx2.isMraid()) && (campaignEx = this.f6106b) != null && campaignEx.getAdSpaceT() != 2) {
                        if (this.q == null) {
                            this.q = new MBridgeH5EndCardView(this.a);
                            try {
                                e eVar = new e();
                                eVar.a("type", 3);
                                com.mbridge.msdk.foundation.same.report.metrics.d.b().a("2000154", this.f6106b, eVar);
                            } catch (Throwable th) {
                                o0.b(MBridgeBaseView.TAG, th.getMessage());
                            }
                        }
                        if (this.f6106b.getDynamicTempCode() == 5 && (aVar = this.notifyListener) != null && (aVar instanceof k)) {
                            ((k) aVar).a(this.f6106b);
                        }
                        this.q.setCampaign(this.f6106b);
                        this.q.setCloseDelayShowTime(this.z);
                        this.q.setNotifyListener(new i(this.notifyListener));
                        this.q.setUnitId(this.w);
                        this.q.setNotchValue(this.P, this.K, this.L, this.M, this.N);
                        this.q.preLoadData(bVar);
                        if (!this.D) {
                            addView(this.q);
                            return;
                        }
                        return;
                    }
                    return;
                }
                CampaignEx campaignEx4 = this.f6106b;
                int i = 0;
                int b2 = (campaignEx4 == null || campaignEx4.getRewardTemplateMode() == null) ? 0 : this.f6106b.getRewardTemplateMode().b();
                if (this.p == null) {
                    CampaignEx campaignEx5 = this.f6106b;
                    if (campaignEx5 == null || !campaignEx5.isDynamicView()) {
                        Context context = this.a;
                        CampaignEx campaignEx6 = this.f6106b;
                        boolean z2 = campaignEx6 != null && campaignEx6.getAdSpaceT() == 2;
                        CampaignEx campaignEx7 = this.f6106b;
                        if (campaignEx7 != null) {
                            i = campaignEx7.getMof_tplid();
                        }
                        MBridgeNativeEndCardView mBridgeNativeEndCardView = new MBridgeNativeEndCardView(context, (AttributeSet) null, false, -1, z2, b2, i);
                        this.p = mBridgeNativeEndCardView;
                        mBridgeNativeEndCardView.setCampaign(this.f6106b);
                    } else {
                        p();
                    }
                }
                this.p.setLayout();
                if (this.f6106b.isDynamicView()) {
                    com.mbridge.msdk.video.dynview.moffer.a a2 = com.mbridge.msdk.video.dynview.moffer.a.a();
                    if (a2.b(this.f6106b.getRequestId() + "_" + this.f6106b.getId())) {
                        try {
                            com.mbridge.msdk.video.dynview.moffer.a a3 = com.mbridge.msdk.video.dynview.moffer.a.a();
                            MBridgeNativeEndCardView mBridgeNativeEndCardView2 = this.p;
                            a3.a((ViewGroup) mBridgeNativeEndCardView2, this.f6106b.getRequestId() + "_" + this.f6106b.getId(), (com.mbridge.msdk.video.module.listener.a) new i(this.notifyListener));
                        } catch (Exception e) {
                            o0.b(MBridgeBaseView.TAG, e.getMessage());
                        }
                    } else {
                        try {
                            String a4 = z0.a(this.f6106b.getendcard_url(), "mof");
                            if (!TextUtils.isEmpty(a4) && Integer.parseInt(a4) == 1) {
                                com.mbridge.msdk.video.dynview.moffer.a.a().a(this.f6106b, (ViewGroup) this.p, (com.mbridge.msdk.video.module.listener.a) new i(this.notifyListener), 2);
                            }
                        } catch (Exception e2) {
                            o0.b(MBridgeBaseView.TAG, e2.getMessage());
                        }
                    }
                }
                this.p.setUnitId(this.w);
                this.p.setCloseBtnDelay(this.z);
                this.p.setNotifyListener(new i(this.notifyListener));
                this.p.preLoadData(bVar);
                this.p.setNotchPadding(this.K, this.L, this.M, this.N);
            }
        }
    }

    public MBridgeContainerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    private void b(MBridgeH5EndCardView... mBridgeH5EndCardViewArr) {
        for (MBridgeH5EndCardView mBridgeH5EndCardView : mBridgeH5EndCardViewArr) {
            if (mBridgeH5EndCardView != null && mBridgeH5EndCardView.getVisibility() == 0 && mBridgeH5EndCardView.getParent() != null && !isLast()) {
                mBridgeH5EndCardView.webviewshow();
            }
        }
    }

    private void a(com.mbridge.msdk.video.module.listener.a aVar, MBridgeBaseView... mBridgeBaseViewArr) {
        for (MBridgeBaseView mBridgeBaseView : mBridgeBaseViewArr) {
            if (mBridgeBaseView != null) {
                if (mBridgeBaseView instanceof MBridgeClickMiniCardView) {
                    mBridgeBaseView.setNotifyListener(new com.mbridge.msdk.video.module.listener.impl.g(this.o, aVar));
                } else {
                    mBridgeBaseView.setNotifyListener(new i(aVar));
                }
            }
        }
    }

    private void a(Configuration configuration, MBridgeBaseView... mBridgeBaseViewArr) {
        for (MBridgeBaseView mBridgeBaseView : mBridgeBaseViewArr) {
            if (mBridgeBaseView != null && (mBridgeBaseView instanceof MBridgeClickMiniCardView)) {
                mBridgeBaseView.onSelfConfigurationChanged(configuration);
            } else if (mBridgeBaseView != null && mBridgeBaseView.getVisibility() == 0 && mBridgeBaseView.getParent() != null && !isLast()) {
                mBridgeBaseView.onSelfConfigurationChanged(configuration);
            }
        }
    }

    private void a(MBridgeH5EndCardView... mBridgeH5EndCardViewArr) {
        for (MBridgeH5EndCardView mBridgeH5EndCardView : mBridgeH5EndCardViewArr) {
            if (mBridgeH5EndCardView != null && mBridgeH5EndCardView.getVisibility() == 0) {
                mBridgeH5EndCardView.orientation(getResources().getConfiguration());
            }
        }
    }
}
