package com.ironsource;

import android.app.Activity;
import androidx.core.app.NotificationCompat;
import com.ironsource.environment.ContextProvider;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.ads.nativead.AdapterNativeAdData;
import com.ironsource.mediationsdk.adunit.adapter.internal.AdapterNativeAdInterface;
import com.ironsource.mediationsdk.adunit.adapter.internal.BaseAdAdapter;
import com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdListener;
import com.ironsource.mediationsdk.adunit.adapter.internal.nativead.AdapterNativeAdViewBinder;
import com.ironsource.mediationsdk.adunit.adapter.listener.NativeAdListener;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdData;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.model.Placement;
import com.ironsource.s7;
import java.util.Arrays;
import java.util.Map;
import oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7;
import oOOO0O0O.o0oo0OOO.C6573cWbN6pumKk;
import oOOO0O0O.o0oo0OoO.C6610SJowARcXwM;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class go extends s7<p2> implements NativeAdListener, b2 {
    @Nullable
    private AdapterNativeAdData r;
    @Nullable
    private AdapterNativeAdViewBinder s;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public go(@NotNull vq vqVar, @NotNull k1 k1Var, @Nullable BaseAdAdapter<?, AdapterAdListener> baseAdAdapter, @Nullable Placement placement, @NotNull m5 m5Var, @Nullable p2 p2Var) {
        super(vqVar, k1Var, baseAdAdapter, new a3(k1Var.g(), k1Var.g().getNativeAdSettings(), IronSource.AD_UNIT.NATIVE_AD), m5Var, p2Var);
        C8255OooO0o0.OooOOO0(vqVar, "threadInterface");
        C8255OooO0o0.OooOOO0(k1Var, "adSmashData");
        C8255OooO0o0.OooOOO0(m5Var, "item");
        this.g = placement;
    }

    private final void J() {
        lw lwVar;
        IronLog.INTERNAL.verbose(d());
        if (y()) {
            super.onAdOpened();
        } else if (this.e != s7.h.FAILED) {
            String format = String.format("unexpected onAdOpened for %s, state - %s", Arrays.copyOf(new Object[]{k(), this.e}, 2));
            c2 c2Var = this.d;
            if (c2Var != null && (lwVar = c2Var.j) != null) {
                lwVar.q(format);
            }
        }
    }

    public void G() {
        lw lwVar;
        if (!(this.c instanceof AdapterNativeAdInterface)) {
            IronLog.INTERNAL.error(a("adapter not instance of AdapterNativeAdInterface"));
        } else if (ContextProvider.getInstance().getCurrentActiveActivity() != null) {
            BaseAdAdapter<?, AdapterAdListener> baseAdAdapter = this.c;
            C8255OooO0o0.OooOO0O(baseAdAdapter, "null cannot be cast to non-null type com.ironsource.mediationsdk.adunit.adapter.internal.AdapterNativeAdInterface<com.ironsource.mediationsdk.adunit.adapter.listener.NativeAdListener>");
            AdData adData = this.k;
            C8255OooO0o0.OooOO0o(adData, "mCurrentAdData");
            Activity currentActiveActivity = ContextProvider.getInstance().getCurrentActiveActivity();
            C8255OooO0o0.OooOO0o(currentActiveActivity, "getInstance().currentActiveActivity");
            ((AdapterNativeAdInterface) baseAdAdapter).loadAd(adData, currentActiveActivity, this);
        } else {
            IronLog.INTERNAL.error(a("activity must not be null"));
            c2 c2Var = this.d;
            if (c2Var != null && (lwVar = c2Var.j) != null) {
                lwVar.g("activity must not be null");
            }
        }
    }

    public final void P() {
        bn bnVar;
        lw lwVar;
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(k());
        a(s7.h.NONE);
        BaseAdAdapter<?, AdapterAdListener> baseAdAdapter = this.c;
        if (baseAdAdapter == null) {
            ironLog.warning("mAdapter == null");
            return;
        }
        try {
            if (baseAdAdapter instanceof AdapterNativeAdInterface) {
                AdData adData = this.k;
                C8255OooO0o0.OooOO0o(adData, "mCurrentAdData");
                ((AdapterNativeAdInterface) baseAdAdapter).destroyAd(adData);
            } else {
                ironLog.error(a("adapter not instance of AdapterNativeAdInterface"));
            }
        } catch (Throwable th) {
            StringBuilder OyIbF7L6XB = C5436HISPj7KHQ7.OyIbF7L6XB("destroyNativeAd - exception = ", th);
            OyIbF7L6XB.append(th.getLocalizedMessage());
            String sb = OyIbF7L6XB.toString();
            IronLog.INTERNAL.error(a(sb));
            c2 c2Var = this.d;
            if (!(c2Var == null || (lwVar = c2Var.j) == null)) {
                lwVar.g(sb);
            }
        }
        c2 c2Var2 = this.d;
        if (c2Var2 != null && (bnVar = c2Var2.f) != null) {
            Integer r2 = r();
            C8255OooO0o0.OooOO0o(r2, "sessionDepth");
            bnVar.a(r2.intValue());
        }
    }

    @Nullable
    public final AdapterNativeAdData Q() {
        return this.r;
    }

    @Nullable
    public final AdapterNativeAdViewBinder R() {
        return this.s;
    }

    @NotNull
    public Map<String, Object> a(@NotNull z1 z1Var) {
        C8255OooO0o0.OooOOO0(z1Var, NotificationCompat.CATEGORY_EVENT);
        Map<String, Object> a = super.a(z1Var);
        if (this.g != null) {
            C8255OooO0o0.OooOO0o(a, "data");
            a.put("placement", j());
        }
        C8255OooO0o0.OooOO0o(a, "data");
        return a;
    }

    public void onAdLoadSuccess(@NotNull AdapterNativeAdData adapterNativeAdData, @NotNull AdapterNativeAdViewBinder adapterNativeAdViewBinder) {
        C8255OooO0o0.OooOOO0(adapterNativeAdData, "adapterNativeAdData");
        C8255OooO0o0.OooOOO0(adapterNativeAdViewBinder, "nativeAdViewBinder");
        if (!u().c()) {
            a(adapterNativeAdData, adapterNativeAdViewBinder);
        } else {
            u().a(new C6610SJowARcXwM(this, 1, adapterNativeAdData, adapterNativeAdViewBinder));
        }
    }

    public void onAdOpened() {
        if (!u().c()) {
            J();
        } else {
            u().a(new C6573cWbN6pumKk(this, 24));
        }
    }

    /* access modifiers changed from: private */
    public static final void a(go goVar) {
        C8255OooO0o0.OooOOO0(goVar, "this$0");
        goVar.J();
    }

    /* access modifiers changed from: private */
    public static final void a(go goVar, AdapterNativeAdData adapterNativeAdData, AdapterNativeAdViewBinder adapterNativeAdViewBinder) {
        C8255OooO0o0.OooOOO0(goVar, "this$0");
        C8255OooO0o0.OooOOO0(adapterNativeAdData, "$adapterNativeAdData");
        C8255OooO0o0.OooOOO0(adapterNativeAdViewBinder, "$nativeAdViewBinder");
        goVar.a(adapterNativeAdData, adapterNativeAdViewBinder);
    }

    private final void a(AdapterNativeAdData adapterNativeAdData, AdapterNativeAdViewBinder adapterNativeAdViewBinder) {
        this.r = adapterNativeAdData;
        this.s = adapterNativeAdViewBinder;
        super.onAdLoadSuccess();
    }
}
