package com.ironsource;

import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.ironsource.f0;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceError;
import java.util.ArrayList;
import java.util.List;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class fx implements e0 {
    @NotNull
    private final u2 a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final u1 f4783b;
    /* access modifiers changed from: private */
    @NotNull
    public final mx c;
    @NotNull
    private final hx d;
    @Nullable
    private f0 e;
    @Nullable
    private ox f;
    @NotNull
    private final List<z> g = new ArrayList();
    @Nullable
    private z h;
    /* access modifiers changed from: private */
    public boolean i;

    public static final class a implements ix {
        final /* synthetic */ fx a;

        public a(fx fxVar) {
            this.a = fxVar;
        }

        public void a(int i, @NotNull String str) {
            C8255OooO0o0.OooOOO0(str, "errorReason");
            if (!this.a.i) {
                this.a.c.a(i, str);
            }
        }

        public void a(@NotNull jx jxVar) {
            C8255OooO0o0.OooOOO0(jxVar, "waterfallInstances");
            if (!this.a.i) {
                this.a.a(jxVar);
            }
        }
    }

    public fx(@NotNull u2 u2Var, @NotNull u1 u1Var, @NotNull mx mxVar) {
        C8255OooO0o0.OooOOO0(u2Var, "adTools");
        C8255OooO0o0.OooOOO0(u1Var, "adUnitData");
        C8255OooO0o0.OooOOO0(mxVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.a = u2Var;
        this.f4783b = u1Var;
        this.c = mxVar;
        this.d = hx.d.a(u2Var, u1Var);
    }

    private final void d(z zVar) {
        this.h = zVar;
        this.g.remove(zVar);
    }

    private final boolean e() {
        return this.h != null;
    }

    private final void f() {
        f0 f0Var = this.e;
        f0.b d2 = f0Var != null ? f0Var.d() : null;
        if (d2 == null || d2.e()) {
            this.c.a(IronSourceError.ERROR_CODE_NO_ADS_TO_SHOW, "Mediation No fill");
        } else if (d2.f()) {
            ox oxVar = this.f;
            if (oxVar != null) {
                oxVar.a();
            }
        } else {
            for (z a2 : d2.a()) {
                a2.a((e0) this);
            }
        }
    }

    public final void b() {
        IronLog.INTERNAL.verbose(m1.a(this.a, "dispose", (String) null, 2, (Object) null));
        for (z c2 : this.g) {
            c2.c();
        }
        this.g.clear();
        this.a.e().h().a();
    }

    @Nullable
    public final z c() {
        f0.c c2;
        f0 f0Var = this.e;
        if (f0Var == null || (c2 = f0Var.c()) == null) {
            return null;
        }
        return c2.c();
    }

    private final void c(z zVar) {
        d(zVar);
        b();
    }

    public final void a() {
        this.i = true;
        z zVar = this.h;
        if (zVar != null) {
            zVar.b();
        }
    }

    public final void b(@NotNull z zVar) {
        C8255OooO0o0.OooOOO0(zVar, m5.p);
        ox oxVar = this.f;
        if (oxVar != null) {
            oxVar.a(zVar, this.f4783b.l(), this.f4783b.o());
        }
    }

    public final boolean d() {
        for (z y : this.g) {
            if (y.y()) {
                return true;
            }
        }
        return false;
    }

    public final void a(@NotNull c0 c0Var) {
        C8255OooO0o0.OooOOO0(c0Var, "adInstanceFactory");
        this.d.a(c0Var, (ix) new a(this));
    }

    public final void a(@NotNull i0 i0Var) {
        z c2;
        C8255OooO0o0.OooOOO0(i0Var, "adInstancePresenter");
        f0 f0Var = this.e;
        f0.c c3 = f0Var != null ? f0Var.c() : null;
        if (c3 != null && (c2 = c3.c()) != null) {
            c(c2);
            ox oxVar = this.f;
            if (oxVar != null) {
                oxVar.a(c3.c(), c3.d());
            }
            c3.c().a(i0Var);
        }
    }

    /* access modifiers changed from: private */
    public final void a(jx jxVar) {
        f0 a2 = f0.c.a(this.f4783b, jxVar);
        this.e = a2;
        this.f = ox.c.a(this.a, this.f4783b, this.d.a(), jxVar, a2);
        f();
    }

    public void a(@NotNull IronSourceError ironSourceError, @NotNull z zVar) {
        C8255OooO0o0.OooOOO0(ironSourceError, "error");
        C8255OooO0o0.OooOOO0(zVar, m5.p);
        if (!this.i) {
            f();
        }
    }

    public void a(@NotNull z zVar) {
        C8255OooO0o0.OooOOO0(zVar, m5.p);
        if (this.i || e()) {
            zVar.c();
            return;
        }
        ox oxVar = this.f;
        if (oxVar != null) {
            oxVar.a(zVar);
        }
        this.g.add(zVar);
        if (this.g.size() == 1) {
            ox oxVar2 = this.f;
            if (oxVar2 != null) {
                oxVar2.b(zVar);
            }
            this.c.b(zVar);
            return;
        }
        f0 f0Var = this.e;
        if (f0Var != null && f0Var.a(zVar)) {
            this.c.a(zVar);
        }
    }
}
