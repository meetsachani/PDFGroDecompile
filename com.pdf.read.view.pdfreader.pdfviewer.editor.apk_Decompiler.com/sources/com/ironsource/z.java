package com.ironsource;

import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.ironsource.environment.ContextProvider;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.adunit.adapter.internal.AdapterBaseInterface;
import com.ironsource.mediationsdk.adunit.adapter.internal.BaseAdAdapter;
import com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdListener;
import com.ironsource.mediationsdk.adunit.adapter.listener.NetworkInitializationListener;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdData;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdapterErrorType;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.model.Placement;
import com.ironsource.mediationsdk.utils.ErrorBuilder;
import com.ironsource.o1;
import com.unity3d.mediation.LevelPlayAdInfo;
import com.unity3d.mediation.LevelPlayAdSize;
import java.lang.ref.WeakReference;
import java.util.concurrent.TimeUnit;
import oOOO0O0O.Oooo000.C0588OooO0o0;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o00ooOO.C3409eyd3OXAZgV;
import oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7;
import oOOO0O0O.o0oo0OoO.C6606OooOoo;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public abstract class z implements AdapterAdListener, NetworkInitializationListener {
    @NotNull
    private final u2 a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final a0 f5370b;
    @NotNull
    private final g0 c;
    @NotNull
    private WeakReference<d0> d;
    private e0 e;
    @Nullable
    private final BaseAdAdapter<?, ?> f;
    /* access modifiers changed from: private */
    @Nullable
    public ib g;
    @Nullable
    private ks h;
    private boolean i;
    private boolean j;
    private boolean k;
    /* access modifiers changed from: private */
    public boolean l;
    @NotNull
    private final AdData m;
    @NotNull
    private final m5 n;
    @Nullable
    private final m5 o;
    private final boolean p;
    @NotNull
    private final String q;
    private final int r;
    @NotNull
    private final String s;
    @NotNull
    private final IronSource.AD_UNIT t;
    private final int u;
    @NotNull
    private final h0 v;

    public static final class a extends ks {
        final /* synthetic */ z a;

        public a(z zVar) {
            this.a = zVar;
        }

        public void a() {
            long a2 = ib.a(this.a.g);
            IronLog ironLog = IronLog.INTERNAL;
            z zVar = this.a;
            StringBuilder OooOO0o = C0810OooO0o.OooOO0o("Load duration = ", ", isBidder = ", a2);
            OooOO0o.append(this.a.t());
            ironLog.verbose(zVar.a(OooOO0o.toString()));
            this.a.l = true;
            this.a.f().e().e().a(a2, (int) IronSourceError.ERROR_LOAD_FAILED_TIMEOUT, false);
            this.a.f().e().e().a(a2, IronSourceError.ERROR_LOAD_FAILED_TIMEOUT, "time out", false);
            z zVar2 = this.a;
            IronSourceError buildLoadFailedError = ErrorBuilder.buildLoadFailedError("time out");
            C8255OooO0o0.OooOO0o(buildLoadFailedError, "buildLoadFailedError(errorMessage)");
            zVar2.a(buildLoadFailedError);
        }
    }

    public z(@NotNull u2 u2Var, @NotNull a0 a0Var, @NotNull g0 g0Var, @NotNull d0 d0Var) {
        C8255OooO0o0.OooOOO0(u2Var, "adTools");
        C8255OooO0o0.OooOOO0(a0Var, "instanceData");
        C8255OooO0o0.OooOOO0(g0Var, "adInstancePayload");
        C8255OooO0o0.OooOOO0(d0Var, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.a = u2Var;
        this.f5370b = a0Var;
        this.c = g0Var;
        this.d = new WeakReference<>(d0Var);
        this.m = a0Var.g();
        this.n = a0Var.n();
        this.o = a0Var.p();
        this.p = a0Var.j().j();
        this.q = a0Var.r();
        this.r = a0Var.s();
        this.s = a0Var.w();
        this.t = a0Var.h();
        this.u = a0Var.v();
        this.v = a0Var.t();
        BaseAdAdapter<?, ?> a2 = a(a0Var);
        this.f = a2;
        u2Var.e().a((b2) new b0(u2Var, a0Var, a2));
        u2Var.e().a((b2) new t4(a0Var.k()));
    }

    private final void A() {
        IronLog.INTERNAL.verbose(a(this, (String) null, 1, (Object) null));
        try {
            F();
            z();
        } catch (Throwable th) {
            String OooO0o0 = OooOOO0.OooO0o0(th, C5436HISPj7KHQ7.OyIbF7L6XB("unexpected error while calling adapter.loadAd() - ", th));
            IronLog.INTERNAL.error(a(OooO0o0));
            this.a.e().h().g(OooO0o0);
            a(AdapterErrorType.ADAPTER_ERROR_TYPE_INTERNAL, 510, OooO0o0);
        }
    }

    private final void B() {
        IronLog.INTERNAL.verbose(a(this, (String) null, 1, (Object) null));
        this.a.e().a().a(k());
        d0 d0Var = this.d.get();
        if (d0Var != null) {
            d0Var.a(this);
        }
    }

    private final void C() {
        lw h2;
        String str;
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(a(this, (String) null, 1, (Object) null));
        G();
        if (this.l) {
            c();
            h2 = this.a.e().h();
            str = "instance load success after it was already failed";
        } else if (this.j) {
            h2 = this.a.e().h();
            str = "instance load success after it was already loaded";
        } else {
            this.j = true;
            long a2 = ib.a(this.g);
            ironLog.verbose(a("Load duration = " + a2));
            this.a.e().e().a(a2, false);
            a(o1.a.LoadedSuccessfully);
            e0 e0Var = this.e;
            if (e0Var != null) {
                e0Var.a(this);
                return;
            } else {
                C8255OooO0o0.Ooooo00("loadListener");
                throw null;
            }
        }
        h2.f(str);
    }

    private final void D() {
        IronLog.INTERNAL.verbose(a(this, (String) null, 1, (Object) null));
        if (this.k) {
            this.a.e().h().f("instance opened after it was already opened");
            return;
        }
        this.k = true;
        this.a.e().a().g(k());
        a(o1.a.ShowedSuccessfully);
        d0 d0Var = this.d.get();
        if (d0Var != null) {
            d0Var.b(this);
        }
    }

    private final void E() {
        IronLog.INTERNAL.verbose(a(this, (String) null, 1, (Object) null));
        G();
        if (!this.l) {
            A();
        }
    }

    private final void F() {
        G();
        a a2 = a();
        this.h = a2;
        if (a2 != null) {
            this.a.a((ks) a2, TimeUnit.SECONDS.toMillis((long) n()));
        }
    }

    private final void G() {
        ks ksVar = this.h;
        if (ksVar != null) {
            this.a.b(ksVar);
            this.h = null;
        }
    }

    private final int n() {
        Integer f2 = this.f5370b.n().f();
        return (f2 == null || f2.intValue() <= 0) ? this.f5370b.i().h() : f2.intValue();
    }

    public abstract void a(@NotNull i0 i0Var);

    public void b() {
        IronLog.INTERNAL.verbose(a(this, (String) null, 1, (Object) null));
        G();
        this.a.e().e().a(this.u);
    }

    public void c() {
    }

    @NotNull
    public final IronSource.AD_UNIT d() {
        return this.t;
    }

    @NotNull
    public LevelPlayAdInfo e() {
        String uuid = this.f5370b.i().b().b().toString();
        C8255OooO0o0.OooOO0o(uuid, "instanceData.adUnitData.…roperties.adId.toString()");
        String c2 = this.f5370b.i().b().c();
        String ad_unit = this.f5370b.h().toString();
        C8255OooO0o0.OooOO0o(ad_unit, "instanceData.adFormat.toString()");
        return new LevelPlayAdInfo(uuid, c2, ad_unit, this.f5370b.n().a(k()), this.f5370b.n().d(), (LevelPlayAdSize) null, (String) null, 96, (C8263OyIbF7L6XB) null);
    }

    @NotNull
    public final u2 f() {
        return this.a;
    }

    @Nullable
    public final BaseAdAdapter<?, ?> g() {
        return this.f;
    }

    @NotNull
    public final m5 h() {
        return this.n;
    }

    @NotNull
    public final AdData i() {
        return this.m;
    }

    @Nullable
    public final Placement j() {
        return this.f5370b.i().b().f();
    }

    @NotNull
    public final String k() {
        return this.f5370b.i().l();
    }

    @Nullable
    public final m5 l() {
        return this.o;
    }

    @NotNull
    public final a0 m() {
        return this.f5370b;
    }

    @NotNull
    public final String o() {
        return this.q;
    }

    public void onAdClicked() {
        a((Runnable) new C6606OooOoo(this, 0));
    }

    public void onAdLoadFailed(@NotNull AdapterErrorType adapterErrorType, int i2, @NotNull String str) {
        C8255OooO0o0.OooOOO0(adapterErrorType, "adapterErrorType");
        C8255OooO0o0.OooOOO0(str, "errorMessage");
        a((Runnable) new C3409eyd3OXAZgV(i2, 2, this, adapterErrorType, str));
    }

    public void onAdLoadSuccess() {
        a((Runnable) new C6606OooOoo(this, 1));
    }

    public void onAdOpened() {
        a((Runnable) new C6606OooOoo(this, 2));
    }

    public void onInitFailed(int i2, @Nullable String str) {
        a((Runnable) new C0588OooO0o0((Object) this, i2, (Object) str, 13));
    }

    public void onInitSuccess() {
        a((Runnable) new C6606OooOoo(this, 3));
    }

    @NotNull
    public final String p() {
        return this.s;
    }

    public final int q() {
        return this.r;
    }

    @NotNull
    public final h0 r() {
        return this.v;
    }

    public final int s() {
        return this.u;
    }

    public final boolean t() {
        return this.p;
    }

    public final boolean u() {
        return this.l;
    }

    public final boolean v() {
        return this.j;
    }

    public final boolean w() {
        return this.i;
    }

    public final boolean x() {
        return this.k;
    }

    public boolean y() {
        return this.j;
    }

    public abstract void z();

    private final BaseAdAdapter<?, ?> a(a0 a0Var) {
        return a0Var.i().e().q() ? this.c.b() : this.a.a(a0Var);
    }

    /* access modifiers changed from: private */
    public static final void b(z zVar) {
        C8255OooO0o0.OooOOO0(zVar, "this$0");
        zVar.B();
    }

    /* access modifiers changed from: private */
    public static final void c(z zVar) {
        C8255OooO0o0.OooOOO0(zVar, "this$0");
        zVar.C();
    }

    /* access modifiers changed from: private */
    public static final void d(z zVar) {
        C8255OooO0o0.OooOOO0(zVar, "this$0");
        zVar.D();
    }

    /* access modifiers changed from: private */
    public static final void e(z zVar) {
        C8255OooO0o0.OooOOO0(zVar, "this$0");
        zVar.E();
    }

    private final a a() {
        return new a(this);
    }

    public static /* synthetic */ String a(z zVar, String str, int i2, Object obj) {
        if (obj == null) {
            if ((i2 & 1) != 0) {
                str = null;
            }
            return zVar.a(str);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createLogMessage");
    }

    @NotNull
    public final String a(@Nullable String str) {
        return this.a.a(str, this.s);
    }

    private final void a(int i2, String str) {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(a("error = " + i2 + ", " + str));
        G();
        this.l = true;
        a(AdapterErrorType.ADAPTER_ERROR_TYPE_INTERNAL, i2, str, ib.a(this.g));
        a(new IronSourceError(i2, str));
    }

    public final void a(@NotNull e0 e0Var) {
        C8255OooO0o0.OooOOO0(e0Var, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(a(this, (String) null, 1, (Object) null));
        this.e = e0Var;
        this.i = true;
        try {
            this.a.e().e().a(false);
            this.g = new ib();
            F();
            BaseAdAdapter baseAdAdapter = this.f;
            C8255OooO0o0.OooOO0(baseAdAdapter);
            AdapterBaseInterface networkAdapter = baseAdAdapter.getNetworkAdapter();
            if (networkAdapter != null) {
                networkAdapter.init(this.f5370b.g(), ContextProvider.getInstance().getApplicationContext(), this);
                return;
            }
            String str = "loadAd - network adapter not available " + this.s;
            ironLog.error(a(str));
            a(y1.c(this.f5370b.h()), str);
        } catch (Throwable th) {
            StringBuilder OyIbF7L6XB = C5436HISPj7KHQ7.OyIbF7L6XB("loadAd - exception = ", th);
            OyIbF7L6XB.append(th.getLocalizedMessage());
            String sb = OyIbF7L6XB.toString();
            IronLog.INTERNAL.error(a(sb));
            this.a.e().h().g(sb);
            a(y1.c(this.f5370b.h()), sb);
        }
    }

    private final void a(AdapterErrorType adapterErrorType, int i2, String str) {
        long a2 = ib.a(this.g);
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(a("Load duration = " + a2 + ", error = " + i2 + ", " + str));
        G();
        if (this.l) {
            c();
            this.a.e().h().f("instance load failed after it was already failed");
        } else if (this.j) {
            this.a.e().h().f("instance load failed after it was already loaded");
        } else {
            this.l = true;
            c();
            a(adapterErrorType, i2, str, a2);
            a(new IronSourceError(i2, str));
        }
    }

    private final void a(AdapterErrorType adapterErrorType, int i2, String str, long j2) {
        if (adapterErrorType == AdapterErrorType.ADAPTER_ERROR_TYPE_NO_FILL) {
            this.a.e().e().a(j2, i2);
        } else {
            this.a.e().e().a(j2, i2, str, false);
        }
    }

    /* access modifiers changed from: private */
    public final void a(IronSourceError ironSourceError) {
        a(o1.a.FailedToLoad);
        e0 e0Var = this.e;
        if (e0Var != null) {
            e0Var.a(ironSourceError, this);
        } else {
            C8255OooO0o0.Ooooo00("loadListener");
            throw null;
        }
    }

    public final void a(@NotNull o1.a aVar) {
        C8255OooO0o0.OooOOO0(aVar, "performance");
        this.f5370b.a(aVar);
    }

    /* access modifiers changed from: private */
    public static final void a(z zVar, int i2, String str) {
        C8255OooO0o0.OooOOO0(zVar, "this$0");
        zVar.a(i2, str);
    }

    /* access modifiers changed from: private */
    public static final void a(z zVar, AdapterErrorType adapterErrorType, int i2, String str) {
        C8255OooO0o0.OooOOO0(zVar, "this$0");
        C8255OooO0o0.OooOOO0(adapterErrorType, "$adapterErrorType");
        C8255OooO0o0.OooOOO0(str, "$errorMessage");
        zVar.a(adapterErrorType, i2, str);
    }

    public final void a(@NotNull Runnable runnable) {
        C8255OooO0o0.OooOOO0(runnable, "callback");
        this.a.a(runnable);
    }

    public final void a(boolean z) {
        this.a.e().a().a(z);
    }
}
