package com.ironsource;

import com.ironsource.bf;
import com.ironsource.dw;
import com.ironsource.ye;
import java.util.concurrent.atomic.AtomicBoolean;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

public interface j9 {
    @NotNull
    public static final c a = c.a;

    public static final class a implements j9 {
        /* access modifiers changed from: private */
        @NotNull

        /* renamed from: b  reason: collision with root package name */
        public final xe f4853b;
        @NotNull
        private final dw c;
        /* access modifiers changed from: private */
        @NotNull
        public final AtomicBoolean d = new AtomicBoolean(false);

        /* renamed from: com.ironsource.j9$a$a  reason: collision with other inner class name */
        public static final class C0133a implements dw.a {
            final /* synthetic */ d a;

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ a f4854b;

            public C0133a(d dVar, a aVar) {
                this.a = dVar;
                this.f4854b = aVar;
            }

            public void a() {
                this.a.a(new bf.a(new ye.a(this.f4854b.f4853b.b())));
                this.f4854b.d.set(false);
            }
        }

        public a(@NotNull xe xeVar, @NotNull dw dwVar) {
            C8255OooO0o0.OooOOO0(xeVar, "config");
            C8255OooO0o0.OooOOO0(dwVar, "timer");
            this.f4853b = xeVar;
            this.c = dwVar;
        }

        public synchronized void a() {
            this.c.cancel();
            this.d.set(false);
        }

        public synchronized void a(@NotNull d dVar) {
            C8255OooO0o0.OooOOO0(dVar, "callback");
            if (this.d.compareAndSet(false, true)) {
                this.c.a(new C0133a(dVar, this));
            }
        }
    }

    public static final class b implements j9 {
        @NotNull

        /* renamed from: b  reason: collision with root package name */
        public static final b f4855b = new b();

        private b() {
        }

        public void a() {
        }

        public void a(@NotNull d dVar) {
            C8255OooO0o0.OooOOO0(dVar, "callback");
        }
    }

    public static final class c {
        static final /* synthetic */ c a = new c();

        private c() {
        }

        @NotNull
        public final j9 a() {
            return b.f4855b;
        }

        @NotNull
        public final j9 a(@NotNull ze zeVar) {
            C8255OooO0o0.OooOOO0(zeVar, "featureFlag");
            if (!zeVar.c()) {
                return b.f4855b;
            }
            we weVar = new we(zeVar);
            dw.b bVar = new dw.b();
            bVar.b(weVar.a());
            bVar.a(weVar.a());
            return new a(weVar, new dw.d().a(bVar));
        }
    }

    public interface d {
        void a(@NotNull bf bfVar);
    }

    @NotNull
    static j9 a(@NotNull ze zeVar) {
        return a.a(zeVar);
    }

    void a();

    void a(@NotNull d dVar);
}
