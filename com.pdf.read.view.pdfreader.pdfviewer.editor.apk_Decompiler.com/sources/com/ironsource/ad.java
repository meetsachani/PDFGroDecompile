package com.ironsource;

import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

public final class ad implements uk {
    @NotNull
    private final st a;

    /* renamed from: b  reason: collision with root package name */
    private long f4615b;

    public ad(@NotNull jf jfVar, @NotNull st stVar) {
        C8255OooO0o0.OooOOO0(jfVar, "applicationLifecycleService");
        C8255OooO0o0.OooOOO0(stVar, "task");
        this.a = stVar;
        jfVar.a(this);
        f();
    }

    private final long e() {
        return System.currentTimeMillis() - this.f4615b;
    }

    private final void f() {
        this.f4615b = System.currentTimeMillis();
    }

    public void a() {
    }

    public void b() {
        this.a.a(Long.valueOf(e()));
        this.a.run();
    }

    public void c() {
        f();
    }

    public void d() {
    }
}
