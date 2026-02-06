package com.ironsource;

import com.ironsource.i7;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceError;
import oOOO0O0O.o0oo0OOO.C6530OooOO0o;
import oOOO0O0O.o0oo0OoO.C6577DxDJysLV5r;
import oOOO0O0O.oO0oO0.C8179OooO0oO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class bw extends i7 implements k2, w1 {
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

    public final class a {
        @NotNull
        private final l6 a;

        /* renamed from: b  reason: collision with root package name */
        public r1 f4655b;
        final /* synthetic */ bw c;

        public a(bw bwVar, @NotNull n6 n6Var, boolean z) {
            C8255OooO0o0.OooOOO0(n6Var, "bannerAdUnitFactory");
            this.c = bwVar;
            this.a = n6Var.a(z);
        }

        @NotNull
        public final r1 a() {
            r1 r1Var = this.f4655b;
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

        @NotNull
        public final h1 c() {
            return this.a.d();
        }

        public final void d() {
            this.a.a((k2) this.c);
        }

        public final void a(@NotNull r1 r1Var) {
            C8255OooO0o0.OooOOO0(r1Var, "<set-?>");
            this.f4655b = r1Var;
        }

        public final void a(boolean z) {
            this.a.a(z);
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public bw(@NotNull m1 m1Var, @NotNull w6 w6Var, @NotNull i7.b bVar, @NotNull j6 j6Var, @NotNull l7 l7Var, @NotNull n6 n6Var) {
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
    }

    /* access modifiers changed from: private */
    public static final void a(bw bwVar) {
        C8255OooO0o0.OooOOO0(bwVar, "this$0");
        bwVar.h();
    }

    private final void h() {
        this.l = this.m;
        a aVar = new a(this, this.g, false);
        this.m = aVar;
        aVar.d();
    }

    private final void j() {
        this.d.a((Runnable) new C6577DxDJysLV5r(this, 1));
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
        this.m.d();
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
        this.l = null;
        this.m.a(true);
    }

    /* access modifiers changed from: private */
    public static final void a(bw bwVar, iq[] iqVarArr) {
        C8255OooO0o0.OooOOO0(bwVar, "this$0");
        C8255OooO0o0.OooOOO0(iqVarArr, "$triggers");
        bwVar.h = new kw(bwVar.d, new C6577DxDJysLV5r(bwVar, 0), bwVar.i(), C8179OooO0oO.o000000(iqVarArr));
    }

    /* access modifiers changed from: private */
    public static final void b(bw bwVar) {
        C8255OooO0o0.OooOOO0(bwVar, "this$0");
        bwVar.j();
    }

    public void c(@NotNull r1 r1Var) {
        C8255OooO0o0.OooOOO0(r1Var, "adUnitCallback");
        a(r1Var);
        a(this.j, this.i, this.k);
    }

    public void a(@Nullable IronSourceError ironSourceError) {
        this.f.c(ironSourceError);
        a(this.i, this.k);
    }

    public void b(@Nullable IronSourceError ironSourceError) {
        this.f.d(ironSourceError);
    }

    private final void a(r1 r1Var) {
        this.m.a(r1Var);
        this.m.b().a(this.e.getViewBinder(), this);
        this.f.a(this.m.a());
        a aVar = this.l;
        if (aVar != null) {
            aVar.a(false);
        }
        this.l = null;
    }

    private final void a(iq... iqVarArr) {
        this.d.c(new C6530OooOO0o(22, (Object) this, (Object) iqVarArr));
    }
}
