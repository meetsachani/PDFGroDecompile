package com.ironsource;

import com.ironsource.hr;
import com.ironsource.j7;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.zu;
import kotlin.time.DurationUnit;
import oOOO0O0O.o0oo0OoO.C6600OooOo00;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOo0.C8326HISPj7KHQ7;
import oOOO0O0O.oO0oOo0.C8328eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class ul implements xl {
    @NotNull
    private final nl a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final l6 f5278b;
    @NotNull
    private final l6 c;
    private final long d;
    @Nullable
    private hr e;
    @Nullable
    private zu.a f;

    public ul(@NotNull nl nlVar, @NotNull l6 l6Var, @NotNull l6 l6Var2, long j) {
        C8255OooO0o0.OooOOO0(nlVar, "strategy");
        C8255OooO0o0.OooOOO0(l6Var, "currentAdUnit");
        C8255OooO0o0.OooOOO0(l6Var2, "reloadingAdUnit");
        this.a = nlVar;
        this.f5278b = l6Var;
        this.c = l6Var2;
        this.d = j;
        h();
    }

    private final void a(hr hrVar) {
        if (this.e != null) {
            nl nlVar = this.a;
            nlVar.a("Received excessive load " + vl.b(hrVar) + " while reloading");
            if (!(hrVar instanceof hr.b)) {
                boolean z = hrVar instanceof hr.a;
                return;
            }
            return;
        }
        this.e = hrVar;
    }

    private final void b() {
        hr hrVar = this.e;
        if (hrVar == null) {
            nl nlVar = this.a;
            nlVar.a((xl) new wl(nlVar, this.f5278b, this.c, this.d));
        } else if (hrVar instanceof hr.b) {
            a(((hr.b) hrVar).b());
        } else if (hrVar instanceof hr.a) {
            b(((hr.a) hrVar).b());
        }
    }

    private final void h() {
        zu q = this.a.q();
        C6600OooOo00 oooOo00 = new C6600OooOo00((Object) this, 0);
        int i = C8326HISPj7KHQ7.o0000OO0;
        this.f = q.a(oooOo00, C8328eyd3OXAZgV.SJowARcXwM(this.a.n(), DurationUnit.SECONDS));
    }

    public void c() {
        zu.a aVar = this.f;
        if (aVar != null) {
            aVar.a();
        }
        nl nlVar = this.a;
        nlVar.a((xl) new tl(nlVar, this.f5278b));
    }

    public boolean d() {
        return true;
    }

    public void e() {
        nl nlVar = this.a;
        nlVar.a((xl) new ul(nlVar, this.f5278b, this.c, nlVar.r().a()));
    }

    public void f() {
        this.a.a("Loading an ad while reloading");
    }

    public void g() {
        zu.a aVar = this.f;
        if (aVar != null) {
            aVar.a();
        }
        this.f5278b.a(true);
        this.c.a(true);
        nl nlVar = this.a;
        nlVar.a((xl) new ql(nlVar));
    }

    public long i() {
        return this.a.n();
    }

    private final void b(IronSourceError ironSourceError) {
        IronSourceError ironSourceError2 = ironSourceError;
        this.a.a(ironSourceError2, this.f5278b, (j7) new j7.c(this.a.r().a() - this.d, j7.d.g.a), true, false, Long.valueOf(this.d));
    }

    public void a(@Nullable IronSourceError ironSourceError) {
        if (ironSourceError == null) {
            ironSourceError = new IronSourceError(0, "Unknown error");
        }
        a((hr) new hr.a(ironSourceError));
    }

    public void c(@NotNull r1 r1Var) {
        C8255OooO0o0.OooOOO0(r1Var, "adUnitCallback");
        a((hr) new hr.b(r1Var));
    }

    private final void a(r1 r1Var) {
        r1 r1Var2 = r1Var;
        this.a.a(r1Var2, this.c, this.f5278b, (j7) new j7.c(this.a.r().a() - this.d, j7.d.h.a), false, Long.valueOf(this.d));
    }

    /* access modifiers changed from: private */
    public static final void a(ul ulVar) {
        C8255OooO0o0.OooOOO0(ulVar, "this$0");
        ulVar.b();
    }
}
