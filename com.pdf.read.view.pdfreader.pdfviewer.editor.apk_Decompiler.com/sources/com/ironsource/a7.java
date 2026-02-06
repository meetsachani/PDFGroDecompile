package com.ironsource;

import com.ironsource.m2;
import com.ironsource.mediationsdk.logger.IronLog;
import kotlin.HISPj7KHQ7;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO0oO00o.C8218SJowARcXwM;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

public final class a7 {
    @NotNull
    private final m2 a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final g2 f4609b;
    /* access modifiers changed from: private */
    @NotNull
    public final f6 c;
    @NotNull
    private final C8218SJowARcXwM d = HISPj7KHQ7.Wja3o2vx62(new a(this));
    @NotNull
    private final C8218SJowARcXwM e = HISPj7KHQ7.Wja3o2vx62(new b(this));
    private final boolean f;
    private final boolean g;
    private final boolean h;

    public static final class a extends Lambda implements Function0<ym> {
        final /* synthetic */ a7 a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(a7 a7Var) {
            super(0);
            this.a = a7Var;
        }

        @NotNull
        /* renamed from: a */
        public final ym invoke() {
            return new ym(new HISPj7KHQ7(this.a, 0), com.ironsource.lifecycle.b.d(), new ew());
        }

        /* access modifiers changed from: private */
        public static final void a(a7 a7Var) {
            C8255OooO0o0.OooOOO0(a7Var, "this$0");
            a7Var.c.e();
        }
    }

    public static final class b extends Lambda implements Function0<ym> {
        final /* synthetic */ a7 a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public b(a7 a7Var) {
            super(0);
            this.a = a7Var;
        }

        @NotNull
        /* renamed from: a */
        public final ym invoke() {
            return new ym(new HISPj7KHQ7(this.a, 1), com.ironsource.lifecycle.b.d(), new ew());
        }

        /* access modifiers changed from: private */
        public static final void a(a7 a7Var) {
            C8255OooO0o0.OooOOO0(a7Var, "this$0");
            a7Var.c.f();
        }
    }

    public a7(@NotNull m2 m2Var, @NotNull g2 g2Var, @NotNull f6 f6Var) {
        C8255OooO0o0.OooOOO0(m2Var, "loadingData");
        C8255OooO0o0.OooOOO0(g2Var, "interactionData");
        C8255OooO0o0.OooOOO0(f6Var, "mListener");
        this.a = m2Var;
        this.f4609b = g2Var;
        this.c = f6Var;
        boolean z = false;
        this.f = m2Var.b() > 0;
        this.g = g2Var.b() > 0;
        this.h = m2Var.a() == m2.a.MANUAL_WITH_LOAD_ON_SHOW ? true : z;
    }

    private final ym c() {
        return (ym) this.d.getValue();
    }

    private final ym d() {
        return (ym) this.e.getValue();
    }

    private final void f() {
        if (this.h) {
            c().b();
        }
    }

    private final void g() {
        if (this.h) {
            d().b();
        }
    }

    public final void b() {
        IronLog.INTERNAL.verbose();
        g();
    }

    public final void e() {
        IronLog.INTERNAL.verbose();
        b(this.f4609b.b());
    }

    public final void h() {
        if (!this.f) {
            IronLog.INTERNAL.verbose("banner reload interval is disabled");
            return;
        }
        IronLog.INTERNAL.verbose();
        a(this.a.b());
    }

    private final void b(long j) {
        if (this.h && this.g) {
            d().a(j);
        }
    }

    public final void a() {
        IronLog.INTERNAL.verbose();
        f();
    }

    private final void a(long j) {
        if (this.h && this.f) {
            c().a(j);
        }
    }
}
