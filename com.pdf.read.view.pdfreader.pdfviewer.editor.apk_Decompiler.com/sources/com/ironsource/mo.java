package com.ironsource;

import com.ironsource.mediationsdk.IronSource;
import java.util.concurrent.atomic.AtomicBoolean;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class mo {
    @NotNull
    public static final a e = new a((C8263OyIbF7L6XB) null);
    /* access modifiers changed from: private */
    @Nullable
    public static volatile mo f;
    @Nullable
    private er a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final AtomicBoolean f5002b;
    @NotNull
    private String c;
    @Nullable
    private u8 d;

    public static final class a {
        private a() {
        }

        @NotNull
        public final c3 a(@NotNull IronSource.AD_UNIT ad_unit) {
            C8255OooO0o0.OooOOO0(ad_unit, "adFormat");
            mo a = mo.f;
            er erVar = null;
            u8 b2 = a != null ? a.b() : null;
            mo a2 = mo.f;
            if (a2 != null) {
                erVar = a2.e();
            }
            return (b2 == null || erVar == null) ? new kb() : new t7(b2, erVar, ad_unit);
        }

        public /* synthetic */ a(C8263OyIbF7L6XB oyIbF7L6XB) {
            this();
        }

        @NotNull
        public final mo a() {
            mo a = mo.f;
            if (a == null) {
                synchronized (this) {
                    a = mo.f;
                    if (a == null) {
                        a = new mo((C8263OyIbF7L6XB) null);
                        mo.f = a;
                    }
                }
            }
            return a;
        }
    }

    private mo() {
        this.f5002b = new AtomicBoolean(false);
        this.c = "";
    }

    @NotNull
    public static final mo d() {
        return e.a();
    }

    @Nullable
    public final u8 b() {
        return this.d;
    }

    @NotNull
    public final AtomicBoolean c() {
        return this.f5002b;
    }

    @Nullable
    public final er e() {
        return this.a;
    }

    @NotNull
    public final String f() {
        return this.c;
    }

    public final void g() {
        this.f5002b.set(true);
    }

    public /* synthetic */ mo(C8263OyIbF7L6XB oyIbF7L6XB) {
        this();
    }

    public final void a(@Nullable er erVar) {
        this.a = erVar;
    }

    public final void a(@Nullable u8 u8Var) {
        this.d = u8Var;
    }

    public final void a(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "<set-?>");
        this.c = str;
    }
}
