package com.ironsource;

import com.ironsource.i7;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceError;
import oOOO0O0O.o0oo0OOO.C6530OooOO0o;
import oOOO0O0O.o0oo0OoO.C6609R7N8DF4OVS;
import oOOO0O0O.oO0oO0.C8179OooO0oO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class cw extends i7 implements k2, w1 {
    @NotNull
    private final m1 d;
    @NotNull
    private final w6 e;
    @NotNull
    private final l7 f;
    @NotNull
    private final n6 g;
    @Nullable
    private kw h;
    @NotNull
    private final v3 i;
    @NotNull
    private final ax j;
    @NotNull
    private final mn k = new mn(d() ^ true);
    @Nullable
    private a l;
    @NotNull
    private a m;
    private boolean n;
    private boolean o;
    @Nullable
    private r1 p;
    @Nullable
    private IronSourceError q;

    public final class a {
        @NotNull
        private final l6 a;

        /* renamed from: b  reason: collision with root package name */
        public r1 f4680b;
        private boolean c = true;
        final /* synthetic */ cw d;

        public a(cw cwVar, @NotNull n6 n6Var, boolean z) {
            C8255OooO0o0.OooOOO0(n6Var, "bannerAdUnitFactory");
            this.d = cwVar;
            this.a = n6Var.a(z);
        }

        @NotNull
        public final r1 a() {
            r1 r1Var = this.f4680b;
            if (r1Var != null) {
                return r1Var;
            }
            C8255OooO0o0.Ooooo00("adUnitCallback");
            throw null;
        }

        @NotNull
        public final l6 b() {
            return this.a;
        }

        public final boolean c() {
            return this.c;
        }

        public final boolean d() {
            return this.a.d().a();
        }

        public final void e() {
            this.a.a((k2) this.d);
        }

        public final void a(@NotNull r1 r1Var) {
            C8255OooO0o0.OooOOO0(r1Var, "<set-?>");
            this.f4680b = r1Var;
        }

        public final void b(boolean z) {
            this.c = z;
        }

        public final void a(boolean z) {
            this.a.a(z);
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public cw(@NotNull m1 m1Var, @NotNull w6 w6Var, @NotNull i7.b bVar, @NotNull j6 j6Var, @NotNull l7 l7Var, @NotNull n6 n6Var) {
        super(bVar, j6Var);
        C8255OooO0o0.OooOOO0(m1Var, "adTools");
        C8255OooO0o0.OooOOO0(w6Var, "bannerContainer");
        C8255OooO0o0.OooOOO0(bVar, "config");
        C8255OooO0o0.OooOOO0(j6Var, "bannerAdProperties");
        C8255OooO0o0.OooOOO0(l7Var, "bannerStrategyListener");
        C8255OooO0o0.OooOOO0(n6Var, "bannerAdUnitFactory");
        this.d = m1Var;
        this.e = w6Var;
        this.f = l7Var;
        this.g = n6Var;
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(m1.a(m1Var, "refresh interval: " + i() + ", auto refresh: " + d(), (String) null, 2, (Object) null));
        this.i = new v3(m1Var.b());
        this.j = new ax(w6Var);
        this.m = new a(this, n6Var, true);
        this.o = true;
    }

    /* access modifiers changed from: private */
    public static final void a(cw cwVar) {
        C8255OooO0o0.OooOOO0(cwVar, "this$0");
        cwVar.n = true;
        if (cwVar.m.d()) {
            cwVar.l();
        } else if (!cwVar.m.c()) {
            cwVar.k();
            cwVar.h();
            cwVar.a(cwVar.i, cwVar.k);
        }
    }

    private final void h() {
        if (d()) {
            a aVar = new a(this, this.g, false);
            this.m = aVar;
            aVar.e();
        }
    }

    private final void j() {
        this.d.a((Runnable) new C6609R7N8DF4OVS(this, 1));
    }

    private final void k() {
        this.f.c(this.q);
        this.p = null;
        this.q = null;
    }

    private final void l() {
        this.o = false;
        this.m.b().a(this.e.getViewBinder(), this);
        this.f.a(this.m.a());
        a aVar = this.l;
        if (aVar != null) {
            aVar.a(false);
        }
        this.l = this.m;
        h();
        a(this.j, this.i, this.k);
    }

    public void b() {
        this.f.l();
    }

    public void c() {
        if (d()) {
            this.k.e();
        }
    }

    public void e() {
        if (d()) {
            this.k.f();
        }
    }

    public void f() {
        this.m.e();
    }

    public void g() {
        this.i.e();
        this.j.e();
        kw kwVar = this.h;
        if (kwVar != null) {
            kwVar.c();
        }
        this.h = null;
        a aVar = this.l;
        if (aVar != null) {
            aVar.a(true);
        }
        this.m.a(true);
    }

    /* access modifiers changed from: private */
    public static final void a(cw cwVar, iq[] iqVarArr) {
        C8255OooO0o0.OooOOO0(cwVar, "this$0");
        C8255OooO0o0.OooOOO0(iqVarArr, "$triggers");
        kw kwVar = cwVar.h;
        if (kwVar != null) {
            kwVar.c();
        }
        cwVar.h = new kw(cwVar.d, new C6609R7N8DF4OVS(cwVar, 0), cwVar.i(), C8179OooO0oO.o000000(iqVarArr));
    }

    /* access modifiers changed from: private */
    public static final void b(cw cwVar) {
        C8255OooO0o0.OooOOO0(cwVar, "this$0");
        cwVar.j();
    }

    public void c(@NotNull r1 r1Var) {
        C8255OooO0o0.OooOOO0(r1Var, "adUnitCallback");
        this.m.a(r1Var);
        this.m.b(false);
        if (this.n || this.o) {
            l();
        }
    }

    public void a(@Nullable IronSourceError ironSourceError) {
        this.m.b(false);
        this.q = ironSourceError;
        if (this.o) {
            k();
            a(this.i, this.k);
        } else if (this.n) {
            k();
            h();
            a(this.i, this.k);
        }
    }

    public void b(@Nullable IronSourceError ironSourceError) {
        this.f.d(ironSourceError);
    }

    private final void a(iq... iqVarArr) {
        this.n = false;
        this.d.c(new C6530OooOO0o(26, (Object) this, (Object) iqVarArr));
    }
}
