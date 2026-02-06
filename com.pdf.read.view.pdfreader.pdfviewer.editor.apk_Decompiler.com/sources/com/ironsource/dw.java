package com.ironsource;

import com.ironsource.fw;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

public interface dw {

    public interface a {
        void a();
    }

    public static final class b {
        private long a;

        /* renamed from: b  reason: collision with root package name */
        private long f4717b;

        public final long a() {
            return this.f4717b;
        }

        public final long b() {
            return this.a;
        }

        public final void a(long j) {
            this.f4717b = j;
        }

        public final void b(long j) {
            this.a = j;
        }
    }

    public interface c {
        @NotNull
        dw a(@NotNull b bVar);
    }

    public static final class d implements c {
        @NotNull
        public dw a(@NotNull b bVar) {
            C8255OooO0o0.OooOOO0(bVar, "timerConfig");
            return new e(new fw(bVar.b()));
        }
    }

    public static final class e implements dw {
        @NotNull
        private final fw a;

        public static final class a implements fw.a {
            final /* synthetic */ a a;

            public a(a aVar) {
                this.a = aVar;
            }

            public void a() {
                this.a.a();
            }
        }

        public e(@NotNull fw fwVar) {
            C8255OooO0o0.OooOOO0(fwVar, "timer");
            this.a = fwVar;
        }

        public void a(@NotNull a aVar) {
            C8255OooO0o0.OooOOO0(aVar, "callback");
            this.a.a(new a(aVar));
        }

        public void cancel() {
            this.a.e();
        }
    }

    void a(@NotNull a aVar);

    void cancel();
}
