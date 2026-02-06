package com.applovin.impl.mediation.ads;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.applovin.impl.a7;
import com.applovin.impl.f6;
import com.applovin.impl.g3;
import com.applovin.impl.h;
import com.applovin.impl.i;
import com.applovin.impl.k0;
import com.applovin.impl.l2;
import com.applovin.impl.mediation.MaxErrorImpl;
import com.applovin.impl.mediation.ads.a;
import com.applovin.impl.r;
import com.applovin.impl.r5;
import com.applovin.impl.r7;
import com.applovin.impl.s2;
import com.applovin.impl.s7;
import com.applovin.impl.sdk.f;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.t7;
import com.applovin.impl.w4;
import com.applovin.impl.y1;
import com.applovin.impl.y2;
import com.applovin.mediation.MaxAd;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.MaxAdListener;
import com.applovin.mediation.MaxAdRevenueListener;
import com.applovin.mediation.MaxAdViewAdListener;
import com.applovin.mediation.MaxAdViewConfiguration;
import com.applovin.mediation.MaxError;
import com.applovin.mediation.ads.MaxAdView;
import com.applovin.sdk.AppLovinSdk;
import com.applovin.sdk.AppLovinSdkUtils;
import com.facebook.bolts.SJowARcXwM;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o00oO0o.C3038OoooO;
import oOOO0O0O.o00ooOoO.C3421HISPj7KHQ7;
import oOOO0O0O.o00ooOoO.C3422Wja3o2vx62;
import oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7;
import oOOO0O0O.oOO000oo.C8900eyd3OXAZgV;

public class MaxAdViewImpl extends a implements f.a, t7.a, i.b {
    private boolean A;
    /* access modifiers changed from: private */
    public boolean B;
    private boolean C;
    private boolean D;
    private final Context a;

    /* renamed from: b  reason: collision with root package name */
    private final MaxAdView f3377b;
    private final String c = UUID.randomUUID().toString().toLowerCase(Locale.US);
    private final View d;
    private long e = Long.MAX_VALUE;
    private s2 f;
    /* access modifiers changed from: private */
    public String g;
    /* access modifiers changed from: private */
    public String h;
    private final MaxAdViewConfiguration i;
    private final b j;
    private final d k;
    /* access modifiers changed from: private */
    public final f l;
    private final s7 m;
    private final t7 n;
    private final Object o = new Object();
    private final Object p = new Object();
    /* access modifiers changed from: private */
    public s2 q = null;
    /* access modifiers changed from: private */
    public MaxAd r = null;
    /* access modifiers changed from: private */
    public boolean s;
    private boolean t;
    /* access modifiers changed from: private */
    public boolean u;
    private final AtomicBoolean v = new AtomicBoolean();
    private boolean w;
    /* access modifiers changed from: private */
    public boolean x = false;
    private boolean y;
    private boolean z;

    public class b extends c {
        private b() {
            super();
        }

        public void onAdLoadFailed(String str, MaxError maxError) {
            o oVar = MaxAdViewImpl.this.logger;
            if (o.a()) {
                MaxAdViewImpl maxAdViewImpl = MaxAdViewImpl.this;
                o oVar2 = maxAdViewImpl.logger;
                String str2 = maxAdViewImpl.tag;
                StringBuilder sb = new StringBuilder("MaxAdListener.onAdLoadFailed(adUnitId=");
                sb.append(str);
                sb.append(", error=");
                sb.append(maxError);
                sb.append("), listener=");
                C3038OoooO.OooOOOO(sb, MaxAdViewImpl.this.adListener, oVar2, str2);
            }
            l2.a(MaxAdViewImpl.this.adListener, str, maxError, true);
            MaxAdViewImpl.this.a(maxError);
        }

        public void onAdLoaded(MaxAd maxAd) {
            if (MaxAdViewImpl.this.a()) {
                o oVar = MaxAdViewImpl.this.logger;
                if (o.a()) {
                    MaxAdViewImpl maxAdViewImpl = MaxAdViewImpl.this;
                    o oVar2 = maxAdViewImpl.logger;
                    String str = maxAdViewImpl.tag;
                    oVar2.a(str, "Precache ad with ad unit ID '" + MaxAdViewImpl.this.adUnitId + "' loaded after MaxAdView was destroyed. Destroying the ad.");
                }
                MaxAdViewImpl.this.sdk.X().destroyAd(maxAd);
                return;
            }
            s2 s2Var = (s2) maxAd;
            s2Var.g(MaxAdViewImpl.this.g);
            s2Var.f(MaxAdViewImpl.this.h);
            if (s2Var.y() != null) {
                if (s2Var.p0()) {
                    long k0 = s2Var.k0();
                    MaxAdViewImpl.this.sdk.O();
                    if (o.a()) {
                        o O = MaxAdViewImpl.this.sdk.O();
                        String str2 = MaxAdViewImpl.this.tag;
                        StringBuilder OooOO0o = C0810OooO0o.OooOO0o("Scheduling banner ad refresh ", " milliseconds from now for '", k0);
                        OooOO0o.append(MaxAdViewImpl.this.adUnitId);
                        OooOO0o.append("'...");
                        O.a(str2, OooOO0o.toString());
                    }
                    MaxAdViewImpl.this.l.a(k0);
                    if (MaxAdViewImpl.this.l.g() || MaxAdViewImpl.this.u) {
                        o oVar3 = MaxAdViewImpl.this.logger;
                        if (o.a()) {
                            MaxAdViewImpl maxAdViewImpl2 = MaxAdViewImpl.this;
                            maxAdViewImpl2.logger.a(maxAdViewImpl2.tag, "Pausing ad refresh for publisher");
                        }
                        MaxAdViewImpl.this.l.j();
                    }
                }
                o oVar4 = MaxAdViewImpl.this.logger;
                if (o.a()) {
                    MaxAdViewImpl maxAdViewImpl3 = MaxAdViewImpl.this;
                    o oVar5 = maxAdViewImpl3.logger;
                    String str3 = maxAdViewImpl3.tag;
                    StringBuilder sb = new StringBuilder("MaxAdListener.onAdLoaded(ad=");
                    sb.append(maxAd);
                    sb.append("), listener=");
                    C3038OoooO.OooOOOO(sb, MaxAdViewImpl.this.adListener, oVar5, str3);
                }
                l2.f(MaxAdViewImpl.this.adListener, maxAd, true);
                MaxAdViewImpl.this.d(s2Var);
                return;
            }
            MaxAdViewImpl.this.sdk.X().destroyAd(s2Var);
            onAdLoadFailed(s2Var.getAdUnitId(), new MaxErrorImpl(-5001, "Ad view not fully loaded"));
        }
    }

    public abstract class c implements MaxAdListener, MaxAdViewAdListener, MaxAdRevenueListener, a.C0012a {
        private c() {
        }

        public void onAdClicked(MaxAd maxAd) {
            if (maxAd.equals(MaxAdViewImpl.this.q)) {
                o oVar = MaxAdViewImpl.this.logger;
                if (o.a()) {
                    MaxAdViewImpl maxAdViewImpl = MaxAdViewImpl.this;
                    o oVar2 = maxAdViewImpl.logger;
                    String str = maxAdViewImpl.tag;
                    StringBuilder sb = new StringBuilder("MaxAdListener.onAdClicked(ad=");
                    sb.append(maxAd);
                    sb.append("), listener=");
                    C3038OoooO.OooOOOO(sb, MaxAdViewImpl.this.adListener, oVar2, str);
                }
                l2.a(MaxAdViewImpl.this.adListener, maxAd, true);
            }
        }

        public void onAdCollapsed(MaxAd maxAd) {
            if (maxAd.equals(((Boolean) MaxAdViewImpl.this.sdk.a(g3.y7)).booleanValue() ? MaxAdViewImpl.this.r : MaxAdViewImpl.this.q)) {
                MaxAd unused = MaxAdViewImpl.this.r = null;
                if ((MaxAdViewImpl.this.q.q0() || MaxAdViewImpl.this.B) && MaxAdViewImpl.this.s) {
                    boolean unused2 = MaxAdViewImpl.this.s = false;
                    MaxAdViewImpl.this.startAutoRefresh();
                }
                o oVar = MaxAdViewImpl.this.logger;
                if (o.a()) {
                    MaxAdViewImpl maxAdViewImpl = MaxAdViewImpl.this;
                    o oVar2 = maxAdViewImpl.logger;
                    String str = maxAdViewImpl.tag;
                    StringBuilder sb = new StringBuilder("MaxAdViewAdListener.onAdCollapsed(ad=");
                    sb.append(maxAd);
                    sb.append("), listener=");
                    C3038OoooO.OooOOOO(sb, MaxAdViewImpl.this.adListener, oVar2, str);
                }
                l2.b(MaxAdViewImpl.this.adListener, maxAd, true);
            }
        }

        public void onAdDisplayFailed(MaxAd maxAd, MaxError maxError) {
            if (maxAd.equals(MaxAdViewImpl.this.q)) {
                o oVar = MaxAdViewImpl.this.logger;
                if (o.a()) {
                    MaxAdViewImpl maxAdViewImpl = MaxAdViewImpl.this;
                    o oVar2 = maxAdViewImpl.logger;
                    String str = maxAdViewImpl.tag;
                    StringBuilder sb = new StringBuilder("MaxAdListener.onAdDisplayFailed(ad=");
                    sb.append(maxAd);
                    sb.append(", error=");
                    sb.append(maxError);
                    sb.append("), listener=");
                    C3038OoooO.OooOOOO(sb, MaxAdViewImpl.this.adListener, oVar2, str);
                }
                l2.a(MaxAdViewImpl.this.adListener, maxAd, maxError, true);
            }
        }

        public void onAdDisplayed(MaxAd maxAd) {
            if (maxAd.equals(MaxAdViewImpl.this.q)) {
                o oVar = MaxAdViewImpl.this.logger;
                if (o.a()) {
                    MaxAdViewImpl maxAdViewImpl = MaxAdViewImpl.this;
                    o oVar2 = maxAdViewImpl.logger;
                    String str = maxAdViewImpl.tag;
                    StringBuilder sb = new StringBuilder("MaxAdListener.onAdDisplayed(ad=");
                    sb.append(maxAd);
                    sb.append("), listener=");
                    C3038OoooO.OooOOOO(sb, MaxAdViewImpl.this.adListener, oVar2, str);
                }
                l2.c(MaxAdViewImpl.this.adListener, maxAd, true);
            }
        }

        public void onAdExpanded(MaxAd maxAd) {
            if (maxAd.equals(MaxAdViewImpl.this.q)) {
                if (((Boolean) MaxAdViewImpl.this.sdk.a(g3.y7)).booleanValue()) {
                    MaxAd unused = MaxAdViewImpl.this.r = maxAd;
                }
                if ((MaxAdViewImpl.this.q.q0() || MaxAdViewImpl.this.B) && !MaxAdViewImpl.this.l.g()) {
                    boolean unused2 = MaxAdViewImpl.this.s = true;
                    MaxAdViewImpl.this.stopAutoRefresh();
                }
                o oVar = MaxAdViewImpl.this.logger;
                if (o.a()) {
                    MaxAdViewImpl maxAdViewImpl = MaxAdViewImpl.this;
                    o oVar2 = maxAdViewImpl.logger;
                    String str = maxAdViewImpl.tag;
                    StringBuilder sb = new StringBuilder("MaxAdViewAdListener.onAdExpanded(ad=");
                    sb.append(maxAd);
                    sb.append("), listener=");
                    C3038OoooO.OooOOOO(sb, MaxAdViewImpl.this.adListener, oVar2, str);
                }
                l2.d(MaxAdViewImpl.this.adListener, maxAd, true);
            }
        }

        public void onAdHidden(MaxAd maxAd) {
            if (maxAd.equals(MaxAdViewImpl.this.q)) {
                o oVar = MaxAdViewImpl.this.logger;
                if (o.a()) {
                    MaxAdViewImpl maxAdViewImpl = MaxAdViewImpl.this;
                    o oVar2 = maxAdViewImpl.logger;
                    String str = maxAdViewImpl.tag;
                    StringBuilder sb = new StringBuilder("MaxAdListener.onAdHidden(ad=");
                    sb.append(maxAd);
                    sb.append("), listener=");
                    C3038OoooO.OooOOOO(sb, MaxAdViewImpl.this.adListener, oVar2, str);
                }
                l2.e(MaxAdViewImpl.this.adListener, maxAd, true);
            }
        }

        public void onAdRequestStarted(String str) {
            o oVar = MaxAdViewImpl.this.logger;
            if (o.a()) {
                MaxAdViewImpl maxAdViewImpl = MaxAdViewImpl.this;
                o oVar2 = maxAdViewImpl.logger;
                String str2 = maxAdViewImpl.tag;
                StringBuilder OooOOO0 = C2371HISPj7KHQ7.OooOOO0("MaxAdRequestListener.onAdRequestStarted(adUnitId=", str, "), listener=");
                OooOOO0.append(MaxAdViewImpl.this.requestListener);
                oVar2.a(str2, OooOOO0.toString());
            }
            l2.a(MaxAdViewImpl.this.requestListener, str, true);
        }

        public void onAdRevenuePaid(MaxAd maxAd) {
            o oVar = MaxAdViewImpl.this.logger;
            if (o.a()) {
                MaxAdViewImpl maxAdViewImpl = MaxAdViewImpl.this;
                o oVar2 = maxAdViewImpl.logger;
                String str = maxAdViewImpl.tag;
                oVar2.a(str, "MaxAdRevenueListener.onAdRevenuePaid(ad=" + maxAd + "), listener=" + MaxAdViewImpl.this.revenueListener);
            }
            l2.a(MaxAdViewImpl.this.revenueListener, maxAd, true);
        }
    }

    public class d extends c {
        private d() {
            super();
        }

        public void onAdLoadFailed(String str, MaxError maxError) {
            o oVar = MaxAdViewImpl.this.logger;
            if (o.a()) {
                MaxAdViewImpl maxAdViewImpl = MaxAdViewImpl.this;
                o oVar2 = maxAdViewImpl.logger;
                String str2 = maxAdViewImpl.tag;
                oVar2.a(str2, "Failed to precache ad for refresh with error code: " + maxError.getCode());
            }
            MaxAdViewImpl.this.a(maxError);
        }

        public void onAdLoaded(MaxAd maxAd) {
            if (MaxAdViewImpl.this.x) {
                o oVar = MaxAdViewImpl.this.logger;
                if (o.a()) {
                    MaxAdViewImpl maxAdViewImpl = MaxAdViewImpl.this;
                    o oVar2 = maxAdViewImpl.logger;
                    String str = maxAdViewImpl.tag;
                    oVar2.a(str, "Ad with ad unit ID '" + MaxAdViewImpl.this.adUnitId + "' loaded after MaxAdView was destroyed. Destroying the ad.");
                }
                MaxAdViewImpl.this.sdk.X().destroyAd(maxAd);
                return;
            }
            o oVar3 = MaxAdViewImpl.this.logger;
            if (o.a()) {
                MaxAdViewImpl maxAdViewImpl2 = MaxAdViewImpl.this;
                maxAdViewImpl2.logger.a(maxAdViewImpl2.tag, "Successfully precached ad for refresh");
            }
            if (((Boolean) MaxAdViewImpl.this.sdk.a(g3.e7)).booleanValue()) {
                MaxAdViewImpl.this.b(maxAd);
            } else {
                MaxAdViewImpl.this.a(maxAd);
            }
        }
    }

    public MaxAdViewImpl(String str, MaxAdFormat maxAdFormat, MaxAdViewConfiguration maxAdViewConfiguration, MaxAdView maxAdView, View view, Context context) {
        super(str, maxAdFormat, "MaxAdView", AppLovinSdk.getInstance(context).a());
        this.a = context.getApplicationContext();
        this.f3377b = maxAdView;
        this.d = view;
        this.j = new b();
        this.k = new d();
        this.l = new f(this.sdk, this);
        this.m = new s7(maxAdView, this.sdk);
        this.n = new t7(maxAdView, this.sdk, this);
        this.i = maxAdViewConfiguration;
        this.sdk.j().a((i.b) this);
        if (!(maxAdViewConfiguration == null || maxAdViewConfiguration.getAdaptiveType() == MaxAdViewConfiguration.AdaptiveType.NONE)) {
            setExtraParameter("adaptive_banner", Boolean.toString(true));
            setLocalExtraParameter("adaptive_banner_type", maxAdViewConfiguration.getAdaptiveType().toString());
            int adaptiveWidth = maxAdViewConfiguration.getAdaptiveWidth();
            if (adaptiveWidth > 0) {
                setLocalExtraParameter("adaptive_banner_width", Integer.valueOf(adaptiveWidth));
            }
            int inlineMaximumHeight = maxAdViewConfiguration.getInlineMaximumHeight();
            if (inlineMaximumHeight > 0) {
                setLocalExtraParameter("inline_adaptive_banner_max_height", Integer.valueOf(inlineMaximumHeight));
            }
        }
        if (o.a()) {
            o oVar = this.logger;
            String str2 = this.tag;
            oVar.a(str2, "Created new MaxAdView (" + this + ")");
        }
    }

    public void destroy() {
        if (((Boolean) this.sdk.a(g3.f7)).booleanValue()) {
            AppLovinSdkUtils.runOnUiThread(new C3421HISPj7KHQ7(this, 0));
        } else {
            g();
        }
    }

    public MaxAdFormat getAdFormat() {
        return this.adFormat;
    }

    public String getPlacement() {
        return this.g;
    }

    public void loadAd() {
        loadAd(h.PUBLISHER_INITIATED);
    }

    public void onAdRefresh() {
        if (((Boolean) this.sdk.a(g3.e7)).booleanValue()) {
            f();
        } else {
            e();
        }
    }

    public void onCreativeIdGenerated(String str, String str2) {
        s2 s2Var = this.q;
        if (s2Var == null || !s2Var.O().equalsIgnoreCase(str)) {
            s2 s2Var2 = this.f;
            if (s2Var2 != null && s2Var2.O().equalsIgnoreCase(str)) {
                this.f.h(str2);
                return;
            }
            return;
        }
        this.q.h(str2);
        l2.b(this.adReviewListener, str2, (MaxAd) this.q);
    }

    public void onLogVisibilityImpression() {
        a(this.q, this.m.a(this.q));
    }

    public void onWindowVisibilityChanged(int i2) {
        if (((Boolean) this.sdk.a(g3.b7)).booleanValue() && this.l.h()) {
            if (r7.b(i2)) {
                if (o.a()) {
                    this.logger.a(this.tag, "Ad view visible");
                }
                this.l.d();
                return;
            }
            if (o.a()) {
                this.logger.a(this.tag, "Ad view hidden");
            }
            this.l.c();
        }
    }

    public void setCustomData(String str) {
        if (this.q != null && o.a()) {
            o oVar = this.logger;
            String str2 = this.tag;
            StringBuilder OooOOO0 = C2371HISPj7KHQ7.OooOOO0("Setting custom data (", str, ") for Ad Unit ID (");
            OooOOO0.append(this.adUnitId);
            OooOOO0.append(") after an ad has been loaded already.");
            oVar.k(str2, OooOOO0.toString());
        }
        a7.b(str, this.tag);
        this.h = str;
    }

    public void setExtraParameter(String str, String str2) {
        super.setExtraParameter(str, str2);
        a(str, str2);
    }

    public void setPlacement(String str) {
        if (this.q != null && o.a()) {
            o oVar = this.logger;
            String str2 = this.tag;
            StringBuilder OooOOO0 = C2371HISPj7KHQ7.OooOOO0("Setting placement (", str, ") for Ad Unit ID (");
            OooOOO0.append(this.adUnitId);
            OooOOO0.append(") after an ad has been loaded already.");
            oVar.k(str2, OooOOO0.toString());
        }
        this.g = str;
    }

    public void setPublisherBackgroundColor(int i2) {
        this.e = (long) i2;
    }

    public void startAutoRefresh() {
        this.u = false;
        if (this.l.g()) {
            this.l.m();
            if (o.a()) {
                o oVar = this.logger;
                String str = this.tag;
                oVar.a(str, "Resumed auto-refresh with remaining time: " + this.l.b() + "ms");
            }
        } else if (o.a()) {
            this.logger.a(this.tag, "Ignoring call to startAutoRefresh() - ad refresh is not paused");
        }
    }

    public void stopAutoRefresh() {
        if (this.q != null) {
            if (o.a()) {
                o oVar = this.logger;
                String str = this.tag;
                oVar.a(str, "Pausing auto-refresh with remaining time: " + this.l.b() + "ms");
            }
            this.l.j();
        } else if (this.y || ((Boolean) this.sdk.a(g3.d7)).booleanValue()) {
            this.u = true;
        } else {
            o.j(this.tag, "Stopping auto-refresh has no effect until after the first ad has been loaded.");
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("MaxAdView{adUnitId='");
        sb.append(this.adUnitId);
        sb.append("', adListener=");
        Object obj = this.adListener;
        if (obj == this.f3377b) {
            obj = "this";
        }
        sb.append(obj);
        sb.append(", isDestroyed=");
        return C2371HISPj7KHQ7.OooO0oo(sb, a(), '}');
    }

    /* access modifiers changed from: private */
    public void d(s2 s2Var) {
        AppLovinSdkUtils.runOnUiThread(new C3422Wja3o2vx62(this, s2Var, 0));
    }

    private void e() {
        this.v.set(false);
        if (this.f != null) {
            i();
        } else if (!b()) {
            if (o.a()) {
                this.logger.a(this.tag, "Refreshing ad from network...");
            }
            loadAd(h.REFRESH);
        } else if (this.t) {
            if (o.a()) {
                this.logger.a(this.tag, "Refreshing ad from network due to viewability requirements not met for refresh request...");
            }
            loadAd(h.REFRESH);
        } else {
            if (o.a()) {
                this.logger.b(this.tag, "Ignoring attempt to refresh ad - either still waiting for precache or did not attempt request due to visibility requirement not met");
            }
            this.v.set(true);
        }
    }

    private void f() {
        boolean z2;
        boolean z3;
        synchronized (this.p) {
            try {
                z2 = false;
                this.v.set(false);
                z3 = this.f != null;
                if (!z3) {
                    if (b()) {
                        if (!this.t) {
                            if (o.a()) {
                                this.logger.b(this.tag, "Ignoring attempt to refresh ad - either still waiting for precache or did not attempt request due to visibility requirement not met");
                            }
                            this.v.set(true);
                        } else if (o.a()) {
                            this.logger.a(this.tag, "Refreshing ad from network due to viewability requirements not met for refresh request...");
                        }
                    } else if (o.a()) {
                        this.logger.a(this.tag, "Refreshing ad from network...");
                    }
                    z2 = true;
                }
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
        if (z3) {
            i();
        } else if (z2) {
            loadAd(h.REFRESH);
        }
    }

    /* access modifiers changed from: private */
    public void g() {
        h();
        if (this.f != null) {
            this.sdk.X().destroyAd(this.f);
        }
        synchronized (this.o) {
            this.x = true;
        }
        this.l.a();
        this.sdk.j().b((i.b) this);
        if (this.sdk.R() != null) {
            this.sdk.R().c(this.adUnitId, this.c);
        } else {
            this.sdk.Q().c(this.adUnitId, this.c);
        }
        super.destroy();
    }

    private void h() {
        s2 s2Var;
        MaxAdView maxAdView = this.f3377b;
        if (maxAdView != null) {
            r.a(maxAdView, this.d);
        }
        this.n.b();
        synchronized (this.o) {
            s2Var = this.q;
        }
        MaxAd maxAd = this.r;
        if (maxAd != null && maxAd.equals(s2Var)) {
            if (o.a()) {
                this.logger.a(this.tag, "Collapsing ad manually for removed ad.");
            }
            l2.b((MaxAdListener) this.j, maxAd);
        }
        if (s2Var != null) {
            this.sdk.X().destroyAd(s2Var);
        }
    }

    private void i() {
        if (o.a()) {
            o oVar = this.logger;
            String str = this.tag;
            oVar.a(str, "Rendering for cached ad: " + this.f + "...");
        }
        this.j.onAdLoaded(this.f);
        this.f = null;
    }

    public void loadAd(h hVar) {
        if (o.a()) {
            o oVar = this.logger;
            String str = this.tag;
            oVar.a(str, "" + this + " Loading ad for " + this.adUnitId + "...");
        }
        boolean z2 = this.y || ((Boolean) this.sdk.a(g3.d7)).booleanValue();
        if (z2 && !this.l.g() && this.l.h()) {
            String str2 = this.tag;
            o.h(str2, "Unable to load a new ad. An ad refresh has already been scheduled in " + TimeUnit.MILLISECONDS.toSeconds(this.l.b()) + " seconds.");
        } else if (!z2) {
            if (o.a()) {
                this.logger.a(this.tag, "Loading ad...");
            }
            a(hVar, (a.C0012a) this.j);
        } else if (this.f != null) {
            if (o.a()) {
                this.logger.a(this.tag, "Rendering cached ad");
            }
            i();
        } else if (this.w) {
            if (o.a()) {
                this.logger.a(this.tag, "Waiting for precache ad to load to render");
            }
            this.v.set(true);
        } else {
            if (o.a()) {
                this.logger.a(this.tag, "Loading ad...");
            }
            a(hVar, (a.C0012a) this.j);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void b(s2 s2Var) {
        View y2 = s2Var.y();
        String str = y2 == null ? "MaxAdView does not have a loaded ad view" : null;
        MaxAdView maxAdView = this.f3377b;
        if (maxAdView == null) {
            str = "MaxAdView does not have a parent view";
        }
        if (str != null) {
            if (o.a()) {
                this.logger.b(this.tag, str);
            }
            MaxErrorImpl maxErrorImpl = new MaxErrorImpl(-1, str);
            if (o.a()) {
                o oVar = this.logger;
                String str2 = this.tag;
                StringBuilder sb = new StringBuilder("MaxAdListener.onAdDisplayFailed(ad=");
                sb.append(s2Var);
                sb.append(", error=");
                sb.append(maxErrorImpl);
                sb.append("), listener=");
                C3038OoooO.OooOOOO(sb, this.adListener, oVar, str2);
            }
            l2.a(this.adListener, (MaxAd) s2Var, (MaxError) maxErrorImpl, true);
            this.sdk.X().processAdDisplayErrorPostbackForUserError(maxErrorImpl, s2Var);
            return;
        }
        h();
        a(s2Var);
        if (s2Var.j0()) {
            this.n.a((y2) s2Var);
        }
        maxAdView.setDescendantFocusability(393216);
        if (s2Var.l0() != Long.MAX_VALUE) {
            this.d.setBackgroundColor((int) s2Var.l0());
        } else {
            long j2 = this.e;
            if (j2 != Long.MAX_VALUE) {
                this.d.setBackgroundColor((int) j2);
            } else {
                this.d.setBackgroundColor(0);
            }
        }
        maxAdView.addView(y2);
        a(y2, s2Var);
        this.sdk.z().d(s2Var);
        c(s2Var);
        synchronized (this.o) {
            this.q = s2Var;
        }
        if (o.a()) {
            this.logger.a(this.tag, "Scheduling impression for ad manually...");
        }
        this.sdk.X().processRawAdImpression(s2Var, this.j);
        if (StringUtils.isValidString(this.q.getAdReviewCreativeId())) {
            l2.a(this.adReviewListener, this.q.getAdReviewCreativeId(), (MaxAd) this.q, true);
        }
        AppLovinSdkUtils.runOnUiThreadDelayed(new C3422Wja3o2vx62(this, s2Var, 1), s2Var.n0());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void c() {
        if (o.a()) {
            this.logger.a(this.tag, "Loading ad for precache request...");
        }
        a(h.SEQUENTIAL_OR_PRECACHE, (a.C0012a) this.k);
    }

    private void d() {
        if (b()) {
            if (o.a()) {
                this.logger.a(this.tag, "Scheduling refresh precache request now");
            }
            this.w = true;
            this.sdk.q0().a((w4) new f6(this.sdk, "loadMaxAdForPrecacheRequest", new C3421HISPj7KHQ7(this, 1)), r5.b.MEDIATION);
        }
    }

    private void c(s2 s2Var) {
        int height = this.f3377b.getHeight();
        int width = this.f3377b.getWidth();
        if (height > 0 || width > 0) {
            int pxToDp = AppLovinSdkUtils.pxToDp(this.a, height);
            int pxToDp2 = AppLovinSdkUtils.pxToDp(this.a, width);
            MaxAdFormat format = s2Var.getFormat();
            int height2 = (this.D ? format.getAdaptiveSize(pxToDp2, this.f3377b.getContext()) : format.getSize()).getHeight();
            int min = Math.min(format.getSize().getWidth(), k0.b(this.a).x);
            if (pxToDp < height2 || pxToDp2 < min) {
                StringBuilder BsUTWEAMAI = C8900eyd3OXAZgV.BsUTWEAMAI(pxToDp2, pxToDp, "\n**************************************************\n`MaxAdView` size ", "x", " dp smaller than required ");
                BsUTWEAMAI.append(this.D ? "adaptive " : "");
                BsUTWEAMAI.append("size: ");
                BsUTWEAMAI.append(min);
                BsUTWEAMAI.append("x");
                String OooO0o0 = C2371HISPj7KHQ7.OooO0o0(BsUTWEAMAI, height2, " dp\nSome mediated networks (e.g. Google Ad Manager) may not render correctly\n**************************************************\n");
                if (o.a()) {
                    this.logger.b("AppLovinSdk", OooO0o0);
                }
            }
        }
    }

    private void a(h hVar, a.C0012a aVar) {
        if (a()) {
            boolean c2 = a7.c(this.sdk);
            this.sdk.E().a(y1.w0, "attemptingToLoadDestroyedAdView", (Map) CollectionUtils.hashMap("details", "debug=" + c2));
            if (!c2) {
                o.h(this.tag, "Failed to load new ad - this instance is already destroyed");
                return;
            }
            throw new IllegalStateException("Failed to load new ad - this instance is already destroyed for ad unit ID: " + this.adUnitId);
        }
        AppLovinSdkUtils.runOnUiThread(true, new SJowARcXwM(this, 28, aVar, hVar));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a(a.C0012a aVar, h hVar) {
        int adaptiveWidth;
        s2 s2Var = this.q;
        if (s2Var != null) {
            long a2 = this.m.a(s2Var);
            this.extraParameters.put("visible_ad_ad_unit_id", this.q.getAdUnitId());
            this.extraParameters.put("viewability_flags", Long.valueOf(a2));
        } else {
            this.extraParameters.remove("visible_ad_ad_unit_id");
            this.extraParameters.remove("viewability_flags");
        }
        int pxToDp = AppLovinSdkUtils.pxToDp(this.f3377b.getContext(), this.f3377b.getWidth());
        int pxToDp2 = AppLovinSdkUtils.pxToDp(this.f3377b.getContext(), this.f3377b.getHeight());
        this.extraParameters.put("viewport_width", Integer.valueOf(pxToDp));
        this.extraParameters.put("viewport_height", Integer.valueOf(pxToDp2));
        this.extraParameters.put("auto_refresh_stopped", Boolean.valueOf(this.l.g() || this.u));
        this.extraParameters.put("auto_retries_disabled", Boolean.valueOf(this.z));
        MaxAdViewConfiguration maxAdViewConfiguration = this.i;
        if (!(maxAdViewConfiguration == null || (adaptiveWidth = maxAdViewConfiguration.getAdaptiveWidth()) <= 0 || pxToDp == adaptiveWidth)) {
            o.j(this.tag, C5436HISPj7KHQ7.BsUTWEAMAI(adaptiveWidth, pxToDp, "The requested adaptive ad view width (", " dp) is different from the MaxAdView width (", " dp)."));
        }
        if (o.a()) {
            o oVar = this.logger;
            String str = this.tag;
            oVar.a(str, "Loading " + this.adFormat.getLabel().toLowerCase(Locale.ENGLISH) + " ad for '" + this.adUnitId + "' and notifying " + aVar + "...");
        }
        this.sdk.X().loadAd(this.adUnitId, this.c, this.adFormat, hVar, this.localExtraParameters, this.extraParameters, this.a, aVar);
    }

    private void a(String str, String str2) {
        if ("allow_pause_auto_refresh_immediately".equalsIgnoreCase(str)) {
            if (o.a()) {
                C3038OoooO.OooOOO0("Updated allow immediate auto-refresh pause and ad load to: ", str2, this.logger, this.tag);
            }
            this.y = Boolean.parseBoolean(str2);
        } else if ("disable_auto_retries".equalsIgnoreCase(str)) {
            if (o.a()) {
                C3038OoooO.OooOOO0("Updated disable auto-retries to: ", str2, this.logger, this.tag);
            }
            this.z = Boolean.parseBoolean(str2);
        } else if ("disable_precache".equalsIgnoreCase(str)) {
            if (o.a()) {
                C3038OoooO.OooOOO0("Updated precached disabled to: ", str2, this.logger, this.tag);
            }
            this.A = Boolean.parseBoolean(str2);
        } else if ("should_stop_auto_refresh_on_ad_expand".equals(str)) {
            if (o.a()) {
                C3038OoooO.OooOOO0("Updated should stop auto-refresh on ad expand to: ", str2, this.logger, this.tag);
            }
            this.B = Boolean.parseBoolean(str2);
        } else if ("force_precache".equals(str)) {
            if (o.a()) {
                C3038OoooO.OooOOO0("Updated force precache to: ", str2, this.logger, this.tag);
            }
            this.C = Boolean.parseBoolean(str2);
        } else if ("adaptive_banner".equalsIgnoreCase(str)) {
            if (o.a()) {
                C3038OoooO.OooOOO0("Updated is adaptive banner to: ", str2, this.logger, this.tag);
            }
            if (this.i == null) {
                o.h(this.tag, "You configured adaptive banners incorrectly by setting extra parameters to the MaxAdView! Please configure adaptive banners via MaxAdViewConfiguration instead. Learn more: https://developers.applovin.com/en/max/android/ad-formats/banner-and-mrec-ads#adaptive-banners");
            }
            this.D = Boolean.parseBoolean(str2);
            setLocalExtraParameter(str, str2);
        }
    }

    /* access modifiers changed from: private */
    public void b(MaxAd maxAd) {
        boolean compareAndSet;
        this.w = false;
        synchronized (this.p) {
            try {
                compareAndSet = this.v.compareAndSet(true, false);
                if (!compareAndSet) {
                    if (o.a()) {
                        this.logger.a(this.tag, "Saving precache ad...");
                    }
                    s2 s2Var = (s2) maxAd;
                    this.f = s2Var;
                    s2Var.g(this.g);
                    this.f.f(this.h);
                }
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
        if (compareAndSet) {
            if (o.a()) {
                o oVar = this.logger;
                String str = this.tag;
                oVar.a(str, "Rendering precache request ad: " + maxAd.getAdUnitId() + "...");
            }
            this.j.onAdLoaded(maxAd);
        }
    }

    private boolean b() {
        if (this.A) {
            return false;
        }
        return ((Boolean) this.sdk.a(g3.k7)).booleanValue();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a(s2 s2Var) {
        long a2 = this.m.a(s2Var);
        if (!s2Var.j0()) {
            a(s2Var, a2);
        }
        a(a2);
    }

    /* access modifiers changed from: private */
    public void a(MaxError maxError) {
        if (a()) {
            if (o.a()) {
                o oVar = this.logger;
                String str = this.tag;
                oVar.a(str, "Ad load failure with ad unit ID '" + this.adUnitId + "' occured after MaxAdView was destroyed.");
            }
        } else if (this.sdk.c(g3.X6).contains(String.valueOf(maxError.getCode()))) {
            this.sdk.O();
            if (o.a()) {
                o O = this.sdk.O();
                String str2 = this.tag;
                O.a(str2, "Ignoring banner ad refresh for error code " + maxError.getCode());
            }
        } else if (this.u || this.l.g()) {
            if (this.w) {
                if (o.a()) {
                    this.logger.a(this.tag, "Refresh precache failed when auto-refresh is stopped");
                }
                this.w = false;
            }
            if (this.v.get()) {
                if (o.a()) {
                    o oVar2 = this.logger;
                    String str3 = this.tag;
                    StringBuilder sb = new StringBuilder("Refresh precache failed - MaxAdListener.onAdLoadFailed(adUnitId=");
                    sb.append(this.adUnitId);
                    sb.append(", error=");
                    sb.append(maxError);
                    sb.append("), listener=");
                    C3038OoooO.OooOOOO(sb, this.adListener, oVar2, str3);
                }
                l2.a(this.adListener, this.adUnitId, maxError, true);
            }
        } else {
            this.t = true;
            this.w = false;
            long longValue = ((Long) this.sdk.a(g3.W6)).longValue();
            if (longValue >= 0) {
                this.sdk.O();
                if (o.a()) {
                    o O2 = this.sdk.O();
                    String str4 = this.tag;
                    StringBuilder OooOO0o = C0810OooO0o.OooOO0o("Scheduling failed banner ad refresh ", " milliseconds from now for '", longValue);
                    OooOO0o.append(this.adUnitId);
                    OooOO0o.append("'...");
                    O2.a(str4, OooOO0o.toString());
                }
                this.l.a(longValue);
            }
        }
    }

    private void a(View view, s2 s2Var) {
        int i2;
        int o0 = s2Var.o0();
        int m0 = s2Var.m0();
        int i3 = -1;
        if (o0 == -1) {
            i2 = -1;
        } else {
            i2 = AppLovinSdkUtils.dpToPx(view.getContext(), o0);
        }
        if (m0 != -1) {
            i3 = AppLovinSdkUtils.dpToPx(view.getContext(), m0);
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new RelativeLayout.LayoutParams(i2, i3);
        } else {
            layoutParams.width = i2;
            layoutParams.height = i3;
        }
        if (layoutParams instanceof RelativeLayout.LayoutParams) {
            if (o.a()) {
                this.logger.a(this.tag, C5436HISPj7KHQ7.BsUTWEAMAI(i2, i3, "Pinning ad view to MAX ad view with width: ", " and height: ", "."));
            }
            RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
            for (int addRule : r7.a(this.f3377b.getGravity(), 10, 14)) {
                layoutParams2.addRule(addRule);
            }
        }
        view.setLayoutParams(layoutParams);
    }

    private void a(s2 s2Var, long j2) {
        if (o.a()) {
            this.logger.a(this.tag, "Scheduling viewability impression for ad...");
        }
        this.sdk.X().processViewabilityAdImpressionPostback(s2Var, j2, this.j);
    }

    private void a(long j2) {
        if (!a7.a(j2, ((Long) this.sdk.a(g3.j7)).longValue()) || this.C) {
            if (o.a()) {
                this.logger.a(this.tag, "No undesired viewability flags matched or forcing precache - scheduling viewability");
            }
            this.t = false;
            d();
            return;
        }
        if (o.a()) {
            o oVar = this.logger;
            String str = this.tag;
            oVar.a(str, "Undesired flags matched - current: " + Long.toBinaryString(j2) + ", undesired: " + Long.toBinaryString(j2));
        }
        if (o.a()) {
            this.logger.a(this.tag, "Waiting for refresh timer to manually fire request");
        }
        this.t = true;
    }

    /* access modifiers changed from: private */
    public void a(MaxAd maxAd) {
        this.w = false;
        if (this.v.compareAndSet(true, false)) {
            if (o.a()) {
                o oVar = this.logger;
                String str = this.tag;
                oVar.a(str, "Rendering precache request ad: " + maxAd.getAdUnitId() + "...");
            }
            this.j.onAdLoaded(maxAd);
            return;
        }
        if (o.a()) {
            this.logger.a(this.tag, "Saving precache ad...");
        }
        s2 s2Var = (s2) maxAd;
        this.f = s2Var;
        s2Var.g(this.g);
        this.f.f(this.h);
    }

    /* access modifiers changed from: private */
    public boolean a() {
        boolean z2;
        synchronized (this.o) {
            z2 = this.x;
        }
        return z2;
    }
}
