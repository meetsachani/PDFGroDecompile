package com.ironsource;

import android.view.View;
import android.widget.FrameLayout;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.ironsource.environment.ContextProvider;
import com.ironsource.mediationsdk.ISBannerSize;
import com.ironsource.mediationsdk.IronSourceBannerLayout;
import com.ironsource.mediationsdk.adunit.adapter.internal.AdapterBannerInterface;
import com.ironsource.mediationsdk.adunit.adapter.internal.BaseAdAdapter;
import com.ironsource.mediationsdk.adunit.adapter.listener.BannerAdListener;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdData;
import com.ironsource.mediationsdk.impressionData.ImpressionData;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.model.Placement;
import com.unity3d.mediation.LevelPlayAdInfo;
import java.lang.ref.WeakReference;
import java.util.Map;
import oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7;
import oOOO0O0O.o0oo0OoO.C6585OooO0o0;
import oOOO0O0O.o0oo0OoO.C6605OooOoOO;
import oOOO0O0O.o0oo0OoO.C6610SJowARcXwM;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class x5 extends z implements BannerAdListener {
    @NotNull
    private WeakReference<z5> w;
    @Nullable
    private View x;
    @Nullable
    private FrameLayout.LayoutParams y;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public x5(@NotNull u2 u2Var, @NotNull a0 a0Var, @NotNull g0 g0Var, @NotNull z5 z5Var) {
        super(u2Var, a0Var, g0Var, z5Var);
        C8255OooO0o0.OooOOO0(u2Var, "adTools");
        C8255OooO0o0.OooOOO0(a0Var, "instanceData");
        C8255OooO0o0.OooOOO0(g0Var, "adInstancePayload");
        C8255OooO0o0.OooOOO0(z5Var, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.w = new WeakReference<>(z5Var);
    }

    private final ISBannerSize H() {
        u2 f = f();
        u1 i = m().i();
        C8255OooO0o0.OooOO0O(i, "null cannot be cast to non-null type com.unity3d.mediation.internal.ads.controllers.adunits.data.BannerAdUnitData");
        return f.a(((m6) i).b().h());
    }

    private final void I() {
        Placement j = j();
        if (j != null) {
            f().e().a().f(j.getPlacementName());
        }
        z5 z5Var = this.w.get();
        if (z5Var != null) {
            z5Var.a(this);
        }
    }

    private final void J() {
        Placement j = j();
        if (j != null) {
            f().e().a().c(j.getPlacementName());
        }
        z5 z5Var = this.w.get();
        if (z5Var != null) {
            z5Var.b(this);
        }
    }

    private final void K() {
        Placement j = j();
        if (j != null) {
            f().e().a().h(j.getPlacementName());
        }
        z5 z5Var = this.w.get();
        if (z5Var != null) {
            z5Var.c(this);
        }
    }

    /* access modifiers changed from: private */
    public static final void c(x5 x5Var) {
        C8255OooO0o0.OooOOO0(x5Var, "this$0");
        x5Var.J();
    }

    /* access modifiers changed from: private */
    public static final void d(x5 x5Var) {
        C8255OooO0o0.OooOOO0(x5Var, "this$0");
        x5Var.K();
    }

    public void a(@NotNull i0 i0Var) {
        C8255OooO0o0.OooOOO0(i0Var, "adInstancePresenter");
        i0Var.a(this);
    }

    public void b() {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(p());
        xm.a((xm) f(), (Runnable) new C6605OooOoOO(this, 0), 0, 2, (Object) null);
        if (g() == null) {
            ironLog.warning("adapter == null");
            return;
        }
        try {
            if (g() instanceof AdapterBannerInterface) {
                BaseAdAdapter<?, ?> g = g();
                C8255OooO0o0.OooOO0O(g, "null cannot be cast to non-null type com.ironsource.mediationsdk.adunit.adapter.internal.AdapterBannerInterface<*>");
                ((AdapterBannerInterface) g).destroyAd(i());
            } else {
                ironLog.error(a("adapter not instance of AdapterBannerInterface"));
            }
        } catch (Throwable th) {
            StringBuilder OyIbF7L6XB = C5436HISPj7KHQ7.OyIbF7L6XB("destroyBanner - exception = ", th);
            OyIbF7L6XB.append(th.getLocalizedMessage());
            String sb = OyIbF7L6XB.toString();
            IronLog.INTERNAL.error(a(sb));
            f().e().h().g(sb);
        }
        super.b();
    }

    @NotNull
    public LevelPlayAdInfo e() {
        String uuid = m().i().b().b().toString();
        C8255OooO0o0.OooOO0o(uuid, "instanceData.adUnitData.…roperties.adId.toString()");
        String c = m().i().b().c();
        String ad_unit = m().h().toString();
        C8255OooO0o0.OooOO0o(ad_unit, "instanceData.adFormat.toString()");
        ImpressionData a = m().n().a(k());
        cn d = m().n().d();
        u1 i = m().i();
        C8255OooO0o0.OooOO0O(i, "null cannot be cast to non-null type com.unity3d.mediation.internal.ads.controllers.adunits.data.BannerAdUnitData");
        return new LevelPlayAdInfo(uuid, c, ad_unit, a, d, ((m6) i).b().h(), (String) null, 64, (C8263OyIbF7L6XB) null);
    }

    public void onAdLeftApplication() {
        a((Runnable) new C6605OooOoOO(this, 3));
    }

    public void onAdLoadSuccess(@NotNull View view, @NotNull FrameLayout.LayoutParams layoutParams) {
        C8255OooO0o0.OooOOO0(view, "adView");
        C8255OooO0o0.OooOOO0(layoutParams, "frameLayoutParams");
        xm.a((xm) f(), (Runnable) new C6610SJowARcXwM(this, 8, view, layoutParams), 0, 2, (Object) null);
        super.onAdLoadSuccess();
    }

    public void onAdScreenDismissed() {
        a((Runnable) new C6605OooOoOO(this, 2));
    }

    public void onAdScreenPresented() {
        a((Runnable) new C6605OooOoOO(this, 4));
    }

    public void z() {
        if (g() instanceof AdapterBannerInterface) {
            AdData i = i();
            ISBannerSize H = H();
            Map<String, Object> adUnitData = i.getAdUnitData();
            C8255OooO0o0.OooOO0o(adUnitData, "adData.adUnitData");
            adUnitData.put("bannerLayout", new IronSourceBannerLayout(ContextProvider.getInstance().getApplicationContext(), H));
            BaseAdAdapter<?, ?> g = g();
            C8255OooO0o0.OooOO0O(g, "null cannot be cast to non-null type com.ironsource.mediationsdk.adunit.adapter.internal.AdapterBannerInterface<com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdListener>");
            ((AdapterBannerInterface) g).loadAd(i, ContextProvider.getInstance().getCurrentActiveActivity(), H, this);
            return;
        }
        IronLog.INTERNAL.error(a("adapter not instance of AdapterBannerInterface"));
    }

    /* access modifiers changed from: private */
    public static final void a(x5 x5Var) {
        C8255OooO0o0.OooOOO0(x5Var, "this$0");
        x5Var.x = null;
        x5Var.y = null;
    }

    /* access modifiers changed from: private */
    public static final void e(x5 x5Var) {
        String str;
        C8255OooO0o0.OooOOO0(x5Var, "this$0");
        m0 a = x5Var.f().e().a();
        Placement j = x5Var.j();
        if (j == null || (str = j.getPlacementName()) == null) {
            str = "";
        }
        a.j(str);
    }

    /* access modifiers changed from: private */
    public static final void a(x5 x5Var, View view, FrameLayout.LayoutParams layoutParams) {
        C8255OooO0o0.OooOOO0(x5Var, "this$0");
        C8255OooO0o0.OooOOO0(view, "$adView");
        C8255OooO0o0.OooOOO0(layoutParams, "$frameLayoutParams");
        x5Var.x = view;
        x5Var.y = layoutParams;
    }

    /* access modifiers changed from: private */
    public static final void a(x5 x5Var, xw xwVar) {
        FrameLayout.LayoutParams layoutParams;
        C8255OooO0o0.OooOOO0(x5Var, "this$0");
        C8255OooO0o0.OooOOO0(xwVar, "$viewBinder");
        View view = x5Var.x;
        if (view != null && (layoutParams = x5Var.y) != null) {
            xwVar.a(view, layoutParams, x5Var.f());
            IronLog.INTERNAL.verbose(m1.a(x5Var.f(), "Bind banner view", (String) null, 2, (Object) null));
            x5Var.f().d(new C6605OooOoOO(x5Var, 1));
        }
    }

    public final void a(@NotNull xw xwVar) {
        C8255OooO0o0.OooOOO0(xwVar, "viewBinder");
        xm.a((xm) f(), (Runnable) new C6585OooO0o0(22, this, xwVar), 0, 2, (Object) null);
    }

    /* access modifiers changed from: private */
    public static final void b(x5 x5Var) {
        C8255OooO0o0.OooOOO0(x5Var, "this$0");
        x5Var.I();
    }
}
