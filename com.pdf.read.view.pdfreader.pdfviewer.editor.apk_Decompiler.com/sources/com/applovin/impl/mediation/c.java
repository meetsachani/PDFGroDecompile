package com.applovin.impl.mediation;

import com.applovin.impl.c0;
import com.applovin.impl.sdk.k;
import com.applovin.impl.sdk.o;
import com.applovin.impl.t2;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o00ooOO.C3406SJowARcXwM;

public class c {
    private final k a;

    /* renamed from: b  reason: collision with root package name */
    private final o f3388b;
    private final a c;
    private c0 d;

    public interface a {
        void b(t2 t2Var);
    }

    public c(k kVar, a aVar) {
        this.a = kVar;
        this.f3388b = kVar.O();
        this.c = aVar;
    }

    public void a(t2 t2Var, long j) {
        if (o.a()) {
            this.f3388b.a("AdHiddenCallbackTimeoutManager", C0810OooO0o.OooO0oO("Scheduling in ", "ms...", j));
        }
        this.d = c0.a(j, this.a, new C3406SJowARcXwM(28, this, t2Var));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a(t2 t2Var) {
        if (o.a()) {
            this.f3388b.a("AdHiddenCallbackTimeoutManager", "Timing out...");
        }
        this.c.b(t2Var);
    }

    public void a() {
        if (o.a()) {
            this.f3388b.a("AdHiddenCallbackTimeoutManager", "Cancelling timeout");
        }
        c0 c0Var = this.d;
        if (c0Var != null) {
            c0Var.a();
            this.d = null;
        }
    }
}
