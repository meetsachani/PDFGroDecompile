package com.ironsource;

import com.ironsource.j7;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.zu;
import kotlin.time.DurationUnit;
import oOOO0O0O.o0oo0OOO.C6573cWbN6pumKk;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOo0.C8326HISPj7KHQ7;
import oOOO0O0O.oO0oOo0.C8328eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class rl implements xl {
    @NotNull
    private final nl a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final l6 f5099b;
    @Nullable
    private final Long c;
    @Nullable
    private zu.a d;
    private final long e;

    public rl(@NotNull nl nlVar, @NotNull l6 l6Var, @Nullable Long l) {
        C8255OooO0o0.OooOOO0(nlVar, "strategy");
        C8255OooO0o0.OooOOO0(l6Var, "currentAdUnit");
        this.a = nlVar;
        this.f5099b = l6Var;
        this.c = l;
        this.e = nlVar.r().a();
        b();
    }

    private final void b() {
        this.a.t();
        zu q = this.a.q();
        C6573cWbN6pumKk cwbn6pumkk = new C6573cWbN6pumKk(this, 28);
        int i = C8326HISPj7KHQ7.o0000OO0;
        this.d = q.a(cwbn6pumkk, C8328eyd3OXAZgV.SJowARcXwM(this.a.s(), DurationUnit.MILLISECONDS));
    }

    public void a(@Nullable IronSourceError ironSourceError) {
        this.a.a("Ad unit is already loaded");
    }

    public void c() {
        zu.a aVar = this.d;
        if (aVar != null) {
            aVar.a();
        }
        nl nlVar = this.a;
        nlVar.a((xl) new tl(nlVar, this.f5099b));
    }

    public boolean d() {
        return true;
    }

    public void e() {
    }

    public void f() {
        this.a.a("Loading a loaded ad");
    }

    public void g() {
        zu.a aVar = this.d;
        if (aVar != null) {
            aVar.a();
        }
        this.f5099b.a(true);
        nl nlVar = this.a;
        nlVar.a((xl) new ql(nlVar));
    }

    public long i() {
        return this.a.n();
    }

    /* access modifiers changed from: private */
    public static final void a(rl rlVar) {
        C8255OooO0o0.OooOOO0(rlVar, "this$0");
        long a2 = rlVar.a.r().a();
        long j = a2 - rlVar.e;
        Long l = rlVar.c;
        rlVar.a.a(rlVar.f5099b, new j7.c(l != null ? a2 - l.longValue() : 0, new j7.d.f(j)), rlVar.c);
    }

    public void c(@NotNull r1 r1Var) {
        C8255OooO0o0.OooOOO0(r1Var, "adUnitCallback");
        this.a.a("Ad unit is already loaded");
    }
}
