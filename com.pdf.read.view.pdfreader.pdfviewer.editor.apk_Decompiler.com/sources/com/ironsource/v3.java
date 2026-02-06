package com.ironsource;

import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;

public final class v3 extends iq {
    @NotNull
    public static final a f = new a((C8263OyIbF7L6XB) null);
    @NotNull
    private static final String g = "AppLifecycleTrigger";
    @NotNull
    private final com.ironsource.lifecycle.b d;
    @NotNull
    private final uk e;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(C8263OyIbF7L6XB oyIbF7L6XB) {
            this();
        }
    }

    public static final class b implements uk {
        final /* synthetic */ v3 a;

        public b(v3 v3Var) {
            this.a = v3Var;
        }

        public void a() {
            this.a.a(false);
        }

        public void b() {
        }

        public void c() {
        }

        public void d() {
            this.a.a(true);
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public v3(@NotNull com.ironsource.lifecycle.b bVar) {
        super(false, 1, (C8263OyIbF7L6XB) null);
        C8255OooO0o0.OooOOO0(bVar, "lifeCycleObserver");
        this.d = bVar;
        b bVar2 = new b(this);
        this.e = bVar2;
        bVar.a((uk) bVar2);
        a(bVar.e());
    }

    @NotNull
    public String b() {
        return g;
    }

    public final void e() {
        this.d.b(this.e);
    }
}
