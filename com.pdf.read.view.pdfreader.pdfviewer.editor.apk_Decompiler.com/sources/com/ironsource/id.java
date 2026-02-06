package com.ironsource;

import android.app.Activity;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.ironsource.environment.ContextProvider;
import com.ironsource.mediationsdk.adunit.adapter.internal.AdapterAdFullScreenInterface;
import com.ironsource.mediationsdk.adunit.adapter.internal.BaseAdAdapter;
import com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdRewardListener;
import com.ironsource.mediationsdk.adunit.adapter.listener.InterstitialAdListener;
import com.ironsource.mediationsdk.adunit.adapter.listener.RewardedVideoAdListener;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.o1;
import com.unity3d.mediation.rewarded.LevelPlayReward;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import oOOO0O0O.Oooo000.C0588OooO0o0;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7;
import oOOO0O0O.o0oo0OoO.C6582OooO0OO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class id extends z implements InterstitialAdListener, RewardedVideoAdListener, AdapterAdRewardListener {
    @NotNull
    private WeakReference<jd> w;
    @Nullable
    private ib x;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public id(@NotNull u2 u2Var, @NotNull a0 a0Var, @NotNull g0 g0Var, @NotNull jd jdVar) {
        super(u2Var, a0Var, g0Var, jdVar);
        C8255OooO0o0.OooOOO0(u2Var, "adTools");
        C8255OooO0o0.OooOOO0(a0Var, "instanceData");
        C8255OooO0o0.OooOOO0(g0Var, "adInstancePayload");
        C8255OooO0o0.OooOOO0(jdVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.w = new WeakReference<>(jdVar);
    }

    private final void H() {
        this.x = new ib();
        IronLog.INTERNAL.verbose(z.a((z) this, (String) null, 1, (Object) null));
        f().e().a().a(k(), "");
        jd jdVar = this.w.get();
        if (jdVar != null) {
            jdVar.b(this);
        }
        c();
    }

    private final void I() {
        IronLog.INTERNAL.verbose(z.a((z) this, (String) null, 1, (Object) null));
        f().e().a().d(k());
    }

    private final void J() {
        HashMap hashMap = new HashMap();
        Map<String, String> k = f().k();
        if (k != null) {
            for (String next : k.keySet()) {
                hashMap.put(C0810OooO0o.OooO0o("custom_", next), k.get(next));
            }
        }
        long currentTimeMillis = System.currentTimeMillis();
        String a = f().a(currentTimeMillis, o());
        long a2 = ib.a(this.x);
        LevelPlayReward a3 = on.s.d().p().a(k(), m().i().b().c());
        if (a3 == null) {
            a3 = la.a.a();
        }
        LevelPlayReward levelPlayReward = a3;
        f().e().a().a(k(), levelPlayReward.getName(), levelPlayReward.getAmount(), currentTimeMillis, a, a2, hashMap, f().j());
        jd jdVar = this.w.get();
        if (jdVar != null) {
            jdVar.a(this, levelPlayReward);
        }
    }

    private final void K() {
        IronLog.INTERNAL.verbose(z.a((z) this, (String) null, 1, (Object) null));
        f().e().a().l(k());
        jd jdVar = this.w.get();
        if (jdVar != null) {
            jdVar.a(this);
        }
    }

    private final void L() {
        IronLog.INTERNAL.verbose(z.a((z) this, (String) null, 1, (Object) null));
        f().e().a().i(k());
    }

    private final void M() {
        IronLog.INTERNAL.verbose(z.a((z) this, (String) null, 1, (Object) null));
        f().e().a().k(k());
    }

    private final void b(int i, String str) {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(a("error = " + i + ", " + str));
        f().e().a().a(k(), i, str, "");
        a(o1.a.FailedToShow);
        IronSourceError ironSourceError = new IronSourceError(i, str);
        jd jdVar = this.w.get();
        if (jdVar != null) {
            jdVar.a(this, ironSourceError);
        }
        c();
    }

    /* access modifiers changed from: private */
    public static final void d(id idVar) {
        C8255OooO0o0.OooOOO0(idVar, "this$0");
        idVar.K();
    }

    /* access modifiers changed from: private */
    public static final void e(id idVar) {
        C8255OooO0o0.OooOOO0(idVar, "this$0");
        idVar.L();
    }

    /* access modifiers changed from: private */
    public static final void f(id idVar) {
        C8255OooO0o0.OooOOO0(idVar, "this$0");
        idVar.M();
    }

    public final void a(@NotNull Activity activity) {
        C8255OooO0o0.OooOOO0(activity, "activity");
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(a("placementName = " + k()));
        try {
            f().e().a().a(activity, k());
            if (g() instanceof AdapterAdFullScreenInterface) {
                BaseAdAdapter<?, ?> g = g();
                C8255OooO0o0.OooOO0O(g, "null cannot be cast to non-null type com.ironsource.mediationsdk.adunit.adapter.internal.AdapterAdFullScreenInterface<com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdListener>");
                ((AdapterAdFullScreenInterface) g).showAd(i(), this);
                return;
            }
            ironLog.error(a("showAd - adapter not instance of AdapterAdFullScreenInterface"));
            f().e().h().g("showAd - adapter not instance of AdapterAdFullScreenInterface");
        } catch (Throwable th) {
            String OooO0o0 = OooOOO0.OooO0o0(th, C5436HISPj7KHQ7.OyIbF7L6XB("showAd - exception = ", th));
            IronLog.INTERNAL.error(a(OooO0o0));
            f().e().h().g(OooO0o0);
            b(y1.h(m().h()), OooO0o0);
        }
    }

    public void c() {
        if (on.s.d().d().d()) {
            if (g() instanceof AdapterAdFullScreenInterface) {
                BaseAdAdapter<?, ?> g = g();
                C8255OooO0o0.OooOO0O(g, "null cannot be cast to non-null type com.ironsource.mediationsdk.adunit.adapter.internal.AdapterAdFullScreenInterface<*>");
                ((AdapterAdFullScreenInterface) g).disposeAd(m().g());
                return;
            }
            IronLog.INTERNAL.error(a("adapter not instance of AdapterAdFullScreenInterface"));
        }
    }

    public void onAdClosed() {
        a((Runnable) new C6582OooO0OO(this, 4));
    }

    public void onAdEnded() {
        a((Runnable) new C6582OooO0OO(this, 1));
    }

    public void onAdRewarded() {
        a((Runnable) new C6582OooO0OO(this, 2));
    }

    public void onAdShowFailed(int i, @Nullable String str) {
        a((Runnable) new C0588OooO0o0((Object) this, i, (Object) str, 12));
    }

    public void onAdShowSuccess() {
        a((Runnable) new C6582OooO0OO(this, 3));
    }

    public void onAdStarted() {
        a((Runnable) new C6582OooO0OO(this, 5));
    }

    public void onAdVisible() {
        a((Runnable) new C6582OooO0OO(this, 0));
    }

    public void z() {
        if (g() instanceof AdapterAdFullScreenInterface) {
            BaseAdAdapter<?, ?> g = g();
            C8255OooO0o0.OooOO0O(g, "null cannot be cast to non-null type com.ironsource.mediationsdk.adunit.adapter.internal.AdapterAdFullScreenInterface<com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdListener>");
            ((AdapterAdFullScreenInterface) g).loadAd(m().g(), ContextProvider.getInstance().getCurrentActiveActivity(), this);
            return;
        }
        IronLog.INTERNAL.error(a("adapter not instance of AdapterAdFullScreenInterface"));
    }

    /* access modifiers changed from: private */
    public static final void b(id idVar) {
        C8255OooO0o0.OooOOO0(idVar, "this$0");
        idVar.I();
    }

    /* access modifiers changed from: private */
    public static final void c(id idVar) {
        C8255OooO0o0.OooOOO0(idVar, "this$0");
        idVar.J();
    }

    public void a(@NotNull i0 i0Var) {
        C8255OooO0o0.OooOOO0(i0Var, "adInstancePresenter");
        i0Var.a(this);
    }

    /* access modifiers changed from: private */
    public static final void a(id idVar) {
        C8255OooO0o0.OooOOO0(idVar, "this$0");
        idVar.H();
    }

    /* access modifiers changed from: private */
    public static final void a(id idVar, int i, String str) {
        C8255OooO0o0.OooOOO0(idVar, "this$0");
        idVar.b(i, str);
    }
}
