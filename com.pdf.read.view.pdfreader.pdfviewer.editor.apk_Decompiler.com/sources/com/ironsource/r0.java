package com.ironsource;

import com.ironsource.mediationsdk.logger.IronSourceError;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class r0 implements uw {
    @NotNull
    private final String a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private final cj f5093b;
    private final boolean c;

    public static final class a extends Lambda implements Function0<IronSourceError> {
        public static final a a = new a();

        public a() {
            super(0);
        }

        @NotNull
        /* renamed from: a */
        public final IronSourceError invoke() {
            return wb.a.r();
        }
    }

    public static final class b extends Lambda implements Function0<IronSourceError> {
        public static final b a = new b();

        public b() {
            super(0);
        }

        @NotNull
        /* renamed from: a */
        public final IronSourceError invoke() {
            return wb.a.o();
        }
    }

    public static final class c extends Lambda implements Function0<IronSourceError> {
        public static final c a = new c();

        public c() {
            super(0);
        }

        @NotNull
        /* renamed from: a */
        public final IronSourceError invoke() {
            return wb.a.n();
        }
    }

    public static final class d extends Lambda implements Function0<IronSourceError> {
        public static final d a = new d();

        public d() {
            super(0);
        }

        @NotNull
        /* renamed from: a */
        public final IronSourceError invoke() {
            return wb.a.q();
        }
    }

    public static final class e extends Lambda implements Function0<IronSourceError> {
        public static final e a = new e();

        public e() {
            super(0);
        }

        @NotNull
        /* renamed from: a */
        public final IronSourceError invoke() {
            return wb.a.o();
        }
    }

    public static final class f extends Lambda implements Function0<IronSourceError> {
        public static final f a = new f();

        public f() {
            super(0);
        }

        @NotNull
        /* renamed from: a */
        public final IronSourceError invoke() {
            return wb.a.g();
        }
    }

    public r0(@NotNull String str, @Nullable cj cjVar, boolean z) {
        C8255OooO0o0.OooOOO0(str, "adm");
        this.a = str;
        this.f5093b = cjVar;
        this.c = z;
    }

    public void a() throws rs {
        a(this.c, a.a);
        boolean z = false;
        a(this.f5093b != null, b.a);
        cj cjVar = this.f5093b;
        if (cjVar != null) {
            if (cjVar.c() == ej.NonBidder) {
                a(this.a.length() == 0, c.a);
            }
            if (cjVar.c() == ej.Bidder) {
                a(this.a.length() > 0, d.a);
            }
            a(cjVar.c() != ej.NotSupported, e.a);
            if (cjVar.b().length() > 0) {
                z = true;
            }
            a(z, f.a);
        }
    }
}
