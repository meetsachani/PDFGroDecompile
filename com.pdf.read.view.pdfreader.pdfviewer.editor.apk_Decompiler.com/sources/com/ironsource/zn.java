package com.ironsource;

import android.app.Activity;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.ironsource.environment.ContextProvider;
import com.ironsource.mediationsdk.ads.nativead.AdapterNativeAdData;
import com.ironsource.mediationsdk.adunit.adapter.internal.AdapterNativeAdInterface;
import com.ironsource.mediationsdk.adunit.adapter.internal.BaseAdAdapter;
import com.ironsource.mediationsdk.adunit.adapter.internal.nativead.AdapterNativeAdViewBinder;
import com.ironsource.mediationsdk.adunit.adapter.listener.NativeAdListener;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdData;
import com.ironsource.mediationsdk.logger.IronLog;
import oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class zn extends z implements NativeAdListener {
    @Nullable
    private AdapterNativeAdData w;
    @Nullable
    private AdapterNativeAdViewBinder x;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public zn(@NotNull u2 u2Var, @NotNull a0 a0Var, @NotNull g0 g0Var, @NotNull d0 d0Var) {
        super(u2Var, a0Var, g0Var, d0Var);
        C8255OooO0o0.OooOOO0(u2Var, "adTools");
        C8255OooO0o0.OooOOO0(a0Var, "instanceData");
        C8255OooO0o0.OooOOO0(g0Var, "adInstancePayload");
        C8255OooO0o0.OooOOO0(d0Var, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
    }

    @Nullable
    public final AdapterNativeAdData H() {
        return this.w;
    }

    @Nullable
    public final AdapterNativeAdViewBinder I() {
        return this.x;
    }

    public void a(@NotNull i0 i0Var) {
        C8255OooO0o0.OooOOO0(i0Var, "adInstancePresenter");
        i0Var.a(this);
    }

    public void b() {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(p());
        if (g() == null) {
            ironLog.warning("adapter == null");
            return;
        }
        try {
            if (g() instanceof AdapterNativeAdInterface) {
                BaseAdAdapter<?, ?> g = g();
                C8255OooO0o0.OooOO0O(g, "null cannot be cast to non-null type com.ironsource.mediationsdk.adunit.adapter.internal.AdapterNativeAdInterface<*>");
                ((AdapterNativeAdInterface) g).destroyAd(i());
            } else {
                ironLog.error(a("adapter not instance of AdapterNativeAdInterface"));
            }
        } catch (Throwable th) {
            StringBuilder OyIbF7L6XB = C5436HISPj7KHQ7.OyIbF7L6XB("destroyNativeAd - exception = ", th);
            OyIbF7L6XB.append(th.getLocalizedMessage());
            String sb = OyIbF7L6XB.toString();
            IronLog.INTERNAL.error(a(sb));
            f().e().h().g(sb);
        }
        super.b();
    }

    public void onAdLoadSuccess(@NotNull AdapterNativeAdData adapterNativeAdData, @NotNull AdapterNativeAdViewBinder adapterNativeAdViewBinder) {
        C8255OooO0o0.OooOOO0(adapterNativeAdData, "adapterNativeAdData");
        C8255OooO0o0.OooOOO0(adapterNativeAdViewBinder, "nativeAdViewBinder");
        this.w = adapterNativeAdData;
        this.x = adapterNativeAdViewBinder;
        super.onAdLoadSuccess();
    }

    public void z() {
        if (g() instanceof AdapterNativeAdInterface) {
            AdData i = i();
            if (ContextProvider.getInstance().getCurrentActiveActivity() != null) {
                BaseAdAdapter<?, ?> g = g();
                C8255OooO0o0.OooOO0O(g, "null cannot be cast to non-null type com.ironsource.mediationsdk.adunit.adapter.internal.AdapterNativeAdInterface<com.ironsource.mediationsdk.adunit.adapter.listener.NativeAdListener>");
                Activity currentActiveActivity = ContextProvider.getInstance().getCurrentActiveActivity();
                C8255OooO0o0.OooOO0o(currentActiveActivity, "getInstance().currentActiveActivity");
                ((AdapterNativeAdInterface) g).loadAd(i, currentActiveActivity, this);
                return;
            }
            IronLog.INTERNAL.error(a("activity must not be null"));
            f().e().h().g("activity must not be null");
            return;
        }
        IronLog.INTERNAL.error(a("adapter not instance of AdapterNativeAdInterface"));
    }

    public final void a(@NotNull sn snVar) {
        C8255OooO0o0.OooOOO0(snVar, "nativeAdBinder");
        snVar.a(this.w);
        snVar.a(this.x);
    }
}
