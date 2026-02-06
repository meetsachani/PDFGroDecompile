package com.ironsource;

import android.os.Handler;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class yu implements hq {
    @NotNull
    private final Handler a;

    /* renamed from: b  reason: collision with root package name */
    private final long f5367b;
    private long c;
    private long d;
    private long e = c();
    @NotNull
    private final b f;

    public static final class a {
        private final long a;

        /* renamed from: b  reason: collision with root package name */
        private final long f5368b;

        public a(long j, long j2) {
            this.a = j;
            this.f5368b = j2;
        }

        public final long a() {
            return this.a;
        }

        public final long b() {
            return this.f5368b;
        }

        public final long c() {
            return this.a;
        }

        public final long d() {
            return this.f5368b;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.a == aVar.a && this.f5368b == aVar.f5368b;
        }

        public int hashCode() {
            return Long.hashCode(this.f5368b) + (Long.hashCode(this.a) * 31);
        }

        @NotNull
        public String toString() {
            StringBuilder sb = new StringBuilder("Status(remainingTime=");
            sb.append(this.a);
            sb.append(", timePassed=");
            return C0810OooO0o.OooO(sb, this.f5368b, ')');
        }

        @NotNull
        public final a a(long j, long j2) {
            return new a(j, j2);
        }

        public static /* synthetic */ a a(a aVar, long j, long j2, int i, Object obj) {
            if ((i & 1) != 0) {
                j = aVar.a;
            }
            if ((i & 2) != 0) {
                j2 = aVar.f5368b;
            }
            return aVar.a(j, j2);
        }
    }

    public static final class b extends ks {
        final /* synthetic */ Runnable a;

        public b(Runnable runnable) {
            this.a = runnable;
        }

        public void a() {
            this.a.run();
        }
    }

    public yu(@NotNull Handler handler, @NotNull Runnable runnable, long j) {
        C8255OooO0o0.OooOOO0(handler, "handler");
        C8255OooO0o0.OooOOO0(runnable, "task");
        this.a = handler;
        this.f5367b = j;
        this.f = new b(runnable);
        a();
    }

    private final long c() {
        return System.currentTimeMillis();
    }

    private final long d() {
        return this.f5367b - this.c;
    }

    @NotNull
    public a a() {
        if (e()) {
            this.d = c();
            this.e = 0;
            this.a.postDelayed(this.f, d());
        }
        return new a(d(), this.c);
    }

    @NotNull
    public a b() {
        if (!e()) {
            long c2 = c();
            this.e = c2;
            this.c = (c2 - this.d) + this.c;
            this.a.removeCallbacks(this.f);
        }
        return new a(d(), this.c);
    }

    public final boolean e() {
        return this.e > 0;
    }
}
