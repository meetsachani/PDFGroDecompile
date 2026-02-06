package com.applovin.impl.mediation;

import com.applovin.impl.l2;
import com.applovin.impl.mediation.a;
import com.applovin.impl.mediation.c;
import com.applovin.impl.sdk.k;
import com.applovin.impl.t2;
import com.applovin.sdk.AppLovinSdkUtils;
import oOOO0O0O.o00ooOO.C3406SJowARcXwM;

public class b implements a.C0011a, c.a {
    private final k a;

    /* renamed from: b  reason: collision with root package name */
    private final a f3387b;
    private final c c;

    public b(k kVar) {
        this.a = kVar;
        this.f3387b = new a(kVar);
        this.c = new c(kVar, this);
    }

    /* access modifiers changed from: private */
    /* renamed from: d */
    public void c(t2 t2Var) {
        h A;
        if (t2Var != null && (A = t2Var.A()) != null && t2Var.w().compareAndSet(false, true)) {
            l2.e(A.c(), t2Var);
        }
    }

    public void a() {
        this.c.a();
        this.f3387b.a();
    }

    public void b(t2 t2Var) {
        c(t2Var);
    }

    public void e(t2 t2Var) {
        long g0 = t2Var.g0();
        if (g0 >= 0) {
            this.c.a(t2Var, g0);
        }
        if (t2Var.o0() || t2Var.p0()) {
            this.f3387b.a(t2Var, this);
        }
    }

    public void a(t2 t2Var) {
        AppLovinSdkUtils.runOnUiThreadDelayed(new C3406SJowARcXwM(27, this, t2Var), t2Var.f0());
    }
}
