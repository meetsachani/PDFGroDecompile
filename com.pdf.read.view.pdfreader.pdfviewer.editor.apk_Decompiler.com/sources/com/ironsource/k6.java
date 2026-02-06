package com.ironsource;

import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import com.ironsource.environment.ContextProvider;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.IronSourceBannerLayout;
import com.ironsource.mediationsdk.adunit.adapter.internal.AdapterBannerInterface;
import com.ironsource.mediationsdk.adunit.adapter.internal.AdapterBindAdViewInterface;
import com.ironsource.mediationsdk.adunit.adapter.internal.BaseAdAdapter;
import com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdListener;
import com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdViewListener;
import com.ironsource.mediationsdk.adunit.adapter.listener.BannerAdListener;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdData;
import com.ironsource.mediationsdk.l;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.model.Placement;
import com.ironsource.s7;
import java.util.Map;
import oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7;
import org.jetbrains.annotations.NotNull;

public class k6 extends s7<q1> implements BannerAdListener, b2 {
    public static final String t = "bannerLayout";
    public static final String u = "bannerSize";
    private final IronSourceBannerLayout r;
    private final boolean s;

    public class a extends ks {
        final /* synthetic */ View a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ FrameLayout.LayoutParams f4873b;

        public a(View view, FrameLayout.LayoutParams layoutParams) {
            this.a = view;
            this.f4873b = layoutParams;
        }

        public void a() {
            k6.this.a(this.a, this.f4873b);
        }
    }

    public class b extends ks {
        public b() {
        }

        public void a() {
            k6.this.J();
        }
    }

    public k6(vq vqVar, k1 k1Var, BaseAdAdapter<?, AdapterAdViewListener> baseAdAdapter, IronSourceBannerLayout ironSourceBannerLayout, Placement placement, boolean z, m5 m5Var, q1 q1Var) {
        super(vqVar, k1Var, baseAdAdapter, new a3(k1Var.g(), k1Var.g().getBannerSettings(), IronSource.AD_UNIT.BANNER), m5Var, q1Var);
        this.r = ironSourceBannerLayout;
        this.g = placement;
        this.s = z;
    }

    /* access modifiers changed from: private */
    public void J() {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(d());
        if (y()) {
            super.onAdOpened();
        } else if (this.e != s7.h.FAILED) {
            String k = k();
            s7.h hVar = this.e;
            ironLog.error("unexpected onAdOpened for " + k + ", state - " + hVar);
            if (this.d != null) {
                s7.h hVar2 = this.e;
                this.d.j.q("unexpected onAdOpened, state - " + hVar2);
            }
        }
    }

    public void G() {
        BaseAdAdapter<?, AdapterAdListener> baseAdAdapter = this.c;
        if (baseAdAdapter instanceof AdapterBannerInterface) {
            ((AdapterBannerInterface) baseAdAdapter).loadAd(this.k, ContextProvider.getInstance().getCurrentActiveActivity(), this.r.getSize(), this);
        } else {
            IronLog.INTERNAL.error(a("adapter not instance of AdapterBannerInterface"));
        }
    }

    public boolean O() {
        return false;
    }

    public void P() {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(k());
        a(s7.h.NONE);
        BaseAdAdapter<?, AdapterAdListener> baseAdAdapter = this.c;
        if (baseAdAdapter == null) {
            ironLog.warning("mAdapter == null");
            return;
        }
        try {
            if (baseAdAdapter instanceof AdapterBannerInterface) {
                ((AdapterBannerInterface) baseAdAdapter).destroyAd(this.k);
            } else {
                ironLog.error(a("adapter not instance of AdapterBannerInterface"));
            }
        } catch (Throwable th) {
            StringBuilder OyIbF7L6XB = C5436HISPj7KHQ7.OyIbF7L6XB("destroyBanner - exception = ", th);
            OyIbF7L6XB.append(th.getLocalizedMessage());
            OyIbF7L6XB.append(" state = ");
            OyIbF7L6XB.append(this.e);
            String sb = OyIbF7L6XB.toString();
            IronLog.INTERNAL.error(a(sb));
            c2 c2Var = this.d;
            if (c2Var != null) {
                c2Var.j.g(sb);
            }
        }
        c2 c2Var2 = this.d;
        if (c2Var2 != null) {
            c2Var2.f.a(r().intValue());
        }
    }

    public void Q() {
        BaseAdAdapter<?, AdapterAdListener> baseAdAdapter = this.c;
        if (baseAdAdapter instanceof AdapterBindAdViewInterface) {
            ((AdapterBindAdViewInterface) baseAdAdapter).onAdViewBound(this.k);
        }
    }

    public void R() {
        BaseAdAdapter<?, AdapterAdListener> baseAdAdapter = this.c;
        if (baseAdAdapter instanceof AdapterBindAdViewInterface) {
            ((AdapterBindAdViewInterface) baseAdAdapter).onAdViewWillBind(this.k);
        }
    }

    public AdData a(String str, Map<String, Object> map) {
        return new AdData(str, q(), a(map));
    }

    public void onAdLeftApplication() {
        c2 c2Var;
        Placement placement = this.g;
        if (!(placement == null || (c2Var = this.d) == null)) {
            c2Var.i.f(placement.getPlacementName());
        }
        Listener listener = this.f5119b;
        if (listener != null) {
            ((q1) listener).d(this);
        }
    }

    public void onAdLoadSuccess(@NotNull View view, @NotNull FrameLayout.LayoutParams layoutParams) {
        if (!u().c()) {
            a(view, layoutParams);
        } else {
            u().a(new a(view, layoutParams));
        }
    }

    public void onAdOpened() {
        if (!u().c()) {
            J();
        } else {
            u().a(new b());
        }
    }

    public void onAdScreenDismissed() {
        c2 c2Var;
        Placement placement = this.g;
        if (!(placement == null || (c2Var = this.d) == null)) {
            c2Var.i.c(placement.getPlacementName());
        }
        Listener listener = this.f5119b;
        if (listener != null) {
            ((q1) listener).c(this);
        }
    }

    public void onAdScreenPresented() {
        c2 c2Var;
        Placement placement = this.g;
        if (!(placement == null || (c2Var = this.d) == null)) {
            c2Var.i.h(placement.getPlacementName());
        }
        Listener listener = this.f5119b;
        if (listener != null) {
            ((q1) listener).a(this);
        }
    }

    public boolean v() {
        return this.s;
    }

    public Map<String, Object> a(z1 z1Var) {
        Map<String, Object> a2 = super.a(z1Var);
        IronSourceBannerLayout ironSourceBannerLayout = this.r;
        if (ironSourceBannerLayout != null && !ironSourceBannerLayout.isDestroyed()) {
            l.a(a2, this.r.getSize());
        }
        if (this.g != null) {
            a2.put("placement", j());
        }
        return a2;
    }

    public Map<String, Object> a(Map<String, Object> map) {
        Map<String, Object> a2 = super.a(map);
        k1 k1Var = this.a;
        if (!(k1Var == null || this.r == null || !TextUtils.isEmpty(k1Var.g().getCustomNetwork()))) {
            a2.put("bannerLayout", this.r);
        }
        return a2;
    }

    /* access modifiers changed from: private */
    public void a(@NotNull View view, @NotNull FrameLayout.LayoutParams layoutParams) {
        Listener listener;
        super.onAdLoadSuccess();
        if (y() && (listener = this.f5119b) != null) {
            ((q1) listener).a(this, view, layoutParams);
        }
    }
}
