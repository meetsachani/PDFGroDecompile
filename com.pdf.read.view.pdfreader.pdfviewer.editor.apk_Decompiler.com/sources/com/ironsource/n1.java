package com.ironsource;

import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.ironsource.c2;
import com.ironsource.h1;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.model.Placement;
import com.ironsource.zu;
import java.lang.ref.WeakReference;
import kotlin.time.DurationUnit;
import oOOO0O0O.o0oo0OOO.C6573cWbN6pumKk;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import oOOO0O0O.oO0oOo0.C8326HISPj7KHQ7;
import oOOO0O0O.oO0oOo0.C8328eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public abstract class n1 {
    @NotNull
    private final u1 a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final te f5012b;
    @NotNull
    private final u2 c;
    @Nullable
    private k2 d;
    @Nullable
    private w1 e;
    @NotNull
    private final fx f;
    /* access modifiers changed from: private */
    @NotNull
    public final WeakReference<i2> g;
    /* access modifiers changed from: private */
    @Nullable
    public ib h;
    @Nullable
    private zu.a i;
    /* access modifiers changed from: private */
    @NotNull
    public final bc j;

    public class a implements d0 {
        public a() {
        }

        public void a(@NotNull z zVar) {
            C8255OooO0o0.OooOOO0(zVar, m5.p);
            n1.this.j.a().a(n1.this.h());
            i2 i2Var = (i2) n1.this.g.get();
            if (i2Var != null) {
                i2Var.h();
            }
        }

        public void b(@NotNull z zVar) {
            C8255OooO0o0.OooOOO0(zVar, m5.p);
            IronLog.INTERNAL.verbose(n1.this.a(zVar.p()));
            n1.this.k().b(zVar);
            n1.this.j.a().g(n1.this.h());
            n1.this.f().m().b(n1.this.e().b().a());
        }
    }

    public static final class b implements mx {
        final /* synthetic */ n1 a;

        public b(n1 n1Var) {
            this.a = n1Var;
        }

        public void a(int i, @NotNull String str) {
            C8255OooO0o0.OooOOO0(str, "errorReason");
            this.a.a(i, str);
        }

        public void b(@NotNull z zVar) {
            C8255OooO0o0.OooOOO0(zVar, m5.p);
            this.a.j.e().a(ib.a(this.a.h), this.a.e().u());
            k2 j = this.a.j();
            if (j != null) {
                j.c(new r1(this.a, zVar.e()));
            }
            this.a.l();
        }

        public void a(@NotNull z zVar) {
            C8255OooO0o0.OooOOO0(zVar, m5.p);
            this.a.f().e().a().e(this.a.h());
            k2 j = this.a.j();
            if (j != null) {
                j.b(new r1(this.a, zVar.e()));
            }
            this.a.l();
        }
    }

    public n1(@NotNull m1 m1Var, @NotNull u1 u1Var, @NotNull i2 i2Var, @NotNull te teVar) {
        C8255OooO0o0.OooOOO0(m1Var, "adTools");
        C8255OooO0o0.OooOOO0(u1Var, "adUnitData");
        C8255OooO0o0.OooOOO0(i2Var, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        C8255OooO0o0.OooOOO0(teVar, "taskScheduler");
        this.a = u1Var;
        this.f5012b = teVar;
        u2 u2Var = new u2(m1Var, u1Var, c2.b.MEDIATION);
        this.c = u2Var;
        this.f = new fx(u2Var, u1Var, c());
        this.g = new WeakReference<>(i2Var);
        this.j = u2Var.e();
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose("adFormat = " + u1Var.b().a() + ", adUnitId = " + u1Var.b().c());
    }

    /* access modifiers changed from: private */
    public final void l() {
        IronLog.INTERNAL.verbose(a("starting expiration scheduled task"));
        zu.a aVar = this.i;
        if (aVar != null) {
            aVar.a();
        }
        long b2 = this.c.b(this.a.b().e());
        te teVar = this.f5012b;
        C6573cWbN6pumKk cwbn6pumkk = new C6573cWbN6pumKk(this, 25);
        int i2 = C8326HISPj7KHQ7.o0000OO0;
        this.i = teVar.a((Runnable) cwbn6pumkk, C8328eyd3OXAZgV.SJowARcXwM(b2, DurationUnit.MILLISECONDS));
    }

    @NotNull
    public abstract c0 a();

    @NotNull
    public p1 b() {
        return new p1(this.a.b());
    }

    @NotNull
    public h1 d() {
        return this.f.d() ? h1.b.a : new h1.a((String) null, 1, (C8263OyIbF7L6XB) null);
    }

    @NotNull
    public final u1 e() {
        return this.a;
    }

    @NotNull
    public final u2 f() {
        return this.c;
    }

    @Nullable
    public final Placement g() {
        return this.a.b().f();
    }

    @NotNull
    public final String h() {
        return this.a.l();
    }

    @Nullable
    public final w1 i() {
        return this.e;
    }

    @Nullable
    public final k2 j() {
        return this.d;
    }

    @NotNull
    public final fx k() {
        return this.f;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ n1(m1 m1Var, u1 u1Var, i2 i2Var, te teVar, int i2, C8263OyIbF7L6XB oyIbF7L6XB) {
        this(m1Var, u1Var, i2Var, (i2 & 8) != 0 ? new te(ue.a(m1Var.a())) : teVar);
    }

    private final b c() {
        return new b(this);
    }

    /* access modifiers changed from: private */
    public static final void e(n1 n1Var) {
        C8255OooO0o0.OooOOO0(n1Var, "this$0");
        k2 k2Var = n1Var.d;
        if (k2Var != null) {
            k2Var.a();
        }
    }

    @NotNull
    public final String a(@Nullable String str) {
        return m1.a(this.c, str, (String) null, 2, (Object) null);
    }

    public final void a(int i2, @NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "errorReason");
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(a("errorCode = " + i2 + ", errorReason = " + str));
        this.j.e().a(ib.a(this.h), i2, str, this.a.u());
        k2 k2Var = this.d;
        if (k2Var != null) {
            k2Var.a(new IronSourceError(i2, str));
        }
    }

    public final void b(@Nullable k2 k2Var) {
        this.d = k2Var;
    }

    public final void a(@NotNull i0 i0Var, @NotNull w1 w1Var) {
        C8255OooO0o0.OooOOO0(i0Var, "adInstancePresenter");
        C8255OooO0o0.OooOOO0(w1Var, "displayListener");
        this.e = w1Var;
        zu.a aVar = this.i;
        if (aVar != null) {
            aVar.a();
        }
        this.f.a(i0Var);
    }

    public void a(@NotNull k2 k2Var) {
        C8255OooO0o0.OooOOO0(k2Var, "loadListener");
        IronLog.INTERNAL.verbose(m1.a(this.c, (String) null, (String) null, 3, (Object) null));
        this.c.a((g5) b());
        this.d = k2Var;
        this.j.a(this.a.u());
        this.h = new ib();
        this.f.a(a());
    }

    public final void a(@Nullable w1 w1Var) {
        this.e = w1Var;
    }

    public final void a(boolean z) {
        IronLog.INTERNAL.verbose(m1.a(this.c, (String) null, (String) null, 3, (Object) null));
        this.f.a();
        if (z) {
            this.c.e().e().a(this.c.f());
        }
    }
}
